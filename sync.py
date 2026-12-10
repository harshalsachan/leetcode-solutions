import os
import time
import requests

SESSION = os.environ["LEETCODE_SESSION"]
CSRF = os.environ["CSRF_TOKEN"]
FULL_BACKFILL = os.environ.get("FULL_BACKFILL", "false").lower() == "true"

EXT_MAP = {
    "python": "py", "python3": "py", "cpp": "cpp", "c": "c",
    "java": "java", "javascript": "js", "typescript": "ts",
    "csharp": "cs", "golang": "go", "rust": "rs", "kotlin": "kt",
    "swift": "swift", "ruby": "rb", "scala": "scala", "php": "php",
    "dart": "dart", "mysql": "sql", "mssql": "sql", "oraclesql": "sql",
}

HEADERS = {
    "Cookie": f"LEETCODE_SESSION={SESSION}; csrftoken={CSRF}",
    "x-csrftoken": CSRF,
    "Referer": "https://leetcode.com",
    "User-Agent": "Mozilla/5.0",
}

def get_problem_numbers():
    res = requests.get("https://leetcode.com/api/problems/all/", headers=HEADERS, timeout=30)
    res.raise_for_status()
    mapping = {}
    for item in res.json().get("stat_status_pairs", []):
        stat = item["stat"]
        mapping[stat["question__title_slug"]] = str(stat["frontend_question_id"]).zfill(4)
    return mapping

def sync():
    os.makedirs("solutions", exist_ok=True)
    num_map = get_problem_numbers()
    seen_this_run = set()
    offset = 0
    limit = 20
    consecutive_known_pages = 0

    while True:
        url = f"https://leetcode.com/api/submissions/?offset={offset}&limit={limit}"
        res = requests.get(url, headers=HEADERS, timeout=30)
        if res.status_code == 429:
            time.sleep(10)
            continue
        res.raise_for_status()

        data = res.json()
        submissions = data.get("submissions_dump", [])
        if not submissions:
            break

        new_files_on_page = 0
        for sub in submissions:
            if sub.get("status_display") != "Accepted":
                continue

            slug = sub["title_slug"]
            lang = sub["lang"]
            key = (slug, lang)
            if key in seen_this_run:
                continue
            seen_this_run.add(key)

            ext = EXT_MAP.get(lang, lang)
            prefix = num_map.get(slug, "0000")
            filepath = os.path.join("solutions", f"{prefix}-{slug}.{ext}")

            if not os.path.exists(filepath):
                with open(filepath, "w", encoding="utf-8") as f:
                    f.write(sub["code"].rstrip() + "\n")
                new_files_on_page += 1
                print(f"Saved {filepath}")

        if new_files_on_page == 0 and not FULL_BACKFILL:
            consecutive_known_pages += 1
            if consecutive_known_pages >= 2:
                break
        else:
            consecutive_known_pages = 0

        if not data.get("has_next"):
            break

        offset += limit
        time.sleep(3)

if __name__ == "__main__":
    sync()

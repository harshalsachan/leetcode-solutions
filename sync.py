import os
import time
from curl_cffi import requests

SESSION = os.environ["LEETCODE_SESSION"].strip()
CSRF = os.environ["CSRF_TOKEN"].strip()
FULL_BACKFILL = os.environ.get("FULL_BACKFILL", "false").lower() == "true"

EXT_MAP = {
    "python": "py",
    "python3": "py",
    "pythondata": "py",
    "cpp": "cpp",
    "c": "c",
    "java": "java",
    "javascript": "js",
    "typescript": "ts",
    "csharp": "cs",
    "golang": "go",
    "rust": "rs",
    "kotlin": "kt",
    "swift": "swift",
    "ruby": "rb",
    "scala": "scala",
    "php": "php",
    "dart": "dart",
    "bash": "sh",
    "elixir": "ex",
    "erlang": "erl",
    "racket": "rkt",
    "mysql": "sql",
    "mssql": "sql",
    "oraclesql": "sql",
    "postgresql": "sql",
}

HEADERS = {
    "Cookie": f"LEETCODE_SESSION={SESSION}; csrftoken={CSRF}",
    "x-csrftoken": CSRF,
    "Referer": "https://leetcode.com/submissions/",
    "Origin": "https://leetcode.com",
    "Accept": "application/json, text/plain, */*",
    "Accept-Language": "en-US,en;q=0.9",
}


def fetch_json(url):
    for attempt in range(4):
        res = requests.get(url, headers=HEADERS, impersonate="chrome", timeout=30)
        if res.status_code == 200:
            return res.json()
        if res.status_code == 429:
            time.sleep(10 * (attempt + 1))
            continue
        if res.status_code == 403:
            raise RuntimeError(
                "HTTP 403 Forbidden: LEETCODE_SESSION or CSRF_TOKEN is invalid or expired."
            )
        if res.status_code >= 500:
            time.sleep(5 * (attempt + 1))
            continue
        raise RuntimeError(f"Unexpected HTTP {res.status_code} for {url}")
    raise RuntimeError(f"Failed after 4 retries: {url}")


def get_problem_numbers():
    data = fetch_json("https://leetcode.com/api/problems/all/")
    mapping = {}
    for item in data.get("stat_status_pairs", []):
        stat = item["stat"]
        slug = stat["question__title_slug"]
        qid = str(stat["frontend_question_id"]).strip().zfill(4)
        mapping[slug] = qid
    return mapping


def sync():
    os.makedirs("solutions", exist_ok=True)
    num_map = get_problem_numbers()
    seen_this_run = set()
    offset = 0
    limit = 20
    consecutive_unchanged_pages = 0
    total_saved = 0

    while True:
        url = f"https://leetcode.com/api/submissions/?offset={offset}&limit={limit}"
        data = fetch_json(url)
        submissions = data.get("submissions_dump", [])
        if not submissions:
            break

        saved_on_page = 0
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
            new_code = sub["code"].rstrip() + "\n"

            existing_code = None
            if os.path.exists(filepath):
                with open(filepath, "r", encoding="utf-8") as f:
                    existing_code = f.read()

            if existing_code != new_code:
                with open(filepath, "w", encoding="utf-8") as f:
                    f.write(new_code)
                saved_on_page += 1
                total_saved += 1
                print(f"Saved {filepath}")

        if saved_on_page == 0 and not FULL_BACKFILL:
            consecutive_unchanged_pages += 1
            if consecutive_unchanged_pages >= 2:
                break
        else:
            consecutive_unchanged_pages = 0

        if not data.get("has_next"):
            break

        offset += limit
        time.sleep(2.5)

    print(f"Sync complete. Total files written/updated: {total_saved}")


if __name__ == "__main__":
    sync()
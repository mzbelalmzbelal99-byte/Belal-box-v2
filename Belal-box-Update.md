# Belal-box-Update — বেলাল বক্স ভি২ আপডেট গাইড (A থেকে Z)

> **এই ফাইল কী?** Belal Box v2 প্রজেক্টের সম্পূর্ণ আপডেট নথি — কীভাবে আপডেট করতে হয়, কী কী আপডেট হয়েছে,
> কোন কোন ফাইল কী করে, GitHub Action কীভাবে চলে আর ফোনে কীভাবে ইনস্টল করতে হয় — সব এখানে আছে।
>
> **সর্বশেষ হালনাগাদ:** ১ জানুয়ারি ২০২৭ · **সংস্করণ:** ২.৪.১ (version_code ১৭৫, stable চ্যানেল)

---

## ১. প্রজেক্ট পরিচিতি

| বিষয় | মান |
|---|---|
| GitHub রিপো | `https://github.com/mzbelalmzbelal99-byte/Belal-box-v2.git` |
| ডিফল্ট ব্রাঞ্চ | `main` |
| অ্যাপের নাম (release) | Belal Box v2 |
| অ্যাপের নাম (debug/CI) | Belal Box v2 Dev |
| প্যাকেজ আইডি (release) | `ai.belalv2` |
| প্যাকেজ আইডি (debug/CI) | `ai.beldev2` |
| প্যাকেজ আইডি (alpha) | `ai.belalpx` |
| বর্তমান ভার্সন | ২.৪.১ · version_code ১৭৫ |
| সর্বনিম্ন সমর্থিত ভার্সন | version_code ২ |
| স্বাক্ষর কীস্টোর (debug) | `app/debug.keystore` (পিন করা — প্রতিটি CI বিল্ড আগের উপর ইনস্টল হয়) |
| বিল্ড টুলচেইন | JDK ২১ · Go (agy_ide_bridge) · Gradle · Android NDK `27.1.12297006` |
| সাবমডিউল | `termux-am` (TermuxAm), `termux-terminal-emulator` (termux-app) — বিল্ডের আগে `--depth 1` দিয়ে আনতে হয় |

**গুরুত্বপূর্ণ:** debug আর release প্যাকেজ আইডি আলাদা (`ai.beldev2` vs `ai.belalv2`) — তাই CI-র debug APK ইনস্টল করলে
সাথে সাথে release অ্যাপের উপর ওভারলেট হয় না, আলাদা অ্যাপ হিসেবে বসে। ডেটা চাইলে পুরনো অ্যাপ থেকে ব্যাকআপ নিয়ে
নতুন অ্যাপে রিস্টোর করুন।

**ইন-অ্যাপ আপডেটের নিয়ম:**
- **release APK (`ai.belalv2`)** নিজে থেকেই `published.json` ফিড দেখে নতুন ভার্সন খোঁজে ও ডাউনলোড করে ইনস্টল করতে দেয়।
- **debug/dev APK (`ai.beldev2`)**-এ আপডেট চেক ইচ্ছাকৃতভাবে বন্ধ ("Update checks are off in debug builds.") —
  ডেভ বিল্ড রিলিজ APK-এর উপর ইনস্টল করা যায় না বলে। ডেভ বিল্ড আপডেট করতে নতুন debug APK ম্যানুয়ালি ইনস্টল করতে হয়।
- তাই ফোনের পুরনো APK-তে আপডেট আসতে হলে **`version.json`-এর `version_code` বাড়িয়ে পুশ করুন** (নিচের ধাপ ৭) —
  এতে `Build & Publish Release` চলবে, নতুন সাইনড release ও `published.json` ফিড প্রকাশ হবে; release অ্যাপের
  "আপডেট" পাতায় নতুন ভার্সন দেখা যাবে। শুধু কোড কমিট করলে ভার্সন নম্বর একই থাকে, তাই অ্যাপে "নতুন কী আছে" বা
  আপডেট কিছুই দেখায় না (আগের-day symptom: "কোনো আপডেট আসেনি")।

---

## ২. কোন ফাইল কী করে (কোথায় কী এডিট করবে)

| ফাইল/ফোল্ডার | কাজ |
|---|---|
| `version.json` | ভার্সনের সত্য: `version_code`, `version_name`, `changelog`, `min_supported_version_code`। **শুধু এখান থেকেই** ভার্সন বদলায় |
| `published.json` | পাবলিশ হওয়া ফিড: ভার্সন, changelog, প্রকাশিত APK-এর sha256 ও সাইজ। `scripts/publish_updates.py` বানায়, হাতে লেখা নয় |
| `CHANGELOG.md` | সব রিলিজের ইতিহাস, নতুন আগে। `scripts/changelog_history.py` version.json এর ইতিহাস থেকে বানায় — **হাতে এডিট নয়** |
| `app/` | অ্যাপের মূল Kotlin/সোর্স, আইকন, গাইড (`app/src/main/guide/app.md`), ম্যানিফেস্ট |
| `buildSrc/.../ReleaseConfig.kt` | ভার্সন পড়ার নিয়ম ও প্যাকেজ আইডি নীতি (হাতে এডিট নয়, নিয়ম বুঝতে) |
| `.github/workflows/build-apk.yml` | প্রতিটি কোড-পুশে CI debug APK বানায় ও Release-এ প্রকাশ করে |
| `.github/workflows/release.yml` | `version.json` বদলালে পূর্ণ সাইনড release (arm64/chroot/x86_64) বানায় |
| `.github/workflows/downloads.yml` | প্রতিদিন ডাউনলোড চার্ট আপডেট করে (`scripts/download_chart.py`) |
| `.github/workflows/contribution-triage.yml` | নতুন issue/PR ট্রায়াজ |
| `app-guide/README.md`, `user_docs/` | ব্যবহারকারীর গাইড; release workflow বিল্ডের কপি রিফ্রেশ করে |
| `AGENTS.md` | AI এজেন্টের নিয়ম — নতুন ফিচারের আগে multiplatform roadmap দেখা, generated asset না ছোঁয়া ইত্যাদি |
| `notes.md`, `todo_dump.txt` | প্রকল্প নোট ও বিলম্বিত ফিক্সের তালিকা |
| `Belal-box-Update.md` | এই নথিটিই — প্রতিবার আপডেটের পর হালনাগাদ করবে |

---

## ৩. আপডেট করার ধাপ — A থেকে Z (ধারাবাহিকভাবে)

### A. প্রস্তুতি
1. রিপো ক্লোন/পুল করুন:
   ```bash
   git clone https://github.com/mzbelalmzbelal99-byte/Belal-box-v2.git
   cd Belal-box-v2 && git pull origin main
   ```
2. নিশ্চিত করুন `main` ব্রাঞ্চে আছেন এবং কোনো অসমাপ্ত কাজ আগে থেকে যায়নি (`git status` পরিষ্কার)।

### B. কোড পরিবর্তন
3. প্রয়োজনীয় ফাইল এডিট করুন (`app/`, workflow, docs — উপরের টেবিল অনুযায়ী)।
4. **নতুন Settings রো যোগ করলে** সেটিকে search-এ ট্যাগ করুন (`SearchableSetting(...)`), নচেৎকরে বিল্ড ব্যর্থ হবে —
   `generateSettingsIndex` ভুল আর্গুমেন্টে বিল্ড থামিয়ে দেয় ও ফাইল-লাইন বলে।
5. **ইউজার-ফেসিং ওয়ার্কফ্লো বদলালে** `app/src/main/guide/app.md` ও সাথে হালনাগাদ করুন।
6. **Settings পাতা/সাবপেজ ঘোষণা বদলালে** `buildSrc/src/main/kotlin/ai/belalbox/guide/GuideWriter.kt` সাথে সামঞ্জস্য রাখুন।

### C. ভার্সন বাড়ানো (রিলিজ হলে অবশ্যই)
7. `version.json`-এ:
   - `version_code` এক ধাপ বাড়ান (১৭২ → ১৭৩);
   - `version_name` ঠিক রাখুন (`x.y.z` ফরম্যাট, stable-এ সাফিক্স নয়; নতুন ফিচার/ডিজাইন = minor বাড়ান, যেমন ২.৩.০ → ২.৪.০);
   - `changelog` তালিকায় নতুন পয়েন্ট সবার আগে যোগ করুন (বাংলা — "নতুন কী আছে" পাতায় এগুলোই দেখায়);
   - `min_supported_version_code` অপরিবর্তিত রাখুন যদি ডেটা-মাইগ্রেশন না থাকে।
8. নিয়ম ভাঙলে Gradle নিজে থেকে ত্রুটি দেখাবে (ভুল ফরম্যাট, এক কোডে দুই চ্যানেল, beta-র base version stable-এর চেয়ে ছোট হওয়া ইত্যাদি) — সেই ত্রুটি মিলিয়ে নিন।

### D. কমিট ও পুশ
9. পরিষ্কার কমিট দিন, উদাহরণস্বরূপ:
   ```bash
   git add -A && git commit -m "Release 2.3.0 (172): <সংক্ষিপ্ত বর্ণনা>"
   git push origin main
   ```
10. **কোড পুশ করলে** → `Build APK` workflow নিজে থেকে চলবে (শুধু code path ট্রিগার করে; `*.md`/docs পুশ করলে অপ্রয়োজনীয় বিল্ড চলে না)।
11. **`version.json` পুশ করলে** → `Build & Publish Release` workflow চলবে ও নতুন সাইনড release প্রকাশ হবে।

### E. বিল্ড মনিটর করা
12. Actions: `https://github.com/mzbelalmzbelal99-byte/Belal-box-v2/actions`
13. কমান্ড দিয়েও দেখা যায়:
    ```bash
    gh run list --workflow "Build APK" -L 5
    gh run watch <RUN_ID>
    gh run view <RUN_ID> --log-failed   # ব্যর্থ হলে কারণ
    ```
14. হাতে চালাতে চাইলে: `gh workflow run "Build APK" --ref main`

### F. APK নেওয়া
15. সফল বিল্ডের artifact:
    ```bash
    gh run download <RUN_ID> -n belal-box-v2-debug -D ./apk
    ```
16. অথবা Release পেজ থেকে: প্রতিটি `main` push-এর সফল বিল্ড
    `dev-YYYYMMDD-<sha>` নামে pre-release হিসেবে APK পায়। স্থায়ী রিলিজ (`v2.3.0` ইত্যাদি) `Build & Publish Release` থেকে আসে।
    রিলিজের APK গুলো: `BelalBox-v2.3.0.apk` (arm64), `BelalBox-v2.3.0-chroot.apk`, `BelalBox-v2.3.0-x86_64.apk` —
    `gh release download v2.3.0 -R mzbelalmzbelal99-byte/Belal-box-v2 -D ./release-apk` দিয়ে নামানো যায়।

### G. ফোনে ইনস্টল/আপডেট (ADB)
17. ডিভাইস যাচাই:
    ```bash
    adb devices        # ডিভাইস "device" অবস্থায় থাকতে হবে, "unauthorized"/"offline" হলে ফোনে Allow দিন
    ```
18. ইনস্টল (ডেটা অক্ষত থাকে, ওভার-ইনস্টল):
    ```bash
    adb install -r ./apk/belalBox-debug.apk          # debug/dev বিল্ড (ai.beldev2)
    adb install -r ./release-apk/BelalBox-v2.3.0.apk # সাইনড release (ai.belalv2)
    ```
    **Work profile / অন্য প্রোফাইল থাকলে:** `adb install` শুধু কারেন্ট (user 0) ইউজারে বসায়। অন্য প্রোফাইলে
    (যেমন Island/managed work profile — `pm list users`-এ দেখা যায়) একই APK বসাতে:
    ```bash
    adb shell pm list users
    adb shell pm install-existing --user 12 ai.beldev2   # 12 = work profile user id (নিজের ফোন অনুযায়ী বদলান)
    adb shell dumpsys package ai.beldev2 | grep -E "User 12:|versionCode=|versionName="
    ```
    একই প্যাকেজের APK সব প্রোফাইলে শেয়ার হয়, তাই user 0-এ নতুন ভার্সন ইনস্টল হলেই প্রোফাইলের পুরনো ইনস্টলও
    নতুন ভার্সন পায়; শুধু ওই প্রোফাইলে প্যাকেজটি আগে থেকে "installed" থাকতে হবে (`installed=true`)।
    release APK (`ai.belalv2`)-এর ক্ষেত্রেও একই কমান্ড (`ai.beldev2`-এর বদলে `ai.belalv2`)।
19. পুরনো প্যাকেজ থাকলে সরান:
    ```bash
    adb uninstall ai.beldev2      # debug
    adb uninstall ai.belalv2      # release
    ```
    ⚠️ আলাদা প্যাকেজ আইডিতে স্বাক্ষর-বৈষম্য হলে ইনস্টল ব্যর্থ হবে — তখন পুরনোটি আনইনস্টল করে নতুনটি বসান
    (আগে অ্যাপের ভেতরে ব্যাকআপ নিয়ে নিন)।
20. যাচাই:
    ```bash
    adb shell dumpsys package ai.beldev2 | grep -E "versionCode|versionName"
    adb shell monkey -p ai.beldev2 -c android.intent.category.LAUNCHER 1   # অ্যাপ খোলা
    ```

### H. কাজ শেষে
21. এই `Belal-box-Update.md` হালনাগাদ করুন (নতুন ভার্সন, নতুন কাজ, নতুন নিয়ম) এবং `git push` করুন।

---

## ৪. GitHub Actions — কোনটা কখন চলে

| Workflow | কখন চলে | ফলাফল |
|---|---|---|
| **Build APK** | `main`-এ কোড পুশ (`app/**`, `gradle*`, `buildSrc/**`, `termux-*`, workflow নিজে) বা হাতে চালানো | Artifact `belal-box-v2-debug`; `main` push-হলে সাথে সাথে `dev-YYYYMMDD-<sha>` pre-release |
| **Build & Publish Release** | `version.json` পুশ বা হাতে চালানো | সাইনড APK (arm64 / chroot / x86_64), update feed, changelog, app guide প্রকাশ |
| **Update README download chart** | প্রতিদিন ০২:২৩ UTC অথবা chart script পুশ | `downloads.svg`, `history.json` হালনাগাদ |
| **Contribution triage** | নতুন issue/PR | ট্রায়াজ লেবেল |

**নিয়ম:** একই ref-এ নতুন push হলে পুরনো চলমান বিল্ড ক্যানসেল হয় (concurrency group `build-apk-<ref>`)।
`permissions: contents: write` থাকে তাই release প্রকাশ সম্ভব।

---

## ৫. যা যা আপডেট হয়েছে (git ইতিহাস অনুযায়ী)

**২.৪.১ (১৭৫) — ১ জানুয়ারি ২০২৭ — চ্যাট পারফরম্যান্স ও পুরনো ব্র্যান্ডিং পুনরুদ্ধার (stable release):**
- **পুরনো লঞ্চার ও স্প্ল্যাশ লোগো ফেরত:** `ic_launcher_fg.png`, `splash_logo.png`, `splash_wordmark.png`, `ic_launcher_background.xml` (গ্রাফাইট রেডিয়াল গ্রেডিয়েন্ট), `ic_launcher_foreground.xml` (bitmap wrapper), `splash_background.xml`, `splash_colors.xml` (`#111217`), `themes.xml` ও `AppIconImage.kt` — ২.৪.০-এর আগের ব্র্যান্ডিং হুবহু ফিরিয়ে আনা হয়েছে; Belal Aurora UI ডিজাইন অক্ষত
- **চ্যাট ওয়ালপেপার ফাস্ট পাথ:** `theme/ThemeExtras.kt`-এ লাইভ গ্লাস/ব্লার বন্ধ থাকলে (`LocalChatPage.current == null`, ডিফল্ট) ওয়ালপেপার এখন `PageWallpaperCache`-এ ব্যাকগ্রাউন্ড থ্রেডে একবার `ImageBitmap` হিসেবে তৈরি হয়; প্রতি ফ্রেমে শুধু সেই ছবি কপি হয় — আগের পূর্ণ-স্ক্রিন `graphicsLayer` রেকর্ড + `saveLayer` পথ আর চলে না
- **৩২dp ফেড স্ট্রিপ ক্যাশ:** চ্যাটের নিচের ট্রানজিশন অংশের জন্য আলাদা অফস্ক্রিন `saveLayer` প্রতি ফ্রেমে না করে একবার ছোট স্ট্রিপ বিটম্যাপে তৈরি হয়; নিচের বার-এর পেছনের রো ক্লিপ করা হয়
- **স্ট্রিমিং পেসিং:** `ChatScreen.kt`-এর `pacedMessages` এখন একই স্ট্রিমিং শেষ মেসেজের আপডেট ৮০ms অন্তর দেয় (স্ক্রিনের বাইরে থাকলে ২৫০ms; শেষ/নতুন/ছোট হওয়া তালিকা সঙ্গে সঙ্গে) — টোকেন আসা মাত্র পুরো চ্যাট রিকম্পোজিশন বন্ধ, রিভিল অ্যানিমেশন মসৃণ থাকে
- **কম্পোজার:** `ComposerEditor.kt`-এ প্লেসহোল্ডারের খালি/অখালি অবস্থা `derivedStateOf`-এ — কী প্রেসে ডেকোরেটর অপ্রয়োজনীয় রিকম্পোজিশন কমে
- যাচাই: Build APK ও Release সবুজ; `adb install -r` ইন-প্লেস আপগ্রেড, versionCode ১৭৫, লঞ্চার/স্প্ল্যাশ লোগো, চ্যাট টাইপিং ও স্ক্রলিং পরীক্ষিত
- **রিলিজ:** `version.json` → `version_code 175`, `version_name 2.4.1`; `Belal-box-Update.md` হালনাগাদ

**২.৪.০ (১৭৪) — ১ জানুয়ারি ২০২৭ — Belal Aurora সম্পূর্ণ ভিজ্যুয়াল রিডিজাইন (stable release):**
- **নতুন ডিজাইন সিস্টেম:** `theme/BelalDesign.kt` — কিউরেটেড ব্র্যান্ড প্যালেট (`BelalPalette`, লাইট/ডার্ক, অ্যাকসেন্ট টিন্টিং, pure-black সাপোর্ট), শেপ স্কেল (`BelalShapes`, `BelalMaterialShapes`) ও নতুন টাইপোগ্রাফি স্কেল (`theme/Type.kt`)। Monet চালু থাকলে ডাইনামিক রঙই থাকে, বাকি সব (শেপ, আইকন, টাইপোগ্রাফি) নতুন ডিজাইন অনুসরণ করে।
- **কাস্টম আইকন প্যাক:** `ui/components/BelalIcons.kt` — ৪০+ আউটলাইন ভেক্টর আইকন (২৪dp গ্রিড, রাউন্ড ক্যাপ); চ্যাট হেডার, কম্পোজার, হিস্ট্রি ড্রয়ার ও সেটিংসে ব্যবহৃত।
- **নতুন উপাদান:** স্কয়ার্কল হেডার বাটন ও টোনাল ফিল (`ChatCircleButton`), হালকা আউটলাইনড কম্পোজার প্যানেল (`ComposerEditor`), গোলাকার মডেল পিল ও স্কয়ার্কল সেন্ড বাটন (`ComposerActions`), প্রাইমারি→টারশিয়ারি ইউজার বাবল (`MessageBubble`), স্পার্ক হিরো সহ ওয়েলকাম স্ক্রিন (`ChatScreen`)।
- **হিস্ট্রি ড্রয়ার:** ব্র্যান্ডেড হেডার (স্পার্ক মার্ক + ভার্সন পিল), ২০dp কার্ড, নতুন শর্টকাট টাইল ও ড্রয়ার ডক (`HistoryChrome`)।
- **সেটিংস:** ২০dp কর্নার + বর্ডারের কার্ড, নতুন গ্রুপ লেবেল, রঙিন টাইল সহ বড় রো, নতুন অ্যাকসেন্ট সেট, নতুন `ThemeCard` (`SettingsCards`, `SettingsRows`, `SettingsHome`, `ThemeCard`)।
- **ব্র্যান্ডিং:** নতুন ভেক্টর অ্যাপ আইকন — ইন্ডিগো গ্রেডিয়েন্ট ব্যাকগ্রাউন্ড + পোরসেলিন টাইলে ইন্ডিগো→আকুয়া স্পার্ক (`ic_launcher_background.xml`, `ic_launcher_foreground.xml`); নতুন স্প্ল্যাশ ব্যাকগ্রাউন্ড ও থিম (`splash_colors.xml`, `splash_background.xml`, `themes.xml`); `AppIconImage` এখন সরাসরি ভেক্টর foreground আঁকে।
- **পারফরম্যান্স:** ব্লার/গ্লাস ডিফল্ট বন্ধই আছে; নতুন অ্যানিমেশন বা প্রতি-ড্র অ্যালোকেশন নেই।
- যাচাই: Build APK সবুজ, `adb install -r` ইন-প্লেস আপগ্রেড, versionCode ১৭৪, নতুন হোম/চ্যাট/সেটিংস স্ক্রিনশট যাচাই।

**২.৩.১ (১৭৩) — ১ জানুয়ারি ২০২৭ — পারফরম্যান্স, REA, মিনি অ্যাপ ও ভাষা স্টোর ফিক্স (stable release):**
- **পারফরম্যান্স (চ্যাট ও অ্যাপ ওপেন):** লাইভ গ্লাস/ব্লার (`RenderEffect` ভিত্তিক) এখন ডিফল্টভাবে বন্ধ — পুরনো অটো-সেট `chat_effects` একবার মাইগ্রেট হয়; Settings → Appearance → Glass & motion থেকে ইচ্ছেমতো চালু করা যায় (`chat_effects_chosen` দিয়ে ইউজারের স্পষ্ট পছন্দ সংরক্ষিত থাকে)
- **স্টার্টআপ:** `MainActivity.prepareMain` ও `BelalBoxApplication.startBackgroundFeatures`-এর সেকেন্ডারি কাজ (IDE daemon, Browser/Notes/Explorer, Local Bridge, Jarvis/Team/Overlay, Pet ও Mini-app ক্যাটালগ, update worker, ADB/Shizuku, chroot check) প্রথম ফ্রেমের পরে ২৫০–৩৫০ms বিলম্বে শুরু হয় — কোল্ড স্টার্টে মেইন থ্রেড ব্লক কমে
- **ড্র পাস অ্যালোকেশন:** `AgentToolCallCard` ও `ThinkingAccordion`-এর অ্যাকসেন্ট রেল ব্রাশ `remember`-এ ক্যাশড; `ThinkingAccordion` ফেড ও `WorkTimeline` শিমার `drawWithCache`-এ স্থানান্তরিত; `MessageBubble`-এর ইউজার বাবল গ্রেডিয়েন্ট/রিম ব্রাশ ক্যাশড — প্রতি ফ্রেমে নতুন `Brush` তৈরি বন্ধ
- **REA:** ডিফল্ট সোর্স `mzbelalmzbelal99-byte/belalbox_plugins@main`-এ `rea/skills/rea/scripts/files.json` সহ সব ফাইল প্রকাশিত ও যাচাইকৃত (`belalbox-rea` ফোল্ডার, `rea-setup.sh` লিংক) — "পাওয়া যায়নি" এরর ও আংশিক সেটআপ ফিক্স
- **মিনি অ্যাপ:** পুরনো সাইনড ক্যাটালগ অ্যাপের জন্য `window.AntiGem` অ্যালিয়াস (পেজ ও ওয়ার্কার SDK) এবং `/_antigem/` → `/_belalbox/` রুট ম্যাপিং — সাইনড প্যাকেজ অপরিবর্তিত রেখে পুরনো অ্যাপ চলে
- **ভাষা স্টোর:** রিপোর রুটে `index.json` (`belalbox-language-index`) ও `languages/bn/bn.json` প্রকাশ — Language পেজে কমিউনিটি বাংলা প্যাক দেখা যায় ও ইনস্টল হয়; "not published" এরর আর নেই
- **প্লাগইন/পেট/Android Dev:** `belalbox_plugins` (`belalbox-plugins.json`, community plugins, `android-dev` স্ক্রিপ্ট), `belalbox_pets` (`belalbox-pet-index`, dist zip) ও `belalbox_mini_apps` (`belalbox-mini-apps.json`) ডিফল্ট সোর্স যাচাইকৃত
- **রিলিজ:** `version.json` → `version_code 173`, `version_name 2.3.1`; `Belal-box-Update.md` হালনাগাদ

**২.৩.০ (১৭২) — ১ জানুয়ারি ২০২৭ — নতুন চ্যাট ও অন-বোর্ডিং ডিজাইন (stable release):**
- **টুল কার্ড ও টাইমলাইন:** অবস্থা-ভিত্তিক রঙিন আইকন ব্যাজ (Pending/Running/Failed/Terminated/Rejected), সূক্ষ্ম বর্ডার ও ওয়াশ, এক্সপ্যান্ডেড আউটপুট প্যানেলে দৃশ্যমান গ্রেডিয়েন্ট অ্যাকসেন্ট রেল (`drawBehind`), রেলের সাথে ২৪dp ব্যাজের নিখুঁত সারিবদ্ধতা, monospace `tnum` ডিউরেশন ও `exit` ব্যাজ, কমান্ড/ফাইল অ্যাকশনে টিন্টেড পিল ও ডিভাইডার
- **চিন্তা (Thinking) ও স্টেপ গ্রুপ:** থিম-সচেতন ভায়োলেট ওয়াশ (`remember(accentAlt)`), সূক্ষ্ম বর্ডার, এক্সপ্যান্ডেড চিন্তায় গ্রেডিয়েন্ট রেল; `StepGroupPill`-এ পিল ব্যাকগ্রাউন্ড, অবস্থা-ভিত্তিক বর্ডার ও লোকালাইজড `running`/`thinking` টেক্সট
- **টুল আউটপুট:** `ToolOutputDialog` এখন `editorBg`/`terminalBg` luminance অনুযায়ী থিম-সচেতন (`Color.White` হার্ডকোড বাদ) — লাইট/ডার্ক দুই থিমেই স্পষ্ট কন্ট্রাস্ট; ডিফ/লাইন-নাম্বার গাটার থিম পরিবর্তনে আপডেট হয়; "Show all" ও "Open full output" পিল বাটন ও ডিভাইডার
- **কম্পোজার, কোড ব্লক, মেসেজ বাবল:** উজ্জ্বল গ্রেডিয়েন্ট রিম ও রেকর্ডিং/ক্যানসেলিং হাইলাইট, মডেল/কোটা ক্যাপসুল, `34.dp` সেন্ড/মাইক বাটন, `CodeBlock` হেডারে কনসিস্টেন্ট কনট্রাস্ট ও হাইট, ইউজার বাবলে উন্নত গ্রেডিয়েন্ট বর্ডার, টাইপিং ইন্ডিকেটরে পালসিং ডট, অ্যাটাচমেন্ট কার্ডে সূক্ষ্ম বর্ডার
- **অন-বোর্ডিং:** Welcome ফিচার কার্ড ও লোগো রিম, `SetupCard`-এ সূক্ষ্ম বর্ডার, সমাপ্তি (Done) সারাংশে রঙিন চিপ আইকন ও পরিষ্কার ডিভাইডার
- **ভার্সন/রিলিজ:** `version.json` → `version_code 172`, `version_name 2.3.0`; পুশে `Build APK` (debug 2.3.0) ও `Build & Publish Release` (সাইনড `BelalBox-v2.3.0*.apk`, `published.json` ফিড) দুটোই চলে
- **নোট:** debug/dev বিল্ডে (`ai.beldev2`) ইন-অ্যাপ আপডেট চেক বন্ধ; ফোনের পুরনো রিলিজ অ্যাপ (`ai.belalv2`) আপডেট পেতে `published.json` ফিডে নতুন ভার্সন প্রকাশিত হওয়াই যথেষ্ট

**১ জানুয়ারি ২০২৭ — চ্যাট UI, টুল কার্ড, চিন্তা (Thinking), কম্পোজার ও অন-বোর্ডিং আপগ্রেড + বাগ ফিক্স:
- **টুল কার্ড (`AgentToolCallCard.kt`, `WorkTimeline.kt`):**
  - বাগ ফিক্স: এক্সপ্যান্ড করা আউটপুট প্যানেলের বাম পাশের অ্যাকসেন্ট রেল `fillMaxHeight()` থাকার কারণে unbounded `Row`-তে `0dp` হয়ে অদৃশ্য থাকত — এখন `drawBehind` দিয়ে প্যানেলের পূর্ণ উচ্চতায় স্মুথ গ্রেডিয়েন্ট রেল আঁকা হয়
  - `workConnector` ভার্টিক্যাল রেল এখন ২৪dp ইনসেট ব্যাজের ঠিক কেন্দ্রে (`16.dp`) মিলে যায়
  - পেন্ডিং অ্যাপ্রুভাল, ফেইলড, টার্মিনেটেড, রিজেক্টেড ও রানিং — প্রতিটি অবস্থার জন্য রঙিন আইকন ব্যাজ, সূক্ষ্ম বর্ডার ও ওয়াশ; ডিউরেশন ও `exit` কোড ব্যাজে tabular numerals (`tnum`) ও monospace স্টাইল
  - কমান্ড ও ফাইল পাথে কার্ডের নিজস্ব অ্যাকসেন্ট কালার, কমান্ড/ওপেন অ্যাকশন বাটনে টিন্টেড পিল ব্যাকগ্রাউন্ড ও ডিভাইডার
- **চিন্তা (Thinking) ও স্টেপ গ্রুপ (`ThinkingAccordion.kt`, `StepGroupPill.kt`):**
  - বাগ ফিক্স: `ThinkingAccordion`-এর `wash` গ্রেডিয়েন্ট এখন `AppColors.accentAlt` key করা, ফলে থিম বদলালে সাথে সাথে আপডেট হয়
  - চিন্তা হেডারে সূক্ষ্ম বর্ডার, এক্সপ্যান্ড করা চিন্তার পাশে গ্রেডিয়েন্ট ভার্টিক্যাল অ্যাকসেন্ট রেল
  - `StepGroupPill`-এ পিল ব্যাকগ্রাউন্ড, স্টেট-ভিত্তিক বর্ডার (live/failed/idle), ইনসেট ২৪dp ব্যাজ ও লোকালাইজড `running`/`thinking` টেক্সট
- **টুল আউটপুট ও ডায়ালগ (`ToolOutputText.kt`, `ToolOutputDialog.kt`):**
  - বাগ ফিক্স: `ToolOutputDialog`-এ হার্ডকোডেড `Color.White` সরিয়ে `dialogBg`/`outputBg` luminance-ভিত্তিক থিম-সচেতন রঙ ব্যবহার করা হয়েছে — লাইট ও ডার্ক দুই থিমেই স্পষ্ট কন্ট্রাস্ট
  - `ToolOutputText`-এ ডিফ/রিড লাইন-নাম্বার গাটারের রঙ এখন থিম বদলালে আপডেট হয়; "Show all" ও "Open full output" অ্যাকশনে পিল বাটন ও ডিভাইডার
- **চ্যাট বক্স/কম্পোজার, কোড ব্লক ও মেসেজ বাবল (`ComposerEditor.kt`, `ComposerActions.kt`, `CodeBlock.kt`, `MessageBubble.kt`):**
  - কম্পোজারে উজ্জ্বলতর গ্রেডিয়েন্ট রিম, ভয়েস রেকর্ডিং/ক্যানসেলিং-এ পরিষ্কার রিম হাইলাইট ও এক্সপ্যান্ড বাটনে টিন্টেড পিল ব্যাকগ্রাউন্ড
  - মডেল/কোটা লেবেলে ক্যাপসুল ব্যাকগ্রাউন্ড ও কোটা পার্সেন্টেজ ব্যাজ; সেন্ড/মাইক অ্যাকশন বাটন আরও স্পষ্ট (`34.dp`, subtle border)
  - `CodeBlock` হেডার আইকনে কনসিস্টেন্ট কনট্রাস্ট ও হাইট
  - ইউজার মেসেজ বাবলে উজ্জ্বলতর গ্রেডিয়েন্ট বর্ডার ও টাইপিং ইন্ডিকেটরে পালসিং গ্রেডিয়েন্ট ডট; অ্যাটাচমেন্ট কার্ডে সূক্ষ্ম বর্ডার
- **অন-বোর্ডিং (`OnboardingSteps.kt`, `SetupArtwork.kt`):**
  - Welcome ফিচার কার্ডে সফট কন্টেইনার ব্যাকগ্রাউন্ড, সূক্ষ্ম বর্ডার ও রঙিন আইকন ব্যাজ; লোগো আইকনে সূক্ষ্ম প্রাইমারি রিম

**৩১ ডিসেম্বর ২০২৬ — ফার্স্ট-লঞ্চ ক্র্যাশ ফিক্স:**
- **সমস্যা:** নতুন ইনস্টলে অন-বোর্ডিং (Welcome) স্ক্রিনে অ্যাপ ক্র্যাশ করত — `java.lang.IllegalArgumentException: Only VectorDrawables and rasterized asset types are supported ex. PNG, JPG, WEBP`
- **কারণ:** `AppIconImage` আইকনের foreground হিসেবে `ic_launcher_foreground` লোড করত, যেটি আসলে `<bitmap>` র‍্যাপার XML (শুধু adaptive-icon-এর জন্য)। Compose-এর `painterResource` non-vector/non-raster রিসোর্স পারে না
- **সমাধান:** `AppIconImage.kt` এ সরাসরি PNG `ic_launcher_fg` লোড করা হয়েছে — অ্যাপ এখন প্রথম লঞ্চেই খোলে
- যাচাই: `res/`-এ আর কোনো `<bitmap>`/non-vector drawable Compose-এ ব্যবহৃত হয় না

**২.২.০ (১৭১) — বর্তমান স্থিতি (২৭ ডিসেম্বর ২০২৬):**
- সম্পূর্ণ রিব্র্যান্ড: রিপো, কোড, ডকুমেন্টেশন ও ইন্টারফেস থেকে পুরনো নাম সরিয়ে শুধু **Belal Box v2**
- নতুন প্যাকেজ আইডি `ai.belalv2`; নতুন রিলিজ সাইনিং কীস্টোর
- নেটক্যাপ ও Termux:X11 companion এখন এই রিপোর নিজস্ব রিলিজ থেকে; প্লাগইন/পেট/মিনিঅ্যাপ স্টোরের নিজস্ব মিরর
- নতুন বাংলা README, সব বাগ ফিক্স ও ডকুমেন্টেশন হালনাগাদ

**২.১.০ (১৭০):** চ্যাট রিডিজাইন, Settings রিডিজাইন, সম্পূর্ণ বাংলা প্যাক; বাটোম নেভিগেশন, টুল কার্ড রঙ, প্রতি-রো বর্ণনা।

**২.০.৯ সহ আগের ধারা:** ইন-অ্যাপ আপডেট, সাইনড রিলিজ পাইপলাইন ও দ্রুত CI; প্রতিটি `main` বিল্ড ডাউনলোডযোগ্য pre-release;
পিন করা debug keystore (সব CI বিল্ড একই স্বাক্ষরে ওভার-ইনস্টল হয়); NDK পিনিং ও SDK প্রোব দিয়ে CI দ্রুততর।

**CI/পাইপলাইন আপডেট:** `build-apk.yml` (path ফিল্টার, artifact + auto pre-release), `release.yml` (feed টেস্টসহ),
`downloads.yml`, সাবমডিউল `--depth 1` ফেচ।

---

## ৬. সমস্যা ও সমাধান

| সমস্যা | সমাধান |
|---|---|
| `git clone` মাঝপথে বন্ধ (`RPC failed`, `early EOF`) | `git config --global http.version HTTP/1.1` দিন, `--depth 50` দিয়ে আবার চেষ্টা করুন; আংশিক ক্লোন মুছে নতুন করে নিন |
| Actions বিল্ড ফেল | `gh run view <ID> --log-failed` দেখুন — সাধারণত NDK/সাবমডিউল/`generateSettingsIndex` ট্যাগ ত্রুটি |
| Artifact পাওয়া যাচ্ছে না | `gh run download <ID> -n belal-box-v2-debug`; artifact retention মেয়াদ পার হলে বিল্ডটি আবার চালান |
| ইনস্টলে `INSTALL_FAILED_UPDATE_INCOMPATIBLE` | পুরনো অ্যাপ আনইনস্টল করে নতুন ইনস্টল (আগে ব্যাকআপ) |
| ADB ডিভাইস দেখাচ্ছে না | কেবল একটু সময় দিন — কাজ অসমাপ্ত থাকলে ঠিক সেখান থেকে আবার শুরু করুন; `adb kill-server && adb start-server && adb devices` |
| নেটওয়ার্কে কাজ থেমে গেছে | **যেখানে থেমেছিল সেখান থেকেই** শুরু করুন: `git status` → অসমাপ্ত ধাপ চেনুন → সেটি পুনরায় করুন। আগের ধাপ ইতিমধ্যে সফল হলে আবার করবেন না |
| workflow_dispatch-এ release প্রকাশ হয় না | স্বাভাবিক — release শুধু `main` push-এ (বা release workflow) হয়; artifact থেকে APK নিন |
| ইনস্টল করেও অ্যাপে "কোনো আপডেট আসেনি" / "একই ভার্সন" দেখায় | `version.json`-এর `version_code` বাড়ানো হয়নি, তাই অ্যাপের কাছে নতুন কিছু নেই। কোড + `version.json` একসাথে পুশ করুন → Release workflow নতুন ভার্সন ও `published.json` প্রকাশ করবে। 또한 debug বিল্ডে (`ai.beldev2`) আপডেট চেক বন্ধ — release বিল্ড (`ai.belalv2`) লাগবে |
| Work profile-এ পুরনো APK আপডেট হয় না | `adb install` শুধু user 0-এ বসে; `adb shell pm install-existing --user <work-profile-id> <package>` চালান, তারপর `dumpsys package` দিয়ে `User <id>: ... installed=true` ও versionCode যাচাই করুন |

---

## ৭. আপডেটের আগে ও পরে চেকলিস্ট

**আগে:**
- [ ] `git pull origin main` — লোকাল সবসময় আপডেটেড
- [ ] কোনো generated ফাইল (CHANGELOG, published.json, গাইড ইনডেক্স) হাতে এডিট হয়নি
- [ ] Settings নতুন রো হলে `SearchableSetting` ট্যাগ ও সঠিক `L.…` টেক্সট
- [ ] `version.json` নিয়ম মেনেছে (code +১, ফরম্যাট ঠিক, changelog নতুন পয়েন্ট আগে)

**পরে:**
- [ ] Actions সবুজ (Build APK / Release)
- [ ] APK artifact/release থেকে নেওয়া হয়েছে
- [ ] `adb install -r` সফল; `dumpsys`-এ নতুন versionCode দেখা যাচ্ছে
- [ ] অ্যাপ খুলে চেক — চ্যাট, Settings, টার্মিনাল চলছে
- [ ] এই ফাইল (`Belal-box-Update.md`) হালনাগাদ করে পুশ করা হয়েছে

---

## ৮. সংক্ষিপ্ত কমান্ড রেফারেন্স

```bash
# সবসময় একবারে
git clone https://github.com/mzbelalmzbelal99-byte/Belal-box-v2.git
cd Belal-box-v2

# আপডেট চক্র
git pull origin main
# ...এডিট...
git add -A && git commit -m "..." && git push origin main

# বিল্ড
gh workflow run "Build APK" --ref main
gh run list --workflow "Build APK" -L 3
gh run watch <RUN_ID>
gh run download <RUN_ID> -n belal-box-v2-debug -D ./apk

# ইনস্টল
adb devices
adb install -r ./apk/*.apk
adb shell dumpsys package ai.beldev2 | grep versionName
```

*এই নথি Belal Box v2 প্রজেক্টের অংশ। প্রতিটি আপডেটের সাথে সাথে এটি হালনাগাদ রাখুন।*

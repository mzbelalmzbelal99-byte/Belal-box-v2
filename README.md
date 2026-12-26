<div align="center">

<img src="docs/readme/icon.png" alt="Belal Box v2 app icon" width="112">

# Belal Box v2

*A full coding environment, light enough to carry in your pocket.*

**An AI coding workspace for Android: Antigravity, Claude Code, OpenCode, Codex and DeepSeek Harness agents, a real Linux terminal, a code editor and a browser the agent can control, all in one app.**

[![Kotlin](https://img.shields.io/badge/Kotlin-Jetpack%20Compose-7F52FF?style=flat-square&logo=kotlin&logoColor=white)](https://developer.android.com/jetpack/compose)
[![Go](https://img.shields.io/badge/Bridge-Go-00ADD8?style=flat-square&logo=go&logoColor=white)](https://go.dev)
[![License](https://img.shields.io/badge/License-GPLv3-blue?style=flat-square)](LICENSE)
[![Releases](https://img.shields.io/github/v/release/mzbelalmzbelal99-byte/Belal-box-v2?style=flat-square&label=Download)](https://github.com/mzbelalmzbelal99-byte/Belal-box-v2/releases)
[![Total GitHub release downloads](https://img.shields.io/github/downloads/mzbelalmzbelal99-byte/Belal-box-v2/total?style=flat-square&label=Downloads&color=blue)](#github-downloads)

[Download](https://github.com/mzbelalmzbelal99-byte/Belal-box-v2/releases) · [App guide](app-guide/README.md) · [Agent Environment](docs/agent-environment.md) · [Changelog](CHANGELOG.md) · [Plugin SDK](extension_docs/README.md)

<br>

<img src="docs/readme/hero.webp" alt="Belal Box v2 on a phone: code editor, live browser preview, Claude Code chat, Linux terminal and model picker" width="100%">

</div>

---

> **About the UI**
>
> This build keeps the upstream layout while the branding, icons and launcher art are replaced with Belal Box v2’s own.

AI contributors working on the redesign should update the [progress tracker](docs/eta_ui_guide/PROGRESS.md) after each phase and follow the [phone testing workflow](docs/eta_ui_guide/README.md#ai-workflow-and-phone-testing) before moving on.

## See it in action

<div align="center">

A full tour on a real phone: launch, chats, settings and themes, then Claude Code builds an animated solar system from one prompt, and it runs in the app's own terminal and browser. Real recording, sped up.

<video src="https://github.com/user-attachments/assets/821731b9-9713-4988-b358-09dc62aef006" width="360" controls autoplay loop muted playsinline></video>

</div>

---

## Screenshots

<table>
  <tr>
    <td colspan="4" align="center"><b>🤖 Agents that actually code</b></td>
  </tr>
  <tr>
    <td align="center" width="25%"><img src="docs/readme/screens/agent_picker.webp" alt="Pick Antigravity, Claude Code, OpenCode or Codex" width="200"><br><sub>Pick your agent</sub></td>
    <td align="center" width="25%"><img src="docs/readme/screens/chat_agent_working.webp" alt="Claude Code working: thinking, to-do list and file edits" width="200"><br><sub>Thinking, to-dos and live edits</sub></td>
    <td align="center" width="25%"><img src="docs/readme/screens/chat_agent_summary.webp" alt="Claude Code summary with token stats" width="200"><br><sub>Tool cards and token stats</sub></td>
    <td align="center" width="25%"><img src="docs/readme/screens/model_picker_usage.webp" alt="Model picker with 5-hour and weekly plan usage" width="200"><br><sub>Models and plan usage</sub></td>
  </tr>
  <tr>
    <td colspan="4" align="center"><b>🛠️ Build, run and preview on the phone</b></td>
  </tr>
  <tr>
    <td align="center"><img src="docs/readme/screens/code_editor.webp" alt="Code editor with tabs and syntax highlighting" width="200"><br><sub>Code editor</sub></td>
    <td align="center"><img src="docs/readme/screens/terminal_fastfetch.webp" alt="Linux terminal running fastfetch and a web server" width="200"><br><sub>Real Linux terminal</sub></td>
    <td align="center"><img src="docs/readme/screens/browser_live_preview.webp" alt="Built-in browser previewing the app the agent built" width="200"><br><sub>Live preview in the browser</sub></td>
    <td align="center"><img src="docs/readme/screens/solar_system.webp" alt="Animated solar system the agent built from one prompt" width="200"><br><sub>Built from one prompt</sub></td>
  </tr>
  <tr>
    <td colspan="4" align="center"><b>⚙️ Make it yours</b></td>
  </tr>
  <tr>
    <td align="center"><img src="docs/readme/screens/themes_light.webp" alt="Theme gallery with light and dark themes" width="200"><br><sub>Light and dark themes</sub></td>
    <td align="center"><img src="docs/readme/screens/settings.webp" alt="Settings" width="200"><br><sub>Settings</sub></td>
    <td align="center"><img src="docs/readme/screens/mcp_presets.webp" alt="One-tap MCP server presets" width="200"><br><sub>One-tap MCP servers</sub></td>
    <td align="center"><img src="docs/readme/screens/jarvis_settings.webp" alt="Jarvis voice assistant settings" width="200"><br><sub>Jarvis voice assistant</sub></td>
  </tr>
</table>

---

## What you get

**Looking for a setting or trying to do something in Belal Box v2?** Open the [built-in app guide](app-guide/README.md) or ask `/belal` in chat. The repository includes the same Markdown the app uses for exact Settings paths, shortcuts and troubleshooting. Choose the guide for your release channel.

### Five coding agents

Each one is the real CLI of its maker, running in the app's Linux environment. The app reads their structured output, so replies, approvals, questions, subagents and diffs show up as a proper chat, not terminal text. Turn on any of them in **Settings → Agents**.

| Agent | In short |
| :--- | :--- |
| **Antigravity** | Google's `agy` CLI on your Google plan: live quota, security presets and cloud agents. |
| **Claude Code** | Anthropic's `claude` CLI: your Claude plan or Console account, or OpenRouter, Kimi, DeepSeek and GLM with your own key. |
| **OpenCode** | The open-source agent: 200+ providers, local models with Ollama or LM Studio, and free models with no account. |
| **Codex** | OpenAI's `codex` CLI with your ChatGPT account: plan mode, `/review` and queued messages. |
| **DeepSeek Harness** | DeepSeek's `dsh`: 24 built-in providers or your own OpenAI, Anthropic or Gemini endpoint. In the normal (arm64) app for now. |

- **Bring your own models**: use other providers, local models and free models with your own keys.
- **On-device models**: chat offline with a model that runs on the phone's GPU.

### Chat and voice

- **Chat**: streaming replies, tool cards with diffs, approvals, plan mode, subagents, images, costs and slash commands.
- **Jarvis**: use the whole app by voice and hand over long tasks, even with the screen off.
- **Teams**: AI members you work with like colleagues, each with a role, a memory and their own agent.
- **Global context** and **agent memory**: standing instructions and memory shared by every agent.

### Build on the phone

- **Linux terminal**: Termux packages with `pkg`, Python, Node, Git and Go. No root and no proot.
- **Code editor and Git**: a touch-friendly editor, diffs, commit, pull and push, plus GitHub sign-in.
- **Browser**: preview your site, let the agent click around, or drive it with Playwright and Puppeteer.
- **Build Android apps**: Kotlin / Compose, Flutter and React Native, built on the phone.
- **Ubuntu chroot**: on rooted phones, a real Ubuntu with `apt`, `glibc` and `sudo` at full speed.
- **Linux desktop**: XFCE or LXQt and Linux GUI apps through Termux:X11.
- **Checkpoints**: a hidden copy of the project before every message, to undo what an agent did.

### Tools for your agents

- **Built-in MCP servers**: one tap gives every agent the browser, the terminal, your phone, your notes, themes, pets and more.
- **Plugins** and **skills**: add tools and know-how to the agents, from a ZIP or a GitHub repository ([Plugin SDK](extension_docs/README.md)).
- **Mini apps**: small apps that run like real Android apps, from the store or built by an agent.
- **Reverse engineering**: REA lets agents unpack APKs and dig into Flutter, React Native and native code.
- **Android automation**: agents tap, type and read the phone, or use apps on a hidden virtual screen (beta).
- **Network Interceptor**: see, edit and replay what the apps on your phone send, and let agents read the traffic.

### Your phone, your way

- **Themes**: light, dark and custom themes, with drawn wallpapers or your own picture.
- **Pets**: Gemmy and friends show which chats need you, even over other apps, with more in the Pet Store.
- **Floating chat**: chat and keep notes on top of any other app.
- **Home screen**: widgets for chats and scripts, any chat as an icon, and your files in other apps.
- **Private Space**: passwords, API keys and 2FA codes, encrypted and out of reach of the agents.
- **Your language**: languages made by the community, or let an agent translate the app.
- **Notes and files**: notes, to-dos and a file manager, also open to the agents.
- **Backups** and **data protection**: back up the environment, projects and chats, and guard against an accidental uninstall.

### Run the agents elsewhere

- **Connect to PC**: use the agents on your PC from the phone, with the upstream PC companion (a VS Code extension, or in your browser without VS Code). Same chats on both.
- **Server mode**: run the agents on your own VPS, so they keep working while the phone sleeps. Full guide: [docs/remote-server.md](docs/remote-server.md).
- **Cloud agents**: run Antigravity chats on a Google cloud machine.

> [!CAUTION]
> A server on the internet is a target. Before you put the bridge on one, read the security part of the [server guide](docs/remote-server.md) and test your protections yourself.

---

## Download

Get the latest APK from [Releases](https://github.com/mzbelalmzbelal99-byte/Belal-box-v2/releases). Enable **Unknown sources** in Android settings, open the downloaded file and follow the prompts.

**Termux inside, not a Termux fork.** The app is written from scratch and uses Termux's terminal libraries, bootstrap and packages. It installs as `ai.antigem` next to the Termux app, and rewrites each package for its own path instead of using proot, so everything runs at full speed. The common `termux-*` commands are built in; for the rest, install the [Termux:API](https://github.com/antigem/termux-api/releases) and [Termux:X11](https://github.com/antigem/termux-x11/releases/latest) companions.

---

## How it works

The app talks to a local Go server, the bridge, which starts the agents and relays their work.

```
┌──────────────────────────────────────────────────────────────────────────┐
│                          Belal Box v2 Android app                       │
│         Compose UI · terminal · editor · browser · MCPs · Jarvis         │
└───────────────────────┬─────────────────────────────────┬────────────────┘
                        │ HTTP / WebSocket                │ HTTP / WS
                        │ localhost:1234                  │ localhost:1235
┌───────────────────────┴────────────────────────┐   ┌────┴────────────────┐
│              agy_ide_bridge (Go)               │   │   Antigravity hub   │
│      Git · files · plugins · agent relays      ├──►│      agy --hub      │
│       starts and supervises every agent        ├─┐ │  (Google's agy CLI) │
└───────┬──────────────────┬──────────────────┬──┘ │ └─────────────────────┘
        │ stream-json      │ HTTP + SSE       │    └─ JSON-RPC (stdio) ─┐
        │                  │                  │ JSON-RPC (stdio)        │
┌───────┴────────┐ ┌───────┴────────┐ ┌───────┴────────┐ ┌──────────────┴─┐
│  Claude Code   │ │    OpenCode    │ │     Codex      │ │DeepSeek Harness│
│  one process   │ │   one shared   │ │   one shared   │ │   one shared   │
│    per chat    │ │ opencode serve │ │codex app-server│ │   dsh process  │
└────────────────┘ └────────────────┘ └────────────────┘ └────────────────┘
```

---

## Building from source

**Requirements:** JDK 21, the Android SDK (API 37), Android NDK 27.1.12297006 for the Termux terminal library and Go 1.26.5 or newer for the bridge.

```bash
git clone https://github.com/mzbelalmzbelal99-byte/Belal-box-v2.git
cd Belal-box-v2
git submodule update --init --depth 1 termux-am termux-terminal-emulator

# Build the debug APK, or build and install it on a connected phone
./gradlew assembleDebug
./gradlew installDebug

# x86_64 instead of arm64
./gradlew assembleDebug -Pabi=x86_64
```

The APK is written to `app/build/outputs/apk/debug/`. The arm64 debug build is its own app, **Belal Box v2 Dev** (`ai.antidev`), so it installs next to the release one. Debug builds include the Ubuntu chroot's bridge; a release build adds it with `-Pchroot=true`. `./scripts/build_all_apks.sh` builds and copies the APK to `output/` (`--release`, `--x86_64` and `--chroot` choose the build). The project layout and more: Build from source.

### Custom package ID and app name

To install a separate debug app called **My Coder**, run either command from the project root. No source edits are needed.

```bash
./gradlew :app:assembleDebug -PappId=io.mycoder -PappName="My Coder"
# Or copy the APK to output/ with the build script
./scripts/build_all_apks.sh --app-id io.mycoder --app-name "My Coder"
```

Both flags are optional. Choose a unique package ID of **exactly 10 ASCII characters**, including dots, so the app can rewrite Termux paths in place. The display name can contain spaces. See the [custom build guide](docs/change-package-name-and-icon.md) for defaults, GitHub Actions, icons and signing.


---

## Upstream

Belal Box v2 is a fork of [AntiGem](https://github.com/antigem/antigem) by Santosh Kurmi, kept under the same GPLv3 license. The original project, its companions and its documentation live in the upstream repositories.

## Contributing

Please open issues only for bugs or very small changes to existing features. Include the exact app version in every issue. Before you write code, read [CONTRIBUTING.md](CONTRIBUTING.md). Every PR must target `main`, link one open issue and include your own real-device app test.

**Docs and guides:** see [docs/](docs/) and [app-guide/](app-guide/README.md).

## Privacy

Versions before **2.0.8-beta.2** used [TelemetryDeck](https://telemetrydeck.com) to count installs and updates (never chats, prompts, code, files, account emails or API keys). From **2.0.8-beta.2** on it is removed: the app has no analytics or tracking at all and sends nothing about you or how you use it.

This build ships with no analytics or tracking at all.

### Downloads for Belal Box v2

| Build | Link | Description |
|-------|------|-------------|
| **Stable APK** | [Download](https://github.com/mzbelalmzbelal99-byte/Belal-box-v2/releases/latest) | Production‑ready APK for arm64 devices. |
| **Debug APK** | [Download](https://github.com/mzbelalmzbelal99-byte/Belal-box-v2/releases) | Development build (includes chroot support). |
| **x86_64 APK** | [Download](https://github.com/mzbelalmzbelal99-byte/Belal-box-v2/releases) | For emulators and Intel/AMD Chromebooks. |
| **Source Code** | [ZIP](https://github.com/mzbelalmzbelal99-byte/Belal-box-v2/archive/refs/heads/main.zip) · [TAR.GZ](https://github.com/mzbelalmzbelal99-byte/Belal-box-v2/archive/refs/heads/main.tar.gz) | Full source for custom builds. |

*To install:* enable **Unknown sources** on your Android device, then tap the downloaded APK file and follow the prompts.

### Continuous Integration (GitHub Actions)

Every push to `main` automatically builds a debug APK using GitHub Actions. The workflow file is located at:

```
.github/workflows/build-apk.yml
```

The pipeline performs the following steps:

1. Checks out the source code.  
2. Sets up JDK 21 (Temurin) and Go 1.26.x.  
3. Installs the Android SDK and NDK 27.1.12297006.  
4. Executes `./gradlew assembleDebug`.  
5. Uploads the generated APK as an artifact named **`belal-box-v2-debug`**.

You can download the artifact from the **Actions** tab after each successful run.

## Disclaimer

Belal Box v2 is an independent project. It is not affiliated with, endorsed by or sponsored by Google, Anthropic, OpenAI, OpenCode, DeepSeek or any other AI provider. Antigravity, Claude, Claude Code, Codex, DeepSeek and other product names are trademarks of their owners and are used here only to say which tools the app works with.

Belal Box v2 does not include these tools. You install each one from its official source and sign in with that tool's own login, and the app gives you an interface on top of it. Your use of each tool and account is covered by that provider's own terms, the same as when you use the tool from a terminal.

Belal Box v2 is free software, provided as is, without warranty, as described in the [license](LICENSE).

## License

Copyright (C) 2026 Santosh Kurmi. Licensed under the [GNU General Public License v3.0](LICENSE) or any later version.

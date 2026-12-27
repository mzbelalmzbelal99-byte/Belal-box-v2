# Agent Environment in Belal Box v2

Belal Box v2 runs AI coding agents inside a secure, isolated Linux environment on the Android device.  
This document explains **where** and **how** the agents execute, based on the architecture inherited from [Belal Box v2](https://github.com/mzbelalmzbelal99-byte/Belal-box-v2).

---

## 1. Core Components

| Component | Role | Typical location |
|-----------|------|------------------|
| **Android App** | Provides the UI (chat, editor, terminal, settings) and manages user sessions. | Installed as `ai.belalv2` (or a custom package name). |
| **Go Bridge (`agy_ide_bridge`)** | Acts as a middleware that starts agent processes, relays their output, and exposes tools via MCP. | Compiled into the APK; runs in the background when an agent is active. |
| **Termux Environment** | Supplies a full Linux userland (`pkg`, `bash`, `python`, `node`, `git`, etc.). | `/data/data/ai.belalv2/files/usr` (inside the app’s private storage). |
| **Agent CLIs** | Actual coding assistants (`agy`, `claude`, `codex`, `dsh`, `opencode`). | Installed in the Termux environment under `~/.local/bin`. |
| **MCP Servers** | Provide tools such as Android automation, network capture, file system access, notes, etc. | Launched on demand by the bridge; communicate via stdio or HTTP. |

---

## 2. Execution Flow

1. **User initiates a chat** in the Android app.  
2. The app tells the **Go Bridge** to start a session for the selected agent.  
3. The bridge spawns a **Termux shell** and runs the agent’s CLI inside it.  
4. The agent’s structured output (JSON) is parsed by the bridge and forwarded to the app.  
5. When the agent needs to use a tool (e.g., `android_tap`, `net_capture`), the bridge invokes the appropriate **MCP server** and returns the result to the agent.  
6. All interactions are streamed back to the UI in real‑time.

---

## 3. Where the Agent Code Lives

```
agy_ide_bridge/
├─ main.go               # Entry point, starts HTTP server
├─ pkg/
│  ├─ claude/            # Claude Code backend
│  ├─ codex/             # OpenAI Codex backend
│  ├─ dsh/               # DeepSeek Harness backend
│  ├─ handlers/          # MCP tool implementations
│  └─ git/               # Git service wrapper
└─ go.mod
```

All agent‑specific logic is isolated under `pkg/<agent>/`.  
Adding a new agent only requires:

1. A new package under `pkg/<new_agent>/` implementing the required interfaces.  
2. Registering the package in `main.go`.  
3. Adding configuration handling (API keys, models, etc.) in the Android UI.

---

## 4. Security & Isolation

| Feature | Description |
|---------|-------------|
| **No root required** | The Termux environment runs without root, using Android’s sandbox. |
| **Filesystem sandbox** | Agents can only access directories explicitly granted by the user (e.g., the project folder). |
| **Network isolation** | The bridge can block outbound connections unless the user permits them. |
| **Permission prompts** | Sensitive actions (e.g., sending a message, making a payment) require explicit user approval. |

---

## 5. Customising the Agent Environment

| Goal | How to achieve it |
|------|-------------------|
| **Add a new agent** | Follow the steps in §3, then expose its CLI in the UI settings. |
| **Expose additional tools** | Implement an MCP server in `pkg/handlers` and register it in `main.go`. |
| **Change the Linux distribution** | Modify the Termux bootstrap scripts in `scripts/` to point to a different package mirror. |
| **Enable Ubuntu chroot** | Build with `-Pchroot=true` and follow the instructions in `docs/chroot.md`. |

---

## 6. Troubleshooting

| Symptom | Likely cause | Fix |
|---------|--------------|-----|
| Agent never starts | Missing API key or network error. | Verify the key in **Settings → Agents** and check the bridge log. |
| Tools not available | MCP server failed to launch. | Inspect the bridge log (`~/.belalbox/bridge.log`) for error messages. |
| Slow response | Large context or high latency. | Reduce the prompt size or switch to a faster model. |

---

*For the original Belal Box v2 documentation, see the [Belal Box v2 repo](https://github.com/mzbelalmzbelal99-byte/Belal-box-v2).*
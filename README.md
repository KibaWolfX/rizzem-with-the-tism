# 🌈 FeelingBridge

An autism-friendly emotion communication app built for toddlers (ages 2–5) who are semi-verbal or non-verbal. Designed so your child can tap a big, colorful picture to tell you exactly how they feel — and you get a parent view with their message and a helpful tip.

## Features

- **24 emotion cards** across 4 pages: Feelings, Needs, Too Much (sensory overload), and Wants
- **One tap = message sent** — no multi-step flows, no text to read
- **Reads cards aloud** using the device's built-in voice (Web Speech API)
- **Sound + vibration feedback** on every tap
- **Parent Dashboard** — shows what your child tapped + a tip on how to respond
- **Sensory overload page** — dedicated "Stop / Too Loud / My Space / Don't Touch" cards
- **Works offline** in the Capacitor Android app, with the web build still available for local/dev use
- **Remembers history** so you can see patterns over time
- **Accessible** — large touch targets (120px+), ARIA labels, high-color-contrast cards

---

## 🚀 Getting Started

### Prerequisites
- [Node.js 20+](https://nodejs.org)
- A free [GitHub account](https://github.com)

### Local Development

```bash
# Install dependencies
npm install

# Start dev server (opens at http://localhost:5173)
npm run dev
```

### Build for Production

```bash
npm run build
# Output goes to /dist folder
```

---

## 🌐 Web Build

`npm run build` produces a static web build in `dist/` that can be hosted anywhere.

If you want a simple hosted preview, GitHub Pages still works fine for the web build:

```bash
npm run build
```

Then deploy `dist/` using your preferred host, or wire up a GitHub Actions workflow.

## 📱 Android App

The primary target is the Capacitor Android app:

```bash
npm run build
npx cap sync android
cd android
./gradlew assembleDebug
```

The debug APK is written to:
`android/app/build/outputs/apk/debug/app-debug.apk`

---

## How to Use

### Child Mode
1. Your child sees **4 pages** of big emoji cards
2. They tap a card → it **reads it aloud** + sends to your parent view
3. Swipe or tap the dots/arrows to switch pages
4. The "Too Much" page (🛡️) has sensory overload buttons

### Parent Mode
- Tap **Parent** in the bottom tab bar
- The child can also tap **Show Parent** after sending, which still routes through the parental gate
- You'll see **what they tapped**, with the spoken message and a **tip for responding**
- Tap ✓ to mark messages as read

---

## Customization

Edit `src/data/emotions.js` to:
- Change card labels, emoji, or colors
- Add or remove cards
- Modify the voice text or parent tips

Edit `src/utils/sounds.js` to change sound effects.

---

## Tech Stack

| Tool | Why |
|------|-----|
| React 18 | Component UI |
| Framer Motion | Smooth, bouncy animations |
| Zustand | Simple state management |
| Capacitor Android | Native Android shell |
| Capacitor Preferences | Local persisted settings/history |
| Vite | Fast web build and local dev server |
| Web Audio API | Sound effects (no audio files needed) |
| Web Speech API | Read cards aloud (device voice) |

---

## Privacy

All data (feelings history, settings) is stored **locally on the device only**. Nothing is sent to any server. In the Android app, local persistence uses Capacitor Preferences with migration from older browser-only storage.

The app also includes an in-app `Privacy, Help & About` screen that explains:
- What is stored locally
- How SMS drafts work
- Current build/version info
- A copyable support-info summary that avoids names, phone numbers, and feeling history
- The current release checklist

Public support contact:
- `TBACS Admins`
- `tbacs@proton.me`

Public privacy policy:
- `public/privacy-policy.html`
- When hosted, this should be available at `/privacy-policy.html`

Public support page:
- `public/support.html`
- When hosted, this should be available at `/support.html`

Public data deletion guide:
- `public/delete-data.html`
- When hosted, this should be available at `/delete-data.html`

---

## Release Readiness

Current status:
- **Family/private beta**: close to ready
- **Public app-store release**: not ready yet

Still recommended before public release:
- One more max-font + TalkBack sweep
- Validation on at least one non-Samsung Android device
- Host the public privacy, support, and deletion pages
- Keep the TBACS Admins support email current

---

Made with 💛 for families who communicate differently.

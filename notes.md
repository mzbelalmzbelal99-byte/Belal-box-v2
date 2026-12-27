# Project Notes & Deferred Fixes

## Termux:X11 (`ai.belalbox.x11`): `BadParcelableException` — missing `CREATOR` on `ViewPager$SavedState`

- **Status:** Patched in the separate local `termux-x11/` checkout. The signed companion APK release is pending.
- **Reported symptom:** Crash reported via Belal Box v2's `CrashHandler` under `ai.belalv2` during `ActivityThread.handleStartActivity` → `Activity.performRestoreInstanceState` → `Activity.onRestoreInstanceState` → `PhoneWindow.restoreHierarchyState`:
  ```text
  android.os.BadParcelableException: Parcelable protocol requires a Parcelable.Creator object called CREATOR on class androidx.viewpager.widget.ViewPager$SavedState
  Caused by: java.lang.NoSuchFieldException: CREATOR
  ```
  There is no Belal Box v2 activity frame in the stack trace, and nothing new appears in `Last screens`.
- **Root cause:**
  - `belalbox-termux-x11-sharedUid.apk` (`ai.belalbox.x11`) declares both `android:sharedUserId="ai.belalv2"` and `android:process="ai.belalv2"` (see `app/src/main/java/ai/belalbox/data/x11/X11DesktopManager.kt`), so its activities run inside Belal Box v2's process and uncaught exceptions hit Belal Box v2's `CrashHandler`. Because `CrashBreadcrumbs` is registered on `BelalBoxApplication` (not Termux:X11's `com.termux.x11.LorieApp`), Termux:X11 screens never appear in `Last screens`.
  - The affected build's `com.termux.x11.MainActivity` uses `androidx.viewpager.widget.ViewPager` (`getTerminalToolbarViewPager()`) for its extra-keys toolbar and inherits `AppCompatActivity`'s state restoration.
  - R8 in `belalbox-termux-x11-sharedUid.apk` stripped the static `CREATOR` field from `androidx.viewpager.widget.ViewPager$SavedState` — and from all 15 other `*SavedState` classes in that APK (`AbsSavedState`, `Toolbar$SavedState`, `SearchView$SavedState`, `AppCompatSpinner$SavedState`, `NestedScrollView$SavedState`, `RecyclerView$SavedState`, `LinearLayoutManager$SavedState`, `StaggeredGridLayoutManager$SavedState`, and all `androidx.preference.*SavedState` classes).
  - Belal Box v2's own `app/proguard-rules.pro` and `SafeActivity` / `SafeComponentActivity` guards only affect Belal Box v2's APK (which does not package `androidx.viewpager`).
- **Fix:** `lorie-app/proguard-rules.pro` keeps `Parcelable.CREATOR` fields in the companion APK. `MainActivity` and `LoriePreferences` catch `BadParcelableException` during view-state restoration and log the skipped state.
- **Release:** Ship the fix in a new signed `belalbox-termux-x11-sharedUid.apk` from `belalbox/termux-x11`.

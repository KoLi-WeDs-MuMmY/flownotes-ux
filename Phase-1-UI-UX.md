# FlowNotes — Phase 1 UI/UX Design Specification

**Project:** FlowNotes  
**Package:** `com.flownotes.app`  
**Framework:** Jetpack Compose (100% Compose UI, no XML layouts)  
**Themes:** Light theme + Dark theme (dark uses true-black for AMOLED)  
**Repo:** https://github.com/KoLi-WeDs-MuMmY/flownotes-ux  
**Build status:** Debug APK builds successfully via `adev ./gradlew assembleDebug`

---

## 1. Project Identity

| Attribute | Value |
|-----------|-------|
| App name | FlowNotes |
| Package | `com.flownotes.app` |
| UI toolkit | Jetpack Compose (Compose Multiplatform not used; Android-only) |
| Themes | Light theme and Dark theme, switched via system setting / user toggle |
| Screen-class strategy | Diverged layouts per screen class (9:16 phone portrait, 16:9 tablet landscape) |

---

## 2. Screen-Size Strategy: Diverged Layouts

FlowNotes uses **diverged (separate) UI layouts** for each screen class rather than a single responsive layout that reflows at runtime.

### Supported screen classes

| Screen class | Aspect ratio | Target devices | Layout entry point |
|--------------|--------------|----------------|--------------------|
| Phone portrait | 9:16 | Handsets held vertically | `PhoneLayout` |
| Tablet landscape | 16:9 | Tablets, foldables unfolded, ChromeOS | `TabletLayout` |

### Why diverged layouts

1. **Battery & RAM optimization** — A single responsive Compose tree must measure, layout, and recompose every time the window size changes (fold, rotate, multi-window resize). Maintaining two statically diverged UI trees means no runtime re-layout thrashing, fewer composition passes, and lower CPU wake-ups, which directly improves battery life on mobile.
2. **No runtime re-layout thrashing** — With diverged layouts, the layout chosen at composition is fixed for the lifetime of that window configuration. Compose does not need to run a second measurement pass to reconcile constraints from a shared responsive DSL.
3. **Separate UI trees per screen class** — `PhoneLayout` and `TabletLayout` are independent Compose subtrees. Each owns its own navigation structure (e.g., bottom sheet app nav on phone vs. persistent rail on tablet) and its own component arrangement. This keeps each tree small, skippable, and easy to reason about.
4. **Tailored ergonomics** — Phone portrait is thumb-zone optimized (bottom sheet nav, bottom-aligned actions). Tablet landscape uses a left rail + two-pane detail view, making use of the wider canvas without forcing phone conventions onto a large screen.

Implementation note: screen class is selected once at `setContent` time via `Configuration.screenWidthDp` / aspect ratio, and the chosen layout tree is composed without switching between classes during the session.

---

## 3. Navigation System

FlowNotes defines its **own navigation system**. It is explicitly **not** Notewise's navigation.

### Top-level structure

| Level | Component | Placement | Contents |
|-------|-----------|-----------|----------|
| L1 | `NavRail` (left rail) | Phone: hidden in bottom sheet; Tablet: persistent left edge | Folders, Tags, Search |
| L2 | Bottom Sheet App Nav | Phone: bottom sheet peek/expanded; Tablet: not used | Home, Recents, Settings, Profile |

### Navigation model

- **L1 Rail (`NavRail`)** — Contextual, content-scoped navigation. Switches the *content domain* (Folders vs Tags vs Search). On tablet it is always visible on the left; on phone it is revealed from the bottom sheet.
- **L2 Bottom Sheet** — App-level navigation. Hosts Home, Recents, Settings, Profile. On phone it appears as a modal bottom sheet anchored to the bottom; on tablet these destinations are reachable through the persistent rail / app bar instead.
- **Destination stack** — Each rail item and bottom-sheet item is a Compose navigation destination. Deep links map to `flow-notes://folders`, `flow-notes://tags`, `flow-notes://search`, `flow-notes://note/{id}`, `flow-notes://settings`, `flow-notes://profile`.
- **No Notewise patterns** — No carousel, no bottom navigation bar cloned from Notewise, no Notewise-style tab strip. The rail + bottom sheet combination is original to FlowNotes.

---

## 4. Design Tokens

FlowNotes uses a three-layer token system: **primitive → semantic → component**.

### 4.1 Primitive tokens

#### Colors (light / dark)

| Primitive | Light | Dark (true-black AMOLED) |
|-----------|-------|--------------------------|
| `color-surface` | `#FFFFFF` | `#000000` |
| `color-surface-variant` | `#F5F5F5` | `#121212` |
| `color-background` | `#FAFAFA` | `#000000` |
| `color-on-surface` | `#1C1B1F` | `#E6E1E5` |
| `color-on-surface-variant` | `#49454F` | `#CAC4D0` |
| `color-primary` | `#6750A4` | `#D0BCFF` |
| `color-on-primary` | `#FFFFFF` | `#381E72` |
| `color-secondary` | `#625B71` | `#CCC2DC` |
| `color-on-secondary` | `#FFFFFF` | `#33303E` |
| `color-tertiary` | `#7D5260` | `#EFB8C8` |
| `color-error` | `#B3261E` | `#F2B8B5` |
| `color-on-error` | `#FFFFFF` | `#600000` |

#### Typography scale

| Token | Font size | Line height | Weight | Usage |
|-------|-----------|-------------|--------|-------|
| `display-large` | 57 sp | 64 sp | 400 | Short, prominent marketing text |
| `headline-large` | 32 sp | 40 sp | 400 | Page titles |
| `title-large` | 22 sp | 28 sp | 400 | Section headers |
| `title-medium` | 16 sp | 24 sp | 500 | List item titles |
| `body-large` | 16 sp | 24 sp | 400 | Long-form note body |
| `body-medium` | 14 sp | 20 sp | 400 | Secondary body text |
| `label-large` | 14 sp | 20 sp | 500 | Chip labels, button text |
| `body-small` | 12 sp | 16 sp | 400 | Captions, metadata |
| `label-small` | 11 sp | 16 sp | 500 | Tags, small metadata |

All text uses the **system font** (`Roboto` / system default via `FontFamily.Default`). No web fonts are downloaded — zero network for typography, minimal APK size.

#### Shapes

| Token | Corner radius | Usage |
|-------|---------------|-------|
| `shape-small` | 4 dp | Chips, tags, small badges |
| `shape-medium` | 12 dp | Cards, dialogs, bottom sheets |
| `shape-large` | 28 dp | App bar, floating containers |

#### Spacing (8dp grid)

All spacing values are multiples of 8 dp:

| Token | Value | Usage |
|-------|-------|-------|
| `space-2xs` | 4 dp | Tight internal padding |
| `space-xs` | 8 dp | Component padding, icon gaps |
| `space-s` | 16 dp | Card content padding |
| `space-m` | 24 dp | Section spacing |
| `space-l` | 32 dp | Page margins |
| `space-xl` | 48 dp | Large section gaps |
| `space-2xl` | 64 dp | Full-bleed edge margins |

### 4.2 Semantic tokens

Derived from primitives for theming:

- `surface`, `surfaceContainer`, `surfaceContainerHigh`, `surfaceContainerHighest`
- `onSurface`, `onSurfaceVariant`
- `primary`, `onPrimary`, `primaryContainer`, `onPrimaryContainer`
- `secondary`, `onSecondary`, `secondaryContainer`, `onSecondaryContainer`
- `tertiary`, `onTertiary`, `tertiaryContainer`, `onTertiaryContainer`
- `error`, `onError`, `errorContainer`, `onErrorContainer`
- `outline`, `outlineVariant`
- `scrim`, `inverseSurface`, `inverseOnSurface`

Light and dark themes each provide a full `ColorScheme` built from the primitives above.

### 4.3 Component tokens

Component-specific overrides (all referenced from semantic tokens):

| Component | Token | Example mapping |
|-----------|-------|-----------------|
| `NavRail` | railBackground | `surfaceContainer` |
| `NavRail` | railItemSelected | `primaryContainer` / `onPrimaryContainer` |
| `NavRail` | railItemUnselected | `onSurfaceVariant` |
| `FolderCard` | cardElevation | 1 dp light / 0 dp dark |
| `FolderCard` | cardShape | `shape-medium` |
| `FileRow` | rowHeight | 56 dp |
| `SearchBar` | barHeight | 56 dp |
| `SearchBar` | barShape | `shape-large` |
| `TagChip` | chipHeight | 32 dp |
| `TagChip` | chipShape | `shape-small` |
| `SettingsRow` | rowHeight | 52 dp |

---

## 5. Screen Inventory (UI shells only)

These are **UI shells** — layout, theming, and component placement only. No state, no ViewModel, no database logic, no file I/O.

| Screen | Shell contents | Navigation trigger |
|--------|--------------|--------------------|
| **Home / Folders** | Top app bar, `NavRail` (Folders active), lazy list of `FolderCard`, floating action button for new note | Rail: Folders |
| **Tags** | Top app bar, `NavRail` (Tags active), lazy list of `TagChip` in a wrap grid | Rail: Tags |
| **Search** | Top app bar with `SearchBar`, `NavRail` (Search active), empty/results list of `FileRow` | Rail: Search |
| **Note Editor** | Full-screen editable text field, top app bar with save/delete actions, bottom action bar | From any file row |
| **Settings** | `NavRail` hidden; bottom sheet app nav (Settings active); list of `SettingsRow` toggles (theme, font size, export) | Bottom sheet: Settings |

Shared shell elements on every screen:

- `NavRail` (phone: inside bottom sheet; tablet: persistent left rail)
- Bottom Sheet App Nav (phone only): Home / Recents / Settings / Profile
- Top app bar with title and optional action icons

---

## 6. Component Specs

All components are `@Composable` functions accepting `Modifier` as the first parameter (following Compose API guidelines). Colors, typography, and shapes are read from the theme (`MaterialTheme`) — no hardcoded values.

### 6.1 `NavRail`

A vertical rail of navigation items.

```kotlin
@Composable
fun NavRail(
    modifier: Modifier = Modifier,
    selectedItem: NavDestination,
    onDestinationSelected: (NavDestination) -> Unit,
    items: List<NavRailItem>
)
```

- `Modifier.fillMaxHeight()` on tablet (persistent); `Modifier.wrapContentHeight()` when hosted in the phone bottom sheet.
- Each rail item: `IconButton` with `Modifier.size(48.dp)`, `Modifier.padding(vertical = 4.dp)`.
- Selected state: background tinted to `primaryContainer`, icon tinted to `onPrimaryContainer`; unselected: transparent background, icon tinted to `onSurfaceVariant`.
- Divider (`Divider`) between rail groups with `Modifier.fillMaxWidth()`.
- Tablet rail width: `240.dp`; phone rail: full width of bottom sheet.

### 6.2 `FolderCard`

A card representing a folder, tappable to open.

```kotlin
@Composable
fun FolderCard(
    modifier: Modifier = Modifier,
    folderName: String,
    noteCount: Int,
    onClick: () -> Unit,
    onMenuClick: () -> Unit
)
```

- `Modifier.fillMaxWidth()`, `Modifier.height(120.dp)`, `Modifier.padding(horizontal = 16.dp, vertical = 8.dp)`.
- Container: `Card` with `shape = shape-medium`, elevation `1.dp` light / `0.dp` dark.
- Content: folder icon (`Folder` icon, 24 dp), folder name (`title-medium`), note count subtitle (`body-small`, `onSurfaceVariant`).
- Overflow menu: `IconButton` (`MoreVert`, 24 dp) aligned end.
- Ripple: `indication = rememberRipple(bounded = true)`.

### 6.3 `FileRow`

A single row in a note list.

```kotlin
@Composable
fun FileRow(
    modifier: Modifier = Modifier,
    title: String,
    snippet: String?,
    modifiedAt: String,
    onClick: () -> Unit
)
```

- `Modifier.fillMaxWidth()`, `Modifier.height(56.dp)`, `Modifier.padding(horizontal = 16.dp)`.
- Layout: `Row(verticalAlignment = Alignment.CenterVertically)`.
- Leading: document icon (`Description`, 24 dp) with `Modifier.size(40.dp)`.
- Title: `title-medium`, single line with `maxLines = 1`.
- Subtitle: `body-small`, snippet text, `maxLines = 1`.
- Trailing: modified time (`body-small`, `onSurfaceVariant`).
- Ripple indication for tap.

### 6.4 `SearchBar`

A material search input.

```kotlin
@Composable
fun SearchBar(
    modifier: Modifier = Modifier,
    value: String,
    onValueChange: (String) -> Unit,
    onSearch: () -> Unit
)
```

- `Modifier.fillMaxWidth()`, `Modifier.height(56.dp)`.
- Container: `TextField` decorated with `shape = shape-large`, `singleLine = true`, `textStyle = body-large`.
- Leading icon: `Search` (24 dp), trailing icon: `Clear` when non-empty.
- Colors: `containerColor = surfaceVariant`, `focusedContainerColor = surface`.
- IME action: `ImeAction.Search`, keyboard type `TextInputType.Text`.

### 6.5 `TagChip`

A filterable/selectable tag chip.

```kotlin
@Composable
fun TagChip(
    modifier: Modifier = Modifier,
    label: String,
    selected: Boolean,
    onClick: () -> Unit
)
```

- `Modifier.wrapContentSize()`, `Modifier.height(32.dp)`, `Modifier.padding(horizontal = 8.dp)`.
- Container: `Chip` / `FilterChip` with `shape = shape-small`.
- Selected: background `primaryContainer`, text `onPrimaryContainer`; unselected: background `surfaceVariant`, text `onSurfaceVariant`.
- Label: `label-small`, `fontWeight = FontWeight.Medium`.
- Ripple indication.

### 6.6 `SettingsRow`

A settings list row with title, optional subtitle, and trailing control.

```kotlin
@Composable
fun SettingsRow(
    modifier: Modifier = Modifier,
    title: String,
    subtitle: String? = null,
    icon: ImageVector? = null,
    trailing: @Composable () -> Unit = {},
    onClick: () -> Unit
)
```

- `Modifier.fillMaxWidth()`, `Modifier.height(52.dp)`, `Modifier.padding(horizontal = 16.dp)`.
- Layout: `Row(verticalAlignment = Alignment.CenterVertically)`.
- Leading: optional icon (24 dp) with `Modifier.size(40.dp)`.
- Title: `body-large`; subtitle below title (`body-small`, `onSurfaceVariant`) when provided — uses a `Column` with `weight(1f)`.
- Trailing: caller-provided slot (switch, checkbox, or chevron icon).
- Ripple indication.

---

## 7. Battery / RAM Optimizations

| Optimization | Detail |
|--------------|--------|
| System font only | `FontFamily.Default` — no downloadable fonts, zero network for typography, no font asset bloat in APK. |
| ABI filter | `arm64-v8a` only — no `armeabi-v7a`, `x86`, or `x86_64` native binaries, smaller install size, less RAM at runtime. |
| Diverged layouts | Separate `PhoneLayout` / `TabletLayout` trees; no runtime re-layout thrashing on fold/rotate/resize. |
| Dark true-black | Dark theme surface = `#000000` — AMOLED panels can fully turn off pixels, saving battery on OLED devices. |
| Minimal recomposition | Components read only the `State` they need; stable keys on lists (`key = { item.id }`); `remember` for derived state; no recomposition-triggering reads in wide scopes. |
| Navigation | Single-activity Compose navigation; no fragment transactions; back stack handled by `NavHost`. |

---

## 8. GitHub Repository

**https://github.com/KoLi-WeDs-MuMmY/flownotes-ux**

This repository tracks the Phase 1 UI/UX design, component specs, and screen wireframes for FlowNotes.

---

## 9. Build Status

Debug builds are verified working:

```
adev ./gradlew assembleDebug
```

Produces a debug APK under `app/build/outputs/apk/debug/`. No source-code changes are required to validate this document; it is a design specification only.

---

*End of Phase 1 UI/UX specification.*
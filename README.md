# 9 APKs — jQuery Mobile Cordova Apps

Android WebView apps based on jQuery Mobile, built with Gradle.

## Apps

### Vernie Esgana
| # | Module | APK |
|---|--------|-----|
| 1 | `app-vernie-collapsible` | JQM Collapsible |
| 2 | `app-vernie-popupimage` | JQM Popup Image |
| 3 | `app-vernie-listview` | JQM Listview |

### Garrel Maspara
| # | Module | APK |
|---|--------|-----|
| 4 | `app-garrel-collapsible` | JQM Collapsible |
| 5 | `app-garrel-popupimage` | JQM Popup Image |
| 6 | `app-garrel-listview` | JQM Listview |

### Zoe Balila
| # | Module | APK |
|---|--------|-----|
| 7 | `app-zoe-collapsible` | JQM Collapsible |
| 8 | `app-zoe-popupimage` | JQM Popup Image |
| 9 | `app-zoe-listview` | JQM Listview |

## Build

APKs are built automatically via GitHub Actions on every push.
Download all 9 APKs from the **Actions** tab → latest run → **Artifacts** → `nine-apks`.

## App Types

- **JQM Collapsible** — jQuery Mobile collapsible widgets (basic, expanded, mini, icon, multiple, listview, accordion)
- **JQM Popup Image** — jQuery Mobile popup with images and listview popup
- **JQM Listview** — jQuery Mobile listview (basic, divider, auto-divider, count bubbles, icons, thumbnails)

## Tech Stack
- Android WebView (minSdk 21, targetSdk 34)
- jQuery Mobile 1.4.5 via CDN
- Gradle 8.4 + Android Gradle Plugin 8.1.4

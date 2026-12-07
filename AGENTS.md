# Palabros agent guide

## Project

Palabros is a Spanish five-letter word-guessing game for Android. It is a
single-module Kotlin/Gradle app (`app`) using Jetpack Compose and Material.
The default game has six attempts. `MainActivity` starts the game in portrait
orientation, loads the bundled words and selects a random word.

## Architecture

Source code lives under `app/src/main/java/org/m0skit0/android/palabros/`:

- `presentation/` contains the activity and Compose UI, including the grid
  and keyboard in `presentation/playgrid/`.
- `state/PlayGridState.kt` defines the game state, word length and number of
  attempts. State is shared through a `MutableStateFlow`.
- `usecase/` contains game actions such as loading and choosing words,
  processing keys, resetting, abandoning and opening RAE definitions.
- `data/LoadWordsRepository.kt` reads the bundled JSON asset into game state.
- `di/Koin.kt` configures Koin dependencies; `theme/` contains Compose styling.

Unit tests are under `app/src/test/kotlin/`. Common Gradle commands are
`./gradlew testDebugUnitTest`, `./gradlew lintDebug`, and `./gradlew
assembleDebug`. Android builds require a compatible Android SDK.

## Word database rules

The database is `app/src/main/assets/palabros.json`, a JSON array used as the
game dictionary. Maintain unique entries in alphabetical order, in lowercase.
New words must be five letters long, using Spanish letters; remove acute
accents and diaereses but preserve `ñ` (for example, `cazón` → `cazon`).

- Prefer words used in Spain, especially common words. Record new sources,
  methodology, and relevant licenses in `app/src/main/assets/WORDS-SOURCES.md`.
- Do not add plural forms.
- Do not add conjugated verb forms; infinitives are allowed.
- When a word has masculine and feminine variants, keep the masculine variant
  rather than the feminine. Do not remove inherently feminine words solely
  because they are feminine.
- A spelling may have multiple meanings or grammatical analyses. Preserve a
  valid independent singular, non-verb meaning when appropriate instead of
  rejecting it just because it is also a plural, verb form or feminine
  variant. Review ambiguous cases rather than relying only on suffixes.

Past automatic morphological screening was approximate; existing entries may
still need review and should not be assumed to satisfy every rule. When
changing the list, validate the JSON, ordering, uniqueness and the proposed
new entries, and inspect uncertain words manually.

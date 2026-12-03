# Vani – progress

Legend: [x] written, [ ] not done. **Nothing here has been compiled or run** (the authoring environment could not reach Google's Maven repo). First step on your machine: `./gradlew assemblePersonalDebug` and fix any compile errors.

- [x] Project skeleton, Gradle wrapper 8.11.1, version catalog, flavors `play` / `personal`, CI workflow
- [x] Data: models, Room (apps, actions, aliases, runs), DataStore settings, Keystore AES-GCM for keys, JSON export/import v1
- [x] Executor: UiNode/ScreenDriver abstraction, node finder (id → text → desc → position), StepExecutor (timeout, retries, verification, cancel)
- [x] AccessibilityService: real driver, gestures, volume-key triggers
- [x] Recorder (events → steps, password fields skipped), floating bubble, review/edit/reorder/variable UI
- [x] Speech with own silence timer, controller (local intents → Gemini plan → approval → run), status pill + Stop
- [x] Wake word service (Porcupine), QS tile, assistant (VoiceInteractionService), floating button
- [x] Gemini client: ListModels, Save & test, plan JSON, function-calling chat, plan validator
- [x] UI: Home (rings, wave grid), Actions, Chat, Settings (collapsible, model dropdown, permissions checklist)
- [x] Unit tests: input substitution, intent matching, plan validation, safety, executor with fake tree
- [ ] Compile + fix errors (needs your machine / CI)
- [ ] Real-device test checklist run (see README)
- [ ] App icon is a placeholder vector; no adaptive icon
- [ ] Permissions not implemented (no feature uses them): SMS, call log, media, camera, location, nearby, calendar, notification access, DND, system settings, usage access, exact alarms
- [ ] Swipe and Back are not captured by the recorder (Android doesn't deliver them as events); add them by hand in the editor

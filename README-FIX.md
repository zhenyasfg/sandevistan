# Hotfix 4.1 — фикс краша при запуске (PlayerAnimator)

## Причина краша
В папке assets/sandevistan/player_animation/ лежал файл анимации в GeckoLib-структуре
(export из Blockbench с анимацией sandevistan_activate и костью torso).
PlayerAnimator при загрузке ресурсов парсит ВСЕ файлы этой папки в формате Emotecraft
и падает с JsonSyntaxException ещё до главного меню.

## Что сделано
1. player_animation/sandevistan_activate.json переписан в подлинном формате Emotecraft
   (name/author/emote.moves, углы в радианах при degrees=false) — по образцу официальных эмотов KosmX.
2. sounds.json теперь ссылается на ванильные звуки (beacon activate/deactivate, fire extinguish):
   Minecraft поддерживает только .ogg, наши .wav он не грузил — предупреждения SoundManager уйдут.
   Чтобы вернуть свои звуки — конвертируй их в .ogg (ffmpeg -i in.wav -c:a libvorbis out.ogg)
   и укажи их имена в sounds.json вместо ванильных.
3. Иконка слота implant.png пересжата в 16x16 (убран warning о mip-уровне).

## ОБЯЗАТЕЛЬНО перед сборкой
Удали из репозитория ВСЕ .json файлы в src/main/resources/assets/sandevistan/player_animation/,
кроме нового sandevistan_activate.json — если там остался старый экспорт в GeckoLib-формате,
краш повторится, даже если новый файл корректный.

Затем: gradlew build, новый jar из build/libs/ положи в mods/ вместо старого.

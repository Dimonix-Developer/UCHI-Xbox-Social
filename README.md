# UCHI Xbox Social

Независимый клиентский мод для Minecraft Java Edition 1.21.11 / Fabric от UCHI STUDIOS.

## Уже реализовано в первой версии

- При первом входе показывается внутриигровой экран соглашения.
- Полный текст соглашения открывается в браузере.
- Игрок должен поставить галочку о согласии на импорт и отображение скина.
- Кнопка «ПРИНЯТЬ И ВОЙТИ В MICROSOFT» не работает без галочки.
- После принятия согласие сохраняется локально в config/uchi-xbox-social.properties.
- После нажатия открывается официальная страница входа Microsoft в браузере.

## Важное ограничение Microsoft

Первая сборка открывает официальный сайт входа Microsoft, но пока не выполняет OAuth-аутентификацию приложения и не получает Xbox/Minecraft-токены. Для полноценного входа нужен зарегистрированный Microsoft application/client ID, настроенный redirect URI и отдельная реализация OAuth Authorization Code + PKCE. Не вводите пароль Microsoft в мод и не передавайте приложению пароль или коды.

Импорт Bedrock-скина, друзья, приглашения и синхронизация скинов между игроками пока не реализованы — это следующие этапы разработки.

## Сборка

GitHub Actions автоматически собирает мод при push в main. JAR появится в Actions → последний запуск → Artifacts.

Для установки нужны Minecraft Java 1.21.11, Fabric Loader и Fabric API подходящих версий. Помести JAR в папку mods.

## Сайт

- https://dimonix-developer.github.io/UCHI-Xbox-Social/
- https://dimonix-developer.github.io/UCHI-Xbox-Social/agreement.html

Независимый фан-проект UCHI STUDIOS. Не связан с Microsoft, Xbox или Mojang и не одобрен ими.

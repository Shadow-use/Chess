# Відновлений проєкт
- пакет: com.example.chess, версія 1.0 (1)
- minSdk 23, targetSdk 34 (у Gradle обмежено до 34)
- обфускація: 10% класів з іменами 1–2 символи
- залежності вгадано за імпортами/ресурсами; версії підібрано наосліп — перевір:
  - androidx.activity:activity-ktx:1.9.1
  - androidx.appcompat:appcompat:1.7.0
  - androidx.core:core-ktx:1.13.1
  - androidx.fragment:fragment-ktx:1.8.2

## УВАГА при заливці на GitHub
- Спершу видали старий вміст репозиторію (крім .git), потім залий цей проєкт.
  Якщо просто поверх, старі файли (напр. res/values/attrs.xml) лишаться й дадуть 'Duplicate value for resource'.

## Що доведеться правити вручну
- Код від jadx — це Java, навіть якщо оригінал був на Kotlin; місця з `JADX WARN`/`bad code` треба переписати
- Дивись SUSPECT.md: місця, де jadx міг загубити логіку (порожні `if { }`). Звір їх зі smali
- Залежності, яких немає у списку вище (Firebase, Gms тощо), додай самостійно
- Перші збірки на GitHub, найімовірніше, впадуть: читай помилки Gradle і правь по одній
- Повний apktool-вивід (smali) лежить у /root/recover_work/ChessKotlin/apktool; корисний, якщо jadx не зміг декомпілювати метод
- Дозволів у маніфесті: 1

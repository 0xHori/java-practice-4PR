# Практическая работа 3–4

Автор: Савченко Андрей ЭФБО-08-25

Типы данных, арифметика и корректный расчёт показателей.

## Сборка и запуск

```bash
mvn clean package
java -jar target/pr03-04-order-calculator-1.0.0.jar
```

Точка входа — ru.edu.pr01.App. Вводятся три строки — количество, цена и скидка. Дробные значения принимаются с точкой или запятой. Ставка НДС варианта 1 равна 10%.

## Сборка без Maven

```bash
mkdir -p out
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out ru.edu.pr01.App
java -cp out ru.edu.pr01.SelfCheck
```

Для Maven требуется JDK 21 или новее. Самопроверку также можно запустить через bash run_selfcheck.sh или run_selfcheck.bat. Проверяются 23 сценария, включая NaN, бесконечность и положительную цену меньше копейки. Исходники диаграмм находятся в docs/ и class_partial_update.dot.

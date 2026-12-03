# uvm

Ассемблер и интерпретатор учебной виртуальной машины (УВМ).
Вариант №25, практическая работа №3 по дисциплине «Конфигурационное управление».

## Текущий этап

[Этап 3. Интерпретатор и операции с памятью](README3.md)

Документация других этапов находится в их коммитах:

```bash
git log --oneline
```

```bash
git switch --detach <коммит>
```

## Быстрый старт

Нужен JDK 17 или новее.

```bash
./run.sh asm tests/data/copy_array.asm copy_array.bin
```

```bash
./run.sh run copy_array.bin dump.csv 200-205
```

```bash
make test
```

; Копирование массива из 6 элементов с адресов 100..105 на адреса 200..205
; 1) Заполнение исходного массива константами
LOADC r10, 100          ; r10 — база исходного массива
LOADC r11, 200          ; r11 — база массива-приёмника
LOADC r1, 7
WRITE [r10 + 0], r1
LOADC r1, 15
WRITE [r10 + 1], r1
LOADC r1, 42
WRITE [r10 + 2], r1
LOADC r1, 128
WRITE [r10 + 3], r1
LOADC r1, 300
WRITE [r10 + 4], r1
LOADC r1, 511
WRITE [r10 + 5], r1
; 2) Копирование: чтение элемента и запись по новому адресу
READ  r2, [100]
WRITE [r11 + 0], r2
READ  r2, [101]
WRITE [r11 + 1], r2
READ  r2, [102]
WRITE [r11 + 2], r2
READ  r2, [103]
WRITE [r11 + 3], r2
READ  r2, [104]
WRITE [r11 + 4], r2
READ  r2, [105]
WRITE [r11 + 5], r2

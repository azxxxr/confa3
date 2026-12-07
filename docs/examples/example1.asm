; Пример 1: граничные значения 9-битной константы
; Поэлементный bitreverse() над вектором длины 6:
;   исходный вектор — адреса 100..105, результат — адреса 106..111
LOADC  r10, 100       ; r10 — база исходного вектора
LOADC  r11, 106       ; r11 — база вектора-результата
; 1) Инициализация исходного вектора
LOADC  r1, 0
WRITE  [r10 + 0], r1
LOADC  r1, 511
WRITE  [r10 + 1], r1
LOADC  r1, 256
WRITE  [r10 + 2], r1
LOADC  r1, 255
WRITE  [r10 + 3], r1
LOADC  r1, 170
WRITE  [r10 + 4], r1
LOADC  r1, 85
WRITE  [r10 + 5], r1
; 2) Вычисление: result[i] = bitreverse(source[i])
READ   r2, [100]
BITREV r3, r2
WRITE  [r11 + 0], r3
READ   r2, [101]
BITREV r3, r2
WRITE  [r11 + 1], r3
READ   r2, [102]
BITREV r3, r2
WRITE  [r11 + 2], r3
READ   r2, [103]
BITREV r3, r2
WRITE  [r11 + 3], r3
READ   r2, [104]
BITREV r3, r2
WRITE  [r11 + 4], r3
READ   r2, [105]
BITREV r3, r2
WRITE  [r11 + 5], r3

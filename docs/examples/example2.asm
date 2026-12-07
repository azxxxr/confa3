; Пример 2: степени двойки
; Поэлементный bitreverse() над вектором длины 6:
;   исходный вектор — адреса 300..305, результат — адреса 306..311
LOADC  r10, 300       ; r10 — база исходного вектора
LOADC  r11, 306       ; r11 — база вектора-результата
; 1) Инициализация исходного вектора
LOADC  r1, 1
WRITE  [r10 + 0], r1
LOADC  r1, 2
WRITE  [r10 + 1], r1
LOADC  r1, 4
WRITE  [r10 + 2], r1
LOADC  r1, 8
WRITE  [r10 + 3], r1
LOADC  r1, 16
WRITE  [r10 + 4], r1
LOADC  r1, 32
WRITE  [r10 + 5], r1
; 2) Вычисление: result[i] = bitreverse(source[i])
READ   r2, [300]
BITREV r3, r2
WRITE  [r11 + 0], r3
READ   r2, [301]
BITREV r3, r2
WRITE  [r11 + 1], r3
READ   r2, [302]
BITREV r3, r2
WRITE  [r11 + 2], r3
READ   r2, [303]
BITREV r3, r2
WRITE  [r11 + 3], r3
READ   r2, [304]
BITREV r3, r2
WRITE  [r11 + 4], r3
READ   r2, [305]
BITREV r3, r2
WRITE  [r11 + 5], r3

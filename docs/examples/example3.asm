; Пример 3: произвольные числа
; Поэлементный bitreverse() над вектором длины 6:
;   исходный вектор — адреса 400..405, результат — адреса 406..411
LOADC  r10, 400       ; r10 — база исходного вектора
LOADC  r11, 406       ; r11 — база вектора-результата
; 1) Инициализация исходного вектора
LOADC  r1, 100
WRITE  [r10 + 0], r1
LOADC  r1, 200
WRITE  [r10 + 1], r1
LOADC  r1, 300
WRITE  [r10 + 2], r1
LOADC  r1, 400
WRITE  [r10 + 3], r1
LOADC  r1, 450
WRITE  [r10 + 4], r1
LOADC  r1, 500
WRITE  [r10 + 5], r1
; 2) Вычисление: result[i] = bitreverse(source[i])
READ   r2, [400]
BITREV r3, r2
WRITE  [r11 + 0], r3
READ   r2, [401]
BITREV r3, r2
WRITE  [r11 + 1], r3
READ   r2, [402]
BITREV r3, r2
WRITE  [r11 + 2], r3
READ   r2, [403]
BITREV r3, r2
WRITE  [r11 + 3], r3
READ   r2, [404]
BITREV r3, r2
WRITE  [r11 + 4], r3
READ   r2, [405]
BITREV r3, r2
WRITE  [r11 + 5], r3

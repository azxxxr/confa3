; Проверка команды bitreverse(): результаты сохраняются в память 300..303
LOADC  r10, 300        ; r10 — база для результатов
LOADC  r0, 1           ; 0x00000001 -> 0x80000000
BITREV r1, r0
WRITE  [r10 + 0], r1
LOADC  r0, 0x0F        ; 0x0000000F -> 0xF0000000
BITREV r1, r0
WRITE  [r10 + 1], r1
LOADC  r0, 0x1FF       ; 0x000001FF -> 0xFF800000
BITREV r1, r0
WRITE  [r10 + 2], r1
BITREV r2, r1          ; повторный bitreverse возвращает исходное значение 0x1FF
WRITE  [r10 + 3], r2

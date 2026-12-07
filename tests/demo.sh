#!/bin/sh

demo() {
    echo "\$ ./run.sh $*"
    ./run.sh "$@" 2>&1
    echo "[код завершения: $?]"
    echo
}

demo asm tests/data/spec.asm spec.bin --test
demo asm tests/data/errors.asm errors.bin --test
hexdump -C spec.bin
demo asm tests/data/copy_array.asm copy_array.bin
demo run copy_array.bin source.csv 100-105
cat source.csv
echo
demo run copy_array.bin target.csv 200-205
cat target.csv
echo
demo run copy_array.bin bad.csv 9-3
demo asm tests/data/bitreverse.asm bitreverse.bin --test
demo run bitreverse.bin bitreverse.csv 300-303
cat bitreverse.csv
echo
demo asm docs/examples/task.asm task.bin
demo run task.bin task.csv 100-111
cat task.csv

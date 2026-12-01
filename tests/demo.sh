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

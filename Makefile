.PHONY: build test demo clean

build:
	mkdir -p out/main
	javac --release 17 -encoding UTF-8 -d out/main src/uvm/*.java

test: build
	mkdir -p out/test
	javac --release 17 -encoding UTF-8 -cp out/main -d out/test tests/uvm/*.java
	java -cp out/main:out/test uvm.AllTests

demo:
	sh tests/demo.sh

clean:
	rm -rf out

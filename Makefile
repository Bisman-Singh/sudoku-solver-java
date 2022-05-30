JAVAC = javac
JAVA = java
SRC = src
OUT = out

all: compile

compile:
	mkdir -p $(OUT)
	$(JAVAC) -d $(OUT) $(SRC)/*.java

run: compile
	$(JAVA) -cp $(OUT) Main

run-file: compile
	$(JAVA) -cp $(OUT) Main $(FILE)

clean:
	rm -rf $(OUT)

.PHONY: all compile run run-file clean

SRC=src/main/java/com/template/*.java
OUT=out

compile:
	mkdir -p $(OUT)
	javac -d $(OUT) $(SRC)

run: compile
	java -cp $(OUT) com.template.Main

clean:
	rm -rf $(OUT)
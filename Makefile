JFLAGS = -cp
JC = javac
J = java

# Avec "make" coompile les fichiers et execute
default: \
		compile \
		execute

# Compile les fichiers .java
compile:
		@echo "Compilation des fichiers .java dans src/ ..."
		@bash -c 'javac $$(find src -name "*.java")'

# Execute le programme
execute:
		@echo "Execution ..."
		@java src.Main


# Nettoie le répertoire src des .class
clean:
		@echo "Suppression des fichiers .class dans src/ ..."
		@find src -type f -name '*.class' -delete

# Envoie sur Git
push:
	git push origin master

# Génération de la javadoc
javadoc:
	@echo "génération de la javadoc ..."
	@javadoc -d doc/javadoc/ src src.modele src.vue src.controleur src.audio src.pattern
	@echo "Javadoc généré dans doc/javadoc/ ..."

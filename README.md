# Sustainability Adventure

A Java Swing game about the environmental impact of everyday choices. Plan a campus movie night, handle a snack shortage, a failing projector and a windy evening and see your final EcoScore. The Your Path panel records each decision.

## Run

Install a JDK (Java 17 or 21 recommended). Open a terminal in the folder containing story.txt and run these commands on a desktop computer.

```sh
javac -encoding UTF-8 -d out Bandersnatch/*.java
java -cp out Bandersnatch.Main
```

Close the window and run the second command again to replay.

## Change the story

The included story.txt contains 22 scenes and five endings across 1,224 possible paths. Edit it without recompiling. Begin with a node named start. Each choice changes the score by its impact and points to another node or end.

```text
NODE start
TEXT How will you travel?
CHOICE Bike | impact=2 | next=end
CHOICE Drive alone | impact=-1 | next=end
ENDNODE
```

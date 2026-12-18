# Verktygsuthyrning

Ett konsolprogram i Java för att visa och söka efter borrmaskiner och stegar. Personal kan lägga till, ändra, ta bort, hyra ut och återlämna verktyg. Registret börjar med fyra verktyg och sparar ändringar i minnet tills programmet stängs.

## Kör programmet

Kör från projektets rot med JDK 21 och Maven:

```powershell
mvn compile
java -cp target/classes Main
```

Välj `4` och ange demolösenordet `tool-rental` för att öppna personalmenyn. När du ändrar ett verktyg kan du trycka Enter för att behålla det aktuella värdet.

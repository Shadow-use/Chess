# Підозрілі місця після jadx

Порожній `if { }` зазвичай означає, що jadx загубив `continue`/`break`/`return` або перевернув умову.
Звір метод зі smali (apktool-вивід) і, якщо логіка інша, виправ вручну. Перевіряй також сусідні умови.

## com/example/chess/engine/Board.java:345
порожній блок: можливо загублено continue/break/return або перевернуто умову
```java
                        i2 = i3;
                        if (target != this.enPassantTarget) {
                        }
                    } else {
```

## com/example/chess/engine/Board.java:391
порожній блок: можливо загублено continue/break/return або перевернуто умову
```java
                if (targetPiece != 0) {
                    if ((targetPiece <= 0 ? -1 : 1) != color) {
                    }
                }
```

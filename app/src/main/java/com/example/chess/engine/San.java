package com.example.chess.engine;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: San.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\f\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fJ\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\fH\u0002J\u000e\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fJ\u000e\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\f¨\u0006\u0014"}, d2 = {"Lcom/example/chess/engine/San;", "", "()V", "baseSan", "", "board", "Lcom/example/chess/engine/Board;", "move", "Lcom/example/chess/engine/Move;", "checkSuffix", "boardAfterMove", "sideToMoveAfter", "", "fileOf", "", "sq", "pieceLetter", "type", "rankOf", "squareName", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class San {
    public static final San INSTANCE = new San();

    private San() {
    }

    public final char fileOf(int sq) {
        return (char) ((sq % 8) + 97);
    }

    public final char rankOf(int sq) {
        return (char) (56 - (sq / 8));
    }

    public final String squareName(int sq) {
        char cFileOf = fileOf(sq);
        return new StringBuilder().append(cFileOf).append(rankOf(sq)).toString();
    }

    private final String pieceLetter(int type) {
        switch (type) {
            case 2:
                return "N";
            case 3:
                return "B";
            case 4:
                return "R";
            case 5:
                return "Q";
            case 6:
                return "K";
            default:
                return "";
        }
    }

    public final String baseSan(Board board, Move move) {
        boolean sameFile = false;
        boolean z = false;
        String strValueOf = null;
        Intrinsics.checkNotNullParameter(board, "board");
        Intrinsics.checkNotNullParameter(move, "move");
        if (move.isCastleKingSide()) {
            return "O-O";
        }
        if (move.isCastleQueenSide()) {
            return "O-O-O";
        }
        int movingPiece = board.getSquares()[move.getFrom()];
        int type = Math.abs(movingPiece);
        int color = movingPiece > 0 ? 1 : -1;
        boolean isCapture = move.getCapturedPiece() != 0 || move.isEnPassant();
        String destName = squareName(move.getTo());
        if (type == 1) {
            StringBuilder sb = new StringBuilder();
            if (isCapture) {
                sb.append(fileOf(move.getFrom()));
                sb.append('x');
            }
            sb.append(destName);
            if (move.getPromotion() != 0) {
                sb.append('=').append(pieceLetter(move.getPromotion()));
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        Iterable $this$filter$iv = board.legalMoves(color);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Move it = (Move) element$iv$iv;
            if (it.getTo() == move.getTo() && it.getFrom() != move.getFrom() && Math.abs(board.getSquares()[it.getFrom()]) == type) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable others = (List) destination$iv$iv;
        String disambiguation = "";
        if (!((Collection) others).isEmpty()) {
            Iterable $this$any$iv = others;
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                Iterator it2 = $this$any$iv.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Object element$iv = it2.next();
                        Move it3 = (Move) element$iv;
                        if (it3.getFrom() % 8 == move.getFrom() % 8) {
                            sameFile = true;
                            break;
                        }
                    } else {
                        sameFile = false;
                        break;
                    }
                }
            } else {
                sameFile = false;
            }
            Iterable $this$any$iv2 = others;
            if (($this$any$iv2 instanceof Collection) && ((Collection) $this$any$iv2).isEmpty()) {
                z = false;
            } else {
                Iterator it4 = $this$any$iv2.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        z = false;
                        break;
                    }
                    Object element$iv2 = it4.next();
                    Move it5 = (Move) element$iv2;
                    int movingPiece2 = movingPiece;
                    if (it5.getFrom() / 8 == move.getFrom() / 8) {
                        z = true;
                        break;
                    }
                    movingPiece = movingPiece2;
                }
            }
            boolean sameRank = z;
            if (sameFile) {
                strValueOf = !sameRank ? String.valueOf(rankOf(move.getFrom())) : squareName(move.getFrom());
            } else {
                strValueOf = String.valueOf(fileOf(move.getFrom()));
            }
            disambiguation = strValueOf;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(pieceLetter(type));
        sb2.append(disambiguation);
        if (isCapture) {
            sb2.append('x');
        }
        sb2.append(destName);
        String string2 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    public final String checkSuffix(Board boardAfterMove, int sideToMoveAfter) {
        Intrinsics.checkNotNullParameter(boardAfterMove, "boardAfterMove");
        if (boardAfterMove.isCheckmate(sideToMoveAfter)) {
            return "#";
        }
        return boardAfterMove.isInCheck(sideToMoveAfter) ? "+" : "";
    }
}

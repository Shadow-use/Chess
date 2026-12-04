package com.example.chess.engine;

import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.time.DurationKt;

/* JADX INFO: compiled from: ChessAI.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0010\u001a\u00020\u0011J0\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\fH\u0002J \u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\fH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/example/chess/engine/ChessAI;", "", "difficulty", "Lcom/example/chess/engine/Difficulty;", "(Lcom/example/chess/engine/Difficulty;)V", "bishopTable", "", "kingTable", "knightTable", "pawnTable", "pieceValue", "", "", "queenTable", "rookTable", "evaluate", "board", "Lcom/example/chess/engine/Board;", "findBestMove", "Lcom/example/chess/engine/Move;", "negamax", "depth", "alphaIn", "betaIn", "color", "pst", "type", "sq", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ChessAI {
    private final int[] bishopTable;
    private final Difficulty difficulty;
    private final int[] kingTable;
    private final int[] knightTable;
    private final int[] pawnTable;
    private final Map<Integer, Integer> pieceValue;
    private final int[] queenTable;
    private final int[] rookTable;

    public ChessAI(Difficulty difficulty) {
        Intrinsics.checkNotNullParameter(difficulty, "difficulty");
        this.difficulty = difficulty;
        this.pieceValue = MapsKt.mapOf(TuplesKt.to(1, 100), TuplesKt.to(2, 320), TuplesKt.to(3, 330), TuplesKt.to(4, 500), TuplesKt.to(5, 900), TuplesKt.to(6, Integer.valueOf(AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH)));
        this.pawnTable = new int[]{0, 0, 0, 0, 0, 0, 0, 0, 50, 50, 50, 50, 50, 50, 50, 50, 10, 10, 20, 30, 30, 20, 10, 10, 5, 5, 10, 25, 25, 10, 5, 5, 0, 0, 0, 20, 20, 0, 0, 0, 5, -5, -10, 0, 0, -10, -5, 5, 5, 10, 10, -20, -20, 10, 10, 5, 0, 0, 0, 0, 0, 0, 0, 0};
        this.knightTable = new int[]{-50, -40, -30, -30, -30, -30, -40, -50, -40, -20, 0, 0, 0, 0, -20, -40, -30, 0, 10, 15, 15, 10, 0, -30, -30, 5, 15, 20, 20, 15, 5, -30, -30, 0, 15, 20, 20, 15, 0, -30, -30, 5, 10, 15, 15, 10, 5, -30, -40, -20, 0, 5, 5, 0, -20, -40, -50, -40, -30, -30, -30, -30, -40, -50};
        this.bishopTable = new int[]{-20, -10, -10, -10, -10, -10, -10, -20, -10, 0, 0, 0, 0, 0, 0, -10, -10, 0, 10, 10, 10, 10, 0, -10, -10, 5, 5, 10, 10, 5, 5, -10, -10, 0, 10, 10, 10, 10, 0, -10, -10, 10, 10, 10, 10, 10, 10, -10, -10, 5, 0, 0, 0, 0, 5, -10, -20, -10, -10, -10, -10, -10, -10, -20};
        this.rookTable = new int[]{0, 0, 0, 0, 0, 0, 0, 0, 5, 10, 10, 10, 10, 10, 10, 5, -5, 0, 0, 0, 0, 0, 0, -5, -5, 0, 0, 0, 0, 0, 0, -5, -5, 0, 0, 0, 0, 0, 0, -5, -5, 0, 0, 0, 0, 0, 0, -5, -5, 0, 0, 0, 0, 0, 0, -5, 0, 0, 0, 5, 5, 0, 0, 0};
        this.queenTable = new int[]{-20, -10, -10, -5, -5, -10, -10, -20, -10, 0, 0, 0, 0, 0, 0, -10, -10, 0, 5, 5, 5, 5, 0, -10, -5, 0, 5, 5, 5, 5, 0, -5, 0, 0, 5, 5, 5, 5, 0, -5, -10, 5, 5, 5, 5, 5, 0, -10, -10, 0, 5, 0, 0, 0, 0, -10, -20, -10, -10, -5, -5, -10, -10, -20};
        this.kingTable = new int[]{-30, -40, -40, -50, -50, -40, -40, -30, -30, -40, -40, -50, -50, -40, -40, -30, -30, -40, -40, -50, -50, -40, -40, -30, -30, -40, -40, -50, -50, -40, -40, -30, -20, -30, -30, -40, -40, -30, -30, -20, -10, -20, -20, -20, -20, -20, -20, -10, 20, 20, 0, 0, 0, 0, 20, 20, 20, 30, 10, 0, 0, 10, 30, 20};
    }

    private final int pst(int type, int sq, int color) {
        int row = sq / 8;
        int col = sq % 8;
        int idx = (color == 1 ? row * 8 : (7 - row) * 8) + col;
        switch (type) {
            case 1:
                return this.pawnTable[idx];
            case 2:
                return this.knightTable[idx];
            case 3:
                return this.bishopTable[idx];
            case 4:
                return this.rookTable[idx];
            case 5:
                return this.queenTable[idx];
            case 6:
                return this.kingTable[idx];
            default:
                return 0;
        }
    }

    private final int evaluate(Board board) {
        int score = 0;
        for (int sq = 0; sq < 64; sq++) {
            int piece = board.getSquares()[sq];
            if (piece != 0) {
                int color = piece > 0 ? 1 : -1;
                int type = Math.abs(piece);
                Integer num = this.pieceValue.get(Integer.valueOf(type));
                int value = (num != null ? num.intValue() : 0) + pst(type, sq, color);
                score += color == 1 ? value : -value;
            }
        }
        return score;
    }

    public final Move findBestMove(Board board) {
        Intrinsics.checkNotNullParameter(board, "board");
        int color = board.getSideToMove();
        List<Move> listLegalMoves = board.legalMoves(color);
        if (listLegalMoves.isEmpty()) {
            return null;
        }
        ArrayList scored = new ArrayList();
        for (Move m : listLegalMoves) {
            board.makeMove(m);
            int value = -negamax(board, this.difficulty.getDepth() - 1, -1000000, DurationKt.NANOS_IN_MILLIS, -color);
            board.unmakeMove();
            scored.add(new Scored(m, value));
        }
        ArrayList $this$sortByDescending$iv = scored;
        if ($this$sortByDescending$iv.size() > 1) {
            CollectionsKt.sortWith($this$sortByDescending$iv, new Comparator() { // from class: com.example.chess.engine.ChessAI$findBestMove$$inlined$sortByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(Object t, Object t2) {
                    ChessAI.Scored it = (ChessAI.Scored) t2;
                    ChessAI.Scored it2 = (ChessAI.Scored) t;
                    return ComparisonsKt.compareValues(Integer.valueOf(it.getScore()), Integer.valueOf(it2.getScore()));
                }
            });
        }
        int best = ((Scored) CollectionsKt.first((List) scored)).getScore();
        ArrayList $this$filter$iv = scored;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Scored it = (Scored) element$iv$iv;
            int best2 = best;
            if (best - it.getScore() <= this.difficulty.getRandomness()) {
                destination$iv$iv.add(element$iv$iv);
            }
            best = best2;
        }
        List candidates = (List) destination$iv$iv;
        return ((Scored) candidates.get(Random.Default.nextInt(candidates.size()))).getMove();
    }

    /* JADX INFO: compiled from: ChessAI.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\"\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"com/example/chess/engine/ChessAI$findBestMove$Scored", "", "move", "Lcom/example/chess/engine/Move;", "score", "", "(Lcom/example/chess/engine/Move;I)V", "getMove", "()Lcom/example/chess/engine/Move;", "getScore", "()I", "component1", "component2", "copy", "(Lcom/example/chess/engine/Move;I)Lcom/example/chess/engine/ChessAI$findBestMove$Scored;", "equals", "", "other", "hashCode", "toString", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Scored {
        private final Move move;
        private final int score;

        public static /* synthetic */ Scored copy$default(Scored scored, Move move, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                move = scored.move;
            }
            if ((i2 & 2) != 0) {
                i = scored.score;
            }
            return scored.copy(move, i);
        }

        public final Scored copy(Move move, int score) {
            Intrinsics.checkNotNullParameter(move, "move");
            return new Scored(move, score);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Scored)) {
                return false;
            }
            Scored scored = (Scored) other;
            return Intrinsics.areEqual(this.move, scored.move) && this.score == scored.score;
        }

        public int hashCode() {
            return (this.move.hashCode() * 31) + this.score;
        }

        public String toString() {
            return "Scored(move=" + this.move + ", score=" + this.score + ")";
        }

        public Scored(Move move, int score) {
            Intrinsics.checkNotNullParameter(move, "move");
            this.move = move;
            this.score = score;
        }

        public final Move getMove() {
            return this.move;
        }

        public final int getScore() {
            return this.score;
        }
    }

    private final int negamax(Board board, int depth, int alphaIn, int betaIn, int color) {
        if (depth == 0) {
            return evaluate(board) * color;
        }
        List<Move> moves = CollectionsKt.toMutableList((Collection) board.legalMoves(color));
        if (moves.isEmpty()) {
            if (board.isInCheck(color)) {
                return (-100000) - depth;
            }
            return 0;
        }
        if (moves.size() > 1) {
            CollectionsKt.sortWith(moves, new Comparator() { // from class: com.example.chess.engine.ChessAI$negamax$$inlined$sortByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(Object t, Object t2) {
                    Move it = (Move) t2;
                    Move it2 = (Move) t;
                    return ComparisonsKt.compareValues(Boolean.valueOf(it.getCapturedPiece() != 0), Boolean.valueOf(it2.getCapturedPiece() != 0));
                }
            });
        }
        int alpha = alphaIn;
        int value = -1000000;
        for (Move m : moves) {
            board.makeMove(m);
            int score = -negamax(board, depth - 1, -betaIn, -alpha, -color);
            board.unmakeMove();
            if (score > value) {
                value = score;
            }
            if (value > alpha) {
                alpha = value;
            }
            if (alpha >= betaIn) {
                break;
            }
        }
        return value;
    }
}

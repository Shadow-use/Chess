package com.example.chess.engine;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChessEngine.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010 \n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001YB\u0005¢\u0006\u0002\u0010\u0002J@\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u00172\u0006\u00106\u001a\u00020\u00172\u0006\u00107\u001a\u00020\u00172\u0006\u00108\u001a\u00020\u00172\f\u00109\u001a\b\u0012\u0004\u0012\u00020;0:2\b\b\u0002\u0010<\u001a\u00020\u0017H\u0002J\u000e\u0010=\u001a\u00020\u00172\u0006\u0010>\u001a\u00020\u0017J\u0006\u0010?\u001a\u00020\u0000J\u000e\u0010@\u001a\u00020\u00172\u0006\u0010A\u001a\u00020\u0017J6\u0010B\u001a\u0002042\u0006\u0010>\u001a\u00020\u00172\u0006\u0010C\u001a\u00020\u00172\u0006\u0010D\u001a\u00020\u00172\u0006\u0010A\u001a\u00020\u00172\f\u00109\u001a\b\u0012\u0004\u0012\u00020;0:H\u0002J6\u0010E\u001a\u0002042\u0006\u0010>\u001a\u00020\u00172\u0006\u0010C\u001a\u00020\u00172\u0006\u0010D\u001a\u00020\u00172\u0006\u0010A\u001a\u00020\u00172\f\u00109\u001a\b\u0012\u0004\u0012\u00020;0:H\u0002J6\u0010F\u001a\u0002042\u0006\u0010>\u001a\u00020\u00172\u0006\u0010C\u001a\u00020\u00172\u0006\u0010D\u001a\u00020\u00172\u0006\u0010A\u001a\u00020\u00172\f\u00109\u001a\b\u0012\u0004\u0012\u00020;0:H\u0002JI\u0010G\u001a\u0002042\u0006\u0010>\u001a\u00020\u00172\u0006\u0010C\u001a\u00020\u00172\u0006\u0010D\u001a\u00020\u00172\u0006\u0010A\u001a\u00020\u00172\f\u00109\u001a\b\u0012\u0004\u0012\u00020;0:2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0002\u0010IJ\u0018\u0010J\u001a\u00020\u000b2\u0006\u0010C\u001a\u00020\u00172\u0006\u0010D\u001a\u00020\u0017H\u0002J\u000e\u0010K\u001a\u00020\u000b2\u0006\u0010A\u001a\u00020\u0017J\u0006\u0010L\u001a\u00020\u000bJ\u000e\u0010M\u001a\u00020\u000b2\u0006\u0010A\u001a\u00020\u0017J\u0016\u0010N\u001a\u00020\u000b2\u0006\u0010>\u001a\u00020\u00172\u0006\u0010O\u001a\u00020\u0017J\u000e\u0010P\u001a\u00020\u000b2\u0006\u0010A\u001a\u00020\u0017J\u0014\u0010Q\u001a\b\u0012\u0004\u0012\u00020;0R2\u0006\u0010A\u001a\u00020\u0017J\u000e\u0010S\u001a\u0002042\u0006\u0010T\u001a\u00020;J\u000e\u0010U\u001a\u00020\u00172\u0006\u0010>\u001a\u00020\u0017J\u0014\u0010V\u001a\b\u0012\u0004\u0012\u00020;0R2\u0006\u0010A\u001a\u00020\u0017J\u0006\u0010W\u001a\u000204J\u0006\u0010X\u001a\u000204R\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 ¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u001a\u0010$\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0019\"\u0004\b&\u0010\u001bR\u0011\u0010'\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u001a\u0010*\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\r\"\u0004\b,\u0010\u000fR\u001a\u0010-\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\r\"\u0004\b/\u0010\u000fR\u001a\u00100\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\r\"\u0004\b2\u0010\u000f¨\u0006Z"}, d2 = {"Lcom/example/chess/engine/Board;", "", "()V", "ALL_DIRS", "", "", "[[I", "DIAG_DIRS", "KNIGHT_OFFSETS", "STRAIGHT_DIRS", "blackKingMoved", "", "getBlackKingMoved", "()Z", "setBlackKingMoved", "(Z)V", "blackRookAMoved", "getBlackRookAMoved", "setBlackRookAMoved", "blackRookHMoved", "getBlackRookHMoved", "setBlackRookHMoved", "enPassantTarget", "", "getEnPassantTarget", "()I", "setEnPassantTarget", "(I)V", "halfMoveClock", "getHalfMoveClock", "setHalfMoveClock", "history", "Lkotlin/collections/ArrayDeque;", "Lcom/example/chess/engine/Board$HistoryEntry;", "getHistory", "()Lkotlin/collections/ArrayDeque;", "sideToMove", "getSideToMove", "setSideToMove", "squares", "getSquares", "()[I", "whiteKingMoved", "getWhiteKingMoved", "setWhiteKingMoved", "whiteRookAMoved", "getWhiteRookAMoved", "setWhiteRookAMoved", "whiteRookHMoved", "getWhiteRookHMoved", "setWhiteRookHMoved", "addPawnMoveWithPromotion", "", "from", "to", "promoRow", "toRow", "moves", "", "Lcom/example/chess/engine/Move;", "captured", "colorAt", "sq", "copy", "findKing", "color", "generateKingMoves", "row", "col", "generateKnightMoves", "generatePawnMoves", "generateSlidingMoves", "dirs", "(IIIILjava/util/List;[[I)V", "inBounds", "isCheckmate", "isDraw", "isInCheck", "isSquareAttacked", "byColor", "isStalemate", "legalMoves", "", "makeMove", "m", "pieceAt", "pseudoLegalMoves", "setupInitial", "unmakeMove", "HistoryEntry", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Board {
    private boolean blackKingMoved;
    private boolean blackRookAMoved;
    private boolean blackRookHMoved;
    private int halfMoveClock;
    private boolean whiteKingMoved;
    private boolean whiteRookAMoved;
    private boolean whiteRookHMoved;
    private final int[] squares = new int[64];
    private int sideToMove = 1;
    private int enPassantTarget = -1;
    private final ArrayDeque<HistoryEntry> history = new ArrayDeque<>();
    private final int[][] KNIGHT_OFFSETS = {new int[]{-2, -1}, new int[]{-2, 1}, new int[]{-1, -2}, new int[]{-1, 2}, new int[]{1, -2}, new int[]{1, 2}, new int[]{2, -1}, new int[]{2, 1}};
    private final int[][] DIAG_DIRS = {new int[]{-1, -1}, new int[]{-1, 1}, new int[]{1, -1}, new int[]{1, 1}};
    private final int[][] STRAIGHT_DIRS = {new int[]{-1, 0}, new int[]{1, 0}, new int[]{0, -1}, new int[]{0, 1}};
    private final int[][] ALL_DIRS = (int[][]) ArraysKt.plus((Object[]) this.DIAG_DIRS, (Object[]) this.STRAIGHT_DIRS);

    public final int[] getSquares() {
        return this.squares;
    }

    public final int getSideToMove() {
        return this.sideToMove;
    }

    public final void setSideToMove(int i) {
        this.sideToMove = i;
    }

    public final boolean getWhiteKingMoved() {
        return this.whiteKingMoved;
    }

    public final void setWhiteKingMoved(boolean z) {
        this.whiteKingMoved = z;
    }

    public final boolean getWhiteRookAMoved() {
        return this.whiteRookAMoved;
    }

    public final void setWhiteRookAMoved(boolean z) {
        this.whiteRookAMoved = z;
    }

    public final boolean getWhiteRookHMoved() {
        return this.whiteRookHMoved;
    }

    public final void setWhiteRookHMoved(boolean z) {
        this.whiteRookHMoved = z;
    }

    public final boolean getBlackKingMoved() {
        return this.blackKingMoved;
    }

    public final void setBlackKingMoved(boolean z) {
        this.blackKingMoved = z;
    }

    public final boolean getBlackRookAMoved() {
        return this.blackRookAMoved;
    }

    public final void setBlackRookAMoved(boolean z) {
        this.blackRookAMoved = z;
    }

    public final boolean getBlackRookHMoved() {
        return this.blackRookHMoved;
    }

    public final void setBlackRookHMoved(boolean z) {
        this.blackRookHMoved = z;
    }

    public final int getEnPassantTarget() {
        return this.enPassantTarget;
    }

    public final void setEnPassantTarget(int i) {
        this.enPassantTarget = i;
    }

    public final int getHalfMoveClock() {
        return this.halfMoveClock;
    }

    public final void setHalfMoveClock(int i) {
        this.halfMoveClock = i;
    }

    public final ArrayDeque<HistoryEntry> getHistory() {
        return this.history;
    }

    /* JADX INFO: compiled from: ChessEngine.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b \n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\b¢\u0006\u0002\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003Jc\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\bHÆ\u0001J\u0013\u0010%\u001a\u00020\b2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0005HÖ\u0001J\t\u0010(\u001a\u00020)HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\r\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012¨\u0006*"}, d2 = {"Lcom/example/chess/engine/Board$HistoryEntry;", "", "move", "Lcom/example/chess/engine/Move;", "prevEnPassant", "", "prevHalfMove", "prevWK", "", "prevWRA", "prevWRH", "prevBK", "prevBRA", "prevBRH", "(Lcom/example/chess/engine/Move;IIZZZZZZ)V", "getMove", "()Lcom/example/chess/engine/Move;", "getPrevBK", "()Z", "getPrevBRA", "getPrevBRH", "getPrevEnPassant", "()I", "getPrevHalfMove", "getPrevWK", "getPrevWRA", "getPrevWRH", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class HistoryEntry {
        private final Move move;
        private final boolean prevBK;
        private final boolean prevBRA;
        private final boolean prevBRH;
        private final int prevEnPassant;
        private final int prevHalfMove;
        private final boolean prevWK;
        private final boolean prevWRA;
        private final boolean prevWRH;

        public final HistoryEntry copy(Move move, int prevEnPassant, int prevHalfMove, boolean prevWK, boolean prevWRA, boolean prevWRH, boolean prevBK, boolean prevBRA, boolean prevBRH) {
            Intrinsics.checkNotNullParameter(move, "move");
            return new HistoryEntry(move, prevEnPassant, prevHalfMove, prevWK, prevWRA, prevWRH, prevBK, prevBRA, prevBRH);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HistoryEntry)) {
                return false;
            }
            HistoryEntry historyEntry = (HistoryEntry) other;
            return Intrinsics.areEqual(this.move, historyEntry.move) && this.prevEnPassant == historyEntry.prevEnPassant && this.prevHalfMove == historyEntry.prevHalfMove && this.prevWK == historyEntry.prevWK && this.prevWRA == historyEntry.prevWRA && this.prevWRH == historyEntry.prevWRH && this.prevBK == historyEntry.prevBK && this.prevBRA == historyEntry.prevBRA && this.prevBRH == historyEntry.prevBRH;
        }

        public int hashCode() {
            return (((((((((((((((this.move.hashCode() * 31) + this.prevEnPassant) * 31) + this.prevHalfMove) * 31) + Board$HistoryEntry$$ExternalSyntheticBackport0.m(this.prevWK)) * 31) + Board$HistoryEntry$$ExternalSyntheticBackport0.m(this.prevWRA)) * 31) + Board$HistoryEntry$$ExternalSyntheticBackport0.m(this.prevWRH)) * 31) + Board$HistoryEntry$$ExternalSyntheticBackport0.m(this.prevBK)) * 31) + Board$HistoryEntry$$ExternalSyntheticBackport0.m(this.prevBRA)) * 31) + Board$HistoryEntry$$ExternalSyntheticBackport0.m(this.prevBRH);
        }

        public String toString() {
            return "HistoryEntry(move=" + this.move + ", prevEnPassant=" + this.prevEnPassant + ", prevHalfMove=" + this.prevHalfMove + ", prevWK=" + this.prevWK + ", prevWRA=" + this.prevWRA + ", prevWRH=" + this.prevWRH + ", prevBK=" + this.prevBK + ", prevBRA=" + this.prevBRA + ", prevBRH=" + this.prevBRH + ")";
        }

        public HistoryEntry(Move move, int prevEnPassant, int prevHalfMove, boolean prevWK, boolean prevWRA, boolean prevWRH, boolean prevBK, boolean prevBRA, boolean prevBRH) {
            Intrinsics.checkNotNullParameter(move, "move");
            this.move = move;
            this.prevEnPassant = prevEnPassant;
            this.prevHalfMove = prevHalfMove;
            this.prevWK = prevWK;
            this.prevWRA = prevWRA;
            this.prevWRH = prevWRH;
            this.prevBK = prevBK;
            this.prevBRA = prevBRA;
            this.prevBRH = prevBRH;
        }

        public final Move getMove() {
            return this.move;
        }

        public final int getPrevEnPassant() {
            return this.prevEnPassant;
        }

        public final int getPrevHalfMove() {
            return this.prevHalfMove;
        }

        public final boolean getPrevWK() {
            return this.prevWK;
        }

        public final boolean getPrevWRA() {
            return this.prevWRA;
        }

        public final boolean getPrevWRH() {
            return this.prevWRH;
        }

        public final boolean getPrevBK() {
            return this.prevBK;
        }

        public final boolean getPrevBRA() {
            return this.prevBRA;
        }

        public final boolean getPrevBRH() {
            return this.prevBRH;
        }
    }

    public final Board copy() {
        Board b = new Board();
        System.arraycopy(this.squares, 0, b.squares, 0, 64);
        b.sideToMove = this.sideToMove;
        b.whiteKingMoved = this.whiteKingMoved;
        b.whiteRookAMoved = this.whiteRookAMoved;
        b.whiteRookHMoved = this.whiteRookHMoved;
        b.blackKingMoved = this.blackKingMoved;
        b.blackRookAMoved = this.blackRookAMoved;
        b.blackRookHMoved = this.blackRookHMoved;
        b.enPassantTarget = this.enPassantTarget;
        b.halfMoveClock = this.halfMoveClock;
        return b;
    }

    public final void setupInitial() {
        java.util.Arrays.fill(this.squares, 0);
        int[] backRank = {4, 2, 3, 5, 6, 3, 2, 4};
        for (int c = 0; c < 8; c++) {
            this.squares[c + 0] = -backRank[c];
            this.squares[c + 8] = -1;
            this.squares[c + 48] = 1;
            this.squares[c + 56] = backRank[c];
        }
        this.sideToMove = 1;
        this.whiteKingMoved = false;
        this.whiteRookAMoved = false;
        this.whiteRookHMoved = false;
        this.blackKingMoved = false;
        this.blackRookAMoved = false;
        this.blackRookHMoved = false;
        this.enPassantTarget = -1;
        this.halfMoveClock = 0;
        this.history.clear();
    }

    public final int pieceAt(int sq) {
        return this.squares[sq];
    }

    public final int colorAt(int sq) {
        int p = this.squares[sq];
        if (p == 0) {
            return 0;
        }
        return p > 0 ? 1 : -1;
    }

    private final boolean inBounds(int row, int col) {
        if (row >= 0 && row < 8) {
            if (col >= 0 && col < 8) {
                return true;
            }
        }
        return false;
    }

    public final List<Move> pseudoLegalMoves(int color) {
        ArrayList moves = new ArrayList();
        for (int sq = 0; sq < 64; sq++) {
            int piece = this.squares[sq];
            if (piece != 0) {
                int pieceColor = piece > 0 ? 1 : -1;
                if (pieceColor == color) {
                    int type = Math.abs(piece);
                    int row = sq / 8;
                    int col = sq % 8;
                    switch (type) {
                        case 1:
                            generatePawnMoves(sq, row, col, color, moves);
                            break;
                        case 2:
                            generateKnightMoves(sq, row, col, color, moves);
                            break;
                        case 3:
                            generateSlidingMoves(sq, row, col, color, moves, this.DIAG_DIRS);
                            break;
                        case 4:
                            generateSlidingMoves(sq, row, col, color, moves, this.STRAIGHT_DIRS);
                            break;
                        case 5:
                            generateSlidingMoves(sq, row, col, color, moves, this.ALL_DIRS);
                            break;
                        case 6:
                            generateKingMoves(sq, row, col, color, moves);
                            break;
                    }
                }
            }
        }
        return moves;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00c0  */
    private final void generatePawnMoves(int sq, int row, int col, int color, List<Move> moves) {
        int oneRow = 0;
        int startRow = 0;
        int i = 0;
        int oneRow2 = 0;
        int startRow2 = 0;
        int i2 = 0;
        int i3 = -1;
        int dir = color == 1 ? -1 : 1;
        int startRow3 = color == 1 ? 6 : 1;
        int promoRow = color == 1 ? 0 : 7;
        int oneRow3 = row + dir;
        if (!inBounds(oneRow3, col) || this.squares[(oneRow3 * 8) + col] != 0) {
            oneRow = oneRow3;
            startRow = startRow3;
        } else {
            oneRow = oneRow3;
            startRow = startRow3;
            addPawnMoveWithPromotion$default(this, sq, (oneRow3 * 8) + col, promoRow, oneRow3, moves, 0, 32, null);
            int twoRow = (dir * 2) + row;
            if (row == startRow && this.squares[(twoRow * 8) + col] == 0) {
                moves.add(new Move(sq, (twoRow * 8) + col, 0, false, false, false, 0, 0, 252, null));
            }
        }
        int startRow4 = 1;
        int[] iArr = {-1, 1};
        int i4 = 0;
        while (i4 < 2) {
            int dc = iArr[i4];
            int nc = col + dc;
            int oneRow4 = oneRow;
            if (!inBounds(oneRow4, nc)) {
                i = startRow4;
                oneRow2 = oneRow4;
                startRow2 = startRow;
                i2 = i3;
            } else {
                int target = (oneRow4 * 8) + nc;
                int targetPiece = this.squares[target];
                if (targetPiece == 0) {
                    i = startRow4;
                    oneRow2 = oneRow4;
                    startRow2 = startRow;
                    i2 = i3;
                    if (target != this.enPassantTarget && targetPiece == 0) {
                        int capturedSq = (row * 8) + nc;
                        moves.add(new Move(sq, target, 0, true, false, false, this.squares[capturedSq], capturedSq, 52, null));
                    }
                } else {
                    if ((targetPiece > 0 ? startRow4 : i3) == color) {
                        i = startRow4;
                        oneRow2 = oneRow4;
                        startRow2 = startRow;
                        i2 = i3;
                        if (target != this.enPassantTarget) {
                        }
                    } else {
                        oneRow2 = oneRow4;
                        i = startRow4;
                        startRow2 = startRow;
                        i2 = i3;
                        addPawnMoveWithPromotion(sq, target, promoRow, oneRow2, moves, targetPiece);
                    }
                }
            }
            i4++;
            startRow = startRow2;
            oneRow = oneRow2;
            startRow4 = i;
            i3 = i2;
        }
    }

    static /* synthetic */ void addPawnMoveWithPromotion$default(Board board, int i, int i2, int i3, int i4, List list, int i5, int i6, Object obj) {
        if ((i6 & 32) != 0) {
            i5 = 0;
        }
        board.addPawnMoveWithPromotion(i, i2, i3, i4, list, i5);
    }

    private final void addPawnMoveWithPromotion(int from, int to, int promoRow, int toRow, List<Move> moves, int captured) {
        if (toRow != promoRow) {
            moves.add(new Move(from, to, 0, false, false, false, captured, captured != 0 ? to : -1, 60, null));
            return;
        }
        int[] iArr = {5, 4, 3, 2};
        for (int i = 0; i < 4; i++) {
            int promo = iArr[i];
            moves.add(new Move(from, to, promo, false, false, false, captured, captured != 0 ? to : -1, 56, null));
        }
    }

    private final void generateKnightMoves(int sq, int row, int col, int color, List<Move> moves) {
        for (int[] off : this.KNIGHT_OFFSETS) {
            int nr = row + off[0];
            int nc = col + off[1];
            if (inBounds(nr, nc)) {
                int target = (nr * 8) + nc;
                int targetPiece = this.squares[target];
                if (targetPiece != 0) {
                    if ((targetPiece <= 0 ? -1 : 1) != color) {
                    }
                }
                moves.add(new Move(sq, target, 0, false, false, false, targetPiece, targetPiece != 0 ? target : -1, 60, null));
            }
        }
    }

    private final void generateSlidingMoves(int sq, int row, int col, int color, List<Move> moves, int[][] dirs) {
        for (int[] dir : dirs) {
            int nr = row + dir[0];
            int i = 1;
            for (int nc = col + dir[1]; inBounds(nr, nc); nc += dir[1]) {
                int target = (nr * 8) + nc;
                int targetPiece = this.squares[target];
                if (targetPiece == 0) {
                    moves.add(new Move(sq, target, 0, false, false, false, 0, 0, 252, null));
                    nr += dir[0];
                    i = 1;
                } else {
                    if (targetPiece <= 0) {
                        i = -1;
                    }
                    if (i == color) {
                        break;
                    }
                    moves.add(new Move(sq, target, 0, false, false, false, targetPiece, target, 60, null));
                    break;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002d  */
    /* JADX WARN: Code duplicated, block: B:19:0x0031  */
    /* JADX WARN: Code duplicated, block: B:20:0x0034  */
    private final void generateKingMoves(int sq, int row, int col, int color, List<Move> moves) {
        int i = 0;
        int dr = -1;
        while (true) {
            if (dr >= 2) {
                break;
            }
            int dc = -1;
            for (int i2 = 2; dc < i2; i2 = 2) {
                if (dr != 0 || dc != 0) {
                    int nr = row + dr;
                    int nc = col + dc;
                    if (inBounds(nr, nc)) {
                        int target = (nr * 8) + nc;
                        int targetPiece = this.squares[target];
                        if (targetPiece != 0) {
                            if ((targetPiece > 0 ? 1 : -1) != color) {
                                if (targetPiece != 0) {
                                    i = target;
                                } else {
                                    i = -1;
                                }
                                moves.add(new Move(sq, target, 0, false, false, false, targetPiece, i, 60, null));
                            }
                        } else {
                            if (targetPiece != 0) {
                                i = target;
                            } else {
                                i = -1;
                            }
                            moves.add(new Move(sq, target, 0, false, false, false, targetPiece, i, 60, null));
                        }
                    }
                }
                dc++;
            }
            dr++;
        }
        int homeRow = color == 1 ? 7 : 0;
        if (sq == (homeRow * 8) + 4 && !isInCheck(color)) {
            boolean kingMoved = color == 1 ? this.whiteKingMoved : this.blackKingMoved;
            boolean rookAMoved = color == 1 ? this.whiteRookAMoved : this.blackRookAMoved;
            boolean rookHMoved = color == 1 ? this.whiteRookHMoved : this.blackRookHMoved;
            if (!kingMoved) {
                if (!rookHMoved && this.squares[(homeRow * 8) + 5] == 0 && this.squares[(homeRow * 8) + 6] == 0 && Math.abs(this.squares[(homeRow * 8) + 7]) == 4 && !isSquareAttacked((homeRow * 8) + 5, -color) && !isSquareAttacked((homeRow * 8) + 6, -color)) {
                    moves.add(new Move(sq, (homeRow * 8) + 6, 0, false, true, false, 0, 0, 236, null));
                }
                if (!rookAMoved && this.squares[(homeRow * 8) + 3] == 0 && this.squares[(homeRow * 8) + 2] == 0 && this.squares[(homeRow * 8) + 1] == 0 && Math.abs(this.squares[(homeRow * 8) + 0]) == 4 && !isSquareAttacked((homeRow * 8) + 3, -color) && !isSquareAttacked((homeRow * 8) + 2, -color)) {
                    moves.add(new Move(sq, (homeRow * 8) + 2, 0, false, false, true, 0, 0, 220, null));
                }
            }
        }
    }

    public final boolean isSquareAttacked(int sq, int byColor) {
        int row = sq / 8;
        int col = sq % 8;
        int pawnDir = byColor == 1 ? 1 : -1;
        int[] iArr = {-1, 1};
        char c = 0;
        for (int i = 0; i < 2; i++) {
            int dc = iArr[i];
            int nr = row + pawnDir;
            int nc = col + dc;
            if (inBounds(nr, nc) && this.squares[(nr * 8) + nc] == byColor * 1) {
                return true;
            }
        }
        for (int[] off : this.KNIGHT_OFFSETS) {
            int nr2 = off[0] + row;
            int nc2 = off[1] + col;
            if (inBounds(nr2, nc2) && this.squares[(nr2 * 8) + nc2] == byColor * 2) {
                return true;
            }
        }
        for (int dr = -1; dr < 2; dr++) {
            for (int dc2 = -1; dc2 < 2; dc2++) {
                if (dr != 0 || dc2 != 0) {
                    int nr3 = row + dr;
                    int nc3 = col + dc2;
                    if (inBounds(nr3, nc3) && this.squares[(nr3 * 8) + nc3] == byColor * 6) {
                        return true;
                    }
                }
            }
        }
        int[][] iArr2 = this.DIAG_DIRS;
        int length = iArr2.length;
        int i2 = 0;
        while (i2 < length) {
            int[] dir = iArr2[i2];
            int nr4 = dir[c] + row;
            for (int nc4 = dir[1] + col; inBounds(nr4, nc4); nc4 += dir[1]) {
                int p = this.squares[(nr4 * 8) + nc4];
                if (p != 0) {
                    int t = Math.abs(p);
                    if ((p > 0 ? 1 : -1) != byColor || (t != 3 && t != 5)) {
                        break;
                    }
                    return true;
                }
                nr4 += dir[0];
            }
            i2++;
            c = 0;
        }
        for (int[] dir2 : this.STRAIGHT_DIRS) {
            int nr5 = dir2[0] + row;
            for (int nc5 = dir2[1] + col; inBounds(nr5, nc5); nc5 += dir2[1]) {
                int p2 = this.squares[(nr5 * 8) + nc5];
                if (p2 != 0) {
                    int t2 = Math.abs(p2);
                    if ((p2 > 0 ? 1 : -1) != byColor || (t2 != 4 && t2 != 5)) {
                        break;
                    }
                    return true;
                }
                nr5 += dir2[0];
            }
        }
        return false;
    }

    public final int findKing(int color) {
        for (int sq = 0; sq < 64; sq++) {
            if (this.squares[sq] == color * 6) {
                return sq;
            }
        }
        return -1;
    }

    public final boolean isInCheck(int color) {
        int kingSq = findKing(color);
        if (kingSq == -1) {
            return false;
        }
        return isSquareAttacked(kingSq, -color);
    }

    public final List<Move> legalMoves(int color) {
        List<Move> listPseudoLegalMoves = pseudoLegalMoves(color);
        ArrayList legal = new ArrayList();
        for (Move m : listPseudoLegalMoves) {
            makeMove(m);
            if (!isInCheck(color)) {
                legal.add(m);
            }
            unmakeMove();
        }
        return legal;
    }

    public final void makeMove(Move m) {
        boolean z = false;
        int to = 0;
        Intrinsics.checkNotNullParameter(m, "m");
        int movingPiece = this.squares[m.getFrom()];
        int color = movingPiece > 0 ? 1 : -1;
        this.history.addLast(new HistoryEntry(m, this.enPassantTarget, this.halfMoveClock, this.whiteKingMoved, this.whiteRookAMoved, this.whiteRookHMoved, this.blackKingMoved, this.blackRookAMoved, this.blackRookHMoved));
        int i = 0;
        if (m.isEnPassant()) {
            this.squares[m.getCapturedSquare()] = 0;
        }
        this.squares[m.getTo()] = m.getPromotion() != 0 ? m.getPromotion() * color : movingPiece;
        this.squares[m.getFrom()] = 0;
        if (m.isCastleKingSide()) {
            int homeRow = m.getFrom() / 8;
            this.squares[(homeRow * 8) + 5] = this.squares[(homeRow * 8) + 7];
            this.squares[(homeRow * 8) + 7] = 0;
        } else if (m.isCastleQueenSide()) {
            int homeRow2 = m.getFrom() / 8;
            this.squares[(homeRow2 * 8) + 3] = this.squares[(homeRow2 * 8) + 0];
            this.squares[(homeRow2 * 8) + 0] = 0;
        }
        int type = Math.abs(movingPiece);
        if (type != 6) {
            z = true;
        } else {
            z = true;
            if (color == 1) {
                this.whiteKingMoved = true;
            } else {
                this.blackKingMoved = true;
            }
        }
        if (type == 4) {
            if (color == 1) {
                if (m.getFrom() == 56) {
                    this.whiteRookAMoved = z;
                }
                if (m.getFrom() == 63) {
                    this.whiteRookHMoved = z;
                }
            } else {
                if (m.getFrom() == 0) {
                    this.blackRookAMoved = z;
                }
                if (m.getFrom() == 7) {
                    this.blackRookHMoved = z;
                }
            }
        }
        if (m.getTo() == 56) {
            this.whiteRookAMoved = z;
        }
        if (m.getTo() == 63) {
            this.whiteRookHMoved = z;
        }
        if (m.getTo() == 0) {
            this.blackRookAMoved = z;
        }
        if (m.getTo() == 7) {
            this.blackRookHMoved = z;
        }
        if (type == 1 && Math.abs((m.getTo() / 8) - (m.getFrom() / 8)) == 2) {
            to = ((((m.getTo() / 8) + (m.getFrom() / 8)) / 2) * 8) + (m.getFrom() % 8);
        } else {
            to = -1;
        }
        this.enPassantTarget = to;
        if (type != 1 && m.getCapturedPiece() == 0) {
            i = this.halfMoveClock + 1;
        }
        this.halfMoveClock = i;
        this.sideToMove = -this.sideToMove;
    }

    public final void unmakeMove() {
        HistoryEntry entry = this.history.removeLast();
        Move m = entry.getMove();
        this.sideToMove = -this.sideToMove;
        int color = this.sideToMove;
        int movedPiece = m.getPromotion() != 0 ? color * 1 : this.squares[m.getTo()];
        this.squares[m.getFrom()] = movedPiece;
        this.squares[m.getTo()] = 0;
        if (m.isEnPassant()) {
            this.squares[m.getCapturedSquare()] = m.getCapturedPiece();
        } else if (m.getCapturedPiece() != 0) {
            this.squares[m.getTo()] = m.getCapturedPiece();
        }
        if (m.isCastleKingSide()) {
            int homeRow = m.getFrom() / 8;
            this.squares[(homeRow * 8) + 7] = this.squares[(homeRow * 8) + 5];
            this.squares[(homeRow * 8) + 5] = 0;
        } else if (m.isCastleQueenSide()) {
            int homeRow2 = m.getFrom() / 8;
            this.squares[(homeRow2 * 8) + 0] = this.squares[(homeRow2 * 8) + 3];
            this.squares[(homeRow2 * 8) + 3] = 0;
        }
        this.enPassantTarget = entry.getPrevEnPassant();
        this.halfMoveClock = entry.getPrevHalfMove();
        this.whiteKingMoved = entry.getPrevWK();
        this.whiteRookAMoved = entry.getPrevWRA();
        this.whiteRookHMoved = entry.getPrevWRH();
        this.blackKingMoved = entry.getPrevBK();
        this.blackRookAMoved = entry.getPrevBRA();
        this.blackRookHMoved = entry.getPrevBRH();
    }

    public final boolean isCheckmate(int color) {
        return isInCheck(color) && legalMoves(color).isEmpty();
    }

    public final boolean isStalemate(int color) {
        return !isInCheck(color) && legalMoves(color).isEmpty();
    }

    public final boolean isDraw() {
        return this.halfMoveClock >= 100;
    }
}

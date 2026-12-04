package com.example.chess.engine;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ChessEngine.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003JY\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000e¨\u0006\""}, d2 = {"Lcom/example/chess/engine/Move;", "", "from", "", "to", "promotion", "isEnPassant", "", "isCastleKingSide", "isCastleQueenSide", "capturedPiece", "capturedSquare", "(IIIZZZII)V", "getCapturedPiece", "()I", "getCapturedSquare", "getFrom", "()Z", "getPromotion", "getTo", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class Move {
    private final int capturedPiece;
    private final int capturedSquare;
    private final int from;
    private final boolean isCastleKingSide;
    private final boolean isCastleQueenSide;
    private final boolean isEnPassant;
    private final int promotion;
    private final int to;

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsEnPassant() {
        return this.isEnPassant;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsCastleKingSide() {
        return this.isCastleKingSide;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsCastleQueenSide() {
        return this.isCastleQueenSide;
    }

    public final Move copy(int from, int to, int promotion, boolean isEnPassant, boolean isCastleKingSide, boolean isCastleQueenSide, int capturedPiece, int capturedSquare) {
        return new Move(from, to, promotion, isEnPassant, isCastleKingSide, isCastleQueenSide, capturedPiece, capturedSquare);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Move)) {
            return false;
        }
        Move move = (Move) other;
        return this.from == move.from && this.to == move.to && this.promotion == move.promotion && this.isEnPassant == move.isEnPassant && this.isCastleKingSide == move.isCastleKingSide && this.isCastleQueenSide == move.isCastleQueenSide && this.capturedPiece == move.capturedPiece && this.capturedSquare == move.capturedSquare;
    }

    public int hashCode() {
        return (((((((((((((this.from * 31) + this.to) * 31) + this.promotion) * 31) + Board$HistoryEntry$$ExternalSyntheticBackport0.m(this.isEnPassant)) * 31) + Board$HistoryEntry$$ExternalSyntheticBackport0.m(this.isCastleKingSide)) * 31) + Board$HistoryEntry$$ExternalSyntheticBackport0.m(this.isCastleQueenSide)) * 31) + this.capturedPiece) * 31) + this.capturedSquare;
    }

    public String toString() {
        return "Move(from=" + this.from + ", to=" + this.to + ", promotion=" + this.promotion + ", isEnPassant=" + this.isEnPassant + ", isCastleKingSide=" + this.isCastleKingSide + ", isCastleQueenSide=" + this.isCastleQueenSide + ", capturedPiece=" + this.capturedPiece + ", capturedSquare=" + this.capturedSquare + ")";
    }

    public Move(int from, int to, int promotion, boolean isEnPassant, boolean isCastleKingSide, boolean isCastleQueenSide, int capturedPiece, int capturedSquare) {
        this.from = from;
        this.to = to;
        this.promotion = promotion;
        this.isEnPassant = isEnPassant;
        this.isCastleKingSide = isCastleKingSide;
        this.isCastleQueenSide = isCastleQueenSide;
        this.capturedPiece = capturedPiece;
        this.capturedSquare = capturedSquare;
    }

    public /* synthetic */ Move(int i, int i2, int i3, boolean z, boolean z2, boolean z3, int i4, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, (i6 & 4) != 0 ? 0 : i3, (i6 & 8) != 0 ? false : z, (i6 & 16) != 0 ? false : z2, (i6 & 32) != 0 ? false : z3, (i6 & 64) != 0 ? 0 : i4, (i6 & 128) != 0 ? -1 : i5);
    }

    public final int getFrom() {
        return this.from;
    }

    public final int getTo() {
        return this.to;
    }

    public final int getPromotion() {
        return this.promotion;
    }

    public final boolean isEnPassant() {
        return this.isEnPassant;
    }

    public final boolean isCastleKingSide() {
        return this.isCastleKingSide;
    }

    public final boolean isCastleQueenSide() {
        return this.isCastleQueenSide;
    }

    public final int getCapturedPiece() {
        return this.capturedPiece;
    }

    public final int getCapturedSquare() {
        return this.capturedSquare;
    }
}

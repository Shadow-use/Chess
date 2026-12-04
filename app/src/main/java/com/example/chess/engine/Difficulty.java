package com.example.chess.engine;

import kotlin.Metadata;

/* JADX INFO: compiled from: ChessAI.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/example/chess/engine/Difficulty;", "", "depth", "", "randomness", "(Ljava/lang/String;III)V", "getDepth", "()I", "getRandomness", "EASY", "MEDIUM", "HARD", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum Difficulty {
    EASY(1, 40),
    MEDIUM(2, 15),
    HARD(3, 0);

    private final int depth;
    private final int randomness;

    Difficulty(int depth, int randomness) {
        this.depth = depth;
        this.randomness = randomness;
    }

    public final int getDepth() {
        return this.depth;
    }

    public final int getRandomness() {
        return this.randomness;
    }
}

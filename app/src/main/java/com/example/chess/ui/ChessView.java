package com.example.chess.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.core.view.ViewCompat;
import com.example.chess.engine.Board;
import com.example.chess.engine.Move;
import com.example.chess.engine.San;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ChessView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001GB\u001b\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020!H\u0002J\u0010\u0010;\u001a\u0002092\u0006\u0010<\u001a\u00020=H\u0014J(\u0010>\u001a\u0002092\u0006\u0010?\u001a\u00020\t2\u0006\u0010@\u001a\u00020\t2\u0006\u0010A\u001a\u00020\t2\u0006\u0010B\u001a\u00020\tH\u0014J\u0010\u0010C\u001a\u00020\u001b2\u0006\u0010D\u001a\u00020EH\u0016J\u0006\u0010F\u001a\u000209R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR(\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010 \u001a\u0004\u0018\u00010!@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u000e\u0010'\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020!0)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010+\u001a\u0004\u0018\u00010,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u000e\u00101\u001a\u000202X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000202X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u00107\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006H"}, d2 = {"Lcom/example/chess/ui/ChessView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "blackGlyphs", "", "", "", "board", "Lcom/example/chess/engine/Board;", "getBoard", "()Lcom/example/chess/engine/Board;", "setBoard", "(Lcom/example/chess/engine/Board;)V", "cellSize", "", "checkColor", "darkColor", "humanColor", "getHumanColor", "()I", "setHumanColor", "(I)V", "interactionEnabled", "", "getInteractionEnabled", "()Z", "setInteractionEnabled", "(Z)V", "value", "Lcom/example/chess/engine/Move;", "lastMove", "getLastMove", "()Lcom/example/chess/engine/Move;", "setLastMove", "(Lcom/example/chess/engine/Move;)V", "lastMoveColor", "legalTargetsForSelected", "", "lightColor", "listener", "Lcom/example/chess/ui/ChessView$Listener;", "getListener", "()Lcom/example/chess/ui/ChessView$Listener;", "setListener", "(Lcom/example/chess/ui/ChessView$Listener;)V", "paint", "Landroid/graphics/Paint;", "piecePaint", "selectedColor", "selectedSquare", "targetColor", "whiteGlyphs", "applyMove", "", "move", "onDraw", "canvas", "Landroid/graphics/Canvas;", "onSizeChanged", "w", "h", "oldw", "oldh", "onTouchEvent", NotificationCompat.CATEGORY_EVENT, "Landroid/view/MotionEvent;", "refresh", "Listener", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ChessView extends View {
    private final Map<Integer, String> blackGlyphs;
    private Board board;
    private float cellSize;
    private final int checkColor;
    private final int darkColor;
    private int humanColor;
    private boolean interactionEnabled;
    private Move lastMove;
    private final int lastMoveColor;
    private List<Move> legalTargetsForSelected;
    private final int lightColor;
    private Listener listener;
    private final Paint paint;
    private final Paint piecePaint;
    private final int selectedColor;
    private int selectedSquare;
    private final int targetColor;
    private final Map<Integer, String> whiteGlyphs;

    /* JADX INFO: compiled from: ChessView.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J$\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00030\fH&¨\u0006\r"}, d2 = {"Lcom/example/chess/ui/ChessView$Listener;", "", "onHumanMoveMade", "", "move", "Lcom/example/chess/engine/Move;", "san", "", "onPromotionNeeded", "color", "", "onChosen", "Lkotlin/Function1;", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface Listener {
        void onHumanMoveMade(Move move, String san);

        void onPromotionNeeded(int color, Function1<? super Integer, Unit> onChosen);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ChessView(Context context) {
        this(context, null, 2, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ChessView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChessView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Board $this$board_u24lambda_u240 = new Board();
        $this$board_u24lambda_u240.setupInitial();
        this.board = $this$board_u24lambda_u240;
        this.interactionEnabled = true;
        this.humanColor = 1;
        this.selectedSquare = -1;
        this.legalTargetsForSelected = CollectionsKt.emptyList();
        this.lightColor = Color.parseColor("#EEEED2");
        this.darkColor = Color.parseColor("#769656");
        this.selectedColor = Color.parseColor("#F6F669");
        this.targetColor = Color.parseColor("#66000000");
        this.checkColor = Color.parseColor("#E06666");
        this.lastMoveColor = Color.parseColor("#809ECAE8");
        this.paint = new Paint(1);
        Paint $this$piecePaint_u24lambda_u241 = new Paint(1);
        $this$piecePaint_u24lambda_u241.setTextAlign(Paint.Align.CENTER);
        this.piecePaint = $this$piecePaint_u24lambda_u241;
        this.whiteGlyphs = MapsKt.mapOf(TuplesKt.to(1, "♙"), TuplesKt.to(2, "♘"), TuplesKt.to(3, "♗"), TuplesKt.to(4, "♖"), TuplesKt.to(5, "♕"), TuplesKt.to(6, "♔"));
        this.blackGlyphs = MapsKt.mapOf(TuplesKt.to(1, "♟"), TuplesKt.to(2, "♞"), TuplesKt.to(3, "♝"), TuplesKt.to(4, "♜"), TuplesKt.to(5, "♛"), TuplesKt.to(6, "♚"));
    }

    public final Board getBoard() {
        return this.board;
    }

    public final void setBoard(Board board) {
        Intrinsics.checkNotNullParameter(board, "<set-?>");
        this.board = board;
    }

    public final Listener getListener() {
        return this.listener;
    }

    public final void setListener(Listener listener) {
        this.listener = listener;
    }

    public final boolean getInteractionEnabled() {
        return this.interactionEnabled;
    }

    public final void setInteractionEnabled(boolean z) {
        this.interactionEnabled = z;
    }

    public final int getHumanColor() {
        return this.humanColor;
    }

    public final void setHumanColor(int i) {
        this.humanColor = i;
    }

    public final Move getLastMove() {
        return this.lastMove;
    }

    public final void setLastMove(Move value) {
        this.lastMove = value;
        invalidate();
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        this.cellSize = Math.min(w, h) / 8.0f;
        this.piecePaint.setTextSize(this.cellSize * 0.75f);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Map<Integer, String> map = null;
        Integer numValueOf = null;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        int checkedKingSq = this.board.isInCheck(this.board.getSideToMove()) ? this.board.findKing(this.board.getSideToMove()) : -1;
        Move lm = this.lastMove;
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                int sq = (row * 8) + col;
                boolean isLight = (row + col) % 2 == 0;
                this.paint.setColor(isLight ? this.lightColor : this.darkColor);
                float left = col * this.cellSize;
                float top = row * this.cellSize;
                canvas.drawRect(left, top, left + this.cellSize, top + this.cellSize, this.paint);
                if (lm != null && (sq == lm.getFrom() || sq == lm.getTo())) {
                    this.paint.setColor(this.lastMoveColor);
                    canvas.drawRect(left, top, left + this.cellSize, top + this.cellSize, this.paint);
                }
                if (sq == checkedKingSq) {
                    this.paint.setColor(this.checkColor);
                    canvas.drawRect(left, top, left + this.cellSize, top + this.cellSize, this.paint);
                }
                if (sq == this.selectedSquare) {
                    this.paint.setColor(this.selectedColor);
                    canvas.drawRect(left, top, left + this.cellSize, top + this.cellSize, this.paint);
                }
            }
        }
        this.paint.setColor(this.targetColor);
        for (Move m : this.legalTargetsForSelected) {
            int row2 = m.getTo() / 8;
            int col2 = m.getTo() % 8;
            float f = 2;
            float cx = (col2 * this.cellSize) + (this.cellSize / f);
            float cy = (row2 * this.cellSize) + (this.cellSize / f);
            canvas.drawCircle(cx, cy, this.cellSize * 0.15f, this.paint);
        }
        for (int sq2 = 0; sq2 < 64; sq2++) {
            int piece = this.board.getSquares()[sq2];
            if (piece != 0) {
                int row3 = sq2 / 8;
                int col3 = sq2 % 8;
                if (piece > 0) {
                    map = this.whiteGlyphs;
                    numValueOf = Integer.valueOf(piece);
                } else {
                    map = this.blackGlyphs;
                    numValueOf = Integer.valueOf(-piece);
                }
                String glyph = map.get(numValueOf);
                float f2 = 2;
                float cx2 = (col3 * this.cellSize) + (this.cellSize / f2);
                float cy2 = ((row3 * this.cellSize) + (this.cellSize / f2)) - ((this.piecePaint.descent() + this.piecePaint.ascent()) / f2);
                this.piecePaint.setColor(ViewCompat.MEASURED_STATE_MASK);
                canvas.drawText(glyph == null ? "" : glyph, cx2, cy2, this.piecePaint);
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() != 0 || !this.interactionEnabled || this.cellSize <= 0.0f) {
            return true;
        }
        int col = RangesKt.coerceIn((int) (event.getX() / this.cellSize), 0, 7);
        int row = RangesKt.coerceIn((int) (event.getY() / this.cellSize), 0, 7);
        int tappedSq = (row * 8) + col;
        if (this.selectedSquare == -1) {
            int piece = this.board.getSquares()[tappedSq];
            if (piece != 0 && this.board.colorAt(tappedSq) == this.board.getSideToMove() && this.board.getSideToMove() == this.humanColor) {
                this.selectedSquare = tappedSq;
                Iterable $this$filter$iv = this.board.legalMoves(this.board.getSideToMove());
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    Move it = (Move) element$iv$iv;
                    if (it.getFrom() == tappedSq) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                this.legalTargetsForSelected = (List) destination$iv$iv;
                invalidate();
            }
            return true;
        }
        if (tappedSq == this.selectedSquare) {
            this.selectedSquare = -1;
            this.legalTargetsForSelected = CollectionsKt.emptyList();
            invalidate();
            return true;
        }
        Iterable $this$filter$iv2 = this.legalTargetsForSelected;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv2) {
            Move it2 = (Move) element$iv$iv2;
            if (it2.getTo() == tappedSq) {
                destination$iv$iv2.add(element$iv$iv2);
            }
        }
        final List matching = (List) destination$iv$iv2;
        if (!matching.isEmpty()) {
            if (matching.size() == 1) {
                applyMove((Move) matching.get(0));
                return true;
            }
            int color = this.board.getSideToMove();
            Listener listener = this.listener;
            if (listener != null) {
                listener.onPromotionNeeded(color, new Function1<Integer, Unit>() { // from class: com.example.chess.ui.ChessView.onTouchEvent.3
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                        invoke(num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(int chosenType) {
                        Object element$iv;
                        Move it3 = null;
                        Iterable $this$firstOrNull$iv = matching;
                        Iterator it4 = $this$firstOrNull$iv.iterator();
                        do {
                            if (!it4.hasNext()) {
                                element$iv = null;
                                break;
                            } else {
                                element$iv = it4.next();
                                it3 = (Move) element$iv;
                            }
                        } while (!(it3.getPromotion() == chosenType));
                        Move move = (Move) element$iv;
                        if (move == null) {
                            move = (Move) CollectionsKt.first((List) matching);
                        }
                        Move chosen = move;
                        ChessView.this.applyMove(chosen);
                    }
                });
                return true;
            }
            return true;
        }
        int piece2 = this.board.getSquares()[tappedSq];
        if (piece2 != 0 && this.board.colorAt(tappedSq) == this.board.getSideToMove()) {
            this.selectedSquare = tappedSq;
            Iterable $this$filter$iv3 = this.board.legalMoves(this.board.getSideToMove());
            Collection destination$iv$iv3 = new ArrayList();
            for (Object element$iv$iv3 : $this$filter$iv3) {
                Move it3 = (Move) element$iv$iv3;
                int col2 = col;
                if (it3.getFrom() == tappedSq) {
                    destination$iv$iv3.add(element$iv$iv3);
                }
                col = col2;
            }
            this.legalTargetsForSelected = (List) destination$iv$iv3;
            invalidate();
            return true;
        }
        this.selectedSquare = -1;
        this.legalTargetsForSelected = CollectionsKt.emptyList();
        invalidate();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyMove(Move move) {
        String baseSan = San.INSTANCE.baseSan(this.board, move);
        this.board.makeMove(move);
        String suffix = San.INSTANCE.checkSuffix(this.board, this.board.getSideToMove());
        String fullSan = baseSan + suffix;
        this.selectedSquare = -1;
        this.legalTargetsForSelected = CollectionsKt.emptyList();
        setLastMove(move);
        invalidate();
        Listener listener = this.listener;
        if (listener != null) {
            listener.onHumanMoveMade(move, fullSan);
        }
    }

    public final void refresh() {
        this.selectedSquare = -1;
        this.legalTargetsForSelected = CollectionsKt.emptyList();
        invalidate();
    }
}

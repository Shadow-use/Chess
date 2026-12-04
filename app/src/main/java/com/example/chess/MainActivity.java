package com.example.chess;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;
import com.example.chess.engine.Board;
import com.example.chess.engine.ChessAI;
import com.example.chess.engine.Difficulty;
import com.example.chess.engine.Move;
import com.example.chess.engine.San;
import com.example.chess.ui.ChessView;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0017\u001a\u00020\u000bH\u0002J\u0010\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0012\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0014J\u0018\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u000bH\u0016J$\u0010$\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020&2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u001d0(H\u0016J\b\u0010)\u001a\u00020\u001dH\u0002J\b\u0010*\u001a\u00020\u001dH\u0002J\b\u0010+\u001a\u00020\u001dH\u0002J\b\u0010,\u001a\u00020\u001dH\u0002J\b\u0010-\u001a\u00020\u001dH\u0002J\b\u0010.\u001a\u00020\u001dH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/example/chess/MainActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "Lcom/example/chess/ui/ChessView$Listener;", "()V", "aiThinking", "", "chessView", "Lcom/example/chess/ui/ChessView;", "difficulty", "Lcom/example/chess/engine/Difficulty;", "difficultyLabel", "", "difficultySpinner", "Landroid/widget/Spinner;", "mainHandler", "Landroid/os/Handler;", "movesScroll", "Landroid/widget/ScrollView;", "movesText", "Landroid/widget/TextView;", "sanMoves", "", "statusText", "buildPgn", "currentResultTag", "board", "Lcom/example/chess/engine/Board;", "isGameOver", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onHumanMoveMade", "move", "Lcom/example/chess/engine/Move;", "san", "onPromotionNeeded", "color", "", "onChosen", "Lkotlin/Function1;", "runAiTurn", "saveGame", "startNewGame", "undoLastRound", "updateMovesText", "updateStatus", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MainActivity extends AppCompatActivity implements ChessView.Listener {
    private boolean aiThinking;
    private ChessView chessView;
    private Spinner difficultySpinner;
    private ScrollView movesScroll;
    private TextView movesText;
    private TextView statusText;
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private Difficulty difficulty = Difficulty.MEDIUM;
    private String difficultyLabel = "Середній";
    private final List<String> sanMoves = new ArrayList();

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        View viewFindViewById = findViewById(R.id.chessView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.chessView = (ChessView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.statusText);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.statusText = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.movesText);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.movesText = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.movesScroll);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.movesScroll = (ScrollView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.difficultySpinner);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.difficultySpinner = (Spinner) viewFindViewById5;
        final List labels = CollectionsKt.listOf((Object[]) new String[]{"Легкий", "Середній", "Важкий"});
        Spinner spinner = this.difficultySpinner;
        ChessView chessView = null;
        if (spinner == null) {
            Intrinsics.throwUninitializedPropertyAccessException("difficultySpinner");
            spinner = null;
        }
        spinner.setAdapter((SpinnerAdapter) new ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, labels));
        Spinner spinner2 = this.difficultySpinner;
        if (spinner2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("difficultySpinner");
            spinner2 = null;
        }
        spinner2.setSelection(1);
        Spinner spinner3 = this.difficultySpinner;
        if (spinner3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("difficultySpinner");
            spinner3 = null;
        }
        spinner3.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: com.example.chess.MainActivity.onCreate.1
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                Difficulty difficulty = null;
                MainActivity.this.difficultyLabel = (String) labels.get(position);
                MainActivity mainActivity = MainActivity.this;
                switch (position) {
                    case 0:
                        difficulty = Difficulty.EASY;
                        break;
                    case 1:
                    default:
                        difficulty = Difficulty.MEDIUM;
                        break;
                    case 2:
                        difficulty = Difficulty.HARD;
                        break;
                }
                mainActivity.difficulty = difficulty;
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
        ChessView chessView2 = this.chessView;
        if (chessView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chessView");
            chessView2 = null;
        }
        chessView2.setListener(this);
        ChessView chessView3 = this.chessView;
        if (chessView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chessView");
        } else {
            chessView = chessView3;
        }
        chessView.setHumanColor(1);
        ((Button) findViewById(R.id.newGameButton)).setOnClickListener(new View.OnClickListener() { // from class: com.example.chess.MainActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$0(MainActivity.this, view);
            }
        });
        ((Button) findViewById(R.id.undoButton)).setOnClickListener(new View.OnClickListener() { // from class: com.example.chess.MainActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$1(MainActivity.this, view);
            }
        });
        ((Button) findViewById(R.id.saveButton)).setOnClickListener(new View.OnClickListener() { // from class: com.example.chess.MainActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$2(MainActivity.this, view);
            }
        });
        startNewGame();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.startNewGame();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.undoLastRound();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$2(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.saveGame();
    }

    private final void startNewGame() {
        ChessView chessView = this.chessView;
        ChessView chessView2 = null;
        if (chessView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chessView");
            chessView = null;
        }
        Board $this$startNewGame_u24lambda_u243 = new Board();
        $this$startNewGame_u24lambda_u243.setupInitial();
        chessView.setBoard($this$startNewGame_u24lambda_u243);
        ChessView chessView3 = this.chessView;
        if (chessView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chessView");
            chessView3 = null;
        }
        chessView3.setInteractionEnabled(true);
        ChessView chessView4 = this.chessView;
        if (chessView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chessView");
            chessView4 = null;
        }
        chessView4.setLastMove(null);
        this.sanMoves.clear();
        ChessView chessView5 = this.chessView;
        if (chessView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chessView");
        } else {
            chessView2 = chessView5;
        }
        chessView2.refresh();
        updateMovesText();
        updateStatus();
    }

    private final void undoLastRound() {
        if (this.aiThinking) {
            return;
        }
        ChessView chessView = this.chessView;
        ChessView chessView2 = null;
        if (chessView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chessView");
            chessView = null;
        }
        Board board = chessView.getBoard();
        int originalSize = board.getHistory().size();
        int toRemove = 2;
        if (originalSize < 2) {
            toRemove = originalSize == 1 ? 1 : 0;
        }
        for (int i = 0; i < toRemove; i++) {
            board.unmakeMove();
        }
        for (int i2 = 0; i2 < toRemove; i2++) {
            if (!this.sanMoves.isEmpty()) {
                this.sanMoves.remove(this.sanMoves.size() - 1);
            }
        }
        ChessView chessView3 = this.chessView;
        if (chessView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chessView");
            chessView3 = null;
        }
        Board.HistoryEntry historyEntryLastOrNull = board.getHistory().lastOrNull();
        chessView3.setLastMove(historyEntryLastOrNull != null ? historyEntryLastOrNull.getMove() : null);
        ChessView chessView4 = this.chessView;
        if (chessView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chessView");
            chessView4 = null;
        }
        chessView4.setInteractionEnabled(true);
        ChessView chessView5 = this.chessView;
        if (chessView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chessView");
        } else {
            chessView2 = chessView5;
        }
        chessView2.refresh();
        updateMovesText();
        updateStatus();
    }

    @Override // com.example.chess.ui.ChessView.Listener
    public void onPromotionNeeded(int color, final Function1<? super Integer, Unit> onChosen) {
        Intrinsics.checkNotNullParameter(onChosen, "onChosen");
        String[] options = {"Ферзь", "Тура", "Слон", "Кінь"};
        final int[] types = {5, 4, 3, 2};
        new AlertDialog.Builder(this).setTitle("Оберіть фігуру").setItems(options, new DialogInterface.OnClickListener() { // from class: com.example.chess.MainActivity$$ExternalSyntheticLambda3
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                MainActivity.onPromotionNeeded$lambda$6(onChosen, types, dialogInterface, i);
            }
        }).setCancelable(false).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPromotionNeeded$lambda$6(Function1 onChosen, int[] types, DialogInterface dialog, int which) {
        Intrinsics.checkNotNullParameter(onChosen, "$onChosen");
        Intrinsics.checkNotNullParameter(types, "$types");
        onChosen.invoke(Integer.valueOf(types[which]));
        dialog.dismiss();
    }

    @Override // com.example.chess.ui.ChessView.Listener
    public void onHumanMoveMade(Move move, String san) {
        Intrinsics.checkNotNullParameter(move, "move");
        Intrinsics.checkNotNullParameter(san, "san");
        this.sanMoves.add(san);
        updateMovesText();
        updateStatus();
        ChessView chessView = this.chessView;
        ChessView chessView2 = null;
        if (chessView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chessView");
            chessView = null;
        }
        Board board = chessView.getBoard();
        if (isGameOver(board)) {
            return;
        }
        int sideToMove = board.getSideToMove();
        ChessView chessView3 = this.chessView;
        if (chessView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chessView");
        } else {
            chessView2 = chessView3;
        }
        if (sideToMove != chessView2.getHumanColor()) {
            runAiTurn();
        }
    }

    private final void runAiTurn() {
        this.aiThinking = true;
        ChessView chessView = this.chessView;
        ChessView chessView2 = null;
        if (chessView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chessView");
            chessView = null;
        }
        chessView.setInteractionEnabled(false);
        TextView textView = this.statusText;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusText");
            textView = null;
        }
        textView.setText("Комп'ютер думає…");
        ChessView chessView3 = this.chessView;
        if (chessView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chessView");
        } else {
            chessView2 = chessView3;
        }
        Board board = chessView2.getBoard();
        Board searchBoard = board.copy();
        ChessAI ai = new ChessAI(this.difficulty);
        ThreadsKt.thread((21 & 1) != 0, (21 & 2) != 0 ? false : false, (21 & 4) != 0 ? null : null, (21 & 8) != 0 ? null : null, (21 & 16) != 0 ? -1 : 0, new C00211(ai, searchBoard, this, board));
    }

    /* JADX INFO: renamed from: com.example.chess.MainActivity$runAiTurn$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    static final class C00211 extends Lambda<Unit> implements Function0<Unit> {
        final /* synthetic */ ChessAI $ai;
        final /* synthetic */ Board $board;
        final /* synthetic */ Board $searchBoard;
        final /* synthetic */ MainActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00211(ChessAI chessAI, Board board, MainActivity mainActivity, Board board2) {
            super(0);
            this.$ai = chessAI;
            this.$searchBoard = board;
            this.this$0 = mainActivity;
            this.$board = board2;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            final Move move = this.$ai.findBestMove(this.$searchBoard);
            Handler handler = this.this$0.mainHandler;
            final Board board = this.$board;
            final MainActivity mainActivity = this.this$0;
            handler.post(new Runnable() { // from class: com.example.chess.MainActivity$runAiTurn$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    MainActivity.C00211.invoke$lambda$0(move, board, mainActivity);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(Move $move, Board board, MainActivity this$0) {
            Intrinsics.checkNotNullParameter(board, "$board");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            ChessView chessView = null;
            if ($move != null) {
                String baseSan = San.INSTANCE.baseSan(board, $move);
                board.makeMove($move);
                String suffix = San.INSTANCE.checkSuffix(board, board.getSideToMove());
                this$0.sanMoves.add(baseSan + suffix);
                ChessView chessView2 = this$0.chessView;
                if (chessView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("chessView");
                    chessView2 = null;
                }
                chessView2.setLastMove($move);
                ChessView chessView3 = this$0.chessView;
                if (chessView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("chessView");
                    chessView3 = null;
                }
                chessView3.refresh();
                this$0.updateMovesText();
            }
            this$0.aiThinking = false;
            ChessView chessView4 = this$0.chessView;
            if (chessView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chessView");
            } else {
                chessView = chessView4;
            }
            chessView.setInteractionEnabled(true);
            this$0.updateStatus();
        }
    }

    private final boolean isGameOver(Board board) {
        return board.isCheckmate(board.getSideToMove()) || board.isStalemate(board.getSideToMove()) || board.isDraw();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateStatus() {
        String winner = null;
        ChessView chessView = this.chessView;
        ChessView chessView2 = null;
        if (chessView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chessView");
            chessView = null;
        }
        Board board = chessView.getBoard();
        int turn = board.getSideToMove();
        String turnName = turn == 1 ? "білих" : "чорних";
        TextView textView = this.statusText;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusText");
            textView = null;
        }
        if (board.isCheckmate(turn)) {
            ChessView chessView3 = this.chessView;
            if (chessView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chessView");
            } else {
                chessView2 = chessView3;
            }
            chessView2.setInteractionEnabled(false);
            String winner2 = turn == 1 ? "Чорні" : "Білі";
            winner = "Мат! " + winner2 + " перемагають.";
        } else if (board.isStalemate(turn)) {
            ChessView chessView4 = this.chessView;
            if (chessView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chessView");
            } else {
                chessView2 = chessView4;
            }
            chessView2.setInteractionEnabled(false);
            winner = "Пат. Нічия.";
        } else if (board.isDraw()) {
            ChessView chessView5 = this.chessView;
            if (chessView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chessView");
            } else {
                chessView2 = chessView5;
            }
            chessView2.setInteractionEnabled(false);
            winner = "Нічия (50 ходів без взяття).";
        } else {
            winner = board.isInCheck(turn) ? "Шах! Хід " + turnName + "." : "Хід " + turnName + ".";
        }
        textView.setText(winner);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateMovesText() {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, this.sanMoves.size() - 1, 2);
        if (0 <= progressionLastElement) {
            while (true) {
                int moveNumber = (i / 2) + 1;
                sb.append(moveNumber + ". " + ((Object) this.sanMoves.get(i)) + " ");
                if (i + 1 < this.sanMoves.size()) {
                    sb.append(((Object) this.sanMoves.get(i + 1)) + "   ");
                }
                if (i == progressionLastElement) {
                    break;
                } else {
                    i += 2;
                }
            }
        }
        TextView textView = this.movesText;
        ScrollView scrollView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("movesText");
            textView = null;
        }
        textView.setText(sb.toString());
        ScrollView scrollView2 = this.movesScroll;
        if (scrollView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("movesScroll");
        } else {
            scrollView = scrollView2;
        }
        scrollView.post(new Runnable() { // from class: com.example.chess.MainActivity$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.updateMovesText$lambda$7(MainActivity.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateMovesText$lambda$7(MainActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ScrollView scrollView = this$0.movesScroll;
        if (scrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("movesScroll");
            scrollView = null;
        }
        scrollView.fullScroll(130);
    }

    private final String currentResultTag(Board board) {
        int turn = board.getSideToMove();
        if (board.isCheckmate(turn)) {
            return turn == 1 ? "0-1" : "1-0";
        }
        if (board.isStalemate(turn) || board.isDraw()) {
            return "1/2-1/2";
        }
        return "*";
    }

    private final String buildPgn() {
        ChessView chessView = this.chessView;
        if (chessView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chessView");
            chessView = null;
        }
        Board board = chessView.getBoard();
        String date = new SimpleDateFormat("yyyy.MM.dd", Locale.US).format(new Date());
        String result = currentResultTag(board);
        StringBuilder sb = new StringBuilder();
        sb.append("[Event \"Гра проти комп'ютера\"]\n");
        sb.append("[Site \"ChessKotlin Android\"]\n");
        sb.append("[Date \"" + date + "\"]\n");
        sb.append("[Round \"-\"]\n");
        sb.append("[White \"Гравець\"]\n");
        sb.append("[Black \"Комп'ютер (" + this.difficultyLabel + ")\"]\n");
        sb.append("[Result \"" + result + "\"]\n\n");
        int i = 0;
        int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, this.sanMoves.size() - 1, 2);
        if (0 <= progressionLastElement) {
            while (true) {
                int moveNumber = (i / 2) + 1;
                sb.append(moveNumber + ". " + ((Object) this.sanMoves.get(i)) + " ");
                if (i + 1 < this.sanMoves.size()) {
                    sb.append(((Object) this.sanMoves.get(i + 1)) + " ");
                }
                if (i == progressionLastElement) {
                    break;
                }
                i += 2;
            }
        }
        sb.append(result);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final void saveGame() {
        if (this.sanMoves.isEmpty()) {
            Toast.makeText(this, "Партія ще не почалась — нема що зберігати.", 0).show();
            return;
        }
        try {
            String pgn = buildPgn();
            File dir = new File(getExternalFilesDir(null), "partii");
            if (!dir.exists()) {
                dir.mkdirs();
            }
            String filename = "game_" + new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(new Date()) + ".pgn";
            File file = new File(dir, filename);
            FilesKt.writeText(file, pgn, kotlin.text.Charsets.UTF_8);
            Toast.makeText(this, "Збережено: " + file.getAbsolutePath(), 1).show();
            Uri uri = FileProvider.getUriForFile(this, getPackageName() + ".fileprovider", file);
            Intent shareIntent = new Intent("android.intent.action.SEND");
            shareIntent.setType("text/plain");
            shareIntent.putExtra("android.intent.extra.STREAM", uri);
            shareIntent.addFlags(1);
            startActivity(Intent.createChooser(shareIntent, "Поділитися партією (PGN)"));
        } catch (Exception e) {
            Toast.makeText(this, "Не вдалось зберегти: " + e.getMessage(), 1).show();
        }
    }
}

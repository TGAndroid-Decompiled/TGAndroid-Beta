package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;
public final class x5b implements fsa {
    public final byte a;
    public final k55 b;

    public x5b(k55 k55Var, byte b) {
        this.a = b;
        this.b = k55Var;
    }

    @Override
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        k55 k55Var = this.b;
        switch (b) {
            case 0:
                ce9 ce9Var = (ce9) recyclerView;
                yl0.a(ce9Var, canvas, rectF, ce9Var, k55Var);
                return;
            default:
                ce9 ce9Var2 = (ce9) recyclerView;
                yl0.a(ce9Var2, canvas, rectF, ce9Var2, k55Var);
                return;
        }
    }
}

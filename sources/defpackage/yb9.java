package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class yb9 extends zc9 implements um5 {
    public final ric a;
    public final mc9 b;
    public final int c;
    public final boolean d;

    public yb9(mc9 mc9Var, ric ricVar, int i, boolean z) {
        this.b = mc9Var;
        this.a = ricVar;
        this.c = i;
        this.d = z;
    }

    @Override
    public final void a(nkb nkbVar, RectF rectF) {
        nkbVar.b = true;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, md9 md9Var) {
        int b;
        boolean z;
        int M;
        if (((Boolean) this.a.a(view)).booleanValue()) {
            int i = this.c;
            rect.right = i;
            rect.left = i;
            pd9 U = recyclerView.U(view);
            sc9 adapter = recyclerView.getAdapter();
            if (U != null && adapter != null && (b = U.b()) != -1) {
                boolean z2 = false;
                if (b == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (b == adapter.b() - 1) {
                    z2 = true;
                }
                if (z) {
                    if (this.d) {
                        M = i;
                    } else {
                        M = pl.M(4.0f);
                    }
                    rect.top = M;
                }
                if (z2) {
                    rect.bottom = i;
                }
            }
        }
    }

    @Override
    public final void e(Canvas canvas, RectF rectF) {
        canvas.save();
        canvas.clipRect(rectF);
        this.b.U0(canvas);
        canvas.restore();
    }

    @Override
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        if (recyclerView instanceof mc9) {
            ((mc9) recyclerView).U0(canvas);
        }
    }
}

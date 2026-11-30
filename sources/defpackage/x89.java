package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class x89 extends x99 implements xj5 {
    public final hfc a;
    public final l99 b;
    public final int c;
    public final boolean d;

    public x89(l99 l99Var, hfc hfcVar, int i, boolean z) {
        this.b = l99Var;
        this.a = hfcVar;
        this.c = i;
        this.d = z;
    }

    @Override
    public final void a(hhb hhbVar, RectF rectF) {
        hhbVar.b = true;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, ka9 ka9Var) {
        int b;
        boolean z;
        int M;
        if (((Boolean) this.a.a(view)).booleanValue()) {
            int i = this.c;
            rect.right = i;
            rect.left = i;
            na9 U = recyclerView.U(view);
            r99 adapter = recyclerView.getAdapter();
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
                        M = gl.M(4.0f);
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
    public final void e(Canvas canvas, RecyclerView recyclerView) {
        if (recyclerView instanceof l99) {
            ((l99) recyclerView).T0(canvas);
        }
    }

    @Override
    public final void g(Canvas canvas, RectF rectF) {
        canvas.save();
        canvas.clipRect(rectF);
        this.b.T0(canvas);
        canvas.restore();
    }
}

package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class we9 extends uf9 implements lp5 {
    public final e8f a;
    public final kf9 b;
    public final int c;
    public final boolean d;

    public we9(kf9 kf9Var, e8f e8fVar, int i, boolean z) {
        this.b = kf9Var;
        this.a = e8fVar;
        this.c = i;
        this.d = z;
    }

    @Override
    public final void a(wmb wmbVar, RectF rectF) {
        wmbVar.b = true;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, hg9 hg9Var) {
        int b;
        boolean z;
        int M;
        if (((Boolean) this.a.a(view)).booleanValue()) {
            int i = this.c;
            rect.right = i;
            rect.left = i;
            kg9 W = recyclerView.W(view);
            of9 adapter = recyclerView.getAdapter();
            if (W != null && adapter != null && (b = W.b()) != -1) {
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
                        M = nm.M(4.0f);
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
        this.b.X0(canvas);
        canvas.restore();
    }

    @Override
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        if (recyclerView instanceof kf9) {
            ((kf9) recyclerView).X0(canvas);
        }
    }
}

package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class xc9 extends og9 {
    public final byte a;
    public final jd9 b;

    public xc9(jd9 jd9Var, byte b) {
        this.a = b;
        this.b = jd9Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, bh9 bh9Var) {
        byte b = this.a;
        jd9 jd9Var = this.b;
        switch (b) {
            case 0:
                super.d(rect, view, recyclerView, bh9Var);
                if (!jd9Var.n()) {
                    int T = RecyclerView.T(view);
                    if (T == 0) {
                        rect.left = bm.M(6.0f);
                    }
                    rect.right = bm.M(4.0f);
                    if (T == jd9Var.b0.b() - 1) {
                        if ((!jd9Var.V.isEmpty() && !lj7.s1(jd9Var.K).N3()) || jd9Var.n()) {
                            rect.right = bm.M(2.0f);
                            return;
                        } else {
                            rect.right = bm.M(6.0f);
                            return;
                        }
                    }
                    return;
                }
                rect.left = 0;
                rect.right = 0;
                return;
            default:
                int T2 = RecyclerView.T(view);
                if (T2 == 0) {
                    rect.left = bm.M(8.0f);
                }
                if (T2 == jd9Var.b0.b() - 1) {
                    rect.right = bm.M(8.0f);
                    return;
                }
                return;
        }
    }
}

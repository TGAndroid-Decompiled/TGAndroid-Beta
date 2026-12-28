package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class wb9 extends of9 {
    public final int c;
    public final Context d;
    public final wie e;
    public final boolean f;
    public final dc9 h;

    public wb9(dc9 dc9Var, int i, Context context, wie wieVar, boolean z) {
        this.h = dc9Var;
        this.c = i;
        this.d = context;
        this.e = wieVar;
        this.f = z;
    }

    @Override
    public final int b() {
        int i;
        dc9 dc9Var = this.h;
        int size = dc9Var.n.size();
        if (!dc9Var.L.isEmpty() && !gj7.w1(this.c).T3()) {
            i = 1;
        } else {
            i = 0;
        }
        return size + i;
    }

    @Override
    public final int d(int i) {
        if (i < this.h.n.size()) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        if (kg9Var.f == 0) {
            ((sb9) kg9Var.a).setUserReaction((kfc) this.h.n.get(i));
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        FrameLayout sb9Var;
        if (i != 0) {
            dc9 dc9Var = this.h;
            t97 t97Var = dc9Var.N;
            if (t97Var != null) {
                if (t97Var.getParent() != null) {
                    ((ViewGroup) dc9Var.N.getParent()).removeView(dc9Var.N);
                }
            } else {
                dc9Var.e();
            }
            Context context = this.d;
            sb9Var = new FrameLayout(context);
            View view = new View(context);
            cke.i(view, cke.K(0.06f, aje.y8), this.e);
            sb9Var.addView(view, nqh.c(8.0f, -1));
            sb9Var.addView(dc9Var.N, nqh.d(-1, -1.0f, 0, 0.0f, 8.0f, 0.0f, 0.0f));
        } else {
            sb9Var = new sb9(0, this.c, this.e, this.d, true, this.f);
        }
        return new kg9(sb9Var);
    }
}

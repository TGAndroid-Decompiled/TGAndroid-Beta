package defpackage;

import android.content.Context;
import android.view.View;
public final class wt0 extends ooc {
    public final xt0[] a = new xt0[3];
    public final Context b;
    public final qc9 c;
    public final yt0 d;

    public wt0(yt0 yt0Var, Context context, qc9 qc9Var) {
        this.d = yt0Var;
        this.b = context;
        this.c = qc9Var;
    }

    @Override
    public final void b(View view, int i, int i2) {
        this.c.K(view);
    }

    @Override
    public final View d(int i) {
        xt0[] xt0VarArr = this.a;
        if (xt0VarArr[i] == null) {
            xt0VarArr[i] = new xt0(this.d, this.b, i);
        }
        return xt0VarArr[i];
    }

    @Override
    public final int e() {
        return this.a.length;
    }

    @Override
    public final CharSequence g(int i) {
        int i2;
        if (i == 1) {
            i2 = 2131744562;
        } else if (i == 2) {
            i2 = 2131744561;
        } else {
            i2 = 2131744563;
        }
        return pf6.M0(i2, null);
    }

    @Override
    public final int h(int i) {
        return i;
    }
}

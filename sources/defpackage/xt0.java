package defpackage;

import android.content.Context;
import android.view.View;
public final class xt0 extends ooc {
    public final yt0[] a = new yt0[3];
    public final Context b;
    public final qc9 c;
    public final zt0 d;

    public xt0(zt0 zt0Var, Context context, qc9 qc9Var) {
        this.d = zt0Var;
        this.b = context;
        this.c = qc9Var;
    }

    @Override
    public final void b(View view, int i, int i2) {
        this.c.K(view);
    }

    @Override
    public final View d(int i) {
        yt0[] yt0VarArr = this.a;
        if (yt0VarArr[i] == null) {
            yt0VarArr[i] = new yt0(this.d, this.b, i);
        }
        return yt0VarArr[i];
    }

    @Override
    public final int e() {
        return this.a.length;
    }

    @Override
    public final CharSequence g(int i) {
        int i2;
        if (i == 1) {
            i2 = 2131744559;
        } else if (i == 2) {
            i2 = 2131744558;
        } else {
            i2 = 2131744560;
        }
        return qf6.M0(i2, null);
    }

    @Override
    public final int h(int i) {
        return i;
    }
}

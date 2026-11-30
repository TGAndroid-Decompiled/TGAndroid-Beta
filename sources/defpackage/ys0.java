package defpackage;

import android.content.Context;
import android.view.View;
public final class ys0 extends mmc {
    public final zs0[] a = new zs0[3];
    public final Context b;
    public final va9 c;
    public final at0 d;

    public ys0(at0 at0Var, Context context, va9 va9Var) {
        this.d = at0Var;
        this.b = context;
        this.c = va9Var;
    }

    @Override
    public final void b(View view, int i, int i2) {
        this.c.M(view);
    }

    @Override
    public final View d(int i) {
        zs0[] zs0VarArr = this.a;
        if (zs0VarArr[i] == null) {
            zs0VarArr[i] = new zs0(this.d, this.b, i);
        }
        return zs0VarArr[i];
    }

    @Override
    public final int e() {
        return this.a.length;
    }

    @Override
    public final CharSequence g(int i) {
        int i2;
        if (i == 1) {
            i2 = 2131744568;
        } else if (i == 2) {
            i2 = 2131744567;
        } else {
            i2 = 2131744569;
        }
        return xd6.M0(i2, null);
    }

    @Override
    public final int h(int i) {
        return i;
    }
}

package defpackage;

import android.content.Context;
import android.view.View;
public final class xy3 extends nsc {
    public final boolean a;
    public final Context b;
    public final yz3 c;

    public xy3(yz3 yz3Var, boolean z, Context context) {
        this.c = yz3Var;
        this.a = z;
        this.b = context;
    }

    @Override
    public final void b(View view, int i, int i2) {
        iz3 iz3Var = (iz3) view;
        if (this.a) {
            i = 1;
        }
        iz3Var.a(i);
    }

    @Override
    public final View d(int i) {
        Context context = this.b;
        yz3 yz3Var = this.c;
        if (i == 1) {
            return new hz3(yz3Var, context);
        }
        return new nz3(yz3Var, context);
    }

    @Override
    public final int e() {
        if (this.a) {
            return 1;
        }
        return 3;
    }

    @Override
    public final int h(int i) {
        if (i != 0 && i != 1) {
            return 1;
        }
        return 0;
    }
}

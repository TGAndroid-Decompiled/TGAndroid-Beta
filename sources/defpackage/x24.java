package defpackage;

import android.content.Context;
import android.view.View;
public final class x24 extends xoe {
    public final boolean a;
    public final Context b;
    public final y34 c;

    public x24(y34 y34Var, boolean z, Context context) {
        this.c = y34Var;
        this.a = z;
        this.b = context;
    }

    @Override
    public final void b(View view, int i, int i2) {
        i34 i34Var = (i34) view;
        if (this.a) {
            i = 1;
        }
        i34Var.a(i);
    }

    @Override
    public final View d(int i) {
        Context context = this.b;
        y34 y34Var = this.c;
        if (i == 1) {
            return new h34(y34Var, context);
        }
        return new n34(y34Var, context);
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

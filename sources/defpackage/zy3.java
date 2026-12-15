package defpackage;

import android.content.Context;
import android.view.View;
public final class zy3 extends vsc {
    public final boolean a;
    public final Context b;
    public final a04 c;

    public zy3(a04 a04Var, boolean z, Context context) {
        this.c = a04Var;
        this.a = z;
        this.b = context;
    }

    @Override
    public final void b(View view, int i, int i2) {
        kz3 kz3Var = (kz3) view;
        if (this.a) {
            i = 1;
        }
        kz3Var.a(i);
    }

    @Override
    public final View d(int i) {
        Context context = this.b;
        a04 a04Var = this.c;
        if (i == 1) {
            return new jz3(a04Var, context);
        }
        return new pz3(a04Var, context);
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

package defpackage;

import android.content.Context;
import android.view.View;
public final class wz3 extends ijf {
    public final boolean a;
    public final Context b;
    public final w04 c;

    public wz3(w04 w04Var, boolean z, Context context) {
        this.c = w04Var;
        this.a = z;
        this.b = context;
    }

    @Override
    public final void b(View view, int i, int i2) {
        g04 g04Var = (g04) view;
        if (this.a) {
            i = 1;
        }
        g04Var.a(i);
    }

    @Override
    public final View d(int i) {
        Context context = this.b;
        w04 w04Var = this.c;
        if (i == 1) {
            return new f04(w04Var, context);
        }
        return new l04(w04Var, context);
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

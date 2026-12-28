package defpackage;

import android.content.Context;
import android.view.View;
public final class vz3 extends lff {
    public final boolean a;
    public final Context b;
    public final v04 c;

    public vz3(v04 v04Var, boolean z, Context context) {
        this.c = v04Var;
        this.a = z;
        this.b = context;
    }

    @Override
    public final void b(View view, int i, int i2) {
        f04 f04Var = (f04) view;
        if (this.a) {
            i = 1;
        }
        f04Var.a(i);
    }

    @Override
    public final View d(int i) {
        Context context = this.b;
        v04 v04Var = this.c;
        if (i == 1) {
            return new e04(v04Var, context);
        }
        return new k04(v04Var, context);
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

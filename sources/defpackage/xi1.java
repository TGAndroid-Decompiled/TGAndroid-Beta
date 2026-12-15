package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class xi1 extends dg9 {
    public final Activity c;
    public final ayb d;
    public final int e;
    public final zi1 f;

    public xi1(zi1 zi1Var, Activity activity, ayb aybVar, int i) {
        this.f = zi1Var;
        this.c = activity;
        this.d = aybVar;
        this.e = i;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        return true;
    }

    @Override
    public final int b() {
        cj7 cj7Var = mj7.s1(this.e).H3;
        if (cj7Var == null) {
            return 0;
        }
        return cj7Var.c.size();
    }

    @Override
    public final void t(fh9 fh9Var, int i) {
        boolean z;
        yi1 yi1Var = (yi1) fh9Var.a;
        gzb.h(eyb.X5, this.d, yi1Var);
        if (i == this.f.e) {
            z = true;
        } else {
            z = false;
        }
        yi1Var.s = z;
        yi1Var.w.f(z, true);
        yi1Var.invalidate();
        cj7 cj7Var = mj7.s1(this.e).H3;
        if (cj7Var != null) {
            ArrayList arrayList = cj7Var.c;
            if (i >= 0 && i < arrayList.size()) {
                yi1Var.a((bj7) arrayList.get(i));
            }
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        return new fh9(new yi1(this.f, this.c));
    }
}

package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class xi1 extends cg9 {
    public final Activity c;
    public final yxb d;
    public final int e;
    public final zi1 f;

    public xi1(zi1 zi1Var, Activity activity, yxb yxbVar, int i) {
        this.f = zi1Var;
        this.c = activity;
        this.d = yxbVar;
        this.e = i;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        return true;
    }

    @Override
    public final int b() {
        bj7 bj7Var = lj7.s1(this.e).H3;
        if (bj7Var == null) {
            return 0;
        }
        return bj7Var.c.size();
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        boolean z;
        yi1 yi1Var = (yi1) eh9Var.a;
        ezb.h(cyb.X5, this.d, yi1Var);
        if (i == this.f.e) {
            z = true;
        } else {
            z = false;
        }
        yi1Var.s = z;
        yi1Var.w.f(z, true);
        yi1Var.invalidate();
        bj7 bj7Var = lj7.s1(this.e).H3;
        if (bj7Var != null) {
            ArrayList arrayList = bj7Var.c;
            if (i >= 0 && i < arrayList.size()) {
                yi1Var.a((aj7) arrayList.get(i));
            }
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        return new eh9(new yi1(this.f, this.c));
    }
}

package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class xi1 extends zf9 {
    public final Activity c;
    public final rxb d;
    public final int e;
    public final zi1 f;

    public xi1(zi1 zi1Var, Activity activity, rxb rxbVar, int i) {
        this.f = zi1Var;
        this.c = activity;
        this.d = rxbVar;
        this.e = i;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        return true;
    }

    @Override
    public final int b() {
        yi7 yi7Var = ij7.s1(this.e).H3;
        if (yi7Var == null) {
            return 0;
        }
        return yi7Var.c.size();
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        boolean z;
        yi1 yi1Var = (yi1) bh9Var.a;
        xyb.h(vxb.X5, this.d, yi1Var);
        if (i == this.f.e) {
            z = true;
        } else {
            z = false;
        }
        yi1Var.s = z;
        yi1Var.w.f(z, true);
        yi1Var.invalidate();
        yi7 yi7Var = ij7.s1(this.e).H3;
        if (yi7Var != null) {
            ArrayList arrayList = yi7Var.c;
            if (i >= 0 && i < arrayList.size()) {
                yi1Var.a((xi7) arrayList.get(i));
            }
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        return new bh9(new yi1(this.f, this.c));
    }
}

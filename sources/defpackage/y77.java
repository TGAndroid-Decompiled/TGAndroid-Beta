package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class y77 extends kc9 {
    public final Context c;
    public final qm0 d;
    public final l10 e;
    public final boolean f;
    public final s18 h;

    public y77(s18 s18Var, Context context, qm0 qm0Var, l10 l10Var, boolean z) {
        this.h = s18Var;
        this.c = context;
        this.d = qm0Var;
        this.e = l10Var;
        this.f = z;
    }

    @Override
    public final boolean D(od9 od9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.h.u0.size();
    }

    @Override
    public final int d(int i) {
        ArrayList arrayList = this.h.u0;
        return ((s87) arrayList.get((arrayList.size() - 1) - i)).U;
    }

    @Override
    public final void t(od9 od9Var, int i) {
        boolean z;
        boolean z2;
        k87 d;
        boolean z3;
        s18 s18Var = this.h;
        ArrayList arrayList = s18Var.u0;
        s87 s87Var = (s87) arrayList.get((arrayList.size() - 1) - i);
        View view = od9Var.a;
        if (view instanceof ld2) {
            ld2 ld2Var = (ld2) view;
            n87 n87Var = s18Var.v0;
            if (n87Var != null && (d = n87Var.d(s87Var)) != null) {
                if (d.c != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z = z3;
            } else {
                z = false;
            }
            n87 n87Var2 = s18Var.v0;
            if (n87Var2 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            ld2Var.z3(s87Var, n87Var2, z2, z, false, false);
        } else if (view instanceof em1) {
            ((em1) view).setMessageObject(s87Var);
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        a87 a87Var = this.h.F0;
        Context context = this.c;
        if (i == 1) {
            return new od9(new w77(this, context, a87Var));
        }
        x77 x77Var = new x77(this, context, xgc.t0, a87Var);
        x77Var.i6 = true;
        return new od9(x77Var);
    }
}

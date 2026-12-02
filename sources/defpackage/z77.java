package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class z77 extends lc9 {
    public final Context c;
    public final qm0 d;
    public final l10 e;
    public final boolean f;
    public final t18 h;

    public z77(t18 t18Var, Context context, qm0 qm0Var, l10 l10Var, boolean z) {
        this.h = t18Var;
        this.c = context;
        this.d = qm0Var;
        this.e = l10Var;
        this.f = z;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.h.u0.size();
    }

    @Override
    public final int d(int i) {
        ArrayList arrayList = this.h.u0;
        return ((t87) arrayList.get((arrayList.size() - 1) - i)).U;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        boolean z;
        boolean z2;
        l87 d;
        boolean z3;
        t18 t18Var = this.h;
        ArrayList arrayList = t18Var.u0;
        t87 t87Var = (t87) arrayList.get((arrayList.size() - 1) - i);
        View view = pd9Var.a;
        if (view instanceof ld2) {
            ld2 ld2Var = (ld2) view;
            o87 o87Var = t18Var.v0;
            if (o87Var != null && (d = o87Var.d(t87Var)) != null) {
                if (d.c != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z = z3;
            } else {
                z = false;
            }
            o87 o87Var2 = t18Var.v0;
            if (o87Var2 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            ld2Var.z3(t87Var, o87Var2, z2, z, false, false);
        } else if (view instanceof em1) {
            ((em1) view).setMessageObject(t87Var);
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        b87 b87Var = this.h.F0;
        Context context = this.c;
        if (i == 1) {
            return new pd9(new x77(this, context, b87Var));
        }
        y77 y77Var = new y77(this, context, ygc.t0, b87Var);
        y77Var.i6 = true;
        return new pd9(y77Var);
    }
}

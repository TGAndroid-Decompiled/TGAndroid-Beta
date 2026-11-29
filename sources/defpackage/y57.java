package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class y57 extends t99 {
    public final Context c;
    public final tm0 d;
    public final n10 e;
    public final boolean f;
    public final cz7 h;

    public y57(cz7 cz7Var, Context context, tm0 tm0Var, n10 n10Var, boolean z) {
        this.h = cz7Var;
        this.c = context;
        this.d = tm0Var;
        this.e = n10Var;
        this.f = z;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.h.u0.size();
    }

    @Override
    public final int d(int i) {
        ArrayList arrayList = this.h.u0;
        return ((s67) arrayList.get((arrayList.size() - 1) - i)).U;
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        boolean z;
        boolean z2;
        k67 d;
        boolean z3;
        cz7 cz7Var = this.h;
        ArrayList arrayList = cz7Var.u0;
        s67 s67Var = (s67) arrayList.get((arrayList.size() - 1) - i);
        View view = xa9Var.a;
        if (view instanceof bd2) {
            bd2 bd2Var = (bd2) view;
            n67 n67Var = cz7Var.v0;
            if (n67Var != null && (d = n67Var.d(s67Var)) != null) {
                if (d.c != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z = z3;
            } else {
                z = false;
            }
            n67 n67Var2 = cz7Var.v0;
            if (n67Var2 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            bd2Var.z3(s67Var, n67Var2, z2, z, false, false);
        } else if (view instanceof dm1) {
            ((dm1) view).setMessageObject(s67Var);
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        a67 a67Var = this.h.F0;
        Context context = this.c;
        if (i == 1) {
            return new xa9(new w57(this, context, a67Var));
        }
        x57 x57Var = new x57(this, context, aec.t0, a67Var);
        x57Var.f6 = true;
        return new xa9(x57Var);
    }
}

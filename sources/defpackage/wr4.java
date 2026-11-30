package defpackage;

import android.util.Log;
public abstract class wr4 {
    public static final vr4 a = vr4.a;

    public static vr4 a(eq4 eq4Var) {
        while (eq4Var != null) {
            if (eq4Var.t()) {
                eq4Var.p();
            }
            eq4Var = eq4Var.N;
        }
        return a;
    }

    public static void b(mr4 mr4Var) {
        if (hr4.K(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(mr4Var.a.getClass().getName()), mr4Var);
        }
    }

    public static final void c(eq4 eq4Var, String str) {
        str.getClass();
        b(new mr4(eq4Var, "Attempting to reuse fragment " + eq4Var + " with previous ID " + str));
        a(eq4Var).getClass();
    }
}

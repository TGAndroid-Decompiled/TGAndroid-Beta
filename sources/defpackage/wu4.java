package defpackage;

import android.util.Log;
public abstract class wu4 {
    public static final vu4 a = vu4.a;

    public static vu4 a(dt4 dt4Var) {
        while (dt4Var != null) {
            if (dt4Var.t()) {
                dt4Var.p();
            }
            dt4Var = dt4Var.N;
        }
        return a;
    }

    public static void b(mu4 mu4Var) {
        if (hu4.K(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(mu4Var.a.getClass().getName()), mu4Var);
        }
    }

    public static final void c(dt4 dt4Var, String str) {
        str.getClass();
        b(new mu4(dt4Var, "Attempting to reuse fragment " + dt4Var + " with previous ID " + str));
        a(dt4Var).getClass();
    }
}

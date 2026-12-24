package defpackage;

import android.util.Log;
public abstract class wz4 {
    public static final vz4 a = vz4.a;

    public static vz4 a(ey4 ey4Var) {
        while (ey4Var != null) {
            if (ey4Var.t()) {
                ey4Var.p();
            }
            ey4Var = ey4Var.Q;
        }
        return a;
    }

    public static void b(mz4 mz4Var) {
        if (hz4.K(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(mz4Var.a.getClass().getName()), mz4Var);
        }
    }

    public static final void c(ey4 ey4Var, String str) {
        str.getClass();
        b(new mz4(ey4Var, "Attempting to reuse fragment " + ey4Var + " with previous ID " + str));
        a(ey4Var).getClass();
    }
}

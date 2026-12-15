package defpackage;

import android.util.Log;
public abstract class xu4 {
    public static final wu4 a = wu4.a;

    public static wu4 a(et4 et4Var) {
        while (et4Var != null) {
            if (et4Var.t()) {
                et4Var.p();
            }
            et4Var = et4Var.N;
        }
        return a;
    }

    public static void b(nu4 nu4Var) {
        if (iu4.K(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(nu4Var.a.getClass().getName()), nu4Var);
        }
    }

    public static final void c(et4 et4Var, String str) {
        str.getClass();
        b(new nu4(et4Var, "Attempting to reuse fragment " + et4Var + " with previous ID " + str));
        a(et4Var).getClass();
    }
}

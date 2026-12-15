package defpackage;
public abstract class xd3 {
    public static final rg3 a;

    static {
        String str;
        boolean z;
        rg3 rg3Var;
        int i = wqb.a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null) {
            z = Boolean.parseBoolean(str);
        } else {
            z = false;
        }
        if (!z) {
            rg3Var = wd3.w;
        } else {
            mf3 mf3Var = yr3.a;
            sk5 sk5Var = qp6.a;
            sk5 sk5Var2 = sk5Var.e;
            rg3Var = sk5Var;
            if (sk5Var == null) {
                rg3Var = wd3.w;
            }
        }
        a = rg3Var;
    }
}

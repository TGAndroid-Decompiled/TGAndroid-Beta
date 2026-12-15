package defpackage;
public abstract class xd3 {
    public static final rg3 a;

    static {
        String str;
        boolean z;
        rg3 rg3Var;
        int i = drb.a;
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
            mf3 mf3Var = as3.a;
            uk5 uk5Var = sp6.a;
            uk5 uk5Var2 = uk5Var.e;
            rg3Var = uk5Var;
            if (uk5Var == null) {
                rg3Var = wd3.w;
            }
        }
        a = rg3Var;
    }
}

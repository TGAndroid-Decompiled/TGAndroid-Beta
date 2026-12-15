package defpackage;
public abstract class xd3 {
    public static final rg3 a;

    static {
        String str;
        boolean z;
        rg3 rg3Var;
        int i = hrb.a;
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
            mf3 mf3Var = bs3.a;
            vk5 vk5Var = tp6.a;
            vk5 vk5Var2 = vk5Var.e;
            rg3Var = vk5Var;
            if (vk5Var == null) {
                rg3Var = wd3.w;
            }
        }
        a = rg3Var;
    }
}

package defpackage;
public abstract class wfg {
    public static final lv2 a = new lv2("NO_THREAD_ELEMENTS", (byte) 3);
    public static final to2 b = new to2((byte) 6);
    public static final to2 c = new to2((byte) 7);
    public static final to2 d = new to2((byte) 8);

    public static final void a(hz2 hz2Var, Object obj) {
        if (obj != a) {
            if (obj instanceof gme) {
                dz2[] dz2VarArr = ((gme) obj).b;
                int length = dz2VarArr.length - 1;
                if (length < 0) {
                    return;
                }
                dz2 dz2Var = dz2VarArr[length];
                throw null;
            }
            hz2Var.fold(null, c).getClass();
            wte.g();
        }
    }

    public static final Object b(hz2 hz2Var) {
        Object fold = hz2Var.fold(0, b);
        fold.getClass();
        return fold;
    }

    public static final Object c(hz2 hz2Var, Object obj) {
        if (obj == null) {
            obj = b(hz2Var);
        }
        if (obj == 0) {
            return a;
        }
        if (obj instanceof Integer) {
            return hz2Var.fold(new gme(((Number) obj).intValue(), hz2Var), d);
        }
        wte.g();
        return null;
    }
}

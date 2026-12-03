package defpackage;
public abstract class wod {
    public static final hu5 a = new hu5("NO_THREAD_ELEMENTS");
    public static final no2 b = new no2((byte) 6);
    public static final no2 c = new no2((byte) 7);
    public static final no2 d = new no2((byte) 8);

    public static final void a(jz2 jz2Var, Object obj) {
        if (obj != a) {
            if (obj instanceof bxb) {
                fz2[] fz2VarArr = ((bxb) obj).b;
                int length = fz2VarArr.length - 1;
                if (length < 0) {
                    return;
                }
                fz2 fz2Var = fz2VarArr[length];
                throw null;
            }
            jz2Var.fold(null, c).getClass();
            qkc.c();
        }
    }

    public static final Object b(jz2 jz2Var) {
        Object fold = jz2Var.fold(0, b);
        fold.getClass();
        return fold;
    }

    public static final Object c(jz2 jz2Var, Object obj) {
        if (obj == null) {
            obj = b(jz2Var);
        }
        if (obj == 0) {
            return a;
        }
        if (obj instanceof Integer) {
            return jz2Var.fold(new bxb(((Number) obj).intValue(), jz2Var), d);
        }
        qkc.c();
        return null;
    }
}

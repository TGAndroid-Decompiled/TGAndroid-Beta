package defpackage;
public abstract class wod {
    public static final ju5 a = new ju5("NO_THREAD_ELEMENTS");
    public static final oo2 b = new oo2((byte) 6);
    public static final oo2 c = new oo2((byte) 7);
    public static final oo2 d = new oo2((byte) 8);

    public static final void a(kz2 kz2Var, Object obj) {
        if (obj != a) {
            if (obj instanceof bxb) {
                gz2[] gz2VarArr = ((bxb) obj).b;
                int length = gz2VarArr.length - 1;
                if (length < 0) {
                    return;
                }
                gz2 gz2Var = gz2VarArr[length];
                throw null;
            }
            kz2Var.fold(null, c).getClass();
            rkc.c();
        }
    }

    public static final Object b(kz2 kz2Var) {
        Object fold = kz2Var.fold(0, b);
        fold.getClass();
        return fold;
    }

    public static final Object c(kz2 kz2Var, Object obj) {
        if (obj == null) {
            obj = b(kz2Var);
        }
        if (obj == 0) {
            return a;
        }
        if (obj instanceof Integer) {
            return kz2Var.fold(new bxb(((Number) obj).intValue(), kz2Var), d);
        }
        rkc.c();
        return null;
    }
}

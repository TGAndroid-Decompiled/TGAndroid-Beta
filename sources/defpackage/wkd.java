package defpackage;
public abstract class wkd {
    public static final yd3 a = new yd3("COMPLETING_ALREADY", (byte) 2);
    public static final yd3 b = new yd3("COMPLETING_WAITING_CHILDREN", (byte) 2);
    public static final yd3 c = new yd3("COMPLETING_RETRY", (byte) 2);
    public static final yd3 d = new yd3("TOO_LATE_TO_CANCEL", (byte) 2);
    public static final yd3 e = new yd3("SEALED", (byte) 2);
    public static final y34 f = new y34(false);
    public static final y34 g = new y34(true);

    public static final Object a(Object obj) {
        hs5 hs5Var;
        if (obj instanceof hs5) {
            hs5Var = (hs5) obj;
        } else {
            hs5Var = null;
        }
        if (hs5Var != null) {
            return hs5Var.a;
        }
        return obj;
    }
}

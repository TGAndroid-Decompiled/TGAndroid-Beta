package defpackage;
public abstract class yue {
    public static final void a(xx2 xx2Var) {
        ix5 ix5Var = (ix5) xx2Var.get(sh5.c);
        if (ix5Var != null && !ix5Var.isActive()) {
            throw ix5Var.getCancellationException();
        }
    }

    public static final ix5 b(xx2 xx2Var) {
        ix5 ix5Var = (ix5) xx2Var.get(sh5.c);
        if (ix5Var != null) {
            return ix5Var;
        }
        d85.h(xx2Var, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static final rp3 c(ix5 ix5Var, boolean z, mx5 mx5Var) {
        if (ix5Var instanceof wx5) {
            return ((wx5) ix5Var).z(z, mx5Var);
        }
        return ix5Var.invokeOnCompletion(mx5Var.k(), z, new vt4(1, mx5Var, mx5.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }
}

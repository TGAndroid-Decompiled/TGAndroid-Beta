package defpackage;
public abstract class w1f {
    public static final void a(d03 d03Var) {
        u16 u16Var = (u16) d03Var.get(cm5.c);
        if (u16Var != null && !u16Var.isActive()) {
            throw u16Var.getCancellationException();
        }
    }

    public static final u16 b(d03 d03Var) {
        u16 u16Var = (u16) d03Var.get(cm5.c);
        if (u16Var != null) {
            return u16Var;
        }
        j95.j(d03Var, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static final es3 c(u16 u16Var, boolean z, y16 y16Var) {
        if (u16Var instanceof i26) {
            return ((i26) u16Var).z(z, y16Var);
        }
        return u16Var.invokeOnCompletion(y16Var.k(), z, new uw4(1, y16Var, y16.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }
}

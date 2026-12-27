package defpackage;
public abstract class xyg {
    public static final void a(c23 c23Var) {
        z76 z76Var = (z76) c23Var.get(ju7.b);
        if (z76Var != null && !z76Var.isActive()) {
            throw z76Var.getCancellationException();
        }
    }

    public static final z76 b(c23 c23Var) {
        z76 z76Var = (z76) c23Var.get(ju7.b);
        if (z76Var != null) {
            return z76Var;
        }
        ye5.j(c23Var, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static final uv3 c(z76 z76Var, boolean z, d86 d86Var) {
        if (z76Var instanceof n86) {
            return ((n86) z76Var).z(z, d86Var);
        }
        return z76Var.invokeOnCompletion(d86Var.k(), z, new v15(1, d86Var, d86.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }
}

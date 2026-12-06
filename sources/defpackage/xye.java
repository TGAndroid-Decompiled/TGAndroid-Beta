package defpackage;
public abstract class xye {
    public static final void a(oz2 oz2Var) {
        rz5 rz5Var = (rz5) oz2Var.get(zj5.c);
        if (rz5Var != null && !rz5Var.isActive()) {
            throw rz5Var.getCancellationException();
        }
    }

    public static final rz5 b(oz2 oz2Var) {
        rz5 rz5Var = (rz5) oz2Var.get(zj5.c);
        if (rz5Var != null) {
            return rz5Var;
        }
        ka5.i(oz2Var, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static final lr3 c(rz5 rz5Var, boolean z, vz5 vz5Var) {
        if (rz5Var instanceof f06) {
            return ((f06) rz5Var).z(z, vz5Var);
        }
        return rz5Var.invokeOnCompletion(vz5Var.k(), z, new zv4(1, vz5Var, vz5.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }
}

package defpackage;
public final class xq6 implements na7 {
    public na7[] a;

    @Override
    public final yb9 a(Class cls) {
        na7[] na7VarArr;
        for (na7 na7Var : this.a) {
            if (na7Var.b(cls)) {
                return na7Var.a(cls);
            }
        }
        pfc.g("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean b(Class cls) {
        for (na7 na7Var : this.a) {
            if (na7Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}

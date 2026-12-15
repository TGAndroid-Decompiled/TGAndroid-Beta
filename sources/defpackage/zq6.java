package defpackage;
public final class zq6 implements pa7 {
    public pa7[] a;

    @Override
    public final ac9 a(Class cls) {
        pa7[] pa7VarArr;
        for (pa7 pa7Var : this.a) {
            if (pa7Var.b(cls)) {
                return pa7Var.a(cls);
            }
        }
        rfc.g("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean b(Class cls) {
        for (pa7 pa7Var : this.a) {
            if (pa7Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}

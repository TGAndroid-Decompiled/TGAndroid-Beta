package defpackage;
public final class wq6 implements ma7 {
    public ma7[] a;

    @Override
    public final xb9 a(Class cls) {
        ma7[] ma7VarArr;
        for (ma7 ma7Var : this.a) {
            if (ma7Var.b(cls)) {
                return ma7Var.a(cls);
            }
        }
        nfc.g("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean b(Class cls) {
        for (ma7 ma7Var : this.a) {
            if (ma7Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}

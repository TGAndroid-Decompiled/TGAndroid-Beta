package defpackage;

import java.util.Iterator;
public final class vy5 extends jac {
    public final fv4 b;

    public vy5(Iterator it, fv4 fv4Var) {
        super(it);
        this.b = fv4Var;
    }

    @Override
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}

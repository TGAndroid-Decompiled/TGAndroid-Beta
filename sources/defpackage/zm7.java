package defpackage;

import java.util.LinkedHashMap;
public final class zm7 extends i33 {
    public zm7(i33 i33Var) {
        super((byte) 0);
        i33Var.getClass();
        ((LinkedHashMap) this.a).putAll((LinkedHashMap) i33Var.a);
    }

    @Override
    public final Object b(h33 h33Var) {
        return ((LinkedHashMap) this.a).get(h33Var);
    }

    public zm7() {
        this(g33.b);
    }
}

package defpackage;

import java.util.Map;
public final class xo6 extends o3 {
    public final Map.Entry b;
    public final q56 c;

    public xo6(Map.Entry entry, q56 q56Var) {
        super((byte) 0);
        this.b = entry;
        this.c = q56Var;
    }

    @Override
    public final Object getKey() {
        return this.b.getKey();
    }

    @Override
    public final Object getValue() {
        Map.Entry entry = this.b;
        return this.c.l(entry.getKey(), entry.getValue());
    }
}

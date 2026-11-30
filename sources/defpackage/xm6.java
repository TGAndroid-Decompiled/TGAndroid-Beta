package defpackage;

import java.util.Map;
public final class xm6 extends n3 {
    public final Map.Entry b;
    public final an6 c;

    public xm6(Map.Entry entry, an6 an6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = an6Var;
    }

    @Override
    public final Object getKey() {
        return this.b.getKey();
    }

    @Override
    public final Object getValue() {
        Map.Entry entry = this.b;
        return this.c.c(entry.getKey(), entry.getValue());
    }
}

package defpackage;

import java.util.Map;
public final class zx6 extends n3 {
    public final Map.Entry b;
    public final cy6 c;

    public zx6(Map.Entry entry, cy6 cy6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = cy6Var;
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

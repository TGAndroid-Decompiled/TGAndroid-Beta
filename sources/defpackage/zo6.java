package defpackage;

import java.util.Map;
public final class zo6 extends n3 {
    public final Map.Entry b;
    public final cp6 c;

    public zo6(Map.Entry entry, cp6 cp6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = cp6Var;
    }

    @Override
    public final Object getKey() {
        return this.b.getKey();
    }

    @Override
    public final Object getValue() {
        Map.Entry entry = this.b;
        return this.c.e(entry.getKey(), entry.getValue());
    }
}

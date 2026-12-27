package defpackage;

import j$.util.Objects;
import java.util.Map;
public final class y06 extends jee {
    public final jee b;
    public Object c;
    public jee d;

    public y06(u06 u06Var) {
        super((byte) 0);
        this.b = u06Var.e.entrySet().n();
        this.c = null;
        this.d = i76.e;
    }

    @Override
    public final boolean hasNext() {
        if (!this.d.hasNext() && !this.b.hasNext()) {
            return false;
        }
        return true;
    }

    @Override
    public final Object next() {
        if (!this.d.hasNext()) {
            Map.Entry entry = (Map.Entry) this.b.next();
            this.c = entry.getKey();
            this.d = ((o06) entry.getValue()).n();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new p06(obj, this.d.next());
    }
}

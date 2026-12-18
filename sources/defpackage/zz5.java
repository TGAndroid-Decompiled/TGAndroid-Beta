package defpackage;

import j$.util.Objects;
import java.util.Map;
public final class zz5 extends xsc {
    public final xsc b;
    public Object c;
    public xsc d;

    public zz5(vz5 vz5Var) {
        super((byte) 0);
        this.b = vz5Var.e.entrySet().n();
        this.c = null;
        this.d = i66.e;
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
            this.d = ((pz5) entry.getValue()).n();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new qz5(obj, this.d.next());
    }
}

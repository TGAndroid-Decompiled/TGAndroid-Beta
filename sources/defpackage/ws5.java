package defpackage;

import j$.util.Objects;
import java.util.Map;
public final class ws5 extends khc {
    public final khc b;
    public Object c;
    public khc d;

    public ws5(ss5 ss5Var) {
        super((byte) 0);
        dg9 dg9Var = ss5Var.e;
        dt5 dt5Var = dg9Var.a;
        if (dt5Var == null) {
            dt5Var = dg9Var.c();
            dg9Var.a = dt5Var;
        }
        this.b = dt5Var.n();
        this.c = null;
        this.d = wy5.e;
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
            this.d = ((ls5) entry.getValue()).n();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new ms5(obj, this.d.next());
    }
}

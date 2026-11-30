package defpackage;

import j$.util.Objects;
import java.util.Map;
public final class xq5 extends tdc {
    public final tdc b;
    public Object c;
    public tdc d;

    public xq5(tq5 tq5Var) {
        super((byte) 0);
        dd9 dd9Var = tq5Var.e;
        er5 er5Var = dd9Var.a;
        if (er5Var == null) {
            er5Var = dd9Var.c();
            dd9Var.a = er5Var;
        }
        this.b = er5Var.n();
        this.c = null;
        this.d = sw5.e;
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
            this.d = ((mq5) entry.getValue()).n();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new nq5(obj, this.d.next());
    }
}

package defpackage;

import j$.util.Objects;
public final class wr5 extends yec {
    public int b;
    public Object c;
    public final yec d;

    public wr5(yec yecVar) {
        super((byte) 0);
        this.d = yecVar;
    }

    @Override
    public final boolean hasNext() {
        if (this.b <= 0 && !this.d.hasNext()) {
            return false;
        }
        return true;
    }

    @Override
    public final Object next() {
        int i = this.b;
        if (i <= 0) {
            cv7 cv7Var = (cv7) this.d.next();
            this.c = cv7Var.a;
            i = cv7Var.a();
            this.b = i;
        }
        this.b = i - 1;
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return obj;
    }
}

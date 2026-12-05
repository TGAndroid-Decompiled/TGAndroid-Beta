package defpackage;

import j$.util.Objects;
public final class ys5 extends khc {
    public int b;
    public Object c;
    public final khc d;

    public ys5(khc khcVar) {
        super((byte) 0);
        this.d = khcVar;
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
            cx7 cx7Var = (cx7) this.d.next();
            this.c = cx7Var.a;
            i = cx7Var.a();
            this.b = i;
        }
        this.b = i - 1;
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return obj;
    }
}

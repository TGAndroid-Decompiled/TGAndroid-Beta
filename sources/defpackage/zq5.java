package defpackage;

import j$.util.Objects;
public final class zq5 extends tdc {
    public int b;
    public Object c;
    public final tdc d;

    public zq5(tdc tdcVar) {
        super((byte) 0);
        this.d = tdcVar;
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
            yt7 yt7Var = (yt7) this.d.next();
            this.c = yt7Var.a;
            i = yt7Var.a();
            this.b = i;
        }
        this.b = i - 1;
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return obj;
    }
}

package defpackage;

import j$.util.Objects;
public final class y9d extends x9d {
    public static final y9d s = new y9d(new Object[0]);
    public final transient Object[] r;

    public y9d(Object[] objArr) {
        super((byte) 0);
        this.r = objArr;
    }

    @Override
    public final Object get(int i) {
        h9f.a(i, 0);
        Object obj = this.r[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override
    public final int h(Object[] objArr) {
        System.arraycopy(this.r, 0, objArr, 0, 0);
        return 0;
    }

    @Override
    public final Object[] k() {
        return this.r;
    }

    @Override
    public final int size() {
        return 0;
    }
}

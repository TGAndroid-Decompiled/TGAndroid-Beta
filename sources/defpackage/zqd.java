package defpackage;

import j$.util.Objects;
public final class zqd extends yqd {
    public static final zqd s = new zqd(new Object[0]);
    public final transient Object[] r;

    public zqd(Object[] objArr) {
        super((byte) 0);
        this.r = objArr;
    }

    @Override
    public final int c(Object[] objArr) {
        System.arraycopy(this.r, 0, objArr, 0, 0);
        return 0;
    }

    @Override
    public final Object get(int i) {
        zqf.a(i, 0);
        Object obj = this.r[i];
        Objects.requireNonNull(obj);
        return obj;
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

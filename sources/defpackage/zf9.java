package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class zf9 extends rs5 {
    public final ag9 c;

    public zf9(ag9 ag9Var) {
        this.c = ag9Var;
    }

    @Override
    public final Object get(int i) {
        ag9 ag9Var = this.c;
        q4f.j(i, ag9Var.h);
        Object[] objArr = ag9Var.e;
        int i2 = i << 1;
        boolean z = ag9Var.f;
        Object obj = objArr[i2 + (z ? 1 : 0)];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + (!z ? 1 : 0)];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override
    public final boolean m() {
        return true;
    }

    @Override
    public final int size() {
        return this.c.h;
    }
}

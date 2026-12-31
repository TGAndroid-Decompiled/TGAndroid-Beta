package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class xd9 extends vr5 {
    public final yd9 c;

    public xd9(yd9 yd9Var) {
        this.c = yd9Var;
    }

    @Override
    public final Object get(int i) {
        yd9 yd9Var = this.c;
        a7i.j(i, yd9Var.h);
        Object[] objArr = yd9Var.e;
        int i2 = i << 1;
        boolean z = yd9Var.f;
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

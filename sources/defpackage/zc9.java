package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class zc9 extends sq5 {
    public final ad9 c;

    public zc9(ad9 ad9Var) {
        this.c = ad9Var;
    }

    @Override
    public final Object get(int i) {
        ad9 ad9Var = this.c;
        u0f.j(i, ad9Var.h);
        Object[] objArr = ad9Var.e;
        int i2 = i << 1;
        boolean z = ad9Var.f;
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

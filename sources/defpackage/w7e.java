package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class w7e extends g5e {
    public final d8e c;

    public w7e(d8e d8eVar) {
        this.c = d8eVar;
    }

    @Override
    public final Object get(int i) {
        d8e d8eVar = this.c;
        brf.a(i, d8eVar.e);
        Object[] objArr = d8eVar.d;
        int i2 = i << 1;
        Object obj = objArr[i2];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override
    public final boolean l() {
        return true;
    }

    @Override
    public final int size() {
        return this.c.e;
    }
}

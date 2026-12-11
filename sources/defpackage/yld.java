package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class yld extends hkd {
    public final cmd r;

    public yld(cmd cmdVar) {
        super((byte) 2);
        this.r = cmdVar;
    }

    @Override
    public final Object get(int i) {
        cmd cmdVar = this.r;
        kjf.a(i, cmdVar.w);
        Object[] objArr = cmdVar.s;
        int i2 = i << 1;
        Object obj = objArr[i2];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override
    public final int size() {
        return this.r.w;
    }
}

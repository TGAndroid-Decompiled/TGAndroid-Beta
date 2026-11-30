package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class xfd extends hed {
    public final bgd r;

    public xfd(bgd bgdVar) {
        super((byte) 2);
        this.r = bgdVar;
    }

    @Override
    public final Object get(int i) {
        bgd bgdVar = this.r;
        ccf.a(i, bgdVar.w);
        Object[] objArr = bgdVar.s;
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

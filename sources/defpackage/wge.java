package defpackage;

import java.util.AbstractMap;
public final class wge extends cfe {
    public final che r;

    public wge(che cheVar) {
        super((byte) 5);
        this.r = cheVar;
    }

    @Override
    public final Object get(int i) {
        che cheVar = this.r;
        cdf.a(i, cheVar.x);
        Object[] objArr = cheVar.w;
        int i2 = i << 1;
        Object obj = objArr[i2];
        obj.getClass();
        Object obj2 = objArr[i2 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override
    public final int size() {
        return this.r.x;
    }
}

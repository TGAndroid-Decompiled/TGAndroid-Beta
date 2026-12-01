package defpackage;

import java.util.AbstractMap;
public final class yfe extends eee {
    public final ege r;

    public yfe(ege egeVar) {
        super((byte) 5);
        this.r = egeVar;
    }

    @Override
    public final Object get(int i) {
        ege egeVar = this.r;
        dcf.a(i, egeVar.x);
        Object[] objArr = egeVar.w;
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

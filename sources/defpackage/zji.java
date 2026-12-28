package defpackage;

import java.util.AbstractMap;
public final class zji extends jhi {
    public final n7g h;

    public zji(n7g n7gVar) {
        super((byte) 3);
        this.h = n7gVar;
    }

    @Override
    public final Object get(int i) {
        n7g n7gVar = this.h;
        r8i.a(i, n7gVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = n7gVar.n;
        Object obj = objArr[i2];
        obj.getClass();
        Object obj2 = objArr[i2 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override
    public final int size() {
        return this.h.r ? 1 : 0;
    }
}

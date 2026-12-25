package defpackage;

import java.util.AbstractMap;
public final class vwe extends bve {
    public final bxe r;

    public vwe(bxe bxeVar) {
        super((byte) 5);
        this.r = bxeVar;
    }

    @Override
    public final Object get(int i) {
        bxe bxeVar = this.r;
        ptf.a(i, bxeVar.x);
        Object[] objArr = bxeVar.w;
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

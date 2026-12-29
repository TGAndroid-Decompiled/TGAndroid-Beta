package defpackage;

import java.util.AbstractMap;
public final class zog extends xng {
    public final fpg r;

    public zog(fpg fpgVar) {
        super((byte) 4);
        this.r = fpgVar;
    }

    @Override
    public final Object get(int i) {
        npg npgVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(npgVar.c.x.get(i), npgVar.d.get(i));
    }

    @Override
    public final int size() {
        return this.r.s.d.size();
    }
}

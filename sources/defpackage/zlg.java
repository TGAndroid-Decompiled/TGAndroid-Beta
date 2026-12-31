package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class zlg extends jkg {
    public final dmg r;

    public zlg(dmg dmgVar) {
        super((byte) 2);
        this.r = dmgVar;
    }

    @Override
    public final Object get(int i) {
        dmg dmgVar = this.r;
        imi.a(i, dmgVar.w);
        Object[] objArr = dmgVar.s;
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

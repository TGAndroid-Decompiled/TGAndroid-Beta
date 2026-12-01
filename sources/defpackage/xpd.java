package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class xpd extends jnd {
    public final transient nhd h;
    public final transient Object[] n;
    public final transient boolean r;

    public xpd(nhd nhdVar, Object[] objArr) {
        super((byte) 1);
        this.h = nhdVar;
        this.n = objArr;
        this.r = true;
    }

    @Override
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.h.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final int h(Object[] objArr) {
        vmd vmdVar = this.f;
        if (vmdVar == null) {
            vmdVar = new tpd(this);
            this.f = vmdVar;
        }
        return vmdVar.h(objArr);
    }

    @Override
    public final Iterator iterator() {
        vmd vmdVar = this.f;
        if (vmdVar == null) {
            vmdVar = new tpd(this);
            this.f = vmdVar;
        }
        return vmdVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}

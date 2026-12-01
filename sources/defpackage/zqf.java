package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class zqf extends xmf {
    public final transient nhd h;
    public final transient Object[] n;
    public final transient boolean r;

    public zqf(nhd nhdVar, Object[] objArr) {
        super((byte) 2);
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
        khf khfVar = this.f;
        if (khfVar == null) {
            khfVar = new nqf(this);
            this.f = khfVar;
        }
        return khfVar.h(objArr);
    }

    @Override
    public final Iterator iterator() {
        khf khfVar = this.f;
        if (khfVar == null) {
            khfVar = new nqf(this);
            this.f = khfVar;
        }
        return khfVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}

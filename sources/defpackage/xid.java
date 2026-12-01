package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class xid extends did {
    public final transient rhd r;
    public final transient Object[] s;
    public final transient int w;

    public xid(rhd rhdVar, Object[] objArr, int i) {
        super((byte) 2);
        this.r = rhdVar;
        this.s = objArr;
        this.w = i;
    }

    @Override
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.r.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final Iterator iterator() {
        dhd dhdVar = this.n;
        if (dhdVar == null) {
            dhdVar = new tid(this);
            this.n = dhdVar;
        }
        return dhdVar.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        dhd dhdVar = this.n;
        if (dhdVar == null) {
            dhdVar = new tid(this);
            this.n = dhdVar;
        }
        return dhdVar.p(objArr);
    }

    @Override
    public final int size() {
        return this.w;
    }
}

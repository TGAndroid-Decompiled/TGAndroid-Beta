package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class wid extends cid {
    public final transient qhd r;
    public final transient Object[] s;
    public final transient int w;

    public wid(qhd qhdVar, Object[] objArr, int i) {
        super((byte) 2);
        this.r = qhdVar;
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
        chd chdVar = this.n;
        if (chdVar == null) {
            chdVar = new sid(this);
            this.n = chdVar;
        }
        return chdVar.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        chd chdVar = this.n;
        if (chdVar == null) {
            chdVar = new sid(this);
            this.n = chdVar;
        }
        return chdVar.p(objArr);
    }

    @Override
    public final int size() {
        return this.w;
    }
}

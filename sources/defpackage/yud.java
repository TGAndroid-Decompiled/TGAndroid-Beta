package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class yud extends ksd {
    public final transient pmd h;
    public final transient Object[] n;
    public final transient boolean r;

    public yud(pmd pmdVar, Object[] objArr) {
        super((byte) 1);
        this.h = pmdVar;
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
        xrd xrdVar = this.f;
        if (xrdVar == null) {
            xrdVar = new uud(this);
            this.f = xrdVar;
        }
        return xrdVar.h(objArr);
    }

    @Override
    public final Iterator iterator() {
        xrd xrdVar = this.f;
        if (xrdVar == null) {
            xrdVar = new uud(this);
            this.f = xrdVar;
        }
        return xrdVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}

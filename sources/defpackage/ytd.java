package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class ytd extends tqd {
    public final transient cnd h;
    public final transient Object[] n;
    public final transient boolean r;

    public ytd(cnd cndVar, Object[] objArr) {
        super((byte) 0);
        this.h = cndVar;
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
        ypd ypdVar = this.f;
        if (ypdVar == null) {
            ypdVar = new ttd(this);
            this.f = ypdVar;
        }
        return ypdVar.h(objArr);
    }

    @Override
    public final Iterator iterator() {
        ypd ypdVar = this.f;
        if (ypdVar == null) {
            ypdVar = new ttd(this);
            this.f = ypdVar;
        }
        return ypdVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}

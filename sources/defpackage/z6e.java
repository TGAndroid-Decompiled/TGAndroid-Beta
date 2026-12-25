package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class z6e extends k4e {
    public final transient ryd h;
    public final transient Object[] n;
    public final transient boolean r;

    public z6e(ryd rydVar, Object[] objArr) {
        super((byte) 1);
        this.h = rydVar;
        this.n = objArr;
        this.r = true;
    }

    @Override
    public final int c(Object[] objArr) {
        v3e v3eVar = this.f;
        if (v3eVar == null) {
            v3eVar = new u6e(this);
            this.f = v3eVar;
        }
        return v3eVar.c(objArr);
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
    public final Iterator iterator() {
        v3e v3eVar = this.f;
        if (v3eVar == null) {
            v3eVar = new u6e(this);
            this.f = v3eVar;
        }
        return v3eVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}

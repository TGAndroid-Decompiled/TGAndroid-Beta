package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class xzf extends vvf {
    public final transient kqd h;
    public final transient Object[] n;
    public final transient boolean r;

    public xzf(kqd kqdVar, Object[] objArr) {
        super((byte) 2);
        this.h = kqdVar;
        this.n = objArr;
        this.r = true;
    }

    @Override
    public final int c(Object[] objArr) {
        hqf hqfVar = this.f;
        if (hqfVar == null) {
            hqfVar = new lzf(this);
            this.f = hqfVar;
        }
        return hqfVar.c(objArr);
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
        hqf hqfVar = this.f;
        if (hqfVar == null) {
            hqfVar = new lzf(this);
            this.f = hqfVar;
        }
        return hqfVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}

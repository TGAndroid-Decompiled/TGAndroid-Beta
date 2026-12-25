package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class y7g extends w3g {
    public final transient ryd h;
    public final transient Object[] n;
    public final transient boolean r;

    public y7g(ryd rydVar, Object[] objArr) {
        super((byte) 2);
        this.h = rydVar;
        this.n = objArr;
        this.r = true;
    }

    @Override
    public final int c(Object[] objArr) {
        jyf jyfVar = this.f;
        if (jyfVar == null) {
            jyfVar = new m7g(this);
            this.f = jyfVar;
        }
        return jyfVar.c(objArr);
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
        jyf jyfVar = this.f;
        if (jyfVar == null) {
            jyfVar = new m7g(this);
            this.f = jyfVar;
        }
        return jyfVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}

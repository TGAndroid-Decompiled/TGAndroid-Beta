package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class wyd extends hwd {
    public final transient kqd h;
    public final transient Object[] n;
    public final transient boolean r;

    public wyd(kqd kqdVar, Object[] objArr) {
        super((byte) 1);
        this.h = kqdVar;
        this.n = objArr;
        this.r = true;
    }

    @Override
    public final int c(Object[] objArr) {
        tvd tvdVar = this.f;
        if (tvdVar == null) {
            tvdVar = new ryd(this);
            this.f = tvdVar;
        }
        return tvdVar.c(objArr);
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
        tvd tvdVar = this.f;
        if (tvdVar == null) {
            tvdVar = new ryd(this);
            this.f = tvdVar;
        }
        return tvdVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}

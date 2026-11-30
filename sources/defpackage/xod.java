package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class xod extends imd {
    public final transient ngd h;
    public final transient Object[] n;
    public final transient boolean r;

    public xod(ngd ngdVar, Object[] objArr) {
        super((byte) 1);
        this.h = ngdVar;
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
        vld vldVar = this.f;
        if (vldVar == null) {
            vldVar = new sod(this);
            this.f = vldVar;
        }
        return vldVar.h(objArr);
    }

    @Override
    public final Iterator iterator() {
        vld vldVar = this.f;
        if (vldVar == null) {
            vldVar = new sod(this);
            this.f = vldVar;
        }
        return vldVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}

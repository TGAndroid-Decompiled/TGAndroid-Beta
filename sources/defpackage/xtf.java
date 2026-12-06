package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class xtf extends vpf {
    public final transient kkd h;
    public final transient Object[] n;
    public final transient boolean r;

    public xtf(kkd kkdVar, Object[] objArr) {
        super((byte) 2);
        this.h = kkdVar;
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
        ikf ikfVar = this.f;
        if (ikfVar == null) {
            ikfVar = new ltf(this);
            this.f = ikfVar;
        }
        return ikfVar.h(objArr);
    }

    @Override
    public final Iterator iterator() {
        ikf ikfVar = this.f;
        if (ikfVar == null) {
            ikfVar = new ltf(this);
            this.f = ikfVar;
        }
        return ikfVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}

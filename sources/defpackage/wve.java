package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class wve extends sue {
    public final transient mxd s;
    public final transient Object[] w;
    public final transient int x;

    public wve(mxd mxdVar, Object[] objArr, int i) {
        super((byte) 5);
        this.s = mxdVar;
        this.w = objArr;
        this.x = i;
    }

    public final vte A() {
        return new qve(this);
    }

    @Override
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.s.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final Iterator iterator() {
        vte vteVar = this.n;
        if (vteVar == null) {
            vteVar = A();
            this.n = vteVar;
        }
        return vteVar.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        vte vteVar = this.n;
        if (vteVar == null) {
            vteVar = A();
            this.n = vteVar;
        }
        return vteVar.p(objArr);
    }

    @Override
    public final int size() {
        return this.x;
    }
}

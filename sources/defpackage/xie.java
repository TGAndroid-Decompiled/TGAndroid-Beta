package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class xie extends the {
    public final transient kkd s;
    public final transient Object[] w;
    public final transient int x;

    public xie(kkd kkdVar, Object[] objArr, int i) {
        super((byte) 5);
        this.s = kkdVar;
        this.w = objArr;
        this.x = i;
    }

    public final xge A() {
        return new rie(this);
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
        xge xgeVar = this.n;
        if (xgeVar == null) {
            xgeVar = A();
            this.n = xgeVar;
        }
        return xgeVar.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        xge xgeVar = this.n;
        if (xgeVar == null) {
            xgeVar = A();
            this.n = xgeVar;
        }
        return xgeVar.p(objArr);
    }

    @Override
    public final int size() {
        return this.x;
    }
}

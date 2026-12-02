package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class wjd extends cjd {
    public final transient qid r;
    public final transient Object[] s;
    public final transient int w;

    public wjd(qid qidVar, Object[] objArr, int i) {
        super((byte) 2);
        this.r = qidVar;
        this.s = objArr;
        this.w = i;
    }

    @Override
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.r.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final Iterator iterator() {
        cid cidVar = this.n;
        if (cidVar == null) {
            cidVar = new sjd(this);
            this.n = cidVar;
        }
        return cidVar.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        cid cidVar = this.n;
        if (cidVar == null) {
            cidVar = new sjd(this);
            this.n = cidVar;
        }
        return cidVar.p(objArr);
    }

    @Override
    public final int size() {
        return this.w;
    }
}

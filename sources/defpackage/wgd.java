package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class wgd extends AbstractSet {
    public final byte a;
    public final rq2 b;

    public wgd(rq2 rq2Var, byte b) {
        this.a = b;
        this.b = rq2Var;
    }

    @Override
    public final void clear() {
        byte b = this.a;
        rq2 rq2Var = this.b;
        switch (b) {
            case 0:
                rq2Var.clear();
                return;
            default:
                rq2Var.clear();
                return;
        }
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.a;
        rq2 rq2Var = this.b;
        switch (b) {
            case 0:
                Map n = rq2Var.n();
                if (n != null) {
                    return n.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int x = rq2Var.x(entry.getKey());
                    if (x != -1) {
                        Object[] objArr = rq2Var.e;
                        objArr.getClass();
                        if (ccf.a(objArr[x], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return rq2Var.containsKey(obj);
        }
    }

    @Override
    public final Iterator iterator() {
        byte b = this.a;
        rq2 rq2Var = this.b;
        switch (b) {
            case 0:
                Map n = rq2Var.n();
                if (n != null) {
                    return n.entrySet().iterator();
                }
                return new lgd(rq2Var, (byte) 1);
            default:
                Map n2 = rq2Var.n();
                if (n2 != null) {
                    return n2.keySet().iterator();
                }
                return new lgd(rq2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        rq2 rq2Var = this.b;
        switch (b) {
            case 0:
                Map n = rq2Var.n();
                if (n != null) {
                    return n.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!rq2Var.t()) {
                        int w = rq2Var.w();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = rq2Var.b;
                        obj2.getClass();
                        int[] iArr = rq2Var.c;
                        iArr.getClass();
                        Object[] objArr = rq2Var.d;
                        objArr.getClass();
                        Object[] objArr2 = rq2Var.e;
                        objArr2.getClass();
                        int a = p7f.a(key, value, w, obj2, iArr, objArr, objArr2);
                        if (a != -1) {
                            rq2Var.r(a, w);
                            rq2Var.h--;
                            rq2Var.f += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                Map n2 = rq2Var.n();
                if (n2 != null) {
                    return n2.keySet().remove(obj);
                }
                if (rq2Var.z(obj) != rq2.y) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int size() {
        byte b = this.a;
        rq2 rq2Var = this.b;
        switch (b) {
            case 0:
                return rq2Var.size();
            default:
                return rq2Var.size();
        }
    }
}

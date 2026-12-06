package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class zld extends AbstractSet {
    public final byte a;
    public final gr2 b;

    public zld(gr2 gr2Var, byte b) {
        this.a = b;
        this.b = gr2Var;
    }

    @Override
    public final void clear() {
        byte b = this.a;
        gr2 gr2Var = this.b;
        switch (b) {
            case 0:
                gr2Var.clear();
                return;
            default:
                gr2Var.clear();
                return;
        }
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.a;
        gr2 gr2Var = this.b;
        switch (b) {
            case 0:
                Map n = gr2Var.n();
                if (n != null) {
                    return n.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int x = gr2Var.x(entry.getKey());
                    if (x != -1) {
                        Object[] objArr = gr2Var.e;
                        objArr.getClass();
                        if (nhf.a(objArr[x], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return gr2Var.containsKey(obj);
        }
    }

    @Override
    public final Iterator iterator() {
        byte b = this.a;
        gr2 gr2Var = this.b;
        switch (b) {
            case 0:
                Map n = gr2Var.n();
                if (n != null) {
                    return n.entrySet().iterator();
                }
                return new old(gr2Var, (byte) 1);
            default:
                Map n2 = gr2Var.n();
                if (n2 != null) {
                    return n2.keySet().iterator();
                }
                return new old(gr2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        gr2 gr2Var = this.b;
        switch (b) {
            case 0:
                Map n = gr2Var.n();
                if (n != null) {
                    return n.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!gr2Var.t()) {
                        int w = gr2Var.w();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = gr2Var.b;
                        obj2.getClass();
                        int[] iArr = gr2Var.c;
                        iArr.getClass();
                        Object[] objArr = gr2Var.d;
                        objArr.getClass();
                        Object[] objArr2 = gr2Var.e;
                        objArr2.getClass();
                        int a = ycf.a(key, value, w, obj2, iArr, objArr, objArr2);
                        if (a != -1) {
                            gr2Var.r(a, w);
                            gr2Var.h--;
                            gr2Var.f += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                Map n2 = gr2Var.n();
                if (n2 != null) {
                    return n2.keySet().remove(obj);
                }
                if (gr2Var.z(obj) != gr2.y) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int size() {
        byte b = this.a;
        gr2 gr2Var = this.b;
        switch (b) {
            case 0:
                return gr2Var.size();
            default:
                return gr2Var.size();
        }
    }
}

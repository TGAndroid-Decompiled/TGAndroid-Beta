package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class whd extends AbstractSet {
    public final byte a;
    public final cr2 b;

    public whd(cr2 cr2Var, byte b) {
        this.a = b;
        this.b = cr2Var;
    }

    @Override
    public final void clear() {
        byte b = this.a;
        cr2 cr2Var = this.b;
        switch (b) {
            case 0:
                cr2Var.clear();
                return;
            default:
                cr2Var.clear();
                return;
        }
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.a;
        cr2 cr2Var = this.b;
        switch (b) {
            case 0:
                Map m = cr2Var.m();
                if (m != null) {
                    return m.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int s = cr2Var.s(entry.getKey());
                    if (s != -1) {
                        Object[] objArr = cr2Var.e;
                        objArr.getClass();
                        if (ycf.a(objArr[s], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return cr2Var.containsKey(obj);
        }
    }

    @Override
    public final Iterator iterator() {
        byte b = this.a;
        cr2 cr2Var = this.b;
        switch (b) {
            case 0:
                Map m = cr2Var.m();
                if (m != null) {
                    return m.entrySet().iterator();
                }
                return new dhd(cr2Var, (byte) 1);
            default:
                Map m2 = cr2Var.m();
                if (m2 != null) {
                    return m2.keySet().iterator();
                }
                return new dhd(cr2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        cr2 cr2Var = this.b;
        switch (b) {
            case 0:
                Map m = cr2Var.m();
                if (m != null) {
                    return m.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!cr2Var.p()) {
                        int q = cr2Var.q();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = cr2Var.b;
                        obj2.getClass();
                        int[] iArr = cr2Var.c;
                        iArr.getClass();
                        Object[] objArr = cr2Var.d;
                        objArr.getClass();
                        Object[] objArr2 = cr2Var.e;
                        objArr2.getClass();
                        int a = xaf.a(key, value, q, obj2, iArr, objArr, objArr2);
                        if (a != -1) {
                            cr2Var.o(a, q);
                            cr2Var.h--;
                            cr2Var.f += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                Map m2 = cr2Var.m();
                if (m2 != null) {
                    return m2.keySet().remove(obj);
                }
                if (cr2Var.v(obj) != cr2.x) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int size() {
        byte b = this.a;
        cr2 cr2Var = this.b;
        switch (b) {
            case 0:
                return cr2Var.size();
            default:
                return cr2Var.size();
        }
    }
}

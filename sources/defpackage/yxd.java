package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class yxd extends AbstractSet {
    public final byte a;
    public final cu2 b;

    public yxd(cu2 cu2Var, byte b) {
        this.a = b;
        this.b = cu2Var;
    }

    @Override
    public final void clear() {
        byte b = this.a;
        cu2 cu2Var = this.b;
        switch (b) {
            case 0:
                cu2Var.clear();
                return;
            default:
                cu2Var.clear();
                return;
        }
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.a;
        cu2 cu2Var = this.b;
        switch (b) {
            case 0:
                Map m = cu2Var.m();
                if (m != null) {
                    return m.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int s = cu2Var.s(entry.getKey());
                    if (s != -1) {
                        Object[] objArr = cu2Var.e;
                        objArr.getClass();
                        if (ktf.a(objArr[s], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return cu2Var.containsKey(obj);
        }
    }

    @Override
    public final Iterator iterator() {
        byte b = this.a;
        cu2 cu2Var = this.b;
        switch (b) {
            case 0:
                Map m = cu2Var.m();
                if (m != null) {
                    return m.entrySet().iterator();
                }
                return new ixd(cu2Var, (byte) 1);
            default:
                Map m2 = cu2Var.m();
                if (m2 != null) {
                    return m2.keySet().iterator();
                }
                return new ixd(cu2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        cu2 cu2Var = this.b;
        switch (b) {
            case 0:
                Map m = cu2Var.m();
                if (m != null) {
                    return m.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!cu2Var.p()) {
                        int q = cu2Var.q();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = cu2Var.b;
                        obj2.getClass();
                        int[] iArr = cu2Var.c;
                        iArr.getClass();
                        Object[] objArr = cu2Var.d;
                        objArr.getClass();
                        Object[] objArr2 = cu2Var.e;
                        objArr2.getClass();
                        int a = yrf.a(key, value, q, obj2, iArr, objArr, objArr2);
                        if (a != -1) {
                            cu2Var.o(a, q);
                            cu2Var.h--;
                            cu2Var.f += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                Map m2 = cu2Var.m();
                if (m2 != null) {
                    return m2.keySet().remove(obj);
                }
                if (cu2Var.v(obj) != cu2.x) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int size() {
        byte b = this.a;
        cu2 cu2Var = this.b;
        switch (b) {
            case 0:
                return cu2Var.size();
            default:
                return cu2Var.size();
        }
    }
}

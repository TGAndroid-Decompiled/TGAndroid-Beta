package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class whd extends AbstractSet {
    public final byte a;
    public final br2 b;

    public whd(br2 br2Var, byte b) {
        this.a = b;
        this.b = br2Var;
    }

    @Override
    public final void clear() {
        byte b = this.a;
        br2 br2Var = this.b;
        switch (b) {
            case 0:
                br2Var.clear();
                return;
            default:
                br2Var.clear();
                return;
        }
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.a;
        br2 br2Var = this.b;
        switch (b) {
            case 0:
                Map m = br2Var.m();
                if (m != null) {
                    return m.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int s = br2Var.s(entry.getKey());
                    if (s != -1) {
                        Object[] objArr = br2Var.e;
                        objArr.getClass();
                        if (ycf.a(objArr[s], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return br2Var.containsKey(obj);
        }
    }

    @Override
    public final Iterator iterator() {
        byte b = this.a;
        br2 br2Var = this.b;
        switch (b) {
            case 0:
                Map m = br2Var.m();
                if (m != null) {
                    return m.entrySet().iterator();
                }
                return new dhd(br2Var, (byte) 1);
            default:
                Map m2 = br2Var.m();
                if (m2 != null) {
                    return m2.keySet().iterator();
                }
                return new dhd(br2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        br2 br2Var = this.b;
        switch (b) {
            case 0:
                Map m = br2Var.m();
                if (m != null) {
                    return m.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!br2Var.p()) {
                        int q = br2Var.q();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = br2Var.b;
                        obj2.getClass();
                        int[] iArr = br2Var.c;
                        iArr.getClass();
                        Object[] objArr = br2Var.d;
                        objArr.getClass();
                        Object[] objArr2 = br2Var.e;
                        objArr2.getClass();
                        int a = xaf.a(key, value, q, obj2, iArr, objArr, objArr2);
                        if (a != -1) {
                            br2Var.o(a, q);
                            br2Var.h--;
                            br2Var.f += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                Map m2 = br2Var.m();
                if (m2 != null) {
                    return m2.keySet().remove(obj);
                }
                if (br2Var.v(obj) != br2.x) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int size() {
        byte b = this.a;
        br2 br2Var = this.b;
        switch (b) {
            case 0:
                return br2Var.size();
            default:
                return br2Var.size();
        }
    }
}

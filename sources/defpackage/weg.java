package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class weg extends AbstractSet {
    public final byte a;
    public final ir2 b;

    public weg(ir2 ir2Var, byte b) {
        this.a = b;
        this.b = ir2Var;
    }

    @Override
    public final void clear() {
        byte b = this.a;
        ir2 ir2Var = this.b;
        switch (b) {
            case 0:
                ir2Var.clear();
                return;
            default:
                ir2Var.clear();
                return;
        }
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.a;
        ir2 ir2Var = this.b;
        switch (b) {
            case 0:
                Map n = ir2Var.n();
                if (n != null) {
                    return n.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int x = ir2Var.x(entry.getKey());
                    if (x != -1) {
                        Object[] objArr = ir2Var.e;
                        objArr.getClass();
                        if (tci.a(objArr[x], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ir2Var.containsKey(obj);
        }
    }

    @Override
    public final Iterator iterator() {
        byte b = this.a;
        ir2 ir2Var = this.b;
        switch (b) {
            case 0:
                Map n = ir2Var.n();
                if (n != null) {
                    return n.entrySet().iterator();
                }
                return new meg(ir2Var, (byte) 1);
            default:
                Map n2 = ir2Var.n();
                if (n2 != null) {
                    return n2.keySet().iterator();
                }
                return new meg(ir2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        ir2 ir2Var = this.b;
        switch (b) {
            case 0:
                Map n = ir2Var.n();
                if (n != null) {
                    return n.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!ir2Var.t()) {
                        int w = ir2Var.w();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = ir2Var.b;
                        obj2.getClass();
                        int[] iArr = ir2Var.c;
                        iArr.getClass();
                        Object[] objArr = ir2Var.d;
                        objArr.getClass();
                        Object[] objArr2 = ir2Var.e;
                        objArr2.getClass();
                        int a = h7i.a(key, value, w, obj2, iArr, objArr, objArr2);
                        if (a != -1) {
                            ir2Var.r(a, w);
                            ir2Var.h--;
                            ir2Var.f += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                Map n2 = ir2Var.n();
                if (n2 != null) {
                    return n2.keySet().remove(obj);
                }
                if (ir2Var.z(obj) != ir2.y) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int size() {
        byte b = this.a;
        ir2 ir2Var = this.b;
        switch (b) {
            case 0:
                return ir2Var.size();
            default:
                return ir2Var.size();
        }
    }
}

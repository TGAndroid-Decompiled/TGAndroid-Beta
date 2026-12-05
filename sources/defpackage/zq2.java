package defpackage;

import j$.util.Objects;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class zq2 extends AbstractSet {
    public final byte a;
    public final cr2 b;

    public zq2(cr2 cr2Var, byte b) {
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
                Map d = cr2Var.d();
                if (d != null) {
                    return d.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int f = cr2Var.f(entry.getKey());
                    if (f != -1 && j3f.a(cr2Var.l(f), entry.getValue())) {
                        return true;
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
                Map d = cr2Var.d();
                if (d != null) {
                    return d.entrySet().iterator();
                }
                return new yq2(cr2Var, (byte) 1);
            default:
                Map d2 = cr2Var.d();
                if (d2 != null) {
                    return d2.keySet().iterator();
                }
                return new yq2(cr2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        cr2 cr2Var = this.b;
        switch (b) {
            case 0:
                Map d = cr2Var.d();
                if (d != null) {
                    return d.entrySet().remove(obj);
                }
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (cr2Var.i()) {
                    return false;
                }
                int e = cr2Var.e();
                Object key = entry.getKey();
                Object value = entry.getValue();
                Object obj2 = cr2Var.b;
                Objects.requireNonNull(obj2);
                int[] iArr = cr2Var.c;
                Objects.requireNonNull(iArr);
                Object[] objArr = cr2Var.d;
                Objects.requireNonNull(objArr);
                Object[] objArr2 = cr2Var.e;
                Objects.requireNonNull(objArr2);
                int c = p6e.c(key, value, e, obj2, iArr, objArr, objArr2);
                if (c == -1) {
                    return false;
                }
                cr2Var.h(c, e);
                cr2Var.h--;
                cr2Var.f += 32;
                return true;
            default:
                Map d2 = cr2Var.d();
                if (d2 != null) {
                    return d2.keySet().remove(obj);
                }
                if (cr2Var.j(obj) == cr2.w) {
                    return false;
                }
                return true;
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

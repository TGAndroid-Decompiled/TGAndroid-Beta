package defpackage;

import j$.util.Objects;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class zt2 extends AbstractSet {
    public final byte a;
    public final cu2 b;

    public zt2(cu2 cu2Var, byte b) {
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
                Map d = cu2Var.d();
                if (d != null) {
                    return d.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int f = cu2Var.f(entry.getKey());
                    if (f != -1 && kif.a(cu2Var.l(f), entry.getValue())) {
                        return true;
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
                Map d = cu2Var.d();
                if (d != null) {
                    return d.entrySet().iterator();
                }
                return new yt2(cu2Var, (byte) 1);
            default:
                Map d2 = cu2Var.d();
                if (d2 != null) {
                    return d2.keySet().iterator();
                }
                return new yt2(cu2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        cu2 cu2Var = this.b;
        switch (b) {
            case 0:
                Map d = cu2Var.d();
                if (d != null) {
                    return d.entrySet().remove(obj);
                }
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (cu2Var.i()) {
                    return false;
                }
                int e = cu2Var.e();
                Object key = entry.getKey();
                Object value = entry.getValue();
                Object obj2 = cu2Var.b;
                Objects.requireNonNull(obj2);
                int[] iArr = cu2Var.c;
                Objects.requireNonNull(iArr);
                Object[] objArr = cu2Var.d;
                Objects.requireNonNull(objArr);
                Object[] objArr2 = cu2Var.e;
                Objects.requireNonNull(objArr2);
                int c = h0f.c(key, value, e, obj2, iArr, objArr, objArr2);
                if (c == -1) {
                    return false;
                }
                cu2Var.h(c, e);
                cu2Var.h--;
                cu2Var.f += 32;
                return true;
            default:
                Map d2 = cu2Var.d();
                if (d2 != null) {
                    return d2.keySet().remove(obj);
                }
                if (cu2Var.j(obj) == cu2.w) {
                    return false;
                }
                return true;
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

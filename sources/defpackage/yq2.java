package defpackage;

import j$.util.Objects;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class yq2 extends AbstractSet {
    public final byte a;
    public final br2 b;

    public yq2(br2 br2Var, byte b) {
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
                Map d = br2Var.d();
                if (d != null) {
                    return d.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int f = br2Var.f(entry.getKey());
                    if (f != -1 && n1f.a(br2Var.l(f), entry.getValue())) {
                        return true;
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
                Map d = br2Var.d();
                if (d != null) {
                    return d.entrySet().iterator();
                }
                return new xq2(br2Var, (byte) 1);
            default:
                Map d2 = br2Var.d();
                if (d2 != null) {
                    return d2.keySet().iterator();
                }
                return new xq2(br2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        br2 br2Var = this.b;
        switch (b) {
            case 0:
                Map d = br2Var.d();
                if (d != null) {
                    return d.entrySet().remove(obj);
                }
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (br2Var.i()) {
                    return false;
                }
                int e = br2Var.e();
                Object key = entry.getKey();
                Object value = entry.getValue();
                Object obj2 = br2Var.b;
                Objects.requireNonNull(obj2);
                int[] iArr = br2Var.c;
                Objects.requireNonNull(iArr);
                Object[] objArr = br2Var.d;
                Objects.requireNonNull(objArr);
                Object[] objArr2 = br2Var.e;
                Objects.requireNonNull(objArr2);
                int c = z4e.c(key, value, e, obj2, iArr, objArr, objArr2);
                if (c == -1) {
                    return false;
                }
                br2Var.h(c, e);
                br2Var.h--;
                br2Var.f += 32;
                return true;
            default:
                Map d2 = br2Var.d();
                if (d2 != null) {
                    return d2.keySet().remove(obj);
                }
                if (br2Var.j(obj) == br2.w) {
                    return false;
                }
                return true;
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

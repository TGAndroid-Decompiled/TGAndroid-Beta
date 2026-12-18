package defpackage;

import j$.util.Objects;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class ys2 extends AbstractSet {
    public final byte a;
    public final bt2 b;

    public ys2(bt2 bt2Var, byte b) {
        this.a = b;
        this.b = bt2Var;
    }

    @Override
    public final void clear() {
        byte b = this.a;
        bt2 bt2Var = this.b;
        switch (b) {
            case 0:
                bt2Var.clear();
                return;
            default:
                bt2Var.clear();
                return;
        }
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.a;
        bt2 bt2Var = this.b;
        switch (b) {
            case 0:
                Map d = bt2Var.d();
                if (d != null) {
                    return d.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int f = bt2Var.f(entry.getKey());
                    if (f != -1 && chf.a(bt2Var.l(f), entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return bt2Var.containsKey(obj);
        }
    }

    @Override
    public final Iterator iterator() {
        byte b = this.a;
        bt2 bt2Var = this.b;
        switch (b) {
            case 0:
                Map d = bt2Var.d();
                if (d != null) {
                    return d.entrySet().iterator();
                }
                return new xs2(bt2Var, (byte) 1);
            default:
                Map d2 = bt2Var.d();
                if (d2 != null) {
                    return d2.keySet().iterator();
                }
                return new xs2(bt2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        bt2 bt2Var = this.b;
        switch (b) {
            case 0:
                Map d = bt2Var.d();
                if (d != null) {
                    return d.entrySet().remove(obj);
                }
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (bt2Var.i()) {
                    return false;
                }
                int e = bt2Var.e();
                Object key = entry.getKey();
                Object value = entry.getValue();
                Object obj2 = bt2Var.b;
                Objects.requireNonNull(obj2);
                int[] iArr = bt2Var.c;
                Objects.requireNonNull(iArr);
                Object[] objArr = bt2Var.d;
                Objects.requireNonNull(objArr);
                Object[] objArr2 = bt2Var.e;
                Objects.requireNonNull(objArr2);
                int c = wye.c(key, value, e, obj2, iArr, objArr, objArr2);
                if (c == -1) {
                    return false;
                }
                bt2Var.h(c, e);
                bt2Var.h--;
                bt2Var.f += 32;
                return true;
            default:
                Map d2 = bt2Var.d();
                if (d2 != null) {
                    return d2.keySet().remove(obj);
                }
                if (bt2Var.j(obj) == bt2.w) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final int size() {
        byte b = this.a;
        bt2 bt2Var = this.b;
        switch (b) {
            case 0:
                return bt2Var.size();
            default:
                return bt2Var.size();
        }
    }
}

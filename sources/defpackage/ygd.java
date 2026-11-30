package defpackage;

import java.util.Map;
public final class ygd extends n3 {
    public final Object b;
    public int c;
    public final up2 d;

    public ygd(up2 up2Var, int i) {
        super((byte) 1, false);
        this.d = up2Var;
        Object[] objArr = up2Var.d;
        objArr.getClass();
        this.b = objArr[i];
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        up2 up2Var = this.d;
        if (i != -1 && i < up2Var.size()) {
            int i2 = this.c;
            Object[] objArr = up2Var.d;
            objArr.getClass();
            if (qbf.a(obj, objArr[i2])) {
                return;
            }
        }
        Object obj2 = up2.w;
        this.c = up2Var.x(obj);
    }

    @Override
    public final Object getKey() {
        return this.b;
    }

    @Override
    public final Object getValue() {
        up2 up2Var = this.d;
        Map n = up2Var.n();
        if (n != null) {
            return n.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        Object[] objArr = up2Var.e;
        objArr.getClass();
        return objArr[i];
    }

    @Override
    public final Object setValue(Object obj) {
        up2 up2Var = this.d;
        Map n = up2Var.n();
        Object obj2 = this.b;
        if (n != null) {
            return n.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            up2Var.put(obj2, obj);
            return null;
        }
        Object[] objArr = up2Var.e;
        objArr.getClass();
        Object obj3 = objArr[i];
        int i2 = this.c;
        Object[] objArr2 = up2Var.e;
        objArr2.getClass();
        objArr2[i2] = obj;
        return obj3;
    }
}

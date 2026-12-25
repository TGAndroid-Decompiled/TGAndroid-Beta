package defpackage;

import java.util.Map;
public final class wyd extends n3 {
    public final Object b;
    public int c;
    public final cu2 d;

    public wyd(cu2 cu2Var, int i) {
        super((byte) 2, false);
        this.d = cu2Var;
        Object[] objArr = cu2Var.d;
        objArr.getClass();
        this.b = objArr[i];
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        cu2 cu2Var = this.d;
        if (i != -1 && i < cu2Var.size()) {
            int i2 = this.c;
            Object[] objArr = cu2Var.d;
            objArr.getClass();
            if (ktf.a(obj, objArr[i2])) {
                return;
            }
        }
        Object obj2 = cu2.w;
        this.c = cu2Var.s(obj);
    }

    @Override
    public final Object getKey() {
        return this.b;
    }

    @Override
    public final Object getValue() {
        cu2 cu2Var = this.d;
        Map m = cu2Var.m();
        if (m != null) {
            return m.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        Object[] objArr = cu2Var.e;
        objArr.getClass();
        return objArr[i];
    }

    @Override
    public final Object setValue(Object obj) {
        cu2 cu2Var = this.d;
        Map m = cu2Var.m();
        Object obj2 = this.b;
        if (m != null) {
            return m.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            cu2Var.put(obj2, obj);
            return null;
        }
        Object[] objArr = cu2Var.e;
        objArr.getClass();
        Object obj3 = objArr[i];
        objArr[i] = obj;
        return obj3;
    }
}

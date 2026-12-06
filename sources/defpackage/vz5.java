package defpackage;

import sun.misc.Unsafe;
public abstract class vz5 extends mi6 implements lr3, qt5 {
    public f06 d;

    @Override
    public final ft7 b() {
        return null;
    }

    @Override
    public final void dispose() {
        vz5 vz5Var;
        Unsafe unsafe;
        long j;
        f06 j2 = j();
        while (true) {
            Object v = j2.v();
            if (v instanceof vz5) {
                if (v == this) {
                    do {
                        unsafe = wx.a;
                        j = f06.b;
                        if (unsafe.compareAndSwapObject(j2, j, v, qnd.g)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(j2, j) == v);
                } else {
                    return;
                }
            } else if (!(v instanceof qt5) || ((qt5) v).b() == null) {
                return;
            } else {
                while (true) {
                    Object f = this.f();
                    if (!(f instanceof fh9)) {
                        if (f == this) {
                            mi6 mi6Var = (mi6) f;
                            return;
                        }
                        f.getClass();
                        mi6 mi6Var2 = (mi6) f;
                        Unsafe unsafe2 = wx.a;
                        long j3 = mi6.c;
                        fh9 fh9Var = (fh9) unsafe2.getObjectVolatile(mi6Var2, j3);
                        if (fh9Var == null) {
                            fh9Var = new fh9(mi6Var2);
                            unsafe2.putObjectVolatile(mi6Var2, j3, fh9Var);
                        }
                        fh9 fh9Var2 = fh9Var;
                        while (true) {
                            Unsafe unsafe3 = wx.a;
                            long j4 = mi6.a;
                            vz5Var = this;
                            if (unsafe3.compareAndSwapObject(vz5Var, j4, f, fh9Var2)) {
                                mi6Var2.d();
                                return;
                            } else if (unsafe3.getObjectVolatile(vz5Var, j4) != f) {
                                break;
                            } else {
                                this = vz5Var;
                            }
                        }
                    } else {
                        return;
                    }
                    this = vz5Var;
                }
            }
        }
    }

    @Override
    public final boolean isActive() {
        return true;
    }

    public final f06 j() {
        f06 f06Var = this.d;
        if (f06Var != null) {
            return f06Var;
        }
        dw5.e("job");
        throw null;
    }

    public boolean k() {
        return false;
    }

    public void l(Throwable th) {
        throw null;
    }

    @Override
    public final String toString() {
        return getClass().getSimpleName() + '@' + pb3.a(this) + "[job@" + pb3.a(j()) + ']';
    }
}

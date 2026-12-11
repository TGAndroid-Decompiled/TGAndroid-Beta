package defpackage;

import sun.misc.Unsafe;
public abstract class x06 extends qj6 implements nr3, tu5 {
    public h16 d;

    @Override
    public final yt7 b() {
        return null;
    }

    @Override
    public final void dispose() {
        x06 x06Var;
        Unsafe unsafe;
        long j;
        h16 j2 = j();
        while (true) {
            Object v = j2.v();
            if (v instanceof x06) {
                if (v == this) {
                    do {
                        unsafe = ay.a;
                        j = h16.b;
                        if (unsafe.compareAndSwapObject(j2, j, v, cod.g)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(j2, j) == v);
                } else {
                    return;
                }
            } else if (!(v instanceof tu5) || ((tu5) v).b() == null) {
                return;
            } else {
                while (true) {
                    Object f = this.f();
                    if (!(f instanceof zh9)) {
                        if (f == this) {
                            qj6 qj6Var = (qj6) f;
                            return;
                        }
                        f.getClass();
                        qj6 qj6Var2 = (qj6) f;
                        Unsafe unsafe2 = ay.a;
                        long j3 = qj6.c;
                        zh9 zh9Var = (zh9) unsafe2.getObjectVolatile(qj6Var2, j3);
                        if (zh9Var == null) {
                            zh9Var = new zh9(qj6Var2);
                            unsafe2.putObjectVolatile(qj6Var2, j3, zh9Var);
                        }
                        zh9 zh9Var2 = zh9Var;
                        while (true) {
                            Unsafe unsafe3 = ay.a;
                            long j4 = qj6.a;
                            x06Var = this;
                            if (unsafe3.compareAndSwapObject(x06Var, j4, f, zh9Var2)) {
                                qj6Var2.d();
                                return;
                            } else if (unsafe3.getObjectVolatile(x06Var, j4) != f) {
                                break;
                            } else {
                                this = x06Var;
                            }
                        }
                    } else {
                        return;
                    }
                    this = x06Var;
                }
            }
        }
    }

    @Override
    public final boolean isActive() {
        return true;
    }

    public final h16 j() {
        h16 h16Var = this.d;
        if (h16Var != null) {
            return h16Var;
        }
        fx5.e("job");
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
        return getClass().getSimpleName() + '@' + sb3.a(this) + "[job@" + sb3.a(j()) + ']';
    }
}

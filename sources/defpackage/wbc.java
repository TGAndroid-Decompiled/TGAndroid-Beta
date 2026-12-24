package defpackage;

import java.util.Arrays;
public abstract class wbc {
    public static final long b = ez.a.objectFieldOffset(wbc.class.getDeclaredField("_size$volatile"));
    private volatile int _size$volatile;
    public ec4[] a;

    public final void a(ec4 ec4Var) {
        ec4Var.d((fc4) this);
        ec4[] ec4VarArr = this.a;
        if (ec4VarArr == null) {
            ec4VarArr = new ec4[4];
            this.a = ec4VarArr;
        } else if (b() >= ec4VarArr.length) {
            ec4VarArr = (ec4[]) Arrays.copyOf(ec4VarArr, b() << 1);
            this.a = ec4VarArr;
        }
        int b2 = b();
        ez.a.putIntVolatile(this, b, b2 + 1);
        ec4VarArr[b2] = ec4Var;
        ec4Var.b = b2;
        e(b2);
    }

    public final int b() {
        return ez.a.getIntVolatile(this, b);
    }

    public final void c(ec4 ec4Var) {
        synchronized (this) {
            if (ec4Var.b() != null) {
                d(ec4Var.b);
            }
        }
    }

    public final defpackage.ec4 d(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wbc.d(int):ec4");
    }

    public final void e(int i) {
        while (i > 0) {
            ec4[] ec4VarArr = this.a;
            ec4VarArr.getClass();
            int i2 = (i - 1) / 2;
            ec4 ec4Var = ec4VarArr[i2];
            ec4Var.getClass();
            ec4 ec4Var2 = ec4VarArr[i];
            ec4Var2.getClass();
            if (ec4Var.compareTo(ec4Var2) <= 0) {
                return;
            }
            f(i, i2);
            i = i2;
        }
    }

    public final void f(int i, int i2) {
        ec4[] ec4VarArr = this.a;
        ec4VarArr.getClass();
        ec4 ec4Var = ec4VarArr[i2];
        ec4Var.getClass();
        ec4 ec4Var2 = ec4VarArr[i];
        ec4Var2.getClass();
        ec4VarArr[i] = ec4Var;
        ec4VarArr[i2] = ec4Var2;
        ec4Var.b = i;
        ec4Var2.b = i2;
    }
}

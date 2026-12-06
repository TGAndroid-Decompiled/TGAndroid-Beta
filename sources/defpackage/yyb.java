package defpackage;

import java.util.Arrays;
public abstract class yyb {
    public static final long b = wx.a.objectFieldOffset(yyb.class.getDeclaredField("_size$volatile"));
    private volatile int _size$volatile;
    public h74[] a;

    public final void a(h74 h74Var) {
        h74Var.d((i74) this);
        h74[] h74VarArr = this.a;
        if (h74VarArr == null) {
            h74VarArr = new h74[4];
            this.a = h74VarArr;
        } else if (b() >= h74VarArr.length) {
            h74VarArr = (h74[]) Arrays.copyOf(h74VarArr, b() << 1);
            this.a = h74VarArr;
        }
        int b2 = b();
        wx.a.putIntVolatile(this, b, b2 + 1);
        h74VarArr[b2] = h74Var;
        h74Var.b = b2;
        e(b2);
    }

    public final int b() {
        return wx.a.getIntVolatile(this, b);
    }

    public final void c(h74 h74Var) {
        synchronized (this) {
            if (h74Var.b() != null) {
                d(h74Var.b);
            }
        }
    }

    public final defpackage.h74 d(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yyb.d(int):h74");
    }

    public final void e(int i) {
        while (i > 0) {
            h74[] h74VarArr = this.a;
            h74VarArr.getClass();
            int i2 = (i - 1) / 2;
            h74 h74Var = h74VarArr[i2];
            h74Var.getClass();
            h74 h74Var2 = h74VarArr[i];
            h74Var2.getClass();
            if (h74Var.compareTo(h74Var2) <= 0) {
                return;
            }
            f(i, i2);
            i = i2;
        }
    }

    public final void f(int i, int i2) {
        h74[] h74VarArr = this.a;
        h74VarArr.getClass();
        h74 h74Var = h74VarArr[i2];
        h74Var.getClass();
        h74 h74Var2 = h74VarArr[i];
        h74Var2.getClass();
        h74VarArr[i] = h74Var;
        h74VarArr[i2] = h74Var2;
        h74Var.b = i;
        h74Var2.b = i2;
    }
}

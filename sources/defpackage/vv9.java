package defpackage;

import android.content.Context;
import java.io.File;
public final class vv9 implements e55 {
    public volatile xx9 a;
    public volatile long b;
    public final boolean c;

    public vv9(xx9 xx9Var, long j, boolean z) {
        this.a = xx9Var;
        this.b = j;
        this.c = z;
    }

    public static vv9 h(xa7 xa7Var, File file) {
        long j;
        long j2;
        if (xa7Var != null && xa7Var.t4() && xa7Var.I0() != null) {
            long j3 = xa7Var.I0().id;
            xx9 W1 = xa7Var.W1(wx9.a(j3));
            if (W1 != null) {
                long[] jArr = (long[]) wx9.a.get(Long.valueOf(j3));
                if (jArr != null) {
                    j = jArr[1];
                    j2 = 0;
                } else {
                    j = 0;
                    j2 = 0;
                }
                if (j <= j2) {
                    j = (long) (xa7Var.P0() * 1000.0d);
                }
                vv9 vv9Var = new vv9(W1, j, false);
                if (wx9.a(j3) <= 0) {
                    wx9.b(j3, file, new ti6(vv9Var, xa7Var, j3, (byte) 26));
                }
                return vv9Var;
            }
            return null;
        }
        return null;
    }

    @Override
    public final boolean d(int i, int i2) {
        return false;
    }

    @Override
    public final l55 f(Context context, boolean z) {
        return new uv9(this);
    }

    @Override
    public final long g(long j) {
        return j;
    }
}

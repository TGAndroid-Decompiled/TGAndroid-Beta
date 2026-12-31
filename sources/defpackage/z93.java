package defpackage;

import android.content.Context;
public final class z93 implements l25 {
    public final aa3 a;
    public final jm2 b;

    public z93(aa3 aa3Var, jm2 jm2Var) {
        this.a = aa3Var;
        this.b = jm2Var;
    }

    @Override
    public final boolean d(int i, int i2) {
        return false;
    }

    @Override
    public final s25 f(Context context, boolean z) {
        return new ba3(context, this.a, this.b);
    }

    @Override
    public final long g(long j) {
        return j;
    }
}

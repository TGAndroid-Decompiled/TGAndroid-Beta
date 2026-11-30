package defpackage;

import java.math.BigInteger;
public final class wc3 implements r2a {
    public final xc3 a;

    public wc3(xc3 xc3Var) {
        this.a = xc3Var;
    }

    @Override
    public final boolean c() {
        return true;
    }

    @Override
    public final boolean d() {
        return false;
    }

    @Override
    public final q2a e(long j) {
        xc3 xc3Var = this.a;
        long j2 = xc3Var.b;
        BigInteger valueOf = BigInteger.valueOf((xc3Var.d.i * j) / 1000000);
        long j3 = xc3Var.c;
        t2a t2aVar = new t2a(j, egc.j((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(xc3Var.f)).longValue() + j2) - 30000, xc3Var.b, j3 - 1));
        return new q2a(t2aVar, t2aVar);
    }

    @Override
    public final long h() {
        xc3 xc3Var = this.a;
        return (xc3Var.f * 1000000) / xc3Var.d.i;
    }
}

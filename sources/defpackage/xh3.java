package defpackage;

import java.math.BigInteger;
public final class xh3 implements aha {
    public final yh3 a;

    public xh3(yh3 yh3Var) {
        this.a = yh3Var;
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
    public final zga e(long j) {
        yh3 yh3Var = this.a;
        long j2 = yh3Var.b;
        BigInteger valueOf = BigInteger.valueOf((yh3Var.d.i * j) / 1000000);
        long j3 = yh3Var.c;
        cha chaVar = new cha(j, ghe.k((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(yh3Var.f)).longValue() + j2) - 30000, yh3Var.b, j3 - 1));
        return new zga(chaVar, chaVar);
    }

    @Override
    public final long h() {
        yh3 yh3Var = this.a;
        return (yh3Var.f * 1000000) / yh3Var.d.i;
    }
}

package defpackage;
public final class xv5 implements a8a {
    public final qd a;
    public final qd b;
    public long c;

    public xv5(long j, long[] jArr, long[] jArr2) {
        boolean z;
        qd qdVar;
        qd qdVar2;
        if (jArr.length == jArr2.length) {
            z = true;
        } else {
            z = false;
        }
        o7f.f(z);
        int length = jArr2.length;
        if (length > 0 && jArr2[0] > 0) {
            int i = length + 1;
            qdVar = new qd(i, (byte) 9);
            this.a = qdVar;
            qdVar2 = new qd(i, (byte) 9);
            this.b = qdVar2;
            qdVar.W(0L);
            qdVar2.W(0L);
        } else {
            qdVar = new qd(length, (byte) 9);
            this.a = qdVar;
            qdVar2 = new qd(length, (byte) 9);
            this.b = qdVar2;
        }
        qdVar.X(jArr);
        qdVar2.X(jArr2);
        this.c = j;
    }

    @Override
    public final boolean d() {
        if (this.b.b > 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e() {
        return false;
    }

    @Override
    public final z7a f(long j) {
        qd qdVar = this.b;
        if (qdVar.b == 0) {
            c8a c8aVar = c8a.c;
            return new z7a(c8aVar, c8aVar);
        }
        int c = smc.c(qdVar, j);
        long g0 = qdVar.g0(c);
        qd qdVar2 = this.a;
        c8a c8aVar2 = new c8a(g0, qdVar2.g0(c));
        if (g0 != j && c != qdVar.b - 1) {
            int i = c + 1;
            return new z7a(c8aVar2, new c8a(qdVar.g0(i), qdVar2.g0(i)));
        }
        return new z7a(c8aVar2, c8aVar2);
    }

    @Override
    public final long h() {
        return this.c;
    }

    public final void i(long j, long j2) {
        qd qdVar = this.b;
        int i = qdVar.b;
        qd qdVar2 = this.a;
        if (i == 0 && j > 0) {
            qdVar2.W(0L);
            qdVar.W(0L);
        }
        qdVar2.W(j2);
        qdVar.W(j);
    }
}

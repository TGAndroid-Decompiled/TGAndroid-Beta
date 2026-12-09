package defpackage;
public final class yu5 implements w6a {
    public final qd a;
    public final qd b;
    public long c;

    public yu5(long j, long[] jArr, long[] jArr2) {
        boolean z;
        qd qdVar;
        qd qdVar2;
        if (jArr.length == jArr2.length) {
            z = true;
        } else {
            z = false;
        }
        p5f.f(z);
        int length = jArr2.length;
        if (length > 0 && jArr2[0] > 0) {
            int i = length + 1;
            qdVar = new qd(i, (byte) 9);
            this.a = qdVar;
            qdVar2 = new qd(i, (byte) 9);
            this.b = qdVar2;
            qdVar.X(0L);
            qdVar2.X(0L);
        } else {
            qdVar = new qd(length, (byte) 9);
            this.a = qdVar;
            qdVar2 = new qd(length, (byte) 9);
            this.b = qdVar2;
        }
        qdVar.Y(jArr);
        qdVar2.Y(jArr2);
        this.c = j;
    }

    @Override
    public final boolean c() {
        if (this.b.b > 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean d() {
        return false;
    }

    @Override
    public final v6a f(long j) {
        qd qdVar = this.b;
        if (qdVar.b == 0) {
            y6a y6aVar = y6a.c;
            return new v6a(y6aVar, y6aVar);
        }
        int c = wkc.c(qdVar, j);
        long i0 = qdVar.i0(c);
        qd qdVar2 = this.a;
        y6a y6aVar2 = new y6a(i0, qdVar2.i0(c));
        if (i0 != j && c != qdVar.b - 1) {
            int i = c + 1;
            return new v6a(y6aVar2, new y6a(qdVar.i0(i), qdVar2.i0(i)));
        }
        return new v6a(y6aVar2, y6aVar2);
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
            qdVar2.X(0L);
            qdVar.X(0L);
        }
        qdVar2.X(j2);
        qdVar.X(j);
    }
}

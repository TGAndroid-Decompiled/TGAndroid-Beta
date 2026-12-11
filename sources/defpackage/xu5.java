package defpackage;
public final class xu5 implements q6a {
    public final pd a;
    public final pd b;
    public long c;

    public xu5(long j, long[] jArr, long[] jArr2) {
        boolean z;
        pd pdVar;
        pd pdVar2;
        if (jArr.length == jArr2.length) {
            z = true;
        } else {
            z = false;
        }
        g5f.f(z);
        int length = jArr2.length;
        if (length > 0 && jArr2[0] > 0) {
            int i = length + 1;
            pdVar = new pd(i, (byte) 9);
            this.a = pdVar;
            pdVar2 = new pd(i, (byte) 9);
            this.b = pdVar2;
            pdVar.X(0L);
            pdVar2.X(0L);
        } else {
            pdVar = new pd(length, (byte) 9);
            this.a = pdVar;
            pdVar2 = new pd(length, (byte) 9);
            this.b = pdVar2;
        }
        pdVar.Y(jArr);
        pdVar2.Y(jArr2);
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
    public final p6a f(long j) {
        pd pdVar = this.b;
        if (pdVar.b == 0) {
            s6a s6aVar = s6a.c;
            return new p6a(s6aVar, s6aVar);
        }
        int c = nkc.c(pdVar, j);
        long i0 = pdVar.i0(c);
        pd pdVar2 = this.a;
        s6a s6aVar2 = new s6a(i0, pdVar2.i0(c));
        if (i0 != j && c != pdVar.b - 1) {
            int i = c + 1;
            return new p6a(s6aVar2, new s6a(pdVar.i0(i), pdVar2.i0(i)));
        }
        return new p6a(s6aVar2, s6aVar2);
    }

    @Override
    public final long h() {
        return this.c;
    }

    public final void i(long j, long j2) {
        pd pdVar = this.b;
        int i = pdVar.b;
        pd pdVar2 = this.a;
        if (i == 0 && j > 0) {
            pdVar2.X(0L);
            pdVar.X(0L);
        }
        pdVar2.X(j2);
        pdVar.X(j);
    }
}

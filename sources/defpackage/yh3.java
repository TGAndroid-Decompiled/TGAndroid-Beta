package defpackage;
public final class yh3 implements q78 {
    public final p78 a;
    public final long b;
    public final long c;
    public final nwb d;
    public byte e;
    public long f;
    public long h;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;

    public yh3(nwb nwbVar, long j, long j2, long j3, long j4, boolean z) {
        boolean z2;
        if (j >= 0 && j2 > j) {
            z2 = true;
        } else {
            z2 = false;
        }
        i4h.f(z2);
        this.d = nwbVar;
        this.b = j;
        this.c = j2;
        if (j3 != j2 - j && !z) {
            this.e = (byte) 0;
        } else {
            this.f = j4;
            this.e = (byte) 4;
        }
        this.a = new p78();
    }

    @Override
    public final aha I() {
        if (this.f != 0) {
            return new xh3(this);
        }
        return null;
    }

    @Override
    public final void a1(long j) {
        this.n = ghe.k(j, 0L, this.f - 1);
        this.e = (byte) 2;
        this.r = this.b;
        this.s = this.c;
        this.w = 0L;
        this.x = this.f;
    }

    @Override
    public final long s(defpackage.pg3 r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yh3.s(pg3):long");
    }
}

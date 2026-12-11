package defpackage;
public class yd0 implements q6a {
    public final byte a;
    public final long b;
    public final Object c;

    public yd0(long j, long j2) {
        s6a s6aVar;
        this.a = (byte) 2;
        this.b = j;
        if (j2 == 0) {
            s6aVar = s6a.c;
        } else {
            s6aVar = new s6a(0L, j2);
        }
        this.c = new p6a(s6aVar, s6aVar);
    }

    @Override
    public final boolean c() {
        switch (this.a) {
            case 0:
            case 1:
                return true;
            default:
                return false;
        }
    }

    @Override
    public final boolean d() {
        byte b = this.a;
        return false;
    }

    @Override
    public final p6a f(long j) {
        long j2;
        long j3;
        byte b = this.a;
        int i = 1;
        Object obj = this.c;
        switch (b) {
            case 0:
                ae0 ae0Var = (ae0) obj;
                p6a b2 = ae0Var.i[0].b(j);
                while (true) {
                    sj2[] sj2VarArr = ae0Var.i;
                    if (i < sj2VarArr.length) {
                        p6a b3 = sj2VarArr[i].b(j);
                        if (b3.a.b < b2.a.b) {
                            b2 = b3;
                        }
                        i++;
                    } else {
                        return b2;
                    }
                }
            case 1:
                nn4 nn4Var = (nn4) obj;
                nn4Var.k.getClass();
                w27 w27Var = nn4Var.k;
                long[] jArr = (long[]) w27Var.b;
                long[] jArr2 = (long[]) w27Var.c;
                int f = nkc.f(jArr, nkc.j((nn4Var.e * j) / 1000000, 0L, nn4Var.j - 1), false);
                if (f == -1) {
                    j3 = 0;
                    j2 = 0;
                } else {
                    j2 = jArr[f];
                    j3 = jArr2[f];
                }
                int i2 = nn4Var.e;
                long j4 = (j2 * 1000000) / i2;
                long j5 = this.b;
                s6a s6aVar = new s6a(j4, j3 + j5);
                if (j4 != j && f != jArr.length - 1) {
                    int i3 = f + 1;
                    return new p6a(s6aVar, new s6a((jArr[i3] * 1000000) / i2, j5 + jArr2[i3]));
                }
                return new p6a(s6aVar, s6aVar);
            default:
                return (p6a) obj;
        }
    }

    @Override
    public final long h() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return ((nn4) this.c).b();
            default:
                return this.b;
        }
    }

    public yd0(long j) {
        this(j, 0L);
        this.a = (byte) 2;
    }

    public yd0(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}

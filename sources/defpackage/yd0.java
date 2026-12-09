package defpackage;
public class yd0 implements w6a {
    public final byte a;
    public final long b;
    public final Object c;

    public yd0(long j, long j2) {
        y6a y6aVar;
        this.a = (byte) 2;
        this.b = j;
        if (j2 == 0) {
            y6aVar = y6a.c;
        } else {
            y6aVar = new y6a(0L, j2);
        }
        this.c = new v6a(y6aVar, y6aVar);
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
    public final v6a f(long j) {
        long j2;
        long j3;
        byte b = this.a;
        int i = 1;
        Object obj = this.c;
        switch (b) {
            case 0:
                ae0 ae0Var = (ae0) obj;
                v6a b2 = ae0Var.i[0].b(j);
                while (true) {
                    sj2[] sj2VarArr = ae0Var.i;
                    if (i < sj2VarArr.length) {
                        v6a b3 = sj2VarArr[i].b(j);
                        if (b3.a.b < b2.a.b) {
                            b2 = b3;
                        }
                        i++;
                    } else {
                        return b2;
                    }
                }
            case 1:
                on4 on4Var = (on4) obj;
                on4Var.k.getClass();
                i37 i37Var = on4Var.k;
                long[] jArr = (long[]) i37Var.b;
                long[] jArr2 = (long[]) i37Var.c;
                int f = wkc.f(jArr, wkc.j((on4Var.e * j) / 1000000, 0L, on4Var.j - 1), false);
                if (f == -1) {
                    j3 = 0;
                    j2 = 0;
                } else {
                    j2 = jArr[f];
                    j3 = jArr2[f];
                }
                int i2 = on4Var.e;
                long j4 = (j2 * 1000000) / i2;
                long j5 = this.b;
                y6a y6aVar = new y6a(j4, j3 + j5);
                if (j4 != j && f != jArr.length - 1) {
                    int i3 = f + 1;
                    return new v6a(y6aVar, new y6a((jArr[i3] * 1000000) / i2, j5 + jArr2[i3]));
                }
                return new v6a(y6aVar, y6aVar);
            default:
                return (v6a) obj;
        }
    }

    @Override
    public final long h() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return ((on4) this.c).b();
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

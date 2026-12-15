package defpackage;
public class zd0 implements y7a {
    public final byte a;
    public final long b;
    public final Object c;

    public zd0(long j, long j2) {
        a8a a8aVar;
        this.a = (byte) 2;
        this.b = j;
        if (j2 == 0) {
            a8aVar = a8a.c;
        } else {
            a8aVar = new a8a(0L, j2);
        }
        this.c = new x7a(a8aVar, a8aVar);
    }

    @Override
    public final boolean d() {
        switch (this.a) {
            case 0:
            case 1:
                return true;
            default:
                return false;
        }
    }

    @Override
    public final boolean e() {
        byte b = this.a;
        return false;
    }

    @Override
    public final x7a f(long j) {
        long j2;
        long j3;
        byte b = this.a;
        int i = 1;
        Object obj = this.c;
        switch (b) {
            case 0:
                be0 be0Var = (be0) obj;
                x7a b2 = be0Var.i[0].b(j);
                while (true) {
                    ek2[] ek2VarArr = be0Var.i;
                    if (i < ek2VarArr.length) {
                        x7a b3 = ek2VarArr[i].b(j);
                        if (b3.a.b < b2.a.b) {
                            b2 = b3;
                        }
                        i++;
                    } else {
                        return b2;
                    }
                }
            case 1:
                eo4 eo4Var = (eo4) obj;
                eo4Var.k.getClass();
                v37 v37Var = eo4Var.k;
                long[] jArr = (long[]) v37Var.b;
                long[] jArr2 = (long[]) v37Var.c;
                int f = pmc.f(jArr, pmc.j((eo4Var.e * j) / 1000000, 0L, eo4Var.j - 1), false);
                if (f == -1) {
                    j3 = 0;
                    j2 = 0;
                } else {
                    j2 = jArr[f];
                    j3 = jArr2[f];
                }
                int i2 = eo4Var.e;
                long j4 = (j2 * 1000000) / i2;
                long j5 = this.b;
                a8a a8aVar = new a8a(j4, j3 + j5);
                if (j4 != j && f != jArr.length - 1) {
                    int i3 = f + 1;
                    return new x7a(a8aVar, new a8a((jArr[i3] * 1000000) / i2, j5 + jArr2[i3]));
                }
                return new x7a(a8aVar, a8aVar);
            default:
                return (x7a) obj;
        }
    }

    @Override
    public final long h() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return ((eo4) this.c).b();
            default:
                return this.b;
        }
    }

    public zd0(long j) {
        this(j, 0L);
        this.a = (byte) 2;
    }

    public zd0(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}

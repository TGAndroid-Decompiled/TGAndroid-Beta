package defpackage;
public final class yn4 {
    public final tj0 a;
    public final xj0 b;
    public uj0 c;
    public final int d;

    public yn4(vj0 vj0Var, xj0 xj0Var, long j, long j2, long j3, long j4, long j5, int i) {
        this.b = xj0Var;
        this.d = i;
        this.a = new tj0(vj0Var, j, j2, j3, j4, j5);
    }

    public static int b(int i, byte[] bArr) {
        return ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8) | (bArr[i + 3] & 255);
    }

    public static int c(sd3 sd3Var, long j, b31 b31Var) {
        if (j == sd3Var.d) {
            return 0;
        }
        b31Var.a = j;
        return 1;
    }

    public final int a(sd3 sd3Var, b31 b31Var) {
        boolean z;
        while (true) {
            uj0 uj0Var = this.c;
            uj0Var.getClass();
            long j = uj0Var.f;
            long j2 = uj0Var.g;
            long j3 = uj0Var.h;
            int i = ((j2 - j) > this.d ? 1 : ((j2 - j) == this.d ? 0 : -1));
            xj0 xj0Var = this.b;
            if (i <= 0) {
                this.c = null;
                xj0Var.h();
                return c(sd3Var, j, b31Var);
            }
            long j4 = j3 - sd3Var.d;
            if (j4 >= 0 && j4 <= 262144) {
                sd3Var.m((int) j4, false);
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                return c(sd3Var, j3, b31Var);
            }
            sd3Var.f = 0;
            wj0 b = xj0Var.b(sd3Var, uj0Var.b);
            int i2 = b.a;
            long j5 = b.b;
            long j6 = b.c;
            if (i2 != -3) {
                if (i2 != -2) {
                    if (i2 != -1) {
                        if (i2 == 0) {
                            long j7 = j6 - sd3Var.d;
                            if (j7 >= 0 && j7 <= 262144) {
                                sd3Var.m((int) j7, false);
                            }
                            this.c = null;
                            xj0Var.h();
                            return c(sd3Var, j6, b31Var);
                        }
                        cub.b("Invalid case");
                        return 0;
                    }
                    uj0Var.e = j5;
                    uj0Var.g = j6;
                    uj0Var.h = uj0.a(uj0Var.b, uj0Var.d, j5, uj0Var.f, j6, uj0Var.c);
                } else {
                    uj0Var.d = j5;
                    uj0Var.f = j6;
                    uj0Var.h = uj0.a(uj0Var.b, j5, uj0Var.e, j6, uj0Var.g, uj0Var.c);
                }
            } else {
                this.c = null;
                xj0Var.h();
                return c(sd3Var, j3, b31Var);
            }
        }
    }

    public final void d(long j) {
        uj0 uj0Var = this.c;
        if (uj0Var != null && uj0Var.a == j) {
            return;
        }
        tj0 tj0Var = this.a;
        this.c = new uj0(j, tj0Var.a.c(j), tj0Var.c, tj0Var.d, tj0Var.e, tj0Var.f);
    }
}

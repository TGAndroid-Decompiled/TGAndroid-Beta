package defpackage;
public final class wo4 {
    public final ik0 a;
    public final mk0 b;
    public jk0 c;
    public final int d;

    public wo4(kk0 kk0Var, mk0 mk0Var, long j, long j2, long j3, long j4, long j5, int i) {
        this.b = mk0Var;
        this.d = i;
        this.a = new ik0(kk0Var, j, j2, j3, j4, j5);
    }

    public static int b(int i, byte[] bArr) {
        return ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8) | (bArr[i + 3] & 255);
    }

    public static int c(td3 td3Var, long j, p31 p31Var) {
        if (j == td3Var.d) {
            return 0;
        }
        p31Var.a = j;
        return 1;
    }

    public final int a(td3 td3Var, p31 p31Var) {
        boolean z;
        while (true) {
            jk0 jk0Var = this.c;
            jk0Var.getClass();
            long j = jk0Var.f;
            long j2 = jk0Var.g;
            long j3 = jk0Var.h;
            int i = ((j2 - j) > this.d ? 1 : ((j2 - j) == this.d ? 0 : -1));
            mk0 mk0Var = this.b;
            if (i <= 0) {
                this.c = null;
                mk0Var.p();
                return c(td3Var, j, p31Var);
            }
            long j4 = j3 - td3Var.d;
            if (j4 >= 0 && j4 <= 262144) {
                td3Var.h((int) j4, false);
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                return c(td3Var, j3, p31Var);
            }
            td3Var.f = 0;
            lk0 a = mk0Var.a(td3Var, jk0Var.b);
            int i2 = a.a;
            long j5 = a.b;
            long j6 = a.c;
            if (i2 != -3) {
                if (i2 != -2) {
                    if (i2 != -1) {
                        if (i2 == 0) {
                            long j7 = j6 - td3Var.d;
                            if (j7 >= 0 && j7 <= 262144) {
                                td3Var.h((int) j7, false);
                            }
                            this.c = null;
                            mk0Var.p();
                            return c(td3Var, j6, p31Var);
                        }
                        rfe.b("Invalid case");
                        return 0;
                    }
                    jk0Var.e = j5;
                    jk0Var.g = j6;
                    jk0Var.h = jk0.a(jk0Var.b, jk0Var.d, j5, jk0Var.f, j6, jk0Var.c);
                } else {
                    jk0Var.d = j5;
                    jk0Var.f = j6;
                    jk0Var.h = jk0.a(jk0Var.b, j5, jk0Var.e, j6, jk0Var.g, jk0Var.c);
                }
            } else {
                this.c = null;
                mk0Var.p();
                return c(td3Var, j3, p31Var);
            }
        }
    }

    public final void d(long j) {
        jk0 jk0Var = this.c;
        if (jk0Var != null && jk0Var.a == j) {
            return;
        }
        ik0 ik0Var = this.a;
        this.c = new jk0(j, ik0Var.a.g(j), ik0Var.c, ik0Var.d, ik0Var.e, ik0Var.f);
    }
}

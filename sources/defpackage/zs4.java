package defpackage;
public final class zs4 {
    public final fl0 a;
    public final jl0 b;
    public gl0 c;
    public final int d;

    public zs4(hl0 hl0Var, jl0 jl0Var, long j, long j2, long j3, long j4, long j5, int i) {
        this.b = jl0Var;
        this.d = i;
        this.a = new fl0(hl0Var, j, j2, j3, j4, j5);
    }

    public static int b(int i, byte[] bArr) {
        return ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8) | (bArr[i + 3] & 255);
    }

    public static int c(xg3 xg3Var, long j, w41 w41Var) {
        if (j == xg3Var.d) {
            return 0;
        }
        w41Var.a = j;
        return 1;
    }

    public final int a(xg3 xg3Var, w41 w41Var) {
        boolean z;
        while (true) {
            gl0 gl0Var = this.c;
            gl0Var.getClass();
            long j = gl0Var.f;
            long j2 = gl0Var.g;
            long j3 = gl0Var.h;
            int i = ((j2 - j) > this.d ? 1 : ((j2 - j) == this.d ? 0 : -1));
            jl0 jl0Var = this.b;
            if (i <= 0) {
                this.c = null;
                jl0Var.c();
                return c(xg3Var, j, w41Var);
            }
            long j4 = j3 - xg3Var.d;
            if (j4 >= 0 && j4 <= 262144) {
                xg3Var.i((int) j4, false);
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                return c(xg3Var, j3, w41Var);
            }
            xg3Var.f = 0;
            il0 b = jl0Var.b(xg3Var, gl0Var.b);
            int i2 = b.a;
            long j5 = b.b;
            long j6 = b.c;
            if (i2 != -3) {
                if (i2 != -2) {
                    if (i2 != -1) {
                        if (i2 == 0) {
                            long j7 = j6 - xg3Var.d;
                            if (j7 >= 0 && j7 <= 262144) {
                                xg3Var.i((int) j7, false);
                            }
                            this.c = null;
                            jl0Var.c();
                            return c(xg3Var, j6, w41Var);
                        }
                        w5c.h("Invalid case");
                        return 0;
                    }
                    gl0Var.e = j5;
                    gl0Var.g = j6;
                    gl0Var.h = gl0.a(gl0Var.b, gl0Var.d, j5, gl0Var.f, j6, gl0Var.c);
                } else {
                    gl0Var.d = j5;
                    gl0Var.f = j6;
                    gl0Var.h = gl0.a(gl0Var.b, j5, gl0Var.e, j6, gl0Var.g, gl0Var.c);
                }
            } else {
                this.c = null;
                jl0Var.c();
                return c(xg3Var, j3, w41Var);
            }
        }
    }

    public final void d(long j) {
        gl0 gl0Var = this.c;
        if (gl0Var != null && gl0Var.a == j) {
            return;
        }
        fl0 fl0Var = this.a;
        this.c = new gl0(j, fl0Var.a.c(j), fl0Var.c, fl0Var.d, fl0Var.e, fl0Var.f);
    }
}

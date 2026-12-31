package defpackage;
public final class z14 {
    public final int a;
    public final long b;
    public final long c;
    public boolean e;
    public final byte g;
    public final ss7 h;
    public boolean d = false;
    public long f = -1;

    public z14(ss7 ss7Var, int i, long j, long j2, byte b) {
        this.g = b;
        this.h = ss7Var;
        this.a = i;
        this.b = j;
        this.c = j2;
    }

    public final void a() {
        boolean z;
        byte b = this.g;
        ss7 ss7Var = this.h;
        switch (b) {
            case 0:
                w34 w34Var = (w34) ss7Var;
                if (w34Var.x1 != null && w34Var.getVisibility() == 0 && w34Var.O0) {
                    z = true;
                    break;
                } else {
                    z = false;
                    break;
                }
                break;
            default:
                z = ((d57) ss7Var).N();
                break;
        }
        this.d = z;
        if (!z) {
            if (this.e) {
                gg7.w1(this.a).U4(2, 0, this.b, this.c, null);
            }
            this.f = -1L;
        }
    }

    public final void b() {
        if (this.d) {
            if (this.f == -1) {
                this.f = System.currentTimeMillis();
            } else if (System.currentTimeMillis() - this.f > 2000) {
                this.e = true;
                this.f = System.currentTimeMillis();
                gg7.w1(this.a).U4(10, 0, this.b, this.c, null);
            }
        }
    }
}

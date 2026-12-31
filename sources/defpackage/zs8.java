package defpackage;
public final class zs8 implements crf {
    public int a = 0;
    public byte b;
    public final ct8 c;

    public zs8(ct8 ct8Var) {
        this.c = ct8Var;
    }

    @Override
    public final void a(int i) {
        int i2 = this.a;
        ct8 ct8Var = this.c;
        ?? r2 = ct8Var.H;
        if (i2 == 0) {
            if (i <= r2) {
                ct8Var.n = (byte) 1;
            } else {
                ct8Var.n = (byte) 2;
            }
            ct8Var.b();
        } else if (i <= r2) {
            this.b = (byte) 1;
        } else {
            this.b = (byte) 2;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        ct8 ct8Var = this.c;
        ct8Var.y = i;
        ct8Var.x = f;
        ct8Var.d();
    }

    @Override
    public final void c(int i) {
        this.a = i;
        if (i == 0) {
            byte b = this.b;
            ct8 ct8Var = this.c;
            ct8Var.n = b;
            ct8Var.b();
        }
    }
}

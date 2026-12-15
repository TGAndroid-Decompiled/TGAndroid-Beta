package defpackage;
public final class vw8 implements psc {
    public int a = 0;
    public byte b;
    public final xw8 c;

    public vw8(xw8 xw8Var) {
        this.c = xw8Var;
    }

    @Override
    public final void a(int i) {
        int i2 = this.a;
        xw8 xw8Var = this.c;
        ?? r2 = xw8Var.E;
        if (i2 == 0) {
            if (i <= r2) {
                xw8Var.n = (byte) 1;
            } else {
                xw8Var.n = (byte) 2;
            }
            xw8Var.b();
        } else if (i <= r2) {
            this.b = (byte) 1;
        } else {
            this.b = (byte) 2;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        xw8 xw8Var = this.c;
        xw8Var.y = i;
        xw8Var.x = f;
        xw8Var.d();
    }

    @Override
    public final void c(int i) {
        this.a = i;
        if (i == 0) {
            byte b = this.b;
            xw8 xw8Var = this.c;
            xw8Var.n = b;
            xw8Var.b();
        }
    }
}

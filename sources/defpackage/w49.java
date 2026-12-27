package defpackage;
public final class w49 implements noe {
    public int a = 0;
    public byte b;
    public final y49 c;

    public w49(y49 y49Var) {
        this.c = y49Var;
    }

    @Override
    public final void a(int i) {
        int i2 = this.a;
        y49 y49Var = this.c;
        ?? r2 = y49Var.H;
        if (i2 == 0) {
            if (i <= r2) {
                y49Var.n = (byte) 1;
            } else {
                y49Var.n = (byte) 2;
            }
            y49Var.b();
        } else if (i <= r2) {
            this.b = (byte) 1;
        } else {
            this.b = (byte) 2;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        y49 y49Var = this.c;
        y49Var.y = i;
        y49Var.x = f;
        y49Var.d();
    }

    @Override
    public final void c(int i) {
        this.a = i;
        if (i == 0) {
            byte b = this.b;
            y49 y49Var = this.c;
            y49Var.n = b;
            y49Var.b();
        }
    }
}

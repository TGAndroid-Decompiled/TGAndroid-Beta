package defpackage;
public final class zx8 implements yif {
    public int a = 0;
    public byte b;
    public final cy8 c;

    public zx8(cy8 cy8Var) {
        this.c = cy8Var;
    }

    @Override
    public final void a(int i) {
        int i2 = this.a;
        cy8 cy8Var = this.c;
        ?? r2 = cy8Var.H;
        if (i2 == 0) {
            if (i <= r2) {
                cy8Var.n = (byte) 1;
            } else {
                cy8Var.n = (byte) 2;
            }
            cy8Var.b();
        } else if (i <= r2) {
            this.b = (byte) 1;
        } else {
            this.b = (byte) 2;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        cy8 cy8Var = this.c;
        cy8Var.y = i;
        cy8Var.x = f;
        cy8Var.d();
    }

    @Override
    public final void c(int i) {
        this.a = i;
        if (i == 0) {
            byte b = this.b;
            cy8 cy8Var = this.c;
            cy8Var.n = b;
            cy8Var.b();
        }
    }
}

package defpackage;
public final class zv8 implements uqc {
    public int a = 0;
    public byte b;
    public final bw8 c;

    public zv8(bw8 bw8Var) {
        this.c = bw8Var;
    }

    @Override
    public final void a(int i) {
        int i2 = this.a;
        bw8 bw8Var = this.c;
        ?? r2 = bw8Var.E;
        if (i2 == 0) {
            if (i <= r2) {
                bw8Var.n = (byte) 1;
            } else {
                bw8Var.n = (byte) 2;
            }
            bw8Var.b();
        } else if (i <= r2) {
            this.b = (byte) 1;
        } else {
            this.b = (byte) 2;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        bw8 bw8Var = this.c;
        bw8Var.y = i;
        bw8Var.x = f;
        bw8Var.d();
    }

    @Override
    public final void c(int i) {
        this.a = i;
        if (i == 0) {
            byte b = this.b;
            bw8 bw8Var = this.c;
            bw8Var.n = b;
            bw8Var.b();
        }
    }
}

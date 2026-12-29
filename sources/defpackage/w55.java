package defpackage;
public final class w55 implements yif {
    public int a;
    public final q34 b;
    public final d65 c;

    public w55(d65 d65Var, q34 q34Var) {
        this.c = d65Var;
        this.b = q34Var;
        this.a = q34Var.getScrollX();
    }

    @Override
    public final void b(float f, int i, int i2) {
        int scrollX = this.b.getScrollX();
        this.c.h(scrollX - this.a, 0);
        this.a = scrollX;
    }

    @Override
    public final void c(int i) {
        this.c.g++;
    }

    @Override
    public final void a(int i) {
    }
}

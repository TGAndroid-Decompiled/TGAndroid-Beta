package defpackage;
public final class x15 implements eoc {
    public int a;
    public final h24 b;
    public final f25 c;

    public x15(f25 f25Var, h24 h24Var) {
        this.c = f25Var;
        this.b = h24Var;
        this.a = h24Var.getScrollX();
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

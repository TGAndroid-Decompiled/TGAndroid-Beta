package defpackage;
public final class x95 implements noe {
    public int a;
    public final z64 b;
    public final ea5 c;

    public x95(ea5 ea5Var, z64 z64Var) {
        this.c = ea5Var;
        this.b = z64Var;
        this.a = z64Var.getScrollX();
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

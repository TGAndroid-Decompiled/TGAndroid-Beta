package defpackage;
public final class x5c extends urc {
    public boolean a = false;
    public final byte b;
    public final y5c c;

    public x5c(y5c y5cVar, int i) {
        this.c = y5cVar;
        this.b = i;
    }

    @Override
    public final void a() {
        this.a = true;
    }

    @Override
    public final void b() {
        this.c.a.setVisibility(0);
    }

    @Override
    public final void c() {
        if (!this.a) {
            this.c.a.setVisibility(this.b);
        }
    }
}

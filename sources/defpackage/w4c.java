package defpackage;
public final class w4c extends uqc {
    public boolean a = false;
    public final byte b;
    public final x4c c;

    public w4c(x4c x4cVar, int i) {
        this.c = x4cVar;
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

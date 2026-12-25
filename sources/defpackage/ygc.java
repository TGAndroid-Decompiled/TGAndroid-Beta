package defpackage;
public final class ygc extends w4d {
    public boolean a = false;
    public final byte b;
    public final zgc c;

    public ygc(zgc zgcVar, int i) {
        this.c = zgcVar;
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

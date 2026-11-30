package defpackage;
public final class zzb extends ulc {
    public boolean a = false;
    public final byte b;
    public final a0c c;

    public zzb(a0c a0cVar, int i) {
        this.c = a0cVar;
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

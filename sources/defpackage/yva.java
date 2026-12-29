package defpackage;
public final class yva extends np4 {
    public final wva a;
    public final xva b;
    public float c = 1.0f;

    public yva(wva wvaVar, xva xvaVar) {
        this.a = wvaVar;
        this.b = xvaVar;
    }

    @Override
    public final float a(Object obj) {
        return this.a.get(obj) * this.c;
    }

    @Override
    public final void b(Object obj, float f) {
        this.b.c(obj, f / this.c);
    }
}

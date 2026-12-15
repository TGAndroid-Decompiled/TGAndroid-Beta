package defpackage;
public final class vva extends to4 {
    public final tva a;
    public final uva b;
    public float c = 1.0f;

    public vva(tva tvaVar, uva uvaVar) {
        this.a = tvaVar;
        this.b = uvaVar;
    }

    @Override
    public final float a(Object obj) {
        return this.a.get(obj) * this.c;
    }

    @Override
    public final void b(Object obj, float f) {
        this.b.b(obj, f / this.c);
    }
}

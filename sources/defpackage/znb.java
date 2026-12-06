package defpackage;
public final class znb {
    public int a;
    public float b;
    public float c;

    public znb(float f, float f2, int i) {
        this.a = i;
        this.b = f;
        this.c = f2;
    }

    public final Object clone() {
        return new znb(this.b, this.c, this.a);
    }
}

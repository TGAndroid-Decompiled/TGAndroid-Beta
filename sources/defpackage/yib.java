package defpackage;
public final class yib {
    public int a;
    public float b;
    public float c;

    public yib(float f, float f2, int i) {
        this.a = i;
        this.b = f;
        this.c = f2;
    }

    public final Object clone() {
        return new yib(this.b, this.c, this.a);
    }
}

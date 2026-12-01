package defpackage;
public final class xza {
    public final float a;
    public final spb b;
    public final spb c;

    public xza(float f, String str, CharSequence charSequence) {
        this.b = new spb(str, 12.0f, null);
        this.c = new spb(charSequence, 12.0f, gl.o());
        this.a = (a() / 2.0f) + f;
    }

    public final float a() {
        return Math.max(this.b.h(), this.c.h());
    }
}

package defpackage;
public final class w4b {
    public final float a;
    public final mie b;
    public final mie c;

    public w4b(float f, String str, CharSequence charSequence) {
        this.b = new mie(str, 12.0f, null);
        this.c = new mie(charSequence, 12.0f, nm.o());
        this.a = (a() / 2.0f) + f;
    }

    public final float a() {
        return Math.max(this.b.h(), this.c.h());
    }
}

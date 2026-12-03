package defpackage;
public final class x8c implements a36, z26 {
    public final String a;
    public final String b;
    public final iic c;

    public x8c(iic iicVar, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = iicVar;
    }

    @Override
    public final void a(String str) {
        o9c.y0(this.a, str, this.b, this.c);
    }

    @Override
    public final void l(Exception exc) {
        o9c.y0(this.a, "en", this.b, this.c);
    }
}

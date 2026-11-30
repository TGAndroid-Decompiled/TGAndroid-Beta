package defpackage;
public final class y6c implements j16, i16 {
    public final String a;
    public final String b;
    public final ggc c;

    public y6c(ggc ggcVar, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = ggcVar;
    }

    @Override
    public final void a(String str) {
        p7c.E0(this.a, str, this.b, this.c);
    }

    @Override
    public final void n(Exception exc) {
        p7c.E0(this.a, "en", this.b, this.c);
    }
}

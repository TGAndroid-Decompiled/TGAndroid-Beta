package defpackage;
public final class y8c implements c36, b36 {
    public final String a;
    public final String b;
    public final jic c;

    public y8c(jic jicVar, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = jicVar;
    }

    @Override
    public final void a(String str) {
        p9c.y0(this.a, str, this.b, this.c);
    }

    @Override
    public final void l(Exception exc) {
        p9c.y0(this.a, "en", this.b, this.c);
    }
}

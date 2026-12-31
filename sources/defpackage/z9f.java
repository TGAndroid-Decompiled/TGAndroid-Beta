package defpackage;
public final class z9f implements s26, r26 {
    public final String a;
    public final String b;
    public final rjf c;

    public z9f(rjf rjfVar, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = rjfVar;
    }

    @Override
    public final void a(String str) {
        paf.y0(this.a, str, this.b, this.c);
    }

    @Override
    public final void m(Exception exc) {
        paf.y0(this.a, "en", this.b, this.c);
    }
}

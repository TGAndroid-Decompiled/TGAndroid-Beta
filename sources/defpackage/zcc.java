package defpackage;
public final class zcc implements p56, o56 {
    public final String a;
    public final String b;
    public final jmc c;

    public zcc(jmc jmcVar, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = jmcVar;
    }

    @Override
    public final void a(String str) {
        qdc.y0(this.a, str, this.b, this.c);
    }

    @Override
    public final void k(Exception exc) {
        qdc.y0(this.a, "en", this.b, this.c);
    }
}

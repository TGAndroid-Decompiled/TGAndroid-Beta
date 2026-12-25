package defpackage;
public final class xmc implements ec6, dc6 {
    public final String a;
    public final String b;
    public final vwc c;

    public xmc(vwc vwcVar, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = vwcVar;
    }

    @Override
    public final void a(String str) {
        onc.z0(this.a, str, this.b, this.c);
    }

    @Override
    public final void j(Exception exc) {
        onc.z0(this.a, "en", this.b, this.c);
    }
}

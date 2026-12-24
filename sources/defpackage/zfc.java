package defpackage;
public final class zfc implements g66, f66 {
    public final String a;
    public final String b;
    public final vpc c;

    public zfc(vpc vpcVar, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = vpcVar;
    }

    @Override
    public final void a(String str) {
        qgc.z0(this.a, str, this.b, this.c);
    }

    @Override
    public final void l(Exception exc) {
        qgc.z0(this.a, "en", this.b, this.c);
    }
}

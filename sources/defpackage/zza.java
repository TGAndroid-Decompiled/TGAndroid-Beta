package defpackage;
public final class zza implements xkc {
    public final byte a;
    public final d3b b;
    public final j15 c;

    public zza(d3b d3bVar, j15 j15Var, byte b) {
        this.a = b;
        this.b = d3bVar;
        this.c = j15Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        j15 j15Var = this.c;
        d3b d3bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                d3bVar.b2.setLoading(bool.booleanValue());
                if (j15Var != null) {
                    j15Var.A0(bool.booleanValue());
                    return;
                }
                return;
            default:
                d3bVar.b2.setLoading(bool.booleanValue());
                if (j15Var != null) {
                    j15Var.A0(bool.booleanValue());
                    return;
                }
                return;
        }
    }
}

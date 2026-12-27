package defpackage;
public final class zab implements qhe {
    public final byte a;
    public final geb b;
    public final g75 c;

    public zab(geb gebVar, g75 g75Var, byte b) {
        this.a = b;
        this.b = gebVar;
        this.c = g75Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        g75 g75Var = this.c;
        geb gebVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                gebVar.e2.setLoading(bool.booleanValue());
                if (g75Var != null) {
                    g75Var.A0(bool.booleanValue());
                    return;
                }
                return;
            default:
                gebVar.e2.setLoading(bool.booleanValue());
                if (g75Var != null) {
                    g75Var.A0(bool.booleanValue());
                    return;
                }
                return;
        }
    }
}

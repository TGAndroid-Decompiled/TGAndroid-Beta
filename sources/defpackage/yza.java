package defpackage;
public final class yza implements d8f {
    public final byte a;
    public final c3b b;
    public final f35 c;

    public yza(c3b c3bVar, f35 f35Var, byte b) {
        this.a = b;
        this.b = c3bVar;
        this.c = f35Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        f35 f35Var = this.c;
        c3b c3bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                c3bVar.e2.setLoading(bool.booleanValue());
                if (f35Var != null) {
                    f35Var.A0(bool.booleanValue());
                    return;
                }
                return;
            default:
                c3bVar.e2.setLoading(bool.booleanValue());
                if (f35Var != null) {
                    f35Var.A0(bool.booleanValue());
                    return;
                }
                return;
        }
    }
}

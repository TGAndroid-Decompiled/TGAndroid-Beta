package defpackage;
public final class zi0 implements yi0 {
    public final l3b a;

    public zi0(l3b l3bVar) {
        this.a = l3bVar;
    }

    @Override
    public final void a(nx2 nx2Var) {
        boolean d = nx2Var.d();
        l3b l3bVar = this.a;
        if (d) {
            l3bVar.j(null, l3bVar.E);
            return;
        }
        tee teeVar = l3bVar.u;
        if (teeVar != null) {
            ((zb5) teeVar.b).onConnectionFailed(nx2Var);
        }
    }
}

package defpackage;
public final class yvb implements fwb {
    public boolean a;
    public final bw1 b;

    public yvb(bw1 bw1Var, boolean z) {
        this.b = bw1Var;
        this.a = z;
    }

    @Override
    public final void E(boolean z) {
        boolean z2 = !this.a;
        this.a = z2;
        zv1 zv1Var = this.b.Da;
        zv1Var.q(zv1Var.f, zv1Var.g, z, Boolean.valueOf(z2), false);
    }

    @Override
    public final boolean b() {
        return this.a;
    }

    @Override
    public final boolean p() {
        return true;
    }
}

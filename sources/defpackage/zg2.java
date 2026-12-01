package defpackage;
public final class zg2 implements qm6, ura {
    public final byte a;
    public final ah2 b;

    public zg2(ah2 ah2Var, byte b) {
        this.a = b;
        this.b = ah2Var;
    }

    @Override
    public final boolean a(rm6 rm6Var, boolean z) {
        eh2 eh2Var = this.b.d;
        return eh2Var.h0(eh2Var.a.E(((Integer) rm6Var.getTag()).intValue()), !z, rm6Var);
    }

    @Override
    public final void j(int i) {
        byte b = this.a;
        boolean z = true;
        ah2 ah2Var = this.b;
        switch (b) {
            case 1:
                eh2 eh2Var = ah2Var.d;
                if (eh2Var.r != null) {
                    int i2 = eh2Var.p1;
                    if ((i2 <= 0 || i != 0) && (i2 != 0 || i <= 0)) {
                        z = false;
                    }
                    eh2Var.p1 = i;
                    if (z) {
                        yg2 z0 = eh2Var.z0();
                        eh2Var.E0();
                        eh2Var.C0(z0);
                    }
                    eh2Var.a.g(eh2Var.P0);
                    return;
                }
                return;
            default:
                ah2Var.d.s1 = i + 1;
                return;
        }
    }

    @Override
    public final void m() {
        byte b = this.a;
    }

    private final void b() {
    }

    private final void c() {
    }
}

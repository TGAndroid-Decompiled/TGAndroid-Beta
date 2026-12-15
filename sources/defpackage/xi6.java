package defpackage;

import org.telegram.messenger.a;
public final class xi6 implements Runnable {
    public final byte a;
    public final nj6 b;
    public final gq5 c;

    public xi6(nj6 nj6Var, gq5 gq5Var, byte b) {
        this.a = b;
        this.b = nj6Var;
        this.c = gq5Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                nj6 nj6Var = this.b;
                gq5 gq5Var = this.c;
                if (nj6Var.H != null && nj6Var.getParentActivity() != null) {
                    try {
                        ((mo2) gq5Var).x();
                        ((yef) a.j()).initializeMaps(a.b);
                        ((mo2) nj6Var.H).p(new dx(nj6Var, (byte) 9));
                        nj6Var.x0 = true;
                        if (nj6Var.y0) {
                            ((mo2) nj6Var.H).B();
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        bg4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                nj6 nj6Var2 = this.b;
                gq5 gq5Var2 = this.c;
                try {
                    ((mo2) gq5Var2).x();
                } catch (Exception unused) {
                }
                bm.f3(new xi6(nj6Var2, gq5Var2, (byte) 0));
                return;
        }
    }
}

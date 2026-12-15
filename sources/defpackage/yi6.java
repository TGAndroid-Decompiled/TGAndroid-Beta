package defpackage;

import org.telegram.messenger.a;
public final class yi6 implements Runnable {
    public final byte a;
    public final oj6 b;
    public final hq5 c;

    public yi6(oj6 oj6Var, hq5 hq5Var, byte b) {
        this.a = b;
        this.b = oj6Var;
        this.c = hq5Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                oj6 oj6Var = this.b;
                hq5 hq5Var = this.c;
                if (oj6Var.H != null && oj6Var.getParentActivity() != null) {
                    try {
                        ((mo2) hq5Var).x();
                        ((aff) a.j()).initializeMaps(a.b);
                        ((mo2) oj6Var.H).p(new dx(oj6Var, (byte) 9));
                        oj6Var.x0 = true;
                        if (oj6Var.y0) {
                            ((mo2) oj6Var.H).B();
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        cg4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                oj6 oj6Var2 = this.b;
                hq5 hq5Var2 = this.c;
                try {
                    ((mo2) hq5Var2).x();
                } catch (Exception unused) {
                }
                bm.f3(new yi6(oj6Var2, hq5Var2, (byte) 0));
                return;
        }
    }
}

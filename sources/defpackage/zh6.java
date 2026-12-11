package defpackage;

import org.telegram.messenger.a;
public final class zh6 implements Runnable {
    public final byte a;
    public final pi6 b;
    public final jp5 c;

    public zh6(pi6 pi6Var, jp5 jp5Var, byte b) {
        this.a = b;
        this.b = pi6Var;
        this.c = jp5Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                pi6 pi6Var = this.b;
                jp5 jp5Var = this.c;
                if (pi6Var.H != null && pi6Var.getParentActivity() != null) {
                    try {
                        ((ao2) jp5Var).y();
                        ((wcf) a.j()).initializeMaps(a.b);
                        ((ao2) pi6Var.H).o(new cx(pi6Var, (byte) 9));
                        pi6Var.x0 = true;
                        if (pi6Var.y0) {
                            ((ao2) pi6Var.H).B();
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        lf4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                pi6 pi6Var2 = this.b;
                jp5 jp5Var2 = this.c;
                try {
                    ((ao2) jp5Var2).y();
                } catch (Exception unused) {
                }
                am.f3(new zh6(pi6Var2, jp5Var2, (byte) 0));
                return;
        }
    }
}

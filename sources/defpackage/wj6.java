package defpackage;

import org.telegram.messenger.a;
public final class wj6 implements Runnable {
    public final byte a;
    public final lk6 b;
    public final mq5 c;

    public wj6(lk6 lk6Var, mq5 mq5Var, byte b) {
        this.a = b;
        this.b = lk6Var;
        this.c = mq5Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                lk6 lk6Var = this.b;
                mq5 mq5Var = this.c;
                if (lk6Var.K != null && lk6Var.getParentActivity() != null) {
                    try {
                        ((vn2) mq5Var).z();
                        ((jbi) a.j()).initializeMaps(a.b);
                        ((vn2) lk6Var.K).q(new px(lk6Var, (byte) 9));
                        lk6Var.A0 = true;
                        if (lk6Var.B0) {
                            ((vn2) lk6Var.K).D();
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        ug4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                lk6 lk6Var2 = this.b;
                mq5 mq5Var2 = this.c;
                try {
                    ((vn2) mq5Var2).z();
                } catch (Exception unused) {
                }
                nm.h3(new wj6(lk6Var2, mq5Var2, (byte) 0));
                return;
        }
    }
}

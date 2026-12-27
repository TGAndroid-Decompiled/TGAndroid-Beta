package defpackage;
public final class yh2 implements Runnable {
    public final byte a;
    public final ai2 b;

    public yh2(ai2 ai2Var, byte b) {
        this.a = b;
        this.b = ai2Var;
    }

    @Override
    public final void run() {
        boolean z;
        int i;
        byte b;
        byte b2 = this.a;
        ai2 ai2Var = this.b;
        switch (b2) {
            case 0:
                ai2Var.c(true);
                return;
            default:
                ai2Var.e = ai2Var.b();
                byte b3 = ai2Var.f;
                byte b4 = ai2Var.h;
                rx1 rx1Var = ai2Var.a;
                if (ai2Var.b == null) {
                    if (rx1Var.getUserConfig().e() == rx1Var.a()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        i = 3;
                    } else {
                        i = 0;
                    }
                    ?? vl9Var = new vl9(i, rx1Var.getCurrentAccount(), rx1Var.getResourceProvider(), ai2Var.getContext(), ai2Var.a);
                    vl9Var.q1 = 1.0f;
                    vl9Var.setWillNotDraw(false);
                    ai2Var.b = vl9Var;
                    int M = an.M(4.0f);
                    if (qo6.a0) {
                        b = 0;
                    } else {
                        b = b4;
                    }
                    int i2 = M + b;
                    int M2 = an.M(4.0f);
                    int M3 = an.M(4.0f);
                    if (!qo6.a0) {
                        b4 = 0;
                    }
                    vl9Var.setPadding(i2, M2, M3 + b4, an.M(b3));
                    ai2Var.b.setDelegate(new mgf(ai2Var, (byte) 21));
                    ai2Var.b.setClipChildren(false);
                    ai2Var.b.setClipToPadding(false);
                    ai2Var.addView(ai2Var.b, tzg.e(-2, b3 + 70, 5));
                }
                ai2Var.c(false);
                if (ai2Var.b.isEnabled()) {
                    ai2Var.y = true;
                    ai2Var.b.m(ai2Var.e, rx1Var.y8, true);
                    ai2Var.b.p(false);
                    return;
                }
                ai2Var.y = false;
                ai2Var.b.setTransitionProgress(1.0f);
                return;
        }
    }
}

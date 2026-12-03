package defpackage;
public final class yx3 implements pic {
    public final byte a;
    public final cz3 b;

    public yx3(cz3 cz3Var, byte b) {
        this.a = b;
        this.b = cz3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        cz3 cz3Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                by0 by0Var = cz3Var.c;
                boolean z = cz3Var.q1;
                boolean z2 = cz3Var.d;
                if (z != z2) {
                    cz3Var.q1 = z2;
                    by0Var.clearAnimation();
                    float f = 0.0f;
                    if (cz3Var.d) {
                        int i = ol.q.y;
                        int i2 = cz3Var.e;
                        f = Math.min(0.0f, Math.max(((i - i2) * 0.3f) - cz3Var.t1, (-i2) / 3.0f));
                    }
                    by0Var.animate().translationY(f).setDuration(250L).setInterpolator(hb.w).start();
                    return;
                }
                return;
            case 1:
                is1 is1Var = cz3Var.l1;
                if (!is1Var.q() && is1Var.getCurrentPosition() != num.intValue()) {
                    is1Var.D(num.intValue());
                    bz3 bz3Var = cz3Var.m1;
                    bz3Var.G = num.intValue();
                    bz3Var.invalidate();
                    return;
                }
                return;
            default:
                int intValue = num.intValue();
                int i3 = cz3.y1;
                cz3Var.C0(intValue);
                return;
        }
    }
}

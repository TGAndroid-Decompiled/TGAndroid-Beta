package defpackage;
public final class z24 implements kyc {
    public final byte a;
    public final d44 b;

    public z24(d44 d44Var, byte b) {
        this.a = b;
        this.b = d44Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        d44 d44Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                zz0 zz0Var = d44Var.c;
                boolean z = d44Var.t1;
                boolean z2 = d44Var.d;
                if (z != z2) {
                    d44Var.t1 = z2;
                    zz0Var.clearAnimation();
                    float f = 0.0f;
                    if (d44Var.d) {
                        int i = cn.q.y;
                        int i2 = d44Var.e;
                        f = Math.min(0.0f, Math.max(((i - i2) * 0.3f) - d44Var.w1, (-i2) / 3.0f));
                    }
                    zz0Var.animate().translationY(f).setDuration(250L).setInterpolator(kb.w).start();
                    return;
                }
                return;
            case 1:
                gu1 gu1Var = d44Var.o1;
                if (!gu1Var.s() && gu1Var.getCurrentPosition() != num.intValue()) {
                    gu1Var.E(num.intValue());
                    c44 c44Var = d44Var.p1;
                    c44Var.J = num.intValue();
                    c44Var.invalidate();
                    return;
                }
                return;
            default:
                int intValue = num.intValue();
                int i3 = d44.B1;
                d44Var.D0(intValue);
                return;
        }
    }
}

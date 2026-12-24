package defpackage;
public final class xy3 implements cqc {
    public final byte a;
    public final b04 b;

    public xy3(b04 b04Var, byte b) {
        this.a = b;
        this.b = b04Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        b04 b04Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                iy0 iy0Var = b04Var.c;
                boolean z = b04Var.q1;
                boolean z2 = b04Var.d;
                if (z != z2) {
                    b04Var.q1 = z2;
                    iy0Var.clearAnimation();
                    float f = 0.0f;
                    if (b04Var.d) {
                        int i = bm.q.y;
                        int i2 = b04Var.e;
                        f = Math.min(0.0f, Math.max(((i - i2) * 0.3f) - b04Var.t1, (-i2) / 3.0f));
                    }
                    iy0Var.animate().translationY(f).setDuration(250L).setInterpolator(kb.w).start();
                    return;
                }
                return;
            case 1:
                ks1 ks1Var = b04Var.l1;
                if (!ks1Var.s() && ks1Var.getCurrentPosition() != num.intValue()) {
                    ks1Var.E(num.intValue());
                    a04 a04Var = b04Var.m1;
                    a04Var.G = num.intValue();
                    a04Var.invalidate();
                    return;
                }
                return;
            default:
                int intValue = num.intValue();
                int i3 = b04.y1;
                b04Var.D0(intValue);
                return;
        }
    }
}

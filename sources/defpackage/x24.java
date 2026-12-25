package defpackage;
public final class x24 implements cxc {
    public final byte a;
    public final b44 b;

    public x24(b44 b44Var, byte b) {
        this.a = b;
        this.b = b44Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        b44 b44Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                yz0 yz0Var = b44Var.c;
                boolean z = b44Var.t1;
                boolean z2 = b44Var.d;
                if (z != z2) {
                    b44Var.t1 = z2;
                    yz0Var.clearAnimation();
                    float f = 0.0f;
                    if (b44Var.d) {
                        int i = cn.q.y;
                        int i2 = b44Var.e;
                        f = Math.min(0.0f, Math.max(((i - i2) * 0.3f) - b44Var.w1, (-i2) / 3.0f));
                    }
                    yz0Var.animate().translationY(f).setDuration(250L).setInterpolator(kb.w).start();
                    return;
                }
                return;
            case 1:
                eu1 eu1Var = b44Var.o1;
                if (!eu1Var.s() && eu1Var.getCurrentPosition() != num.intValue()) {
                    eu1Var.E(num.intValue());
                    a44 a44Var = b44Var.p1;
                    a44Var.J = num.intValue();
                    a44Var.invalidate();
                    return;
                }
                return;
            default:
                int intValue = num.intValue();
                int i3 = b44.B1;
                b44Var.D0(intValue);
                return;
        }
    }
}

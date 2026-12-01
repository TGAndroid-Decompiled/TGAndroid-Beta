package defpackage;
public final class xe2 implements Runnable {
    public final byte a;
    public final ze2 b;

    public xe2(ze2 ze2Var, byte b) {
        this.a = b;
        this.b = ze2Var;
    }

    @Override
    public final void run() {
        boolean z;
        int i;
        byte b;
        byte b2 = this.a;
        ze2 ze2Var = this.b;
        switch (b2) {
            case 0:
                ze2Var.c(true);
                return;
            default:
                ze2Var.e = ze2Var.b();
                byte b3 = ze2Var.f;
                byte b4 = ze2Var.h;
                ov1 ov1Var = ze2Var.a;
                if (ze2Var.b == null) {
                    if (ov1Var.getUserConfig().e() == ov1Var.a()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        i = 3;
                    } else {
                        i = 0;
                    }
                    ?? a99Var = new a99(i, ov1Var.getCurrentAccount(), ov1Var.getResourceProvider(), ze2Var.getContext(), ze2Var.a);
                    a99Var.n1 = 1.0f;
                    a99Var.setWillNotDraw(false);
                    ze2Var.b = a99Var;
                    int M = gl.M(4.0f);
                    if (ue6.a0) {
                        b = 0;
                    } else {
                        b = b4;
                    }
                    int i2 = M + b;
                    int M2 = gl.M(4.0f);
                    int M3 = gl.M(4.0f);
                    if (!ue6.a0) {
                        b4 = 0;
                    }
                    a99Var.setPadding(i2, M2, M3 + b4, gl.M(b3));
                    ze2Var.b.setDelegate(new vr9(ze2Var, (byte) 21));
                    ze2Var.b.setClipChildren(false);
                    ze2Var.b.setClipToPadding(false);
                    ze2Var.addView(ze2Var.b, vxe.e(-2, b3 + 70, 5));
                }
                ze2Var.c(false);
                if (ze2Var.b.isEnabled()) {
                    ze2Var.y = true;
                    ze2Var.b.m(ze2Var.e, ov1Var.s8, true);
                    ze2Var.b.p(false);
                    return;
                }
                ze2Var.y = false;
                ze2Var.b.setTransitionProgress(1.0f);
                return;
        }
    }
}

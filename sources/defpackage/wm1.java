package defpackage;
public final class wm1 implements mbf {
    public final byte a;
    public final yv1 b;

    public wm1(yv1 yv1Var, byte b) {
        this.a = b;
        this.b = yv1Var;
    }

    @Override
    public final Object run() {
        byte b = this.a;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                return yv1Var.getSimpleMenuOverlay();
            default:
                if (tuh.e(65536) && hle.c()) {
                    hle hleVar = yv1Var.C0;
                    if (hleVar == null || hleVar.e) {
                        if (yv1Var.getParentActivity() != null && hle.c() && yv1Var.E0 != null && yv1Var.q1 != null) {
                            hle hleVar2 = yv1Var.C0;
                            if (hleVar2 != null) {
                                nm.F2(hleVar2);
                            }
                            hle hleVar3 = new hle(yv1Var.getParentActivity(), new oj1(yv1Var, r1, (byte) 5));
                            yv1Var.C0 = hleVar3;
                            hle[] hleVarArr = {hleVar3};
                            qu1 qu1Var = yv1Var.q1;
                            qu1Var.addView(hleVar3, qu1Var.indexOfChild(yv1Var.E0) + 1, euh.c(-1.0f, -1));
                        }
                    }
                    return yv1Var.C0;
                }
                return null;
        }
    }
}

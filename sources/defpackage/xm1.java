package defpackage;
public final class xm1 implements ykc {
    public final byte a;
    public final kw1 b;

    public xm1(kw1 kw1Var, byte b) {
        this.a = b;
        this.b = kw1Var;
    }

    @Override
    public final Object run() {
        byte b = this.a;
        kw1 kw1Var = this.b;
        switch (b) {
            case 0:
                return kw1Var.getSimpleMenuOverlay();
            default:
                if (be6.e(65536) && vvb.c()) {
                    vvb vvbVar = kw1Var.y0;
                    if (vvbVar == null || vvbVar.e) {
                        if (kw1Var.getParentActivity() != null && vvb.c() && kw1Var.A0 != null && kw1Var.m1 != null) {
                            vvb vvbVar2 = kw1Var.y0;
                            if (vvbVar2 != null) {
                                bm.E2(vvbVar2);
                            }
                            vvb vvbVar3 = new vvb(kw1Var.getParentActivity(), new hk1(kw1Var, r1, (byte) 5));
                            kw1Var.y0 = vvbVar3;
                            vvb[] vvbVarArr = {vvbVar3};
                            yu1 yu1Var = kw1Var.m1;
                            yu1Var.addView(vvbVar3, yu1Var.indexOfChild(kw1Var.A0) + 1, k1f.c(-1.0f, -1));
                        }
                    }
                    return kw1Var.y0;
                }
                return null;
        }
    }
}

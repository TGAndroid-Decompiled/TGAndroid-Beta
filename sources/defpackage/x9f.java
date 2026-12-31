package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LocalTranslate.LocalTranslate;
public final class x9f implements Runnable {
    public final byte a;
    public final paf b;
    public final int c;
    public final TLRPC.TL_textWithEntities d;
    public final String e;
    public final String f;

    public x9f(paf pafVar, int i, TLRPC.TL_textWithEntities tL_textWithEntities, String str, String str2, byte b) {
        this.a = b;
        this.b = pafVar;
        this.c = i;
        this.d = tL_textWithEntities;
        this.e = str;
        this.f = str2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                paf pafVar = this.b;
                int i = pafVar.R1;
                int i2 = this.c;
                if (i2 == i) {
                    yi8 yi8Var = pafVar.x1;
                    aa6 aa6Var = pafVar.y1;
                    if (pafVar.Q1 == null) {
                        qfb qfbVar = new qfb(pafVar.getContext());
                        pafVar.Q1 = qfbVar;
                        qfbVar.setPadding(pm.M(22.0f), pm.M(12.0f), pm.M(22.0f), pm.M(6.0f));
                        pafVar.Q1.getPaint().setTextSize(pm.M(oia.S0));
                        pafVar.Q1.setTextColor(ave.u0(ave.d5, pafVar.K0));
                        pafVar.Q1.setLinkColor(ave.u0(ave.Rc, pafVar.K0));
                        pafVar.Q1.d(aa6Var);
                        pafVar.Q1.setUntranslatedAlpha(0.2f);
                    }
                    aa6Var.setBreakStrategy(0);
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = this.d;
                    String str = this.e;
                    String str2 = this.f;
                    ue6 e = ye6.e(tL_textWithEntities2, tL_textWithEntities, str, str2);
                    pafVar.Q1.setOnSettled(null);
                    pafVar.Q1.setOriginal(pafVar.J0(tL_textWithEntities2));
                    pafVar.Q1.c("", 0, e.e, e.f, e.g, false);
                    if (pafVar.Q1.getParent() != yi8Var) {
                        pm.F2(pafVar.Q1);
                        yi8Var.addView(pafVar.Q1, g2i.c(-2.0f, -1));
                    }
                    aa6Var.setMinHeight(0);
                    aa6Var.setVisibility(8);
                    pafVar.Q1.setVisibility(0);
                    pafVar.G1.D(yi8Var);
                    x9f x9fVar = new x9f(pafVar, i2, tL_textWithEntities2, str, str2, (byte) 1);
                    if (pafVar.S1) {
                        x9fVar.run();
                        return;
                    }
                    if (pafVar.T1 == null) {
                        pm.i3(pafVar.U1, 700L);
                    }
                    pafVar.T1 = x9fVar;
                    return;
                }
                return;
            default:
                paf pafVar2 = this.b;
                int i3 = pafVar2.R1;
                int i4 = this.c;
                if (i4 == i3) {
                    pafVar2.P1 = LocalTranslate.m(this.d, this.e, this.f, true, new caf(pafVar2, i4));
                    return;
                }
                return;
        }
    }
}

package defpackage;

import android.view.WindowManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.a;
import org.telegram.ui.o;
public final class zt implements Runnable {
    public final byte a;
    public final o b;

    public zt(o oVar, byte b) {
        this.a = b;
        this.b = oVar;
    }

    @Override
    public final void run() {
        float f;
        byte b = this.a;
        o oVar = this.b;
        switch (b) {
            case 0:
                float currentProgress = 0.7f - oVar.l0.h0.getCurrentProgress();
                if (currentProgress > 0.0f) {
                    if (currentProgress < 0.25f) {
                        f = 0.01f;
                    } else {
                        f = 0.02f;
                    }
                    kg6 kg6Var = oVar.l0.h0;
                    kg6Var.a(true, kg6Var.getCurrentProgress() + f);
                    cm.g3(oVar.n0, 100L);
                    return;
                }
                return;
            case 1:
                cm.f3(new zt(oVar, (byte) 10));
                return;
            case 2:
                oVar.O.a(true);
                return;
            case 3:
                oVar.O.a(true);
                return;
            case 4:
                cm.f3(new zt(oVar, (byte) 10));
                return;
            case 5:
                oVar.a0();
                return;
            case 6:
                a aVar = oVar.k0;
                if (aVar != null) {
                    aVar.setLayerType(0, null);
                    oVar.d0 = (byte) 0;
                    oVar.K();
                    return;
                }
                return;
            case 7:
                oVar.f0();
                return;
            case 8:
                e S = LaunchActivity.S();
                if (S != 0) {
                    ?? obj = new Object();
                    obj.a = true;
                    S.showAsSheet(new uid(new wt(oVar, (byte) 3)), obj);
                    return;
                }
                return;
            case 9:
                a aVar2 = oVar.k0;
                if (aVar2 != null && oVar.j0 != null) {
                    aVar2.setLayerType(0, null);
                    oVar.d0 = (byte) 0;
                    cm.w1(oVar.P.getCurrentFocus());
                    return;
                }
                return;
            case 10:
                oVar.d0();
                return;
            default:
                try {
                    if (oVar.j0.getParent() != null) {
                        ((WindowManager) oVar.P.getSystemService("window")).removeView(oVar.j0);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
        }
    }
}

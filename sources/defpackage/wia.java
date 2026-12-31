package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class wia implements View.OnClickListener {
    public final byte a;
    public final tla b;

    public wia(tla tlaVar, byte b) {
        this.a = b;
        this.b = tlaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        tla tlaVar = this.b;
        switch (b) {
            case 0:
                tlaVar.E(true);
                return;
            case 1:
                if (tlaVar.h0.getAlpha() >= 0.1f) {
                    sja sjaVar = tlaVar.O;
                    if (sjaVar != null && sjaVar.h()) {
                        sjaVar.j();
                    }
                    uja ujaVar = tlaVar.P;
                    if (ujaVar != null && ujaVar.f) {
                        tlaVar.x1(true);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                e eVar = tlaVar.k1;
                eVar.getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                neb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                return;
            case 3:
                int closestTab = tlaVar.getClosestTab();
                wx5 K = wx5.K(tlaVar.k1, view);
                K.Q = false;
                if (tlaVar.M(closestTab, new g88(K, (byte) 26))) {
                    if (closestTab != 13 && closestTab != 11) {
                        K.q0 = true;
                    } else {
                        K.d0(0.0f, -pm.M(52.0f));
                    }
                    K.s = (short) 0;
                    K.c0();
                    return;
                }
                return;
            default:
                woa woaVar = tlaVar.h;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = woaVar.b;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                }
                if (tlaVar.M(tlaVar.getClosestTab(), new zja(tlaVar))) {
                    woaVar.V(null, null);
                    return;
                }
                return;
        }
    }
}

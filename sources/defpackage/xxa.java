package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class xxa implements View.OnClickListener {
    public final byte a;
    public final s1b b;

    public xxa(s1b s1bVar, byte b) {
        this.a = b;
        this.b = s1bVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        s1b s1bVar = this.b;
        switch (b) {
            case 0:
                int closestTab = s1bVar.getClosestTab();
                y66 K = y66.K(s1bVar.k1, view);
                K.Q = false;
                if (s1bVar.M(closestTab, new c89(K, (byte) 15))) {
                    if (closestTab != 13 && closestTab != 11) {
                        K.q0 = true;
                    } else {
                        K.d0(0.0f, -an.M(52.0f));
                    }
                    K.s = (short) 0;
                    K.c0();
                    return;
                }
                return;
            case 1:
                u4b u4bVar = s1bVar.h;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = u4bVar.b;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                }
                if (s1bVar.M(s1bVar.getClosestTab(), new qs8(s1bVar, (byte) 14))) {
                    u4bVar.U(null, null);
                    return;
                }
                return;
            case 2:
                s1bVar.E(true);
                return;
            case 3:
                if (s1bVar.h0.getAlpha() >= 0.1f) {
                    uya uyaVar = s1bVar.O;
                    if (uyaVar != null && uyaVar.h()) {
                        uyaVar.j();
                    }
                    xya xyaVar = s1bVar.P;
                    if (xyaVar != null && xyaVar.f) {
                        s1bVar.w1(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                e eVar = s1bVar.k1;
                eVar.getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                lvb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                return;
        }
    }
}

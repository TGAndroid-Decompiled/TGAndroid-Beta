package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class xia implements View.OnClickListener {
    public final byte a;
    public final yma b;

    public xia(yma ymaVar, byte b) {
        this.a = b;
        this.b = ymaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        yma ymaVar = this.b;
        switch (b) {
            case 0:
                kpa kpaVar = ymaVar.J;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = kpaVar.b;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                }
                if (ymaVar.K(ymaVar.getClosestTab(), new du8(ymaVar, (byte) 12))) {
                    kpaVar.U(null, null);
                    return;
                }
                return;
            case 1:
                ymaVar.E(true);
                return;
            case 2:
                zja zjaVar = ymaVar.c0;
                wja wjaVar = ymaVar.b0;
                if (ymaVar.t0.getAlpha() >= 0.1f) {
                    if (wjaVar != null && wjaVar.g()) {
                        wjaVar.i();
                    }
                    if (zjaVar != null && zjaVar.f) {
                        xma t1 = ymaVar.t1(ymaVar.s1(ymaVar.getClosestTab()));
                        tla P = ymaVar.P(t1.a);
                        if (P != null) {
                            zjaVar.setReorderingAlbums(false);
                            dka dkaVar = P.h;
                            for (int i = 0; i < dkaVar.getChildCount(); i++) {
                                View childAt = dkaVar.getChildAt(i);
                                if (childAt instanceof cna) {
                                    ((cna) childAt).l(false, true);
                                }
                            }
                            wma wmaVar = t1.c;
                            if (wmaVar != null && wmaVar.y) {
                                wmaVar.y = false;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                e eVar = ymaVar.y1;
                eVar.getMessagesController().Y3.edit().putBoolean("story_keep", true).apply();
                qfb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                return;
            default:
                int closestTab = ymaVar.getClosestTab();
                jw5 K = jw5.K(ymaVar.y1, view);
                K.O = false;
                if (ymaVar.K(closestTab, new es8(K, (byte) 16))) {
                    if (closestTab != 13 && closestTab != 11) {
                        K.j0 = true;
                    } else {
                        K.d0(0.0f, -hl.M(52.0f));
                    }
                    K.s = (short) 0;
                    K.c0();
                    return;
                }
                return;
        }
    }
}

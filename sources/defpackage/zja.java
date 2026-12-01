package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class zja implements View.OnClickListener {
    public final byte a;
    public final coa b;

    public zja(coa coaVar, byte b) {
        this.a = b;
        this.b = coaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        coa coaVar = this.b;
        switch (b) {
            case 0:
                oqa oqaVar = coaVar.J;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = oqaVar.b;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                }
                if (coaVar.K(coaVar.getClosestTab(), new tm8(coaVar, (byte) 14))) {
                    oqaVar.U(null, null);
                    return;
                }
                return;
            case 1:
                coaVar.E(true);
                return;
            case 2:
                cla claVar = coaVar.c0;
                yka ykaVar = coaVar.b0;
                if (coaVar.t0.getAlpha() >= 0.1f) {
                    if (ykaVar != null && ykaVar.g()) {
                        ykaVar.i();
                    }
                    if (claVar != null && claVar.f) {
                        boa t1 = coaVar.t1(coaVar.s1(coaVar.getClosestTab()));
                        wma P = coaVar.P(t1.a);
                        if (P != null) {
                            claVar.setReorderingAlbums(false);
                            gla glaVar = P.h;
                            for (int i = 0; i < glaVar.getChildCount(); i++) {
                                View childAt = glaVar.getChildAt(i);
                                if (childAt instanceof foa) {
                                    ((foa) childAt).l(false, true);
                                }
                            }
                            aoa aoaVar = t1.c;
                            if (aoaVar != null && aoaVar.y) {
                                aoaVar.y = false;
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
                e eVar = coaVar.y1;
                eVar.getMessagesController().Y3.edit().putBoolean("story_keep", true).apply();
                rgb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                return;
            default:
                int closestTab = coaVar.getClosestTab();
                hx5 K = hx5.K(coaVar.y1, view);
                K.O = false;
                if (coaVar.K(closestTab, new fc9(K, (byte) 11))) {
                    if (closestTab != 13 && closestTab != 11) {
                        K.j0 = true;
                    } else {
                        K.d0(0.0f, -gl.M(52.0f));
                    }
                    K.s = (short) 0;
                    K.c0();
                    return;
                }
                return;
        }
    }
}

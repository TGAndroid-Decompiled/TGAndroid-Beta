package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class we5 extends o8 {
    public final sf5 p;

    public we5(sf5 sf5Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = sf5Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        sf5 sf5Var = this.p;
        if (sf5Var.Q4 != this) {
            return;
        }
        sf5Var.Q4 = null;
        AnimatorSet animatorSet = sf5Var.P4;
        if (animatorSet != null) {
            animatorSet.cancel();
            sf5Var.P4 = null;
        }
        sf5Var.N1.X = true;
        sf5Var.P4 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofInt(sf5Var.H4, to.b, 0));
        sf5Var.P4.playTogether(arrayList);
        sf5Var.P4.setDuration(220L);
        sf5Var.P4.addListener(new nx4(this, (byte) 5));
        sf5Var.P4.start();
    }
}

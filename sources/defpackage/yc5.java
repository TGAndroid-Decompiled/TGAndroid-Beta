package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class yc5 extends o8 {
    public final rd5 p;

    public yc5(rd5 rd5Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = rd5Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        rd5 rd5Var = this.p;
        if (rd5Var.T4 != this) {
            return;
        }
        rd5Var.T4 = null;
        AnimatorSet animatorSet = rd5Var.S4;
        if (animatorSet != null) {
            animatorSet.cancel();
            rd5Var.S4 = null;
        }
        rd5Var.Q1.X = true;
        rd5Var.S4 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofInt(rd5Var.K4, hp.b, 0));
        rd5Var.S4.playTogether(arrayList);
        rd5Var.S4.setDuration(220L);
        rd5Var.S4.addListener(new qg4(this, (byte) 9));
        rd5Var.S4.start();
    }
}

package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class yk5 extends o8 {
    public final ul5 p;

    public yk5(ul5 ul5Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = ul5Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        ul5 ul5Var = this.p;
        if (ul5Var.T4 != this) {
            return;
        }
        ul5Var.T4 = null;
        AnimatorSet animatorSet = ul5Var.S4;
        if (animatorSet != null) {
            animatorSet.cancel();
            ul5Var.S4 = null;
        }
        ul5Var.Q1.X = true;
        ul5Var.S4 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofInt(ul5Var.K4, up.b, 0));
        ul5Var.S4.playTogether(arrayList);
        ul5Var.S4.setDuration(220L);
        ul5Var.S4.addListener(new qo4(this, (byte) 8));
        ul5Var.S4.start();
    }
}

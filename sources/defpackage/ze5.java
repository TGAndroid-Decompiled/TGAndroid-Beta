package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class ze5 extends o8 {
    public final vf5 p;

    public ze5(vf5 vf5Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = vf5Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        vf5 vf5Var = this.p;
        if (vf5Var.Q4 != this) {
            return;
        }
        vf5Var.Q4 = null;
        AnimatorSet animatorSet = vf5Var.P4;
        if (animatorSet != null) {
            animatorSet.cancel();
            vf5Var.P4 = null;
        }
        vf5Var.N1.X = true;
        vf5Var.P4 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofInt(vf5Var.H4, to.b, 0));
        vf5Var.P4.playTogether(arrayList);
        vf5Var.P4.setDuration(220L);
        vf5Var.P4.addListener(new qx4(this, (byte) 5));
        vf5Var.P4.start();
    }
}

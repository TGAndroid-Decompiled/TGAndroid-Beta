package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class wc5 extends o8 {
    public final td5 p;

    public wc5(td5 td5Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = td5Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        td5 td5Var = this.p;
        if (td5Var.Q4 != this) {
            return;
        }
        td5Var.Q4 = null;
        AnimatorSet animatorSet = td5Var.P4;
        if (animatorSet != null) {
            animatorSet.cancel();
            td5Var.P4 = null;
        }
        td5Var.N1.X = true;
        td5Var.P4 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofInt(td5Var.H4, lo.b, 0));
        td5Var.P4.playTogether(arrayList);
        td5Var.P4.setDuration(220L);
        td5Var.P4.addListener(new xw4(this, (byte) 2));
        td5Var.P4.start();
    }
}

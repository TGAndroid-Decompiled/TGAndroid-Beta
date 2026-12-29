package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class yb1 extends dz0 {
    public final xb1 k1;
    public final lr5[] l1;
    public final bc1 m1;

    public yb1(Activity activity, lr5[] lr5VarArr, int i, bc1 bc1Var) {
        super(activity, false);
        this.l1 = lr5VarArr;
        this.m1 = bc1Var;
        lr5VarArr[0].setFragmentStack(new ArrayList());
        xb1 xb1Var = new xb1(this, i);
        this.k1 = xb1Var;
        xb1Var.H = true;
        ((ActionBarLayout) lr5VarArr[0]).b(-1, xb1Var);
        ((ActionBarLayout) lr5VarArr[0]).e0();
        ViewGroup view = lr5VarArr[0].getView();
        int i2 = this.v0;
        view.setPadding(i2, 0, i2, 0);
        xb1Var.R = bc1Var;
        if (bc1Var.q0() != null) {
            xb1Var.c.setText(bc1Var.q0());
        }
        this.b = lr5VarArr[0].getView();
        this.x0 = false;
        setOnDismissListener(new n1(this, (byte) 10));
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.l1[0] = null;
        this.m1.onDismiss();
    }

    @Override
    public final void onBackPressed() {
        lr5[] lr5VarArr = this.l1;
        lr5 lr5Var = lr5VarArr[0];
        if (lr5Var != null && lr5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) lr5VarArr[0]).F();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final boolean z() {
        return false;
    }
}

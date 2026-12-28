package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class xb1 extends dz0 {
    public final wb1 k1;
    public final jr5[] l1;
    public final ac1 m1;

    public xb1(Activity activity, jr5[] jr5VarArr, int i, ac1 ac1Var) {
        super(activity, false);
        this.l1 = jr5VarArr;
        this.m1 = ac1Var;
        jr5VarArr[0].setFragmentStack(new ArrayList());
        wb1 wb1Var = new wb1(this, i);
        this.k1 = wb1Var;
        wb1Var.H = true;
        ((ActionBarLayout) jr5VarArr[0]).b(-1, wb1Var);
        ((ActionBarLayout) jr5VarArr[0]).e0();
        ViewGroup view = jr5VarArr[0].getView();
        int i2 = this.v0;
        view.setPadding(i2, 0, i2, 0);
        wb1Var.R = ac1Var;
        if (ac1Var.B0() != null) {
            wb1Var.c.setText(ac1Var.B0());
        }
        this.b = jr5VarArr[0].getView();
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
        jr5[] jr5VarArr = this.l1;
        jr5 jr5Var = jr5VarArr[0];
        if (jr5Var != null && jr5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) jr5VarArr[0]).F();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final boolean z() {
        return false;
    }
}

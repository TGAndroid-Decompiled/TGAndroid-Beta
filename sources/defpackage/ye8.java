package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class ye8 implements Runnable {
    public final byte a;
    public final lg8 b;

    public ye8(lg8 lg8Var, byte b) {
        this.a = b;
        this.b = lg8Var;
    }

    @Override
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        int i = 0;
        lg8 lg8Var = this.b;
        switch (b) {
            case 0:
                ViewGroup[] viewGroupArr = lg8Var.d0;
                if (viewGroupArr != null && (viewGroup = viewGroupArr[0]) != null && viewGroup.getVisibility() == 0) {
                    lg8Var.c0[0].requestFocus();
                    cm.H3(lg8Var.c0[0]);
                    return;
                }
                return;
            case 1:
                lg8Var.presentFragment(lg8Var.l1, true);
                lg8Var.l1 = null;
                return;
            case 2:
                EditTextBoldCursor[] editTextBoldCursorArr = lg8Var.e0;
                if (editTextBoldCursorArr != null) {
                    lg8Var.T1(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 3:
                cm.H3(lg8Var.c0[2]);
                return;
            case 4:
                lg8Var.I1();
                return;
            case 5:
                break;
            default:
                lg8Var.finishFragment();
                return;
        }
        while (i < lg8Var.g0.getChildCount()) {
            View childAt = lg8Var.g0.getChildAt(i);
            if (childAt instanceof kg8) {
                lg8Var.g0.removeView(childAt);
                i--;
            }
            i++;
        }
        lg8Var.I1();
        lg8Var.u1.clear();
        lg8Var.t1.clear();
        lg8Var.H.values.clear();
        lg8Var.c2();
    }
}

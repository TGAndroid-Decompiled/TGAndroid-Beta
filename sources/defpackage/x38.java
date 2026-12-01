package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class x38 implements Runnable {
    public final byte a;
    public final h58 b;

    public x38(h58 h58Var, byte b) {
        this.a = b;
        this.b = h58Var;
    }

    @Override
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        int i = 0;
        h58 h58Var = this.b;
        switch (b) {
            case 0:
                ViewGroup[] viewGroupArr = h58Var.a0;
                if (viewGroupArr != null && (viewGroup = viewGroupArr[0]) != null && viewGroup.getVisibility() == 0) {
                    h58Var.Z[0].requestFocus();
                    gl.F3(h58Var.Z[0]);
                    return;
                }
                return;
            case 1:
                h58Var.presentFragment(h58Var.i1, true);
                h58Var.i1 = null;
                return;
            case 2:
                EditTextBoldCursor[] editTextBoldCursorArr = h58Var.b0;
                if (editTextBoldCursorArr != null) {
                    h58Var.K1(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 3:
                gl.F3(h58Var.Z[2]);
                return;
            case 4:
                h58Var.z1();
                return;
            case 5:
                break;
            default:
                h58Var.finishFragment();
                return;
        }
        while (i < h58Var.d0.getChildCount()) {
            View childAt = h58Var.d0.getChildAt(i);
            if (childAt instanceof g58) {
                h58Var.d0.removeView(childAt);
                i--;
            }
            i++;
        }
        h58Var.z1();
        h58Var.r1.clear();
        h58Var.q1.clear();
        h58Var.E.values.clear();
        h58Var.T1();
    }
}

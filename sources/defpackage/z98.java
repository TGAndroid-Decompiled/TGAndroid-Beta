package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class z98 implements Runnable {
    public final byte a;
    public final jb8 b;

    public z98(jb8 jb8Var, byte b) {
        this.a = b;
        this.b = jb8Var;
    }

    @Override
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        int i = 0;
        jb8 jb8Var = this.b;
        switch (b) {
            case 0:
                ViewGroup[] viewGroupArr = jb8Var.a0;
                if (viewGroupArr != null && (viewGroup = viewGroupArr[0]) != null && viewGroup.getVisibility() == 0) {
                    jb8Var.Z[0].requestFocus();
                    bm.I3(jb8Var.Z[0]);
                    return;
                }
                return;
            case 1:
                jb8Var.presentFragment(jb8Var.i1, true);
                jb8Var.i1 = null;
                return;
            case 2:
                EditTextBoldCursor[] editTextBoldCursorArr = jb8Var.b0;
                if (editTextBoldCursorArr != null) {
                    jb8Var.M1(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 3:
                bm.I3(jb8Var.Z[2]);
                return;
            case 4:
                jb8Var.B1();
                return;
            case 5:
                break;
            default:
                jb8Var.finishFragment();
                return;
        }
        while (i < jb8Var.d0.getChildCount()) {
            View childAt = jb8Var.d0.getChildAt(i);
            if (childAt instanceof ib8) {
                jb8Var.d0.removeView(childAt);
                i--;
            }
            i++;
        }
        jb8Var.B1();
        jb8Var.r1.clear();
        jb8Var.q1.clear();
        jb8Var.E.values.clear();
        jb8Var.V1();
    }
}

package defpackage;

import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class z38 implements View.OnTouchListener {
    public final byte a;
    public final h58 b;

    public z38(h58 h58Var, byte b) {
        this.a = b;
        this.b = h58Var;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        h58 h58Var = this.b;
        switch (b) {
            case 0:
                if (h58Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    oz2 oz2Var = new oz2(null, false);
                    oz2Var.r = new wp6(h58Var, view, (byte) 14);
                    h58Var.presentFragment(oz2Var);
                }
                return true;
            case 1:
                if (h58Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(h58Var.getParentActivity());
                    String M0 = ue6.M0(2131747185, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M0;
                    alertDialog$Builder.e(new CharSequence[]{ue6.M0(2131747227, null), ue6.M0(2131747288, null)}, new b30(h58Var, (byte) 3));
                    alertDialog$Builder.j(ue6.M0(2131752562, null), null);
                    h58Var.showDialog(hdVar);
                }
                return true;
            case 2:
                if (h58Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    oz2 oz2Var2 = new oz2(null, false);
                    oz2Var2.r = new a48(h58Var, (byte) 2);
                    h58Var.presentFragment(oz2Var2);
                }
                return true;
            default:
                if (h58Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    oz2 oz2Var3 = new oz2(null, false);
                    oz2Var3.r = new a48(h58Var, (byte) 3);
                    h58Var.presentFragment(oz2Var3);
                }
                return true;
        }
    }
}

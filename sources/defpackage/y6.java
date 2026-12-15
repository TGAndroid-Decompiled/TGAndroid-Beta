package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class y6 implements View.OnKeyListener {
    public final byte a;
    public final Object b;

    public y6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        o8 o8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                t7 t7Var = (t7) obj;
                if (i != 82 || keyEvent.getRepeatCount() != 0 || keyEvent.getAction() != 1 || (o8Var = t7Var.d) == null || !o8Var.isShowing()) {
                    return false;
                }
                t7Var.d.d(true);
                return true;
            case 1:
                gw1 gw1Var = (gw1) obj;
                gw1Var.getClass();
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view;
                if (i != 67 || keyEvent.getAction() != 0 || editTextBoldCursor.length() != 0) {
                    return false;
                }
                gw1Var.Ga();
                return true;
            case 2:
                s82 s82Var = (s82) obj;
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) view;
                if (i != 67 || keyEvent.getAction() != 0 || editTextBoldCursor2.length() != 0) {
                    return false;
                }
                ImageView imageView = s82Var.f;
                if (imageView != null) {
                    imageView.callOnClick();
                }
                return true;
            case 3:
                d04 d04Var = (d04) obj;
                if (i != 82 || keyEvent.getRepeatCount() != 0 || keyEvent.getAction() != 1 || !d04Var.isShowing()) {
                    return false;
                }
                d04Var.dismiss();
                return true;
            case 4:
                u98 u98Var = (u98) obj;
                if (i != 67 || u98Var.Z[2].length() != 0) {
                    return false;
                }
                u98Var.Z[1].requestFocus();
                EditTextBoldCursor editTextBoldCursor3 = u98Var.Z[1];
                editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                u98Var.Z[1].dispatchKeyEvent(keyEvent);
                return true;
            default:
                qq8 qq8Var = (qq8) obj;
                EditTextBoldCursor editTextBoldCursor4 = (EditTextBoldCursor) view;
                if (i != 67 || keyEvent.getAction() != 0 || editTextBoldCursor4.length() != 0) {
                    return false;
                }
                ImageView imageView2 = qq8Var.f;
                if (imageView2 != null) {
                    imageView2.callOnClick();
                }
                return true;
        }
    }
}

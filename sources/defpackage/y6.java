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
                yx1 yx1Var = (yx1) obj;
                yx1Var.getClass();
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view;
                if (i != 67 || keyEvent.getAction() != 0 || editTextBoldCursor.length() != 0) {
                    return false;
                }
                yx1Var.Qa();
                return true;
            case 2:
                sa2 sa2Var = (sa2) obj;
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) view;
                if (i != 67 || keyEvent.getAction() != 0 || editTextBoldCursor2.length() != 0) {
                    return false;
                }
                ImageView imageView = sa2Var.f;
                if (imageView != null) {
                    imageView.callOnClick();
                }
                return true;
            case 3:
                f44 f44Var = (f44) obj;
                if (i != 82 || keyEvent.getRepeatCount() != 0 || keyEvent.getAction() != 1 || !f44Var.isShowing()) {
                    return false;
                }
                f44Var.dismiss();
                return true;
            case 4:
                wh8 wh8Var = (wh8) obj;
                if (i != 67 || wh8Var.c0[2].length() != 0) {
                    return false;
                }
                wh8Var.c0[1].requestFocus();
                EditTextBoldCursor editTextBoldCursor3 = wh8Var.c0[1];
                editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                wh8Var.c0[1].dispatchKeyEvent(keyEvent);
                return true;
            default:
                uy8 uy8Var = (uy8) obj;
                EditTextBoldCursor editTextBoldCursor4 = (EditTextBoldCursor) view;
                if (i != 67 || keyEvent.getAction() != 0 || editTextBoldCursor4.length() != 0) {
                    return false;
                }
                ImageView imageView2 = uy8Var.f;
                if (imageView2 != null) {
                    imageView2.callOnClick();
                }
                return true;
        }
    }
}

package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class z6 implements View.OnKeyListener {
    public final byte a;
    public final Object b;

    public z6(Object obj, byte b) {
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
                wu1 wu1Var = (wu1) obj;
                wu1Var.getClass();
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view;
                if (i != 67 || keyEvent.getAction() != 0 || editTextBoldCursor.length() != 0) {
                    return false;
                }
                wu1Var.Ua();
                return true;
            case 2:
                g72 g72Var = (g72) obj;
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) view;
                if (i != 67 || keyEvent.getAction() != 0 || editTextBoldCursor2.length() != 0) {
                    return false;
                }
                ImageView imageView = g72Var.f;
                if (imageView != null) {
                    imageView.callOnClick();
                }
                return true;
            case 3:
                hz3 hz3Var = (hz3) obj;
                if (i != 82 || keyEvent.getRepeatCount() != 0 || keyEvent.getAction() != 1 || !hz3Var.isShowing()) {
                    return false;
                }
                hz3Var.dismiss();
                return true;
            case 4:
                x68 x68Var = (x68) obj;
                if (i != 67 || x68Var.c0[2].length() != 0) {
                    return false;
                }
                x68Var.c0[1].requestFocus();
                EditTextBoldCursor editTextBoldCursor3 = x68Var.c0[1];
                editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                x68Var.c0[1].dispatchKeyEvent(keyEvent);
                return true;
            default:
                dn8 dn8Var = (dn8) obj;
                EditTextBoldCursor editTextBoldCursor4 = (EditTextBoldCursor) view;
                if (i != 67 || keyEvent.getAction() != 0 || editTextBoldCursor4.length() != 0) {
                    return false;
                }
                ImageView imageView2 = dn8Var.f;
                if (imageView2 != null) {
                    imageView2.callOnClick();
                }
                return true;
        }
    }
}

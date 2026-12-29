package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class x6 implements View.OnKeyListener {
    public final byte a;
    public final Object b;

    public x6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        m8 m8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                r7 r7Var = (r7) obj;
                if (i != 82 || keyEvent.getRepeatCount() != 0 || keyEvent.getAction() != 1 || (m8Var = r7Var.d) == null || !m8Var.isShowing()) {
                    return false;
                }
                r7Var.d.d(true);
                return true;
            case 1:
                yv1 yv1Var = (yv1) obj;
                yv1Var.getClass();
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view;
                if (i != 67 || keyEvent.getAction() != 0 || editTextBoldCursor.length() != 0) {
                    return false;
                }
                yv1Var.Ua();
                return true;
            case 2:
                m82 m82Var = (m82) obj;
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) view;
                if (i != 67 || keyEvent.getAction() != 0 || editTextBoldCursor2.length() != 0) {
                    return false;
                }
                ImageView imageView = m82Var.f;
                if (imageView != null) {
                    imageView.callOnClick();
                }
                return true;
            case 3:
                y04 y04Var = (y04) obj;
                if (i != 82 || keyEvent.getRepeatCount() != 0 || keyEvent.getAction() != 1 || !y04Var.isShowing()) {
                    return false;
                }
                y04Var.dismiss();
                return true;
            case 4:
                mb8 mb8Var = (mb8) obj;
                if (i != 67 || mb8Var.c0[2].length() != 0) {
                    return false;
                }
                mb8Var.c0[1].requestFocus();
                EditTextBoldCursor editTextBoldCursor3 = mb8Var.c0[1];
                editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                mb8Var.c0[1].dispatchKeyEvent(keyEvent);
                return true;
            default:
                xr8 xr8Var = (xr8) obj;
                EditTextBoldCursor editTextBoldCursor4 = (EditTextBoldCursor) view;
                if (i != 67 || keyEvent.getAction() != 0 || editTextBoldCursor4.length() != 0) {
                    return false;
                }
                ImageView imageView2 = xr8Var.f;
                if (imageView2 != null) {
                    imageView2.callOnClick();
                }
                return true;
        }
    }
}

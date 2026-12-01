package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class w6 implements View.OnKeyListener {
    public final byte a;
    public final Object b;

    public w6(Object obj, byte b) {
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
                ov1 ov1Var = (ov1) obj;
                ov1Var.getClass();
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view;
                if (i != 67 || keyEvent.getAction() != 0 || editTextBoldCursor.length() != 0) {
                    return false;
                }
                ov1Var.Ia();
                return true;
            case 2:
                z72 z72Var = (z72) obj;
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) view;
                if (i != 67 || keyEvent.getAction() != 0 || editTextBoldCursor2.length() != 0) {
                    return false;
                }
                ImageView imageView = z72Var.f;
                if (imageView != null) {
                    imageView.callOnClick();
                }
                return true;
            case 3:
                ky3 ky3Var = (ky3) obj;
                if (i != 82 || keyEvent.getRepeatCount() != 0 || keyEvent.getAction() != 1 || !ky3Var.isShowing()) {
                    return false;
                }
                ky3Var.dismiss();
                return true;
            case 4:
                h58 h58Var = (h58) obj;
                if (i != 67 || h58Var.Z[2].length() != 0) {
                    return false;
                }
                h58Var.Z[1].requestFocus();
                EditTextBoldCursor editTextBoldCursor3 = h58Var.Z[1];
                editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                h58Var.Z[1].dispatchKeyEvent(keyEvent);
                return true;
            default:
                fm8 fm8Var = (fm8) obj;
                EditTextBoldCursor editTextBoldCursor4 = (EditTextBoldCursor) view;
                if (i != 67 || keyEvent.getAction() != 0 || editTextBoldCursor4.length() != 0) {
                    return false;
                }
                ImageView imageView2 = fm8Var.f;
                if (imageView2 != null) {
                    imageView2.callOnClick();
                }
                return true;
        }
    }
}

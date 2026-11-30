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
                cv1 cv1Var = (cv1) obj;
                cv1Var.getClass();
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view;
                if (i != 67 || keyEvent.getAction() != 0 || editTextBoldCursor.length() != 0) {
                    return false;
                }
                cv1Var.Ja();
                return true;
            case 2:
                e72 e72Var = (e72) obj;
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) view;
                if (i != 67 || keyEvent.getAction() != 0 || editTextBoldCursor2.length() != 0) {
                    return false;
                }
                ImageView imageView = e72Var.f;
                if (imageView != null) {
                    imageView.callOnClick();
                }
                return true;
            case 3:
                kx3 kx3Var = (kx3) obj;
                if (i != 82 || keyEvent.getRepeatCount() != 0 || keyEvent.getAction() != 1 || !kx3Var.isShowing()) {
                    return false;
                }
                kx3Var.dismiss();
                return true;
            case 4:
                z28 z28Var = (z28) obj;
                if (i != 67 || z28Var.Z[2].length() != 0) {
                    return false;
                }
                z28Var.Z[1].requestFocus();
                EditTextBoldCursor editTextBoldCursor3 = z28Var.Z[1];
                editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                z28Var.Z[1].dispatchKeyEvent(keyEvent);
                return true;
            default:
                vj8 vj8Var = (vj8) obj;
                EditTextBoldCursor editTextBoldCursor4 = (EditTextBoldCursor) view;
                if (i != 67 || keyEvent.getAction() != 0 || editTextBoldCursor4.length() != 0) {
                    return false;
                }
                ImageView imageView2 = vj8Var.f;
                if (imageView2 != null) {
                    imageView2.callOnClick();
                }
                return true;
        }
    }
}

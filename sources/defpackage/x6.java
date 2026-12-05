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
        n8 n8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                s7 s7Var = (s7) obj;
                if (i != 82 || keyEvent.getRepeatCount() != 0 || keyEvent.getAction() != 1 || (n8Var = s7Var.d) == null || !n8Var.isShowing()) {
                    return false;
                }
                s7Var.d.d(true);
                return true;
            case 1:
                bw1 bw1Var = (bw1) obj;
                bw1Var.getClass();
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view;
                if (i != 67 || keyEvent.getAction() != 0 || editTextBoldCursor.length() != 0) {
                    return false;
                }
                bw1Var.Ja();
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
                gz3 gz3Var = (gz3) obj;
                if (i != 82 || keyEvent.getRepeatCount() != 0 || keyEvent.getAction() != 1 || !gz3Var.isShowing()) {
                    return false;
                }
                gz3Var.dismiss();
                return true;
            case 4:
                k78 k78Var = (k78) obj;
                if (i != 67 || k78Var.Z[2].length() != 0) {
                    return false;
                }
                k78Var.Z[1].requestFocus();
                EditTextBoldCursor editTextBoldCursor3 = k78Var.Z[1];
                editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                k78Var.Z[1].dispatchKeyEvent(keyEvent);
                return true;
            default:
                go8 go8Var = (go8) obj;
                EditTextBoldCursor editTextBoldCursor4 = (EditTextBoldCursor) view;
                if (i != 67 || keyEvent.getAction() != 0 || editTextBoldCursor4.length() != 0) {
                    return false;
                }
                ImageView imageView2 = go8Var.f;
                if (imageView2 != null) {
                    imageView2.callOnClick();
                }
                return true;
        }
    }
}

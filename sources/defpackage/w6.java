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
                ez3 ez3Var = (ez3) obj;
                if (i != 82 || keyEvent.getRepeatCount() != 0 || keyEvent.getAction() != 1 || !ez3Var.isShowing()) {
                    return false;
                }
                ez3Var.dismiss();
                return true;
            case 4:
                a68 a68Var = (a68) obj;
                if (i != 67 || a68Var.Z[2].length() != 0) {
                    return false;
                }
                a68Var.Z[1].requestFocus();
                EditTextBoldCursor editTextBoldCursor3 = a68Var.Z[1];
                editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                a68Var.Z[1].dispatchKeyEvent(keyEvent);
                return true;
            default:
                ym8 ym8Var = (ym8) obj;
                EditTextBoldCursor editTextBoldCursor4 = (EditTextBoldCursor) view;
                if (i != 67 || keyEvent.getAction() != 0 || editTextBoldCursor4.length() != 0) {
                    return false;
                }
                ImageView imageView2 = ym8Var.f;
                if (imageView2 != null) {
                    imageView2.callOnClick();
                }
                return true;
        }
    }
}

package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class xu0 implements View.OnFocusChangeListener {
    public final byte a;
    public final m08 b;
    public final EditTextBoldCursor c;

    public xu0(m08 m08Var, EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.b = m08Var;
        this.c = editTextBoldCursor;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.c;
        m08 m08Var = this.b;
        switch (b) {
            case 0:
                m08Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                return;
            case 1:
                m08Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                return;
            default:
                m08Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                return;
        }
    }
}

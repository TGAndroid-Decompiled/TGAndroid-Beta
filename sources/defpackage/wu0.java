package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class wu0 implements View.OnFocusChangeListener {
    public final byte a;
    public final n48 b;
    public final EditTextBoldCursor c;

    public wu0(n48 n48Var, EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.b = n48Var;
        this.c = editTextBoldCursor;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.c;
        n48 n48Var = this.b;
        switch (b) {
            case 0:
                n48Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                return;
            case 1:
                n48Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                return;
            default:
                n48Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                return;
        }
    }
}

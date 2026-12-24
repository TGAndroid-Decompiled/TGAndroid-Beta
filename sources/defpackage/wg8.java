package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class wg8 implements TextWatcher {
    public boolean a;
    public final EditTextBoldCursor b;
    public final String c;
    public final wh8 d;

    public wg8(wh8 wh8Var, EditTextBoldCursor editTextBoldCursor, String str) {
        this.d = wh8Var;
        this.b = editTextBoldCursor;
        this.c = str;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        if (this.a) {
            return;
        }
        boolean z = true;
        this.a = true;
        int i = 0;
        while (true) {
            if (i < editable.length()) {
                char charAt = editable.charAt(i);
                if ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && !((charAt >= '0' && charAt <= '9') || charAt == '-' || charAt == ' '))) {
                    break;
                }
                i++;
            } else {
                z = false;
                break;
            }
        }
        this.a = false;
        EditTextBoldCursor editTextBoldCursor = this.b;
        if (z) {
            editTextBoldCursor.setErrorText(xo6.M0(2131747011, null));
        } else {
            this.d.X0(editTextBoldCursor, this.c, editable, false);
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}

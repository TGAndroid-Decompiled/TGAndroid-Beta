package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.ui.Components.NumberTextView;
public final class wcb implements TextWatcher {
    public final NumberTextView a;
    public final vcb b;

    public wcb(NumberTextView numberTextView, vcb vcbVar) {
        this.a = numberTextView;
        this.b = vcbVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        this.a.a(50 - Character.codePointCount(editable, 0, editable.length()), true);
        this.b.setErrorText(null);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}

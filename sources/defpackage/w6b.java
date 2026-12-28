package defpackage;

import android.text.TextWatcher;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class w6b implements TextWatcher {
    public boolean a;
    public int b = 2;
    public final EditTextBoldCursor c;
    public final f38 d;
    public final long e;
    public final boolean f;
    public final v61 h;
    public final TextView n;

    public w6b(EditTextBoldCursor editTextBoldCursor, f38 f38Var, long j, boolean z, v61 v61Var, TextView textView) {
        this.c = editTextBoldCursor;
        this.d = f38Var;
        this.e = j;
        this.f = z;
        this.h = v61Var;
        this.n = textView;
    }

    @Override
    public final void afterTextChanged(android.text.Editable r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w6b.afterTextChanged(android.text.Editable):void");
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}

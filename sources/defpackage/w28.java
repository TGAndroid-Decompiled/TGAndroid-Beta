package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class w28 extends x28 {
    public final n7 M;

    public w28(Context context) {
        super(context, null);
        n7 n7Var = new n7((byte) 5, context, this);
        this.M = n7Var;
        n7Var.setTextSize(1, 18.0f);
        ezb.X(n7Var, cyb.A6, null);
        ezb.D(n7Var, cyb.B6, null);
        n7Var.setBackground(null);
        n7Var.setSingleLine(true);
        n7Var.setInputType(1);
        n7Var.setTypeface(Typeface.DEFAULT);
        ezb.l(n7Var, 30, cyb.f6, null);
        n7Var.setCursorWidth(1.5f);
        n7Var.setPadding(bm.M(15.0f), 0, bm.M(15.0f), 0);
        e(n7Var);
        addView(n7Var, h3f.e(-1, -2, 16));
    }

    public EditTextBoldCursor getEditText() {
        return this.M;
    }

    public void setHint(String str) {
        setText(str);
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        try {
            invalidate();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }
}

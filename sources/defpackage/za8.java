package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class za8 extends ab8 {
    public final n7 P;

    public za8(Context context) {
        super(context, null);
        n7 n7Var = new n7((byte) 5, context, this);
        this.P = n7Var;
        n7Var.setTextSize(1, 18.0f);
        n9c.X(n7Var, l8c.A6, null);
        n9c.D(n7Var, l8c.B6, null);
        n7Var.setBackground(null);
        n7Var.setSingleLine(true);
        n7Var.setInputType(1);
        n7Var.setTypeface(Typeface.DEFAULT);
        n9c.l(n7Var, 30, l8c.f6, null);
        n7Var.setCursorWidth(1.5f);
        n7Var.setPadding(cn.M(15.0f), 0, cn.M(15.0f), 0);
        e(n7Var);
        addView(n7Var, mgf.e(-1, -2, 16));
    }

    public EditTextBoldCursor getEditText() {
        return this.P;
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
            tk4.g(e, true);
        }
    }
}

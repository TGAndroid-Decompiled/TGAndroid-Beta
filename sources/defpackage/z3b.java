package defpackage;

import android.view.View;
import android.widget.TextView;
public final class z3b implements View.OnLayoutChangeListener {
    public final byte a;
    public final TextView b;
    public final Object c;

    public z3b(TextView textView, Object obj, byte b) {
        this.a = b;
        this.b = textView;
        this.c = obj;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        byte b = this.a;
        Object obj = this.c;
        TextView textView = this.b;
        switch (b) {
            case 0:
                CharSequence charSequence = (CharSequence) obj;
                if (i3 - i != i7 - i5) {
                    bm.g3(new qma(textView, charSequence, (byte) 20));
                    return;
                }
                return;
            default:
                ud6 ud6Var = (ud6) textView;
                h61 h61Var = (h61) obj;
                if (ud6Var.getLayout() != null && ud6Var.getLayout().getLineCount() > 0) {
                    int left = ud6Var.getLeft();
                    h61Var.setTranslationX(Math.min(0.0f, ((ud6Var.getLayout().getLineRight(0) + (ud6Var.getPaddingLeft() + left)) + bm.M(6.0f)) - h61Var.getLeft()));
                    return;
                }
                return;
        }
    }
}

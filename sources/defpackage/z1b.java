package defpackage;

import android.view.View;
import android.widget.TextView;
public final class z1b implements View.OnLayoutChangeListener {
    public final byte a;
    public final TextView b;
    public final Object c;

    public z1b(TextView textView, Object obj, byte b) {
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
                    bm.f3(new ara(textView, charSequence, (byte) 13));
                    return;
                }
                return;
            default:
                fd6 fd6Var = (fd6) textView;
                k61 k61Var = (k61) obj;
                if (fd6Var.getLayout() != null && fd6Var.getLayout().getLineCount() > 0) {
                    int left = fd6Var.getLeft();
                    k61Var.setTranslationX(Math.min(0.0f, ((fd6Var.getLayout().getLineRight(0) + (fd6Var.getPaddingLeft() + left)) + bm.M(6.0f)) - k61Var.getLeft()));
                    return;
                }
                return;
        }
    }
}

package defpackage;

import android.view.View;
import android.widget.TextView;
public final class w9b implements View.OnLayoutChangeListener {
    public final byte a;
    public final TextView b;
    public final Object c;

    public w9b(TextView textView, Object obj, byte b) {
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
                    cm.f3(new gka(textView, charSequence, (byte) 26));
                    return;
                }
                return;
            default:
                mi6 mi6Var = (mi6) textView;
                b71 b71Var = (b71) obj;
                if (mi6Var.getLayout() != null && mi6Var.getLayout().getLineCount() > 0) {
                    int left = mi6Var.getLeft();
                    b71Var.setTranslationX(Math.min(0.0f, ((mi6Var.getLayout().getLineRight(0) + (mi6Var.getPaddingLeft() + left)) + cm.M(6.0f)) - b71Var.getLeft()));
                    return;
                }
                return;
        }
    }
}

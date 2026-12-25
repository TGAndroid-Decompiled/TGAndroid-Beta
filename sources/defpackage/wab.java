package defpackage;

import android.view.View;
import android.widget.TextView;
public final class wab implements View.OnLayoutChangeListener {
    public final byte a;
    public final TextView b;
    public final Object c;

    public wab(TextView textView, Object obj, byte b) {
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
                    cn.g3(new xab(textView, charSequence, (byte) 1));
                    return;
                }
                return;
            default:
                tj6 tj6Var = (tj6) textView;
                z71 z71Var = (z71) obj;
                if (tj6Var.getLayout() != null && tj6Var.getLayout().getLineCount() > 0) {
                    int left = tj6Var.getLeft();
                    z71Var.setTranslationX(Math.min(0.0f, ((tj6Var.getLayout().getLineRight(0) + (tj6Var.getPaddingLeft() + left)) + cn.M(6.0f)) - z71Var.getLeft()));
                    return;
                }
                return;
        }
    }
}

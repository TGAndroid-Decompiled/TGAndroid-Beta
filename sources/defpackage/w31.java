package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.widget.ImageView;
public class w31 extends z21 {
    public final ImageView a;
    public final dd6 b;

    public w31(Context context, rxb rxbVar) {
        super(context, rxbVar);
        int i = vxb.qj;
        getThemedColor(i);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        xyb.s(imageView, i, rxbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, x2f.i(24.0f, 24.0f, 8388627, 16.0f, 12.0f, 16.0f, 12.0f));
        dd6 dd6Var = new dd6(context, null);
        this.b = dd6Var;
        dd6Var.setDisablePaddingsOffsetY(true);
        dd6Var.setSingleLine();
        xyb.X(dd6Var, i, rxbVar);
        dd6Var.setTypeface(Typeface.SANS_SERIF);
        dd6Var.setTextSize(1, 15.0f);
        addView(dd6Var, x2f.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}

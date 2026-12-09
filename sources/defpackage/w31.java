package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.widget.ImageView;
public class w31 extends z21 {
    public final ImageView a;
    public final ic6 b;

    public w31(Context context, iwb iwbVar) {
        super(context, iwbVar);
        int i = nwb.wj;
        getThemedColor(i);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        lxb.s(imageView, i, iwbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, k1f.i(24.0f, 24.0f, 8388627, 16.0f, 12.0f, 16.0f, 12.0f));
        ic6 ic6Var = new ic6(context, null);
        this.b = ic6Var;
        ic6Var.setDisablePaddingsOffsetY(true);
        ic6Var.setSingleLine();
        lxb.X(ic6Var, i, iwbVar);
        ic6Var.setTypeface(Typeface.SANS_SERIF);
        ic6Var.setTextSize(1, 15.0f);
        addView(ic6Var, k1f.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}

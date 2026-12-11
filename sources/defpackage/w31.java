package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.widget.ImageView;
public class w31 extends z21 {
    public final ImageView a;
    public final hc6 b;

    public w31(Context context, ewb ewbVar) {
        super(context, ewbVar);
        int i = jwb.wj;
        getThemedColor(i);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        hxb.s(imageView, i, ewbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, b1f.i(24.0f, 24.0f, 8388627, 16.0f, 12.0f, 16.0f, 12.0f));
        hc6 hc6Var = new hc6(context, null);
        this.b = hc6Var;
        hc6Var.setDisablePaddingsOffsetY(true);
        hc6Var.setSingleLine();
        hxb.X(hc6Var, i, ewbVar);
        hc6Var.setTypeface(Typeface.SANS_SERIF);
        hc6Var.setTextSize(1, 15.0f);
        addView(hc6Var, b1f.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}

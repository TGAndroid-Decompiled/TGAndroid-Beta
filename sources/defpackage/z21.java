package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.widget.ImageView;
public class z21 extends c21 {
    public final ImageView a;
    public final t96 b;

    public z21(Context context, vsb vsbVar) {
        super(context, vsbVar);
        int i = zsb.yj;
        getThemedColor(i);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        xtb.s(imageView, i, vsbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, rxe.i(24.0f, 24.0f, 8388627, 16.0f, 12.0f, 16.0f, 12.0f));
        t96 t96Var = new t96(context, null);
        this.b = t96Var;
        t96Var.setDisablePaddingsOffsetY(true);
        t96Var.setSingleLine();
        xtb.X(t96Var, i, vsbVar);
        t96Var.setTypeface(Typeface.SANS_SERIF);
        t96Var.setTextSize(1, 15.0f);
        addView(t96Var, rxe.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}

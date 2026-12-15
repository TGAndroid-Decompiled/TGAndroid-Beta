package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.widget.ImageView;
public class w31 extends z21 {
    public final ImageView a;
    public final fd6 b;

    public w31(Context context, yxb yxbVar) {
        super(context, yxbVar);
        int i = cyb.qj;
        getThemedColor(i);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        ezb.s(imageView, i, yxbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, h3f.i(24.0f, 24.0f, 8388627, 16.0f, 12.0f, 16.0f, 12.0f));
        fd6 fd6Var = new fd6(context, null);
        this.b = fd6Var;
        fd6Var.setDisablePaddingsOffsetY(true);
        fd6Var.setSingleLine();
        ezb.X(fd6Var, i, yxbVar);
        fd6Var.setTypeface(Typeface.SANS_SERIF);
        fd6Var.setTextSize(1, 15.0f);
        addView(fd6Var, h3f.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}

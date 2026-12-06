package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class w31 extends u21 {
    public final g99 a;
    public final db6 b;
    public final db6 c;
    public final LinearLayout d;
    public final int e;

    public w31(Context context, nvb nvbVar) {
        super(context, nvbVar);
        int i = svb.wj;
        this.e = getThemedColor(i);
        setBackground(getThemedColor(svb.uj));
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, n0f.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        int i2 = svb.vj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        addView(linearLayout, n0f.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        db6 db6Var = new db6(context, null);
        this.b = db6Var;
        db6Var.setPadding(ul.M(4.0f), 0, ul.M(4.0f), 0);
        qwb.X(db6Var, i, nvbVar);
        db6Var.setTextSize(1, 14.0f);
        db6Var.setTypeface(ul.o());
        linearLayout.addView(db6Var);
        db6 db6Var2 = new db6(context, null);
        this.c = db6Var2;
        db6Var2.setPadding(ul.M(4.0f), 0, ul.M(4.0f), 0);
        qwb.X(db6Var2, i, nvbVar);
        qwb.G(db6Var2, i2, nvbVar);
        db6Var2.setTypeface(Typeface.SANS_SERIF);
        db6Var2.setTextSize(1, 13.0f);
        linearLayout.addView(db6Var2);
    }

    public final void g(int i, int i2, int i3, String... strArr) {
        g99 g99Var = this.a;
        g99Var.f(i, i2, i3, null);
        for (String str : strArr) {
            g99Var.h(this.e, str);
        }
    }

    @Override
    public CharSequence getAccessibilityText() {
        return ((Object) this.b.getText()) + ".\n" + ((Object) this.c.getText());
    }

    @Override
    public final void onShow() {
        super.onShow();
        this.a.d();
    }
}

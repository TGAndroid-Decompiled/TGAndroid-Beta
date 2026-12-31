package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class z31 extends y21 {
    public final d79 a;
    public final aa6 b;
    public final aa6 c;
    public final LinearLayout d;
    public final int e;

    public z31(Context context, wue wueVar) {
        super(context, wueVar);
        int i = ave.qj;
        this.e = getThemedColor(i);
        setBackground(getThemedColor(ave.oj));
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, g2i.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        int i2 = ave.pj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        addView(linearLayout, g2i.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        aa6 aa6Var = new aa6(context, null);
        this.b = aa6Var;
        aa6Var.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
        bwe.X(aa6Var, i, wueVar);
        aa6Var.setTextSize(1, 14.0f);
        aa6Var.setTypeface(pm.o());
        linearLayout.addView(aa6Var);
        aa6 aa6Var2 = new aa6(context, null);
        this.c = aa6Var2;
        aa6Var2.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
        bwe.X(aa6Var2, i, wueVar);
        bwe.G(aa6Var2, i2, wueVar);
        aa6Var2.setTypeface(Typeface.SANS_SERIF);
        aa6Var2.setTextSize(1, 13.0f);
        linearLayout.addView(aa6Var2);
    }

    public final void g(int i, int i2, int i3, String... strArr) {
        d79 d79Var = this.a;
        d79Var.f(i, i2, i3, null);
        for (String str : strArr) {
            d79Var.h(this.e, str);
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

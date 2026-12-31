package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class w31 extends y21 {
    public final d79 a;
    public final xo b;
    public final xo c;
    public final LinearLayout d;
    public final int e;
    public TextView f;

    public w31(Context context, wue wueVar) {
        super(context, wueVar);
        int i = ave.qj;
        this.e = getThemedColor(i);
        setBackground(getThemedColor(ave.oj));
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, g2i.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        getThemedColor(ave.pj);
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        addView(linearLayout, g2i.i(-1.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        xo xoVar = new xo(context, true, true, true);
        this.b = xoVar;
        xoVar.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
        bwe.U(xoVar, i, wueVar);
        xoVar.setTextSize(pm.M(14.0f));
        xoVar.setTypeface(pm.o());
        xoVar.setEllipsizeByGradient(true);
        linearLayout.addView(xoVar, g2i.o(-1, 20));
        xo xoVar2 = new xo(context, true, true, true);
        this.c = xoVar2;
        xoVar2.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
        bwe.U(xoVar2, i, wueVar);
        xoVar2.setTypeface(Typeface.SANS_SERIF);
        xoVar2.setTextSize(pm.M(13.0f));
        xoVar2.setEllipsizeByGradient(true);
        linearLayout.addView(xoVar2, g2i.o(-1, 18));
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

    public void setMultilineTitle(CharSequence charSequence) {
        TextView textView = this.f;
        xo xoVar = this.b;
        if (textView == null) {
            TextView textView2 = new TextView(getContext());
            this.f = textView2;
            textView2.setPadding(pm.M(4.0f), 0, pm.M(4.0f), pm.M(1.0f));
            this.f.setTextColor(this.e);
            this.f.setTextSize(1, 14.0f);
            this.f.setTypeface(pm.o());
            this.d.addView(this.f, 0, g2i.o(-1, -2));
            xoVar.setVisibility(8);
        }
        xoVar.c(charSequence, false, true);
        this.f.setText(charSequence);
    }
}

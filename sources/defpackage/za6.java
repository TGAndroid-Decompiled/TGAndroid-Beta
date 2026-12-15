package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class za6 extends FrameLayout {
    public final ImageView a;
    public final yva b;
    public final sp0 c;
    public final yva d;
    public ya6 e;
    public xa6 f;

    public za6(eb6 eb6Var, Context context, cyb cybVar) {
        super(context);
        int i;
        float f;
        float f2;
        int i2 = eb6.N2;
        int i3 = eb6Var.s0;
        setPadding(i3, 0, i3, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        izb.s(imageView, gyb.uk, cybVar, PorterDuff.Mode.SRC_IN);
        if (ki6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, l3f.d(24, 24.0f, i | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        yva yvaVar = new yva(context);
        this.b = yvaVar;
        yvaVar.setWidthWrapContent(true);
        izb.W(yvaVar, gyb.d5, cybVar);
        yvaVar.setTextSize(14);
        boolean z = ki6.a0;
        int i4 = (z ? 5 : 3) | 16;
        if (z) {
            f = 30.0f;
        } else {
            f = 60.0f;
        }
        if (z) {
            f2 = 60.0f;
        } else {
            f2 = 30.0f;
        }
        addView(yvaVar, l3f.d(-2, -2.0f, i4, f, 0.0f, f2, 0.0f));
        yva yvaVar2 = new yva(context);
        this.d = yvaVar2;
        yvaVar2.setTextColor(-1);
        yvaVar2.setWidthWrapContent(true);
        yvaVar2.setTypeface(bm.o());
        yvaVar2.setTextSize(14);
        sp0 sp0Var = new sp0(this, context, cybVar);
        this.c = sp0Var;
        sp0Var.setWillNotDraw(false);
        sp0Var.addView(yvaVar2, l3f.e(-2, -2, 17));
        addView(sp0Var, l3f.c(-1.0f, -1));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        if (this.f != null) {
            f = 49.0f;
        } else {
            f = 36.0f;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(f), 1073741824));
    }
}

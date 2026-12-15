package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class xa6 extends FrameLayout {
    public final ImageView a;
    public final wva b;
    public final sp0 c;
    public final wva d;
    public wa6 e;
    public va6 f;

    public xa6(cb6 cb6Var, Context context, ayb aybVar) {
        super(context);
        int i;
        float f;
        float f2;
        int i2 = cb6.N2;
        int i3 = cb6Var.s0;
        setPadding(i3, 0, i3, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        gzb.s(imageView, eyb.uk, aybVar, PorterDuff.Mode.SRC_IN);
        if (ii6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, j3f.d(24, 24.0f, i | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        wva wvaVar = new wva(context);
        this.b = wvaVar;
        wvaVar.setWidthWrapContent(true);
        gzb.W(wvaVar, eyb.d5, aybVar);
        wvaVar.setTextSize(14);
        boolean z = ii6.a0;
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
        addView(wvaVar, j3f.d(-2, -2.0f, i4, f, 0.0f, f2, 0.0f));
        wva wvaVar2 = new wva(context);
        this.d = wvaVar2;
        wvaVar2.setTextColor(-1);
        wvaVar2.setWidthWrapContent(true);
        wvaVar2.setTypeface(bm.o());
        wvaVar2.setTextSize(14);
        sp0 sp0Var = new sp0(this, context, aybVar);
        this.c = sp0Var;
        sp0Var.setWillNotDraw(false);
        sp0Var.addView(wvaVar2, j3f.e(-2, -2, 17));
        addView(sp0Var, j3f.c(-1.0f, -1));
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

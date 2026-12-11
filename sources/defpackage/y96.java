package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class y96 extends FrameLayout {
    public final ImageView a;
    public final kua b;
    public final sp0 c;
    public final kua d;
    public x96 e;
    public w96 f;

    public y96(da6 da6Var, Context context, ewb ewbVar) {
        super(context);
        int i;
        float f;
        float f2;
        int i2 = da6.N2;
        int i3 = da6Var.s0;
        setPadding(i3, 0, i3, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        hxb.s(imageView, jwb.Ak, ewbVar, PorterDuff.Mode.SRC_IN);
        if (jh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, b1f.d(24, 24.0f, i | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        kua kuaVar = new kua(context);
        this.b = kuaVar;
        kuaVar.setWidthWrapContent(true);
        hxb.W(kuaVar, jwb.j5, ewbVar);
        kuaVar.setTextSize(14);
        boolean z = jh6.a0;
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
        addView(kuaVar, b1f.d(-2, -2.0f, i4, f, 0.0f, f2, 0.0f));
        kua kuaVar2 = new kua(context);
        this.d = kuaVar2;
        kuaVar2.setTextColor(-1);
        kuaVar2.setWidthWrapContent(true);
        kuaVar2.setTypeface(am.o());
        kuaVar2.setTextSize(14);
        sp0 sp0Var = new sp0(this, context, ewbVar);
        this.c = sp0Var;
        sp0Var.setWillNotDraw(false);
        sp0Var.addView(kuaVar2, b1f.e(-2, -2, 17));
        addView(sp0Var, b1f.c(-1.0f, -1));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        if (this.f != null) {
            f = 49.0f;
        } else {
            f = 36.0f;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(f), 1073741824));
    }
}

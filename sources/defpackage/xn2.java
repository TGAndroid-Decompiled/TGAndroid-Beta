package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
public final class xn2 extends FrameLayout {
    public final jo a;
    public final View b;
    public final rxb c;

    public xn2(Context context, rxb rxbVar) {
        super(context);
        int i;
        this.c = rxbVar;
        jo joVar = new jo(context, false, false, false);
        this.a = joVar;
        int i2 = vxb.A6;
        xyb.U(joVar, i2, rxbVar);
        joVar.setTextSize(bm.M(14.0f));
        if (fi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        joVar.setGravity(i);
        joVar.setImportantForAccessibility(2);
        joVar.setOnWidthUpdatedListener(new pe2(this, (byte) 9));
        addView(joVar, x2f.i(-2.0f, -2.0f, 8388627, 21.0f, 0.0f, 38.0f, 3.0f));
        View view = new View(context);
        this.b = view;
        Drawable mutate = getContext().getResources().getDrawable(2131230874).mutate();
        xyb.x(this, mutate, i2, rxbVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        addView(view, x2f.i(14.0f, 14.0f, 8388627, 21.0f, 1.0f, 0.0f, 3.0f));
    }

    public final void a() {
        float c = this.a.getDrawable().c() + bm.M(1.0f);
        boolean z = fi6.a0;
        View view = this.b;
        if (z) {
            view.setTranslationX(-c);
        } else {
            view.setTranslationX(c);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(46.0f), 1073741824));
        a();
    }

    public void setColor(int i) {
        rxb rxbVar = this.c;
        int u0 = vxb.u0(i, rxbVar);
        xyb.U(this.a, i, rxbVar);
        this.b.getBackground().setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
    }
}

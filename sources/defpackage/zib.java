package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_stories;
public final class zib extends FrameLayout {
    public final TL_stories.MediaArea a;
    public final hk6 b;

    public zib(Context context, hk6 hk6Var, TL_stories.MediaArea mediaArea) {
        super(context);
        this.a = mediaArea;
        this.b = hk6Var;
        addView(hk6Var);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        hk6 hk6Var = this.b;
        hk6Var.measure(i, i2);
        int measuredWidth = (hk6Var.getMeasuredWidth() - hk6Var.getPaddingLeft()) - hk6Var.getPaddingRight();
        int measuredHeight = (hk6Var.getMeasuredHeight() - hk6Var.getPaddingTop()) - hk6Var.getPaddingBottom();
        float f = measuredWidth;
        float f2 = f / 2.0f;
        hk6Var.setPivotX(hk6Var.getPaddingLeft() + f2);
        float f3 = measuredHeight;
        float f4 = f3 / 2.0f;
        hk6Var.setPivotY(hk6Var.getPaddingTop() + f4);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        float f5 = size;
        float f6 = size2;
        float min = Math.min(f5 / f, f6 / f3);
        hk6Var.setTranslationX((f5 / 2.0f) - (f2 + hk6Var.getPaddingLeft()));
        hk6Var.setTranslationY((f6 / 2.0f) - (f4 + hk6Var.getPaddingTop()));
        hk6Var.setScaleX(min);
        hk6Var.setScaleY(min);
    }
}

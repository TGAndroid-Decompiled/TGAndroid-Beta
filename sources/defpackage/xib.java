package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_stories;
public final class xib extends FrameLayout {
    public final TL_stories.MediaArea a;
    public final fk6 b;

    public xib(Context context, fk6 fk6Var, TL_stories.MediaArea mediaArea) {
        super(context);
        this.a = mediaArea;
        this.b = fk6Var;
        addView(fk6Var);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        fk6 fk6Var = this.b;
        fk6Var.measure(i, i2);
        int measuredWidth = (fk6Var.getMeasuredWidth() - fk6Var.getPaddingLeft()) - fk6Var.getPaddingRight();
        int measuredHeight = (fk6Var.getMeasuredHeight() - fk6Var.getPaddingTop()) - fk6Var.getPaddingBottom();
        float f = measuredWidth;
        float f2 = f / 2.0f;
        fk6Var.setPivotX(fk6Var.getPaddingLeft() + f2);
        float f3 = measuredHeight;
        float f4 = f3 / 2.0f;
        fk6Var.setPivotY(fk6Var.getPaddingTop() + f4);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        float f5 = size;
        float f6 = size2;
        float min = Math.min(f5 / f, f6 / f3);
        fk6Var.setTranslationX((f5 / 2.0f) - (f2 + fk6Var.getPaddingLeft()));
        fk6Var.setTranslationY((f6 / 2.0f) - (f4 + fk6Var.getPaddingTop()));
        fk6Var.setScaleX(min);
        fk6Var.setScaleY(min);
    }
}

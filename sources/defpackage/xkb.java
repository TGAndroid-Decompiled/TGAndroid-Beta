package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_stories;
public final class xkb extends FrameLayout {
    public final TL_stories.MediaArea a;
    public final tk6 b;

    public xkb(Context context, tk6 tk6Var, TL_stories.MediaArea mediaArea) {
        super(context);
        this.a = mediaArea;
        this.b = tk6Var;
        addView(tk6Var);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        tk6 tk6Var = this.b;
        tk6Var.measure(i, i2);
        int measuredWidth = (tk6Var.getMeasuredWidth() - tk6Var.getPaddingLeft()) - tk6Var.getPaddingRight();
        int measuredHeight = (tk6Var.getMeasuredHeight() - tk6Var.getPaddingTop()) - tk6Var.getPaddingBottom();
        float f = measuredWidth;
        float f2 = f / 2.0f;
        tk6Var.setPivotX(tk6Var.getPaddingLeft() + f2);
        float f3 = measuredHeight;
        float f4 = f3 / 2.0f;
        tk6Var.setPivotY(tk6Var.getPaddingTop() + f4);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        float f5 = size;
        float f6 = size2;
        float min = Math.min(f5 / f, f6 / f3);
        tk6Var.setTranslationX((f5 / 2.0f) - (f2 + tk6Var.getPaddingLeft()));
        tk6Var.setTranslationY((f6 / 2.0f) - (f4 + tk6Var.getPaddingTop()));
        tk6Var.setScaleX(min);
        tk6Var.setScaleY(min);
    }
}

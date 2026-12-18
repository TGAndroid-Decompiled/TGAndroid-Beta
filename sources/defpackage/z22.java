package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class z22 extends FrameLayout {
    private final Path a;
    public final re3 b;
    public int c;
    public final d42 d;

    public z22(d42 d42Var, Context context) {
        super(context);
        this.d = d42Var;
        this.a = new Path();
        this.b = new re3((byte) 12);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        d42 d42Var = this.d;
        hn0 hn0Var = d42Var.N1;
        if (hn0Var != null) {
            hn0Var.setBounds(0, (int) d42Var.c3, getMeasuredWidth(), getMeasuredHeight());
            hn0Var.draw(canvas);
        }
        float M = cm.M(20.0f);
        int M2 = cm.M(7.0f);
        int M3 = cm.M(7.0f);
        RectF rectF = cm.P;
        float f = M2;
        rectF.set(getPaddingLeft(), f, getWidth() - getPaddingRight(), getHeight() - M3);
        this.a.rewind();
        this.a.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.a);
        canvas.saveLayerAlpha(rectF, 255, 31);
        super.dispatchDraw(canvas);
        rectF.set(getPaddingLeft(), f, getWidth() - getPaddingRight(), cm.M(6.0f) + M2);
        re3 re3Var = this.b;
        re3Var.n(canvas, rectF, 1, 1.0f);
        rectF.set(getPaddingLeft(), (getHeight() - M3) - cm.M(6.0f), getWidth() - getPaddingRight(), getHeight() - M3);
        re3Var.n(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.c;
        ImageView imageView = this.d.F0;
        int top = i5 - imageView.getTop();
        super.onLayout(z, i, i2, i3, i4);
        this.c = getHeight();
        if (imageView.getVisibility() == 0 && getHeight() - imageView.getTop() != top) {
            imageView.setTranslationY(imageView.getTranslationY() + ((getHeight() - imageView.getTop()) - top));
            imageView.animate().translationY(0.0f).setDuration(320L).setInterpolator(i83.h).start();
        }
    }
}

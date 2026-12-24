package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class w32 extends FrameLayout {
    private final Path a;
    public final b73 b;
    public int c;
    public final a52 d;

    public w32(a52 a52Var, Context context) {
        super(context);
        this.d = a52Var;
        this.a = new Path();
        this.b = new b73((byte) 13);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        a52 a52Var = this.d;
        io0 io0Var = a52Var.N1;
        if (io0Var != null) {
            io0Var.setBounds(0, (int) a52Var.c3, getMeasuredWidth(), getMeasuredHeight());
            io0Var.draw(canvas);
        }
        float M = cn.M(20.0f);
        int M2 = cn.M(7.0f);
        int M3 = cn.M(7.0f);
        RectF rectF = cn.P;
        float f = M2;
        rectF.set(getPaddingLeft(), f, getWidth() - getPaddingRight(), getHeight() - M3);
        this.a.rewind();
        this.a.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.a);
        canvas.saveLayerAlpha(rectF, 255, 31);
        super.dispatchDraw(canvas);
        rectF.set(getPaddingLeft(), f, getWidth() - getPaddingRight(), cn.M(6.0f) + M2);
        b73 b73Var = this.b;
        b73Var.l(canvas, rectF, 1, 1.0f);
        rectF.set(getPaddingLeft(), (getHeight() - M3) - cn.M(6.0f), getWidth() - getPaddingRight(), getHeight() - M3);
        b73Var.l(canvas, rectF, 3, 1.0f);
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
            imageView.animate().translationY(0.0f).setDuration(320L).setInterpolator(m93.h).start();
        }
    }
}

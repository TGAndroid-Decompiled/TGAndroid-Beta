package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class x12 extends FrameLayout {
    private final Path a;
    public final wo3 b;
    public int c;
    public final b32 d;

    public x12(b32 b32Var, Context context) {
        super(context);
        this.d = b32Var;
        this.a = new Path();
        this.b = new wo3((byte) 8);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        b32 b32Var = this.d;
        rm0 rm0Var = b32Var.K1;
        if (rm0Var != null) {
            rm0Var.setBounds(0, (int) b32Var.Z2, getMeasuredWidth(), getMeasuredHeight());
            rm0Var.draw(canvas);
        }
        float M = am.M(20.0f);
        int M2 = am.M(7.0f);
        int M3 = am.M(7.0f);
        RectF rectF = am.P;
        float f = M2;
        rectF.set(getPaddingLeft(), f, getWidth() - getPaddingRight(), getHeight() - M3);
        this.a.rewind();
        this.a.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.a);
        canvas.saveLayerAlpha(rectF, 255, 31);
        super.dispatchDraw(canvas);
        rectF.set(getPaddingLeft(), f, getWidth() - getPaddingRight(), am.M(6.0f) + M2);
        wo3 wo3Var = this.b;
        wo3Var.r(canvas, rectF, 1, 1.0f);
        rectF.set(getPaddingLeft(), (getHeight() - M3) - am.M(6.0f), getWidth() - getPaddingRight(), getHeight() - M3);
        wo3Var.r(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.c;
        ImageView imageView = this.d.C0;
        int top = i5 - imageView.getTop();
        super.onLayout(z, i, i2, i3, i4);
        this.c = getHeight();
        if (imageView.getVisibility() == 0 && getHeight() - imageView.getTop() != top) {
            imageView.setTranslationY(imageView.getTranslationY() + ((getHeight() - imageView.getTop()) - top));
            imageView.animate().translationY(0.0f).setDuration(320L).setInterpolator(r63.h).start();
        }
    }
}

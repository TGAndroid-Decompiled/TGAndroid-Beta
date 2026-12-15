package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import android.widget.FrameLayout;
public final class yzb extends FrameLayout {
    public LinearGradient a;
    public int b;
    public final Paint c;
    public final Paint d;
    public final aia e;
    public final boolean f;
    public final a1c h;

    public yzb(a1c a1cVar, Context context, boolean z) {
        super(context);
        this.h = a1cVar;
        this.f = z;
        Paint paint = new Paint(3);
        this.c = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        Paint paint2 = new Paint(3);
        this.d = paint2;
        ColorMatrix colorMatrix = new ColorMatrix();
        bm.i(colorMatrix, 0.4f);
        bm.o2(colorMatrix, 0.65f);
        paint2.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        this.e = new aia(a1cVar.a);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.f) {
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
            a1c a1cVar = this.h;
            q0c q0cVar = a1cVar.z0;
            aia aiaVar = this.e;
            gyb.G1(this, q0cVar, aiaVar);
            q0c q0cVar2 = a1cVar.z0;
            float f = 1.0f;
            if (q0cVar2 != null && (q0cVar2.getBackground() instanceof ao7) && a1cVar.n1 < 0.0f) {
                f = 0.33f;
            }
            Paint paint = this.d;
            aiaVar.a(paint, f);
            canvas2.drawRect(rectF, paint);
            if (a1cVar.O1) {
                float f2 = a1cVar.p1;
                if (f2 > 0.0f) {
                    canvas2.drawColor(hp2.o(-16777216, (int) (f2 * 255.0f * a1cVar.q1)));
                }
            }
            canvas2.save();
            LinearGradient linearGradient = this.a;
            Paint paint2 = this.c;
            if (linearGradient == null || this.b != getHeight()) {
                int height = getHeight();
                this.b = height;
                LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, height, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                this.a = linearGradient2;
                paint2.setShader(linearGradient2);
            }
            canvas2.drawRect(rectF, paint2);
            canvas2.restore();
            canvas2.restore();
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getMeasuredWidth() > bm.M(420.0f)) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(bm.M(420.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getMeasuredHeight(), 1073741824));
            }
        }
    }
}

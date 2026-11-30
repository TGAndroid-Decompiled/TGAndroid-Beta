package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;
public final class y33 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final z33 d;

    public y33(z33 z33Var, Context context) {
        super(context);
        this.d = z33Var;
        this.a = new Paint(1);
        this.b = new Path();
        this.c = new RectF();
    }

    private float getContainerHeight() {
        int i;
        boolean z = getContext() instanceof BubbleActivity;
        r33 r33Var = this.d.h;
        float f = r33Var.F;
        if (!z) {
            i = gl.m;
        } else {
            i = 0;
        }
        float f2 = f + i;
        return ((getHeight() - f2) - r33Var.E) - gl.M(32.0f);
    }

    private float getContainerWidth() {
        return getWidth() - gl.M(32.0f);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int currentWidth;
        int currentHeight;
        float S1;
        float S12;
        boolean z;
        jp6 jp6Var;
        float f;
        float f2;
        vb8 vb8Var;
        float f3;
        float f4;
        z33 z33Var = this.d;
        r33 r33Var = z33Var.h;
        int[] iArr = z33Var.y;
        ydb ydbVar = z33Var.a;
        if (z33Var.b == null) {
            return;
        }
        canvas.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (z33Var.s * 255.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (z33Var.s < 1.0f) {
            this.b.rewind();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, ydbVar.getWidth(), ydbVar.getHeight());
            int[] iArr2 = z33Var.x;
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = gl.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            gl.W1(z33Var.s, rectF, rectF2, rectF);
            float V1 = gl.V1(z33Var.s, gl.M(12.0f), 0);
            this.b.addRoundRect(rectF, V1, V1, Path.Direction.CW);
            canvas.clipPath(this.b);
        }
        float f5 = z33Var.s;
        float f6 = 1.0f - f5;
        int[] iArr3 = z33Var.w;
        canvas.translate((-iArr3[0]) * f6, (-iArr3[1]) * f6);
        int i2 = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
        if (i2 > 0) {
            if (z33Var.F) {
                z33Var.b.getLocationOnScreen(iArr);
            }
            canvas.translate(iArr[0] * f6, iArr[1] * f6);
            jp6 jp6Var2 = z33Var.b.J0;
            if (jp6Var2 != null) {
                f4 = jp6Var2.e;
                f3 = jp6Var2.f;
            } else {
                f3 = 1.0f;
                f4 = 1.0f;
            }
            float S13 = gl.S1(1.0f, (z33Var.b.getScaleX() * (vb8Var.getWidth() / f4)) / ydbVar.getWidth(), f6);
            canvas.scale(S13, S13);
            canvas.rotate(z33Var.b.getRotation() * f6);
            canvas.translate(((z33Var.b.getContentWidth() * f4) / 2.0f) * f6, ((z33Var.b.getContentHeight() * f3) / 2.0f) * f6);
        }
        boolean z2 = getContext() instanceof BubbleActivity;
        float f7 = r33Var.F;
        if (!z2) {
            i = gl.m;
        } else {
            i = 0;
        }
        canvas.translate(((getContainerWidth() / 2.0f) + gl.M(16.0f)) * f5, (((getContainerHeight() + gl.M(32.0f)) / 2.0f) + f7 + i) * f5);
        if (i2 > 0) {
            float contentWidth = z33Var.b.getContentWidth();
            float contentHeight = z33Var.b.getContentHeight();
            jp6 jp6Var3 = z33Var.b.J0;
            if (jp6Var3 != null) {
                f2 = jp6Var3.e;
                f = jp6Var3.f;
            } else {
                f = 1.0f;
                f2 = 1.0f;
            }
            float S14 = (gl.S1(1.0f, f2, f6) * contentWidth) / 2.0f;
            float S15 = (gl.S1(1.0f, f, f6) * contentHeight) / 2.0f;
            float S16 = gl.S1(1.0f, 4.0f, f5);
            canvas.clipRect((-S14) * S16, (-S15) * S16, S14 * S16, S15 * S16);
        }
        currentWidth = z33Var.getCurrentWidth();
        d43 d43Var = z33Var.E;
        currentHeight = z33Var.getCurrentHeight();
        int i3 = d43Var.i;
        if (i3 == 90 || i3 == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float A = me4.A(d43Var.l, 1.0f, f6, 1.0f);
        float f8 = currentWidth;
        float containerWidth = getContainerWidth() / f8;
        float f9 = currentHeight;
        if (containerWidth * f9 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f9;
        }
        canvas.translate(d43Var.d * 1.0f, d43Var.e * 1.0f);
        float f10 = (d43Var.f / A) * containerWidth;
        vb8 vb8Var2 = z33Var.b;
        if (vb8Var2 != null && (jp6Var = vb8Var2.J0) != null) {
            S1 = gl.S1(jp6Var.c, f10, f5);
        } else {
            S1 = gl.S1(1.0f, f10, f5);
        }
        canvas.scale(S1, S1);
        canvas.translate(d43Var.b * f8 * 1.0f, d43Var.c * f9 * 1.0f);
        float e = z33Var.d.e(false, i3) + z33Var.b.getOrientation() + d43Var.g;
        jp6 jp6Var4 = z33Var.b.J0;
        if (jp6Var4 == null) {
            S12 = gl.S1(0.0f, e, z33Var.s);
        } else {
            S12 = gl.S1(jp6Var4.d + jp6Var4.k, e, z33Var.s);
        }
        canvas.rotate(S12);
        canvas.rotate(z33Var.b.getOrientation());
        lm lmVar = z33Var.c;
        if (z33Var.F) {
            jp6 jp6Var5 = z33Var.b.J0;
            if (jp6Var5 != null && jp6Var5.l) {
                z = true;
            }
            z = false;
        } else {
            i43 i43Var = r33Var.M;
            if (i43Var != null) {
                z = i43Var.j;
            }
            z = false;
        }
        canvas.scale(gl.S1(1.0f, -1.0f, lmVar.d(z)), 1.0f);
        canvas.translate((-z33Var.b.getContentWidth()) / 2.0f, (-z33Var.b.getContentHeight()) / 2.0f);
        vb8 vb8Var3 = z33Var.b;
        Paint paint2 = vb8Var3.H0;
        Bitmap bitmap = vb8Var3.C0;
        if (bitmap != null) {
            paint2.setAlpha(255);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
        }
        canvas.restore();
    }
}

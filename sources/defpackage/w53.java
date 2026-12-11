package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;
public final class w53 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final x53 d;

    public w53(x53 x53Var, Context context) {
        super(context);
        this.d = x53Var;
        this.a = new Paint(1);
        this.b = new Path();
        this.c = new RectF();
    }

    private float getContainerHeight() {
        int i;
        boolean z = getContext() instanceof BubbleActivity;
        p53 p53Var = this.d.h;
        float f = p53Var.F;
        if (!z) {
            i = am.m;
        } else {
            i = 0;
        }
        float f2 = f + i;
        return ((getHeight() - f2) - p53Var.E) - am.M(32.0f);
    }

    private float getContainerWidth() {
        return getWidth() - am.M(32.0f);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int currentWidth;
        int currentHeight;
        float U1;
        float U12;
        boolean z;
        nt6 nt6Var;
        float f;
        float f2;
        hh8 hh8Var;
        float f3;
        float f4;
        x53 x53Var = this.d;
        p53 p53Var = x53Var.h;
        int[] iArr = x53Var.y;
        qjb qjbVar = x53Var.a;
        if (x53Var.b == null) {
            return;
        }
        canvas.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (x53Var.s * 255.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (x53Var.s < 1.0f) {
            this.b.rewind();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, qjbVar.getWidth(), qjbVar.getHeight());
            int[] iArr2 = x53Var.x;
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = am.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            am.Y1(x53Var.s, rectF, rectF2, rectF);
            float X1 = am.X1(x53Var.s, am.M(12.0f), 0);
            this.b.addRoundRect(rectF, X1, X1, Path.Direction.CW);
            canvas.clipPath(this.b);
        }
        float f5 = x53Var.s;
        float f6 = 1.0f - f5;
        int[] iArr3 = x53Var.w;
        canvas.translate((-iArr3[0]) * f6, (-iArr3[1]) * f6);
        int i2 = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
        if (i2 > 0) {
            if (x53Var.F) {
                x53Var.b.getLocationOnScreen(iArr);
            }
            canvas.translate(iArr[0] * f6, iArr[1] * f6);
            nt6 nt6Var2 = x53Var.b.J0;
            if (nt6Var2 != null) {
                f4 = nt6Var2.e;
                f3 = nt6Var2.f;
            } else {
                f3 = 1.0f;
                f4 = 1.0f;
            }
            float U13 = am.U1(1.0f, (x53Var.b.getScaleX() * (hh8Var.getWidth() / f4)) / qjbVar.getWidth(), f6);
            canvas.scale(U13, U13);
            canvas.rotate(x53Var.b.getRotation() * f6);
            canvas.translate(((x53Var.b.getContentWidth() * f4) / 2.0f) * f6, ((x53Var.b.getContentHeight() * f3) / 2.0f) * f6);
        }
        boolean z2 = getContext() instanceof BubbleActivity;
        float f7 = p53Var.F;
        if (!z2) {
            i = am.m;
        } else {
            i = 0;
        }
        canvas.translate(((getContainerWidth() / 2.0f) + am.M(16.0f)) * f5, (((getContainerHeight() + am.M(32.0f)) / 2.0f) + f7 + i) * f5);
        if (i2 > 0) {
            float contentWidth = x53Var.b.getContentWidth();
            float contentHeight = x53Var.b.getContentHeight();
            nt6 nt6Var3 = x53Var.b.J0;
            if (nt6Var3 != null) {
                f2 = nt6Var3.e;
                f = nt6Var3.f;
            } else {
                f = 1.0f;
                f2 = 1.0f;
            }
            float U14 = (am.U1(1.0f, f2, f6) * contentWidth) / 2.0f;
            float U15 = (am.U1(1.0f, f, f6) * contentHeight) / 2.0f;
            float U16 = am.U1(1.0f, 4.0f, f5);
            canvas.clipRect((-U14) * U16, (-U15) * U16, U14 * U16, U15 * U16);
        }
        currentWidth = x53Var.getCurrentWidth();
        b63 b63Var = x53Var.E;
        currentHeight = x53Var.getCurrentHeight();
        int i3 = b63Var.i;
        if (i3 == 90 || i3 == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float A = ah4.A(b63Var.l, 1.0f, f6, 1.0f);
        float f8 = currentWidth;
        float containerWidth = getContainerWidth() / f8;
        float f9 = currentHeight;
        if (containerWidth * f9 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f9;
        }
        canvas.translate(b63Var.d * 1.0f, b63Var.e * 1.0f);
        float f10 = (b63Var.f / A) * containerWidth;
        hh8 hh8Var2 = x53Var.b;
        if (hh8Var2 != null && (nt6Var = hh8Var2.J0) != null) {
            U1 = am.U1(nt6Var.c, f10, f5);
        } else {
            U1 = am.U1(1.0f, f10, f5);
        }
        canvas.scale(U1, U1);
        canvas.translate(b63Var.b * f8 * 1.0f, b63Var.c * f9 * 1.0f);
        float e = x53Var.d.e(false, i3) + x53Var.b.getOrientation() + b63Var.g;
        nt6 nt6Var4 = x53Var.b.J0;
        if (nt6Var4 == null) {
            U12 = am.U1(0.0f, e, x53Var.s);
        } else {
            U12 = am.U1(nt6Var4.d + nt6Var4.k, e, x53Var.s);
        }
        canvas.rotate(U12);
        canvas.rotate(x53Var.b.getOrientation());
        fn fnVar = x53Var.c;
        if (x53Var.F) {
            nt6 nt6Var5 = x53Var.b.J0;
            if (nt6Var5 != null && nt6Var5.l) {
                z = true;
            }
            z = false;
        } else {
            g63 g63Var = p53Var.M;
            if (g63Var != null) {
                z = g63Var.j;
            }
            z = false;
        }
        canvas.scale(am.U1(1.0f, -1.0f, fnVar.d(z)), 1.0f);
        canvas.translate((-x53Var.b.getContentWidth()) / 2.0f, (-x53Var.b.getContentHeight()) / 2.0f);
        hh8 hh8Var3 = x53Var.b;
        Paint paint2 = hh8Var3.H0;
        Bitmap bitmap = hh8Var3.C0;
        if (bitmap != null) {
            paint2.setAlpha(255);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
        }
        canvas.restore();
    }
}

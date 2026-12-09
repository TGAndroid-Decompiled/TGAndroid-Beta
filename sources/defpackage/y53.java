package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;
public final class y53 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final z53 d;

    public y53(z53 z53Var, Context context) {
        super(context);
        this.d = z53Var;
        this.a = new Paint(1);
        this.b = new Path();
        this.c = new RectF();
    }

    private float getContainerHeight() {
        int i;
        boolean z = getContext() instanceof BubbleActivity;
        r53 r53Var = this.d.h;
        float f = r53Var.F;
        if (!z) {
            i = bm.m;
        } else {
            i = 0;
        }
        float f2 = f + i;
        return ((getHeight() - f2) - r53Var.E) - bm.M(32.0f);
    }

    private float getContainerWidth() {
        return getWidth() - bm.M(32.0f);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int currentWidth;
        int currentHeight;
        float U1;
        float U12;
        boolean z;
        zt6 zt6Var;
        float f;
        float f2;
        qh8 qh8Var;
        float f3;
        float f4;
        z53 z53Var = this.d;
        r53 r53Var = z53Var.h;
        int[] iArr = z53Var.y;
        vjb vjbVar = z53Var.a;
        if (z53Var.b == null) {
            return;
        }
        canvas.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (z53Var.s * 255.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (z53Var.s < 1.0f) {
            this.b.rewind();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, vjbVar.getWidth(), vjbVar.getHeight());
            int[] iArr2 = z53Var.x;
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = bm.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            bm.Y1(z53Var.s, rectF, rectF2, rectF);
            float X1 = bm.X1(z53Var.s, bm.M(12.0f), 0);
            this.b.addRoundRect(rectF, X1, X1, Path.Direction.CW);
            canvas.clipPath(this.b);
        }
        float f5 = z53Var.s;
        float f6 = 1.0f - f5;
        int[] iArr3 = z53Var.w;
        canvas.translate((-iArr3[0]) * f6, (-iArr3[1]) * f6);
        int i2 = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
        if (i2 > 0) {
            if (z53Var.F) {
                z53Var.b.getLocationOnScreen(iArr);
            }
            canvas.translate(iArr[0] * f6, iArr[1] * f6);
            zt6 zt6Var2 = z53Var.b.J0;
            if (zt6Var2 != null) {
                f4 = zt6Var2.e;
                f3 = zt6Var2.f;
            } else {
                f3 = 1.0f;
                f4 = 1.0f;
            }
            float U13 = bm.U1(1.0f, (z53Var.b.getScaleX() * (qh8Var.getWidth() / f4)) / vjbVar.getWidth(), f6);
            canvas.scale(U13, U13);
            canvas.rotate(z53Var.b.getRotation() * f6);
            canvas.translate(((z53Var.b.getContentWidth() * f4) / 2.0f) * f6, ((z53Var.b.getContentHeight() * f3) / 2.0f) * f6);
        }
        boolean z2 = getContext() instanceof BubbleActivity;
        float f7 = r53Var.F;
        if (!z2) {
            i = bm.m;
        } else {
            i = 0;
        }
        canvas.translate(((getContainerWidth() / 2.0f) + bm.M(16.0f)) * f5, (((getContainerHeight() + bm.M(32.0f)) / 2.0f) + f7 + i) * f5);
        if (i2 > 0) {
            float contentWidth = z53Var.b.getContentWidth();
            float contentHeight = z53Var.b.getContentHeight();
            zt6 zt6Var3 = z53Var.b.J0;
            if (zt6Var3 != null) {
                f2 = zt6Var3.e;
                f = zt6Var3.f;
            } else {
                f = 1.0f;
                f2 = 1.0f;
            }
            float U14 = (bm.U1(1.0f, f2, f6) * contentWidth) / 2.0f;
            float U15 = (bm.U1(1.0f, f, f6) * contentHeight) / 2.0f;
            float U16 = bm.U1(1.0f, 4.0f, f5);
            canvas.clipRect((-U14) * U16, (-U15) * U16, U14 * U16, U15 * U16);
        }
        currentWidth = z53Var.getCurrentWidth();
        d63 d63Var = z53Var.E;
        currentHeight = z53Var.getCurrentHeight();
        int i3 = d63Var.i;
        if (i3 == 90 || i3 == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float A = bh4.A(d63Var.l, 1.0f, f6, 1.0f);
        float f8 = currentWidth;
        float containerWidth = getContainerWidth() / f8;
        float f9 = currentHeight;
        if (containerWidth * f9 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f9;
        }
        canvas.translate(d63Var.d * 1.0f, d63Var.e * 1.0f);
        float f10 = (d63Var.f / A) * containerWidth;
        qh8 qh8Var2 = z53Var.b;
        if (qh8Var2 != null && (zt6Var = qh8Var2.J0) != null) {
            U1 = bm.U1(zt6Var.c, f10, f5);
        } else {
            U1 = bm.U1(1.0f, f10, f5);
        }
        canvas.scale(U1, U1);
        canvas.translate(d63Var.b * f8 * 1.0f, d63Var.c * f9 * 1.0f);
        float e = z53Var.d.e(false, i3) + z53Var.b.getOrientation() + d63Var.g;
        zt6 zt6Var4 = z53Var.b.J0;
        if (zt6Var4 == null) {
            U12 = bm.U1(0.0f, e, z53Var.s);
        } else {
            U12 = bm.U1(zt6Var4.d + zt6Var4.k, e, z53Var.s);
        }
        canvas.rotate(U12);
        canvas.rotate(z53Var.b.getOrientation());
        gn gnVar = z53Var.c;
        if (z53Var.F) {
            zt6 zt6Var5 = z53Var.b.J0;
            if (zt6Var5 != null && zt6Var5.l) {
                z = true;
            }
            z = false;
        } else {
            i63 i63Var = r53Var.M;
            if (i63Var != null) {
                z = i63Var.j;
            }
            z = false;
        }
        canvas.scale(bm.U1(1.0f, -1.0f, gnVar.d(z)), 1.0f);
        canvas.translate((-z53Var.b.getContentWidth()) / 2.0f, (-z53Var.b.getContentHeight()) / 2.0f);
        qh8 qh8Var3 = z53Var.b;
        Paint paint2 = qh8Var3.H0;
        Bitmap bitmap = qh8Var3.C0;
        if (bitmap != null) {
            paint2.setAlpha(255);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
        }
        canvas.restore();
    }
}

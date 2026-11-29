package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;
public final class w43 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final x43 d;

    public w43(x43 x43Var, Context context) {
        super(context);
        this.d = x43Var;
        this.a = new Paint(1);
        this.b = new Path();
        this.c = new RectF();
    }

    private float getContainerHeight() {
        int i;
        boolean z = getContext() instanceof BubbleActivity;
        p43 p43Var = this.d.h;
        float f = p43Var.F;
        if (!z) {
            i = hm.m;
        } else {
            i = 0;
        }
        float f2 = f + i;
        return ((getHeight() - f2) - p43Var.E) - hm.L(32.0f);
    }

    private float getContainerWidth() {
        return getWidth() - hm.L(32.0f);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int currentWidth;
        int currentHeight;
        float R1;
        float R12;
        boolean z;
        dq6 dq6Var;
        float f;
        float f2;
        ec8 ec8Var;
        float f3;
        float f4;
        x43 x43Var = this.d;
        p43 p43Var = x43Var.h;
        int[] iArr = x43Var.y;
        heb hebVar = x43Var.a;
        if (x43Var.b == null) {
            return;
        }
        canvas.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (x43Var.s * 255.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (x43Var.s < 1.0f) {
            this.b.rewind();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, hebVar.getWidth(), hebVar.getHeight());
            int[] iArr2 = x43Var.x;
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = hm.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            hm.X1(rectF, rectF2, x43Var.s, rectF);
            float U1 = hm.U1(x43Var.s, hm.L(12.0f), 0);
            this.b.addRoundRect(rectF, U1, U1, Path.Direction.CW);
            canvas.clipPath(this.b);
        }
        float f5 = x43Var.s;
        float f6 = 1.0f - f5;
        int[] iArr3 = x43Var.w;
        canvas.translate((-iArr3[0]) * f6, (-iArr3[1]) * f6);
        int i2 = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
        if (i2 > 0) {
            if (x43Var.F) {
                x43Var.b.getLocationOnScreen(iArr);
            }
            canvas.translate(iArr[0] * f6, iArr[1] * f6);
            dq6 dq6Var2 = x43Var.b.J0;
            if (dq6Var2 != null) {
                f4 = dq6Var2.e;
                f3 = dq6Var2.f;
            } else {
                f3 = 1.0f;
                f4 = 1.0f;
            }
            float R13 = hm.R1(1.0f, (x43Var.b.getScaleX() * (ec8Var.getWidth() / f4)) / hebVar.getWidth(), f6);
            canvas.scale(R13, R13);
            canvas.rotate(x43Var.b.getRotation() * f6);
            canvas.translate(((x43Var.b.getContentWidth() * f4) / 2.0f) * f6, ((x43Var.b.getContentHeight() * f3) / 2.0f) * f6);
        }
        boolean z2 = getContext() instanceof BubbleActivity;
        float f7 = p43Var.F;
        if (!z2) {
            i = hm.m;
        } else {
            i = 0;
        }
        canvas.translate(((getContainerWidth() / 2.0f) + hm.L(16.0f)) * f5, (((getContainerHeight() + hm.L(32.0f)) / 2.0f) + f7 + i) * f5);
        if (i2 > 0) {
            float contentWidth = x43Var.b.getContentWidth();
            float contentHeight = x43Var.b.getContentHeight();
            dq6 dq6Var3 = x43Var.b.J0;
            if (dq6Var3 != null) {
                f2 = dq6Var3.e;
                f = dq6Var3.f;
            } else {
                f = 1.0f;
                f2 = 1.0f;
            }
            float R14 = (hm.R1(1.0f, f2, f6) * contentWidth) / 2.0f;
            float R15 = (hm.R1(1.0f, f, f6) * contentHeight) / 2.0f;
            float R16 = hm.R1(1.0f, 4.0f, f5);
            canvas.clipRect((-R14) * R16, (-R15) * R16, R14 * R16, R15 * R16);
        }
        currentWidth = x43Var.getCurrentWidth();
        b53 b53Var = x43Var.E;
        currentHeight = x43Var.getCurrentHeight();
        int i3 = b53Var.i;
        if (i3 == 90 || i3 == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float A = te4.A(b53Var.l, 1.0f, f6, 1.0f);
        float f8 = currentWidth;
        float containerWidth = getContainerWidth() / f8;
        float f9 = currentHeight;
        if (containerWidth * f9 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f9;
        }
        canvas.translate(b53Var.d * 1.0f, b53Var.e * 1.0f);
        float f10 = (b53Var.f / A) * containerWidth;
        ec8 ec8Var2 = x43Var.b;
        if (ec8Var2 != null && (dq6Var = ec8Var2.J0) != null) {
            R1 = hm.R1(dq6Var.c, f10, f5);
        } else {
            R1 = hm.R1(1.0f, f10, f5);
        }
        canvas.scale(R1, R1);
        canvas.translate(b53Var.b * f8 * 1.0f, b53Var.c * f9 * 1.0f);
        float e = x43Var.d.e(false, i3) + x43Var.b.getOrientation() + b53Var.g;
        dq6 dq6Var4 = x43Var.b.J0;
        if (dq6Var4 == null) {
            R12 = hm.R1(0.0f, e, x43Var.s);
        } else {
            R12 = hm.R1(dq6Var4.d + dq6Var4.k, e, x43Var.s);
        }
        canvas.rotate(R12);
        canvas.rotate(x43Var.b.getOrientation());
        mn mnVar = x43Var.c;
        if (x43Var.F) {
            dq6 dq6Var5 = x43Var.b.J0;
            if (dq6Var5 != null && dq6Var5.l) {
                z = true;
            }
            z = false;
        } else {
            g53 g53Var = p43Var.M;
            if (g53Var != null) {
                z = g53Var.j;
            }
            z = false;
        }
        canvas.scale(hm.R1(1.0f, -1.0f, mnVar.d(z)), 1.0f);
        canvas.translate((-x43Var.b.getContentWidth()) / 2.0f, (-x43Var.b.getContentHeight()) / 2.0f);
        ec8 ec8Var3 = x43Var.b;
        Paint paint2 = ec8Var3.H0;
        Bitmap bitmap = ec8Var3.C0;
        if (bitmap != null) {
            paint2.setAlpha(255);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
        }
        canvas.restore();
    }
}

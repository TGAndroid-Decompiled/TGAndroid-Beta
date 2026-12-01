package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
public final class xub extends FrameLayout {
    public final byte a;
    public final kr7 b;
    public final Object c;

    public xub(uvb uvbVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = uvbVar;
                super(context);
                this.c = new int[2];
                return;
            default:
                this.b = uvbVar;
                this.c = new Paint();
                return;
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 3:
                super.dispatchDraw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 3:
                dwc dwcVar = (dwc) this.b;
                if (view == dwcVar.A0 && dwcVar.G) {
                    int save = canvas.save();
                    canvas.concat(dwcVar.J);
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restoreToCount(save);
                    return drawChild;
                }
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final void invalidate() {
        switch (this.a) {
            case 1:
                super.invalidate();
                k7 k7Var = ((uvb) this.b).v0;
                if (k7Var != null) {
                    k7Var.invalidate();
                    return;
                }
                return;
            default:
                super.invalidate();
                return;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 3:
                super.onAttachedToWindow();
                getViewTreeObserver().addOnPreDrawListener((rs1) this.c);
                return;
            default:
                super.onAttachedToWindow();
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 3:
                getViewTreeObserver().removeOnPreDrawListener((rs1) this.c);
                super.onDetachedFromWindow();
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        Object obj = this.c;
        kr7 kr7Var = this.b;
        switch (b) {
            case 0:
                int intrinsicHeight = etb.i3.getIntrinsicHeight();
                etb.i3.setBounds(0, 0, getMeasuredWidth(), intrinsicHeight);
                etb.i3.draw(canvas);
                Paint paint = (Paint) obj;
                paint.setColor(((uvb) kr7Var).getThemedColor(etb.Je));
                canvas.drawRect(0.0f, intrinsicHeight, getMeasuredWidth(), getMeasuredHeight(), paint);
                return;
            case 1:
                int[] iArr = (int[]) obj;
                uvb uvbVar = (uvb) kr7Var;
                if (!gl.D) {
                    getLocationInWindow(iArr);
                    float translationY = uvbVar.u0.getTranslationY();
                    int i = iArr[1];
                    if (translationY != i) {
                        uvbVar.u0.setTranslationY(-i);
                        uvbVar.v0.invalidate();
                    }
                    if (SystemClock.elapsedRealtime() < uvbVar.R) {
                        invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                canvas.save();
                lqc lqcVar = ((mqc) kr7Var).b;
                canvas.scale(lqcVar.getScaleX(), lqcVar.getScaleY(), lqcVar.getPivotX() + lqcVar.getLeft(), lqcVar.getPivotY() + lqcVar.getTop());
                Drawable drawable = (Drawable) obj;
                drawable.setBounds(lqcVar.getLeft() - gl.M(2.0f), lqcVar.getTop() - gl.M(2.0f), gl.M(2.0f) + lqcVar.getRight(), gl.M(2.0f) + lqcVar.getBottom());
                drawable.draw(canvas);
                canvas.restore();
                super.onDraw(canvas);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    public xub(dwc dwcVar, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = dwcVar;
        this.c = new rs1(this, (byte) 8);
    }

    public xub(mqc mqcVar, Context context, Drawable drawable) {
        super(context);
        this.a = (byte) 2;
        this.b = mqcVar;
        this.c = drawable;
    }
}

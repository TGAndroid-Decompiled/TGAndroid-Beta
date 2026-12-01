package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
public final class vub extends FrameLayout {
    public final byte a;
    public final jr7 b;
    public final Object c;

    public vub(svb svbVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = svbVar;
                super(context);
                this.c = new int[2];
                return;
            default:
                this.b = svbVar;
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
                cwc cwcVar = (cwc) this.b;
                if (view == cwcVar.A0 && cwcVar.G) {
                    int save = canvas.save();
                    canvas.concat(cwcVar.J);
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
                k7 k7Var = ((svb) this.b).v0;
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
        jr7 jr7Var = this.b;
        switch (b) {
            case 0:
                int intrinsicHeight = ctb.i3.getIntrinsicHeight();
                ctb.i3.setBounds(0, 0, getMeasuredWidth(), intrinsicHeight);
                ctb.i3.draw(canvas);
                Paint paint = (Paint) obj;
                paint.setColor(((svb) jr7Var).getThemedColor(ctb.Je));
                canvas.drawRect(0.0f, intrinsicHeight, getMeasuredWidth(), getMeasuredHeight(), paint);
                return;
            case 1:
                int[] iArr = (int[]) obj;
                svb svbVar = (svb) jr7Var;
                if (!gl.D) {
                    getLocationInWindow(iArr);
                    float translationY = svbVar.u0.getTranslationY();
                    int i = iArr[1];
                    if (translationY != i) {
                        svbVar.u0.setTranslationY(-i);
                        svbVar.v0.invalidate();
                    }
                    if (SystemClock.elapsedRealtime() < svbVar.R) {
                        invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                canvas.save();
                iqc iqcVar = ((jqc) jr7Var).b;
                canvas.scale(iqcVar.getScaleX(), iqcVar.getScaleY(), iqcVar.getPivotX() + iqcVar.getLeft(), iqcVar.getPivotY() + iqcVar.getTop());
                Drawable drawable = (Drawable) obj;
                drawable.setBounds(iqcVar.getLeft() - gl.M(2.0f), iqcVar.getTop() - gl.M(2.0f), gl.M(2.0f) + iqcVar.getRight(), gl.M(2.0f) + iqcVar.getBottom());
                drawable.draw(canvas);
                canvas.restore();
                super.onDraw(canvas);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    public vub(cwc cwcVar, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = cwcVar;
        this.c = new rs1(this, (byte) 8);
    }

    public vub(jqc jqcVar, Context context, Drawable drawable) {
        super(context);
        this.a = (byte) 2;
        this.b = jqcVar;
        this.c = drawable;
    }
}

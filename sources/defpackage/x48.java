package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
public final class x48 extends FrameLayout {
    public final byte a;
    public final rkb b;

    public x48(rkb rkbVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = rkbVar;
                super(context);
                return;
            default:
                this.b = rkbVar;
                setWillNotDraw(false);
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                if (this.b.R1) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.onDraw(canvas);
                rkb rkbVar = this.b;
                Paint paint = rkbVar.S0;
                v38 v38Var = rkbVar.M0;
                paint.setAlpha((int) ((1.0f - rkbVar.U0) * v38Var.getAlpha() * 20.0f));
                RectF rectF = bm.P;
                v38Var.b(rectF);
                k58 k58Var = rkbVar.u0;
                int top = k58Var.getTop();
                float translationY = v38Var.getTranslationY() + k58Var.getTranslationY() + v38Var.getTop() + top;
                float f = rectF.left;
                h48 h48Var = rkbVar.N0;
                rectF.set(bm.U1(f, h48Var.getLeft(), rkbVar.U0), bm.U1(rectF.top + translationY, h48Var.getTop() - h48Var.getTranslationY(), rkbVar.U0), bm.U1(rectF.right, h48Var.getRight(), rkbVar.U0), bm.U1(translationY + rectF.bottom, h48Var.getBottom() - h48Var.getTranslationY(), rkbVar.U0));
                float M = bm.M(bm.X1(rkbVar.U0, 32, 16));
                Paint paint2 = rkbVar.T0;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * rkbVar.U0));
                canvas.drawRoundRect(rectF, M, M, paint2);
                paint2.setAlpha(alpha);
                canvas.drawRoundRect(rectF, M, M, paint);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                if (motionEvent.getActionMasked() == 0) {
                    rkb rkbVar = this.b;
                    if (rkbVar.V0) {
                        rkbVar.J0(false);
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            default:
                return false;
        }
    }
}

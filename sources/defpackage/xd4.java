package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.os.SystemClock;
import android.view.MotionEvent;
public final class xd4 extends od6 {
    public final ule P;
    public final int Q;
    public boolean R;
    public LinearGradient S;
    public int T;
    public Paint U;
    public final Matrix V;
    public float W;

    public xd4(int i, ule uleVar, Context context) {
        super(context, uleVar);
        this.V = new Matrix();
        this.P = uleVar;
        this.Q = i;
        ane.X(this, i, uleVar);
        setIncludeFontPadding(false);
        setGravity(8388627);
        setDisablePaddingsOffset(true);
    }

    public final void f() {
        int f;
        int i = (this.W > 0.0f ? 1 : (this.W == 0.0f ? 0 : -1));
        ule uleVar = this.P;
        int i2 = this.Q;
        if (i <= 0) {
            f = yle.u0(i2, uleVar);
        } else {
            f = so2.f(this.W, yle.u0(i2, uleVar), yle.u0(yle.D6, uleVar));
        }
        if (getCurrentTextColor() == f) {
            return;
        }
        setTextColor(f);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int scrollY;
        if (this.W > 0.0f) {
            f();
        }
        if (this.R) {
            int i = this.Q;
            ule uleVar = this.P;
            int u0 = yle.u0(i, uleVar);
            if (this.S == null || this.T != u0) {
                this.T = u0;
                this.S = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{u0, so2.f(0.75f, u0, yle.u0(yle.X5, uleVar)), u0}, (float[]) null, Shader.TileMode.CLAMP);
            }
            float M = nm.M(48.0f);
            float min = Math.min(1.0f, ((float) (SystemClock.uptimeMillis() % 1700)) / 1100.0f);
            Matrix matrix = this.V;
            matrix.setScale(M, 1.0f);
            matrix.postTranslate(mob.g(Math.max(1, getWidth()), M, min, -M), 0.0f);
            this.S.setLocalMatrix(matrix);
            if (this.U == null) {
                Paint paint = new Paint(1);
                this.U = paint;
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            }
            this.U.setShader(this.S);
            int scrollX = getScrollX();
            float f = scrollX;
            float scrollY2 = getScrollY();
            canvas.saveLayer(f, scrollY2, getWidth() + scrollX, getHeight() + scrollY, null);
            super.onDraw(canvas);
            canvas.save();
            canvas.translate(f, scrollY2);
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.U);
            canvas.restore();
            canvas.restore();
            postInvalidateOnAnimation();
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if ((getVisibility() != 0 || getAlpha() < 0.5f) && motionEvent.getAction() == 0) {
            return false;
        }
        if (motionEvent.getAction() == 0 && b((int) motionEvent.getX(), (int) motionEvent.getY()) != null && getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super.onTouchEvent(motionEvent);
    }
}

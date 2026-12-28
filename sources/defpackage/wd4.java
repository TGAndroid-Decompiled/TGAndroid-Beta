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
public final class wd4 extends kd6 {
    public final wie P;
    public final int Q;
    public boolean R;
    public LinearGradient S;
    public int T;
    public Paint U;
    public final Matrix V;
    public float W;

    public wd4(int i, wie wieVar, Context context) {
        super(context, wieVar);
        this.V = new Matrix();
        this.P = wieVar;
        this.Q = i;
        cke.X(this, i, wieVar);
        setIncludeFontPadding(false);
        setGravity(8388627);
        setDisablePaddingsOffset(true);
    }

    public final void f() {
        int f;
        int i = (this.W > 0.0f ? 1 : (this.W == 0.0f ? 0 : -1));
        wie wieVar = this.P;
        int i2 = this.Q;
        if (i <= 0) {
            f = aje.u0(i2, wieVar);
        } else {
            f = ro2.f(this.W, aje.u0(i2, wieVar), aje.u0(aje.D6, wieVar));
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
            wie wieVar = this.P;
            int u0 = aje.u0(i, wieVar);
            if (this.S == null || this.T != u0) {
                this.T = u0;
                this.S = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{u0, ro2.f(0.75f, u0, aje.u0(aje.X5, wieVar)), u0}, (float[]) null, Shader.TileMode.CLAMP);
            }
            float M = nm.M(48.0f);
            float min = Math.min(1.0f, ((float) (SystemClock.uptimeMillis() % 1700)) / 1100.0f);
            Matrix matrix = this.V;
            matrix.setScale(M, 1.0f);
            matrix.postTranslate(emb.g(Math.max(1, getWidth()), M, min, -M), 0.0f);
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

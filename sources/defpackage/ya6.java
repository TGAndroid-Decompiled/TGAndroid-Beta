package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
public abstract class ya6 extends tta {
    public final ab6 O0;
    public final Paint P0;
    public eb6 Q0;

    public ya6(Context context) {
        super(context);
        this.O0 = new ab6(this);
        this.P0 = new Paint(1);
    }

    private int getLinkColor() {
        return qo2.o(getTextColor(), (int) (Color.alpha(getTextColor()) * 0.1175f));
    }

    @Override
    public void onDraw(Canvas canvas) {
        if (isClickable()) {
            RectF rectF = ul.P;
            rectF.set(0.0f, 0.0f, getPaddingRight() + getTextWidth() + getPaddingLeft(), getHeight());
            int linkColor = getLinkColor();
            Paint paint = this.P0;
            paint.setColor(linkColor);
            canvas.drawRoundRect(rectF, ul.M(4.0f), ul.M(4.0f), paint);
        }
        super.onDraw(canvas);
        if (isClickable() && this.O0.g(canvas)) {
            invalidate();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isClickable()) {
            return super.onTouchEvent(motionEvent);
        }
        ab6 ab6Var = this.O0;
        if (ab6Var != null) {
            if (motionEvent.getAction() == 0) {
                eb6 eb6Var = new eb6(null, null, motionEvent.getX(), motionEvent.getY(), 0);
                eb6Var.d(getLinkColor());
                this.Q0 = eb6Var;
                ab6Var.a(eb6Var, null);
                ta6 b = this.Q0.b();
                b.e(null, 0, 0.0f, 0.0f);
                b.addRect(0.0f, 0.0f, getPaddingRight() + getTextWidth() + getPaddingLeft(), getHeight(), Path.Direction.CW);
                ul.f3(new j86(this, eb6Var, (byte) 4), ViewConfiguration.getLongPressTimeout());
                return true;
            } else if (motionEvent.getAction() == 1) {
                ab6Var.e(true);
                if (this.Q0 != null) {
                    performClick();
                }
                this.Q0 = null;
                return true;
            } else if (motionEvent.getAction() == 3) {
                ab6Var.e(true);
                this.Q0 = null;
                return true;
            }
        }
        if (this.Q0 == null && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }
}

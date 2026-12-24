package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class x64 extends FrameLayout {
    public boolean a;
    public final pr4 b;
    public boolean c;
    public float d;
    public float e;
    public boolean f;

    public x64(Context context, pr4 pr4Var) {
        super(context);
        this.b = pr4Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.a && (view instanceof te9)) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        if (view instanceof hyb) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), 0);
            return;
        }
        super.measureChildWithMargins(view, i, i2, i3, i4);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        e74 e74Var;
        pr4 pr4Var = this.b;
        switch (pr4Var.a) {
            case 11:
                e74Var = ((sm8) pr4Var.b).t0;
                break;
            default:
                e74Var = ((bnb) pr4Var.b).k0;
                break;
        }
        if (e74Var == null) {
            return false;
        }
        if (motionEvent.getPointerCount() == 1) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.c = false;
                e74Var.n = false;
                e74Var.r = false;
                this.d = motionEvent.getX();
                this.e = motionEvent.getY();
                this.f = false;
                return true;
            }
            if (!this.f && actionMasked == 2) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (this.c || s7f.a(x, y, this.d, this.e) > bm.e) {
                    this.c = true;
                    e74Var.n = true;
                    e74Var.e(x - this.d, y - this.e);
                    this.d = x;
                    this.e = y;
                    return true;
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                e74Var.n = false;
                e74Var.r = true;
                if (!this.c) {
                    switch (pr4Var.a) {
                        case 11:
                            ((sm8) pr4Var.b).o0(null, true);
                            break;
                        default:
                            bnb bnbVar = (bnb) pr4Var.b;
                            bnbVar.x0(null, true);
                            if (bnbVar.n0) {
                                xnb xnbVar = bnbVar.h2;
                                xnbVar.d1.f.l();
                                xnbVar.l0(-1, false, true);
                                bnbVar.n0 = false;
                            }
                            bnbVar.I0(false);
                            break;
                    }
                }
                invalidate();
                return false;
            }
            return true;
        }
        e74Var.n = false;
        e74Var.r = true;
        this.c = false;
        this.f = true;
        invalidate();
        return true;
    }
}

package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class x64 extends FrameLayout {
    public boolean a;
    public final ul4 b;
    public boolean c;
    public float d;
    public float e;
    public boolean f;

    public x64(Context context, ul4 ul4Var) {
        super(context);
        this.b = ul4Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.a && (view instanceof rc9)) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        if (view instanceof pvb) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), 0);
            return;
        }
        super.measureChildWithMargins(view, i, i2, i3, i4);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        e74 e74Var;
        ul4 ul4Var = this.b;
        switch (ul4Var.a) {
            case 13:
                e74Var = ((vk8) ul4Var.b).t0;
                break;
            default:
                e74Var = ((rkb) ul4Var.b).k0;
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
                if (this.c || b4f.a(x, y, this.d, this.e) > bm.e) {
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
                    switch (ul4Var.a) {
                        case 13:
                            ((vk8) ul4Var.b).n0(null, true);
                            break;
                        default:
                            rkb rkbVar = (rkb) ul4Var.b;
                            rkbVar.x0(null, true);
                            if (rkbVar.n0) {
                                nlb nlbVar = rkbVar.f2;
                                nlbVar.d1.f.l();
                                nlbVar.l0(-1, false, true);
                                rkbVar.n0 = false;
                            }
                            rkbVar.I0(false);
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

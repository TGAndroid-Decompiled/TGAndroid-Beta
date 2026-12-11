package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class xp8 extends FrameLayout {
    public final byte a;
    public final aq8 b;

    public xp8(aq8 aq8Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = aq8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        td2 td2Var;
        switch (this.a) {
            case 0:
                aq8 aq8Var = this.b;
                if (aq8Var.E > 0.0f && aq8Var.x != null) {
                    aq8Var.y.reset();
                    float width = getWidth() / aq8Var.s.getWidth();
                    aq8Var.y.postScale(width, width);
                    aq8Var.w.setLocalMatrix(aq8Var.y);
                    aq8Var.x.setAlpha((int) (aq8Var.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), aq8Var.x);
                } else {
                    canvas2 = canvas;
                }
                if (aq8Var.P && (td2Var = aq8Var.M) != null) {
                    td2Var.f6 = aq8Var.Q;
                    td2Var.invalidate();
                    aq8Var.P = false;
                }
                super.dispatchDraw(canvas2);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        switch (this.a) {
            case 0:
                if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                    this.b.b(true);
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 1:
                aq8 aq8Var = this.b;
                if (view != aq8Var.L && view != aq8Var.K) {
                    return super.drawChild(canvas, view, j);
                }
                canvas.save();
                canvas.clipRect(0.0f, am.U1(aq8Var.N, 0.0f, aq8Var.E), getWidth(), am.U1(aq8Var.O, getHeight(), aq8Var.E));
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                this.b.d();
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 2:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                aq8 aq8Var = this.b;
                aq8Var.e();
                for (int i3 = 0; i3 < getChildCount(); i3++) {
                    View childAt = getChildAt(i3);
                    ViewGroup viewGroup = aq8Var.U;
                    if (childAt == viewGroup) {
                        float f = aq8Var.V;
                        if (f > 0.0f) {
                            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(Math.min(size, (int) f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                        }
                    }
                    ViewGroup viewGroup2 = aq8Var.S;
                    if (childAt == viewGroup2) {
                        float f2 = aq8Var.T;
                        if (f2 > 0.0f) {
                            viewGroup2.measure(View.MeasureSpec.makeMeasureSpec(Math.min(size, (int) f2), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                        }
                    }
                    ec9 ec9Var = aq8Var.R;
                    if (childAt == ec9Var) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(ec9Var.getTotalWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                    }
                }
                setMeasuredDimension(size, size2);
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                super.onSizeChanged(i, i2, i3, i4);
                aq8 aq8Var = this.b;
                em0.d(aq8Var.G, aq8Var.c);
                aq8Var.H.d();
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }
}

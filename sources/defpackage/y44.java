package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import org.telegram.messenger.Utilities;
public final class y44 extends ImageView {
    public int a;
    public qm b;
    public boolean c;
    public bn d;
    public d44 e;
    public final vt5[] f;
    public float h;
    public ValueAnimator n;

    public y44(Context context) {
        super(context);
        this.f = new vt5[2];
        setScaleType(ImageView.ScaleType.CENTER);
        int i = eyb.c6;
        xv9 V = eyb.V(eyb.v0(null, i, false), bm.M(2.0f), bm.M(2.0f));
        czb M = gzb.M(i);
        setBackground(V);
        gzb.j(this, V, null, M, null);
    }

    public final void a(ny3 ny3Var, boolean z) {
        setImageDrawable(ny3Var);
        this.c = z;
    }

    public bn getSpan() {
        return this.d;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (isPressed()) {
            float f = this.h;
            if (f != 1.0f) {
                float min = (Math.min(40.0f, 1000.0f / bm.r) / 100.0f) + f;
                this.h = min;
                this.h = Utilities.i(min, 1.0f, 0.0f);
                invalidate();
            }
        }
        float f2 = ((1.0f - this.h) * 0.2f) + 0.8f;
        canvas.save();
        canvas.scale(f2, f2, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        super.onDraw(canvas);
        canvas.restore();
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.view.View");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i));
    }

    @Override
    public void setPressed(boolean z) {
        ValueAnimator valueAnimator;
        if (isPressed() != z) {
            super.setPressed(z);
            invalidate();
            if (z && (valueAnimator = this.n) != null) {
                valueAnimator.removeAllListeners();
                this.n.cancel();
            }
            if (!z) {
                float f = this.h;
                if (f != 0.0f) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                    this.n = ofFloat;
                    ofFloat.addUpdateListener(new h02(this, (byte) 26));
                    this.n.addListener(new zi2(this, (byte) 20));
                    o40.p(5.0f, this.n);
                    this.n.setDuration(350L);
                    this.n.start();
                }
            }
        }
    }

    public void setSpan(bn bnVar) {
        this.d = bnVar;
    }
}

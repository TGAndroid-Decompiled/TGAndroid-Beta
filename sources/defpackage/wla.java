package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class wla extends FrameLayout implements hqb {
    public tla[] a;
    public y57[] b;
    public int[] c;
    public ula d;
    public int e;
    public boolean f;
    public boolean h;
    public Paint n;
    public boolean r;
    public int s;

    public static int a(int i) {
        if (gl.P1()) {
            return (gl.M(490.0f) - (gl.M(2.0f) * (i - 1))) / i;
        }
        return (gl.q.x - (gl.M(2.0f) * (i - 1))) / i;
    }

    public final void b(int i, boolean z, boolean z2) {
        float f;
        tla tlaVar = this.a[i];
        FrameLayout frameLayout = tlaVar.f;
        xg2 xg2Var = tlaVar.e;
        if (xg2Var.getVisibility() != 0) {
            xg2Var.setVisibility(0);
        }
        xg2Var.a(z, true);
        AnimatorSet animatorSet = tlaVar.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            tlaVar.h = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        tlaVar.h = animatorSet2;
        float f2 = 0.81f;
        if (z) {
            f = 0.81f;
        } else {
            f = 1.0f;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(frameLayout, View.SCALE_X, f);
        if (!z) {
            f2 = 1.0f;
        }
        animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(frameLayout, View.SCALE_Y, f2));
        tlaVar.h.setDuration(200L);
        tlaVar.h.addListener(new zq9(tlaVar, (byte) 14));
        tlaVar.h.start();
    }

    public final void c(int i, int i2, y57 y57Var) {
        y57[] y57VarArr = this.b;
        y57VarArr[i] = y57Var;
        this.c[i] = i2;
        tla[] tlaVarArr = this.a;
        if (y57Var != null) {
            tlaVarArr[i].setVisibility(0);
            tlaVarArr[i].setMessageObject(y57Var);
            return;
        }
        tlaVarArr[i].clearAnimation();
        tlaVarArr[i].setVisibility(4);
        y57VarArr[i] = null;
    }

    public ula getDelegate() {
        return this.d;
    }

    @Override
    public final void invalidate() {
        for (int i = 0; i < 6; i++) {
            this.a[i].invalidate();
        }
        super.invalidate();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int a;
        int M;
        View[] viewArr = this.a;
        if (this.r) {
            a = (View.MeasureSpec.getSize(i) - (gl.M(2.0f) * (this.e - 1))) / this.e;
        } else {
            a = a(this.e);
        }
        this.h = true;
        int i3 = 0;
        for (int i4 = 0; i4 < this.e; i4++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i4].getLayoutParams();
            if (this.f) {
                M = 0;
            } else {
                M = gl.M(2.0f);
            }
            layoutParams.topMargin = M;
            layoutParams.leftMargin = (gl.M(2.0f) + a) * i4;
            if (i4 == this.e - 1) {
                if (gl.P1()) {
                    layoutParams.width = gl.M(490.0f) - ((gl.M(2.0f) + a) * (this.e - 1));
                } else {
                    layoutParams.width = gl.q.x - ((gl.M(2.0f) + a) * (this.e - 1));
                }
            } else {
                layoutParams.width = a;
            }
            layoutParams.height = a;
            layoutParams.gravity = 51;
            viewArr[i4].setLayoutParams(layoutParams);
        }
        this.h = false;
        if (!this.f) {
            i3 = gl.M(2.0f);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3 + a, 1073741824));
    }

    @Override
    public final void requestLayout() {
        if (this.h) {
            return;
        }
        super.requestLayout();
    }

    public void setDelegate(ula ulaVar) {
        this.d = ulaVar;
    }

    public void setIsFirst(boolean z) {
        this.f = z;
    }

    public void setItemsCount(int i) {
        int i2;
        tla[] tlaVarArr = this.a;
        for (int i3 = 0; i3 < tlaVarArr.length; i3++) {
            tlaVarArr[i3].clearAnimation();
            tla tlaVar = tlaVarArr[i3];
            if (i3 < i) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            tlaVar.setVisibility(i2);
        }
        this.e = i;
    }

    @Override
    public final void updateColors() {
        try {
            this.n.setColor(pqb.w0(null, pqb.Ci, false));
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

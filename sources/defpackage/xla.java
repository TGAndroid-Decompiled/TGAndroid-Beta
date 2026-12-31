package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class xla extends FrameLayout implements tue {
    public ula[] a;
    public z77[] b;
    public int[] c;
    public vla d;
    public int e;
    public boolean f;
    public boolean h;
    public Paint n;
    public boolean r;
    public int s;

    public static int a(int i) {
        if (pm.S1()) {
            return (pm.M(490.0f) - (pm.M(2.0f) * (i - 1))) / i;
        }
        return (pm.q.x - (pm.M(2.0f) * (i - 1))) / i;
    }

    public final void b(int i, boolean z, boolean z2) {
        float f;
        ula ulaVar = this.a[i];
        FrameLayout frameLayout = ulaVar.f;
        xg2 xg2Var = ulaVar.e;
        if (xg2Var.getVisibility() != 0) {
            xg2Var.setVisibility(0);
        }
        xg2Var.a(z, true);
        AnimatorSet animatorSet = ulaVar.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            ulaVar.h = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        ulaVar.h = animatorSet2;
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
        ulaVar.h.setDuration(200L);
        ulaVar.h.addListener(new bt8(ulaVar, (byte) 27));
        ulaVar.h.start();
    }

    public final void c(int i, int i2, z77 z77Var) {
        z77[] z77VarArr = this.b;
        z77VarArr[i] = z77Var;
        this.c[i] = i2;
        ula[] ulaVarArr = this.a;
        if (z77Var != null) {
            ulaVarArr[i].setVisibility(0);
            ulaVarArr[i].setMessageObject(z77Var);
            return;
        }
        ulaVarArr[i].clearAnimation();
        ulaVarArr[i].setVisibility(4);
        z77VarArr[i] = null;
    }

    public vla getDelegate() {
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
            a = (View.MeasureSpec.getSize(i) - (pm.M(2.0f) * (this.e - 1))) / this.e;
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
                M = pm.M(2.0f);
            }
            layoutParams.topMargin = M;
            layoutParams.leftMargin = (pm.M(2.0f) + a) * i4;
            if (i4 == this.e - 1) {
                if (pm.S1()) {
                    layoutParams.width = pm.M(490.0f) - ((pm.M(2.0f) + a) * (this.e - 1));
                } else {
                    layoutParams.width = pm.q.x - ((pm.M(2.0f) + a) * (this.e - 1));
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
            i3 = pm.M(2.0f);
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

    public void setDelegate(vla vlaVar) {
        this.d = vlaVar;
    }

    public void setIsFirst(boolean z) {
        this.f = z;
    }

    public void setItemsCount(int i) {
        int i2;
        ula[] ulaVarArr = this.a;
        for (int i3 = 0; i3 < ulaVarArr.length; i3++) {
            ulaVarArr[i3].clearAnimation();
            ula ulaVar = ulaVarArr[i3];
            if (i3 < i) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            ulaVar.setVisibility(i2);
        }
        this.e = i;
    }

    @Override
    public final void updateColors() {
        try {
            this.n.setColor(ave.v0(null, ave.ui, false));
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

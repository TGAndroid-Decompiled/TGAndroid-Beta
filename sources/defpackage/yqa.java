package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class yqa extends FrameLayout implements tie {
    public vqa[] a;
    public xa7[] b;
    public int[] c;
    public wqa d;
    public int e;
    public boolean f;
    public boolean h;
    public Paint n;
    public boolean r;
    public int s;

    public static int a(int i) {
        if (nm.S1()) {
            return (nm.M(490.0f) - (nm.M(2.0f) * (i - 1))) / i;
        }
        return (nm.q.x - (nm.M(2.0f) * (i - 1))) / i;
    }

    public final void b(int i, boolean z, boolean z2) {
        float f;
        vqa vqaVar = this.a[i];
        FrameLayout frameLayout = vqaVar.f;
        ji2 ji2Var = vqaVar.e;
        if (ji2Var.getVisibility() != 0) {
            ji2Var.setVisibility(0);
        }
        ji2Var.a(z, true);
        AnimatorSet animatorSet = vqaVar.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            vqaVar.h = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        vqaVar.h = animatorSet2;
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
        vqaVar.h.setDuration(200L);
        vqaVar.h.addListener(new kw8(vqaVar, (byte) 27));
        vqaVar.h.start();
    }

    public final void c(int i, int i2, xa7 xa7Var) {
        xa7[] xa7VarArr = this.b;
        xa7VarArr[i] = xa7Var;
        this.c[i] = i2;
        vqa[] vqaVarArr = this.a;
        if (xa7Var != null) {
            vqaVarArr[i].setVisibility(0);
            vqaVarArr[i].setMessageObject(xa7Var);
            return;
        }
        vqaVarArr[i].clearAnimation();
        vqaVarArr[i].setVisibility(4);
        xa7VarArr[i] = null;
    }

    public wqa getDelegate() {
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
            a = (View.MeasureSpec.getSize(i) - (nm.M(2.0f) * (this.e - 1))) / this.e;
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
                M = nm.M(2.0f);
            }
            layoutParams.topMargin = M;
            layoutParams.leftMargin = (nm.M(2.0f) + a) * i4;
            if (i4 == this.e - 1) {
                if (nm.S1()) {
                    layoutParams.width = nm.M(490.0f) - ((nm.M(2.0f) + a) * (this.e - 1));
                } else {
                    layoutParams.width = nm.q.x - ((nm.M(2.0f) + a) * (this.e - 1));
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
            i3 = nm.M(2.0f);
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

    public void setDelegate(wqa wqaVar) {
        this.d = wqaVar;
    }

    public void setIsFirst(boolean z) {
        this.f = z;
    }

    public void setItemsCount(int i) {
        int i2;
        vqa[] vqaVarArr = this.a;
        for (int i3 = 0; i3 < vqaVarArr.length; i3++) {
            vqaVarArr[i3].clearAnimation();
            vqa vqaVar = vqaVarArr[i3];
            if (i3 < i) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            vqaVar.setVisibility(i2);
        }
        this.e = i;
    }

    @Override
    public final void updateColors() {
        try {
            this.n.setColor(aje.v0(null, aje.ui, false));
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

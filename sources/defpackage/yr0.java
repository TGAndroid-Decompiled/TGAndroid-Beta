package defpackage;

import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
public abstract class yr0 extends FrameLayout {
    public ObjectAnimator a;
    public gh9 b;
    public ew c;
    public Paint d;
    public float e;
    public boolean f;
    public float h;
    public boolean n;
    public ho0 r;

    public final void a() {
        ObjectAnimator objectAnimator = this.a;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            this.a.cancel();
            this.a = null;
        }
    }

    public final void b() {
        ew ewVar = this.c;
        ho0 ho0Var = this.r;
        if (ho0Var != null) {
            ho0Var.setBounds(0, ((int) this.h) - cn.M(25.0f), getMeasuredWidth(), cn.M(5.0f) + getMeasuredHeight());
            ewVar.invalidateOutline();
            ewVar.invalidate();
        }
    }

    public final void c() {
        if (!this.f) {
            this.f = true;
            a();
            ew ewVar = this.c;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ewVar, FrameLayout.TRANSLATION_Y, ewVar.getTranslationY(), (getMeasuredHeight() - this.h) + cn.M(40.0f));
            this.a = ofFloat;
            ofFloat.addListener(new g0(this, (byte) 27));
            this.a.setDuration(150L);
            this.a.setInterpolator(k93.f);
            this.a.start();
            cs0 cs0Var = ((s02) this).w.p0;
            if (cs0Var != null) {
                cs0Var.setOpened(false);
            }
        }
    }

    public final void d(boolean z) {
        if (this.f) {
            return;
        }
        ew ewVar = this.c;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ewVar, FrameLayout.TRANSLATION_Y, ewVar.getTranslationY(), 0.0f);
        this.a = ofFloat;
        if (z) {
            ofFloat.setDuration(320L);
            this.a.setInterpolator(new OvershootInterpolator(0.8f));
        } else {
            ofFloat.setDuration(150L);
            this.a.setInterpolator(k93.f);
        }
        this.a.start();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < this.h - cn.M(24.0f)) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public un9 getListView() {
        return this.c;
    }

    @Override
    public int getNestedScrollAxes() {
        return this.b.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ew ewVar = this.c;
        super.onMeasure(i, i2);
        if (this.n && !this.f) {
            ewVar.setTranslationY(cn.M(16.0f) + (ewVar.getMeasuredHeight() - ewVar.getPaddingTop()));
            d(true);
            this.n = false;
        }
        b();
    }

    @Override
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        ew ewVar = this.c;
        if (!this.f) {
            a();
            float translationY = ewVar.getTranslationY();
            float f = 0.0f;
            if (translationY > 0.0f && i2 > 0) {
                float f2 = translationY - i2;
                iArr[1] = i2;
                if (f2 >= 0.0f) {
                    f = f2;
                }
                ewVar.setTranslationY(f);
                invalidate();
            }
        }
    }

    @Override
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        ew ewVar = this.c;
        if (!this.f) {
            a();
            if (i4 != 0) {
                float translationY = ewVar.getTranslationY() - i4;
                if (translationY < 0.0f) {
                    translationY = 0.0f;
                }
                ewVar.setTranslationY(translationY);
                invalidate();
            }
        }
    }

    @Override
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.b.b = i;
        if (this.f) {
            return;
        }
        a();
    }

    @Override
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        if (!this.f && i == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final void onStopNestedScroll(View view) {
        this.b.b = 0;
        boolean z = this.f;
        if (z || z) {
            return;
        }
        if (this.c.getTranslationY() > cn.M(16.0f)) {
            c();
        } else {
            d(false);
        }
    }

    public void setBackgroundDrawable(ho0 ho0Var) {
        this.r = ho0Var;
        ho0Var.s(cn.M(22.0f));
        this.r.r(cn.M(5.0f));
        ew ewVar = this.c;
        bo0 bo0Var = ho0Var.W;
        if (bo0Var == null) {
            bo0Var = new bo0(ho0Var, (byte) 0);
            ho0Var.W = bo0Var;
        }
        ewVar.setOutlineProvider(bo0Var);
    }
}

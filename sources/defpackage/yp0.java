package defpackage;

import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
public abstract class yp0 extends FrameLayout {
    public ObjectAnimator a;
    public w59 b;
    public su c;
    public Paint d;
    public float e;
    public boolean f;
    public float h;
    public boolean n;
    public hm0 r;

    public final void a() {
        ObjectAnimator objectAnimator = this.a;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            this.a.cancel();
            this.a = null;
        }
    }

    public final void b() {
        su suVar = this.c;
        hm0 hm0Var = this.r;
        if (hm0Var != null) {
            hm0Var.setBounds(0, ((int) this.h) - pl.M(25.0f), getMeasuredWidth(), pl.M(5.0f) + getMeasuredHeight());
            suVar.invalidateOutline();
            suVar.invalidate();
        }
    }

    public final void c() {
        if (!this.f) {
            this.f = true;
            a();
            su suVar = this.c;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(suVar, FrameLayout.TRANSLATION_Y, suVar.getTranslationY(), (getMeasuredHeight() - this.h) + pl.M(40.0f));
            this.a = ofFloat;
            ofFloat.addListener(new h0(this, (byte) 25));
            this.a.setDuration(150L);
            this.a.setInterpolator(k63.f);
            this.a.start();
            cq0 cq0Var = ((ty1) this).w.m0;
            if (cq0Var != null) {
                cq0Var.setOpened(false);
            }
        }
    }

    public final void d(boolean z) {
        if (this.f) {
            return;
        }
        su suVar = this.c;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(suVar, FrameLayout.TRANSLATION_Y, suVar.getTranslationY(), 0.0f);
        this.a = ofFloat;
        if (z) {
            ofFloat.setDuration(320L);
            this.a.setInterpolator(new OvershootInterpolator(0.8f));
        } else {
            ofFloat.setDuration(150L);
            this.a.setInterpolator(k63.f);
        }
        this.a.start();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < this.h - pl.M(24.0f)) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public mc9 getListView() {
        return this.c;
    }

    @Override
    public int getNestedScrollAxes() {
        return this.b.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        su suVar = this.c;
        super.onMeasure(i, i2);
        if (this.n && !this.f) {
            suVar.setTranslationY(pl.M(16.0f) + (suVar.getMeasuredHeight() - suVar.getPaddingTop()));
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
        su suVar = this.c;
        if (!this.f) {
            a();
            float translationY = suVar.getTranslationY();
            float f = 0.0f;
            if (translationY > 0.0f && i2 > 0) {
                float f2 = translationY - i2;
                iArr[1] = i2;
                if (f2 >= 0.0f) {
                    f = f2;
                }
                suVar.setTranslationY(f);
                invalidate();
            }
        }
    }

    @Override
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        su suVar = this.c;
        if (!this.f) {
            a();
            if (i4 != 0) {
                float translationY = suVar.getTranslationY() - i4;
                if (translationY < 0.0f) {
                    translationY = 0.0f;
                }
                suVar.setTranslationY(translationY);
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
        if (this.c.getTranslationY() > pl.M(16.0f)) {
            c();
        } else {
            d(false);
        }
    }

    public void setBackgroundDrawable(hm0 hm0Var) {
        this.r = hm0Var;
        hm0Var.s(pl.M(22.0f));
        this.r.r(pl.M(5.0f));
        su suVar = this.c;
        bm0 bm0Var = hm0Var.T;
        if (bm0Var == null) {
            bm0Var = new bm0(hm0Var, (byte) 0);
            hm0Var.T = bm0Var;
        }
        suVar.setOutlineProvider(bm0Var);
    }
}

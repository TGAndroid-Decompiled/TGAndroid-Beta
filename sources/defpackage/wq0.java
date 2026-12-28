package defpackage;

import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
public abstract class wq0 extends FrameLayout {
    public ObjectAnimator a;
    public b99 b;
    public ov c;
    public Paint d;
    public float e;
    public boolean f;
    public float h;
    public boolean n;
    public in0 r;

    public final void a() {
        ObjectAnimator objectAnimator = this.a;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            this.a.cancel();
            this.a = null;
        }
    }

    public final void b() {
        ov ovVar = this.c;
        in0 in0Var = this.r;
        if (in0Var != null) {
            in0Var.setBounds(0, ((int) this.h) - nm.M(25.0f), getMeasuredWidth(), nm.M(5.0f) + getMeasuredHeight());
            ovVar.invalidateOutline();
            ovVar.invalidate();
        }
    }

    public final void c() {
        if (!this.f) {
            this.f = true;
            a();
            ov ovVar = this.c;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ovVar, FrameLayout.TRANSLATION_Y, ovVar.getTranslationY(), (getMeasuredHeight() - this.h) + nm.M(40.0f));
            this.a = ofFloat;
            ofFloat.addListener(new g0(this, (byte) 26));
            this.a.setDuration(150L);
            this.a.setInterpolator(h63.f);
            this.a.start();
            ar0 ar0Var = ((sy1) this).w.p0;
            if (ar0Var != null) {
                ar0Var.setOpened(false);
            }
        }
    }

    public final void d(boolean z) {
        if (this.f) {
            return;
        }
        ov ovVar = this.c;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ovVar, FrameLayout.TRANSLATION_Y, ovVar.getTranslationY(), 0.0f);
        this.a = ofFloat;
        if (z) {
            ofFloat.setDuration(320L);
            this.a.setInterpolator(new OvershootInterpolator(0.8f));
        } else {
            ofFloat.setDuration(150L);
            this.a.setInterpolator(h63.f);
        }
        this.a.start();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < this.h - nm.M(24.0f)) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public kf9 getListView() {
        return this.c;
    }

    @Override
    public int getNestedScrollAxes() {
        return this.b.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ov ovVar = this.c;
        super.onMeasure(i, i2);
        if (this.n && !this.f) {
            ovVar.setTranslationY(nm.M(16.0f) + (ovVar.getMeasuredHeight() - ovVar.getPaddingTop()));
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
        ov ovVar = this.c;
        if (!this.f) {
            a();
            float translationY = ovVar.getTranslationY();
            float f = 0.0f;
            if (translationY > 0.0f && i2 > 0) {
                float f2 = translationY - i2;
                iArr[1] = i2;
                if (f2 >= 0.0f) {
                    f = f2;
                }
                ovVar.setTranslationY(f);
                invalidate();
            }
        }
    }

    @Override
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        ov ovVar = this.c;
        if (!this.f) {
            a();
            if (i4 != 0) {
                float translationY = ovVar.getTranslationY() - i4;
                if (translationY < 0.0f) {
                    translationY = 0.0f;
                }
                ovVar.setTranslationY(translationY);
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
        if (this.c.getTranslationY() > nm.M(16.0f)) {
            c();
        } else {
            d(false);
        }
    }

    public void setBackgroundDrawable(in0 in0Var) {
        this.r = in0Var;
        in0Var.s(nm.M(22.0f));
        this.r.r(nm.M(5.0f));
        ov ovVar = this.c;
        cn0 cn0Var = in0Var.W;
        if (cn0Var == null) {
            cn0Var = new cn0(in0Var, (byte) 0);
            in0Var.W = cn0Var;
        }
        ovVar.setOutlineProvider(cn0Var);
    }
}

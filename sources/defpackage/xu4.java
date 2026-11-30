package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
public final class xu4 extends nx0 {
    public final wu4 l1;
    public ValueAnimator m1;
    public hsa n1;
    public Boolean o1;
    public gfc p1;

    public xu4(Context context, kqb kqbVar, String str, float f) {
        super(1, kqbVar, context, false);
        K(-14737633);
        wu4 wu4Var = new wu4(pdc.t0, context, new g63(), f, str);
        this.l1 = wu4Var;
        wu4Var.H.setVisibility(8);
        wu4Var.setMultipleOnClick(false);
        wu4Var.setOnBackClickListener(new uu4(this, (byte) 0));
        wu4Var.setOnSelectListener(new vu4(this, (byte) 0));
        jpa jpaVar = new jpa(context, null);
        this.b = jpaVar;
        int i = this.u0;
        jpaVar.setPadding(i, 0, i, 0);
        this.b.addView(wu4Var);
    }

    @Override
    public final boolean D() {
        return !this.l1.x;
    }

    public final void E0(boolean z, uu4 uu4Var) {
        float height;
        wu4 wu4Var = this.l1;
        float translationY = wu4Var.getTranslationY();
        if (z) {
            height = 0.0f;
        } else {
            height = (this.b.getHeight() - wu4Var.g()) + (gl.n * 2.5f);
        }
        this.o1 = Boolean.valueOf(z);
        if (z) {
            hsa hsaVar = new hsa(wu4Var, hsa.p, height);
            this.n1 = hsaVar;
            hsaVar.m.a(0.75f);
            this.n1.m.b(350.0f);
            this.n1.a(new jk(this, height, uu4Var));
            this.n1.h();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
        this.m1 = ofFloat;
        ofFloat.addUpdateListener(new zh4(this, (byte) 4));
        this.m1.addListener(new v5(this, uu4Var, (byte) 25));
        this.m1.setDuration(450L);
        this.m1.setInterpolator(t43.h);
        this.m1.start();
    }

    public final void F0() {
        super.dismiss();
    }

    @Override
    public final void dismiss() {
        E0(false, new uu4(this, (byte) 1));
        super.dismiss();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < this.l1.g()) {
            dismiss();
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void show() {
        super.show();
        E0(true, null);
    }
}

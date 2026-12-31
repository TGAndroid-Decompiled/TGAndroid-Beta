package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
public final class vw4 extends sy0 {
    public final uw4 k1;
    public ValueAnimator l1;
    public ata m1;
    public Boolean n1;
    public yjf o1;

    public vw4(Context context, wue wueVar, String str, float f) {
        super(1, wueVar, context, false);
        E(-14737633);
        uw4 uw4Var = new uw4(zhf.w0, context, new j63(), f, str);
        this.k1 = uw4Var;
        uw4Var.K.setVisibility(8);
        uw4Var.setMultipleOnClick(false);
        uw4Var.setOnBackClickListener(new sw4(this, (byte) 0));
        uw4Var.setOnSelectListener(new tw4(this, (byte) 0));
        cqa cqaVar = new cqa(context, null);
        this.b = cqaVar;
        int i = this.v0;
        cqaVar.setPadding(i, 0, i, 0);
        this.b.addView(uw4Var);
    }

    @Override
    public final void dismiss() {
        y0(false, new sw4(this, (byte) 1));
        super.dismiss();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < this.k1.h()) {
            dismiss();
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void show() {
        super.show();
        y0(true, null);
    }

    public final void y0(boolean z, sw4 sw4Var) {
        float height;
        uw4 uw4Var = this.k1;
        float translationY = uw4Var.getTranslationY();
        if (z) {
            height = 0.0f;
        } else {
            height = (this.b.getHeight() - uw4Var.h()) + (pm.n * 2.5f);
        }
        this.n1 = Boolean.valueOf(z);
        if (z) {
            ata ataVar = new ata(uw4Var, ata.p, height);
            this.m1 = ataVar;
            ataVar.m.a(0.75f);
            this.m1.m.b(350.0f);
            this.m1.a(new sl(this, height, sw4Var));
            this.m1.h();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
        this.l1 = ofFloat;
        ofFloat.addUpdateListener(new nb4(this, (byte) 12));
        this.l1.addListener(new w5(this, sw4Var, (byte) 27));
        this.l1.setDuration(450L);
        this.l1.setInterpolator(t43.h);
        this.l1.start();
    }

    @Override
    public final boolean z() {
        return !this.k1.x;
    }

    public final void z0() {
        super.dismiss();
    }
}

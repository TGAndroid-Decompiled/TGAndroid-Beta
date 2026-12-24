package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
public final class xwa extends FrameLayout {
    public final View a;
    public final p5b b;
    public final p5b c;
    public final x79 d;
    public boolean e;
    public AnimatorSet f;
    public final Paint h;
    public final RectF n;
    public final jxa r;

    public xwa(jxa jxaVar, Context context) {
        super(context);
        this.r = jxaVar;
        this.h = new Paint(1);
        this.n = new RectF();
        View view = new View(context);
        this.a = view;
        int M = cn.M(18.0f);
        int i = l8c.I5;
        int i2 = jxa.S2;
        Drawable Z = l8c.Z(M, l8c.u0(i, jxaVar.K0));
        j9c M2 = n9c.M(i);
        h8c h8cVar = jxaVar.K0;
        view.setBackground(Z);
        n9c.j(view, Z, M2, null, h8cVar);
        addView(view, mgf.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        x79 x79Var = new x79((byte) 8, context, this);
        this.d = x79Var;
        addView(x79Var, mgf.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        p5b p5bVar = new p5b(context);
        this.c = p5bVar;
        int i3 = l8c.Wg;
        n9c.W(p5bVar, i3, jxaVar.K0);
        p5bVar.setTextSize(13);
        p5bVar.setLeftDrawable(2131232411);
        p5bVar.l(xo6.M0(2131742817, null), false);
        p5bVar.setGravity(17);
        addView(p5bVar, mgf.d(-1, -1.0f, 51, 14.0f, 0.0f, 0.0f, 0.0f));
        p5bVar.setOnClickListener(new View.OnClickListener(this) {
            public final xwa b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                xwa xwaVar = this.b;
                switch (b) {
                    case 0:
                        xwaVar.a(0);
                        return;
                    default:
                        xwaVar.a(1);
                        return;
                }
            }
        });
        p5b p5bVar2 = new p5b(context);
        this.b = p5bVar2;
        n9c.W(p5bVar2, i3, jxaVar.K0);
        p5bVar2.setTextSize(13);
        p5bVar2.setLeftDrawable(2131232412);
        p5bVar2.l(xo6.M0(2131742816, null), false);
        p5bVar2.setGravity(17);
        addView(p5bVar2, mgf.d(-1, -1.0f, 51, 0.0f, 0.0f, 14.0f, 0.0f));
        p5bVar2.setOnClickListener(new View.OnClickListener(this) {
            public final xwa b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                xwa xwaVar = this.b;
                switch (b) {
                    case 0:
                        xwaVar.a(0);
                        return;
                    default:
                        xwaVar.a(1);
                        return;
                }
            }
        });
    }

    public final void a(int i) {
        float measuredWidth;
        if (this.e == i) {
            return;
        }
        this.e = i;
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.f = animatorSet2;
        boolean z = this.e;
        x79 x79Var = this.d;
        if (!z) {
            measuredWidth = 0.0f;
        } else {
            measuredWidth = x79Var.getMeasuredWidth();
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(x79Var, View.TRANSLATION_X, measuredWidth));
        this.f.setDuration(180L);
        this.f.setInterpolator(m93.g);
        this.f.addListener(new j59(this, (byte) 22));
        this.f.start();
        this.r.R0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int size = (View.MeasureSpec.getSize(i) - cn.M(28.0f)) / 2;
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).width = size;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.width = size;
        layoutParams.leftMargin = cn.M(14.0f) + size;
        x79 x79Var = this.d;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) x79Var.getLayoutParams();
        layoutParams2.width = size;
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (!this.e) {
            f = 0.0f;
        } else {
            f = layoutParams2.width;
        }
        x79Var.setTranslationX(f);
        super.onMeasure(i, i2);
    }
}

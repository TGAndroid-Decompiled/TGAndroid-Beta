package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
public final class xva extends FrameLayout {
    public final View a;
    public final q4b b;
    public final q4b c;
    public final a79 d;
    public boolean e;
    public AnimatorSet f;
    public final Paint h;
    public final RectF n;
    public final jwa r;

    public xva(jwa jwaVar, Context context) {
        super(context);
        this.r = jwaVar;
        this.h = new Paint(1);
        this.n = new RectF();
        View view = new View(context);
        this.a = view;
        int M = cn.M(18.0f);
        int i = d7c.I5;
        int i2 = jwa.S2;
        Drawable Z = d7c.Z(M, d7c.u0(i, jwaVar.K0));
        b8c M2 = f8c.M(i);
        z6c z6cVar = jwaVar.K0;
        view.setBackground(Z);
        f8c.j(view, Z, M2, null, z6cVar);
        addView(view, eff.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        a79 a79Var = new a79((byte) 8, context, this);
        this.d = a79Var;
        addView(a79Var, eff.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        q4b q4bVar = new q4b(context);
        this.c = q4bVar;
        int i3 = d7c.Wg;
        f8c.W(q4bVar, i3, jwaVar.K0);
        q4bVar.setTextSize(13);
        q4bVar.setLeftDrawable(2131232411);
        q4bVar.l(uo6.M0(2131742820, null), false);
        q4bVar.setGravity(17);
        addView(q4bVar, eff.d(-1, -1.0f, 51, 14.0f, 0.0f, 0.0f, 0.0f));
        q4bVar.setOnClickListener(new View.OnClickListener(this) {
            public final xva b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                xva xvaVar = this.b;
                switch (b) {
                    case 0:
                        xvaVar.a(0);
                        return;
                    default:
                        xvaVar.a(1);
                        return;
                }
            }
        });
        q4b q4bVar2 = new q4b(context);
        this.b = q4bVar2;
        f8c.W(q4bVar2, i3, jwaVar.K0);
        q4bVar2.setTextSize(13);
        q4bVar2.setLeftDrawable(2131232412);
        q4bVar2.l(uo6.M0(2131742819, null), false);
        q4bVar2.setGravity(17);
        addView(q4bVar2, eff.d(-1, -1.0f, 51, 0.0f, 0.0f, 14.0f, 0.0f));
        q4bVar2.setOnClickListener(new View.OnClickListener(this) {
            public final xva b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                xva xvaVar = this.b;
                switch (b) {
                    case 0:
                        xvaVar.a(0);
                        return;
                    default:
                        xvaVar.a(1);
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
        a79 a79Var = this.d;
        if (!z) {
            measuredWidth = 0.0f;
        } else {
            measuredWidth = a79Var.getMeasuredWidth();
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(a79Var, View.TRANSLATION_X, measuredWidth));
        this.f.setDuration(180L);
        this.f.setInterpolator(k93.g);
        this.f.addListener(new k49(this, (byte) 22));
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
        a79 a79Var = this.d;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) a79Var.getLayoutParams();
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
        a79Var.setTranslationX(f);
        super.onMeasure(i, i2);
    }
}

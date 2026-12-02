package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
public final class xia extends FrameLayout {
    public final View a;
    public final era b;
    public final era c;
    public final iv8 d;
    public boolean e;
    public AnimatorSet f;
    public final Paint h;
    public final RectF n;
    public final jja r;

    public xia(jja jjaVar, Context context) {
        super(context);
        this.r = jjaVar;
        this.h = new Paint(1);
        this.n = new RectF();
        View view = new View(context);
        this.a = view;
        int M = gl.M(18.0f);
        int i = etb.O5;
        int i2 = jja.P2;
        Drawable b0 = etb.b0(M, etb.v0(i, jjaVar.H0));
        ytb M2 = cub.M(i);
        atb atbVar = jjaVar.H0;
        view.setBackground(b0);
        cub.j(view, b0, M2, null, atbVar);
        addView(view, vxe.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        iv8 iv8Var = new iv8((byte) 7, context, this);
        this.d = iv8Var;
        addView(iv8Var, vxe.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        era eraVar = new era(context);
        this.c = eraVar;
        int i3 = etb.eh;
        cub.W(eraVar, i3, jjaVar.H0);
        eraVar.setTextSize(13);
        eraVar.setLeftDrawable(2131232404);
        eraVar.l(ue6.M0(2131743014, null), false);
        eraVar.setGravity(17);
        addView(eraVar, vxe.d(-1, -1.0f, 51, 14.0f, 0.0f, 0.0f, 0.0f));
        eraVar.setOnClickListener(new View.OnClickListener(this) {
            public final xia b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                xia xiaVar = this.b;
                switch (b) {
                    case 0:
                        xiaVar.a(0);
                        return;
                    default:
                        xiaVar.a(1);
                        return;
                }
            }
        });
        era eraVar2 = new era(context);
        this.b = eraVar2;
        cub.W(eraVar2, i3, jjaVar.H0);
        eraVar2.setTextSize(13);
        eraVar2.setLeftDrawable(2131232405);
        eraVar2.l(ue6.M0(2131743013, null), false);
        eraVar2.setGravity(17);
        addView(eraVar2, vxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 14.0f, 0.0f));
        eraVar2.setOnClickListener(new View.OnClickListener(this) {
            public final xia b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                xia xiaVar = this.b;
                switch (b) {
                    case 0:
                        xiaVar.a(0);
                        return;
                    default:
                        xiaVar.a(1);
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
        iv8 iv8Var = this.d;
        if (!z) {
            measuredWidth = 0.0f;
        } else {
            measuredWidth = iv8Var.getMeasuredWidth();
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(iv8Var, View.TRANSLATION_X, measuredWidth));
        this.f.setDuration(180L);
        this.f.setInterpolator(q53.g);
        this.f.addListener(new za9(this, (byte) 13));
        this.f.start();
        this.r.Q0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int size = (View.MeasureSpec.getSize(i) - gl.M(28.0f)) / 2;
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).width = size;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.width = size;
        layoutParams.leftMargin = gl.M(14.0f) + size;
        iv8 iv8Var = this.d;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) iv8Var.getLayoutParams();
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
        iv8Var.setTranslationX(f);
        super.onMeasure(i, i2);
    }
}

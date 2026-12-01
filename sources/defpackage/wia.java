package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
public final class wia extends FrameLayout {
    public final View a;
    public final dra b;
    public final dra c;
    public final hv8 d;
    public boolean e;
    public AnimatorSet f;
    public final Paint h;
    public final RectF n;
    public final ija r;

    public wia(ija ijaVar, Context context) {
        super(context);
        this.r = ijaVar;
        this.h = new Paint(1);
        this.n = new RectF();
        View view = new View(context);
        this.a = view;
        int M = gl.M(18.0f);
        int i = ctb.O5;
        int i2 = ija.P2;
        Drawable b0 = ctb.b0(M, ctb.v0(i, ijaVar.H0));
        wtb M2 = aub.M(i);
        ysb ysbVar = ijaVar.H0;
        view.setBackground(b0);
        aub.j(view, b0, M2, null, ysbVar);
        addView(view, uxe.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        hv8 hv8Var = new hv8((byte) 7, context, this);
        this.d = hv8Var;
        addView(hv8Var, uxe.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        dra draVar = new dra(context);
        this.c = draVar;
        int i3 = ctb.eh;
        aub.W(draVar, i3, ijaVar.H0);
        draVar.setTextSize(13);
        draVar.setLeftDrawable(2131232404);
        draVar.l(ve6.M0(2131743019, null), false);
        draVar.setGravity(17);
        addView(draVar, uxe.d(-1, -1.0f, 51, 14.0f, 0.0f, 0.0f, 0.0f));
        draVar.setOnClickListener(new View.OnClickListener(this) {
            public final wia b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                wia wiaVar = this.b;
                switch (b) {
                    case 0:
                        wiaVar.a(0);
                        return;
                    default:
                        wiaVar.a(1);
                        return;
                }
            }
        });
        dra draVar2 = new dra(context);
        this.b = draVar2;
        aub.W(draVar2, i3, ijaVar.H0);
        draVar2.setTextSize(13);
        draVar2.setLeftDrawable(2131232405);
        draVar2.l(ve6.M0(2131743018, null), false);
        draVar2.setGravity(17);
        addView(draVar2, uxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 14.0f, 0.0f));
        draVar2.setOnClickListener(new View.OnClickListener(this) {
            public final wia b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                wia wiaVar = this.b;
                switch (b) {
                    case 0:
                        wiaVar.a(0);
                        return;
                    default:
                        wiaVar.a(1);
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
        hv8 hv8Var = this.d;
        if (!z) {
            measuredWidth = 0.0f;
        } else {
            measuredWidth = hv8Var.getMeasuredWidth();
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(hv8Var, View.TRANSLATION_X, measuredWidth));
        this.f.setDuration(180L);
        this.f.setInterpolator(q53.g);
        this.f.addListener(new ya9(this, (byte) 13));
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
        hv8 hv8Var = this.d;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) hv8Var.getLayoutParams();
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
        hv8Var.setTranslationX(f);
        super.onMeasure(i, i2);
    }
}

package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class zo6 extends FrameLayout {
    public static final int J = 0;
    public final PointF H;
    public int I;
    public final be3 a;
    public final ViewGroup b;
    public final View c;
    public final View d;
    public final View e;
    public final c1f f;
    public final ru4 h;
    public final TextView n;
    public final TextView r;
    public final TextView s;
    public final TextView w;
    public final FrameLayout x;
    public boolean y;

    public zo6(Context context, ViewGroup viewGroup, View view, String str, final be3 be3Var) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        PointF pointF = new PointF();
        this.H = pointF;
        this.b = viewGroup;
        this.c = view;
        this.a = be3Var;
        View view2 = new View(getContext());
        this.d = view2;
        view2.setOnClickListener(new wo6(this));
        addView(view2, euh.c(-1.0f, -1));
        View view3 = new View(getContext());
        this.e = view3;
        view3.setBackgroundColor(1073741824);
        view3.setAlpha(0.0f);
        addView(view3, euh.c(-1.0f, -1));
        c1f c1fVar = new c1f(getContext());
        this.f = c1fVar;
        c1fVar.setTransformType(1);
        c1fVar.setDrawBackground(false);
        ru4 ru4Var = new ru4(null, context, false);
        this.h = ru4Var;
        ru4Var.addView(c1fVar, euh.e(56, 56, 17));
        ru4Var.a(c1fVar);
        ru4Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view4) {
                byte b = r1;
                be3 be3Var2 = be3Var;
                zo6 zo6Var = this;
                switch (b) {
                    case 0:
                        be3Var2.B(zo6Var);
                        return;
                    default:
                        be3Var2.B(zo6Var);
                        return;
                }
            }
        });
        ru4Var.setContentDescription(fj6.M0(2131751277, null));
        addView(ru4Var, euh.e(56, 56, 51));
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        addView(frameLayout, euh.d(-1, 140.0f, 49, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setText(fj6.M0(2131751739, null));
        textView.setTextSize(1, 14.0f);
        textView.setSingleLine();
        if (fj6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        TextView m = nu8.m(frameLayout, textView, euh.d(-1, -2.0f, i, 24.0f, 20.0f, 24.0f, 0.0f), context);
        this.r = m;
        m.setText(str);
        m.setTextSize(1, 18.0f);
        m.setTypeface(nm.o());
        m.setSingleLine();
        if (fj6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout.addView(m, euh.d(-1, -2.0f, i2, 24.0f, 48.0f, 24.0f, 0.0f));
        int M = nm.M(16.0f);
        TextView textView2 = new TextView(context);
        this.s = textView2;
        textView2.setText(fj6.M0(2131751258, null));
        textView2.setSingleLine();
        textView2.setTextSize(1, 16.0f);
        int M2 = nm.M(6.0f);
        int i5 = yle.Fi;
        textView2.setBackground(yle.H0(M2, yle.v0(null, i5, false)));
        textView2.setOnClickListener(new wo6(this, be3Var));
        Typeface typeface = Typeface.DEFAULT_BOLD;
        textView2.setTypeface(typeface);
        int i6 = M / 2;
        textView2.setPadding(M, i6, M, i6);
        if (fj6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        TextView m2 = nu8.m(frameLayout, textView2, euh.d(-2, -2.0f, i3 | 80, 8.0f, 8.0f, 8.0f, 8.0f), context);
        this.w = m2;
        m2.setText(fj6.M0(2131752075, null));
        m2.setSingleLine();
        m2.setTextSize(1, 16.0f);
        m2.setBackground(yle.H0(nm.M(6.0f), yle.v0(null, i5, false)));
        m2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view4) {
                byte b = r1;
                be3 be3Var2 = be3Var;
                zo6 zo6Var = this;
                switch (b) {
                    case 0:
                        be3Var2.B(zo6Var);
                        return;
                    default:
                        be3Var2.B(zo6Var);
                        return;
                }
            }
        });
        m2.setTypeface(typeface);
        m2.setPadding(M, i6, M, i6);
        if (fj6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        frameLayout.addView(m2, euh.d(-2, -2.0f, i4 | 80, 8.0f, 8.0f, 8.0f, 8.0f));
        tjf.b(view, viewGroup, pointF);
        ru4Var.setTranslationX(pointF.x);
        ru4Var.setTranslationY(pointF.y);
        requestLayout();
        b();
    }

    public final void a() {
        if (this.y) {
            return;
        }
        this.y = true;
        ((jp6) this.a.b).m0.f0 = null;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(250L);
        duration.addListener(new yo6(this, (byte) 1));
        duration.addUpdateListener(new vo6(this, (byte) 0));
        duration.setInterpolator(i63.f);
        duration.start();
    }

    public final void b() {
        int v0 = yle.v0(null, yle.I9, false);
        c1f c1fVar = this.f;
        c1fVar.setColor(v0);
        c1fVar.setBackgroundColor(yle.v0(null, yle.J9, false));
        int v02 = yle.v0(null, yle.b5, false);
        FrameLayout frameLayout = this.x;
        if (frameLayout.getBackground() == null) {
            frameLayout.setBackground(yle.Z(nm.M(12.0f), v02));
        } else if (v02 != this.I) {
            yle.B1(v02, frameLayout.getBackground());
            frameLayout.invalidate();
        }
        this.I = v02;
        this.n.setTextColor(yle.v0(null, yle.k5, false));
        this.r.setTextColor(yle.v0(null, yle.d5, false));
        int i = yle.Fi;
        this.s.setTextColor(yle.v0(null, i, false));
        this.w.setTextColor(yle.v0(null, i, false));
        this.h.updateColors();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        FrameLayout frameLayout = this.x;
        int measuredHeight = frameLayout.getMeasuredHeight();
        int translationY = (int) (this.h.getTranslationY() - nm.M(32.0f));
        frameLayout.layout(frameLayout.getLeft(), translationY - measuredHeight, frameLayout.getRight(), translationY);
    }
}

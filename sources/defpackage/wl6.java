package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class wl6 extends FrameLayout {
    public static final int G = 0;
    public final PointF E;
    public int F;
    public final ad3 a;
    public final ViewGroup b;
    public final View c;
    public final View d;
    public final View e;
    public final oac f;
    public final ct4 h;
    public final TextView n;
    public final TextView r;
    public final TextView s;
    public final TextView w;
    public final FrameLayout x;
    public boolean y;

    public wl6(Context context, ViewGroup viewGroup, View view, String str, final ad3 ad3Var) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        PointF pointF = new PointF();
        this.E = pointF;
        this.b = viewGroup;
        this.c = view;
        this.a = ad3Var;
        View view2 = new View(getContext());
        this.d = view2;
        view2.setOnClickListener(new tl6(this));
        addView(view2, n0f.c(-1.0f, -1));
        View view3 = new View(getContext());
        this.e = view3;
        view3.setBackgroundColor(1073741824);
        view3.setAlpha(0.0f);
        addView(view3, n0f.c(-1.0f, -1));
        oac oacVar = new oac(getContext());
        this.f = oacVar;
        oacVar.setTransformType(1);
        oacVar.setDrawBackground(false);
        ct4 ct4Var = new ct4(null, context, false);
        this.h = ct4Var;
        ct4Var.addView(oacVar, n0f.e(56, 56, 17));
        ct4Var.a(oacVar);
        ct4Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view4) {
                byte b = r1;
                ad3 ad3Var2 = ad3Var;
                wl6 wl6Var = this;
                switch (b) {
                    case 0:
                        ad3Var2.Q(wl6Var);
                        return;
                    default:
                        ad3Var2.Q(wl6Var);
                        return;
                }
            }
        });
        ct4Var.setContentDescription(fg6.M0(2131751312, null));
        addView(ct4Var, n0f.e(56, 56, 51));
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        addView(frameLayout, n0f.d(-1, 140.0f, 49, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setText(fg6.M0(2131751774, null));
        textView.setTextSize(1, 14.0f);
        textView.setSingleLine();
        if (fg6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        TextView l = er8.l(frameLayout, textView, n0f.d(-1, -2.0f, i, 24.0f, 20.0f, 24.0f, 0.0f), context);
        this.r = l;
        l.setText(str);
        l.setTextSize(1, 18.0f);
        l.setTypeface(ul.o());
        l.setSingleLine();
        if (fg6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout.addView(l, n0f.d(-1, -2.0f, i2, 24.0f, 48.0f, 24.0f, 0.0f));
        int M = ul.M(16.0f);
        TextView textView2 = new TextView(context);
        this.s = textView2;
        textView2.setText(fg6.M0(2131751293, null));
        textView2.setSingleLine();
        textView2.setTextSize(1, 16.0f);
        int M2 = ul.M(6.0f);
        int i5 = svb.Li;
        textView2.setBackground(svb.I0(M2, svb.x0(null, i5, false)));
        textView2.setOnClickListener(new tl6(this, ad3Var));
        Typeface typeface = Typeface.DEFAULT_BOLD;
        textView2.setTypeface(typeface);
        int i6 = M / 2;
        textView2.setPadding(M, i6, M, i6);
        if (fg6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        TextView l2 = er8.l(frameLayout, textView2, n0f.d(-2, -2.0f, i3 | 80, 8.0f, 8.0f, 8.0f, 8.0f), context);
        this.w = l2;
        l2.setText(fg6.M0(2131752110, null));
        l2.setSingleLine();
        l2.setTextSize(1, 16.0f);
        l2.setBackground(svb.I0(ul.M(6.0f), svb.x0(null, i5, false)));
        l2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view4) {
                byte b = r1;
                ad3 ad3Var2 = ad3Var;
                wl6 wl6Var = this;
                switch (b) {
                    case 0:
                        ad3Var2.Q(wl6Var);
                        return;
                    default:
                        ad3Var2.Q(wl6Var);
                        return;
                }
            }
        });
        l2.setTypeface(typeface);
        l2.setPadding(M, i6, M, i6);
        if (fg6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        frameLayout.addView(l2, n0f.d(-2, -2.0f, i4 | 80, 8.0f, 8.0f, 8.0f, 8.0f));
        wqc.b(view, viewGroup, pointF);
        ct4Var.setTranslationX(pointF.x);
        ct4Var.setTranslationY(pointF.y);
        requestLayout();
        b();
    }

    public final void a() {
        if (this.y) {
            return;
        }
        this.y = true;
        ((hm6) this.a.b).h0.c0 = null;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(250L);
        duration.addListener(new vl6(this, (byte) 1));
        duration.addUpdateListener(new sl6(this, (byte) 0));
        duration.setInterpolator(n63.f);
        duration.start();
    }

    public final void b() {
        int x0 = svb.x0(null, svb.O9, false);
        oac oacVar = this.f;
        oacVar.setColor(x0);
        oacVar.setBackgroundColor(svb.x0(null, svb.P9, false));
        int x02 = svb.x0(null, svb.h5, false);
        FrameLayout frameLayout = this.x;
        if (frameLayout.getBackground() == null) {
            frameLayout.setBackground(svb.b0(ul.M(12.0f), x02));
        } else if (x02 != this.F) {
            svb.C1(x02, frameLayout.getBackground());
            frameLayout.invalidate();
        }
        this.F = x02;
        this.n.setTextColor(svb.x0(null, svb.q5, false));
        this.r.setTextColor(svb.x0(null, svb.j5, false));
        int i = svb.Li;
        this.s.setTextColor(svb.x0(null, i, false));
        this.w.setTextColor(svb.x0(null, i, false));
        this.h.updateColors();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        FrameLayout frameLayout = this.x;
        int measuredHeight = frameLayout.getMeasuredHeight();
        int translationY = (int) (this.h.getTranslationY() - ul.M(32.0f));
        frameLayout.layout(frameLayout.getLeft(), translationY - measuredHeight, frameLayout.getRight(), translationY);
    }
}

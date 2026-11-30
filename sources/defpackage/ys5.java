package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Intro;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
public final class ys5 extends e implements ap7 {
    public boolean E;
    public Drawable F;
    public CharSequence[] G;
    public String[] H;
    public int I;
    public xs5 J;
    public long K;
    public boolean L;
    public qc6 M;
    public boolean N;
    public boolean O;
    public int P;
    public final i04 Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public final Object a;
    public final Object b;
    public final int c;
    public wkc d;
    public zw0 e;
    public TextView f;
    public GradientDrawable h;
    public t8 n;
    public FrameLayout r;
    public st s;
    public j49 w;
    public int x;
    public boolean y;

    public ys5() {
        super(null);
        this.a = new Object();
        this.b = new Object();
        this.c = pdc.t0;
        this.x = 0;
        this.y = false;
        this.E = false;
        this.Q = new i04(this, (byte) 14);
    }

    public final void X() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ys5.X():void");
    }

    public final void Y(boolean z) {
        GradientDrawable gradientDrawable = this.h;
        int i = pqb.Fi;
        gradientDrawable.setColors(new int[]{getThemedColor(i), getThemedColor(pqb.Gi)});
        this.F.setColorFilter(pqb.p1(0.9f, getThemedColor(pqb.A8)), PorterDuff.Mode.MULTIPLY);
        View view = this.fragmentView;
        int i2 = pqb.d6;
        view.setBackgroundColor(pqb.w0(null, i2, false));
        this.f.setTextColor(pqb.w0(null, pqb.q6, false));
        this.n.setTextColor(pqb.w0(null, pqb.Ji, false));
        t8 t8Var = this.n;
        int M = gl.M(24.0f);
        int w0 = pqb.w0(null, pqb.Hi, false);
        t8Var.setBackground(pqb.i0(M, M, M, M, 0, w0, w0));
        this.w.setColorFilter(new PorterDuffColorFilter(pqb.w0(null, i, false), PorterDuff.Mode.SRC_IN));
        this.e.invalidate();
        this.P = pqb.w0(null, i2, false);
        if (z) {
            xs5 xs5Var = this.J;
            if (xs5Var != null) {
                xs5Var.postRunnable(new ib5(this, (byte) 13));
            }
            for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
                View childAt = this.d.getChildAt(i3);
                int i4 = pqb.G6;
                ((TextView) childAt.findViewWithTag(this.a)).setTextColor(pqb.w0(null, i4, false));
                ((TextView) childAt.findViewWithTag(this.b)).setTextColor(pqb.w0(null, i4, false));
            }
            return;
        }
        Intro.a(pqb.w0(null, i2, false));
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        int i3;
        Drawable e = b00.e(context, 2131232801);
        this.F = e;
        e.setBounds(0, gl.M(8.666f), gl.M(115.0f), gl.M(35.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sc6.M0(2131747467, null));
        spannableStringBuilder.setSpan(new ImageSpan(this.F), 0, spannableStringBuilder.length(), 33);
        this.G[0] = spannableStringBuilder;
        this.actionBar.setAddToContainer(false);
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        ?? imageView = new ImageView(context);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView((View) imageView, que.e(28, 28, 17));
        st stVar = new st(this, context, frameLayout, (byte) 19);
        this.s = stVar;
        scrollView.addView(stVar, que.x(-1, -2, 51));
        j49 j49Var = new j49(2131624236, gl.M(28.0f), gl.M(28.0f), true, null);
        this.w = j49Var;
        j49Var.h = true;
        j49Var.a0 = true;
        j49Var.j();
        j49 j49Var2 = this.w;
        if (pqb.B0().o()) {
            i = this.w.e[0] - 1;
        } else {
            i = 0;
        }
        j49Var2.K(i);
        j49 j49Var3 = this.w;
        if (pqb.B0().o()) {
            i2 = this.w.e[0] - 1;
        } else {
            i2 = 0;
        }
        j49Var3.I(i2, false, false);
        if (pqb.B0().o()) {
            i3 = 2131754746;
        } else {
            i3 = 2131754745;
        }
        imageView.setContentDescription(sc6.M0(i3, null));
        imageView.setAnimation(this.w);
        frameLayout.setOnClickListener(new se3(this, imageView, (byte) 27));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        this.s.addView(frameLayout2, que.d(-1, -2.0f, 51, 0.0f, 78.0f, 0.0f, 0.0f));
        TextureView textureView = new TextureView(context);
        this.r.addView(textureView, que.e(200, 150, 17));
        textureView.setSurfaceTextureListener(new ws5(this, (byte) 0));
        wkc wkcVar = new wkc(context);
        this.d = wkcVar;
        wkcVar.setAdapter(new ec5(this, (byte) 1));
        this.d.setPageMargin(0);
        this.d.setOffscreenPageLimit(1);
        this.s.addView(this.d, que.c(-1.0f, -1));
        this.d.b(new lv(this, (byte) 1));
        this.h = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        t8 t8Var = new t8(this, context);
        this.n = t8Var;
        g1f.b(t8Var, 0.02f, 1.2f);
        this.n.setText(sc6.M0(2131744560, null));
        this.n.setGravity(17);
        this.n.setTypeface(gl.o());
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
        this.s.addView(this.n, que.d(-1, 48.0f, 81, 16.0f, 0.0f, 16.0f, 76.0f));
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final ys5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ys5 ys5Var = this.b;
                switch (b) {
                    case 0:
                        if (!ys5Var.E) {
                            ys5Var.E = true;
                            ys5Var.presentFragment(new vi6(), true);
                            ys5Var.N = true;
                            return;
                        }
                        return;
                    default:
                        if (!ys5Var.E && ys5Var.M != null) {
                            ys5Var.E = true;
                            hd hdVar = new hd(3, null, view.getContext());
                            hdVar.j0 = false;
                            hdVar.q(1000L);
                            ep7.e().a(new ou0(ys5Var, hdVar, (byte) 1), 278);
                            sc6.D0().d(ys5Var.M, true, false, ys5Var.c);
                            return;
                        }
                        return;
                }
            }
        });
        zw0 zw0Var = new zw0(context, this.d, 6);
        this.e = zw0Var;
        this.s.addView(zw0Var, que.d(66, 5.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setGravity(17);
        this.f.setTextSize(1, 16.0f);
        this.s.addView(this.f, que.d(-2, 30.0f, 81, 0.0f, 0.0f, 0.0f, 20.0f));
        this.f.setOnClickListener(new View.OnClickListener(this) {
            public final ys5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ys5 ys5Var = this.b;
                switch (b) {
                    case 0:
                        if (!ys5Var.E) {
                            ys5Var.E = true;
                            ys5Var.presentFragment(new vi6(), true);
                            ys5Var.N = true;
                            return;
                        }
                        return;
                    default:
                        if (!ys5Var.E && ys5Var.M != null) {
                            ys5Var.E = true;
                            hd hdVar = new hd(3, null, view.getContext());
                            hdVar.j0 = false;
                            hdVar.q(1000L);
                            ep7.e().a(new ou0(ys5Var, hdVar, (byte) 1), 278);
                            sc6.D0().d(ys5Var.M, true, false, ys5Var.c);
                            return;
                        }
                        return;
                }
            }
        });
        this.s.addView(frameLayout, que.d(64, 64.0f, 53, 0.0f, 4.0f, 4.0f, 0.0f));
        this.fragmentView = scrollView;
        ep7.e().b(this, ep7.B4);
        int i4 = this.c;
        ep7.f(i4).b(this, ep7.J2);
        ConnectionsManager.getInstance(i4).updateDcSettings();
        sc6.D0().V0(i4, true);
        X();
        this.y = true;
        Y(false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ep7.B4 && i != ep7.J2) {
            return;
        }
        X();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return x1f.a(new t00(this, (byte) 8), pqb.d6, pqb.q6, pqb.P9, pqb.Q9, pqb.Ji, pqb.G6);
    }

    @Override
    public final boolean hasForceLightStatusBar() {
        return true;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (en2.h(pqb.w0(null, pqb.d6, true)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        if (this.O) {
            AnimatorSet duration = new AnimatorSet().setDuration(50L);
            duration.playTogether(ValueAnimator.ofFloat(new float[0]));
            return duration;
        }
        return null;
    }

    @Override
    public final boolean onFragmentCreate() {
        ce7.e1().edit().putLong("intro_crashed_time", System.currentTimeMillis()).apply();
        this.G = new CharSequence[]{null, sc6.M0(2131747465, null), sc6.M0(2131747463, null), sc6.M0(2131747459, null), sc6.M0(2131747461, null), sc6.M0(2131747457, null)};
        this.H = new String[]{sc6.M0(2131747468, null), sc6.M0(2131747466, null), sc6.M0(2131747464, null), sc6.M0(2131747460, null), sc6.M0(2131747462, null), sc6.M0(2131747458, null)};
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.N = true;
        gl.r(this.Q);
        ep7.e().n(this, ep7.B4);
        ep7.f(this.c).n(this, ep7.J2);
        ce7.e1().edit().putLong("intro_crashed_time", 0L).apply();
    }

    @Override
    public final void onPause() {
        super.onPause();
        gl.L3(getParentActivity());
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (this.y) {
            boolean z = sc6.a0;
            wkc wkcVar = this.d;
            if (z) {
                wkcVar.setCurrentItem(6);
                this.x = 6;
            } else {
                wkcVar.setCurrentItem(0);
                this.x = 0;
            }
            this.y = false;
        }
        gl.f2(getParentActivity());
    }

    @Override
    public final void onThemeColorsChanged() {
        i04 i04Var = this.Q;
        try {
            if (this.fragmentView != null) {
                int i = pqb.Fi;
                int themedColor = getThemedColor(i);
                int themedColor2 = getThemedColor(pqb.Gi);
                GradientDrawable gradientDrawable = this.h;
                if (gradientDrawable != null && (themedColor != this.R || themedColor2 != this.S)) {
                    this.R = themedColor;
                    this.S = themedColor2;
                    gradientDrawable.setColors(new int[]{themedColor, themedColor2});
                }
                int p1 = pqb.p1(0.9f, getThemedColor(pqb.A8));
                Drawable drawable = this.F;
                if (drawable != null && p1 != this.T) {
                    this.T = p1;
                    drawable.setColorFilter(p1, PorterDuff.Mode.MULTIPLY);
                }
                this.fragmentView.setBackgroundColor(pqb.w0(null, pqb.d6, false));
                TextView textView = this.f;
                if (textView != null) {
                    textView.setTextColor(pqb.w0(null, pqb.q6, false));
                }
                t8 t8Var = this.n;
                if (t8Var != null) {
                    t8Var.setTextColor(pqb.w0(null, pqb.Ji, false));
                    pqb.F1(this.n.getBackground(), pqb.w0(null, pqb.Hi, false), true);
                }
                int w0 = pqb.w0(null, i, false);
                j49 j49Var = this.w;
                if (j49Var != null && w0 != this.U) {
                    this.U = w0;
                    j49Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
                }
                zw0 zw0Var = this.e;
                if (zw0Var != null) {
                    zw0Var.invalidate();
                }
                if (this.d != null) {
                    for (int i2 = 0; i2 < this.d.getChildCount(); i2++) {
                        View childAt = this.d.getChildAt(i2);
                        TextView textView2 = (TextView) childAt.findViewWithTag(this.a);
                        if (textView2 != null) {
                            textView2.setTextColor(pqb.w0(null, pqb.G6, false));
                        }
                        TextView textView3 = (TextView) childAt.findViewWithTag(this.b);
                        if (textView3 != null) {
                            textView3.setTextColor(pqb.w0(null, pqb.G6, false));
                        }
                    }
                }
                if (this.J != null && this.P != pqb.w0(null, pqb.d6, false)) {
                    gl.r(i04Var);
                    gl.e3(i04Var, 100L);
                }
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}

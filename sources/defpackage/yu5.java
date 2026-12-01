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
public final class yu5 extends e implements kr7 {
    public boolean E;
    public Drawable F;
    public CharSequence[] G;
    public String[] H;
    public int I;
    public xu5 J;
    public long K;
    public boolean L;
    public re6 M;
    public boolean N;
    public boolean O;
    public int P;
    public final lv3 Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public final Object a;
    public final Object b;
    public final int c;
    public lnc d;
    public kx0 e;
    public TextView f;
    public GradientDrawable h;
    public t8 n;
    public FrameLayout r;
    public rt s;
    public t69 w;
    public int x;
    public boolean y;

    public yu5() {
        super(null);
        this.a = new Object();
        this.b = new Object();
        this.c = dgc.t0;
        this.x = 0;
        this.y = false;
        this.E = false;
        this.Q = new lv3(this, (byte) 16);
    }

    public final void Z() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yu5.Z():void");
    }

    public final void a0(boolean z) {
        GradientDrawable gradientDrawable = this.h;
        int i = etb.Fi;
        gradientDrawable.setColors(new int[]{getThemedColor(i), getThemedColor(etb.Gi)});
        this.F.setColorFilter(etb.p1(0.9f, getThemedColor(etb.A8)), PorterDuff.Mode.MULTIPLY);
        View view = this.fragmentView;
        int i2 = etb.d6;
        view.setBackgroundColor(etb.w0(null, i2, false));
        this.f.setTextColor(etb.w0(null, etb.q6, false));
        this.n.setTextColor(etb.w0(null, etb.Ji, false));
        t8 t8Var = this.n;
        int M = gl.M(24.0f);
        int w0 = etb.w0(null, etb.Hi, false);
        t8Var.setBackground(etb.i0(M, M, M, M, 0, w0, w0));
        this.w.setColorFilter(new PorterDuffColorFilter(etb.w0(null, i, false), PorterDuff.Mode.SRC_IN));
        this.e.invalidate();
        this.P = etb.w0(null, i2, false);
        if (z) {
            xu5 xu5Var = this.J;
            if (xu5Var != null) {
                xu5Var.postRunnable(new tb5(this, (byte) 18));
            }
            for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
                View childAt = this.d.getChildAt(i3);
                int i4 = etb.G6;
                ((TextView) childAt.findViewWithTag(this.a)).setTextColor(etb.w0(null, i4, false));
                ((TextView) childAt.findViewWithTag(this.b)).setTextColor(etb.w0(null, i4, false));
            }
            return;
        }
        Intro.a(etb.w0(null, i2, false));
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        int i3;
        Drawable e = m00.e(context, 2131232802);
        this.F = e;
        e.setBounds(0, gl.M(8.666f), gl.M(115.0f), gl.M(35.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ue6.M0(2131747465, null));
        spannableStringBuilder.setSpan(new ImageSpan(this.F), 0, spannableStringBuilder.length(), 33);
        this.G[0] = spannableStringBuilder;
        this.actionBar.setAddToContainer(false);
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        ?? imageView = new ImageView(context);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView((View) imageView, vxe.e(28, 28, 17));
        rt rtVar = new rt(this, context, frameLayout, (byte) 19);
        this.s = rtVar;
        scrollView.addView(rtVar, vxe.x(-1, -2, 51));
        t69 t69Var = new t69(2131624236, gl.M(28.0f), gl.M(28.0f), true, null);
        this.w = t69Var;
        t69Var.h = true;
        t69Var.a0 = true;
        t69Var.j();
        t69 t69Var2 = this.w;
        if (etb.B0().o()) {
            i = this.w.e[0] - 1;
        } else {
            i = 0;
        }
        t69Var2.K(i);
        t69 t69Var3 = this.w;
        if (etb.B0().o()) {
            i2 = this.w.e[0] - 1;
        } else {
            i2 = 0;
        }
        t69Var3.I(i2, false, false);
        if (etb.B0().o()) {
            i3 = 2131754746;
        } else {
            i3 = 2131754745;
        }
        imageView.setContentDescription(ue6.M0(i3, null));
        imageView.setAnimation(this.w);
        frameLayout.setOnClickListener(new pf3(this, imageView, (byte) 27));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        this.s.addView(frameLayout2, vxe.d(-1, -2.0f, 51, 0.0f, 78.0f, 0.0f, 0.0f));
        TextureView textureView = new TextureView(context);
        this.r.addView(textureView, vxe.e(200, 150, 17));
        textureView.setSurfaceTextureListener(new wu5(this, (byte) 0));
        lnc lncVar = new lnc(context);
        this.d = lncVar;
        lncVar.setAdapter(new ge5(this, (byte) 1));
        this.d.setPageMargin(0);
        this.d.setOffscreenPageLimit(1);
        this.s.addView(this.d, vxe.c(-1.0f, -1));
        this.d.b(new kv(this, (byte) 1));
        this.h = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        t8 t8Var = new t8(this, context);
        this.n = t8Var;
        g4f.b(t8Var, 0.02f, 1.2f);
        this.n.setText(ue6.M0(2131744558, null));
        this.n.setGravity(17);
        this.n.setTypeface(gl.o());
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
        this.s.addView(this.n, vxe.d(-1, 48.0f, 81, 16.0f, 0.0f, 16.0f, 76.0f));
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final yu5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                yu5 yu5Var = this.b;
                switch (b) {
                    case 0:
                        if (!yu5Var.E) {
                            yu5Var.E = true;
                            yu5Var.presentFragment(new xk6(), true);
                            yu5Var.N = true;
                            return;
                        }
                        return;
                    default:
                        if (!yu5Var.E && yu5Var.M != null) {
                            yu5Var.E = true;
                            hd hdVar = new hd(3, null, view.getContext());
                            hdVar.j0 = false;
                            hdVar.q(1000L);
                            or7.e().a(new av0(yu5Var, hdVar, (byte) 1), 278);
                            ue6.D0().d(yu5Var.M, true, false, yu5Var.c);
                            return;
                        }
                        return;
                }
            }
        });
        kx0 kx0Var = new kx0(context, this.d, 6);
        this.e = kx0Var;
        this.s.addView(kx0Var, vxe.d(66, 5.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setGravity(17);
        this.f.setTextSize(1, 16.0f);
        this.s.addView(this.f, vxe.d(-2, 30.0f, 81, 0.0f, 0.0f, 0.0f, 20.0f));
        this.f.setOnClickListener(new View.OnClickListener(this) {
            public final yu5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                yu5 yu5Var = this.b;
                switch (b) {
                    case 0:
                        if (!yu5Var.E) {
                            yu5Var.E = true;
                            yu5Var.presentFragment(new xk6(), true);
                            yu5Var.N = true;
                            return;
                        }
                        return;
                    default:
                        if (!yu5Var.E && yu5Var.M != null) {
                            yu5Var.E = true;
                            hd hdVar = new hd(3, null, view.getContext());
                            hdVar.j0 = false;
                            hdVar.q(1000L);
                            or7.e().a(new av0(yu5Var, hdVar, (byte) 1), 278);
                            ue6.D0().d(yu5Var.M, true, false, yu5Var.c);
                            return;
                        }
                        return;
                }
            }
        });
        this.s.addView(frameLayout, vxe.d(64, 64.0f, 53, 0.0f, 4.0f, 4.0f, 0.0f));
        this.fragmentView = scrollView;
        or7.e().b(this, or7.B4);
        int i4 = this.c;
        or7.f(i4).b(this, or7.I2);
        ConnectionsManager.getInstance(i4).updateDcSettings();
        ue6.D0().V0(i4, true);
        Z();
        this.y = true;
        a0(false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != or7.B4 && i != or7.I2) {
            return;
        }
        Z();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return w4f.a(new e10(this, (byte) 8), etb.d6, etb.q6, etb.P9, etb.Q9, etb.Ji, etb.G6);
    }

    @Override
    public final boolean hasForceLightStatusBar() {
        return true;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (yn2.h(etb.w0(null, etb.d6, true)) > 0.699999988079071d) {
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
        fg7.e1().edit().putLong("intro_crashed_time", System.currentTimeMillis()).apply();
        this.G = new CharSequence[]{null, ue6.M0(2131747463, null), ue6.M0(2131747461, null), ue6.M0(2131747457, null), ue6.M0(2131747459, null), ue6.M0(2131747455, null)};
        this.H = new String[]{ue6.M0(2131747466, null), ue6.M0(2131747464, null), ue6.M0(2131747462, null), ue6.M0(2131747458, null), ue6.M0(2131747460, null), ue6.M0(2131747456, null)};
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.N = true;
        gl.r(this.Q);
        or7.e().n(this, or7.B4);
        or7.f(this.c).n(this, or7.I2);
        fg7.e1().edit().putLong("intro_crashed_time", 0L).apply();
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
            boolean z = ue6.a0;
            lnc lncVar = this.d;
            if (z) {
                lncVar.setCurrentItem(6);
                this.x = 6;
            } else {
                lncVar.setCurrentItem(0);
                this.x = 0;
            }
            this.y = false;
        }
        gl.f2(getParentActivity());
    }

    @Override
    public final void onThemeColorsChanged() {
        lv3 lv3Var = this.Q;
        try {
            if (this.fragmentView != null) {
                int i = etb.Fi;
                int themedColor = getThemedColor(i);
                int themedColor2 = getThemedColor(etb.Gi);
                GradientDrawable gradientDrawable = this.h;
                if (gradientDrawable != null && (themedColor != this.R || themedColor2 != this.S)) {
                    this.R = themedColor;
                    this.S = themedColor2;
                    gradientDrawable.setColors(new int[]{themedColor, themedColor2});
                }
                int p1 = etb.p1(0.9f, getThemedColor(etb.A8));
                Drawable drawable = this.F;
                if (drawable != null && p1 != this.T) {
                    this.T = p1;
                    drawable.setColorFilter(p1, PorterDuff.Mode.MULTIPLY);
                }
                this.fragmentView.setBackgroundColor(etb.w0(null, etb.d6, false));
                TextView textView = this.f;
                if (textView != null) {
                    textView.setTextColor(etb.w0(null, etb.q6, false));
                }
                t8 t8Var = this.n;
                if (t8Var != null) {
                    t8Var.setTextColor(etb.w0(null, etb.Ji, false));
                    etb.F1(this.n.getBackground(), etb.w0(null, etb.Hi, false), true);
                }
                int w0 = etb.w0(null, i, false);
                t69 t69Var = this.w;
                if (t69Var != null && w0 != this.U) {
                    this.U = w0;
                    t69Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
                }
                kx0 kx0Var = this.e;
                if (kx0Var != null) {
                    kx0Var.invalidate();
                }
                if (this.d != null) {
                    for (int i2 = 0; i2 < this.d.getChildCount(); i2++) {
                        View childAt = this.d.getChildAt(i2);
                        TextView textView2 = (TextView) childAt.findViewWithTag(this.a);
                        if (textView2 != null) {
                            textView2.setTextColor(etb.w0(null, etb.G6, false));
                        }
                        TextView textView3 = (TextView) childAt.findViewWithTag(this.b);
                        if (textView3 != null) {
                            textView3.setTextColor(etb.w0(null, etb.G6, false));
                        }
                    }
                }
                if (this.J != null && this.P != etb.w0(null, etb.d6, false)) {
                    gl.r(lv3Var);
                    gl.e3(lv3Var, 100L);
                }
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}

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
public final class wy5 extends e implements tw7 {
    public boolean E;
    public Drawable F;
    public CharSequence[] G;
    public String[] H;
    public int I;
    public vy5 J;
    public long K;
    public boolean L;
    public ti6 M;
    public boolean N;
    public boolean O;
    public int P;
    public final gx3 Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public final Object a;
    public final Object b;
    public final int c;
    public yvc d;
    public dy0 e;
    public TextView f;
    public GradientDrawable h;
    public w8 n;
    public FrameLayout r;
    public k9a s;
    public cd9 w;
    public int x;
    public boolean y;

    public wy5() {
        super(null);
        this.a = new Object();
        this.b = new Object();
        this.c = znc.t0;
        this.x = 0;
        this.y = false;
        this.E = false;
        this.Q = new gx3(this, (byte) 16);
    }

    public final void Z() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wy5.Z():void");
    }

    public final void a0(boolean z) {
        GradientDrawable gradientDrawable = this.h;
        int i = p0c.xi;
        gradientDrawable.setColors(new int[]{getThemedColor(i), getThemedColor(p0c.yi)});
        this.F.setColorFilter(p0c.p1(0.9f, getThemedColor(p0c.u8)), PorterDuff.Mode.MULTIPLY);
        View view = this.fragmentView;
        int i2 = p0c.X5;
        view.setBackgroundColor(p0c.v0(null, i2, false));
        this.f.setTextColor(p0c.v0(null, p0c.k6, false));
        this.n.setTextColor(p0c.v0(null, p0c.Bi, false));
        w8 w8Var = this.n;
        int M = bm.M(24.0f);
        int v0 = p0c.v0(null, p0c.zi, false);
        w8Var.setBackground(p0c.h0(M, M, M, M, 0, v0, v0));
        this.w.setColorFilter(new PorterDuffColorFilter(p0c.v0(null, i, false), PorterDuff.Mode.SRC_IN));
        this.e.invalidate();
        this.P = p0c.v0(null, i2, false);
        if (z) {
            vy5 vy5Var = this.J;
            if (vy5Var != null) {
                vy5Var.postRunnable(new ya5(this, (byte) 21));
            }
            for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
                View childAt = this.d.getChildAt(i3);
                int i4 = p0c.A6;
                ((TextView) childAt.findViewWithTag(this.a)).setTextColor(p0c.v0(null, i4, false));
                ((TextView) childAt.findViewWithTag(this.b)).setTextColor(p0c.v0(null, i4, false));
            }
            return;
        }
        Intro.a(p0c.v0(null, i2, false));
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        int i3;
        Drawable e = o40.e(context, 2131232813);
        this.F = e;
        e.setBounds(0, bm.M(8.666f), bm.M(115.0f), bm.M(35.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wi6.M0(2131747341, null));
        spannableStringBuilder.setSpan(new ImageSpan(this.F), 0, spannableStringBuilder.length(), 33);
        this.G[0] = spannableStringBuilder;
        this.actionBar.setAddToContainer(false);
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        ?? imageView = new ImageView(context);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView((View) imageView, n6f.e(28, 28, 17));
        k9a k9aVar = new k9a(this, context, frameLayout, (byte) 20);
        this.s = k9aVar;
        scrollView.addView(k9aVar, n6f.x(-1, -2, 51));
        cd9 cd9Var = new cd9(2131624238, bm.M(28.0f), bm.M(28.0f), true, null);
        this.w = cd9Var;
        cd9Var.h = true;
        cd9Var.a0 = true;
        cd9Var.j();
        cd9 cd9Var2 = this.w;
        if (p0c.B0().o()) {
            i = this.w.e[0] - 1;
        } else {
            i = 0;
        }
        cd9Var2.L(i);
        cd9 cd9Var3 = this.w;
        if (p0c.B0().o()) {
            i2 = this.w.e[0] - 1;
        } else {
            i2 = 0;
        }
        cd9Var3.J(i2, false, false);
        if (p0c.B0().o()) {
            i3 = 2131754746;
        } else {
            i3 = 2131754745;
        }
        imageView.setContentDescription(wi6.M0(i3, null));
        imageView.setAnimation(this.w);
        frameLayout.setOnClickListener(new sy5(this, imageView, (byte) 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        this.s.addView(frameLayout2, n6f.d(-1, -2.0f, 51, 0.0f, 78.0f, 0.0f, 0.0f));
        TextureView textureView = new TextureView(context);
        this.r.addView(textureView, n6f.e(200, 150, 17));
        textureView.setSurfaceTextureListener(new uy5(this, (byte) 0));
        yvc yvcVar = new yvc(context);
        this.d = yvcVar;
        yvcVar.setAdapter(new ei5(this, (byte) 1));
        this.d.setPageMargin(0);
        this.d.setOffscreenPageLimit(1);
        this.s.addView(this.d, n6f.c(-1.0f, -1));
        this.d.b(new iw(this, (byte) 1));
        this.h = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        w8 w8Var = new w8(this, context);
        this.n = w8Var;
        bdf.b(w8Var, 0.02f, 1.2f);
        this.n.setText(wi6.M0(2131744392, null));
        this.n.setGravity(17);
        this.n.setTypeface(bm.o());
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        this.s.addView(this.n, n6f.d(-1, 48.0f, 81, 16.0f, 0.0f, 16.0f, 76.0f));
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final wy5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                wy5 wy5Var = this.b;
                switch (b) {
                    case 0:
                        if (!wy5Var.E) {
                            wy5Var.E = true;
                            wy5Var.presentFragment(new cp6(), true);
                            wy5Var.N = true;
                            return;
                        }
                        return;
                    default:
                        if (!wy5Var.E && wy5Var.M != null) {
                            wy5Var.E = true;
                            de deVar = new de(3, null, view.getContext());
                            deVar.j0 = false;
                            deVar.r(1000L);
                            xw7.e().a(new tv0(wy5Var, deVar, (byte) 1), 283);
                            wi6.D0().d(wy5Var.M, true, false, wy5Var.c);
                            return;
                        }
                        return;
                }
            }
        });
        dy0 dy0Var = new dy0(context, this.d, 6);
        this.e = dy0Var;
        this.s.addView(dy0Var, n6f.d(66, 5.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setGravity(17);
        this.f.setTextSize(1, 16.0f);
        this.s.addView(this.f, n6f.d(-2, 30.0f, 81, 0.0f, 0.0f, 0.0f, 20.0f));
        this.f.setOnClickListener(new View.OnClickListener(this) {
            public final wy5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                wy5 wy5Var = this.b;
                switch (b) {
                    case 0:
                        if (!wy5Var.E) {
                            wy5Var.E = true;
                            wy5Var.presentFragment(new cp6(), true);
                            wy5Var.N = true;
                            return;
                        }
                        return;
                    default:
                        if (!wy5Var.E && wy5Var.M != null) {
                            wy5Var.E = true;
                            de deVar = new de(3, null, view.getContext());
                            deVar.j0 = false;
                            deVar.r(1000L);
                            xw7.e().a(new tv0(wy5Var, deVar, (byte) 1), 283);
                            wi6.D0().d(wy5Var.M, true, false, wy5Var.c);
                            return;
                        }
                        return;
                }
            }
        });
        this.s.addView(frameLayout, n6f.d(64, 64.0f, 53, 0.0f, 4.0f, 4.0f, 0.0f));
        this.fragmentView = scrollView;
        xw7.e().b(this, xw7.G4);
        int i4 = this.c;
        xw7.f(i4).b(this, xw7.K2);
        ConnectionsManager.getInstance(i4).updateDcSettings();
        wi6.D0().V0(i4, true);
        Z();
        this.y = true;
        a0(false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != xw7.G4 && i != xw7.K2) {
            return;
        }
        Z();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return rdf.a(new b20(this, (byte) 8), p0c.X5, p0c.k6, p0c.J9, p0c.K9, p0c.Bi, p0c.A6);
    }

    @Override
    public final boolean hasForceLightStatusBar() {
        return true;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (fp2.h(p0c.v0(null, p0c.X5, true)) > 0.699999988079071d) {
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
        pk7.e1().edit().putLong("intro_crashed_time", System.currentTimeMillis()).apply();
        this.G = new CharSequence[]{null, wi6.M0(2131747339, null), wi6.M0(2131747337, null), wi6.M0(2131747333, null), wi6.M0(2131747335, null), wi6.M0(2131747331, null)};
        this.H = new String[]{wi6.M0(2131747342, null), wi6.M0(2131747340, null), wi6.M0(2131747338, null), wi6.M0(2131747334, null), wi6.M0(2131747336, null), wi6.M0(2131747332, null)};
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.N = true;
        bm.r(this.Q);
        xw7.e().n(this, xw7.G4);
        xw7.f(this.c).n(this, xw7.K2);
        pk7.e1().edit().putLong("intro_crashed_time", 0L).apply();
    }

    @Override
    public final void onPause() {
        super.onPause();
        bm.O3(getParentActivity());
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (this.y) {
            boolean z = wi6.a0;
            yvc yvcVar = this.d;
            if (z) {
                yvcVar.setCurrentItem(6);
                this.x = 6;
            } else {
                yvcVar.setCurrentItem(0);
                this.x = 0;
            }
            this.y = false;
        }
        bm.i2(getParentActivity());
    }

    @Override
    public final void onThemeColorsChanged() {
        gx3 gx3Var = this.Q;
        try {
            if (this.fragmentView != null) {
                int i = p0c.xi;
                int themedColor = getThemedColor(i);
                int themedColor2 = getThemedColor(p0c.yi);
                GradientDrawable gradientDrawable = this.h;
                if (gradientDrawable != null && (themedColor != this.R || themedColor2 != this.S)) {
                    this.R = themedColor;
                    this.S = themedColor2;
                    gradientDrawable.setColors(new int[]{themedColor, themedColor2});
                }
                int p1 = p0c.p1(0.9f, getThemedColor(p0c.u8));
                Drawable drawable = this.F;
                if (drawable != null && p1 != this.T) {
                    this.T = p1;
                    drawable.setColorFilter(p1, PorterDuff.Mode.MULTIPLY);
                }
                this.fragmentView.setBackgroundColor(p0c.v0(null, p0c.X5, false));
                TextView textView = this.f;
                if (textView != null) {
                    textView.setTextColor(p0c.v0(null, p0c.k6, false));
                }
                w8 w8Var = this.n;
                if (w8Var != null) {
                    w8Var.setTextColor(p0c.v0(null, p0c.Bi, false));
                    p0c.F1(this.n.getBackground(), p0c.v0(null, p0c.zi, false), true);
                }
                int v0 = p0c.v0(null, i, false);
                cd9 cd9Var = this.w;
                if (cd9Var != null && v0 != this.U) {
                    this.U = v0;
                    cd9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                }
                dy0 dy0Var = this.e;
                if (dy0Var != null) {
                    dy0Var.invalidate();
                }
                if (this.d != null) {
                    for (int i2 = 0; i2 < this.d.getChildCount(); i2++) {
                        View childAt = this.d.getChildAt(i2);
                        TextView textView2 = (TextView) childAt.findViewWithTag(this.a);
                        if (textView2 != null) {
                            textView2.setTextColor(p0c.v0(null, p0c.A6, false));
                        }
                        TextView textView3 = (TextView) childAt.findViewWithTag(this.b);
                        if (textView3 != null) {
                            textView3.setTextColor(p0c.v0(null, p0c.A6, false));
                        }
                    }
                }
                if (this.J != null && this.P != p0c.v0(null, p0c.X5, false)) {
                    bm.r(gx3Var);
                    bm.h3(gx3Var, 100L);
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}

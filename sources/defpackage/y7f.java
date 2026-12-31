package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
public final class y7f extends FrameLayout implements tue {
    public boolean H;
    public boolean I;
    public int J;
    public SpannableStringBuilder K;
    public SpannableStringBuilder L;
    public int M;
    public boolean N;
    public boolean O;
    public float P;
    public ValueAnimator Q;
    public long R;
    public boolean S;
    public boolean T;
    public ge6 U;
    public boolean V;
    public boolean W;
    public final int a;
    public int a0;
    public final wue b;
    public float b0;
    public jga c;
    public boolean c0;
    public final h7 d;
    public ValueAnimator d0;
    public final FrameLayout.LayoutParams e;
    public final wo f;
    public final b10 h;
    public final wf0 n;
    public r7f r;
    public final nd0 s;
    public final TextView w;
    public final ImageView x;
    public boolean y;

    public y7f(int i, wue wueVar, Context context) {
        super(context);
        this.H = false;
        this.I = false;
        this.J = ave.O8;
        this.P = 1.0f;
        this.R = 0L;
        this.S = false;
        this.T = false;
        this.a = i;
        this.b = wueVar;
        h7 h7Var = new h7(this, context);
        this.d = h7Var;
        h7Var.setWillNotDraw(false);
        h7Var.setOrientation(1);
        addView(h7Var, g2i.d(-1, -1.0f, 119, 1.0f, 0.0f, 0.0f, 0.0f));
        u8i.a(h7Var);
        wo woVar = new wo(false, false, false);
        this.f = woVar;
        woVar.w(pm.M(11.0f));
        woVar.x(pm.o());
        woVar.u(ave.u0(ave.Q8, wueVar));
        woVar.N = pm.q.x;
        woVar.b = 17;
        b10 b10Var = new b10(this, context, wueVar);
        this.h = b10Var;
        b10Var.setWillNotDraw(false);
        b10Var.setPadding(0, pm.M(4.0f), 0, 0);
        h7Var.addView(b10Var, g2i.r(-1, -2, 17));
        wf0 wf0Var = new wf0(context);
        this.n = wf0Var;
        FrameLayout.LayoutParams e = g2i.e(34, 34, 17);
        this.e = e;
        b10Var.addView(wf0Var, e);
        this.s = new nd0((wue) null);
        TextView textView = new TextView(context);
        this.w = textView;
        int u0 = ave.u0(ave.t6, wueVar);
        int i2 = ave.xi;
        textView.setTextColor(en2.f(this.b0, u0, ave.u0(i2, wueVar)));
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        textView.setTypeface(pm.o());
        textView.setMaxLines(3);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        h7Var.addView(textView, g2i.t(-1, -2, 17, 4, 0, 4, 0));
        h7Var.setPadding(0, 0, 0, pm.M(4.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        ShapeDrawable Z = ave.Z(pm.M(2.33f), ave.u0(i2, wueVar));
        xve M = bwe.M(i2);
        imageView.setBackground(Z);
        bwe.j(imageView, Z, M, null, wueVar);
        addView(imageView, g2i.d(6, -1.0f, 115, -3.0f, 3.0f, 0.0f, 3.0f));
        imageView.setTranslationX(-pm.M(3.0f));
        imageView.setVisibility(8);
    }

    private void setLayout(boolean z) {
        float f;
        float f2;
        int M;
        int M2;
        if (this.H == z) {
            return;
        }
        this.H = z;
        if (z) {
            f = 36.0f;
        } else {
            f = 3.0f;
        }
        this.n.setRoundRadius(pm.M(f));
        if (z) {
            f2 = 7.0f;
        } else {
            f2 = 4.0f;
        }
        this.h.setPadding(0, pm.M(f2), 0, 0);
        if (z) {
            M = pm.M(28.0f);
        } else {
            M = pm.M(30.0f);
        }
        FrameLayout.LayoutParams layoutParams = this.e;
        layoutParams.width = M;
        if (z) {
            M2 = pm.M(28.0f);
        } else {
            M2 = pm.M(30.0f);
        }
        layoutParams.height = M2;
    }

    public final void a(long j, fyb fybVar, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        setLayout(false);
        long j2 = this.R;
        long j3 = fybVar.id;
        if (j2 == j3) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.T = false;
        this.R = j3;
        this.S = false;
        String str = fybVar.title;
        TextView textView = this.w;
        textView.setText(str);
        textView.setVisibility(0);
        int i = fybVar.id;
        wf0 wf0Var = this.n;
        if (i == 1) {
            this.T = true;
            wf0Var.c();
            wf0Var.setAnimatedEmojiDrawable(null);
            wf0Var.setImageResource(2131232159);
            wf0Var.setScaleX(0.66f);
            wf0Var.setScaleY(0.66f);
        } else if (fybVar.icon_emoji_id != 0) {
            wf0Var.c();
            wf0Var.setAnimatedEmojiDrawable(en.m(zhf.w0, fybVar.icon_emoji_id, null, 3));
            wf0Var.setScaleX(1.0f);
            wf0Var.setScaleY(1.0f);
        } else {
            wf0Var.setAnimatedEmojiDrawable(null);
            wf0Var.setImageDrawable(xq4.e(fybVar));
            wf0Var.setScaleX(1.0f);
            wf0Var.setScaleY(1.0f);
        }
        setSelected(z);
        g();
        boolean t2 = gg7.w1(this.a).t2(j, fybVar.id, null);
        int i2 = fybVar.unread_count;
        if (fybVar.unread_mentions_count > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (fybVar.unread_reactions_count > 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        d(i2, t2, z3, z4, z2);
        boolean z5 = fybVar.pinned;
        if (this.I != z5) {
            this.I = z5;
        }
        h();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.t6));
    }

    public final void b(boolean z, boolean z2) {
        setLayout(z);
        this.T = true;
        this.S = true;
        String M0 = rf6.M0(2131747852, null);
        TextView textView = this.w;
        textView.setText(M0);
        textView.setVisibility(0);
        wf0 wf0Var = this.n;
        wf0Var.c();
        wf0Var.setAnimatedEmojiDrawable(null);
        wf0Var.setImageResource(2131231073);
        wf0Var.setScaleX(1.0f);
        wf0Var.setScaleY(1.0f);
        setSelected(z2);
        g();
        h();
        d(0, true, false, false, false);
        if (this.I) {
            this.I = false;
        }
    }

    public final void c(boolean z, boolean z2, boolean z3) {
        int i;
        int i2;
        setLayout(z2);
        this.R = -1L;
        this.T = true;
        this.S = false;
        if (z) {
            i = 2131753019;
        } else {
            i = 2131754241;
        }
        String M0 = rf6.M0(i, null);
        TextView textView = this.w;
        textView.setText(M0);
        if (z) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        textView.setVisibility(i2);
        wf0 wf0Var = this.n;
        wf0Var.c();
        wf0Var.setAnimatedEmojiDrawable(null);
        if (z) {
            r7f r7fVar = new r7f(getContext());
            r7fVar.b.setColor(ave.u0(ave.xi, this.b));
            wf0Var.setImageDrawable(r7fVar);
            this.r = r7fVar;
        } else {
            wf0Var.setImageResource(2131232503);
            this.r = null;
        }
        wf0Var.setScaleX(1.0f);
        wf0Var.setScaleY(1.0f);
        setSelected(z3);
        g();
        h();
        d(0, true, false, false, false);
        if (this.I) {
            this.I = false;
        }
    }

    public final void d(int i, boolean z, boolean z2, boolean z3, boolean z4) {
        int i2;
        int i3;
        wo woVar = this.f;
        if (z3) {
            this.J = ave.T5;
            SpannableStringBuilder spannableStringBuilder = this.L;
            if (spannableStringBuilder == null) {
                spannableStringBuilder = new SpannableStringBuilder("❤️");
                fn2 fn2Var = new fn2(2131231977, 0);
                fn2Var.L = 0.8f;
                fn2Var.M = 0.8f;
                fn2Var.K = 0.5f;
                fn2Var.r = -pm.M(3.0f);
                fn2Var.s = 0.0f;
                spannableStringBuilder.setSpan(fn2Var, 0, spannableStringBuilder.length(), 33);
                this.L = spannableStringBuilder;
            }
            woVar.t(spannableStringBuilder, z4, true);
        } else if (z2) {
            if (z) {
                i3 = ave.P8;
            } else {
                i3 = ave.O8;
            }
            this.J = i3;
            SpannableStringBuilder spannableStringBuilder2 = this.K;
            if (spannableStringBuilder2 == null) {
                spannableStringBuilder2 = new SpannableStringBuilder("@");
                fn2 fn2Var2 = new fn2(2131231978, 0);
                fn2Var2.L = 0.8f;
                fn2Var2.M = 0.8f;
                fn2Var2.K = 0.5f;
                fn2Var2.r = -pm.M(3.0f);
                fn2Var2.s = 0.0f;
                spannableStringBuilder2.setSpan(fn2Var2, 0, 1, 33);
                this.K = spannableStringBuilder2;
            }
            woVar.t(spannableStringBuilder2, z4, true);
        } else if (i > 0) {
            if (z) {
                i2 = ave.P8;
            } else {
                i2 = ave.O8;
            }
            this.J = i2;
            woVar.t(rf6.E(i, ','), z4, true);
        } else {
            this.J = ave.P8;
            woVar.t("", z4, true);
        }
        if (z4 && (this.M < i || ((!this.N && z2) || (!this.O && z3)))) {
            ValueAnimator valueAnimator = this.Q;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.Q = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.Q = ofFloat;
            ofFloat.addUpdateListener(new w7f(this, (byte) 1));
            this.Q.addListener(new msa(this, (byte) 21));
            c50.p(2.0f, this.Q);
            this.Q.setDuration(200L);
            this.Q.start();
        }
        this.M = i;
        this.N = z2;
        this.O = z3;
        this.h.invalidate();
    }

    public final void e() {
        setLayout(false);
        this.R = -1L;
        this.T = true;
        this.S = false;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x");
        int M = pm.M(38.0f);
        TextView textView = this.w;
        je6 je6Var = new je6(M, textView);
        je6Var.e = 0.75f;
        spannableStringBuilder.setSpan(je6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        wf0 wf0Var = this.n;
        wf0Var.c();
        wf0Var.setAnimatedEmojiDrawable(null);
        ge6 ge6Var = this.U;
        if (ge6Var == null) {
            wue wueVar = this.b;
            ge6 ge6Var2 = new ge6(wueVar);
            this.U = ge6Var2;
            ge6Var2.j(38.0f);
            this.U.setCallback(wf0Var);
            int u0 = ave.u0(ave.t6, wueVar);
            this.U.g(ave.q1(0.15f, u0), ave.q1(0.5f, u0), ave.q1(0.6f, u0), ave.q1(0.15f, u0));
            ge6Var = this.U;
            ge6Var.n = false;
        }
        wf0Var.setImageDrawable(ge6Var);
        wf0Var.setScaleX(1.0f);
        wf0Var.setScaleY(1.0f);
        setSelected(false);
        g();
        d(0, true, false, false, false);
        if (this.I) {
            this.I = false;
        }
        h();
    }

    public final void f(fyb fybVar, boolean z) {
        boolean z2;
        boolean z3;
        setLayout(true);
        this.S = false;
        this.T = false;
        long n = nth.n(fybVar.from_id);
        if (n == this.R) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.R = n;
        String k = nth.k(zhf.w0, n);
        TextView textView = this.w;
        textView.setText(k);
        textView.setVisibility(0);
        int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        wf0 wf0Var = this.n;
        nd0 nd0Var = this.s;
        int i2 = this.a;
        if (i >= 0) {
            s8d b2 = gg7.w1(i2).b2(Long.valueOf(n));
            nd0Var.p(b2);
            wf0Var.g(b2, nd0Var);
        } else {
            iqb O0 = gg7.w1(i2).O0(Long.valueOf(-n));
            nd0Var.o(O0);
            wf0Var.g(O0, nd0Var);
        }
        wf0Var.setScaleX(1.0f);
        wf0Var.setScaleY(1.0f);
        h();
        setSelected(z);
        int i3 = fybVar.unread_count;
        if (fybVar.unread_reactions_count > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        d(i3, false, false, z3, z2);
        if (this.I) {
            this.I = false;
        }
    }

    public final void g() {
        float f;
        int i = ave.t6;
        wue wueVar = this.b;
        int u0 = ave.u0(i, wueVar);
        int u02 = ave.u0(ave.xi, wueVar);
        if (this.S) {
            f = 1.0f;
        } else {
            f = this.b0;
        }
        int f2 = en2.f(f, u0, u02);
        this.V = true;
        this.a0 = f2;
        boolean z = this.T;
        this.W = z;
        wf0 wf0Var = this.n;
        if (!z) {
            wf0Var.setColorFilter(null);
        } else {
            wf0Var.setColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
        }
        wf0Var.setEmojiColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
        wf0Var.invalidate();
    }

    public final void h() {
        int i;
        float f = 1.0f;
        float f2 = (1.0f - this.b0) * (-pm.M(3.0f));
        ImageView imageView = this.x;
        imageView.setTranslationX(f2);
        if (this.b0 <= 0.0f) {
            i = 8;
        } else {
            i = 0;
        }
        imageView.setVisibility(i);
        int i2 = ave.t6;
        wue wueVar = this.b;
        int u0 = ave.u0(i2, wueVar);
        int u02 = ave.u0(ave.xi, wueVar);
        if (!this.S) {
            f = this.b0;
        }
        this.w.setTextColor(en2.f(f, u0, u02));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(pm.M(64.0f), 1073741824), i2);
    }

    public void setReorder(boolean z) {
        this.y = z;
        this.d.invalidate();
    }

    @Override
    public void setSelected(boolean z) {
        float f;
        if (this.c0 == z) {
            return;
        }
        this.c0 = z;
        ValueAnimator valueAnimator = this.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.b0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.d0 = ofFloat;
        ofFloat.addUpdateListener(new w7f(this, (byte) 0));
        this.d0.addListener(new gka(this, z, (byte) 9));
        this.d0.setInterpolator(t43.h);
        this.d0.setDuration(320L);
        this.d0.start();
    }

    @Override
    public final void updateColors() {
        float f;
        try {
            TextView textView = this.w;
            float f2 = 1.0f;
            wue wueVar = this.b;
            if (textView != null) {
                int u0 = ave.u0(ave.t6, wueVar);
                int u02 = ave.u0(ave.xi, wueVar);
                if (this.S) {
                    f = 1.0f;
                } else {
                    f = this.b0;
                }
                textView.setTextColor(en2.f(f, u0, u02));
            }
            wf0 wf0Var = this.n;
            if (wf0Var != null) {
                int u03 = ave.u0(ave.t6, wueVar);
                int u04 = ave.u0(ave.xi, wueVar);
                if (!this.S) {
                    f2 = this.b0;
                }
                int f3 = en2.f(f2, u03, u04);
                if (!this.V || f3 != this.a0 || this.T != this.W) {
                    g();
                }
            }
            r7f r7fVar = this.r;
            if (r7fVar != null) {
                r7fVar.b.setColor(ave.u0(ave.xi, wueVar));
                if (wf0Var != null) {
                    wf0Var.invalidate();
                }
            }
            if (this.U != null) {
                int u05 = ave.u0(ave.t6, wueVar);
                this.U.g(ave.q1(0.15f, u05), ave.q1(0.5f, u05), ave.q1(0.6f, u05), ave.q1(0.15f, u05));
                this.U.n = false;
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}

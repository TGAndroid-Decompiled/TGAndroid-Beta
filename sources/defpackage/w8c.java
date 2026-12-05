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
import org.telegram.tgnet.TLRPC;
public final class w8c extends FrameLayout implements evb {
    public boolean E;
    public boolean F;
    public int G;
    public SpannableStringBuilder H;
    public SpannableStringBuilder I;
    public int J;
    public boolean K;
    public boolean L;
    public float M;
    public ValueAnimator N;
    public long O;
    public boolean P;
    public boolean Q;
    public gf6 R;
    public boolean S;
    public boolean T;
    public int U;
    public float V;
    public boolean W;
    public final int a;
    public ValueAnimator a0;
    public final hvb b;
    public nja c;
    public final g7 d;
    public final FrameLayout.LayoutParams e;
    public final un f;
    public final b91 h;
    public final bf0 n;
    public p8c r;
    public final pc0 s;
    public final TextView w;
    public final ImageView x;
    public boolean y;

    public w8c(int i, hvb hvbVar, Context context) {
        super(context);
        this.E = false;
        this.F = false;
        this.G = lvb.U8;
        this.M = 1.0f;
        this.O = 0L;
        this.P = false;
        this.Q = false;
        this.a = i;
        this.b = hvbVar;
        g7 g7Var = new g7(this, context);
        this.d = g7Var;
        g7Var.setWillNotDraw(false);
        g7Var.setOrientation(1);
        addView(g7Var, j0f.d(-1, -1.0f, 119, 1.0f, 0.0f, 0.0f, 0.0f));
        x6f.a(g7Var);
        un unVar = new un(false, false, false);
        this.f = unVar;
        unVar.w(pl.M(11.0f));
        unVar.x(pl.o());
        unVar.u(lvb.v0(lvb.W8, hvbVar));
        unVar.N = pl.q.x;
        unVar.b = 17;
        b91 b91Var = new b91(this, context, hvbVar);
        this.h = b91Var;
        b91Var.setWillNotDraw(false);
        b91Var.setPadding(0, pl.M(4.0f), 0, 0);
        g7Var.addView(b91Var, j0f.r(-1, -2, 17));
        bf0 bf0Var = new bf0(context);
        this.n = bf0Var;
        FrameLayout.LayoutParams e = j0f.e(34, 34, 17);
        this.e = e;
        b91Var.addView(bf0Var, e);
        this.s = new pc0((hvb) null);
        TextView textView = new TextView(context);
        this.w = textView;
        int v0 = lvb.v0(lvb.z6, hvbVar);
        int i2 = lvb.Fi;
        textView.setTextColor(mo2.f(this.V, v0, lvb.v0(i2, hvbVar)));
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        textView.setTypeface(pl.o());
        textView.setMaxLines(3);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        g7Var.addView(textView, j0f.t(-1, -2, 17, 4, 0, 4, 0));
        g7Var.setPadding(0, 0, 0, pl.M(4.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        ShapeDrawable b0 = lvb.b0(pl.M(2.33f), lvb.v0(i2, hvbVar));
        fwb M = jwb.M(i2);
        imageView.setBackground(b0);
        jwb.j(imageView, b0, M, null, hvbVar);
        addView(imageView, j0f.d(6, -1.0f, 115, -3.0f, 3.0f, 0.0f, 3.0f));
        imageView.setTranslationX(-pl.M(3.0f));
        imageView.setVisibility(8);
    }

    private void setLayout(boolean z) {
        float f;
        float f2;
        int M;
        int M2;
        if (this.E == z) {
            return;
        }
        this.E = z;
        if (z) {
            f = 36.0f;
        } else {
            f = 3.0f;
        }
        this.n.setRoundRadius(pl.M(f));
        if (z) {
            f2 = 7.0f;
        } else {
            f2 = 4.0f;
        }
        this.h.setPadding(0, pl.M(f2), 0, 0);
        if (z) {
            M = pl.M(28.0f);
        } else {
            M = pl.M(30.0f);
        }
        FrameLayout.LayoutParams layoutParams = this.e;
        layoutParams.width = M;
        if (z) {
            M2 = pl.M(28.0f);
        } else {
            M2 = pl.M(30.0f);
        }
        layoutParams.height = M2;
    }

    public final void a(long j, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        setLayout(false);
        long j2 = this.O;
        long j3 = tL_forumTopic.id;
        if (j2 == j3) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.Q = false;
        this.O = j3;
        this.P = false;
        String str = tL_forumTopic.title;
        TextView textView = this.w;
        textView.setText(str);
        textView.setVisibility(0);
        int i = tL_forumTopic.id;
        bf0 bf0Var = this.n;
        if (i == 1) {
            this.Q = true;
            bf0Var.b();
            bf0Var.setAnimatedEmojiDrawable(null);
            bf0Var.setImageResource(2131232152);
            bf0Var.setScaleX(0.66f);
            bf0Var.setScaleY(0.66f);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            bf0Var.b();
            bf0Var.setAnimatedEmojiDrawable(em.m(nic.t0, tL_forumTopic.icon_emoji_id, null, 3));
            bf0Var.setScaleX(1.0f);
            bf0Var.setScaleY(1.0f);
        } else {
            bf0Var.setAnimatedEmojiDrawable(null);
            bf0Var.setImageDrawable(tr4.f(tL_forumTopic));
            bf0Var.setScaleX(1.0f);
            bf0Var.setScaleY(1.0f);
        }
        setSelected(z);
        g();
        boolean p2 = kh7.s1(this.a).p2(j, tL_forumTopic.id, null);
        int i2 = tL_forumTopic.unread_count;
        if (tL_forumTopic.unread_mentions_count > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (tL_forumTopic.unread_reactions_count > 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        d(i2, p2, z3, z4, z2);
        boolean z5 = tL_forumTopic.pinned;
        if (this.F != z5) {
            this.F = z5;
        }
        h();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.z6));
    }

    public final void b(boolean z, boolean z2) {
        setLayout(z);
        this.Q = true;
        this.P = true;
        String M0 = ag6.M0(2131747994, null);
        TextView textView = this.w;
        textView.setText(M0);
        textView.setVisibility(0);
        bf0 bf0Var = this.n;
        bf0Var.b();
        bf0Var.setAnimatedEmojiDrawable(null);
        bf0Var.setImageResource(2131231072);
        bf0Var.setScaleX(1.0f);
        bf0Var.setScaleY(1.0f);
        setSelected(z2);
        g();
        h();
        d(0, true, false, false, false);
        if (this.F) {
            this.F = false;
        }
    }

    public final void c(boolean z, boolean z2, boolean z3) {
        int i;
        int i2;
        setLayout(z2);
        this.O = -1L;
        this.Q = true;
        this.P = false;
        if (z) {
            i = 2131753049;
        } else {
            i = 2131754273;
        }
        String M0 = ag6.M0(i, null);
        TextView textView = this.w;
        textView.setText(M0);
        if (z) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        textView.setVisibility(i2);
        bf0 bf0Var = this.n;
        bf0Var.b();
        bf0Var.setAnimatedEmojiDrawable(null);
        if (z) {
            p8c p8cVar = new p8c(getContext());
            p8cVar.b.setColor(lvb.v0(lvb.Fi, this.b));
            bf0Var.setImageDrawable(p8cVar);
            this.r = p8cVar;
        } else {
            bf0Var.setImageResource(2131232496);
            this.r = null;
        }
        bf0Var.setScaleX(1.0f);
        bf0Var.setScaleY(1.0f);
        setSelected(z3);
        g();
        h();
        d(0, true, false, false, false);
        if (this.F) {
            this.F = false;
        }
    }

    public final void d(int i, boolean z, boolean z2, boolean z3, boolean z4) {
        int i2;
        int i3;
        un unVar = this.f;
        if (z3) {
            this.G = lvb.Z5;
            SpannableStringBuilder spannableStringBuilder = this.I;
            if (spannableStringBuilder == null) {
                spannableStringBuilder = new SpannableStringBuilder("❤️");
                no2 no2Var = new no2(2131231970, 0);
                no2Var.I = 0.8f;
                no2Var.J = 0.8f;
                no2Var.H = 0.5f;
                no2Var.r = -pl.M(3.0f);
                no2Var.s = 0.0f;
                spannableStringBuilder.setSpan(no2Var, 0, spannableStringBuilder.length(), 33);
                this.I = spannableStringBuilder;
            }
            unVar.t(spannableStringBuilder, z4, true);
        } else if (z2) {
            if (z) {
                i3 = lvb.V8;
            } else {
                i3 = lvb.U8;
            }
            this.G = i3;
            SpannableStringBuilder spannableStringBuilder2 = this.H;
            if (spannableStringBuilder2 == null) {
                spannableStringBuilder2 = new SpannableStringBuilder("@");
                no2 no2Var2 = new no2(2131231971, 0);
                no2Var2.I = 0.8f;
                no2Var2.J = 0.8f;
                no2Var2.H = 0.5f;
                no2Var2.r = -pl.M(3.0f);
                no2Var2.s = 0.0f;
                spannableStringBuilder2.setSpan(no2Var2, 0, 1, 33);
                this.H = spannableStringBuilder2;
            }
            unVar.t(spannableStringBuilder2, z4, true);
        } else if (i > 0) {
            if (z) {
                i2 = lvb.V8;
            } else {
                i2 = lvb.U8;
            }
            this.G = i2;
            unVar.t(ag6.E(i, ','), z4, true);
        } else {
            this.G = lvb.V8;
            unVar.t("", z4, true);
        }
        if (z4 && (this.J < i || ((!this.K && z2) || (!this.L && z3)))) {
            ValueAnimator valueAnimator = this.N;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.N = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.N = ofFloat;
            ofFloat.addUpdateListener(new u8c(this, (byte) 1));
            this.N.addListener(new kcb(this, (byte) 13));
            a10.o(2.0f, this.N);
            this.N.setDuration(200L);
            this.N.start();
        }
        this.J = i;
        this.K = z2;
        this.L = z3;
        this.h.invalidate();
    }

    public final void e() {
        setLayout(false);
        this.O = -1L;
        this.Q = true;
        this.P = false;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x");
        int M = pl.M(38.0f);
        TextView textView = this.w;
        jf6 jf6Var = new jf6(M, textView);
        jf6Var.e = 0.75f;
        spannableStringBuilder.setSpan(jf6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        bf0 bf0Var = this.n;
        bf0Var.b();
        bf0Var.setAnimatedEmojiDrawable(null);
        gf6 gf6Var = this.R;
        if (gf6Var == null) {
            hvb hvbVar = this.b;
            gf6 gf6Var2 = new gf6(hvbVar);
            this.R = gf6Var2;
            gf6Var2.j(38.0f);
            this.R.setCallback(bf0Var);
            int v0 = lvb.v0(lvb.z6, hvbVar);
            this.R.g(lvb.p1(0.15f, v0), lvb.p1(0.5f, v0), lvb.p1(0.6f, v0), lvb.p1(0.15f, v0));
            gf6Var = this.R;
            gf6Var.n = false;
        }
        bf0Var.setImageDrawable(gf6Var);
        bf0Var.setScaleX(1.0f);
        bf0Var.setScaleY(1.0f);
        setSelected(false);
        g();
        d(0, true, false, false, false);
        if (this.F) {
            this.F = false;
        }
        h();
    }

    public final void f(TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        boolean z2;
        boolean z3;
        setLayout(true);
        this.P = false;
        this.Q = false;
        long n = uh3.n(tL_forumTopic.from_id);
        if (n == this.O) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.O = n;
        String k = uh3.k(nic.t0, n);
        TextView textView = this.w;
        textView.setText(k);
        textView.setVisibility(0);
        int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        bf0 bf0Var = this.n;
        pc0 pc0Var = this.s;
        int i2 = this.a;
        if (i >= 0) {
            TLRPC.User X1 = kh7.s1(i2).X1(Long.valueOf(n));
            pc0Var.q(X1);
            bf0Var.g(X1, pc0Var);
        } else {
            TLRPC.Chat M0 = kh7.s1(i2).M0(Long.valueOf(-n));
            pc0Var.p(M0);
            bf0Var.g(M0, pc0Var);
        }
        bf0Var.setScaleX(1.0f);
        bf0Var.setScaleY(1.0f);
        h();
        setSelected(z);
        int i3 = tL_forumTopic.unread_count;
        if (tL_forumTopic.unread_reactions_count > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        d(i3, false, false, z3, z2);
        if (this.F) {
            this.F = false;
        }
    }

    public final void g() {
        float f;
        int i = lvb.z6;
        hvb hvbVar = this.b;
        int v0 = lvb.v0(i, hvbVar);
        int v02 = lvb.v0(lvb.Fi, hvbVar);
        if (this.P) {
            f = 1.0f;
        } else {
            f = this.V;
        }
        int f2 = mo2.f(f, v0, v02);
        this.S = true;
        this.U = f2;
        boolean z = this.Q;
        this.T = z;
        bf0 bf0Var = this.n;
        if (!z) {
            bf0Var.setColorFilter(null);
        } else {
            bf0Var.setColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
        }
        bf0Var.setEmojiColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
        bf0Var.invalidate();
    }

    public final void h() {
        int i;
        float f = 1.0f;
        float f2 = (1.0f - this.V) * (-pl.M(3.0f));
        ImageView imageView = this.x;
        imageView.setTranslationX(f2);
        if (this.V <= 0.0f) {
            i = 8;
        } else {
            i = 0;
        }
        imageView.setVisibility(i);
        int i2 = lvb.z6;
        hvb hvbVar = this.b;
        int v0 = lvb.v0(i2, hvbVar);
        int v02 = lvb.v0(lvb.Fi, hvbVar);
        if (!this.P) {
            f = this.V;
        }
        this.w.setTextColor(mo2.f(f, v0, v02));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(pl.M(64.0f), 1073741824), i2);
    }

    public void setReorder(boolean z) {
        this.y = z;
        this.d.invalidate();
    }

    @Override
    public void setSelected(boolean z) {
        float f;
        if (this.W == z) {
            return;
        }
        this.W = z;
        ValueAnimator valueAnimator = this.a0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.V;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.a0 = ofFloat;
        ofFloat.addUpdateListener(new u8c(this, (byte) 0));
        this.a0.addListener(new b8a((byte) 11, this, z));
        this.a0.setInterpolator(j63.h);
        this.a0.setDuration(320L);
        this.a0.start();
    }

    @Override
    public final void updateColors() {
        float f;
        try {
            TextView textView = this.w;
            float f2 = 1.0f;
            hvb hvbVar = this.b;
            if (textView != null) {
                int v0 = lvb.v0(lvb.z6, hvbVar);
                int v02 = lvb.v0(lvb.Fi, hvbVar);
                if (this.P) {
                    f = 1.0f;
                } else {
                    f = this.V;
                }
                textView.setTextColor(mo2.f(f, v0, v02));
            }
            bf0 bf0Var = this.n;
            if (bf0Var != null) {
                int v03 = lvb.v0(lvb.z6, hvbVar);
                int v04 = lvb.v0(lvb.Fi, hvbVar);
                if (!this.P) {
                    f2 = this.V;
                }
                int f3 = mo2.f(f2, v03, v04);
                if (!this.S || f3 != this.U || this.Q != this.T) {
                    g();
                }
            }
            p8c p8cVar = this.r;
            if (p8cVar != null) {
                p8cVar.b.setColor(lvb.v0(lvb.Fi, hvbVar));
                if (bf0Var != null) {
                    bf0Var.invalidate();
                }
            }
            if (this.R != null) {
                int v05 = lvb.v0(lvb.z6, hvbVar);
                this.R.g(lvb.p1(0.15f, v05), lvb.p1(0.5f, v05), lvb.p1(0.6f, v05), lvb.p1(0.15f, v05));
                this.R.n = false;
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}

package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class x3c extends FrameLayout implements hqb {
    public boolean E;
    public gc0 F;
    public float G;
    public boolean H;
    public ValueAnimator I;
    public int J;
    public int K;
    public ValueAnimator L;
    public int M;
    public final int a;
    public final kqb b;
    public ffa c;
    public final s76 d;
    public final gn e;
    public final sm4 f;
    public final ImageView h;
    public boolean n;
    public final lm r;
    public boolean s;
    public int w;
    public long x;
    public boolean y;

    public x3c(int i, kqb kqbVar, Context context) {
        super(context);
        this.r = new lm(360L, this, t43.h);
        this.s = false;
        this.y = false;
        this.E = false;
        this.J = pqb.U8;
        this.M = 0;
        this.a = i;
        this.b = kqbVar;
        setClipChildren(false);
        setClipToPadding(false);
        s76 s76Var = new s76(context, kqbVar);
        this.d = s76Var;
        s76Var.setTextSize(1, 14.0f);
        s76Var.setTypeface(gl.o());
        addView(s76Var, que.d(-2, -2.0f, 19, 11.0f, 0.0f, 11.0f, 0.0f));
        g1f.a(s76Var);
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        addView(imageView, que.e(34, 34, 17));
        gn gnVar = new gn(false, false, false);
        this.e = gnVar;
        gnVar.w(gl.M(11.0f));
        gnVar.x(gl.o());
        gnVar.N = gl.q.x;
        gnVar.b = 17;
        sm4 sm4Var = new sm4(this, context, kqbVar);
        this.f = sm4Var;
        addView(sm4Var, que.d(-2, -2.0f, 21, 4.66f, 0.0f, 11.0f, 0.0f));
        g1f.a(sm4Var);
        h();
    }

    private int getMeasuringWidth() {
        int i;
        gn gnVar = this.e;
        int max = (int) Math.max(gl.M(16.66f), gnVar.d + gl.M(10.0f));
        int measuredWidth = this.d.getMeasuredWidth() + gl.M(11.0f);
        if (gnVar.d > 0.0f) {
            i = gl.M(4.66f) + max;
        } else {
            i = 0;
        }
        return gl.M(11.0f) + measuredWidth + i + this.M;
    }

    public int getTextColor() {
        float f;
        int i = pqb.z6;
        kqb kqbVar = this.b;
        int v0 = pqb.v0(i, kqbVar);
        int v02 = pqb.v0(pqb.Fi, kqbVar);
        if (this.y) {
            f = 1.0f;
        } else {
            f = this.G;
        }
        return en2.f(f, v0, v02);
    }

    private void setLayout(boolean z) {
        if (this.E == z) {
            return;
        }
        this.E = z;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.z6));
        hashSet.add(Integer.valueOf(pqb.Fi));
    }

    public final void b(long j, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        boolean z2;
        String str;
        setLayout(false);
        long j2 = this.x;
        long j3 = tL_forumTopic.id;
        if (j2 == j3) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.x = j3;
        this.h.setVisibility(8);
        s76 s76Var = this.d;
        s76Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (tL_forumTopic.id == 1) {
            spannableStringBuilder.append((CharSequence) "#");
            if (tL_forumTopic.hidden) {
                str = "\u200b";
            } else {
                str = " ";
            }
            spannableStringBuilder.append((CharSequence) str);
            fn2 fn2Var = new fn2(2131232152, 0);
            fn2Var.I = 0.66f;
            fn2Var.J = 0.66f;
            spannableStringBuilder.setSpan(fn2Var, 0, 1, 18);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            spannableStringBuilder.append((CharSequence) "x ");
            spannableStringBuilder.setSpan(new gm(tL_forumTopic.icon_emoji_id, s76Var.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        if (!tL_forumTopic.hidden) {
            spannableStringBuilder.append((CharSequence) tL_forumTopic.title);
        }
        s76Var.setText(spannableStringBuilder);
        setSelected(z);
        h();
        e(tL_forumTopic.unread_count, ce7.s1(this.a).p2(j, this.x, null), z2);
        boolean z3 = tL_forumTopic.pinned;
        if (this.s != z3) {
            this.s = z3;
        }
    }

    public final void c() {
        setLayout(false);
        this.x = 0L;
        this.y = true;
        this.h.setVisibility(8);
        s76 s76Var = this.d;
        s76Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("e\u200b");
        spannableStringBuilder.setSpan(new fn2(2131231911, 0), 0, 1, 33);
        s76Var.setText(spannableStringBuilder);
        setSelected(false);
        h();
        e(0, true, false);
        if (this.s) {
            this.s = false;
        }
    }

    public final void d(boolean z, boolean z2, boolean z3) {
        int i;
        int i2;
        setLayout(z2);
        this.x = 0L;
        this.y = false;
        int i3 = 8;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        ImageView imageView = this.h;
        imageView.setVisibility(i);
        if (z) {
            u3c u3cVar = new u3c(getContext());
            u3cVar.b.setColor(pqb.v0(pqb.Fi, this.b));
            imageView.setImageDrawable(u3cVar);
            i2 = 2131753049;
        } else {
            i2 = 2131754274;
        }
        String M0 = sc6.M0(i2, null);
        s76 s76Var = this.d;
        s76Var.setText(M0);
        if (!z) {
            i3 = 0;
        }
        s76Var.setVisibility(i3);
        setSelected(z3);
        h();
        e(0, true, false);
        if (this.s) {
            this.s = false;
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.d) {
            canvas.save();
            float d = this.r.d(this.n);
            if (d > 0.0f) {
                if (this.c == null) {
                    this.c = new ffa(this);
                }
                canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
                this.c.a(canvas, d);
                canvas.translate((-getWidth()) / 2.0f, (-getHeight()) / 2.0f);
            }
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(int i, boolean z, boolean z2) {
        int i2;
        gn gnVar = this.e;
        if (i > 0) {
            if (z) {
                i2 = pqb.V8;
            } else {
                i2 = pqb.U8;
            }
            this.J = i2;
            gnVar.t(sc6.E(i, ','), z2, true);
        } else {
            this.J = pqb.V8;
            gnVar.t("", z2, true);
        }
        if (z2 && this.K < i) {
            ValueAnimator valueAnimator = this.L;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.L = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.L = ofFloat;
            ofFloat.addUpdateListener(new v3c(this, (byte) 0));
            this.L.addListener(new epb(this, (byte) 6));
            b00.o(2.0f, this.L);
            this.L.setDuration(200L);
            this.L.start();
        }
        this.K = i;
        this.f.invalidate();
        if (getMeasuringWidth() != getMeasuredWidth()) {
            requestLayout();
        }
    }

    public final void f() {
        setLayout(false);
        this.x = -1L;
        this.h.setVisibility(8);
        s76 s76Var = this.d;
        s76Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x");
        cc6 cc6Var = new cc6(gl.M(42.0f), s76Var);
        cc6Var.e = 0.95f;
        spannableStringBuilder.setSpan(cc6Var, 0, 1, 33);
        s76Var.setText(spannableStringBuilder);
        setSelected(false);
        h();
        e(0, true, false);
        if (this.s) {
            this.s = false;
        }
    }

    public final void g(long j, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        boolean z2;
        setLayout(true);
        long n = fg3.n(tL_forumTopic.from_id);
        if (this.x == n) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.x = n;
        this.h.setVisibility(8);
        s76 s76Var = this.d;
        s76Var.setVisibility(0);
        gc0 gc0Var = this.F;
        int i = this.a;
        if (gc0Var == null) {
            gc0 gc0Var2 = new gc0(18.0f, i, s76Var);
            this.F = gc0Var2;
            gc0Var2.w = false;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TLObject b2 = ce7.s1(i).b2(n);
        if (b2 != null) {
            spannableStringBuilder.append((CharSequence) "x  ");
            gc0 gc0Var3 = this.F;
            rb0 rb0Var = gc0Var3.c;
            rb0Var.o(b2);
            gc0Var3.b.U(b2, rb0Var, null);
            spannableStringBuilder.setSpan(this.F, 0, 1, 33);
        }
        spannableStringBuilder.append((CharSequence) fg3.k(pdc.t0, n));
        s76Var.setText(TextUtils.ellipsize(spannableStringBuilder, s76Var.getPaint(), gl.M(150.0f), TextUtils.TruncateAt.END));
        setSelected(z);
        e(tL_forumTopic.unread_count, ce7.s1(i).p2(j, n, null), z2);
        if (this.s) {
            this.s = false;
        }
    }

    public long getTopicId() {
        return this.x;
    }

    public final void h() {
        int textColor = getTextColor();
        s76 s76Var = this.d;
        s76Var.setTextColor(textColor);
        s76Var.setEmojiColor(textColor);
        this.f.invalidate();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int i6 = i4 - i2;
        ImageView imageView = this.h;
        int measuredWidth = (i5 - imageView.getMeasuredWidth()) / 2;
        int measuredHeight = (i6 - imageView.getMeasuredHeight()) / 2;
        imageView.layout(measuredWidth, measuredHeight, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight() + measuredHeight);
        int M = gl.M(11.0f);
        int i7 = i6 / 2;
        s76 s76Var = this.d;
        s76Var.layout(M, i7 - (s76Var.getMeasuredHeight() / 2), s76Var.getMeasuredWidth() + gl.M(11.0f), (s76Var.getMeasuredHeight() / 2) + i7);
        int i8 = (this.e.d > 0.0f ? 1 : (this.e.d == 0.0f ? 0 : -1));
        sm4 sm4Var = this.f;
        if (i8 > 0) {
            sm4Var.layout(((i5 - gl.M(11.0f)) - this.M) - sm4Var.getMeasuredWidth(), i7 - (sm4Var.getMeasuredHeight() / 2), (i5 - gl.M(11.0f)) - this.M, (sm4Var.getMeasuredHeight() / 2) + i7);
        } else {
            int M2 = gl.M(11.0f);
            int M3 = gl.M(4.66f);
            int measuredWidth2 = s76Var.getMeasuredWidth() + gl.M(11.0f);
            sm4Var.layout(M3 + s76Var.getMeasuredWidth() + M2, i7 - (sm4Var.getMeasuredHeight() / 2), sm4Var.getMeasuredWidth() + gl.M(4.66f) + measuredWidth2, (sm4Var.getMeasuredHeight() / 2) + i7);
        }
        if (this.w != 0 && sm4Var.getLeft() != this.w) {
            sm4Var.setTranslationX((-sm4Var.getLeft()) + this.w);
            sm4Var.animate().translationX(0.0f).setDuration(320L).setInterpolator(t43.h).start();
        }
        this.w = sm4Var.getLeft();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.d.measure(i, i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(getMeasuringWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(36.0f), 1073741824));
    }

    public void setReorder(boolean z) {
        this.n = z;
        invalidate();
    }

    @Override
    public void setSelected(boolean z) {
        float f;
        if (this.H == z) {
            return;
        }
        this.H = z;
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.G;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.I = ofFloat;
        ofFloat.addUpdateListener(new v3c(this, (byte) 1));
        this.I.addListener(new t3a((byte) 10, this, z));
        this.I.setInterpolator(t43.h);
        this.I.setDuration(320L);
        this.I.start();
    }

    @Override
    public final void updateColors() {
        try {
            if (this.d != null && this.f != null) {
                h();
            }
            ImageView imageView = this.h;
            if (imageView != null && (imageView.getDrawable() instanceof u3c)) {
                ((u3c) imageView.getDrawable()).b.setColor(pqb.v0(pqb.Fi, this.b));
                imageView.invalidate();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}

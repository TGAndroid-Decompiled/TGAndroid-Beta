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
public final class y8c extends FrameLayout implements kvb {
    public boolean E;
    public jd0 F;
    public float G;
    public boolean H;
    public ValueAnimator I;
    public int J;
    public int K;
    public ValueAnimator L;
    public int M;
    public final int a;
    public final nvb b;
    public yja c;
    public final db6 d;
    public final zn e;
    public final yo4 f;
    public final ImageView h;
    public boolean n;
    public final zm r;
    public boolean s;
    public int w;
    public long x;
    public boolean y;

    public y8c(int i, nvb nvbVar, Context context) {
        super(context);
        this.r = new zm(360L, this, n63.h);
        this.s = false;
        this.y = false;
        this.E = false;
        this.J = svb.U8;
        this.M = 0;
        this.a = i;
        this.b = nvbVar;
        setClipChildren(false);
        setClipToPadding(false);
        db6 db6Var = new db6(context, nvbVar);
        this.d = db6Var;
        db6Var.setTextSize(1, 14.0f);
        db6Var.setTypeface(ul.o());
        addView(db6Var, n0f.d(-2, -2.0f, 19, 11.0f, 0.0f, 11.0f, 0.0f));
        b7f.a(db6Var);
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        addView(imageView, n0f.e(34, 34, 17));
        zn znVar = new zn(false, false, false);
        this.e = znVar;
        znVar.w(ul.M(11.0f));
        znVar.x(ul.o());
        znVar.N = ul.q.x;
        znVar.b = 17;
        yo4 yo4Var = new yo4(this, context, nvbVar);
        this.f = yo4Var;
        addView(yo4Var, n0f.d(-2, -2.0f, 21, 4.66f, 0.0f, 11.0f, 0.0f));
        b7f.a(yo4Var);
        h();
    }

    private int getMeasuringWidth() {
        int i;
        zn znVar = this.e;
        int max = (int) Math.max(ul.M(16.66f), znVar.d + ul.M(10.0f));
        int measuredWidth = this.d.getMeasuredWidth() + ul.M(11.0f);
        if (znVar.d > 0.0f) {
            i = ul.M(4.66f) + max;
        } else {
            i = 0;
        }
        return ul.M(11.0f) + measuredWidth + i + this.M;
    }

    public int getTextColor() {
        float f;
        int i = svb.z6;
        nvb nvbVar = this.b;
        int w0 = svb.w0(i, nvbVar);
        int w02 = svb.w0(svb.Di, nvbVar);
        if (this.y) {
            f = 1.0f;
        } else {
            f = this.G;
        }
        return qo2.f(f, w0, w02);
    }

    private void setLayout(boolean z) {
        if (this.E == z) {
            return;
        }
        this.E = z;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.z6));
        hashSet.add(Integer.valueOf(svb.Di));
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
        db6 db6Var = this.d;
        db6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (tL_forumTopic.id == 1) {
            spannableStringBuilder.append((CharSequence) "#");
            if (tL_forumTopic.hidden) {
                str = "\u200b";
            } else {
                str = " ";
            }
            spannableStringBuilder.append((CharSequence) str);
            ro2 ro2Var = new ro2(2131232152, 0);
            ro2Var.I = 0.66f;
            ro2Var.J = 0.66f;
            spannableStringBuilder.setSpan(ro2Var, 0, 1, 18);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            spannableStringBuilder.append((CharSequence) "x ");
            spannableStringBuilder.setSpan(new um(tL_forumTopic.icon_emoji_id, db6Var.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        if (!tL_forumTopic.hidden) {
            spannableStringBuilder.append((CharSequence) tL_forumTopic.title);
        }
        db6Var.setText(spannableStringBuilder);
        setSelected(z);
        h();
        e(tL_forumTopic.unread_count, qh7.s1(this.a).p2(j, this.x, null), z2);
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
        db6 db6Var = this.d;
        db6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("e\u200b");
        spannableStringBuilder.setSpan(new ro2(2131231911, 0), 0, 1, 33);
        db6Var.setText(spannableStringBuilder);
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
            v8c v8cVar = new v8c(getContext());
            v8cVar.b.setColor(svb.w0(svb.Di, this.b));
            imageView.setImageDrawable(v8cVar);
            i2 = 2131753050;
        } else {
            i2 = 2131754274;
        }
        String M0 = fg6.M0(i2, null);
        db6 db6Var = this.d;
        db6Var.setText(M0);
        if (!z) {
            i3 = 0;
        }
        db6Var.setVisibility(i3);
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
                    this.c = new yja(this);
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
        zn znVar = this.e;
        if (i > 0) {
            if (z) {
                i2 = svb.V8;
            } else {
                i2 = svb.U8;
            }
            this.J = i2;
            znVar.t(fg6.E(i, ','), z2, true);
        } else {
            this.J = svb.V8;
            znVar.t("", z2, true);
        }
        if (z2 && this.K < i) {
            ValueAnimator valueAnimator = this.L;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.L = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.L = ofFloat;
            ofFloat.addUpdateListener(new w8c(this, (byte) 0));
            this.L.addListener(new tcb(this, (byte) 12));
            f10.o(2.0f, this.L);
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
        db6 db6Var = this.d;
        db6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x");
        of6 of6Var = new of6(ul.M(42.0f), db6Var);
        of6Var.e = 0.95f;
        spannableStringBuilder.setSpan(of6Var, 0, 1, 33);
        db6Var.setText(spannableStringBuilder);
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
        long n = ai3.n(tL_forumTopic.from_id);
        if (this.x == n) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.x = n;
        this.h.setVisibility(8);
        db6 db6Var = this.d;
        db6Var.setVisibility(0);
        jd0 jd0Var = this.F;
        int i = this.a;
        if (jd0Var == null) {
            jd0 jd0Var2 = new jd0(18.0f, i, db6Var);
            this.F = jd0Var2;
            jd0Var2.w = false;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TLObject b2 = qh7.s1(i).b2(n);
        if (b2 != null) {
            spannableStringBuilder.append((CharSequence) "x  ");
            jd0 jd0Var3 = this.F;
            uc0 uc0Var = jd0Var3.c;
            uc0Var.o(b2);
            jd0Var3.b.U(b2, uc0Var, null);
            spannableStringBuilder.setSpan(this.F, 0, 1, 33);
        }
        spannableStringBuilder.append((CharSequence) ai3.k(uic.t0, n));
        db6Var.setText(TextUtils.ellipsize(spannableStringBuilder, db6Var.getPaint(), ul.M(150.0f), TextUtils.TruncateAt.END));
        setSelected(z);
        e(tL_forumTopic.unread_count, qh7.s1(i).p2(j, n, null), z2);
        if (this.s) {
            this.s = false;
        }
    }

    public long getTopicId() {
        return this.x;
    }

    public final void h() {
        int textColor = getTextColor();
        db6 db6Var = this.d;
        db6Var.setTextColor(textColor);
        db6Var.setEmojiColor(textColor);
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
        int M = ul.M(11.0f);
        int i7 = i6 / 2;
        db6 db6Var = this.d;
        db6Var.layout(M, i7 - (db6Var.getMeasuredHeight() / 2), db6Var.getMeasuredWidth() + ul.M(11.0f), (db6Var.getMeasuredHeight() / 2) + i7);
        int i8 = (this.e.d > 0.0f ? 1 : (this.e.d == 0.0f ? 0 : -1));
        yo4 yo4Var = this.f;
        if (i8 > 0) {
            yo4Var.layout(((i5 - ul.M(11.0f)) - this.M) - yo4Var.getMeasuredWidth(), i7 - (yo4Var.getMeasuredHeight() / 2), (i5 - ul.M(11.0f)) - this.M, (yo4Var.getMeasuredHeight() / 2) + i7);
        } else {
            int M2 = ul.M(11.0f);
            int M3 = ul.M(4.66f);
            int measuredWidth2 = db6Var.getMeasuredWidth() + ul.M(11.0f);
            yo4Var.layout(M3 + db6Var.getMeasuredWidth() + M2, i7 - (yo4Var.getMeasuredHeight() / 2), yo4Var.getMeasuredWidth() + ul.M(4.66f) + measuredWidth2, (yo4Var.getMeasuredHeight() / 2) + i7);
        }
        if (this.w != 0 && yo4Var.getLeft() != this.w) {
            yo4Var.setTranslationX((-yo4Var.getLeft()) + this.w);
            yo4Var.animate().translationX(0.0f).setDuration(320L).setInterpolator(n63.h).start();
        }
        this.w = yo4Var.getLeft();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.d.measure(i, i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(getMeasuringWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(36.0f), 1073741824));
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
        ofFloat.addUpdateListener(new w8c(this, (byte) 1));
        this.I.addListener(new m8a((byte) 10, this, z));
        this.I.setInterpolator(n63.h);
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
            if (imageView != null && (imageView.getDrawable() instanceof v8c)) {
                ((v8c) imageView.getDrawable()).b.setColor(svb.w0(svb.Di, this.b));
                imageView.invalidate();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}

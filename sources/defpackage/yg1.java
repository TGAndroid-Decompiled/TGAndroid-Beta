package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public abstract class yg1 extends FrameLayout implements c6c {
    public final hn H;
    public float I;
    public ValueAnimator J;
    public boolean K;
    public boolean L;
    public final hn M;
    public boolean a;
    public final f6c b;
    public final t3b c;
    public final ImageView d;
    public final ql2 e;
    public final ko f;
    public final Drawable[] h;
    public float n;
    public boolean r;
    public ValueAnimator s;
    public TLRPC.TL_username w;
    public boolean x;
    public long y;

    public yg1(Context context, f6c f6cVar) {
        super(context);
        this.a = false;
        this.H = new hn(300L, this, i83.f);
        this.M = new hn(400L, this, i83.h);
        this.b = f6cVar;
        m7c.h(j6c.X5, f6cVar, this);
        t3b t3bVar = new t3b(getContext());
        this.c = t3bVar;
        t3bVar.setTextSize(16);
        m7c.W(t3bVar, j6c.A6, f6cVar);
        t3bVar.setEllipsizeByGradient(true);
        addView(t3bVar, zdf.d(-1, -2.0f, 48, 70.0f, 9.0f, 0.0f, 50.0f));
        ImageView imageView = new ImageView(getContext());
        this.d = imageView;
        ql2 ql2Var = new ql2(cm.M(7.0f), cm.M(1.35f), j6c.u0(j6c.h6, f6cVar));
        this.e = ql2Var;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageDrawable(ql2Var);
        imageView.setAlpha(0.0f);
        imageView.setVisibility(0);
        ql2Var.setBounds(0, 0, cm.M(14.0f), cm.M(14.0f));
        addView(imageView, zdf.d(14, 14.0f, 48, 70.0f, 35.0f, 0.0f, 0.0f));
        ko koVar = new ko(getContext(), false, true, true);
        this.f = koVar;
        koVar.setTextColor(j6c.u0(j6c.t6, f6cVar));
        koVar.b(0.4f, 120L, i83.g);
        koVar.setTextSize(cm.M(13.0f));
        addView(koVar, zdf.d(-1, -2.0f, 48, 70.0f, 23.0f, 0.0f, 0.0f));
        Drawable[] drawableArr = {context.getDrawable(2131232219).mutate(), context.getDrawable(2131232220).mutate()};
        this.h = drawableArr;
        Drawable drawable = drawableArr[0];
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        drawable.setColorFilter(new PorterDuffColorFilter(-1, mode));
        drawableArr[1].setColorFilter(new PorterDuffColorFilter(-1, mode));
        ch1.L.setColor(j6c.u0(j6c.xi, f6cVar));
        ch1.M.setColor(j6c.u0(j6c.P8, f6cVar));
    }

    public final void a(TLRPC.TL_username tL_username, boolean z, boolean z2, long j) {
        boolean z3;
        int i;
        boolean z4;
        int i2;
        this.w = tL_username;
        this.x = z;
        this.y = j;
        invalidate();
        if (this.w == null) {
            this.K = false;
            this.L = false;
            return;
        }
        this.K = tL_username.active;
        if (j == 0 && tL_username.editable) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.L = z3;
        b(tL_username.username);
        boolean z5 = this.a;
        boolean z6 = this.L;
        ko koVar = this.f;
        if (z5) {
            if (z6) {
                i2 = 2131743168;
            } else if (this.K) {
                i2 = 2131743169;
            } else {
                i2 = 2131743167;
            }
            koVar.c(on6.M0(i2, null), z2, !this.K);
        } else {
            if (z6) {
                i = 2131743172;
            } else if (this.K) {
                i = 2131743173;
            } else {
                i = 2131743171;
            }
            koVar.c(on6.M0(i, null), z2, !this.K);
        }
        if (!this.K && !this.L) {
            z4 = false;
        } else {
            z4 = true;
        }
        ValueAnimator valueAnimator = this.J;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.J = null;
        }
        float f = 0.0f;
        if (z2) {
            float f2 = this.I;
            if (z4) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.J = ofFloat;
            ofFloat.addUpdateListener(new xg1(this, (byte) 1));
            this.J.setDuration(120L);
            this.J.setInterpolator(i83.g);
            this.J.start();
            return;
        }
        if (z4) {
            f = 1.0f;
        }
        this.I = f;
        int i3 = j6c.t6;
        f6c f6cVar = this.b;
        int f3 = lq2.f(this.I, j6c.u0(i3, f6cVar), j6c.u0(j6c.h6, f6cVar));
        this.e.b(f3);
        koVar.setTextColor(f3);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.xi));
        hashSet.add(Integer.valueOf(j6c.P8));
        hashSet.add(Integer.valueOf(j6c.t6));
        hashSet.add(Integer.valueOf(j6c.h6));
    }

    public final void b(String str) {
        if (this.L) {
            str = getUsernameEditable();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        t3b t3bVar = this.c;
        if (isEmpty) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("@");
            SpannableString spannableString = new SpannableString(on6.M0(2131743170, null));
            spannableString.setSpan(new bw4(j6c.B6, this.b), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            t3bVar.l(spannableStringBuilder, false);
            return;
        }
        t3bVar.l("@" + str, false);
    }

    public String getUsernameEditable() {
        return null;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        super.onDraw(canvas);
        if (this.K) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = this.M.e(false, f);
        int i = (e > 1.0f ? 1 : (e == 1.0f ? 0 : -1));
        Drawable[] drawableArr = this.h;
        if (i < 0) {
            f3 = 0.0f;
            canvas.drawCircle(cm.M(35.0f), cm.M(29.0f), cm.M(16.0f), ch1.M);
            drawableArr[1].setAlpha((int) ((1.0f - e) * 255.0f));
            f2 = 255.0f;
            drawableArr[1].setBounds(fr1.z(2, cm.M(35.0f), drawableArr[1]), fr1.y(2, cm.M(29.0f), drawableArr[1]), fr1.w(2, cm.M(35.0f), drawableArr[1]), fr1.j(2, cm.M(29.0f), drawableArr[1]));
            drawableArr[1].draw(canvas);
        } else {
            f2 = 255.0f;
            f3 = 0.0f;
        }
        if (e > f3) {
            Paint paint = ch1.L;
            int i2 = (int) (e * f2);
            paint.setAlpha(i2);
            canvas.drawCircle(cm.M(35.0f), cm.M(29.0f), cm.M(16.0f) * e, paint);
            drawableArr[0].setAlpha(i2);
            drawableArr[0].setBounds(fr1.z(2, cm.M(35.0f), drawableArr[0]), fr1.y(2, cm.M(29.0f), drawableArr[0]), fr1.w(2, cm.M(35.0f), drawableArr[0]), fr1.j(2, cm.M(29.0f), drawableArr[0]));
            drawableArr[0].draw(canvas);
        }
        if (this.x) {
            f4 = 1.0f;
        } else {
            f4 = f3;
        }
        float e2 = this.H.e(false, f4);
        if (e2 > f3) {
            int alpha = j6c.h0.getAlpha();
            j6c.h0.setAlpha((int) (alpha * e2));
            canvas.drawRect(cm.M(70.0f), getHeight() - 1, getWidth(), getHeight(), j6c.h0);
            j6c.h0.setAlpha(alpha);
        }
        Paint paint2 = ch1.N;
        paint2.setColor(j6c.v0(null, j6c.Di, false));
        paint2.setAlpha((int) (paint2.getAlpha() * e));
        RectF rectF = cm.P;
        rectF.set(getWidth() - cm.M(37.0f), cm.M(25.0f), getWidth() - cm.M(21.0f), cm.M(27.0f));
        canvas.drawRoundRect(rectF, cm.M(0.3f), cm.M(0.3f), paint2);
        rectF.set(getWidth() - cm.M(37.0f), cm.M(31.0f), getWidth() - cm.M(21.0f), cm.M(33.0f));
        canvas.drawRoundRect(rectF, cm.M(0.3f), cm.M(0.3f), paint2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(58.0f), 1073741824));
    }

    public void setLoading(boolean z) {
        float f;
        if (this.r != z) {
            this.r = z;
            ValueAnimator valueAnimator = this.s;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.d.setVisibility(0);
            float f2 = this.n;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.s = ofFloat;
            ofFloat.addUpdateListener(new xg1(this, (byte) 0));
            this.s.addListener(new a8((byte) 11, this, z));
            this.s.setInterpolator(i83.g);
            this.s.setDuration(200L);
            this.s.start();
        }
    }

    @Override
    public final void updateColors() {
        ql2 ql2Var;
        ko koVar;
        f6c f6cVar = this.b;
        try {
            ch1.L.setColor(j6c.u0(j6c.xi, f6cVar));
            ch1.M.setColor(j6c.u0(j6c.P8, f6cVar));
            ValueAnimator valueAnimator = this.J;
            if ((valueAnimator == null || !valueAnimator.isRunning()) && (ql2Var = this.e) != null && (koVar = this.f) != null) {
                int f = lq2.f(this.I, j6c.u0(j6c.t6, f6cVar), j6c.u0(j6c.h6, f6cVar));
                ql2Var.b(f);
                koVar.setTextColor(f);
            }
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}

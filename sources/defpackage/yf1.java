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
public abstract class yf1 extends FrameLayout implements kvb {
    public final zm E;
    public float F;
    public ValueAnimator G;
    public boolean H;
    public boolean I;
    public final zm J;
    public boolean a;
    public final nvb b;
    public final tta c;
    public final ImageView d;
    public final xj2 e;
    public final ao f;
    public final Drawable[] h;
    public float n;
    public boolean r;
    public ValueAnimator s;
    public TLRPC.TL_username w;
    public boolean x;
    public long y;

    public yf1(Context context, nvb nvbVar) {
        super(context);
        this.a = false;
        this.E = new zm(300L, this, n63.f);
        this.J = new zm(400L, this, n63.h);
        this.b = nvbVar;
        qwb.h(svb.d6, nvbVar, this);
        tta ttaVar = new tta(getContext());
        this.c = ttaVar;
        ttaVar.setTextSize(16);
        qwb.W(ttaVar, svb.G6, nvbVar);
        ttaVar.setEllipsizeByGradient(true);
        addView(ttaVar, n0f.d(-1, -2.0f, 48, 70.0f, 9.0f, 0.0f, 50.0f));
        ImageView imageView = new ImageView(getContext());
        this.d = imageView;
        xj2 xj2Var = new xj2(ul.M(7.0f), ul.M(1.35f), svb.w0(svb.n6, nvbVar));
        this.e = xj2Var;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageDrawable(xj2Var);
        imageView.setAlpha(0.0f);
        imageView.setVisibility(0);
        xj2Var.setBounds(0, 0, ul.M(14.0f), ul.M(14.0f));
        addView(imageView, n0f.d(14, 14.0f, 48, 70.0f, 35.0f, 0.0f, 0.0f));
        ao aoVar = new ao(getContext(), false, true, true);
        this.f = aoVar;
        aoVar.setTextColor(svb.w0(svb.z6, nvbVar));
        aoVar.b(0.4f, 120L, n63.g);
        aoVar.setTextSize(ul.M(13.0f));
        addView(aoVar, n0f.d(-1, -2.0f, 48, 70.0f, 23.0f, 0.0f, 0.0f));
        Drawable[] drawableArr = {context.getDrawable(2131232213).mutate(), context.getDrawable(2131232214).mutate()};
        this.h = drawableArr;
        Drawable drawable = drawableArr[0];
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        drawable.setColorFilter(new PorterDuffColorFilter(-1, mode));
        drawableArr[1].setColorFilter(new PorterDuffColorFilter(-1, mode));
        cg1.I.setColor(svb.w0(svb.Di, nvbVar));
        cg1.J.setColor(svb.w0(svb.V8, nvbVar));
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
            this.H = false;
            this.I = false;
            return;
        }
        this.H = tL_username.active;
        if (j == 0 && tL_username.editable) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.I = z3;
        b(tL_username.username);
        boolean z5 = this.a;
        boolean z6 = this.I;
        ao aoVar = this.f;
        if (z5) {
            if (z6) {
                i2 = 2131743243;
            } else if (this.H) {
                i2 = 2131743244;
            } else {
                i2 = 2131743242;
            }
            aoVar.c(fg6.M0(i2, null), z2, !this.H);
        } else {
            if (z6) {
                i = 2131743247;
            } else if (this.H) {
                i = 2131743248;
            } else {
                i = 2131743246;
            }
            aoVar.c(fg6.M0(i, null), z2, !this.H);
        }
        if (!this.H && !this.I) {
            z4 = false;
        } else {
            z4 = true;
        }
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.G = null;
        }
        float f = 0.0f;
        if (z2) {
            float f2 = this.F;
            if (z4) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.G = ofFloat;
            ofFloat.addUpdateListener(new xf1(this, (byte) 1));
            this.G.setDuration(120L);
            this.G.setInterpolator(n63.g);
            this.G.start();
            return;
        }
        if (z4) {
            f = 1.0f;
        }
        this.F = f;
        int i3 = svb.z6;
        nvb nvbVar = this.b;
        int f3 = qo2.f(this.F, svb.w0(i3, nvbVar), svb.w0(svb.n6, nvbVar));
        this.e.b(f3);
        aoVar.setTextColor(f3);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.Di));
        hashSet.add(Integer.valueOf(svb.V8));
        hashSet.add(Integer.valueOf(svb.z6));
        hashSet.add(Integer.valueOf(svb.n6));
    }

    public final void b(String str) {
        if (this.I) {
            str = getUsernameEditable();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        tta ttaVar = this.c;
        if (isEmpty) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("@");
            SpannableString spannableString = new SpannableString(fg6.M0(2131743245, null));
            spannableString.setSpan(new lr4(svb.H6, this.b), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            ttaVar.l(spannableStringBuilder, false);
            return;
        }
        ttaVar.l("@" + str, false);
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
        if (this.H) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = this.J.e(false, f);
        int i = (e > 1.0f ? 1 : (e == 1.0f ? 0 : -1));
        Drawable[] drawableArr = this.h;
        if (i < 0) {
            f3 = 0.0f;
            canvas.drawCircle(ul.M(35.0f), ul.M(29.0f), ul.M(16.0f), cg1.J);
            drawableArr[1].setAlpha((int) ((1.0f - e) * 255.0f));
            f2 = 255.0f;
            drawableArr[1].setBounds(iq1.A(2, ul.M(35.0f), drawableArr[1]), iq1.z(2, ul.M(29.0f), drawableArr[1]), iq1.x(2, ul.M(35.0f), drawableArr[1]), iq1.k(2, ul.M(29.0f), drawableArr[1]));
            drawableArr[1].draw(canvas);
        } else {
            f2 = 255.0f;
            f3 = 0.0f;
        }
        if (e > f3) {
            Paint paint = cg1.I;
            int i2 = (int) (e * f2);
            paint.setAlpha(i2);
            canvas.drawCircle(ul.M(35.0f), ul.M(29.0f), ul.M(16.0f) * e, paint);
            drawableArr[0].setAlpha(i2);
            drawableArr[0].setBounds(iq1.A(2, ul.M(35.0f), drawableArr[0]), iq1.z(2, ul.M(29.0f), drawableArr[0]), iq1.x(2, ul.M(35.0f), drawableArr[0]), iq1.k(2, ul.M(29.0f), drawableArr[0]));
            drawableArr[0].draw(canvas);
        }
        if (this.x) {
            f4 = 1.0f;
        } else {
            f4 = f3;
        }
        float e2 = this.E.e(false, f4);
        if (e2 > f3) {
            int alpha = svb.j0.getAlpha();
            svb.j0.setAlpha((int) (alpha * e2));
            canvas.drawRect(ul.M(70.0f), getHeight() - 1, getWidth(), getHeight(), svb.j0);
            svb.j0.setAlpha(alpha);
        }
        Paint paint2 = cg1.K;
        paint2.setColor(svb.x0(null, svb.Ji, false));
        paint2.setAlpha((int) (paint2.getAlpha() * e));
        RectF rectF = ul.P;
        rectF.set(getWidth() - ul.M(37.0f), ul.M(25.0f), getWidth() - ul.M(21.0f), ul.M(27.0f));
        canvas.drawRoundRect(rectF, ul.M(0.3f), ul.M(0.3f), paint2);
        rectF.set(getWidth() - ul.M(37.0f), ul.M(31.0f), getWidth() - ul.M(21.0f), ul.M(33.0f));
        canvas.drawRoundRect(rectF, ul.M(0.3f), ul.M(0.3f), paint2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(58.0f), 1073741824));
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
            ofFloat.addUpdateListener(new xf1(this, (byte) 0));
            this.s.addListener(new a8((byte) 12, this, z));
            this.s.setInterpolator(n63.g);
            this.s.setDuration(200L);
            this.s.start();
        }
    }

    @Override
    public final void updateColors() {
        xj2 xj2Var;
        ao aoVar;
        nvb nvbVar = this.b;
        try {
            cg1.I.setColor(svb.w0(svb.Di, nvbVar));
            cg1.J.setColor(svb.w0(svb.V8, nvbVar));
            ValueAnimator valueAnimator = this.G;
            if ((valueAnimator == null || !valueAnimator.isRunning()) && (xj2Var = this.e) != null && (aoVar = this.f) != null) {
                int f = qo2.f(this.F, svb.w0(svb.z6, nvbVar), svb.w0(svb.n6, nvbVar));
                xj2Var.b(f);
                aoVar.setTextColor(f);
            }
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}

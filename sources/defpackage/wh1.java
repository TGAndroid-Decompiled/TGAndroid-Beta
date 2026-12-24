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
public abstract class wh1 extends FrameLayout implements e8c {
    public final io H;
    public boolean I;
    public float J;
    public ValueAnimator K;
    public boolean L;
    public boolean M;
    public final io N;
    public boolean a;
    public final h8c b;
    public final p5b c;
    public final ImageView d;
    public final tm2 e;
    public final kp f;
    public final Drawable[] h;
    public float n;
    public boolean r;
    public ValueAnimator s;
    public TLRPC.TL_username w;
    public boolean x;
    public long y;

    public wh1(Context context, h8c h8cVar) {
        super(context);
        this.a = false;
        this.H = new io(300L, this, m93.f);
        this.I = true;
        this.N = new io(400L, this, m93.h);
        this.b = h8cVar;
        n9c.h(l8c.X5, h8cVar, this);
        p5b p5bVar = new p5b(getContext());
        this.c = p5bVar;
        p5bVar.setTextSize(16);
        n9c.W(p5bVar, l8c.A6, h8cVar);
        p5bVar.setEllipsizeByGradient(true);
        addView(p5bVar, mgf.d(-1, -2.0f, 48, 70.0f, 9.0f, 0.0f, 50.0f));
        ImageView imageView = new ImageView(getContext());
        this.d = imageView;
        tm2 tm2Var = new tm2(cn.M(7.0f), cn.M(1.35f), l8c.u0(l8c.h6, h8cVar));
        this.e = tm2Var;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageDrawable(tm2Var);
        imageView.setAlpha(0.0f);
        imageView.setVisibility(0);
        tm2Var.setBounds(0, 0, cn.M(14.0f), cn.M(14.0f));
        addView(imageView, mgf.d(14, 14.0f, 48, 70.0f, 35.0f, 0.0f, 0.0f));
        kp kpVar = new kp(getContext(), false, true, true);
        this.f = kpVar;
        kpVar.setTextColor(l8c.u0(l8c.t6, h8cVar));
        kpVar.b(0.4f, 120L, m93.g);
        kpVar.setTextSize(cn.M(13.0f));
        addView(kpVar, mgf.d(-1, -2.0f, 48, 70.0f, 23.0f, 0.0f, 0.0f));
        Drawable[] drawableArr = {context.getDrawable(2131232220).mutate(), context.getDrawable(2131232221).mutate()};
        this.h = drawableArr;
        Drawable drawable = drawableArr[0];
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        drawable.setColorFilter(new PorterDuffColorFilter(-1, mode));
        drawableArr[1].setColorFilter(new PorterDuffColorFilter(-1, mode));
        ai1.L.setColor(l8c.u0(l8c.xi, h8cVar));
        ai1.M.setColor(l8c.u0(l8c.P8, h8cVar));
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
            this.L = false;
            this.M = false;
            return;
        }
        this.L = tL_username.active;
        if (j == 0 && tL_username.editable) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.M = z3;
        b(tL_username.username);
        boolean z5 = this.a;
        boolean z6 = this.M;
        kp kpVar = this.f;
        if (z5) {
            if (z6) {
                i2 = 2131743092;
            } else if (this.L) {
                i2 = 2131743093;
            } else {
                i2 = 2131743091;
            }
            kpVar.c(xo6.M0(i2, null), z2, !this.L);
        } else {
            if (z6) {
                i = 2131743096;
            } else if (this.L) {
                i = 2131743097;
            } else {
                i = 2131743095;
            }
            kpVar.c(xo6.M0(i, null), z2, !this.L);
        }
        if (!this.L && !this.M) {
            z4 = false;
        } else {
            z4 = true;
        }
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.K = null;
        }
        float f = 0.0f;
        if (z2) {
            float f2 = this.J;
            if (z4) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new vh1(this, (byte) 1));
            this.K.setDuration(120L);
            this.K.setInterpolator(m93.g);
            this.K.start();
            return;
        }
        if (z4) {
            f = 1.0f;
        }
        this.J = f;
        int i3 = l8c.t6;
        h8c h8cVar = this.b;
        int f3 = or2.f(this.J, l8c.u0(i3, h8cVar), l8c.u0(l8c.h6, h8cVar));
        this.e.b(f3);
        kpVar.setTextColor(f3);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.xi));
        hashSet.add(Integer.valueOf(l8c.P8));
        hashSet.add(Integer.valueOf(l8c.t6));
        hashSet.add(Integer.valueOf(l8c.h6));
    }

    public final void b(String str) {
        if (this.M) {
            str = getUsernameEditable();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        p5b p5bVar = this.c;
        if (isEmpty) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("@");
            SpannableString spannableString = new SpannableString(xo6.M0(2131743094, null));
            spannableString.setSpan(new fx4(l8c.B6, this.b), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            p5bVar.l(spannableStringBuilder, false);
            return;
        }
        p5bVar.l("@" + str, false);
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
        if (this.L) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float f5 = this.N.f(false, f);
        int i = (f5 > 1.0f ? 1 : (f5 == 1.0f ? 0 : -1));
        Drawable[] drawableArr = this.h;
        if (i < 0) {
            f3 = 0.0f;
            canvas.drawCircle(cn.M(35.0f), cn.M(29.0f), cn.M(16.0f), ai1.M);
            drawableArr[1].setAlpha((int) ((1.0f - f5) * 255.0f));
            f2 = 255.0f;
            drawableArr[1].setBounds(ds1.z(2, cn.M(35.0f), drawableArr[1]), ds1.y(2, cn.M(29.0f), drawableArr[1]), ds1.w(2, cn.M(35.0f), drawableArr[1]), ds1.j(2, cn.M(29.0f), drawableArr[1]));
            drawableArr[1].draw(canvas);
        } else {
            f2 = 255.0f;
            f3 = 0.0f;
        }
        if (f5 > f3) {
            Paint paint = ai1.L;
            int i2 = (int) (f5 * f2);
            paint.setAlpha(i2);
            canvas.drawCircle(cn.M(35.0f), cn.M(29.0f), cn.M(16.0f) * f5, paint);
            drawableArr[0].setAlpha(i2);
            drawableArr[0].setBounds(ds1.z(2, cn.M(35.0f), drawableArr[0]), ds1.y(2, cn.M(29.0f), drawableArr[0]), ds1.w(2, cn.M(35.0f), drawableArr[0]), ds1.j(2, cn.M(29.0f), drawableArr[0]));
            drawableArr[0].draw(canvas);
        }
        if (this.x) {
            f4 = 1.0f;
        } else {
            f4 = f3;
        }
        float f6 = this.H.f(false, f4);
        if (f6 > f3) {
            int alpha = l8c.h0.getAlpha();
            l8c.h0.setAlpha((int) (alpha * f6));
            canvas.drawRect(cn.M(70.0f), getHeight() - 1, getWidth(), getHeight(), l8c.h0);
            l8c.h0.setAlpha(alpha);
        }
        if (!this.I) {
            return;
        }
        Paint paint2 = ai1.N;
        paint2.setColor(l8c.v0(null, l8c.Di, false));
        paint2.setAlpha((int) (paint2.getAlpha() * f5));
        RectF rectF = cn.P;
        rectF.set(getWidth() - cn.M(37.0f), cn.M(25.0f), getWidth() - cn.M(21.0f), cn.M(27.0f));
        canvas.drawRoundRect(rectF, cn.M(0.3f), cn.M(0.3f), paint2);
        rectF.set(getWidth() - cn.M(37.0f), cn.M(31.0f), getWidth() - cn.M(21.0f), cn.M(33.0f));
        canvas.drawRoundRect(rectF, cn.M(0.3f), cn.M(0.3f), paint2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(58.0f), 1073741824));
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
            ofFloat.addUpdateListener(new vh1(this, (byte) 0));
            this.s.addListener(new a8((byte) 11, this, z));
            this.s.setInterpolator(m93.g);
            this.s.setDuration(200L);
            this.s.start();
        }
    }

    @Override
    public final void updateColors() {
        tm2 tm2Var;
        kp kpVar;
        h8c h8cVar = this.b;
        try {
            ai1.L.setColor(l8c.u0(l8c.xi, h8cVar));
            ai1.M.setColor(l8c.u0(l8c.P8, h8cVar));
            ValueAnimator valueAnimator = this.K;
            if ((valueAnimator == null || !valueAnimator.isRunning()) && (tm2Var = this.e) != null && (kpVar = this.f) != null) {
                int f = or2.f(this.J, l8c.u0(l8c.t6, h8cVar), l8c.u0(l8c.h6, h8cVar));
                tm2Var.b(f);
                kpVar.setTextColor(f);
            }
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}

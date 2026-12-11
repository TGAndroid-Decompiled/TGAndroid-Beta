package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class y45 extends FrameLayout implements dp6, za4, bwb {
    public static final RectF c0 = new RectF();
    public x45 E;
    public TLRPC.TL_attachMenuBot F;
    public final TextPaint G;
    public boolean H;
    public float I;
    public boolean J;
    public float K;
    public boolean L;
    public Drawable M;
    public boolean N;
    public boolean O;
    public int P;
    public long Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public int V;
    public float W;
    public final TextView a;
    public TextPaint a0;
    public final ca9 b;
    public zc0 b0;
    public lf0 c;
    public ewb d;
    public final Paint e;
    public final ho f;
    public final on0 h;
    public final on0 n;
    public final on0 r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public y45(Context context) {
        super(context);
        this.e = new Paint(1);
        this.h = new on0(0, this, uo.a, 320L, false);
        r63 r63Var = r63.h;
        this.n = new on0(1, this, r63Var, 380L, false);
        this.r = new on0(2, this, r63Var, 380L, false);
        this.W = 1.0f;
        ?? imageView = new ImageView(context);
        this.b = imageView;
        addView((View) imageView, b1f.d(44, 44.0f, 49, 0.0f, -6.0f, 0.0f, 0.0f));
        imageView.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 12.0f);
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(am.o());
        textView.setGravity(17);
        this.G = new TextPaint(textView.getPaint());
        addView(textView, b1f.d(-1, -2.0f, 49, 0.0f, 28.33f, 0.0f, 0.0f));
        ho hoVar = new ho(false, false, false);
        this.f = hoVar;
        hoVar.x(am.o());
        hoVar.setCallback(this);
        hoVar.b = 17;
        hoVar.u(-1);
        hoVar.w(am.M(10.0f));
    }

    public static y45 c(Context context, ewb ewbVar, x45 x45Var, int i) {
        y45 y45Var = new y45(context);
        y45Var.d = ewbVar;
        y45Var.E = x45Var;
        y45Var.a.setText(jh6.M0(i, null));
        y45Var.b(false);
        y45Var.b.setLayoutParams(b1f.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        y45Var.x = jwb.w0(jwb.Rl, ewbVar);
        y45Var.s = jwb.w0(jwb.Pl, ewbVar);
        y45Var.w = jwb.w0(jwb.Ql, ewbVar);
        y45Var.a();
        return y45Var;
    }

    public final void a() {
        int i = this.x;
        int i2 = this.s;
        on0 on0Var = this.h;
        int f = vo2.f(on0Var.e, i, i2);
        int f2 = vo2.f(on0Var.e, this.x, this.w);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN);
        lf0 lf0Var = this.c;
        if (lf0Var != null && this.N) {
            lf0Var.setColorFilter(porterDuffColorFilter);
            this.c.invalidate();
        }
        this.b.setColorFilter(porterDuffColorFilter);
        this.a.setTextColor(f2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.Rl));
        hashSet.add(Integer.valueOf(jwb.Pl));
        hashSet.add(Integer.valueOf(jwb.Ql));
    }

    public final void b(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y45.b(boolean):void");
    }

    public final float d() {
        float measureText = this.G.measureText(this.a.getText().toString());
        return Math.min(am.M(84.0f), (int) ((am.U1(am.O(16.0f), am.M(8.0f), i2f.a((measureText - am.M(40.0f)) / am.M(16.0f), 0.0f, 1.0f)) * 2.0f) + measureText));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float width;
        float f;
        boolean z;
        if (this.H) {
            width = this.I;
        } else {
            width = getWidth();
        }
        float f2 = width;
        if (this.J) {
            f = this.K;
        } else {
            f = this.h.e;
        }
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        RectF rectF = c0;
        float f3 = 1.0f;
        Paint paint = this.e;
        if (i > 0 && !this.L) {
            paint.setColor(jwb.r1(uo.a.getInterpolation(f) * 0.09f, this.s));
            rectF.set(0.0f, 0.0f, f2, getHeight());
            float min = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float a = i2f.a(this.W, 0.0f, 1.0f) * am.U1(0.6f, 1.0f, f);
            canvas.save();
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            canvas.drawRoundRect(rectF, min, min, paint);
            canvas.restore();
        }
        if (!this.y) {
            f3 = this.n.e;
        }
        float f4 = f3 * this.W;
        int i2 = (f4 > 0.0f ? 1 : (f4 == 0.0f ? 0 : -1));
        if (i2 > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            canvas.saveLayer(0.0f, 0.0f, f2, getHeight(), null);
        }
        super.dispatchDraw(canvas);
        if (i2 > 0) {
            canvas.save();
            float O = am.O(1.33f);
            float O2 = am.O(11.0f) + (f2 / 2.0f);
            float O3 = am.O(10.0f);
            float O4 = am.O(16.0f);
            ho hoVar = this.f;
            float max = Math.max(O4, hoVar.c() + am.M(8.0f));
            float O5 = am.O(9.333f);
            float O6 = am.O(8.0f);
            float f5 = max / 2.0f;
            float f6 = O4 / 2.0f;
            rectF.set((O2 - f5) - O, (O3 - f6) - O, f5 + O2 + O, f6 + O3 + O);
            canvas.scale(f4, f4, O2, O3);
            canvas.drawRoundRect(rectF, O5, O5, jwb.Em);
            rectF.inset(O, O);
            if (this.y) {
                if (this.M == null) {
                    this.M = getContext().getResources().getDrawable(2131232782).mutate();
                }
                ss8.d().f(0.0f, 0.0f, am.M(96.0f), am.M(16.0f));
                canvas.drawRoundRect(rectF, O6, O6, ss8.d().e());
                int O7 = (int) (O2 - am.O(7.0f));
                int O8 = (int) (O3 - am.O(7.0f));
                this.M.setBounds(O7, O8, am.M(14.0f) + O7, am.M(14.0f) + O8);
                this.M.draw(canvas);
            } else {
                paint.setColor(vo2.f(this.r.e, jwb.x0(null, jwb.Wl, false), jwb.x0(null, jwb.r7, false)));
                canvas.drawRoundRect(rectF, O6, O6, paint);
                hoVar.p(rectF);
                hoVar.draw(canvas);
            }
            canvas.restore();
        }
        if (z) {
            canvas.restore();
        }
    }

    public final void e(String str, boolean z, boolean z2) {
        this.f.t(str, z2, true);
        this.n.a(!TextUtils.isEmpty(str), z2);
        this.r.a(z, z2);
    }

    public final void f(boolean z, boolean z2) {
        Typeface o;
        this.h.a(z, z2);
        b(z2);
        if (z) {
            o = am.q1("fonts/rextrabold.ttf");
        } else {
            o = am.o();
        }
        this.a.setTypeface(o);
    }

    public final void g() {
        this.x = jwb.w0(jwb.Rl, this.d);
        this.s = jwb.w0(jwb.Pl, this.d);
        this.w = jwb.w0(jwb.Ql, this.d);
        a();
        invalidate();
    }

    public lf0 getBackupImageView() {
        return this.c;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.U) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(((int) d()) + this.V, 1073741824), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.H) {
            float measuredWidth = (this.I - getMeasuredWidth()) / 2.0f;
            this.b.setTranslationX(measuredWidth);
            this.a.setTranslationX(measuredWidth);
        }
    }

    @Override
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        if (i == 0) {
            a();
        }
        invalidate();
    }

    public void setAdditionalWidth(int i) {
        this.V = i;
        this.U = true;
    }

    public void setAttachScale(float f) {
        TextView textView = this.a;
        textView.setScaleX(f);
        textView.setScaleY(f);
        ca9 ca9Var = this.b;
        ca9Var.setScaleX(f);
        ca9Var.setScaleY(f);
        lf0 lf0Var = this.c;
        if (lf0Var != null) {
            lf0Var.setScaleX(f);
            this.c.setScaleY(f);
        }
        this.W = f;
        invalidate();
    }

    public void setPremiumBadge(boolean z) {
        this.y = z;
    }

    public void setSkipDrawSelector(boolean z) {
        if (this.L != z) {
            this.L = z;
            invalidate();
        }
    }

    public void setTabAnimation(x45 x45Var) {
        this.E = x45Var;
        this.F = null;
        this.P = 0;
        this.Q = 0L;
        this.S = false;
        this.b.a();
        b(false);
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
    }

    public void setTextSizeDp(float f) {
        float M = am.M(f);
        TextView textView = this.a;
        if (textView.getTextSize() != M) {
            textView.setTextSize(1, f);
            this.G.setTextSize(M);
        }
    }

    public void setVisualWidth(float f) {
        this.H = true;
        if (this.I != f) {
            this.I = f;
            float measuredWidth = (f - getMeasuredWidth()) / 2.0f;
            this.b.setTranslationX(measuredWidth);
            this.a.setTranslationX(measuredWidth);
            invalidate();
        }
    }

    @Override
    public final void updateColors() {
        if (this.x == jwb.w0(jwb.Rl, this.d) && this.s == jwb.w0(jwb.Pl, this.d) && this.w == jwb.w0(jwb.Ql, this.d)) {
            return;
        }
        g();
    }

    @Override
    public final void I(float f, int i) {
    }
}

package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.method.LinkMovementMethod;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class xk5 extends FrameLayout {
    public final pb4 a;
    public final uk5 b;
    public final TextView c;
    public final hc6 d;
    public final ewb e;
    public final ec6 f;
    public final Paint[] h;
    public ValueAnimator n;

    public xk5(Context context, ewb ewbVar) {
        super(context);
        this.e = ewbVar;
        LinearLayout j = gp9.j(context, 1);
        pb4 pb4Var = new pb4(context, 1, 0, (byte) 1);
        this.a = pb4Var;
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i = jwb.Bk;
        canvas.drawColor(vo2.f(0.5f, jwb.w0(i, ewbVar), jwb.w0(jwb.h5, ewbVar)));
        pb4Var.setBackgroundBitmap(createBitmap);
        hw4 hw4Var = pb4Var.b;
        hw4Var.z = i;
        hw4Var.A = jwb.Ak;
        hw4Var.b();
        j.addView(pb4Var, b1f.r(160, 160, 1));
        uk5 uk5Var = new uk5(this, context);
        this.b = uk5Var;
        this.h = new Paint[20];
        a(0.0f);
        j3b j3bVar = uk5Var.a;
        j3bVar.q = false;
        j3bVar.J = false;
        j3bVar.K = true;
        j3bVar.H = true;
        j3bVar.l = new d32(this, (byte) 3);
        j3bVar.c();
        pb4Var.setStarParticlesView(uk5Var);
        TextView textView = new TextView(context);
        this.c = textView;
        zr8.v(textView, 1, 22.0f);
        int i2 = jwb.G6;
        hxb.X(textView, i2, ewbVar);
        textView.setGravity(1);
        j.addView(textView, b1f.t(-2, -2, 1, 24, -8, 24, 0));
        ec6 ec6Var = new ec6(this);
        this.f = ec6Var;
        hc6 hc6Var = new hc6(context, ec6Var, ewbVar);
        this.d = hc6Var;
        hc6Var.setTextSize(1, 15.0f);
        hc6Var.setGravity(17);
        hxb.X(hc6Var, i2, ewbVar);
        hc6Var.setMovementMethod(LinkMovementMethod.getInstance());
        hxb.G(hc6Var, jwb.J6, ewbVar);
        hc6Var.setImportantForAccessibility(2);
        j.addView(hc6Var, b1f.d(-1, -2.0f, 17, 24.0f, 8.0f, 24.0f, 18.0f));
        setClipChildren(false);
        addView(uk5Var, b1f.e(-1, 234, 48));
        addView(j);
        setWillNotDraw(false);
    }

    public final void a(float f) {
        int i = jwb.Ak;
        ewb ewbVar = this.e;
        int w0 = jwb.w0(i, ewbVar);
        int w02 = jwb.w0(jwb.Bk, ewbVar);
        int f2 = vo2.f(f, w0, -371690);
        int f3 = vo2.f(f, w02, -14281);
        int i2 = 0;
        while (true) {
            Paint[] paintArr = this.h;
            if (i2 < paintArr.length) {
                paintArr[i2] = new Paint(1);
                paintArr[i2].setColorFilter(new PorterDuffColorFilter(vo2.f(i2 / (paintArr.length - 1), f2, f3), PorterDuff.Mode.SRC_IN));
                i2++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ec6 ec6Var = this.f;
        if (ec6Var != null) {
            canvas.save();
            hc6 hc6Var = this.d;
            canvas.translate(hc6Var.getLeft(), hc6Var.getTop());
            if (ec6Var.g(canvas)) {
                invalidate();
            }
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        pb4 pb4Var = this.a;
        float measuredHeight = pb4Var.getMeasuredHeight() / 2.0f;
        uk5 uk5Var = this.b;
        uk5Var.setTranslationY((measuredHeight + pb4Var.getTop()) - (uk5Var.getMeasuredHeight() / 2.0f));
    }

    public void setBoostViaGifsText(TLRPC.Chat chat) {
        int i;
        setOutlineProvider(new ViewOutlineProvider());
        setClipToOutline(true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        marginLayoutParams.topMargin = -am.M(6.0f);
        setLayoutParams(marginLayoutParams);
        int i2 = jwb.a7;
        ewb ewbVar = this.e;
        hxb.h(i2, ewbVar, this);
        this.c.setText(jh6.a0("BoostingBoostsViaGifts", null, 2131753549, new Object[0]));
        if (ve2.V(chat)) {
            i = 2131753497;
        } else {
            i = 2131753492;
        }
        String a0 = jh6.a0(null, null, i, new Object[0]);
        hc6 hc6Var = this.d;
        hc6Var.setText(a0);
        hxb.X(hc6Var, jwb.r5, ewbVar);
    }

    public void setPaused(boolean z) {
        this.a.setPaused(z);
        this.b.setPaused(z);
    }

    public void setStars(final boolean z) {
        final float f;
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        pb4 pb4Var = this.a;
        final float f2 = pb4Var.b.l;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.n = ValueAnimator.ofFloat(0.0f, 1.0f);
        final float[] fArr = {0.0f};
        am.r(pb4Var.f0);
        pb4Var.a();
        pb4Var.l();
        this.n.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int i;
                xk5 xk5Var = xk5.this;
                float[] fArr2 = fArr;
                float f3 = f2;
                float f4 = f;
                boolean z2 = z;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f5 = floatValue - fArr2[0];
                fArr2[0] = floatValue;
                xk5Var.a.b.l = am.U1(f3, f4, floatValue);
                hw4 hw4Var = xk5Var.a.b;
                float f6 = hw4Var.f;
                float f7 = f5 * 360.0f;
                if (z2) {
                    i = 1;
                } else {
                    i = -1;
                }
                hw4Var.f = (f7 * i) + f6;
                xk5Var.a.b.b();
                xk5Var.a(xk5Var.a.b.l);
            }
        });
        this.n.addListener(new wk5(this, fArr, f2, f, z));
        this.n.setDuration(680L);
        this.n.setInterpolator(r63.h);
        this.n.start();
    }
}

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
public final class wr5 extends FrameLayout {
    public final xg4 a;
    public final tr5 b;
    public final TextView c;
    public final vj6 d;
    public final h8c e;
    public final sj6 f;
    public final Paint[] h;
    public ValueAnimator n;

    public wr5(Context context, h8c h8cVar) {
        super(context);
        this.e = h8cVar;
        LinearLayout j = dg9.j(context, 1);
        xg4 xg4Var = new xg4(context, 1, 0, (byte) 1);
        this.a = xg4Var;
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i = l8c.vk;
        canvas.drawColor(or2.f(0.5f, l8c.u0(i, h8cVar), l8c.u0(l8c.b5, h8cVar)));
        xg4Var.setBackgroundBitmap(createBitmap);
        g25 g25Var = xg4Var.b;
        g25Var.z = i;
        g25Var.A = l8c.uk;
        g25Var.b();
        j.addView(xg4Var, mgf.r(160, 160, 1));
        tr5 tr5Var = new tr5(this, context);
        this.b = tr5Var;
        this.h = new Paint[20];
        a(0.0f);
        seb sebVar = tr5Var.a;
        sebVar.q = false;
        sebVar.J = false;
        sebVar.K = true;
        sebVar.H = true;
        sebVar.l = new c52(this, (byte) 3);
        sebVar.c();
        xg4Var.setStarParticlesView(tr5Var);
        TextView textView = new TextView(context);
        this.c = textView;
        j19.w(textView, 1, 22.0f);
        int i2 = l8c.A6;
        n9c.X(textView, i2, h8cVar);
        textView.setGravity(1);
        j.addView(textView, mgf.t(-2, -2, 1, 24, -8, 24, 0));
        sj6 sj6Var = new sj6(this);
        this.f = sj6Var;
        vj6 vj6Var = new vj6(context, sj6Var, h8cVar);
        this.d = vj6Var;
        vj6Var.setTextSize(1, 15.0f);
        vj6Var.setGravity(17);
        n9c.X(vj6Var, i2, h8cVar);
        vj6Var.setMovementMethod(LinkMovementMethod.getInstance());
        n9c.G(vj6Var, l8c.D6, h8cVar);
        vj6Var.setImportantForAccessibility(2);
        j.addView(vj6Var, mgf.d(-1, -2.0f, 17, 24.0f, 8.0f, 24.0f, 18.0f));
        setClipChildren(false);
        addView(tr5Var, mgf.e(-1, 234, 48));
        addView(j);
        setWillNotDraw(false);
    }

    public final void a(float f) {
        int i = l8c.uk;
        h8c h8cVar = this.e;
        int u0 = l8c.u0(i, h8cVar);
        int u02 = l8c.u0(l8c.vk, h8cVar);
        int f2 = or2.f(f, u0, -371690);
        int f3 = or2.f(f, u02, -14281);
        int i2 = 0;
        while (true) {
            Paint[] paintArr = this.h;
            if (i2 < paintArr.length) {
                paintArr[i2] = new Paint(1);
                paintArr[i2].setColorFilter(new PorterDuffColorFilter(or2.f(i2 / (paintArr.length - 1), f2, f3), PorterDuff.Mode.SRC_IN));
                i2++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        sj6 sj6Var = this.f;
        if (sj6Var != null) {
            canvas.save();
            vj6 vj6Var = this.d;
            canvas.translate(vj6Var.getLeft(), vj6Var.getTop());
            if (sj6Var.g(canvas)) {
                invalidate();
            }
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        xg4 xg4Var = this.a;
        float measuredHeight = xg4Var.getMeasuredHeight() / 2.0f;
        tr5 tr5Var = this.b;
        tr5Var.setTranslationY((measuredHeight + xg4Var.getTop()) - (tr5Var.getMeasuredHeight() / 2.0f));
    }

    public void setBoostViaGifsText(TLRPC.Chat chat) {
        int i;
        setOutlineProvider(new ViewOutlineProvider());
        setClipToOutline(true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        marginLayoutParams.topMargin = -cn.M(6.0f);
        setLayoutParams(marginLayoutParams);
        int i2 = l8c.U6;
        h8c h8cVar = this.e;
        n9c.h(i2, h8cVar, this);
        this.c.setText(xo6.a0("BoostingBoostsViaGifts", null, 2131753517, new Object[0]));
        if (hh2.V(chat)) {
            i = 2131753465;
        } else {
            i = 2131753460;
        }
        String a0 = xo6.a0(null, null, i, new Object[0]);
        vj6 vj6Var = this.d;
        vj6Var.setText(a0);
        n9c.X(vj6Var, l8c.l5, h8cVar);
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
        xg4 xg4Var = this.a;
        final float f2 = xg4Var.b.l;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.n = ValueAnimator.ofFloat(0.0f, 1.0f);
        final float[] fArr = {0.0f};
        cn.r(xg4Var.i0);
        xg4Var.a();
        xg4Var.l();
        this.n.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int i;
                wr5 wr5Var = wr5.this;
                float[] fArr2 = fArr;
                float f3 = f2;
                float f4 = f;
                boolean z2 = z;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f5 = floatValue - fArr2[0];
                fArr2[0] = floatValue;
                wr5Var.a.b.l = cn.V1(f3, f4, floatValue);
                g25 g25Var = wr5Var.a.b;
                float f6 = g25Var.f;
                float f7 = f5 * 360.0f;
                if (z2) {
                    i = 1;
                } else {
                    i = -1;
                }
                g25Var.f = (f7 * i) + f6;
                wr5Var.a.b.b();
                wr5Var.a(wr5Var.a.b.l);
            }
        });
        this.n.addListener(new vr5(this, fArr, f2, f, z));
        this.n.setDuration(680L);
        this.n.setInterpolator(m93.h);
        this.n.start();
    }
}

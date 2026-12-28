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
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class yl5 extends FrameLayout {
    public final yc4 a;
    public final wl5 b;
    public final TextView c;
    public final kd6 d;
    public final wie e;
    public final hd6 f;
    public final Paint[] h;
    public ValueAnimator n;

    public yl5(Context context, wie wieVar) {
        super(context);
        this.e = wieVar;
        LinearLayout j = g59.j(context, 1);
        yc4 yc4Var = new yc4(context, 1, 0, (byte) 1);
        this.a = yc4Var;
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i = aje.vk;
        canvas.drawColor(ro2.f(0.5f, aje.u0(i, wieVar), aje.u0(aje.b5, wieVar)));
        yc4Var.setBackgroundBitmap(createBitmap);
        ay4 ay4Var = yc4Var.b;
        ay4Var.z = i;
        ay4Var.A = aje.uk;
        ay4Var.b();
        j.addView(yc4Var, nqh.r(160, 160, 1));
        wl5 wl5Var = new wl5(this, context);
        this.b = wl5Var;
        this.h = new Paint[20];
        a(0.0f);
        i3b i3bVar = wl5Var.a;
        i3bVar.q = false;
        i3bVar.J = false;
        i3bVar.K = true;
        i3bVar.H = true;
        i3bVar.l = new x22(this, (byte) 3);
        i3bVar.c();
        yc4Var.setStarParticlesView(wl5Var);
        TextView textView = new TextView(context);
        this.c = textView;
        vs8.w(textView, 1, 22.0f);
        int i2 = aje.A6;
        cke.X(textView, i2, wieVar);
        textView.setGravity(1);
        j.addView(textView, nqh.t(-2, -2, 1, 24, -8, 24, 0));
        hd6 hd6Var = new hd6(this);
        this.f = hd6Var;
        kd6 kd6Var = new kd6(context, hd6Var, wieVar);
        this.d = kd6Var;
        kd6Var.setTextSize(1, 15.0f);
        kd6Var.setGravity(17);
        cke.X(kd6Var, i2, wieVar);
        kd6Var.setMovementMethod(LinkMovementMethod.getInstance());
        cke.G(kd6Var, aje.D6, wieVar);
        kd6Var.setImportantForAccessibility(2);
        j.addView(kd6Var, nqh.d(-1, -2.0f, 17, 24.0f, 8.0f, 24.0f, 18.0f));
        setClipChildren(false);
        addView(wl5Var, nqh.e(-1, 234, 48));
        addView(j);
        setWillNotDraw(false);
    }

    public final void a(float f) {
        int i = aje.uk;
        wie wieVar = this.e;
        int u0 = aje.u0(i, wieVar);
        int u02 = aje.u0(aje.vk, wieVar);
        int f2 = ro2.f(f, u0, -371690);
        int f3 = ro2.f(f, u02, -14281);
        int i2 = 0;
        while (true) {
            Paint[] paintArr = this.h;
            if (i2 < paintArr.length) {
                paintArr[i2] = new Paint(1);
                paintArr[i2].setColorFilter(new PorterDuffColorFilter(ro2.f(i2 / (paintArr.length - 1), f2, f3), PorterDuff.Mode.SRC_IN));
                i2++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        hd6 hd6Var = this.f;
        if (hd6Var != null) {
            canvas.save();
            kd6 kd6Var = this.d;
            canvas.translate(kd6Var.getLeft(), kd6Var.getTop());
            if (hd6Var.g(canvas)) {
                invalidate();
            }
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        yc4 yc4Var = this.a;
        float measuredHeight = yc4Var.getMeasuredHeight() / 2.0f;
        wl5 wl5Var = this.b;
        wl5Var.setTranslationY((measuredHeight + yc4Var.getTop()) - (wl5Var.getMeasuredHeight() / 2.0f));
    }

    public void setBoostViaGifsText(tub tubVar) {
        int i;
        setOutlineProvider(new hk((byte) 5));
        setClipToOutline(true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        marginLayoutParams.topMargin = -nm.M(6.0f);
        setLayoutParams(marginLayoutParams);
        int i2 = aje.U6;
        wie wieVar = this.e;
        cke.h(i2, wieVar, this);
        this.c.setText(ki6.a0("BoostingBoostsViaGifts", null, 2131753517, new Object[0]));
        if (pe2.V(tubVar)) {
            i = 2131753465;
        } else {
            i = 2131753460;
        }
        String a0 = ki6.a0(null, null, i, new Object[0]);
        kd6 kd6Var = this.d;
        kd6Var.setText(a0);
        cke.X(kd6Var, aje.l5, wieVar);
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
        yc4 yc4Var = this.a;
        final float f2 = yc4Var.b.l;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.n = ValueAnimator.ofFloat(0.0f, 1.0f);
        final float[] fArr = {0.0f};
        nm.r(yc4Var.i0);
        yc4Var.a();
        yc4Var.l();
        this.n.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int i;
                yl5 yl5Var = yl5.this;
                float[] fArr2 = fArr;
                float f3 = f2;
                float f4 = f;
                boolean z2 = z;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f5 = floatValue - fArr2[0];
                fArr2[0] = floatValue;
                yl5Var.a.b.l = nm.V1(f3, f4, floatValue);
                ay4 ay4Var = yl5Var.a.b;
                float f6 = ay4Var.f;
                float f7 = f5 * 360.0f;
                if (z2) {
                    i = 1;
                } else {
                    i = -1;
                }
                ay4Var.f = (f7 * i) + f6;
                yl5Var.a.b.b();
                yl5Var.a(yl5Var.a.b.l);
            }
        });
        this.n.addListener(new xl5(this, fArr, f2, f, z));
        this.n.setDuration(680L);
        this.n.setInterpolator(h63.h);
        this.n.start();
    }
}

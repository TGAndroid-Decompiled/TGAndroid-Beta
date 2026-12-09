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
public final class yk5 extends FrameLayout {
    public final qb4 a;
    public final vk5 b;
    public final TextView c;
    public final ic6 d;
    public final iwb e;
    public final fc6 f;
    public final Paint[] h;
    public ValueAnimator n;

    public yk5(Context context, iwb iwbVar) {
        super(context);
        this.e = iwbVar;
        LinearLayout j = op9.j(context, 1);
        qb4 qb4Var = new qb4(context, 1, 0, (byte) 1);
        this.a = qb4Var;
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i = nwb.Bk;
        canvas.drawColor(vo2.f(0.5f, nwb.w0(i, iwbVar), nwb.w0(nwb.h5, iwbVar)));
        qb4Var.setBackgroundBitmap(createBitmap);
        jw4 jw4Var = qb4Var.b;
        jw4Var.z = i;
        jw4Var.A = nwb.Ak;
        jw4Var.b();
        j.addView(qb4Var, k1f.r(160, 160, 1));
        vk5 vk5Var = new vk5(this, context);
        this.b = vk5Var;
        this.h = new Paint[20];
        a(0.0f);
        n3b n3bVar = vk5Var.a;
        n3bVar.q = false;
        n3bVar.J = false;
        n3bVar.K = true;
        n3bVar.H = true;
        n3bVar.l = new h32(this, (byte) 3);
        n3bVar.c();
        qb4Var.setStarParticlesView(vk5Var);
        TextView textView = new TextView(context);
        this.c = textView;
        js8.v(textView, 1, 22.0f);
        int i2 = nwb.G6;
        lxb.X(textView, i2, iwbVar);
        textView.setGravity(1);
        j.addView(textView, k1f.t(-2, -2, 1, 24, -8, 24, 0));
        fc6 fc6Var = new fc6(this);
        this.f = fc6Var;
        ic6 ic6Var = new ic6(context, fc6Var, iwbVar);
        this.d = ic6Var;
        ic6Var.setTextSize(1, 15.0f);
        ic6Var.setGravity(17);
        lxb.X(ic6Var, i2, iwbVar);
        ic6Var.setMovementMethod(LinkMovementMethod.getInstance());
        lxb.G(ic6Var, nwb.J6, iwbVar);
        ic6Var.setImportantForAccessibility(2);
        j.addView(ic6Var, k1f.d(-1, -2.0f, 17, 24.0f, 8.0f, 24.0f, 18.0f));
        setClipChildren(false);
        addView(vk5Var, k1f.e(-1, 234, 48));
        addView(j);
        setWillNotDraw(false);
    }

    public final void a(float f) {
        int i = nwb.Ak;
        iwb iwbVar = this.e;
        int w0 = nwb.w0(i, iwbVar);
        int w02 = nwb.w0(nwb.Bk, iwbVar);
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
        fc6 fc6Var = this.f;
        if (fc6Var != null) {
            canvas.save();
            ic6 ic6Var = this.d;
            canvas.translate(ic6Var.getLeft(), ic6Var.getTop());
            if (fc6Var.g(canvas)) {
                invalidate();
            }
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        qb4 qb4Var = this.a;
        float measuredHeight = qb4Var.getMeasuredHeight() / 2.0f;
        vk5 vk5Var = this.b;
        vk5Var.setTranslationY((measuredHeight + qb4Var.getTop()) - (vk5Var.getMeasuredHeight() / 2.0f));
    }

    public void setBoostViaGifsText(TLRPC.Chat chat) {
        int i;
        setOutlineProvider(new ViewOutlineProvider());
        setClipToOutline(true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        marginLayoutParams.topMargin = -bm.M(6.0f);
        setLayoutParams(marginLayoutParams);
        int i2 = nwb.a7;
        iwb iwbVar = this.e;
        lxb.h(i2, iwbVar, this);
        this.c.setText(kh6.a0("BoostingBoostsViaGifts", null, 2131753548, new Object[0]));
        if (we2.V(chat)) {
            i = 2131753496;
        } else {
            i = 2131753491;
        }
        String a0 = kh6.a0(null, null, i, new Object[0]);
        ic6 ic6Var = this.d;
        ic6Var.setText(a0);
        lxb.X(ic6Var, nwb.r5, iwbVar);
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
        qb4 qb4Var = this.a;
        final float f2 = qb4Var.b.l;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.n = ValueAnimator.ofFloat(0.0f, 1.0f);
        final float[] fArr = {0.0f};
        bm.r(qb4Var.f0);
        qb4Var.a();
        qb4Var.l();
        this.n.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int i;
                yk5 yk5Var = yk5.this;
                float[] fArr2 = fArr;
                float f3 = f2;
                float f4 = f;
                boolean z2 = z;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f5 = floatValue - fArr2[0];
                fArr2[0] = floatValue;
                yk5Var.a.b.l = bm.U1(f3, f4, floatValue);
                jw4 jw4Var = yk5Var.a.b;
                float f6 = jw4Var.f;
                float f7 = f5 * 360.0f;
                if (z2) {
                    i = 1;
                } else {
                    i = -1;
                }
                jw4Var.f = (f7 * i) + f6;
                yk5Var.a.b.b();
                yk5Var.a(yk5Var.a.b.l);
            }
        });
        this.n.addListener(new xk5(this, fArr, f2, f, z));
        this.n.setDuration(680L);
        this.n.setInterpolator(t63.h);
        this.n.start();
    }
}

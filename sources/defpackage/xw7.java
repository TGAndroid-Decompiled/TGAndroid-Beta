package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
public final class xw7 extends View {
    public final int a;
    public final RectF b;
    public final gn c;
    public final vw7 d;
    public final ArrayList e;
    public final int[] f;
    public final ArrayList h;
    public float n;
    public ValueAnimator r;
    public boolean s;

    public xw7(Context context, int i) {
        super(context);
        this.b = new RectF();
        t43 t43Var = t43.f;
        gn gnVar = new gn(false, false, false);
        this.c = gnVar;
        this.e = new ArrayList();
        this.f = new int[]{2131624216, 2131624217, 2131624218, 2131624219, 2131624220};
        this.h = new ArrayList();
        this.s = true;
        this.a = i;
        gnVar.setCallback(this);
        gnVar.r(false, true);
        gnVar.w(gl.M(40.0f));
        gnVar.x(gl.o1("fonts/num.otf"));
        gnVar.s(gl.M(12.0f), gl.M(3.5f), 0);
        gnVar.N = gl.q.x;
        gnVar.u(-1);
        gnVar.b = 17;
        this.d = new vw7(this, (byte) 0);
    }

    public final void a(float f, vw7 vw7Var) {
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            this.r = null;
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.n, f);
        this.r = ofFloat;
        ofFloat.addUpdateListener(new zh4(this, (byte) 28));
        this.r.addListener(new kl4(this, f, vw7Var, (byte) 2));
        this.r.setInterpolator(t43.h);
        this.r.setDuration(320L);
        this.r.start();
    }

    public final void b() {
        this.s = true;
        gl.r(this.d);
        this.c.t("", true, true);
        invalidate();
        a(0.0f, new vw7(this, (byte) 1));
    }

    public final void c(yw7 yw7Var) {
        this.b.set(yw7Var.getX() - getX(), yw7Var.getY() - getY(), (yw7Var.getX() - getX()) + yw7Var.getWidth(), (yw7Var.getY() - getY()) + yw7Var.getHeight());
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        RectF rectF;
        int i;
        xw7 xw7Var = this;
        Canvas canvas2 = canvas;
        float f3 = 1.0f;
        float S1 = gl.S1(1.0f, 1.8f, xw7Var.n);
        float f4 = 90.0f;
        int M = (int) (gl.M(90.0f) * S1);
        boolean z = false;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = xw7Var.e;
            int size = arrayList.size();
            f = 255.0f;
            f2 = 2.0f;
            rectF = xw7Var.b;
            if (i2 >= size) {
                break;
            }
            j49 j49Var = (j49) arrayList.get(i2);
            if (j49Var.b0 >= j49Var.e[0]) {
                arrayList.remove(i2);
                i2--;
            } else {
                float f5 = M / 2.0f;
                j49Var.setBounds((int) (((gl.M(15.0f) * S1) + rectF.left) - f5), (int) (rectF.centerY() - f5), (int) ks2.i(gl.M(15.0f), S1, rectF.left, f5), (int) (rectF.centerY() + f5));
                j49Var.setAlpha((int) (xw7Var.n * 255.0f));
                j49Var.draw(canvas2);
            }
            i2++;
        }
        canvas2.save();
        canvas2.translate(rectF.centerX(), rectF.top - gl.M(1.0f));
        int i3 = 0;
        while (true) {
            ArrayList arrayList2 = xw7Var.h;
            if (i3 < arrayList2.size()) {
                ww7 ww7Var = (ww7) arrayList2.get(i3);
                float f6 = ww7Var.c;
                float f7 = ww7Var.b;
                ImageReceiver imageReceiver = ww7Var.f;
                float e = ww7Var.i.e(z, f3);
                float d = ww7Var.j.d(ww7Var.h);
                float f8 = f4;
                float M2 = gl.M(23.0f) + ww7Var.g.c;
                float M3 = gl.M(18.0f);
                float f9 = f;
                float f10 = f2;
                float f11 = f3;
                float S12 = gl.S1(0.0f, gl.S1(f3, 0.0f, d), Utilities.l(Math.min(gl.y1(e, f3, 0.85f), gl.y1(e, 0.0f, 0.12f))));
                Paint paint = ww7Var.e;
                int i4 = (int) (S12 * f9);
                paint.setAlpha(i4);
                j49 j49Var2 = ww7Var.d;
                if (j49Var2 != null) {
                    j49Var2.setAlpha(i4);
                }
                imageReceiver.setAlpha(S12);
                canvas2.save();
                double d2 = e;
                float sin = (float) Math.sin(Math.pow(d2, 0.44999998807907104d) * 3.141592653589793d * 3.0d);
                float f12 = (f7 * f10) - f11;
                canvas2.translate(gl.M(4.0f) * f12, 0.0f);
                float f13 = 1.5f * ((f6 * f10) - f11);
                canvas2.rotate(f13);
                int i5 = i3;
                canvas2.translate(0.0f, ((float) Math.pow(d2, 0.800000011920929d)) * (-gl.M(200.0f)));
                canvas2.translate(gl.M(5.0f) * sin * ((float) Math.pow(d2, 0.5d)), 0.0f);
                canvas2.rotate(((float) (Math.sin((Math.pow(d2, 0.44999998807907104d) - 0.15000000596046448d) * 3.141592653589793d * 3.0d) * Utilities.l((float) Math.pow(d2, 0.20000000298023224d)))) * (-6.0f));
                float S13 = gl.S1(0.4f, f11, S12);
                canvas2.scale(S13, S13);
                canvas2.translate((-M2) / f10, (-M3) / f10);
                float f14 = M3 / f10;
                canvas2.drawRoundRect(0.0f, 0.0f, M2, M3, f14, f14, paint);
                imageReceiver.h(canvas2, null);
                Canvas canvas3 = canvas2;
                ww7Var.g.c(gl.M(18.0f), f14, S12, -1, canvas3);
                canvas2 = canvas3;
                canvas2.restore();
                if (j49Var2 != null) {
                    canvas2.save();
                    canvas2.translate(gl.M(4.0f) * f12, 0.0f);
                    canvas2.rotate(f13);
                    canvas2.translate(0.0f, (-gl.M(200.0f)) * ((float) Math.pow(d2, 0.800000011920929d)));
                    canvas2.translate(sin * gl.M(5.0f) * ((float) Math.pow(d2, 0.5d)), 0.0f);
                    int M4 = gl.M(f8);
                    int i6 = (-M4) / 2;
                    int i7 = M4 / 2;
                    j49Var2.setBounds(i6, gl.M(8.0f) + i6, i7, gl.M(8.0f) + i7);
                    j49Var2.draw(canvas2);
                    canvas2.restore();
                }
                if (e < 1.0f && d < 1.0f) {
                    i = i5;
                } else {
                    ((ww7) arrayList2.get(i5)).f.K();
                    arrayList2.remove(i5);
                    i = i5 - 1;
                }
                i3 = i + 1;
                xw7Var = this;
                f4 = f8;
                f = f9;
                f2 = f10;
                f3 = 1.0f;
                z = false;
            } else {
                canvas2.restore();
                return;
            }
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.c && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}

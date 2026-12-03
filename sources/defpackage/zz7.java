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
public final class zz7 extends View {
    public final int a;
    public final RectF b;
    public final un c;
    public final xz7 d;
    public final ArrayList e;
    public final int[] f;
    public final ArrayList h;
    public float n;
    public ValueAnimator r;
    public boolean s;

    public zz7(Context context, int i) {
        super(context);
        this.b = new RectF();
        k63 k63Var = k63.f;
        un unVar = new un(false, false, false);
        this.c = unVar;
        this.e = new ArrayList();
        this.f = new int[]{2131624216, 2131624217, 2131624218, 2131624219, 2131624220};
        this.h = new ArrayList();
        this.s = true;
        this.a = i;
        unVar.setCallback(this);
        unVar.r(false, true);
        unVar.w(pl.M(40.0f));
        unVar.x(pl.p1("fonts/num.otf"));
        unVar.s(pl.M(12.0f), pl.M(3.5f), 0);
        unVar.N = pl.q.x;
        unVar.u(-1);
        unVar.b = 17;
        this.d = new xz7(this, (byte) 0);
    }

    public final void a(float f, xz7 xz7Var) {
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            this.r = null;
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.n, f);
        this.r = ofFloat;
        ofFloat.addUpdateListener(new mt7(this, (byte) 1));
        this.r.addListener(new hn4(this, f, xz7Var, (byte) 2));
        this.r.setInterpolator(k63.h);
        this.r.setDuration(320L);
        this.r.start();
    }

    public final void b() {
        this.s = true;
        pl.r(this.d);
        this.c.t("", true, true);
        invalidate();
        a(0.0f, new xz7(this, (byte) 1));
    }

    public final void c(a08 a08Var) {
        this.b.set(a08Var.getX() - getX(), a08Var.getY() - getY(), (a08Var.getX() - getX()) + a08Var.getWidth(), (a08Var.getY() - getY()) + a08Var.getHeight());
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        RectF rectF;
        int i;
        zz7 zz7Var = this;
        Canvas canvas2 = canvas;
        float f3 = 1.0f;
        float T1 = pl.T1(1.0f, 1.8f, zz7Var.n);
        float f4 = 90.0f;
        int M = (int) (pl.M(90.0f) * T1);
        boolean z = false;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = zz7Var.e;
            int size = arrayList.size();
            f = 255.0f;
            f2 = 2.0f;
            rectF = zz7Var.b;
            if (i2 >= size) {
                break;
            }
            l79 l79Var = (l79) arrayList.get(i2);
            if (l79Var.b0 >= l79Var.e[0]) {
                arrayList.remove(i2);
                i2--;
            } else {
                float f5 = M / 2.0f;
                l79Var.setBounds((int) (((pl.M(15.0f) * T1) + rectF.left) - f5), (int) (rectF.centerY() - f5), (int) zt2.h(pl.M(15.0f), T1, rectF.left, f5), (int) (rectF.centerY() + f5));
                l79Var.setAlpha((int) (zz7Var.n * 255.0f));
                l79Var.draw(canvas2);
            }
            i2++;
        }
        canvas2.save();
        canvas2.translate(rectF.centerX(), rectF.top - pl.M(1.0f));
        int i3 = 0;
        while (true) {
            ArrayList arrayList2 = zz7Var.h;
            if (i3 < arrayList2.size()) {
                yz7 yz7Var = (yz7) arrayList2.get(i3);
                float f6 = yz7Var.c;
                float f7 = yz7Var.b;
                ImageReceiver imageReceiver = yz7Var.f;
                float e = yz7Var.i.e(z, f3);
                float d = yz7Var.j.d(yz7Var.h);
                float f8 = f4;
                float M2 = pl.M(23.0f) + yz7Var.g.c;
                float M3 = pl.M(18.0f);
                float f9 = f;
                float f10 = f2;
                float f11 = f3;
                float T12 = pl.T1(0.0f, pl.T1(f3, 0.0f, d), Utilities.l(Math.min(pl.z1(e, f3, 0.85f), pl.z1(e, 0.0f, 0.12f))));
                Paint paint = yz7Var.e;
                int i4 = (int) (T12 * f9);
                paint.setAlpha(i4);
                l79 l79Var2 = yz7Var.d;
                if (l79Var2 != null) {
                    l79Var2.setAlpha(i4);
                }
                imageReceiver.setAlpha(T12);
                canvas2.save();
                double d2 = e;
                float sin = (float) Math.sin(Math.pow(d2, 0.44999998807907104d) * 3.141592653589793d * 3.0d);
                float f12 = (f7 * f10) - f11;
                canvas2.translate(pl.M(4.0f) * f12, 0.0f);
                float f13 = 1.5f * ((f6 * f10) - f11);
                canvas2.rotate(f13);
                int i5 = i3;
                canvas2.translate(0.0f, ((float) Math.pow(d2, 0.800000011920929d)) * (-pl.M(200.0f)));
                canvas2.translate(pl.M(5.0f) * sin * ((float) Math.pow(d2, 0.5d)), 0.0f);
                canvas2.rotate(((float) (Math.sin((Math.pow(d2, 0.44999998807907104d) - 0.15000000596046448d) * 3.141592653589793d * 3.0d) * Utilities.l((float) Math.pow(d2, 0.20000000298023224d)))) * (-6.0f));
                float T13 = pl.T1(0.4f, f11, T12);
                canvas2.scale(T13, T13);
                canvas2.translate((-M2) / f10, (-M3) / f10);
                float f14 = M3 / f10;
                canvas2.drawRoundRect(0.0f, 0.0f, M2, M3, f14, f14, paint);
                imageReceiver.h(canvas2, null);
                Canvas canvas3 = canvas2;
                yz7Var.g.c(pl.M(18.0f), f14, T12, -1, canvas3);
                canvas2 = canvas3;
                canvas2.restore();
                if (l79Var2 != null) {
                    canvas2.save();
                    canvas2.translate(pl.M(4.0f) * f12, 0.0f);
                    canvas2.rotate(f13);
                    canvas2.translate(0.0f, (-pl.M(200.0f)) * ((float) Math.pow(d2, 0.800000011920929d)));
                    canvas2.translate(sin * pl.M(5.0f) * ((float) Math.pow(d2, 0.5d)), 0.0f);
                    int M4 = pl.M(f8);
                    int i6 = (-M4) / 2;
                    int i7 = M4 / 2;
                    l79Var2.setBounds(i6, pl.M(8.0f) + i6, i7, pl.M(8.0f) + i7);
                    l79Var2.draw(canvas2);
                    canvas2.restore();
                }
                if (e < 1.0f && d < 1.0f) {
                    i = i5;
                } else {
                    ((yz7) arrayList2.get(i5)).f.K();
                    arrayList2.remove(i5);
                    i = i5 - 1;
                }
                i3 = i + 1;
                zz7Var = this;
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

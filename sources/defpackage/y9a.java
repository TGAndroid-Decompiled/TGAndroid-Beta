package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.Locale;
public final class y9a extends Drawable {
    public final boolean a;
    public final Runnable b;
    public final Paint c = new Paint(1);
    public final Paint d;
    public cd9 e;
    private final Path f;
    public final dxb g;
    private final Path h;
    private final Path i;
    public boolean j;
    public int k;
    public final gn l;
    public final gn m;
    public final gn n;
    public final gn o;
    public final pn4 p;
    public boolean q;
    public final RectF r;
    public final RectF s;
    public float t;
    public long u;
    public float v;
    public boolean w;
    public final gx9 x;

    public y9a(Runnable runnable, boolean z) {
        boolean z2 = true;
        Paint paint = new Paint(1);
        this.d = paint;
        Path path = new Path();
        this.f = path;
        this.g = new dxb(wi6.M0(2131745265, null), 14.0f, null);
        Path path2 = new Path();
        this.h = path2;
        Path path3 = new Path();
        this.i = path3;
        this.k = 1;
        this.r = new RectF();
        this.s = new RectF();
        this.x = new gx9(this, (byte) 20);
        this.b = runnable;
        this.a = z;
        a73 a73Var = a73.h;
        gn gnVar = new gn(runnable, 360L, a73Var, 0);
        this.l = gnVar;
        gnVar.f(true, 0.0f);
        this.m = new gn(runnable, 320L, a73Var, 0);
        this.n = new gn(runnable, 200L, a73Var, 0);
        gn gnVar2 = new gn(runnable, 360L, a73Var, 0);
        this.o = gnVar2;
        gnVar2.f(true, 0.0f);
        pn4 pn4Var = new pn4(runnable);
        this.p = pn4Var;
        pn4Var.B = 0.3f;
        pn4Var.m(0.4f, 650L, 1.6f, a73Var);
        pn4Var.x(bm.r1("fonts/num.otf"));
        pn4Var.w(bm.M(16.0f));
        c(false, 2.0f);
        pn4Var.u(-1);
        pn4Var.b = 17;
        paint.setPathEffect(new CornerPathEffect(bm.M(1.66f)));
        path2.moveTo(bm.M(8.66f), -bm.M(6.33f));
        path2.lineTo(0.0f, 0.0f);
        path2.lineTo(bm.M(8.66f), bm.M(6.33f));
        path2.close();
        path3.moveTo(0.0f, -bm.M(6.33f));
        path3.lineTo(bm.M(8.66f), 0.0f);
        path3.lineTo(0.0f, bm.M(6.33f));
        path3.close();
        this.q = (z || pk7.e1().getBoolean("seekSpeedHintShowed", false)) ? false : z2;
        path.moveTo(-bm.M(6.5f), 0.0f);
        path.lineTo(0.0f, -bm.M(6.33f));
        path.lineTo(bm.M(6.5f), 0.0f);
        path.close();
    }

    public final boolean a() {
        if (!this.j && this.l.c <= 0.0f) {
            return false;
        }
        return true;
    }

    public final void b(boolean z) {
        this.j = z;
        this.b.run();
        cd9 cd9Var = this.e;
        if (cd9Var != null && this.q) {
            if (z) {
                cd9Var.D(false);
            } else {
                cd9Var.stop();
            }
        }
    }

    public final void c(boolean z, float f) {
        int i;
        if (Math.floor(this.v * 10.0f) != Math.floor(10.0f * f)) {
            pn4 pn4Var = this.p;
            pn4Var.a();
            pn4Var.t(String.format(Locale.US, "%.1fx", Float.valueOf(Math.abs(f))), z, true);
            this.v = f;
        }
        if (f > 0.0f) {
            i = 1;
        } else {
            i = -1;
        }
        this.k = i;
        if (!z) {
            this.m.f(true, i);
        }
        this.b.run();
        if (this.q && Math.abs(f) > 3.0f && !this.w) {
            this.w = true;
            bm.h3(this.x, 2500L);
            pk7.e1().edit().putBoolean("seekSpeedHintShowed", true).apply();
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        boolean z;
        Rect bounds = getBounds();
        float c = this.p.c() + bm.M(46.0f);
        float e = this.l.e(this.j);
        float f = this.m.f(false, this.k);
        if (e > 0.0f) {
            float f2 = this.n.f(false, Math.abs(this.v));
            long currentTimeMillis = System.currentTimeMillis();
            float min = Math.min(0.016f, ((float) (currentTimeMillis - this.u)) / 1000.0f);
            this.u = currentTimeMillis;
            this.t = (Math.min(f2, 4.0f) * 1.5f * min) + this.t;
            this.b.run();
            float f3 = c / 2.0f;
            this.r.set(bounds.centerX() - f3, bm.M(9.0f) + bounds.top, bounds.centerX() + f3, bm.M(37.0f) + bounds.top);
            canvas.save();
            float f4 = e * 0.4f;
            float f5 = 0.6f + f4;
            if (bounds.width() < bm.q.x * 0.7f) {
                f5 *= 0.75f;
                if (this.a) {
                    canvas.translate(-bm.M(45.0f), 0.0f);
                }
            }
            canvas.scale(f5, f5, this.r.centerX(), this.r.top);
            canvas.translate(0.0f, (1.0f - e) * (-bm.M(15.0f)));
            canvas.clipRect(this.r);
            this.c.setColor(p0c.p1(f4, -16777216));
            RectF rectF = this.r;
            canvas.drawRoundRect(rectF, rectF.height() / 2.0f, this.r.height() / 2.0f, this.c);
            this.p.p(this.r);
            canvas.save();
            float f6 = -f;
            canvas.translate(((this.r.centerX() - f3) + bm.M(9.0f)) - ((1.0f - Math.max(0.0f, f6)) * bm.M(30.0f)), this.r.centerY());
            this.d.setColor(p0c.p1(((((((float) Math.sin(this.t * 3.141592653589793d)) / 2.0f) + 1.0f) * 0.75f) + 0.2f) * Math.max(0.0f, f6) * e, -1));
            canvas.drawPath(this.h, this.d);
            canvas.translate(bm.M(10.66f), 0.0f);
            this.d.setColor(p0c.p1(((((((float) Math.sin((this.t + 0.17f) * 3.141592653589793d)) / 2.0f) + 1.0f) * 0.75f) + 0.2f) * Math.max(0.0f, f6) * e, -1));
            canvas.drawPath(this.h, this.d);
            canvas.restore();
            canvas.save();
            canvas.translate(((-bm.M(28.0f)) / 2.0f) * f, 0.0f);
            pn4 pn4Var = this.p;
            pn4Var.C = (int) (e * 255.0f);
            pn4Var.draw(canvas);
            canvas.restore();
            canvas.save();
            canvas.translate(((1.0f - Math.max(0.0f, f)) * bm.M(30.0f)) + ((this.r.centerX() + f3) - bm.M(30.0f)), this.r.centerY());
            this.d.setColor(p0c.p1(((((((float) Math.sin(this.t * 3.141592653589793d)) / 2.0f) + 1.0f) * 0.75f) + 0.2f) * Math.max(0.0f, f) * e, -1));
            canvas.drawPath(this.i, this.d);
            canvas.translate(bm.M(10.66f), 0.0f);
            this.d.setColor(p0c.p1(((((((float) Math.sin((this.t - 0.17f) * 3.141592653589793d)) / 2.0f) + 1.0f) * 0.75f) + 0.2f) * Math.max(0.0f, f) * e, -1));
            canvas.drawPath(this.i, this.d);
            canvas.restore();
            canvas.restore();
            gn gnVar = this.o;
            if (this.q && this.j) {
                z = true;
            } else {
                z = false;
            }
            float e2 = gnVar.e(z);
            if (e2 > 0.0f) {
                if (this.e == null) {
                    cd9 cd9Var = new cd9(2131624190, bm.M(24.0f), bm.M(24.0f), true, null);
                    this.e = cd9Var;
                    cd9Var.F(true);
                    this.e.setCallback(new ko(this, (byte) 10));
                    this.e.G(1);
                    this.e.start();
                }
                float M = this.g.c + bm.M(54.0f);
                RectF rectF2 = this.s;
                float f7 = M / 2.0f;
                float centerX = bounds.centerX() - f7;
                RectF rectF3 = this.r;
                float height = (rectF3.height() * e) + rectF3.top + bm.M(11.0f);
                float centerX2 = bounds.centerX() + f7;
                RectF rectF4 = this.r;
                rectF2.set(centerX, height, centerX2, (rectF4.height() * e) + rectF4.top + bm.M(11.0f) + bm.M(32.0f));
                canvas.save();
                float f8 = (0.25f * e2) + 0.75f;
                canvas.scale(f8, f8, this.s.centerX(), this.s.top);
                this.c.setColor(p0c.p1(e2 * 0.4f, -16777216));
                canvas.save();
                canvas.translate(this.s.centerX(), this.s.top);
                canvas.drawPath(this.f, this.c);
                canvas.restore();
                canvas.drawRoundRect(this.s, bm.M(8.0f), bm.M(8.0f), this.c);
                this.e.setBounds(bm.M(11.0f) + ((int) this.s.left), ((int) this.s.centerY()) - (bm.M(24.0f) / 2), bm.M(35.0f) + ((int) this.s.left), (bm.M(24.0f) / 2) + ((int) this.s.centerY()));
                this.e.setAlpha((int) (255.0f * e2));
                if (!this.e.j0) {
                    this.e.D(true);
                }
                this.e.draw(canvas);
                this.g.c(this.s.left + bm.M(39.0f), this.s.centerY(), e2, -1, canvas);
                canvas.restore();
            }
        }
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    @Override
    public final void setAlpha(int i) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}

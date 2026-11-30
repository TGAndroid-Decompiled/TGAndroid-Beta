package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class yw7 extends View {
    public long E;
    public float F;
    public final int[] G;
    public final float H;
    public final xw7 a;
    public final RectF b;
    private final Path c;
    public final m2b d;
    public final lm e;
    public final lm f;
    public final gn h;
    public final Paint n;
    public final Paint r;
    public final Drawable s;
    public final jgb w;
    public int x;
    public boolean y;

    public yw7(Context context, xw7 xw7Var, cl0 cl0Var) {
        super(context);
        this.b = new RectF();
        this.c = new Path();
        t43 t43Var = t43.h;
        this.e = new lm(320L, this, t43Var);
        this.f = new lm(320L, this, t43Var);
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.G = new int[2];
        this.H = 1.0f;
        this.a = xw7Var;
        g1f.a(this);
        this.s = context.getResources().getDrawable(2131232774).mutate();
        jgb jgbVar = new jgb();
        this.w = jgbVar;
        jgbVar.a = cl0Var;
        jgbVar.a();
        gn gnVar = new gn(false, true, true);
        this.h = gnVar;
        gnVar.u(-9866632);
        gnVar.w(gl.M(9.0f));
        gnVar.setCallback(this);
        gnVar.x(gl.o1("fonts/num.otf"));
        gnVar.K = true;
        paint.setColor(-14670806);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        fn2 fn2Var = new fn2(2131232774, 0);
        fn2Var.I = 1.8f;
        fn2Var.J = 1.8f;
        setCount(0);
        this.d = new m2b(1, 50);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        float M = gl.M(38.0f);
        float d = this.e.d(this.y);
        if (this.x > 0) {
            z = true;
        } else {
            z = false;
        }
        float d2 = this.f.d(z);
        RectF rectF = this.b;
        rectF.set((getWidth() - M) / 2.0f, (getHeight() - M) / 2.0f, (getWidth() + M) / 2.0f, (getHeight() + M) / 2.0f);
        int f = en2.f(d, -14670806, -548067);
        Paint paint = this.n;
        paint.setColor(f);
        jgb jgbVar = this.w;
        jgbVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        jgbVar.g.setColor(f);
        jgbVar.invalidateSelf();
        jgbVar.draw(canvas);
        int M2 = gl.M(20.0f);
        Drawable drawable = this.s;
        drawable.setBounds((getWidth() - M2) / 2, (getHeight() - M2) / 2, (getWidth() + M2) / 2, (getHeight() + M2) / 2);
        drawable.draw(canvas);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
        canvas.clipPath(this.c);
        float S1 = gl.S1(5.0f, 15.0f, d);
        m2b m2bVar = this.d;
        m2bVar.h = S1;
        m2bVar.g(rectF);
        m2bVar.d();
        m2bVar.b(canvas, -1, gl.S1(0.5f, 1.0f, d));
        invalidate();
        canvas.restore();
        if (d2 > 0.0f) {
            gn gnVar = this.h;
            float max = Math.max(gl.M(12.0f), gnVar.c() + gl.M(6.0f));
            float i = gnVar.i() * this.H * d2;
            canvas.save();
            RectF rectF2 = gl.P;
            rectF2.set(getWidth() - max, 0.0f, getWidth(), gl.M(13.0f));
            canvas.scale(i, i, rectF2.centerX(), rectF2.centerY());
            rectF2.inset(-gl.M(2.0f), -gl.M(2.0f));
            canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, this.r);
            rectF2.set(getWidth() - max, 0.0f, getWidth(), gl.M(13.0f));
            canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint);
            canvas.translate(((max - gnVar.c()) / 2.0f) + rectF2.left, gl.M(6.33f));
            gnVar.u(en2.f(d, -9866632, -1));
            gnVar.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.c(this);
    }

    public void setCount(int i) {
        this.x = i;
        gn gnVar = this.h;
        if (i > 50000) {
            gnVar.t(gl.p0(i, 0), true, true);
        } else {
            gnVar.t(sc6.E(i, ','), true, true);
        }
        invalidate();
        requestLayout();
    }

    public void setFilled(boolean z) {
        if (this.y == z) {
            return;
        }
        this.y = z;
        invalidate();
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.h != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}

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
public final class w38 extends View {
    public long H;
    public float I;
    public final int[] J;
    public final float K;
    public final v38 a;
    public final RectF b;
    private final Path c;
    public final d8b d;
    public final sn e;
    public final sn f;
    public final uo h;
    public final Paint n;
    public final Paint r;
    public final Drawable s;
    public final xlb w;
    public int x;
    public boolean y;

    public w38(Context context, v38 v38Var, bn0 bn0Var) {
        super(context);
        this.b = new RectF();
        this.c = new Path();
        h63 h63Var = h63.h;
        this.e = new sn(320L, this, h63Var);
        this.f = new sn(320L, this, h63Var);
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.J = new int[2];
        this.K = 1.0f;
        this.a = v38Var;
        cxh.a(this);
        this.s = context.getResources().getDrawable(2131232787).mutate();
        xlb xlbVar = new xlb();
        this.w = xlbVar;
        xlbVar.a = bn0Var;
        xlbVar.a();
        uo uoVar = new uo(false, true, true);
        this.h = uoVar;
        uoVar.u(-9866632);
        uoVar.w(nm.M(9.0f));
        uoVar.setCallback(this);
        uoVar.x(nm.r1("fonts/num.otf"));
        uoVar.K = true;
        paint.setColor(-14670806);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        so2 so2Var = new so2(2131232787, 0);
        so2Var.L = 1.8f;
        so2Var.M = 1.8f;
        setCount(0);
        this.d = new d8b(1, 50);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        float M = nm.M(38.0f);
        float e = this.e.e(this.y);
        if (this.x > 0) {
            z = true;
        } else {
            z = false;
        }
        float e2 = this.f.e(z);
        RectF rectF = this.b;
        rectF.set((getWidth() - M) / 2.0f, (getHeight() - M) / 2.0f, (getWidth() + M) / 2.0f, (getHeight() + M) / 2.0f);
        int f = ro2.f(e, -14670806, -548067);
        Paint paint = this.n;
        paint.setColor(f);
        xlb xlbVar = this.w;
        xlbVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        xlbVar.g.setColor(f);
        xlbVar.invalidateSelf();
        xlbVar.draw(canvas);
        int M2 = nm.M(20.0f);
        Drawable drawable = this.s;
        drawable.setBounds((getWidth() - M2) / 2, (getHeight() - M2) / 2, (getWidth() + M2) / 2, (getHeight() + M2) / 2);
        drawable.draw(canvas);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
        canvas.clipPath(this.c);
        float V1 = nm.V1(5.0f, 15.0f, e);
        d8b d8bVar = this.d;
        d8bVar.h = V1;
        d8bVar.g(rectF);
        d8bVar.d();
        d8bVar.b(canvas, -1, nm.V1(0.5f, 1.0f, e));
        invalidate();
        canvas.restore();
        if (e2 > 0.0f) {
            uo uoVar = this.h;
            float max = Math.max(nm.M(12.0f), uoVar.c() + nm.M(6.0f));
            float i = uoVar.i() * this.K * e2;
            canvas.save();
            RectF rectF2 = nm.P;
            rectF2.set(getWidth() - max, 0.0f, getWidth(), nm.M(13.0f));
            canvas.scale(i, i, rectF2.centerX(), rectF2.centerY());
            rectF2.inset(-nm.M(2.0f), -nm.M(2.0f));
            canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, this.r);
            rectF2.set(getWidth() - max, 0.0f, getWidth(), nm.M(13.0f));
            canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint);
            canvas.translate(((max - uoVar.c()) / 2.0f) + rectF2.left, nm.M(6.33f));
            uoVar.u(ro2.f(e, -9866632, -1));
            uoVar.draw(canvas);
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
        uo uoVar = this.h;
        if (i > 50000) {
            uoVar.t(nm.p0(i, 0), true, true);
        } else {
            uoVar.t(ki6.E(i, ','), true, true);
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

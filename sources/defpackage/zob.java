package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import org.telegram.tgnet.tl.TL_account;
public final class zob implements q8 {
    public final int a;
    public final da2 b;
    public final ayb c;
    public final eb9 d;
    public TL_account.TL_birthday e;
    public vub f;
    public vub[] g;
    public vub[] h;
    public boolean i;
    public vub j;
    public final RectF k = new RectF();
    public final Paint l = new Paint(1);
    public final e61 m;

    public zob(int i, da2 da2Var, ayb aybVar) {
        this.a = i;
        this.b = da2Var;
        this.c = aybVar;
        eb9 eb9Var = new eb9(2131623955, bm.M(66.0f), bm.M(66.0f), true, null);
        this.d = eb9Var;
        eb9Var.D(false);
        this.m = new e61(da2Var);
    }

    @Override
    public final void b(Canvas canvas) {
        int M = bm.M(66.0f);
        int width = (int) getWidth();
        int i = (width - M) / 2;
        eb9 eb9Var = this.d;
        eb9Var.setBounds(i, bm.M(9.0f), i + M, bm.M(9.0f) + M);
        eb9Var.draw(canvas);
        vub vubVar = this.f;
        float f = width;
        vubVar.c((f - vubVar.j()) / 2.0f, bm.M(15.0f) + M, 1.0f, -1, canvas);
        int h = (int) (this.f.h() + bm.M(15.0f) + M + bm.M(17.0f));
        int i2 = 0;
        for (int i3 = 0; i3 < this.g.length; i3++) {
            i2 = (int) (Math.max(this.g[i3].j(), this.h[i3].j()) + bm.M(9.0f) + bm.M(9.0f) + i2);
        }
        int i4 = (width - i2) / 2;
        int i5 = 0;
        int i6 = i4;
        while (i5 < this.g.length) {
            float max = Math.max(this.g[i5].j(), this.h[i5].j()) + bm.M(9.0f) + bm.M(9.0f);
            float f2 = i6;
            float f3 = (max / 2.0f) + f2;
            int i7 = (int) (f2 + max);
            vub vubVar2 = this.g[i5];
            vubVar2.c(f3 - (vubVar2.j() / 2.0f), h, 0.75f, -1, canvas);
            vub vubVar3 = this.h[i5];
            vubVar3.c(f3 - (vubVar3.j() / 2.0f), bm.M(16.0f) + h, 1.0f, -1, canvas);
            i5++;
            i6 = i7;
        }
        if (this.i) {
            canvas.save();
            float j = this.j.j() + bm.M(26.0f);
            float M2 = bm.M(30.0f);
            float M3 = bm.M(38.0f) + h;
            RectF rectF = this.k;
            rectF.set((f - j) / 2.0f, M3, (f + j) / 2.0f, M3 + M2);
            float a = this.m.a(0.1f);
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            float f4 = M2 / 2.0f;
            canvas.drawRoundRect(rectF, f4, f4, this.l);
            this.j.c(bm.M(13.0f) + rectF.left, rectF.centerY(), 1.0f, -1, canvas);
            canvas.restore();
        }
    }

    @Override
    public final void c() {
        this.d.N(null);
    }

    @Override
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override
    public final float f(int i) {
        return bm.M(4.0f);
    }

    @Override
    public final boolean g(float f, float f2, MotionEvent motionEvent) {
        boolean contains = this.k.contains(motionEvent.getX() - f, motionEvent.getY() - f2);
        int action = motionEvent.getAction();
        e61 e61Var = this.m;
        if (action == 0) {
            e61Var.c(contains);
        } else if (motionEvent.getAction() != 2) {
            if (motionEvent.getAction() == 1) {
                if (e61Var.i) {
                    dk.l(this.b.getContext(), ii6.M0(2131751631, null), ii6.M0(2131751630, null), this.e, new ip9(this, (byte) 21), null, true, false, this.c).O2();
                }
                e61Var.c(false);
            } else if (motionEvent.getAction() == 3) {
                e61Var.c(false);
            }
        }
        return e61Var.i;
    }

    @Override
    public final float getHeight() {
        int i;
        int M = bm.M(140.0f) + ((int) this.f.h());
        if (this.i) {
            i = bm.M(40.0f);
        } else {
            i = 0;
        }
        return M + i;
    }

    @Override
    public final float getWidth() {
        return bm.M(174.0f);
    }

    @Override
    public final void h() {
        this.d.N(this.b);
    }

    @Override
    public final boolean i() {
        return true;
    }

    @Override
    public final int j() {
        return bm.M(8.0f);
    }

    @Override
    public final void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        canvas.drawRoundRect(rectF, bm.M(16.0f), bm.M(16.0f), paint);
    }

    @Override
    public final void e(Canvas canvas) {
    }
}

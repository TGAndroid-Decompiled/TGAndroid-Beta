package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class ydc extends pmc {
    public final ue3 n3;
    public final gn o3;
    public final gn p3;
    public final RectF q3;
    public final Paint r3;
    public final gn s3;
    public Drawable t3;
    public int u3;
    public final Paint v3;
    public final kec w3;

    public ydc(kec kecVar, Activity activity, int i, xdc xdcVar, rdc rdcVar, rdc rdcVar2, k0c k0cVar) {
        super(activity, i, 0, false, xdcVar, rdcVar, rdcVar2, k0cVar);
        this.w3 = kecVar;
        this.n3 = new ue3((byte) 9);
        a73 a73Var = a73.h;
        this.o3 = new gn(320L, this, a73Var);
        this.p3 = new gn(320L, this, a73Var);
        this.q3 = new RectF();
        this.r3 = new Paint(1);
        this.s3 = new gn(420L, this, a73Var);
        this.v3 = new Paint(1);
    }

    @Override
    public final Integer d1(int i) {
        return 0;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        Canvas canvas2;
        float f;
        float f2;
        float f3;
        int i;
        boolean z2;
        float e = this.o3.e(canScrollHorizontally(-1));
        float e2 = this.p3.e(canScrollHorizontally(1));
        int i2 = (e > 0.0f ? 1 : (e == 0.0f ? 0 : -1));
        if (i2 <= 0 && e2 <= 0.0f) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        } else {
            canvas2 = canvas;
        }
        float width = getWidth();
        float f4 = 0.0f;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof fec) {
                fec fecVar = (fec) childAt;
                if (fecVar.s) {
                    if (width > fecVar.getX()) {
                        width = fecVar.getX();
                        RecyclerView.U(fecVar);
                    }
                    if (f4 < fecVar.getX() + fecVar.getWidth()) {
                        f4 = fecVar.getX() + fecVar.getWidth();
                        RecyclerView.U(fecVar);
                    }
                }
            }
        }
        int i4 = (f4 > width ? 1 : (f4 == width ? 0 : -1));
        k0c k0cVar = this.o2;
        if (i4 > 0) {
            int p1 = p0c.p1(0.06f, p0c.u0(p0c.A6, k0cVar));
            Paint paint = this.v3;
            paint.setColor(p1);
            RectF rectF = bm.P;
            f2 = 14.0f;
            f = 1.0f;
            rectF.set(width + bm.M(1.0f), (getHeight() - bm.M(28.0f)) / 2.0f, f4 - bm.M(1.0f), (bm.M(28.0f) + getHeight()) / 2.0f);
            canvas2.drawRoundRect(rectF, bm.M(14.0f), bm.M(14.0f), paint);
            if (this.t3 == null) {
                this.t3 = getContext().getResources().getDrawable(2131232215).mutate();
            }
            int u0 = p0c.u0(p0c.V8, k0cVar);
            if (this.u3 != u0) {
                Drawable drawable = this.t3;
                this.u3 = u0;
                drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
            this.t3.setBounds((int) (bm.M(-17.0f) + f4), (int) (rectF.top + bm.M(10.0f)), (int) (f4 + bm.M(-7.0f)), (int) (rectF.top + bm.M(20.0f)));
            this.t3.draw(canvas2);
        } else {
            f = 1.0f;
            f2 = 14.0f;
        }
        super.dispatchDraw(canvas);
        kec kecVar = this.w3;
        long j = kecVar.L;
        int i5 = (j > kecVar.f0 ? 1 : (j == kecVar.f0 ? 0 : -1));
        gn gnVar = this.s3;
        if (i5 != 0) {
            kecVar.M = j;
            gnVar.f(true, 0.0f);
        }
        kecVar.L = kecVar.f0;
        fec fecVar2 = null;
        fec fecVar3 = null;
        int i6 = 0;
        while (i6 < getChildCount()) {
            View childAt2 = getChildAt(i6);
            if (childAt2 instanceof fec) {
                fec fecVar4 = (fec) childAt2;
                if (!fecVar4.y) {
                    i = i2;
                    if (fecVar4.getTopicId() == kecVar.f0) {
                        fecVar2 = fecVar4;
                    }
                    z2 = z;
                    if (fecVar4.getTopicId() == kecVar.M) {
                        fecVar3 = fecVar4;
                    }
                    i6++;
                    i2 = i;
                    z = z2;
                }
            }
            i = i2;
            z2 = z;
            i6++;
            i2 = i;
            z = z2;
        }
        int i7 = i2;
        boolean z3 = z;
        if (fecVar2 != null) {
            float x = fecVar2.getX() + bm.M(f);
            float y = fecVar2.getY() + bm.M(4.0f);
            float x2 = (fecVar2.getX() + fecVar2.getWidth()) - bm.M(f);
            float y2 = (fecVar2.getY() + getHeight()) - bm.M(4.0f);
            RectF rectF2 = this.q3;
            rectF2.set(x, y, x2, y2);
            if (fecVar3 != null) {
                RectF rectF3 = bm.P;
                rectF3.set(fecVar3.getX() + bm.M(f), fecVar3.getY() + bm.M(4.0f), (fecVar3.getX() + fecVar3.getWidth()) - bm.M(f), (fecVar3.getY() + getHeight()) - bm.M(4.0f));
                bm.Z1(gnVar.f(false, f), rectF3, rectF2, rectF2);
            }
            int p = fp2.p(p0c.u0(p0c.xi, k0cVar), 31);
            Paint paint2 = this.r3;
            paint2.setColor(p);
            canvas2.drawRoundRect(rectF2, bm.M(f2), bm.M(f2), paint2);
        }
        if (z3) {
            canvas2.save();
            ue3 ue3Var = this.n3;
            if (i7 > 0) {
                RectF rectF4 = bm.P;
                f3 = 0.0f;
                rectF4.set(0.0f, 0.0f, bm.M(12.0f), getHeight());
                ue3Var.q(canvas2, rectF4, 0, e);
            } else {
                f3 = 0.0f;
            }
            if (e2 > f3) {
                RectF rectF5 = bm.P;
                rectF5.set(getWidth() - bm.M(12.0f), f3, getWidth(), getHeight());
                ue3Var.q(canvas2, rectF5, 2, e2);
            }
            canvas2.restore();
            canvas2.restore();
        }
    }
}

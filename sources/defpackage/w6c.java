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
public final class w6c extends pfc {
    public final no3 n3;
    public final tm o3;
    public final tm p3;
    public final RectF q3;
    public final Paint r3;
    public final tm s3;
    public Drawable t3;
    public int u3;
    public final Paint v3;
    public final i7c w3;

    public w6c(i7c i7cVar, Activity activity, int i, v6c v6cVar, q6c q6cVar, q6c q6cVar2, rtb rtbVar) {
        super(activity, i, 0, false, v6cVar, q6cVar, q6cVar2, rtbVar);
        this.w3 = i7cVar;
        this.n3 = new no3((byte) 8);
        j63 j63Var = j63.h;
        this.o3 = new tm(320L, this, j63Var);
        this.p3 = new tm(320L, this, j63Var);
        this.q3 = new RectF();
        this.r3 = new Paint(1);
        this.s3 = new tm(420L, this, j63Var);
        this.v3 = new Paint(1);
    }

    @Override
    public final Integer a1(int i) {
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
        float d = this.o3.d(canScrollHorizontally(-1));
        float d2 = this.p3.d(canScrollHorizontally(1));
        int i2 = (d > 0.0f ? 1 : (d == 0.0f ? 0 : -1));
        if (i2 <= 0 && d2 <= 0.0f) {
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
            if (childAt instanceof d7c) {
                d7c d7cVar = (d7c) childAt;
                if (d7cVar.s) {
                    if (width > d7cVar.getX()) {
                        width = d7cVar.getX();
                        RecyclerView.S(d7cVar);
                    }
                    if (f4 < d7cVar.getX() + d7cVar.getWidth()) {
                        f4 = d7cVar.getX() + d7cVar.getWidth();
                        RecyclerView.S(d7cVar);
                    }
                }
            }
        }
        int i4 = (f4 > width ? 1 : (f4 == width ? 0 : -1));
        rtb rtbVar = this.o2;
        if (i4 > 0) {
            int p1 = wtb.p1(0.06f, wtb.v0(wtb.G6, rtbVar));
            Paint paint = this.v3;
            paint.setColor(p1);
            RectF rectF = ol.P;
            f2 = 14.0f;
            f = 1.0f;
            rectF.set(width + ol.M(1.0f), (getHeight() - ol.M(28.0f)) / 2.0f, f4 - ol.M(1.0f), (ol.M(28.0f) + getHeight()) / 2.0f);
            canvas2.drawRoundRect(rectF, ol.M(14.0f), ol.M(14.0f), paint);
            if (this.t3 == null) {
                this.t3 = getContext().getResources().getDrawable(2131232209).mutate();
            }
            int v0 = wtb.v0(wtb.b9, rtbVar);
            if (this.u3 != v0) {
                Drawable drawable = this.t3;
                this.u3 = v0;
                drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
            this.t3.setBounds((int) (ol.M(-17.0f) + f4), (int) (rectF.top + ol.M(10.0f)), (int) (f4 + ol.M(-7.0f)), (int) (rectF.top + ol.M(20.0f)));
            this.t3.draw(canvas2);
        } else {
            f = 1.0f;
            f2 = 14.0f;
        }
        super.dispatchDraw(canvas);
        i7c i7cVar = this.w3;
        long j = i7cVar.L;
        int i5 = (j > i7cVar.f0 ? 1 : (j == i7cVar.f0 ? 0 : -1));
        tm tmVar = this.s3;
        if (i5 != 0) {
            i7cVar.M = j;
            tmVar.e(true, 0.0f);
        }
        i7cVar.L = i7cVar.f0;
        d7c d7cVar2 = null;
        d7c d7cVar3 = null;
        int i6 = 0;
        while (i6 < getChildCount()) {
            View childAt2 = getChildAt(i6);
            if (childAt2 instanceof d7c) {
                d7c d7cVar4 = (d7c) childAt2;
                if (!d7cVar4.y) {
                    i = i2;
                    if (d7cVar4.getTopicId() == i7cVar.f0) {
                        d7cVar2 = d7cVar4;
                    }
                    z2 = z;
                    if (d7cVar4.getTopicId() == i7cVar.M) {
                        d7cVar3 = d7cVar4;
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
        if (d7cVar2 != null) {
            float x = d7cVar2.getX() + ol.M(f);
            float y = d7cVar2.getY() + ol.M(4.0f);
            float x2 = (d7cVar2.getX() + d7cVar2.getWidth()) - ol.M(f);
            float y2 = (d7cVar2.getY() + getHeight()) - ol.M(4.0f);
            RectF rectF2 = this.q3;
            rectF2.set(x, y, x2, y2);
            if (d7cVar3 != null) {
                RectF rectF3 = ol.P;
                rectF3.set(d7cVar3.getX() + ol.M(f), d7cVar3.getY() + ol.M(4.0f), (d7cVar3.getX() + d7cVar3.getWidth()) - ol.M(f), (d7cVar3.getY() + getHeight()) - ol.M(4.0f));
                ol.W1(tmVar.e(false, f), rectF3, rectF2, rectF2);
            }
            int o = lo2.o(wtb.v0(wtb.Fi, rtbVar), 31);
            Paint paint2 = this.r3;
            paint2.setColor(o);
            canvas2.drawRoundRect(rectF2, ol.M(f2), ol.M(f2), paint2);
        }
        if (z3) {
            canvas2.save();
            no3 no3Var = this.n3;
            if (i7 > 0) {
                RectF rectF4 = ol.P;
                f3 = 0.0f;
                rectF4.set(0.0f, 0.0f, ol.M(12.0f), getHeight());
                no3Var.r(canvas2, rectF4, 0, d);
            } else {
                f3 = 0.0f;
            }
            if (d2 > f3) {
                RectF rectF5 = ol.P;
                rectF5.set(getWidth() - ol.M(12.0f), f3, getWidth(), getHeight());
                no3Var.r(canvas2, rectF5, 2, d2);
            }
            canvas2.restore();
            canvas2.restore();
        }
    }
}

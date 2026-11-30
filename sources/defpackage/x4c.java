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
public final class x4c extends odc {
    public final cn3 n3;
    public final mm o3;
    public final mm p3;
    public final RectF q3;
    public final Paint r3;
    public final mm s3;
    public Drawable t3;
    public int u3;
    public final Paint v3;
    public final j5c w3;

    public x4c(j5c j5cVar, Activity activity, int i, w4c w4cVar, r4c r4cVar, r4c r4cVar2, trb trbVar) {
        super(activity, i, 0, false, w4cVar, r4cVar, r4cVar2, trbVar);
        this.w3 = j5cVar;
        this.n3 = new cn3((byte) 8);
        v43 v43Var = v43.h;
        this.o3 = new mm(320L, this, v43Var);
        this.p3 = new mm(320L, this, v43Var);
        this.q3 = new RectF();
        this.r3 = new Paint(1);
        this.s3 = new mm(420L, this, v43Var);
        this.v3 = new Paint(1);
    }

    @Override
    public final Integer Z0(int i) {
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
            if (childAt instanceof e5c) {
                e5c e5cVar = (e5c) childAt;
                if (e5cVar.s) {
                    if (width > e5cVar.getX()) {
                        width = e5cVar.getX();
                        RecyclerView.S(e5cVar);
                    }
                    if (f4 < e5cVar.getX() + e5cVar.getWidth()) {
                        f4 = e5cVar.getX() + e5cVar.getWidth();
                        RecyclerView.S(e5cVar);
                    }
                }
            }
        }
        int i4 = (f4 > width ? 1 : (f4 == width ? 0 : -1));
        trb trbVar = this.o2;
        if (i4 > 0) {
            int p1 = xrb.p1(0.06f, xrb.v0(xrb.G6, trbVar));
            Paint paint = this.v3;
            paint.setColor(p1);
            RectF rectF = hl.P;
            f2 = 14.0f;
            f = 1.0f;
            rectF.set(width + hl.M(1.0f), (getHeight() - hl.M(28.0f)) / 2.0f, f4 - hl.M(1.0f), (hl.M(28.0f) + getHeight()) / 2.0f);
            canvas2.drawRoundRect(rectF, hl.M(14.0f), hl.M(14.0f), paint);
            if (this.t3 == null) {
                this.t3 = getContext().getResources().getDrawable(2131232209).mutate();
            }
            int v0 = xrb.v0(xrb.b9, trbVar);
            if (this.u3 != v0) {
                Drawable drawable = this.t3;
                this.u3 = v0;
                drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
            this.t3.setBounds((int) (hl.M(-17.0f) + f4), (int) (rectF.top + hl.M(10.0f)), (int) (f4 + hl.M(-7.0f)), (int) (rectF.top + hl.M(20.0f)));
            this.t3.draw(canvas2);
        } else {
            f = 1.0f;
            f2 = 14.0f;
        }
        super.dispatchDraw(canvas);
        j5c j5cVar = this.w3;
        long j = j5cVar.L;
        int i5 = (j > j5cVar.f0 ? 1 : (j == j5cVar.f0 ? 0 : -1));
        mm mmVar = this.s3;
        if (i5 != 0) {
            j5cVar.M = j;
            mmVar.e(true, 0.0f);
        }
        j5cVar.L = j5cVar.f0;
        e5c e5cVar2 = null;
        e5c e5cVar3 = null;
        int i6 = 0;
        while (i6 < getChildCount()) {
            View childAt2 = getChildAt(i6);
            if (childAt2 instanceof e5c) {
                e5c e5cVar4 = (e5c) childAt2;
                if (!e5cVar4.y) {
                    i = i2;
                    if (e5cVar4.getTopicId() == j5cVar.f0) {
                        e5cVar2 = e5cVar4;
                    }
                    z2 = z;
                    if (e5cVar4.getTopicId() == j5cVar.M) {
                        e5cVar3 = e5cVar4;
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
        if (e5cVar2 != null) {
            float x = e5cVar2.getX() + hl.M(f);
            float y = e5cVar2.getY() + hl.M(4.0f);
            float x2 = (e5cVar2.getX() + e5cVar2.getWidth()) - hl.M(f);
            float y2 = (e5cVar2.getY() + getHeight()) - hl.M(4.0f);
            RectF rectF2 = this.q3;
            rectF2.set(x, y, x2, y2);
            if (e5cVar3 != null) {
                RectF rectF3 = hl.P;
                rectF3.set(e5cVar3.getX() + hl.M(f), e5cVar3.getY() + hl.M(4.0f), (e5cVar3.getX() + e5cVar3.getWidth()) - hl.M(f), (e5cVar3.getY() + getHeight()) - hl.M(4.0f));
                hl.W1(mmVar.e(false, f), rectF3, rectF2, rectF2);
            }
            int o = fn2.o(xrb.v0(xrb.Fi, trbVar), 31);
            Paint paint2 = this.r3;
            paint2.setColor(o);
            canvas2.drawRoundRect(rectF2, hl.M(f2), hl.M(f2), paint2);
        }
        if (z3) {
            canvas2.save();
            cn3 cn3Var = this.n3;
            if (i7 > 0) {
                RectF rectF4 = hl.P;
                f3 = 0.0f;
                rectF4.set(0.0f, 0.0f, hl.M(12.0f), getHeight());
                cn3Var.r(canvas2, rectF4, 0, d);
            } else {
                f3 = 0.0f;
            }
            if (d2 > f3) {
                RectF rectF5 = hl.P;
                rectF5.set(getWidth() - hl.M(12.0f), f3, getWidth(), getHeight());
                cn3Var.r(canvas2, rectF5, 2, d2);
            }
            canvas2.restore();
            canvas2.restore();
        }
    }
}

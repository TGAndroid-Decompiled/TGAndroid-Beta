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
public final class wlc extends yuc {
    public final b73 q3;
    public final io r3;
    public final io s3;
    public final RectF t3;
    public final Paint u3;
    public final io v3;
    public Drawable w3;
    public int x3;
    public final Paint y3;
    public final imc z3;

    public wlc(imc imcVar, Activity activity, int i, vlc vlcVar, plc plcVar, plc plcVar2, h8c h8cVar) {
        super(activity, i, 0, false, vlcVar, plcVar, plcVar2, h8cVar);
        this.z3 = imcVar;
        this.q3 = new b73((byte) 13);
        m93 m93Var = m93.h;
        this.r3 = new io(320L, this, m93Var);
        this.s3 = new io(320L, this, m93Var);
        this.t3 = new RectF();
        this.u3 = new Paint(1);
        this.v3 = new io(420L, this, m93Var);
        this.y3 = new Paint(1);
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
        float e = this.r3.e(canScrollHorizontally(-1));
        float e2 = this.s3.e(canScrollHorizontally(1));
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
            if (childAt instanceof dmc) {
                dmc dmcVar = (dmc) childAt;
                if (dmcVar.s) {
                    if (width > dmcVar.getX()) {
                        width = dmcVar.getX();
                        RecyclerView.U(dmcVar);
                    }
                    if (f4 < dmcVar.getX() + dmcVar.getWidth()) {
                        f4 = dmcVar.getX() + dmcVar.getWidth();
                        RecyclerView.U(dmcVar);
                    }
                }
            }
        }
        int i4 = (f4 > width ? 1 : (f4 == width ? 0 : -1));
        h8c h8cVar = this.r2;
        if (i4 > 0) {
            int q1 = l8c.q1(0.06f, l8c.u0(l8c.A6, h8cVar));
            Paint paint = this.y3;
            paint.setColor(q1);
            RectF rectF = cn.P;
            f2 = 14.0f;
            f = 1.0f;
            rectF.set(width + cn.M(1.0f), (getHeight() - cn.M(28.0f)) / 2.0f, f4 - cn.M(1.0f), (cn.M(28.0f) + getHeight()) / 2.0f);
            canvas2.drawRoundRect(rectF, cn.M(14.0f), cn.M(14.0f), paint);
            if (this.w3 == null) {
                this.w3 = getContext().getResources().getDrawable(2131232216).mutate();
            }
            int u0 = l8c.u0(l8c.V8, h8cVar);
            if (this.x3 != u0) {
                Drawable drawable = this.w3;
                this.x3 = u0;
                drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
            this.w3.setBounds((int) (cn.M(-17.0f) + f4), (int) (rectF.top + cn.M(10.0f)), (int) (f4 + cn.M(-7.0f)), (int) (rectF.top + cn.M(20.0f)));
            this.w3.draw(canvas2);
        } else {
            f = 1.0f;
            f2 = 14.0f;
        }
        super.dispatchDraw(canvas);
        imc imcVar = this.z3;
        long j = imcVar.O;
        int i5 = (j > imcVar.i0 ? 1 : (j == imcVar.i0 ? 0 : -1));
        io ioVar = this.v3;
        if (i5 != 0) {
            imcVar.P = j;
            ioVar.f(true, 0.0f);
        }
        imcVar.O = imcVar.i0;
        dmc dmcVar2 = null;
        dmc dmcVar3 = null;
        int i6 = 0;
        while (i6 < getChildCount()) {
            View childAt2 = getChildAt(i6);
            if (childAt2 instanceof dmc) {
                dmc dmcVar4 = (dmc) childAt2;
                if (!dmcVar4.y) {
                    i = i2;
                    if (dmcVar4.getTopicId() == imcVar.i0) {
                        dmcVar2 = dmcVar4;
                    }
                    z2 = z;
                    if (dmcVar4.getTopicId() == imcVar.P) {
                        dmcVar3 = dmcVar4;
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
        if (dmcVar2 != null) {
            float x = dmcVar2.getX() + cn.M(f);
            float y = dmcVar2.getY() + cn.M(4.0f);
            float x2 = (dmcVar2.getX() + dmcVar2.getWidth()) - cn.M(f);
            float y2 = (dmcVar2.getY() + getHeight()) - cn.M(4.0f);
            RectF rectF2 = this.t3;
            rectF2.set(x, y, x2, y2);
            if (dmcVar3 != null) {
                RectF rectF3 = cn.P;
                rectF3.set(dmcVar3.getX() + cn.M(f), dmcVar3.getY() + cn.M(4.0f), (dmcVar3.getX() + dmcVar3.getWidth()) - cn.M(f), (dmcVar3.getY() + getHeight()) - cn.M(4.0f));
                cn.Z1(ioVar.f(false, f), rectF3, rectF2, rectF2);
            }
            int p = or2.p(l8c.u0(l8c.xi, h8cVar), 31);
            Paint paint2 = this.u3;
            paint2.setColor(p);
            canvas2.drawRoundRect(rectF2, cn.M(f2), cn.M(f2), paint2);
        }
        if (z3) {
            canvas2.save();
            b73 b73Var = this.q3;
            if (i7 > 0) {
                RectF rectF4 = cn.P;
                f3 = 0.0f;
                rectF4.set(0.0f, 0.0f, cn.M(12.0f), getHeight());
                b73Var.l(canvas2, rectF4, 0, e);
            } else {
                f3 = 0.0f;
            }
            if (e2 > f3) {
                RectF rectF5 = cn.P;
                rectF5.set(getWidth() - cn.M(12.0f), f3, getWidth(), getHeight());
                b73Var.l(canvas2, rectF5, 2, e2);
            }
            canvas2.restore();
            canvas2.restore();
        }
    }
}

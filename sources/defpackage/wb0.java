package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class wb0 extends ne0 {
    public final byte H;
    public final Object I;

    public wb0(cw0 cw0Var, Context context) {
        super(context);
        this.H = (byte) 1;
        this.I = cw0Var;
        this.a = new ml(this, this, (byte) 1);
    }

    @Override
    public final ImageReceiver c() {
        switch (this.H) {
            case 6:
                return new ml(this, this, (byte) 4);
            default:
                return super.c();
        }
    }

    @Override
    public final void invalidate() {
        byte b = this.H;
        Object obj = this.I;
        switch (b) {
            case 0:
                super.invalidate();
                ((xb0) obj).invalidate();
                return;
            case 1:
            case 6:
            default:
                super.invalidate();
                return;
            case 2:
                m81 m81Var = ((ui1) obj).h;
                if (m81Var != null) {
                    m81Var.invalidate();
                }
                super.invalidate();
                return;
            case 3:
                m81 m81Var2 = ((ha2) obj).f;
                if (m81Var2 != null) {
                    m81Var2.invalidate();
                }
                super.invalidate();
                return;
            case 4:
                if (!sl5.b(this)) {
                    super.invalidate();
                    ((d04) obj).f();
                    return;
                }
                return;
            case 5:
                m81 m81Var3 = ((yf5) obj).e;
                if (m81Var3 != null) {
                    m81Var3.invalidate();
                }
                super.invalidate();
                return;
            case 7:
                m81 m81Var4 = ((kj6) obj).h;
                if (m81Var4 != null) {
                    m81Var4.invalidate();
                }
                super.invalidate();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.H;
        float f = 1.0f;
        Object obj = this.I;
        switch (b) {
            case 1:
                if (((cw0) obj).w) {
                    super.onDraw(canvas);
                    return;
                }
                Drawable t = this.a.t();
                if (t != null) {
                    this.a.i0(0.0f, 0.0f, getWidth(), (getWidth() / t.getIntrinsicWidth()) * t.getIntrinsicHeight());
                    this.a.h(canvas, null);
                    return;
                }
                return;
            case 8:
                if (this.a.R0) {
                    RectF rectF = gl.P;
                    rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    ((ua8) obj).a(1.0f, canvas, rectF, true);
                }
                super.onDraw(canvas);
                return;
            case 9:
                xja xjaVar = (xja) obj;
                wb0 wb0Var = xjaVar.b;
                if (wb0Var.getImageReceiver().B()) {
                    f = 1.0f - wb0Var.getImageReceiver().i1;
                }
                xjaVar.d.setAlpha(f);
                xjaVar.a.setAlpha(f);
                super.onDraw(canvas);
                return;
            case 10:
                yfc yfcVar = (yfc) obj;
                b92 b92Var = yfcVar.U;
                if (yfcVar.G) {
                    b92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    tbb.h(yfcVar.V, canvas, this.a, b92Var);
                    return;
                }
                super.onDraw(canvas);
                return;
            case 11:
                super.onDraw(canvas);
                t0d t0dVar = (t0d) obj;
                u0d u0dVar = t0dVar.s;
                Object obj2 = t0dVar.h;
                if ((obj2 instanceof o1d) || (obj2 instanceof p1d)) {
                    canvas.drawLine(1.0f, 0.0f, getMeasuredWidth() - 1, 0.0f, u0dVar.n);
                    canvas.drawLine(0.0f, 0.0f, 0.0f, getMeasuredHeight(), u0dVar.n);
                    canvas.drawLine(getMeasuredWidth() - 1, 0.0f, getMeasuredWidth() - 1, getMeasuredHeight(), u0dVar.n);
                    canvas.drawLine(1.0f, getMeasuredHeight() - 1, getMeasuredWidth() - 1, getMeasuredHeight() - 1, u0dVar.n);
                }
                if (t0dVar.e) {
                    u0dVar.r.setColor(ctb.b0);
                    int measuredWidth = getMeasuredWidth() / 2;
                    int measuredHeight = getMeasuredHeight() / 2;
                    canvas.drawCircle(measuredWidth, measuredHeight, gl.M(20.0f), u0dVar.r);
                    Drawable drawable = u0dVar.w;
                    drawable.setBounds(pp1.A(2, measuredWidth, drawable), pp1.y(2, measuredHeight, u0dVar.w), pp1.w(2, measuredWidth, u0dVar.w), pp1.i(2, measuredHeight, u0dVar.w));
                    u0dVar.w.draw(canvas);
                    return;
                }
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.H) {
            case 6:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(240.0f), 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.H) {
            case 10:
                if (((yfc) this.I).U.a(this, motionEvent)) {
                    return true;
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.H) {
            case 6:
                if (drawable != ((ag6) this.I).n && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public wb0(byte b, Context context, Object obj) {
        super(context);
        this.H = b;
        this.I = obj;
    }

    @Override
    public final void invalidate(Rect rect) {
        switch (this.H) {
            case 0:
                super.invalidate(rect);
                ((xb0) this.I).invalidate();
                return;
            default:
                super.invalidate(rect);
                return;
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        byte b = this.H;
        Object obj = this.I;
        switch (b) {
            case 0:
                super.invalidate(i, i2, i3, i4);
                ((xb0) obj).invalidate();
                return;
            case 1:
            case 6:
            default:
                super.invalidate(i, i2, i3, i4);
                return;
            case 2:
                m81 m81Var = ((ui1) obj).h;
                if (m81Var != null) {
                    m81Var.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 3:
                m81 m81Var2 = ((ha2) obj).f;
                if (m81Var2 != null) {
                    m81Var2.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 4:
                if (sl5.b(this)) {
                    return;
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 5:
                m81 m81Var3 = ((yf5) obj).e;
                if (m81Var3 != null) {
                    m81Var3.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 7:
                m81 m81Var4 = ((kj6) obj).h;
                if (m81Var4 != null) {
                    m81Var4.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
        }
    }
}

package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.b0;
public final class wb extends View {
    public final byte a;
    public Object b;

    public wb(LaunchActivity launchActivity, le5 le5Var) {
        super(launchActivity);
        this.a = (byte) 15;
        this.b = le5Var;
        dv7.i(this);
        setOnClickListener(new tg3(this, launchActivity, (byte) 27));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 8:
                zm0 zm0Var = ((yb2) this.b).M;
                if (zm0Var != null) {
                    zm0Var.draw(canvas);
                }
                super.dispatchDraw(canvas);
                return;
            case 15:
                super.dispatchDraw(canvas);
                le5 le5Var = (le5) this.b;
                if (le5Var != null && le5Var.a(canvas, getMeasuredWidth(), 0.0f)) {
                    invalidate();
                    return;
                }
                return;
            case 19:
                super.dispatchDraw(canvas);
                g46 g46Var = ((ek8) this.b).w0;
                if (g46Var != null) {
                    g46Var.d(canvas);
                    return;
                }
                return;
            case 24:
                super.dispatchDraw(canvas);
                r48 r48Var = ((kjb) this.b).o0;
                if (r48Var != null) {
                    r48Var.d(canvas);
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 16:
                super.draw(canvas);
                ((dtb) this.b).e(canvas, (getMeasuredWidth() - ((dtb) this.b).j()) / 2.0f, getMeasuredHeight() / 2.0f);
                return;
            default:
                super.draw(canvas);
                return;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 13:
                super.onAttachedToWindow();
                z25 z25Var = (z25) this.b;
                if (z25Var != null && !z25Var.i) {
                    z25Var.i = true;
                    z25Var.a();
                    gm3 gm3Var = new gm3(z25Var, (byte) 12);
                    z25Var.h = gm3Var;
                    be6.a(gm3Var);
                    return;
                }
                return;
            case 15:
                super.onAttachedToWindow();
                le5 le5Var = (le5) this.b;
                if (le5Var != null) {
                    le5Var.g = this;
                    int i = 0;
                    while (true) {
                        me5[] me5VarArr = le5Var.c;
                        if (i < me5VarArr.length) {
                            me5 me5Var = me5VarArr[i];
                            me5Var.i.add(this);
                            me5Var.a();
                            i++;
                        } else {
                            return;
                        }
                    }
                } else {
                    return;
                }
            case 23:
                super.onAttachedToWindow();
                ((l28) this.b).f = true;
                return;
            default:
                super.onAttachedToWindow();
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        int i = 0;
        switch (this.a) {
            case 13:
                super.onDetachedFromWindow();
                z25 z25Var = (z25) this.b;
                if (z25Var != null && z25Var.i) {
                    z25Var.i = false;
                    z25Var.a();
                    gm3 gm3Var = z25Var.h;
                    HashSet hashSet = be6.n;
                    if (hashSet != null) {
                        hashSet.remove(gm3Var);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                super.onDetachedFromWindow();
                le5 le5Var = (le5) this.b;
                if (le5Var == null || le5Var.g == this) {
                    return;
                }
                while (true) {
                    me5[] me5VarArr = le5Var.c;
                    if (i < me5VarArr.length) {
                        me5 me5Var = me5VarArr[i];
                        me5Var.i.remove(this);
                        me5Var.a();
                        i++;
                    } else {
                        le5Var.g = null;
                        return;
                    }
                }
                break;
            case 23:
                super.onDetachedFromWindow();
                ((l28) this.b).f = false;
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        p33 p33Var;
        int ceil;
        int i;
        int i2;
        int ceil2;
        int i3;
        int i4;
        switch (this.a) {
            case 2:
                at0 at0Var = (at0) this.b;
                canvas.drawColor(at0Var.s);
                if (at0Var.e.c(canvas, getWidth())) {
                    invalidate();
                    return;
                }
                return;
            case 9:
                super.onDraw(canvas);
                xq2 xq2Var = (xq2) this.b;
                q65 q65Var = xq2Var.A1;
                float max = Math.max(xq2Var.h1.e, xq2Var.i1.e);
                q65 q65Var2 = xq2Var.z1;
                q65Var2.c(bm.M(42.0f) + xq2Var.K1.b, 0);
                q65Var2.setBounds(0, 0, getWidth(), bm.M(56.0f) + xq2Var.K1.b);
                int i5 = nwb.a7;
                q65Var2.b(nwb.r1(bm.U1(1.0f, 0.8f, max), nwb.w0(i5, xq2Var.H0)));
                q65Var2.draw(canvas);
                if (xq2Var.D1) {
                    max = 1.0f;
                }
                int X1 = bm.X1(max, bm.M(48.0f) + xq2Var.K1.d, 0);
                int X12 = bm.X1(max, bm.M(72.0f), 0) + xq2Var.K1.d;
                float U1 = bm.U1(0.8f, bm.S0(xq2Var.K1.d), max);
                q65Var.c(0, X1);
                q65Var.setBounds(0, getHeight() - X12, getWidth(), getHeight());
                q65Var.b(nwb.r1(U1, nwb.w0(i5, xq2Var.H0)));
                q65Var.draw(canvas);
                return;
            case 10:
                if (((p33) this.b).Q1) {
                    canvas.drawRect(p33Var.s0, 0.0f, getMeasuredWidth() - p33Var.s0, 1.0f, nwb.j0);
                    return;
                }
                return;
            case 11:
                om omVar = ((yh3) this.b).n4;
                omVar.setBounds(0, 0, getWidth(), getHeight());
                omVar.draw(canvas);
                return;
            case 20:
                super.onDraw(canvas);
                fa6 fa6Var = (fa6) this.b;
                if (fa6Var.g2 - fa6Var.f2 > 1) {
                    Paint V0 = nwb.V0("paintDivider", fa6Var.H0);
                    if (V0 == null) {
                        V0 = nwb.j0;
                    }
                    canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, V0);
                    return;
                }
                return;
            case 21:
                canvas.drawColor(nwb.w0(nwb.e7, ((po7) this.b).H0));
                return;
            case 25:
                qf8 qf8Var = (qf8) this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, qf8Var.c.size())));
                TextPaint textPaint = qf8Var.V;
                int max2 = Math.max(bm.M(16.0f) + ((int) Math.ceil(textPaint.measureText(format))), bm.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint.setColor(nwb.x0(null, nwb.C5, false));
                Paint paint = qf8Var.X;
                paint.setColor(nwb.x0(null, nwb.h5, false));
                RectF rectF = qf8Var.W;
                int i6 = max2 / 2;
                rectF.set(measuredWidth - i6, 0.0f, i6 + measuredWidth, getMeasuredHeight());
                canvas.drawRoundRect(rectF, bm.M(12.0f), bm.M(12.0f), paint);
                paint.setColor(nwb.x0(null, nwb.B5, false));
                rectF.set(bm.M(2.0f) + i, bm.M(2.0f), i2 - bm.M(2.0f), getMeasuredHeight() - bm.M(2.0f));
                canvas.drawRoundRect(rectF, bm.M(10.0f), bm.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (ceil / 2), bm.M(16.2f), textPaint);
                return;
            case 26:
                eh8 eh8Var = (eh8) this.b;
                String format2 = String.format("%d", Integer.valueOf(Math.max(1, eh8Var.c.size())));
                TextPaint textPaint2 = eh8Var.i0;
                int max3 = Math.max(bm.M(16.0f) + ((int) Math.ceil(textPaint2.measureText(format2))), bm.M(24.0f));
                int measuredWidth2 = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint2.setColor(nwb.x0(null, nwb.C5, false));
                Paint paint2 = eh8Var.k0;
                paint2.setColor(nwb.x0(null, eh8Var.v0, false));
                RectF rectF2 = eh8Var.j0;
                int i7 = max3 / 2;
                rectF2.set(measuredWidth2 - i7, 0.0f, i7 + measuredWidth2, getMeasuredHeight());
                canvas.drawRoundRect(rectF2, bm.M(12.0f), bm.M(12.0f), paint2);
                paint2.setColor(nwb.x0(null, nwb.B5, false));
                rectF2.set(bm.M(2.0f) + i3, bm.M(2.0f), i4 - bm.M(2.0f), getMeasuredHeight() - bm.M(2.0f));
                canvas.drawRoundRect(rectF2, bm.M(10.0f), bm.M(10.0f), paint2);
                canvas.drawText(format2, measuredWidth2 - (ceil2 / 2), bm.M(16.2f), textPaint2);
                return;
            case 27:
                ((PhotoViewer) this.b).q3.a(canvas, this);
                return;
            case 28:
                super.onDraw(canvas);
                ((lk8) this.b).j(canvas, getMeasuredWidth(), getMeasuredHeight());
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 2:
                at0 at0Var = (at0) this.b;
                if (at0Var.G) {
                    at0Var.e.m(motionEvent, true);
                }
                return at0Var.G;
            default:
                return super.onHoverEvent(motionEvent);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int round;
        int i5;
        int i6;
        int i7 = 0;
        switch (this.a) {
            case 0:
                fc fcVar = (fc) this.b;
                if (fcVar.I) {
                    i3 = (fc.A0(fcVar).getMeasuredHeight() + fcVar.J) - bm.M(16.0f);
                } else {
                    int M = bm.M(140.0f) + fcVar.J;
                    if (bm.M(24.0f) + fcVar.E.getMeasuredHeight() > M) {
                        M = bm.M(24.0f) + fcVar.E.getMeasuredHeight();
                    }
                    i3 = M;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i3 - 0.0f), 1073741824));
                return;
            case 1:
                ra6 ra6Var = ((mp0) this.b).d.G;
                if (ra6Var instanceof eh4) {
                    i4 = ((eh4) ra6Var).J;
                } else {
                    i4 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i4), 1073741824));
                return;
            case 2:
                int size = View.MeasureSpec.getSize(i);
                at0 at0Var = (at0) this.b;
                int height = at0Var.getHeight();
                dad dadVar = at0Var.e;
                y9d y9dVar = dadVar.p;
                if (y9dVar == null || (round = y9dVar.h) <= 0) {
                    round = Math.round(dadVar.b * 160.0f);
                }
                setMeasuredDimension(size, Math.max(height, round));
                return;
            case 3:
                wz0 wz0Var = (wz0) this.b;
                int i8 = wz0Var.m1;
                if (i8 == 0) {
                    i5 = bm.M(300.0f);
                } else {
                    i5 = (int) (i8 * wz0Var.q1);
                }
                int i9 = i5 - (((wz0Var.w1 - wz0Var.x1) - wz0Var.y1) - wz0Var.z1);
                if (i9 < 1) {
                    i9 = 1;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i9, 1073741824));
                return;
            case 5:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(((q72) this.b).x.V, 1073741824));
                return;
            case 6:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((x82) ((a40) this.b).e).d1);
                return;
            case 7:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(((t92) ((is) this.b).d).N, 1073741824));
                return;
            case 14:
                p65 p65Var = (p65) this.b;
                if (p65Var.I) {
                    i6 = (p65Var.p0().getMeasuredHeight() + p65Var.J) - bm.M(16.0f);
                    p65Var.K = i6;
                } else {
                    int M2 = bm.M(140.0f) + p65Var.J;
                    if (bm.M(24.0f) + p65Var.E.getMeasuredHeight() > M2) {
                        M2 = Math.max(M2, (bm.M(24.0f) + p65Var.E.getMeasuredHeight()) - p65Var.M);
                    }
                    i6 = M2;
                    p65Var.K = i6;
                }
                int i10 = (int) (i6 - 0.0f);
                p65Var.K = i10;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i10, 1073741824));
                return;
            case 15:
                setMeasuredDimension(View.MeasureSpec.getSize(i), bm.M(38.0f));
                return;
            case 16:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(getPaddingRight() + getPaddingLeft() + Math.round(((dtb) this.b).j()), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(getPaddingBottom() + getPaddingTop() + Math.round(((dtb) this.b).h()), bm.M(26.0f)), 1073741824));
                return;
            case 17:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(48.0f) + ((uy5) this.b).c.e2, 1073741824));
                return;
            case 18:
                int M3 = bm.M(48.0f);
                az5 az5Var = ((wy5) this.b).n;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M3 + az5Var.e2 + az5Var.k2, 1073741824));
                return;
            case 23:
                ((View) getParent()).getMeasuredHeight();
                l28 l28Var = (l28) this.b;
                Integer num = l28Var.d;
                if (num != null) {
                    i7 = num.intValue();
                    l28Var.h = i7;
                } else {
                    l28Var.h = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i7, 1073741824));
                return;
            case 29:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) this.b).c;
                if (premiumPreviewFragment.X) {
                    premiumPreviewFragment.Z = 0;
                } else {
                    int M4 = bm.M(64.0f);
                    if (bm.M(8.0f) + premiumPreviewFragment.V.getMeasuredHeight() > M4) {
                        M4 = premiumPreviewFragment.V.getMeasuredHeight() + bm.M(8.0f);
                    }
                    premiumPreviewFragment.Z = M4;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(premiumPreviewFragment.Z, 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 2:
                at0 at0Var = (at0) this.b;
                if (at0Var.G && at0Var.e.n(motionEvent)) {
                    return true;
                }
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void setAlpha(float f) {
        switch (this.a) {
            case 4:
                super.setAlpha(f);
                View view = ((q91) this.b).b.y.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 12:
                super.setAlpha(f);
                View view2 = ((bm3) this.b).fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 22:
                super.setAlpha(f);
                View view3 = ((zs7) this.b).fragmentView;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    @Override
    public final void setBackground(Drawable drawable) {
        switch (this.a) {
            case 13:
                if (((z25) this.b) != null) {
                    if (isAttachedToWindow()) {
                        z25 z25Var = (z25) this.b;
                        if (z25Var.i) {
                            z25Var.i = false;
                            z25Var.a();
                            gm3 gm3Var = z25Var.h;
                            HashSet hashSet = be6.n;
                            if (hashSet != null) {
                                hashSet.remove(gm3Var);
                            }
                        }
                    }
                    this.b = null;
                }
                super.setBackground(drawable);
                if (drawable instanceof z25) {
                    this.b = (z25) drawable;
                    if (isAttachedToWindow()) {
                        z25 z25Var2 = (z25) this.b;
                        if (!z25Var2.i) {
                            z25Var2.i = true;
                            z25Var2.a();
                            gm3 gm3Var2 = new gm3(z25Var2, (byte) 12);
                            z25Var2.h = gm3Var2;
                            be6.a(gm3Var2);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                super.setBackground(drawable);
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 3:
                super.setTranslationY(f);
                int i = wz0.N1;
                ((wz0) this.b).b.invalidate();
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public wb(Context context, byte b) {
        super(context);
        this.a = b;
    }

    public wb(wz0 wz0Var, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = wz0Var;
        setTag(-33024);
    }

    public wb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}

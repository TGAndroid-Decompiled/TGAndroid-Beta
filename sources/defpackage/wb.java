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

    public wb(LaunchActivity launchActivity, if5 if5Var) {
        super(launchActivity);
        this.a = (byte) 15;
        this.b = if5Var;
        rv7.i(this);
        setOnClickListener(new eh3(this, launchActivity, (byte) 27));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 8:
                an0 an0Var = ((ac2) this.b).M;
                if (an0Var != null) {
                    an0Var.draw(canvas);
                }
                super.dispatchDraw(canvas);
                return;
            case 15:
                super.dispatchDraw(canvas);
                if5 if5Var = (if5) this.b;
                if (if5Var != null && if5Var.a(canvas, getMeasuredWidth(), 0.0f)) {
                    invalidate();
                    return;
                }
                return;
            case 19:
                super.dispatchDraw(canvas);
                c56 c56Var = ((yk8) this.b).x0;
                if (c56Var != null) {
                    c56Var.d(canvas);
                    return;
                }
                return;
            case 24:
                super.dispatchDraw(canvas);
                l58 l58Var = ((ykb) this.b).p0;
                if (l58Var != null) {
                    l58Var.d(canvas);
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
                ((tub) this.b).e(canvas, (getMeasuredWidth() - ((tub) this.b).j()) / 2.0f, getMeasuredHeight() / 2.0f);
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
                o35 o35Var = (o35) this.b;
                if (o35Var != null && !o35Var.i) {
                    o35Var.i = true;
                    o35Var.a();
                    bi3 bi3Var = new bi3(o35Var, (byte) 14);
                    o35Var.h = bi3Var;
                    ye6.a(bi3Var);
                    return;
                }
                return;
            case 15:
                super.onAttachedToWindow();
                if5 if5Var = (if5) this.b;
                if (if5Var != null) {
                    if5Var.g = this;
                    int i = 0;
                    while (true) {
                        jf5[] jf5VarArr = if5Var.c;
                        if (i < jf5VarArr.length) {
                            jf5 jf5Var = jf5VarArr[i];
                            jf5Var.i.add(this);
                            jf5Var.a();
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
                ((f38) this.b).f = true;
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
                o35 o35Var = (o35) this.b;
                if (o35Var != null && o35Var.i) {
                    o35Var.i = false;
                    o35Var.a();
                    bi3 bi3Var = o35Var.h;
                    HashSet hashSet = ye6.n;
                    if (hashSet != null) {
                        hashSet.remove(bi3Var);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                super.onDetachedFromWindow();
                if5 if5Var = (if5) this.b;
                if (if5Var == null || if5Var.g == this) {
                    return;
                }
                while (true) {
                    jf5[] jf5VarArr = if5Var.c;
                    if (i < jf5VarArr.length) {
                        jf5 jf5Var = jf5VarArr[i];
                        jf5Var.i.remove(this);
                        jf5Var.a();
                        i++;
                    } else {
                        if5Var.g = null;
                        return;
                    }
                }
                break;
            case 23:
                super.onDetachedFromWindow();
                ((f38) this.b).f = false;
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a43 a43Var;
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
                ir2 ir2Var = (ir2) this.b;
                i75 i75Var = ir2Var.A1;
                float max = Math.max(ir2Var.h1.e, ir2Var.i1.e);
                i75 i75Var2 = ir2Var.z1;
                i75Var2.c(bm.M(42.0f) + ir2Var.K1.b, 0);
                i75Var2.setBounds(0, 0, getWidth(), bm.M(56.0f) + ir2Var.K1.b);
                int i5 = cyb.U6;
                i75Var2.b(cyb.p1(bm.U1(1.0f, 0.8f, max), cyb.u0(i5, ir2Var.H0)));
                i75Var2.draw(canvas);
                if (ir2Var.D1) {
                    max = 1.0f;
                }
                int X1 = bm.X1(max, bm.M(48.0f) + ir2Var.K1.d, 0);
                int X12 = bm.X1(max, bm.M(72.0f), 0) + ir2Var.K1.d;
                float U1 = bm.U1(0.8f, bm.S0(ir2Var.K1.d), max);
                i75Var.c(0, X1);
                i75Var.setBounds(0, getHeight() - X12, getWidth(), getHeight());
                i75Var.b(cyb.p1(U1, cyb.u0(i5, ir2Var.H0)));
                i75Var.draw(canvas);
                return;
            case 10:
                if (((a43) this.b).Q1) {
                    canvas.drawRect(a43Var.s0, 0.0f, getMeasuredWidth() - a43Var.s0, 1.0f, cyb.h0);
                    return;
                }
                return;
            case 11:
                om omVar = ((ki3) this.b).n4;
                omVar.setBounds(0, 0, getWidth(), getHeight());
                omVar.draw(canvas);
                return;
            case 20:
                super.onDraw(canvas);
                bb6 bb6Var = (bb6) this.b;
                if (bb6Var.g2 - bb6Var.f2 > 1) {
                    Paint T0 = cyb.T0(bb6Var.H0);
                    if (T0 == null) {
                        T0 = cyb.h0;
                    }
                    canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, T0);
                    return;
                }
                return;
            case 21:
                canvas.drawColor(cyb.u0(cyb.Y6, ((bp7) this.b).H0));
                return;
            case 25:
                mg8 mg8Var = (mg8) this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, mg8Var.c.size())));
                TextPaint textPaint = mg8Var.V;
                int max2 = Math.max(bm.M(16.0f) + ((int) Math.ceil(textPaint.measureText(format))), bm.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint.setColor(cyb.v0(null, cyb.w5, false));
                Paint paint = mg8Var.X;
                paint.setColor(cyb.v0(null, cyb.b5, false));
                RectF rectF = mg8Var.W;
                int i6 = max2 / 2;
                rectF.set(measuredWidth - i6, 0.0f, i6 + measuredWidth, getMeasuredHeight());
                canvas.drawRoundRect(rectF, bm.M(12.0f), bm.M(12.0f), paint);
                paint.setColor(cyb.v0(null, cyb.v5, false));
                rectF.set(bm.M(2.0f) + i, bm.M(2.0f), i2 - bm.M(2.0f), getMeasuredHeight() - bm.M(2.0f));
                canvas.drawRoundRect(rectF, bm.M(10.0f), bm.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (ceil / 2), bm.M(16.2f), textPaint);
                return;
            case 26:
                zh8 zh8Var = (zh8) this.b;
                String format2 = String.format("%d", Integer.valueOf(Math.max(1, zh8Var.c.size())));
                TextPaint textPaint2 = zh8Var.i0;
                int max3 = Math.max(bm.M(16.0f) + ((int) Math.ceil(textPaint2.measureText(format2))), bm.M(24.0f));
                int measuredWidth2 = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint2.setColor(cyb.v0(null, cyb.w5, false));
                Paint paint2 = zh8Var.k0;
                paint2.setColor(cyb.v0(null, zh8Var.v0, false));
                RectF rectF2 = zh8Var.j0;
                int i7 = max3 / 2;
                rectF2.set(measuredWidth2 - i7, 0.0f, i7 + measuredWidth2, getMeasuredHeight());
                canvas.drawRoundRect(rectF2, bm.M(12.0f), bm.M(12.0f), paint2);
                paint2.setColor(cyb.v0(null, cyb.v5, false));
                rectF2.set(bm.M(2.0f) + i3, bm.M(2.0f), i4 - bm.M(2.0f), getMeasuredHeight() - bm.M(2.0f));
                canvas.drawRoundRect(rectF2, bm.M(10.0f), bm.M(10.0f), paint2);
                canvas.drawText(format2, measuredWidth2 - (ceil2 / 2), bm.M(16.2f), textPaint2);
                return;
            case 27:
                ((PhotoViewer) this.b).q3.a(canvas, this);
                return;
            case 28:
                super.onDraw(canvas);
                ((fl8) this.b).j(canvas, getMeasuredWidth(), getMeasuredHeight());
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
                    i3 = (fc.B0(fcVar).getMeasuredHeight() + fcVar.J) - bm.M(16.0f);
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
                nb6 nb6Var = ((np0) this.b).d.G;
                if (nb6Var instanceof sh4) {
                    i4 = ((sh4) nb6Var).J;
                } else {
                    i4 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i4), 1073741824));
                return;
            case 2:
                int size = View.MeasureSpec.getSize(i);
                at0 at0Var = (at0) this.b;
                int height = at0Var.getHeight();
                ybd ybdVar = at0Var.e;
                tbd tbdVar = ybdVar.p;
                if (tbdVar == null || (round = tbdVar.h) <= 0) {
                    round = Math.round(ybdVar.b * 160.0f);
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
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(((n72) this.b).y.V, 1073741824));
                return;
            case 6:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((v82) ((t82) this.b).e).d1);
                return;
            case 7:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(((r92) ((js) this.b).d).N, 1073741824));
                return;
            case 14:
                h75 h75Var = (h75) this.b;
                if (h75Var.I) {
                    i6 = (h75Var.q0().getMeasuredHeight() + h75Var.J) - bm.M(16.0f);
                    h75Var.K = i6;
                } else {
                    int M2 = bm.M(140.0f) + h75Var.J;
                    if (bm.M(24.0f) + h75Var.E.getMeasuredHeight() > M2) {
                        M2 = Math.max(M2, (bm.M(24.0f) + h75Var.E.getMeasuredHeight()) - h75Var.M);
                    }
                    i6 = M2;
                    h75Var.K = i6;
                }
                int i10 = (int) (i6 - 0.0f);
                h75Var.K = i10;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i10, 1073741824));
                return;
            case 15:
                setMeasuredDimension(View.MeasureSpec.getSize(i), bm.M(38.0f));
                return;
            case 16:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(getPaddingRight() + getPaddingLeft() + Math.round(((tub) this.b).j()), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(getPaddingBottom() + getPaddingTop() + Math.round(((tub) this.b).h()), bm.M(26.0f)), 1073741824));
                return;
            case 17:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(48.0f) + ((pz5) this.b).c.e2, 1073741824));
                return;
            case 18:
                int M3 = bm.M(48.0f);
                wz5 wz5Var = ((sz5) this.b).n;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M3 + wz5Var.e2 + wz5Var.k2, 1073741824));
                return;
            case 23:
                ((View) getParent()).getMeasuredHeight();
                f38 f38Var = (f38) this.b;
                Integer num = f38Var.d;
                if (num != null) {
                    i7 = num.intValue();
                    f38Var.h = i7;
                } else {
                    f38Var.h = 0;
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
                View view = ((t91) this.b).b.y.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 12:
                super.setAlpha(f);
                View view2 = ((om3) this.b).fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 22:
                super.setAlpha(f);
                View view3 = ((mt7) this.b).fragmentView;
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
                if (((o35) this.b) != null) {
                    if (isAttachedToWindow()) {
                        o35 o35Var = (o35) this.b;
                        if (o35Var.i) {
                            o35Var.i = false;
                            o35Var.a();
                            bi3 bi3Var = o35Var.h;
                            HashSet hashSet = ye6.n;
                            if (hashSet != null) {
                                hashSet.remove(bi3Var);
                            }
                        }
                    }
                    this.b = null;
                }
                super.setBackground(drawable);
                if (drawable instanceof o35) {
                    this.b = (o35) drawable;
                    if (isAttachedToWindow()) {
                        o35 o35Var2 = (o35) this.b;
                        if (!o35Var2.i) {
                            o35Var2.i = true;
                            o35Var2.a();
                            bi3 bi3Var2 = new bi3(o35Var2, (byte) 14);
                            o35Var2.h = bi3Var2;
                            ye6.a(bi3Var2);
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

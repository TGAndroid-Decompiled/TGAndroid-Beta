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

    public wb(LaunchActivity launchActivity, gf5 gf5Var) {
        super(launchActivity);
        this.a = (byte) 15;
        this.b = gf5Var;
        ov7.i(this);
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
                gf5 gf5Var = (gf5) this.b;
                if (gf5Var != null && gf5Var.a(canvas, getMeasuredWidth(), 0.0f)) {
                    invalidate();
                    return;
                }
                return;
            case 19:
                super.dispatchDraw(canvas);
                a56 a56Var = ((vk8) this.b).x0;
                if (a56Var != null) {
                    a56Var.d(canvas);
                    return;
                }
                return;
            case 24:
                super.dispatchDraw(canvas);
                i58 i58Var = ((rkb) this.b).p0;
                if (i58Var != null) {
                    i58Var.d(canvas);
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
                ((mub) this.b).e(canvas, (getMeasuredWidth() - ((mub) this.b).j()) / 2.0f, getMeasuredHeight() / 2.0f);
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
                m35 m35Var = (m35) this.b;
                if (m35Var != null && !m35Var.i) {
                    m35Var.i = true;
                    m35Var.a();
                    sm3 sm3Var = new sm3(m35Var, (byte) 13);
                    m35Var.h = sm3Var;
                    we6.a(sm3Var);
                    return;
                }
                return;
            case 15:
                super.onAttachedToWindow();
                gf5 gf5Var = (gf5) this.b;
                if (gf5Var != null) {
                    gf5Var.g = this;
                    int i = 0;
                    while (true) {
                        hf5[] hf5VarArr = gf5Var.c;
                        if (i < hf5VarArr.length) {
                            hf5 hf5Var = hf5VarArr[i];
                            hf5Var.i.add(this);
                            hf5Var.a();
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
                ((b38) this.b).f = true;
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
                m35 m35Var = (m35) this.b;
                if (m35Var != null && m35Var.i) {
                    m35Var.i = false;
                    m35Var.a();
                    sm3 sm3Var = m35Var.h;
                    HashSet hashSet = we6.n;
                    if (hashSet != null) {
                        hashSet.remove(sm3Var);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                super.onDetachedFromWindow();
                gf5 gf5Var = (gf5) this.b;
                if (gf5Var == null || gf5Var.g == this) {
                    return;
                }
                while (true) {
                    hf5[] hf5VarArr = gf5Var.c;
                    if (i < hf5VarArr.length) {
                        hf5 hf5Var = hf5VarArr[i];
                        hf5Var.i.remove(this);
                        hf5Var.a();
                        i++;
                    } else {
                        gf5Var.g = null;
                        return;
                    }
                }
                break;
            case 23:
                super.onDetachedFromWindow();
                ((b38) this.b).f = false;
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
                g75 g75Var = ir2Var.A1;
                float max = Math.max(ir2Var.h1.e, ir2Var.i1.e);
                g75 g75Var2 = ir2Var.z1;
                g75Var2.c(bm.M(42.0f) + ir2Var.K1.b, 0);
                g75Var2.setBounds(0, 0, getWidth(), bm.M(56.0f) + ir2Var.K1.b);
                int i5 = vxb.U6;
                g75Var2.b(vxb.p1(bm.U1(1.0f, 0.8f, max), vxb.u0(i5, ir2Var.H0)));
                g75Var2.draw(canvas);
                if (ir2Var.D1) {
                    max = 1.0f;
                }
                int X1 = bm.X1(max, bm.M(48.0f) + ir2Var.K1.d, 0);
                int X12 = bm.X1(max, bm.M(72.0f), 0) + ir2Var.K1.d;
                float U1 = bm.U1(0.8f, bm.S0(ir2Var.K1.d), max);
                g75Var.c(0, X1);
                g75Var.setBounds(0, getHeight() - X12, getWidth(), getHeight());
                g75Var.b(vxb.p1(U1, vxb.u0(i5, ir2Var.H0)));
                g75Var.draw(canvas);
                return;
            case 10:
                if (((a43) this.b).Q1) {
                    canvas.drawRect(a43Var.s0, 0.0f, getMeasuredWidth() - a43Var.s0, 1.0f, vxb.h0);
                    return;
                }
                return;
            case 11:
                om omVar = ((ji3) this.b).n4;
                omVar.setBounds(0, 0, getWidth(), getHeight());
                omVar.draw(canvas);
                return;
            case 20:
                super.onDraw(canvas);
                za6 za6Var = (za6) this.b;
                if (za6Var.g2 - za6Var.f2 > 1) {
                    Paint T0 = vxb.T0(za6Var.H0);
                    if (T0 == null) {
                        T0 = vxb.h0;
                    }
                    canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, T0);
                    return;
                }
                return;
            case 21:
                canvas.drawColor(vxb.u0(vxb.Y6, ((yo7) this.b).H0));
                return;
            case 25:
                jg8 jg8Var = (jg8) this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, jg8Var.c.size())));
                TextPaint textPaint = jg8Var.V;
                int max2 = Math.max(bm.M(16.0f) + ((int) Math.ceil(textPaint.measureText(format))), bm.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint.setColor(vxb.v0(null, vxb.w5, false));
                Paint paint = jg8Var.X;
                paint.setColor(vxb.v0(null, vxb.b5, false));
                RectF rectF = jg8Var.W;
                int i6 = max2 / 2;
                rectF.set(measuredWidth - i6, 0.0f, i6 + measuredWidth, getMeasuredHeight());
                canvas.drawRoundRect(rectF, bm.M(12.0f), bm.M(12.0f), paint);
                paint.setColor(vxb.v0(null, vxb.v5, false));
                rectF.set(bm.M(2.0f) + i, bm.M(2.0f), i2 - bm.M(2.0f), getMeasuredHeight() - bm.M(2.0f));
                canvas.drawRoundRect(rectF, bm.M(10.0f), bm.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (ceil / 2), bm.M(16.2f), textPaint);
                return;
            case 26:
                wh8 wh8Var = (wh8) this.b;
                String format2 = String.format("%d", Integer.valueOf(Math.max(1, wh8Var.c.size())));
                TextPaint textPaint2 = wh8Var.i0;
                int max3 = Math.max(bm.M(16.0f) + ((int) Math.ceil(textPaint2.measureText(format2))), bm.M(24.0f));
                int measuredWidth2 = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint2.setColor(vxb.v0(null, vxb.w5, false));
                Paint paint2 = wh8Var.k0;
                paint2.setColor(vxb.v0(null, wh8Var.v0, false));
                RectF rectF2 = wh8Var.j0;
                int i7 = max3 / 2;
                rectF2.set(measuredWidth2 - i7, 0.0f, i7 + measuredWidth2, getMeasuredHeight());
                canvas.drawRoundRect(rectF2, bm.M(12.0f), bm.M(12.0f), paint2);
                paint2.setColor(vxb.v0(null, vxb.v5, false));
                rectF2.set(bm.M(2.0f) + i3, bm.M(2.0f), i4 - bm.M(2.0f), getMeasuredHeight() - bm.M(2.0f));
                canvas.drawRoundRect(rectF2, bm.M(10.0f), bm.M(10.0f), paint2);
                canvas.drawText(format2, measuredWidth2 - (ceil2 / 2), bm.M(16.2f), textPaint2);
                return;
            case 27:
                ((PhotoViewer) this.b).q3.a(canvas, this);
                return;
            case 28:
                super.onDraw(canvas);
                ((cl8) this.b).j(canvas, getMeasuredWidth(), getMeasuredHeight());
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
                lb6 lb6Var = ((np0) this.b).d.G;
                if (lb6Var instanceof qh4) {
                    i4 = ((qh4) lb6Var).J;
                } else {
                    i4 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i4), 1073741824));
                return;
            case 2:
                int size = View.MeasureSpec.getSize(i);
                at0 at0Var = (at0) this.b;
                int height = at0Var.getHeight();
                pbd pbdVar = at0Var.e;
                kbd kbdVar = pbdVar.p;
                if (kbdVar == null || (round = kbdVar.h) <= 0) {
                    round = Math.round(pbdVar.b * 160.0f);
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
                f75 f75Var = (f75) this.b;
                if (f75Var.I) {
                    i6 = (f75Var.q0().getMeasuredHeight() + f75Var.J) - bm.M(16.0f);
                    f75Var.K = i6;
                } else {
                    int M2 = bm.M(140.0f) + f75Var.J;
                    if (bm.M(24.0f) + f75Var.E.getMeasuredHeight() > M2) {
                        M2 = Math.max(M2, (bm.M(24.0f) + f75Var.E.getMeasuredHeight()) - f75Var.M);
                    }
                    i6 = M2;
                    f75Var.K = i6;
                }
                int i10 = (int) (i6 - 0.0f);
                f75Var.K = i10;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i10, 1073741824));
                return;
            case 15:
                setMeasuredDimension(View.MeasureSpec.getSize(i), bm.M(38.0f));
                return;
            case 16:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(getPaddingRight() + getPaddingLeft() + Math.round(((mub) this.b).j()), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(getPaddingBottom() + getPaddingTop() + Math.round(((mub) this.b).h()), bm.M(26.0f)), 1073741824));
                return;
            case 17:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(48.0f) + ((nz5) this.b).c.e2, 1073741824));
                return;
            case 18:
                int M3 = bm.M(48.0f);
                uz5 uz5Var = ((qz5) this.b).n;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M3 + uz5Var.e2 + uz5Var.k2, 1073741824));
                return;
            case 23:
                ((View) getParent()).getMeasuredHeight();
                b38 b38Var = (b38) this.b;
                Integer num = b38Var.d;
                if (num != null) {
                    i7 = num.intValue();
                    b38Var.h = i7;
                } else {
                    b38Var.h = 0;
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
                View view2 = ((nm3) this.b).fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 22:
                super.setAlpha(f);
                View view3 = ((jt7) this.b).fragmentView;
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
                if (((m35) this.b) != null) {
                    if (isAttachedToWindow()) {
                        m35 m35Var = (m35) this.b;
                        if (m35Var.i) {
                            m35Var.i = false;
                            m35Var.a();
                            sm3 sm3Var = m35Var.h;
                            HashSet hashSet = we6.n;
                            if (hashSet != null) {
                                hashSet.remove(sm3Var);
                            }
                        }
                    }
                    this.b = null;
                }
                super.setBackground(drawable);
                if (drawable instanceof m35) {
                    this.b = (m35) drawable;
                    if (isAttachedToWindow()) {
                        m35 m35Var2 = (m35) this.b;
                        if (!m35Var2.i) {
                            m35Var2.i = true;
                            m35Var2.a();
                            sm3 sm3Var2 = new sm3(m35Var2, (byte) 13);
                            m35Var2.h = sm3Var2;
                            we6.a(sm3Var2);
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

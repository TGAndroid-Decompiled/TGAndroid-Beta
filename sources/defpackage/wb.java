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

    public wb(LaunchActivity launchActivity, dl5 dl5Var) {
        super(launchActivity);
        this.a = (byte) 15;
        this.b = dl5Var;
        e38.i(this);
        setOnClickListener(new qk3(this, launchActivity, (byte) 27));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 8:
                no0 no0Var = ((wd2) this.b).P;
                if (no0Var != null) {
                    no0Var.draw(canvas);
                }
                super.dispatchDraw(canvas);
                return;
            case 15:
                super.dispatchDraw(canvas);
                dl5 dl5Var = (dl5) this.b;
                if (dl5Var != null && dl5Var.a(canvas, getMeasuredWidth(), 0.0f)) {
                    invalidate();
                    return;
                }
                return;
            case 19:
                super.dispatchDraw(canvas);
                kb6 kb6Var = ((bt8) this.b).A0;
                if (kb6Var != null) {
                    kb6Var.d(canvas);
                    return;
                }
                return;
            case 24:
                super.dispatchDraw(canvas);
                nd8 nd8Var = ((qub) this.b).s0;
                if (nd8Var != null) {
                    nd8Var.d(canvas);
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
                ((eod) this.b).e(canvas, (getMeasuredWidth() - ((eod) this.b).j()) / 2.0f, getMeasuredHeight() / 2.0f);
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
                w85 w85Var = (w85) this.b;
                if (w85Var != null && !w85Var.i) {
                    w85Var.i = true;
                    w85Var.a();
                    eq3 eq3Var = new eq3(w85Var, (byte) 13);
                    w85Var.h = eq3Var;
                    il6.a(eq3Var);
                    return;
                }
                return;
            case 15:
                super.onAttachedToWindow();
                dl5 dl5Var = (dl5) this.b;
                if (dl5Var != null) {
                    dl5Var.g = this;
                    int i = 0;
                    while (true) {
                        el5[] el5VarArr = dl5Var.c;
                        if (i < el5VarArr.length) {
                            el5 el5Var = el5VarArr[i];
                            el5Var.i.add(this);
                            el5Var.a();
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
                ((hb8) this.b).f = true;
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
                w85 w85Var = (w85) this.b;
                if (w85Var != null && w85Var.i) {
                    w85Var.i = false;
                    w85Var.a();
                    eq3 eq3Var = w85Var.h;
                    HashSet hashSet = il6.n;
                    if (hashSet != null) {
                        hashSet.remove(eq3Var);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                super.onDetachedFromWindow();
                dl5 dl5Var = (dl5) this.b;
                if (dl5Var == null || dl5Var.g == this) {
                    return;
                }
                while (true) {
                    el5[] el5VarArr = dl5Var.c;
                    if (i < el5VarArr.length) {
                        el5 el5Var = el5VarArr[i];
                        el5Var.i.remove(this);
                        el5Var.a();
                        i++;
                    } else {
                        dl5Var.g = null;
                        return;
                    }
                }
                break;
            case 23:
                super.onDetachedFromWindow();
                ((hb8) this.b).f = false;
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        z53 z53Var;
        int ceil;
        int i;
        int i2;
        int ceil2;
        int i3;
        int i4;
        switch (this.a) {
            case 2:
                ju0 ju0Var = (ju0) this.b;
                canvas.drawColor(ju0Var.s);
                if (ju0Var.e.c(canvas, getWidth())) {
                    invalidate();
                    return;
                }
                return;
            case 9:
                super.onDraw(canvas);
                it2 it2Var = (it2) this.b;
                cd5 cd5Var = it2Var.D1;
                float max = Math.max(it2Var.k1.e, it2Var.l1.e);
                cd5 cd5Var2 = it2Var.C1;
                cd5Var2.c(an.M(42.0f) + it2Var.N1.b, 0);
                cd5Var2.setBounds(0, 0, getWidth(), an.M(56.0f) + it2Var.N1.b);
                int i5 = ord.U6;
                cd5Var2.b(ord.q1(an.V1(1.0f, 0.8f, max), ord.u0(i5, it2Var.K0)));
                cd5Var2.draw(canvas);
                if (it2Var.G1) {
                    max = 1.0f;
                }
                int Y1 = an.Y1(max, an.M(48.0f) + it2Var.N1.d, 0);
                int Y12 = an.Y1(max, an.M(72.0f), 0) + it2Var.N1.d;
                float V1 = an.V1(0.8f, an.T0(it2Var.N1.d), max);
                cd5Var.c(0, Y1);
                cd5Var.setBounds(0, getHeight() - Y12, getWidth(), getHeight());
                cd5Var.b(ord.q1(V1, ord.u0(i5, it2Var.K0)));
                cd5Var.draw(canvas);
                return;
            case 10:
                if (((z53) this.b).T1) {
                    canvas.drawRect(z53Var.v0, 0.0f, getMeasuredWidth() - z53Var.v0, 1.0f, ord.h0);
                    return;
                }
                return;
            case 11:
                nn nnVar = ((vl3) this.b).r4;
                nnVar.setBounds(0, 0, getWidth(), getHeight());
                nnVar.draw(canvas);
                return;
            case 20:
                super.onDraw(canvas);
                kh6 kh6Var = (kh6) this.b;
                if (kh6Var.j2 - kh6Var.i2 > 1) {
                    Paint V0 = ord.V0(kh6Var.K0);
                    if (V0 == null) {
                        V0 = ord.h0;
                    }
                    canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, V0);
                    return;
                }
                return;
            case 21:
                canvas.drawColor(ord.u0(ord.Y6, ((gw7) this.b).K0));
                return;
            case 25:
                no8 no8Var = (no8) this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, no8Var.c.size())));
                TextPaint textPaint = no8Var.Y;
                int max2 = Math.max(an.M(16.0f) + ((int) Math.ceil(textPaint.measureText(format))), an.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint.setColor(ord.v0(null, ord.w5, false));
                Paint paint = no8Var.a0;
                paint.setColor(ord.v0(null, ord.b5, false));
                RectF rectF = no8Var.Z;
                int i6 = max2 / 2;
                rectF.set(measuredWidth - i6, 0.0f, i6 + measuredWidth, getMeasuredHeight());
                canvas.drawRoundRect(rectF, an.M(12.0f), an.M(12.0f), paint);
                paint.setColor(ord.v0(null, ord.v5, false));
                rectF.set(an.M(2.0f) + i, an.M(2.0f), i2 - an.M(2.0f), getMeasuredHeight() - an.M(2.0f));
                canvas.drawRoundRect(rectF, an.M(10.0f), an.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (ceil / 2), an.M(16.2f), textPaint);
                return;
            case 26:
                bq8 bq8Var = (bq8) this.b;
                String format2 = String.format("%d", Integer.valueOf(Math.max(1, bq8Var.c.size())));
                TextPaint textPaint2 = bq8Var.l0;
                int max3 = Math.max(an.M(16.0f) + ((int) Math.ceil(textPaint2.measureText(format2))), an.M(24.0f));
                int measuredWidth2 = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint2.setColor(ord.v0(null, ord.w5, false));
                Paint paint2 = bq8Var.n0;
                paint2.setColor(ord.v0(null, bq8Var.y0, false));
                RectF rectF2 = bq8Var.m0;
                int i7 = max3 / 2;
                rectF2.set(measuredWidth2 - i7, 0.0f, i7 + measuredWidth2, getMeasuredHeight());
                canvas.drawRoundRect(rectF2, an.M(12.0f), an.M(12.0f), paint2);
                paint2.setColor(ord.v0(null, ord.v5, false));
                rectF2.set(an.M(2.0f) + i3, an.M(2.0f), i4 - an.M(2.0f), getMeasuredHeight() - an.M(2.0f));
                canvas.drawRoundRect(rectF2, an.M(10.0f), an.M(10.0f), paint2);
                canvas.drawText(format2, measuredWidth2 - (ceil2 / 2), an.M(16.2f), textPaint2);
                return;
            case 27:
                ((PhotoViewer) this.b).t3.a(canvas, this);
                return;
            case 28:
                super.onDraw(canvas);
                ((ht8) this.b).j(canvas, getMeasuredWidth(), getMeasuredHeight());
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
                ju0 ju0Var = (ju0) this.b;
                if (ju0Var.J) {
                    ju0Var.e.m(motionEvent, true);
                }
                return ju0Var.J;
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
                if (fcVar.L) {
                    i3 = (fc.I0(fcVar).getMeasuredHeight() + fcVar.M) - an.M(16.0f);
                } else {
                    int M = an.M(140.0f) + fcVar.M;
                    if (an.M(24.0f) + fcVar.H.getMeasuredHeight() > M) {
                        M = an.M(24.0f) + fcVar.H.getMeasuredHeight();
                    }
                    i3 = M;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i3 - 0.0f), 1073741824));
                return;
            case 1:
                xh6 xh6Var = ((zq0) this.b).d.J;
                if (xh6Var instanceof fm4) {
                    i4 = ((fm4) xh6Var).J;
                } else {
                    i4 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i4), 1073741824));
                return;
            case 2:
                int size = View.MeasureSpec.getSize(i);
                ju0 ju0Var = (ju0) this.b;
                int height = ju0Var.getHeight();
                g8f g8fVar = ju0Var.e;
                b8f b8fVar = g8fVar.p;
                if (b8fVar == null || (round = b8fVar.h) <= 0) {
                    round = Math.round(g8fVar.b * 160.0f);
                }
                setMeasuredDimension(size, Math.max(height, round));
                return;
            case 3:
                e11 e11Var = (e11) this.b;
                int i8 = e11Var.p1;
                if (i8 == 0) {
                    i5 = an.M(300.0f);
                } else {
                    i5 = (int) (i8 * e11Var.t1);
                }
                int i9 = i5 - (((e11Var.z1 - e11Var.A1) - e11Var.B1) - e11Var.C1);
                if (i9 < 1) {
                    i9 = 1;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i9, 1073741824));
                return;
            case 5:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(((g92) this.b).y.b0, 1073741824));
                return;
            case 6:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((oa2) ((ma2) this.b).e).g1);
                return;
            case 7:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(((jb2) ((jt) this.b).d).Q, 1073741824));
                return;
            case 14:
                bd5 bd5Var = (bd5) this.b;
                if (bd5Var.L) {
                    i6 = (bd5Var.x0().getMeasuredHeight() + bd5Var.M) - an.M(16.0f);
                    bd5Var.N = i6;
                } else {
                    int M2 = an.M(140.0f) + bd5Var.M;
                    if (an.M(24.0f) + bd5Var.H.getMeasuredHeight() > M2) {
                        M2 = Math.max(M2, (an.M(24.0f) + bd5Var.H.getMeasuredHeight()) - bd5Var.P);
                    }
                    i6 = M2;
                    bd5Var.N = i6;
                }
                int i10 = (int) (i6 - 0.0f);
                bd5Var.N = i10;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i10, 1073741824));
                return;
            case 15:
                setMeasuredDimension(View.MeasureSpec.getSize(i), an.M(38.0f));
                return;
            case 16:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(getPaddingRight() + getPaddingLeft() + Math.round(((eod) this.b).j()), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(getPaddingBottom() + getPaddingTop() + Math.round(((eod) this.b).h()), an.M(26.0f)), 1073741824));
                return;
            case 17:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(48.0f) + ((w56) this.b).c.h2, 1073741824));
                return;
            case 18:
                int M3 = an.M(48.0f);
                c66 c66Var = ((y56) this.b).n;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M3 + c66Var.h2 + c66Var.n2, 1073741824));
                return;
            case 23:
                ((View) getParent()).getMeasuredHeight();
                hb8 hb8Var = (hb8) this.b;
                Integer num = hb8Var.d;
                if (num != null) {
                    i7 = num.intValue();
                    hb8Var.h = i7;
                } else {
                    hb8Var.h = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i7, 1073741824));
                return;
            case 29:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) this.b).c;
                if (premiumPreviewFragment.a0) {
                    premiumPreviewFragment.c0 = 0;
                } else {
                    int M4 = an.M(64.0f);
                    if (an.M(8.0f) + premiumPreviewFragment.Y.getMeasuredHeight() > M4) {
                        M4 = premiumPreviewFragment.Y.getMeasuredHeight() + an.M(8.0f);
                    }
                    premiumPreviewFragment.c0 = M4;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(premiumPreviewFragment.c0, 1073741824));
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
                ju0 ju0Var = (ju0) this.b;
                if (ju0Var.J && ju0Var.e.n(motionEvent)) {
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
                View view = ((db1) this.b).b.y.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 12:
                super.setAlpha(f);
                View view2 = ((zp3) this.b).fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 22:
                super.setAlpha(f);
                View view3 = ((y08) this.b).fragmentView;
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
                if (((w85) this.b) != null) {
                    if (isAttachedToWindow()) {
                        w85 w85Var = (w85) this.b;
                        if (w85Var.i) {
                            w85Var.i = false;
                            w85Var.a();
                            eq3 eq3Var = w85Var.h;
                            HashSet hashSet = il6.n;
                            if (hashSet != null) {
                                hashSet.remove(eq3Var);
                            }
                        }
                    }
                    this.b = null;
                }
                super.setBackground(drawable);
                if (drawable instanceof w85) {
                    this.b = (w85) drawable;
                    if (isAttachedToWindow()) {
                        w85 w85Var2 = (w85) this.b;
                        if (!w85Var2.i) {
                            w85Var2.i = true;
                            w85Var2.a();
                            eq3 eq3Var2 = new eq3(w85Var2, (byte) 13);
                            w85Var2.h = eq3Var2;
                            il6.a(eq3Var2);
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
                int i = e11.Q1;
                ((e11) this.b).b.invalidate();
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

    public wb(e11 e11Var, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = e11Var;
        setTag(-33024);
    }

    public wb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}

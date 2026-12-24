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

    public wb(LaunchActivity launchActivity, xf5 xf5Var) {
        super(launchActivity);
        this.a = (byte) 15;
        this.b = xf5Var;
        xw7.i(this);
        setOnClickListener(new bh3(this, launchActivity, (byte) 27));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 8:
                ym0 ym0Var = ((zb2) this.b).M;
                if (ym0Var != null) {
                    ym0Var.draw(canvas);
                }
                super.dispatchDraw(canvas);
                return;
            case 15:
                super.dispatchDraw(canvas);
                xf5 xf5Var = (xf5) this.b;
                if (xf5Var != null && xf5Var.a(canvas, getMeasuredWidth(), 0.0f)) {
                    invalidate();
                    return;
                }
                return;
            case 19:
                super.dispatchDraw(canvas);
                r56 r56Var = ((sm8) this.b).x0;
                if (r56Var != null) {
                    r56Var.d(canvas);
                    return;
                }
                return;
            case 24:
                super.dispatchDraw(canvas);
                g78 g78Var = ((bnb) this.b).p0;
                if (g78Var != null) {
                    g78Var.d(canvas);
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
                ((dxb) this.b).e(canvas, (getMeasuredWidth() - ((dxb) this.b).j()) / 2.0f, getMeasuredHeight() / 2.0f);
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
                z35 z35Var = (z35) this.b;
                if (z35Var != null && !z35Var.i) {
                    z35Var.i = true;
                    z35Var.a();
                    zh3 zh3Var = new zh3(z35Var, (byte) 14);
                    z35Var.h = zh3Var;
                    nf6.a(zh3Var);
                    return;
                }
                return;
            case 15:
                super.onAttachedToWindow();
                xf5 xf5Var = (xf5) this.b;
                if (xf5Var != null) {
                    xf5Var.g = this;
                    int i = 0;
                    while (true) {
                        yf5[] yf5VarArr = xf5Var.c;
                        if (i < yf5VarArr.length) {
                            yf5 yf5Var = yf5VarArr[i];
                            yf5Var.i.add(this);
                            yf5Var.a();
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
                ((x48) this.b).f = true;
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
                z35 z35Var = (z35) this.b;
                if (z35Var != null && z35Var.i) {
                    z35Var.i = false;
                    z35Var.a();
                    zh3 zh3Var = z35Var.h;
                    HashSet hashSet = nf6.n;
                    if (hashSet != null) {
                        hashSet.remove(zh3Var);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                super.onDetachedFromWindow();
                xf5 xf5Var = (xf5) this.b;
                if (xf5Var == null || xf5Var.g == this) {
                    return;
                }
                while (true) {
                    yf5[] yf5VarArr = xf5Var.c;
                    if (i < yf5VarArr.length) {
                        yf5 yf5Var = yf5VarArr[i];
                        yf5Var.i.remove(this);
                        yf5Var.a();
                        i++;
                    } else {
                        xf5Var.g = null;
                        return;
                    }
                }
                break;
            case 23:
                super.onDetachedFromWindow();
                ((x48) this.b).f = false;
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        w33 w33Var;
        int ceil;
        int i;
        int i2;
        int ceil2;
        int i3;
        int i4;
        switch (this.a) {
            case 2:
                ws0 ws0Var = (ws0) this.b;
                canvas.drawColor(ws0Var.s);
                if (ws0Var.e.c(canvas, getWidth())) {
                    invalidate();
                    return;
                }
                return;
            case 9:
                super.onDraw(canvas);
                gr2 gr2Var = (gr2) this.b;
                t75 t75Var = gr2Var.A1;
                float max = Math.max(gr2Var.h1.e, gr2Var.i1.e);
                t75 t75Var2 = gr2Var.z1;
                t75Var2.c(bm.M(42.0f) + gr2Var.K1.b, 0);
                t75Var2.setBounds(0, 0, getWidth(), bm.M(56.0f) + gr2Var.K1.b);
                int i5 = p0c.U6;
                t75Var2.b(p0c.p1(bm.V1(1.0f, 0.8f, max), p0c.u0(i5, gr2Var.H0)));
                t75Var2.draw(canvas);
                if (gr2Var.D1) {
                    max = 1.0f;
                }
                int Y1 = bm.Y1(max, bm.M(48.0f) + gr2Var.K1.d, 0);
                int Y12 = bm.Y1(max, bm.M(72.0f), 0) + gr2Var.K1.d;
                float V1 = bm.V1(0.8f, bm.T0(gr2Var.K1.d), max);
                t75Var.c(0, Y1);
                t75Var.setBounds(0, getHeight() - Y12, getWidth(), getHeight());
                t75Var.b(p0c.p1(V1, p0c.u0(i5, gr2Var.H0)));
                t75Var.draw(canvas);
                return;
            case 10:
                if (((w33) this.b).Q1) {
                    canvas.drawRect(w33Var.s0, 0.0f, getMeasuredWidth() - w33Var.s0, 1.0f, p0c.h0);
                    return;
                }
                return;
            case 11:
                om omVar = ((ii3) this.b).n4;
                omVar.setBounds(0, 0, getWidth(), getHeight());
                omVar.draw(canvas);
                return;
            case 20:
                super.onDraw(canvas);
                qb6 qb6Var = (qb6) this.b;
                if (qb6Var.g2 - qb6Var.f2 > 1) {
                    Paint U0 = p0c.U0(qb6Var.H0);
                    if (U0 == null) {
                        U0 = p0c.h0;
                    }
                    canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, U0);
                    return;
                }
                return;
            case 21:
                canvas.drawColor(p0c.u0(p0c.Y6, ((gq7) this.b).H0));
                return;
            case 25:
                ei8 ei8Var = (ei8) this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, ei8Var.c.size())));
                TextPaint textPaint = ei8Var.V;
                int max2 = Math.max(bm.M(16.0f) + ((int) Math.ceil(textPaint.measureText(format))), bm.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint.setColor(p0c.v0(null, p0c.w5, false));
                Paint paint = ei8Var.X;
                paint.setColor(p0c.v0(null, p0c.b5, false));
                RectF rectF = ei8Var.W;
                int i6 = max2 / 2;
                rectF.set(measuredWidth - i6, 0.0f, i6 + measuredWidth, getMeasuredHeight());
                canvas.drawRoundRect(rectF, bm.M(12.0f), bm.M(12.0f), paint);
                paint.setColor(p0c.v0(null, p0c.v5, false));
                rectF.set(bm.M(2.0f) + i, bm.M(2.0f), i2 - bm.M(2.0f), getMeasuredHeight() - bm.M(2.0f));
                canvas.drawRoundRect(rectF, bm.M(10.0f), bm.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (ceil / 2), bm.M(16.2f), textPaint);
                return;
            case 26:
                rj8 rj8Var = (rj8) this.b;
                String format2 = String.format("%d", Integer.valueOf(Math.max(1, rj8Var.c.size())));
                TextPaint textPaint2 = rj8Var.i0;
                int max3 = Math.max(bm.M(16.0f) + ((int) Math.ceil(textPaint2.measureText(format2))), bm.M(24.0f));
                int measuredWidth2 = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint2.setColor(p0c.v0(null, p0c.w5, false));
                Paint paint2 = rj8Var.k0;
                paint2.setColor(p0c.v0(null, rj8Var.v0, false));
                RectF rectF2 = rj8Var.j0;
                int i7 = max3 / 2;
                rectF2.set(measuredWidth2 - i7, 0.0f, i7 + measuredWidth2, getMeasuredHeight());
                canvas.drawRoundRect(rectF2, bm.M(12.0f), bm.M(12.0f), paint2);
                paint2.setColor(p0c.v0(null, p0c.v5, false));
                rectF2.set(bm.M(2.0f) + i3, bm.M(2.0f), i4 - bm.M(2.0f), getMeasuredHeight() - bm.M(2.0f));
                canvas.drawRoundRect(rectF2, bm.M(10.0f), bm.M(10.0f), paint2);
                canvas.drawText(format2, measuredWidth2 - (ceil2 / 2), bm.M(16.2f), textPaint2);
                return;
            case 27:
                ((PhotoViewer) this.b).q3.a(canvas, this);
                return;
            case 28:
                super.onDraw(canvas);
                ((ym8) this.b).j(canvas, getMeasuredWidth(), getMeasuredHeight());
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
                ws0 ws0Var = (ws0) this.b;
                if (ws0Var.G) {
                    ws0Var.e.m(motionEvent, true);
                }
                return ws0Var.G;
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
                cc6 cc6Var = ((lp0) this.b).d.G;
                if (cc6Var instanceof qh4) {
                    i4 = ((qh4) cc6Var).J;
                } else {
                    i4 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i4), 1073741824));
                return;
            case 2:
                int size = View.MeasureSpec.getSize(i);
                ws0 ws0Var = (ws0) this.b;
                int height = ws0Var.getHeight();
                kfd kfdVar = ws0Var.e;
                ffd ffdVar = kfdVar.p;
                if (ffdVar == null || (round = ffdVar.h) <= 0) {
                    round = Math.round(kfdVar.b * 160.0f);
                }
                setMeasuredDimension(size, Math.max(height, round));
                return;
            case 3:
                sz0 sz0Var = (sz0) this.b;
                int i8 = sz0Var.m1;
                if (i8 == 0) {
                    i5 = bm.M(300.0f);
                } else {
                    i5 = (int) (i8 * sz0Var.q1);
                }
                int i9 = i5 - (((sz0Var.w1 - sz0Var.x1) - sz0Var.y1) - sz0Var.z1);
                if (i9 < 1) {
                    i9 = 1;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i9, 1073741824));
                return;
            case 5:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(((i72) this.b).y.V, 1073741824));
                return;
            case 6:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((q82) ((o82) this.b).e).d1);
                return;
            case 7:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(((m92) ((js) this.b).d).N, 1073741824));
                return;
            case 14:
                s75 s75Var = (s75) this.b;
                if (s75Var.I) {
                    i6 = (s75Var.q0().getMeasuredHeight() + s75Var.J) - bm.M(16.0f);
                    s75Var.K = i6;
                } else {
                    int M2 = bm.M(140.0f) + s75Var.J;
                    if (bm.M(24.0f) + s75Var.E.getMeasuredHeight() > M2) {
                        M2 = Math.max(M2, (bm.M(24.0f) + s75Var.E.getMeasuredHeight()) - s75Var.M);
                    }
                    i6 = M2;
                    s75Var.K = i6;
                }
                int i10 = (int) (i6 - 0.0f);
                s75Var.K = i10;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i10, 1073741824));
                return;
            case 15:
                setMeasuredDimension(View.MeasureSpec.getSize(i), bm.M(38.0f));
                return;
            case 16:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(getPaddingRight() + getPaddingLeft() + Math.round(((dxb) this.b).j()), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(getPaddingBottom() + getPaddingTop() + Math.round(((dxb) this.b).h()), bm.M(26.0f)), 1073741824));
                return;
            case 17:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(48.0f) + ((e06) this.b).c.e2, 1073741824));
                return;
            case 18:
                int M3 = bm.M(48.0f);
                k06 k06Var = ((g06) this.b).n;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M3 + k06Var.e2 + k06Var.k2, 1073741824));
                return;
            case 23:
                ((View) getParent()).getMeasuredHeight();
                x48 x48Var = (x48) this.b;
                Integer num = x48Var.d;
                if (num != null) {
                    i7 = num.intValue();
                    x48Var.h = i7;
                } else {
                    x48Var.h = 0;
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
                ws0 ws0Var = (ws0) this.b;
                if (ws0Var.G && ws0Var.e.n(motionEvent)) {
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
                View view2 = ((om3) this.b).fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 22:
                super.setAlpha(f);
                View view3 = ((su7) this.b).fragmentView;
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
                if (((z35) this.b) != null) {
                    if (isAttachedToWindow()) {
                        z35 z35Var = (z35) this.b;
                        if (z35Var.i) {
                            z35Var.i = false;
                            z35Var.a();
                            zh3 zh3Var = z35Var.h;
                            HashSet hashSet = nf6.n;
                            if (hashSet != null) {
                                hashSet.remove(zh3Var);
                            }
                        }
                    }
                    this.b = null;
                }
                super.setBackground(drawable);
                if (drawable instanceof z35) {
                    this.b = (z35) drawable;
                    if (isAttachedToWindow()) {
                        z35 z35Var2 = (z35) this.b;
                        if (!z35Var2.i) {
                            z35Var2.i = true;
                            z35Var2.a();
                            zh3 zh3Var2 = new zh3(z35Var2, (byte) 14);
                            z35Var2.h = zh3Var2;
                            nf6.a(zh3Var2);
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
                int i = sz0.N1;
                ((sz0) this.b).b.invalidate();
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

    public wb(sz0 sz0Var, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = sz0Var;
        setTag(-33024);
    }

    public wb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}

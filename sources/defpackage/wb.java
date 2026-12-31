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
import org.telegram.messenger.Utilities;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.l;
public final class wb extends View {
    public final byte a;
    public Object b;

    public wb(LaunchActivity launchActivity, fd5 fd5Var) {
        super(launchActivity);
        this.a = (byte) 17;
        this.b = fd5Var;
        ws7.i(this);
        setOnClickListener(new ug3(this, launchActivity, (byte) 26));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 9:
                ln0 ln0Var = ((ma2) this.b).P;
                if (ln0Var != null) {
                    ln0Var.draw(canvas);
                }
                super.dispatchDraw(canvas);
                return;
            case 17:
                super.dispatchDraw(canvas);
                fd5 fd5Var = (fd5) this.b;
                if (fd5Var != null && fd5Var.a(canvas, getMeasuredWidth(), 0.0f)) {
                    invalidate();
                    return;
                }
                return;
            case 21:
                super.dispatchDraw(canvas);
                c26 c26Var = ((oh8) this.b).A0;
                if (c26Var != null) {
                    c26Var.d(canvas);
                    return;
                }
                return;
            case 26:
                super.dispatchDraw(canvas);
                b38 b38Var = ((sdb) this.b).s0;
                if (b38Var != null) {
                    b38Var.d(canvas);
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
            case 18:
                super.draw(canvas);
                ((ore) this.b).e(canvas, (getMeasuredWidth() - ((ore) this.b).j()) / 2.0f, getMeasuredHeight() / 2.0f);
                return;
            default:
                super.draw(canvas);
                return;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 14:
                super.onAttachedToWindow();
                c25 c25Var = (c25) this.b;
                if (c25Var != null && !c25Var.i) {
                    c25Var.i = true;
                    c25Var.a();
                    ol3 ol3Var = new ol3(c25Var, (byte) 13);
                    c25Var.h = ol3Var;
                    a3i.a(ol3Var);
                    return;
                }
                return;
            case 17:
                super.onAttachedToWindow();
                fd5 fd5Var = (fd5) this.b;
                if (fd5Var != null) {
                    fd5Var.g = this;
                    int i = 0;
                    while (true) {
                        gd5[] gd5VarArr = fd5Var.c;
                        if (i < gd5VarArr.length) {
                            gd5 gd5Var = gd5VarArr[i];
                            gd5Var.i.add(this);
                            gd5Var.a();
                            i++;
                        } else {
                            return;
                        }
                    }
                } else {
                    return;
                }
            case 25:
                super.onAttachedToWindow();
                ((x08) this.b).f = true;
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
            case 14:
                super.onDetachedFromWindow();
                c25 c25Var = (c25) this.b;
                if (c25Var != null && c25Var.i) {
                    c25Var.i = false;
                    c25Var.a();
                    ol3 ol3Var = c25Var.h;
                    HashSet hashSet = a3i.n;
                    if (hashSet != null) {
                        hashSet.remove(ol3Var);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                super.onDetachedFromWindow();
                fd5 fd5Var = (fd5) this.b;
                if (fd5Var == null || fd5Var.g == this) {
                    return;
                }
                while (true) {
                    gd5[] gd5VarArr = fd5Var.c;
                    if (i < gd5VarArr.length) {
                        gd5 gd5Var = gd5VarArr[i];
                        gd5Var.i.remove(this);
                        gd5Var.a();
                        i++;
                    } else {
                        fd5Var.g = null;
                        return;
                    }
                }
                break;
            case 25:
                super.onDetachedFromWindow();
                ((x08) this.b).f = false;
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        float f = 1.0f;
        switch (this.a) {
            case 1:
                vw vwVar = (vw) this.b;
                if (vwVar.e != null) {
                    int b = vwVar.c.b();
                    int M2 = pm.M(4.0f) + dd8.x(6.0f, b - 1, pm.M(7.0f) * b);
                    float f2 = vwVar.x + vwVar.w;
                    if (M2 < getMeasuredWidth()) {
                        M = (getMeasuredWidth() - M2) / 2.0f;
                    } else {
                        int M3 = pm.M(13.0f);
                        int measuredWidth = ((getMeasuredWidth() - pm.M(8.0f)) / 2) / M3;
                        M = pm.M(4.0f) - (Utilities.i(f2 - measuredWidth, Math.max(0, (b - (measuredWidth << 1)) - 1), 0.0f) * M3);
                    }
                    canvas.save();
                    canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
                    for (int i = 0; i < vwVar.e.items.size(); i++) {
                        float max = Math.max(0.0f, 1.0f - Math.abs(i - f2));
                        float M4 = (pm.M(1.0f) * max) + pm.M(2.0f);
                        l.G1.setAlpha((int) ((max * 95.0f) + 160.0f));
                        canvas.drawCircle(pm.M(4.0f) + M + (pm.M(13.0f) * i), getMeasuredHeight() / 2.0f, M4, l.G1);
                    }
                    canvas.restore();
                    return;
                }
                return;
            case 3:
                at0 at0Var = (at0) this.b;
                canvas.drawColor(at0Var.s);
                if (at0Var.e.c(canvas, getWidth())) {
                    invalidate();
                    return;
                }
                return;
            case 10:
                super.onDraw(canvas);
                fp2 fp2Var = (fp2) this.b;
                f65 f65Var = fp2Var.D1;
                float max2 = Math.max(fp2Var.k1.e, fp2Var.l1.e);
                f65 f65Var2 = fp2Var.C1;
                f65Var2.c(pm.M(42.0f) + fp2Var.N1.b, 0);
                f65Var2.setBounds(0, 0, getWidth(), pm.M(56.0f) + fp2Var.N1.b);
                int i2 = ave.U6;
                f65Var2.b(ave.q1(pm.V1(1.0f, 0.8f, max2), ave.u0(i2, fp2Var.K0)));
                f65Var2.draw(canvas);
                if (!fp2Var.G1) {
                    f = max2;
                }
                int Y1 = pm.Y1(f, pm.M(48.0f) + fp2Var.N1.d, 0);
                int Y12 = pm.Y1(f, pm.M(72.0f), 0) + fp2Var.N1.d;
                float V1 = pm.V1(0.8f, pm.T0(fp2Var.N1.d), f);
                f65Var.c(0, Y1);
                f65Var.setBounds(0, getHeight() - Y12, getWidth(), getHeight());
                f65Var.b(ave.q1(V1, ave.u0(i2, fp2Var.K0)));
                f65Var.draw(canvas);
                return;
            case 11:
                p13 p13Var = (p13) this.b;
                if (p13Var.T1) {
                    canvas.drawRect(p13Var.v0, 0.0f, getMeasuredWidth() - p13Var.v0, 1.0f, ave.h0);
                    return;
                }
                return;
            case 12:
                cn cnVar = ((hh3) this.b).r4;
                cnVar.setBounds(0, 0, getWidth(), getHeight());
                cnVar.draw(canvas);
                return;
            case 22:
                super.onDraw(canvas);
                z76 z76Var = (z76) this.b;
                if (z76Var.j2 - z76Var.i2 > 1) {
                    Paint V0 = ave.V0(z76Var.K0);
                    if (V0 == null) {
                        V0 = ave.h0;
                    }
                    canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, V0);
                    return;
                }
                return;
            case 23:
                canvas.drawColor(ave.u0(ave.Y6, ((bm7) this.b).K0));
                return;
            case 27:
                ad8 ad8Var = (ad8) this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, ad8Var.c.size())));
                TextPaint textPaint = ad8Var.Y;
                int ceil = (int) Math.ceil(textPaint.measureText(format));
                int max3 = Math.max(pm.M(16.0f) + ceil, pm.M(24.0f));
                int measuredWidth2 = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint.setColor(ave.v0(null, ave.w5, false));
                Paint paint = ad8Var.a0;
                paint.setColor(ave.v0(null, ave.b5, false));
                RectF rectF = ad8Var.Z;
                int i3 = max3 / 2;
                int i4 = measuredWidth2 - i3;
                int i5 = i3 + measuredWidth2;
                rectF.set(i4, 0.0f, i5, getMeasuredHeight());
                canvas.drawRoundRect(rectF, pm.M(12.0f), pm.M(12.0f), paint);
                paint.setColor(ave.v0(null, ave.v5, false));
                rectF.set(pm.M(2.0f) + i4, pm.M(2.0f), i5 - pm.M(2.0f), getMeasuredHeight() - pm.M(2.0f));
                canvas.drawRoundRect(rectF, pm.M(10.0f), pm.M(10.0f), paint);
                canvas.drawText(format, measuredWidth2 - (ceil / 2), pm.M(16.2f), textPaint);
                return;
            case 28:
                pe8 pe8Var = (pe8) this.b;
                String format2 = String.format("%d", Integer.valueOf(Math.max(1, pe8Var.c.size())));
                TextPaint textPaint2 = pe8Var.l0;
                int ceil2 = (int) Math.ceil(textPaint2.measureText(format2));
                int max4 = Math.max(pm.M(16.0f) + ceil2, pm.M(24.0f));
                int measuredWidth3 = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint2.setColor(ave.v0(null, ave.w5, false));
                Paint paint2 = pe8Var.n0;
                paint2.setColor(ave.v0(null, pe8Var.y0, false));
                RectF rectF2 = pe8Var.m0;
                int i6 = max4 / 2;
                int i7 = measuredWidth3 - i6;
                int i8 = i6 + measuredWidth3;
                rectF2.set(i7, 0.0f, i8, getMeasuredHeight());
                canvas.drawRoundRect(rectF2, pm.M(12.0f), pm.M(12.0f), paint2);
                paint2.setColor(ave.v0(null, ave.v5, false));
                rectF2.set(pm.M(2.0f) + i7, pm.M(2.0f), i8 - pm.M(2.0f), getMeasuredHeight() - pm.M(2.0f));
                canvas.drawRoundRect(rectF2, pm.M(10.0f), pm.M(10.0f), paint2);
                canvas.drawText(format2, measuredWidth3 - (ceil2 / 2), pm.M(16.2f), textPaint2);
                return;
            case 29:
                ((PhotoViewer) this.b).t3.a(canvas, this);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 3:
                at0 at0Var = (at0) this.b;
                if (at0Var.J) {
                    at0Var.e.m(motionEvent, true);
                }
                return at0Var.J;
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
                    i3 = (fc.I0(fcVar).getMeasuredHeight() + fcVar.M) - pm.M(16.0f);
                } else {
                    int M = pm.M(140.0f) + fcVar.M;
                    if (pm.M(24.0f) + fcVar.H.getMeasuredHeight() > M) {
                        M = pm.M(24.0f) + fcVar.H.getMeasuredHeight();
                    }
                    i3 = M;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i3 - 0.0f), 1073741824));
                return;
            case 2:
                l86 l86Var = ((zp0) ((i93) this.b).e).J;
                if (l86Var instanceof jg4) {
                    i4 = ((jg4) l86Var).J;
                } else {
                    i4 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i4), 1073741824));
                return;
            case 3:
                int size = View.MeasureSpec.getSize(i);
                at0 at0Var = (at0) this.b;
                int height = at0Var.getHeight();
                bag bagVar = at0Var.e;
                w9g w9gVar = bagVar.p;
                if (w9gVar == null || (round = w9gVar.h) <= 0) {
                    round = Math.round(bagVar.b * 160.0f);
                }
                setMeasuredDimension(size, Math.max(height, round));
                return;
            case 4:
                sz0 sz0Var = (sz0) this.b;
                int i8 = sz0Var.p1;
                if (i8 == 0) {
                    i5 = pm.M(300.0f);
                } else {
                    i5 = (int) (i8 * sz0Var.t1);
                }
                int i9 = i5 - (((sz0Var.z1 - sz0Var.A1) - sz0Var.B1) - sz0Var.C1);
                if (i9 < 1) {
                    i9 = 1;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i9, 1073741824));
                return;
            case 6:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(((c62) this.b).y.b0, 1073741824));
                return;
            case 7:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((i72) ((st) this.b).e).g1);
                return;
            case 8:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(((c82) ((xs) this.b).d).Q, 1073741824));
                return;
            case 15:
                e65 e65Var = (e65) this.b;
                if (e65Var.L) {
                    i6 = (e65Var.w0().getMeasuredHeight() + e65Var.M) - pm.M(16.0f);
                    e65Var.N = i6;
                } else {
                    int M2 = pm.M(140.0f) + e65Var.M;
                    if (pm.M(24.0f) + e65Var.H.getMeasuredHeight() > M2) {
                        M2 = Math.max(M2, (pm.M(24.0f) + e65Var.H.getMeasuredHeight()) - e65Var.P);
                    }
                    i6 = M2;
                    e65Var.N = i6;
                }
                int i10 = (int) (i6 - 0.0f);
                e65Var.N = i10;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i10, 1073741824));
                return;
            case 17:
                setMeasuredDimension(View.MeasureSpec.getSize(i), pm.M(38.0f));
                return;
            case 18:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(getPaddingRight() + getPaddingLeft() + Math.round(((ore) this.b).j()), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(getPaddingBottom() + getPaddingTop() + Math.round(((ore) this.b).h()), pm.M(26.0f)), 1073741824));
                return;
            case 19:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(48.0f) + ((uw5) this.b).c.h2, 1073741824));
                return;
            case 20:
                int M3 = pm.M(48.0f);
                zw5 zw5Var = (zw5) ((b32) this.b).r;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M3 + zw5Var.h2 + zw5Var.n2, 1073741824));
                return;
            case 25:
                ((View) getParent()).getMeasuredHeight();
                x08 x08Var = (x08) this.b;
                Integer num = x08Var.d;
                if (num != null) {
                    i7 = num.intValue();
                    x08Var.h = i7;
                } else {
                    x08Var.h = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i7, 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 3:
                at0 at0Var = (at0) this.b;
                if (at0Var.J && at0Var.e.n(motionEvent)) {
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
            case 5:
                super.setAlpha(f);
                View view = ((n91) ((r31) this.b).c).y.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 13:
                super.setAlpha(f);
                View view2 = ((jl3) this.b).fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 16:
                if (getAlpha() != f) {
                    super.setAlpha(f);
                    ((rd5) this.b).D0();
                    return;
                }
                return;
            case 24:
                super.setAlpha(f);
                View view3 = ((rq7) this.b).fragmentView;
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
            case 14:
                if (((c25) this.b) != null) {
                    if (isAttachedToWindow()) {
                        c25 c25Var = (c25) this.b;
                        if (c25Var.i) {
                            c25Var.i = false;
                            c25Var.a();
                            ol3 ol3Var = c25Var.h;
                            HashSet hashSet = a3i.n;
                            if (hashSet != null) {
                                hashSet.remove(ol3Var);
                            }
                        }
                    }
                    this.b = null;
                }
                super.setBackground(drawable);
                if (drawable instanceof c25) {
                    this.b = (c25) drawable;
                    if (isAttachedToWindow()) {
                        c25 c25Var2 = (c25) this.b;
                        if (!c25Var2.i) {
                            c25Var2.i = true;
                            c25Var2.a();
                            ol3 ol3Var2 = new ol3(c25Var2, (byte) 13);
                            c25Var2.h = ol3Var2;
                            a3i.a(ol3Var2);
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
            case 4:
                super.setTranslationY(f);
                int i = sz0.Q1;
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
        this.a = (byte) 4;
        this.b = sz0Var;
        setTag(-33024);
    }

    public wb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}

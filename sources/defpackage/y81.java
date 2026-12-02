package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class y81 extends View implements ta4 {
    public final byte a;
    public Object b;
    public Object c;

    public y81(Activity activity) {
        super(activity);
        this.a = (byte) 16;
        Paint paint = new Paint(1);
        this.b = paint;
        sk8 sk8Var = new sk8(10);
        this.c = sk8Var;
        paint.setColor(-1);
        paint.setShadowLayer(1.0f, 0.0f, 0.0f, 419430400);
        paint.setStyle(Paint.Style.STROKE);
        sk8Var.setCallback(this);
        sk8Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        int i2;
        if (f > 0.0f) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        setVisibility(i2);
        setAlpha(f);
    }

    public final boolean a() {
        tl0 tl0Var = (tl0) this.b;
        if (tl0Var.t) {
            if ((tl0Var.m == 1.0f || !tl0Var.p) && tl0Var.n && tl0Var.d.getAlpha() == 1.0f && getVisibility() == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 2:
                RectF rectF = (RectF) this.b;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                int measuredWidth = getMeasuredWidth();
                bw1 bw1Var = (bw1) this.c;
                int backgroundSizeY = bw1Var.m1.getBackgroundSizeY();
                float x = getX();
                float l7 = bw1Var.l7(this);
                zv1 zv1Var = bw1Var.Da;
                if (zv1Var != null) {
                    zv1Var.c(x, l7, measuredWidth, backgroundSizeY);
                } else {
                    xtb.q(x, l7, measuredWidth, backgroundSizeY);
                }
                canvas.drawRoundRect(rectF, ol.M(18.0f), ol.M(18.0f), bw1Var.getThemedPaint("paintChatActionBackground"));
                zv1 zv1Var2 = bw1Var.Da;
                if (zv1Var2 == null ? xtb.b1() : zv1Var2.h()) {
                    canvas.drawRoundRect(rectF, ol.M(18.0f), ol.M(18.0f), bw1Var.getThemedPaint("paintChatActionBackgroundDarken"));
                }
                super.dispatchDraw(canvas);
                return;
            case 9:
                za5 za5Var = (za5) this.c;
                b63 b63Var = za5Var.d0;
                float measuredWidth2 = (1.0f - b63Var.g) * za5Var.e0.getMeasuredWidth();
                canvas.save();
                eg0 eg0Var = (eg0) this.b;
                eg0Var.setBounds(0, 0, ol.M(50.0f) + ((int) ((za5Var.f0.getMeasuredWidth() * b63Var.g) + measuredWidth2)), getMeasuredHeight());
                eg0Var.draw(canvas);
                super.dispatchDraw(canvas);
                return;
            case 11:
                super.dispatchDraw(canvas);
                ((ActionBarLayout) ((ro5) this.b)).o(canvas, 0);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final void drawableStateChanged() {
        switch (this.a) {
            case 9:
                super.drawableStateChanged();
                ((eg0) this.b).setState(getDrawableState());
                return;
            default:
                super.drawableStateChanged();
                return;
        }
    }

    @Override
    public final void jumpDrawablesToCurrentState() {
        switch (this.a) {
            case 9:
                super.jumpDrawablesToCurrentState();
                ((eg0) this.b).jumpToCurrentState();
                return;
            default:
                super.jumpDrawablesToCurrentState();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        y81 y81Var;
        Bitmap[] bitmapArr;
        boolean z;
        View view;
        int themedColor;
        int i;
        Canvas canvas2 = canvas;
        int i2 = 0;
        switch (this.a) {
            case 0:
                super.onDraw(canvas);
                int paddingLeft = getPaddingLeft();
                float width = ((getWidth() - paddingLeft) - getPaddingRight()) / 7.0f;
                while (i2 < 7) {
                    canvas2.drawText(((String[]) this.b)[i2], (width / 2.0f) + (i2 * width) + paddingLeft, ((getMeasuredHeight() - ol.M(2.0f)) / 2.0f) + ol.M(5.0f), ((j91) this.c).f);
                    i2++;
                }
                return;
            case 1:
                Paint paint = (Paint) this.b;
                hj1 hj1Var = (hj1) this.c;
                jc0 jc0Var = hj1Var.f;
                if (jc0Var != null && jc0Var.getImageReceiver().E()) {
                    paint.setAlpha((int) (hj1Var.s.getAlpha() * hj1Var.f.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                    return;
                }
                return;
            case 2:
            case 9:
            case 11:
            default:
                super.onDraw(canvas);
                return;
            case 3:
                tl0 tl0Var = (tl0) this.b;
                Paint paint2 = tl0Var.x;
                stb stbVar = tl0Var.y;
                Paint paint3 = tl0Var.w;
                boolean z2 = tl0Var.b;
                View view2 = tl0Var.c;
                y81 y81Var2 = tl0Var.d;
                if (y81Var2 != null) {
                    if (y81Var2.getMeasuredHeight() != 0 || y81Var2.getMeasuredWidth() != 0) {
                        if (z2 && !tl0Var.t && !tl0Var.p) {
                            tl0Var.a();
                            tl0Var.l = false;
                        }
                        Bitmap[] bitmapArr2 = tl0Var.g;
                        if ((bitmapArr2 != null || tl0Var.o) && tl0Var.p) {
                            boolean z3 = tl0Var.n;
                            float f2 = tl0Var.m;
                            if (z3) {
                                if (f2 != 1.0f) {
                                    float f3 = f2 + 0.09f;
                                    tl0Var.m = f3;
                                    if (f3 > 1.0f) {
                                        tl0Var.m = 1.0f;
                                    }
                                    y81Var2.invalidate();
                                }
                            } else if (f2 != 0.0f) {
                                float f4 = f2 - 0.09f;
                                tl0Var.m = f4;
                                if (f4 < 0.0f) {
                                    tl0Var.m = 0.0f;
                                }
                                y81Var2.invalidate();
                            }
                        }
                        if (tl0Var.p) {
                            f = tl0Var.m;
                        } else {
                            f = 1.0f;
                        }
                        if (bitmapArr2 == null && tl0Var.o) {
                            paint2.setAlpha((int) (f * 50.0f));
                            canvas2.drawPaint(paint2);
                            return;
                        }
                        if (f == 1.0f) {
                            canvas2.save();
                            z = z2;
                            view = view2;
                            y81Var = y81Var2;
                            bitmapArr = bitmapArr2;
                        } else {
                            y81Var = y81Var2;
                            bitmapArr = bitmapArr2;
                            z = z2;
                            view = view2;
                            canvas.saveLayerAlpha(0.0f, 0.0f, y81Var2.getMeasuredWidth(), y81Var2.getMeasuredHeight(), (int) (f * 255.0f), 31);
                            canvas2 = canvas;
                        }
                        if (bitmapArr != null) {
                            paint3.setAlpha((int) (f * 255.0f));
                            if (z) {
                                canvas2.translate(0.0f, tl0Var.u);
                            }
                            canvas2.save();
                            canvas2.scale(y81Var.getMeasuredWidth() / bitmapArr[1].getWidth(), y81Var.getMeasuredHeight() / bitmapArr[1].getHeight());
                            canvas2.drawBitmap(bitmapArr[1], 0.0f, 0.0f, paint3);
                            canvas2.restore();
                            canvas2.save();
                            if (!z) {
                                canvas2.translate(0.0f, tl0Var.u);
                            }
                            canvas2.scale(y81Var.getMeasuredWidth() / bitmapArr[0].getWidth(), tl0Var.s / bitmapArr[0].getHeight());
                            canvas2.drawBitmap(bitmapArr[0], 0.0f, 0.0f, paint3);
                            canvas2.restore();
                            tl0Var.t = true;
                            canvas2.drawColor(436207616);
                        }
                        canvas2.restore();
                        if (tl0Var.n && !tl0Var.k) {
                            if (tl0Var.g == null || tl0Var.l) {
                                tl0Var.k = true;
                                tl0Var.l = false;
                                if (tl0Var.e == null) {
                                    tl0Var.e = new Bitmap[2];
                                    tl0Var.j = new Canvas[2];
                                }
                                int i3 = 0;
                                while (i3 < 2) {
                                    if (tl0Var.e[i3] != null && y81Var.getMeasuredWidth() == tl0Var.r && y81Var.getMeasuredHeight() == tl0Var.q) {
                                        tl0Var.e[i3].eraseColor(0);
                                    } else {
                                        int measuredHeight = y81Var.getMeasuredHeight();
                                        int measuredWidth = y81Var.getMeasuredWidth();
                                        int M = ol.M(200.0f) + ol.m;
                                        tl0Var.s = M;
                                        if (i3 == 0) {
                                            measuredHeight = M;
                                        }
                                        try {
                                            tl0Var.e[i3] = Bitmap.createBitmap((int) (measuredWidth / 15.0f), (int) (measuredHeight / 15.0f), Bitmap.Config.ARGB_8888);
                                            tl0Var.j[i3] = new Canvas(tl0Var.e[i3]);
                                        } catch (Exception e) {
                                            ve4.g(e, true);
                                            ol.d3(new e00(tl0Var, (byte) 11));
                                            return;
                                        }
                                    }
                                    if (i3 == 1) {
                                        tl0Var.e[i3].eraseColor(xtb.v0(xtb.d6, stbVar));
                                    }
                                    tl0Var.j[i3].save();
                                    tl0Var.j[i3].scale(0.06666667f, 0.06666667f, 0.0f, 0.0f);
                                    Drawable background = view.getBackground();
                                    if (background == null) {
                                        if (stbVar instanceof zv1) {
                                            background = ((zv1) stbVar).l();
                                        } else {
                                            background = xtb.s0();
                                        }
                                    }
                                    View view3 = view;
                                    view3.setTag(67108867, Integer.valueOf(i3));
                                    if (i3 == 0) {
                                        tl0Var.j[i3].translate(0.0f, -tl0Var.u);
                                        view3.draw(tl0Var.j[i3]);
                                    }
                                    if (background != null && i3 == 1) {
                                        Rect bounds = background.getBounds();
                                        background.setBounds(0, 0, view3.getMeasuredWidth(), view3.getMeasuredHeight());
                                        background.draw(tl0Var.j[i3]);
                                        background.setBounds(bounds);
                                        view3.draw(tl0Var.j[i3]);
                                    }
                                    view3.setTag(67108867, null);
                                    tl0Var.j[i3].restore();
                                    i3++;
                                    view = view3;
                                }
                                tl0Var.q = y81Var.getMeasuredHeight();
                                tl0Var.r = y81Var.getMeasuredWidth();
                                tl0Var.v.b = y81Var.getMeasuredWidth();
                                tl0Var.v.c = y81Var.getMeasuredHeight();
                                sl0 sl0Var = tl0Var.v;
                                if (sl0Var.b != 0 && sl0Var.c != 0) {
                                    vq3 vq3Var = tl0Var.a;
                                    if (vq3Var == null) {
                                        vq3Var = new vq3("blur_thread_" + tl0Var, true);
                                        tl0Var.a = vq3Var;
                                    }
                                    vq3Var.postRunnable(tl0Var.v);
                                    return;
                                }
                                tl0Var.k = false;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
                Paint paint4 = (Paint) this.b;
                ua2 ua2Var = (ua2) this.c;
                jc0 jc0Var2 = ua2Var.e;
                if (jc0Var2 != null && jc0Var2.getImageReceiver().E()) {
                    paint4.setAlpha((int) (ua2Var.e.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint4);
                    return;
                }
                return;
            case 5:
                Paint paint5 = (Paint) this.b;
                np2 np2Var = (np2) this.c;
                af0 af0Var = np2Var.x;
                if (af0Var != null && af0Var.getImageReceiver().E()) {
                    paint5.setColor(1426063360);
                    paint5.setAlpha((int) (np2Var.x.getImageReceiver().i1 * 85.0f));
                    canvas.drawRoundRect(0.0f, 0.0f, getWidth(), getHeight(), ol.M(20.0f), ol.M(20.0f), paint5);
                    return;
                }
                return;
            case 6:
                Paint paint6 = (Paint) this.b;
                yv2 yv2Var = (yv2) this.c;
                af0 af0Var2 = yv2Var.e;
                if (af0Var2 != null && af0Var2.getImageReceiver().E()) {
                    paint6.setAlpha((int) (yv2Var.e.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint6);
                    return;
                }
                return;
            case 7:
                canvas2.drawColor(855638016);
                bh4 bh4Var = (bh4) this.c;
                FrameLayout frameLayout = bh4Var.a;
                float[] fArr = bh4Var.E;
                vg4.a(frameLayout, (FrameLayout) this.b, fArr);
                canvas2.save();
                float y = frameLayout.getY() + ((View) frameLayout.getParent()).getY();
                if (y < 1.0f) {
                    canvas2.clipRect(0.0f, (fArr[1] - y) + 1.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                canvas2.translate(fArr[0], fArr[1]);
                frameLayout.draw(canvas2);
                canvas2.restore();
                return;
            case 8:
                Paint paint7 = (Paint) this.b;
                me5 me5Var = (me5) this.c;
                boolean z4 = me5Var.F;
                float f5 = me5Var.G;
                if (z4) {
                    if (f5 != 1.0f) {
                        float f6 = f5 + 0.064f;
                        me5Var.G = f6;
                        if (f6 > 1.0f) {
                            me5Var.G = 1.0f;
                        }
                        invalidate();
                    }
                } else if (f5 != 0.0f) {
                    float f7 = f5 - 0.064f;
                    me5Var.G = f7;
                    if (f7 < 0.0f) {
                        me5Var.G = 0.0f;
                    }
                    invalidate();
                }
                paint7.setColor(lo2.f(me5Var.G, 1711607061, 1714752530));
                canvas2.drawCircle(getMeasuredWidth() / 2.0f, (getMeasuredHeight() / 2.0f) - ol.M(25.0f), (ol.M(5.0f) * me5Var.G) + ol.M(35.0f), paint7);
                return;
            case 10:
                Paint paint8 = (Paint) this.b;
                sg5 sg5Var = (sg5) this.c;
                if (sg5Var.d != null && sg5Var.n.getVisibility() == 0 && sg5Var.d.getImageReceiver().E()) {
                    paint8.setAlpha((int) (sg5Var.n.getAlpha() * sg5Var.d.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint8);
                    return;
                }
                return;
            case 12:
                canvas2.drawColor(855638016);
                g96 g96Var = (g96) this.c;
                FrameLayout frameLayout2 = g96Var.n;
                float[] fArr2 = g96Var.J;
                g96.a(frameLayout2, (FrameLayout) this.b, fArr2);
                canvas2.save();
                float y2 = frameLayout2.getY() + ((View) frameLayout2.getParent()).getY();
                if (y2 < 1.0f) {
                    canvas2.clipRect(0.0f, (fArr2[1] - y2) + 1.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                canvas2.translate(fArr2[0], fArr2[1]);
                frameLayout2.draw(canvas2);
                canvas2.restore();
                return;
            case 13:
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null && !bitmap.isRecycled()) {
                    float width2 = getWidth();
                    float height = getHeight();
                    float max = Math.max(width2 / ((Bitmap) this.c).getWidth(), height / ((Bitmap) this.c).getHeight());
                    canvas2.save();
                    canvas2.translate(z00.c(((Bitmap) this.c).getWidth(), max, width2, 2.0f), z00.c(((Bitmap) this.c).getHeight(), max, height, 2.0f));
                    canvas2.scale(max, max);
                    canvas2.drawBitmap((Bitmap) this.c, 0.0f, 0.0f, (Paint) this.b);
                    canvas2.restore();
                    return;
                }
                return;
            case 14:
                Paint paint9 = (Paint) this.b;
                ek6 ek6Var = (ek6) this.c;
                fj1 fj1Var = ek6Var.r;
                jc0 jc0Var3 = ek6Var.e;
                if (jc0Var3 != null && fj1Var.getVisibility() == 0) {
                    paint9.setAlpha((int) (fj1Var.getAlpha() * jc0Var3.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint9);
                    return;
                }
                return;
            case 15:
                ve6 ve6Var = (ve6) this.b;
                super.onDraw(canvas);
                tm tmVar = (tm) this.c;
                tmVar.a = this;
                tmVar.e(false, 0.0f);
                float f8 = tmVar.c;
                if (f8 != 0.0f) {
                    if (f8 != 1.0f) {
                        canvas2.saveLayerAlpha(0.0f, 0.0f, getLayoutParams().width, getMeasuredHeight(), (int) (tmVar.c * 255.0f), 31);
                    } else {
                        canvas2.save();
                    }
                    RectF rectF = ol.P;
                    rectF.set(0.0f, 0.0f, getLayoutParams().width, getMeasuredHeight());
                    ve6Var.e(rectF);
                    ve6Var.j(24.0f);
                    ve6Var.g(lo2.o(-1, 20), lo2.o(-1, 50), lo2.o(-1, 50), lo2.o(-1, 70));
                    ve6Var.draw(canvas2);
                    invalidate();
                    canvas2.restore();
                    return;
                }
                return;
            case 16:
                Paint paint10 = (Paint) this.b;
                paint10.setStrokeWidth(ol.O(1.66f));
                canvas2.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, ol.M(10.0f), paint10);
                sk8 sk8Var = (sk8) this.c;
                sk8Var.setBounds(0, 0, ol.M(10.0f), ol.M(10.0f));
                canvas2.save();
                canvas2.translate((getWidth() - ol.M(10.0f)) / 2.0f, (getHeight() - ol.M(10.0f)) / 2.0f);
                sk8Var.draw(canvas2);
                canvas2.restore();
                return;
            case 17:
                if (!((y6a) this.c).R0) {
                    dispatchDraw(canvas);
                    return;
                } else {
                    canvas2.drawColor(xtb.v0(xtb.G8, (stb) this.b));
                    return;
                }
            case 18:
                nwb nwbVar = (nwb) this.c;
                int currentItem = nwbVar.l0.getCurrentItem();
                Paint paint11 = (Paint) this.b;
                int i4 = xtb.sf;
                if (nwbVar.d) {
                    themedColor = xtb.D0(i4);
                } else {
                    themedColor = nwbVar.getThemedColor(i4);
                }
                paint11.setColor(themedColor);
                while (i2 < 2) {
                    if (i2 == currentItem) {
                        i = 255;
                    } else {
                        i = 127;
                    }
                    paint11.setAlpha(i);
                    canvas2.drawCircle(ol.M((i2 * 15) + 3), ol.M(4.0f), ol.M(3.0f), paint11);
                    i2++;
                }
                return;
            case 19:
                Paint paint12 = (Paint) this.b;
                paint12.setColor(xtb.w0(null, xtb.d6, false));
                int measuredHeight2 = getMeasuredHeight() - ol.M(3.0f);
                canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), measuredHeight2, paint12);
                ((ActionBarLayout) pdc.c0((pdc) this.c)).o(canvas2, measuredHeight2);
                return;
            case 20:
                super.onDraw(canvas);
                int save = canvas2.save();
                canvas2.scale(getWidth() / 336.0f, getHeight() / 205.0f);
                bxc bxcVar = ((fxc) this.c).b;
                float[] fArr3 = (float[]) this.b;
                if (bxcVar != null) {
                    bxcVar.h(canvas2, fArr3);
                } else {
                    canvas2.drawColor(tyc.a(-16216082, fArr3));
                }
                canvas2.restoreToCount(save);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 16:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(ol.M(56.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(56.0f), 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 3:
                super.onSizeChanged(i, i2, i3, i4);
                tl0 tl0Var = (tl0) this.b;
                y81 y81Var = tl0Var.d;
                if (tl0Var.g != null && y81Var.getMeasuredHeight() != 0 && y81Var.getMeasuredWidth() != 0) {
                    tl0Var.a();
                    tl0Var.q = y81Var.getMeasuredHeight();
                    tl0Var.r = y81Var.getMeasuredWidth();
                    return;
                }
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void setAlpha(float f) {
        switch (this.a) {
            case 3:
                super.setAlpha(f);
                View view = ((bw1) this.c).fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 8:
                super.setAlpha(f);
                ((me5) this.c).d.setAlpha(f);
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    @Override
    public final void setScaleX(float f) {
        switch (this.a) {
            case 8:
                super.setScaleX(f);
                ((me5) this.c).d.setScaleX(f);
                return;
            default:
                super.setScaleX(f);
                return;
        }
    }

    @Override
    public final void setScaleY(float f) {
        switch (this.a) {
            case 8:
                super.setScaleY(f);
                ((me5) this.c).d.setScaleY(f);
                return;
            default:
                super.setScaleY(f);
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 8:
                super.setTranslationY(f);
                ((me5) this.c).d.setTranslationY(f);
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        switch (this.a) {
            case 3:
                super.setVisibility(i);
                View view = ((bw1) this.c).fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 9:
                if (((eg0) this.b) == drawable || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            case 16:
                if (drawable == ((sk8) this.c) || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    @Override
    public final void G(float f, int i) {
    }

    public y81(Context context, ro5 ro5Var) {
        super(context);
        this.a = (byte) 11;
        this.c = new cn0(0, this, j63.h, 380L, true);
        this.b = ro5Var;
    }

    public y81(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public y81(np2 np2Var, Context context) {
        super(context);
        this.a = (byte) 5;
        this.c = np2Var;
        this.b = new Paint(1);
    }

    public y81(me5 me5Var, Context context) {
        super(context);
        this.a = (byte) 8;
        this.c = me5Var;
        this.b = new Paint(1);
    }

    public y81(Context context) {
        super(context);
        this.a = (byte) 13;
        this.b = new Paint(2);
    }

    public y81(fxc fxcVar, Context context) {
        super(context);
        this.a = (byte) 20;
        this.c = fxcVar;
    }

    public y81(pdc pdcVar, Context context) {
        super(context);
        this.a = (byte) 19;
        this.c = pdcVar;
        this.b = new Paint();
    }

    public y81(nwb nwbVar, Context context) {
        super(context);
        this.a = (byte) 18;
        this.c = nwbVar;
        this.b = new Paint(1);
    }

    public y81(ob8 ob8Var, Context context) {
        super(context);
        this.a = (byte) 15;
        this.b = new ve6();
        this.c = new tm(250L, j63.f);
    }

    public y81(bw1 bw1Var, Context context) {
        super(context);
        this.a = (byte) 2;
        this.c = bw1Var;
        this.b = new RectF();
    }

    public y81(bw1 bw1Var, Context context, View view, stb stbVar) {
        super(context);
        this.a = (byte) 3;
        this.c = bw1Var;
        tl0 tl0Var = new tl0(view, this, stbVar);
        this.b = tl0Var;
        tl0Var.p = false;
        tl0Var.n = true;
    }
}

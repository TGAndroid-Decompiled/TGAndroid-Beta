package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
public final class za7 extends bua {
    public final int[] q0;
    public final int[] r0;
    public int s0;
    public final int[] t0;
    public final oo3 u0;
    public final Paint v0;
    public final hvb w0;
    public final eb7 x0;

    public za7(eb7 eb7Var, Context context, hvb hvbVar) {
        super(context, null);
        this.x0 = eb7Var;
        this.w0 = hvbVar;
        this.q0 = new int[2];
        this.r0 = new int[2];
        this.s0 = 0;
        this.t0 = new int[2];
        this.u0 = new oo3((byte) 8);
        j63 j63Var = j63.f;
        this.v0 = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        final Canvas canvas2;
        ?? r10;
        int[] iArr;
        char c;
        va7 va7Var;
        ld2 ld2Var;
        float textX;
        float textY;
        char c2;
        TextPaint textPaint;
        float f;
        float height;
        float f2;
        float f3;
        float f4;
        final float f5;
        int i;
        float f6;
        float f7;
        int i2;
        char c3;
        float f8;
        boolean z;
        eb7 eb7Var = this.x0;
        int[] iArr2 = eb7Var.r0;
        Paint paint = eb7Var.T;
        float[] fArr = eb7Var.s0;
        Rect rect = eb7Var.y0;
        ab7 ab7Var = eb7Var.K;
        if (eb7Var.w && (ld2Var = eb7Var.Q) != null && ld2Var.getCurrentPosition() == null) {
            if (eb7Var.x) {
                vy1 vy1Var = eb7Var.S;
                if (vy1Var != null) {
                    vy1Var.setAlpha(0.0f);
                } else {
                    bl4 bl4Var = eb7Var.m0;
                    if (bl4Var != null) {
                        bl4Var.I(true);
                    }
                }
                eb7Var.x = false;
            }
            if (eb7Var.Q.getMessageObject() != null && eb7Var.Q.getMessageObject().D == 15) {
                textX = eb7Var.Q.getPhotoImage().L0;
                textY = eb7Var.Q.getPhotoImage().M0;
            } else {
                textX = eb7Var.Q.getTextX();
                textY = eb7Var.Q.getTextY();
            }
            float x = eb7Var.Q.getX() + ab7Var.getX() + textX;
            float y = eb7Var.Q.getY() + ab7Var.getY() + textY;
            float f9 = textX;
            if (eb7Var.Q.getMessageObject() != null) {
                e97 messageObject = eb7Var.Q.getMessageObject();
                c2 = 3;
                if (messageObject.P1 >= 1 && messageObject.k != null && !messageObject.v2()) {
                    int i3 = messageObject.P1;
                    int i4 = messageObject.Q1;
                    if (i3 == i4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    switch (Math.max(i3, i4)) {
                        case 0:
                        case 1:
                        case 2:
                            TextPaint[] textPaintArr = lvb.y2;
                            if (z) {
                                textPaint = textPaintArr[0];
                                break;
                            } else {
                                textPaint = textPaintArr[2];
                                break;
                            }
                        case 3:
                            TextPaint[] textPaintArr2 = lvb.y2;
                            if (z) {
                                textPaint = textPaintArr2[1];
                                break;
                            } else {
                                textPaint = textPaintArr2[3];
                                break;
                            }
                        case 4:
                            TextPaint[] textPaintArr3 = lvb.y2;
                            if (z) {
                                textPaint = textPaintArr3[2];
                                break;
                            } else {
                                textPaint = textPaintArr3[4];
                                break;
                            }
                        case 5:
                            TextPaint[] textPaintArr4 = lvb.y2;
                            if (z) {
                                textPaint = textPaintArr4[3];
                                break;
                            } else {
                                textPaint = textPaintArr4[5];
                                break;
                            }
                        case 6:
                            TextPaint[] textPaintArr5 = lvb.y2;
                            if (z) {
                                textPaint = textPaintArr5[4];
                                break;
                            } else {
                                textPaint = textPaintArr5[5];
                                break;
                            }
                        default:
                            textPaint = lvb.y2[5];
                            break;
                    }
                } else {
                    textPaint = lvb.o2;
                }
            } else {
                c2 = 3;
                textPaint = lvb.o2;
            }
            float textSize = textPaint.getTextSize();
            vy1 vy1Var2 = eb7Var.S;
            if (vy1Var2 != null) {
                int[] iArr3 = this.q0;
                vy1Var2.getLocationOnScreen(iArr3);
                float paddingLeft = eb7Var.S.getPaddingLeft() + iArr3[0];
                int i5 = iArr3[1];
                float textSize2 = eb7Var.S.getTextSize();
                int i6 = iArr3[1];
                float f10 = i6;
                height = eb7Var.S.getMeasuredHeight() + i6;
                float T1 = pl.T1(paddingLeft, x, eb7Var.E);
                float T12 = pl.T1((eb7Var.S.getPaddingTop() + i5) - eb7Var.S.getScrollY(), y, eb7Var.E);
                float T13 = pl.T1(textSize2, textSize, eb7Var.E);
                f = textY;
                f3 = T12;
                f4 = f10;
                f5 = T13;
                f2 = T1;
            } else {
                bl4 bl4Var2 = eb7Var.m0;
                if (bl4Var2 != null) {
                    float[] fArr2 = (float[]) bl4Var2.b;
                    if (((boolean[]) bl4Var2.c)[0] && bl4Var2.a) {
                        f = textY;
                        i = 4;
                    } else {
                        dvc dvcVar = (dvc) ((ey) bl4Var2.d).d;
                        dvcVar.getLocationOnScreen(dvcVar.I3);
                        int[] iArr4 = dvcVar.I3;
                        f = textY;
                        fArr2[0] = iArr4[0] + dvcVar.e3;
                        float f11 = iArr4[1];
                        fArr2[1] = dvcVar.f3 + f11;
                        RectF rectF = dvcVar.j0;
                        fArr2[2] = rectF.top + f11;
                        fArr2[c2] = f11 + rectF.bottom;
                        bl4Var2.a = true;
                        i = 4;
                    }
                    System.arraycopy(fArr2, 0, fArr, 0, i);
                    float textSize3 = ((dvc) ((ey) eb7Var.m0.d).d).d.getTextSize();
                    f4 = fArr[2];
                    float f12 = fArr[c2];
                    float T14 = pl.T1(fArr[0], x, eb7Var.E);
                    float T15 = pl.T1(fArr[1], y, eb7Var.E);
                    height = f12;
                    f2 = T14;
                    f3 = T15;
                    f5 = pl.T1(textSize3, textSize, eb7Var.E);
                } else {
                    f = textY;
                    height = getHeight();
                    f2 = x;
                    f3 = y;
                    f4 = 0.0f;
                    f5 = textSize;
                }
            }
            float f13 = eb7Var.E;
            if (eb7Var.v0 != null) {
                f4 = eb7Var.w0;
            }
            float T16 = pl.T1(f4, ((1.0f - ab7Var.getScaleY()) * ab7Var.getHeight()) + ab7Var.getY(), eb7Var.E);
            if (ab7Var.canScrollVertically(-1)) {
                f6 = 1.0f;
            } else {
                f6 = 0.0f;
            }
            float T17 = pl.T1(0.0f, f6, eb7Var.E);
            if (eb7Var.v0 != null) {
                height = eb7Var.x0;
            }
            float T18 = pl.T1(height, ab7Var.getY() + ab7Var.getHeight(), eb7Var.E);
            if (ab7Var.canScrollVertically(1)) {
                f7 = 1.0f;
            } else {
                f7 = 0.0f;
            }
            float T19 = pl.T1(0.0f, f7, eb7Var.E);
            iArr = iArr2;
            float f14 = f;
            canvas.saveLayerAlpha(0.0f, T16 + 1.0f, getWidth(), T18 - 1.0f, 255, 31);
            if (eb7Var.S != null) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f13) * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate((-eb7Var.S.getX()) - eb7Var.S.getPaddingLeft(), ((-eb7Var.S.getY()) - eb7Var.S.getPaddingTop()) + eb7Var.S.getScrollY());
                float alpha = eb7Var.S.getAlpha();
                eb7Var.S.setAlpha(1.0f);
                if (eb7Var.E < 0.001f) {
                    if (eb7Var.V != null) {
                        canvas2.save();
                        canvas2.translate(0.0f, eb7Var.S.getY());
                        f8 = alpha;
                        canvas2.saveLayerAlpha(eb7Var.S.getX() + eb7Var.S.getPaddingLeft(), 0.0f, ((eb7Var.S.getX() + eb7Var.S.getPaddingLeft()) + eb7Var.S.getWidth()) - eb7Var.S.getPaddingRight(), eb7Var.S.getHeight(), (int) io9.e(eb7Var.E, 0.1f, 1.0f, 255.0f), 31);
                        eb7Var.V.a(canvas2);
                        canvas2.restore();
                        canvas2.restore();
                    } else {
                        f8 = alpha;
                        paint.setColor(lvb.v0(lvb.Je, this.w0));
                        paint.setAlpha((int) io9.e(eb7Var.E, 0.1f, 1.0f, paint.getAlpha()));
                        canvas2.drawRect(eb7Var.S.getPaddingLeft(), eb7Var.S.getY(), ((eb7Var.S.getX() + eb7Var.S.getPaddingLeft()) + eb7Var.S.getWidth()) - eb7Var.S.getPaddingRight(), eb7Var.S.getY() + eb7Var.S.getHeight(), paint);
                    }
                } else {
                    f8 = alpha;
                }
                c cVar = eb7Var.U;
                if (cVar != null) {
                    cVar.a(canvas2, new xjc() {
                        @Override
                        public final Object run() {
                            Canvas canvas3 = canvas2;
                            canvas3.save();
                            eb7 eb7Var2 = za7.this.x0;
                            canvas3.translate(eb7Var2.S.getX(), eb7Var2.S.getY() - eb7Var2.S.getScrollY());
                            float textSize4 = f5 / eb7Var2.S.getTextSize();
                            canvas3.scale(textSize4, textSize4, eb7Var2.S.getPaddingLeft(), eb7Var2.S.getPaddingTop());
                            eb7Var2.S.draw(canvas3);
                            canvas3.restore();
                            return Boolean.TRUE;
                        }
                    });
                }
                eb7Var.S.setAlpha(f8);
                canvas2.restore();
            } else {
                canvas2 = canvas;
                if (eb7Var.m0 != null) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f13) * 255.0f), 31);
                    canvas2.translate(f2, f3);
                    float textSize4 = f5 / ((dvc) ((ey) eb7Var.m0.d).d).d.getTextSize();
                    canvas2.scale(textSize4, textSize4);
                    bl4 bl4Var3 = eb7Var.m0;
                    if (!((boolean[]) bl4Var3.c)[0]) {
                        dvc dvcVar2 = (dvc) ((ey) bl4Var3.d).d;
                        StaticLayout staticLayout = dvcVar2.Q0;
                        TextPaint textPaint2 = dvcVar2.d;
                        if (staticLayout != null) {
                            int alpha2 = textPaint2.getAlpha();
                            textPaint2.setAlpha(255);
                            dvcVar2.Q0.draw(canvas2);
                            textPaint2.setAlpha(alpha2);
                        }
                    }
                    canvas2.restore();
                }
            }
            r10 = 1;
            eb7Var.Q.getTransitionParams().y0 = true;
            ld2 ld2Var2 = eb7Var.v0;
            if (ld2Var2 == null) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f13 * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate(-f9, -f14);
                float T110 = pl.T1(1.0f, ab7Var.getScaleX(), eb7Var.E);
                canvas2.scale(T110, T110, (-eb7Var.Q.getX()) + ab7Var.getWidth(), (-eb7Var.Q.getY()) + ab7Var.getHeight());
                float f15 = f5 / textSize;
                canvas2.scale(f15, f15, f9, f14);
                if (eb7Var.Q.L0()) {
                    canvas2.save();
                    canvas2.translate(0.0f, eb7Var.Q.getPaddingTop());
                    eb7Var.Q.M0(canvas2, true, false);
                    canvas2.restore();
                }
                eb7Var.Q.draw(canvas2);
                canvas2.restore();
            } else {
                int[] iArr5 = this.r0;
                ld2Var2.getLocationInWindow(iArr5);
                if (eb7Var.v0.getParent() instanceof View) {
                    i2 = (int) ((View) eb7Var.v0.getParent()).getTranslationY();
                } else {
                    i2 = 0;
                }
                int i7 = this.s0;
                int[] iArr6 = this.t0;
                if (i7 > i2 && iArr6[1] - iArr5[1] > i7) {
                    c3 = 0;
                } else {
                    c3 = 0;
                    iArr6[0] = iArr5[0];
                    iArr6[1] = iArr5[1];
                }
                this.s0 = i2;
                float T111 = pl.T1(eb7Var.Q.getX() + ab7Var.getX(), iArr6[c3], 1.0f - eb7Var.E);
                float T112 = pl.T1(eb7Var.Q.getY() + ab7Var.getY(), iArr6[1], 1.0f - eb7Var.E);
                canvas2.save();
                canvas2.translate(T111, T112);
                float T113 = pl.T1(1.0f, ab7Var.getScaleX(), eb7Var.E);
                canvas2.scale(T113, T113, (-eb7Var.Q.getX()) + ab7Var.getWidth(), (-eb7Var.Q.getY()) + ab7Var.getHeight());
                eb7Var.Q.getTransitionParams().L1 = 1.0f - eb7Var.E;
                eb7Var.Q.getTransitionParams().h0 = rect.left * eb7Var.E;
                eb7Var.Q.getTransitionParams().k0 = rect.top * eb7Var.E;
                eb7Var.Q.getTransitionParams().i0 = rect.right * eb7Var.E;
                sd2 transitionParams = eb7Var.Q.getTransitionParams();
                float f16 = eb7Var.E;
                transitionParams.j0 = rect.bottom * f16;
                eb7Var.Q.setTimeAlpha(1.0f - f16);
                if (eb7Var.Q.L0()) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, eb7Var.v0.getWidth(), eb7Var.v0.getHeight(), (int) (eb7Var.E * 255.0f), 31);
                    canvas2.translate(0.0f, eb7Var.Q.getPaddingTop());
                    eb7Var.Q.M0(canvas2, true, false);
                    canvas2.restore();
                    canvas2.saveLayerAlpha(0.0f, 0.0f, eb7Var.v0.getWidth(), eb7Var.v0.getHeight(), (int) ((1.0f - eb7Var.E) * 255.0f), 31);
                    canvas2.translate(0.0f, eb7Var.v0.getPaddingTop());
                    eb7Var.v0.M0(canvas2, true, false);
                    canvas2.restore();
                }
                eb7Var.Q.draw(canvas2);
                if (eb7Var.Q.getTransitionParams().x0) {
                    eb7Var.Q.h1(canvas2, 1.0f);
                    eb7Var.Q.A1(1.0f - eb7Var.E, canvas2, true);
                }
                canvas2.restore();
            }
            canvas2.save();
            RectF rectF2 = pl.P;
            rectF2.set(0.0f, T16, getWidth(), pl.M(14.0f) + T16);
            oo3 oo3Var = this.u0;
            oo3Var.r(canvas2, rectF2, 1, T17);
            rectF2.set(0.0f, T18 - pl.M(14.0f), getWidth(), T18);
            oo3Var.r(canvas2, rectF2, 3, T19);
            canvas2.restore();
            canvas2.restore();
        } else {
            canvas2 = canvas;
            r10 = 1;
            iArr = iArr2;
        }
        if (eb7Var.w) {
            if (eb7Var.y) {
                eb7Var.o(r10, 1.0f);
                c = 0;
                eb7Var.y = false;
            } else {
                c = 0;
            }
            canvas2.save();
            int i8 = iArr[c];
            int width = eb7Var.X.getWidth();
            eb7Var.X.getHeight();
            canvas2.translate(pl.T1(pl.M(6.0f) + (i8 - (width - va7Var.m())), eb7Var.X.getX(), eb7Var.E), pl.T1(iArr[r10], eb7Var.X.getY(), eb7Var.E));
            if (eb7Var.s && eb7Var.r) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, eb7Var.X.getWidth(), eb7Var.X.getHeight(), (int) (eb7Var.E * 255.0f), 31);
            }
            eb7Var.X.draw(canvas2);
            if (eb7Var.s && eb7Var.r) {
                canvas2.restore();
            }
            canvas2.restore();
        }
        super.dispatchDraw(canvas);
        if (eb7Var.l0 != null) {
            if (eb7Var.J == null) {
                eb7Var.J = new cm(pl.M(24.0f), 23, this, false);
            }
            Rect rect2 = pl.Q;
            rect2.set((int) ((eb7Var.l0.right - pl.M(12.0f)) - pl.M(24.0f)), (int) ((eb7Var.l0.bottom - pl.M(12.0f)) - pl.M(24.0f)), (int) (eb7Var.l0.right - pl.M(12.0f)), (int) (eb7Var.l0.bottom - pl.M(12.0f)));
            RectF rectF3 = pl.P;
            rectF3.set(rect2);
            rectF3.inset(-pl.M(12.0f), -pl.M(6.0f));
            float height2 = rectF3.height() / 2.0f;
            Paint paint2 = this.v0;
            paint2.setColor(503316480);
            paint2.setAlpha((int) (eb7Var.J.e() * 30.0f * eb7Var.E));
            canvas2.drawRoundRect(rectF3, height2, height2, paint2);
            eb7Var.J.setBounds(rect2);
            cm cmVar = eb7Var.J;
            cmVar.w = (int) (eb7Var.E * 255.0f);
            cmVar.draw(canvas2);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        eb7 eb7Var = this.x0;
        if (eb7Var.w) {
            if (view != eb7Var.X) {
                ld2 ld2Var = eb7Var.Q;
                if (view == ld2Var && ld2Var != null && ld2Var.getCurrentPosition() == null) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return super.drawChild(canvas, view, j);
    }
}

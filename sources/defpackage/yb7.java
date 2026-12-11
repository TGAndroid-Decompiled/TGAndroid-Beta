package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
public final class yb7 extends bva {
    public final int[] T;
    public final int[] U;
    public int V;
    public final int[] W;
    public final wo3 a0;
    public final Paint b0;
    public final ewb c0;
    public final dc7 d0;

    public yb7(dc7 dc7Var, Context context, ewb ewbVar) {
        super(context, null);
        this.d0 = dc7Var;
        this.c0 = ewbVar;
        this.T = new int[2];
        this.U = new int[2];
        this.V = 0;
        this.W = new int[2];
        this.a0 = new wo3((byte) 8);
        r63 r63Var = r63.f;
        this.b0 = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        final Canvas canvas2;
        ?? r10;
        int[] iArr;
        char c;
        ub7 ub7Var;
        td2 td2Var;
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
        dc7 dc7Var = this.d0;
        int[] iArr2 = dc7Var.r0;
        Paint paint = dc7Var.T;
        float[] fArr = dc7Var.s0;
        Rect rect = dc7Var.y0;
        zb7 zb7Var = dc7Var.K;
        if (dc7Var.w && (td2Var = dc7Var.Q) != null && td2Var.getCurrentPosition() == null) {
            if (dc7Var.x) {
                az1 az1Var = dc7Var.S;
                if (az1Var != null) {
                    az1Var.setAlpha(0.0f);
                } else {
                    hl4 hl4Var = dc7Var.m0;
                    if (hl4Var != null && !((boolean[]) hl4Var.c)[0]) {
                        uvc uvcVar = (uvc) ((ny) hl4Var.d).d;
                        uvcVar.G3 = true;
                        uvcVar.invalidate();
                    }
                }
                dc7Var.x = false;
            }
            if (dc7Var.Q.getMessageObject() != null && dc7Var.Q.getMessageObject().D == 15) {
                textX = dc7Var.Q.getPhotoImage().L0;
                textY = dc7Var.Q.getPhotoImage().M0;
            } else {
                textX = dc7Var.Q.getTextX();
                textY = dc7Var.Q.getTextY();
            }
            float x = dc7Var.Q.getX() + zb7Var.getX() + textX;
            float y = dc7Var.Q.getY() + zb7Var.getY() + textY;
            float f9 = textX;
            if (dc7Var.Q.getMessageObject() != null) {
                ca7 messageObject = dc7Var.Q.getMessageObject();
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
                            TextPaint[] textPaintArr = jwb.y2;
                            if (z) {
                                textPaint = textPaintArr[0];
                                break;
                            } else {
                                textPaint = textPaintArr[2];
                                break;
                            }
                        case 3:
                            TextPaint[] textPaintArr2 = jwb.y2;
                            if (z) {
                                textPaint = textPaintArr2[1];
                                break;
                            } else {
                                textPaint = textPaintArr2[3];
                                break;
                            }
                        case 4:
                            TextPaint[] textPaintArr3 = jwb.y2;
                            if (z) {
                                textPaint = textPaintArr3[2];
                                break;
                            } else {
                                textPaint = textPaintArr3[4];
                                break;
                            }
                        case 5:
                            TextPaint[] textPaintArr4 = jwb.y2;
                            if (z) {
                                textPaint = textPaintArr4[3];
                                break;
                            } else {
                                textPaint = textPaintArr4[5];
                                break;
                            }
                        case 6:
                            TextPaint[] textPaintArr5 = jwb.y2;
                            if (z) {
                                textPaint = textPaintArr5[4];
                                break;
                            } else {
                                textPaint = textPaintArr5[5];
                                break;
                            }
                        default:
                            textPaint = jwb.y2[5];
                            break;
                    }
                } else {
                    textPaint = jwb.o2;
                }
            } else {
                c2 = 3;
                textPaint = jwb.o2;
            }
            float textSize = textPaint.getTextSize();
            az1 az1Var2 = dc7Var.S;
            if (az1Var2 != null) {
                int[] iArr3 = this.T;
                az1Var2.getLocationOnScreen(iArr3);
                float paddingLeft = dc7Var.S.getPaddingLeft() + iArr3[0];
                int i5 = iArr3[1];
                float textSize2 = dc7Var.S.getTextSize();
                int i6 = iArr3[1];
                float f10 = i6;
                height = dc7Var.S.getMeasuredHeight() + i6;
                float U1 = am.U1(paddingLeft, x, dc7Var.E);
                float U12 = am.U1((dc7Var.S.getPaddingTop() + i5) - dc7Var.S.getScrollY(), y, dc7Var.E);
                float U13 = am.U1(textSize2, textSize, dc7Var.E);
                f = textY;
                f3 = U12;
                f4 = f10;
                f5 = U13;
                f2 = U1;
            } else {
                hl4 hl4Var2 = dc7Var.m0;
                if (hl4Var2 != null) {
                    float[] fArr2 = (float[]) hl4Var2.b;
                    if (((boolean[]) hl4Var2.c)[0] && hl4Var2.a) {
                        f = textY;
                        i = 4;
                    } else {
                        uvc uvcVar2 = (uvc) ((ny) hl4Var2.d).d;
                        uvcVar2.getLocationOnScreen(uvcVar2.I3);
                        int[] iArr4 = uvcVar2.I3;
                        f = textY;
                        fArr2[0] = iArr4[0] + uvcVar2.e3;
                        float f11 = iArr4[1];
                        fArr2[1] = uvcVar2.f3 + f11;
                        RectF rectF = uvcVar2.j0;
                        fArr2[2] = rectF.top + f11;
                        fArr2[c2] = f11 + rectF.bottom;
                        hl4Var2.a = true;
                        i = 4;
                    }
                    System.arraycopy(fArr2, 0, fArr, 0, i);
                    float textSize3 = ((uvc) ((ny) dc7Var.m0.d).d).d.getTextSize();
                    f4 = fArr[2];
                    float f12 = fArr[c2];
                    float U14 = am.U1(fArr[0], x, dc7Var.E);
                    float U15 = am.U1(fArr[1], y, dc7Var.E);
                    height = f12;
                    f2 = U14;
                    f3 = U15;
                    f5 = am.U1(textSize3, textSize, dc7Var.E);
                } else {
                    f = textY;
                    height = getHeight();
                    f2 = x;
                    f3 = y;
                    f4 = 0.0f;
                    f5 = textSize;
                }
            }
            float f13 = dc7Var.E;
            if (dc7Var.v0 != null) {
                f4 = dc7Var.w0;
            }
            float U16 = am.U1(f4, ((1.0f - zb7Var.getScaleY()) * zb7Var.getHeight()) + zb7Var.getY(), dc7Var.E);
            if (zb7Var.canScrollVertically(-1)) {
                f6 = 1.0f;
            } else {
                f6 = 0.0f;
            }
            float U17 = am.U1(0.0f, f6, dc7Var.E);
            if (dc7Var.v0 != null) {
                height = dc7Var.x0;
            }
            float U18 = am.U1(height, zb7Var.getY() + zb7Var.getHeight(), dc7Var.E);
            if (zb7Var.canScrollVertically(1)) {
                f7 = 1.0f;
            } else {
                f7 = 0.0f;
            }
            float U19 = am.U1(0.0f, f7, dc7Var.E);
            iArr = iArr2;
            float f14 = f;
            canvas.saveLayerAlpha(0.0f, U16 + 1.0f, getWidth(), U18 - 1.0f, 255, 31);
            if (dc7Var.S != null) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f13) * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate((-dc7Var.S.getX()) - dc7Var.S.getPaddingLeft(), ((-dc7Var.S.getY()) - dc7Var.S.getPaddingTop()) + dc7Var.S.getScrollY());
                float alpha = dc7Var.S.getAlpha();
                dc7Var.S.setAlpha(1.0f);
                if (dc7Var.E < 0.001f) {
                    if (dc7Var.V != null) {
                        canvas2.save();
                        canvas2.translate(0.0f, dc7Var.S.getY());
                        f8 = alpha;
                        canvas2.saveLayerAlpha(dc7Var.S.getX() + dc7Var.S.getPaddingLeft(), 0.0f, ((dc7Var.S.getX() + dc7Var.S.getPaddingLeft()) + dc7Var.S.getWidth()) - dc7Var.S.getPaddingRight(), dc7Var.S.getHeight(), (int) gp9.e(dc7Var.E, 0.1f, 1.0f, 255.0f), 31);
                        dc7Var.V.a(canvas2);
                        canvas2.restore();
                        canvas2.restore();
                    } else {
                        f8 = alpha;
                        paint.setColor(jwb.w0(jwb.Je, this.c0));
                        paint.setAlpha((int) gp9.e(dc7Var.E, 0.1f, 1.0f, paint.getAlpha()));
                        canvas2.drawRect(dc7Var.S.getPaddingLeft(), dc7Var.S.getY(), ((dc7Var.S.getX() + dc7Var.S.getPaddingLeft()) + dc7Var.S.getWidth()) - dc7Var.S.getPaddingRight(), dc7Var.S.getY() + dc7Var.S.getHeight(), paint);
                    }
                } else {
                    f8 = alpha;
                }
                c cVar = dc7Var.U;
                if (cVar != null) {
                    cVar.a(canvas2, new pkc() {
                        @Override
                        public final Object run() {
                            Canvas canvas3 = canvas2;
                            canvas3.save();
                            dc7 dc7Var2 = yb7.this.d0;
                            canvas3.translate(dc7Var2.S.getX(), dc7Var2.S.getY() - dc7Var2.S.getScrollY());
                            float textSize4 = f5 / dc7Var2.S.getTextSize();
                            canvas3.scale(textSize4, textSize4, dc7Var2.S.getPaddingLeft(), dc7Var2.S.getPaddingTop());
                            dc7Var2.S.draw(canvas3);
                            canvas3.restore();
                            return Boolean.TRUE;
                        }
                    });
                }
                dc7Var.S.setAlpha(f8);
                canvas2.restore();
            } else {
                canvas2 = canvas;
                if (dc7Var.m0 != null) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f13) * 255.0f), 31);
                    canvas2.translate(f2, f3);
                    float textSize4 = f5 / ((uvc) ((ny) dc7Var.m0.d).d).d.getTextSize();
                    canvas2.scale(textSize4, textSize4);
                    hl4 hl4Var3 = dc7Var.m0;
                    if (!((boolean[]) hl4Var3.c)[0]) {
                        uvc uvcVar3 = (uvc) ((ny) hl4Var3.d).d;
                        StaticLayout staticLayout = uvcVar3.Q0;
                        TextPaint textPaint2 = uvcVar3.d;
                        if (staticLayout != null) {
                            int alpha2 = textPaint2.getAlpha();
                            textPaint2.setAlpha(255);
                            uvcVar3.Q0.draw(canvas2);
                            textPaint2.setAlpha(alpha2);
                        }
                    }
                    canvas2.restore();
                }
            }
            r10 = 1;
            dc7Var.Q.getTransitionParams().y0 = true;
            td2 td2Var2 = dc7Var.v0;
            if (td2Var2 == null) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f13 * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate(-f9, -f14);
                float U110 = am.U1(1.0f, zb7Var.getScaleX(), dc7Var.E);
                canvas2.scale(U110, U110, (-dc7Var.Q.getX()) + zb7Var.getWidth(), (-dc7Var.Q.getY()) + zb7Var.getHeight());
                float f15 = f5 / textSize;
                canvas2.scale(f15, f15, f9, f14);
                if (dc7Var.Q.M0()) {
                    canvas2.save();
                    canvas2.translate(0.0f, dc7Var.Q.getPaddingTop());
                    dc7Var.Q.N0(canvas2, true, false);
                    canvas2.restore();
                }
                dc7Var.Q.draw(canvas2);
                canvas2.restore();
            } else {
                int[] iArr5 = this.U;
                td2Var2.getLocationInWindow(iArr5);
                if (dc7Var.v0.getParent() instanceof View) {
                    i2 = (int) ((View) dc7Var.v0.getParent()).getTranslationY();
                } else {
                    i2 = 0;
                }
                int i7 = this.V;
                int[] iArr6 = this.W;
                if (i7 > i2 && iArr6[1] - iArr5[1] > i7) {
                    c3 = 0;
                } else {
                    c3 = 0;
                    iArr6[0] = iArr5[0];
                    iArr6[1] = iArr5[1];
                }
                this.V = i2;
                float U111 = am.U1(dc7Var.Q.getX() + zb7Var.getX(), iArr6[c3], 1.0f - dc7Var.E);
                float U112 = am.U1(dc7Var.Q.getY() + zb7Var.getY(), iArr6[1], 1.0f - dc7Var.E);
                canvas2.save();
                canvas2.translate(U111, U112);
                float U113 = am.U1(1.0f, zb7Var.getScaleX(), dc7Var.E);
                canvas2.scale(U113, U113, (-dc7Var.Q.getX()) + zb7Var.getWidth(), (-dc7Var.Q.getY()) + zb7Var.getHeight());
                dc7Var.Q.getTransitionParams().L1 = 1.0f - dc7Var.E;
                dc7Var.Q.getTransitionParams().h0 = rect.left * dc7Var.E;
                dc7Var.Q.getTransitionParams().k0 = rect.top * dc7Var.E;
                dc7Var.Q.getTransitionParams().i0 = rect.right * dc7Var.E;
                ae2 transitionParams = dc7Var.Q.getTransitionParams();
                float f16 = dc7Var.E;
                transitionParams.j0 = rect.bottom * f16;
                dc7Var.Q.setTimeAlpha(1.0f - f16);
                if (dc7Var.Q.M0()) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, dc7Var.v0.getWidth(), dc7Var.v0.getHeight(), (int) (dc7Var.E * 255.0f), 31);
                    canvas2.translate(0.0f, dc7Var.Q.getPaddingTop());
                    dc7Var.Q.N0(canvas2, true, false);
                    canvas2.restore();
                    canvas2.saveLayerAlpha(0.0f, 0.0f, dc7Var.v0.getWidth(), dc7Var.v0.getHeight(), (int) ((1.0f - dc7Var.E) * 255.0f), 31);
                    canvas2.translate(0.0f, dc7Var.v0.getPaddingTop());
                    dc7Var.v0.N0(canvas2, true, false);
                    canvas2.restore();
                }
                dc7Var.Q.draw(canvas2);
                if (dc7Var.Q.getTransitionParams().x0) {
                    dc7Var.Q.i1(canvas2, 1.0f);
                    dc7Var.Q.B1(1.0f - dc7Var.E, canvas2, true);
                }
                canvas2.restore();
            }
            canvas2.save();
            RectF rectF2 = am.P;
            rectF2.set(0.0f, U16, getWidth(), am.M(14.0f) + U16);
            wo3 wo3Var = this.a0;
            wo3Var.r(canvas2, rectF2, 1, U17);
            rectF2.set(0.0f, U18 - am.M(14.0f), getWidth(), U18);
            wo3Var.r(canvas2, rectF2, 3, U19);
            canvas2.restore();
            canvas2.restore();
        } else {
            canvas2 = canvas;
            r10 = 1;
            iArr = iArr2;
        }
        if (dc7Var.w) {
            if (dc7Var.y) {
                dc7Var.o(r10, 1.0f);
                c = 0;
                dc7Var.y = false;
            } else {
                c = 0;
            }
            canvas2.save();
            int i8 = iArr[c];
            int width = dc7Var.X.getWidth();
            dc7Var.X.getHeight();
            canvas2.translate(am.U1(am.M(6.0f) + (i8 - (width - ub7Var.m())), dc7Var.X.getX(), dc7Var.E), am.U1(iArr[r10], dc7Var.X.getY(), dc7Var.E));
            if (dc7Var.s && dc7Var.r) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, dc7Var.X.getWidth(), dc7Var.X.getHeight(), (int) (dc7Var.E * 255.0f), 31);
            }
            dc7Var.X.draw(canvas2);
            if (dc7Var.s && dc7Var.r) {
                canvas2.restore();
            }
            canvas2.restore();
        }
        super.dispatchDraw(canvas);
        if (dc7Var.l0 != null) {
            if (dc7Var.J == null) {
                dc7Var.J = new nm(am.M(24.0f), 23, this, false);
            }
            Rect rect2 = am.Q;
            rect2.set((int) ((dc7Var.l0.right - am.M(12.0f)) - am.M(24.0f)), (int) ((dc7Var.l0.bottom - am.M(12.0f)) - am.M(24.0f)), (int) (dc7Var.l0.right - am.M(12.0f)), (int) (dc7Var.l0.bottom - am.M(12.0f)));
            RectF rectF3 = am.P;
            rectF3.set(rect2);
            rectF3.inset(-am.M(12.0f), -am.M(6.0f));
            float height2 = rectF3.height() / 2.0f;
            Paint paint2 = this.b0;
            paint2.setColor(503316480);
            paint2.setAlpha((int) (dc7Var.J.e() * 30.0f * dc7Var.E));
            canvas2.drawRoundRect(rectF3, height2, height2, paint2);
            dc7Var.J.setBounds(rect2);
            nm nmVar = dc7Var.J;
            nmVar.w = (int) (dc7Var.E * 255.0f);
            nmVar.draw(canvas2);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        dc7 dc7Var = this.d0;
        if (dc7Var.w) {
            if (view != dc7Var.X) {
                td2 td2Var = dc7Var.Q;
                if (view == td2Var && td2Var != null && td2Var.getCurrentPosition() == null) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return super.drawChild(canvas, view, j);
    }
}

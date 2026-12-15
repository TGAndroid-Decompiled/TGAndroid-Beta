package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
public final class xc7 extends nwa {
    public final int[] U;
    public final int[] V;
    public int W;
    public final int[] a0;
    public final lp3 b0;
    public final Paint c0;
    public final ayb d0;
    public final cd7 e0;

    public xc7(cd7 cd7Var, Context context, ayb aybVar) {
        super(context, null);
        this.e0 = cd7Var;
        this.d0 = aybVar;
        this.U = new int[2];
        this.V = new int[2];
        this.W = 0;
        this.a0 = new int[2];
        this.b0 = new lp3((byte) 8);
        f73 f73Var = f73.f;
        this.c0 = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        final Canvas canvas2;
        ?? r10;
        int[] iArr;
        char c;
        tc7 tc7Var;
        yd2 yd2Var;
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
        cd7 cd7Var = this.e0;
        int[] iArr2 = cd7Var.r0;
        Paint paint = cd7Var.T;
        float[] fArr = cd7Var.s0;
        Rect rect = cd7Var.y0;
        yc7 yc7Var = cd7Var.K;
        if (cd7Var.w && (yd2Var = cd7Var.Q) != null && yd2Var.getCurrentPosition() == null) {
            if (cd7Var.x) {
                az1 az1Var = cd7Var.S;
                if (az1Var != null) {
                    az1Var.setAlpha(0.0f);
                } else {
                    wl4 wl4Var = cd7Var.m0;
                    if (wl4Var != null) {
                        wl4Var.I(true);
                    }
                }
                cd7Var.x = false;
            }
            if (cd7Var.Q.getMessageObject() != null && cd7Var.Q.getMessageObject().D == 15) {
                textX = cd7Var.Q.getPhotoImage().L0;
                textY = cd7Var.Q.getPhotoImage().M0;
            } else {
                textX = cd7Var.Q.getTextX();
                textY = cd7Var.Q.getTextY();
            }
            float x = cd7Var.Q.getX() + yc7Var.getX() + textX;
            float y = cd7Var.Q.getY() + yc7Var.getY() + textY;
            float f9 = textX;
            if (cd7Var.Q.getMessageObject() != null) {
                bb7 messageObject = cd7Var.Q.getMessageObject();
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
                            TextPaint[] textPaintArr = eyb.s2;
                            if (z) {
                                textPaint = textPaintArr[0];
                                break;
                            } else {
                                textPaint = textPaintArr[2];
                                break;
                            }
                        case 3:
                            TextPaint[] textPaintArr2 = eyb.s2;
                            if (z) {
                                textPaint = textPaintArr2[1];
                                break;
                            } else {
                                textPaint = textPaintArr2[3];
                                break;
                            }
                        case 4:
                            TextPaint[] textPaintArr3 = eyb.s2;
                            if (z) {
                                textPaint = textPaintArr3[2];
                                break;
                            } else {
                                textPaint = textPaintArr3[4];
                                break;
                            }
                        case 5:
                            TextPaint[] textPaintArr4 = eyb.s2;
                            if (z) {
                                textPaint = textPaintArr4[3];
                                break;
                            } else {
                                textPaint = textPaintArr4[5];
                                break;
                            }
                        case 6:
                            TextPaint[] textPaintArr5 = eyb.s2;
                            if (z) {
                                textPaint = textPaintArr5[4];
                                break;
                            } else {
                                textPaint = textPaintArr5[5];
                                break;
                            }
                        default:
                            textPaint = eyb.s2[5];
                            break;
                    }
                } else {
                    textPaint = eyb.i2;
                }
            } else {
                c2 = 3;
                textPaint = eyb.i2;
            }
            float textSize = textPaint.getTextSize();
            az1 az1Var2 = cd7Var.S;
            if (az1Var2 != null) {
                int[] iArr3 = this.U;
                az1Var2.getLocationOnScreen(iArr3);
                float paddingLeft = cd7Var.S.getPaddingLeft() + iArr3[0];
                int i5 = iArr3[1];
                float textSize2 = cd7Var.S.getTextSize();
                int i6 = iArr3[1];
                float f10 = i6;
                height = cd7Var.S.getMeasuredHeight() + i6;
                float U1 = bm.U1(paddingLeft, x, cd7Var.E);
                float U12 = bm.U1((cd7Var.S.getPaddingTop() + i5) - cd7Var.S.getScrollY(), y, cd7Var.E);
                float U13 = bm.U1(textSize2, textSize, cd7Var.E);
                f = textY;
                f3 = U12;
                f4 = f10;
                f5 = U13;
                f2 = U1;
            } else {
                wl4 wl4Var2 = cd7Var.m0;
                if (wl4Var2 != null) {
                    float[] fArr2 = (float[]) wl4Var2.b;
                    if (((boolean[]) wl4Var2.c)[0] && wl4Var2.a) {
                        f = textY;
                        i = 4;
                    } else {
                        yxc yxcVar = (yxc) ((oy) wl4Var2.d).d;
                        yxcVar.getLocationOnScreen(yxcVar.M3);
                        int[] iArr4 = yxcVar.M3;
                        f = textY;
                        fArr2[0] = iArr4[0] + yxcVar.i3;
                        float f11 = iArr4[1];
                        fArr2[1] = yxcVar.j3 + f11;
                        RectF rectF = yxcVar.i0;
                        fArr2[2] = rectF.top + f11;
                        fArr2[c2] = f11 + rectF.bottom;
                        wl4Var2.a = true;
                        i = 4;
                    }
                    System.arraycopy(fArr2, 0, fArr, 0, i);
                    float textSize3 = ((yxc) ((oy) cd7Var.m0.d).d).d.getTextSize();
                    f4 = fArr[2];
                    float f12 = fArr[c2];
                    float U14 = bm.U1(fArr[0], x, cd7Var.E);
                    float U15 = bm.U1(fArr[1], y, cd7Var.E);
                    height = f12;
                    f2 = U14;
                    f3 = U15;
                    f5 = bm.U1(textSize3, textSize, cd7Var.E);
                } else {
                    f = textY;
                    height = getHeight();
                    f2 = x;
                    f3 = y;
                    f4 = 0.0f;
                    f5 = textSize;
                }
            }
            float f13 = cd7Var.E;
            if (cd7Var.v0 != null) {
                f4 = cd7Var.w0;
            }
            float U16 = bm.U1(f4, ((1.0f - yc7Var.getScaleY()) * yc7Var.getHeight()) + yc7Var.getY(), cd7Var.E);
            if (yc7Var.canScrollVertically(-1)) {
                f6 = 1.0f;
            } else {
                f6 = 0.0f;
            }
            float U17 = bm.U1(0.0f, f6, cd7Var.E);
            if (cd7Var.v0 != null) {
                height = cd7Var.x0;
            }
            float U18 = bm.U1(height, yc7Var.getY() + yc7Var.getHeight(), cd7Var.E);
            if (yc7Var.canScrollVertically(1)) {
                f7 = 1.0f;
            } else {
                f7 = 0.0f;
            }
            float U19 = bm.U1(0.0f, f7, cd7Var.E);
            iArr = iArr2;
            float f14 = f;
            canvas.saveLayerAlpha(0.0f, U16 + 1.0f, getWidth(), U18 - 1.0f, 255, 31);
            if (cd7Var.S != null) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f13) * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate((-cd7Var.S.getX()) - cd7Var.S.getPaddingLeft(), ((-cd7Var.S.getY()) - cd7Var.S.getPaddingTop()) + cd7Var.S.getScrollY());
                float alpha = cd7Var.S.getAlpha();
                cd7Var.S.setAlpha(1.0f);
                if (cd7Var.E < 0.001f) {
                    if (cd7Var.V != null) {
                        canvas2.save();
                        canvas2.translate(0.0f, cd7Var.S.getY());
                        f8 = alpha;
                        canvas2.saveLayerAlpha(cd7Var.S.getX() + cd7Var.S.getPaddingLeft(), 0.0f, ((cd7Var.S.getX() + cd7Var.S.getPaddingLeft()) + cd7Var.S.getWidth()) - cd7Var.S.getPaddingRight(), cd7Var.S.getHeight(), (int) qs9.e(cd7Var.E, 0.1f, 1.0f, 255.0f), 31);
                        cd7Var.V.a(canvas2);
                        canvas2.restore();
                        canvas2.restore();
                    } else {
                        f8 = alpha;
                        paint.setColor(eyb.u0(eyb.De, this.d0));
                        paint.setAlpha((int) qs9.e(cd7Var.E, 0.1f, 1.0f, paint.getAlpha()));
                        canvas2.drawRect(cd7Var.S.getPaddingLeft(), cd7Var.S.getY(), ((cd7Var.S.getX() + cd7Var.S.getPaddingLeft()) + cd7Var.S.getWidth()) - cd7Var.S.getPaddingRight(), cd7Var.S.getY() + cd7Var.S.getHeight(), paint);
                    }
                } else {
                    f8 = alpha;
                }
                c cVar = cd7Var.U;
                if (cVar != null) {
                    cVar.a(canvas2, new rmc() {
                        @Override
                        public final Object run() {
                            Canvas canvas3 = canvas2;
                            canvas3.save();
                            cd7 cd7Var2 = xc7.this.e0;
                            canvas3.translate(cd7Var2.S.getX(), cd7Var2.S.getY() - cd7Var2.S.getScrollY());
                            float textSize4 = f5 / cd7Var2.S.getTextSize();
                            canvas3.scale(textSize4, textSize4, cd7Var2.S.getPaddingLeft(), cd7Var2.S.getPaddingTop());
                            cd7Var2.S.draw(canvas3);
                            canvas3.restore();
                            return Boolean.TRUE;
                        }
                    });
                }
                cd7Var.S.setAlpha(f8);
                canvas2.restore();
            } else {
                canvas2 = canvas;
                if (cd7Var.m0 != null) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f13) * 255.0f), 31);
                    canvas2.translate(f2, f3);
                    float textSize4 = f5 / ((yxc) ((oy) cd7Var.m0.d).d).d.getTextSize();
                    canvas2.scale(textSize4, textSize4);
                    wl4 wl4Var3 = cd7Var.m0;
                    if (!((boolean[]) wl4Var3.c)[0]) {
                        yxc yxcVar2 = (yxc) ((oy) wl4Var3.d).d;
                        StaticLayout staticLayout = yxcVar2.P0;
                        TextPaint textPaint2 = yxcVar2.d;
                        if (staticLayout != null) {
                            int alpha2 = textPaint2.getAlpha();
                            textPaint2.setAlpha(255);
                            yxcVar2.P0.draw(canvas2);
                            textPaint2.setAlpha(alpha2);
                        }
                    }
                    canvas2.restore();
                }
            }
            r10 = 1;
            cd7Var.Q.getTransitionParams().y0 = true;
            yd2 yd2Var2 = cd7Var.v0;
            if (yd2Var2 == null) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f13 * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate(-f9, -f14);
                float U110 = bm.U1(1.0f, yc7Var.getScaleX(), cd7Var.E);
                canvas2.scale(U110, U110, (-cd7Var.Q.getX()) + yc7Var.getWidth(), (-cd7Var.Q.getY()) + yc7Var.getHeight());
                float f15 = f5 / textSize;
                canvas2.scale(f15, f15, f9, f14);
                if (cd7Var.Q.K0()) {
                    canvas2.save();
                    canvas2.translate(0.0f, cd7Var.Q.getPaddingTop());
                    cd7Var.Q.L0(canvas2, true, false);
                    canvas2.restore();
                }
                cd7Var.Q.draw(canvas2);
                canvas2.restore();
            } else {
                int[] iArr5 = this.V;
                yd2Var2.getLocationInWindow(iArr5);
                if (cd7Var.v0.getParent() instanceof View) {
                    i2 = (int) ((View) cd7Var.v0.getParent()).getTranslationY();
                } else {
                    i2 = 0;
                }
                int i7 = this.W;
                int[] iArr6 = this.a0;
                if (i7 > i2 && iArr6[1] - iArr5[1] > i7) {
                    c3 = 0;
                } else {
                    c3 = 0;
                    iArr6[0] = iArr5[0];
                    iArr6[1] = iArr5[1];
                }
                this.W = i2;
                float U111 = bm.U1(cd7Var.Q.getX() + yc7Var.getX(), iArr6[c3], 1.0f - cd7Var.E);
                float U112 = bm.U1(cd7Var.Q.getY() + yc7Var.getY(), iArr6[1], 1.0f - cd7Var.E);
                canvas2.save();
                canvas2.translate(U111, U112);
                float U113 = bm.U1(1.0f, yc7Var.getScaleX(), cd7Var.E);
                canvas2.scale(U113, U113, (-cd7Var.Q.getX()) + yc7Var.getWidth(), (-cd7Var.Q.getY()) + yc7Var.getHeight());
                cd7Var.Q.getTransitionParams().L1 = 1.0f - cd7Var.E;
                cd7Var.Q.getTransitionParams().h0 = rect.left * cd7Var.E;
                cd7Var.Q.getTransitionParams().k0 = rect.top * cd7Var.E;
                cd7Var.Q.getTransitionParams().i0 = rect.right * cd7Var.E;
                fe2 transitionParams = cd7Var.Q.getTransitionParams();
                float f16 = cd7Var.E;
                transitionParams.j0 = rect.bottom * f16;
                cd7Var.Q.setTimeAlpha(1.0f - f16);
                if (cd7Var.Q.K0()) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, cd7Var.v0.getWidth(), cd7Var.v0.getHeight(), (int) (cd7Var.E * 255.0f), 31);
                    canvas2.translate(0.0f, cd7Var.Q.getPaddingTop());
                    cd7Var.Q.L0(canvas2, true, false);
                    canvas2.restore();
                    canvas2.saveLayerAlpha(0.0f, 0.0f, cd7Var.v0.getWidth(), cd7Var.v0.getHeight(), (int) ((1.0f - cd7Var.E) * 255.0f), 31);
                    canvas2.translate(0.0f, cd7Var.v0.getPaddingTop());
                    cd7Var.v0.L0(canvas2, true, false);
                    canvas2.restore();
                }
                cd7Var.Q.draw(canvas2);
                if (cd7Var.Q.getTransitionParams().x0) {
                    cd7Var.Q.g1(canvas2, 1.0f);
                    cd7Var.Q.y1(1.0f - cd7Var.E, canvas2, true);
                }
                canvas2.restore();
            }
            canvas2.save();
            RectF rectF2 = bm.P;
            rectF2.set(0.0f, U16, getWidth(), bm.M(14.0f) + U16);
            lp3 lp3Var = this.b0;
            lp3Var.q(canvas2, rectF2, 1, U17);
            rectF2.set(0.0f, U18 - bm.M(14.0f), getWidth(), U18);
            lp3Var.q(canvas2, rectF2, 3, U19);
            canvas2.restore();
            canvas2.restore();
        } else {
            canvas2 = canvas;
            r10 = 1;
            iArr = iArr2;
        }
        if (cd7Var.w) {
            if (cd7Var.y) {
                cd7Var.o(r10, 1.0f);
                c = 0;
                cd7Var.y = false;
            } else {
                c = 0;
            }
            canvas2.save();
            int i8 = iArr[c];
            int width = cd7Var.X.getWidth();
            cd7Var.X.getHeight();
            canvas2.translate(bm.U1(bm.M(6.0f) + (i8 - (width - tc7Var.m())), cd7Var.X.getX(), cd7Var.E), bm.U1(iArr[r10], cd7Var.X.getY(), cd7Var.E));
            if (cd7Var.s && cd7Var.r) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, cd7Var.X.getWidth(), cd7Var.X.getHeight(), (int) (cd7Var.E * 255.0f), 31);
            }
            cd7Var.X.draw(canvas2);
            if (cd7Var.s && cd7Var.r) {
                canvas2.restore();
            }
            canvas2.restore();
        }
        super.dispatchDraw(canvas);
        if (cd7Var.l0 != null) {
            if (cd7Var.J == null) {
                cd7Var.J = new om(bm.M(24.0f), 23, this, false);
            }
            Rect rect2 = bm.Q;
            rect2.set((int) ((cd7Var.l0.right - bm.M(12.0f)) - bm.M(24.0f)), (int) ((cd7Var.l0.bottom - bm.M(12.0f)) - bm.M(24.0f)), (int) (cd7Var.l0.right - bm.M(12.0f)), (int) (cd7Var.l0.bottom - bm.M(12.0f)));
            RectF rectF3 = bm.P;
            rectF3.set(rect2);
            rectF3.inset(-bm.M(12.0f), -bm.M(6.0f));
            float height2 = rectF3.height() / 2.0f;
            Paint paint2 = this.c0;
            paint2.setColor(503316480);
            paint2.setAlpha((int) (cd7Var.J.e() * 30.0f * cd7Var.E));
            canvas2.drawRoundRect(rectF3, height2, height2, paint2);
            cd7Var.J.setBounds(rect2);
            om omVar = cd7Var.J;
            omVar.w = (int) (cd7Var.E * 255.0f);
            omVar.draw(canvas2);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        cd7 cd7Var = this.e0;
        if (cd7Var.w) {
            if (view != cd7Var.X) {
                yd2 yd2Var = cd7Var.Q;
                if (view == yd2Var && yd2Var != null && yd2Var.getCurrentPosition() == null) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return super.drawChild(canvas, view, j);
    }
}

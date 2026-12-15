package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
public final class zc7 extends pwa {
    public final int[] U;
    public final int[] V;
    public int W;
    public final int[] a0;
    public final lp3 b0;
    public final Paint c0;
    public final cyb d0;
    public final ed7 e0;

    public zc7(ed7 ed7Var, Context context, cyb cybVar) {
        super(context, null);
        this.e0 = ed7Var;
        this.d0 = cybVar;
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
        vc7 vc7Var;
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
        ed7 ed7Var = this.e0;
        int[] iArr2 = ed7Var.r0;
        Paint paint = ed7Var.T;
        float[] fArr = ed7Var.s0;
        Rect rect = ed7Var.y0;
        ad7 ad7Var = ed7Var.K;
        if (ed7Var.w && (yd2Var = ed7Var.Q) != null && yd2Var.getCurrentPosition() == null) {
            if (ed7Var.x) {
                az1 az1Var = ed7Var.S;
                if (az1Var != null) {
                    az1Var.setAlpha(0.0f);
                } else {
                    wl4 wl4Var = ed7Var.m0;
                    if (wl4Var != null) {
                        wl4Var.I(true);
                    }
                }
                ed7Var.x = false;
            }
            if (ed7Var.Q.getMessageObject() != null && ed7Var.Q.getMessageObject().D == 15) {
                textX = ed7Var.Q.getPhotoImage().L0;
                textY = ed7Var.Q.getPhotoImage().M0;
            } else {
                textX = ed7Var.Q.getTextX();
                textY = ed7Var.Q.getTextY();
            }
            float x = ed7Var.Q.getX() + ad7Var.getX() + textX;
            float y = ed7Var.Q.getY() + ad7Var.getY() + textY;
            float f9 = textX;
            if (ed7Var.Q.getMessageObject() != null) {
                db7 messageObject = ed7Var.Q.getMessageObject();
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
                            TextPaint[] textPaintArr = gyb.s2;
                            if (z) {
                                textPaint = textPaintArr[0];
                                break;
                            } else {
                                textPaint = textPaintArr[2];
                                break;
                            }
                        case 3:
                            TextPaint[] textPaintArr2 = gyb.s2;
                            if (z) {
                                textPaint = textPaintArr2[1];
                                break;
                            } else {
                                textPaint = textPaintArr2[3];
                                break;
                            }
                        case 4:
                            TextPaint[] textPaintArr3 = gyb.s2;
                            if (z) {
                                textPaint = textPaintArr3[2];
                                break;
                            } else {
                                textPaint = textPaintArr3[4];
                                break;
                            }
                        case 5:
                            TextPaint[] textPaintArr4 = gyb.s2;
                            if (z) {
                                textPaint = textPaintArr4[3];
                                break;
                            } else {
                                textPaint = textPaintArr4[5];
                                break;
                            }
                        case 6:
                            TextPaint[] textPaintArr5 = gyb.s2;
                            if (z) {
                                textPaint = textPaintArr5[4];
                                break;
                            } else {
                                textPaint = textPaintArr5[5];
                                break;
                            }
                        default:
                            textPaint = gyb.s2[5];
                            break;
                    }
                } else {
                    textPaint = gyb.i2;
                }
            } else {
                c2 = 3;
                textPaint = gyb.i2;
            }
            float textSize = textPaint.getTextSize();
            az1 az1Var2 = ed7Var.S;
            if (az1Var2 != null) {
                int[] iArr3 = this.U;
                az1Var2.getLocationOnScreen(iArr3);
                float paddingLeft = ed7Var.S.getPaddingLeft() + iArr3[0];
                int i5 = iArr3[1];
                float textSize2 = ed7Var.S.getTextSize();
                int i6 = iArr3[1];
                float f10 = i6;
                height = ed7Var.S.getMeasuredHeight() + i6;
                float U1 = bm.U1(paddingLeft, x, ed7Var.E);
                float U12 = bm.U1((ed7Var.S.getPaddingTop() + i5) - ed7Var.S.getScrollY(), y, ed7Var.E);
                float U13 = bm.U1(textSize2, textSize, ed7Var.E);
                f = textY;
                f3 = U12;
                f4 = f10;
                f5 = U13;
                f2 = U1;
            } else {
                wl4 wl4Var2 = ed7Var.m0;
                if (wl4Var2 != null) {
                    float[] fArr2 = (float[]) wl4Var2.b;
                    if (((boolean[]) wl4Var2.c)[0] && wl4Var2.a) {
                        f = textY;
                        i = 4;
                    } else {
                        ayc aycVar = (ayc) ((oy) wl4Var2.d).d;
                        aycVar.getLocationOnScreen(aycVar.M3);
                        int[] iArr4 = aycVar.M3;
                        f = textY;
                        fArr2[0] = iArr4[0] + aycVar.i3;
                        float f11 = iArr4[1];
                        fArr2[1] = aycVar.j3 + f11;
                        RectF rectF = aycVar.i0;
                        fArr2[2] = rectF.top + f11;
                        fArr2[c2] = f11 + rectF.bottom;
                        wl4Var2.a = true;
                        i = 4;
                    }
                    System.arraycopy(fArr2, 0, fArr, 0, i);
                    float textSize3 = ((ayc) ((oy) ed7Var.m0.d).d).d.getTextSize();
                    f4 = fArr[2];
                    float f12 = fArr[c2];
                    float U14 = bm.U1(fArr[0], x, ed7Var.E);
                    float U15 = bm.U1(fArr[1], y, ed7Var.E);
                    height = f12;
                    f2 = U14;
                    f3 = U15;
                    f5 = bm.U1(textSize3, textSize, ed7Var.E);
                } else {
                    f = textY;
                    height = getHeight();
                    f2 = x;
                    f3 = y;
                    f4 = 0.0f;
                    f5 = textSize;
                }
            }
            float f13 = ed7Var.E;
            if (ed7Var.v0 != null) {
                f4 = ed7Var.w0;
            }
            float U16 = bm.U1(f4, ((1.0f - ad7Var.getScaleY()) * ad7Var.getHeight()) + ad7Var.getY(), ed7Var.E);
            if (ad7Var.canScrollVertically(-1)) {
                f6 = 1.0f;
            } else {
                f6 = 0.0f;
            }
            float U17 = bm.U1(0.0f, f6, ed7Var.E);
            if (ed7Var.v0 != null) {
                height = ed7Var.x0;
            }
            float U18 = bm.U1(height, ad7Var.getY() + ad7Var.getHeight(), ed7Var.E);
            if (ad7Var.canScrollVertically(1)) {
                f7 = 1.0f;
            } else {
                f7 = 0.0f;
            }
            float U19 = bm.U1(0.0f, f7, ed7Var.E);
            iArr = iArr2;
            float f14 = f;
            canvas.saveLayerAlpha(0.0f, U16 + 1.0f, getWidth(), U18 - 1.0f, 255, 31);
            if (ed7Var.S != null) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f13) * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate((-ed7Var.S.getX()) - ed7Var.S.getPaddingLeft(), ((-ed7Var.S.getY()) - ed7Var.S.getPaddingTop()) + ed7Var.S.getScrollY());
                float alpha = ed7Var.S.getAlpha();
                ed7Var.S.setAlpha(1.0f);
                if (ed7Var.E < 0.001f) {
                    if (ed7Var.V != null) {
                        canvas2.save();
                        canvas2.translate(0.0f, ed7Var.S.getY());
                        f8 = alpha;
                        canvas2.saveLayerAlpha(ed7Var.S.getX() + ed7Var.S.getPaddingLeft(), 0.0f, ((ed7Var.S.getX() + ed7Var.S.getPaddingLeft()) + ed7Var.S.getWidth()) - ed7Var.S.getPaddingRight(), ed7Var.S.getHeight(), (int) ss9.e(ed7Var.E, 0.1f, 1.0f, 255.0f), 31);
                        ed7Var.V.a(canvas2);
                        canvas2.restore();
                        canvas2.restore();
                    } else {
                        f8 = alpha;
                        paint.setColor(gyb.u0(gyb.De, this.d0));
                        paint.setAlpha((int) ss9.e(ed7Var.E, 0.1f, 1.0f, paint.getAlpha()));
                        canvas2.drawRect(ed7Var.S.getPaddingLeft(), ed7Var.S.getY(), ((ed7Var.S.getX() + ed7Var.S.getPaddingLeft()) + ed7Var.S.getWidth()) - ed7Var.S.getPaddingRight(), ed7Var.S.getY() + ed7Var.S.getHeight(), paint);
                    }
                } else {
                    f8 = alpha;
                }
                c cVar = ed7Var.U;
                if (cVar != null) {
                    cVar.a(canvas2, new umc() {
                        @Override
                        public final Object run() {
                            Canvas canvas3 = canvas2;
                            canvas3.save();
                            ed7 ed7Var2 = zc7.this.e0;
                            canvas3.translate(ed7Var2.S.getX(), ed7Var2.S.getY() - ed7Var2.S.getScrollY());
                            float textSize4 = f5 / ed7Var2.S.getTextSize();
                            canvas3.scale(textSize4, textSize4, ed7Var2.S.getPaddingLeft(), ed7Var2.S.getPaddingTop());
                            ed7Var2.S.draw(canvas3);
                            canvas3.restore();
                            return Boolean.TRUE;
                        }
                    });
                }
                ed7Var.S.setAlpha(f8);
                canvas2.restore();
            } else {
                canvas2 = canvas;
                if (ed7Var.m0 != null) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f13) * 255.0f), 31);
                    canvas2.translate(f2, f3);
                    float textSize4 = f5 / ((ayc) ((oy) ed7Var.m0.d).d).d.getTextSize();
                    canvas2.scale(textSize4, textSize4);
                    wl4 wl4Var3 = ed7Var.m0;
                    if (!((boolean[]) wl4Var3.c)[0]) {
                        ayc aycVar2 = (ayc) ((oy) wl4Var3.d).d;
                        StaticLayout staticLayout = aycVar2.P0;
                        TextPaint textPaint2 = aycVar2.d;
                        if (staticLayout != null) {
                            int alpha2 = textPaint2.getAlpha();
                            textPaint2.setAlpha(255);
                            aycVar2.P0.draw(canvas2);
                            textPaint2.setAlpha(alpha2);
                        }
                    }
                    canvas2.restore();
                }
            }
            r10 = 1;
            ed7Var.Q.getTransitionParams().y0 = true;
            yd2 yd2Var2 = ed7Var.v0;
            if (yd2Var2 == null) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f13 * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate(-f9, -f14);
                float U110 = bm.U1(1.0f, ad7Var.getScaleX(), ed7Var.E);
                canvas2.scale(U110, U110, (-ed7Var.Q.getX()) + ad7Var.getWidth(), (-ed7Var.Q.getY()) + ad7Var.getHeight());
                float f15 = f5 / textSize;
                canvas2.scale(f15, f15, f9, f14);
                if (ed7Var.Q.K0()) {
                    canvas2.save();
                    canvas2.translate(0.0f, ed7Var.Q.getPaddingTop());
                    ed7Var.Q.L0(canvas2, true, false);
                    canvas2.restore();
                }
                ed7Var.Q.draw(canvas2);
                canvas2.restore();
            } else {
                int[] iArr5 = this.V;
                yd2Var2.getLocationInWindow(iArr5);
                if (ed7Var.v0.getParent() instanceof View) {
                    i2 = (int) ((View) ed7Var.v0.getParent()).getTranslationY();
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
                float U111 = bm.U1(ed7Var.Q.getX() + ad7Var.getX(), iArr6[c3], 1.0f - ed7Var.E);
                float U112 = bm.U1(ed7Var.Q.getY() + ad7Var.getY(), iArr6[1], 1.0f - ed7Var.E);
                canvas2.save();
                canvas2.translate(U111, U112);
                float U113 = bm.U1(1.0f, ad7Var.getScaleX(), ed7Var.E);
                canvas2.scale(U113, U113, (-ed7Var.Q.getX()) + ad7Var.getWidth(), (-ed7Var.Q.getY()) + ad7Var.getHeight());
                ed7Var.Q.getTransitionParams().L1 = 1.0f - ed7Var.E;
                ed7Var.Q.getTransitionParams().h0 = rect.left * ed7Var.E;
                ed7Var.Q.getTransitionParams().k0 = rect.top * ed7Var.E;
                ed7Var.Q.getTransitionParams().i0 = rect.right * ed7Var.E;
                fe2 transitionParams = ed7Var.Q.getTransitionParams();
                float f16 = ed7Var.E;
                transitionParams.j0 = rect.bottom * f16;
                ed7Var.Q.setTimeAlpha(1.0f - f16);
                if (ed7Var.Q.K0()) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, ed7Var.v0.getWidth(), ed7Var.v0.getHeight(), (int) (ed7Var.E * 255.0f), 31);
                    canvas2.translate(0.0f, ed7Var.Q.getPaddingTop());
                    ed7Var.Q.L0(canvas2, true, false);
                    canvas2.restore();
                    canvas2.saveLayerAlpha(0.0f, 0.0f, ed7Var.v0.getWidth(), ed7Var.v0.getHeight(), (int) ((1.0f - ed7Var.E) * 255.0f), 31);
                    canvas2.translate(0.0f, ed7Var.v0.getPaddingTop());
                    ed7Var.v0.L0(canvas2, true, false);
                    canvas2.restore();
                }
                ed7Var.Q.draw(canvas2);
                if (ed7Var.Q.getTransitionParams().x0) {
                    ed7Var.Q.g1(canvas2, 1.0f);
                    ed7Var.Q.y1(1.0f - ed7Var.E, canvas2, true);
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
        if (ed7Var.w) {
            if (ed7Var.y) {
                ed7Var.o(r10, 1.0f);
                c = 0;
                ed7Var.y = false;
            } else {
                c = 0;
            }
            canvas2.save();
            int i8 = iArr[c];
            int width = ed7Var.X.getWidth();
            ed7Var.X.getHeight();
            canvas2.translate(bm.U1(bm.M(6.0f) + (i8 - (width - vc7Var.m())), ed7Var.X.getX(), ed7Var.E), bm.U1(iArr[r10], ed7Var.X.getY(), ed7Var.E));
            if (ed7Var.s && ed7Var.r) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, ed7Var.X.getWidth(), ed7Var.X.getHeight(), (int) (ed7Var.E * 255.0f), 31);
            }
            ed7Var.X.draw(canvas2);
            if (ed7Var.s && ed7Var.r) {
                canvas2.restore();
            }
            canvas2.restore();
        }
        super.dispatchDraw(canvas);
        if (ed7Var.l0 != null) {
            if (ed7Var.J == null) {
                ed7Var.J = new om(bm.M(24.0f), 23, this, false);
            }
            Rect rect2 = bm.Q;
            rect2.set((int) ((ed7Var.l0.right - bm.M(12.0f)) - bm.M(24.0f)), (int) ((ed7Var.l0.bottom - bm.M(12.0f)) - bm.M(24.0f)), (int) (ed7Var.l0.right - bm.M(12.0f)), (int) (ed7Var.l0.bottom - bm.M(12.0f)));
            RectF rectF3 = bm.P;
            rectF3.set(rect2);
            rectF3.inset(-bm.M(12.0f), -bm.M(6.0f));
            float height2 = rectF3.height() / 2.0f;
            Paint paint2 = this.c0;
            paint2.setColor(503316480);
            paint2.setAlpha((int) (ed7Var.J.e() * 30.0f * ed7Var.E));
            canvas2.drawRoundRect(rectF3, height2, height2, paint2);
            ed7Var.J.setBounds(rect2);
            om omVar = ed7Var.J;
            omVar.w = (int) (ed7Var.E * 255.0f);
            omVar.draw(canvas2);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ed7 ed7Var = this.e0;
        if (ed7Var.w) {
            if (view != ed7Var.X) {
                yd2 yd2Var = ed7Var.Q;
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

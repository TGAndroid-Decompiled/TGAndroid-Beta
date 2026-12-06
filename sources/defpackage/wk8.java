package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.TextureView;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class wk8 extends FrameLayout {
    public final FrameLayout a;
    public final TextureView b;
    public final ay c;
    public final gf0 d;
    private Path e;
    public final xk8 f;

    public wk8(xk8 xk8Var, Context context) {
        super(context);
        this.f = xk8Var;
        this.e = new Path();
        new Paint(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        frameLayout.setOutlineProvider(new mj((byte) 10));
        frameLayout.setClipToOutline(true);
        gf0 gf0Var = new gf0(context);
        this.d = gf0Var;
        frameLayout.addView(gf0Var);
        frameLayout.setWillNotDraw(false);
        ay ayVar = new ay(context);
        this.c = ayVar;
        ayVar.setBackgroundColor(0);
        frameLayout.addView(ayVar, n0f.e(-1, -1, 17));
        TextureView textureView = new TextureView(context);
        this.b = textureView;
        textureView.setOpaque(false);
        ayVar.addView(textureView, n0f.c(-1.0f, -1));
        addView(frameLayout, n0f.c(-2.0f, -2));
        setWillNotDraw(false);
    }

    public final void a(Canvas canvas) {
        float f;
        float f2;
        Path path;
        Path path2;
        Path path3;
        xk8 xk8Var = this.f;
        float[] fArr = xk8Var.m;
        axa axaVar = xk8Var.j;
        if (xk8Var.n && xk8Var.e != null && xk8Var.a != null) {
            xk8Var.i();
            float left = xk8Var.o - getLeft();
            float top = xk8Var.p - getTop();
            canvas.save();
            float f3 = xk8Var.O;
            float f4 = xk8Var.A;
            float f5 = ((f3 * f4) + 1.0f) - f4;
            canvas.scale(f5, f5, xk8Var.s + left, xk8Var.t + top);
            float f6 = xk8Var.J;
            float f7 = xk8Var.A;
            canvas.translate((f6 * f7) + left, (xk8Var.K * f7) + top);
            ImageReceiver imageReceiver = xk8Var.g;
            if (imageReceiver != null && imageReceiver.E()) {
                float f8 = xk8Var.B;
                if (f8 != 1.0f) {
                    float f9 = f8 + 0.10666667f;
                    xk8Var.B = f9;
                    if (f9 > 1.0f) {
                        xk8Var.B = 1.0f;
                    } else {
                        xk8Var.f();
                    }
                }
                xk8Var.g.setAlpha(xk8Var.B);
            }
            float f10 = xk8Var.u;
            float f11 = xk8Var.v;
            float f12 = xk8Var.w;
            float f13 = xk8Var.y;
            if (f12 == f13 && xk8Var.x == xk8Var.z) {
                f2 = 1.0f;
            } else {
                if (f5 < 1.0f) {
                    f = 0.0f;
                } else if (f5 < 1.4f) {
                    f = (f5 - 1.0f) / 0.4f;
                } else {
                    f = 1.0f;
                }
                float f14 = xk8Var.z;
                f2 = 1.0f;
                float f15 = xk8Var.x;
                float f16 = ((f14 - f15) / 2.0f) * f;
                f10 -= f16;
                float f17 = ((f13 - f12) / 2.0f) * f;
                f11 -= f17;
                ImageReceiver imageReceiver2 = xk8Var.f;
                if (imageReceiver2 != null) {
                    imageReceiver2.i0(f10, f11, (f16 * 2.0f) + f15, (f17 * 2.0f) + f12);
                }
            }
            if (!xk8Var.R) {
                ImageReceiver imageReceiver3 = xk8Var.f;
                if (imageReceiver3 != null) {
                    if (xk8Var.B != f2) {
                        if (imageReceiver3.y() != null || xk8Var.f.m() != null || xk8Var.g.y() != null || xk8Var.g.m() != null) {
                            invalidate();
                        }
                        xk8Var.f.h(canvas, null);
                        ImageReceiver imageReceiver4 = xk8Var.g;
                        ImageReceiver imageReceiver5 = xk8Var.f;
                        imageReceiver4.i0(imageReceiver5.L0, imageReceiver5.M0, imageReceiver5.N0, imageReceiver5.O0);
                        xk8Var.g.h(canvas, null);
                    } else {
                        xk8Var.g.i0(imageReceiver3.L0, imageReceiver3.M0, imageReceiver3.N0, imageReceiver3.O0);
                        xk8Var.g.h(canvas, null);
                        if (xk8Var.g.y() != null || xk8Var.g.m() != null) {
                            invalidate();
                        }
                    }
                }
            } else {
                float f18 = xk8Var.s - xk8Var.u;
                FrameLayout frameLayout = this.a;
                frameLayout.setPivotX(f18);
                frameLayout.setPivotY(xk8Var.t - xk8Var.v);
                frameLayout.setScaleY(f5);
                frameLayout.setScaleX(f5);
                frameLayout.setTranslationX((xk8Var.J * f5 * xk8Var.A) + f10 + left);
                frameLayout.setTranslationY((xk8Var.K * f5 * xk8Var.A) + f11 + top);
            }
            if (xk8Var.i) {
                xk8Var.h.setAlpha(xk8Var.f.getAlpha());
                xk8Var.h.s0(xk8Var.f.z());
                ImageReceiver imageReceiver6 = xk8Var.h;
                ImageReceiver imageReceiver7 = xk8Var.f;
                imageReceiver6.i0(imageReceiver7.L0, imageReceiver7.M0, imageReceiver7.N0, imageReceiver7.O0);
                xk8Var.h.h(canvas, null);
                int[] z = xk8Var.f.z();
                float f19 = z[0];
                fArr[1] = f19;
                fArr[0] = f19;
                float f20 = z[1];
                fArr[3] = f20;
                fArr[2] = f20;
                float f21 = z[2];
                fArr[5] = f21;
                fArr[4] = f21;
                float f22 = z[3];
                fArr[7] = f22;
                fArr[6] = f22;
                RectF rectF = ul.P;
                ImageReceiver imageReceiver8 = xk8Var.f;
                rectF.set(imageReceiver8.L0, imageReceiver8.M0, imageReceiver8.w(), xk8Var.f.x());
                path = xk8Var.l;
                path.rewind();
                path2 = xk8Var.l;
                path2.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.save();
                path3 = xk8Var.l;
                canvas.clipPath(path3);
                if (xk8Var.k != null) {
                    ImageReceiver imageReceiver9 = xk8Var.f;
                    canvas.translate(imageReceiver9.L0, imageReceiver9.M0);
                    zwa zwaVar = xk8Var.k;
                    wk8 wk8Var = xk8Var.d;
                    ImageReceiver imageReceiver10 = xk8Var.f;
                    zwaVar.c(canvas, wk8Var, (int) imageReceiver10.N0, (int) imageReceiver10.O0, 1.0f, false);
                } else {
                    axaVar.h(qo2.o(-1, (int) (xk8Var.f.getAlpha() * 82.875f)));
                    ImageReceiver imageReceiver11 = xk8Var.f;
                    axaVar.setBounds((int) imageReceiver11.L0, (int) imageReceiver11.M0, (int) imageReceiver11.w(), (int) xk8Var.f.x());
                    axaVar.draw(canvas);
                }
                canvas.restore();
                invalidate();
            }
            canvas.restore();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        vk8 vk8Var;
        xk8 xk8Var = this.f;
        float[] fArr = xk8Var.Q;
        if (xk8Var.C == null) {
            float f3 = xk8Var.P;
            if (f3 != 1.0f) {
                float f4 = f3 + 0.07272727f;
                xk8Var.P = f4;
                if (f4 > 1.0f) {
                    xk8Var.P = 1.0f;
                } else {
                    xk8Var.f();
                }
            }
        }
        float interpolation = n63.f.getInterpolation(xk8Var.P) * xk8Var.A;
        float measuredHeight = getMeasuredHeight();
        if (interpolation != 1.0f && (vk8Var = xk8Var.F) != null) {
            vk8Var.b(fArr);
            canvas.save();
            float f5 = 1.0f - interpolation;
            float f6 = fArr[0] * f5;
            float measuredHeight2 = (fArr[1] * f5) + (getMeasuredHeight() * interpolation);
            canvas.clipRect(0.0f, f6, getMeasuredWidth(), measuredHeight2);
            a(canvas);
            super.dispatchDraw(canvas);
            canvas.restore();
            f2 = measuredHeight2;
            f = f6;
        } else {
            a(canvas);
            super.dispatchDraw(canvas);
            f = 0.0f;
            f2 = measuredHeight;
        }
        xk8Var.d(canvas, 1.0f - interpolation, xk8Var.o - getLeft(), xk8Var.p - getTop(), f, f2);
    }
}

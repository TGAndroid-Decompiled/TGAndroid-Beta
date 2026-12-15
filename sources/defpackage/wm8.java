package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.TextureView;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class wm8 extends FrameLayout {
    public final FrameLayout a;
    public final TextureView b;
    public final gy c;
    public final mf0 d;
    private Path e;
    public final xm8 f;

    public wm8(xm8 xm8Var, Context context) {
        super(context);
        this.f = xm8Var;
        this.e = new Path();
        new Paint(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        frameLayout.setOutlineProvider(new sj((byte) 10));
        frameLayout.setClipToOutline(true);
        mf0 mf0Var = new mf0(context);
        this.d = mf0Var;
        frameLayout.addView(mf0Var);
        frameLayout.setWillNotDraw(false);
        gy gyVar = new gy(context);
        this.c = gyVar;
        gyVar.setBackgroundColor(0);
        frameLayout.addView(gyVar, h3f.e(-1, -1, 17));
        TextureView textureView = new TextureView(context);
        this.b = textureView;
        textureView.setOpaque(false);
        gyVar.addView(textureView, h3f.c(-1.0f, -1));
        addView(frameLayout, h3f.c(-2.0f, -2));
        setWillNotDraw(false);
    }

    public final void a(Canvas canvas) {
        float f;
        float f2;
        Path path;
        Path path2;
        Path path3;
        xm8 xm8Var = this.f;
        float[] fArr = xm8Var.m;
        cza czaVar = xm8Var.j;
        if (xm8Var.n && xm8Var.e != null && xm8Var.a != null) {
            xm8Var.i();
            float left = xm8Var.o - getLeft();
            float top = xm8Var.p - getTop();
            canvas.save();
            float f3 = xm8Var.O;
            float f4 = xm8Var.A;
            float f5 = ((f3 * f4) + 1.0f) - f4;
            canvas.scale(f5, f5, xm8Var.s + left, xm8Var.t + top);
            float f6 = xm8Var.J;
            float f7 = xm8Var.A;
            canvas.translate((f6 * f7) + left, (xm8Var.K * f7) + top);
            ImageReceiver imageReceiver = xm8Var.g;
            if (imageReceiver != null && imageReceiver.E()) {
                float f8 = xm8Var.B;
                if (f8 != 1.0f) {
                    float f9 = f8 + 0.10666667f;
                    xm8Var.B = f9;
                    if (f9 > 1.0f) {
                        xm8Var.B = 1.0f;
                    } else {
                        xm8Var.f();
                    }
                }
                xm8Var.g.setAlpha(xm8Var.B);
            }
            float f10 = xm8Var.u;
            float f11 = xm8Var.v;
            float f12 = xm8Var.w;
            float f13 = xm8Var.y;
            if (f12 == f13 && xm8Var.x == xm8Var.z) {
                f2 = 1.0f;
            } else {
                if (f5 < 1.0f) {
                    f = 0.0f;
                } else if (f5 < 1.4f) {
                    f = (f5 - 1.0f) / 0.4f;
                } else {
                    f = 1.0f;
                }
                float f14 = xm8Var.z;
                f2 = 1.0f;
                float f15 = xm8Var.x;
                float f16 = ((f14 - f15) / 2.0f) * f;
                f10 -= f16;
                float f17 = ((f13 - f12) / 2.0f) * f;
                f11 -= f17;
                ImageReceiver imageReceiver2 = xm8Var.f;
                if (imageReceiver2 != null) {
                    imageReceiver2.i0(f10, f11, (f16 * 2.0f) + f15, (f17 * 2.0f) + f12);
                }
            }
            if (!xm8Var.R) {
                ImageReceiver imageReceiver3 = xm8Var.f;
                if (imageReceiver3 != null) {
                    if (xm8Var.B != f2) {
                        if (imageReceiver3.y() != null || xm8Var.f.m() != null || xm8Var.g.y() != null || xm8Var.g.m() != null) {
                            invalidate();
                        }
                        xm8Var.f.h(canvas, null);
                        ImageReceiver imageReceiver4 = xm8Var.g;
                        ImageReceiver imageReceiver5 = xm8Var.f;
                        imageReceiver4.i0(imageReceiver5.L0, imageReceiver5.M0, imageReceiver5.N0, imageReceiver5.O0);
                        xm8Var.g.h(canvas, null);
                    } else {
                        xm8Var.g.i0(imageReceiver3.L0, imageReceiver3.M0, imageReceiver3.N0, imageReceiver3.O0);
                        xm8Var.g.h(canvas, null);
                        if (xm8Var.g.y() != null || xm8Var.g.m() != null) {
                            invalidate();
                        }
                    }
                }
            } else {
                float f18 = xm8Var.s - xm8Var.u;
                FrameLayout frameLayout = this.a;
                frameLayout.setPivotX(f18);
                frameLayout.setPivotY(xm8Var.t - xm8Var.v);
                frameLayout.setScaleY(f5);
                frameLayout.setScaleX(f5);
                frameLayout.setTranslationX((xm8Var.J * f5 * xm8Var.A) + f10 + left);
                frameLayout.setTranslationY((xm8Var.K * f5 * xm8Var.A) + f11 + top);
            }
            if (xm8Var.i) {
                xm8Var.h.setAlpha(xm8Var.f.getAlpha());
                xm8Var.h.s0(xm8Var.f.z());
                ImageReceiver imageReceiver6 = xm8Var.h;
                ImageReceiver imageReceiver7 = xm8Var.f;
                imageReceiver6.i0(imageReceiver7.L0, imageReceiver7.M0, imageReceiver7.N0, imageReceiver7.O0);
                xm8Var.h.h(canvas, null);
                int[] z = xm8Var.f.z();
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
                RectF rectF = bm.P;
                ImageReceiver imageReceiver8 = xm8Var.f;
                rectF.set(imageReceiver8.L0, imageReceiver8.M0, imageReceiver8.w(), xm8Var.f.x());
                path = xm8Var.l;
                path.rewind();
                path2 = xm8Var.l;
                path2.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.save();
                path3 = xm8Var.l;
                canvas.clipPath(path3);
                if (xm8Var.k != null) {
                    ImageReceiver imageReceiver9 = xm8Var.f;
                    canvas.translate(imageReceiver9.L0, imageReceiver9.M0);
                    bza bzaVar = xm8Var.k;
                    wm8 wm8Var = xm8Var.d;
                    ImageReceiver imageReceiver10 = xm8Var.f;
                    bzaVar.c(canvas, wm8Var, (int) imageReceiver10.N0, (int) imageReceiver10.O0, 1.0f, false);
                } else {
                    czaVar.h(hp2.o(-1, (int) (xm8Var.f.getAlpha() * 82.875f)));
                    ImageReceiver imageReceiver11 = xm8Var.f;
                    czaVar.setBounds((int) imageReceiver11.L0, (int) imageReceiver11.M0, (int) imageReceiver11.w(), (int) xm8Var.f.x());
                    czaVar.draw(canvas);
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
        vm8 vm8Var;
        xm8 xm8Var = this.f;
        float[] fArr = xm8Var.Q;
        if (xm8Var.C == null) {
            float f3 = xm8Var.P;
            if (f3 != 1.0f) {
                float f4 = f3 + 0.07272727f;
                xm8Var.P = f4;
                if (f4 > 1.0f) {
                    xm8Var.P = 1.0f;
                } else {
                    xm8Var.f();
                }
            }
        }
        float interpolation = f73.f.getInterpolation(xm8Var.P) * xm8Var.A;
        float measuredHeight = getMeasuredHeight();
        if (interpolation != 1.0f && (vm8Var = xm8Var.F) != null) {
            vm8Var.b(fArr);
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
        xm8Var.d(canvas, 1.0f - interpolation, xm8Var.o - getLeft(), xm8Var.p - getTop(), f, f2);
    }
}

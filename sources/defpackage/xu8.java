package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.TextureView;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class xu8 extends FrameLayout {
    public final FrameLayout a;
    public final TextureView b;
    public final gz c;
    public final vg0 d;
    private Path e;
    public final yu8 f;

    public xu8(yu8 yu8Var, Context context) {
        super(context);
        this.f = yu8Var;
        this.e = new Path();
        new Paint(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        frameLayout.setOutlineProvider(new sk((byte) 8));
        frameLayout.setClipToOutline(true);
        vg0 vg0Var = new vg0(context);
        this.d = vg0Var;
        frameLayout.addView(vg0Var);
        frameLayout.setWillNotDraw(false);
        gz gzVar = new gz(context);
        this.c = gzVar;
        gzVar.setBackgroundColor(0);
        frameLayout.addView(gzVar, tzg.e(-1, -1, 17));
        TextureView textureView = new TextureView(context);
        this.b = textureView;
        textureView.setOpaque(false);
        gzVar.addView(textureView, tzg.c(-1.0f, -1));
        addView(frameLayout, tzg.c(-2.0f, -2));
        setWillNotDraw(false);
    }

    public final void a(Canvas canvas) {
        float f;
        float f2;
        Path path;
        Path path2;
        Path path3;
        yu8 yu8Var = this.f;
        float[] fArr = yu8Var.m;
        r8b r8bVar = yu8Var.j;
        if (yu8Var.n && yu8Var.e != null && yu8Var.a != null) {
            yu8Var.i();
            float left = yu8Var.o - getLeft();
            float top = yu8Var.p - getTop();
            canvas.save();
            float f3 = yu8Var.O;
            float f4 = yu8Var.A;
            float f5 = ((f3 * f4) + 1.0f) - f4;
            canvas.scale(f5, f5, yu8Var.s + left, yu8Var.t + top);
            float f6 = yu8Var.J;
            float f7 = yu8Var.A;
            canvas.translate((f6 * f7) + left, (yu8Var.K * f7) + top);
            ImageReceiver imageReceiver = yu8Var.g;
            if (imageReceiver != null && imageReceiver.D()) {
                float f8 = yu8Var.B;
                if (f8 != 1.0f) {
                    float f9 = f8 + 0.10666667f;
                    yu8Var.B = f9;
                    if (f9 > 1.0f) {
                        yu8Var.B = 1.0f;
                    } else {
                        yu8Var.f();
                    }
                }
                yu8Var.g.setAlpha(yu8Var.B);
            }
            float f10 = yu8Var.u;
            float f11 = yu8Var.v;
            float f12 = yu8Var.w;
            float f13 = yu8Var.y;
            if (f12 == f13 && yu8Var.x == yu8Var.z) {
                f2 = 1.0f;
            } else {
                if (f5 < 1.0f) {
                    f = 0.0f;
                } else if (f5 < 1.4f) {
                    f = (f5 - 1.0f) / 0.4f;
                } else {
                    f = 1.0f;
                }
                float f14 = yu8Var.z;
                f2 = 1.0f;
                float f15 = yu8Var.x;
                float f16 = ((f14 - f15) / 2.0f) * f;
                f10 -= f16;
                float f17 = ((f13 - f12) / 2.0f) * f;
                f11 -= f17;
                ImageReceiver imageReceiver2 = yu8Var.f;
                if (imageReceiver2 != null) {
                    imageReceiver2.h0(f10, f11, (f16 * 2.0f) + f15, (f17 * 2.0f) + f12);
                }
            }
            if (!yu8Var.R) {
                ImageReceiver imageReceiver3 = yu8Var.f;
                if (imageReceiver3 != null) {
                    if (yu8Var.B != f2) {
                        if (imageReceiver3.x() != null || yu8Var.f.l() != null || yu8Var.g.x() != null || yu8Var.g.l() != null) {
                            invalidate();
                        }
                        yu8Var.f.g(canvas);
                        ImageReceiver imageReceiver4 = yu8Var.g;
                        ImageReceiver imageReceiver5 = yu8Var.f;
                        imageReceiver4.h0(imageReceiver5.O0, imageReceiver5.P0, imageReceiver5.Q0, imageReceiver5.R0);
                        yu8Var.g.g(canvas);
                    } else {
                        yu8Var.g.h0(imageReceiver3.O0, imageReceiver3.P0, imageReceiver3.Q0, imageReceiver3.R0);
                        yu8Var.g.g(canvas);
                        if (yu8Var.g.x() != null || yu8Var.g.l() != null) {
                            invalidate();
                        }
                    }
                }
            } else {
                float f18 = yu8Var.s - yu8Var.u;
                FrameLayout frameLayout = this.a;
                frameLayout.setPivotX(f18);
                frameLayout.setPivotY(yu8Var.t - yu8Var.v);
                frameLayout.setScaleY(f5);
                frameLayout.setScaleX(f5);
                frameLayout.setTranslationX((yu8Var.J * f5 * yu8Var.A) + f10 + left);
                frameLayout.setTranslationY((yu8Var.K * f5 * yu8Var.A) + f11 + top);
            }
            if (yu8Var.i) {
                yu8Var.h.setAlpha(yu8Var.f.getAlpha());
                yu8Var.h.r0(yu8Var.f.y());
                ImageReceiver imageReceiver6 = yu8Var.h;
                ImageReceiver imageReceiver7 = yu8Var.f;
                imageReceiver6.h0(imageReceiver7.O0, imageReceiver7.P0, imageReceiver7.Q0, imageReceiver7.R0);
                yu8Var.h.g(canvas);
                int[] y = yu8Var.f.y();
                float f19 = y[0];
                fArr[1] = f19;
                fArr[0] = f19;
                float f20 = y[1];
                fArr[3] = f20;
                fArr[2] = f20;
                float f21 = y[2];
                fArr[5] = f21;
                fArr[4] = f21;
                float f22 = y[3];
                fArr[7] = f22;
                fArr[6] = f22;
                RectF rectF = an.P;
                ImageReceiver imageReceiver8 = yu8Var.f;
                rectF.set(imageReceiver8.O0, imageReceiver8.P0, imageReceiver8.v(), yu8Var.f.w());
                path = yu8Var.l;
                path.rewind();
                path2 = yu8Var.l;
                path2.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.save();
                path3 = yu8Var.l;
                canvas.clipPath(path3);
                if (yu8Var.k != null) {
                    ImageReceiver imageReceiver9 = yu8Var.f;
                    canvas.translate(imageReceiver9.O0, imageReceiver9.P0);
                    q8b q8bVar = yu8Var.k;
                    xu8 xu8Var = yu8Var.d;
                    ImageReceiver imageReceiver10 = yu8Var.f;
                    q8bVar.c(canvas, xu8Var, (int) imageReceiver10.Q0, (int) imageReceiver10.R0, 1.0f, false);
                } else {
                    r8bVar.h(gr2.p(-1, (int) (yu8Var.f.getAlpha() * 82.875f)));
                    ImageReceiver imageReceiver11 = yu8Var.f;
                    r8bVar.setBounds((int) imageReceiver11.O0, (int) imageReceiver11.P0, (int) imageReceiver11.v(), (int) yu8Var.f.w());
                    r8bVar.draw(canvas);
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
        wu8 wu8Var;
        yu8 yu8Var = this.f;
        float[] fArr = yu8Var.Q;
        if (yu8Var.C == null) {
            float f3 = yu8Var.P;
            if (f3 != 1.0f) {
                float f4 = f3 + 0.07272727f;
                yu8Var.P = f4;
                if (f4 > 1.0f) {
                    yu8Var.P = 1.0f;
                } else {
                    yu8Var.f();
                }
            }
        }
        float interpolation = d93.f.getInterpolation(yu8Var.P) * yu8Var.A;
        float measuredHeight = getMeasuredHeight();
        if (interpolation != 1.0f && (wu8Var = yu8Var.F) != null) {
            wu8Var.b(fArr);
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
        yu8Var.d(canvas, 1.0f - interpolation, yu8Var.o - getLeft(), yu8Var.p - getTop(), f, f2);
    }
}

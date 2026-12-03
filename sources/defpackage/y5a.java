package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.animation.OvershootInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class y5a extends gt3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public float R = 1.0f;
    public final boolean S = fc6.e(8200);
    public final OvershootInterpolator T = new OvershootInterpolator(3.0f);
    public final z5a U;

    public y5a(z5a z5aVar) {
        this.U = z5aVar;
    }

    @Override
    public final void a(android.graphics.Canvas r12, long r13, int r15, int r16, float r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y5a.a(android.graphics.Canvas, long, int, int, float):void");
    }

    @Override
    public final void b(Canvas canvas, Bitmap bitmap, Paint paint) {
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
    }

    @Override
    public final void c(Canvas canvas) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i < arrayList.size()) {
                g6a g6aVar = (g6a) arrayList.get(i);
                if (!g6aVar.b) {
                    if (g6aVar.a) {
                        g6aVar.F.setBounds(g6aVar.G);
                        g6aVar.F.draw(canvas);
                    } else {
                        ImageReceiver imageReceiver = g6aVar.r;
                        if (imageReceiver != null) {
                            imageReceiver.h(canvas, g6aVar.f[this.L]);
                        }
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void d(Canvas canvas, float f) {
        float f2;
        int i;
        Drawable drawable;
        int i2;
        x6a x6aVar = this.U.m3;
        if (this.P != null) {
            canvas.save();
            canvas.translate(-this.O, 0.0f);
            int i3 = 0;
            float f3 = f;
            int i4 = 0;
            while (i4 < this.P.size()) {
                g6a g6aVar = (g6a) this.P.get(i4);
                if (!g6aVar.b) {
                    float scaleX = g6aVar.getScaleX();
                    int i5 = x6aVar.a0;
                    if (i5 == 13) {
                        scaleX *= 0.87f;
                    }
                    float f4 = g6aVar.O;
                    if (f4 != 0.0f || (g6aVar.T > 0.0f && i5 != 3 && i5 != 4)) {
                        if (i5 != 3 && i5 != 4) {
                            f2 = g6aVar.T * 0.7f;
                        } else {
                            f2 = 1.0f;
                        }
                        scaleX *= ((1.0f - Math.max(f2, f4)) * 0.2f) + 0.8f;
                    }
                    if (x6aVar.R1 > 0 && SystemClock.elapsedRealtime() - x6aVar.R1 < x6aVar.e()) {
                        i = 1;
                    } else {
                        i = i3;
                    }
                    if (i != 0 && x6aVar.P1 >= 0 && x6aVar.Q1 >= 0 && x6aVar.R1 > 0) {
                        int S = RecyclerView.S(g6aVar);
                        int i6 = x6aVar.P1;
                        int i7 = S - i6;
                        int i8 = x6aVar.Q1 - i6;
                        if (i7 >= 0 && i7 < i8) {
                            float a = yze.a(((float) (SystemClock.elapsedRealtime() - x6aVar.R1)) / ((float) x6aVar.d()), 0.0f, 1.0f);
                            float f5 = i7;
                            float f6 = i8;
                            float f7 = f6 / 4.0f;
                            float s = ol.s(a, f5, f6, f7);
                            scaleX *= (this.T.getInterpolation(ol.s(a, f5, f6, f7)) * 0.5f) + 0.5f;
                            f3 = s;
                        }
                    } else {
                        f3 *= g6aVar.getAlpha();
                    }
                    Rect rect = ol.Q;
                    rect.set(g6aVar.getPaddingLeft() + ((int) g6aVar.getX()), g6aVar.getPaddingTop(), (g6aVar.getWidth() + ((int) g6aVar.getX())) - g6aVar.getPaddingRight(), g6aVar.getHeight() - g6aVar.getPaddingBottom());
                    if (!x6aVar.y1 && i == 0) {
                        rect.offset(i3, (int) g6aVar.getTranslationY());
                    }
                    if (g6aVar.a) {
                        drawable = x6aVar.getPremiumStar();
                        int i9 = x6aVar.a0;
                        if (i9 == 5 || i9 == 10 || i9 == 9 || i9 == 7) {
                            rect.inset((int) ((-rect.width()) * 0.15f), (int) ((-rect.height()) * 0.15f));
                        }
                        drawable.setBounds(rect);
                        drawable.setAlpha(255);
                    } else if (!g6aVar.s && !g6aVar.R) {
                        if ((g6aVar.e != null || x6aVar.a0 == 13) && !g6aVar.b && (drawable = g6aVar.F) != null) {
                            drawable.setAlpha(255);
                            drawable.setBounds(rect);
                        }
                    } else {
                        ImageReceiver imageReceiver = g6aVar.h;
                        if (imageReceiver != null) {
                            imageReceiver.j0(rect);
                        }
                        drawable = null;
                    }
                    PorterDuffColorFilter porterDuffColorFilter = x6aVar.l1;
                    if (porterDuffColorFilter != null) {
                        Drawable drawable2 = g6aVar.F;
                        if (drawable2 instanceof dm) {
                            drawable2.setColorFilter(porterDuffColorFilter);
                        }
                    }
                    float f8 = this.R;
                    g6aVar.P = f8;
                    g6aVar.Q = i4;
                    if (scaleX == 1.0f && f8 >= 1.0f) {
                        m(canvas, drawable, g6aVar, f3);
                    } else {
                        canvas.save();
                        float f9 = g6aVar.T;
                        if (f9 > 1.0f && (i2 = x6aVar.a0) != 3 && i2 != 4 && i2 != 6) {
                            float S1 = ol.S1(1.0f, 0.85f, f9);
                            canvas.scale(S1, S1, rect.centerX(), rect.centerY());
                        }
                        int i10 = x6aVar.a0;
                        if (i10 != 6 && i10 != 13 && i10 != 14) {
                            g6aVar.getHeight();
                            float f10 = this.R;
                            if (f10 < 1.0f) {
                                canvas.scale(1.0f, f10, 0.0f, 0.0f);
                                canvas.skew((1.0f - this.R) * (1.0f - ((i4 * 2.0f) / this.P.size())), 0.0f);
                            }
                        } else {
                            canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                        }
                        m(canvas, drawable, g6aVar, f3);
                        canvas.restore();
                    }
                }
                i4++;
                i3 = 0;
            }
            canvas.restore();
        }
    }

    @Override
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i < arrayList.size()) {
                er5 er5Var = ((g6a) arrayList.get(i)).f[this.L];
                if (er5Var != null) {
                    er5Var.c();
                }
                i++;
            } else {
                this.U.m3.i0.invalidate();
                return;
            }
        }
    }

    @Override
    public final void i(long r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y5a.i(long):void");
    }

    public final void m(Canvas canvas, Drawable drawable, g6a g6aVar, float f) {
        if (drawable != null) {
            drawable.setAlpha((int) (f * 255.0f));
            drawable.draw(canvas);
            drawable.setColorFilter(this.U.m3.l1);
        } else if ((g6aVar.s || g6aVar.R) && g6aVar.h != null) {
            canvas.save();
            ImageReceiver imageReceiver = g6aVar.h;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), g6aVar.h.x());
            g6aVar.h.setAlpha(f);
            g6aVar.h.h(canvas, null);
            canvas.restore();
        }
    }
}

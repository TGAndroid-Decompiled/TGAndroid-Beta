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
public final class z5a extends gt3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public float R = 1.0f;
    public final boolean S = gc6.e(8200);
    public final OvershootInterpolator T = new OvershootInterpolator(3.0f);
    public final a6a U;

    public z5a(a6a a6aVar) {
        this.U = a6aVar;
    }

    @Override
    public final void a(android.graphics.Canvas r12, long r13, int r15, int r16, float r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z5a.a(android.graphics.Canvas, long, int, int, float):void");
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
                h6a h6aVar = (h6a) arrayList.get(i);
                if (!h6aVar.b) {
                    if (h6aVar.a) {
                        h6aVar.F.setBounds(h6aVar.G);
                        h6aVar.F.draw(canvas);
                    } else {
                        ImageReceiver imageReceiver = h6aVar.r;
                        if (imageReceiver != null) {
                            imageReceiver.h(canvas, h6aVar.f[this.L]);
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
        y6a y6aVar = this.U.m3;
        if (this.P != null) {
            canvas.save();
            canvas.translate(-this.O, 0.0f);
            int i3 = 0;
            float f3 = f;
            int i4 = 0;
            while (i4 < this.P.size()) {
                h6a h6aVar = (h6a) this.P.get(i4);
                if (!h6aVar.b) {
                    float scaleX = h6aVar.getScaleX();
                    int i5 = y6aVar.a0;
                    if (i5 == 13) {
                        scaleX *= 0.87f;
                    }
                    float f4 = h6aVar.O;
                    if (f4 != 0.0f || (h6aVar.T > 0.0f && i5 != 3 && i5 != 4)) {
                        if (i5 != 3 && i5 != 4) {
                            f2 = h6aVar.T * 0.7f;
                        } else {
                            f2 = 1.0f;
                        }
                        scaleX *= ((1.0f - Math.max(f2, f4)) * 0.2f) + 0.8f;
                    }
                    if (y6aVar.R1 > 0 && SystemClock.elapsedRealtime() - y6aVar.R1 < y6aVar.e()) {
                        i = 1;
                    } else {
                        i = i3;
                    }
                    if (i != 0 && y6aVar.P1 >= 0 && y6aVar.Q1 >= 0 && y6aVar.R1 > 0) {
                        int S = RecyclerView.S(h6aVar);
                        int i6 = y6aVar.P1;
                        int i7 = S - i6;
                        int i8 = y6aVar.Q1 - i6;
                        if (i7 >= 0 && i7 < i8) {
                            float a = zze.a(((float) (SystemClock.elapsedRealtime() - y6aVar.R1)) / ((float) y6aVar.d()), 0.0f, 1.0f);
                            float f5 = i7;
                            float f6 = i8;
                            float f7 = f6 / 4.0f;
                            float s = ol.s(a, f5, f6, f7);
                            scaleX *= (this.T.getInterpolation(ol.s(a, f5, f6, f7)) * 0.5f) + 0.5f;
                            f3 = s;
                        }
                    } else {
                        f3 *= h6aVar.getAlpha();
                    }
                    Rect rect = ol.Q;
                    rect.set(h6aVar.getPaddingLeft() + ((int) h6aVar.getX()), h6aVar.getPaddingTop(), (h6aVar.getWidth() + ((int) h6aVar.getX())) - h6aVar.getPaddingRight(), h6aVar.getHeight() - h6aVar.getPaddingBottom());
                    if (!y6aVar.y1 && i == 0) {
                        rect.offset(i3, (int) h6aVar.getTranslationY());
                    }
                    if (h6aVar.a) {
                        drawable = y6aVar.getPremiumStar();
                        int i9 = y6aVar.a0;
                        if (i9 == 5 || i9 == 10 || i9 == 9 || i9 == 7) {
                            rect.inset((int) ((-rect.width()) * 0.15f), (int) ((-rect.height()) * 0.15f));
                        }
                        drawable.setBounds(rect);
                        drawable.setAlpha(255);
                    } else if (!h6aVar.s && !h6aVar.R) {
                        if ((h6aVar.e != null || y6aVar.a0 == 13) && !h6aVar.b && (drawable = h6aVar.F) != null) {
                            drawable.setAlpha(255);
                            drawable.setBounds(rect);
                        }
                    } else {
                        ImageReceiver imageReceiver = h6aVar.h;
                        if (imageReceiver != null) {
                            imageReceiver.j0(rect);
                        }
                        drawable = null;
                    }
                    PorterDuffColorFilter porterDuffColorFilter = y6aVar.l1;
                    if (porterDuffColorFilter != null) {
                        Drawable drawable2 = h6aVar.F;
                        if (drawable2 instanceof dm) {
                            drawable2.setColorFilter(porterDuffColorFilter);
                        }
                    }
                    float f8 = this.R;
                    h6aVar.P = f8;
                    h6aVar.Q = i4;
                    if (scaleX == 1.0f && f8 >= 1.0f) {
                        m(canvas, drawable, h6aVar, f3);
                    } else {
                        canvas.save();
                        float f9 = h6aVar.T;
                        if (f9 > 1.0f && (i2 = y6aVar.a0) != 3 && i2 != 4 && i2 != 6) {
                            float S1 = ol.S1(1.0f, 0.85f, f9);
                            canvas.scale(S1, S1, rect.centerX(), rect.centerY());
                        }
                        int i10 = y6aVar.a0;
                        if (i10 != 6 && i10 != 13 && i10 != 14) {
                            h6aVar.getHeight();
                            float f10 = this.R;
                            if (f10 < 1.0f) {
                                canvas.scale(1.0f, f10, 0.0f, 0.0f);
                                canvas.skew((1.0f - this.R) * (1.0f - ((i4 * 2.0f) / this.P.size())), 0.0f);
                            }
                        } else {
                            canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                        }
                        m(canvas, drawable, h6aVar, f3);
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
                fr5 fr5Var = ((h6a) arrayList.get(i)).f[this.L];
                if (fr5Var != null) {
                    fr5Var.c();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z5a.i(long):void");
    }

    public final void m(Canvas canvas, Drawable drawable, h6a h6aVar, float f) {
        if (drawable != null) {
            drawable.setAlpha((int) (f * 255.0f));
            drawable.draw(canvas);
            drawable.setColorFilter(this.U.m3.l1);
        } else if ((h6aVar.s || h6aVar.R) && h6aVar.h != null) {
            canvas.save();
            ImageReceiver imageReceiver = h6aVar.h;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), h6aVar.h.x());
            h6aVar.h.setAlpha(f);
            h6aVar.h.h(canvas, null);
            canvas.restore();
        }
    }
}

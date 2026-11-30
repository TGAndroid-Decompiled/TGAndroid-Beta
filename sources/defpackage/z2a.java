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
public final class z2a extends pr3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public float R = 1.0f;
    public final boolean S = l96.e(8200);
    public final OvershootInterpolator T = new OvershootInterpolator(3.0f);
    public final a3a U;

    public z2a(a3a a3aVar) {
        this.U = a3aVar;
    }

    @Override
    public final void a(android.graphics.Canvas r12, long r13, int r15, int r16, float r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z2a.a(android.graphics.Canvas, long, int, int, float):void");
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
                h3a h3aVar = (h3a) arrayList.get(i);
                if (!h3aVar.b) {
                    if (h3aVar.a) {
                        h3aVar.F.setBounds(h3aVar.G);
                        h3aVar.F.draw(canvas);
                    } else {
                        ImageReceiver imageReceiver = h3aVar.r;
                        if (imageReceiver != null) {
                            imageReceiver.h(canvas, h3aVar.f[this.L]);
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
        y3a y3aVar = this.U.m3;
        if (this.P != null) {
            canvas.save();
            canvas.translate(-this.O, 0.0f);
            int i3 = 0;
            float f3 = f;
            int i4 = 0;
            while (i4 < this.P.size()) {
                h3a h3aVar = (h3a) this.P.get(i4);
                if (!h3aVar.b) {
                    float scaleX = h3aVar.getScaleX();
                    int i5 = y3aVar.a0;
                    if (i5 == 13) {
                        scaleX *= 0.87f;
                    }
                    float f4 = h3aVar.O;
                    if (f4 != 0.0f || (h3aVar.T > 0.0f && i5 != 3 && i5 != 4)) {
                        if (i5 != 3 && i5 != 4) {
                            f2 = h3aVar.T * 0.7f;
                        } else {
                            f2 = 1.0f;
                        }
                        scaleX *= ((1.0f - Math.max(f2, f4)) * 0.2f) + 0.8f;
                    }
                    if (y3aVar.R1 > 0 && SystemClock.elapsedRealtime() - y3aVar.R1 < y3aVar.e()) {
                        i = 1;
                    } else {
                        i = i3;
                    }
                    if (i != 0 && y3aVar.P1 >= 0 && y3aVar.Q1 >= 0 && y3aVar.R1 > 0) {
                        int S = RecyclerView.S(h3aVar);
                        int i6 = y3aVar.P1;
                        int i7 = S - i6;
                        int i8 = y3aVar.Q1 - i6;
                        if (i7 >= 0 && i7 < i8) {
                            float a = bwe.a(((float) (SystemClock.elapsedRealtime() - y3aVar.R1)) / ((float) y3aVar.d()), 0.0f, 1.0f);
                            float f5 = i7;
                            float f6 = i8;
                            float f7 = f6 / 4.0f;
                            float s = gl.s(a, f5, f6, f7);
                            scaleX *= (this.T.getInterpolation(gl.s(a, f5, f6, f7)) * 0.5f) + 0.5f;
                            f3 = s;
                        }
                    } else {
                        f3 *= h3aVar.getAlpha();
                    }
                    Rect rect = gl.Q;
                    rect.set(h3aVar.getPaddingLeft() + ((int) h3aVar.getX()), h3aVar.getPaddingTop(), (h3aVar.getWidth() + ((int) h3aVar.getX())) - h3aVar.getPaddingRight(), h3aVar.getHeight() - h3aVar.getPaddingBottom());
                    if (!y3aVar.y1 && i == 0) {
                        rect.offset(i3, (int) h3aVar.getTranslationY());
                    }
                    if (h3aVar.a) {
                        drawable = y3aVar.getPremiumStar();
                        int i9 = y3aVar.a0;
                        if (i9 == 5 || i9 == 10 || i9 == 9 || i9 == 7) {
                            rect.inset((int) ((-rect.width()) * 0.15f), (int) ((-rect.height()) * 0.15f));
                        }
                        drawable.setBounds(rect);
                        drawable.setAlpha(255);
                    } else if (!h3aVar.s && !h3aVar.R) {
                        if ((h3aVar.e != null || y3aVar.a0 == 13) && !h3aVar.b && (drawable = h3aVar.F) != null) {
                            drawable.setAlpha(255);
                            drawable.setBounds(rect);
                        }
                    } else {
                        ImageReceiver imageReceiver = h3aVar.h;
                        if (imageReceiver != null) {
                            imageReceiver.j0(rect);
                        }
                        drawable = null;
                    }
                    PorterDuffColorFilter porterDuffColorFilter = y3aVar.l1;
                    if (porterDuffColorFilter != null) {
                        Drawable drawable2 = h3aVar.F;
                        if (drawable2 instanceof vl) {
                            drawable2.setColorFilter(porterDuffColorFilter);
                        }
                    }
                    float f8 = this.R;
                    h3aVar.P = f8;
                    h3aVar.Q = i4;
                    if (scaleX == 1.0f && f8 >= 1.0f) {
                        m(canvas, drawable, h3aVar, f3);
                    } else {
                        canvas.save();
                        float f9 = h3aVar.T;
                        if (f9 > 1.0f && (i2 = y3aVar.a0) != 3 && i2 != 4 && i2 != 6) {
                            float S1 = gl.S1(1.0f, 0.85f, f9);
                            canvas.scale(S1, S1, rect.centerX(), rect.centerY());
                        }
                        int i10 = y3aVar.a0;
                        if (i10 != 6 && i10 != 13 && i10 != 14) {
                            h3aVar.getHeight();
                            float f10 = this.R;
                            if (f10 < 1.0f) {
                                canvas.scale(1.0f, f10, 0.0f, 0.0f);
                                canvas.skew((1.0f - this.R) * (1.0f - ((i4 * 2.0f) / this.P.size())), 0.0f);
                            }
                        } else {
                            canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                        }
                        m(canvas, drawable, h3aVar, f3);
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
                ko5 ko5Var = ((h3a) arrayList.get(i)).f[this.L];
                if (ko5Var != null) {
                    ko5Var.c();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z2a.i(long):void");
    }

    public final void m(Canvas canvas, Drawable drawable, h3a h3aVar, float f) {
        if (drawable != null) {
            drawable.setAlpha((int) (f * 255.0f));
            drawable.draw(canvas);
            drawable.setColorFilter(this.U.m3.l1);
        } else if ((h3aVar.s || h3aVar.R) && h3aVar.h != null) {
            canvas.save();
            ImageReceiver imageReceiver = h3aVar.h;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), h3aVar.h.x());
            h3aVar.h.setAlpha(f);
            h3aVar.h.h(canvas, null);
            canvas.restore();
        }
    }
}

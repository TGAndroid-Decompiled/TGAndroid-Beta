package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.view.View;
import java.security.SecureRandom;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class wsa {
    public final i7c a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public int g;
    public final boolean h;
    public final short i;
    public Bitmap j;
    public long k;
    public int n;
    public final Paint e = new Paint();
    public final int f = etb.A8;
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();

    public wsa(int i) {
        short s;
        this.h = i;
        if (i == 0) {
            s = 100;
        } else {
            s = 300;
        }
        this.i = s;
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setStrokeWidth(gl.M(1.5f));
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint paint2 = new Paint(1);
        this.d = paint2;
        paint2.setStrokeWidth(gl.M(0.5f));
        paint2.setStrokeCap(cap);
        paint2.setStyle(style);
        if (Build.VERSION.SDK_INT >= 29) {
            this.a = new i7c(s);
            this.b = t4.a(a(true));
        } else {
            this.a = null;
            this.b = null;
        }
        c();
        for (int i2 = 0; i2 < 20; i2++) {
            this.m.add(new vsa(this));
        }
    }

    public static Bitmap a(boolean z) {
        int M;
        Paint paint = new Paint(1);
        paint.setStrokeWidth(gl.M(0.5f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        if (z) {
            M = gl.M(20.0f);
        } else {
            M = gl.M(10.0f);
        }
        Bitmap createBitmap = Bitmap.createBitmap(M, gl.M(10.0f), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        float O = gl.O(2.0f) * 2.0f;
        float f = (-gl.O(0.57f)) * 2.0f;
        float O2 = gl.O(1.55f) * 2.0f;
        float f2 = 5.0f;
        float M2 = gl.M(5.0f);
        float M3 = gl.M(5.0f);
        float f3 = -1.5707964f;
        int i = 0;
        while (i < 6) {
            double d = f3;
            float f4 = f2;
            float f5 = f3;
            float cos = ((float) Math.cos(d)) * O;
            Bitmap bitmap = createBitmap;
            float sin = ((float) Math.sin(d)) * O;
            float f6 = cos * 0.66f;
            float f7 = 0.66f * sin;
            canvas.drawLine(M2, M3, cos + M2, sin + M3, paint);
            float f8 = M2;
            float f9 = M3;
            double d2 = (float) (d - 1.5707963267948966d);
            double d3 = f;
            double d4 = O2;
            float f10 = f8 + f6;
            float f11 = f9 + f7;
            canvas.drawLine(f10, f11, f8 + ((float) ((Math.cos(d2) * d3) - (Math.sin(d2) * d4))), ((float) zo8.d(d2, d4, Math.sin(d2) * d3)) + f9, paint);
            canvas.drawLine(f10, f11, f8 + ((float) (((-Math.cos(d2)) * d3) - (Math.sin(d2) * d4))), ((float) zo8.d(d2, d4, (-Math.sin(d2)) * d3)) + f9, paint);
            f3 = f5 + 1.0471976f;
            i++;
            M3 = f9;
            f2 = f4;
            createBitmap = bitmap;
            M2 = f8;
        }
        Bitmap bitmap2 = createBitmap;
        float f12 = f2;
        if (z) {
            Paint paint2 = new Paint(1);
            paint2.setStrokeWidth(gl.M(1.5f));
            paint2.setStrokeCap(Paint.Cap.ROUND);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setColor(-1);
            canvas.drawPoint(gl.M(15.0f), gl.M(f12), paint2);
        }
        return bitmap2;
    }

    public final void b(Canvas canvas, View view) {
        int i;
        short s;
        float nextFloat;
        vsa vsaVar;
        float f;
        float f2;
        if (view != null && canvas != null && mb6.e(32)) {
            c();
            short s2 = this.i;
            i7c i7cVar = this.a;
            int i2 = 0;
            ArrayList arrayList = this.l;
            if (i7cVar != null) {
                int min = Math.min((int) s2, arrayList.size());
                int M = gl.M(10.0f);
                for (int i3 = 0; i3 < min; i3++) {
                    vsa vsaVar2 = (vsa) arrayList.get(i3);
                    float f3 = vsaVar2.a;
                    float f4 = vsaVar2.b;
                    if (vsaVar2.j == 0) {
                        f = M / 2.0f;
                        f2 = M;
                    } else {
                        f = (M / 2.0f) * vsaVar2.i;
                        f2 = 0.0f;
                    }
                    i7cVar.s(i3, yn2.o(this.n, (int) (vsaVar2.f * 255.0f)));
                    i7c.d((float[]) i7cVar.c, i3, f3 - f, f4 - f, f3 + f, f4 + f);
                    float f5 = M;
                    i7c.d((float[]) i7cVar.d, i3, f2, 0.0f, f2 + f5, f5);
                }
                t4.b(canvas, i7cVar, min, this.b);
            } else {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    vsa vsaVar3 = (vsa) arrayList.get(i4);
                    int i5 = vsaVar3.j;
                    wsa wsaVar = vsaVar3.k;
                    if (i5 != 0) {
                        Bitmap bitmap = wsaVar.j;
                        Paint paint = wsaVar.e;
                        if (bitmap == null) {
                            wsaVar.j = a(false);
                        }
                        paint.setAlpha((int) (vsaVar3.f * 255.0f));
                        canvas.save();
                        float f6 = vsaVar3.i;
                        canvas.scale(f6, f6, vsaVar3.a, vsaVar3.b);
                        canvas.drawBitmap(wsaVar.j, vsaVar3.a, vsaVar3.b, paint);
                        canvas.restore();
                    } else {
                        wsaVar.c.setAlpha((int) (vsaVar3.f * 255.0f));
                        canvas.drawPoint(vsaVar3.a, vsaVar3.b, wsaVar.c);
                    }
                }
            }
            boolean z = this.h;
            if (!z) {
                i = 1;
            } else {
                i = 10;
            }
            int size2 = arrayList.size();
            int i6 = 40;
            ArrayList arrayList2 = this.m;
            if (size2 < s2) {
                int i7 = 0;
                while (i7 < i) {
                    if (arrayList.size() < s2) {
                        SecureRandom secureRandom = Utilities.b;
                        if (secureRandom.nextFloat() > 0.7f) {
                            int i8 = gl.m;
                            float nextFloat2 = secureRandom.nextFloat() * view.getMeasuredWidth();
                            if (!z) {
                                nextFloat = (secureRandom.nextFloat() * rw6.y(20.0f, view.getMeasuredHeight(), i8)) + i8;
                            } else {
                                nextFloat = secureRandom.nextFloat() * view.getMeasuredHeight();
                            }
                            float f7 = nextFloat;
                            double nextInt = (secureRandom.nextInt(40) + 70) * 0.017453292519943295d;
                            s = s2;
                            float cos = (float) Math.cos(nextInt);
                            float sin = (float) Math.sin(nextInt);
                            if (!arrayList2.isEmpty()) {
                                vsaVar = (vsa) arrayList2.get(0);
                                arrayList2.remove(0);
                            } else {
                                vsaVar = new vsa(this);
                            }
                            vsaVar.a = nextFloat2;
                            vsaVar.b = f7;
                            vsaVar.c = cos;
                            vsaVar.d = sin;
                            vsaVar.f = 0.0f;
                            vsaVar.h = 0.0f;
                            vsaVar.i = secureRandom.nextFloat() * 1.2f;
                            vsaVar.j = secureRandom.nextInt(2);
                            if (!z) {
                                vsaVar.g = secureRandom.nextInt(100) + 2000;
                            } else {
                                vsaVar.g = secureRandom.nextInt(2000) + 3000;
                            }
                            vsaVar.e = (secureRandom.nextFloat() * 4.0f) + 20.0f;
                            arrayList.add(vsaVar);
                            i7++;
                            s2 = s;
                        }
                    }
                    s = s2;
                    i7++;
                    s2 = s;
                }
            }
            long currentTimeMillis = System.currentTimeMillis();
            long min2 = Math.min(17L, currentTimeMillis - this.k);
            int size3 = arrayList.size();
            while (i2 < size3) {
                vsa vsaVar4 = (vsa) arrayList.get(i2);
                float f8 = vsaVar4.h;
                float f9 = vsaVar4.g;
                if (f8 >= f9) {
                    if (arrayList2.size() < i6) {
                        arrayList2.add(vsaVar4);
                    }
                    arrayList.remove(i2);
                    i2--;
                    size3--;
                } else {
                    int i9 = (f8 > 200.0f ? 1 : (f8 == 200.0f ? 0 : -1));
                    if (!z) {
                        if (i9 < 0) {
                            vsaVar4.f = gl.G.getInterpolation(f8 / 200.0f);
                        } else {
                            vsaVar4.f = 1.0f - gl.F.getInterpolation((f8 - 200.0f) / (f9 - 200.0f));
                        }
                    } else if (i9 < 0) {
                        vsaVar4.f = gl.G.getInterpolation(f8 / 200.0f);
                    } else {
                        float f10 = f9 - f8;
                        if (f10 < 2000.0f) {
                            vsaVar4.f = gl.F.getInterpolation(f10 / 2000.0f);
                        }
                    }
                    float f11 = vsaVar4.a;
                    float f12 = vsaVar4.c;
                    float f13 = vsaVar4.e;
                    float f14 = (float) min2;
                    vsaVar4.a = rw6.d(f12 * f13, f14, 500.0f, f11);
                    vsaVar4.b = (((vsaVar4.d * f13) * f14) / 500.0f) + vsaVar4.b;
                    vsaVar4.h += f14;
                }
                i2++;
                i6 = 40;
            }
            this.k = currentTimeMillis;
            view.invalidate();
        }
    }

    public final void c() {
        int i = this.g;
        if (i == 0) {
            i = etb.w0(null, this.f, false) & (-1644826);
        }
        if (this.n != i) {
            this.n = i;
            this.c.setColor(i);
            this.d.setColor(i);
        }
    }
}

package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.VelocityTracker;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class yk1 {
    public boolean A;
    public float B;
    public VelocityTracker C;
    public final b4a D;
    public xk1 E;
    public hk1 F;
    public final yd2 a;
    public int b;
    public long c;
    public bb7 d;
    public long e;
    public StaticLayout g;
    public float h;
    public float i;
    public int j;
    public float n;
    public float o;
    public oh6 r;
    public final gn t;
    public vub u;
    public final e61 x;
    public boolean z;
    public final TextPaint f = new TextPaint(1);
    public final Paint k = new Paint(1);
    private final Path l = new Path();
    public int m = bm.M(66.0f);
    public final ArrayList p = new ArrayList();
    private final Path q = new Path();
    public final RectF v = new RectF();
    public final RectF w = new RectF();
    public final Paint y = new Paint(1);
    public boolean s = true;

    public yk1(yd2 yd2Var) {
        this.a = yd2Var;
        this.D = new b4a(yd2Var.getContext(), null);
        this.x = new e61(yd2Var);
        this.t = new gn(350L, yd2Var, f73.h);
    }

    public final boolean a(android.view.MotionEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yk1.a(android.view.MotionEvent):boolean");
    }

    public final void b() {
        b4a b4aVar = this.D;
        if (b4aVar.b()) {
            float f = b4aVar.j;
            this.n = f;
            this.n = Utilities.i(f, this.o - (this.v.width() - bm.M(14.0f)), 0.0f);
            this.a.s2();
        }
    }

    public final void c(Canvas canvas) {
        float f;
        float f2;
        float max;
        int i;
        float f3;
        float f4;
        float f5;
        int i2;
        Canvas canvas2;
        float f6;
        ArrayList arrayList;
        float f7;
        float f8;
        RectF rectF;
        float f9;
        int i3;
        int i4;
        float f10;
        int i5;
        int i6;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        boolean z;
        float f16;
        int i7;
        boolean z2;
        float[] fArr;
        float f17;
        float f18;
        float f19;
        int i8;
        yd2 yd2Var = this.a;
        fe2 fe2Var = yd2Var.Ab;
        if (this.d != null) {
            b();
            int i9 = 1;
            float f20 = 0.0f;
            if (this.g != null) {
                canvas.save();
                float width = (yd2Var.getWidth() - this.g.getWidth()) / 2.0f;
                RectF rectF2 = bm.P;
                rectF2.set((this.h + width) - bm.M(8.66f), bm.M(4.0f), this.i + width + bm.M(8.66f), bm.M(10.66f) + this.j);
                float M = bm.M(11.0f);
                yd2Var.E3();
                if (yd2Var.Z8) {
                    i8 = 2;
                } else {
                    i8 = 1;
                }
                canvas.drawRoundRect(rectF2, M, M, yd2Var.Z1(1.0f, i8));
                canvas.translate(width, bm.M(7.33f));
                this.f.setColor(eyb.u0(eyb.Tc, yd2Var.ic));
                this.g.draw(canvas);
                canvas.restore();
                f = bm.M(10.66f) + this.j + 0.0f;
            } else {
                f = 0.0f;
            }
            if (fe2Var.M2) {
                if (d()) {
                    f2 = fe2Var.L1;
                } else {
                    f2 = 1.0f - fe2Var.L1;
                }
            } else if (d()) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            float i10 = Utilities.i((f2 - 0.3f) / 0.7f, 1.0f, 0.0f);
            if (i10 > 0.0f) {
                int width2 = yd2Var.getWidth() - bm.M(18.0f);
                if (width2 > bm.M(441.0f)) {
                    max = bm.M(66.0f);
                } else {
                    max = Math.max((width2 / 4.5f) - bm.M(9.0f), bm.M(66.0f));
                }
                this.m = (int) max;
                ArrayList arrayList2 = this.p;
                this.o = ((arrayList2.size() - 1) * bm.M(9.0f)) + (arrayList2.size() * i);
                int min = (int) Math.min(width2, this.m * 6.5f);
                RectF rectF3 = this.v;
                rectF3.set((yd2Var.getWidth() - min) / 2.0f, bm.M(10.0f) + f, (yd2Var.getWidth() + min) / 2.0f, f + bm.M(138.0f));
                this.n = Utilities.i(this.n, this.o - (rectF3.width() - bm.M(14.0f)), 0.0f);
                if (Math.abs(i10 - (-1.0f)) < 0.001f) {
                    f5 = 2.0f;
                    f3 = 6.0f;
                    f4 = 8.0f;
                    i2 = 2;
                } else {
                    float M2 = bm.M(16.66f) * 2.0f;
                    float f21 = rectF3.bottom;
                    f3 = 6.0f;
                    this.l.rewind();
                    RectF rectF4 = bm.P;
                    f4 = 8.0f;
                    float f22 = rectF3.left;
                    f5 = 2.0f;
                    float f23 = rectF3.top;
                    i2 = 2;
                    rectF4.set(f22, f23, f22 + M2, f23 + M2);
                    this.l.arcTo(rectF4, -90.0f, -90.0f);
                    float f24 = rectF3.left;
                    float f25 = f21 - M2;
                    rectF4.set(f24, f25, f24 + M2, f21);
                    this.l.arcTo(rectF4, -180.0f, -90.0f);
                    float f26 = rectF3.right;
                    rectF4.set(f26 - M2, f25, f26, f21);
                    this.l.arcTo(rectF4, -270.0f, -90.0f);
                    float f27 = rectF3.right;
                    float f28 = rectF3.top;
                    rectF4.set(f27 - M2, f28, f27, M2 + f28);
                    this.l.arcTo(rectF4, 0.0f, -90.0f);
                    this.l.lineTo(rectF3.centerX() + bm.M(8.0f), rectF3.top);
                    this.l.lineTo(rectF3.centerX(), rectF3.top - bm.M(6.0f));
                    this.l.lineTo(rectF3.centerX() - bm.M(8.0f), rectF3.top);
                    this.l.close();
                }
                canvas.save();
                float f29 = (i10 * 0.6f) + 0.4f;
                canvas.scale(f29, f29, rectF3.centerX(), rectF3.top - bm.M(f3));
                int u0 = eyb.u0(eyb.la, yd2Var.ic);
                Paint paint = this.k;
                paint.setColor(u0);
                paint.setAlpha((int) (i10 * 255.0f));
                paint.setShadowLayer(bm.O(1.0f), 0.0f, bm.O(0.33f), hp2.o(-16777216, (int) (27.0f * i10)));
                canvas.drawPath(this.l, paint);
                canvas.clipPath(this.l);
                vub vubVar = this.u;
                if (vubVar != null) {
                    f6 = 20.0f;
                    arrayList = arrayList2;
                    vubVar.c(rectF3.left + bm.M(17.0f), rectF3.top + bm.M(20.0f), i10, eyb.u0(eyb.A6, yd2Var.ic), canvas);
                    canvas2 = canvas;
                } else {
                    canvas2 = canvas;
                    f6 = 20.0f;
                    arrayList = arrayList2;
                }
                float d = this.t.d(this.s);
                float M3 = (rectF3.left + bm.M(7.0f)) - this.n;
                float M4 = bm.M(9.0f) + this.m;
                int floor = (int) Math.floor(((rectF3.left - min) - M3) / M4);
                int ceil = (int) Math.ceil((rectF3.right - M3) / M4);
                boolean z3 = false;
                if (d < 1.0f) {
                    int max2 = Math.max(0, floor);
                    float f30 = 0.1f;
                    while (max2 < Math.min(ceil + 1, arrayList.size())) {
                        xk1 xk1Var = (xk1) arrayList.get(max2);
                        canvas2.save();
                        canvas2.translate((max2 * M4) + M3, rectF3.bottom - bm.M(99.0f));
                        int i11 = this.m;
                        float f31 = (1.0f - d) * i10;
                        ad0[] ad0VarArr = xk1Var.b;
                        float f32 = f20;
                        boolean z4 = xk1Var.g;
                        boolean z5 = z3;
                        Drawable drawable = xk1Var.h;
                        int i12 = i9;
                        ImageReceiver[] imageReceiverArr = xk1Var.c;
                        float f33 = M4;
                        yd2 yd2Var2 = xk1Var.a;
                        int i13 = floor;
                        e61 e61Var = xk1Var.n;
                        int i14 = ceil;
                        vub vubVar2 = xk1Var.k;
                        int i15 = max2;
                        Paint paint2 = xk1Var.j;
                        canvas2.save();
                        ArrayList arrayList3 = arrayList;
                        float a = e61Var.a(0.075f);
                        float f34 = i11;
                        float f35 = f34 / f5;
                        canvas2.scale(a, a, f35, bm.M(99.0f) / f5);
                        Paint paint3 = xk1Var.i;
                        paint3.setStrokeWidth(bm.M(2.66f));
                        paint3.setColor(eyb.u0(eyb.la, yd2Var2.ic));
                        int length = imageReceiverArr.length - 1;
                        while (length >= 0) {
                            int i16 = length;
                            float length2 = (f35 - (((imageReceiverArr.length - 1) * bm.M(7.0f)) / f5)) + (bm.M(7.0f) * i16);
                            float M5 = (bm.M(54.0f) / f5) + bm.M(10.0f);
                            boolean z6 = z4;
                            RectF rectF5 = rectF3;
                            if (imageReceiverArr.length > i12) {
                                canvas2.drawCircle(length2, M5, bm.M(54.0f) / f5, paint3);
                            }
                            imageReceiverArr[i16].i0(length2 - (bm.M(54.0f) / f5), M5 - (bm.M(54.0f) / f5), bm.M(54.0f), bm.M(54.0f));
                            imageReceiverArr[i16].setAlpha(f31);
                            imageReceiverArr[i16].h(canvas2, null);
                            length = i16 - 1;
                            z4 = z6;
                            rectF3 = rectF5;
                            yd2Var = yd2Var;
                            i12 = 1;
                        }
                        yd2 yd2Var3 = yd2Var;
                        RectF rectF6 = rectF3;
                        boolean z7 = z4;
                        if (vubVar2 != null) {
                            vubVar2.p = i11 - bm.M(32.0f);
                            if (drawable != null) {
                                f15 = 17.0f;
                            } else {
                                f15 = f4;
                            }
                            float j = vubVar2.j() + bm.M(f15);
                            float M6 = bm.M(1.0f) + bm.M(54.0f) + bm.M(10.0f);
                            f9 = 32.0f;
                            bm.P.set((f34 - j) / f5, M6 - bm.M(14.33f), (f34 + j) / f5, M6);
                            if (!xk1Var.m) {
                                if (z7) {
                                    paint2.setColor(eyb.s(eyb.u0(eyb.la, yd2Var2.ic), eyb.p1(0.85f, eyb.u0(eyb.s6, yd2Var2.ic))));
                                    xk1Var.m = true;
                                } else {
                                    Drawable drawable2 = imageReceiverArr[z5 ? 1 : 0].n0;
                                    if (drawable2 instanceof BitmapDrawable) {
                                        Bitmap bitmap = ((BitmapDrawable) drawable2).getBitmap();
                                        try {
                                            int pixel = bitmap.getPixel(bitmap.getWidth() / 2, bitmap.getHeight() - 2);
                                            fArr = new float[3];
                                            hp2.c(Color.red(pixel), Color.green(pixel), Color.blue(pixel), fArr);
                                            f17 = fArr[1];
                                        } catch (Exception e) {
                                            z2 = true;
                                            cg4.g(e, true);
                                        }
                                        if (f17 > 0.05f && f17 < 0.95f) {
                                            float f36 = fArr[i2];
                                            if (f36 > 0.02f && f36 < 0.98f) {
                                                fArr[1] = 0.25f;
                                                if (eyb.I.o()) {
                                                    f19 = 0.35f;
                                                } else {
                                                    f19 = 0.65f;
                                                }
                                                fArr[i2] = f19;
                                                paint2.setColor(hp2.a(fArr));
                                                z2 = true;
                                                xk1Var.m = z2;
                                            }
                                        }
                                        fArr[1] = f32;
                                        if (eyb.I.o()) {
                                            f18 = 0.38f;
                                        } else {
                                            f18 = 0.7f;
                                        }
                                        fArr[i2] = f18;
                                        paint2.setColor(hp2.a(fArr));
                                        z2 = true;
                                        xk1Var.m = z2;
                                    } else if (!xk1Var.l) {
                                        try {
                                            int b = ad0VarArr[z5 ? 1 : 0].b();
                                            ad0 ad0Var = ad0VarArr[z5 ? 1 : 0];
                                            boolean z8 = ad0Var.g;
                                            int i17 = ad0Var.e;
                                            if (z8) {
                                                f16 = 0.95f;
                                                cyb i18 = eyb.I.i(z5);
                                                dyb dybVar = eyb.I;
                                                if (i18 != null) {
                                                    i7 = i18.c;
                                                } else {
                                                    i7 = 0;
                                                }
                                                i17 = eyb.y(dybVar, i7, i17);
                                            } else {
                                                f16 = 0.95f;
                                            }
                                            int f37 = hp2.f(0.5f, b, i17);
                                            float[] fArr2 = new float[3];
                                            hp2.c(Color.red(f37), Color.green(f37), Color.blue(f37), fArr2);
                                            float f38 = fArr2[1];
                                            if (f38 > 0.05f && f38 < f16) {
                                                fArr2[1] = Utilities.i(f38 - 0.06f, 0.4f, f32);
                                                fArr2[i2] = Utilities.i(fArr2[i2] - 0.08f, 0.5f, 0.2f);
                                            } else {
                                                fArr2[i2] = Utilities.i(fArr2[i2] - f30, 0.6f, 0.3f);
                                            }
                                            paint2.setColor(hp2.a(fArr2));
                                            z = true;
                                        } catch (Exception e2) {
                                            z = true;
                                            cg4.g(e2, true);
                                        }
                                        xk1Var.l = z;
                                    }
                                }
                            }
                            RectF rectF7 = bm.P;
                            canvas2.drawRoundRect(rectF7, bm.M(f4), bm.M(f4), paint2);
                            rectF7.inset((-bm.M(1.0f)) / f5, (-bm.M(1.0f)) / f5);
                            paint3.setStrokeWidth(bm.M(1.0f));
                            canvas2.drawRoundRect(rectF7, bm.M(f4), bm.M(f4), paint3);
                        } else {
                            f9 = 32.0f;
                        }
                        canvas2.restore();
                        int i19 = this.m;
                        TextPaint textPaint = xk1Var.d;
                        canvas2.save();
                        float a2 = e61Var.a(0.075f);
                        float f39 = i19;
                        canvas2.scale(a2, a2, f39 / f5, bm.M(99.0f) / f5);
                        StaticLayout staticLayout = xk1Var.f;
                        if (staticLayout != null && staticLayout.getWidth() == i19) {
                            i3 = i2;
                        } else {
                            CharSequence charSequence = xk1Var.e;
                            i3 = i2;
                            xk1Var.f = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i19).setMaxLines(i3).setEllipsize(TextUtils.TruncateAt.END).setBreakStrategy(0).setAlignment(Layout.Alignment.ALIGN_CENTER).build();
                        }
                        if (xk1Var.f != null) {
                            canvas2.save();
                            canvas2.translate((i19 - xk1Var.f.getWidth()) / f5, bm.M(66.33f));
                            i4 = 1;
                            if (imageReceiverArr.length <= 1) {
                                textPaint.setColor(eyb.u0(eyb.Pc, yd2Var2.ic));
                            } else {
                                textPaint.setColor(eyb.u0(eyb.s6, yd2Var2.ic));
                            }
                            textPaint.setAlpha((int) (textPaint.getAlpha() * f31));
                            xk1Var.f.draw(canvas2);
                            canvas2.restore();
                        } else {
                            i4 = 1;
                        }
                        if (vubVar2 != null) {
                            vubVar2.p = i19 - bm.M(f9);
                            if (drawable != null) {
                                f11 = 17.0f;
                            } else {
                                f11 = f4;
                            }
                            float j2 = (f39 - (vubVar2.j() + bm.M(f11))) / f5;
                            float M7 = bm.M(54.0f) + bm.M(4.165f);
                            if (drawable != null) {
                                if (z7) {
                                    f13 = vubVar2.j() + bm.M(1.33f);
                                } else {
                                    f13 = 0.0f;
                                }
                                int M8 = (int) (f13 + j2 + bm.M(3.0f));
                                int w = (int) qs9.w(drawable.getIntrinsicHeight(), f5, 0.625f, M7);
                                if (z7) {
                                    f14 = vubVar2.j() + bm.M(1.33f);
                                } else {
                                    f14 = 0.0f;
                                }
                                drawable.setBounds(M8, w, (int) ((drawable.getIntrinsicWidth() * 0.625f) + f14 + j2 + bm.M(3.0f)), (int) o40.B(drawable.getIntrinsicHeight(), 2.0f, 0.625f, M7));
                                drawable.draw(canvas2);
                            }
                            vub vubVar3 = xk1Var.k;
                            if (!z7) {
                                f12 = 12.66f;
                            } else {
                                f12 = 4.0f;
                            }
                            float M9 = bm.M(f12) + j2;
                            Canvas canvas3 = canvas2;
                            f10 = f30;
                            i5 = i13;
                            i6 = i14;
                            vubVar3.c(M9, M7, f31, -1, canvas3);
                            canvas2 = canvas3;
                        } else {
                            f10 = f30;
                            i5 = i13;
                            i6 = i14;
                        }
                        canvas2.restore();
                        canvas2.restore();
                        max2 = i15 + 1;
                        floor = i5;
                        ceil = i6;
                        f30 = f10;
                        i2 = i3;
                        i9 = i4;
                        M4 = f33;
                        arrayList = arrayList3;
                        rectF3 = rectF6;
                        yd2Var = yd2Var3;
                        f20 = 0.0f;
                        z3 = false;
                        f5 = 2.0f;
                    }
                    f7 = f30;
                    f8 = 0.02f;
                } else {
                    f7 = 0.1f;
                    f8 = 0.02f;
                }
                float f40 = M4;
                int i20 = ceil;
                yd2 yd2Var4 = yd2Var;
                RectF rectF8 = rectF3;
                int i21 = floor;
                if (d > 0.0f) {
                    this.q.rewind();
                    for (int max3 = Math.max(0, i21); max3 < i20; max3++) {
                        Path path = this.q;
                        float f41 = (max3 * f40) + M3;
                        float f42 = this.m;
                        Path.Direction direction = Path.Direction.CW;
                        path.addCircle((f42 / 2.0f) + f41, (bm.M(54.0f) / 2.0f) + bm.M(10.0f), bm.M(54.0f) / 2.0f, direction);
                        float f43 = f42 * 0.4f;
                        RectF rectF9 = bm.P;
                        rectF9.set(ds1.y(f42, f43, 2.0f, f41), bm.M(69.0f), jo4.f(f42, f43, 2.0f, f41), bm.M(79.0f));
                        path.addRoundRect(rectF9, bm.M(3.0f), bm.M(3.0f), direction);
                        float f44 = f42 * 0.35f;
                        rectF9.set(ds1.y(f42, f44, 2.0f, f41), bm.M(83.0f), jo4.f(f42, f44, 2.0f, f41), bm.M(91.0f));
                        path.addRoundRect(rectF9, bm.M(2.5f), bm.M(2.5f), direction);
                    }
                    if (this.r == null) {
                        oh6 oh6Var = new oh6();
                        this.r = oh6Var;
                        oh6Var.m(this.q);
                        this.r.D = false;
                    }
                    int u02 = eyb.u0(eyb.A6, yd2Var4.ic);
                    this.r.h(eyb.p1(0.05f, u02), eyb.p1(0.15f, u02), eyb.p1(f7, u02), eyb.p1(0.3f, u02));
                    oh6 oh6Var2 = this.r;
                    oh6Var2.t = 1.5f;
                    oh6Var2.setAlpha((int) (d * 255.0f));
                    canvas2.save();
                    rectF = rectF8;
                    canvas2.translate(0.0f, rectF.bottom - bm.M(99.0f));
                    this.r.draw(canvas2);
                    canvas2.restore();
                } else {
                    rectF = rectF8;
                }
                float a3 = this.x.a(f8);
                float M10 = rectF.right - bm.M(f6);
                float M11 = rectF.top + bm.M(f6);
                canvas2.save();
                canvas2.scale(a3, a3, M10, M11);
                Paint paint4 = this.y;
                paint4.setStrokeWidth(bm.M(1.33f));
                canvas2.drawLine(M10 - bm.M(4.0f), M11 - bm.M(4.0f), M10 + bm.M(4.0f), M11 + bm.M(4.0f), paint4);
                canvas.drawLine(M10 - bm.M(4.0f), M11 + bm.M(4.0f), M10 + bm.M(4.0f), M11 - bm.M(4.0f), paint4);
                this.w.set(M10 - bm.M(12.0f), M11 - bm.M(12.0f), M10 + bm.M(12.0f), M11 + bm.M(12.0f));
                canvas.restore();
                canvas.restore();
            }
        }
    }

    public final boolean d() {
        if (this.d.i1 && this.p.size() > 0) {
            return true;
        }
        return false;
    }

    public final void e(bb7 bb7Var) {
        StaticLayout staticLayout;
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean z;
        int i;
        TLObject tLObject;
        TLObject tLObject2;
        TLObject tLObject3;
        int i2;
        int i3;
        this.b = bb7Var.K1;
        this.d = bb7Var;
        this.c = bb7.B0(bb7Var.k);
        mj7.s1(this.b).M0(Long.valueOf(-this.c));
        this.e = -this.c;
        Typeface o = bm.o();
        TextPaint textPaint = this.f;
        textPaint.setTypeface(o);
        textPaint.setTextSize(bm.M(14.0f));
        int i4 = eyb.Tc;
        yd2 yd2Var = this.a;
        textPaint.setColor(eyb.u0(i4, yd2Var.ic));
        this.g = new StaticLayout(ii6.M0(2131752357, null), textPaint, this.d.m1(), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        this.h = staticLayout.getWidth();
        this.i = 0.0f;
        for (int i5 = 0; i5 < this.g.getLineCount(); i5++) {
            this.h = Math.min(this.h, this.g.getLineLeft(i5));
            this.i = Math.max(this.i, this.g.getLineRight(i5));
        }
        this.j = this.g.getHeight();
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.y;
        paint.setStyle(style);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setColor(eyb.u0(eyb.Q5, yd2Var.ic));
        yd2Var.v0 = bm.M(14.66f) + this.j;
        int i6 = 0;
        while (true) {
            arrayList = this.p;
            if (i6 >= arrayList.size()) {
                break;
            }
            xk1 xk1Var = (xk1) arrayList.get(i6);
            int i7 = 0;
            while (true) {
                ImageReceiver[] imageReceiverArr = xk1Var.c;
                if (i7 < imageReceiverArr.length) {
                    imageReceiverArr[i7].K();
                    i7++;
                }
            }
            i6++;
        }
        arrayList.clear();
        mi7 L0 = mj7.s1(this.b).L0(this.c);
        if (L0 != null) {
            arrayList2 = new ArrayList(L0.b);
        } else {
            arrayList2 = new ArrayList();
        }
        int i8 = 0;
        while (i8 < arrayList2.size()) {
            TLObject tLObject4 = (TLObject) arrayList2.get(i8);
            if ((tLObject4 instanceof TLRPC.Chat) && !bf2.r0((TLRPC.Chat) tLObject4)) {
                arrayList2.remove(i8);
                i8--;
            }
            i8++;
        }
        if (!arrayList2.isEmpty() && (glc.h(this.b).p() || arrayList2.size() != 1)) {
            z = false;
        } else {
            z = true;
        }
        this.s = z;
        if (!z) {
            int size = arrayList2.size();
            if (!glc.h(this.b).p() && L0.c > 0) {
                size = Math.min(size - 1, mj7.s1(this.b).n4.Z1.f());
            }
            int min = Math.min(size, 10);
            for (int i9 = 0; i9 < min; i9++) {
                arrayList.add(new xk1(yd2Var, (TLObject) arrayList2.get(i9)));
            }
            if (min < arrayList2.size()) {
                if (min >= 0 && min < arrayList2.size()) {
                    tLObject = (TLObject) arrayList2.get(min);
                } else {
                    tLObject = null;
                }
                if (min >= 0 && (i3 = min + 1) < arrayList2.size()) {
                    tLObject2 = (TLObject) arrayList2.get(i3);
                } else {
                    tLObject2 = null;
                }
                if (min >= 0 && (i2 = min + 2) < arrayList2.size()) {
                    tLObject3 = (TLObject) arrayList2.get(i2);
                } else {
                    tLObject3 = null;
                }
                arrayList.add(new xk1(yd2Var, new TLObject[]{tLObject, tLObject2, tLObject3}, (arrayList2.size() + L0.c) - min));
            }
        }
        if (this.u == null) {
            if (this.c > 0) {
                i = 2131744953;
            } else {
                i = 2131744951;
            }
            vub vubVar = new vub(ii6.M0(i, null), 14.0f, bm.o());
            vubVar.o = true;
            this.u = vubVar;
        }
        if (d()) {
            yd2Var.v0 = bm.M(144.0f) + yd2Var.v0;
            this.k.setColor(eyb.u0(eyb.la, yd2Var.ic));
        }
        float size2 = ((arrayList.size() - 1) * bm.M(9.0f)) + (arrayList.size() * this.m);
        this.o = size2;
        this.n = Utilities.i(this.n, size2, 0.0f);
    }
}

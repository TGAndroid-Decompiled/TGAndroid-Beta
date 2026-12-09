package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class zd2 {
    public final vd2 a;
    public int b;
    public hl2 c;
    public String d;
    public q6d e;
    public Drawable f;
    public int g = -1;

    public zd2(vd2 vd2Var) {
        this.a = vd2Var;
    }

    public final void a(Canvas canvas) {
        vd2 vd2Var = this.a;
        hm hmVar = vd2Var.T0;
        j37 j37Var = vd2Var.hc;
        Drawable drawable = (Drawable) j37Var.d;
        if (drawable == null) {
            drawable = k10.e((Context) j37Var.b, 2131231653);
            j37Var.d = drawable;
        }
        int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
        int intrinsicHeight = (int) (drawable.getIntrinsicHeight() * 0.8f);
        int y = (int) nq1.y(hmVar.N0, intrinsicWidth, 2.0f, hmVar.L0);
        int interpolation = (int) ((((hmVar.O0 / 2.0f) - intrinsicHeight) + hmVar.M0) - ((1.0f - t63.k.getInterpolation(hmVar.i1)) * bm.M(16.0f)));
        drawable.setAlpha((int) (Math.min(1.0f, hmVar.i1 * 5.0f) * 255.0f));
        drawable.setBounds(y, interpolation, intrinsicWidth + y, intrinsicHeight + interpolation);
        drawable.draw(canvas);
        if (hmVar.i1 < 1.0f) {
            vd2Var.invalidate();
        }
    }

    public final void b(Canvas canvas) {
        int i;
        float f;
        float f2;
        float f3;
        String C;
        float abs;
        float f4;
        RectF rectF;
        float f5;
        vd2 vd2Var;
        ImageReceiver imageReceiver;
        ce2 ce2Var;
        float f6;
        float f7;
        float f8;
        int i2;
        vd2 vd2Var2 = this.a;
        int i3 = vd2Var2.c6;
        ImageReceiver imageReceiver2 = vd2Var2.H7;
        ce2 ce2Var2 = vd2Var2.xb;
        RectF rectF2 = vd2Var2.e4;
        hm hmVar = vd2Var2.T0;
        if (vd2Var2.g3 != null) {
            if (vd2Var2.S5.P3()) {
                nwb.H2.setColor(nwb.w0(nwb.Wc, vd2Var2.fc));
                TextPaint textPaint = nwb.I2;
                if (vd2Var2.y2()) {
                    i2 = nwb.Cc;
                } else {
                    i2 = nwb.Bc;
                }
                textPaint.setColor(nwb.w0(i2, vd2Var2.fc));
            } else {
                nwb.H2.setColor(nwb.w0(nwb.Vc, vd2Var2.fc));
                TextPaint textPaint2 = nwb.I2;
                if (vd2Var2.y2()) {
                    i = nwb.Ae;
                } else {
                    i = nwb.ze;
                }
                textPaint2.setColor(nwb.w0(i, vd2Var2.fc));
            }
            if (pa7.o1(vd2Var2.S5.k) instanceof TLRPC.TL_messageMediaGeoLive) {
                int x = (int) (hmVar.x() + bm.M(30.0f));
                if (vd2Var2.j3 && !ce2Var2.j) {
                    ce2Var2.l = null;
                    ce2Var2.n = null;
                    ce2Var2.o = null;
                    vd2Var = vd2Var2;
                    imageReceiver = imageReceiver2;
                    f3 = 2.0f;
                    f = 1.0f;
                    f2 = 255.0f;
                } else {
                    vd2Var2.V9 = true;
                    StaticLayout staticLayout = vd2Var2.g3;
                    StaticLayout staticLayout2 = vd2Var2.z3;
                    f = 1.0f;
                    boolean z = false;
                    if (ce2Var2.j) {
                        float f9 = ce2Var2.m;
                        String str = ce2Var2.l;
                        staticLayout = ce2Var2.n;
                        StaticLayout staticLayout3 = ce2Var2.o;
                        f2 = 255.0f;
                        abs = f9;
                        f4 = 1.0f - ce2Var2.L1;
                        C = str;
                        staticLayout2 = staticLayout3;
                        f3 = 2.0f;
                    } else {
                        f2 = 255.0f;
                        if (pa7.o1(vd2Var2.S5.k).period == Integer.MAX_VALUE) {
                            C = "";
                            f4 = 1.0f;
                            abs = 1.0f;
                            f3 = 2.0f;
                            z = true;
                        } else {
                            f3 = 2.0f;
                            C = kh6.C(Math.abs(pa7.o1(vd2Var2.S5.k).period - (ConnectionsManager.getInstance(i3).getCurrentTime() - vd2Var2.S5.k.date)));
                            abs = 1.0f - (Math.abs(ConnectionsManager.getInstance(i3).getCurrentTime() - vd2Var2.S5.k.date) / pa7.o1(vd2Var2.S5.k).period);
                            f4 = 1.0f;
                        }
                    }
                    float f10 = f4;
                    rectF2.set(hmVar.w() - bm.M(43.0f), x - bm.M(15.0f), hmVar.w() - bm.M(13.0f), bm.M(15.0f) + x);
                    if (vd2Var2.S5.P3()) {
                        Paint paint = nwb.l2;
                        int i4 = nwb.Mb;
                        paint.setColor(nwb.w0(i4, vd2Var2.fc));
                        nwb.F2.setColor(nwb.w0(i4, vd2Var2.fc));
                    } else {
                        Paint paint2 = nwb.l2;
                        int i5 = nwb.ud;
                        paint2.setColor(nwb.w0(i5, vd2Var2.fc));
                        nwb.F2.setColor(nwb.w0(i5, vd2Var2.fc));
                    }
                    int alpha = nwb.H2.getAlpha();
                    int alpha2 = nwb.I2.getAlpha();
                    int alpha3 = nwb.F2.getAlpha();
                    int i6 = (f10 > 1.0f ? 1 : (f10 == 1.0f ? 0 : -1));
                    if (i6 != 0) {
                        f5 = 50.0f;
                        rectF = rectF2;
                        nwb.H2.setAlpha((int) (alpha * f10));
                        nwb.I2.setAlpha((int) (alpha2 * f10));
                        nwb.F2.setAlpha((int) (alpha3 * f10));
                        canvas.save();
                        canvas.translate(0.0f, (-bm.M(50.0f)) * ce2Var2.L1);
                    } else {
                        rectF = rectF2;
                        f5 = 50.0f;
                    }
                    nwb.l2.setAlpha((int) (f10 * f5));
                    StaticLayout staticLayout4 = staticLayout2;
                    canvas.drawCircle(rectF.centerX(), rectF.centerY(), bm.M(15.0f), nwb.l2);
                    nwb.l2.setAlpha((int) (f10 * f2));
                    StaticLayout staticLayout5 = staticLayout;
                    vd2Var = vd2Var2;
                    imageReceiver = imageReceiver2;
                    RectF rectF3 = rectF;
                    canvas.drawArc(rectF3, -90.0f, abs * (-360.0f), false, nwb.l2);
                    if (z) {
                        if (this.f == null) {
                            this.f = vd2Var.getContext().getResources().getDrawable(2131231135).mutate();
                        }
                        if (nwb.F2.getColor() != this.g) {
                            Drawable drawable = this.f;
                            int color = nwb.F2.getColor();
                            this.g = color;
                            drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
                        }
                        ce2Var = ce2Var2;
                        f6 = abs;
                        this.f.setBounds(nq1.A(2, (int) rectF3.centerX(), this.f), nq1.z(2, (int) rectF3.centerY(), this.f), nq1.x(2, (int) rectF3.centerX(), this.f), nq1.k(2, (int) rectF3.centerY(), this.f));
                        this.f.draw(canvas);
                    } else {
                        ce2Var = ce2Var2;
                        f6 = abs;
                        float measureText = nwb.F2.measureText(C);
                        int length = C.length();
                        if (length > 4) {
                            f7 = 0.75f;
                        } else if (length > 3) {
                            f7 = 0.85f;
                        } else {
                            f7 = 1.0f;
                        }
                        canvas.save();
                        canvas.scale(f7, f7, rectF3.centerX(), rectF3.centerY());
                        canvas.drawText(C, rectF3.centerX() - (measureText / f3), bm.M(4.0f) + x, nwb.F2);
                        canvas.restore();
                    }
                    if (staticLayout5 != null && staticLayout4 != null) {
                        canvas.save();
                        canvas.translate(hmVar.L0 + bm.M(10.0f), hmVar.x() + bm.M(10.0f));
                        staticLayout5.draw(canvas);
                        canvas.translate(0.0f, bm.M(23.0f));
                        staticLayout4.draw(canvas);
                        canvas.restore();
                    }
                    if (i6 != 0) {
                        nwb.H2.setAlpha(alpha);
                        nwb.I2.setAlpha(alpha2);
                        nwb.F2.setAlpha(alpha3);
                        canvas.restore();
                    }
                    ce2 ce2Var3 = ce2Var;
                    ce2Var3.m = f6;
                    ce2Var3.l = C;
                    ce2Var3.n = staticLayout5;
                    ce2Var3.o = staticLayout4;
                }
                if (hmVar.G()) {
                    f8 = f;
                } else {
                    f8 = hmVar.i1;
                }
                if (f8 > 0.0f) {
                    if (hmVar.E() || hmVar.G()) {
                        int M = (int) (((hmVar.N0 / f3) + hmVar.L0) - bm.M(31.0f));
                        int M2 = (int) ((((hmVar.O0 / f3) + hmVar.M0) - bm.M(38.0f)) - ((f - t63.k.getInterpolation(f8)) * bm.M(16.0f)));
                        j37 j37Var = vd2Var.hc;
                        Drawable drawable2 = (Drawable) j37Var.c;
                        if (drawable2 == null) {
                            drawable2 = k10.e((Context) j37Var.b, 2131231641);
                            j37Var.c = drawable2;
                        }
                        rg0.r(M, M2, drawable2);
                        float f11 = f8 * 5.0f;
                        drawable2.setAlpha((int) (Math.min(f, f11) * f2));
                        drawable2.draw(canvas);
                        ImageReceiver imageReceiver3 = imageReceiver;
                        imageReceiver3.i0(bm.M(5.0f) + M, bm.M(5.0f) + M2, bm.M(52.0f), bm.M(52.0f));
                        imageReceiver3.setAlpha(Math.min(1.0f, f11));
                        imageReceiver3.h(canvas, null);
                        return;
                    }
                    return;
                }
                return;
            }
            canvas.save();
            canvas.translate(hmVar.L0 + bm.M(6.0f), hmVar.x() + bm.M(8.0f));
            vd2Var2.g3.draw(canvas);
            if (vd2Var2.z3 != null) {
                canvas.translate(0.0f, bm.M(21.0f));
                vd2Var2.z3.draw(canvas);
            }
            canvas.restore();
        }
    }
}

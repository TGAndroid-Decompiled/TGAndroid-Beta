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
public final class xd2 {
    public final td2 a;
    public int b;
    public hl2 c;
    public String d;
    public g6d e;
    public Drawable f;
    public int g = -1;

    public xd2(td2 td2Var) {
        this.a = td2Var;
    }

    public final void a(Canvas canvas) {
        td2 td2Var = this.a;
        gm gmVar = td2Var.T0;
        x27 x27Var = td2Var.hc;
        Drawable drawable = (Drawable) x27Var.d;
        if (drawable == null) {
            drawable = j10.e((Context) x27Var.b, 2131231653);
            x27Var.d = drawable;
        }
        int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
        int intrinsicHeight = (int) (drawable.getIntrinsicHeight() * 0.8f);
        int y = (int) kq1.y(gmVar.N0, intrinsicWidth, 2.0f, gmVar.L0);
        int interpolation = (int) ((((gmVar.O0 / 2.0f) - intrinsicHeight) + gmVar.M0) - ((1.0f - r63.k.getInterpolation(gmVar.i1)) * am.M(16.0f)));
        drawable.setAlpha((int) (Math.min(1.0f, gmVar.i1 * 5.0f) * 255.0f));
        drawable.setBounds(y, interpolation, intrinsicWidth + y, intrinsicHeight + interpolation);
        drawable.draw(canvas);
        if (gmVar.i1 < 1.0f) {
            td2Var.invalidate();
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
        td2 td2Var;
        ImageReceiver imageReceiver;
        ae2 ae2Var;
        float f6;
        float f7;
        float f8;
        int i2;
        td2 td2Var2 = this.a;
        int i3 = td2Var2.c6;
        ImageReceiver imageReceiver2 = td2Var2.H7;
        ae2 ae2Var2 = td2Var2.xb;
        RectF rectF2 = td2Var2.e4;
        gm gmVar = td2Var2.T0;
        if (td2Var2.g3 != null) {
            if (td2Var2.S5.P3()) {
                jwb.H2.setColor(jwb.w0(jwb.Wc, td2Var2.fc));
                TextPaint textPaint = jwb.I2;
                if (td2Var2.B2()) {
                    i2 = jwb.Cc;
                } else {
                    i2 = jwb.Bc;
                }
                textPaint.setColor(jwb.w0(i2, td2Var2.fc));
            } else {
                jwb.H2.setColor(jwb.w0(jwb.Vc, td2Var2.fc));
                TextPaint textPaint2 = jwb.I2;
                if (td2Var2.B2()) {
                    i = jwb.Ae;
                } else {
                    i = jwb.ze;
                }
                textPaint2.setColor(jwb.w0(i, td2Var2.fc));
            }
            if (ca7.o1(td2Var2.S5.k) instanceof TLRPC.TL_messageMediaGeoLive) {
                int x = (int) (gmVar.x() + am.M(30.0f));
                if (td2Var2.j3 && !ae2Var2.j) {
                    ae2Var2.l = null;
                    ae2Var2.n = null;
                    ae2Var2.o = null;
                    td2Var = td2Var2;
                    imageReceiver = imageReceiver2;
                    f3 = 2.0f;
                    f = 1.0f;
                    f2 = 255.0f;
                } else {
                    td2Var2.V9 = true;
                    StaticLayout staticLayout = td2Var2.g3;
                    StaticLayout staticLayout2 = td2Var2.z3;
                    f = 1.0f;
                    boolean z = false;
                    if (ae2Var2.j) {
                        float f9 = ae2Var2.m;
                        String str = ae2Var2.l;
                        staticLayout = ae2Var2.n;
                        StaticLayout staticLayout3 = ae2Var2.o;
                        f2 = 255.0f;
                        abs = f9;
                        f4 = 1.0f - ae2Var2.L1;
                        C = str;
                        staticLayout2 = staticLayout3;
                        f3 = 2.0f;
                    } else {
                        f2 = 255.0f;
                        if (ca7.o1(td2Var2.S5.k).period == Integer.MAX_VALUE) {
                            C = "";
                            f4 = 1.0f;
                            abs = 1.0f;
                            f3 = 2.0f;
                            z = true;
                        } else {
                            f3 = 2.0f;
                            C = jh6.C(Math.abs(ca7.o1(td2Var2.S5.k).period - (ConnectionsManager.getInstance(i3).getCurrentTime() - td2Var2.S5.k.date)));
                            abs = 1.0f - (Math.abs(ConnectionsManager.getInstance(i3).getCurrentTime() - td2Var2.S5.k.date) / ca7.o1(td2Var2.S5.k).period);
                            f4 = 1.0f;
                        }
                    }
                    float f10 = f4;
                    rectF2.set(gmVar.w() - am.M(43.0f), x - am.M(15.0f), gmVar.w() - am.M(13.0f), am.M(15.0f) + x);
                    if (td2Var2.S5.P3()) {
                        Paint paint = jwb.l2;
                        int i4 = jwb.Mb;
                        paint.setColor(jwb.w0(i4, td2Var2.fc));
                        jwb.F2.setColor(jwb.w0(i4, td2Var2.fc));
                    } else {
                        Paint paint2 = jwb.l2;
                        int i5 = jwb.ud;
                        paint2.setColor(jwb.w0(i5, td2Var2.fc));
                        jwb.F2.setColor(jwb.w0(i5, td2Var2.fc));
                    }
                    int alpha = jwb.H2.getAlpha();
                    int alpha2 = jwb.I2.getAlpha();
                    int alpha3 = jwb.F2.getAlpha();
                    int i6 = (f10 > 1.0f ? 1 : (f10 == 1.0f ? 0 : -1));
                    if (i6 != 0) {
                        f5 = 50.0f;
                        rectF = rectF2;
                        jwb.H2.setAlpha((int) (alpha * f10));
                        jwb.I2.setAlpha((int) (alpha2 * f10));
                        jwb.F2.setAlpha((int) (alpha3 * f10));
                        canvas.save();
                        canvas.translate(0.0f, (-am.M(50.0f)) * ae2Var2.L1);
                    } else {
                        rectF = rectF2;
                        f5 = 50.0f;
                    }
                    jwb.l2.setAlpha((int) (f10 * f5));
                    StaticLayout staticLayout4 = staticLayout2;
                    canvas.drawCircle(rectF.centerX(), rectF.centerY(), am.M(15.0f), jwb.l2);
                    jwb.l2.setAlpha((int) (f10 * f2));
                    StaticLayout staticLayout5 = staticLayout;
                    td2Var = td2Var2;
                    imageReceiver = imageReceiver2;
                    RectF rectF3 = rectF;
                    canvas.drawArc(rectF3, -90.0f, abs * (-360.0f), false, jwb.l2);
                    if (z) {
                        if (this.f == null) {
                            this.f = td2Var.getContext().getResources().getDrawable(2131231135).mutate();
                        }
                        if (jwb.F2.getColor() != this.g) {
                            Drawable drawable = this.f;
                            int color = jwb.F2.getColor();
                            this.g = color;
                            drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
                        }
                        ae2Var = ae2Var2;
                        f6 = abs;
                        this.f.setBounds(kq1.A(2, (int) rectF3.centerX(), this.f), kq1.z(2, (int) rectF3.centerY(), this.f), kq1.x(2, (int) rectF3.centerX(), this.f), kq1.k(2, (int) rectF3.centerY(), this.f));
                        this.f.draw(canvas);
                    } else {
                        ae2Var = ae2Var2;
                        f6 = abs;
                        float measureText = jwb.F2.measureText(C);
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
                        canvas.drawText(C, rectF3.centerX() - (measureText / f3), am.M(4.0f) + x, jwb.F2);
                        canvas.restore();
                    }
                    if (staticLayout5 != null && staticLayout4 != null) {
                        canvas.save();
                        canvas.translate(gmVar.L0 + am.M(10.0f), gmVar.x() + am.M(10.0f));
                        staticLayout5.draw(canvas);
                        canvas.translate(0.0f, am.M(23.0f));
                        staticLayout4.draw(canvas);
                        canvas.restore();
                    }
                    if (i6 != 0) {
                        jwb.H2.setAlpha(alpha);
                        jwb.I2.setAlpha(alpha2);
                        jwb.F2.setAlpha(alpha3);
                        canvas.restore();
                    }
                    ae2 ae2Var3 = ae2Var;
                    ae2Var3.m = f6;
                    ae2Var3.l = C;
                    ae2Var3.n = staticLayout5;
                    ae2Var3.o = staticLayout4;
                }
                if (gmVar.G()) {
                    f8 = f;
                } else {
                    f8 = gmVar.i1;
                }
                if (f8 > 0.0f) {
                    if (gmVar.E() || gmVar.G()) {
                        int M = (int) (((gmVar.N0 / f3) + gmVar.L0) - am.M(31.0f));
                        int M2 = (int) ((((gmVar.O0 / f3) + gmVar.M0) - am.M(38.0f)) - ((f - r63.k.getInterpolation(f8)) * am.M(16.0f)));
                        x27 x27Var = td2Var.hc;
                        Drawable drawable2 = (Drawable) x27Var.c;
                        if (drawable2 == null) {
                            drawable2 = j10.e((Context) x27Var.b, 2131231641);
                            x27Var.c = drawable2;
                        }
                        rg0.s(M, M2, drawable2);
                        float f11 = f8 * 5.0f;
                        drawable2.setAlpha((int) (Math.min(f, f11) * f2));
                        drawable2.draw(canvas);
                        ImageReceiver imageReceiver3 = imageReceiver;
                        imageReceiver3.i0(am.M(5.0f) + M, am.M(5.0f) + M2, am.M(52.0f), am.M(52.0f));
                        imageReceiver3.setAlpha(Math.min(1.0f, f11));
                        imageReceiver3.h(canvas, null);
                        return;
                    }
                    return;
                }
                return;
            }
            canvas.save();
            canvas.translate(gmVar.L0 + am.M(6.0f), gmVar.x() + am.M(8.0f));
            td2Var2.g3.draw(canvas);
            if (td2Var2.z3 != null) {
                canvas.translate(0.0f, am.M(21.0f));
                td2Var2.z3.draw(canvas);
            }
            canvas.restore();
        }
    }
}

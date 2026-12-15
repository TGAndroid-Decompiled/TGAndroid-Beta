package defpackage;

import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.SparseIntArray;
public final class yzb implements yxb {
    public yxb a;
    public final SparseIntArray b = new SparseIntArray();
    public final vha c;
    public final TextPaint d;
    public final TextPaint e;
    public final TextPaint f;
    public final w0c g;
    public final w0c h;

    public yzb(w0c w0cVar) {
        this.h = w0cVar;
        this.g = w0cVar;
        vha vhaVar = new vha();
        this.c = vhaVar;
        TextPaint textPaint = new TextPaint();
        this.d = textPaint;
        TextPaint textPaint2 = new TextPaint();
        this.e = textPaint2;
        TextPaint textPaint3 = new TextPaint();
        this.f = textPaint3;
        textPaint.setTextSize(bm.M(Math.max(16, goa.S0) - 2));
        textPaint2.setTextSize(bm.M(Math.max(16, goa.S0) - 2));
        textPaint3.setTextSize(bm.M(15.0f));
        textPaint3.setTypeface(bm.o());
        vhaVar.i(3).c.a(1073741824);
        if (vhaVar.f != Integer.MAX_VALUE) {
            vhaVar.f = Integer.MAX_VALUE;
            vhaVar.j++;
        }
    }

    @Override
    public final boolean a() {
        o0c o0cVar = this.h.r1;
        if (o0cVar != null) {
            return o0cVar.a();
        }
        o0c o0cVar2 = this.g.r1;
        if (o0cVar2 != null) {
            return o0cVar2.a();
        }
        yxb yxbVar = this.a;
        if (yxbVar != null) {
            return yxbVar.a();
        }
        return cyb.I.o();
    }

    @Override
    public final ColorFilter b() {
        return cyb.p3;
    }

    @Override
    public final Paint c(String str) {
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1490966183:
                if (str.equals("paintChatActionText2")) {
                    c = 0;
                    break;
                }
                break;
            case 561929466:
                if (str.equals("paintChatActionBackground")) {
                    c = 1;
                    break;
                }
                break;
            case 1712385955:
                if (str.equals("paintChatBotButton")) {
                    c = 2;
                    break;
                }
                break;
            case 1897339317:
                if (str.equals("paintChatActionBackgroundSelected")) {
                    c = 3;
                    break;
                }
                break;
            case 2030114297:
                if (str.equals("paintChatActionText")) {
                    c = 4;
                    break;
                }
                break;
        }
        vha vhaVar = this.c;
        switch (c) {
            case 0:
                return this.e;
            case 1:
                return vhaVar.c(1);
            case 2:
                return this.f;
            case 3:
                return vhaVar.c(2);
            case 4:
                return this.d;
            default:
                yxb yxbVar = this.a;
                if (yxbVar != null) {
                    return yxbVar.c(str);
                }
                return cyb.U0(str);
        }
    }

    @Override
    public final vha d() {
        return this.c;
    }

    @Override
    public final boolean e() {
        return goa.C0;
    }

    @Override
    public final int f(int i) {
        return i(i);
    }

    @Override
    public final boolean g() {
        yxb yxbVar = this.a;
        if (yxbVar != null) {
            return yxbVar.g();
        }
        return cyb.X.e();
    }

    @Override
    public final Drawable getDrawable(String str) {
        yxb yxbVar = this.a;
        if (yxbVar != null) {
            return yxbVar.getDrawable(str);
        }
        return cyb.P0(str);
    }

    @Override
    public final int i(int i) {
        yxb yxbVar = this.a;
        if (yxbVar != null) {
            return yxbVar.i(i);
        }
        return cyb.v0(null, i, false);
    }

    @Override
    public final int k(int i) {
        yxb yxbVar = this.a;
        if (yxbVar != null) {
            return yxbVar.k(i);
        }
        return i(i);
    }

    public final void l(Drawable drawable, Drawable drawable2, Float f) {
        Bitmap bitmap;
        r89 r89Var;
        float f2;
        float f3;
        float f4;
        float f5;
        int i = cyb.Wc;
        int i2 = i(i);
        int i3 = i(cyb.Xc);
        if (drawable == null) {
            drawable = drawable2;
        }
        boolean z = drawable instanceof xn7;
        TextPaint textPaint = this.e;
        TextPaint textPaint2 = this.d;
        vha vhaVar = this.c;
        if ((z || (drawable instanceof BitmapDrawable)) && ye6.e(32)) {
            if (z) {
                xn7 xn7Var = (xn7) drawable;
                bitmap = xn7Var.h;
                r89Var = new r89(xn7Var, (byte) 17);
            } else if (drawable instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable).getBitmap();
                r89Var = null;
            } else {
                bitmap = null;
                r89Var = null;
            }
            vhaVar.h(bitmap, r89Var);
            textPaint2.setColor(-1);
            textPaint.setColor(-1);
            textPaint2.linkColor = -1;
            this.f.setColor(-1);
        } else {
            vhaVar.h(null, null);
            int i4 = cyb.Tc;
            textPaint2.setColor(i(i4));
            textPaint.setColor(i(i4));
            textPaint2.linkColor = i(cyb.Uc);
        }
        vhaVar.i(1).c.a(i2);
        vhaVar.i(2).c.a(i3);
        int i5 = 0;
        if (vhaVar.a[0].g != null && (this.b.indexOfKey(i) < 0 || z || (drawable instanceof BitmapDrawable))) {
            ColorMatrix colorMatrix = new ColorMatrix();
            if (z) {
                float f6 = -0.06f;
                if (((xn7) drawable).s >= 0.0f) {
                    colorMatrix.setSaturation(1.6f);
                    if (a()) {
                        f5 = 0.97f;
                    } else {
                        f5 = 0.92f;
                    }
                    bm.o2(colorMatrix, f5);
                    if (a()) {
                        f6 = 0.12f;
                    }
                    bm.h(colorMatrix, f6);
                } else {
                    colorMatrix.setSaturation(1.1f);
                    if (a()) {
                        f4 = 0.4f;
                    } else {
                        f4 = 0.8f;
                    }
                    bm.o2(colorMatrix, f4);
                    if (a()) {
                        f6 = 0.08f;
                    }
                    bm.h(colorMatrix, f6);
                }
            } else {
                colorMatrix.setSaturation(1.6f);
                if (a()) {
                    f2 = 0.9f;
                } else {
                    f2 = 0.84f;
                }
                bm.o2(colorMatrix, f2);
                if (a()) {
                    f3 = -0.04f;
                } else {
                    f3 = 0.06f;
                }
                bm.h(colorMatrix, f3);
            }
            if (z) {
                float f7 = ((xn7) drawable).s;
                if (f != null) {
                    f7 = f.floatValue();
                }
                if (f7 >= 0.0f) {
                    colorMatrix.setSaturation(1.8f);
                    bm.o2(colorMatrix, 0.97f);
                    bm.h(colorMatrix, 0.03f);
                } else {
                    colorMatrix.setSaturation(0.5f);
                    bm.o2(colorMatrix, 0.35f);
                    bm.h(colorMatrix, 0.03f);
                }
            } else {
                colorMatrix.setSaturation(1.6f);
                bm.o2(colorMatrix, 0.97f);
                bm.h(colorMatrix, 0.06f);
            }
            vhaVar.f(1, colorMatrix, 255);
            ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
            bm.o2(colorMatrix2, 0.85f);
            vhaVar.f(2, colorMatrix2, 255);
        } else {
            vhaVar.f(1, null, 255);
            vhaVar.f(2, null, 255);
        }
        if (g()) {
            i5 = 352321536;
        }
        if (vhaVar.g != i5) {
            vhaVar.g = i5;
            vhaVar.j++;
        }
    }

    @Override
    public final yxb h() {
        return this;
    }

    @Override
    public final void j(int i, int i2) {
    }
}

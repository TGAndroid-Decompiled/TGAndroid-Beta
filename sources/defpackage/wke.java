package defpackage;

import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.SparseIntArray;
public final class wke implements wie {
    public wie a;
    public final SparseIntArray b = new SparseIntArray();
    public final bha c;
    public final TextPaint d;
    public final TextPaint e;
    public final TextPaint f;
    public final ple g;
    public final ple h;

    public wke(ple pleVar) {
        this.h = pleVar;
        this.g = pleVar;
        bha bhaVar = new bha();
        this.c = bhaVar;
        TextPaint textPaint = new TextPaint();
        this.d = textPaint;
        TextPaint textPaint2 = new TextPaint();
        this.e = textPaint2;
        TextPaint textPaint3 = new TextPaint();
        this.f = textPaint3;
        textPaint.setTextSize(nm.M(Math.max(16, fna.S0) - 2));
        textPaint2.setTextSize(nm.M(Math.max(16, fna.S0) - 2));
        textPaint3.setTextSize(nm.M(15.0f));
        textPaint3.setTypeface(nm.o());
        bhaVar.i(3).c.a(1073741824);
        if (bhaVar.f != Integer.MAX_VALUE) {
            bhaVar.f = Integer.MAX_VALUE;
            bhaVar.j++;
        }
    }

    @Override
    public final boolean a() {
        ile ileVar = this.h.u1;
        if (ileVar != null) {
            return ileVar.a();
        }
        ile ileVar2 = this.g.u1;
        if (ileVar2 != null) {
            return ileVar2.a();
        }
        wie wieVar = this.a;
        if (wieVar != null) {
            return wieVar.a();
        }
        return aje.I.o();
    }

    @Override
    public final ColorFilter b() {
        return aje.p3;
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
        bha bhaVar = this.c;
        switch (c) {
            case 0:
                return this.e;
            case 1:
                return bhaVar.c(1);
            case 2:
                return this.f;
            case 3:
                return bhaVar.c(2);
            case 4:
                return this.d;
            default:
                wie wieVar = this.a;
                if (wieVar != null) {
                    return wieVar.c(str);
                }
                return aje.W0(str);
        }
    }

    @Override
    public final bha d() {
        return this.c;
    }

    @Override
    public final boolean e() {
        return fna.B0;
    }

    @Override
    public final int f(int i) {
        return h(i);
    }

    @Override
    public final boolean g() {
        wie wieVar = this.a;
        if (wieVar != null) {
            return wieVar.g();
        }
        return aje.X.e();
    }

    @Override
    public final Drawable getDrawable(String str) {
        wie wieVar = this.a;
        if (wieVar != null) {
            return wieVar.getDrawable(str);
        }
        return aje.R0(str);
    }

    @Override
    public final int h(int i) {
        wie wieVar = this.a;
        if (wieVar != null) {
            return wieVar.h(i);
        }
        return aje.v0(null, i, false);
    }

    @Override
    public final int j(int i) {
        wie wieVar = this.a;
        if (wieVar != null) {
            return wieVar.j(i);
        }
        return h(i);
    }

    public final void k(Drawable drawable, Drawable drawable2, Float f) {
        Bitmap bitmap;
        ph8 ph8Var;
        float f2;
        float f3;
        float f4;
        float f5;
        int i = aje.Wc;
        int h = h(i);
        int h2 = h(aje.Xc);
        if (drawable == null) {
            drawable = drawable2;
        }
        boolean z = drawable instanceof wn7;
        TextPaint textPaint = this.e;
        TextPaint textPaint2 = this.d;
        bha bhaVar = this.c;
        if ((z || (drawable instanceof BitmapDrawable)) && crh.e(32)) {
            if (z) {
                wn7 wn7Var = (wn7) drawable;
                bitmap = wn7Var.h;
                ph8Var = new ph8(wn7Var, (byte) 26);
            } else if (drawable instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable).getBitmap();
                ph8Var = null;
            } else {
                bitmap = null;
                ph8Var = null;
            }
            bhaVar.h(bitmap, ph8Var);
            textPaint2.setColor(-1);
            textPaint.setColor(-1);
            textPaint2.linkColor = -1;
            this.f.setColor(-1);
        } else {
            bhaVar.h(null, null);
            int i2 = aje.Tc;
            textPaint2.setColor(h(i2));
            textPaint.setColor(h(i2));
            textPaint2.linkColor = h(aje.Uc);
        }
        bhaVar.i(1).c.a(h);
        bhaVar.i(2).c.a(h2);
        int i3 = 0;
        if (bhaVar.a[0].g != null && (this.b.indexOfKey(i) < 0 || z || (drawable instanceof BitmapDrawable))) {
            ColorMatrix colorMatrix = new ColorMatrix();
            if (z) {
                float f6 = -0.06f;
                if (((wn7) drawable).s >= 0.0f) {
                    colorMatrix.setSaturation(1.6f);
                    if (a()) {
                        f5 = 0.97f;
                    } else {
                        f5 = 0.92f;
                    }
                    nm.p2(colorMatrix, f5);
                    if (a()) {
                        f6 = 0.12f;
                    }
                    nm.h(colorMatrix, f6);
                } else {
                    colorMatrix.setSaturation(1.1f);
                    if (a()) {
                        f4 = 0.4f;
                    } else {
                        f4 = 0.8f;
                    }
                    nm.p2(colorMatrix, f4);
                    if (a()) {
                        f6 = 0.08f;
                    }
                    nm.h(colorMatrix, f6);
                }
            } else {
                colorMatrix.setSaturation(1.6f);
                if (a()) {
                    f2 = 0.9f;
                } else {
                    f2 = 0.84f;
                }
                nm.p2(colorMatrix, f2);
                if (a()) {
                    f3 = -0.04f;
                } else {
                    f3 = 0.06f;
                }
                nm.h(colorMatrix, f3);
            }
            if (z) {
                float f7 = ((wn7) drawable).s;
                if (f != null) {
                    f7 = f.floatValue();
                }
                if (f7 >= 0.0f) {
                    colorMatrix.setSaturation(1.8f);
                    nm.p2(colorMatrix, 0.97f);
                    nm.h(colorMatrix, 0.03f);
                } else {
                    colorMatrix.setSaturation(0.5f);
                    nm.p2(colorMatrix, 0.35f);
                    nm.h(colorMatrix, 0.03f);
                }
            } else {
                colorMatrix.setSaturation(1.6f);
                nm.p2(colorMatrix, 0.97f);
                nm.h(colorMatrix, 0.06f);
            }
            bhaVar.f(1, colorMatrix, 255);
            ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
            nm.p2(colorMatrix2, 0.85f);
            bhaVar.f(2, colorMatrix2, 255);
        } else {
            bhaVar.f(1, null, 255);
            bhaVar.f(2, null, 255);
        }
        if (g()) {
            i3 = 352321536;
        }
        if (bhaVar.g != i3) {
            bhaVar.g = i3;
            bhaVar.j++;
        }
    }

    @Override
    public final void i(int i, int i2) {
    }
}

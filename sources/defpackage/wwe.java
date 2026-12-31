package defpackage;

import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.SparseIntArray;
public final class wwe implements wue {
    public wue a;
    public final SparseIntArray b = new SparseIntArray();
    public final oca c;
    public final TextPaint d;
    public final TextPaint e;
    public final TextPaint f;
    public final kxe g;
    public final kxe h;

    public wwe(kxe kxeVar) {
        this.h = kxeVar;
        this.g = kxeVar;
        oca ocaVar = new oca();
        this.c = ocaVar;
        TextPaint textPaint = new TextPaint();
        this.d = textPaint;
        TextPaint textPaint2 = new TextPaint();
        this.e = textPaint2;
        TextPaint textPaint3 = new TextPaint();
        this.f = textPaint3;
        textPaint.setTextSize(pm.M(Math.max(16, oia.S0) - 2));
        textPaint2.setTextSize(pm.M(Math.max(16, oia.S0) - 2));
        textPaint3.setTextSize(pm.M(15.0f));
        textPaint3.setTypeface(pm.o());
        ocaVar.i(3).c.a(1073741824);
        if (ocaVar.f != Integer.MAX_VALUE) {
            ocaVar.f = Integer.MAX_VALUE;
            ocaVar.j++;
        }
    }

    @Override
    public final boolean a() {
        gxe gxeVar = this.h.u1;
        if (gxeVar != null) {
            return gxeVar.a();
        }
        gxe gxeVar2 = this.g.u1;
        if (gxeVar2 != null) {
            return gxeVar2.a();
        }
        wue wueVar = this.a;
        if (wueVar != null) {
            return wueVar.a();
        }
        return ave.I.o();
    }

    @Override
    public final ColorFilter b() {
        return ave.p3;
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
        oca ocaVar = this.c;
        switch (c) {
            case 0:
                return this.e;
            case 1:
                return ocaVar.c(1);
            case 2:
                return this.f;
            case 3:
                return ocaVar.c(2);
            case 4:
                return this.d;
            default:
                wue wueVar = this.a;
                if (wueVar != null) {
                    return wueVar.c(str);
                }
                return ave.W0(str);
        }
    }

    @Override
    public final oca d() {
        return this.c;
    }

    @Override
    public final boolean e() {
        return oia.B0;
    }

    @Override
    public final int f(int i) {
        return h(i);
    }

    @Override
    public final boolean g() {
        wue wueVar = this.a;
        if (wueVar != null) {
            return wueVar.g();
        }
        return ave.X.e();
    }

    @Override
    public final Drawable getDrawable(String str) {
        wue wueVar = this.a;
        if (wueVar != null) {
            return wueVar.getDrawable(str);
        }
        return ave.R0(str);
    }

    @Override
    public final int h(int i) {
        wue wueVar = this.a;
        if (wueVar != null) {
            return wueVar.h(i);
        }
        return ave.v0(null, i, false);
    }

    @Override
    public final int j(int i) {
        wue wueVar = this.a;
        if (wueVar != null) {
            return wueVar.j(i);
        }
        return h(i);
    }

    public final void k(Drawable drawable, Drawable drawable2, Float f) {
        Bitmap bitmap;
        w6b w6bVar;
        float f2;
        float f3;
        float f4;
        float f5;
        int i = ave.Wc;
        int h = h(i);
        int h2 = h(ave.Xc);
        if (drawable == null) {
            drawable = drawable2;
        }
        boolean z = drawable instanceof vk7;
        TextPaint textPaint = this.e;
        TextPaint textPaint2 = this.d;
        oca ocaVar = this.c;
        if ((z || (drawable instanceof BitmapDrawable)) && a3i.e(32)) {
            if (z) {
                vk7 vk7Var = (vk7) drawable;
                bitmap = vk7Var.h;
                w6bVar = new w6b(vk7Var, (byte) 4);
            } else if (drawable instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable).getBitmap();
                w6bVar = null;
            } else {
                bitmap = null;
                w6bVar = null;
            }
            ocaVar.h(bitmap, w6bVar);
            textPaint2.setColor(-1);
            textPaint.setColor(-1);
            textPaint2.linkColor = -1;
            this.f.setColor(-1);
        } else {
            ocaVar.h(null, null);
            int i2 = ave.Tc;
            textPaint2.setColor(h(i2));
            textPaint.setColor(h(i2));
            textPaint2.linkColor = h(ave.Uc);
        }
        ocaVar.i(1).c.a(h);
        ocaVar.i(2).c.a(h2);
        int i3 = 0;
        if (ocaVar.a[0].g != null && (this.b.indexOfKey(i) < 0 || z || (drawable instanceof BitmapDrawable))) {
            ColorMatrix colorMatrix = new ColorMatrix();
            if (z) {
                float f6 = -0.06f;
                if (((vk7) drawable).s >= 0.0f) {
                    colorMatrix.setSaturation(1.6f);
                    if (a()) {
                        f5 = 0.97f;
                    } else {
                        f5 = 0.92f;
                    }
                    pm.p2(colorMatrix, f5);
                    if (a()) {
                        f6 = 0.12f;
                    }
                    pm.h(colorMatrix, f6);
                } else {
                    colorMatrix.setSaturation(1.1f);
                    if (a()) {
                        f4 = 0.4f;
                    } else {
                        f4 = 0.8f;
                    }
                    pm.p2(colorMatrix, f4);
                    if (a()) {
                        f6 = 0.08f;
                    }
                    pm.h(colorMatrix, f6);
                }
            } else {
                colorMatrix.setSaturation(1.6f);
                if (a()) {
                    f2 = 0.9f;
                } else {
                    f2 = 0.84f;
                }
                pm.p2(colorMatrix, f2);
                if (a()) {
                    f3 = -0.04f;
                } else {
                    f3 = 0.06f;
                }
                pm.h(colorMatrix, f3);
            }
            if (z) {
                float f7 = ((vk7) drawable).s;
                if (f != null) {
                    f7 = f.floatValue();
                }
                if (f7 >= 0.0f) {
                    colorMatrix.setSaturation(1.8f);
                    pm.p2(colorMatrix, 0.97f);
                    pm.h(colorMatrix, 0.03f);
                } else {
                    colorMatrix.setSaturation(0.5f);
                    pm.p2(colorMatrix, 0.35f);
                    pm.h(colorMatrix, 0.03f);
                }
            } else {
                colorMatrix.setSaturation(1.6f);
                pm.p2(colorMatrix, 0.97f);
                pm.h(colorMatrix, 0.06f);
            }
            ocaVar.f(1, colorMatrix, 255);
            ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
            pm.p2(colorMatrix2, 0.85f);
            ocaVar.f(2, colorMatrix2, 255);
        } else {
            ocaVar.f(1, null, 255);
            ocaVar.f(2, null, 255);
        }
        if (g()) {
            i3 = 352321536;
        }
        if (ocaVar.g != i3) {
            ocaVar.g = i3;
            ocaVar.j++;
        }
    }

    @Override
    public final void i(int i, int i2) {
    }
}

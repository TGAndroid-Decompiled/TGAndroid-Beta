package defpackage;

import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.SparseIntArray;
public final class z8c implements z6c {
    public z6c a;
    public final SparseIntArray b = new SparseIntArray();
    public final mqa c;
    public final TextPaint d;
    public final TextPaint e;
    public final TextPaint f;
    public final y9c g;
    public final y9c h;

    public z8c(y9c y9cVar) {
        this.h = y9cVar;
        this.g = y9cVar;
        mqa mqaVar = new mqa();
        this.c = mqaVar;
        TextPaint textPaint = new TextPaint();
        this.d = textPaint;
        TextPaint textPaint2 = new TextPaint();
        this.e = textPaint2;
        TextPaint textPaint3 = new TextPaint();
        this.f = textPaint3;
        textPaint.setTextSize(cn.M(Math.max(16, xwa.S0) - 2));
        textPaint2.setTextSize(cn.M(Math.max(16, xwa.S0) - 2));
        textPaint3.setTextSize(cn.M(15.0f));
        textPaint3.setTypeface(cn.o());
        mqaVar.i(3).c.a(1073741824);
        if (mqaVar.f != Integer.MAX_VALUE) {
            mqaVar.f = Integer.MAX_VALUE;
            mqaVar.j++;
        }
    }

    @Override
    public final boolean a() {
        q9c q9cVar = this.h.u1;
        if (q9cVar != null) {
            return q9cVar.a();
        }
        q9c q9cVar2 = this.g.u1;
        if (q9cVar2 != null) {
            return q9cVar2.a();
        }
        z6c z6cVar = this.a;
        if (z6cVar != null) {
            return z6cVar.a();
        }
        return d7c.I.o();
    }

    @Override
    public final ColorFilter b() {
        return d7c.p3;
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
        mqa mqaVar = this.c;
        switch (c) {
            case 0:
                return this.e;
            case 1:
                return mqaVar.c(1);
            case 2:
                return this.f;
            case 3:
                return mqaVar.c(2);
            case 4:
                return this.d;
            default:
                z6c z6cVar = this.a;
                if (z6cVar != null) {
                    return z6cVar.c(str);
                }
                return d7c.W0(str);
        }
    }

    @Override
    public final mqa d() {
        return this.c;
    }

    @Override
    public final boolean e() {
        return xwa.B0;
    }

    @Override
    public final int f(int i) {
        return h(i);
    }

    @Override
    public final boolean g() {
        z6c z6cVar = this.a;
        if (z6cVar != null) {
            return z6cVar.g();
        }
        return d7c.X.e();
    }

    @Override
    public final Drawable getDrawable(String str) {
        z6c z6cVar = this.a;
        if (z6cVar != null) {
            return z6cVar.getDrawable(str);
        }
        return d7c.R0(str);
    }

    @Override
    public final int h(int i) {
        z6c z6cVar = this.a;
        if (z6cVar != null) {
            return z6cVar.h(i);
        }
        return d7c.v0(null, i, false);
    }

    @Override
    public final int j(int i) {
        z6c z6cVar = this.a;
        if (z6cVar != null) {
            return z6cVar.j(i);
        }
        return h(i);
    }

    public final void k(Drawable drawable, Drawable drawable2, Float f) {
        Bitmap bitmap;
        ap8 ap8Var;
        float f2;
        float f3;
        float f4;
        float f5;
        int i = d7c.Wc;
        int h = h(i);
        int h2 = h(d7c.Xc);
        if (drawable == null) {
            drawable = drawable2;
        }
        boolean z = drawable instanceof pu7;
        TextPaint textPaint = this.e;
        TextPaint textPaint2 = this.d;
        mqa mqaVar = this.c;
        if ((z || (drawable instanceof BitmapDrawable)) && ml6.e(32)) {
            if (z) {
                pu7 pu7Var = (pu7) drawable;
                bitmap = pu7Var.h;
                ap8Var = new ap8(pu7Var, (byte) 26);
            } else if (drawable instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable).getBitmap();
                ap8Var = null;
            } else {
                bitmap = null;
                ap8Var = null;
            }
            mqaVar.h(bitmap, ap8Var);
            textPaint2.setColor(-1);
            textPaint.setColor(-1);
            textPaint2.linkColor = -1;
            this.f.setColor(-1);
        } else {
            mqaVar.h(null, null);
            int i2 = d7c.Tc;
            textPaint2.setColor(h(i2));
            textPaint.setColor(h(i2));
            textPaint2.linkColor = h(d7c.Uc);
        }
        mqaVar.i(1).c.a(h);
        mqaVar.i(2).c.a(h2);
        int i3 = 0;
        if (mqaVar.a[0].g != null && (this.b.indexOfKey(i) < 0 || z || (drawable instanceof BitmapDrawable))) {
            ColorMatrix colorMatrix = new ColorMatrix();
            if (z) {
                float f6 = -0.06f;
                if (((pu7) drawable).s >= 0.0f) {
                    colorMatrix.setSaturation(1.6f);
                    if (a()) {
                        f5 = 0.97f;
                    } else {
                        f5 = 0.92f;
                    }
                    cn.p2(colorMatrix, f5);
                    if (a()) {
                        f6 = 0.12f;
                    }
                    cn.h(colorMatrix, f6);
                } else {
                    colorMatrix.setSaturation(1.1f);
                    if (a()) {
                        f4 = 0.4f;
                    } else {
                        f4 = 0.8f;
                    }
                    cn.p2(colorMatrix, f4);
                    if (a()) {
                        f6 = 0.08f;
                    }
                    cn.h(colorMatrix, f6);
                }
            } else {
                colorMatrix.setSaturation(1.6f);
                if (a()) {
                    f2 = 0.9f;
                } else {
                    f2 = 0.84f;
                }
                cn.p2(colorMatrix, f2);
                if (a()) {
                    f3 = -0.04f;
                } else {
                    f3 = 0.06f;
                }
                cn.h(colorMatrix, f3);
            }
            if (z) {
                float f7 = ((pu7) drawable).s;
                if (f != null) {
                    f7 = f.floatValue();
                }
                if (f7 >= 0.0f) {
                    colorMatrix.setSaturation(1.8f);
                    cn.p2(colorMatrix, 0.97f);
                    cn.h(colorMatrix, 0.03f);
                } else {
                    colorMatrix.setSaturation(0.5f);
                    cn.p2(colorMatrix, 0.35f);
                    cn.h(colorMatrix, 0.03f);
                }
            } else {
                colorMatrix.setSaturation(1.6f);
                cn.p2(colorMatrix, 0.97f);
                cn.h(colorMatrix, 0.06f);
            }
            mqaVar.f(1, colorMatrix, 255);
            ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
            cn.p2(colorMatrix2, 0.85f);
            mqaVar.f(2, colorMatrix2, 255);
        } else {
            mqaVar.f(1, null, 255);
            mqaVar.f(2, null, 255);
        }
        if (g()) {
            i3 = 352321536;
        }
        if (mqaVar.g != i3) {
            mqaVar.g = i3;
            mqaVar.j++;
        }
    }

    @Override
    public final void i(int i, int i2) {
    }
}

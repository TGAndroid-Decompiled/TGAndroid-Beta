package defpackage;

import android.text.Editable;
import android.text.style.CharacterStyle;
import android.view.Surface;
public final class w01 implements h11, nx3, ov2 {
    public final byte a;
    public final Object b;
    public final int c;
    public final int d;
    public final Object e;

    public w01(ox3 ox3Var, int i, int i2, c92 c92Var) {
        this.a = (byte) 2;
        this.b = ox3Var;
        this.c = i;
        this.d = i2;
        this.e = c92Var;
    }

    @Override
    public final void a(String str) {
        ox3 ox3Var = (ox3) this.b;
        c92 c92Var = (c92) this.e;
        Editable text = ox3Var.getText();
        int i = this.c;
        int i2 = this.d;
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) text.getSpans(i, i2, CharacterStyle.class);
        if (characterStyleArr != null && characterStyleArr.length > 0) {
            for (CharacterStyle characterStyle : characterStyleArr) {
                if (!(characterStyle instanceof nn) && !(characterStyle instanceof xb9)) {
                    int spanStart = text.getSpanStart(characterStyle);
                    int spanEnd = text.getSpanEnd(characterStyle);
                    text.removeSpan(characterStyle);
                    if (spanStart < i) {
                        text.setSpan(characterStyle, spanStart, i, 33);
                    }
                    if (spanEnd > i2) {
                        text.setSpan(characterStyle, i2, spanEnd, 33);
                    }
                }
            }
        }
        try {
            text.setSpan(ox3Var.C(str), i, i2, 33);
        } catch (Exception unused) {
        }
        mx3 mx3Var = ox3Var.X1;
        if (mx3Var != null) {
            mx3Var.l();
        }
        if (c92Var != null) {
            c92Var.run();
        }
    }

    @Override
    public final void accept(Object obj) {
        f77 f77Var = (f77) this.b;
        Surface surface = (Surface) this.e;
        sq8 sq8Var = (sq8) obj;
        ((l57) f77Var.a.get()).getClass();
        if (surface == null) {
            sq8Var.Q(null);
            f77Var.n = null;
            return;
        }
        d77 d77Var = new d77(surface, this.c, this.d);
        f77Var.n = d77Var;
        sq8Var.Q(d77Var);
    }

    @Override
    public final void b(g11 g11Var) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                p11 p11Var = (p11) obj2;
                p11Var.a.j(new z01(p11Var, this.c, (f11) obj, this.d, g11Var, (byte) 1), 0L);
                return;
            default:
                p11 p11Var2 = (p11) obj2;
                p11Var2.a.j(new z01(p11Var2, this.c, (k11) obj, this.d, g11Var, (byte) 0), 0L);
                return;
        }
    }

    public w01(p11 p11Var, int i, Object obj, int i2, byte b) {
        this.a = b;
        this.b = p11Var;
        this.c = i;
        this.e = obj;
        this.d = i2;
    }

    public w01(f77 f77Var, Surface surface, int i, int i2) {
        this.a = (byte) 3;
        this.b = f77Var;
        this.e = surface;
        this.c = i;
        this.d = i2;
    }
}

package defpackage;

import android.text.Editable;
import android.text.style.CharacterStyle;
import android.view.Surface;
public final class x11 implements i21, n04, fy2 {
    public final byte a;
    public final Object b;
    public final int c;
    public final int d;
    public final Object e;

    public x11(o04 o04Var, int i, int i2, bb2 bb2Var) {
        this.a = (byte) 2;
        this.b = o04Var;
        this.c = i;
        this.d = i2;
        this.e = bb2Var;
    }

    @Override
    public final void a(String str) {
        o04 o04Var = (o04) this.b;
        bb2 bb2Var = (bb2) this.e;
        Editable text = o04Var.getText();
        int i = this.c;
        int i2 = this.d;
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) text.getSpans(i, i2, CharacterStyle.class);
        if (characterStyleArr != null && characterStyleArr.length > 0) {
            for (CharacterStyle characterStyle : characterStyleArr) {
                if (!(characterStyle instanceof ao) && !(characterStyle instanceof fj9)) {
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
            text.setSpan(o04Var.C(str), i, i2, 33);
        } catch (Exception unused) {
        }
        m04 m04Var = o04Var.X1;
        if (m04Var != null) {
            m04Var.h();
        }
        if (bb2Var != null) {
            bb2Var.run();
        }
    }

    @Override
    public final void accept(Object obj) {
        uc7 uc7Var = (uc7) this.b;
        Surface surface = (Surface) this.e;
        kx8 kx8Var = (kx8) obj;
        ((ab7) uc7Var.a.get()).getClass();
        if (surface == null) {
            kx8Var.Q(null);
            uc7Var.n = null;
            return;
        }
        sc7 sc7Var = new sc7(surface, this.c, this.d);
        uc7Var.n = sc7Var;
        kx8Var.Q(sc7Var);
    }

    @Override
    public final void b(h21 h21Var) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                q21 q21Var = (q21) obj2;
                q21Var.a.j(new a21(q21Var, this.c, (g21) obj, this.d, h21Var, (byte) 1), 0L);
                return;
            default:
                q21 q21Var2 = (q21) obj2;
                q21Var2.a.j(new a21(q21Var2, this.c, (l21) obj, this.d, h21Var, (byte) 0), 0L);
                return;
        }
    }

    public x11(q21 q21Var, int i, Object obj, int i2, byte b) {
        this.a = b;
        this.b = q21Var;
        this.c = i;
        this.e = obj;
        this.d = i2;
    }

    public x11(uc7 uc7Var, Surface surface, int i, int i2) {
        this.a = (byte) 3;
        this.b = uc7Var;
        this.e = surface;
        this.c = i;
        this.d = i2;
    }
}

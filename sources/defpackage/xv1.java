package defpackage;

import android.text.style.CharacterStyle;
import android.view.View;
public final class xv1 extends l31 {
    public final byte d = 0;
    public final View e;
    public final Object f;

    public xv1(aw1 aw1Var, fo1 fo1Var) {
        this.f = aw1Var;
        this.e = fo1Var;
    }

    @Override
    public final void c(boolean z) {
        byte b = this.d;
        View view = this.e;
        switch (b) {
            case 0:
                if (!z) {
                    cn.h3(new dl1(this, (fo1) view, (byte) 22), 250L);
                    return;
                }
                return;
            default:
                if (!z) {
                    cn.h3(new j57((vj6) view, (byte) 27), 240L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void d() {
        byte b = this.d;
        Object obj = this.f;
        View view = this.e;
        switch (b) {
            case 0:
                gw1 gw1Var = ((aw1) obj).a;
                fo1 fo1Var = (fo1) view;
                gw1Var.U.Fc = fo1Var.getMessageObject().i1();
                yx1 yx1Var = gw1Var.U;
                yx1Var.Gc = 4;
                yx1Var.Hc = null;
                fo1Var.getMessageObject().r = true;
                fo1Var.invalidate();
                return;
            default:
                ((vj6) view).setLoading((CharacterStyle) obj);
                return;
        }
    }

    public xv1(vj6 vj6Var, CharacterStyle characterStyle) {
        this.e = vj6Var;
        this.f = characterStyle;
    }
}

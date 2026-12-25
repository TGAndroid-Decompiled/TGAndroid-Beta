package defpackage;

import android.text.style.CharacterStyle;
import android.view.View;
public final class vv1 extends j31 {
    public final byte d = 1;
    public final View e;
    public final Object f;

    public vv1(yv1 yv1Var, do1 do1Var) {
        this.f = yv1Var;
        this.e = do1Var;
    }

    @Override
    public final void c(boolean z) {
        byte b = this.d;
        View view = this.e;
        switch (b) {
            case 0:
                if (!z) {
                    cn.h3(new bl1(this, (do1) view, (byte) 22), 250L);
                    return;
                }
                return;
            default:
                if (!z) {
                    cn.h3(new r17((tj6) view, (byte) 29), 240L);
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
                ew1 ew1Var = ((yv1) obj).a;
                do1 do1Var = (do1) view;
                ew1Var.U.Fc = do1Var.getMessageObject().i1();
                wx1 wx1Var = ew1Var.U;
                wx1Var.Gc = 4;
                wx1Var.Hc = null;
                do1Var.getMessageObject().r = true;
                do1Var.invalidate();
                return;
            default:
                ((tj6) view).setLoading((CharacterStyle) obj);
                return;
        }
    }

    public vv1(tj6 tj6Var, CharacterStyle characterStyle) {
        this.e = tj6Var;
        this.f = characterStyle;
    }
}

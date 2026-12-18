package defpackage;

import android.text.style.CharacterStyle;
import android.view.View;
public final class zu1 extends k21 {
    public final byte d = 0;
    public final View e;
    public final Object f;

    public zu1(cv1 cv1Var, hn1 hn1Var) {
        this.f = cv1Var;
        this.e = hn1Var;
    }

    @Override
    public final void c(boolean z) {
        byte b = this.d;
        View view = this.e;
        switch (b) {
            case 0:
                if (!z) {
                    cm.g3(new bl1(this, (hn1) view, (byte) 21), 250L);
                    return;
                }
                return;
            default:
                if (!z) {
                    cm.g3(new vf7((mi6) view, (byte) 21), 240L);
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
                iv1 iv1Var = ((cv1) obj).a;
                hn1 hn1Var = (hn1) view;
                iv1Var.U.Bc = hn1Var.getMessageObject().f1();
                zw1 zw1Var = iv1Var.U;
                zw1Var.Cc = 4;
                zw1Var.Dc = null;
                hn1Var.getMessageObject().r = true;
                hn1Var.invalidate();
                return;
            default:
                ((mi6) view).setLoading((CharacterStyle) obj);
                return;
        }
    }

    public zu1(mi6 mi6Var, CharacterStyle characterStyle) {
        this.e = mi6Var;
        this.f = characterStyle;
    }
}

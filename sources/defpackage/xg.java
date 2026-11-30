package defpackage;

import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class xg implements View.OnClickListener {
    public final byte a = 1;
    public final int[] b;
    public final Object c;
    public final Object d;
    public final KeyEvent.Callback e;
    public final ViewGroup f;
    public final Object h;
    public final Object n;
    public final Object r;

    public xg(FrameLayout frameLayout, kqb kqbVar, nx0 nx0Var, FrameLayout frameLayout2, int[] iArr, String[] strArr, int[] iArr2, va7 va7Var) {
        this.c = frameLayout;
        this.d = kqbVar;
        this.e = nx0Var;
        this.f = frameLayout2;
        this.b = iArr;
        this.h = strArr;
        this.n = iArr2;
        this.r = va7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.r;
        Object obj2 = this.n;
        Object obj3 = this.h;
        int[] iArr = this.b;
        ViewGroup viewGroup = this.f;
        KeyEvent.Callback callback = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                gs3 gs3Var = (gs3) obj2;
                wbd wbdVar = (wbd) obj;
                ((boolean[]) obj5)[0] = false;
                int i = iArr[0];
                hu3 hu3Var = (hu3) gs3Var.c;
                int i2 = gs3Var.a;
                int i3 = gs3Var.b;
                Editable text = hu3Var.getText();
                ?? obj6 = new Object();
                obj6.a |= 128;
                obj6.b = i2;
                obj6.c = i3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = new TLRPC.TL_messageEntityFormattedDate();
                tL_messageEntityFormattedDate.date = (int) (ij.c(null, (cs7) obj4, (cs7) callback, (cs7) viewGroup, (cs7) obj3) / 1000);
                tL_messageEntityFormattedDate.flags = i;
                tL_messageEntityFormattedDate.applyFlags();
                try {
                    text.setSpan(new lp4(text.subSequence(i2, i3).toString(), obj6, tL_messageEntityFormattedDate), i2, i3, 33);
                } catch (Exception unused) {
                }
                fu3 fu3Var = hu3Var.U1;
                if (fu3Var != null) {
                    fu3Var.c();
                }
                ((nx0) wbdVar.b).y0.run();
                return;
            default:
                FrameLayout frameLayout = (FrameLayout) obj5;
                kqb kqbVar = (kqb) obj4;
                nx0 nx0Var = (nx0) callback;
                FrameLayout frameLayout2 = (FrameLayout) viewGroup;
                String[] strArr = (String[]) obj3;
                int[] iArr2 = (int[]) obj2;
                va7 va7Var = (va7) obj;
                if (!pdc.h(pdc.t0).p()) {
                    new e31(frameLayout, kqbVar).Q(2131624213, 36, gl.O2(sc6.M0(2131748243, null), -1, 2, new jc((byte) 1), null)).j();
                    return;
                }
                gv5 I = gv5.I(nx0Var.c, kqbVar, frameLayout2);
                for (int i4 = 0; i4 < iArr.length; i4++) {
                    I.b(0, strArr[i4], new ig7(iArr2, iArr[i4], va7Var, (byte) 2), false);
                }
                I.i = (byte) 1;
                I.c0();
                return;
        }
    }

    public xg(boolean[] zArr, cs7 cs7Var, cs7 cs7Var2, cs7 cs7Var3, cs7 cs7Var4, gs3 gs3Var, int[] iArr, wbd wbdVar) {
        this.c = zArr;
        this.d = cs7Var;
        this.e = cs7Var2;
        this.f = cs7Var3;
        this.h = cs7Var4;
        this.n = gs3Var;
        this.b = iArr;
        this.r = wbdVar;
    }
}

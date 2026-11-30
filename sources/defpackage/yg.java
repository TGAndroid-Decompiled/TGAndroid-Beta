package defpackage;

import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class yg implements View.OnClickListener {
    public final byte a = 1;
    public final int[] b;
    public final Object c;
    public final Object d;
    public final KeyEvent.Callback e;
    public final ViewGroup f;
    public final Object h;
    public final Object n;
    public final Object r;

    public yg(FrameLayout frameLayout, trb trbVar, nx0 nx0Var, FrameLayout frameLayout2, int[] iArr, String[] strArr, int[] iArr2, xb7 xb7Var) {
        this.c = frameLayout;
        this.d = trbVar;
        this.e = nx0Var;
        this.f = frameLayout2;
        this.b = iArr;
        this.h = strArr;
        this.n = iArr2;
        this.r = xb7Var;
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
                ks3 ks3Var = (ks3) obj2;
                pdd pddVar = (pdd) obj;
                ((boolean[]) obj5)[0] = false;
                int i = iArr[0];
                lu3 lu3Var = (lu3) ks3Var.c;
                int i2 = ks3Var.a;
                int i3 = ks3Var.b;
                Editable text = lu3Var.getText();
                ?? obj6 = new Object();
                obj6.a |= 128;
                obj6.b = i2;
                obj6.c = i3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = new TLRPC.TL_messageEntityFormattedDate();
                tL_messageEntityFormattedDate.date = (int) (jj.c(null, (kt7) obj4, (kt7) callback, (kt7) viewGroup, (kt7) obj3) / 1000);
                tL_messageEntityFormattedDate.flags = i;
                tL_messageEntityFormattedDate.applyFlags();
                try {
                    text.setSpan(new qp4(text.subSequence(i2, i3).toString(), obj6, tL_messageEntityFormattedDate), i2, i3, 33);
                } catch (Exception unused) {
                }
                ju3 ju3Var = lu3Var.U1;
                if (ju3Var != null) {
                    ju3Var.n();
                }
                ((nx0) pddVar.b).y0.run();
                return;
            default:
                FrameLayout frameLayout = (FrameLayout) obj5;
                trb trbVar = (trb) obj4;
                nx0 nx0Var = (nx0) callback;
                FrameLayout frameLayout2 = (FrameLayout) viewGroup;
                String[] strArr = (String[]) obj3;
                int[] iArr2 = (int[]) obj2;
                xb7 xb7Var = (xb7) obj;
                if (!wec.h(wec.t0).p()) {
                    new e31(frameLayout, trbVar).Q(2131624213, 36, hl.O2(xd6.M0(2131748243, null), -1, 2, new kc((byte) 1), null)).j();
                    return;
                }
                jw5 I = jw5.I(nx0Var.c, trbVar, frameLayout2);
                for (int i4 = 0; i4 < iArr.length; i4++) {
                    I.b(0, strArr[i4], new lh7(iArr2, iArr[i4], xb7Var, (byte) 2), false);
                }
                I.i = (byte) 1;
                I.c0();
                return;
        }
    }

    public yg(boolean[] zArr, kt7 kt7Var, kt7 kt7Var2, kt7 kt7Var3, kt7 kt7Var4, ks3 ks3Var, int[] iArr, pdd pddVar) {
        this.c = zArr;
        this.d = kt7Var;
        this.e = kt7Var2;
        this.f = kt7Var3;
        this.h = kt7Var4;
        this.n = ks3Var;
        this.b = iArr;
        this.r = pddVar;
    }
}

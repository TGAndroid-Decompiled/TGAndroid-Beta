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

    public xg(FrameLayout frameLayout, ysb ysbVar, yx0 yx0Var, FrameLayout frameLayout2, int[] iArr, String[] strArr, int[] iArr2, yc7 yc7Var) {
        this.c = frameLayout;
        this.d = ysbVar;
        this.e = yx0Var;
        this.f = frameLayout2;
        this.b = iArr;
        this.h = strArr;
        this.n = iArr2;
        this.r = yc7Var;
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
                ft3 ft3Var = (ft3) obj2;
                red redVar = (red) obj;
                ((boolean[]) obj5)[0] = false;
                int i = iArr[0];
                gv3 gv3Var = (gv3) ft3Var.c;
                int i2 = ft3Var.a;
                int i3 = ft3Var.b;
                Editable text = gv3Var.getText();
                ?? obj6 = new Object();
                obj6.a |= 128;
                obj6.b = i2;
                obj6.c = i3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = new TLRPC.TL_messageEntityFormattedDate();
                tL_messageEntityFormattedDate.date = (int) (ij.c(null, (ou7) obj4, (ou7) callback, (ou7) viewGroup, (ou7) obj3) / 1000);
                tL_messageEntityFormattedDate.flags = i;
                tL_messageEntityFormattedDate.applyFlags();
                try {
                    text.setSpan(new nq4(text.subSequence(i2, i3).toString(), obj6, tL_messageEntityFormattedDate), i2, i3, 33);
                } catch (Exception unused) {
                }
                ev3 ev3Var = gv3Var.U1;
                if (ev3Var != null) {
                    ev3Var.e();
                }
                ((yx0) redVar.a).w0.run();
                return;
            default:
                FrameLayout frameLayout = (FrameLayout) obj5;
                ysb ysbVar = (ysb) obj4;
                yx0 yx0Var = (yx0) callback;
                FrameLayout frameLayout2 = (FrameLayout) viewGroup;
                String[] strArr = (String[]) obj3;
                int[] iArr2 = (int[]) obj2;
                yc7 yc7Var = (yc7) obj;
                if (!bgc.h(bgc.t0).p()) {
                    new p31(frameLayout, ysbVar).Q(2131624213, 36, gl.O2(ve6.M0(2131748243, null), -1, 2, new jc((byte) 1), null)).j();
                    return;
                }
                ix5 I = ix5.I(yx0Var.c, ysbVar, frameLayout2);
                for (int i4 = 0; i4 < iArr.length; i4++) {
                    I.b(0, strArr[i4], new mi7(iArr2, iArr[i4], yc7Var, (byte) 2), false);
                }
                I.i = (byte) 1;
                I.c0();
                return;
        }
    }

    public xg(boolean[] zArr, ou7 ou7Var, ou7 ou7Var2, ou7 ou7Var3, ou7 ou7Var4, ft3 ft3Var, int[] iArr, red redVar) {
        this.c = zArr;
        this.d = ou7Var;
        this.e = ou7Var2;
        this.f = ou7Var3;
        this.h = ou7Var4;
        this.n = ft3Var;
        this.b = iArr;
        this.r = redVar;
    }
}

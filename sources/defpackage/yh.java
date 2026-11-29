package defpackage;

import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class yh implements View.OnClickListener {
    public final byte a = 1;
    public final int[] b;
    public final Object c;
    public final Object d;
    public final KeyEvent.Callback e;
    public final ViewGroup f;
    public final Object h;
    public final Object n;
    public final Object r;

    public yh(FrameLayout frameLayout, wqb wqbVar, my0 my0Var, FrameLayout frameLayout2, int[] iArr, String[] strArr, int[] iArr2, rb7 rb7Var) {
        this.c = frameLayout;
        this.d = wqbVar;
        this.e = my0Var;
        this.f = frameLayout2;
        this.b = iArr;
        this.h = strArr;
        this.n = iArr2;
        this.r = rb7Var;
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
                jcd jcdVar = (jcd) obj;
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
                tL_messageEntityFormattedDate.date = (int) (jk.c(null, (ns7) obj4, (ns7) callback, (ns7) viewGroup, (ns7) obj3) / 1000);
                tL_messageEntityFormattedDate.flags = i;
                tL_messageEntityFormattedDate.applyFlags();
                try {
                    text.setSpan(new qp4(text.subSequence(i2, i3).toString(), obj6, tL_messageEntityFormattedDate), i2, i3, 33);
                } catch (Exception unused) {
                }
                ev3 ev3Var = gv3Var.U1;
                if (ev3Var != null) {
                    ev3Var.c();
                }
                ((my0) jcdVar.b).y0.run();
                return;
            default:
                FrameLayout frameLayout = (FrameLayout) obj5;
                wqb wqbVar = (wqb) obj4;
                my0 my0Var = (my0) callback;
                FrameLayout frameLayout2 = (FrameLayout) viewGroup;
                String[] strArr = (String[]) obj3;
                int[] iArr2 = (int[]) obj2;
                rb7 rb7Var = (rb7) obj;
                if (!aec.h(aec.t0).p()) {
                    new d41(frameLayout, wqbVar).Q(2131624211, 36, hm.N2(nd6.M0(2131748219, null), -1, 2, new kd((byte) 1), null)).j();
                    return;
                }
                bw5 G = bw5.G(my0Var.c, wqbVar, frameLayout2);
                for (int i4 = 0; i4 < iArr.length; i4++) {
                    G.b(0, strArr[i4], new eh7(iArr2, iArr[i4], rb7Var, (byte) 2), false);
                }
                G.i = (byte) 1;
                G.a0();
                return;
        }
    }

    public yh(boolean[] zArr, ns7 ns7Var, ns7 ns7Var2, ns7 ns7Var3, ns7 ns7Var4, ft3 ft3Var, int[] iArr, jcd jcdVar) {
        this.c = zArr;
        this.d = ns7Var;
        this.e = ns7Var2;
        this.f = ns7Var3;
        this.h = ns7Var4;
        this.n = ft3Var;
        this.b = iArr;
        this.r = jcdVar;
    }
}

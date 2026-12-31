package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Wallet.c;
public final class yv1 implements Runnable {
    public final byte a = 2;
    public final long b;
    public final boolean c;
    public final int d;
    public final int e;
    public final Object f;
    public final Object h;

    public yv1(wi7 wi7Var, long j, ArrayList arrayList, boolean z, int i, int i2) {
        this.f = wi7Var;
        this.b = j;
        this.h = arrayList;
        this.c = z;
        this.d = i;
        this.e = i2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nxc nxcVar = null;
        Object obj = this.h;
        Object obj2 = this.f;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                CharSequence charSequence = (CharSequence) obj;
                float f = ChatActivityEnterView.s9;
                chatActivityEnterView.j0 = null;
                chatActivityEnterView.V0(true);
                ux1 ux1Var = chatActivityEnterView.I0;
                if (ux1Var != null) {
                    ux1Var.setText("");
                }
                vy1 vy1Var = chatActivityEnterView.R3;
                if (vy1Var != null) {
                    vy1Var.K(charSequence, this.c, this.d, this.e, this.b);
                    return;
                }
                return;
            case 1:
                ((wi7) obj2).V0(this.d, this.e, this.b, (ArrayList) obj, this.c);
                return;
            default:
                TLObject tLObject = (TLObject) obj2;
                String str = (String) obj;
                boolean z = tLObject instanceof xrd;
                int i = this.d;
                if (z) {
                    xrd xrdVar = (xrd) tLObject;
                    gg7.w1(i).o4(xrdVar.users, false);
                    gg7.w1(i).h4(xrdVar.chats, false);
                    fwc fwcVar = xrdVar.gift;
                    if (fwcVar instanceof nxc) {
                        nxcVar = (nxc) fwcVar;
                    }
                }
                boolean z2 = this.c;
                long j = this.b;
                if (nxcVar == null || mz7.p(nxcVar) != z2 || (z2 && j != 0 && roe.c(nxcVar, xk.b).b != j)) {
                    int i2 = this.e + 1;
                    int[] iArr = mz7.b;
                    if (i2 < iArr.length) {
                        pm.i3(new xv1(i, i2, j, str, z2), iArr[i2]);
                        return;
                    }
                }
                if (nxcVar != null) {
                    c.F(i).D().j(nxcVar);
                    l0b.v(i, false).b0(nxcVar);
                    uh9.t0(i, nxcVar);
                    return;
                }
                return;
        }
    }

    public yv1(TLObject tLObject, int i, boolean z, long j, int i2, String str) {
        this.f = tLObject;
        this.d = i;
        this.c = z;
        this.b = j;
        this.e = i2;
        this.h = str;
    }

    public yv1(ChatActivityEnterView chatActivityEnterView, CharSequence charSequence, boolean z, int i, int i2, long j) {
        this.f = chatActivityEnterView;
        this.h = charSequence;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = j;
    }
}

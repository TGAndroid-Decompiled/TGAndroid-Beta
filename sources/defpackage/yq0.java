package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.support.LongSparseLongArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class yq0 extends og0 {
    public static volatile yq0[] b = new yq0[4];
    public final LongSparseLongArray a;

    public yq0(int i) {
        super(i);
        this.a = new LongSparseLongArray();
    }

    public static yq0 b(int i) {
        yq0 yq0Var;
        yq0 yq0Var2 = b[i];
        if (yq0Var2 == null) {
            synchronized (tq0.class) {
                yq0Var = b[i];
                if (yq0Var == null) {
                    yq0[] yq0VarArr = b;
                    yq0 yq0Var3 = new yq0(i);
                    yq0VarArr[i] = yq0Var3;
                    yq0Var = yq0Var3;
                }
            }
            return yq0Var;
        }
        return yq0Var2;
    }

    public final void a(long j, long j2, TLRPC.JoinChatBotResult joinChatBotResult) {
        this.a.get(j2, 0L);
        getNotificationCenter().k(ds7.T5, new xq0(j, joinChatBotResult));
        HashSet hashSet = ux0.b1;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ux0 ux0Var = (ux0) it.next();
                w5d w5dVar = ux0Var.x0;
                if (w5dVar != null && w5dVar.g == 5) {
                    long j3 = w5dVar.b;
                    if (j3 == j || j3 == 0) {
                        TLObject tLObject = w5dVar.q;
                        if ((tLObject instanceof TLRPC.TL_webViewResultUrl) && ((TLRPC.TL_webViewResultUrl) tLObject).query_id == j2) {
                            ux0Var.m(false);
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void c(long j, long j2, long j3, boolean z) {
        e Q;
        if (LaunchActivity.H1 == null || (Q = LaunchActivity.Q()) == null) {
            return;
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
        if (!z) {
            if (!p5f.b(this.currentAccount, j2) && !getMessagesController().T3.contains(Long.valueOf(j2))) {
                qj.n(Q, X1, new wq0(this, j, j2, j3), new rc((byte) 10));
                return;
            } else {
                c(j, j2, j3, true);
                return;
            }
        }
        this.a.put(j3, j2);
        e Q2 = LaunchActivity.Q();
        w5d b2 = w5d.b(this.currentAccount, j, j2, null, null, 5, 0, 0L, null, false, null, null, 0, false, false);
        b2.d = j3;
        ux0 ux0Var = new ux0(LaunchActivity.H1, null);
        ux0Var.B(false);
        ux0Var.C0 = true;
        ux0Var.m0 = LaunchActivity.H1;
        ux0Var.x(Q2, b2);
        ux0Var.show();
    }
}

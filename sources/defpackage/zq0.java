package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.support.LongSparseLongArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class zq0 extends pg0 {
    public static volatile zq0[] b = new zq0[4];
    public final LongSparseLongArray a;

    public zq0(int i) {
        super(i);
        this.a = new LongSparseLongArray();
    }

    public static zq0 b(int i) {
        zq0 zq0Var;
        zq0 zq0Var2 = b[i];
        if (zq0Var2 == null) {
            synchronized (uq0.class) {
                zq0Var = b[i];
                if (zq0Var == null) {
                    zq0[] zq0VarArr = b;
                    zq0 zq0Var3 = new zq0(i);
                    zq0VarArr[i] = zq0Var3;
                    zq0Var = zq0Var3;
                }
            }
            return zq0Var;
        }
        return zq0Var2;
    }

    public final void a(long j, long j2, TLRPC.JoinChatBotResult joinChatBotResult) {
        this.a.get(j2, 0L);
        getNotificationCenter().k(es7.T5, new yq0(j, joinChatBotResult));
        HashSet hashSet = vx0.b1;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                vx0 vx0Var = (vx0) it.next();
                x5d x5dVar = vx0Var.x0;
                if (x5dVar != null && x5dVar.g == 5) {
                    long j3 = x5dVar.b;
                    if (j3 == j || j3 == 0) {
                        TLObject tLObject = x5dVar.q;
                        if ((tLObject instanceof TLRPC.TL_webViewResultUrl) && ((TLRPC.TL_webViewResultUrl) tLObject).query_id == j2) {
                            vx0Var.m(false);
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
            if (!p5f.b(this.currentAccount, j2) && !getMessagesController().V3.contains(Long.valueOf(j2))) {
                rj.n(Q, X1, new xq0(this, j, j2, j3), new sc((byte) 10));
                return;
            } else {
                c(j, j2, j3, true);
                return;
            }
        }
        this.a.put(j3, j2);
        e Q2 = LaunchActivity.Q();
        x5d b2 = x5d.b(this.currentAccount, j, j2, null, null, 5, 0, 0L, null, false, null, null, 0, false, false);
        b2.d = j3;
        vx0 vx0Var = new vx0(LaunchActivity.H1, null);
        vx0Var.B(false);
        vx0Var.C0 = true;
        vx0Var.m0 = LaunchActivity.H1;
        vx0Var.x(Q2, b2);
        vx0Var.show();
    }
}

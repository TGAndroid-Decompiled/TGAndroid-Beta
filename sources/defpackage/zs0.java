package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.support.LongSparseLongArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class zs0 extends li0 {
    public static volatile zs0[] b = new zs0[4];
    public final LongSparseLongArray a;

    public zs0(int i) {
        super(i);
        this.a = new LongSparseLongArray();
    }

    public static zs0 b(int i) {
        zs0 zs0Var;
        zs0 zs0Var2 = b[i];
        if (zs0Var2 == null) {
            synchronized (us0.class) {
                zs0Var = b[i];
                if (zs0Var == null) {
                    zs0[] zs0VarArr = b;
                    zs0 zs0Var3 = new zs0(i);
                    zs0VarArr[i] = zs0Var3;
                    zs0Var = zs0Var3;
                }
            }
            return zs0Var;
        }
        return zs0Var2;
    }

    public final void a(long j, long j2, TLRPC.JoinChatBotResult joinChatBotResult) {
        this.a.get(j2, 0L);
        getNotificationCenter().k(v28.Z5, new ys0(j, joinChatBotResult));
        HashSet hashSet = rz0.e1;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                rz0 rz0Var = (rz0) it.next();
                amd amdVar = rz0Var.A0;
                if (amdVar != null && amdVar.g == 5) {
                    long j3 = amdVar.b;
                    if (j3 == j || j3 == 0) {
                        TLObject tLObject = amdVar.q;
                        if ((tLObject instanceof TLRPC.TL_webViewResultUrl) && ((TLRPC.TL_webViewResultUrl) tLObject).query_id == j2) {
                            rz0Var.m(false);
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void c(long j, long j2, long j3, boolean z) {
        e R;
        if (LaunchActivity.N1 == null || (R = LaunchActivity.R()) == null) {
            return;
        }
        TLRPC.User b2 = getMessagesController().b2(Long.valueOf(j2));
        if (!z) {
            if (!fmf.b(this.currentAccount, j2) && !getMessagesController().Y3.contains(Long.valueOf(j2))) {
                el.n(R, b2, new xs0(this, j, j2, j3), new wd((byte) 10));
                return;
            } else {
                c(j, j2, j3, true);
                return;
            }
        }
        this.a.put(j3, j2);
        e R2 = LaunchActivity.R();
        amd b3 = amd.b(this.currentAccount, j, j2, null, null, 5, 0, 0L, null, false, null, null, 0, false, false);
        b3.d = j3;
        rz0 rz0Var = new rz0(LaunchActivity.N1, null);
        rz0Var.B(false);
        rz0Var.F0 = true;
        rz0Var.p0 = LaunchActivity.N1;
        rz0Var.x(R2, b3);
        rz0Var.show();
    }
}

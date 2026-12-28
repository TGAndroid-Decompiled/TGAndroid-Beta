package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.support.LongSparseLongArray;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class xr0 extends ph0 {
    public static volatile xr0[] b = new xr0[4];
    public final LongSparseLongArray a;

    public xr0(int i) {
        super(i);
        this.a = new LongSparseLongArray();
    }

    public static xr0 b(int i) {
        xr0 xr0Var;
        xr0 xr0Var2 = b[i];
        if (xr0Var2 == null) {
            synchronized (sr0.class) {
                xr0Var = b[i];
                if (xr0Var == null) {
                    xr0[] xr0VarArr = b;
                    xr0 xr0Var3 = new xr0(i);
                    xr0VarArr[i] = xr0Var3;
                    xr0Var = xr0Var3;
                }
            }
            return xr0Var;
        }
        return xr0Var2;
    }

    public final void a(long j, long j2, fac facVar) {
        this.a.get(j2, 0L);
        getNotificationCenter().k(yv7.Z5, new wr0(j, facVar));
        HashSet hashSet = ny0.e1;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ny0 ny0Var = (ny0) it.next();
                zwf zwfVar = ny0Var.A0;
                if (zwfVar != null && zwfVar.g == 5) {
                    long j3 = zwfVar.b;
                    if (j3 == j || j3 == 0) {
                        TLObject tLObject = zwfVar.q;
                        if ((tLObject instanceof s2d) && ((s2d) tLObject).query_id == j2) {
                            ny0Var.m(false);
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
        qzc b2 = getMessagesController().b2(Long.valueOf(j2));
        if (!z) {
            if (!nxh.b(this.currentAccount, j2) && !getMessagesController().Y3.contains(Long.valueOf(j2))) {
                qk.m(R, b2, new vr0(this, j, j2, j3), new sd((byte) 10));
                return;
            } else {
                c(j, j2, j3, true);
                return;
            }
        }
        this.a.put(j3, j2);
        e R2 = LaunchActivity.R();
        zwf b3 = zwf.b(this.currentAccount, j, j2, null, null, 5, 0, 0L, null, false, null, null, 0, false, false);
        b3.d = j3;
        ny0 ny0Var = new ny0(LaunchActivity.N1, null);
        ny0Var.B(false);
        ny0Var.F0 = true;
        ny0Var.p0 = LaunchActivity.N1;
        ny0Var.x(R2, b3);
        ny0Var.show();
    }
}

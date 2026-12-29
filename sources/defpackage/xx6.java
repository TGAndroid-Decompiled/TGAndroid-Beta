package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xx6 implements Runnable {
    public final byte a;
    public final zz6 b;
    public final long c;

    public xx6(zz6 zz6Var, long j, byte b) {
        this.a = b;
        this.b = zz6Var;
        this.c = j;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        zz6 zz6Var = this.b;
        long j = this.c;
        switch (b) {
            case 0:
                sp6 sp6Var = zz6Var.C1;
                ArrayList arrayList = (ArrayList) sp6Var.f(j);
                if (arrayList != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        int i3 = zz6Var.currentAccount;
                        bn7 a = bn7.a(j, dc7.j2(i3, (TLRPC.Message) arrayList.get(i2), qe2.b0(i3, j), false));
                        zz6Var.D1.remove(a);
                        zz6Var.getNotificationCenter().k(72, null, a);
                    }
                }
                sp6Var.l(j);
                return;
            case 1:
                zz6 zz6Var2 = this.b;
                ArrayList[] arrayListArr = zz6Var2.y0;
                arrayListArr[0].remove(Long.valueOf(j));
                zz6Var2.z0[0].remove(Long.valueOf(j));
                long[] jArr = zz6Var2.t0;
                ArrayList[] arrayListArr2 = zz6Var2.w0;
                jArr[0] = zz6Var2.r(arrayListArr2[0], false);
                zz6Var2.getNotificationCenter().k(65, new Object[0]);
                zz6Var2.L1(false, arrayListArr2[0], arrayListArr[0], zz6Var2.u0[0], jArr[0], zz6Var2.v0);
                return;
            case 2:
                final long j2 = this.c;
                int i4 = 0;
                final zz6 zz6Var3 = this.b;
                zz6Var3.getClass();
                double d = 0.0d;
                try {
                    SQLiteCursor queryFinalized = zz6Var3.getMessagesStorage().b.queryFinalized(String.format(Locale.US, "SELECT (SELECT mid FROM messages_v2 WHERE uid = %1$d AND out = 1 ORDER BY mid DESC LIMIT 1), (SELECT MAX(+date) FROM messages_v2 WHERE uid = %1$d AND out = 1)", Long.valueOf(j2)), new Object[0]);
                    if (queryFinalized.next()) {
                        i4 = queryFinalized.intValue(0);
                        i = queryFinalized.intValue(1);
                    } else {
                        i = 0;
                    }
                    queryFinalized.dispose();
                    if (i4 > 0 && zz6Var3.getUserConfig().H != 0) {
                        d = i - zz6Var3.getUserConfig().H;
                    }
                } catch (Exception e) {
                    ug4.g(e, true);
                }
                final double d2 = d;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        zz6 zz6Var4;
                        long j3;
                        mvc mvcVar;
                        int i5 = 0;
                        while (true) {
                            zz6Var4 = zz6.this;
                            int size = zz6Var4.m1.size();
                            j3 = j2;
                            if (i5 < size) {
                                mvcVar = (mvc) zz6Var4.m1.get(i5);
                                if (mvcVar.peer.user_id == j3) {
                                    break;
                                }
                                i5++;
                            } else {
                                mvcVar = 0;
                                break;
                            }
                        }
                        if (mvcVar == 0) {
                            mvcVar = new TLObject();
                            ?? tLObject = new TLObject();
                            mvcVar.peer = tLObject;
                            tLObject.user_id = j3;
                            zz6Var4.m1.add(mvcVar);
                        }
                        mvcVar.rating = Math.exp(d2 / zz6Var4.getMessagesController().X2) + mvcVar.rating;
                        Collections.sort(zz6Var4.m1, new wf6((byte) 12));
                        zz6Var4.getMessagesStorage().a.b(new py6(zz6Var4, j3, 0, mvcVar.rating));
                        zz6Var4.getNotificationCenter().k(ex7.U0, new Object[0]);
                    }
                });
                return;
            default:
                zz6Var.t1.l(j);
                return;
        }
    }
}

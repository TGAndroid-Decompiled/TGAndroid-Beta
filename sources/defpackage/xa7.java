package defpackage;

import android.content.SharedPreferences;
import android.os.SystemClock;
import android.util.Pair;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class xa7 implements Runnable {
    public final byte a;
    public final gg7 b;

    public xa7(gg7 gg7Var, byte b) {
        this.a = b;
        this.b = gg7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gg7 gg7Var = this.b;
        switch (b) {
            case 0:
                ws7.f(gg7Var.currentAccount).k(198, new Object[0]);
                return;
            case 1:
                rf6.D0().j(gg7Var.currentAccount);
                return;
            case 2:
                xa7 xa7Var = gg7Var.G4;
                pm.r(xa7Var);
                long currentTime = gg7Var.N3 - gg7Var.getConnectionsManager().getCurrentTime();
                if (currentTime > 0) {
                    pm.i3(xa7Var, currentTime);
                    return;
                }
                return;
            case 3:
                a.w();
                ConnectionsManager connectionsManager = gg7Var.getConnectionsManager();
                connectionsManager.setPushConnectionEnabled(connectionsManager.isPushConnectionEnabled());
                return;
            case 4:
                zhf userConfig = gg7Var.getUserConfig();
                if ((userConfig.o0 != null || userConfig.n0 != null) && Math.abs(SystemClock.elapsedRealtime() - userConfig.p0) >= 1800000) {
                    userConfig.t();
                    return;
                }
                return;
            case 5:
                gg7Var.getNotificationCenter().k(2, 524288);
                gg7Var.B5();
                return;
            case 6:
                gg7Var.h2 = false;
                return;
            case 7:
                if (gg7Var.r4.J0.f) {
                    ConcurrentHashMap concurrentHashMap = q9g.a;
                    pm.h3(new doa((byte) 28));
                    return;
                }
                return;
            case 8:
                gg7Var.c3(true);
                return;
            case 9:
                gg7Var.K(false);
                return;
            case 10:
                SharedPreferences sharedPreferences = gg7Var.c4;
                sharedPreferences.getBoolean("EnableContactJoined", true);
                gg7Var.D2 = sharedPreferences.getInt("nextTosCheckTime", 0);
                return;
            case 11:
                gg7Var.q(null, null, null);
                return;
            case 12:
                gg7Var.getNotificationCenter().k(122, new Object[0]);
                return;
            case 13:
                gg7Var.getNotificationCenter().k(49, new Object[0]);
                gg7Var.getNotificationCenter().k(2, 2);
                gg7Var.getUserConfig().u(true);
                return;
            case 14:
                HashSet hashSet = gg7Var.c5;
                if (!hashSet.isEmpty()) {
                    mne mneVar = new mne();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        Long l = (Long) it.next();
                        l.getClass();
                        mneVar.id.add(gg7Var.u1(gg7Var.b2(l)));
                        arrayList.add(l);
                    }
                    hashSet.clear();
                    if (!mneVar.id.isEmpty()) {
                        gg7Var.getConnectionsManager().sendRequest(mneVar, new pa7(gg7Var, arrayList, (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            case 15:
                bm6 bm6Var = new bm6();
                HashSet hashSet2 = gg7Var.n5;
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    Pair pair = (Pair) it2.next();
                    Pair pair2 = (Pair) bm6Var.f(((e0b) pair.first).a);
                    if (pair2 == null) {
                        long j = ((e0b) pair.first).a;
                        pair2 = new Pair(new HashSet(), (AtomicBoolean) pair.second);
                        bm6Var.k(j, pair2);
                    }
                    if (!((AtomicBoolean) pair.second).get()) {
                        ((AtomicBoolean) pair2.second).set(false);
                    }
                    ((HashSet) pair2.first).add(Integer.valueOf(((e0b) pair.first).b));
                }
                hashSet2.clear();
                for (int i = 0; i < bm6Var.m(); i++) {
                    Pair pair3 = (Pair) bm6Var.n(i);
                    long j2 = bm6Var.j(i);
                    boolean z = ((AtomicBoolean) pair3.second).get();
                    ?? tLMethod = new TLMethod();
                    tLMethod.id = new ArrayList<>();
                    tLMethod.peer = gg7Var.n1(j2);
                    tLMethod.id.addAll((HashSet) pair3.first);
                    tLMethod.push = z;
                    gg7Var.getConnectionsManager().sendRequest(tLMethod, null);
                }
                return;
            case 16:
                gg7Var.getNotificationsController().g(0);
                return;
            case 17:
                gg7Var.getNotificationsController().g(1);
                return;
            case 18:
                gg7Var.getNotificationsController().g(2);
                return;
            case 19:
                gg7Var.getNotificationCenter().k(248, new Object[0]);
                return;
            case 20:
                gg7Var.getNotificationCenter().k(199, new Object[0]);
                return;
            case 21:
                gg7Var.getNotificationCenter().k(2, 4);
                return;
            case 22:
                gg7Var.getNotificationCenter().k(2, 64);
                return;
            case 23:
                gg7Var.x2 = 0L;
                gg7Var.B2 = null;
                gg7Var.r2 = gg7Var.getConnectionsManager().getCurrentTime() + 3600;
                gg7.g1().edit().putLong("proxy_dialog", gg7Var.x2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", gg7Var.r2).commit();
                return;
            case 24:
                gg7Var.S = true;
                return;
            case 25:
                gg7Var.s3();
                return;
            case 26:
                gg7Var.s3();
                return;
            case 27:
                qub qubVar = gg7Var.v2;
                if (qubVar != null) {
                    long j3 = qubVar.id;
                    if (j3 < 0) {
                        iqb O0 = gg7Var.O0(Long.valueOf(-j3));
                        if (gd2.r0(O0) || O0.restricted) {
                            gg7Var.v4(gg7Var.v2);
                        }
                    } else {
                        gg7Var.v4(qubVar);
                    }
                    gg7Var.v2 = null;
                    gg7Var.m5(null);
                    gg7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
            case 28:
                gg7Var.getMessagesStorage().z1(false);
                pm.h3(new je7(gg7Var, (byte) 6));
                return;
            default:
                gg7Var.getNotificationCenter().k(2, 8192);
                return;
        }
    }
}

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
public final class ze7 implements Runnable {
    public final byte a;
    public final mk7 b;

    public ze7(mk7 mk7Var, byte b) {
        this.a = b;
        this.b = mk7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mk7 mk7Var = this.b;
        switch (b) {
            case 0:
                ex7.f(mk7Var.currentAccount).k(198, new Object[0]);
                return;
            case 1:
                fj6.D0().j(mk7Var.currentAccount);
                return;
            case 2:
                mk7Var.h2 = false;
                return;
            case 3:
                b81 b81Var = mk7Var.C4;
                if (b81Var != null) {
                    b81Var.a(Boolean.TRUE);
                    mk7Var.C4 = null;
                    return;
                }
                return;
            case 4:
                mk7Var.getNotificationCenter().k(186, new Object[0]);
                return;
            case 5:
                b81 b81Var2 = mk7Var.C4;
                if (b81Var2 != null) {
                    b81Var2.a(Boolean.TRUE);
                    mk7Var.C4 = null;
                    return;
                }
                return;
            case 6:
                b81 b81Var3 = mk7Var.C4;
                if (b81Var3 != null) {
                    b81Var3.a(Boolean.FALSE);
                    mk7Var.C4 = null;
                    return;
                }
                return;
            case 7:
                a.w();
                ConnectionsManager connectionsManager = mk7Var.getConnectionsManager();
                connectionsManager.setPushConnectionEnabled(connectionsManager.isPushConnectionEnabled());
                return;
            case 8:
                ze7 ze7Var = mk7Var.G4;
                nm.r(ze7Var);
                long currentTime = mk7Var.N3 - mk7Var.getConnectionsManager().getCurrentTime();
                if (currentTime > 0) {
                    nm.i3(ze7Var, currentTime);
                    return;
                }
                return;
            case 9:
                t9f userConfig = mk7Var.getUserConfig();
                if ((userConfig.o0 != null || userConfig.n0 != null) && Math.abs(SystemClock.elapsedRealtime() - userConfig.p0) >= 1800000) {
                    userConfig.t();
                    return;
                }
                return;
            case 10:
                mk7Var.getNotificationCenter().k(2, 524288);
                mk7Var.B5();
                return;
            case 11:
                if (mk7Var.r4.J0.f) {
                    ConcurrentHashMap concurrentHashMap = z1g.a;
                    nm.h3(new uua((byte) 28));
                    return;
                }
                return;
            case 12:
                mk7Var.c3(true);
                return;
            case 13:
                mk7Var.K(false);
                return;
            case 14:
                SharedPreferences sharedPreferences = mk7Var.c4;
                sharedPreferences.getBoolean("EnableContactJoined", true);
                mk7Var.D2 = sharedPreferences.getInt("nextTosCheckTime", 0);
                return;
            case 15:
                mk7Var.q(null, null, null);
                return;
            case 16:
                mk7Var.getNotificationCenter().k(122, new Object[0]);
                return;
            case 17:
                HashSet hashSet = mk7Var.c5;
                if (!hashSet.isEmpty()) {
                    lee leeVar = new lee();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        Long l = (Long) it.next();
                        l.getClass();
                        leeVar.id.add(mk7Var.u1(mk7Var.b2(l)));
                        arrayList.add(l);
                    }
                    hashSet.clear();
                    if (!leeVar.id.isEmpty()) {
                        mk7Var.getConnectionsManager().sendRequest(leeVar, new se7(mk7Var, arrayList, (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            case 18:
                sp6 sp6Var = new sp6();
                HashSet hashSet2 = mk7Var.n5;
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    Pair pair = (Pair) it2.next();
                    Pair pair2 = (Pair) sp6Var.f(((a7b) pair.first).a);
                    if (pair2 == null) {
                        long j = ((a7b) pair.first).a;
                        pair2 = new Pair(new HashSet(), (AtomicBoolean) pair.second);
                        sp6Var.k(j, pair2);
                    }
                    if (!((AtomicBoolean) pair.second).get()) {
                        ((AtomicBoolean) pair2.second).set(false);
                    }
                    ((HashSet) pair2.first).add(Integer.valueOf(((a7b) pair.first).b));
                }
                hashSet2.clear();
                for (int i = 0; i < sp6Var.m(); i++) {
                    Pair pair3 = (Pair) sp6Var.n(i);
                    long j2 = sp6Var.j(i);
                    boolean z = ((AtomicBoolean) pair3.second).get();
                    ?? tLMethod = new TLMethod();
                    tLMethod.id = new ArrayList<>();
                    tLMethod.peer = mk7Var.n1(j2);
                    tLMethod.id.addAll((HashSet) pair3.first);
                    tLMethod.push = z;
                    mk7Var.getConnectionsManager().sendRequest(tLMethod, null);
                }
                return;
            case 19:
                mk7Var.getNotificationsController().g(0);
                return;
            case 20:
                mk7Var.getNotificationsController().g(1);
                return;
            case 21:
                mk7Var.getNotificationsController().g(2);
                return;
            case 22:
                mk7Var.getNotificationCenter().k(49, new Object[0]);
                mk7Var.getNotificationCenter().k(2, 2);
                mk7Var.getUserConfig().u(true);
                return;
            case 23:
                mk7Var.getNotificationCenter().k(248, new Object[0]);
                return;
            case 24:
                mk7Var.getNotificationCenter().k(199, new Object[0]);
                return;
            case 25:
                mk7Var.getNotificationCenter().k(2, 4);
                return;
            case 26:
                mk7Var.getNotificationCenter().k(2, 64);
                return;
            case 27:
                mk7Var.x2 = 0L;
                mk7Var.B2 = null;
                mk7Var.r2 = mk7Var.getConnectionsManager().getCurrentTime() + 3600;
                mk7.g1().edit().putLong("proxy_dialog", mk7Var.x2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", mk7Var.r2).commit();
                return;
            case 28:
                mk7Var.S = true;
                return;
            default:
                mk7Var.s3();
                return;
        }
    }
}

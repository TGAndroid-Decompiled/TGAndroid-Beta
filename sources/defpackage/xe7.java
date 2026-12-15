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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class xe7 implements Runnable {
    public final byte a;
    public final lj7 b;

    public xe7(lj7 lj7Var, byte b) {
        this.a = b;
        this.b = lj7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lj7 lj7Var = this.b;
        switch (b) {
            case 0:
                rv7.f(lj7Var.currentAccount).k(198, new Object[0]);
                return;
            case 1:
                hi6.D0().j(lj7Var.currentAccount);
                return;
            case 2:
                u71 u71Var = lj7Var.y4;
                if (u71Var != null) {
                    u71Var.a(Boolean.TRUE);
                    lj7Var.y4 = null;
                    return;
                }
                return;
            case 3:
                lj7Var.getNotificationCenter().k(186, new Object[0]);
                return;
            case 4:
                u71 u71Var2 = lj7Var.y4;
                if (u71Var2 != null) {
                    u71Var2.a(Boolean.TRUE);
                    lj7Var.y4 = null;
                    return;
                }
                return;
            case 5:
                u71 u71Var3 = lj7Var.y4;
                if (u71Var3 != null) {
                    u71Var3.a(Boolean.FALSE);
                    lj7Var.y4 = null;
                    return;
                }
                return;
            case 6:
                lj7Var.p3();
                return;
            case 7:
                lj7 messagesController = lj7Var.getMessagesController();
                lj7Var.getNotificationCenter().a(messagesController, 141);
                lj7Var.getNotificationCenter().a(messagesController, 142);
                lj7Var.getNotificationCenter().a(messagesController, 143);
                lj7Var.getNotificationCenter().a(messagesController, 145);
                lj7Var.getNotificationCenter().a(messagesController, 146);
                lj7Var.getNotificationCenter().a(messagesController, 21);
                lj7Var.getNotificationCenter().a(messagesController, 51);
                return;
            case 8:
                xe7 xe7Var = lj7Var.C4;
                bm.r(xe7Var);
                long currentTime = lj7Var.K3 - lj7Var.getConnectionsManager().getCurrentTime();
                if (currentTime > 0) {
                    bm.g3(xe7Var, currentTime);
                    return;
                }
                return;
            case 9:
                lj7Var.getNotificationCenter().k(2, 524288);
                lj7Var.x5();
                return;
            case 10:
                lj7Var.q(null, null, null);
                return;
            case 11:
                a.w();
                ConnectionsManager connectionsManager = lj7Var.getConnectionsManager();
                connectionsManager.setPushConnectionEnabled(connectionsManager.isPushConnectionEnabled());
                return;
            case 12:
                dlc userConfig = lj7Var.getUserConfig();
                if ((userConfig.l0 != null || userConfig.k0 != null) && Math.abs(SystemClock.elapsedRealtime() - userConfig.m0) >= 1800000) {
                    userConfig.t();
                    return;
                }
                return;
            case 13:
                lj7Var.getNotificationCenter().k(49, new Object[0]);
                lj7Var.getNotificationCenter().k(2, 2);
                lj7Var.getUserConfig().u(true);
                return;
            case 14:
                lj7Var.getNotificationsController().g(0);
                return;
            case 15:
                lj7Var.getNotificationsController().g(1);
                return;
            case 16:
                lj7Var.getNotificationsController().g(2);
                return;
            case 17:
                if (lj7Var.n4.B0.f) {
                    ConcurrentHashMap concurrentHashMap = nbd.a;
                    bm.f3(new gxa((byte) 26));
                    return;
                }
                return;
            case 18:
                lj7Var.a3(true);
                return;
            case 19:
                lj7Var.K(false);
                return;
            case 20:
                SharedPreferences sharedPreferences = lj7Var.Z3;
                sharedPreferences.getBoolean("EnableContactJoined", true);
                lj7Var.A2 = sharedPreferences.getInt("nextTosCheckTime", 0);
                return;
            case 21:
                lj7Var.P = true;
                return;
            case 22:
                lj7Var.getNotificationCenter().k(122, new Object[0]);
                return;
            case 23:
                lj7Var.getNotificationCenter().k(245, new Object[0]);
                return;
            case 24:
                lj7Var.getNotificationCenter().k(199, new Object[0]);
                return;
            case 25:
                HashSet hashSet = lj7Var.Y4;
                if (!hashSet.isEmpty()) {
                    TL_account.getRequirementsToContact getrequirementstocontact = new TL_account.getRequirementsToContact();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        Long l = (Long) it.next();
                        l.getClass();
                        getrequirementstocontact.id.add(lj7Var.q1(lj7Var.X1(l)));
                        arrayList.add(l);
                    }
                    hashSet.clear();
                    if (!getrequirementstocontact.id.isEmpty()) {
                        lj7Var.getConnectionsManager().sendRequest(getrequirementstocontact, new nz3(lj7Var, arrayList, (byte) 28));
                        return;
                    }
                    return;
                }
                return;
            case 26:
                to6 to6Var = new to6();
                HashSet hashSet2 = lj7Var.j5;
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    Pair pair = (Pair) it2.next();
                    Pair pair2 = (Pair) to6Var.f(((w6b) pair.first).a);
                    if (pair2 == null) {
                        long j = ((w6b) pair.first).a;
                        pair2 = new Pair(new HashSet(), (AtomicBoolean) pair.second);
                        to6Var.k(j, pair2);
                    }
                    if (!((AtomicBoolean) pair.second).get()) {
                        ((AtomicBoolean) pair2.second).set(false);
                    }
                    ((HashSet) pair2.first).add(Integer.valueOf(((w6b) pair.first).b));
                }
                hashSet2.clear();
                for (int i = 0; i < to6Var.m(); i++) {
                    Pair pair3 = (Pair) to6Var.n(i);
                    long j2 = to6Var.j(i);
                    boolean z = ((AtomicBoolean) pair3.second).get();
                    TLRPC.TL_reportMessagesDelivery tL_reportMessagesDelivery = new TLRPC.TL_reportMessagesDelivery();
                    tL_reportMessagesDelivery.peer = lj7Var.j1(j2);
                    tL_reportMessagesDelivery.id.addAll((HashSet) pair3.first);
                    tL_reportMessagesDelivery.push = z;
                    lj7Var.getConnectionsManager().sendRequest(tL_reportMessagesDelivery, null);
                }
                return;
            case 27:
                lj7Var.u2 = 0L;
                lj7Var.y2 = null;
                lj7Var.o2 = lj7Var.getConnectionsManager().getCurrentTime() + 3600;
                lj7.e1().edit().putLong("proxy_dialog", lj7Var.u2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", lj7Var.o2).commit();
                return;
            case 28:
                lj7Var.getNotificationCenter().k(2, 4);
                return;
            default:
                lj7Var.p3();
                return;
        }
    }
}

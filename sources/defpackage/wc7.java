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
public final class wc7 implements Runnable {
    public final byte a;
    public final kh7 b;

    public wc7(kh7 kh7Var, byte b) {
        this.a = b;
        this.b = kh7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kh7 kh7Var = this.b;
        switch (b) {
            case 0:
                rt7.f(kh7Var.currentAccount).k(198, new Object[0]);
                return;
            case 1:
                ag6.D0().j(kh7Var.currentAccount);
                return;
            case 2:
                h71 h71Var = kh7Var.y4;
                if (h71Var != null) {
                    h71Var.a(Boolean.TRUE);
                    kh7Var.y4 = null;
                    return;
                }
                return;
            case 3:
                kh7Var.getNotificationCenter().k(186, new Object[0]);
                return;
            case 4:
                h71 h71Var2 = kh7Var.y4;
                if (h71Var2 != null) {
                    h71Var2.a(Boolean.TRUE);
                    kh7Var.y4 = null;
                    return;
                }
                return;
            case 5:
                h71 h71Var3 = kh7Var.y4;
                if (h71Var3 != null) {
                    h71Var3.a(Boolean.FALSE);
                    kh7Var.y4 = null;
                    return;
                }
                return;
            case 6:
                kh7Var.p3();
                return;
            case 7:
                kh7 messagesController = kh7Var.getMessagesController();
                kh7Var.getNotificationCenter().a(messagesController, 141);
                kh7Var.getNotificationCenter().a(messagesController, 142);
                kh7Var.getNotificationCenter().a(messagesController, 143);
                kh7Var.getNotificationCenter().a(messagesController, 145);
                kh7Var.getNotificationCenter().a(messagesController, 146);
                kh7Var.getNotificationCenter().a(messagesController, 21);
                kh7Var.getNotificationCenter().a(messagesController, 51);
                return;
            case 8:
                wc7 wc7Var = kh7Var.A4;
                pl.r(wc7Var);
                long currentTime = kh7Var.K3 - kh7Var.getConnectionsManager().getCurrentTime();
                if (currentTime > 0) {
                    pl.f3(wc7Var, currentTime);
                    return;
                }
                return;
            case 9:
                kh7Var.getNotificationCenter().k(2, 524288);
                kh7Var.x5();
                return;
            case 10:
                kh7Var.e2 = false;
                return;
            case 11:
                kh7Var.getNotificationsController().g(0);
                return;
            case 12:
                kh7Var.getNotificationsController().g(1);
                return;
            case 13:
                kh7Var.getNotificationsController().g(2);
                return;
            case 14:
                a.w();
                ConnectionsManager connectionsManager = kh7Var.getConnectionsManager();
                connectionsManager.setPushConnectionEnabled(connectionsManager.isPushConnectionEnabled());
                return;
            case 15:
                kh7Var.getNotificationCenter().k(49, new Object[0]);
                kh7Var.getNotificationCenter().k(2, 2);
                kh7Var.getUserConfig().u(true);
                return;
            case 16:
                nic userConfig = kh7Var.getUserConfig();
                if ((userConfig.l0 != null || userConfig.k0 != null) && Math.abs(SystemClock.elapsedRealtime() - userConfig.m0) >= 1800000) {
                    userConfig.t();
                    return;
                }
                return;
            case 17:
                if (kh7Var.n4.D0.f) {
                    ConcurrentHashMap concurrentHashMap = t8d.a;
                    pl.e3(new wua((byte) 26));
                    return;
                }
                return;
            case 18:
                kh7Var.a3(true);
                return;
            case 19:
                kh7Var.K(false);
                return;
            case 20:
                SharedPreferences sharedPreferences = kh7Var.Z3;
                sharedPreferences.getBoolean("EnableContactJoined", true);
                kh7Var.A2 = sharedPreferences.getInt("nextTosCheckTime", 0);
                return;
            case 21:
                kh7Var.q(null, null, null);
                return;
            case 22:
                kh7Var.getNotificationCenter().k(122, new Object[0]);
                return;
            case 23:
                kh7Var.getNotificationCenter().k(245, new Object[0]);
                return;
            case 24:
                kh7Var.getNotificationCenter().k(199, new Object[0]);
                return;
            case 25:
                HashSet hashSet = kh7Var.W4;
                if (!hashSet.isEmpty()) {
                    TL_account.getRequirementsToContact getrequirementstocontact = new TL_account.getRequirementsToContact();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        Long l = (Long) it.next();
                        l.getClass();
                        getrequirementstocontact.id.add(kh7Var.q1(kh7Var.X1(l)));
                        arrayList.add(l);
                    }
                    hashSet.clear();
                    if (!getrequirementstocontact.id.isEmpty()) {
                        kh7Var.getConnectionsManager().sendRequest(getrequirementstocontact, new ry3(kh7Var, arrayList, (byte) 28));
                        return;
                    }
                    return;
                }
                return;
            case 26:
                lm6 lm6Var = new lm6();
                HashSet hashSet2 = kh7Var.h5;
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    Pair pair = (Pair) it2.next();
                    Pair pair2 = (Pair) lm6Var.f(((h4b) pair.first).a);
                    if (pair2 == null) {
                        long j = ((h4b) pair.first).a;
                        pair2 = new Pair(new HashSet(), (AtomicBoolean) pair.second);
                        lm6Var.k(j, pair2);
                    }
                    if (!((AtomicBoolean) pair.second).get()) {
                        ((AtomicBoolean) pair2.second).set(false);
                    }
                    ((HashSet) pair2.first).add(Integer.valueOf(((h4b) pair.first).b));
                }
                hashSet2.clear();
                for (int i = 0; i < lm6Var.m(); i++) {
                    Pair pair3 = (Pair) lm6Var.n(i);
                    long j2 = lm6Var.j(i);
                    boolean z = ((AtomicBoolean) pair3.second).get();
                    TLRPC.TL_reportMessagesDelivery tL_reportMessagesDelivery = new TLRPC.TL_reportMessagesDelivery();
                    tL_reportMessagesDelivery.peer = kh7Var.j1(j2);
                    tL_reportMessagesDelivery.id.addAll((HashSet) pair3.first);
                    tL_reportMessagesDelivery.push = z;
                    kh7Var.getConnectionsManager().sendRequest(tL_reportMessagesDelivery, null);
                }
                return;
            case 27:
                kh7Var.u2 = 0L;
                kh7Var.y2 = null;
                kh7Var.o2 = kh7Var.getConnectionsManager().getCurrentTime() + 3600;
                kh7.e1().edit().putLong("proxy_dialog", kh7Var.u2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", kh7Var.o2).commit();
                return;
            case 28:
                kh7Var.getNotificationCenter().k(2, 4);
                return;
            default:
                kh7Var.P = true;
                return;
        }
    }
}

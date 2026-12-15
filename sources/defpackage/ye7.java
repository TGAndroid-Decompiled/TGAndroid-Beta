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
public final class ye7 implements Runnable {
    public final byte a;
    public final mj7 b;

    public ye7(mj7 mj7Var, byte b) {
        this.a = b;
        this.b = mj7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mj7 mj7Var = this.b;
        switch (b) {
            case 0:
                sv7.f(mj7Var.currentAccount).k(198, new Object[0]);
                return;
            case 1:
                ii6.D0().j(mj7Var.currentAccount);
                return;
            case 2:
                u71 u71Var = mj7Var.y4;
                if (u71Var != null) {
                    u71Var.a(Boolean.TRUE);
                    mj7Var.y4 = null;
                    return;
                }
                return;
            case 3:
                mj7Var.getNotificationCenter().k(186, new Object[0]);
                return;
            case 4:
                u71 u71Var2 = mj7Var.y4;
                if (u71Var2 != null) {
                    u71Var2.a(Boolean.TRUE);
                    mj7Var.y4 = null;
                    return;
                }
                return;
            case 5:
                u71 u71Var3 = mj7Var.y4;
                if (u71Var3 != null) {
                    u71Var3.a(Boolean.FALSE);
                    mj7Var.y4 = null;
                    return;
                }
                return;
            case 6:
                mj7Var.p3();
                return;
            case 7:
                mj7 messagesController = mj7Var.getMessagesController();
                mj7Var.getNotificationCenter().a(messagesController, 141);
                mj7Var.getNotificationCenter().a(messagesController, 142);
                mj7Var.getNotificationCenter().a(messagesController, 143);
                mj7Var.getNotificationCenter().a(messagesController, 145);
                mj7Var.getNotificationCenter().a(messagesController, 146);
                mj7Var.getNotificationCenter().a(messagesController, 21);
                mj7Var.getNotificationCenter().a(messagesController, 51);
                return;
            case 8:
                ye7 ye7Var = mj7Var.C4;
                bm.r(ye7Var);
                long currentTime = mj7Var.K3 - mj7Var.getConnectionsManager().getCurrentTime();
                if (currentTime > 0) {
                    bm.g3(ye7Var, currentTime);
                    return;
                }
                return;
            case 9:
                mj7Var.getNotificationCenter().k(2, 524288);
                mj7Var.x5();
                return;
            case 10:
                mj7Var.q(null, null, null);
                return;
            case 11:
                a.w();
                ConnectionsManager connectionsManager = mj7Var.getConnectionsManager();
                connectionsManager.setPushConnectionEnabled(connectionsManager.isPushConnectionEnabled());
                return;
            case 12:
                glc userConfig = mj7Var.getUserConfig();
                if ((userConfig.l0 != null || userConfig.k0 != null) && Math.abs(SystemClock.elapsedRealtime() - userConfig.m0) >= 1800000) {
                    userConfig.t();
                    return;
                }
                return;
            case 13:
                mj7Var.getNotificationCenter().k(49, new Object[0]);
                mj7Var.getNotificationCenter().k(2, 2);
                mj7Var.getUserConfig().u(true);
                return;
            case 14:
                mj7Var.getNotificationsController().g(0);
                return;
            case 15:
                mj7Var.getNotificationsController().g(1);
                return;
            case 16:
                mj7Var.getNotificationsController().g(2);
                return;
            case 17:
                if (mj7Var.n4.B0.f) {
                    ConcurrentHashMap concurrentHashMap = pbd.a;
                    bm.f3(new hxa((byte) 26));
                    return;
                }
                return;
            case 18:
                mj7Var.a3(true);
                return;
            case 19:
                mj7Var.K(false);
                return;
            case 20:
                SharedPreferences sharedPreferences = mj7Var.Z3;
                sharedPreferences.getBoolean("EnableContactJoined", true);
                mj7Var.A2 = sharedPreferences.getInt("nextTosCheckTime", 0);
                return;
            case 21:
                mj7Var.P = true;
                return;
            case 22:
                mj7Var.getNotificationCenter().k(122, new Object[0]);
                return;
            case 23:
                mj7Var.getNotificationCenter().k(245, new Object[0]);
                return;
            case 24:
                mj7Var.getNotificationCenter().k(199, new Object[0]);
                return;
            case 25:
                HashSet hashSet = mj7Var.Y4;
                if (!hashSet.isEmpty()) {
                    TL_account.getRequirementsToContact getrequirementstocontact = new TL_account.getRequirementsToContact();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        Long l = (Long) it.next();
                        l.getClass();
                        getrequirementstocontact.id.add(mj7Var.q1(mj7Var.X1(l)));
                        arrayList.add(l);
                    }
                    hashSet.clear();
                    if (!getrequirementstocontact.id.isEmpty()) {
                        mj7Var.getConnectionsManager().sendRequest(getrequirementstocontact, new oz3(mj7Var, arrayList, (byte) 28));
                        return;
                    }
                    return;
                }
                return;
            case 26:
                uo6 uo6Var = new uo6();
                HashSet hashSet2 = mj7Var.j5;
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    Pair pair = (Pair) it2.next();
                    Pair pair2 = (Pair) uo6Var.f(((x6b) pair.first).a);
                    if (pair2 == null) {
                        long j = ((x6b) pair.first).a;
                        pair2 = new Pair(new HashSet(), (AtomicBoolean) pair.second);
                        uo6Var.k(j, pair2);
                    }
                    if (!((AtomicBoolean) pair.second).get()) {
                        ((AtomicBoolean) pair2.second).set(false);
                    }
                    ((HashSet) pair2.first).add(Integer.valueOf(((x6b) pair.first).b));
                }
                hashSet2.clear();
                for (int i = 0; i < uo6Var.m(); i++) {
                    Pair pair3 = (Pair) uo6Var.n(i);
                    long j2 = uo6Var.j(i);
                    boolean z = ((AtomicBoolean) pair3.second).get();
                    TLRPC.TL_reportMessagesDelivery tL_reportMessagesDelivery = new TLRPC.TL_reportMessagesDelivery();
                    tL_reportMessagesDelivery.peer = mj7Var.j1(j2);
                    tL_reportMessagesDelivery.id.addAll((HashSet) pair3.first);
                    tL_reportMessagesDelivery.push = z;
                    mj7Var.getConnectionsManager().sendRequest(tL_reportMessagesDelivery, null);
                }
                return;
            case 27:
                mj7Var.u2 = 0L;
                mj7Var.y2 = null;
                mj7Var.o2 = mj7Var.getConnectionsManager().getCurrentTime() + 3600;
                mj7.e1().edit().putLong("proxy_dialog", mj7Var.u2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", mj7Var.o2).commit();
                return;
            case 28:
                mj7Var.getNotificationCenter().k(2, 4);
                return;
            default:
                mj7Var.p3();
                return;
        }
    }
}

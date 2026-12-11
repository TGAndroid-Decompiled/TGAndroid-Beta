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
public final class xd7 implements Runnable {
    public final byte a;
    public final li7 b;

    public xd7(li7 li7Var, byte b) {
        this.a = b;
        this.b = li7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        li7 li7Var = this.b;
        switch (b) {
            case 0:
                ru7.f(li7Var.currentAccount).k(198, new Object[0]);
                return;
            case 1:
                jh6.D0().j(li7Var.currentAccount);
                return;
            case 2:
                r71 r71Var = li7Var.y4;
                if (r71Var != null) {
                    r71Var.a(Boolean.TRUE);
                    li7Var.y4 = null;
                    return;
                }
                return;
            case 3:
                li7Var.getNotificationCenter().k(186, new Object[0]);
                return;
            case 4:
                r71 r71Var2 = li7Var.y4;
                if (r71Var2 != null) {
                    r71Var2.a(Boolean.TRUE);
                    li7Var.y4 = null;
                    return;
                }
                return;
            case 5:
                r71 r71Var3 = li7Var.y4;
                if (r71Var3 != null) {
                    r71Var3.a(Boolean.FALSE);
                    li7Var.y4 = null;
                    return;
                }
                return;
            case 6:
                li7Var.p3();
                return;
            case 7:
                li7 messagesController = li7Var.getMessagesController();
                li7Var.getNotificationCenter().a(messagesController, 141);
                li7Var.getNotificationCenter().a(messagesController, 142);
                li7Var.getNotificationCenter().a(messagesController, 143);
                li7Var.getNotificationCenter().a(messagesController, 145);
                li7Var.getNotificationCenter().a(messagesController, 146);
                li7Var.getNotificationCenter().a(messagesController, 21);
                li7Var.getNotificationCenter().a(messagesController, 51);
                return;
            case 8:
                xd7 xd7Var = li7Var.C4;
                am.r(xd7Var);
                long currentTime = li7Var.K3 - li7Var.getConnectionsManager().getCurrentTime();
                if (currentTime > 0) {
                    am.g3(xd7Var, currentTime);
                    return;
                }
                return;
            case 9:
                li7Var.getNotificationCenter().k(2, 524288);
                li7Var.x5();
                return;
            case 10:
                li7Var.q(null, null, null);
                return;
            case 11:
                a.w();
                ConnectionsManager connectionsManager = li7Var.getConnectionsManager();
                connectionsManager.setPushConnectionEnabled(connectionsManager.isPushConnectionEnabled());
                return;
            case 12:
                djc userConfig = li7Var.getUserConfig();
                if ((userConfig.l0 != null || userConfig.k0 != null) && Math.abs(SystemClock.elapsedRealtime() - userConfig.m0) >= 1800000) {
                    userConfig.t();
                    return;
                }
                return;
            case 13:
                li7Var.getNotificationCenter().k(49, new Object[0]);
                li7Var.getNotificationCenter().k(2, 2);
                li7Var.getUserConfig().u(true);
                return;
            case 14:
                li7Var.getNotificationsController().g(0);
                return;
            case 15:
                li7Var.getNotificationsController().g(1);
                return;
            case 16:
                li7Var.getNotificationsController().g(2);
                return;
            case 17:
                if (li7Var.n4.C0.f) {
                    ConcurrentHashMap concurrentHashMap = j9d.a;
                    am.f3(new fta((byte) 27));
                    return;
                }
                return;
            case 18:
                li7Var.a3(true);
                return;
            case 19:
                li7Var.K(false);
                return;
            case 20:
                SharedPreferences sharedPreferences = li7Var.Z3;
                sharedPreferences.getBoolean("EnableContactJoined", true);
                li7Var.A2 = sharedPreferences.getInt("nextTosCheckTime", 0);
                return;
            case 21:
                li7Var.P = true;
                return;
            case 22:
                li7Var.getNotificationCenter().k(122, new Object[0]);
                return;
            case 23:
                li7Var.getNotificationCenter().k(245, new Object[0]);
                return;
            case 24:
                li7Var.getNotificationCenter().k(199, new Object[0]);
                return;
            case 25:
                HashSet hashSet = li7Var.Y4;
                if (!hashSet.isEmpty()) {
                    TL_account.getRequirementsToContact getrequirementstocontact = new TL_account.getRequirementsToContact();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        Long l = (Long) it.next();
                        l.getClass();
                        getrequirementstocontact.id.add(li7Var.q1(li7Var.X1(l)));
                        arrayList.add(l);
                    }
                    hashSet.clear();
                    if (!getrequirementstocontact.id.isEmpty()) {
                        li7Var.getConnectionsManager().sendRequest(getrequirementstocontact, new xy3(li7Var, arrayList, (byte) 28));
                        return;
                    }
                    return;
                }
                return;
            case 26:
                vn6 vn6Var = new vn6();
                HashSet hashSet2 = li7Var.j5;
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    Pair pair = (Pair) it2.next();
                    Pair pair2 = (Pair) vn6Var.f(((h5b) pair.first).a);
                    if (pair2 == null) {
                        long j = ((h5b) pair.first).a;
                        pair2 = new Pair(new HashSet(), (AtomicBoolean) pair.second);
                        vn6Var.k(j, pair2);
                    }
                    if (!((AtomicBoolean) pair.second).get()) {
                        ((AtomicBoolean) pair2.second).set(false);
                    }
                    ((HashSet) pair2.first).add(Integer.valueOf(((h5b) pair.first).b));
                }
                hashSet2.clear();
                for (int i = 0; i < vn6Var.m(); i++) {
                    Pair pair3 = (Pair) vn6Var.n(i);
                    long j2 = vn6Var.j(i);
                    boolean z = ((AtomicBoolean) pair3.second).get();
                    TLRPC.TL_reportMessagesDelivery tL_reportMessagesDelivery = new TLRPC.TL_reportMessagesDelivery();
                    tL_reportMessagesDelivery.peer = li7Var.j1(j2);
                    tL_reportMessagesDelivery.id.addAll((HashSet) pair3.first);
                    tL_reportMessagesDelivery.push = z;
                    li7Var.getConnectionsManager().sendRequest(tL_reportMessagesDelivery, null);
                }
                return;
            case 27:
                li7Var.u2 = 0L;
                li7Var.y2 = null;
                li7Var.o2 = li7Var.getConnectionsManager().getCurrentTime() + 3600;
                li7.e1().edit().putLong("proxy_dialog", li7Var.u2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", li7Var.o2).commit();
                return;
            case 28:
                li7Var.getNotificationCenter().k(2, 4);
                return;
            default:
                li7Var.p3();
                return;
        }
    }
}

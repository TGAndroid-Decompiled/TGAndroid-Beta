package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.TLRPC;
public final class xi7 implements Runnable {
    public final byte a;
    public final zk7 b;

    public xi7(zk7 zk7Var, byte b) {
        this.a = b;
        this.b = zk7Var;
    }

    private final void a() {
        zk7 zk7Var;
        int i = 0;
        while (true) {
            zk7Var = this.b;
            if (i >= 2) {
                break;
            }
            zk7Var.getUserConfig().w(i, 0, 0, 0L, 0L, 0L, 0L);
            zk7Var.getUserConfig().y(i, 0);
            i++;
        }
        djc userConfig = zk7Var.getUserConfig();
        userConfig.j().edit().remove("filtersLoaded").apply();
        userConfig.Q = false;
        djc userConfig2 = zk7Var.getUserConfig();
        SharedPreferences.Editor edit = userConfig2.j().edit();
        for (String str : userConfig2.j().getAll().keySet()) {
            if (str.startsWith("2pinnedDialogsLoaded")) {
                edit.remove(str);
            }
        }
        edit.apply();
        zk7Var.getNotificationCenter().k(ru7.Q4, new Object[0]);
        zk7Var.getMediaDataController().H0(false, true, null);
        zk7Var.getNotificationCenter().k(ru7.y5, new Object[0]);
        zk7Var.getMessagesController().O1().p();
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xi7.b():void");
    }

    private final void c() {
        zk7 zk7Var = this.b;
        try {
            zk7Var.b.executeFast("DELETE FROM story_pushes").stepThis().dispose();
        } catch (Exception e) {
            zk7Var.p(e, true);
        }
    }

    private final void d() {
        zk7 zk7Var = this.b;
        try {
            zk7Var.b.executeFast("DELETE FROM unread_push_messages WHERE is_reaction = 2").stepThis().dispose();
        } catch (Exception e) {
            zk7Var.p(e, true);
        }
    }

    private final void e() {
        zk7 zk7Var = this.b;
        zk7Var.q(true);
        zk7Var.t();
        zk7Var.X0(1);
        am.f3(new xi7(zk7Var, (byte) 24));
    }

    private final void f() {
        Throwable th;
        SQLiteCursor queryFinalized;
        boolean z;
        zk7 zk7Var = this.b;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                queryFinalized = zk7Var.b.queryFinalized("SELECT * FROM contacts WHERE 1", new Object[0]);
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            ArrayList arrayList3 = new ArrayList();
            while (queryFinalized.next()) {
                TLRPC.TL_contact tL_contact = new TLRPC.TL_contact();
                tL_contact.user_id = queryFinalized.intValue(0);
                if (queryFinalized.intValue(1) == 1) {
                    z = true;
                } else {
                    z = false;
                }
                tL_contact.mutual = z;
                arrayList.add(tL_contact);
                arrayList3.add(Long.valueOf(tL_contact.user_id));
            }
            queryFinalized.dispose();
            if (!arrayList3.isEmpty()) {
                zk7Var.m0(arrayList3, arrayList2, false);
            }
        } catch (Exception e2) {
            e = e2;
            sQLiteCursor = queryFinalized;
            arrayList.clear();
            arrayList2.clear();
            zk7Var.p(e, true);
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            px2 contactsController = zk7Var.getContactsController();
            contactsController.getClass();
            am.f3(new fx2(contactsController, arrayList2, 1, arrayList, (byte) 0));
        } catch (Throwable th3) {
            th = th3;
            sQLiteCursor = queryFinalized;
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
        px2 contactsController2 = zk7Var.getContactsController();
        contactsController2.getClass();
        am.f3(new fx2(contactsController2, arrayList2, 1, arrayList, (byte) 0));
    }

    private final void g() {
        zk7 zk7Var = this.b;
        if (zk7Var.X == null && !zk7Var.a0) {
            zk7Var.Y = 0;
            zk7Var.G1(15000L);
        }
    }

    private final void h() {
        zk7 zk7Var = this.b;
        ArrayList arrayList = zk7Var.getMessagesController().I0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((qh7) arrayList.get(i)).d = ((qh7) arrayList.get(i)).e;
        }
        zk7Var.L = zk7Var.N;
        zk7Var.M = zk7Var.O;
        ru7 notificationCenter = zk7Var.getNotificationCenter();
        int i2 = li7.w5;
        notificationCenter.k(2, 256);
    }

    private final void i() {
        this.b.getMessagesController().F1().a();
    }

    private final void j() {
        zk7 zk7Var = this.b;
        zk7Var.getNotificationCenter().k(ru7.y5, new Object[0]);
        zk7Var.getNotificationCenter().k(ru7.Q4, new Object[0]);
        zk7Var.getMessagesController().F1().a();
    }

    private final void k() {
        this.b.C0();
    }

    private final void l() {
        this.b.getNotificationCenter().k(ru7.y5, new Object[0]);
    }

    private final void m() {
        zk7 zk7Var = this.b;
        ArrayList arrayList = zk7Var.getMessagesController().I0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((qh7) arrayList.get(i)).d = ((qh7) arrayList.get(i)).e;
        }
        zk7Var.L = zk7Var.N;
        zk7Var.M = zk7Var.O;
        ru7 notificationCenter = zk7Var.getNotificationCenter();
        int i2 = li7.w5;
        notificationCenter.k(2, 256);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xi7.run():void");
    }
}

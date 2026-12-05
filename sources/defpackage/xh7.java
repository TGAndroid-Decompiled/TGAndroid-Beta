package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.TLRPC;
public final class xh7 implements Runnable {
    public final byte a;
    public final ak7 b;

    public xh7(ak7 ak7Var, byte b) {
        this.a = b;
        this.b = ak7Var;
    }

    private final void a() {
        ak7 ak7Var;
        int i = 0;
        while (true) {
            ak7Var = this.b;
            if (i >= 2) {
                break;
            }
            ak7Var.getUserConfig().w(i, 0, 0, 0L, 0L, 0L, 0L);
            ak7Var.getUserConfig().y(i, 0);
            i++;
        }
        nic userConfig = ak7Var.getUserConfig();
        userConfig.j().edit().remove("filtersLoaded").apply();
        userConfig.Q = false;
        nic userConfig2 = ak7Var.getUserConfig();
        SharedPreferences.Editor edit = userConfig2.j().edit();
        for (String str : userConfig2.j().getAll().keySet()) {
            if (str.startsWith("2pinnedDialogsLoaded")) {
                edit.remove(str);
            }
        }
        edit.apply();
        ak7Var.getNotificationCenter().k(rt7.Q4, new Object[0]);
        ak7Var.getMediaDataController().H0(false, true, null);
        ak7Var.getNotificationCenter().k(rt7.y5, new Object[0]);
        ak7Var.getMessagesController().O1().p();
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xh7.b():void");
    }

    private final void c() {
        ak7 ak7Var = this.b;
        try {
            ak7Var.b.executeFast("DELETE FROM story_pushes").stepThis().dispose();
        } catch (Exception e) {
            ak7Var.p(e, true);
        }
    }

    private final void d() {
        ak7 ak7Var = this.b;
        try {
            ak7Var.b.executeFast("DELETE FROM unread_push_messages WHERE is_reaction = 2").stepThis().dispose();
        } catch (Exception e) {
            ak7Var.p(e, true);
        }
    }

    private final void e() {
        ak7 ak7Var = this.b;
        ak7Var.q(true);
        ak7Var.t();
        ak7Var.X0(1);
        pl.e3(new xh7(ak7Var, (byte) 24));
    }

    private final void f() {
        Throwable th;
        SQLiteCursor queryFinalized;
        boolean z;
        ak7 ak7Var = this.b;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                queryFinalized = ak7Var.b.queryFinalized("SELECT * FROM contacts WHERE 1", new Object[0]);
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
                ak7Var.m0(arrayList3, arrayList2, false);
            }
        } catch (Exception e2) {
            e = e2;
            sQLiteCursor = queryFinalized;
            arrayList.clear();
            arrayList2.clear();
            ak7Var.p(e, true);
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            ix2 contactsController = ak7Var.getContactsController();
            contactsController.getClass();
            pl.e3(new xw2(contactsController, arrayList2, 1, arrayList, (byte) 0));
        } catch (Throwable th3) {
            th = th3;
            sQLiteCursor = queryFinalized;
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
        ix2 contactsController2 = ak7Var.getContactsController();
        contactsController2.getClass();
        pl.e3(new xw2(contactsController2, arrayList2, 1, arrayList, (byte) 0));
    }

    private final void g() {
        ak7 ak7Var = this.b;
        if (ak7Var.X == null && !ak7Var.a0) {
            ak7Var.Y = 0;
            ak7Var.G1(15000L);
        }
    }

    private final void h() {
        ak7 ak7Var = this.b;
        ArrayList arrayList = ak7Var.getMessagesController().I0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((qg7) arrayList.get(i)).d = ((qg7) arrayList.get(i)).e;
        }
        ak7Var.L = ak7Var.N;
        ak7Var.M = ak7Var.O;
        rt7 notificationCenter = ak7Var.getNotificationCenter();
        int i2 = kh7.u5;
        notificationCenter.k(2, 256);
    }

    private final void i() {
        this.b.getMessagesController().F1().a();
    }

    private final void j() {
        ak7 ak7Var = this.b;
        ak7Var.getNotificationCenter().k(rt7.y5, new Object[0]);
        ak7Var.getNotificationCenter().k(rt7.Q4, new Object[0]);
        ak7Var.getMessagesController().F1().a();
    }

    private final void k() {
        this.b.C0();
    }

    private final void l() {
        this.b.getNotificationCenter().k(rt7.y5, new Object[0]);
    }

    private final void m() {
        ak7 ak7Var = this.b;
        ArrayList arrayList = ak7Var.getMessagesController().I0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((qg7) arrayList.get(i)).d = ((qg7) arrayList.get(i)).e;
        }
        ak7Var.L = ak7Var.N;
        ak7Var.M = ak7Var.O;
        rt7 notificationCenter = ak7Var.getNotificationCenter();
        int i2 = kh7.u5;
        notificationCenter.k(2, 256);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xh7.run():void");
    }
}

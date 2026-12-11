package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class z89 {
    public static volatile z89[] g = new z89[4];
    public static final Object[] h = new Object[4];
    public final int a;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;

    static {
        for (int i = 0; i < 4; i++) {
            h[i] = new Object();
        }
    }

    public z89(int i) {
        this.a = i;
    }

    public static z89 f(int i) {
        z89 z89Var;
        z89 z89Var2 = g[i];
        if (z89Var2 == null) {
            synchronized (h[i]) {
                z89Var = g[i];
                if (z89Var == null) {
                    z89[] z89VarArr = g;
                    z89 z89Var3 = new z89(i);
                    z89VarArr[i] = z89Var3;
                    z89Var = z89Var3;
                }
            }
            return z89Var;
        }
        return z89Var2;
    }

    public static boolean g(String str) {
        if (!"hello".equalsIgnoreCase(str) && !"away".equalsIgnoreCase(str)) {
            return false;
        }
        return true;
    }

    public final void a(String str) {
        y89 y89Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                y89Var = (y89) obj;
                if (TextUtils.equals(str, y89Var.b)) {
                    break;
                }
            } else {
                y89Var = null;
                break;
            }
        }
        if (y89Var != null) {
            arrayList.remove(y89Var);
            ru7.f(this.a).k(ru7.H1, new Object[0]);
        }
    }

    public final void b(Runnable runnable) {
        if (this.f) {
            runnable.run();
        } else {
            i(runnable, true);
        }
    }

    public final y89 c(long j) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            y89 y89Var = (y89) obj;
            if (y89Var.a == j) {
                return y89Var;
            }
        }
        return null;
    }

    public final y89 d(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            y89 y89Var = (y89) obj;
            if (TextUtils.equals(str, y89Var.b)) {
                return y89Var;
            }
        }
        return null;
    }

    public final ArrayList e() {
        ArrayList arrayList = this.d;
        arrayList.clear();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.b;
            if (i < arrayList2.size()) {
                if (!g(((y89) arrayList2.get(i)).b)) {
                    arrayList.add((y89) arrayList2.get(i));
                }
                i++;
            } else {
                return arrayList;
            }
        }
    }

    public final void h() {
        i(null, true);
    }

    public final void i(java.lang.Runnable r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z89.i(java.lang.Runnable, boolean):void");
    }

    public final boolean j(final TLRPC.Update update, String str, int i) {
        if (update instanceof TL_update.TL_updateQuickReplyMessage) {
            b(new p96(this, ((TL_update.TL_updateQuickReplyMessage) update).message, str, i, (byte) 26));
            return true;
        } else if (update instanceof TL_update.TL_updateQuickReplies) {
            b(new Runnable(this) {
                public final z89 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    y89 y89Var;
                    byte b = r3;
                    z89 z89Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = z89Var.a;
                            y89 c = z89Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                z89Var.b.remove(c);
                                z89Var.a(c.b);
                                int i4 = c.a;
                                zk7 a0 = zk7.a0(i3);
                                a0.a.b(new qi7(a0, i4, (byte) 5));
                                z89Var.l();
                                ru7.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            z89 z89Var2 = this.b;
                            int i5 = z89Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            y89 c2 = z89Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    z89Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                ca7 ca7Var = c2.e;
                                if (ca7Var != null) {
                                    i2 = ca7Var.f1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    z89Var2.l();
                                    ru7.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = djc.h(i5).e();
                                zk7 a02 = zk7.a0(i5);
                                a02.a.b(new x89(z89Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = z89Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((y89) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            y89Var = (y89) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        y89Var = null;
                                    }
                                }
                                if (y89Var == null) {
                                    y89Var = new y89();
                                }
                                y89Var.a = tL_quickReply.shortcut_id;
                                y89Var.b = tL_quickReply.shortcut;
                                y89Var.f = tL_quickReply.count;
                                y89Var.c = i6;
                                y89Var.d = tL_quickReply.top_message;
                                ca7 ca7Var2 = y89Var.e;
                                if (ca7Var2 != null && ca7Var2.f1() != tL_quickReply.top_message) {
                                    y89Var.e = null;
                                }
                                arrayList3.add(y89Var);
                                z89Var.a(y89Var.b);
                            }
                            z89Var.l();
                            ru7.f(z89Var.a).k(124, new Object[0]);
                            return;
                        default:
                            z89 z89Var3 = this.b;
                            ArrayList arrayList5 = z89Var3.b;
                            int i8 = z89Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            y89 c3 = z89Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                ca7 ca7Var3 = c3.e;
                                if (ca7Var3 != null && ca7Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = djc.h(i8).e();
                                    zk7 a03 = zk7.a0(i8);
                                    a03.a.b(new x89(z89Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                y89 y89Var2 = new y89();
                                y89Var2.a = tL_quickReply2.shortcut_id;
                                y89Var2.b = tL_quickReply2.shortcut;
                                y89Var2.f = tL_quickReply2.count;
                                y89Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((y89) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(y89Var2);
                                z89Var3.a(y89Var2.b);
                            }
                            z89Var3.l();
                            ru7.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (update instanceof TL_update.TL_updateNewQuickReply) {
            b(new Runnable(this) {
                public final z89 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    y89 y89Var;
                    byte b = r3;
                    z89 z89Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = z89Var.a;
                            y89 c = z89Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                z89Var.b.remove(c);
                                z89Var.a(c.b);
                                int i4 = c.a;
                                zk7 a0 = zk7.a0(i3);
                                a0.a.b(new qi7(a0, i4, (byte) 5));
                                z89Var.l();
                                ru7.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            z89 z89Var2 = this.b;
                            int i5 = z89Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            y89 c2 = z89Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    z89Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                ca7 ca7Var = c2.e;
                                if (ca7Var != null) {
                                    i2 = ca7Var.f1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    z89Var2.l();
                                    ru7.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = djc.h(i5).e();
                                zk7 a02 = zk7.a0(i5);
                                a02.a.b(new x89(z89Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = z89Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((y89) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            y89Var = (y89) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        y89Var = null;
                                    }
                                }
                                if (y89Var == null) {
                                    y89Var = new y89();
                                }
                                y89Var.a = tL_quickReply.shortcut_id;
                                y89Var.b = tL_quickReply.shortcut;
                                y89Var.f = tL_quickReply.count;
                                y89Var.c = i6;
                                y89Var.d = tL_quickReply.top_message;
                                ca7 ca7Var2 = y89Var.e;
                                if (ca7Var2 != null && ca7Var2.f1() != tL_quickReply.top_message) {
                                    y89Var.e = null;
                                }
                                arrayList3.add(y89Var);
                                z89Var.a(y89Var.b);
                            }
                            z89Var.l();
                            ru7.f(z89Var.a).k(124, new Object[0]);
                            return;
                        default:
                            z89 z89Var3 = this.b;
                            ArrayList arrayList5 = z89Var3.b;
                            int i8 = z89Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            y89 c3 = z89Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                ca7 ca7Var3 = c3.e;
                                if (ca7Var3 != null && ca7Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = djc.h(i8).e();
                                    zk7 a03 = zk7.a0(i8);
                                    a03.a.b(new x89(z89Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                y89 y89Var2 = new y89();
                                y89Var2.a = tL_quickReply2.shortcut_id;
                                y89Var2.b = tL_quickReply2.shortcut;
                                y89Var2.f = tL_quickReply2.count;
                                y89Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((y89) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(y89Var2);
                                z89Var3.a(y89Var2.b);
                            }
                            z89Var3.l();
                            ru7.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (update instanceof TL_update.TL_updateDeleteQuickReply) {
            b(new Runnable(this) {
                public final z89 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    y89 y89Var;
                    byte b = r3;
                    z89 z89Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = z89Var.a;
                            y89 c = z89Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                z89Var.b.remove(c);
                                z89Var.a(c.b);
                                int i4 = c.a;
                                zk7 a0 = zk7.a0(i3);
                                a0.a.b(new qi7(a0, i4, (byte) 5));
                                z89Var.l();
                                ru7.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            z89 z89Var2 = this.b;
                            int i5 = z89Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            y89 c2 = z89Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    z89Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                ca7 ca7Var = c2.e;
                                if (ca7Var != null) {
                                    i2 = ca7Var.f1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    z89Var2.l();
                                    ru7.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = djc.h(i5).e();
                                zk7 a02 = zk7.a0(i5);
                                a02.a.b(new x89(z89Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = z89Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((y89) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            y89Var = (y89) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        y89Var = null;
                                    }
                                }
                                if (y89Var == null) {
                                    y89Var = new y89();
                                }
                                y89Var.a = tL_quickReply.shortcut_id;
                                y89Var.b = tL_quickReply.shortcut;
                                y89Var.f = tL_quickReply.count;
                                y89Var.c = i6;
                                y89Var.d = tL_quickReply.top_message;
                                ca7 ca7Var2 = y89Var.e;
                                if (ca7Var2 != null && ca7Var2.f1() != tL_quickReply.top_message) {
                                    y89Var.e = null;
                                }
                                arrayList3.add(y89Var);
                                z89Var.a(y89Var.b);
                            }
                            z89Var.l();
                            ru7.f(z89Var.a).k(124, new Object[0]);
                            return;
                        default:
                            z89 z89Var3 = this.b;
                            ArrayList arrayList5 = z89Var3.b;
                            int i8 = z89Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            y89 c3 = z89Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                ca7 ca7Var3 = c3.e;
                                if (ca7Var3 != null && ca7Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = djc.h(i8).e();
                                    zk7 a03 = zk7.a0(i8);
                                    a03.a.b(new x89(z89Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                y89 y89Var2 = new y89();
                                y89Var2.a = tL_quickReply2.shortcut_id;
                                y89Var2.b = tL_quickReply2.shortcut;
                                y89Var2.f = tL_quickReply2.count;
                                y89Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((y89) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(y89Var2);
                                z89Var3.a(y89Var2.b);
                            }
                            z89Var3.l();
                            ru7.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (!(update instanceof TL_update.TL_updateDeleteQuickReplyMessages)) {
            return false;
        } else {
            b(new Runnable(this) {
                public final z89 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    y89 y89Var;
                    byte b = r3;
                    z89 z89Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = z89Var.a;
                            y89 c = z89Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                z89Var.b.remove(c);
                                z89Var.a(c.b);
                                int i4 = c.a;
                                zk7 a0 = zk7.a0(i3);
                                a0.a.b(new qi7(a0, i4, (byte) 5));
                                z89Var.l();
                                ru7.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            z89 z89Var2 = this.b;
                            int i5 = z89Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            y89 c2 = z89Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    z89Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                ca7 ca7Var = c2.e;
                                if (ca7Var != null) {
                                    i2 = ca7Var.f1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    z89Var2.l();
                                    ru7.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = djc.h(i5).e();
                                zk7 a02 = zk7.a0(i5);
                                a02.a.b(new x89(z89Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = z89Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((y89) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            y89Var = (y89) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        y89Var = null;
                                    }
                                }
                                if (y89Var == null) {
                                    y89Var = new y89();
                                }
                                y89Var.a = tL_quickReply.shortcut_id;
                                y89Var.b = tL_quickReply.shortcut;
                                y89Var.f = tL_quickReply.count;
                                y89Var.c = i6;
                                y89Var.d = tL_quickReply.top_message;
                                ca7 ca7Var2 = y89Var.e;
                                if (ca7Var2 != null && ca7Var2.f1() != tL_quickReply.top_message) {
                                    y89Var.e = null;
                                }
                                arrayList3.add(y89Var);
                                z89Var.a(y89Var.b);
                            }
                            z89Var.l();
                            ru7.f(z89Var.a).k(124, new Object[0]);
                            return;
                        default:
                            z89 z89Var3 = this.b;
                            ArrayList arrayList5 = z89Var3.b;
                            int i8 = z89Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            y89 c3 = z89Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                ca7 ca7Var3 = c3.e;
                                if (ca7Var3 != null && ca7Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = djc.h(i8).e();
                                    zk7 a03 = zk7.a0(i8);
                                    a03.a.b(new x89(z89Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                y89 y89Var2 = new y89();
                                y89Var2.a = tL_quickReply2.shortcut_id;
                                y89Var2.b = tL_quickReply2.shortcut;
                                y89Var2.f = tL_quickReply2.count;
                                y89Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((y89) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(y89Var2);
                                z89Var3.a(y89Var2.b);
                            }
                            z89Var3.l();
                            ru7.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        }
    }

    public final void k(int i, String str) {
        y89 c = c(i);
        if (c == null) {
            return;
        }
        c.b = str;
        TLRPC.TL_messages_editQuickReplyShortcut tL_messages_editQuickReplyShortcut = new TLRPC.TL_messages_editQuickReplyShortcut();
        tL_messages_editQuickReplyShortcut.shortcut_id = i;
        tL_messages_editQuickReplyShortcut.shortcut = str;
        int i2 = this.a;
        ConnectionsManager.getInstance(i2).sendRequest(tL_messages_editQuickReplyShortcut, new vg2((byte) 7));
        l();
        ru7.f(i2).k(ru7.H1, new Object[0]);
    }

    public final void l() {
        zk7 a0 = zk7.a0(this.a);
        a0.a.b(new iz8(this, a0, (byte) 22));
    }
}

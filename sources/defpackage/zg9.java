package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;
public final class zg9 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;

    public zg9(prb prbVar, TLRPC.Chat chat, sr7 sr7Var, long j) {
        this.a = (byte) 15;
        this.d = prbVar;
        this.e = chat;
        this.b = sr7Var;
        this.c = j;
    }

    private final void a() {
        String str;
        String str2;
        final ppb ppbVar = (ppb) this.d;
        final lq lqVar = (lq) this.b;
        Runnable runnable = (Runnable) this.e;
        long j = this.c;
        final byte b = 0;
        int i = 0;
        while (!ppbVar.h) {
            try {
                long h = ppbVar.h(j, 0L);
                if (h < 0) {
                    if (lqVar != null) {
                        cm.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = b;
                                lq lqVar2 = lqVar;
                                ppb ppbVar2 = ppbVar;
                                switch (b2) {
                                    case 0:
                                        ppbVar2.j(lqVar2.b, (hpb) lqVar2.c, (re3) lqVar2.d, null);
                                        return;
                                    default:
                                        ppbVar2.j(lqVar2.b, (hpb) lqVar2.c, (re3) lqVar2.d, null);
                                        return;
                                }
                            }
                        });
                        return;
                    } else if (h == -2) {
                        cm.f3(new hob(ppbVar, runnable, (byte) 4));
                        return;
                    } else {
                        return;
                    }
                }
                int b2 = ppb.b(h);
                ?? obj = new Object();
                long j2 = b2 * 30000;
                byte b3 = b;
                lq lqVar2 = lqVar;
                obj.b = Math.max(0L, j2 - 3500);
                obj.c = ((b2 + 1) * 30000) + 3500;
                long[] jArr = new long[1];
                jArr[b3] = j2;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                float[] e = ppbVar.e(ppbVar.c, obj.b, obj.c, jArr, ppbVar.o);
                obj.a = e;
                obj.d = jArr[b3];
                if (e != null && !ppbVar.h) {
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    String[] strArr = new String[1];
                    boolean[] zArr = new boolean[1];
                    re3 t = DictationAsr.t(obj.a, strArr, zArr);
                    StringBuilder sb = new StringBuilder();
                    sb.append("Dictation: captions: chunk ");
                    sb.append(b2);
                    sb.append(" heard in ");
                    sb.append(SystemClock.elapsedRealtime() - elapsedRealtime2);
                    sb.append(" ms (decoded in ");
                    sb.append(elapsedRealtime2 - elapsedRealtime);
                    sb.append(" ms): ");
                    if (t != null) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(t);
                        if (zArr[b3]) {
                            str2 = "";
                        } else {
                            str2 = ", unsure";
                        }
                        sb2.append(str2);
                        str = sb2.toString();
                    } else {
                        str = strArr[b3];
                        if (str == null) {
                            str = "no verdict";
                        }
                    }
                    sb.append(str);
                    pj4.b(sb.toString());
                    if (t != null) {
                        if (!zArr[b3]) {
                            if (lqVar2 == null) {
                                lqVar = new lq(b2, (hpb) obj, t);
                            } else {
                                lqVar = lqVar2;
                            }
                            i++;
                            if (i >= 3) {
                                cm.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b22 = b;
                                        lq lqVar22 = lqVar;
                                        ppb ppbVar2 = ppbVar;
                                        switch (b22) {
                                            case 0:
                                                ppbVar2.j(lqVar22.b, (hpb) lqVar22.c, (re3) lqVar22.d, null);
                                                return;
                                            default:
                                                ppbVar2.j(lqVar22.b, (hpb) lqVar22.c, (re3) lqVar22.d, null);
                                                return;
                                        }
                                    }
                                });
                                return;
                            }
                            j = obj.c;
                            b = b3;
                        } else {
                            cm.f3(new dpb(ppbVar, b2, obj, t, strArr, (byte) 0));
                            return;
                        }
                    } else if (strArr[b3] != null) {
                        cm.f3(new dpb(ppbVar, b2, obj, t, strArr, (byte) 0));
                        return;
                    } else {
                        lqVar = lqVar2;
                        j = obj.c;
                        b = b3;
                    }
                } else {
                    return;
                }
            } catch (Throwable th) {
                pj4.e("Dictation: captions: can't look for speech", th);
                return;
            }
        }
    }

    private final void b() {
        khc khcVar = (khc) this.d;
        TLObject tLObject = (TLObject) this.b;
        uic uicVar = (uic) this.e;
        khcVar.getClass();
        ArrayList arrayList = new ArrayList();
        Object obj = null;
        Object obj2 = null;
        int i = 0;
        if (tLObject instanceof TLRPC.TL_messages_forumTopics) {
            TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject;
            cu6 cu6Var = new cu6();
            for (int i2 = 0; i2 < tL_messages_forumTopics.messages.size(); i2++) {
                cu6Var.k(tL_messages_forumTopics.messages.get(i2).id, tL_messages_forumTopics.messages.get(i2));
            }
            khcVar.getMessagesController().k4(tL_messages_forumTopics.users, false);
            khcVar.getMessagesController().d4(tL_messages_forumTopics.chats, false);
            ArrayList<TLRPC.TL_forumTopic> arrayList2 = tL_messages_forumTopics.topics;
            long j = this.c;
            khcVar.u(j, arrayList2, cu6Var, false, 2, -1);
            khcVar.getMessagesStorage().G1(khcVar.getConnectionsManager().getCurrentTime(), -j, (List) khcVar.a.f(j), true);
            khcVar.getMessagesStorage().n1(tL_messages_forumTopics.messages, false, true, false, 0, false, 0, 0L);
            ArrayList<TLRPC.TL_forumTopic> arrayList3 = tL_messages_forumTopics.topics;
            int size = arrayList3.size();
            int i3 = 0;
            while (i3 < size) {
                TLRPC.TL_forumTopic tL_forumTopic = arrayList3.get(i3);
                i3++;
                TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                TLRPC.TL_forumTopic f = khcVar.f(j, tL_forumTopic2.id);
                if (f != null) {
                    tL_forumTopic2 = f;
                }
                arrayList.add(tL_forumTopic2);
            }
            int i4 = tL_messages_forumTopics.count;
            if (!tL_messages_forumTopics.topics.isEmpty()) {
                TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) y40.g(1, tL_messages_forumTopics.topics);
                TLRPC.Message message = (TLRPC.Message) cu6Var.f(tL_forumTopic3.top_message);
                ?? obj3 = new Object();
                if (tL_messages_forumTopics.order_by_create_date) {
                    i = tL_forumTopic3.date;
                } else if (message != null) {
                    i = message.date;
                }
                obj3.a = i;
                obj3.b = tL_forumTopic3.top_message;
                obj3.c = tL_forumTopic3.id;
                obj2 = obj3;
            }
            i = i4;
            obj = obj2;
        }
        uicVar.a(arrayList, obj, Integer.valueOf(i));
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zg9.run():void");
    }

    public zg9(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = obj2;
        this.e = obj3;
    }

    public zg9(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = j;
        this.e = obj3;
    }

    public zg9(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.c = j;
    }
}

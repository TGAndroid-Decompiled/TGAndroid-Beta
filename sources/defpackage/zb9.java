package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;
public final class zb9 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;

    public zb9(vlb vlbVar, TLRPC.Chat chat, en7 en7Var, long j) {
        this.a = (byte) 15;
        this.d = vlbVar;
        this.e = chat;
        this.b = en7Var;
        this.c = j;
    }

    private final void a() {
        String str;
        String str2;
        final wjb wjbVar = (wjb) this.d;
        final kq kqVar = (kq) this.b;
        Runnable runnable = (Runnable) this.e;
        long j = this.c;
        final byte b = 0;
        int i = 0;
        while (!wjbVar.i) {
            try {
                long g = wjbVar.g(j, 0L);
                if (g < 0) {
                    if (kqVar != null) {
                        bm.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = b;
                                kq kqVar2 = kqVar;
                                wjb wjbVar2 = wjbVar;
                                switch (b2) {
                                    case 0:
                                        wjbVar2.k(kqVar2.b, (pjb) kqVar2.c, (ue3) kqVar2.d, null);
                                        return;
                                    default:
                                        wjbVar2.k(kqVar2.b, (pjb) kqVar2.c, (ue3) kqVar2.d, null);
                                        return;
                                }
                            }
                        });
                        return;
                    } else if (g == -2) {
                        bm.g3(new ijb(wjbVar, runnable, b));
                        return;
                    } else {
                        return;
                    }
                }
                int b2 = wjb.b(g);
                ?? obj = new Object();
                long j2 = b2 * 30000;
                byte b3 = b;
                kq kqVar2 = kqVar;
                obj.b = Math.max(0L, j2 - 3500);
                obj.c = ((b2 + 1) * 30000) + 3500;
                long[] jArr = new long[1];
                jArr[b3] = j2;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                float[] d = wjbVar.d(wjbVar.c, obj.b, obj.c, jArr, wjbVar.p);
                obj.a = d;
                obj.d = jArr[b3];
                if (d != null && !wjbVar.i) {
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    String[] strArr = new String[1];
                    boolean[] zArr = new boolean[1];
                    ue3 C = DictationAsr.C(obj.a, strArr, zArr);
                    StringBuilder sb = new StringBuilder();
                    sb.append("Dictation: captions: chunk ");
                    sb.append(b2);
                    sb.append(" heard in ");
                    sb.append(SystemClock.elapsedRealtime() - elapsedRealtime2);
                    sb.append(" ms (decoded in ");
                    sb.append(elapsedRealtime2 - elapsedRealtime);
                    sb.append(" ms): ");
                    if (C != null) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(C);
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
                    zf4.b(sb.toString());
                    if (C != null) {
                        if (!zArr[b3]) {
                            if (kqVar2 == null) {
                                kqVar = new kq(b2, (pjb) obj, C);
                            } else {
                                kqVar = kqVar2;
                            }
                            i++;
                            if (i >= 3) {
                                bm.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b22 = b;
                                        kq kqVar22 = kqVar;
                                        wjb wjbVar2 = wjbVar;
                                        switch (b22) {
                                            case 0:
                                                wjbVar2.k(kqVar22.b, (pjb) kqVar22.c, (ue3) kqVar22.d, null);
                                                return;
                                            default:
                                                wjbVar2.k(kqVar22.b, (pjb) kqVar22.c, (ue3) kqVar22.d, null);
                                                return;
                                        }
                                    }
                                });
                                return;
                            }
                            j = obj.c;
                            b = b3;
                        } else {
                            bm.g3(new xeb(wjbVar, b2, (Object) obj, C, strArr, (byte) 1));
                            return;
                        }
                    } else if (strArr[b3] != null) {
                        bm.g3(new xeb(wjbVar, b2, (Object) obj, C, strArr, (byte) 1));
                        return;
                    } else {
                        kqVar = kqVar2;
                        j = obj.c;
                        b = b3;
                    }
                } else {
                    return;
                }
            } catch (Throwable th) {
                zf4.e("Dictation: captions: can't look for speech", th);
                return;
            }
        }
    }

    private final void b() {
        sbc sbcVar = (sbc) this.d;
        TLObject tLObject = (TLObject) this.b;
        adc adcVar = (adc) this.e;
        sbcVar.getClass();
        ArrayList arrayList = new ArrayList();
        Object obj = null;
        Object obj2 = null;
        int i = 0;
        if (tLObject instanceof TLRPC.TL_messages_forumTopics) {
            TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject;
            kp6 kp6Var = new kp6();
            for (int i2 = 0; i2 < tL_messages_forumTopics.messages.size(); i2++) {
                kp6Var.k(tL_messages_forumTopics.messages.get(i2).id, tL_messages_forumTopics.messages.get(i2));
            }
            sbcVar.getMessagesController().m4(tL_messages_forumTopics.users, false);
            sbcVar.getMessagesController().f4(tL_messages_forumTopics.chats, false);
            ArrayList<TLRPC.TL_forumTopic> arrayList2 = tL_messages_forumTopics.topics;
            long j = this.c;
            sbcVar.v(j, arrayList2, kp6Var, false, 2, -1);
            sbcVar.getMessagesStorage().G1(sbcVar.getConnectionsManager().getCurrentTime(), -j, (List) sbcVar.a.f(j), true);
            sbcVar.getMessagesStorage().n1(tL_messages_forumTopics.messages, false, true, false, 0, false, 0, 0L);
            ArrayList<TLRPC.TL_forumTopic> arrayList3 = tL_messages_forumTopics.topics;
            int size = arrayList3.size();
            int i3 = 0;
            while (i3 < size) {
                TLRPC.TL_forumTopic tL_forumTopic = arrayList3.get(i3);
                i3++;
                TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                TLRPC.TL_forumTopic g = sbcVar.g(j, tL_forumTopic2.id);
                if (g != null) {
                    tL_forumTopic2 = g;
                }
                arrayList.add(tL_forumTopic2);
            }
            int i4 = tL_messages_forumTopics.count;
            if (!tL_messages_forumTopics.topics.isEmpty()) {
                TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) o40.h(1, tL_messages_forumTopics.topics);
                TLRPC.Message message = (TLRPC.Message) kp6Var.f(tL_forumTopic3.top_message);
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
        adcVar.a(arrayList, obj, Integer.valueOf(i));
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zb9.run():void");
    }

    public zb9(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = obj2;
        this.e = obj3;
    }

    public zb9(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = j;
        this.e = obj3;
    }

    public zb9(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.c = j;
    }
}

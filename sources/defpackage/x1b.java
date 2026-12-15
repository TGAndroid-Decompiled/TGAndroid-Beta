package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicMarkableReference;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class x1b implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public x1b(n3b n3bVar, TL_stars.StarGift starGift, ArrayList arrayList, Runnable runnable) {
        this.a = (byte) 2;
        this.b = n3bVar;
        this.e = starGift;
        this.d = arrayList;
        this.c = runnable;
    }

    private final void a() {
        TLObject tLObject = (TLObject) this.c;
        String str = (String) this.d;
        de deVar = (de) this.e;
        y7c y7cVar = ((u7c) this.b).a;
        if (tLObject != null) {
            TLRPC.Updates updates = (TLRPC.Updates) tLObject;
            for (int i = 0; i < updates.updates.size(); i++) {
                if (updates.updates.get(i) instanceof TL_update.TL_updateMessageID) {
                    TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) updates.updates.get(i);
                    TLRPC.TL_messageActionTopicCreate tL_messageActionTopicCreate = new TLRPC.TL_messageActionTopicCreate();
                    tL_messageActionTopicCreate.title = str;
                    TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                    tL_messageService.action = tL_messageActionTopicCreate;
                    tL_messageService.peer_id = y7cVar.getMessagesController().y1(y7cVar.a);
                    tL_messageService.dialog_id = y7cVar.a;
                    tL_messageService.id = tL_updateMessageID.id;
                    tL_messageService.date = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new xa7(y7c.d0(y7cVar), tL_messageService, false, false));
                    TLRPC.Chat M0 = y7cVar.getMessagesController().M0(Long.valueOf(-y7cVar.a));
                    TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                    tL_forumTopic.id = tL_updateMessageID.id;
                    long j = y7cVar.b;
                    if (j != 0) {
                        tL_forumTopic.icon_emoji_id = j;
                        tL_forumTopic.flags |= 1;
                    }
                    tL_forumTopic.my = true;
                    tL_forumTopic.flags |= 2;
                    tL_forumTopic.topicStartMessage = tL_messageService;
                    tL_forumTopic.title = str;
                    tL_forumTopic.top_message = tL_messageService.id;
                    tL_forumTopic.topMessage = tL_messageService;
                    tL_forumTopic.from_id = y7cVar.getMessagesController().y1(y7cVar.getUserConfig().n);
                    tL_forumTopic.notify_settings = new TLRPC.TL_peerNotifySettings();
                    tL_forumTopic.icon_color = y7cVar.F;
                    gw1 gw1Var = y7cVar.E;
                    if (gw1Var != null) {
                        gw1Var.db();
                        gw1Var.hb();
                        gw1Var.Nb(arrayList, M0, tL_messageService.id, 1, 1, tL_forumTopic);
                        gw1Var.c = true;
                        gw1Var.M6();
                        gw1Var.xd(true);
                        gw1Var.p1.n(true);
                        gw1Var.Dd();
                        gw1Var.g2.setCurrentTopic(gw1Var.c());
                        gw1Var.Ad(true);
                        gw1Var.Oc(true);
                        gw1Var.A7(true);
                        gw1Var.G4(true, true);
                        gw1Var.Wa();
                        y7cVar.getMessagesController().j4.q(y7cVar.a, tL_forumTopic, true);
                        y7cVar.finishFragment();
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", -y7cVar.a);
                        bundle.putInt("message_id", 1);
                        bundle.putInt("unread_count", 0);
                        bundle.putBoolean("historyPreloaded", false);
                        gw1 gw1Var2 = new gw1(bundle);
                        gw1Var2.Nb(arrayList, M0, tL_messageService.id, 1, 1, tL_forumTopic);
                        gw1Var2.c = true;
                        y7cVar.getMessagesController().j4.q(y7cVar.a, tL_forumTopic, true);
                        y7cVar.presentFragment(gw1Var2);
                    }
                }
            }
        }
        deVar.dismiss();
    }

    private final void b() {
        String G;
        mhc mhcVar = (mhc) this.b;
        String str = (String) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        if (((TLObject) this.c) instanceof TLRPC.TL_boolTrue) {
            mhcVar.e0(new zrb(mhcVar, str, (byte) 25));
        } else if (tL_error != null && !tL_error.text.startsWith("CODE_INVALID")) {
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                int intValue = Utilities.z(tL_error.text).intValue();
                if (intValue < 60) {
                    G = fi6.G(intValue, "Seconds", new Object[0]);
                } else {
                    G = fi6.G(intValue / 60, "Minutes", new Object[0]);
                }
                mhcVar.H0(fi6.M0(2131743489, null), fi6.a0("FloodWaitTime", null, 2131750640, G));
                return;
            }
            mhcVar.H0(fi6.M0(2131743489, null), tL_error.text);
        } else {
            mhcVar.z0();
        }
    }

    private final void c() {
        sic sicVar = (sic) this.b;
        HashSet hashSet = (HashSet) this.c;
        ArrayList arrayList = (ArrayList) this.e;
        int i = sicVar.a;
        ij7.s1(i).k4((ArrayList) this.d, true);
        ArrayList arrayList2 = sicVar.b;
        boolean isEmpty = arrayList2.isEmpty();
        int i2 = 0;
        while (i2 < arrayList2.size()) {
            ric ricVar = (ric) arrayList2.get(i2);
            if (ricVar == null || ricVar.a() <= 0 || hashSet.contains(Long.valueOf(ricVar.b))) {
                arrayList2.remove(i2);
                i2--;
            }
            i2++;
        }
        arrayList2.addAll(arrayList);
        boolean isEmpty2 = arrayList2.isEmpty();
        sicVar.c = true;
        sicVar.d = false;
        if (isEmpty != isEmpty2) {
            ov7.f(i).k(ov7.g3, new Object[0]);
        }
        sicVar.e();
        if (sicVar.e) {
            sicVar.e = false;
            sicVar.d();
        }
    }

    private final void d() {
        String e;
        BufferedWriter bufferedWriter;
        it2 it2Var = (it2) this.b;
        String str = (String) this.c;
        Map map = (Map) this.d;
        List list = (List) this.e;
        dm7 dm7Var = (dm7) it2Var.a;
        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) it2Var.h;
        if (((String) atomicMarkableReference.getReference()) != null) {
            dm7Var.i(str, (String) atomicMarkableReference.getReference());
        }
        if (!map.isEmpty()) {
            dm7Var.h(str, map, false);
        }
        if (!list.isEmpty()) {
            File b = dm7Var.a.b(str, "rollouts-state");
            if (list.isEmpty()) {
                dm7.g(b, "Rollout state is empty for session: " + str);
                return;
            }
            BufferedWriter bufferedWriter2 = null;
            try {
                try {
                    e = dm7.e(list);
                    bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(b), dm7.b));
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e2) {
                e = e2;
            }
            try {
                bufferedWriter.write(e);
                bufferedWriter.flush();
                up2.b(bufferedWriter, "Failed to close rollouts state file.");
            } catch (Exception e3) {
                e = e3;
                bufferedWriter2 = bufferedWriter;
                Log.w("FirebaseCrashlytics", "Error serializing rollouts state.", e);
                dm7.f(b);
                up2.b(bufferedWriter2, "Failed to close rollouts state file.");
            } catch (Throwable th2) {
                th = th2;
                bufferedWriter2 = bufferedWriter;
                up2.b(bufferedWriter2, "Failed to close rollouts state file.");
                throw th;
            }
        }
    }

    private final void e() {
        e Q;
        jlc jlcVar = (jlc) this.b;
        String str = (String) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        TLObject tLObject = (TLObject) this.e;
        int i = jlcVar.a;
        ArrayList arrayList = (ArrayList) jlcVar.c.remove(str);
        if (arrayList != null) {
            int i2 = 0;
            if (tL_error != null) {
                String str2 = tL_error.text;
                if (str2 != null && "STARREF_EXPIRED".equals(str2)) {
                    while (i2 < arrayList.size()) {
                        ((qmc) arrayList.get(i2)).a(Long.MAX_VALUE);
                        i2++;
                    }
                    return;
                }
                while (i2 < arrayList.size()) {
                    ((qmc) arrayList.get(i2)).a(null);
                    i2++;
                }
                String str3 = tL_error.text;
                if (str3 != null && str3.contains("FLOOD_WAIT") && (Q = LaunchActivity.Q()) != null) {
                    c4c.x(null, 2131750641, m41.b0(Q), null);
                    return;
                }
                return;
            }
            TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
            ij7.s1(i).k4(tL_contacts_resolvedPeer.users, false);
            ij7.s1(i).d4(tL_contacts_resolvedPeer.chats, false);
            wl7.a0(i).p1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
            long C1 = xa7.C1(tL_contacts_resolvedPeer.peer);
            jlcVar.b.put(str, new ilc(C1));
            while (i2 < arrayList.size()) {
                ((qmc) arrayList.get(i2)).a(Long.valueOf(C1));
                i2++;
            }
        }
    }

    private final void f() {
        VoIPPreNotificationService.lambda$acknowledge$2((TLObject) this.b, (TLRPC.TL_error) this.c, (Context) this.d, (Runnable) this.e);
    }

    private final void g() {
        ((VoIPService) this.b).lambda$startGroupCheckShortpoll$66((TLRPC.TL_error) this.c, (TLObject) this.d, (TL_phone.checkGroupCall) this.e);
    }

    private final void h() {
        ((VoIPService) this.b).lambda$startConferenceGroupCall$34((TLObject) this.c, (k5) this.d, (TLRPC.TL_error) this.e);
    }

    private final void i() {
        ((VoIPService) this.b).lambda$startOutgoingCall$9((TLRPC.TL_error) this.c, (TLObject) this.d, (byte[]) this.e);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x1b.run():void");
    }

    public x1b(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public x1b(Object obj, ArrayList arrayList, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = arrayList;
        this.c = obj2;
        this.e = obj3;
    }
}

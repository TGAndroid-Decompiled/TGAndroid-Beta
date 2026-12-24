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
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class x3b implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public x3b(loc locVar, String str, TLRPC.TL_error tL_error, TLObject tLObject) {
        this.a = (byte) 24;
        this.b = locVar;
        this.d = str;
        this.e = tL_error;
        this.c = tLObject;
    }

    private final void a() {
        TLObject tLObject = (TLObject) this.c;
        String str = (String) this.d;
        de deVar = (de) this.e;
        yac yacVar = ((uac) this.b).a;
        if (tLObject != null) {
            TLRPC.Updates updates = (TLRPC.Updates) tLObject;
            for (int i = 0; i < updates.updates.size(); i++) {
                if (updates.updates.get(i) instanceof TL_update.TL_updateMessageID) {
                    TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) updates.updates.get(i);
                    TLRPC.TL_messageActionTopicCreate tL_messageActionTopicCreate = new TLRPC.TL_messageActionTopicCreate();
                    tL_messageActionTopicCreate.title = str;
                    TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                    tL_messageService.action = tL_messageActionTopicCreate;
                    tL_messageService.peer_id = yacVar.getMessagesController().A1(yacVar.a);
                    tL_messageService.dialog_id = yacVar.a;
                    tL_messageService.id = tL_updateMessageID.id;
                    tL_messageService.date = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new fc7(yac.c0(yacVar), tL_messageService, false, false));
                    TLRPC.Chat M0 = yacVar.getMessagesController().M0(Long.valueOf(-yacVar.a));
                    TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                    tL_forumTopic.id = tL_updateMessageID.id;
                    long j = yacVar.b;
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
                    tL_forumTopic.from_id = yacVar.getMessagesController().A1(yacVar.getUserConfig().n);
                    tL_forumTopic.notify_settings = new TLRPC.TL_peerNotifySettings();
                    tL_forumTopic.icon_color = yacVar.F;
                    zv1 zv1Var = yacVar.E;
                    if (zv1Var != null) {
                        zv1Var.fb();
                        zv1Var.jb();
                        zv1Var.Qb(arrayList, M0, tL_messageService.id, 1, 1, tL_forumTopic);
                        zv1Var.c = true;
                        zv1Var.M6();
                        zv1Var.Bd(true);
                        zv1Var.q1.n(true);
                        zv1Var.Hd();
                        zv1Var.h2.setCurrentTopic(zv1Var.c());
                        zv1Var.Ed(true);
                        zv1Var.Sc(true);
                        zv1Var.B7(true);
                        zv1Var.G4(true, true);
                        zv1Var.Ya();
                        yacVar.getMessagesController().j4.r(yacVar.a, tL_forumTopic, true);
                        yacVar.finishFragment();
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", -yacVar.a);
                        bundle.putInt("message_id", 1);
                        bundle.putInt("unread_count", 0);
                        bundle.putBoolean("historyPreloaded", false);
                        zv1 zv1Var2 = new zv1(bundle);
                        zv1Var2.Qb(arrayList, M0, tL_messageService.id, 1, 1, tL_forumTopic);
                        zv1Var2.c = true;
                        yacVar.getMessagesController().j4.r(yacVar.a, tL_forumTopic, true);
                        yacVar.presentFragment(zv1Var2);
                    }
                }
            }
        }
        deVar.dismiss();
    }

    private final void b() {
        aic aicVar = (aic) this.b;
        fc7 fc7Var = (fc7) this.c;
        b31 b31Var = (b31) this.d;
        fc7Var.k.originalLanguage = "und";
        aicVar.getMessagesStorage().c2(b31Var.a, fc7Var.k);
        aicVar.M.remove(b31Var);
        ((ir2) this.e).a("und");
    }

    private final void c() {
        aic aicVar = (aic) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        storyItem.detectedLng = (String) this.d;
        aicVar.getMessagesController().Q1().k.h(storyItem.dialogId, storyItem);
        aicVar.K.remove((yhc) this.e);
    }

    private final void d() {
        String G;
        lkc lkcVar = (lkc) this.b;
        String str = (String) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        if (((TLObject) this.c) instanceof TLRPC.TL_boolTrue) {
            lkcVar.d0(new pfc(lkcVar, str, (byte) 7));
        } else if (tL_error != null && !tL_error.text.startsWith("CODE_INVALID")) {
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                int intValue = Utilities.z(tL_error.text).intValue();
                if (intValue < 60) {
                    G = wi6.G(intValue, "Seconds", new Object[0]);
                } else {
                    G = wi6.G(intValue / 60, "Minutes", new Object[0]);
                }
                lkcVar.H0(wi6.M0(2131743408, null), wi6.a0("FloodWaitTime", null, 2131750637, G));
                return;
            }
            lkcVar.H0(wi6.M0(2131743408, null), tL_error.text);
        } else {
            lkcVar.z0();
        }
    }

    private final void e() {
        rlc rlcVar = (rlc) this.b;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        int i = rlcVar.a;
        pk7.u1(i).m4((ArrayList) this.c, true);
        ArrayList arrayList2 = rlcVar.b;
        boolean isEmpty = arrayList2.isEmpty();
        int i2 = 0;
        while (i2 < arrayList2.size()) {
            qlc qlcVar = (qlc) arrayList2.get(i2);
            if (qlcVar == null || qlcVar.a() <= 0 || hashSet.contains(Long.valueOf(qlcVar.b))) {
                arrayList2.remove(i2);
                i2--;
            }
            i2++;
        }
        arrayList2.addAll(arrayList);
        boolean isEmpty2 = arrayList2.isEmpty();
        rlcVar.c = true;
        rlcVar.d = false;
        if (isEmpty != isEmpty2) {
            xw7.f(i).k(xw7.g3, new Object[0]);
        }
        rlcVar.e();
        if (rlcVar.e) {
            rlcVar.e = false;
            rlcVar.d();
        }
    }

    private final void f() {
        String e;
        BufferedWriter bufferedWriter;
        eh4 eh4Var = (eh4) this.b;
        String str = (String) this.c;
        Map map = (Map) this.d;
        List list = (List) this.e;
        ln7 ln7Var = (ln7) eh4Var.b;
        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) eh4Var.h;
        if (((String) atomicMarkableReference.getReference()) != null) {
            ln7Var.i(str, (String) atomicMarkableReference.getReference());
        }
        if (!map.isEmpty()) {
            ln7Var.h(str, map, false);
        }
        if (!list.isEmpty()) {
            File b = ln7Var.a.b(str, "rollouts-state");
            if (list.isEmpty()) {
                ln7.g(b, "Rollout state is empty for session: " + str);
                return;
            }
            BufferedWriter bufferedWriter2 = null;
            try {
                try {
                    e = ln7.e(list);
                    bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(b), ln7.b));
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e2) {
                e = e2;
            }
            try {
                bufferedWriter.write(e);
                bufferedWriter.flush();
                sp2.b(bufferedWriter, "Failed to close rollouts state file.");
            } catch (Exception e3) {
                e = e3;
                bufferedWriter2 = bufferedWriter;
                Log.w("FirebaseCrashlytics", "Error serializing rollouts state.", e);
                ln7.f(b);
                sp2.b(bufferedWriter2, "Failed to close rollouts state file.");
            } catch (Throwable th2) {
                th = th2;
                bufferedWriter2 = bufferedWriter;
                sp2.b(bufferedWriter2, "Failed to close rollouts state file.");
                throw th;
            }
        }
    }

    private final void g() {
        e R;
        loc locVar = (loc) this.b;
        String str = (String) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        TLObject tLObject = (TLObject) this.c;
        int i = locVar.a;
        ArrayList arrayList = (ArrayList) locVar.c.remove(str);
        if (arrayList != null) {
            int i2 = 0;
            if (tL_error != null) {
                String str2 = tL_error.text;
                if (str2 != null && "STARREF_EXPIRED".equals(str2)) {
                    while (i2 < arrayList.size()) {
                        ((cqc) arrayList.get(i2)).a(Long.MAX_VALUE);
                        i2++;
                    }
                    return;
                }
                while (i2 < arrayList.size()) {
                    ((cqc) arrayList.get(i2)).a(null);
                    i2++;
                }
                String str3 = tL_error.text;
                if (str3 != null && str3.contains("FLOOD_WAIT") && (R = LaunchActivity.R()) != null) {
                    m0c.x(null, 2131750638, j41.b0(R), null);
                    return;
                }
                return;
            }
            TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
            pk7.u1(i).m4(tL_contacts_resolvedPeer.users, false);
            pk7.u1(i).f4(tL_contacts_resolvedPeer.chats, false);
            en7.a0(i).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
            long F1 = fc7.F1(tL_contacts_resolvedPeer.peer);
            locVar.b.put(str, new koc(F1));
            while (i2 < arrayList.size()) {
                ((cqc) arrayList.get(i2)).a(Long.valueOf(F1));
                i2++;
            }
        }
    }

    private final void h() {
        ((VideoAds) this.b).lambda$show$14((Context) this.c, (TLRPC.TL_sponsoredMessage) this.d, (g16) this.e);
    }

    private final void i() {
        VoIPPreNotificationService.lambda$acknowledge$2((TLObject) this.c, (TLRPC.TL_error) this.e, (Context) this.b, (Runnable) this.d);
    }

    private final void j() {
        ((VoIPService) this.b).lambda$startConferenceGroupCall$34((TLObject) this.c, (k5) this.d, (TLRPC.TL_error) this.e);
    }

    private final void k() {
        ((VoIPService) this.b).lambda$startOutgoingCall$9((TLRPC.TL_error) this.e, (TLObject) this.c, (byte[]) this.d);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x3b.run():void");
    }

    public x3b(tw7 tw7Var, TLRPC.TL_error tL_error, TLObject tLObject, Object obj, byte b) {
        this.a = b;
        this.b = tw7Var;
        this.e = tL_error;
        this.c = tLObject;
        this.d = obj;
    }

    public x3b(byte b, Object obj, Object obj2, Object obj3, TLObject tLObject) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = tLObject;
        this.e = obj3;
    }

    public x3b(Context context, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 26;
        this.c = tLObject;
        this.e = tL_error;
        this.b = context;
        this.d = runnable;
    }

    public x3b(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public x3b(TLObject tLObject, n0c n0cVar, o0c o0cVar, TLRPC.TL_theme tL_theme) {
        this.a = (byte) 14;
        this.c = tLObject;
        this.b = n0cVar;
        this.d = o0cVar;
        this.e = tL_theme;
    }
}

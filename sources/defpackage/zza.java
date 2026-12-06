package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.widget.FrameLayout;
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
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class zza implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public zza(gsb gsbVar, wd wdVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 11;
        this.b = gsbVar;
        this.e = wdVar;
        this.d = tLObject;
        this.c = tL_error;
    }

    private final void a() {
        jbc jbcVar = (jbc) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
        tac tacVar = jbcVar.u1;
        ibc ibcVar = jbcVar.D1;
        jbcVar.h1 = null;
        if (tL_error != null && "TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error.text)) {
            jbcVar.P0();
            return;
        }
        if (tLObject instanceof TLRPC.TL_messages_translateResult) {
            TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) tLObject;
            if (!tL_messages_translateResult.result.isEmpty() && tL_messages_translateResult.result.get(0) != null && tL_messages_translateResult.result.get(0).text != null) {
                jbcVar.K1 = false;
                TLRPC.TL_textWithEntities H0 = jbc.H0(tL_textWithEntities, tL_messages_translateResult.result.get(0));
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(H0.text);
                k97.b(valueOf, H0.entities, false, true, false, false, 0);
                jbcVar.v1.setText(jbcVar.I0(valueOf));
                ibcVar.D(tacVar);
                return;
            }
        }
        if (jbcVar.K1) {
            jbcVar.dismiss();
            yt7.e().k(yt7.U4, 1, fg6.M0(2131743543, null));
            return;
        }
        pvb.x(null, 2131743543, new h41((FrameLayout) jbcVar.b, jbcVar.H0), null);
        ebc ebcVar = jbcVar.s1.e;
        String str = jbcVar.r1;
        jbcVar.q1 = str;
        ebcVar.setText(jbc.F0(str, null, null, false));
        ibcVar.D(tacVar);
    }

    private final void b() {
        tcc tccVar = (tcc) this.b;
        k97 k97Var = (k97) this.c;
        z21 z21Var = (z21) this.d;
        k97Var.k.originalLanguage = "und";
        tccVar.getMessagesStorage().a2(z21Var.a, k97Var.k);
        tccVar.M.remove(z21Var);
        ((uq2) this.e).a("und");
    }

    private final void c() {
        tcc tccVar = (tcc) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        storyItem.detectedLng = (String) this.d;
        tccVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
        tccVar.K.remove((rcc) this.e);
    }

    private final void d() {
        ((TwoStepVerificationActivity) this.b).o0((byte[]) this.c, (TLObject) this.d, (byte[]) this.e);
    }

    private final void e() {
        String G;
        lfc lfcVar = (lfc) this.b;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        if (((TLObject) this.d) instanceof TLRPC.TL_boolTrue) {
            lfcVar.l0(new x0c(lfcVar, str, (byte) 15));
        } else if (tL_error != null && !tL_error.text.startsWith("CODE_INVALID")) {
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                int intValue = Utilities.z(tL_error.text).intValue();
                if (intValue < 60) {
                    G = fg6.G(intValue, "Seconds", new Object[0]);
                } else {
                    G = fg6.G(intValue / 60, "Minutes", new Object[0]);
                }
                lfcVar.L0(fg6.M0(2131743528, null), fg6.a0("FloodWaitTime", null, 2131750639, G));
                return;
            }
            lfcVar.L0(fg6.M0(2131743528, null), tL_error.text);
        } else {
            lfcVar.D0();
        }
    }

    private final void f() {
        rgc rgcVar = (rgc) this.b;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        int i = rgcVar.a;
        qh7.s1(i).k4((ArrayList) this.c, true);
        ArrayList arrayList2 = rgcVar.b;
        boolean isEmpty = arrayList2.isEmpty();
        int i2 = 0;
        while (i2 < arrayList2.size()) {
            qgc qgcVar = (qgc) arrayList2.get(i2);
            if (qgcVar == null || qgcVar.a() <= 0 || hashSet.contains(Long.valueOf(qgcVar.b))) {
                arrayList2.remove(i2);
                i2--;
            }
            i2++;
        }
        arrayList2.addAll(arrayList);
        boolean isEmpty2 = arrayList2.isEmpty();
        rgcVar.c = true;
        rgcVar.d = false;
        if (isEmpty != isEmpty2) {
            yt7.f(i).k(yt7.g3, new Object[0]);
        }
        rgcVar.e();
        if (rgcVar.e) {
            rgcVar.e = false;
            rgcVar.d();
        }
    }

    private final void g() {
        String e;
        BufferedWriter bufferedWriter;
        ss2 ss2Var = (ss2) this.b;
        String str = (String) this.c;
        Map map = (Map) this.d;
        List list = (List) this.e;
        nk7 nk7Var = (nk7) ss2Var.a;
        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) ss2Var.h;
        if (((String) atomicMarkableReference.getReference()) != null) {
            nk7Var.i(str, (String) atomicMarkableReference.getReference());
        }
        if (!map.isEmpty()) {
            nk7Var.h(str, map, false);
        }
        if (!list.isEmpty()) {
            File b = nk7Var.a.b(str, "rollouts-state");
            if (list.isEmpty()) {
                nk7.g(b, "Rollout state is empty for session: " + str);
                return;
            }
            BufferedWriter bufferedWriter2 = null;
            try {
                try {
                    e = nk7.e(list);
                    bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(b), nk7.b));
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e2) {
                e = e2;
            }
            try {
                bufferedWriter.write(e);
                bufferedWriter.flush();
                dp2.b(bufferedWriter, "Failed to close rollouts state file.");
            } catch (Exception e3) {
                e = e3;
                bufferedWriter2 = bufferedWriter;
                Log.w("FirebaseCrashlytics", "Error serializing rollouts state.", e);
                nk7.f(b);
                dp2.b(bufferedWriter2, "Failed to close rollouts state file.");
            } catch (Throwable th2) {
                th = th2;
                bufferedWriter2 = bufferedWriter;
                dp2.b(bufferedWriter2, "Failed to close rollouts state file.");
                throw th;
            }
        }
    }

    private final void h() {
        e Q;
        hjc hjcVar = (hjc) this.b;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        int i = hjcVar.a;
        ArrayList arrayList = (ArrayList) hjcVar.c.remove(str);
        if (arrayList != null) {
            int i2 = 0;
            if (tL_error != null) {
                String str2 = tL_error.text;
                if (str2 != null && "STARREF_EXPIRED".equals(str2)) {
                    while (i2 < arrayList.size()) {
                        ((mkc) arrayList.get(i2)).a(Long.MAX_VALUE);
                        i2++;
                    }
                    return;
                }
                while (i2 < arrayList.size()) {
                    ((mkc) arrayList.get(i2)).a(null);
                    i2++;
                }
                String str3 = tL_error.text;
                if (str3 != null && str3.contains("FLOOD_WAIT") && (Q = LaunchActivity.Q()) != null) {
                    pvb.x(null, 2131750640, h41.b0(Q), null);
                    return;
                }
                return;
            }
            TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
            qh7.s1(i).k4(tL_contacts_resolvedPeer.users, false);
            qh7.s1(i).d4(tL_contacts_resolvedPeer.chats, false);
            gk7.a0(i).o1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
            long C1 = k97.C1(tL_contacts_resolvedPeer.peer);
            hjcVar.b.put(str, new gjc(C1));
            while (i2 < arrayList.size()) {
                ((mkc) arrayList.get(i2)).a(Long.valueOf(C1));
                i2++;
            }
        }
    }

    private final void i() {
        ((VideoAds) this.b).lambda$show$14((Context) this.c, (TLRPC.TL_sponsoredMessage) this.d, (sy5) this.e);
    }

    private final void j() {
        VoIPPreNotificationService.lambda$acknowledge$2((TLObject) this.d, (TLRPC.TL_error) this.c, (Context) this.b, (Runnable) this.e);
    }

    private final void k() {
        ((VoIPService) this.b).lambda$startGroupCheckShortpoll$66((TLRPC.TL_error) this.c, (TLObject) this.d, (TL_phone.checkGroupCall) this.e);
    }

    private final void l() {
        ((VoIPService) this.b).lambda$startConferenceGroupCall$34((TLObject) this.d, (k5) this.e, (TLRPC.TL_error) this.c);
    }

    private final void m() {
        ((VoIPService) this.b).lambda$startOutgoingCall$9((TLRPC.TL_error) this.c, (TLObject) this.d, (byte[]) this.e);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zza.run():void");
    }

    public zza(hjc hjcVar, String str, TLRPC.TL_error tL_error, TLObject tLObject) {
        this.a = (byte) 23;
        this.b = hjcVar;
        this.e = str;
        this.c = tL_error;
        this.d = tLObject;
    }

    public zza(Context context, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 25;
        this.d = tLObject;
        this.c = tL_error;
        this.b = context;
        this.e = runnable;
    }

    public zza(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public zza(Object obj, TLObject tLObject, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.c = obj2;
        this.e = obj3;
    }

    public zza(Object obj, TLObject tLObject, Object obj2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.e = obj2;
        this.c = tL_error;
    }

    public zza(TLObject tLObject, qvb qvbVar, rvb rvbVar, TLRPC.TL_theme tL_theme) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = qvbVar;
        this.c = rvbVar;
        this.e = tL_theme;
    }
}

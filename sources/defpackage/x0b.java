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
public final class x0b implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public x0b(ctb ctbVar, de deVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 11;
        this.b = ctbVar;
        this.e = deVar;
        this.d = tLObject;
        this.c = tL_error;
    }

    private final void a() {
        dcc dccVar = (dcc) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
        nbc nbcVar = dccVar.u1;
        ccc cccVar = dccVar.D1;
        dccVar.h1 = null;
        if (tL_error != null && "TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error.text)) {
            dccVar.P0();
            return;
        }
        if (tLObject instanceof TLRPC.TL_messages_translateResult) {
            TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) tLObject;
            if (!tL_messages_translateResult.result.isEmpty() && tL_messages_translateResult.result.get(0) != null && tL_messages_translateResult.result.get(0).text != null) {
                dccVar.K1 = false;
                TLRPC.TL_textWithEntities H0 = dcc.H0(tL_textWithEntities, tL_messages_translateResult.result.get(0));
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(H0.text);
                pa7.b(valueOf, H0.entities, false, true, false, false, 0);
                dccVar.v1.setText(dccVar.I0(valueOf));
                cccVar.D(nbcVar);
                return;
            }
        }
        if (dccVar.K1) {
            dccVar.dismiss();
            dv7.e().k(dv7.U4, 1, kh6.M0(2131743534, null));
            return;
        }
        kwb.x(null, 2131743534, new m41((FrameLayout) dccVar.b, dccVar.H0), null);
        ybc ybcVar = dccVar.s1.e;
        String str = dccVar.r1;
        dccVar.q1 = str;
        ybcVar.setText(dcc.F0(str, null, null, false));
        cccVar.D(nbcVar);
    }

    private final void b() {
        ndc ndcVar = (ndc) this.b;
        pa7 pa7Var = (pa7) this.c;
        e31 e31Var = (e31) this.d;
        pa7Var.k.originalLanguage = "und";
        ndcVar.getMessagesStorage().a2(e31Var.a, pa7Var.k);
        ndcVar.M.remove(e31Var);
        ((zq2) this.e).a("und");
    }

    private final void c() {
        ndc ndcVar = (ndc) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        storyItem.detectedLng = (String) this.d;
        ndcVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
        ndcVar.K.remove((ldc) this.e);
    }

    private final void d() {
        ((TwoStepVerificationActivity) this.b).o0((byte[]) this.c, (TLObject) this.d, (byte[]) this.e);
    }

    private final void e() {
        String G;
        fgc fgcVar = (fgc) this.b;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        if (((TLObject) this.d) instanceof TLRPC.TL_boolTrue) {
            fgcVar.l0(new rqb(fgcVar, str, (byte) 25));
        } else if (tL_error != null && !tL_error.text.startsWith("CODE_INVALID")) {
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                int intValue = Utilities.z(tL_error.text).intValue();
                if (intValue < 60) {
                    G = kh6.G(intValue, "Seconds", new Object[0]);
                } else {
                    G = kh6.G(intValue / 60, "Minutes", new Object[0]);
                }
                fgcVar.L0(kh6.M0(2131743519, null), kh6.a0("FloodWaitTime", null, 2131750639, G));
                return;
            }
            fgcVar.L0(kh6.M0(2131743519, null), tL_error.text);
        } else {
            fgcVar.D0();
        }
    }

    private final void f() {
        lhc lhcVar = (lhc) this.b;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        int i = lhcVar.a;
        xi7.s1(i).k4((ArrayList) this.c, true);
        ArrayList arrayList2 = lhcVar.b;
        boolean isEmpty = arrayList2.isEmpty();
        int i2 = 0;
        while (i2 < arrayList2.size()) {
            khc khcVar = (khc) arrayList2.get(i2);
            if (khcVar == null || khcVar.a() <= 0 || hashSet.contains(Long.valueOf(khcVar.b))) {
                arrayList2.remove(i2);
                i2--;
            }
            i2++;
        }
        arrayList2.addAll(arrayList);
        boolean isEmpty2 = arrayList2.isEmpty();
        lhcVar.c = true;
        lhcVar.d = false;
        if (isEmpty != isEmpty2) {
            dv7.f(i).k(dv7.g3, new Object[0]);
        }
        lhcVar.e();
        if (lhcVar.e) {
            lhcVar.e = false;
            lhcVar.d();
        }
    }

    private final void g() {
        String e;
        BufferedWriter bufferedWriter;
        xs2 xs2Var = (xs2) this.b;
        String str = (String) this.c;
        Map map = (Map) this.d;
        List list = (List) this.e;
        tl7 tl7Var = (tl7) xs2Var.a;
        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) xs2Var.h;
        if (((String) atomicMarkableReference.getReference()) != null) {
            tl7Var.i(str, (String) atomicMarkableReference.getReference());
        }
        if (!map.isEmpty()) {
            tl7Var.h(str, map, false);
        }
        if (!list.isEmpty()) {
            File b = tl7Var.a.b(str, "rollouts-state");
            if (list.isEmpty()) {
                tl7.g(b, "Rollout state is empty for session: " + str);
                return;
            }
            BufferedWriter bufferedWriter2 = null;
            try {
                try {
                    e = tl7.e(list);
                    bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(b), tl7.b));
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e2) {
                e = e2;
            }
            try {
                bufferedWriter.write(e);
                bufferedWriter.flush();
                ip2.b(bufferedWriter, "Failed to close rollouts state file.");
            } catch (Exception e3) {
                e = e3;
                bufferedWriter2 = bufferedWriter;
                Log.w("FirebaseCrashlytics", "Error serializing rollouts state.", e);
                tl7.f(b);
                ip2.b(bufferedWriter2, "Failed to close rollouts state file.");
            } catch (Throwable th2) {
                th = th2;
                bufferedWriter2 = bufferedWriter;
                ip2.b(bufferedWriter2, "Failed to close rollouts state file.");
                throw th;
            }
        }
    }

    private final void h() {
        e Q;
        akc akcVar = (akc) this.b;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        int i = akcVar.a;
        ArrayList arrayList = (ArrayList) akcVar.c.remove(str);
        if (arrayList != null) {
            int i2 = 0;
            if (tL_error != null) {
                String str2 = tL_error.text;
                if (str2 != null && "STARREF_EXPIRED".equals(str2)) {
                    while (i2 < arrayList.size()) {
                        ((glc) arrayList.get(i2)).a(Long.MAX_VALUE);
                        i2++;
                    }
                    return;
                }
                while (i2 < arrayList.size()) {
                    ((glc) arrayList.get(i2)).a(null);
                    i2++;
                }
                String str3 = tL_error.text;
                if (str3 != null && str3.contains("FLOOD_WAIT") && (Q = LaunchActivity.Q()) != null) {
                    kwb.x(null, 2131750640, m41.b0(Q), null);
                    return;
                }
                return;
            }
            TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
            xi7.s1(i).k4(tL_contacts_resolvedPeer.users, false);
            xi7.s1(i).d4(tL_contacts_resolvedPeer.chats, false);
            ml7.a0(i).o1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
            long C1 = pa7.C1(tL_contacts_resolvedPeer.peer);
            akcVar.b.put(str, new zjc(C1));
            while (i2 < arrayList.size()) {
                ((glc) arrayList.get(i2)).a(Long.valueOf(C1));
                i2++;
            }
        }
    }

    private final void i() {
        ((VideoAds) this.b).lambda$show$14((Context) this.c, (TLRPC.TL_sponsoredMessage) this.d, (wz5) this.e);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x0b.run():void");
    }

    public x0b(akc akcVar, String str, TLRPC.TL_error tL_error, TLObject tLObject) {
        this.a = (byte) 23;
        this.b = akcVar;
        this.e = str;
        this.c = tL_error;
        this.d = tLObject;
    }

    public x0b(Context context, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 25;
        this.d = tLObject;
        this.c = tL_error;
        this.b = context;
        this.e = runnable;
    }

    public x0b(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public x0b(Object obj, TLObject tLObject, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.c = obj2;
        this.e = obj3;
    }

    public x0b(Object obj, TLObject tLObject, Object obj2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.e = obj2;
        this.c = tL_error;
    }

    public x0b(TLObject tLObject, lwb lwbVar, mwb mwbVar, TLRPC.TL_theme tL_theme) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = lwbVar;
        this.c = mwbVar;
        this.e = tL_theme;
    }
}

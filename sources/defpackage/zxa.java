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
public final class zxa implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public zxa(lqb lqbVar, pd pdVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 11;
        this.b = lqbVar;
        this.e = pdVar;
        this.d = tLObject;
        this.c = tL_error;
    }

    private final void a() {
        o9c o9cVar = (o9c) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
        y8c y8cVar = o9cVar.u1;
        n9c n9cVar = o9cVar.D1;
        o9cVar.h1 = null;
        if (tL_error != null && "TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error.text)) {
            o9cVar.O0();
            return;
        }
        if (tLObject instanceof TLRPC.TL_messages_translateResult) {
            TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) tLObject;
            if (!tL_messages_translateResult.result.isEmpty() && tL_messages_translateResult.result.get(0) != null && tL_messages_translateResult.result.get(0).text != null) {
                o9cVar.K1 = false;
                TLRPC.TL_textWithEntities G0 = o9c.G0(tL_textWithEntities, tL_messages_translateResult.result.get(0));
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(G0.text);
                s87.b(valueOf, G0.entities, false, true, false, false, 0);
                o9cVar.v1.setText(o9cVar.H0(valueOf));
                n9cVar.D(y8cVar);
                return;
            }
        }
        if (o9cVar.K1) {
            o9cVar.dismiss();
            ds7.e().k(ds7.S4, 1, of6.M0(2131743587, null));
            return;
        }
        ttb.x(null, 2131743587, new b41((FrameLayout) o9cVar.b, o9cVar.H0), null);
        j9c j9cVar = o9cVar.s1.e;
        String str = o9cVar.r1;
        o9cVar.q1 = str;
        j9cVar.setText(o9c.E0(str, null, null));
        n9cVar.D(y8cVar);
    }

    private final void b() {
        yac yacVar = (yac) this.b;
        s87 s87Var = (s87) this.c;
        t21 t21Var = (t21) this.d;
        s87Var.k.originalLanguage = "und";
        yacVar.getMessagesStorage().Z1(t21Var.a, s87Var.k);
        yacVar.L.remove(t21Var);
        ((pq2) this.e).a("und");
    }

    private final void c() {
        yac yacVar = (yac) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        storyItem.detectedLng = (String) this.d;
        yacVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
        yacVar.J.remove((wac) this.e);
    }

    private final void d() {
        ((TwoStepVerificationActivity) this.b).o0((byte[]) this.c, (TLObject) this.d, (byte[]) this.e);
    }

    private final void e() {
        String G;
        odc odcVar = (odc) this.b;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        if (((TLObject) this.d) instanceof TLRPC.TL_boolTrue) {
            odcVar.l0(new bac(odcVar, str, (byte) 4));
        } else if (tL_error != null && !tL_error.text.startsWith("CODE_INVALID")) {
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                int intValue = Utilities.z(tL_error.text).intValue();
                if (intValue < 60) {
                    G = of6.G(intValue, "Seconds", new Object[0]);
                } else {
                    G = of6.G(intValue / 60, "Minutes", new Object[0]);
                }
                odcVar.L0(of6.M0(2131743572, null), of6.a0("FloodWaitTime", null, 2131750638, G));
                return;
            }
            odcVar.L0(of6.M0(2131743572, null), tL_error.text);
        } else {
            odcVar.D0();
        }
    }

    private final void f() {
        uec uecVar = (uec) this.b;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        int i = uecVar.a;
        yg7.s1(i).i4((ArrayList) this.c, true);
        ArrayList arrayList2 = uecVar.b;
        boolean isEmpty = arrayList2.isEmpty();
        int i2 = 0;
        while (i2 < arrayList2.size()) {
            tec tecVar = (tec) arrayList2.get(i2);
            if (tecVar == null || tecVar.a() <= 0 || hashSet.contains(Long.valueOf(tecVar.b))) {
                arrayList2.remove(i2);
                i2--;
            }
            i2++;
        }
        arrayList2.addAll(arrayList);
        boolean isEmpty2 = arrayList2.isEmpty();
        uecVar.c = true;
        uecVar.d = false;
        if (isEmpty != isEmpty2) {
            ds7.f(i).k(ds7.e3, new Object[0]);
        }
        uecVar.e();
        if (uecVar.e) {
            uecVar.e = false;
            uecVar.d();
        }
    }

    private final void g() {
        String e;
        BufferedWriter bufferedWriter;
        ns2 ns2Var = (ns2) this.b;
        String str = (String) this.c;
        Map map = (Map) this.d;
        List list = (List) this.e;
        vj7 vj7Var = (vj7) ns2Var.a;
        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) ns2Var.h;
        if (((String) atomicMarkableReference.getReference()) != null) {
            vj7Var.i(str, (String) atomicMarkableReference.getReference());
        }
        if (!map.isEmpty()) {
            vj7Var.h(str, map, false);
        }
        if (!list.isEmpty()) {
            File b = vj7Var.a.b(str, "rollouts-state");
            if (list.isEmpty()) {
                vj7.g(b, "Rollout state is empty for session: " + str);
                return;
            }
            BufferedWriter bufferedWriter2 = null;
            try {
                try {
                    e = vj7.e(list);
                    bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(b), vj7.b));
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e2) {
                e = e2;
            }
            try {
                bufferedWriter.write(e);
                bufferedWriter.flush();
                yo2.b(bufferedWriter, "Failed to close rollouts state file.");
            } catch (Exception e3) {
                e = e3;
                bufferedWriter2 = bufferedWriter;
                Log.w("FirebaseCrashlytics", "Error serializing rollouts state.", e);
                vj7.f(b);
                yo2.b(bufferedWriter2, "Failed to close rollouts state file.");
            } catch (Throwable th2) {
                th = th2;
                bufferedWriter2 = bufferedWriter;
                yo2.b(bufferedWriter2, "Failed to close rollouts state file.");
                throw th;
            }
        }
    }

    private final void h() {
        e Q;
        khc khcVar = (khc) this.b;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        int i = khcVar.a;
        ArrayList arrayList = (ArrayList) khcVar.c.remove(str);
        if (arrayList != null) {
            int i2 = 0;
            if (tL_error != null) {
                String str2 = tL_error.text;
                if (str2 != null && "STARREF_EXPIRED".equals(str2)) {
                    while (i2 < arrayList.size()) {
                        ((pic) arrayList.get(i2)).a(Long.MAX_VALUE);
                        i2++;
                    }
                    return;
                }
                while (i2 < arrayList.size()) {
                    ((pic) arrayList.get(i2)).a(null);
                    i2++;
                }
                String str3 = tL_error.text;
                if (str3 != null && str3.contains("FLOOD_WAIT") && (Q = LaunchActivity.Q()) != null) {
                    ttb.x(null, 2131750639, b41.b0(Q), null);
                    return;
                }
                return;
            }
            TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
            yg7.s1(i).i4(tL_contacts_resolvedPeer.users, false);
            yg7.s1(i).b4(tL_contacts_resolvedPeer.chats, false);
            oj7.a0(i).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
            long B1 = s87.B1(tL_contacts_resolvedPeer.peer);
            khcVar.b.put(str, new jhc(B1));
            while (i2 < arrayList.size()) {
                ((pic) arrayList.get(i2)).a(Long.valueOf(B1));
                i2++;
            }
        }
    }

    private final void i() {
        ((VideoAds) this.b).lambda$show$14((Context) this.c, (TLRPC.TL_sponsoredMessage) this.d, (by5) this.e);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zxa.run():void");
    }

    public zxa(khc khcVar, String str, TLRPC.TL_error tL_error, TLObject tLObject) {
        this.a = (byte) 23;
        this.b = khcVar;
        this.e = str;
        this.c = tL_error;
        this.d = tLObject;
    }

    public zxa(Context context, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 25;
        this.d = tLObject;
        this.c = tL_error;
        this.b = context;
        this.e = runnable;
    }

    public zxa(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public zxa(Object obj, TLObject tLObject, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.c = obj2;
        this.e = obj3;
    }

    public zxa(Object obj, TLObject tLObject, Object obj2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.e = obj2;
        this.c = tL_error;
    }

    public zxa(TLObject tLObject, utb utbVar, vtb vtbVar, TLRPC.TL_theme tL_theme) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = utbVar;
        this.c = vtbVar;
        this.e = tL_theme;
    }
}

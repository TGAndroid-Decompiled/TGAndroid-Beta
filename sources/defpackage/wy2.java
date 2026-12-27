package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.p;
import org.webrtc.AddIceObserver;
import org.webrtc.DataChannel;
import org.webrtc.IceCandidate;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.RTCStatsCollectorCallback;
import org.webrtc.RtpReceiver;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;
import org.webrtc.StatsObserver;
public final class wy2 implements ve, Continuation, OnFailureListener, v0c, yi3, the, cu3, n57, SuccessContinuation, do9, nz, fy2, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativeRunnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public wy2(t73 t73Var, CancellationSignal cancellationSignal, Executor executor, a73 a73Var) {
        this.a = (byte) 2;
        this.b = cancellationSignal;
        this.c = executor;
        this.d = a73Var;
    }

    @Override
    public final void a(long j, long j2) {
        ys3 ys3Var = (ys3) this.c;
        long[] jArr = (long[]) this.d;
        long[] jArr2 = (long[]) DictationAsr.i.get((String) this.b);
        if (jArr2 != null) {
            jArr2[0] = j;
            if (j2 > 0) {
                jArr2[1] = j2;
            }
        }
        if (j2 > 0) {
            if (ys3Var != null) {
                ys3Var.n = Math.min(1.0f, ((float) j) / ((float) j2));
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (elapsedRealtime - jArr[0] > 100) {
                jArr[0] = elapsedRealtime;
                DictationAsr.v();
            }
        }
    }

    @Override
    public final void accept(Object obj) {
        ((bd7) obj).j(((jr) this.b).b, (xc7) this.c, (p67) this.d);
    }

    @Override
    public final xk6 apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 16:
                ab7 ab7Var = (ab7) obj4;
                Handler handler = ab7Var.l;
                dt6 dt6Var = new dt6(ab7Var, (z97) obj3, new rt6(ab7Var, (gc7) obj2, (aa7) obj, (byte) 17));
                usa usaVar = new usa(0);
                String str = ghe.a;
                ?? obj5 = new Object();
                ghe.c0(handler, new yob((Object) obj5, dt6Var, usaVar, (byte) 25));
                return obj5;
            default:
                ab7 ab7Var2 = (ab7) obj4;
                z97 z97Var = (z97) obj3;
                Handler handler2 = ab7Var2.l;
                dt6 dt6Var2 = new dt6(ab7Var2, z97Var, new qb7(ab7Var2, (pc7) obj2, z97Var, (List) obj, (byte) 1));
                usa usaVar2 = new usa(0);
                String str2 = ghe.a;
                ?? obj6 = new Object();
                ghe.c0(handler2, new yob((Object) obj6, dt6Var2, usaVar2, (byte) 25));
                return obj6;
        }
    }

    @Override
    public final void b(int i, TLObject tLObject) {
        tk3 tk3Var = (tk3) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        long d = dm3.d(tLObject);
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            kq7.w1(tk3Var.a).g0(-tk3Var.S1.id, ((Integer) arrayList.get(i3)).intValue(), d);
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj = arrayList2.get(i2);
            i2++;
            kq7.w1(tk3Var.a).g0(tk3Var.W1, ((Integer) obj).intValue(), d);
        }
    }

    @Override
    public final void c(String str, ArrayList arrayList) {
        int i;
        int i2;
        ArrayList<TLRPC.Document> arrayList2;
        int i3;
        ArrayList arrayList3;
        boolean z;
        ArrayList arrayList4;
        ArrayList arrayList5 = arrayList;
        byte b = this.a;
        int i4 = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 8:
                m34 m34Var = (m34) obj3;
                q57 q57Var = (q57) obj;
                ArrayList arrayList6 = m34Var.h;
                SparseIntArray sparseIntArray = m34Var.H;
                ArrayList arrayList7 = m34Var.n;
                n34 n34Var = m34Var.R;
                ArrayList arrayList8 = m34Var.w;
                HashSet hashSet = m34Var.P;
                ArrayList arrayList9 = m34Var.s;
                if (TextUtils.equals((String) obj2, m34Var.L)) {
                    ArrayList j = p24.j(m34Var.L, null);
                    for (int i5 = 0; i5 < j.size(); i5++) {
                        try {
                            ?? obj4 = new Object();
                            obj4.a = ((n24) j.get(i5)).c.toString();
                            arrayList5.add(obj4);
                        } catch (Exception unused) {
                        }
                    }
                    m34Var.y = 0;
                    arrayList9.clear();
                    arrayList8.clear();
                    sparseIntArray.clear();
                    arrayList7.clear();
                    int i6 = 1;
                    m34Var.y++;
                    arrayList9.add(null);
                    arrayList8.add(0L);
                    if (n34Var.a == 0) {
                        hashSet.clear();
                        for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                            m57 m57Var = (m57) arrayList5.get(i7);
                            String str2 = m57Var.a;
                            if (str2 != null && !str2.startsWith("animated_") && (arrayList4 = (ArrayList) m34Var.d.get(m57Var.a)) != null) {
                                hashSet.addAll(arrayList4);
                            }
                        }
                        arrayList8.addAll(hashSet);
                        for (int i8 = 0; i8 < hashSet.size(); i8++) {
                            arrayList9.add(null);
                        }
                        m34Var.y = hashSet.size() + m34Var.y;
                        i = 0;
                        i2 = 1;
                    } else {
                        HashMap hashMap = q57Var.h0;
                        int i9 = 0;
                        while (i9 < arrayList5.size()) {
                            m57 m57Var2 = (m57) arrayList5.get(i9);
                            int i10 = i4;
                            String str3 = m57Var2.a;
                            if (str3 != null && !str3.startsWith("animated_") && (arrayList3 = (ArrayList) hashMap.get(m57Var2.a)) != null && !arrayList3.isEmpty()) {
                                i3 = i6;
                                for (int i11 = i10; i11 < arrayList3.size(); i11++) {
                                    TLRPC.Document document = (TLRPC.Document) arrayList3.get(i11);
                                    if (document != null && !arrayList9.contains(document)) {
                                        arrayList9.add(document);
                                        m34Var.y++;
                                    }
                                }
                            } else {
                                i3 = i6;
                            }
                            i9++;
                            i6 = i3;
                            i4 = i10;
                        }
                        i = i4;
                        i2 = i6;
                        ArrayList arrayList10 = q57Var.w0[i];
                        int i12 = i;
                        while (i12 < arrayList5.size()) {
                            m57 m57Var3 = (m57) arrayList5.get(i12);
                            String str4 = m57Var3.a;
                            if (str4 != null && !str4.startsWith("animated_")) {
                                for (int i13 = i; i13 < arrayList10.size(); i13++) {
                                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList10.get(i13);
                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                        arrayList2 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                    } else if (!stickerSetCovered.covers.isEmpty()) {
                                        arrayList2 = stickerSetCovered.covers;
                                    } else if (stickerSetCovered.cover != null) {
                                        ArrayList<TLRPC.Document> arrayList11 = new ArrayList<>();
                                        arrayList11.add(stickerSetCovered.cover);
                                        arrayList2 = arrayList11;
                                    }
                                    for (int i14 = i; i14 < arrayList2.size(); i14++) {
                                        String W = vh7.W(arrayList2.get(i14), null, null);
                                        if (W != null && W.contains(m57Var3.a)) {
                                            arrayList9.add(arrayList2.get(i14));
                                            m34Var.y++;
                                        }
                                    }
                                }
                            }
                            i12++;
                            arrayList5 = arrayList;
                        }
                    }
                    String N3 = an.N3((m34Var.L + "").toLowerCase());
                    for (int i15 = i; i15 < arrayList6.size(); i15++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList6.get(i15);
                        if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                            String N32 = an.N3((tL_messages_stickerSet.set.title + "").toLowerCase());
                            if (N32.startsWith(N3) || N32.contains(" ".concat(N3))) {
                                int size = arrayList7.size();
                                arrayList7.add(tL_messages_stickerSet);
                                sparseIntArray.put(m34Var.y, size);
                                arrayList9.add(null);
                                m34Var.y++;
                                arrayList9.addAll(tL_messages_stickerSet.documents);
                                m34Var.y = tL_messages_stickerSet.documents.size() + m34Var.y;
                            }
                        }
                    }
                    int i16 = i2;
                    if (arrayList8.size() <= i16 && arrayList9.size() <= i16) {
                        z = i16;
                    } else {
                        z = i;
                    }
                    m34Var.x = z;
                    if (z != 0) {
                        m34Var.y += i16;
                    } else {
                        m34Var.O += i16;
                    }
                    m34Var.M = m34Var.L;
                    m34Var.f();
                    c34 c34Var = n34Var.b;
                    int i17 = c34.r3;
                    boolean z2 = i;
                    c34Var.I1(z2 ? 1 : 0, z2 ? 1 : 0);
                    n34Var.f.c(z2);
                    n34Var.e.n(z2);
                    return;
                }
                return;
            case 9:
                Runnable runnable = (Runnable) obj;
                j84 j84Var = ((i84) obj3).a;
                if (((String) obj2).equals(j84Var.w)) {
                    j84Var.x = str;
                    j84Var.n.addAll(arrayList5);
                    runnable.run();
                    return;
                }
                return;
            default:
                d94 d94Var = (d94) obj3;
                HashMap hashMap2 = (HashMap) obj2;
                Runnable runnable2 = (Runnable) obj;
                HashMap hashMap3 = d94Var.f;
                if (d94Var.x.Q == d94Var.b) {
                    int size2 = arrayList5.size();
                    while (i4 < size2) {
                        String str5 = ((m57) arrayList5.get(i4)).a;
                        ArrayList arrayList12 = (ArrayList) hashMap2.get(str5);
                        if (arrayList12 != null && !arrayList12.isEmpty() && !hashMap3.containsKey(arrayList12)) {
                            hashMap3.put(arrayList12, str5);
                            d94Var.h.add(arrayList12);
                        }
                        i4++;
                    }
                    runnable2.run();
                    return;
                }
                return;
        }
    }

    @Override
    public final Object call() {
        DataChannel lambda$createDataChannel$3;
        RtpTransceiver lambda$addTransceiver$29;
        Boolean lambda$getStats$32;
        RtpSender lambda$addTrack$25;
        RtpTransceiver lambda$addTransceiver$30;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        PeerConnection peerConnection = (PeerConnection) this.b;
        switch (b) {
            case 22:
                lambda$createDataChannel$3 = peerConnection.lambda$createDataChannel$3((String) obj2, (DataChannel.Init) obj);
                return lambda$createDataChannel$3;
            case 23:
            case 24:
            case 27:
            default:
                lambda$addTransceiver$30 = peerConnection.lambda$addTransceiver$30((MediaStreamTrack.MediaType) obj2, (RtpTransceiver.RtpTransceiverInit) obj);
                return lambda$addTransceiver$30;
            case 25:
                lambda$addTransceiver$29 = peerConnection.lambda$addTransceiver$29((MediaStreamTrack) obj2, (RtpTransceiver.RtpTransceiverInit) obj);
                return lambda$addTransceiver$29;
            case 26:
                lambda$getStats$32 = peerConnection.lambda$getStats$32((MediaStreamTrack) obj2, (StatsObserver) obj);
                return lambda$getStats$32;
            case 28:
                lambda$addTrack$25 = peerConnection.lambda$addTrack$25((MediaStreamTrack) obj2, (List) obj);
                return lambda$addTrack$25;
        }
    }

    @Override
    public final void d(float f, float f2, int i, View view) {
        ((pl5) this.b).f1((LaunchActivity) this.c, (wg2) this.d, view, i);
    }

    @Override
    public final tq9 e(int i, v5e v5eVar, int[] iArr) {
        wi3 wi3Var = (wi3) this.b;
        String str = (String) this.c;
        String str2 = (String) this.d;
        r06 p = t06.p();
        for (int i2 = 0; i2 < v5eVar.a; i2++) {
            p.c(new xi3(i, v5eVar, i2, wi3Var, iArr[i2], str, str2));
        }
        return p.g();
    }

    @Override
    public final Object f() {
        ei3 ei3Var = (ei3) this.b;
        ld0 ld0Var = (ld0) this.c;
        jc0 jc0Var = (jc0) this.d;
        w9a w9aVar = ei3Var.d;
        w9aVar.getClass();
        q39 q39Var = ld0Var.c;
        String str = jc0Var.a;
        String str2 = ld0Var.a;
        String c = l0h.c("SQLiteEventStore");
        if (Log.isLoggable(c, 3)) {
            Log.d(c, "Storing event with priority=" + q39Var + ", name=" + str + " for destination " + str2);
        }
        ((Long) w9aVar.d(new fl8(w9aVar, jc0Var, ld0Var, (byte) 8))).getClass();
        ei3Var.a.A(ld0Var, 1, false);
        return null;
    }

    public final boolean g(TLRPC.Message message) {
        p pVar = (p) this.b;
        yw5 yw5Var = (yw5) this.c;
        Activity activity = (Activity) this.d;
        if (vh7.F1(message.peer_id) == pVar.p0.id && (message.action instanceof TLRPC.TL_messageActionPaymentSent)) {
            an.h3(new qb7(pVar, yw5Var, activity, message, (byte) 16));
            return true;
        }
        return false;
    }

    @Override
    public final void o(df dfVar, int i) {
        String str;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ContactsActivity contactsActivity = (ContactsActivity) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                if (editTextBoldCursor != null) {
                    str = editTextBoldCursor.getText().toString();
                } else {
                    str = "0";
                }
                contactsActivity.o0(user, false, str);
                return;
            case 3:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj3;
                dataSettingsActivity.getClass();
                pxa.c0 = (String) obj2;
                pxa.z();
                pxa.a = false;
                dataSettingsActivity.A0(dataSettingsActivity.n);
                nz5.z().e(new yb3(dataSettingsActivity, (byte) 2));
                ((AlertDialog$Builder) obj).a.M0.run();
                return;
            case 11:
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) obj;
                an.x1(editTextBoldCursor2);
                ((AlertDialog$Builder) obj2).a.M0.run();
                wm4 wm4Var = ((um4) obj3).I.c;
                wm4Var.d.title = editTextBoldCursor2.getText().toString();
                wm4Var.q0(true);
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = wm4Var.d;
                if (wm4Var.I != 0) {
                    wm4Var.getConnectionsManager().cancelRequest(wm4Var.I, true);
                    wm4Var.I = 0;
                }
                e0d e0dVar = new e0d();
                ?? tLObject = new TLObject();
                e0dVar.chatlist = tLObject;
                tLObject.filter_id = wm4Var.c.a;
                e0dVar.slug = wm4Var.m0();
                e0dVar.revoked = tL_exportedChatlistInvite.revoked;
                e0dVar.title = tL_exportedChatlistInvite.title;
                wm4Var.I = wm4Var.getConnectionsManager().sendRequest(e0dVar, new hm4(wm4Var, (byte) 0));
                qhe qheVar = wm4Var.y;
                if (qheVar != null) {
                    qheVar.a(tL_exportedChatlistInvite);
                    return;
                }
                return;
            case 14:
                EditTextBoldCursor editTextBoldCursor3 = (EditTextBoldCursor) obj;
                an.x1(editTextBoldCursor3);
                ((rk5) obj3).b.S2.z(editTextBoldCursor3.getText().toString());
                ((AlertDialog$Builder) obj2).a.M0.run();
                return;
            case 15:
                kh6 kh6Var = (kh6) obj3;
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.User user2 = (TLRPC.User) obj2;
                kh6Var.dismiss();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i2);
                    kq7.w1(kh6Var.a).h4(chat, false);
                    kq7.w1(kh6Var.a).e0(chat.id, user2);
                }
                return;
            case 19:
                ue7 ue7Var = (ue7) obj3;
                TLRPC.User user3 = (TLRPC.User) obj2;
                ((boolean[]) obj)[0] = true;
                if (user3 != null) {
                    kq7.w1(ue7Var.f).c4.edit().putBoolean("inlinegeo_" + user3.id, true).commit();
                    ue7Var.G();
                    return;
                }
                return;
            default:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj3;
                notificationsSettingsActivity.getClass();
                notificationsSettingsActivity.presentFragment(new NotificationsCustomSettingsActivity(-1, (ArrayList) obj2, (ArrayList) obj, false));
                return;
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        r45 q45Var;
        CancellationSignal cancellationSignal = (CancellationSignal) this.b;
        Executor executor = (Executor) this.c;
        a73 a73Var = (a73) this.d;
        exc.getClass();
        if (exc instanceof aq) {
            int statusCode = ((aq) exc).getStatusCode();
            if (statusCode == 16) {
                q45Var = new o45(exc.getMessage());
            } else if (j73.b.contains(Integer.valueOf(statusCode))) {
                q45Var = new s45(exc.getMessage());
            } else {
                q45Var = new q45("Get digital credential failed, failure: " + exc, (byte) 2);
            }
        } else {
            q45Var = new q45("Get digital credential failed, failure: " + exc, (byte) 2);
        }
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (w73.a(cancellationSignal)) {
            return;
        }
        executor.execute(new s73(a73Var, q45Var, (byte) 0));
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        PeerConnection peerConnection = (PeerConnection) this.b;
        switch (b) {
            case 23:
                peerConnection.lambda$getStats$37((RtpReceiver) obj2, (RTCStatsCollectorCallback) obj);
                return;
            case 24:
                peerConnection.lambda$getStats$35((RtpSender) obj2, (RTCStatsCollectorCallback) obj);
                return;
            default:
                peerConnection.lambda$addIceCandidate$14((IceCandidate) obj2, (AddIceObserver) obj);
                return;
        }
    }

    @Override
    public final Task then(Object obj) {
        String d;
        FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.b;
        String str = (String) this.c;
        c50 c50Var = (c50) this.d;
        String str2 = (String) obj;
        zl8 c = FirebaseMessaging.c(firebaseMessaging.b);
        yq4 yq4Var = firebaseMessaging.a;
        yq4Var.a();
        if ("[DEFAULT]".equals(yq4Var.b)) {
            d = "";
        } else {
            d = yq4Var.d();
        }
        String a = firebaseMessaging.i.a();
        synchronized (c) {
            String c2 = c50.c(System.currentTimeMillis(), str2, a);
            if (c2 != null) {
                SharedPreferences.Editor edit = ((SharedPreferences) c.b).edit();
                edit.putString(d + "|T|" + str + "|*", c2);
                edit.commit();
            }
        }
        if (firebaseMessaging.d.n() || c50Var == null || !str2.equals((String) c50Var.b)) {
            yq4 yq4Var2 = firebaseMessaging.a;
            yq4Var2.a();
            String str3 = yq4Var2.b;
            if ("[DEFAULT]".equals(str3)) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    StringBuilder sb = new StringBuilder("Invoking onNewToken for app: ");
                    yq4Var2.a();
                    sb.append(str3);
                    Log.d("FirebaseMessaging", sb.toString());
                }
                boolean n = firebaseMessaging.d.n();
                Intent intent = new Intent();
                intent.putExtra("token", str2);
                if (n) {
                    intent.setAction("com.google.firebase.messaging.FCM_REGISTERED");
                } else {
                    intent.setAction("com.google.firebase.messaging.NEW_TOKEN");
                }
                new sa7(firebaseMessaging.b, (byte) 1).D(intent);
            }
        }
        return Tasks.forResult(str2);
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    public wy2(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public wy2(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
    }

    @Override
    public final void q(View view, float f, float f2) {
    }

    @Override
    public final Object then(Task task) {
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.b;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
        CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.d;
        if (task.isSuccessful()) {
            taskCompletionSource.trySetResult(task.getResult());
        } else if (task.getException() != null) {
            taskCompletionSource.trySetException(task.getException());
        } else if (atomicBoolean.getAndSet(true)) {
            cancellationTokenSource.cancel();
        }
        return Tasks.forResult(null);
    }
}

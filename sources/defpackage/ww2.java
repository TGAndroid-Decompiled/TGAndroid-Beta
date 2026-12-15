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
public final class ww2 implements vd, Continuation, OnFailureListener, xqb, eg3, cnc, nq3, ny6, SuccessContinuation, tf9, ky, ew2, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativeRunnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ww2(v53 v53Var, CancellationSignal cancellationSignal, Executor executor, a53 a53Var) {
        this.a = (byte) 2;
        this.b = cancellationSignal;
        this.c = executor;
        this.d = a53Var;
    }

    @Override
    public final void a(long j, long j2) {
        jp3 jp3Var = (jp3) this.c;
        long[] jArr = (long[]) this.d;
        long[] jArr2 = (long[]) DictationAsr.i.get((String) this.b);
        if (jArr2 != null) {
            jArr2[0] = j;
            if (j2 > 0) {
                jArr2[1] = j2;
            }
        }
        if (j2 > 0) {
            if (jp3Var != null) {
                jp3Var.n = Math.min(1.0f, ((float) j) / ((float) j2));
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (elapsedRealtime - jArr[0] > 100) {
                jArr[0] = elapsedRealtime;
                DictationAsr.p();
            }
        }
    }

    @Override
    public final void accept(Object obj) {
        ((e67) obj).k(((kq) this.b).b, (a67) this.c, (pz6) this.d);
    }

    @Override
    public final oe6 apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 16:
                e47 e47Var = (e47) obj4;
                Handler handler = e47Var.l;
                oo6 oo6Var = new oo6(e47Var, (b37) obj3, new un6(e47Var, (j57) obj2, (c37) obj, (byte) 13));
                nja njaVar = new nja(0);
                String str = pmc.a;
                ?? obj5 = new Object();
                pmc.X(handler, new hub(obj5, oo6Var, njaVar, (byte) 14));
                return obj5;
            default:
                e47 e47Var2 = (e47) obj4;
                b37 b37Var = (b37) obj3;
                Handler handler2 = e47Var2.l;
                oo6 oo6Var2 = new oo6(e47Var2, b37Var, new y37(e47Var2, (s57) obj2, b37Var, (List) obj, (byte) 2));
                nja njaVar2 = new nja(0);
                String str2 = pmc.a;
                ?? obj6 = new Object();
                pmc.X(handler2, new hub(obj6, oo6Var2, njaVar2, (byte) 14));
                return obj6;
        }
    }

    @Override
    public final void b(int i, TLObject tLObject) {
        hh3 hh3Var = (hh3) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        long d = si3.d(tLObject);
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            mj7.s1(hh3Var.a).f0(-hh3Var.P1.id, ((Integer) arrayList.get(i3)).intValue(), d);
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj = arrayList2.get(i2);
            i2++;
            mj7.s1(hh3Var.a).f0(hh3Var.T1, ((Integer) obj).intValue(), d);
        }
    }

    public final boolean c(TLRPC.Message message) {
        p pVar = (p) this.b;
        gr5 gr5Var = (gr5) this.c;
        Activity activity = (Activity) this.d;
        if (bb7.C1(message.peer_id) == pVar.m0.id && (message.action instanceof TLRPC.TL_messageActionPaymentSent)) {
            bm.f3(new y37(pVar, gr5Var, activity, message, (byte) 17));
            return true;
        }
        return false;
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
    public final void g(float f, float f2, int i, View view) {
        ((vf5) this.b).e1((LaunchActivity) this.c, (ze2) this.d, view, i);
    }

    @Override
    public final void i(String str, ArrayList arrayList) {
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
                pz3 pz3Var = (pz3) obj3;
                qy6 qy6Var = (qy6) obj;
                ArrayList arrayList6 = pz3Var.h;
                SparseIntArray sparseIntArray = pz3Var.E;
                ArrayList arrayList7 = pz3Var.n;
                qz3 qz3Var = pz3Var.O;
                ArrayList arrayList8 = pz3Var.w;
                HashSet hashSet = pz3Var.M;
                ArrayList arrayList9 = pz3Var.s;
                if (TextUtils.equals((String) obj2, pz3Var.I)) {
                    ArrayList j = ry3.j(pz3Var.I, null);
                    for (int i5 = 0; i5 < j.size(); i5++) {
                        try {
                            ?? obj4 = new Object();
                            obj4.a = ((py3) j.get(i5)).c.toString();
                            arrayList5.add(obj4);
                        } catch (Exception unused) {
                        }
                    }
                    pz3Var.y = 0;
                    arrayList9.clear();
                    arrayList8.clear();
                    sparseIntArray.clear();
                    arrayList7.clear();
                    int i6 = 1;
                    pz3Var.y++;
                    arrayList9.add(null);
                    arrayList8.add(0L);
                    if (qz3Var.a == 0) {
                        hashSet.clear();
                        for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                            my6 my6Var = (my6) arrayList5.get(i7);
                            String str2 = my6Var.a;
                            if (str2 != null && !str2.startsWith("animated_") && (arrayList4 = (ArrayList) pz3Var.d.get(my6Var.a)) != null) {
                                hashSet.addAll(arrayList4);
                            }
                        }
                        arrayList8.addAll(hashSet);
                        for (int i8 = 0; i8 < hashSet.size(); i8++) {
                            arrayList9.add(null);
                        }
                        pz3Var.y = hashSet.size() + pz3Var.y;
                        i = 0;
                        i2 = 1;
                    } else {
                        HashMap hashMap = qy6Var.e0;
                        int i9 = 0;
                        while (i9 < arrayList5.size()) {
                            my6 my6Var2 = (my6) arrayList5.get(i9);
                            int i10 = i4;
                            String str3 = my6Var2.a;
                            if (str3 != null && !str3.startsWith("animated_") && (arrayList3 = (ArrayList) hashMap.get(my6Var2.a)) != null && !arrayList3.isEmpty()) {
                                i3 = i6;
                                for (int i11 = i10; i11 < arrayList3.size(); i11++) {
                                    TLRPC.Document document = (TLRPC.Document) arrayList3.get(i11);
                                    if (document != null && !arrayList9.contains(document)) {
                                        arrayList9.add(document);
                                        pz3Var.y++;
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
                        ArrayList arrayList10 = qy6Var.t0[i];
                        int i12 = i;
                        while (i12 < arrayList5.size()) {
                            my6 my6Var3 = (my6) arrayList5.get(i12);
                            String str4 = my6Var3.a;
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
                                        String V = bb7.V(arrayList2.get(i14), null, null);
                                        if (V != null && V.contains(my6Var3.a)) {
                                            arrayList9.add(arrayList2.get(i14));
                                            pz3Var.y++;
                                        }
                                    }
                                }
                            }
                            i12++;
                            arrayList5 = arrayList;
                        }
                    }
                    String L3 = bm.L3((pz3Var.I + "").toLowerCase());
                    for (int i15 = i; i15 < arrayList6.size(); i15++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList6.get(i15);
                        if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                            String L32 = bm.L3((tL_messages_stickerSet.set.title + "").toLowerCase());
                            if (L32.startsWith(L3) || L32.contains(" ".concat(L3))) {
                                int size = arrayList7.size();
                                arrayList7.add(tL_messages_stickerSet);
                                sparseIntArray.put(pz3Var.y, size);
                                arrayList9.add(null);
                                pz3Var.y++;
                                arrayList9.addAll(tL_messages_stickerSet.documents);
                                pz3Var.y = tL_messages_stickerSet.documents.size() + pz3Var.y;
                            }
                        }
                    }
                    int i16 = i2;
                    if (arrayList8.size() <= i16 && arrayList9.size() <= i16) {
                        z = i16;
                    } else {
                        z = i;
                    }
                    pz3Var.x = z;
                    if (z != 0) {
                        pz3Var.y += i16;
                    } else {
                        pz3Var.L += i16;
                    }
                    pz3Var.J = pz3Var.I;
                    pz3Var.f();
                    gz3 gz3Var = qz3Var.b;
                    int i17 = gz3.r3;
                    boolean z2 = i;
                    gz3Var.G1(z2 ? 1 : 0, z2 ? 1 : 0);
                    qz3Var.f.c(z2);
                    qz3Var.e.n(z2);
                    return;
                }
                return;
            case 9:
                Runnable runnable = (Runnable) obj;
                p44 p44Var = ((o44) obj3).a;
                if (((String) obj2).equals(p44Var.w)) {
                    p44Var.x = str;
                    p44Var.n.addAll(arrayList5);
                    runnable.run();
                    return;
                }
                return;
            default:
                j54 j54Var = (j54) obj3;
                HashMap hashMap2 = (HashMap) obj2;
                Runnable runnable2 = (Runnable) obj;
                HashMap hashMap3 = j54Var.f;
                if (j54Var.x.N == j54Var.b) {
                    int size2 = arrayList5.size();
                    while (i4 < size2) {
                        String str5 = ((my6) arrayList5.get(i4)).a;
                        ArrayList arrayList12 = (ArrayList) hashMap2.get(str5);
                        if (arrayList12 != null && !arrayList12.isEmpty() && !hashMap3.containsKey(arrayList12)) {
                            hashMap3.put(arrayList12, str5);
                            j54Var.h.add(arrayList12);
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
    public final Object m() {
        nf3 nf3Var = (nf3) this.b;
        cc0 cc0Var = (cc0) this.c;
        ab0 ab0Var = (ab0) this.d;
        b1a b1aVar = nf3Var.d;
        b1aVar.getClass();
        nv8 nv8Var = cc0Var.c;
        String str = ab0Var.a;
        String str2 = cc0Var.a;
        String c = b4f.c("SQLiteEventStore");
        if (Log.isLoggable(c, 3)) {
            Log.d(c, "Storing event with priority=" + nv8Var + ", name=" + str + " for destination " + str2);
        }
        ((Long) b1aVar.c(new fd8(b1aVar, ab0Var, cc0Var, (byte) 8))).getClass();
        nf3Var.a.C(cc0Var, 1, false);
        return null;
    }

    @Override
    public final void o(de deVar, int i) {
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
                contactsActivity.h0(user, false, str);
                return;
            case 3:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj3;
                dataSettingsActivity.getClass();
                hoa.d0 = (String) obj2;
                hoa.x();
                hoa.a = false;
                dataSettingsActivity.t0(dataSettingsActivity.n);
                st5.z().e(new w93(dataSettingsActivity, (byte) 2));
                ((AlertDialog$Builder) obj).a.J0.run();
                return;
            case 11:
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) obj;
                bm.w1(editTextBoldCursor2);
                ((AlertDialog$Builder) obj2).a.J0.run();
                ki4 ki4Var = ((ii4) obj3).F.c;
                ki4Var.d.title = editTextBoldCursor2.getText().toString();
                ki4Var.j0(true);
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = ki4Var.d;
                if (ki4Var.F != 0) {
                    ki4Var.getConnectionsManager().cancelRequest(ki4Var.F, true);
                    ki4Var.F = 0;
                }
                TL_chatlists.TL_chatlists_editExportedInvite tL_chatlists_editExportedInvite = new TL_chatlists.TL_chatlists_editExportedInvite();
                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                tL_chatlists_editExportedInvite.chatlist = tL_inputChatlistDialogFilter;
                tL_inputChatlistDialogFilter.filter_id = ki4Var.c.a;
                tL_chatlists_editExportedInvite.slug = ki4Var.f0();
                tL_chatlists_editExportedInvite.revoked = tL_exportedChatlistInvite.revoked;
                tL_chatlists_editExportedInvite.flags |= 2;
                tL_chatlists_editExportedInvite.title = tL_exportedChatlistInvite.title;
                ki4Var.F = ki4Var.getConnectionsManager().sendRequest(tL_chatlists_editExportedInvite, new vh4(ki4Var, (byte) 0));
                zmc zmcVar = ki4Var.y;
                if (zmcVar != null) {
                    zmcVar.a(tL_exportedChatlistInvite);
                    return;
                }
                return;
            case 14:
                EditTextBoldCursor editTextBoldCursor3 = (EditTextBoldCursor) obj;
                bm.w1(editTextBoldCursor3);
                ((xe5) obj3).b.P2.z(editTextBoldCursor3.getText().toString());
                ((AlertDialog$Builder) obj2).a.J0.run();
                return;
            case 15:
                cb6 cb6Var = (cb6) obj3;
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.User user2 = (TLRPC.User) obj2;
                cb6Var.dismiss();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i2);
                    mj7.s1(cb6Var.a).b4(chat, false);
                    mj7.s1(cb6Var.a).d0(chat.id, user2);
                }
                return;
            case 19:
                x77 x77Var = (x77) obj3;
                TLRPC.User user3 = (TLRPC.User) obj2;
                ((boolean[]) obj)[0] = true;
                if (user3 != null) {
                    mj7.s1(x77Var.f).Z3.edit().putBoolean("inlinegeo_" + user3.id, true).commit();
                    x77Var.G();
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
        pz4 oz4Var;
        CancellationSignal cancellationSignal = (CancellationSignal) this.b;
        Executor executor = (Executor) this.c;
        a53 a53Var = (a53) this.d;
        exc.getClass();
        if (exc instanceof bp) {
            int statusCode = ((bp) exc).getStatusCode();
            if (statusCode == 16) {
                oz4Var = new mz4(exc.getMessage());
            } else if (k53.b.contains(Integer.valueOf(statusCode))) {
                oz4Var = new qz4(exc.getMessage());
            } else {
                oz4Var = new oz4("Get digital credential failed, failure: " + exc, (byte) 2);
            }
        } else {
            oz4Var = new oz4("Get digital credential failed, failure: " + exc, (byte) 2);
        }
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (y53.a(cancellationSignal)) {
            return;
        }
        executor.execute(new u53(a53Var, oz4Var, (byte) 0));
    }

    @Override
    public final ji9 q(int i, bcc bccVar, int[] iArr) {
        cg3 cg3Var = (cg3) this.b;
        String str = (String) this.c;
        String str2 = (String) this.d;
        wu5 p = zu5.p();
        for (int i2 = 0; i2 < bccVar.a; i2++) {
            p.c(new dg3(i, bccVar, i2, cg3Var, iArr[i2], str, str2));
        }
        return p.f();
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
        t30 t30Var = (t30) this.d;
        String str2 = (String) obj;
        a09 c = FirebaseMessaging.c(firebaseMessaging.b);
        jm4 jm4Var = firebaseMessaging.a;
        jm4Var.a();
        if ("[DEFAULT]".equals(jm4Var.b)) {
            d = "";
        } else {
            d = jm4Var.d();
        }
        String a = firebaseMessaging.i.a();
        synchronized (c) {
            String b = t30.b(System.currentTimeMillis(), str2, a);
            if (b != null) {
                SharedPreferences.Editor edit = ((SharedPreferences) c.b).edit();
                edit.putString(d + "|T|" + str + "|*", b);
                edit.commit();
            }
        }
        if (firebaseMessaging.d.r() || t30Var == null || !str2.equals((String) t30Var.b)) {
            jm4 jm4Var2 = firebaseMessaging.a;
            jm4Var2.a();
            String str3 = jm4Var2.b;
            if ("[DEFAULT]".equals(str3)) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    StringBuilder sb = new StringBuilder("Invoking onNewToken for app: ");
                    jm4Var2.a();
                    sb.append(str3);
                    Log.d("FirebaseMessaging", sb.toString());
                }
                boolean r = firebaseMessaging.d.r();
                Intent intent = new Intent();
                intent.putExtra("token", str2);
                if (r) {
                    intent.setAction("com.google.firebase.messaging.FCM_REGISTERED");
                } else {
                    intent.setAction("com.google.firebase.messaging.NEW_TOKEN");
                }
                new v37(firebaseMessaging.b, (byte) 1).N(intent);
            }
        }
        return Tasks.forResult(str2);
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    public ww2(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public ww2(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
    }

    @Override
    public final void l(View view, float f, float f2) {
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

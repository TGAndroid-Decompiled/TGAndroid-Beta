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
public final class ww2 implements vd, Continuation, OnFailureListener, tqb, eg3, anc, mq3, my6, SuccessContinuation, sf9, ky, ew2, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativeRunnable {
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
        ((d67) obj).k(((kq) this.b).b, (z57) this.c, (oz6) this.d);
    }

    @Override
    public final ne6 apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 16:
                d47 d47Var = (d47) obj4;
                Handler handler = d47Var.l;
                no6 no6Var = new no6(d47Var, (a37) obj3, new tn6(d47Var, (i57) obj2, (b37) obj, (byte) 13));
                mja mjaVar = new mja(0);
                String str = nmc.a;
                ?? obj5 = new Object();
                nmc.X(handler, new fub(obj5, no6Var, mjaVar, (byte) 14));
                return obj5;
            default:
                d47 d47Var2 = (d47) obj4;
                a37 a37Var = (a37) obj3;
                Handler handler2 = d47Var2.l;
                no6 no6Var2 = new no6(d47Var2, a37Var, new x37(d47Var2, (r57) obj2, a37Var, (List) obj, (byte) 2));
                mja mjaVar2 = new mja(0);
                String str2 = nmc.a;
                ?? obj6 = new Object();
                nmc.X(handler2, new fub(obj6, no6Var2, mjaVar2, (byte) 14));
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
            lj7.s1(hh3Var.a).f0(-hh3Var.P1.id, ((Integer) arrayList.get(i3)).intValue(), d);
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj = arrayList2.get(i2);
            i2++;
            lj7.s1(hh3Var.a).f0(hh3Var.T1, ((Integer) obj).intValue(), d);
        }
    }

    public final boolean c(TLRPC.Message message) {
        p pVar = (p) this.b;
        fr5 fr5Var = (fr5) this.c;
        Activity activity = (Activity) this.d;
        if (ab7.C1(message.peer_id) == pVar.m0.id && (message.action instanceof TLRPC.TL_messageActionPaymentSent)) {
            bm.f3(new x37(pVar, fr5Var, activity, message, (byte) 17));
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
        ((uf5) this.b).e1((LaunchActivity) this.c, (ze2) this.d, view, i);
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
                oz3 oz3Var = (oz3) obj3;
                py6 py6Var = (py6) obj;
                ArrayList arrayList6 = oz3Var.h;
                SparseIntArray sparseIntArray = oz3Var.E;
                ArrayList arrayList7 = oz3Var.n;
                pz3 pz3Var = oz3Var.O;
                ArrayList arrayList8 = oz3Var.w;
                HashSet hashSet = oz3Var.M;
                ArrayList arrayList9 = oz3Var.s;
                if (TextUtils.equals((String) obj2, oz3Var.I)) {
                    ArrayList j = qy3.j(oz3Var.I, null);
                    for (int i5 = 0; i5 < j.size(); i5++) {
                        try {
                            ?? obj4 = new Object();
                            obj4.a = ((oy3) j.get(i5)).c.toString();
                            arrayList5.add(obj4);
                        } catch (Exception unused) {
                        }
                    }
                    oz3Var.y = 0;
                    arrayList9.clear();
                    arrayList8.clear();
                    sparseIntArray.clear();
                    arrayList7.clear();
                    int i6 = 1;
                    oz3Var.y++;
                    arrayList9.add(null);
                    arrayList8.add(0L);
                    if (pz3Var.a == 0) {
                        hashSet.clear();
                        for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                            ly6 ly6Var = (ly6) arrayList5.get(i7);
                            String str2 = ly6Var.a;
                            if (str2 != null && !str2.startsWith("animated_") && (arrayList4 = (ArrayList) oz3Var.d.get(ly6Var.a)) != null) {
                                hashSet.addAll(arrayList4);
                            }
                        }
                        arrayList8.addAll(hashSet);
                        for (int i8 = 0; i8 < hashSet.size(); i8++) {
                            arrayList9.add(null);
                        }
                        oz3Var.y = hashSet.size() + oz3Var.y;
                        i = 0;
                        i2 = 1;
                    } else {
                        HashMap hashMap = py6Var.e0;
                        int i9 = 0;
                        while (i9 < arrayList5.size()) {
                            ly6 ly6Var2 = (ly6) arrayList5.get(i9);
                            int i10 = i4;
                            String str3 = ly6Var2.a;
                            if (str3 != null && !str3.startsWith("animated_") && (arrayList3 = (ArrayList) hashMap.get(ly6Var2.a)) != null && !arrayList3.isEmpty()) {
                                i3 = i6;
                                for (int i11 = i10; i11 < arrayList3.size(); i11++) {
                                    TLRPC.Document document = (TLRPC.Document) arrayList3.get(i11);
                                    if (document != null && !arrayList9.contains(document)) {
                                        arrayList9.add(document);
                                        oz3Var.y++;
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
                        ArrayList arrayList10 = py6Var.t0[i];
                        int i12 = i;
                        while (i12 < arrayList5.size()) {
                            ly6 ly6Var3 = (ly6) arrayList5.get(i12);
                            String str4 = ly6Var3.a;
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
                                        String V = ab7.V(arrayList2.get(i14), null, null);
                                        if (V != null && V.contains(ly6Var3.a)) {
                                            arrayList9.add(arrayList2.get(i14));
                                            oz3Var.y++;
                                        }
                                    }
                                }
                            }
                            i12++;
                            arrayList5 = arrayList;
                        }
                    }
                    String L3 = bm.L3((oz3Var.I + "").toLowerCase());
                    for (int i15 = i; i15 < arrayList6.size(); i15++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList6.get(i15);
                        if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                            String L32 = bm.L3((tL_messages_stickerSet.set.title + "").toLowerCase());
                            if (L32.startsWith(L3) || L32.contains(" ".concat(L3))) {
                                int size = arrayList7.size();
                                arrayList7.add(tL_messages_stickerSet);
                                sparseIntArray.put(oz3Var.y, size);
                                arrayList9.add(null);
                                oz3Var.y++;
                                arrayList9.addAll(tL_messages_stickerSet.documents);
                                oz3Var.y = tL_messages_stickerSet.documents.size() + oz3Var.y;
                            }
                        }
                    }
                    int i16 = i2;
                    if (arrayList8.size() <= i16 && arrayList9.size() <= i16) {
                        z = i16;
                    } else {
                        z = i;
                    }
                    oz3Var.x = z;
                    if (z != 0) {
                        oz3Var.y += i16;
                    } else {
                        oz3Var.L += i16;
                    }
                    oz3Var.J = oz3Var.I;
                    oz3Var.f();
                    fz3 fz3Var = pz3Var.b;
                    int i17 = fz3.r3;
                    boolean z2 = i;
                    fz3Var.G1(z2 ? 1 : 0, z2 ? 1 : 0);
                    pz3Var.f.c(z2);
                    pz3Var.e.n(z2);
                    return;
                }
                return;
            case 9:
                Runnable runnable = (Runnable) obj;
                o44 o44Var = ((n44) obj3).a;
                if (((String) obj2).equals(o44Var.w)) {
                    o44Var.x = str;
                    o44Var.n.addAll(arrayList5);
                    runnable.run();
                    return;
                }
                return;
            default:
                i54 i54Var = (i54) obj3;
                HashMap hashMap2 = (HashMap) obj2;
                Runnable runnable2 = (Runnable) obj;
                HashMap hashMap3 = i54Var.f;
                if (i54Var.x.N == i54Var.b) {
                    int size2 = arrayList5.size();
                    while (i4 < size2) {
                        String str5 = ((ly6) arrayList5.get(i4)).a;
                        ArrayList arrayList12 = (ArrayList) hashMap2.get(str5);
                        if (arrayList12 != null && !arrayList12.isEmpty() && !hashMap3.containsKey(arrayList12)) {
                            hashMap3.put(arrayList12, str5);
                            i54Var.h.add(arrayList12);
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
        a1a a1aVar = nf3Var.d;
        a1aVar.getClass();
        mv8 mv8Var = cc0Var.c;
        String str = ab0Var.a;
        String str2 = cc0Var.a;
        String c = z3f.c("SQLiteEventStore");
        if (Log.isLoggable(c, 3)) {
            Log.d(c, "Storing event with priority=" + mv8Var + ", name=" + str + " for destination " + str2);
        }
        ((Long) a1aVar.c(new ed8(a1aVar, ab0Var, cc0Var, (byte) 8))).getClass();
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
                goa.d0 = (String) obj2;
                goa.x();
                goa.a = false;
                dataSettingsActivity.t0(dataSettingsActivity.n);
                rt5.z().e(new w93(dataSettingsActivity, (byte) 2));
                ((AlertDialog$Builder) obj).a.J0.run();
                return;
            case 11:
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) obj;
                bm.w1(editTextBoldCursor2);
                ((AlertDialog$Builder) obj2).a.J0.run();
                ji4 ji4Var = ((hi4) obj3).F.c;
                ji4Var.d.title = editTextBoldCursor2.getText().toString();
                ji4Var.j0(true);
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = ji4Var.d;
                if (ji4Var.F != 0) {
                    ji4Var.getConnectionsManager().cancelRequest(ji4Var.F, true);
                    ji4Var.F = 0;
                }
                TL_chatlists.TL_chatlists_editExportedInvite tL_chatlists_editExportedInvite = new TL_chatlists.TL_chatlists_editExportedInvite();
                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                tL_chatlists_editExportedInvite.chatlist = tL_inputChatlistDialogFilter;
                tL_inputChatlistDialogFilter.filter_id = ji4Var.c.a;
                tL_chatlists_editExportedInvite.slug = ji4Var.f0();
                tL_chatlists_editExportedInvite.revoked = tL_exportedChatlistInvite.revoked;
                tL_chatlists_editExportedInvite.flags |= 2;
                tL_chatlists_editExportedInvite.title = tL_exportedChatlistInvite.title;
                ji4Var.F = ji4Var.getConnectionsManager().sendRequest(tL_chatlists_editExportedInvite, new uh4(ji4Var, (byte) 0));
                xmc xmcVar = ji4Var.y;
                if (xmcVar != null) {
                    xmcVar.a(tL_exportedChatlistInvite);
                    return;
                }
                return;
            case 14:
                EditTextBoldCursor editTextBoldCursor3 = (EditTextBoldCursor) obj;
                bm.w1(editTextBoldCursor3);
                ((we5) obj3).b.P2.z(editTextBoldCursor3.getText().toString());
                ((AlertDialog$Builder) obj2).a.J0.run();
                return;
            case 15:
                bb6 bb6Var = (bb6) obj3;
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.User user2 = (TLRPC.User) obj2;
                bb6Var.dismiss();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i2);
                    lj7.s1(bb6Var.a).b4(chat, false);
                    lj7.s1(bb6Var.a).d0(chat.id, user2);
                }
                return;
            case 19:
                w77 w77Var = (w77) obj3;
                TLRPC.User user3 = (TLRPC.User) obj2;
                ((boolean[]) obj)[0] = true;
                if (user3 != null) {
                    lj7.s1(w77Var.f).Z3.edit().putBoolean("inlinegeo_" + user3.id, true).commit();
                    w77Var.G();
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
        oz4 nz4Var;
        CancellationSignal cancellationSignal = (CancellationSignal) this.b;
        Executor executor = (Executor) this.c;
        a53 a53Var = (a53) this.d;
        exc.getClass();
        if (exc instanceof bp) {
            int statusCode = ((bp) exc).getStatusCode();
            if (statusCode == 16) {
                nz4Var = new lz4(exc.getMessage());
            } else if (k53.b.contains(Integer.valueOf(statusCode))) {
                nz4Var = new pz4(exc.getMessage());
            } else {
                nz4Var = new nz4("Get digital credential failed, failure: " + exc, (byte) 2);
            }
        } else {
            nz4Var = new nz4("Get digital credential failed, failure: " + exc, (byte) 2);
        }
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (y53.a(cancellationSignal)) {
            return;
        }
        executor.execute(new u53(a53Var, nz4Var, (byte) 0));
    }

    @Override
    public final ii9 q(int i, zbc zbcVar, int[] iArr) {
        cg3 cg3Var = (cg3) this.b;
        String str = (String) this.c;
        String str2 = (String) this.d;
        vu5 p = yu5.p();
        for (int i2 = 0; i2 < zbcVar.a; i2++) {
            p.c(new dg3(i, zbcVar, i2, cg3Var, iArr[i2], str, str2));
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
        zz8 c = FirebaseMessaging.c(firebaseMessaging.b);
        im4 im4Var = firebaseMessaging.a;
        im4Var.a();
        if ("[DEFAULT]".equals(im4Var.b)) {
            d = "";
        } else {
            d = im4Var.d();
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
            im4 im4Var2 = firebaseMessaging.a;
            im4Var2.a();
            String str3 = im4Var2.b;
            if ("[DEFAULT]".equals(str3)) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    StringBuilder sb = new StringBuilder("Invoking onNewToken for app: ");
                    im4Var2.a();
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
                new u37(firebaseMessaging.b, (byte) 1).N(intent);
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

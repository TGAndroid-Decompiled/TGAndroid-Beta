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
public final class ww2 implements vd, Continuation, OnFailureListener, mqb, eg3, tmc, kq3, jy6, SuccessContinuation, pf9, ky, ew2, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativeRunnable {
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
        hp3 hp3Var = (hp3) this.c;
        long[] jArr = (long[]) this.d;
        long[] jArr2 = (long[]) DictationAsr.i.get((String) this.b);
        if (jArr2 != null) {
            jArr2[0] = j;
            if (j2 > 0) {
                jArr2[1] = j2;
            }
        }
        if (j2 > 0) {
            if (hp3Var != null) {
                hp3Var.n = Math.min(1.0f, ((float) j) / ((float) j2));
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
        ((a67) obj).k(((kq) this.b).b, (w57) this.c, (lz6) this.d);
    }

    @Override
    public final le6 apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 16:
                a47 a47Var = (a47) obj4;
                Handler handler = a47Var.l;
                lo6 lo6Var = new lo6(a47Var, (x27) obj3, new rn6(a47Var, (f57) obj2, (y27) obj, (byte) 13));
                jja jjaVar = new jja(0);
                String str = gmc.a;
                ?? obj5 = new Object();
                gmc.X(handler, new ytb(obj5, lo6Var, jjaVar, (byte) 14));
                return obj5;
            default:
                a47 a47Var2 = (a47) obj4;
                x27 x27Var = (x27) obj3;
                Handler handler2 = a47Var2.l;
                lo6 lo6Var2 = new lo6(a47Var2, x27Var, new u37(a47Var2, (o57) obj2, x27Var, (List) obj, (byte) 2));
                jja jjaVar2 = new jja(0);
                String str2 = gmc.a;
                ?? obj6 = new Object();
                gmc.X(handler2, new ytb(obj6, lo6Var2, jjaVar2, (byte) 14));
                return obj6;
        }
    }

    @Override
    public final void b(int i, TLObject tLObject) {
        hh3 hh3Var = (hh3) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        long d = ri3.d(tLObject);
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            ij7.s1(hh3Var.a).f0(-hh3Var.P1.id, ((Integer) arrayList.get(i3)).intValue(), d);
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj = arrayList2.get(i2);
            i2++;
            ij7.s1(hh3Var.a).f0(hh3Var.T1, ((Integer) obj).intValue(), d);
        }
    }

    public final boolean c(TLRPC.Message message) {
        p pVar = (p) this.b;
        dr5 dr5Var = (dr5) this.c;
        Activity activity = (Activity) this.d;
        if (xa7.C1(message.peer_id) == pVar.m0.id && (message.action instanceof TLRPC.TL_messageActionPaymentSent)) {
            bm.f3(new u37(pVar, dr5Var, activity, message, (byte) 17));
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
        ((sf5) this.b).e1((LaunchActivity) this.c, (ze2) this.d, view, i);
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
                mz3 mz3Var = (mz3) obj3;
                my6 my6Var = (my6) obj;
                ArrayList arrayList6 = mz3Var.h;
                SparseIntArray sparseIntArray = mz3Var.E;
                ArrayList arrayList7 = mz3Var.n;
                nz3 nz3Var = mz3Var.O;
                ArrayList arrayList8 = mz3Var.w;
                HashSet hashSet = mz3Var.M;
                ArrayList arrayList9 = mz3Var.s;
                if (TextUtils.equals((String) obj2, mz3Var.I)) {
                    ArrayList j = oy3.j(mz3Var.I, null);
                    for (int i5 = 0; i5 < j.size(); i5++) {
                        try {
                            ?? obj4 = new Object();
                            obj4.a = ((my3) j.get(i5)).c.toString();
                            arrayList5.add(obj4);
                        } catch (Exception unused) {
                        }
                    }
                    mz3Var.y = 0;
                    arrayList9.clear();
                    arrayList8.clear();
                    sparseIntArray.clear();
                    arrayList7.clear();
                    int i6 = 1;
                    mz3Var.y++;
                    arrayList9.add(null);
                    arrayList8.add(0L);
                    if (nz3Var.a == 0) {
                        hashSet.clear();
                        for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                            iy6 iy6Var = (iy6) arrayList5.get(i7);
                            String str2 = iy6Var.a;
                            if (str2 != null && !str2.startsWith("animated_") && (arrayList4 = (ArrayList) mz3Var.d.get(iy6Var.a)) != null) {
                                hashSet.addAll(arrayList4);
                            }
                        }
                        arrayList8.addAll(hashSet);
                        for (int i8 = 0; i8 < hashSet.size(); i8++) {
                            arrayList9.add(null);
                        }
                        mz3Var.y = hashSet.size() + mz3Var.y;
                        i = 0;
                        i2 = 1;
                    } else {
                        HashMap hashMap = my6Var.e0;
                        int i9 = 0;
                        while (i9 < arrayList5.size()) {
                            iy6 iy6Var2 = (iy6) arrayList5.get(i9);
                            int i10 = i4;
                            String str3 = iy6Var2.a;
                            if (str3 != null && !str3.startsWith("animated_") && (arrayList3 = (ArrayList) hashMap.get(iy6Var2.a)) != null && !arrayList3.isEmpty()) {
                                i3 = i6;
                                for (int i11 = i10; i11 < arrayList3.size(); i11++) {
                                    TLRPC.Document document = (TLRPC.Document) arrayList3.get(i11);
                                    if (document != null && !arrayList9.contains(document)) {
                                        arrayList9.add(document);
                                        mz3Var.y++;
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
                        ArrayList arrayList10 = my6Var.t0[i];
                        int i12 = i;
                        while (i12 < arrayList5.size()) {
                            iy6 iy6Var3 = (iy6) arrayList5.get(i12);
                            String str4 = iy6Var3.a;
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
                                        String V = xa7.V(arrayList2.get(i14), null, null);
                                        if (V != null && V.contains(iy6Var3.a)) {
                                            arrayList9.add(arrayList2.get(i14));
                                            mz3Var.y++;
                                        }
                                    }
                                }
                            }
                            i12++;
                            arrayList5 = arrayList;
                        }
                    }
                    String L3 = bm.L3((mz3Var.I + "").toLowerCase());
                    for (int i15 = i; i15 < arrayList6.size(); i15++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList6.get(i15);
                        if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                            String L32 = bm.L3((tL_messages_stickerSet.set.title + "").toLowerCase());
                            if (L32.startsWith(L3) || L32.contains(" ".concat(L3))) {
                                int size = arrayList7.size();
                                arrayList7.add(tL_messages_stickerSet);
                                sparseIntArray.put(mz3Var.y, size);
                                arrayList9.add(null);
                                mz3Var.y++;
                                arrayList9.addAll(tL_messages_stickerSet.documents);
                                mz3Var.y = tL_messages_stickerSet.documents.size() + mz3Var.y;
                            }
                        }
                    }
                    int i16 = i2;
                    if (arrayList8.size() <= i16 && arrayList9.size() <= i16) {
                        z = i16;
                    } else {
                        z = i;
                    }
                    mz3Var.x = z;
                    if (z != 0) {
                        mz3Var.y += i16;
                    } else {
                        mz3Var.L += i16;
                    }
                    mz3Var.J = mz3Var.I;
                    mz3Var.f();
                    dz3 dz3Var = nz3Var.b;
                    int i17 = dz3.r3;
                    boolean z2 = i;
                    dz3Var.G1(z2 ? 1 : 0, z2 ? 1 : 0);
                    nz3Var.f.c(z2);
                    nz3Var.e.n(z2);
                    return;
                }
                return;
            case 9:
                Runnable runnable = (Runnable) obj;
                m44 m44Var = ((l44) obj3).a;
                if (((String) obj2).equals(m44Var.w)) {
                    m44Var.x = str;
                    m44Var.n.addAll(arrayList5);
                    runnable.run();
                    return;
                }
                return;
            default:
                g54 g54Var = (g54) obj3;
                HashMap hashMap2 = (HashMap) obj2;
                Runnable runnable2 = (Runnable) obj;
                HashMap hashMap3 = g54Var.f;
                if (g54Var.x.N == g54Var.b) {
                    int size2 = arrayList5.size();
                    while (i4 < size2) {
                        String str5 = ((iy6) arrayList5.get(i4)).a;
                        ArrayList arrayList12 = (ArrayList) hashMap2.get(str5);
                        if (arrayList12 != null && !arrayList12.isEmpty() && !hashMap3.containsKey(arrayList12)) {
                            hashMap3.put(arrayList12, str5);
                            g54Var.h.add(arrayList12);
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
        x0a x0aVar = nf3Var.d;
        x0aVar.getClass();
        jv8 jv8Var = cc0Var.c;
        String str = ab0Var.a;
        String str2 = cc0Var.a;
        String c = p3f.c("SQLiteEventStore");
        if (Log.isLoggable(c, 3)) {
            Log.d(c, "Storing event with priority=" + jv8Var + ", name=" + str + " for destination " + str2);
        }
        ((Long) x0aVar.c(new bd8(x0aVar, ab0Var, cc0Var, (byte) 8))).getClass();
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
                doa.d0 = (String) obj2;
                doa.x();
                doa.a = false;
                dataSettingsActivity.t0(dataSettingsActivity.n);
                pt5.z().e(new w93(dataSettingsActivity, (byte) 2));
                ((AlertDialog$Builder) obj).a.J0.run();
                return;
            case 11:
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) obj;
                bm.w1(editTextBoldCursor2);
                ((AlertDialog$Builder) obj2).a.J0.run();
                hi4 hi4Var = ((fi4) obj3).F.c;
                hi4Var.d.title = editTextBoldCursor2.getText().toString();
                hi4Var.j0(true);
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = hi4Var.d;
                if (hi4Var.F != 0) {
                    hi4Var.getConnectionsManager().cancelRequest(hi4Var.F, true);
                    hi4Var.F = 0;
                }
                TL_chatlists.TL_chatlists_editExportedInvite tL_chatlists_editExportedInvite = new TL_chatlists.TL_chatlists_editExportedInvite();
                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                tL_chatlists_editExportedInvite.chatlist = tL_inputChatlistDialogFilter;
                tL_inputChatlistDialogFilter.filter_id = hi4Var.c.a;
                tL_chatlists_editExportedInvite.slug = hi4Var.f0();
                tL_chatlists_editExportedInvite.revoked = tL_exportedChatlistInvite.revoked;
                tL_chatlists_editExportedInvite.flags |= 2;
                tL_chatlists_editExportedInvite.title = tL_exportedChatlistInvite.title;
                hi4Var.F = hi4Var.getConnectionsManager().sendRequest(tL_chatlists_editExportedInvite, new sh4(hi4Var, (byte) 0));
                qmc qmcVar = hi4Var.y;
                if (qmcVar != null) {
                    qmcVar.a(tL_exportedChatlistInvite);
                    return;
                }
                return;
            case 14:
                EditTextBoldCursor editTextBoldCursor3 = (EditTextBoldCursor) obj;
                bm.w1(editTextBoldCursor3);
                ((ue5) obj3).b.P2.z(editTextBoldCursor3.getText().toString());
                ((AlertDialog$Builder) obj2).a.J0.run();
                return;
            case 15:
                za6 za6Var = (za6) obj3;
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.User user2 = (TLRPC.User) obj2;
                za6Var.dismiss();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i2);
                    ij7.s1(za6Var.a).b4(chat, false);
                    ij7.s1(za6Var.a).d0(chat.id, user2);
                }
                return;
            case 19:
                t77 t77Var = (t77) obj3;
                TLRPC.User user3 = (TLRPC.User) obj2;
                ((boolean[]) obj)[0] = true;
                if (user3 != null) {
                    ij7.s1(t77Var.f).Z3.edit().putBoolean("inlinegeo_" + user3.id, true).commit();
                    t77Var.G();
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
        mz4 lz4Var;
        CancellationSignal cancellationSignal = (CancellationSignal) this.b;
        Executor executor = (Executor) this.c;
        a53 a53Var = (a53) this.d;
        exc.getClass();
        if (exc instanceof bp) {
            int statusCode = ((bp) exc).getStatusCode();
            if (statusCode == 16) {
                lz4Var = new jz4(exc.getMessage());
            } else if (k53.b.contains(Integer.valueOf(statusCode))) {
                lz4Var = new nz4(exc.getMessage());
            } else {
                lz4Var = new lz4("Get digital credential failed, failure: " + exc, (byte) 2);
            }
        } else {
            lz4Var = new lz4("Get digital credential failed, failure: " + exc, (byte) 2);
        }
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (y53.a(cancellationSignal)) {
            return;
        }
        executor.execute(new u53(a53Var, lz4Var, (byte) 0));
    }

    @Override
    public final fi9 q(int i, sbc sbcVar, int[] iArr) {
        cg3 cg3Var = (cg3) this.b;
        String str = (String) this.c;
        String str2 = (String) this.d;
        tu5 p = wu5.p();
        for (int i2 = 0; i2 < sbcVar.a; i2++) {
            p.c(new dg3(i, sbcVar, i2, cg3Var, iArr[i2], str, str2));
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
        uz8 c = FirebaseMessaging.c(firebaseMessaging.b);
        gm4 gm4Var = firebaseMessaging.a;
        gm4Var.a();
        if ("[DEFAULT]".equals(gm4Var.b)) {
            d = "";
        } else {
            d = gm4Var.d();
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
            gm4 gm4Var2 = firebaseMessaging.a;
            gm4Var2.a();
            String str3 = gm4Var2.b;
            if ("[DEFAULT]".equals(str3)) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    StringBuilder sb = new StringBuilder("Invoking onNewToken for app: ");
                    gm4Var2.a();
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
                new r37(firebaseMessaging.b, (byte) 1).N(intent);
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

package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.r;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.StickersActivity;
public final class zo9 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public zo9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        TLRPC.Document document;
        TLRPC.Document document2;
        int i;
        int indexOf;
        int K;
        r13 = false;
        boolean z = false;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        switch (this.a) {
            case 0:
                bp9 bp9Var = (bp9) this.b;
                String str = (String) this.c;
                if (!bp9Var.x && !bp9Var.y) {
                    bp9Var.a(str);
                    return;
                }
                return;
            case 1:
                jr9 m = ((gr9) this.b).w.m((TL_iv.pageTableCell) this.c);
                if (m != null) {
                    ml9 ml9Var = m.a;
                    ml9Var.P();
                    ml9Var.setSelection(ml9Var.length());
                    return;
                }
                return;
            case 2:
                gs9 gs9Var = (gs9) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null) {
                    if (tLObject instanceof TL_account.TL_savedRingtonesNotModified) {
                        gs9Var.f(true);
                    } else if (tLObject instanceof TL_account.TL_savedRingtones) {
                        TL_account.TL_savedRingtones tL_savedRingtones = (TL_account.TL_savedRingtones) tLObject;
                        ArrayList<TLRPC.Document> arrayList = tL_savedRingtones.ringtones;
                        ArrayList arrayList2 = gs9Var.e;
                        if (!gs9Var.f) {
                            gs9Var.f(false);
                            gs9Var.f = true;
                        }
                        HashMap hashMap = new HashMap();
                        int size = arrayList2.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj = arrayList2.get(i5);
                            i5++;
                            fs9 fs9Var = (fs9) obj;
                            if (fs9Var.b != null && (document = fs9Var.a) != null) {
                                hashMap.put(Long.valueOf(document.id), fs9Var.b);
                            }
                        }
                        arrayList2.clear();
                        SharedPreferences d = gs9Var.d();
                        d.edit().clear().apply();
                        SharedPreferences.Editor edit = d.edit();
                        edit.putInt("count", arrayList.size());
                        for (int i6 = 0; i6 < arrayList.size(); i6++) {
                            TLRPC.Document document3 = arrayList.get(i6);
                            String str2 = (String) hashMap.get(Long.valueOf(document3.id));
                            SerializedData serializedData = new SerializedData(document3.getObjectSize());
                            document3.serializeToStream(serializedData);
                            edit.putString("tone_document" + i6, Utilities.f(serializedData.toByteArray()));
                            if (str2 != null) {
                                edit.putString("tone_local_path" + i6, str2);
                            }
                            ?? obj2 = new Object();
                            obj2.a = document3;
                            obj2.b = str2;
                            int i7 = gs9Var.d;
                            gs9Var.d = i7 + 1;
                            obj2.c = i7;
                            arrayList2.add(obj2);
                        }
                        edit.apply();
                        ds7.f(gs9Var.c).k(311, new Object[0]);
                        SharedPreferences.Editor edit2 = gs9Var.d().edit();
                        long j = tL_savedRingtones.hash;
                        gs9.g = j;
                        SharedPreferences.Editor putLong = edit2.putLong("hash", j);
                        long currentTimeMillis = System.currentTimeMillis();
                        gs9.h = currentTimeMillis;
                        putLong.putLong("lastReload", currentTimeMillis).apply();
                    }
                    gs9Var.b();
                    return;
                }
                return;
            case 3:
                gs9 gs9Var2 = (gs9) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                    fs9 fs9Var2 = (fs9) arrayList3.get(i8);
                    if (fs9Var2 != null && ((TextUtils.isEmpty(fs9Var2.b) || !new File(fs9Var2.b).exists()) && (document2 = fs9Var2.a) != null)) {
                        pe4.H(gs9Var2.c);
                        File J = pe4.J(document2);
                        if (J == null || !J.exists()) {
                            ol.d3(new zo9(gs9Var2, document2, (byte) 4));
                        }
                    }
                }
                return;
            case 4:
                TLRPC.Document document4 = (TLRPC.Document) this.c;
                pe4.H(((gs9) this.b).c).Z(document4, document4, 0, 0);
                return;
            case 5:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                int i9 = ((is9) this.b).a;
                if (tL_error.text.equals("RINGTONE_DURATION_TOO_LONG")) {
                    ds7.e().k(296, 4, of6.a0("TooLongError", null, 2131743681, new Object[0]), of6.a0("ErrorRingtoneDurationTooLong", null, 2131751061, Integer.valueOf(yg7.s1(i9).l4.c1.f())));
                    return;
                } else if (tL_error.text.equals("RINGTONE_SIZE_TOO_BIG")) {
                    ds7.e().k(296, 4, of6.a0("TooLargeError", null, 2131743682, new Object[0]), of6.a0("ErrorRingtoneSizeTooBig", null, 2131751059, Integer.valueOf(yg7.s1(i9).l4.b1.f() / 1024)));
                    return;
                } else {
                    ds7.e().k(296, 4, of6.a0("InvalidFormatError", null, 2131748927, new Object[0]), of6.M0(2131751060, null));
                    return;
                }
            case 6:
                ((zs9) this.b).Y((lu9) this.c);
                return;
            case 7:
                zs9 zs9Var = (zs9) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                zs9Var.f();
                ct9 ct9Var = zs9Var.w;
                if (ct9Var != null) {
                    long p = ct9Var.p();
                    it9 it9Var = zs9Var.v;
                    if (it9Var != null && p != Long.MAX_VALUE) {
                        it9Var.q = Math.max(0L, p) * 1000;
                        Handler handler = it9Var.u;
                        if (handler != null) {
                            handler.removeCallbacks(it9Var.y0);
                        }
                    }
                }
                zs9Var.j();
                ct9 ct9Var2 = zs9Var.w;
                if (ct9Var2 != null) {
                    ct9Var2.u();
                    zs9Var.w = null;
                }
                if (zs9Var.w0 > 0) {
                    zs9Var.j.b("release waits for camera open results: pending=" + zs9Var.w0);
                    zs9Var.x0 = handlerThread;
                    return;
                }
                handlerThread.quitSafely();
                return;
            case 8:
                it9 it9Var2 = (it9) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                it9Var2.getClass();
                try {
                    try {
                        it9Var2.f();
                        it9Var2.r0 = true;
                    } catch (RuntimeException e) {
                        it9Var2.x0 = e;
                        it9Var2.i();
                    }
                    return;
                } finally {
                    countDownLatch.countDown();
                }
            case 9:
                wc1 wc1Var = (wc1) this.b;
                yu9 yu9Var = (yu9) this.c;
                yt9 yt9Var = wc1Var.a;
                if (yu9Var.getWidth() <= 0) {
                    yt9Var.animate().scaleX(0.0f).scaleY(1.0f).withEndAction(new ta9(wc1Var, (byte) 20)).start();
                    return;
                }
                float width = yu9Var.getWidth() / yt9Var.getWidth();
                ValueAnimator valueAnimator = wc1Var.x;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                wc1Var.x = ValueAnimator.ofFloat(0.0f, 1.0f);
                wc1Var.x.addUpdateListener(new hm(wc1Var, yt9Var.getScaleX(), width, ((yu9Var.getWidth() / 2.0f) + yu9Var.getX()) - ((yt9Var.getWidth() / 2.0f) + yt9Var.getX()), ((yu9Var.getHeight() / 2.0f) + yu9Var.getY()) - ((yt9Var.getHeight() / 2.0f) + yt9Var.getY()), (byte) 4));
                wc1Var.x.addListener(new zi8((Object) wc1Var, (Object) yu9Var, (byte) 12));
                wc1Var.x.setDuration(320L);
                wc1Var.x.setInterpolator(j63.h);
                wc1Var.w = yu9Var;
                wc1Var.x.start();
                return;
            case 10:
                lu9 lu9Var = (lu9) this.c;
                su9 su9Var = (su9) ((xc9) this.b).b;
                su9Var.S++;
                su9Var.z = true;
                su9Var.m.b("camera switch started: target=" + lu9Var);
                r rVar = (r) su9Var.d.b;
                FrameLayout frameLayout = rVar.y;
                rVar.v0++;
                ValueAnimator valueAnimator2 = rVar.e0;
                if (valueAnimator2 != null) {
                    valueAnimator2.removeAllListeners();
                    rVar.e0.cancel();
                    rVar.e0 = null;
                }
                rVar.q0 = true;
                rVar.r0 = false;
                rVar.s0 = false;
                rVar.t0 = false;
                rVar.u0 = SystemClock.elapsedRealtime();
                nu5 nu5Var = rVar.F;
                rVar.t(false);
                Bitmap bitmap = rVar.w0;
                if (bitmap != null) {
                    nu5Var.setImageBitmap(bitmap);
                    rVar.p0 = true;
                    nu5Var.animate().cancel();
                    nu5Var.setAlpha(1.0f);
                }
                frameLayout.animate().cancel();
                frameLayout.setRotationY(0.0f);
                frameLayout.setCameraDistance(frameLayout.getMeasuredHeight() * 8.0f);
                int i10 = rVar.v0;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                rVar.e0 = ofFloat;
                ofFloat.setDuration(580L);
                rVar.e0.setInterpolator(j63.h);
                rVar.e0.addUpdateListener(new ay0(rVar, i10, (byte) 2));
                rVar.e0.addListener(new pn(rVar, i10, (byte) 4));
                rVar.e0.start();
                ue4.b("RoundVideo camera flip started: facing=" + lu9Var + ", minimumDurationMs=580");
                rVar.z();
                su9Var.o();
                return;
            case 11:
                mv9 mv9Var = (mv9) this.b;
                NativeInstance nativeInstance = (NativeInstance) this.c;
                if (!mv9Var.w && mv9Var.P == nativeInstance) {
                    ue4.b("[LivePlayer] broadcast asks to rejoin");
                    mv9Var.Z = true;
                    mv9Var.P.resetGroupInstance(true, false);
                    return;
                }
                return;
            case 12:
                mv9 mv9Var2 = (mv9) this.b;
                mv9Var2.a0 = (String) this.c;
                mv9Var2.N();
                return;
            case 13:
                ArrayList arrayList4 = (ArrayList) this.c;
                mv9 mv9Var3 = ((lv9) this.b).a;
                if (!mv9Var3.w) {
                    if (arrayList4.isEmpty()) {
                        mv9Var3.C(true);
                        return;
                    } else if (mv9Var3.y == null) {
                        TLRPC.TL_groupCallParticipant tL_groupCallParticipant = new TLRPC.TL_groupCallParticipant();
                        mv9Var3.y = tL_groupCallParticipant;
                        tL_groupCallParticipant.peer = yg7.s1(mv9Var3.e).y1(mv9Var3.b);
                        mv9Var3.y.video = new TLRPC.TL_groupCallParticipantVideo();
                        TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup = new TLRPC.TL_groupCallParticipantVideoSourceGroup();
                        tL_groupCallParticipantVideoSourceGroup.semantics = "SIM";
                        int size2 = arrayList4.size();
                        while (i4 < size2) {
                            Object obj3 = arrayList4.get(i4);
                            i4++;
                            tL_groupCallParticipantVideoSourceGroup.sources.add(Integer.valueOf(((TL_phone.TL_groupCallStreamChannel) obj3).channel));
                        }
                        mv9Var3.y.video.source_groups.add(tL_groupCallParticipantVideoSourceGroup);
                        TLRPC.GroupCallParticipant groupCallParticipant = mv9Var3.y;
                        groupCallParticipant.video.endpoint = "unified";
                        groupCallParticipant.videoEndpoint = "unified";
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 14:
                tv9 tv9Var = (tv9) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (!tv9Var.w && tv9Var.P) {
                    ue4.b("[LivePlayer] rejoin failed: " + tL_error2.text);
                    tv9Var.K();
                    return;
                }
                return;
            case 15:
                ArrayList arrayList5 = (ArrayList) this.c;
                tv9 tv9Var2 = ((rv9) this.b).a;
                if (!tv9Var2.w) {
                    if (arrayList5.isEmpty()) {
                        tv9Var2.C(true);
                        return;
                    }
                    tv9Var2.C(false);
                    if (tv9Var2.y == null) {
                        TLRPC.TL_groupCallParticipant tL_groupCallParticipant2 = new TLRPC.TL_groupCallParticipant();
                        tv9Var2.y = tL_groupCallParticipant2;
                        tL_groupCallParticipant2.peer = yg7.s1(tv9Var2.e).y1(tv9Var2.b);
                        tv9Var2.y.video = new TLRPC.TL_groupCallParticipantVideo();
                        TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup2 = new TLRPC.TL_groupCallParticipantVideoSourceGroup();
                        tL_groupCallParticipantVideoSourceGroup2.semantics = "SIM";
                        int size3 = arrayList5.size();
                        while (i3 < size3) {
                            Object obj4 = arrayList5.get(i3);
                            i3++;
                            tL_groupCallParticipantVideoSourceGroup2.sources.add(Integer.valueOf(((TL_phone.TL_groupCallStreamChannel) obj4).channel));
                        }
                        tv9Var2.y.video.source_groups.add(tL_groupCallParticipantVideoSourceGroup2);
                        TLRPC.GroupCallParticipant groupCallParticipant2 = tv9Var2.y;
                        groupCallParticipant2.video.endpoint = "unified";
                        groupCallParticipant2.videoEndpoint = "unified";
                        return;
                    }
                    return;
                }
                return;
            case 16:
                wy9 wy9Var = (wy9) this.b;
                try {
                    SQLitePreparedStatement executeFast = ((oj7) this.c).b.executeFast("DELETE FROM saved_dialogs WHERE forumChatId = ?");
                    executeFast.requery();
                    executeFast.bindLong(1, 0L);
                    executeFast.step();
                    executeFast.dispose();
                } catch (Exception e2) {
                    ue4.g(e2, true);
                }
                ol.d3(new uy9(wy9Var, (byte) 0));
                return;
            case 17:
                u0a u0aVar = (u0a) this.b;
                String str3 = (String) this.c;
                u0aVar.J = str3;
                if (u0aVar.r) {
                    u0aVar.f.g(str3, true, false, u0aVar.s, u0aVar.w, u0aVar.y, u0aVar.x, -1, 1);
                }
                int i11 = xgc.t0;
                ArrayList arrayList6 = new ArrayList(ix2.r(i11).f0);
                u0aVar.E = true;
                int i12 = u0aVar.G;
                u0aVar.G = i12 + 1;
                u0aVar.F = i12;
                u0aVar.f();
                Utilities.g.c(new f01(u0aVar, str3, i12, arrayList6, i11, (byte) 8));
                return;
            case 18:
                ArrayList arrayList7 = (ArrayList) this.c;
                int i13 = ((b1a) this.b).m;
                try {
                    oj7.a0(i13).b.beginTransaction();
                    SQLitePreparedStatement executeFast2 = oj7.a0(i13).b.executeFast("REPLACE INTO hashtag_recent_v2 VALUES(?, ?)");
                    while (true) {
                        if (i2 < arrayList7.size() && i2 != 100) {
                            z0a z0aVar = (z0a) arrayList7.get(i2);
                            executeFast2.requery();
                            executeFast2.bindString(1, z0aVar.a);
                            executeFast2.bindInteger(2, z0aVar.b);
                            executeFast2.step();
                            i2++;
                        }
                    }
                    executeFast2.dispose();
                    if (arrayList7.size() > 100) {
                        SQLitePreparedStatement executeFast3 = oj7.a0(i13).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE id = ?");
                        for (i = 100; i < arrayList7.size(); i++) {
                            executeFast3.requery();
                            executeFast3.bindString(1, ((z0a) arrayList7.get(i)).a);
                            executeFast3.step();
                        }
                        executeFast3.dispose();
                    }
                    oj7.a0(i13).b.commitTransaction();
                    return;
                } catch (Exception e3) {
                    ue4.g(e3, true);
                    return;
                }
            case 19:
                r2a r2aVar = (r2a) this.b;
                TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) this.c;
                ArrayList arrayList8 = r2aVar.L;
                if (!arrayList8.isEmpty() && (indexOf = arrayList8.indexOf(tL_sponsoredPeer)) >= 0 && (K = r2aVar.K()) < r2aVar.b()) {
                    arrayList8.remove(indexOf);
                    r2aVar.s(K + 1 + indexOf);
                    int size4 = r2aVar.k0.e.size();
                    int size5 = arrayList8.size();
                    if (r2aVar.H0) {
                        size4 = Math.min(3, size4);
                    }
                    if (size5 + size4 <= 0) {
                        r2aVar.s(K);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                ((r2a) this.b).S();
                b41.b0((rl3) this.c).c(of6.M0(2131754481, null)).j();
                return;
            case 21:
                g3a g3aVar = (g3a) this.b;
                TLRPC.Message message = (TLRPC.Message) this.c;
                message.send_state = 2;
                g3aVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                g3aVar.getSendMessagesHelper().c0(message.id);
                g3aVar.getSendMessagesHelper().h0(message.id, false);
                return;
            case 22:
                ((SecretMediaViewer) this.b).L = false;
                ((hi8) this.c).a.v0(false, true);
                return;
            case 23:
                ((SecretMediaViewer) ((sp4) this.b).c).i((File) this.c);
                return;
            case 24:
                ((c4a) this.b).sendAccessibilityEvent((View) this.c, 4);
                return;
            case 25:
                x6a x6aVar = (x6a) this.b;
                x6aVar.v(null, false, false);
                ((e) this.c).presentFragment(new StickersActivity(5, x6aVar.M0));
                m6a m6aVar = x6aVar.V1;
                if (m6aVar != null) {
                    m6aVar.run();
                    return;
                }
                return;
            case 26:
                b7a b7aVar = (b7a) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                ArrayList arrayList9 = b7aVar.T1;
                b7aVar.l2 = false;
                b7aVar.k2 = false;
                if (tLObject2 instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                    yg7.s1(b7aVar.a).i4(messages_messages.users, false);
                    yg7.s1(b7aVar.a).b4(messages_messages.chats, false);
                    ArrayList<TLRPC.Message> arrayList10 = messages_messages.messages;
                    int size6 = arrayList10.size();
                    int i14 = 0;
                    while (i14 < size6) {
                        TLRPC.Message message2 = arrayList10.get(i14);
                        i14++;
                        arrayList9.add(new s87(b7aVar.a, message2, false, true));
                    }
                    if ((messages_messages instanceof TLRPC.TL_messages_messagesSlice) && arrayList9.size() < messages_messages.count) {
                        z = true;
                    }
                    b7aVar.j2 = z;
                    b7aVar.i2 = messages_messages.next_rate;
                } else {
                    b7aVar.j2 = false;
                    b7aVar.i2 = 0;
                }
                b7aVar.f2.O(true);
                return;
            case 27:
                b7a b7aVar2 = (b7a) this.b;
                b7aVar2.A2 = false;
                b7aVar2.S1.addAll((ArrayList) this.c);
                b7aVar2.f2.O(true);
                return;
            case 28:
                w8a w8aVar = (w8a) this.b;
                w8aVar.f = null;
                j9a j9aVar = w8aVar.h;
                j9aVar.R = false;
                j9aVar.P.c = ((String) this.c).toLowerCase();
                j9aVar.e();
                return;
            default:
                TLRPC.TL_updateShortSentMessage tL_updateShortSentMessage = (TLRPC.TL_updateShortSentMessage) this.c;
                ((cda) this.b).getMessagesController().V3(tL_updateShortSentMessage.pts, tL_updateShortSentMessage.date, tL_updateShortSentMessage.pts_count);
                return;
        }
    }
}

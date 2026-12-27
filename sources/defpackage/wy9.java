package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.s;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.StickersActivity;
public final class wy9 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public wy9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        TLRPC.Document document;
        TLRPC.PhotoSize y;
        TLRPC.Photo photo;
        TLRPC.Document document2;
        TLRPC.Document document3;
        int i;
        int indexOf;
        int K;
        View view = null;
        int i2 = 0;
        switch (this.a) {
            case 0:
                ((uz9) this.b).g2((String) this.c);
                return;
            case 1:
                uz9 uz9Var = (uz9) this.b;
                fy9 fy9Var = (fy9) this.c;
                long j = fy9Var.a;
                int i3 = fy9Var.d;
                int i4 = fy9Var.c;
                ArrayList arrayList = uz9Var.w3;
                int i5 = 0;
                while (true) {
                    if (i5 < arrayList.size()) {
                        if (((jn0) arrayList.get(i5)).a != j) {
                            i5++;
                        }
                    } else {
                        i5 = -1;
                    }
                }
                if (i5 >= 0) {
                    View m = uz9Var.i3.m(i5);
                    if (m instanceof p3a) {
                        p3a p3aVar = (p3a) m;
                        p3aVar.A();
                        ix9 editText = p3aVar.getEditText();
                        int length = editText.length();
                        editText.setSelection(Math.max(0, Math.min(i4, length)), Math.max(0, Math.min(i3, length)));
                        return;
                    } else if (m instanceof c3a) {
                        c3a c3aVar = (c3a) m;
                        ix9 m2 = c3aVar.m(fy9Var.b);
                        if (m2 == null) {
                            m2 = c3aVar.m(0);
                        }
                        if (m2 != null) {
                            m2.P();
                            int length2 = m2.length();
                            m2.setSelection(Math.max(0, Math.min(i4, length2)), Math.max(0, Math.min(i3, length2)));
                            return;
                        }
                        return;
                    } else if (m instanceof pw9) {
                        ix9 captionEditText = ((pw9) m).getCaptionEditText();
                        captionEditText.P();
                        int length3 = captionEditText.length();
                        captionEditText.setSelection(Math.max(0, Math.min(i4, length3)), Math.max(0, Math.min(i3, length3)));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 2:
                lz9 lz9Var = (lz9) this.b;
                jn0 jn0Var = (jn0) this.c;
                if (jn0Var != null) {
                    view = lz9Var.e.L1(jn0Var);
                }
                if (view instanceof p3a) {
                    p3a p3aVar2 = (p3a) view;
                    p3aVar2.A();
                    p3aVar2.getEditText().setSelection(p3aVar2.getEditText().length());
                    return;
                }
                return;
            case 3:
                x0a x0aVar = (x0a) this.b;
                TLObject tLObject = (TLObject) this.c;
                boolean z = x0aVar.e;
                boolean z2 = x0aVar.d;
                w0a w0aVar = x0aVar.s;
                if (!x0aVar.x) {
                    x0aVar.H = 0;
                    if (!x0aVar.c && !z2 && !z) {
                        if ((tLObject instanceof TLRPC.TL_messageMediaPhoto) && (photo = ((TLRPC.TL_messageMediaPhoto) tLObject).photo) != null) {
                            x0aVar.y = true;
                            x0aVar.e();
                            w0aVar.c(photo);
                            return;
                        }
                    } else if ((tLObject instanceof TLRPC.TL_messageMediaDocument) && (document = ((TLRPC.TL_messageMediaDocument) tLObject).document) != null) {
                        if (z) {
                            int i6 = x0aVar.a;
                            if (document.id != 0 && document.access_hash != 0) {
                                x0aVar.y = true;
                                x0aVar.e();
                                if (!TextUtils.isEmpty(x0aVar.J) && vh7.i3(document) && (y = hk4.y(document.thumbs, 320, false, null, false)) != null) {
                                    hk4.I(i6).h0(x0aVar.J, y);
                                    File file = new File(x0aVar.J);
                                    hk4.I(i6);
                                    an.F(file, hk4.M(y, null, true, true));
                                }
                                w0aVar.e(document);
                                return;
                            }
                            x0aVar.y = true;
                            x0aVar.e();
                            w0aVar.a();
                            return;
                        } else if (z2) {
                            x0aVar.y = true;
                            x0aVar.e();
                            w0aVar.f(document);
                            return;
                        } else {
                            x0aVar.y = true;
                            x0aVar.e();
                            w0aVar.d(document);
                            return;
                        }
                    }
                    x0aVar.y = true;
                    x0aVar.e();
                    w0aVar.a();
                    return;
                }
                return;
            case 4:
                x0a x0aVar2 = (x0a) this.b;
                String str = (String) this.c;
                if (!x0aVar2.x && !x0aVar2.y) {
                    x0aVar2.a(str);
                    return;
                }
                return;
            case 5:
                f3a m3 = ((c3a) this.b).w.m((TL_iv.pageTableCell) this.c);
                if (m3 != null) {
                    ix9 ix9Var = m3.a;
                    ix9Var.P();
                    ix9Var.setSelection(ix9Var.length());
                    return;
                }
                return;
            case 6:
                c4a c4aVar = (c4a) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                if (tLObject2 != null) {
                    if (tLObject2 instanceof qhc) {
                        c4aVar.f(true);
                    } else if (tLObject2 instanceof phc) {
                        phc phcVar = (phc) tLObject2;
                        ArrayList<TLRPC.Document> arrayList2 = phcVar.ringtones;
                        ArrayList arrayList3 = c4aVar.e;
                        if (!c4aVar.f) {
                            c4aVar.f(false);
                            c4aVar.f = true;
                        }
                        HashMap hashMap = new HashMap();
                        int size = arrayList3.size();
                        int i7 = 0;
                        while (i7 < size) {
                            Object obj = arrayList3.get(i7);
                            i7++;
                            b4a b4aVar = (b4a) obj;
                            if (b4aVar.b != null && (document2 = b4aVar.a) != null) {
                                hashMap.put(Long.valueOf(document2.id), b4aVar.b);
                            }
                        }
                        arrayList3.clear();
                        SharedPreferences d = c4aVar.d();
                        d.edit().clear().apply();
                        SharedPreferences.Editor edit = d.edit();
                        edit.putInt("count", arrayList2.size());
                        for (int i8 = 0; i8 < arrayList2.size(); i8++) {
                            TLRPC.Document document4 = arrayList2.get(i8);
                            String str2 = (String) hashMap.get(Long.valueOf(document4.id));
                            SerializedData serializedData = new SerializedData(document4.getObjectSize());
                            document4.serializeToStream(serializedData);
                            edit.putString("tone_document" + i8, Utilities.f(serializedData.toByteArray()));
                            if (str2 != null) {
                                edit.putString("tone_local_path" + i8, str2);
                            }
                            ?? obj2 = new Object();
                            obj2.a = document4;
                            obj2.b = str2;
                            int i9 = c4aVar.d;
                            c4aVar.d = i9 + 1;
                            obj2.c = i9;
                            arrayList3.add(obj2);
                        }
                        edit.apply();
                        e38.f(c4aVar.c).k(317, new Object[0]);
                        SharedPreferences.Editor edit2 = c4aVar.d().edit();
                        long j2 = phcVar.hash;
                        c4a.g = j2;
                        SharedPreferences.Editor putLong = edit2.putLong("hash", j2);
                        long currentTimeMillis = System.currentTimeMillis();
                        c4a.h = currentTimeMillis;
                        putLong.putLong("lastReload", currentTimeMillis).apply();
                    }
                    c4aVar.b();
                    return;
                }
                return;
            case 7:
                c4a c4aVar2 = (c4a) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                while (i2 < arrayList4.size()) {
                    b4a b4aVar2 = (b4a) arrayList4.get(i2);
                    if (b4aVar2 != null && ((TextUtils.isEmpty(b4aVar2.b) || !new File(b4aVar2.b).exists()) && (document3 = b4aVar2.a) != null)) {
                        hk4.I(c4aVar2.c);
                        File L = hk4.L(document3);
                        if (L == null || !L.exists()) {
                            an.h3(new wy9(c4aVar2, document3, (byte) 8));
                        }
                    }
                    i2++;
                }
                return;
            case 8:
                TLRPC.Document document5 = (TLRPC.Document) this.c;
                hk4.I(((c4a) this.b).c).a0(document5, document5, 0, 0);
                return;
            case 9:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                int i10 = ((d4a) this.b).a;
                if (tL_error.text.equals("RINGTONE_DURATION_TOO_LONG")) {
                    e38.e().k(302, 4, qo6.a0("TooLongError", null, 2131743489, new Object[0]), qo6.a0("ErrorRingtoneDurationTooLong", null, 2131751027, Integer.valueOf(kq7.w1(i10).r4.j1.f())));
                    return;
                } else if (tL_error.text.equals("RINGTONE_SIZE_TOO_BIG")) {
                    e38.e().k(302, 4, qo6.a0("TooLargeError", null, 2131743490, new Object[0]), qo6.a0("ErrorRingtoneSizeTooBig", null, 2131751025, Integer.valueOf(kq7.w1(i10).r4.i1.f() / 1024)));
                    return;
                } else {
                    e38.e().k(302, 4, qo6.a0("InvalidFormatError", null, 2131748823, new Object[0]), qo6.M0(2131751026, null));
                    return;
                }
            case 10:
                w4a w4aVar = (w4a) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                w4aVar.f();
                y4a y4aVar = w4aVar.w;
                if (y4aVar != null) {
                    long r = y4aVar.r();
                    m5a m5aVar = w4aVar.v;
                    if (m5aVar != null && r != Long.MAX_VALUE) {
                        m5aVar.A = Math.max(0L, r) * 1000;
                        Handler handler = m5aVar.E;
                        if (handler != null) {
                            handler.removeCallbacks(m5aVar.d1);
                        }
                    }
                }
                w4aVar.m(w4aVar.P());
                y4a y4aVar2 = w4aVar.w;
                if (y4aVar2 != null) {
                    y4aVar2.w();
                    w4aVar.w = null;
                }
                if (w4aVar.A0 > 0) {
                    w4aVar.j.b("release waits for camera open results: pending=" + w4aVar.A0);
                    w4aVar.B0 = handlerThread;
                    return;
                }
                handlerThread.quitSafely();
                return;
            case 11:
                ((w4a) this.b).d0((r6a) this.c);
                return;
            case 12:
                m5a m5aVar2 = (m5a) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                m5aVar2.getClass();
                try {
                    try {
                        m5aVar2.p();
                        m5aVar2.W0 = true;
                    } catch (RuntimeException e) {
                        m5aVar2.c1 = e;
                        m5aVar2.v();
                    }
                    return;
                } finally {
                    countDownLatch.countDown();
                }
            case 13:
                ve1 ve1Var = (ve1) this.b;
                k7a k7aVar = (k7a) this.c;
                c6a c6aVar = ve1Var.a;
                if (k7aVar.getWidth() <= 0) {
                    c6aVar.animate().scaleX(0.0f).scaleY(1.0f).withEndAction(new ay9(ve1Var, (byte) 10)).start();
                    return;
                }
                float width = k7aVar.getWidth() / c6aVar.getWidth();
                ValueAnimator valueAnimator = ve1Var.x;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ve1Var.x = ValueAnimator.ofFloat(0.0f, 1.0f);
                ve1Var.x.addUpdateListener(new tn(ve1Var, c6aVar.getScaleX(), width, ((k7aVar.getWidth() / 2.0f) + k7aVar.getX()) - ((c6aVar.getWidth() / 2.0f) + c6aVar.getX()), ((k7aVar.getHeight() / 2.0f) + k7aVar.getY()) - ((c6aVar.getHeight() / 2.0f) + c6aVar.getY()), (byte) 4));
                ve1Var.x.addListener(new ah8((Object) ve1Var, (Object) k7aVar, (byte) 14));
                ve1Var.x.setDuration(320L);
                ve1Var.x.setInterpolator(d93.h);
                ve1Var.w = k7aVar;
                ve1Var.x.start();
                return;
            case 14:
                r6a r6aVar = (r6a) this.c;
                y6a y6aVar = (y6a) ((qs8) this.b).b;
                y6aVar.Z++;
                y6aVar.D = true;
                y6aVar.o.b("camera switch started: target=" + r6aVar);
                s sVar = (s) y6aVar.d.b;
                sVar.x0 = sVar.x0 + 1;
                ValueAnimator valueAnimator2 = sVar.j0;
                if (valueAnimator2 != null) {
                    valueAnimator2.removeAllListeners();
                    sVar.j0.cancel();
                    sVar.j0 = null;
                }
                sVar.s0 = true;
                sVar.t0 = false;
                sVar.u0 = false;
                sVar.v0 = false;
                sVar.w0 = SystemClock.elapsedRealtime();
                int i11 = sVar.x0;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                sVar.j0 = ofFloat;
                ofFloat.setDuration(580L);
                sVar.j0.addListener(new dp(sVar, i11, (byte) 4));
                sVar.j0.start();
                mk4.b("RoundVideo camera flip started: facing=" + r6aVar + ", minimumDurationMs=580");
                sVar.a0();
                y6aVar.v();
                return;
            case 15:
                x7a x7aVar = (x7a) this.b;
                NativeInstance nativeInstance = (NativeInstance) this.c;
                if (!x7aVar.w && x7aVar.S == nativeInstance) {
                    mk4.b("[LivePlayer] broadcast asks to rejoin");
                    x7aVar.c0 = true;
                    x7aVar.S.resetGroupInstance(true, false);
                    return;
                }
                return;
            case 16:
                x7a x7aVar2 = (x7a) this.b;
                x7aVar2.d0 = (String) this.c;
                x7aVar2.N();
                return;
            case 17:
                ArrayList arrayList5 = (ArrayList) this.c;
                x7a x7aVar3 = ((w7a) this.b).a;
                if (!x7aVar3.w) {
                    if (arrayList5.isEmpty()) {
                        x7aVar3.C(true);
                        return;
                    } else if (x7aVar3.y == null) {
                        TLRPC.TL_groupCallParticipant tL_groupCallParticipant = new TLRPC.TL_groupCallParticipant();
                        x7aVar3.y = tL_groupCallParticipant;
                        tL_groupCallParticipant.peer = kq7.w1(x7aVar3.e).C1(x7aVar3.b);
                        x7aVar3.y.video = new TLRPC.TL_groupCallParticipantVideo();
                        l3c l3cVar = new l3c();
                        l3cVar.semantics = "SIM";
                        int size2 = arrayList5.size();
                        while (i2 < size2) {
                            Object obj3 = arrayList5.get(i2);
                            i2++;
                            l3cVar.sources.add(Integer.valueOf(((m3c) obj3).channel));
                        }
                        x7aVar3.y.video.source_groups.add(l3cVar);
                        TLRPC.GroupCallParticipant groupCallParticipant = x7aVar3.y;
                        groupCallParticipant.video.endpoint = "unified";
                        groupCallParticipant.videoEndpoint = "unified";
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 18:
                e8a e8aVar = (e8a) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (!e8aVar.w && e8aVar.S) {
                    mk4.b("[LivePlayer] rejoin failed: " + tL_error2.text);
                    e8aVar.K();
                    return;
                }
                return;
            case 19:
                ArrayList arrayList6 = (ArrayList) this.c;
                e8a e8aVar2 = ((c8a) this.b).a;
                if (!e8aVar2.w) {
                    if (arrayList6.isEmpty()) {
                        e8aVar2.C(true);
                        return;
                    }
                    e8aVar2.C(false);
                    if (e8aVar2.y == null) {
                        TLRPC.TL_groupCallParticipant tL_groupCallParticipant2 = new TLRPC.TL_groupCallParticipant();
                        e8aVar2.y = tL_groupCallParticipant2;
                        tL_groupCallParticipant2.peer = kq7.w1(e8aVar2.e).C1(e8aVar2.b);
                        e8aVar2.y.video = new TLRPC.TL_groupCallParticipantVideo();
                        l3c l3cVar2 = new l3c();
                        l3cVar2.semantics = "SIM";
                        int size3 = arrayList6.size();
                        while (i2 < size3) {
                            Object obj4 = arrayList6.get(i2);
                            i2++;
                            l3cVar2.sources.add(Integer.valueOf(((m3c) obj4).channel));
                        }
                        e8aVar2.y.video.source_groups.add(l3cVar2);
                        TLRPC.GroupCallParticipant groupCallParticipant2 = e8aVar2.y;
                        groupCallParticipant2.video.endpoint = "unified";
                        groupCallParticipant2.videoEndpoint = "unified";
                        return;
                    }
                    return;
                }
                return;
            case 20:
                iba ibaVar = (iba) this.b;
                try {
                    SQLitePreparedStatement executeFast = ((at7) this.c).b.executeFast("DELETE FROM saved_dialogs WHERE forumChatId = ?");
                    executeFast.requery();
                    executeFast.bindLong(1, 0L);
                    executeFast.step();
                    executeFast.dispose();
                } catch (Exception e2) {
                    mk4.g(e2, true);
                }
                an.h3(new gba(ibaVar, (byte) 0));
                return;
            case 21:
                hda hdaVar = (hda) this.b;
                String str3 = (String) this.c;
                hdaVar.M = str3;
                if (hdaVar.r) {
                    hdaVar.f.g(str3, true, false, hdaVar.s, hdaVar.w, hdaVar.y, hdaVar.x, -1, 1);
                }
                int i12 = mfe.w0;
                ArrayList arrayList7 = new ArrayList(b03.r(i12).i0);
                hdaVar.H = true;
                int i13 = hdaVar.J;
                hdaVar.J = i13 + 1;
                hdaVar.I = i13;
                hdaVar.f();
                Utilities.g.b(new a21(hdaVar, str3, i13, arrayList7, i12, (byte) 8));
                return;
            case 22:
                ArrayList arrayList8 = (ArrayList) this.c;
                int i14 = ((oda) this.b).m;
                try {
                    at7.b0(i14).b.beginTransaction();
                    SQLitePreparedStatement executeFast2 = at7.b0(i14).b.executeFast("REPLACE INTO hashtag_recent_v2 VALUES(?, ?)");
                    while (true) {
                        if (i2 < arrayList8.size() && i2 != 100) {
                            mda mdaVar = (mda) arrayList8.get(i2);
                            executeFast2.requery();
                            executeFast2.bindString(1, mdaVar.a);
                            executeFast2.bindInteger(2, mdaVar.b);
                            executeFast2.step();
                            i2++;
                        }
                    }
                    executeFast2.dispose();
                    if (arrayList8.size() > 100) {
                        SQLitePreparedStatement executeFast3 = at7.b0(i14).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE id = ?");
                        for (i = 100; i < arrayList8.size(); i++) {
                            executeFast3.requery();
                            executeFast3.bindString(1, ((mda) arrayList8.get(i)).a);
                            executeFast3.step();
                        }
                        executeFast3.dispose();
                    }
                    at7.b0(i14).b.commitTransaction();
                    return;
                } catch (Exception e3) {
                    mk4.g(e3, true);
                    return;
                }
            case 23:
                dfa dfaVar = (dfa) this.b;
                TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) this.c;
                ArrayList arrayList9 = dfaVar.O;
                if (!arrayList9.isEmpty() && (indexOf = arrayList9.indexOf(tL_sponsoredPeer)) >= 0 && (K = dfaVar.K()) < dfaVar.b()) {
                    arrayList9.remove(indexOf);
                    dfaVar.s(K + 1 + indexOf);
                    int size4 = dfaVar.n0.e.size();
                    int size5 = arrayList9.size();
                    if (dfaVar.K0) {
                        size4 = Math.min(3, size4);
                    }
                    if (size5 + size4 <= 0) {
                        dfaVar.s(K);
                        return;
                    }
                    return;
                }
                return;
            case 24:
                ((dfa) this.b).S();
                x51.b0((zp3) this.c).c(qo6.M0(2131754481, null)).j();
                return;
            case 25:
                tfa tfaVar = (tfa) this.b;
                TLRPC.Message message = (TLRPC.Message) this.c;
                message.send_state = 2;
                tfaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                tfaVar.getSendMessagesHelper().c0(message.id);
                tfaVar.getSendMessagesHelper().h0(message.id, false);
                return;
            case 26:
                ((SecretMediaViewer) this.b).O = false;
                ((zt8) this.c).a.u0(false, true);
                return;
            case 27:
                ((SecretMediaViewer) ((us4) this.b).c).i((File) this.c);
                return;
            case 28:
                ((tga) this.b).sendAccessibilityEvent((View) this.c, 4);
                return;
            default:
                pja pjaVar = (pja) this.b;
                pjaVar.u(null, false, false);
                ((e) this.c).presentFragment(new StickersActivity(5, pjaVar.P0));
                fja fjaVar = pjaVar.Y1;
                if (fjaVar != null) {
                    fjaVar.run();
                    return;
                }
                return;
        }
    }
}

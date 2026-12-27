package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.service.media.MediaBrowserService;
import android.util.SparseArray;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.video.VideoAds;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Cells.f;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.Dictation.DictationAsr;
import org.webrtc.VideoFileRenderer;
import org.webrtc.VideoFrame;
public final class yob implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public yob(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        vh7 vh7Var;
        int i1;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Photo photo;
        boolean contains;
        int i;
        TLRPC.Message message;
        int i2;
        gx1 gx1Var = null;
        gx1Var = null;
        gx1Var = null;
        r6 = false;
        boolean z = false;
        switch (this.a) {
            case 0:
                zob zobVar = (zob) this.b;
                TLObject tLObject = (TLObject) this.c;
                Runnable runnable = (Runnable) this.d;
                cpb cpbVar = zobVar.q;
                ArrayList arrayList = zobVar.G;
                ArrayList arrayList2 = zobVar.i;
                ArrayList arrayList3 = zobVar.H;
                zobVar.F = 0;
                zobVar.C = false;
                zobVar.D = true;
                zobVar.r = true;
                ArrayList arrayList4 = new ArrayList();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList5 = ((Vector) tLObject).objects;
                    int size = arrayList5.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList5.get(i3);
                        i3++;
                        arrayList4.add((q1c) obj);
                    }
                } else if (tLObject instanceof mic) {
                    mic micVar = (mic) tLObject;
                    arrayList.clear();
                    arrayList.addAll(micVar.lang_codes);
                    arrayList4.addAll(micVar.media);
                } else {
                    return;
                }
                ArrayList arrayList6 = new ArrayList(arrayList2);
                arrayList2.clear();
                arrayList3.clear();
                int size2 = arrayList4.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList4.get(i4);
                    i4++;
                    q1c q1cVar = (q1c) obj2;
                    vh7 vh7Var2 = new vh7(zobVar.c, new xob(zobVar, zobVar.d, q1cVar));
                    int i5 = 0;
                    while (true) {
                        if (i5 < arrayList6.size()) {
                            if (kq7.t0(((vh7) arrayList6.get(i5)).l.media, q1cVar.media)) {
                                vh7Var = (vh7) arrayList6.get(i5);
                            } else {
                                i5++;
                            }
                        } else {
                            vh7Var = null;
                        }
                    }
                    TL_stories.StoryItem storyItem2 = vh7Var2.l;
                    TLRPC.Message message2 = vh7Var2.k;
                    if (vh7Var == null) {
                        i1 = zobVar.I;
                        zobVar.I = i1 + 1;
                    } else {
                        i1 = vh7Var.i1();
                    }
                    message2.id = i1;
                    storyItem2.id = i1;
                    vh7Var2.j = zobVar;
                    vh7Var2.s0(false);
                    if (arrayList3.isEmpty()) {
                        arrayList3.add(new ArrayList());
                    }
                    ((ArrayList) arrayList3.get(0)).add(Integer.valueOf(vh7Var2.i1()));
                    arrayList2.add(vh7Var2);
                }
                an.r(cpbVar);
                an.h3(cpbVar);
                if (runnable != null) {
                    an.h3(runnable);
                    return;
                }
                return;
            case 1:
                xob xobVar = (xob) this.c;
                vo7 vo7Var = (vo7) this.d;
                ArrayList arrayList7 = ((zob) this.b).i;
                for (int i6 = 0; i6 < arrayList7.size(); i6++) {
                    vh7 vh7Var3 = (vh7) arrayList7.get(i6);
                    if (vh7Var3 != null && (storyItem = vh7Var3.l) != null && (messageMedia = storyItem.media) != null) {
                        TLRPC.MessageMedia messageMedia2 = xobVar.media;
                        TLRPC.Document document = messageMedia2.document;
                        if (document != null) {
                            TLRPC.Document document2 = messageMedia.document;
                            if (document2 == null) {
                                continue;
                            } else if (document2.id == document.id) {
                                vo7Var.a((xob) storyItem);
                                return;
                            }
                        }
                        TLRPC.Photo photo2 = messageMedia2.photo;
                        if (photo2 != null && (photo = messageMedia.photo) != null && photo.id == photo2.id) {
                            vo7Var.a((xob) storyItem);
                            return;
                        }
                    }
                }
                vo7Var.a(null);
                return;
            case 2:
                jrb jrbVar = (jrb) this.b;
                ys3 ys3Var = (ys3) this.c;
                long[] jArr = (long[]) this.d;
                if (jrbVar.E != null && jrbVar.J != null) {
                    if (DictationAsr.O(ys3Var)) {
                        DictationAsr.h0(jArr);
                        jrbVar.E.n(jArr[0], jArr[1], true);
                        return;
                    } else if (DictationAsr.N(ys3Var)) {
                        jrbVar.v();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 3:
                String[] strArr = (String[]) this.b;
                int[][] iArr = (int[][]) this.c;
                nbb nbbVar = (nbb) this.d;
                for (int i7 = 0; i7 < strArr.length; i7++) {
                    String str = strArr[i7];
                    if (str != null) {
                        AnimatedFileNative.d(str, iArr[i7], 0L);
                    }
                }
                an.h3(nbbVar);
                return;
            case 4:
                AnimatedFileNative.d((String) this.b, ((int[][]) this.c)[0], 0L);
                an.h3((nbb) this.d);
                return;
            case 5:
                ktb ktbVar = (ktb) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                kq7 kq7Var = (kq7) this.d;
                ptb ptbVar = ktbVar.d0;
                ktbVar.w.setLoading(false);
                if (tLObject2 != null) {
                    int i8 = ptb.W1;
                    ArrayList E0 = ptbVar.E0();
                    for (int i9 = 0; i9 < E0.size(); i9++) {
                        TLRPC.User user = (TLRPC.User) E0.get(i9);
                        if (user != null && (contains = ktbVar.c.contains(Long.valueOf(user.id))) != user.close_friend) {
                            user.close_friend = contains;
                            int i10 = user.flags2;
                            if (contains) {
                                i = i10 | 4;
                            } else {
                                i = i10 & (-5);
                            }
                            user.flags2 = i;
                            kq7Var.p4(user, false, false);
                        }
                    }
                }
                ptbVar.B0();
                if (ptbVar.S1) {
                    ptbVar.C0(new ntb(1, ptbVar.a, (ArrayList) null), new tm8(ptbVar, (byte) 1), false);
                    return;
                }
                ptbVar.B0();
                ptbVar.k1.E(0);
                return;
            case 6:
                ((urb) this.c).O0 = (File) this.d;
                hub hubVar = ((lvb) this.b).h1;
                if (hubVar != null) {
                    hubVar.b.j3.O(false);
                    return;
                }
                return;
            case 7:
                lvb lvbVar = (lvb) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                Runnable runnable2 = (Runnable) this.d;
                if (bitmap != null) {
                    try {
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), lvbVar.F0.getMatrix(), true);
                        bitmap.recycle();
                        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 80, (int) (createBitmap.getHeight() / (createBitmap.getWidth() / 80.0f)), true);
                        if (createScaledBitmap != null) {
                            if (createScaledBitmap != createBitmap) {
                                createBitmap.recycle();
                            }
                            Utilities.blurBitmap(createScaledBitmap, 7);
                            FileOutputStream fileOutputStream = new FileOutputStream(new File(a.h(), "cthumb.jpg"));
                            createScaledBitmap.compress(Bitmap.CompressFormat.JPEG, 87, fileOutputStream);
                            createScaledBitmap.recycle();
                            fileOutputStream.close();
                        }
                    } catch (Throwable unused) {
                    }
                }
                an.h3(runnable2);
                return;
            case 8:
                ewb ewbVar = ((vvb) this.b).d;
                ewbVar.r0.D(ewbVar.h, ((fpb) this.c).d, (ArrayList) this.d);
                return;
            case 9:
                ((MediaBrowserService.Result) ((cs6) this.c).b).sendResult(((qnd) this.b).d((String) this.d));
                return;
            case 10:
                ((pnd) this.b).q((String) this.c, (Bundle) this.d);
                return;
            case 11:
                nrd nrdVar = (nrd) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                nrd nrdVar2 = (nrd) this.d;
                if (tLObject3 instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject3;
                    nrdVar.k0 = hk4.t(null, tL_wallPaper.document);
                    e38.f(nrdVar.I).a(nrdVar, 145);
                    e38.f(nrdVar.I).a(nrdVar, 146);
                    hk4.I(nrdVar2.I).a0(tL_wallPaper.document, tL_wallPaper, 1, 1);
                    return;
                }
                nrdVar.r();
                return;
            case 12:
                ((tud) this.b).k0((TLRPC.TL_error) this.c, (hvc) this.d);
                return;
            case 13:
                tud tudVar = (tud) this.b;
                String str2 = (String) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                tudVar.y = 0;
                String str3 = tudVar.H;
                if (str3 != null && str3.equals(str2)) {
                    if (tL_error != null && ("THEME_SLUG_INVALID".equals(tL_error.text) || "THEME_SLUG_OCCUPIED".equals(tL_error.text))) {
                        tudVar.n0(ord.j7, qo6.M0(2131745062, null));
                        return;
                    } else {
                        tudVar.n0(ord.q6, qo6.a0("SetUrlAvailable", null, 2131745064, str2));
                        return;
                    }
                }
                return;
            case 14:
                nrd nrdVar3 = (nrd) this.c;
                nrdVar3.f = !nrdVar3.b((File) this.d, nrdVar3.c);
                an.h3(new rud((f) this.b, nrdVar3, (byte) 1));
                return;
            case 15:
                bxd bxdVar = (bxd) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                SharedPreferences sharedPreferences = (SharedPreferences) this.d;
                ArrayList arrayList8 = bxdVar.d;
                if (tLObject4 instanceof TLRPC.TL_help_timezonesList) {
                    arrayList8.clear();
                    arrayList8.addAll(((TLRPC.TL_help_timezonesList) tLObject4).timezones);
                    SerializedData serializedData = new SerializedData(tLObject4.getObjectSize());
                    tLObject4.serializeToStream(serializedData);
                    sharedPreferences.edit().putString("timezones", Utilities.f(serializedData.toByteArray())).apply();
                    e38.f(bxdVar.a).k(221, new Object[0]);
                }
                bxdVar.c = true;
                bxdVar.b = false;
                return;
            case 16:
                nxd nxdVar = (nxd) this.b;
                rx1 rx1Var = (rx1) this.c;
                vh7 vh7Var4 = nxdVar.K;
                int i11 = ((q9c) this.d).id;
                if (vh7Var4 != null && (message = vh7Var4.k) != null && (message.media instanceof TLRPC.TL_messageMediaToDo)) {
                    vh7.E0(message);
                    ?? obj3 = new Object();
                    obj3.a = vh7Var4;
                    obj3.b = -1;
                    obj3.c = -1;
                    obj3.g = true;
                    obj3.d = i11;
                    obj3.f();
                    gx1Var = obj3;
                }
                rx1Var.tc(vh7Var4, gx1Var);
                nxdVar.b(false);
                return;
            case 17:
                d1e d1eVar = (d1e) this.b;
                ArrayList arrayList9 = d1eVar.h;
                arrayList9.clear();
                ArrayList arrayList10 = d1eVar.f;
                arrayList10.clear();
                arrayList9.addAll((ArrayList) this.c);
                arrayList10.addAll(((jmc) this.d).chats);
                d1eVar.d.f();
                if (d1eVar.a.getMeasuredHeight() > 0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    d1eVar.H = ofFloat;
                    ofFloat.addUpdateListener(new yrb(d1eVar, (byte) 11));
                    d1eVar.H.setDuration(100L);
                    d1eVar.H.start();
                } else {
                    d1eVar.I = 1.0f;
                }
                an.r(d1eVar.M);
                if (d1eVar.J.getVisibility() == 0) {
                    d1eVar.J.animate().alpha(0.0f).setListener(new z0e(d1eVar, (byte) 2)).start();
                    return;
                }
                return;
            case 18:
                u3e u3eVar = (u3e) this.b;
                u3eVar.s.e((ArrayList) this.c, u3eVar.a);
                ((Runnable) this.d).run();
                return;
            case 19:
                q3e q3eVar = (q3e) this.b;
                String str4 = (String) this.d;
                TLObject tLObject5 = (TLObject) this.c;
                ArrayList arrayList11 = q3eVar.j0;
                if (str4.equals(q3eVar.h0)) {
                    int i12 = q3eVar.q0;
                    q3eVar.v0 = false;
                    q3eVar.r0 = false;
                    if (tLObject5 instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject5;
                        for (int i13 = 0; i13 < messages_messages.messages.size(); i13++) {
                            vh7 vh7Var5 = new vh7(u3e.y0(q3eVar.z0), messages_messages.messages.get(i13), false, false);
                            vh7Var5.Y5(str4, true);
                            arrayList11.add(vh7Var5);
                        }
                        q3eVar.N();
                        if (arrayList11.size() < messages_messages.count && !messages_messages.messages.isEmpty()) {
                            z = true;
                        }
                        q3eVar.s0 = z;
                    } else {
                        q3eVar.s0 = false;
                    }
                    if (q3eVar.q0 == 0) {
                        q3eVar.t0.e(q3eVar.r0, true);
                    }
                    q3eVar.u0.b(i12);
                    return;
                }
                return;
            case 20:
                g7e g7eVar = (g7e) this.b;
                qe4 qe4Var = (qe4) this.d;
                kb5 kb5Var = g7eVar.e;
                tq9 g = ((r06) this.c).g();
                ta7 ta7Var = g7eVar.d;
                og3 og3Var = (og3) kb5Var.a;
                re4 re4Var = og3Var.o;
                atg.a(re4Var, g, (String) ta7Var.c, (String) ta7Var.d);
                qs8 qs8Var = og3Var.h;
                re4Var.q = qe4Var;
                qs8Var.a1(re4Var.a(), qe4Var);
                return;
            case 21:
                l9e l9eVar = (l9e) this.b;
                TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) this.c;
                storyItem3.detectedLng = "und";
                l9eVar.getMessagesController().S1().k.h(storyItem3.dialogId, storyItem3);
                l9eVar.O.remove((j9e) this.d);
                return;
            case 22:
                mae maeVar = (mae) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject6 = (TLObject) this.c;
                SparseArray sparseArray = maeVar.f;
                ArrayList arrayList12 = maeVar.e;
                ArrayList arrayList13 = maeVar.n;
                SparseArray sparseArray2 = maeVar.d;
                maeVar.r = false;
                if (tL_error2 == null && (tLObject6 instanceof zlc)) {
                    ArrayList<TLRPC.StickerSetCovered> arrayList14 = ((zlc) tLObject6).sets;
                    if (arrayList14.size() < 40) {
                        maeVar.s = true;
                    }
                    if (!arrayList14.isEmpty()) {
                        if (arrayList13.isEmpty()) {
                            int i14 = maeVar.x;
                            maeVar.x = i14 + 1;
                            sparseArray2.put(i14, -1);
                        }
                        arrayList13.addAll(arrayList14);
                        int size3 = arrayList12.size();
                        for (int i15 = 0; i15 < arrayList14.size(); i15++) {
                            TLRPC.StickerSetCovered stickerSetCovered = arrayList14.get(i15);
                            if (!stickerSetCovered.covers.isEmpty() || stickerSetCovered.cover != null) {
                                arrayList12.add(stickerSetCovered);
                                sparseArray.put(maeVar.x, stickerSetCovered);
                                int i16 = maeVar.x;
                                maeVar.x = i16 + 1;
                                int i17 = size3 + 1;
                                sparseArray2.put(i16, Integer.valueOf(size3));
                                if (!stickerSetCovered.covers.isEmpty()) {
                                    i2 = (int) Math.ceil(stickerSetCovered.covers.size() / maeVar.w);
                                    for (int i18 = 0; i18 < stickerSetCovered.covers.size(); i18++) {
                                        sparseArray2.put(maeVar.x + i18, stickerSetCovered.covers.get(i18));
                                    }
                                } else {
                                    sparseArray2.put(maeVar.x, stickerSetCovered.cover);
                                    i2 = 1;
                                }
                                int i19 = 0;
                                while (true) {
                                    int i20 = maeVar.w * i2;
                                    int i21 = maeVar.x;
                                    if (i19 < i20) {
                                        sparseArray.put(i21 + i19, stickerSetCovered);
                                        i19++;
                                    } else {
                                        maeVar.x = i20 + i21;
                                        size3 = i17;
                                    }
                                }
                            }
                        }
                        maeVar.f();
                        return;
                    }
                    return;
                }
                maeVar.s = true;
                return;
            case 23:
                bhe bheVar = (bhe) this.b;
                ArrayList arrayList15 = (ArrayList) this.c;
                ArrayList arrayList16 = (ArrayList) this.d;
                oda odaVar = bheVar.f;
                if (bheVar.n) {
                    bheVar.h = null;
                    bheVar.d = arrayList15;
                    bheVar.e = arrayList16;
                    odaVar.f(arrayList15, null);
                    if (bheVar.n && !odaVar.e()) {
                        bheVar.w.f.e(false, true);
                    }
                    bheVar.f();
                    return;
                }
                return;
            case 24:
                xk6 xk6Var = (xk6) this.b;
                wta wtaVar = (wta) this.c;
                try {
                    try {
                        wtaVar.n(((nz) this.d).apply(kvg.a(xk6Var)));
                        return;
                    } catch (Throwable th) {
                        wtaVar.m(th);
                        return;
                    }
                } catch (Error e) {
                    e = e;
                    wtaVar.m(e);
                    return;
                } catch (CancellationException unused2) {
                    wtaVar.cancel(false);
                    return;
                } catch (RuntimeException e2) {
                    e = e2;
                    wtaVar.m(e);
                    return;
                } catch (ExecutionException e3) {
                    e = e3;
                    Throwable cause = e.getCause();
                    if (cause != null) {
                        e = cause;
                    }
                    wtaVar.m(e);
                    return;
                }
            case 25:
                wta wtaVar2 = (wta) this.b;
                dt6 dt6Var = (dt6) this.c;
                usa usaVar = (usa) this.d;
                try {
                    if (!(wtaVar2.a instanceof h2)) {
                        dt6Var.run();
                        wtaVar2.l(usaVar);
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    wtaVar2.m(th2);
                    return;
                }
            case 26:
                int[] iArr2 = (int[]) this.b;
                Runnable runnable3 = (Runnable) this.d;
                Pattern pattern = Utilities.a;
                int i22 = iArr2[0] + 1;
                iArr2[0] = i22;
                if (i22 == ((qhe[]) this.c).length) {
                    runnable3.run();
                    return;
                }
                return;
            case 27:
                ((VideoAds) this.b).lambda$show$3((q51) this.c, (TLRPC.TL_sponsoredMessage) this.d);
                return;
            case 28:
                ((VideoAds) this.b).lambda$show$5((q51) this.c, (boolean[]) this.d);
                return;
            default:
                VideoFileRenderer.d((VideoFileRenderer) this.b, (VideoFrame.I420Buffer) this.c, (VideoFrame) this.d);
                return;
        }
    }

    public yob(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}

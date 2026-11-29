package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_ephemeral;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.p;
public final class zc7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public zc7(jaa jaaVar, TLRPC.TL_messages_editMessage tL_messages_editMessage, s67 s67Var, e eVar, boolean z) {
        this.a = (byte) 20;
        this.c = jaaVar;
        this.d = tL_messages_editMessage;
        this.f = s67Var;
        this.e = eVar;
        this.b = z;
    }

    private final void a() {
        TLRPC.FileLocation fileLocation;
        int i;
        int i2;
        TLRPC.VideoSize x;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        bl3 bl3Var = ((lk3) this.c).a;
        int i9 = 0;
        if (tL_error == null) {
            TLRPC.User Y1 = bl3Var.getMessagesController().Y1(Long.valueOf(bl3Var.getUserConfig().e()));
            if (Y1 == null) {
                Y1 = bl3Var.getUserConfig().f();
                if (Y1 != null) {
                    bl3Var.getMessagesController().j4(Y1, false, false);
                } else {
                    return;
                }
            } else {
                bl3Var.getUserConfig().v(Y1);
            }
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
            TLRPC.PhotoSize w = ad4.w(arrayList, 150, false, null, false);
            TLRPC.PhotoSize w2 = ad4.w(arrayList, 800, false, null, false);
            if (tL_photos_photo.photo.video_sizes.isEmpty()) {
                x = null;
            } else {
                x = ad4.x(1000, tL_photos_photo.photo.video_sizes);
            }
            TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
            Y1.photo = tL_userProfilePhoto;
            tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
            if (w != null) {
                tL_userProfilePhoto.photo_small = w.location;
            }
            if (w2 != null) {
                tL_userProfilePhoto.photo_big = w2.location;
            }
            if (w != null && bl3Var.i4 != null) {
                i6 = ((e) bl3Var).currentAccount;
                ad4.G(i6);
                File J = ad4.J(w, null, true, true);
                i7 = ((e) bl3Var).currentAccount;
                ad4.G(i7);
                ad4.J(bl3Var.i4, null, true, true).renameTo(J);
                StringBuilder sb = new StringBuilder();
                sb.append(bl3Var.i4.volume_id);
                sb.append("_");
                String l = mk9.l(sb, bl3Var.i4.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(w.location.volume_id);
                sb2.append("_");
                String l2 = mk9.l(sb2, w.location.local_id, "@50_50");
                dp5 z = dp5.z();
                i8 = ((e) bl3Var).currentAccount;
                z.O(l, l2, ep5.m(i8, 1, Y1));
            }
            if (x != null && str != null) {
                i5 = ((e) bl3Var).currentAccount;
                ad4.G(i5);
                new File(str).renameTo(ad4.J(x, "mp4", true, true));
            } else if (w2 != null && bl3Var.j4 != null) {
                i3 = ((e) bl3Var).currentAccount;
                ad4.G(i3);
                File J2 = ad4.J(w2, null, true, true);
                i4 = ((e) bl3Var).currentAccount;
                ad4.G(i4);
                ad4.J(bl3Var.j4, null, true, true).renameTo(J2);
            }
            bl3Var.getMessagesController().V0(Y1.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Y1);
            i9 = 0;
            bl3Var.getMessagesStorage().n1(arrayList2, null, false, true);
            TLRPC.UserFull Z1 = bl3Var.getMessagesController().Z1(bl3Var.getUserConfig().e());
            if (Z1 != null) {
                Z1.profile_photo = tL_photos_photo.photo;
                bl3Var.getMessagesStorage().l2(Z1, false);
            }
            fileLocation = null;
        } else {
            fileLocation = null;
        }
        bl3Var.i4 = fileLocation;
        bl3Var.j4 = fileLocation;
        op7 notificationCenter = bl3Var.getNotificationCenter();
        Object[] objArr = new Object[1];
        objArr[i9] = Integer.valueOf(ye7.t5);
        notificationCenter.k(2, objArr);
        bl3Var.getNotificationCenter().k(op7.j0, new Object[i9]);
        bl3Var.getUserConfig().u(true);
        i = ((e) bl3Var).currentAccount;
        ye7.t1(i).w4(0L, "USERPIC_SETUP");
        bl3Var.q5();
        v31 v31Var = bl3Var.k4;
        if (v31Var != null) {
            m31 m31Var = (m31) v31Var.e;
            jo joVar = m31Var.d;
            if (this.b) {
                i2 = 2131742392;
            } else {
                i2 = 2131742394;
            }
            joVar.c(nd6.M0(i2, null), true, true);
            m31Var.setProgress(1.0f);
            p21 button = m31Var.getButton();
            button.setScaleX(0.6f);
            button.setScaleY(0.6f);
            button.setAlpha(0.0f);
            button.setVisibility(0);
            um8.t(button.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f), r53.h, 360L);
            v31 v31Var2 = bl3Var.k4;
            v31Var2.j = 5000;
            v31Var2.i(false);
            bl3Var.k4.i(true);
        }
    }

    private final void b() {
        b34 b34Var = (b34) this.c;
        String str = (String) this.d;
        String str2 = (String) this.e;
        TLObject tLObject = (TLObject) this.f;
        b34Var.a.remove(str2);
        t34 t34Var = b34Var.b;
        y24 y24Var = t34Var.k0;
        HashMap hashMap = t34Var.m0;
        boolean z = y24Var.w;
        boolean z2 = this.b;
        if (z && y24Var.x.equals(str)) {
            t34Var.k0.E(str, "", false, true, z2, str2, tLObject);
        } else if (z2 && (!(tLObject instanceof TLRPC.messages_BotResults) || ((TLRPC.messages_BotResults) tLObject).results.isEmpty())) {
            b34Var.a(str, false);
        } else if ((tLObject instanceof TLRPC.messages_BotResults) && !hashMap.containsKey(str2)) {
            hashMap.put(str2, (TLRPC.messages_BotResults) tLObject);
        }
    }

    private final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zc7.c():void");
    }

    private final void d() {
        ((p) this.c).y0(this.b, (String) this.d, (String) this.e, (TL_account.updatePasswordSettings) this.f);
    }

    private final void e() {
        ((p) this.c).x0((TLRPC.TL_error) this.d, this.b, (TLObject) this.e, (String) this.f);
    }

    private final void f() {
        ul9.f((e) this.e, (Context) this.c, (wqb) this.d, (el9) this.f, this.b);
    }

    private final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zc7.g():void");
    }

    private final void h() {
        jaa jaaVar = (jaa) this.c;
        TLObject tLObject = (TLObject) this.e;
        v9a v9aVar = (v9a) this.f;
        jaaVar.h0(((TLRPC.Message) this.d).id, this.b);
        if (tLObject instanceof TLRPC.TL_messages_addPollAnswer) {
            TLRPC.PollAnswer pollAnswer = ((TLRPC.TL_messages_addPollAnswer) tLObject).answer;
            TLRPC.InputMedia inputMedia = pollAnswer.input_media;
            if (inputMedia instanceof TLRPC.TL_inputMediaPhoto) {
                pollAnswer.input_media = v9aVar.t;
            } else if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                pollAnswer.input_media = v9aVar.t;
            }
        } else if (tLObject instanceof TLRPC.TL_messages_sendMedia) {
            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLObject;
            TLRPC.InputMedia inputMedia2 = tL_messages_sendMedia.media;
            if (inputMedia2 instanceof TLRPC.TL_inputMediaPhoto) {
                tL_messages_sendMedia.media = v9aVar.t;
            } else if (inputMedia2 instanceof TLRPC.TL_inputMediaDocument) {
                tL_messages_sendMedia.media = v9aVar.t;
            }
        } else if (tLObject instanceof TL_ephemeral.TL_sendMessage) {
            TLObject tLObject2 = v9aVar.c;
            if (tLObject2 instanceof TLRPC.TL_messages_sendMedia) {
                TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLObject2;
                TLRPC.InputMedia inputMedia3 = tL_messages_sendMedia2.media;
                if (inputMedia3 instanceof TLRPC.TL_inputMediaPhoto) {
                    tL_messages_sendMedia2.media = v9aVar.t;
                } else if (inputMedia3 instanceof TLRPC.TL_inputMediaDocument) {
                    tL_messages_sendMedia2.media = v9aVar.t;
                }
            }
            TL_ephemeral.TL_sendMessage tL_sendMessage = (TL_ephemeral.TL_sendMessage) tLObject;
            TLRPC.InputMedia inputMedia4 = tL_sendMessage.media;
            if (inputMedia4 instanceof TLRPC.TL_inputMediaPhoto) {
                tL_sendMessage.media = v9aVar.t;
            } else if (inputMedia4 instanceof TLRPC.TL_inputMediaDocument) {
                tL_sendMessage.media = v9aVar.t;
            }
        } else if (tLObject instanceof TLRPC.TL_messages_editMessage) {
            TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) tLObject;
            TLRPC.InputMedia inputMedia5 = tL_messages_editMessage.media;
            if (inputMedia5 instanceof TLRPC.TL_inputMediaPhoto) {
                tL_messages_editMessage.media = v9aVar.t;
            } else if (inputMedia5 instanceof TLRPC.TL_inputMediaDocument) {
                tL_messages_editMessage.media = v9aVar.t;
            }
        }
        v9aVar.p = true;
        jaaVar.L(v9aVar, -1);
    }

    private final void i() {
        TLRPC.Message message;
        jaa jaaVar = (jaa) this.c;
        TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.d;
        s67 s67Var = (s67) this.f;
        int sendRequest = jaaVar.getConnectionsManager().sendRequest(tL_messages_editMessage, new mh2(jaaVar, this.b, s67Var, tL_messages_editMessage, (e) this.e, (byte) 4));
        if (s67Var != null && (message = s67Var.k) != null) {
            message.reqId = sendRequest;
        }
    }

    private final void j() {
        int i;
        byte b;
        TLRPC.Document document;
        double d;
        double d2;
        e eVar = (e) this.e;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.c;
        TLRPC.Document document2 = (TLRPC.Document) this.d;
        zv1 zv1Var = (zv1) this.f;
        File w = zab.w(eVar.getCurrentAccount(), "webp");
        int o = rha.o();
        if (o != 0) {
            if (o != 2) {
                i = 2560;
            } else {
                i = 3840;
            }
        } else {
            i = 1280;
        }
        float f = i;
        double d3 = (f * 512.0f) / 512.0f;
        if (((float) Math.floor(d3)) > f) {
            f = (float) Math.floor(d3);
        }
        float f2 = f;
        Bitmap createBitmap = Bitmap.createBitmap(512, 512, Bitmap.Config.ARGB_8888);
        try {
            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(w));
        } catch (Throwable th) {
            fd4.g(th, true);
        }
        createBitmap.recycle();
        ArrayList arrayList = new ArrayList();
        lq6 lq6Var = new lq6(0, w.getAbsolutePath(), 0, false, 0, 0);
        arrayList.add(lq6Var);
        ohc ohcVar = new ohc();
        ohcVar.a = (byte) 0;
        ohcVar.C = tL_messages_stickerSet;
        ad4.G(aec.t0);
        ohcVar.j = ad4.J(document2, null, true, true).getAbsolutePath();
        ohcVar.c = 0.0f;
        ohcVar.d = 0.0f;
        ohcVar.f = 1.0f;
        ohcVar.g = 1.0f;
        int floor = (int) Math.floor(f2 * 0.5d);
        ohcVar.q = floor;
        ohcVar.r = floor;
        ohcVar.v = 2.0f;
        ohcVar.B = document2;
        if (s67.K2(document2, true) || s67.N4(document2)) {
            boolean K2 = s67.K2(document2, true);
            byte b2 = ohcVar.b;
            if (K2) {
                b = 1;
            } else {
                b = 4;
            }
            ohcVar.b = (byte) (b2 | b);
        }
        ArrayList arrayList2 = new ArrayList();
        lq6Var.p = arrayList2;
        arrayList2.add(ohcVar);
        lq6Var.t = 3000L;
        if (s67.K2(document2, true)) {
            ad4.G(aec.t0);
            File J = ad4.J(document2, null, true, true);
            if (J != null) {
                try {
                    RLottieNative a = RLottieNative.a(J.getAbsolutePath(), null, null, null, 0, null);
                    if (a != null) {
                        int[] iArr = a.a;
                        int i2 = iArr[0];
                        int i3 = iArr[1];
                        a.d();
                        d = 1000.0d;
                        d2 = i2 / i3;
                    } else {
                        d = 1000.0d;
                        d2 = 0.0d;
                    }
                    lq6Var.t = (long) (d2 * d);
                } catch (Exception e) {
                    fd4.g(e, true);
                }
            }
        } else if (s67.N4(document2)) {
            lq6Var.t = (long) (s67.H0(document2) * 1000.0d);
        }
        PhotoViewer.r0().T1(eVar.getParentActivity(), null, eVar.getResourceProvider());
        PhotoViewer.r0().o1(arrayList, 0, 11, false, new Object(), zv1Var);
        PhotoViewer r0 = PhotoViewer.r0();
        boolean z = this.b;
        if (z) {
            document = document2;
        } else {
            document = null;
        }
        r0.U(document2, document, true, null);
        xx2 e2 = xx2.e();
        if (!z) {
            tL_messages_stickerSet = null;
        }
        e2.T = tL_messages_stickerSet;
    }

    private final void k() {
        int i;
        seb sebVar = (seb) this.c;
        Bitmap bitmap = (Bitmap) this.d;
        File file = (File) this.e;
        zab zabVar = (zab) this.f;
        try {
            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
            if (this.b) {
                i = 95;
            } else {
                i = 99;
            }
            bitmap.compress(compressFormat, i, new FileOutputStream(file));
        } catch (Exception e) {
            fd4.g(e, true);
        }
        hm.c3(new kza(sebVar, zabVar, file, (byte) 15));
    }

    private final void l() {
        ((rac) this.c).A0((TLObject) this.d, this.b, (String) this.e, (TL_account.passwordInputSettings) this.f);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zc7.run():void");
    }

    public zc7(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
    }

    public zc7(Object obj, Object obj2, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
        this.f = obj4;
    }

    public zc7(Object obj, Object obj2, boolean z, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
        this.f = obj4;
    }

    public zc7(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public zc7(TLRPC.payments_GiveawayInfo payments_giveawayinfo, boolean z, String str, long j, TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway, e eVar) {
        this.a = (byte) 3;
        this.c = payments_giveawayinfo;
        this.b = z;
        this.d = str;
        this.f = tL_messageMediaGiveaway;
        this.e = eVar;
    }

    public zc7(e eVar, Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.e = eVar;
        this.c = obj;
        this.d = obj2;
        this.f = obj3;
        this.b = z;
    }
}

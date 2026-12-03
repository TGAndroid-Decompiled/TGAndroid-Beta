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
public final class ye7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ye7(cda cdaVar, TLRPC.TL_messages_editMessage tL_messages_editMessage, s87 s87Var, e eVar, boolean z) {
        this.a = (byte) 20;
        this.c = cdaVar;
        this.d = tL_messages_editMessage;
        this.f = s87Var;
        this.e = eVar;
        this.b = z;
    }

    private final void a() {
        TLRPC.FileLocation fileLocation;
        int i;
        int i2;
        TLRPC.VideoSize y;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        rl3 rl3Var = ((cl3) this.c).a;
        int i9 = 0;
        if (tL_error == null) {
            TLRPC.User X1 = rl3Var.getMessagesController().X1(Long.valueOf(rl3Var.getUserConfig().e()));
            if (X1 == null) {
                X1 = rl3Var.getUserConfig().f();
                if (X1 != null) {
                    rl3Var.getMessagesController().h4(X1, false, false);
                } else {
                    return;
                }
            } else {
                rl3Var.getUserConfig().v(X1);
            }
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
            TLRPC.PhotoSize x = pe4.x(arrayList, 150, false, null, false);
            TLRPC.PhotoSize x2 = pe4.x(arrayList, 800, false, null, false);
            if (tL_photos_photo.photo.video_sizes.isEmpty()) {
                y = null;
            } else {
                y = pe4.y(1000, tL_photos_photo.photo.video_sizes);
            }
            TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
            X1.photo = tL_userProfilePhoto;
            tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
            if (x != null) {
                tL_userProfilePhoto.photo_small = x.location;
            }
            if (x2 != null) {
                tL_userProfilePhoto.photo_big = x2.location;
            }
            if (x != null && rl3Var.i4 != null) {
                i6 = ((e) rl3Var).currentAccount;
                pe4.H(i6);
                File L = pe4.L(x, null, true, true);
                i7 = ((e) rl3Var).currentAccount;
                pe4.H(i7);
                pe4.L(rl3Var.i4, null, true, true).renameTo(L);
                StringBuilder sb = new StringBuilder();
                sb.append(rl3Var.i4.volume_id);
                sb.append("_");
                String l = cn9.l(sb, rl3Var.i4.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(x.location.volume_id);
                sb2.append("_");
                String l2 = cn9.l(sb2, x.location.local_id, "@50_50");
                br5 z = br5.z();
                i8 = ((e) rl3Var).currentAccount;
                z.P(l, l2, cr5.m(i8, 1, X1));
            }
            if (y != null && str != null) {
                i5 = ((e) rl3Var).currentAccount;
                pe4.H(i5);
                new File(str).renameTo(pe4.L(y, "mp4", true, true));
            } else if (x2 != null && rl3Var.j4 != null) {
                i3 = ((e) rl3Var).currentAccount;
                pe4.H(i3);
                File L2 = pe4.L(x2, null, true, true);
                i4 = ((e) rl3Var).currentAccount;
                pe4.H(i4);
                pe4.L(rl3Var.j4, null, true, true).renameTo(L2);
            }
            rl3Var.getMessagesController().U0(X1.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(X1);
            i9 = 0;
            rl3Var.getMessagesStorage().n1(arrayList2, null, false, true);
            TLRPC.UserFull Y1 = rl3Var.getMessagesController().Y1(rl3Var.getUserConfig().e());
            if (Y1 != null) {
                Y1.profile_photo = tL_photos_photo.photo;
                rl3Var.getMessagesStorage().l2(Y1, false);
            }
            fileLocation = null;
        } else {
            fileLocation = null;
        }
        rl3Var.i4 = fileLocation;
        rl3Var.j4 = fileLocation;
        ds7 notificationCenter = rl3Var.getNotificationCenter();
        Object[] objArr = new Object[1];
        objArr[i9] = Integer.valueOf(yg7.s5);
        notificationCenter.k(2, objArr);
        rl3Var.getNotificationCenter().k(ds7.j0, new Object[i9]);
        rl3Var.getUserConfig().u(true);
        i = ((e) rl3Var).currentAccount;
        yg7.s1(i).u4(0L, "USERPIC_SETUP");
        rl3Var.q5();
        t31 t31Var = rl3Var.k4;
        if (t31Var != null) {
            k31 k31Var = (k31) t31Var.e;
            un unVar = k31Var.d;
            if (this.b) {
                i2 = 2131742337;
            } else {
                i2 = 2131742339;
            }
            unVar.c(of6.M0(i2, null), true, true);
            k31Var.setProgress(1.0f);
            n21 button = k31Var.getButton();
            button.setScaleX(0.6f);
            button.setScaleY(0.6f);
            button.setAlpha(0.0f);
            button.setVisibility(0);
            np8.t(button.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f), j63.h, 360L);
            t31 t31Var2 = rl3Var.k4;
            t31Var2.j = 5000;
            t31Var2.i(false);
            rl3Var.k4.i(true);
        }
    }

    private final void b() {
        z34 z34Var = (z34) this.c;
        String str = (String) this.d;
        String str2 = (String) this.e;
        TLObject tLObject = (TLObject) this.f;
        z34Var.a.remove(str2);
        r44 r44Var = z34Var.b;
        w34 w34Var = r44Var.k0;
        HashMap hashMap = r44Var.m0;
        boolean z = w34Var.w;
        boolean z2 = this.b;
        if (z && w34Var.x.equals(str)) {
            r44Var.k0.E(str, "", false, true, z2, str2, tLObject);
        } else if (z2 && (!(tLObject instanceof TLRPC.messages_BotResults) || ((TLRPC.messages_BotResults) tLObject).results.isEmpty())) {
            z34Var.a(str, false);
        } else if ((tLObject instanceof TLRPC.messages_BotResults) && !hashMap.containsKey(str2)) {
            hashMap.put(str2, (TLRPC.messages_BotResults) tLObject);
        }
    }

    private final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye7.c():void");
    }

    private final void d() {
        ((p) this.c).y0(this.b, (String) this.d, (String) this.e, (TL_account.updatePasswordSettings) this.f);
    }

    private final void e() {
        ((p) this.c).x0((TLRPC.TL_error) this.d, this.b, (TLObject) this.e, (String) this.f);
    }

    private final void f() {
        ko9.f((e) this.e, (Context) this.c, (rtb) this.d, (un9) this.f, this.b);
    }

    private final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye7.g():void");
    }

    private final void h() {
        cda cdaVar = (cda) this.c;
        TLObject tLObject = (TLObject) this.e;
        oca ocaVar = (oca) this.f;
        cdaVar.h0(((TLRPC.Message) this.d).id, this.b);
        if (tLObject instanceof TLRPC.TL_messages_addPollAnswer) {
            TLRPC.PollAnswer pollAnswer = ((TLRPC.TL_messages_addPollAnswer) tLObject).answer;
            TLRPC.InputMedia inputMedia = pollAnswer.input_media;
            if (inputMedia instanceof TLRPC.TL_inputMediaPhoto) {
                pollAnswer.input_media = ocaVar.t;
            } else if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                pollAnswer.input_media = ocaVar.t;
            }
        } else if (tLObject instanceof TLRPC.TL_messages_sendMedia) {
            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLObject;
            TLRPC.InputMedia inputMedia2 = tL_messages_sendMedia.media;
            if (inputMedia2 instanceof TLRPC.TL_inputMediaPhoto) {
                tL_messages_sendMedia.media = ocaVar.t;
            } else if (inputMedia2 instanceof TLRPC.TL_inputMediaDocument) {
                tL_messages_sendMedia.media = ocaVar.t;
            }
        } else if (tLObject instanceof TL_ephemeral.TL_sendMessage) {
            TLObject tLObject2 = ocaVar.c;
            if (tLObject2 instanceof TLRPC.TL_messages_sendMedia) {
                TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLObject2;
                TLRPC.InputMedia inputMedia3 = tL_messages_sendMedia2.media;
                if (inputMedia3 instanceof TLRPC.TL_inputMediaPhoto) {
                    tL_messages_sendMedia2.media = ocaVar.t;
                } else if (inputMedia3 instanceof TLRPC.TL_inputMediaDocument) {
                    tL_messages_sendMedia2.media = ocaVar.t;
                }
            }
            TL_ephemeral.TL_sendMessage tL_sendMessage = (TL_ephemeral.TL_sendMessage) tLObject;
            TLRPC.InputMedia inputMedia4 = tL_sendMessage.media;
            if (inputMedia4 instanceof TLRPC.TL_inputMediaPhoto) {
                tL_sendMessage.media = ocaVar.t;
            } else if (inputMedia4 instanceof TLRPC.TL_inputMediaDocument) {
                tL_sendMessage.media = ocaVar.t;
            }
        } else if (tLObject instanceof TLRPC.TL_messages_editMessage) {
            TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) tLObject;
            TLRPC.InputMedia inputMedia5 = tL_messages_editMessage.media;
            if (inputMedia5 instanceof TLRPC.TL_inputMediaPhoto) {
                tL_messages_editMessage.media = ocaVar.t;
            } else if (inputMedia5 instanceof TLRPC.TL_inputMediaDocument) {
                tL_messages_editMessage.media = ocaVar.t;
            }
        }
        ocaVar.p = true;
        cdaVar.L(ocaVar, -1);
    }

    private final void i() {
        TLRPC.Message message;
        cda cdaVar = (cda) this.c;
        TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.d;
        s87 s87Var = (s87) this.f;
        int sendRequest = cdaVar.getConnectionsManager().sendRequest(tL_messages_editMessage, new wh2(cdaVar, this.b, s87Var, tL_messages_editMessage, (e) this.e, (byte) 4));
        if (s87Var != null && (message = s87Var.k) != null) {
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
        bw1 bw1Var = (bw1) this.f;
        File w = vdb.w(eVar.getCurrentAccount(), "webp");
        int o = lka.o();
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
            ue4.g(th, true);
        }
        createBitmap.recycle();
        ArrayList arrayList = new ArrayList();
        ks6 ks6Var = new ks6(0, w.getAbsolutePath(), 0, false, 0, 0);
        arrayList.add(ks6Var);
        mkc mkcVar = new mkc();
        mkcVar.a = (byte) 0;
        mkcVar.C = tL_messages_stickerSet;
        pe4.H(xgc.t0);
        mkcVar.j = pe4.L(document2, null, true, true).getAbsolutePath();
        mkcVar.c = 0.0f;
        mkcVar.d = 0.0f;
        mkcVar.f = 1.0f;
        mkcVar.g = 1.0f;
        int floor = (int) Math.floor(f2 * 0.5d);
        mkcVar.q = floor;
        mkcVar.r = floor;
        mkcVar.v = 2.0f;
        mkcVar.B = document2;
        if (s87.K2(document2, true) || s87.N4(document2)) {
            boolean K2 = s87.K2(document2, true);
            byte b2 = mkcVar.b;
            if (K2) {
                b = 1;
            } else {
                b = 4;
            }
            mkcVar.b = (byte) (b2 | b);
        }
        ArrayList arrayList2 = new ArrayList();
        ks6Var.p = arrayList2;
        arrayList2.add(mkcVar);
        ks6Var.t = 3000L;
        if (s87.K2(document2, true)) {
            pe4.H(xgc.t0);
            File L = pe4.L(document2, null, true, true);
            if (L != null) {
                try {
                    RLottieNative a = RLottieNative.a(L.getAbsolutePath(), null, null, null, 0, null);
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
                    ks6Var.t = (long) (d2 * d);
                } catch (Exception e) {
                    ue4.g(e, true);
                }
            }
        } else if (s87.N4(document2)) {
            ks6Var.t = (long) (s87.H0(document2) * 1000.0d);
        }
        PhotoViewer.r0().T1(eVar.getParentActivity(), null, eVar.getResourceProvider());
        PhotoViewer.r0().o1(arrayList, 0, 11, false, new Object(), bw1Var);
        PhotoViewer r0 = PhotoViewer.r0();
        boolean z = this.b;
        if (z) {
            document = document2;
        } else {
            document = null;
        }
        r0.V(document2, document, true, null);
        oy2 e2 = oy2.e();
        if (!z) {
            tL_messages_stickerSet = null;
        }
        e2.T = tL_messages_stickerSet;
    }

    private final void k() {
        int i;
        nhb nhbVar = (nhb) this.c;
        Bitmap bitmap = (Bitmap) this.d;
        File file = (File) this.e;
        vdb vdbVar = (vdb) this.f;
        try {
            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
            if (this.b) {
                i = 95;
            } else {
                i = 99;
            }
            bitmap.compress(compressFormat, i, new FileOutputStream(file));
        } catch (Exception e) {
            ue4.g(e, true);
        }
        ol.d3(new iya(nhbVar, vdbVar, file, (byte) 21));
    }

    private final void l() {
        ((odc) this.c).A0((TLObject) this.d, this.b, (String) this.e, (TL_account.passwordInputSettings) this.f);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye7.run():void");
    }

    public ye7(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
    }

    public ye7(Object obj, Object obj2, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
        this.f = obj4;
    }

    public ye7(Object obj, Object obj2, boolean z, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
        this.f = obj4;
    }

    public ye7(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public ye7(TLRPC.payments_GiveawayInfo payments_giveawayinfo, boolean z, String str, long j, TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway, e eVar) {
        this.a = (byte) 3;
        this.c = payments_giveawayinfo;
        this.b = z;
        this.d = str;
        this.f = tL_messageMediaGiveaway;
        this.e = eVar;
    }

    public ye7(e eVar, Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.e = eVar;
        this.c = obj;
        this.d = obj2;
        this.f = obj3;
        this.b = z;
    }
}

package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.android.billingclient.api.Purchase;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class zo0 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public zo0(t1a t1aVar, TLRPC.DecryptedMessage decryptedMessage, TLRPC.EncryptedChat encryptedChat, fac facVar, z77 z77Var, String str) {
        this.a = (byte) 14;
        this.e = t1aVar;
        this.b = decryptedMessage;
        this.c = encryptedChat;
        this.d = facVar;
        this.f = z77Var;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        String l;
        TLRPC.Document document;
        TLRPC.Photo photo;
        TLRPC.EncryptedChat encryptedChat;
        byte[] bArr;
        byte b = this.a;
        String str = "";
        int i = 0;
        Object obj = this.f;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                pm.h3(new yd7(jxbVar, (yjf) ((kp0) obj5), tLObject, (gg7) obj4, (k2c) obj3, (e) obj2, (yjf) ((kp0) obj), (byte) 3));
                return;
            case 1:
                pm.h3(new yd7(jxbVar, (yjf) obj5, tLObject, (gg7) obj4, (k2c) obj3, (e) obj2, (yjf) obj, (byte) 2));
                return;
            case 2:
                pm.h3(new vb7(tLObject, (String[]) obj5, (FrameLayout) obj4, (aa6) obj3, (sy0) obj2, (wue) obj, (byte) 5));
                return;
            case 3:
                pm.h3(new vb7((Object) ((wu1) obj5), (Object) ((tq1) obj4), (Object) ((hc2) obj3), (String) obj2, tLObject, (Object) ((CharacterStyle) obj), (byte) 7));
                return;
            case 4:
                pm.h3(new yd7((wu1) obj5, jxbVar, (TLObject) obj4, tLObject, (bn1) obj3, (String) obj2, (tq1) obj));
                return;
            case 5:
                pm.h3(new yd7((iu1) obj5, (bf) obj4, tLObject, (HashSet) obj3, (e2c) obj2, (z77) obj, jxbVar));
                return;
            case 6:
                String str2 = LaunchActivity.I1;
                pm.h3(new yd7((LaunchActivity) obj5, (bf) obj4, jxbVar, (String) obj3, (Bundle) obj2, tLObject, (eyd) obj));
                return;
            case 7:
                dl6 dl6Var = (dl6) obj5;
                i7c i7cVar = (i7c) obj4;
                Purchase purchase = (Purchase) obj3;
                pge pgeVar = (pge) obj2;
                tb5 tb5Var = (tb5) obj;
                if (tLObject instanceof g8d) {
                    g8d g8dVar = (g8d) tLObject;
                    ArrayList A0 = gg7.A0(g8dVar, z6d.class);
                    int size = A0.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj6 = A0.get(i2);
                        i2++;
                        pm.h3(new dk6(dl6Var, i7cVar, (z6d) obj6, (byte) 6));
                    }
                    dl6Var.w.getMessagesController().d4(g8dVar, false);
                    wj0.h().d(purchase, pgeVar.purpose, null);
                    pm.h3(new zk6(dl6Var, (byte) 4));
                    return;
                } else if (jxbVar != null) {
                    pm.h3(new zv5(tb5Var, (byte) 23));
                    return;
                } else {
                    return;
                }
            case 8:
                pm.h3(new vb7(jxbVar, (Context) obj5, (wue) obj4, (k61) obj3, (x71) obj2, (Runnable) obj, (byte) 22));
                return;
            case 9:
                final gg7 gg7Var = (gg7) obj4;
                c1d c1dVar = (c1d) obj5;
                final zue zueVar = (zue) obj3;
                s7c s7cVar = (s7c) obj2;
                final yue yueVar = (yue) obj;
                if (c1dVar != null) {
                    l = c1dVar.title;
                } else {
                    l = zueVar.l();
                }
                int lastIndexOf = l.lastIndexOf(".attheme");
                if (lastIndexOf > 0) {
                    l = l.substring(0, lastIndexOf);
                }
                if (tLObject != null) {
                    TLRPC.Document document2 = (TLRPC.Document) tLObject;
                    d1c d1cVar = new d1c((byte) 0);
                    d1cVar.access_hash = document2.access_hash;
                    d1cVar.id = document2.id;
                    d1cVar.file_reference = document2.file_reference;
                    if (c1dVar != null && c1dVar.creator) {
                        ?? tLMethod = new TLMethod();
                        ?? tLObject2 = new TLObject();
                        tLObject2.id = c1dVar.id;
                        tLObject2.access_hash = c1dVar.access_hash;
                        tLMethod.theme = tLObject2;
                        tLMethod.slug = c1dVar.slug;
                        tLMethod.title = l;
                        tLMethod.document = d1cVar;
                        if (s7cVar != null) {
                            ArrayList<s7c> arrayList = new ArrayList<>();
                            tLMethod.settings = arrayList;
                            arrayList.add(s7cVar);
                        }
                        tLMethod.format = "android";
                        gg7Var.getConnectionsManager().sendRequest(tLMethod, new RequestDelegate() {
                            @Override
                            public final void run(final TLObject tLObject3, jxb jxbVar2) {
                                switch (r4) {
                                    case 0:
                                        final gg7 gg7Var2 = gg7Var;
                                        final zue zueVar2 = zueVar;
                                        final yue yueVar2 = yueVar;
                                        pm.h3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                boolean z;
                                                byte b2 = r5;
                                                yue yueVar3 = yueVar2;
                                                zue zueVar3 = zueVar2;
                                                TLObject tLObject4 = tLObject3;
                                                gg7 gg7Var3 = gg7Var2;
                                                switch (b2) {
                                                    case 0:
                                                        if (tLObject4 instanceof c1d) {
                                                            ave.I1(zueVar3, yueVar3, (c1d) tLObject4, gg7Var3.currentAccount, false);
                                                            if (zueVar3 == ave.J) {
                                                                z = true;
                                                            } else {
                                                                z = false;
                                                            }
                                                            gg7Var3.l2(zueVar3, yueVar3, z);
                                                            gg7Var3.getNotificationCenter().k(184, zueVar3, yueVar3);
                                                            return;
                                                        }
                                                        gg7Var3.getNotificationCenter().k(185, zueVar3, yueVar3);
                                                        return;
                                                    default:
                                                        if (tLObject4 instanceof c1d) {
                                                            ave.I1(zueVar3, yueVar3, (c1d) tLObject4, gg7Var3.currentAccount, false);
                                                            gg7Var3.getNotificationCenter().k(184, zueVar3, yueVar3);
                                                            return;
                                                        }
                                                        gg7Var3.getNotificationCenter().k(185, zueVar3, yueVar3);
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        final gg7 gg7Var3 = gg7Var;
                                        final zue zueVar3 = zueVar;
                                        final yue yueVar3 = yueVar;
                                        pm.h3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                boolean z;
                                                byte b2 = r5;
                                                yue yueVar32 = yueVar3;
                                                zue zueVar32 = zueVar3;
                                                TLObject tLObject4 = tLObject3;
                                                gg7 gg7Var32 = gg7Var3;
                                                switch (b2) {
                                                    case 0:
                                                        if (tLObject4 instanceof c1d) {
                                                            ave.I1(zueVar32, yueVar32, (c1d) tLObject4, gg7Var32.currentAccount, false);
                                                            if (zueVar32 == ave.J) {
                                                                z = true;
                                                            } else {
                                                                z = false;
                                                            }
                                                            gg7Var32.l2(zueVar32, yueVar32, z);
                                                            gg7Var32.getNotificationCenter().k(184, zueVar32, yueVar32);
                                                            return;
                                                        }
                                                        gg7Var32.getNotificationCenter().k(185, zueVar32, yueVar32);
                                                        return;
                                                    default:
                                                        if (tLObject4 instanceof c1d) {
                                                            ave.I1(zueVar32, yueVar32, (c1d) tLObject4, gg7Var32.currentAccount, false);
                                                            gg7Var32.getNotificationCenter().k(184, zueVar32, yueVar32);
                                                            return;
                                                        }
                                                        gg7Var32.getNotificationCenter().k(185, zueVar32, yueVar32);
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                }
                            }
                        });
                        return;
                    }
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.document = d1cVar;
                    if (c1dVar != null && !TextUtils.isEmpty(c1dVar.slug)) {
                        str = c1dVar.slug;
                    }
                    tLMethod2.slug = str;
                    tLMethod2.title = l;
                    if (s7cVar != null) {
                        ArrayList<s7c> arrayList2 = new ArrayList<>();
                        tLMethod2.settings = arrayList2;
                        arrayList2.add(s7cVar);
                    }
                    gg7Var.getConnectionsManager().sendRequest(tLMethod2, new RequestDelegate() {
                        @Override
                        public final void run(final TLObject tLObject3, jxb jxbVar2) {
                            switch (r4) {
                                case 0:
                                    final gg7 gg7Var2 = gg7Var;
                                    final zue zueVar2 = zueVar;
                                    final yue yueVar2 = yueVar;
                                    pm.h3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z;
                                            byte b2 = r5;
                                            yue yueVar32 = yueVar2;
                                            zue zueVar32 = zueVar2;
                                            TLObject tLObject4 = tLObject3;
                                            gg7 gg7Var32 = gg7Var2;
                                            switch (b2) {
                                                case 0:
                                                    if (tLObject4 instanceof c1d) {
                                                        ave.I1(zueVar32, yueVar32, (c1d) tLObject4, gg7Var32.currentAccount, false);
                                                        if (zueVar32 == ave.J) {
                                                            z = true;
                                                        } else {
                                                            z = false;
                                                        }
                                                        gg7Var32.l2(zueVar32, yueVar32, z);
                                                        gg7Var32.getNotificationCenter().k(184, zueVar32, yueVar32);
                                                        return;
                                                    }
                                                    gg7Var32.getNotificationCenter().k(185, zueVar32, yueVar32);
                                                    return;
                                                default:
                                                    if (tLObject4 instanceof c1d) {
                                                        ave.I1(zueVar32, yueVar32, (c1d) tLObject4, gg7Var32.currentAccount, false);
                                                        gg7Var32.getNotificationCenter().k(184, zueVar32, yueVar32);
                                                        return;
                                                    }
                                                    gg7Var32.getNotificationCenter().k(185, zueVar32, yueVar32);
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    final gg7 gg7Var3 = gg7Var;
                                    final zue zueVar3 = zueVar;
                                    final yue yueVar3 = yueVar;
                                    pm.h3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z;
                                            byte b2 = r5;
                                            yue yueVar32 = yueVar3;
                                            zue zueVar32 = zueVar3;
                                            TLObject tLObject4 = tLObject3;
                                            gg7 gg7Var32 = gg7Var3;
                                            switch (b2) {
                                                case 0:
                                                    if (tLObject4 instanceof c1d) {
                                                        ave.I1(zueVar32, yueVar32, (c1d) tLObject4, gg7Var32.currentAccount, false);
                                                        if (zueVar32 == ave.J) {
                                                            z = true;
                                                        } else {
                                                            z = false;
                                                        }
                                                        gg7Var32.l2(zueVar32, yueVar32, z);
                                                        gg7Var32.getNotificationCenter().k(184, zueVar32, yueVar32);
                                                        return;
                                                    }
                                                    gg7Var32.getNotificationCenter().k(185, zueVar32, yueVar32);
                                                    return;
                                                default:
                                                    if (tLObject4 instanceof c1d) {
                                                        ave.I1(zueVar32, yueVar32, (c1d) tLObject4, gg7Var32.currentAccount, false);
                                                        gg7Var32.getNotificationCenter().k(184, zueVar32, yueVar32);
                                                        return;
                                                    }
                                                    gg7Var32.getNotificationCenter().k(185, zueVar32, yueVar32);
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                            }
                        }
                    });
                    return;
                }
                pm.h3(new dk6(gg7Var, zueVar, yueVar, (byte) 26));
                return;
            case 10:
                gg7 gg7Var2 = (gg7) obj4;
                bf bfVar = (bf) obj5;
                uq1 uq1Var = (uq1) obj3;
                e eVar = (e) obj2;
                Bundle bundle = (Bundle) obj;
                if (tLObject != null) {
                    pm.h3(new vb7(gg7Var2, bfVar, uq1Var, tLObject, eVar, bundle, (byte) 23));
                    return;
                }
                return;
            case 11:
                pm.h3(new vb7((Object) ((sca) obj5), (Object) ((fv) obj4), (Object) ((aa6) obj3), (String) obj2, tLObject, (Object) ((CharacterStyle) obj), (byte) 25));
                return;
            case 12:
                pm.h3(new yd7((h68) obj5, tLObject, (String) obj4, (duc) obj3, (a01) obj2, jxbVar, (nw3) obj));
                return;
            case 13:
                t1a t1aVar = (t1a) obj5;
                Activity activity = (Activity) obj4;
                bf bfVar2 = (bf) obj3;
                byte[] bArr2 = (byte[]) obj2;
                s8d s8dVar = (s8d) obj;
                if (jxbVar == null) {
                    pm.h3(new kx9(t1aVar, activity, bfVar2, tLObject, bArr2, s8dVar, (byte) 2));
                    return;
                }
                t1aVar.f.clear();
                pm.h3(new q1a(t1aVar, activity, bfVar2, (byte) 1));
                return;
            case 14:
                t1a t1aVar2 = (t1a) obj5;
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) obj4;
                TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) obj3;
                fac facVar = (fac) obj2;
                z77 z77Var = (z77) obj;
                if (jxbVar == null && (decryptedMessage.action instanceof TLRPC.TL_decryptedMessageActionNotifyLayer)) {
                    TLRPC.EncryptedChat c1 = t1aVar2.getMessagesController().c1(Integer.valueOf(encryptedChat2.id));
                    if (c1 == null) {
                        encryptedChat = encryptedChat2;
                    } else {
                        encryptedChat = c1;
                    }
                    byte[] bArr3 = encryptedChat.key_hash;
                    if (bArr3 == null) {
                        byte[] bArr4 = encryptedChat.auth_key;
                        Typeface typeface = pm.a;
                        byte[] bArr5 = new byte[16];
                        System.arraycopy(Utilities.n(bArr4), 0, bArr5, 0, 16);
                        encryptedChat.key_hash = bArr5;
                        bArr3 = bArr5;
                    }
                    if (bArr3.length == 16) {
                        try {
                            byte[] o = Utilities.o(bArr.length, encryptedChat2.auth_key, 0);
                            byte[] bArr6 = new byte[36];
                            System.arraycopy(encryptedChat2.key_hash, 0, bArr6, 0, 16);
                            System.arraycopy(o, 0, bArr6, 16, 20);
                            encryptedChat.key_hash = bArr6;
                            t1aVar2.getMessagesStorage().c2(encryptedChat);
                        } catch (Throwable th) {
                            qe4.g(th, true);
                        }
                    }
                    t1aVar2.a.remove(Integer.valueOf(encryptedChat.id));
                    int i3 = encryptedChat.layer;
                    Typeface typeface2 = pm.a;
                    encryptedChat.layer = (i3 & (-65536)) | 151;
                    wi7 messagesStorage = t1aVar2.getMessagesStorage();
                    messagesStorage.a.b(new ug7(messagesStorage, encryptedChat, (byte) 2));
                }
                if (jxbVar == null) {
                    String str3 = facVar.attachPath;
                    xod xodVar = (xod) tLObject;
                    gac gacVar = facVar.action;
                    if (gacVar instanceof TLRPC.TL_messageEncryptedAction) {
                        TLRPC.DecryptedMessageAction decryptedMessageAction = gacVar.encryptedAction;
                        if ((decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) || (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL)) {
                            facVar.date = xodVar.date;
                        }
                    }
                    if (z77Var != null) {
                        ywb ywbVar = xodVar.file;
                        if (ywbVar instanceof zwb) {
                            fac facVar2 = z77Var.k;
                            mfc mfcVar = facVar2.media;
                            if ((mfcVar instanceof fgc) && (photo = mfcVar.photo) != null) {
                                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) c50.g(1, photo.sizes);
                                String str4 = photoSize.location.volume_id + "_" + photoSize.location.local_id;
                                TLRPC.TL_fileEncryptedLocation tL_fileEncryptedLocation = new TLRPC.TL_fileEncryptedLocation();
                                photoSize.location = tL_fileEncryptedLocation;
                                TLRPC.DecryptedMessageMedia decryptedMessageMedia = decryptedMessage.media;
                                tL_fileEncryptedLocation.key = decryptedMessageMedia.key;
                                tL_fileEncryptedLocation.iv = decryptedMessageMedia.iv;
                                tL_fileEncryptedLocation.dc_id = ywbVar.dc_id;
                                tL_fileEncryptedLocation.volume_id = ywbVar.id;
                                tL_fileEncryptedLocation.secret = ywbVar.access_hash;
                                tL_fileEncryptedLocation.local_id = ywbVar.key_fingerprint;
                                File file = new File(le4.B(4), str4.concat(".jpg"));
                                t1aVar2.getFileLoader().getClass();
                                file.renameTo(le4.L(photoSize));
                                sq5.z().O(str4, photoSize.location.volume_id + "_" + photoSize.location.local_id, tq5.j(photoSize, facVar2.media.photo), true);
                                ArrayList arrayList3 = new ArrayList();
                                arrayList3.add(facVar2);
                                t1aVar2.getMessagesStorage().p1(arrayList3, false, true, false, 0, false, 0, 0L);
                            } else if ((mfcVar instanceof rfc) && (document = mfcVar.document) != null) {
                                mfcVar.document = new TLRPC.TL_documentEncrypted();
                                TLRPC.Document document3 = facVar2.media.document;
                                document3.id = ywbVar.id;
                                document3.access_hash = ywbVar.access_hash;
                                document3.date = document.date;
                                document3.attributes = document.attributes;
                                document3.mime_type = document.mime_type;
                                document3.size = ywbVar.size;
                                TLRPC.DecryptedMessageMedia decryptedMessageMedia2 = decryptedMessage.media;
                                document3.key = decryptedMessageMedia2.key;
                                document3.iv = decryptedMessageMedia2.iv;
                                ArrayList<TLRPC.PhotoSize> arrayList4 = document.thumbs;
                                document3.thumbs = arrayList4;
                                document3.dc_id = ywbVar.dc_id;
                                if (arrayList4.isEmpty()) {
                                    TLRPC.TL_photoSizeEmpty tL_photoSizeEmpty = new TLRPC.TL_photoSizeEmpty();
                                    tL_photoSizeEmpty.type = "s";
                                    facVar2.media.document.thumbs.add(tL_photoSizeEmpty);
                                }
                                String str5 = facVar2.attachPath;
                                if (str5 != null && str5.startsWith(le4.B(4).getAbsolutePath())) {
                                    File file2 = new File(facVar2.attachPath);
                                    le4 fileLoader = t1aVar2.getFileLoader();
                                    TLRPC.Document document4 = facVar2.media.document;
                                    fileLoader.getClass();
                                    if (file2.renameTo(le4.L(document4))) {
                                        z77Var.z0 = z77Var.y0;
                                        z77Var.y0 = false;
                                        facVar2.attachPath = "";
                                    }
                                }
                                ArrayList arrayList5 = new ArrayList();
                                arrayList5.add(facVar2);
                                t1aVar2.getMessagesStorage().p1(arrayList5, false, true, false, 0, false, 0, 0L);
                            }
                            i = z77Var.t1();
                        }
                    }
                    t1aVar2.getMessagesStorage().a.b(new l76(t1aVar2, facVar, xodVar, i, (byte) 28));
                    return;
                }
                t1aVar2.getMessagesStorage().S0(0, facVar);
                pm.h3(new cj9(t1aVar2, facVar, (byte) 27));
                return;
            case 15:
                pm.h3(new kx9((y5a) obj5, jxbVar, (t0c) obj4, (s8d) obj3, (TwoStepVerificationActivity) obj2, (j2e) obj, (byte) 3));
                return;
            case 16:
                pm.h3(new kx9((hba) obj5, tLObject, (v2c) obj4, (waa) obj3, (String) obj2, (z77) obj, (byte) 6));
                return;
            case 17:
                pm.h3(new yd7((l0b) obj5, tLObject, (z77) obj4, (g2c) obj3, (yjf) obj2, (j41) obj, jxbVar));
                return;
            case 18:
                pm.h3(new kx9((l7b) obj5, tLObject, (EditTextBoldCursor) obj4, (TextView) obj3, (TextView) obj2, (int[]) obj, (byte) 14));
                return;
            default:
                pm.h3(new kx9((int[]) obj5, tLObject, (gg7) obj4, (s8d[]) obj3, (y5g) obj2, (j52) obj, (byte) 19));
                return;
        }
    }

    public zo0(gg7 gg7Var, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = gg7Var;
        this.e = obj;
        this.c = obj2;
        this.d = obj3;
        this.f = obj4;
    }

    public zo0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.f = obj5;
    }
}

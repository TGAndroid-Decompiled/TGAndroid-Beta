package defpackage;

import android.graphics.SurfaceTexture;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraSession;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class ze7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ze7(pw0 pw0Var, TLObject tLObject, String[] strArr, TLRPC.TL_error tL_error, qd qdVar) {
        this.a = (byte) 8;
        this.b = pw0Var;
        this.d = tLObject;
        this.e = strArr;
        this.c = tL_error;
        this.f = qdVar;
    }

    private final void a() {
        qg2 qg2Var = (qg2) this.b;
        TL_account.Tl_chatThemes tl_chatThemes = (TL_account.Tl_chatThemes) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        bg2 bg2Var = (bg2) this.f;
        pg2 pg2Var = qg2Var.f;
        pg2Var.e = tl_chatThemes.next_offset;
        pg2Var.a = tl_chatThemes.hash;
        pg2Var.b = System.currentTimeMillis();
        ArrayList arrayList3 = (ArrayList) pg2Var.d;
        if (arrayList3 == null) {
            pg2Var.d = new ArrayList(arrayList);
        } else {
            arrayList3.addAll(arrayList);
        }
        if (TextUtils.isEmpty(tl_chatThemes.next_offset)) {
            pg2Var.c = true;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            String str = null;
            if (i2 >= size) {
                break;
            }
            Object obj = arrayList.get(i2);
            i2++;
            i14 i14Var = (i14) obj;
            HashMap hashMap = qg2Var.e;
            owb owbVar = i14Var.c;
            if (owbVar != null && (str = owbVar.b) == null) {
                str = owbVar.a;
            }
            hashMap.put(str, i14Var);
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift = (TLRPC.TL_chatThemeUniqueGift) obj2;
            qg2Var.r(uh3.n(tL_chatThemeUniqueGift.gift.theme_peer), tL_chatThemeUniqueGift.gift.slug);
        }
        bg2Var.onComplete(null);
    }

    private final void b() {
        qh2 qh2Var = (qh2) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        lm6 lm6Var = (lm6) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        j2a j2aVar = qh2Var.h;
        rh2 rh2Var = qh2Var.E;
        if (rh2Var.o1) {
            qh2Var.s = false;
            qh2Var.d = arrayList;
            qh2Var.e = lm6Var;
            qh2Var.f = arrayList2;
            j2aVar.f(arrayList, null);
            if (!ne2.T(rh2Var.n)) {
                ArrayList arrayList4 = j2aVar.g;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
            }
            int i = qh2Var.r;
            qh2Var.f();
            if (qh2Var.r > i) {
                rh2Var.C0(i);
            }
            if (!j2aVar.e() && qh2Var.r == 0) {
                rh2Var.b.e(false, true);
            }
        }
    }

    private final void c() {
        oy2 oy2Var = (oy2) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        TLRPC.TL_messages_getMyStickers tL_messages_getMyStickers = (TLRPC.TL_messages_getMyStickers) this.f;
        if (tL_error == null && (tLObject instanceof TLRPC.TL_messages_myStickers)) {
            TLRPC.TL_messages_myStickers tL_messages_myStickers = (TLRPC.TL_messages_myStickers) tLObject;
            ArrayList<TLRPC.StickerSetCovered> arrayList2 = tL_messages_myStickers.sets;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                TLRPC.StickerSetCovered stickerSetCovered = arrayList2.get(i);
                i++;
                TLRPC.StickerSetCovered stickerSetCovered2 = stickerSetCovered;
                TLRPC.StickerSet stickerSet = stickerSetCovered2.set;
                if (!stickerSet.emojis && !stickerSet.masks) {
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                    tL_inputStickerSetID.id = stickerSetCovered2.set.id;
                    TLRPC.TL_messages_stickerSet n0 = sw6.d0(oy2Var.r).n0(tL_inputStickerSetID, true);
                    if (n0 == null || n0.documents.size() < 120) {
                        arrayList.add(stickerSetCovered2);
                    }
                }
            }
            if (tL_messages_myStickers.sets.size() == tL_messages_getMyStickers.limit) {
                tL_messages_getMyStickers.offset_id = ((TLRPC.StickerSetCovered) a10.g(1, tL_messages_myStickers.sets)).set.id;
                ConnectionsManager.getInstance(oy2Var.r).sendRequest(tL_messages_getMyStickers, new do0(oy2Var, arrayList, tL_messages_getMyStickers, (byte) 20));
            }
        }
    }

    private final void d() {
        qa4 qa4Var = (qa4) this.b;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_getFactCheck tL_getFactCheck = (TLRPC.TL_getFactCheck) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        HashMap hashMap = (HashMap) this.f;
        ArrayList arrayList2 = new ArrayList();
        if (tLObject instanceof Vector) {
            ArrayList<T> arrayList3 = ((Vector) tLObject).objects;
            for (int i = 0; i < arrayList3.size(); i++) {
                if (arrayList3.get(i) instanceof TLRPC.TL_factCheck) {
                    arrayList2.add((TLRPC.TL_factCheck) arrayList3.get(i));
                }
            }
        }
        HashMap hashMap2 = new HashMap();
        for (int i2 = 0; i2 < Math.min(tL_getFactCheck.msg_id.size(), arrayList2.size()); i2++) {
            Integer num = tL_getFactCheck.msg_id.get(i2);
            num.getClass();
            hashMap2.put(num, (TLRPC.TL_factCheck) arrayList2.get(i2));
        }
        int i3 = 0;
        for (int i4 = 0; i4 < tL_getFactCheck.msg_id.size(); i4++) {
            pa4 pa4Var = (pa4) arrayList.get(i4);
            Integer num2 = tL_getFactCheck.msg_id.get(i4);
            num2.getClass();
            TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) hashMap2.get(num2);
            fkc fkcVar = (fkc) hashMap.get(pa4Var);
            if (tL_factCheck != null && !tL_factCheck.need_check && fkcVar != null) {
                fkcVar.a(tL_factCheck);
                i3++;
                qa4Var.d.remove(pa4Var);
            }
        }
        if (i3 > 0) {
            rt7.f(qa4Var.a).k(rt7.E3, new Object[0]);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ze7.run():void");
    }

    public ze7(byte b, Object obj, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.c = tL_error;
    }

    public ze7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public ze7(CameraController cameraController, CameraSession cameraSession, Runnable runnable, SurfaceTexture surfaceTexture, Runnable runnable2) {
        this.a = (byte) 12;
        this.b = cameraController;
        this.c = cameraSession;
        this.f = runnable;
        this.d = surfaceTexture;
        this.e = runnable2;
    }

    public ze7(TLObject tLObject, kh7 kh7Var, jv0 jv0Var, ln0 ln0Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 4;
        this.d = tLObject;
        this.b = kh7Var;
        this.e = jv0Var;
        this.f = ln0Var;
        this.c = tL_error;
    }

    public ze7(TLRPC.TL_error tL_error, fkc fkcVar, TLObject tLObject, kh7 kh7Var, fkc fkcVar2, byte b) {
        this.a = b;
        this.c = tL_error;
        this.d = fkcVar;
        this.e = tLObject;
        this.b = kh7Var;
        this.f = fkcVar2;
    }

    public ze7(e eVar, String str, TLRPC.TL_error tL_error, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.b = eVar;
        this.d = str;
        this.c = tL_error;
        this.e = tLObject;
        this.f = tLObject2;
    }
}

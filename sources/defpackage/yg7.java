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
public final class yg7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public yg7(zw0 zw0Var, TLObject tLObject, String[] strArr, TLRPC.TL_error tL_error, de deVar) {
        this.a = (byte) 8;
        this.b = zw0Var;
        this.d = tLObject;
        this.e = strArr;
        this.c = tL_error;
        this.f = deVar;
    }

    private final void a() {
        hh2 hh2Var = (hh2) this.b;
        TL_account.Tl_chatThemes tl_chatThemes = (TL_account.Tl_chatThemes) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        sg2 sg2Var = (sg2) this.f;
        gh2 gh2Var = hh2Var.f;
        gh2Var.e = tl_chatThemes.next_offset;
        gh2Var.a = tl_chatThemes.hash;
        gh2Var.b = System.currentTimeMillis();
        ArrayList arrayList3 = (ArrayList) gh2Var.d;
        if (arrayList3 == null) {
            gh2Var.d = new ArrayList(arrayList);
        } else {
            arrayList3.addAll(arrayList);
        }
        if (TextUtils.isEmpty(tl_chatThemes.next_offset)) {
            gh2Var.c = true;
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
            f24 f24Var = (f24) obj;
            HashMap hashMap = hh2Var.e;
            nzb nzbVar = f24Var.c;
            if (nzbVar != null && (str = nzbVar.b) == null) {
                str = nzbVar.a;
            }
            hashMap.put(str, f24Var);
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift = (TLRPC.TL_chatThemeUniqueGift) obj2;
            hh2Var.r(si3.n(tL_chatThemeUniqueGift.gift.theme_peer), tL_chatThemeUniqueGift.gift.slug);
        }
        sg2Var.onComplete(null);
    }

    private final void b() {
        ii2 ii2Var = (ii2) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        wo6 wo6Var = (wo6) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        s4a s4aVar = ii2Var.h;
        ji2 ji2Var = ii2Var.E;
        if (ji2Var.o1) {
            ii2Var.s = false;
            ii2Var.d = arrayList;
            ii2Var.e = wo6Var;
            ii2Var.f = arrayList2;
            s4aVar.f(arrayList, null);
            if (!bf2.T(ji2Var.n)) {
                ArrayList arrayList4 = s4aVar.g;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
            }
            int i = ii2Var.r;
            ii2Var.f();
            if (ii2Var.r > i) {
                ji2Var.D0(i);
            }
            if (!s4aVar.e() && ii2Var.r == 0) {
                ji2Var.b.e(false, true);
            }
        }
    }

    private final void c() {
        iz2 iz2Var = (iz2) this.b;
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
                    TLRPC.TL_messages_stickerSet n0 = sy6.d0(iz2Var.r).n0(tL_inputStickerSetID, true);
                    if (n0 == null || n0.documents.size() < 120) {
                        arrayList.add(stickerSetCovered2);
                    }
                }
            }
            if (tL_messages_myStickers.sets.size() == tL_messages_getMyStickers.limit) {
                tL_messages_getMyStickers.offset_id = ((TLRPC.StickerSetCovered) o40.h(1, tL_messages_myStickers.sets)).set.id;
                ConnectionsManager.getInstance(iz2Var.r).sendRequest(tL_messages_getMyStickers, new oo0(iz2Var, arrayList, tL_messages_getMyStickers, (byte) 20));
            }
        }
    }

    private final void d() {
        ob4 ob4Var = (ob4) this.b;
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
            nb4 nb4Var = (nb4) arrayList.get(i4);
            Integer num2 = tL_getFactCheck.msg_id.get(i4);
            num2.getClass();
            TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) hashMap2.get(num2);
            cnc cncVar = (cnc) hashMap.get(nb4Var);
            if (tL_factCheck != null && !tL_factCheck.need_check && cncVar != null) {
                cncVar.a(tL_factCheck);
                i3++;
                ob4Var.d.remove(nb4Var);
            }
        }
        if (i3 > 0) {
            uv7.f(ob4Var.a).k(uv7.E3, new Object[0]);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yg7.run():void");
    }

    public yg7(byte b, Object obj, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.c = tL_error;
    }

    public yg7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public yg7(CameraController cameraController, CameraSession cameraSession, Runnable runnable, SurfaceTexture surfaceTexture, Runnable runnable2) {
        this.a = (byte) 12;
        this.b = cameraController;
        this.c = cameraSession;
        this.f = runnable;
        this.d = surfaceTexture;
        this.e = runnable2;
    }

    public yg7(TLObject tLObject, oj7 oj7Var, tv0 tv0Var, wn0 wn0Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 4;
        this.d = tLObject;
        this.b = oj7Var;
        this.e = tv0Var;
        this.f = wn0Var;
        this.c = tL_error;
    }

    public yg7(TLRPC.TL_error tL_error, cnc cncVar, TLObject tLObject, oj7 oj7Var, cnc cncVar2, byte b) {
        this.a = b;
        this.c = tL_error;
        this.d = cncVar;
        this.e = tLObject;
        this.b = oj7Var;
        this.f = cncVar2;
    }

    public yg7(e eVar, String str, TLRPC.TL_error tL_error, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.b = eVar;
        this.d = str;
        this.c = tL_error;
        this.e = tLObject;
        this.f = tLObject2;
    }
}

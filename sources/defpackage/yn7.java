package defpackage;

import android.graphics.SurfaceTexture;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraSession;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.TwoStepVerificationActivity;
public final class yn7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public yn7(hy0 hy0Var, TLObject tLObject, String[] strArr, TLRPC.TL_error tL_error, df dfVar) {
        this.a = (byte) 8;
        this.b = hy0Var;
        this.d = tLObject;
        this.e = strArr;
        this.c = tL_error;
        this.f = dfVar;
    }

    private final void a() {
        ((uh2) this.b).t0((TLRPC.TL_error) this.c, (d4c) this.d, (TwoStepVerificationActivity) this.e, (jyc) this.f);
    }

    private final void b() {
        fj2 fj2Var = (fj2) this.b;
        xgc xgcVar = (xgc) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        pi2 pi2Var = (pi2) this.f;
        ej2 ej2Var = fj2Var.f;
        ej2Var.e = xgcVar.next_offset;
        ej2Var.a = xgcVar.hash;
        ej2Var.b = System.currentTimeMillis();
        ArrayList arrayList3 = (ArrayList) ej2Var.d;
        if (arrayList3 == null) {
            ej2Var.d = new ArrayList(arrayList);
        } else {
            arrayList3.addAll(arrayList);
        }
        if (TextUtils.isEmpty(xgcVar.next_offset)) {
            ej2Var.c = true;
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
            b64 b64Var = (b64) obj;
            HashMap hashMap = fj2Var.e;
            vsd vsdVar = b64Var.c;
            if (vsdVar != null && (str = vsdVar.b) == null) {
                str = vsdVar.a;
            }
            hashMap.put(str, b64Var);
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift = (TLRPC.TL_chatThemeUniqueGift) obj2;
            fj2Var.r(dm3.n(tL_chatThemeUniqueGift.gift.theme_peer), tL_chatThemeUniqueGift.gift.slug);
        }
        pi2Var.onComplete(null);
    }

    private final void c() {
        gk2 gk2Var = (gk2) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        fv6 fv6Var = (fv6) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        oda odaVar = gk2Var.h;
        hk2 hk2Var = gk2Var.H;
        if (hk2Var.r1) {
            gk2Var.s = false;
            gk2Var.d = arrayList;
            gk2Var.e = fv6Var;
            gk2Var.f = arrayList2;
            odaVar.f(arrayList, null);
            if (!yg2.T(hk2Var.n)) {
                ArrayList arrayList4 = odaVar.g;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
            }
            int i = gk2Var.r;
            gk2Var.f();
            if (gk2Var.r > i) {
                hk2Var.K0(i);
            }
            if (!odaVar.e() && gk2Var.r == 0) {
                hk2Var.b.e(false, true);
            }
        }
    }

    private final void d() {
        h13 h13Var = (h13) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        f7d f7dVar = (f7d) this.f;
        if (tL_error == null && (tLObject instanceof nmc)) {
            nmc nmcVar = (nmc) tLObject;
            ArrayList<TLRPC.StickerSetCovered> arrayList2 = nmcVar.sets;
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
                    TLRPC.TL_messages_stickerSet o0 = q57.e0(h13Var.r).o0(tL_inputStickerSetID, true);
                    if (o0 == null || o0.documents.size() < 120) {
                        arrayList.add(stickerSetCovered2);
                    }
                }
            }
            if (nmcVar.sets.size() == f7dVar.limit) {
                f7dVar.offset_id = ((TLRPC.StickerSetCovered) w50.g(1, nmcVar.sets)).set.id;
                ConnectionsManager.getInstance(h13Var.r).sendRequest(f7dVar, new aq0(h13Var, arrayList, f7dVar, (byte) 20));
            }
        }
    }

    private final void e() {
        ((zp3) this.b).x4((TLObject) this.d, (TLRPC.UserFull) this.e, (TL_account.TL_birthday) this.f, (TLRPC.TL_error) this.c);
    }

    private final void f() {
        DictationAsr.b0((String) this.b, (boolean[]) this.c, (t6e) this.d, (t63) this.e, (ws3) this.f);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yn7.run():void");
    }

    public yn7(a38 a38Var, Object obj, Object obj2, Object obj3, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = a38Var;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.c = tL_error;
    }

    public yn7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public yn7(CameraController cameraController, CameraSession cameraSession, Runnable runnable, SurfaceTexture surfaceTexture, Runnable runnable2) {
        this.a = (byte) 12;
        this.b = cameraController;
        this.c = cameraSession;
        this.f = runnable;
        this.d = surfaceTexture;
        this.e = runnable2;
    }

    public yn7(TLObject tLObject, kq7 kq7Var, bx0 bx0Var, jp0 jp0Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 4;
        this.d = tLObject;
        this.b = kq7Var;
        this.e = bx0Var;
        this.f = jp0Var;
        this.c = tL_error;
    }

    public yn7(TLRPC.TL_error tL_error, qhe qheVar, TLObject tLObject, kq7 kq7Var, qhe qheVar2, byte b) {
        this.a = b;
        this.c = tL_error;
        this.d = qheVar;
        this.e = tLObject;
        this.b = kq7Var;
        this.f = qheVar2;
    }

    public yn7(e eVar, String str, TLRPC.TL_error tL_error, TLObject tLObject, TLMethod tLMethod, byte b) {
        this.a = b;
        this.b = eVar;
        this.d = str;
        this.c = tL_error;
        this.e = tLObject;
        this.f = tLMethod;
    }
}

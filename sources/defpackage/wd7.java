package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class wd7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public wd7(cw0 cw0Var, TLObject tLObject, String[] strArr, TLRPC.TL_error tL_error, hd hdVar) {
        this.a = (byte) 8;
        this.b = cw0Var;
        this.d = tLObject;
        this.e = strArr;
        this.c = tL_error;
        this.f = hdVar;
    }

    private final void a() {
        dg2 dg2Var = (dg2) this.b;
        TL_account.Tl_chatThemes tl_chatThemes = (TL_account.Tl_chatThemes) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        of2 of2Var = (of2) this.c;
        cg2 cg2Var = dg2Var.f;
        cg2Var.e = tl_chatThemes.next_offset;
        cg2Var.a = tl_chatThemes.hash;
        cg2Var.b = System.currentTimeMillis();
        ArrayList arrayList3 = (ArrayList) cg2Var.d;
        if (arrayList3 == null) {
            cg2Var.d = new ArrayList(arrayList);
        } else {
            arrayList3.addAll(arrayList);
        }
        if (TextUtils.isEmpty(tl_chatThemes.next_offset)) {
            cg2Var.c = true;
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
            m04 m04Var = (m04) obj;
            HashMap hashMap = dg2Var.e;
            hub hubVar = m04Var.c;
            if (hubVar != null && (str = hubVar.b) == null) {
                str = hubVar.a;
            }
            hashMap.put(str, m04Var);
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift = (TLRPC.TL_chatThemeUniqueGift) obj2;
            dg2Var.r(bh3.n(tL_chatThemeUniqueGift.gift.theme_peer), tL_chatThemeUniqueGift.gift.slug);
        }
        of2Var.onComplete(null);
    }

    private final void b() {
        dh2 dh2Var = (dh2) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        fl6 fl6Var = (fl6) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        ArrayList arrayList3 = (ArrayList) this.c;
        m0a m0aVar = dh2Var.h;
        eh2 eh2Var = dh2Var.E;
        if (eh2Var.o1) {
            dh2Var.s = false;
            dh2Var.d = arrayList;
            dh2Var.e = fl6Var;
            dh2Var.f = arrayList2;
            m0aVar.f(arrayList, null);
            if (!ae2.T(eh2Var.n)) {
                ArrayList arrayList4 = m0aVar.g;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
            }
            int i = dh2Var.r;
            dh2Var.f();
            if (dh2Var.r > i) {
                eh2Var.C0(i);
            }
            if (!m0aVar.e() && dh2Var.r == 0) {
                eh2Var.b.e(false, true);
            }
        }
    }

    private final void c() {
        vx2 vx2Var = (vx2) this.b;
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
                    TLRPC.TL_messages_stickerSet n0 = nv6.d0(vx2Var.r).n0(tL_inputStickerSetID, true);
                    if (n0 == null || n0.documents.size() < 120) {
                        arrayList.add(stickerSetCovered2);
                    }
                }
            }
            if (tL_messages_myStickers.sets.size() == tL_messages_getMyStickers.limit) {
                tL_messages_getMyStickers.offset_id = ((TLRPC.StickerSetCovered) m00.g(1, tL_messages_myStickers.sets)).set.id;
                ConnectionsManager.getInstance(vx2Var.r).sendRequest(tL_messages_getMyStickers, new qn0(vx2Var, arrayList, tL_messages_getMyStickers, (byte) 20));
            }
        }
    }

    private final void d() {
        w94 w94Var = (w94) this.b;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_getFactCheck tL_getFactCheck = (TLRPC.TL_getFactCheck) this.e;
        ArrayList arrayList = (ArrayList) this.f;
        HashMap hashMap = (HashMap) this.c;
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
            v94 v94Var = (v94) arrayList.get(i4);
            Integer num2 = tL_getFactCheck.msg_id.get(i4);
            num2.getClass();
            TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) hashMap2.get(num2);
            vhc vhcVar = (vhc) hashMap.get(v94Var);
            if (tL_factCheck != null && !tL_factCheck.need_check && vhcVar != null) {
                vhcVar.a(tL_factCheck);
                i3++;
                w94Var.d.remove(v94Var);
            }
        }
        if (i3 > 0) {
            or7.f(w94Var.a).k(or7.C3, new Object[0]);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wd7.run():void");
    }

    public wd7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.c = obj5;
    }

    public wd7(Object obj, TLRPC.TL_error tL_error, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = tL_error;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public wd7(TLObject tLObject, fg7 fg7Var, wu0 wu0Var, ym0 ym0Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 4;
        this.d = tLObject;
        this.b = fg7Var;
        this.e = wu0Var;
        this.f = ym0Var;
        this.c = tL_error;
    }

    public wd7(TLRPC.TL_error tL_error, vhc vhcVar, TLObject tLObject, fg7 fg7Var, vhc vhcVar2, byte b) {
        this.a = b;
        this.c = tL_error;
        this.d = vhcVar;
        this.e = tLObject;
        this.b = fg7Var;
        this.f = vhcVar2;
    }

    public wd7(e eVar, String str, TLRPC.TL_error tL_error, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.b = eVar;
        this.d = str;
        this.c = tL_error;
        this.e = tLObject;
        this.f = tLObject2;
    }
}

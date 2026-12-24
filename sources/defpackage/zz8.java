package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_account_confirmSimBindNative;
import org.telegram.tlgen.TLMethod_stickers_createStickerSet;
import org.telegram.ui.Wallet.c;
public final class zz8 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public zz8(jia jiaVar, TLRPC.TL_error tL_error, TLMethod_stickers_createStickerSet tLMethod_stickers_createStickerSet, TLObject tLObject) {
        this.a = (byte) 18;
        this.b = jiaVar;
        this.d = tL_error;
        this.e = tLMethod_stickers_createStickerSet;
        this.c = tLObject;
    }

    private final void a() {
        swa swaVar = (swa) this.b;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        TL_account.inputSimStatus inputsimstatus = (TL_account.inputSimStatus) this.e;
        boolean z = false;
        swaVar.y = false;
        int currentTime = swaVar.getConnectionsManager().getCurrentTime();
        boolean z2 = true;
        if (tLObject instanceof TLRPC.Updates) {
            swaVar.w = 0;
            swaVar.h = currentTime;
            swaVar.P = "ok";
            swaVar.b((TLRPC.Updates) tLObject, "report");
            if (swaVar.c != null && swaVar.c.restricted) {
                swaVar.P = "restricted";
            }
            z = true;
        } else {
            if (tL_error != null) {
                swaVar.v("report error " + tL_error.text);
                String h = uwa.h(tL_error);
                if (h != null) {
                    swaVar.P = h;
                }
                String str = tL_error.text;
                if (str != null && str.startsWith("FLOOD_WAIT_")) {
                    swaVar.s = Math.max(60, Utilities.z(tL_error.text).intValue()) + currentTime;
                } else {
                    int i = tL_error.code;
                    if (i != 400 && i != 403 && !"SIM_BIND_NOT_IN_SCOPE".equals(tL_error.text) && !"SIM_BIND_MOBILE_REQUIRED".equals(tL_error.text)) {
                        swaVar.w = currentTime + 60;
                    } else {
                        z2 = false;
                        z = true;
                    }
                }
            }
            z2 = false;
        }
        if (z) {
            swaVar.f.remove(inputsimstatus);
        }
        swaVar.D();
        cqc cqcVar = swaVar.I;
        if (cqcVar != null && swaVar.H == inputsimstatus.seq) {
            swaVar.I = null;
            swaVar.H = 0L;
            cqcVar.a(Boolean.valueOf(z2));
        }
        if (z) {
            swaVar.m();
        }
    }

    private final void b() {
        swa swaVar = (swa) this.b;
        String str = (String) this.c;
        TL_account.inputSimStatus inputsimstatus = (TL_account.inputSimStatus) this.d;
        gr9 gr9Var = (gr9) this.e;
        TLMethod_account_confirmSimBindNative tLMethod_account_confirmSimBindNative = new TLMethod_account_confirmSimBindNative();
        tLMethod_account_confirmSimBindNative.nonce = str;
        tLMethod_account_confirmSimBindNative.status = inputsimstatus;
        swaVar.getConnectionsManager().sendRequest(tLMethod_account_confirmSimBindNative, new qi2((Object) swaVar, (Object) inputsimstatus, (Object) gr9Var, false, (Object) str, (byte) 5), 2);
    }

    private final void c() {
        o6b o6bVar = (o6b) this.b;
        TLObject tLObject = (TLObject) this.c;
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.d;
        String str = (String) this.e;
        if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
            TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
            if ((tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) && !o6bVar.I && o6bVar.d3 == nftitem && TextUtils.equals(o6bVar.C2, str)) {
                pk7.u1(o6bVar.a).m4(tL_payments_uniqueStarGift.users, false);
                pk7.u1(o6bVar.a).f4(tL_payments_uniqueStarGift.chats, false);
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_payments_uniqueStarGift.gift;
                c.T(nftitem.gift, tL_starGiftUnique);
                nftitem.gift = tL_starGiftUnique;
                o6bVar.m2(str, tL_starGiftUnique, o6bVar.A2);
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zz8.run():void");
    }

    public zz8(byte b, Object obj, Object obj2, Object obj3, TLObject tLObject) {
        this.a = b;
        this.c = tLObject;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
    }

    public zz8(bna bnaVar, TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        this.a = (byte) 22;
        this.b = bnaVar;
        this.d = tL_error;
        this.c = tLObject;
        this.e = str;
    }

    public zz8(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public zz8(Object obj, TLObject tLObject, Object obj2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.c = tLObject;
        this.e = obj2;
        this.d = tL_error;
    }
}

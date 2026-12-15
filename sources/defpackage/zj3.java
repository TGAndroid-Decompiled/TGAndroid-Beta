package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.WalletEngine2;
public final class zj3 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public zj3(nm3 nm3Var, de deVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        this.a = (byte) 0;
        this.c = nm3Var;
        this.d = deVar;
        this.e = tLObject;
        this.f = user;
        this.h = chat;
        this.b = j;
        this.n = tL_error;
        this.r = tL_messages_checkHistoryImportPeer;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.r;
        Object obj2 = this.n;
        Object obj3 = this.h;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        Object obj7 = this.c;
        switch (b) {
            case 0:
                ((nm3) obj7).T3((de) obj6, (TLObject) obj5, (TLRPC.User) obj4, (TLRPC.Chat) obj3, this.b, (TLRPC.TL_error) obj2, (TLRPC.TL_messages_checkHistoryImportPeer) obj);
                return;
            case 1:
                Context context = (Context) obj6;
                rxb rxbVar = (rxb) obj5;
                lk9 lk9Var = new lk9(context, rxbVar, this.b, (byte[]) obj4);
                lk9Var.D0((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) obj7);
                lk9Var.q1 = new fk9((Runnable) obj3, (m41) obj2, context, rxbVar, (Runnable) obj);
                lk9Var.show();
                return;
            case 2:
                p4b p4bVar = (p4b) obj7;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                CharSequence charSequence = (CharSequence) obj;
                p4bVar.getClass();
                boolean z = false;
                ((u11) obj4).c(false);
                ((de) obj6).dismiss();
                if (((TLObject) obj5) instanceof TLRPC.TL_payments_paymentResult) {
                    int i = 0;
                    while (i < tL_starGiftUnique.attributes.size()) {
                        if (tL_starGiftUnique.attributes.get(i) instanceof TL_stars.starGiftAttributeOriginalDetails) {
                            tL_starGiftUnique.attributes.remove(i);
                            i--;
                        }
                        i++;
                    }
                    TL_stars.SavedStarGift savedStarGift = p4bVar.z2;
                    if (savedStarGift != null) {
                        z = savedStarGift.refunded;
                    }
                    p4bVar.k2(tL_starGiftUnique, z, null, null);
                    bm.f3(new hra(p4bVar, tL_starGiftUnique, (byte) 6));
                    return;
                } else if (tL_error != null) {
                    if ("BALANCE_TOO_LOW".equalsIgnoreCase(tL_error.text)) {
                        new v8b(p4bVar.getContext(), p4bVar.H0, this.b, 16, null, new hra(p4bVar, charSequence, (byte) 10), 0L).show();
                        return;
                    }
                    p4bVar.j().g0(tL_error, false);
                    return;
                } else {
                    return;
                }
            case 3:
                afc afcVar = (afc) obj7;
                xa7 xa7Var = (xa7) obj6;
                e31 e31Var = (e31) obj2;
                afcVar.getClass();
                TLRPC.Message message = xa7Var.k;
                message.translatedToLanguage = (String) obj5;
                message.translatedText = qdc.H0((TLRPC.TL_textWithEntities) obj4, (TLRPC.TL_textWithEntities) obj3);
                afcVar.getMessagesStorage().b2(e31Var.a, xa7Var.k);
                afcVar.N.remove(e31Var);
                bm.g3((bj8) obj, Math.max(0L, 400 - (System.currentTimeMillis() - this.b)));
                return;
            default:
                ((WalletEngine2) obj7).lambda$prepareSend$53((byte[]) obj6, (String) obj5, this.b, (byte[]) obj4, (byte[]) obj3, (String) obj2, (lmc) obj);
                return;
        }
    }

    public zj3(p4b p4bVar, u11 u11Var, de deVar, TLObject tLObject, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.TL_error tL_error, long j, CharSequence charSequence) {
        this.a = (byte) 2;
        this.c = p4bVar;
        this.f = u11Var;
        this.d = deVar;
        this.e = tLObject;
        this.h = tL_starGiftUnique;
        this.n = tL_error;
        this.b = j;
        this.r = charSequence;
    }

    public zj3(afc afcVar, xa7 xa7Var, String str, TLRPC.TL_textWithEntities tL_textWithEntities, TLRPC.TL_textWithEntities tL_textWithEntities2, e31 e31Var, bj8 bj8Var, long j) {
        this.a = (byte) 3;
        this.c = afcVar;
        this.d = xa7Var;
        this.e = str;
        this.f = tL_textWithEntities;
        this.h = tL_textWithEntities2;
        this.n = e31Var;
        this.r = bj8Var;
        this.b = j;
    }

    public zj3(Object obj, Object obj2, Object obj3, long j, byte[] bArr, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
        this.f = bArr;
        this.h = obj4;
        this.n = obj5;
        this.r = obj6;
    }
}

package defpackage;

import android.content.Context;
import android.graphics.RectF;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;
public final class ym7 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public ym7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ep7 ep7Var = (ep7) obj2;
                ir2 ir2Var = (ir2) obj;
                if (tL_error == null) {
                    ep7Var.Z3((TLRPC.Updates) tLObject, false);
                    if (ir2Var != null) {
                        cm.f3(ir2Var);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                cm.f3(new ln7((jy7) obj2, tLObject, (cd5) obj, (byte) 12));
                return;
            case 2:
                pz7 pz7Var = (pz7) obj2;
                pz7Var.getClass();
                cm.f3(new ln7(pz7Var, tLObject, (TL_feed.TL_feed_setInterestCategories) obj, (byte) 13));
                return;
            case 3:
                ((pf8) obj2).a(tL_error, (TLRPC.TL_secureValue) tLObject, (TLRPC.TL_secureValue) obj);
                return;
            case 4:
                cm.f3(new yf8((hg8) obj2, tL_error, (TL_account.verifyPhone) obj, (byte) 1));
                return;
            case 5:
                p pVar = (p) obj2;
                TLObject tLObject2 = (TLObject) obj;
                pVar.getClass();
                if (tLObject instanceof TLRPC.TL_payments_validatedRequestedInfo) {
                    cm.f3(new j18(pVar, (TLRPC.TL_payments_validatedRequestedInfo) tLObject, (byte) 26));
                    return;
                } else {
                    cm.f3(new mh8(pVar, tL_error, tLObject2, (byte) 1));
                    return;
                }
            case 6:
                p pVar2 = (p) obj2;
                TLRPC.TL_payments_sendPaymentForm tL_payments_sendPaymentForm = (TLRPC.TL_payments_sendPaymentForm) obj;
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.TL_payments_paymentResult) {
                        yvc yvcVar = pVar2.g1;
                        if (yvcVar != null) {
                            yvcVar.a((TLRPC.TL_payments_paymentResult) tLObject);
                            return;
                        }
                        TLRPC.Updates updates = ((TLRPC.TL_payments_paymentResult) tLObject).updates;
                        TLRPC.Message[] messageArr = new TLRPC.Message[1];
                        int size = updates.updates.size();
                        int i = 0;
                        while (true) {
                            if (i < size) {
                                TLRPC.Update update = updates.updates.get(i);
                                if (update instanceof TL_update.TL_updateNewMessage) {
                                    messageArr[0] = ((TL_update.TL_updateNewMessage) update).message;
                                } else if (update instanceof TL_update.TL_updateNewChannelMessage) {
                                    messageArr[0] = ((TL_update.TL_updateNewChannelMessage) update).message;
                                } else {
                                    i++;
                                }
                            }
                        }
                        pVar2.getMessagesController().Z3(updates, false);
                        cm.f3(new j18(pVar2, messageArr, (byte) 27));
                        return;
                    } else if (tLObject instanceof TLRPC.TL_payments_paymentVerificationNeeded) {
                        cm.f3(new j18(pVar2, (TLRPC.TL_payments_paymentVerificationNeeded) tLObject, (byte) 28));
                        return;
                    } else {
                        return;
                    }
                }
                f42 f42Var = pVar2.i1;
                if (f42Var == null || !((Boolean) f42Var.a(tL_error)).booleanValue()) {
                    cm.f3(new yf8(pVar2, tL_error, tL_payments_sendPaymentForm, (byte) 4));
                    return;
                }
                return;
            case 7:
                cm.f3(new j37((p) obj2, tLObject, tL_error, (TL_account.getTmpPassword) obj, (byte) 19));
                return;
            case 8:
                sl8 sl8Var = (sl8) obj2;
                urb urbVar = (urb) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    ep7.s1(sl8Var.x.g2).Z3((TLRPC.Updates) tLObject, false);
                }
                cm.f3(new ll8(urbVar, (byte) 0));
                return;
            case 9:
                cm.f3(new yf8((jy8) obj2, (iy8) obj, tLObject, (byte) 16));
                return;
            case 10:
                wy8 wy8Var = (wy8) obj2;
                wy8Var.getClass();
                cm.f3(new j37(wy8Var, tL_error, tLObject, (TL_stars.updatePaidMessagesPrice) obj, (byte) 26));
                return;
            case 11:
                cm.f3(new j37((PrivacyControlActivity) obj2, tL_error, tLObject, (boolean[]) obj, (byte) 28));
                return;
            case 12:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                privacySettingsActivity.getClass();
                cm.f3(new ik8(privacySettingsActivity, (f3c) obj, (byte) 29));
                return;
            case 13:
                RectF rectF = ProfileActivity.v7;
                cm.f3(new y49((Object) ((ProfileActivity) obj2), tLObject, (Object) ((TLRPC.TL_username) obj), tL_error, (byte) 1));
                return;
            case 14:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                RectF rectF2 = ProfileActivity.v7;
                profileActivity.getClass();
                cm.f3(new y49(profileActivity, tLObject, tL_error, (int[]) obj, (byte) 3, (byte) 0));
                return;
            case 15:
                ProfileActivity profileActivity2 = (ProfileActivity) obj2;
                RectF rectF3 = ProfileActivity.v7;
                profileActivity2.getClass();
                cm.f3(new y49(profileActivity2, tL_error, tLObject, (String) obj, (byte) 0));
                return;
            case 16:
                cm.f3(new y49((Object) ((k79) obj2), tLObject, (Object) ((TLRPC.TL_username) obj), tL_error, (byte) 6));
                return;
            case 17:
                cm.f3(new yf8((mxa) obj2, tL_error, (e) obj, (byte) 22));
                return;
            case 18:
                cm.f3(new es9((r7a) obj2, tLObject, (String) obj, (byte) 11));
                return;
            case 19:
                cm.f3(new es9((r7a) obj2, tLObject, (TLRPC.ChatFull) obj, (byte) 12));
                return;
            case 20:
                cm.f3(new y49((Object) ((caa) obj2), tLObject, (Object) ((ArrayList) obj), tL_error, (byte) 15));
                return;
            case 21:
                noa noaVar = (noa) obj2;
                as1 as1Var = (as1) obj;
                if (tLObject != null) {
                    noaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    if (as1Var != null) {
                        cm.f3(as1Var);
                        return;
                    }
                    return;
                }
                noaVar.getClass();
                return;
            case 22:
                cm.f3(new es9((yra) obj2, tL_error, (TLRPC.TL_authorization) obj, (byte) 23));
                return;
            case 23:
                cm.f3(new es9((zra) obj2, tL_error, (TLRPC.TL_authorization) obj, (byte) 24));
                return;
            case 24:
                cm.f3(new y49((bsa) obj2, tLObject, tL_error, (ic1) obj, (byte) 24, (byte) 0));
                return;
            case 25:
                ata ataVar = (ata) obj2;
                ataVar.getClass();
                cm.f3(new y49(ataVar, tL_error, tLObject, (String) obj, (byte) 25));
                return;
            case 26:
                cm.f3(new gka((ata) obj2, (TLRPC.TL_attachMenuBot) obj, (byte) 9));
                return;
            case 27:
                cm.f3(new gka((tva) obj2, tLObject, (Context) obj));
                return;
            case 28:
                pcb pcbVar = (pcb) obj2;
                ee eeVar = (ee) obj;
                if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    ep7.s1(pcbVar.a).k4(tL_payments_uniqueStarGift.users, false);
                    ep7.s1(pcbVar.a).d4(tL_payments_uniqueStarGift.chats, false);
                    if (tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        cm.f3(new gab(pcbVar, tL_payments_uniqueStarGift, (byte) 2));
                        return;
                    }
                }
                cm.f3(new gab(eeVar, tL_error, (byte) 3));
                return;
            default:
                cm.f3(new r9b((pcb) obj2, tLObject, (eza) obj, tL_error, (byte) 0));
                return;
        }
    }
}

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
public final class zm7 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public zm7(Object obj, Object obj2, byte b) {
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
                gl.d3(new oe7((cn7) obj2, tLObject, (s45) obj, (byte) 9));
                return;
            case 1:
                zn7 zn7Var = (zn7) obj2;
                zn7Var.getClass();
                gl.d3(new oe7(zn7Var, tLObject, (TL_feed.TL_feed_setInterestCategories) obj, (byte) 10));
                return;
            case 2:
                ((g28) obj2).a(tL_error, (TLRPC.TL_secureValue) tLObject, (TLRPC.TL_secureValue) obj);
                return;
            case 3:
                gl.d3(new oe7((v28) obj2, tL_error, (TL_account.verifyPhone) obj, (byte) 25));
                return;
            case 4:
                p pVar = (p) obj2;
                TLObject tLObject2 = (TLObject) obj;
                pVar.getClass();
                if (tLObject instanceof TLRPC.TL_payments_validatedRequestedInfo) {
                    gl.d3(new b48(pVar, (TLRPC.TL_payments_validatedRequestedInfo) tLObject, (byte) 0));
                    return;
                } else {
                    gl.d3(new a48(pVar, tL_error, tLObject2, (byte) 1));
                    return;
                }
            case 5:
                p pVar2 = (p) obj2;
                TLRPC.TL_payments_sendPaymentForm tL_payments_sendPaymentForm = (TLRPC.TL_payments_sendPaymentForm) obj;
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.TL_payments_paymentResult) {
                        gfc gfcVar = pVar2.d1;
                        if (gfcVar != null) {
                            gfcVar.a((TLRPC.TL_payments_paymentResult) tLObject);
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
                        pVar2.getMessagesController().Y3(updates, false);
                        gl.d3(new b48(pVar2, messageArr, (byte) 1));
                        return;
                    } else if (tLObject instanceof TLRPC.TL_payments_paymentVerificationNeeded) {
                        gl.d3(new b48(pVar2, (TLRPC.TL_payments_paymentVerificationNeeded) tLObject, (byte) 2));
                        return;
                    } else {
                        return;
                    }
                }
                u12 u12Var = pVar2.f1;
                if (u12Var == null || !((Boolean) u12Var.a(tL_error)).booleanValue()) {
                    gl.d3(new oe7(pVar2, tL_error, tL_payments_sendPaymentForm, (byte) 28));
                    return;
                }
                return;
            case 6:
                gl.d3(new sz6((p) obj2, tLObject, tL_error, (TL_account.getTmpPassword) obj, (byte) 17));
                return;
            case 7:
                h88 h88Var = (h88) obj2;
                ocb ocbVar = (ocb) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    ce7.s1(h88Var.x.m2).Y3((TLRPC.Updates) tLObject, false);
                }
                gl.d3(new z78(ocbVar, (byte) 0));
                return;
            case 8:
                gl.d3(new a88((wk8) obj2, (vk8) obj, tLObject, (byte) 9));
                return;
            case 9:
                kl8 kl8Var = (kl8) obj2;
                kl8Var.getClass();
                gl.d3(new sz6(kl8Var, tL_error, tLObject, (TL_stars.updatePaidMessagesPrice) obj, (byte) 24));
                return;
            case 10:
                gl.d3(new sz6((PrivacyControlActivity) obj2, tL_error, tLObject, (boolean[]) obj, (byte) 26));
                return;
            case 11:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                privacySettingsActivity.getClass();
                gl.d3(new wp8(privacySettingsActivity, (lnb) obj, (byte) 0));
                return;
            case 12:
                RectF rectF = ProfileActivity.Z6;
                gl.d3(new sz6((ProfileActivity) obj2, tLObject, (TLRPC.TL_username) obj, tL_error, (byte) 29));
                return;
            case 13:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                RectF rectF2 = ProfileActivity.Z6;
                profileActivity.getClass();
                gl.d3(new rr8(profileActivity, tLObject, tL_error, (int[]) obj, (byte) 0));
                return;
            case 14:
                ProfileActivity profileActivity2 = (ProfileActivity) obj2;
                RectF rectF3 = ProfileActivity.Z6;
                profileActivity2.getClass();
                gl.d3(new rr8((e) profileActivity2, tL_error, tLObject, (String) obj, (byte) 2));
                return;
            case 15:
                gl.d3(new rr8((Object) ((ut8) obj2), tLObject, (Object) ((TLRPC.TL_username) obj), tL_error, (byte) 4));
                return;
            case 16:
                gl.d3(new a88((pia) obj2, tL_error, (e) obj, (byte) 15));
                return;
            case 17:
                gl.d3(new a88((of9) obj2, tLObject, (String) obj, (byte) 24));
                return;
            case 18:
                gl.d3(new hp9((ot9) obj2, tLObject, (String) obj, (byte) 4));
                return;
            case 19:
                gl.d3(new hp9((ot9) obj2, tLObject, (TLRPC.ChatFull) obj, (byte) 5));
                return;
            case 20:
                gl.d3(new rr8((Object) ((wv9) obj2), tLObject, (Object) ((ArrayList) obj), tL_error, (byte) 13));
                return;
            case 21:
                eaa eaaVar = (eaa) obj2;
                aq1 aq1Var = (aq1) obj;
                if (tLObject != null) {
                    eaaVar.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    if (aq1Var != null) {
                        gl.d3(aq1Var);
                        return;
                    }
                    return;
                }
                eaaVar.getClass();
                return;
            case 22:
                gl.d3(new hp9((Object) ((gda) obj2), tL_error, (TLObject) ((TLRPC.TL_authorization) obj), (byte) 16));
                return;
            case 23:
                gl.d3(new hp9((Object) ((hda) obj2), tL_error, (TLObject) ((TLRPC.TL_authorization) obj), (byte) 17));
                return;
            case 24:
                gl.d3(new rr8((jda) obj2, tLObject, tL_error, (fa1) obj, (byte) 22));
                return;
            case 25:
                gl.d3(new x9a((gea) obj2, (TLRPC.TL_attachMenuBot) obj, (byte) 4));
                return;
            case 26:
                gea geaVar = (gea) obj2;
                geaVar.getClass();
                gl.d3(new rr8((e) geaVar, tL_error, tLObject, (String) obj, (byte) 23));
                return;
            case 27:
                gl.d3(new x9a((xga) obj2, tLObject, (Context) obj));
                return;
            case 28:
                kxa kxaVar = (kxa) obj2;
                hd hdVar = (hd) obj;
                if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    ce7.s1(kxaVar.a).j4(tL_payments_uniqueStarGift.users, false);
                    ce7.s1(kxaVar.a).c4(tL_payments_uniqueStarGift.chats, false);
                    if (tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        gl.d3(new x9a(kxaVar, tL_payments_uniqueStarGift, (byte) 24));
                        return;
                    }
                }
                gl.d3(new x9a(hdVar, tL_error, (byte) 25));
                return;
            default:
                gl.d3(new rr8((Object) ((kxa) obj2), tLObject, (Object) ((hp9) obj), tL_error, (byte) 28));
                return;
        }
    }
}

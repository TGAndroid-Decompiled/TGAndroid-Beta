package defpackage;

import android.content.Context;
import android.graphics.RectF;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_account_getTmpPassword;
import org.telegram.tlgen.TLMethod_account_verifyPhone;
import org.telegram.tlgen.TLMethod_channels_updatePaidMessagesPrice;
import org.telegram.tlgen.TLMethod_feed_setInterestCategories;
import org.telegram.tlgen.TLMethod_payments_sendPaymentForm;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;
public final class ze7 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public ze7(Object obj, Object obj2, byte b) {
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
                bm.g3(new vn6((pk7) obj2, tLObject, (ArrayList) obj, (byte) 25));
                return;
            case 1:
                pk7 pk7Var = (pk7) obj2;
                bq2 bq2Var = (bq2) obj;
                if (tL_error == null) {
                    pk7Var.b4((TLRPC.Updates) tLObject, false);
                    if (bq2Var != null) {
                        bm.g3(bq2Var);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                bm.g3(new ki7((jt7) obj2, tLObject, (w85) obj, (byte) 14));
                return;
            case 3:
                bm.g3(new ki7((su7) obj2, tLObject, (ou7) obj, (byte) 15));
                return;
            case 4:
                su7 su7Var = (su7) obj2;
                su7Var.getClass();
                bm.g3(new ki7(su7Var, tLObject, (TLMethod_feed_setInterestCategories) obj, (byte) 16));
                return;
            case 5:
                ((pa8) obj2).a(tL_error, (TLRPC.TL_secureValue) tLObject, (TLRPC.TL_secureValue) obj);
                return;
            case 6:
                bm.g3(new w38((fb8) obj2, tL_error, (TLMethod_account_verifyPhone) obj, (byte) 4));
                return;
            case 7:
                p pVar = (p) obj2;
                TLObject tLObject2 = (TLObject) obj;
                pVar.getClass();
                if (tLObject instanceof TLRPC.TL_payments_validatedRequestedInfo) {
                    bm.g3(new b08(pVar, (TLRPC.TL_payments_validatedRequestedInfo) tLObject, (byte) 19));
                    return;
                } else {
                    bm.g3(new kc8(pVar, tL_error, tLObject2, (byte) 1));
                    return;
                }
            case 8:
                p pVar2 = (p) obj2;
                TLMethod_payments_sendPaymentForm tLMethod_payments_sendPaymentForm = (TLMethod_payments_sendPaymentForm) obj;
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.TL_payments_paymentResult) {
                        cqc cqcVar = pVar2.d1;
                        if (cqcVar != null) {
                            cqcVar.a((TLRPC.TL_payments_paymentResult) tLObject);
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
                        pVar2.getMessagesController().b4(updates, false);
                        bm.g3(new b08(pVar2, messageArr, (byte) 20));
                        return;
                    } else if (tLObject instanceof TLRPC.TL_payments_paymentVerificationNeeded) {
                        bm.g3(new b08(pVar2, (TLRPC.TL_payments_paymentVerificationNeeded) tLObject, (byte) 21));
                        return;
                    } else {
                        return;
                    }
                }
                w22 w22Var = pVar2.f1;
                if (w22Var == null || !((Boolean) w22Var.a(tL_error)).booleanValue()) {
                    bm.g3(new w38(pVar2, tL_error, tLMethod_payments_sendPaymentForm, (byte) 7));
                    return;
                }
                return;
            case 9:
                bm.g3(new h67((p) obj2, tLObject, tL_error, (TLMethod_account_getTmpPassword) obj, (byte) 16));
                return;
            case 10:
                qg8 qg8Var = (qg8) obj2;
                bmb bmbVar = (bmb) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    pk7.u1(qg8Var.x.d2).b4((TLRPC.Updates) tLObject, false);
                }
                bm.g3(new jg8(bmbVar, (byte) 0));
                return;
            case 11:
                bm.g3(new w38((it8) obj2, (ht8) obj, tLObject, (byte) 19));
                return;
            case 12:
                vt8 vt8Var = (vt8) obj2;
                vt8Var.getClass();
                bm.g3(new h67(vt8Var, tL_error, tLObject, (TLMethod_channels_updatePaidMessagesPrice) obj, (byte) 23));
                return;
            case 13:
                bm.g3(new h67((PrivacyControlActivity) obj2, tL_error, tLObject, (boolean[]) obj, (byte) 25));
                return;
            case 14:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                privacySettingsActivity.getClass();
                bm.g3(new vk8(privacySettingsActivity, (kxb) obj, (byte) 21));
                return;
            case 15:
                RectF rectF = ProfileActivity.g7;
                bm.g3(new h67((ProfileActivity) obj2, tLObject, (TLRPC.TL_username) obj, tL_error, (byte) 28));
                return;
            case 16:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                RectF rectF2 = ProfileActivity.g7;
                profileActivity.getClass();
                bm.g3(new zz8(profileActivity, tLObject, tL_error, (int[]) obj, (byte) 0));
                return;
            case 17:
                ProfileActivity profileActivity2 = (ProfileActivity) obj2;
                RectF rectF3 = ProfileActivity.g7;
                profileActivity2.getClass();
                bm.g3(new h67(profileActivity2, tL_error, tLObject, (String) obj, (byte) 27));
                return;
            case 18:
                bm.g3(new zz8((Object) ((f29) obj2), tLObject, (Object) ((TLRPC.TL_username) obj), tL_error, (byte) 3));
                return;
            case 19:
                bm.g3(new w38((mra) obj2, tL_error, (e) obj, (byte) 25));
                return;
            case 20:
                bm.g3(new za9((y1a) obj2, tLObject, (String) obj, (byte) 14));
                return;
            case 21:
                bm.g3(new za9((y1a) obj2, tLObject, (TLRPC.ChatFull) obj, (byte) 15));
                return;
            case 22:
                bm.g3(new zz8((Object) ((h4a) obj2), tLObject, (Object) ((ArrayList) obj), tL_error, (byte) 12));
                return;
            case 23:
                pia piaVar = (pia) obj2;
                br1 br1Var = (br1) obj;
                if (tLObject != null) {
                    piaVar.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                    if (br1Var != null) {
                        bm.g3(br1Var);
                        return;
                    }
                    return;
                }
                piaVar.getClass();
                return;
            case 24:
                bm.g3(new za9((zla) obj2, tL_error, (TLRPC.TL_authorization) obj, (byte) 26));
                return;
            case 25:
                bm.g3(new za9((ama) obj2, tL_error, (TLRPC.TL_authorization) obj, (byte) 27));
                return;
            case 26:
                bm.g3(new zz8((cma) obj2, tLObject, tL_error, (ob1) obj, (byte) 21));
                return;
            case 27:
                bna bnaVar = (bna) obj2;
                bnaVar.getClass();
                bm.g3(new zz8(bnaVar, tL_error, tLObject, (String) obj));
                return;
            case 28:
                bm.g3(new qma((bna) obj2, (TLRPC.TL_attachMenuBot) obj, (byte) 0));
                return;
            default:
                bm.g3(new qma((tpa) obj2, tLObject, (Context) obj));
                return;
        }
    }
}

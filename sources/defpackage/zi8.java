package defpackage;

import android.graphics.RectF;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.tlgen.TLMethod_account_setAccountTTL;
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.tlgen.TLMethod_messages_sendQuickReplyMessages;
import org.telegram.tlgen.TLMethod_payments_canPurchaseStore;
import org.telegram.tlgen.TLMethod_phone_getGroupCallStreamRtmpUrl;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;
public final class zi8 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public zi8(f38 f38Var, Object obj, String str, byte b) {
        this.a = b;
        this.b = f38Var;
        this.d = obj;
        this.c = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        fi7 fi7Var = null;
        r1 = null;
        r1 = null;
        un1 un1Var = null;
        fi7Var = null;
        boolean z = true;
        switch (this.a) {
            case 0:
                p pVar = (p) this.b;
                pVar.getClass();
                cn.g3(new tz7((Object) pVar, tL_error, (Object) tLObject, (Object) ((String) this.c), (TLObject) ((TLMethod_account_getPassword) this.d), (byte) 4));
                return;
            case 1:
                cn.g3(new yb7((en8) this.b, tLObject, (TL_stories.StoryItem) this.c, (kyc) this.d, (byte) 19));
                return;
            case 2:
                cn.g3(new yb7((ds8) this.b, tLObject, (hwc) this.c, (TLRPC.Photo) this.d, (byte) 23));
                return;
            case 3:
                cn.g3(new tz7((Object) ((r49) this.b), tLObject, (Object) ((TLRPC.UserFull) this.c), (Object) ((TL_account.TL_birthday) this.d), tL_error, (byte) 10));
                return;
            case 4:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                privacySettingsActivity.getClass();
                cn.g3(new yb7(privacySettingsActivity, (ef) this.c, tLObject, (TLMethod_account_setAccountTTL) this.d, (byte) 27));
                return;
            case 5:
                c89 c89Var = (c89) this.d;
                RectF rectF = ProfileActivity.o7;
                cn.g3(new tz7((Object) ((ProfileActivity) this.b), tLObject, (Object) ((TLRPC.TL_username) this.c), (Object) c89Var, tL_error, (byte) 13));
                return;
            case 6:
                TLRPC.User user = (TLRPC.User) this.d;
                RectF rectF2 = ProfileActivity.o7;
                cn.g3(new tz7((Object) ((ProfileActivity) this.b), tLObject, (Object) ((String) this.c), (Object) user, tL_error, (byte) 12));
                return;
            case 7:
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.d;
                RectF rectF3 = ProfileActivity.o7;
                cn.g3(new tz7((Object) ((ProfileActivity) this.b), tLObject, (Object) ((TLRPC.UserFull) this.c), (Object) tL_birthday, tL_error, (byte) 14));
                return;
            case 8:
                cn.g3(new q69((k89) this.b, tLObject, (hwc) this.c, (TLRPC.Photo) this.d, (byte) 3));
                return;
            case 9:
                cn.g3(new tz7((Object) ((vi9) this.b), tLObject, (Object) ((ArrayList) this.c), (Object) ((TLMethod_messages_sendQuickReplyMessages) this.d), tL_error, (byte) 17));
                return;
            case 10:
                cn.g3(new q69(tLObject, (HashMap) this.b, (f65) this.c, (j65) this.d, (byte) 11));
                return;
            case 11:
                cn.g3(new tz7((Object) ((nka) this.b), tL_error, (Object) tLObject, (Object) ((TwoStepVerificationActivity) this.c), (TLObject) ((TLRPC.User) this.d), (byte) 21));
                return;
            case 12:
                cn.g3(new tz7((nna) this.b, tLObject, (TLRPC.TL_inputStorePaymentGiftPremium) this.c, tL_error, (TLMethod_payments_canPurchaseStore) this.d, (byte) 23));
                return;
            case 13:
                cn.g3(new q69((f38) ((eqa) this.b), tLObject, (Object) ((qpa) this.d), (String) this.c, (byte) 17));
                return;
            case 14:
                eqa eqaVar = (eqa) this.b;
                e eVar = (e) this.c;
                TLMethod_messages_editMessage tLMethod_messages_editMessage = (TLMethod_messages_editMessage) this.d;
                if (tL_error == null) {
                    eqaVar.getMessagesController().d4((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    cn.g3(new lpa(eqaVar, tL_error, eVar, tLMethod_messages_editMessage, (byte) 1));
                    return;
                }
            case 15:
                cn.g3(new joa((eqa) this.b, (String) this.c, (List) this.d, (byte) 1));
                return;
            case 16:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                sessionsActivity.getClass();
                cn.g3(new q69(sessionsActivity, (ef) this.c, tL_error, (TLRPC.TL_authorization) this.d, (byte) 21));
                return;
            case 17:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                sessionsActivity2.getClass();
                cn.g3(new q69(sessionsActivity2, (ef) this.c, tL_error, (TLRPC.TL_webAuthorization) this.d, (byte) 20));
                return;
            case 18:
                cn.g3(new q69(tLObject, (boolean[]) this.b, (uw0) this.c, (TLRPC.UserFull) this.d, (byte) 24));
                return;
            case 19:
                Utilities.d.b(new tz7((byte) 27, (m4b) this.b, tLObject, (HashSet) this.c, (sta) this.d, tL_error));
                return;
            case 20:
                meb mebVar = (meb) this.b;
                l31 l31Var = (l31) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                if (tLObject instanceof TLRPC.Updates) {
                    pq7.v1(mebVar.a).d4((TLRPC.Updates) tLObject, false);
                    cn.g3(new sta(mebVar, l31Var, tL_starGiftUnique, (byte) 13));
                    return;
                } else if (tL_error != null) {
                    if (tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                        cn.g3(new wya(mebVar, l31Var, Long.parseLong(tL_error.text.substring(26)), (byte) 1));
                        return;
                    } else {
                        cn.g3(new sta(mebVar, l31Var, tL_error, (byte) 14));
                        return;
                    }
                } else {
                    return;
                }
            case 21:
                meb mebVar2 = (meb) this.b;
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) this.c;
                ef efVar = (ef) this.d;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    pq7.v1(mebVar2.a).o4(messages_messages.users, false);
                    pq7.v1(mebVar2.a).h4(messages_messages.chats, false);
                    int i = 0;
                    while (true) {
                        if (i < messages_messages.messages.size()) {
                            TLRPC.Message message = messages_messages.messages.get(i);
                            if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.id == tL_messageActionStarGift.upgrade_msg_id) {
                                fi7Var = new fi7(mebVar2.a, message, false, false);
                                fi7Var.Z5();
                            } else {
                                i++;
                            }
                        }
                    }
                }
                if (fi7Var != null) {
                    cn.g3(new sta(mebVar2, efVar, fi7Var, (byte) 18));
                    return;
                } else {
                    cn.g3(new ge(efVar, (byte) 7));
                    return;
                }
            case 22:
                cn.g3(new q69((f38) ((meb) this.b), tLObject, (Object) ((TL_wallet.nftItem) this.d), (String) this.c, (byte) 29));
                return;
            case 23:
                cn.g3(new vfb((ygb) this.b, tL_error, (dyc) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d));
                return;
            case 24:
                cn.g3(new tz7((Object) ((ygb) this.b), tL_error, (Object) ((g55) this.c), (Object) tLObject, (TLObject) ((TLRPC.TL_inputInvoiceStars) this.d), (byte) 29));
                return;
            case 25:
                cn.g3(new tz7((Object) ((ygb) this.b), tL_error, (Object) ((ej2) this.c), (Object) tLObject, (TLObject) ((TLRPC.TL_inputInvoiceStars) this.d), (byte) 28));
                return;
            case 26:
                xkb xkbVar = (xkb) this.b;
                String str = (String) this.c;
                lz lzVar = (lz) this.d;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        JSONObject jSONObject = new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data);
                        ykb ykbVar = xkbVar.r;
                        byte b = ykbVar.i;
                        if (ykbVar != xkbVar.x.x) {
                            z = false;
                        }
                        un1Var = llb.m0(jSONObject, b, z);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(xkbVar.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                cn.g3(new bbb(xkbVar, un1Var, str, lzVar, (byte) 5));
                return;
            case 27:
                cn.g3(new vfb((iob) this.b, (String) this.c, tL_error, tLObject, (TextView) this.d));
                return;
            case 28:
                cn.g3(new vfb((rtb) this.b, (ef) this.c, tLObject, (TLMethod_phone_getGroupCallStreamRtmpUrl) this.d, tL_error, (byte) 7));
                return;
            default:
                cn.g3(new vfb((dzb) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error, (byte) 8));
                return;
        }
    }

    public zi8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}

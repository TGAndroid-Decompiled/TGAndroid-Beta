package defpackage;

import android.app.Activity;
import android.os.SystemClock;
import android.util.LongSparseArray;
import java.io.File;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_account_sendVerifyPhoneCode;
import org.telegram.tlgen.TLMethod_account_setGlobalPrivacySettings;
import org.telegram.tlgen.TLMethod_account_verifyEmail;
import org.telegram.tlgen.TLMethod_channels_editCreator_layer222;
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.tlgen.TLMethod_messages_getAttachedStickers;
import org.telegram.tlgen.TLMethod_messages_getFactCheck;
import org.telegram.tlgen.TLMethod_messages_getStickers;
import org.telegram.tlgen.TLMethod_messages_requestEncryption;
import org.telegram.tlgen.TLMethod_messages_requestUrlAuth;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class ww0 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ww0(ev6 ev6Var, String str, String str2, String str3) {
        this.a = (byte) 8;
        this.b = ev6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        et7 messagesStorage;
        byte b = this.a;
        TLRPC.TL_messages_exportedChatInvite tL_messages_exportedChatInvite = null;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.e;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                cn.g3(new fo7((my0) obj4, tLObject, (jy0) obj3, (String) obj2, (String) obj, (byte) 6));
                return;
            case 1:
                my0 my0Var = (my0) obj4;
                my0Var.getClass();
                cn.g3(new gm7((Object) my0Var, (Object) tLObject, (Object) ((TLMethod_messages_requestUrlAuth) obj3), (String) obj2, (TLObject) tL_error, (Object) ((String) obj), (byte) 3));
                return;
            case 2:
                vi1 vi1Var = (vi1) obj4;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj3;
                boolean[] zArr = (boolean[]) obj2;
                ef efVar = (ef) obj;
                aj1 aj1Var = vi1Var.a.n;
                if (tL_error == null) {
                    tL_messages_exportedChatInvite = (TLRPC.TL_messages_exportedChatInvite) tLObject;
                    for (int i = 0; i < tL_messages_exportedChatInvite.users.size(); i++) {
                        TLRPC.User user = tL_messages_exportedChatInvite.users.get(i);
                        if (aj1Var.E0 == null) {
                            aj1Var.E0 = new HashMap();
                        }
                        aj1Var.E0.put(Long.valueOf(user.id), user);
                    }
                }
                cn.g3(new fo7(vi1Var, tL_chatInviteExported, tL_messages_exportedChatInvite, zArr, efVar, (byte) 14));
                return;
            case 3:
                cn.g3(new dr1((te2) obj4, (ef[]) obj3, (TLRPC.Chat) obj2, (jp5) obj, (byte) 8));
                return;
            case 4:
                cn.g3(new fo7((byte) 23, (di2) obj4, (TLRPC.TL_inputCheckPasswordSRP) obj3, (TwoStepVerificationActivity) obj2, (TLMethod_channels_editCreator_layer222) obj, tL_error));
                return;
            case 5:
                cn.g3(new fo7((fg4) obj4, tLObject, (TLMethod_messages_getFactCheck) obj3, (ArrayList) obj2, (HashMap) obj, (byte) 29));
                return;
            case 6:
                cn.g3(new gm7((c95) obj4, (ef) obj3, tLObject, (fl7) obj2, (kyc) obj, tL_error, (byte) 11));
                return;
            case 7:
                sq6 sq6Var = (sq6) obj4;
                rq6 rq6Var = (rq6) obj3;
                int[] iArr = (int[]) obj2;
                TLMethod_messages_editMessage tLMethod_messages_editMessage = (TLMethod_messages_editMessage) obj;
                if (tL_error != null) {
                    if (tL_error.text.equals("MESSAGE_ID_INVALID")) {
                        sq6Var.b.remove(rq6Var);
                        sq6Var.a.l(rq6Var.a);
                        sq6Var.l(rq6Var, 1);
                        sq6Var.J.delete(iArr[0]);
                        cn.g3(new nq6(sq6Var, rq6Var, (byte) 1));
                        return;
                    }
                    return;
                }
                if ((tLMethod_messages_editMessage.flags & 8) != 0) {
                    rq6Var.g = tLMethod_messages_editMessage.media.proximity_notification_radius;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                boolean z = false;
                for (int i2 = 0; i2 < updates.updates.size(); i2++) {
                    TLRPC.Update update = updates.updates.get(i2);
                    if (update instanceof TL_update.TL_updateEditMessage) {
                        rq6Var.h.k = ((TL_update.TL_updateEditMessage) update).message;
                    } else if (update instanceof TL_update.TL_updateEditChannelMessage) {
                        rq6Var.h.k = ((TL_update.TL_updateEditChannelMessage) update).message;
                    }
                    z = true;
                }
                if (z) {
                    sq6Var.l(rq6Var, 0);
                }
                sq6Var.getMessagesController().d4(updates, false);
                return;
            case 8:
                ev6 ev6Var = (ev6) obj4;
                ev6Var.getClass();
                cn.g3(new p75((byte) 16, ev6Var, (String) obj2, (String) obj, (String) obj3, tL_error));
                return;
            case 9:
                cn.g3(new gm7((ve7) obj4, (String) obj2, tL_error, tLObject, (pq7) obj3, (et7) obj));
                return;
            case 10:
                pq7 pq7Var = (pq7) obj4;
                g8c g8cVar = (g8c) obj3;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) obj;
                String str = (String) obj2;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject;
                File e = ejd.e(g8cVar.b);
                if (wallPaper != null) {
                    try {
                        ok4 fileLoader = pq7Var.getFileLoader();
                        TLRPC.Document document = wallPaper.document;
                        fileLoader.getClass();
                        cn.E(e, ok4.M(document, null, true, true));
                    } catch (Exception unused) {
                    }
                }
                cn.g3(new gm7(pq7Var, wallPaper, tL_wallPaperSettings, g8cVar, e, str, (byte) 0));
                return;
            case 11:
                pq7 pq7Var2 = (pq7) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                TLRPC.User user2 = (TLRPC.User) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i3 = tL_messages_affectedHistory.offset;
                    if (i3 > 0) {
                        pq7Var2.i0(chat, user2, chat2, i3);
                    }
                    pq7Var2.a4(tL_messages_affectedHistory.pts, tL_messages_affectedHistory.pts_count, chat.id);
                    return;
                }
                return;
            case 12:
                cn.g3(new gm7((j28) obj4, (f28) obj3, tLObject, tL_error, (ArrayList) obj, (String) obj2, (byte) 26));
                return;
            case 13:
                cn.g3(new gm7((wh8) obj4, tL_error, (String) obj2, (dh8) obj3, tLObject, (TLMethod_account_sendVerifyPhoneCode) obj));
                return;
            case 14:
                cn.g3(new tz7((Object) ((hh8) obj4), tL_error, (Object) ((x28) obj3), (Object) ((ct4) obj2), (TLObject) ((TLMethod_account_verifyEmail) obj), (byte) 2));
                return;
            case 15:
                cn.g3(new tz7((byte) 5, (jn8) obj4, (rpb) obj3, (TL_stories.StoryItem) obj2, (utb) obj, tL_error));
                return;
            case 16:
                cn.g3(new tz7((Object) ((PrivacyControlActivity) obj4), tL_error, (Object) ((boolean[]) obj3), (Object) ((TLRPC.GlobalPrivacySettings) obj2), (TLObject) ((TLMethod_account_setGlobalPrivacySettings) obj), (byte) 9));
                return;
            case 17:
                cn.g3(new gm7((gt9) obj4, tLObject, (CharSequence) obj3, tL_error, (byte[]) obj, (String) obj2, (byte) 28));
                return;
            case 18:
                cn.g3(new tz7(tLObject, (HashMap) obj4, (boolean[]) obj3, (j65) obj2, (dd9) obj, (byte) 19));
                return;
            case 19:
                bga bgaVar = (bga) obj4;
                Activity activity = (Activity) obj3;
                ef efVar2 = (ef) obj2;
                TLRPC.User user3 = (TLRPC.User) obj;
                if (tL_error == null) {
                    TLRPC.messages_DhConfig messages_dhconfig = (TLRPC.messages_DhConfig) tLObject;
                    if (tLObject instanceof TLRPC.TL_messages_dhConfig) {
                        byte[] bArr = messages_dhconfig.p;
                        int i4 = messages_dhconfig.g;
                        Pattern pattern = Utilities.a;
                        if (!ConnectionsManager.native_isGoodPrime(bArr, i4)) {
                            cn.g3(new bp7(activity, efVar2, (byte) 1));
                            return;
                        }
                        et7 messagesStorage2 = bgaVar.getMessagesStorage();
                        byte[] bArr2 = messages_dhconfig.p;
                        messagesStorage2.I();
                        messagesStorage2.y = bArr2;
                        et7 messagesStorage3 = bgaVar.getMessagesStorage();
                        int i5 = messages_dhconfig.g;
                        messagesStorage3.I();
                        messagesStorage3.H = i5;
                        et7 messagesStorage4 = bgaVar.getMessagesStorage();
                        int i6 = messages_dhconfig.version;
                        messagesStorage4.I();
                        messagesStorage4.x = i6;
                        et7 messagesStorage5 = bgaVar.getMessagesStorage();
                        et7 messagesStorage6 = bgaVar.getMessagesStorage();
                        messagesStorage6.I();
                        int i7 = messagesStorage6.x;
                        et7 messagesStorage7 = bgaVar.getMessagesStorage();
                        messagesStorage7.I();
                        int i8 = messagesStorage7.H;
                        et7 messagesStorage8 = bgaVar.getMessagesStorage();
                        messagesStorage8.I();
                        messagesStorage5.a.b(new at1(messagesStorage5, i7, i8, messagesStorage8.y, (byte) 10));
                    }
                    byte[] bArr3 = new byte[256];
                    for (int i9 = 0; i9 < 256; i9++) {
                        bArr3[i9] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ messages_dhconfig.random[i9]);
                    }
                    bgaVar.getMessagesStorage().I();
                    BigInteger valueOf = BigInteger.valueOf(messagesStorage.H);
                    BigInteger bigInteger = new BigInteger(1, bArr3);
                    et7 messagesStorage9 = bgaVar.getMessagesStorage();
                    messagesStorage9.I();
                    byte[] byteArray = valueOf.modPow(bigInteger, new BigInteger(1, messagesStorage9.y)).toByteArray();
                    if (byteArray.length > 256) {
                        byte[] bArr4 = new byte[256];
                        System.arraycopy(byteArray, 1, bArr4, 0, 256);
                        byteArray = bArr4;
                    }
                    TLMethod_messages_requestEncryption tLMethod_messages_requestEncryption = new TLMethod_messages_requestEncryption();
                    tLMethod_messages_requestEncryption.g_a = byteArray;
                    tLMethod_messages_requestEncryption.user_id = bgaVar.getMessagesController().t1(user3);
                    tLMethod_messages_requestEncryption.random_id = Utilities.b.nextInt();
                    bgaVar.getConnectionsManager().sendRequest(tLMethod_messages_requestEncryption, new hq0(bgaVar, activity, efVar2, bArr3, user3, (byte) 13), 2);
                    return;
                }
                bgaVar.f.clear();
                cn.g3(new xfa(bgaVar, activity, efVar2, (byte) 0));
                return;
            case 20:
                eqa eqaVar = (eqa) obj4;
                fi7 fi7Var = (fi7) obj3;
                String str2 = (String) obj2;
                Runnable runnable = (Runnable) obj;
                mv6 mv6Var = eqaVar.x;
                if (tL_error == null) {
                    mv6Var.k(fi7Var.H1(), 0L);
                    eqaVar.getMessagesController().d4((TLRPC.Updates) tLObject, false);
                    mv6Var.k(fi7Var.H1(), Long.valueOf(SystemClock.elapsedRealtime()));
                }
                cn.g3(new dd9(eqaVar, str2, runnable, (byte) 25));
                return;
            case 21:
                meb mebVar = (meb) obj4;
                mebVar.getClass();
                cn.g3(new nba(mebVar, tLObject, (CharSequence) obj3, (TL_stars.TL_starGiftUnique) obj2, (TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails) obj, tL_error, (byte) 7));
                return;
            case 22:
                cn.g3(new nba((meb) obj4, tLObject, (g85[]) obj3, (Long) obj2, (sta) obj, tL_error, (byte) 8));
                return;
            case 23:
                cn.g3(new vfb((ygb) obj4, (ef) obj3, tLObject, (TL_stars.InputSavedStarGift) obj2, (kyc) obj, (byte) 4));
                return;
            case 24:
                cn.g3(new nba((ygb) obj4, tLObject, (fi7) obj3, (TLRPC.TL_inputInvoiceMessage) obj2, (zq1) obj, tL_error, (byte) 12));
                return;
            case 25:
                ogb ogbVar = (ogb) obj4;
                ogbVar.getClass();
                cn.g3(new nba(ogbVar, tLObject, (TL_stars.TL_starGiftCollection) obj3, (pgb) obj2, (kyc) obj, tL_error, (byte) 13));
                return;
            case 26:
                cs8 cs8Var = (cs8) obj4;
                TLMethod_messages_getAttachedStickers tLMethod_messages_getAttachedStickers = (TLMethod_messages_getAttachedStickers) obj2;
                f4b f4bVar = (f4b) obj;
                if (tL_error != null && ql4.r(tL_error.text) && obj3 != null) {
                    ql4.n(cs8Var.a).u(new Object[]{tLMethod_messages_getAttachedStickers, f4bVar}, obj3);
                    return;
                } else {
                    f4bVar.run(tLObject, tL_error);
                    return;
                }
            case 27:
                cn.g3(new vfb((oob) obj4, (TLMethod_messages_getStickers) obj3, tLObject, (ArrayList) obj2, (LongSparseArray) obj, (byte) 6));
                return;
            default:
                bsb bsbVar = (bsb) obj4;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                TLMethod_messages_getAttachedStickers tLMethod_messages_getAttachedStickers2 = (TLMethod_messages_getAttachedStickers) obj2;
                aka akaVar = (aka) obj;
                if (tL_error != null && ql4.r(tL_error.text) && storyItem != null) {
                    ql4.n(bsbVar.a).u(new Object[]{tLMethod_messages_getAttachedStickers2, akaVar}, storyItem);
                    return;
                } else {
                    akaVar.run(tLObject, tL_error);
                    return;
                }
        }
    }

    public ww0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public ww0(Object obj, Object obj2, Object obj3, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.d = obj3;
        this.c = str;
    }

    public ww0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = str;
        this.e = obj2;
        this.d = obj3;
    }
}

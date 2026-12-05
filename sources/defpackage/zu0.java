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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class zu0 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public zu0(dm6 dm6Var, String str, String str2, String str3) {
        this.a = (byte) 8;
        this.b = dm6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ak7 messagesStorage;
        byte b = this.a;
        TLRPC.TL_messages_exportedChatInvite tL_messages_exportedChatInvite = null;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.e;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                pl.e3(new ze7((pw0) obj4, tLObject, (nw0) obj3, (String) obj2, (String) obj, (byte) 6));
                return;
            case 1:
                pw0 pw0Var = (pw0) obj4;
                pw0Var.getClass();
                pl.e3(new nd7((Object) pw0Var, (Object) tLObject, (Object) ((TLRPC.TL_messages_requestUrlAuth) obj3), (String) obj2, (TLObject) tL_error, (Object) ((String) obj), (byte) 3));
                return;
            case 2:
                sg1 sg1Var = (sg1) obj4;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj3;
                boolean[] zArr = (boolean[]) obj2;
                qd qdVar = (qd) obj;
                xg1 xg1Var = sg1Var.a.n;
                if (tL_error == null) {
                    tL_messages_exportedChatInvite = (TLRPC.TL_messages_exportedChatInvite) tLObject;
                    for (int i = 0; i < tL_messages_exportedChatInvite.users.size(); i++) {
                        TLRPC.User user = tL_messages_exportedChatInvite.users.get(i);
                        if (xg1Var.B0 == null) {
                            xg1Var.B0 = new HashMap();
                        }
                        xg1Var.B0.put(Long.valueOf(user.id), user);
                    }
                }
                pl.e3(new ze7(sg1Var, tL_chatInviteExported, tL_messages_exportedChatInvite, zArr, qdVar, (byte) 14));
                return;
            case 3:
                pl.e3(new dp1((cc2) obj4, (qd[]) obj3, (TLRPC.Chat) obj2, (ah5) obj, (byte) 8));
                return;
            case 4:
                pl.e3(new ze7((gf2) obj4, tL_error, (TLRPC.TL_inputCheckPasswordSRP) obj3, (TwoStepVerificationActivity) obj2, (TLRPC.TL_channels_editCreator) obj, (byte) 23));
                return;
            case 5:
                pl.e3(new ze7((qa4) obj4, tLObject, (TLRPC.TL_getFactCheck) obj3, (ArrayList) obj2, (HashMap) obj, (byte) 28));
                return;
            case 6:
                pl.e3(new nd7((q15) obj4, (qd) obj3, tLObject, (zb7) obj2, (fkc) obj, tL_error, (byte) 10));
                return;
            case 7:
                uh6 uh6Var = (uh6) obj4;
                th6 th6Var = (th6) obj3;
                int[] iArr = (int[]) obj2;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                if (tL_error != null) {
                    if (tL_error.text.equals("MESSAGE_ID_INVALID")) {
                        uh6Var.b.remove(th6Var);
                        uh6Var.a.l(th6Var.a);
                        uh6Var.l(th6Var, 1);
                        uh6Var.G.delete(iArr[0]);
                        pl.e3(new ph6(uh6Var, th6Var, (byte) 1));
                        return;
                    }
                    return;
                }
                if ((tL_messages_editMessage.flags & 8) != 0) {
                    th6Var.g = tL_messages_editMessage.media.proximity_notification_radius;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                boolean z = false;
                for (int i2 = 0; i2 < updates.updates.size(); i2++) {
                    TLRPC.Update update = updates.updates.get(i2);
                    if (update instanceof TL_update.TL_updateEditMessage) {
                        th6Var.h.k = ((TL_update.TL_updateEditMessage) update).message;
                    } else if (update instanceof TL_update.TL_updateEditChannelMessage) {
                        th6Var.h.k = ((TL_update.TL_updateEditChannelMessage) update).message;
                    }
                    z = true;
                }
                if (z) {
                    uh6Var.l(th6Var, 0);
                }
                uh6Var.getMessagesController().Z3(updates, false);
                return;
            case 8:
                dm6 dm6Var = (dm6) obj4;
                dm6Var.getClass();
                pl.e3(new l05((byte) 15, dm6Var, (String) obj2, (String) obj, (String) obj3, tL_error));
                return;
            case 9:
                pl.e3(new nd7((t57) obj4, (String) obj2, tL_error, tLObject, (kh7) obj3, (ak7) obj));
                return;
            case 10:
                kh7 kh7Var = (kh7) obj4;
                gvb gvbVar = (gvb) obj3;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) obj;
                String str = (String) obj2;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject;
                File e = i3d.e(gvbVar.b);
                if (wallPaper != null) {
                    try {
                        ze4 fileLoader = kh7Var.getFileLoader();
                        TLRPC.Document document = wallPaper.document;
                        fileLoader.getClass();
                        pl.E(e, ze4.L(document, null, true, true));
                    } catch (Exception unused) {
                    }
                }
                pl.e3(new nd7(kh7Var, wallPaper, tL_wallPaperSettings, gvbVar, e, str, (byte) 0));
                return;
            case 11:
                kh7 kh7Var2 = (kh7) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                TLRPC.User user2 = (TLRPC.User) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i3 = tL_messages_affectedHistory.offset;
                    if (i3 > 0) {
                        kh7Var2.i0(chat, user2, chat2, i3);
                    }
                    kh7Var2.W3(tL_messages_affectedHistory.pts, tL_messages_affectedHistory.pts_count, chat.id);
                    return;
                }
                return;
            case 12:
                pl.e3(new nd7((ts7) obj4, (ps7) obj3, tLObject, tL_error, (ArrayList) obj, (String) obj2, (byte) 24));
                return;
            case 13:
                pl.e3(new nd7((k78) obj4, tL_error, (String) obj2, (s68) obj3, tLObject, (TL_account.sendVerifyPhoneCode) obj));
                return;
            case 14:
                pl.e3(new kv7((v68) obj4, tL_error, (s58) obj3, (cq4) obj2, (TL_account.verifyEmail) obj, (byte) 1));
                return;
            case 15:
                pl.e3(new kv7((wc8) obj4, (xdb) obj3, tL_error, (TL_stories.StoryItem) obj2, (dhb) obj, (byte) 4));
                return;
            case 16:
                pl.e3(new kv7((PrivacyControlActivity) obj4, tL_error, (boolean[]) obj3, (TLRPC.GlobalPrivacySettings) obj2, (TL_account.setGlobalPrivacySettings) obj, (byte) 8));
                return;
            case 17:
                pl.e3(new nd7((di9) obj4, tLObject, (CharSequence) obj3, tL_error, (byte[]) obj, (String) obj2, (byte) 26));
                return;
            case 18:
                p4a p4aVar = (p4a) obj4;
                Activity activity = (Activity) obj3;
                qd qdVar2 = (qd) obj2;
                TLRPC.User user3 = (TLRPC.User) obj;
                if (tL_error == null) {
                    TLRPC.messages_DhConfig messages_dhconfig = (TLRPC.messages_DhConfig) tLObject;
                    if (tLObject instanceof TLRPC.TL_messages_dhConfig) {
                        byte[] bArr = messages_dhconfig.p;
                        int i4 = messages_dhconfig.g;
                        Pattern pattern = Utilities.a;
                        if (!ConnectionsManager.native_isGoodPrime(bArr, i4)) {
                            pl.e3(new wf7(activity, qdVar2, (byte) 1));
                            return;
                        }
                        ak7 messagesStorage2 = p4aVar.getMessagesStorage();
                        byte[] bArr2 = messages_dhconfig.p;
                        messagesStorage2.I();
                        messagesStorage2.y = bArr2;
                        ak7 messagesStorage3 = p4aVar.getMessagesStorage();
                        int i5 = messages_dhconfig.g;
                        messagesStorage3.I();
                        messagesStorage3.E = i5;
                        ak7 messagesStorage4 = p4aVar.getMessagesStorage();
                        int i6 = messages_dhconfig.version;
                        messagesStorage4.I();
                        messagesStorage4.x = i6;
                        ak7 messagesStorage5 = p4aVar.getMessagesStorage();
                        ak7 messagesStorage6 = p4aVar.getMessagesStorage();
                        messagesStorage6.I();
                        int i7 = messagesStorage6.x;
                        ak7 messagesStorage7 = p4aVar.getMessagesStorage();
                        messagesStorage7.I();
                        int i8 = messagesStorage7.E;
                        ak7 messagesStorage8 = p4aVar.getMessagesStorage();
                        messagesStorage8.I();
                        messagesStorage5.a.b(new br1(messagesStorage5, i7, i8, messagesStorage8.y, (byte) 10));
                    }
                    byte[] bArr3 = new byte[256];
                    for (int i9 = 0; i9 < 256; i9++) {
                        bArr3[i9] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ messages_dhconfig.random[i9]);
                    }
                    p4aVar.getMessagesStorage().I();
                    BigInteger valueOf = BigInteger.valueOf(messagesStorage.E);
                    BigInteger bigInteger = new BigInteger(1, bArr3);
                    ak7 messagesStorage9 = p4aVar.getMessagesStorage();
                    messagesStorage9.I();
                    byte[] byteArray = valueOf.modPow(bigInteger, new BigInteger(1, messagesStorage9.y)).toByteArray();
                    if (byteArray.length > 256) {
                        byte[] bArr4 = new byte[256];
                        System.arraycopy(byteArray, 1, bArr4, 0, 256);
                        byteArray = bArr4;
                    }
                    TLRPC.TL_messages_requestEncryption tL_messages_requestEncryption = new TLRPC.TL_messages_requestEncryption();
                    tL_messages_requestEncryption.g_a = byteArray;
                    tL_messages_requestEncryption.user_id = p4aVar.getMessagesController().q1(user3);
                    tL_messages_requestEncryption.random_id = Utilities.b.nextInt();
                    p4aVar.getConnectionsManager().sendRequest(tL_messages_requestEncryption, new go0(p4aVar, activity, qdVar2, bArr3, user3, (byte) 14), 2);
                    return;
                }
                p4aVar.f.clear();
                pl.e3(new l4a(p4aVar, activity, qdVar2, (byte) 0));
                return;
            case 19:
                kea keaVar = (kea) obj4;
                e97 e97Var = (e97) obj3;
                String str2 = (String) obj2;
                Runnable runnable = (Runnable) obj;
                lm6 lm6Var = keaVar.x;
                if (tL_error == null) {
                    lm6Var.k(e97Var.E1(), 0L);
                    keaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    lm6Var.k(e97Var.E1(), Long.valueOf(SystemClock.elapsedRealtime()));
                }
                pl.e3(new ts9(keaVar, str2, runnable, (byte) 14));
                return;
            case 20:
                pl.e3(new m4a((Object) ((d2b) obj4), tLObject, (Object) ((t05[]) obj3), (Object) ((Long) obj2), (Object) ((ts9) obj), (Object) tL_error, (byte) 6));
                return;
            case 21:
                d2b d2bVar = (d2b) obj4;
                d2bVar.getClass();
                pl.e3(new m4a((Object) d2bVar, tLObject, (Object) ((CharSequence) obj3), (Object) ((TL_stars.TL_starGiftUnique) obj2), (Object) ((TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails) obj), (Object) tL_error, (byte) 5));
                return;
            case 22:
                pl.e3(new y3b((Object) ((o4b) obj4), (Object) ((qd) obj3), tLObject, (Object) ((TL_stars.InputSavedStarGift) obj2), (Object) ((fkc) obj), (byte) 2));
                return;
            case 23:
                pl.e3(new m4a((Object) ((o4b) obj4), tLObject, (Object) ((e97) obj3), (Object) ((TLRPC.TL_inputInvoiceMessage) obj2), (Object) ((bp1) obj), (Object) tL_error, (byte) 10));
                return;
            case 24:
                e4b e4bVar = (e4b) obj4;
                e4bVar.getClass();
                pl.e3(new m4a((Object) e4bVar, tLObject, (Object) ((TL_stars.TL_starGiftCollection) obj3), (Object) ((f4b) obj2), (Object) ((fkc) obj), (Object) tL_error, (byte) 11));
                return;
            case 25:
                oh8 oh8Var = (oh8) obj4;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) obj2;
                oza ozaVar = (oza) obj;
                if (tL_error != null && ag4.r(tL_error.text) && obj3 != null) {
                    ag4.n(oh8Var.a).u(new Object[]{tL_messages_getAttachedStickers, ozaVar}, obj3);
                    return;
                } else {
                    ozaVar.run(tLObject, tL_error);
                    return;
                }
            case 26:
                pl.e3(new y3b((Object) ((fcb) obj4), (Object) ((TLRPC.TL_messages_getStickers) obj3), tLObject, (Object) ((ArrayList) obj2), (Object) ((LongSparseArray) obj), (byte) 4));
                return;
            default:
                lfb lfbVar = (lfb) obj4;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers2 = (TLRPC.TL_messages_getAttachedStickers) obj2;
                lt9 lt9Var = (lt9) obj;
                if (tL_error != null && ag4.r(tL_error.text) && storyItem != null) {
                    ag4.n(lfbVar.a).u(new Object[]{tL_messages_getAttachedStickers2, lt9Var}, storyItem);
                    return;
                } else {
                    lt9Var.run(tLObject, tL_error);
                    return;
                }
        }
    }

    public zu0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public zu0(Object obj, Object obj2, Object obj3, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.d = obj3;
        this.c = str;
    }

    public zu0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = str;
        this.e = obj2;
        this.d = obj3;
    }
}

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
public final class yu0 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public yu0(sl6 sl6Var, String str, String str2, String str3) {
        this.a = (byte) 8;
        this.b = sl6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        pj7 messagesStorage;
        byte b = this.a;
        TLRPC.TL_messages_exportedChatInvite tL_messages_exportedChatInvite = null;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.e;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ol.d3(new pe7((ow0) obj4, tLObject, (mw0) obj3, (String) obj2, (String) obj, (byte) 6));
                return;
            case 1:
                ow0 ow0Var = (ow0) obj4;
                ow0Var.getClass();
                ol.d3(new cd7((Object) ow0Var, (Object) tLObject, (Object) ((TLRPC.TL_messages_requestUrlAuth) obj3), (String) obj2, (TLObject) tL_error, (Object) ((String) obj), (byte) 3));
                return;
            case 2:
                sg1 sg1Var = (sg1) obj4;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj3;
                boolean[] zArr = (boolean[]) obj2;
                pd pdVar = (pd) obj;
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
                ol.d3(new pe7(sg1Var, tL_chatInviteExported, tL_messages_exportedChatInvite, zArr, pdVar, (byte) 14));
                return;
            case 3:
                ol.d3(new cp1((cc2) obj4, (pd[]) obj3, (TLRPC.Chat) obj2, (sg5) obj, (byte) 8));
                return;
            case 4:
                ol.d3(new pe7((Object) ((gf2) obj4), tL_error, (Object) ((TLRPC.TL_inputCheckPasswordSRP) obj3), (Object) ((TwoStepVerificationActivity) obj2), (Object) ((TLRPC.TL_channels_editCreator) obj), (byte) 23));
                return;
            case 5:
                ol.d3(new pe7((ra4) obj4, tLObject, (TLRPC.TL_getFactCheck) obj3, (ArrayList) obj2, (HashMap) obj, (byte) 28));
                return;
            case 6:
                ol.d3(new cd7((h15) obj4, (pd) obj3, tLObject, (ob7) obj2, (qic) obj, tL_error, (byte) 10));
                return;
            case 7:
                jh6 jh6Var = (jh6) obj4;
                ih6 ih6Var = (ih6) obj3;
                int[] iArr = (int[]) obj2;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                if (tL_error != null) {
                    if (tL_error.text.equals("MESSAGE_ID_INVALID")) {
                        jh6Var.b.remove(ih6Var);
                        jh6Var.a.l(ih6Var.a);
                        jh6Var.l(ih6Var, 1);
                        jh6Var.G.delete(iArr[0]);
                        ol.d3(new eh6(jh6Var, ih6Var, (byte) 1));
                        return;
                    }
                    return;
                }
                if ((tL_messages_editMessage.flags & 8) != 0) {
                    ih6Var.g = tL_messages_editMessage.media.proximity_notification_radius;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                boolean z = false;
                for (int i2 = 0; i2 < updates.updates.size(); i2++) {
                    TLRPC.Update update = updates.updates.get(i2);
                    if (update instanceof TL_update.TL_updateEditMessage) {
                        ih6Var.h.k = ((TL_update.TL_updateEditMessage) update).message;
                    } else if (update instanceof TL_update.TL_updateEditChannelMessage) {
                        ih6Var.h.k = ((TL_update.TL_updateEditChannelMessage) update).message;
                    }
                    z = true;
                }
                if (z) {
                    jh6Var.l(ih6Var, 0);
                }
                jh6Var.getMessagesController().X3(updates, false);
                return;
            case 8:
                sl6 sl6Var = (sl6) obj4;
                sl6Var.getClass();
                ol.d3(new c05((Object) sl6Var, tL_error, (Object) ((String) obj2), (Object) ((String) obj), (Object) ((String) obj3), (byte) 15));
                return;
            case 9:
                ol.d3(new cd7((i57) obj4, (String) obj2, tL_error, tLObject, (zg7) obj3, (pj7) obj));
                return;
            case 10:
                zg7 zg7Var = (zg7) obj4;
                rtb rtbVar = (rtb) obj3;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) obj;
                String str = (String) obj2;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject;
                File e = s1d.e(rtbVar.b);
                if (wallPaper != null) {
                    try {
                        qe4 fileLoader = zg7Var.getFileLoader();
                        TLRPC.Document document = wallPaper.document;
                        fileLoader.getClass();
                        ol.E(e, qe4.L(document, null, true, true));
                    } catch (Exception unused) {
                    }
                }
                ol.d3(new cd7(zg7Var, wallPaper, tL_wallPaperSettings, rtbVar, e, str, (byte) 0));
                return;
            case 11:
                zg7 zg7Var2 = (zg7) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                TLRPC.User user2 = (TLRPC.User) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i3 = tL_messages_affectedHistory.offset;
                    if (i3 > 0) {
                        zg7Var2.i0(chat, user2, chat2, i3);
                    }
                    zg7Var2.U3(tL_messages_affectedHistory.pts, tL_messages_affectedHistory.pts_count, chat.id);
                    return;
                }
                return;
            case 12:
                ol.d3(new cd7((b68) obj4, tL_error, (String) obj2, (i58) obj3, tLObject, (TL_account.sendVerifyPhoneCode) obj));
                return;
            case 13:
                ol.d3(new zt7((l58) obj4, tL_error, (of7) obj3, (tp4) obj2, (TL_account.verifyEmail) obj, (byte) 1));
                return;
            case 14:
                ol.d3(new zt7((ob8) obj4, (ieb) obj3, tL_error, (TL_stories.StoryItem) obj2, (qfb) obj, (byte) 4));
                return;
            case 15:
                ol.d3(new zt7((PrivacyControlActivity) obj4, tL_error, (boolean[]) obj3, (TLRPC.GlobalPrivacySettings) obj2, (TL_account.setGlobalPrivacySettings) obj, (byte) 8));
                return;
            case 16:
                ol.d3(new cd7((yg9) obj4, tLObject, (CharSequence) obj3, tL_error, (byte[]) obj, (String) obj2, (byte) 25));
                return;
            case 17:
                h3a h3aVar = (h3a) obj4;
                Activity activity = (Activity) obj3;
                pd pdVar2 = (pd) obj2;
                TLRPC.User user3 = (TLRPC.User) obj;
                if (tL_error == null) {
                    TLRPC.messages_DhConfig messages_dhconfig = (TLRPC.messages_DhConfig) tLObject;
                    if (tLObject instanceof TLRPC.TL_messages_dhConfig) {
                        byte[] bArr = messages_dhconfig.p;
                        int i4 = messages_dhconfig.g;
                        Pattern pattern = Utilities.a;
                        if (!ConnectionsManager.native_isGoodPrime(bArr, i4)) {
                            ol.d3(new kf7(activity, pdVar2, (byte) 1));
                            return;
                        }
                        pj7 messagesStorage2 = h3aVar.getMessagesStorage();
                        byte[] bArr2 = messages_dhconfig.p;
                        messagesStorage2.I();
                        messagesStorage2.y = bArr2;
                        pj7 messagesStorage3 = h3aVar.getMessagesStorage();
                        int i5 = messages_dhconfig.g;
                        messagesStorage3.I();
                        messagesStorage3.E = i5;
                        pj7 messagesStorage4 = h3aVar.getMessagesStorage();
                        int i6 = messages_dhconfig.version;
                        messagesStorage4.I();
                        messagesStorage4.x = i6;
                        pj7 messagesStorage5 = h3aVar.getMessagesStorage();
                        pj7 messagesStorage6 = h3aVar.getMessagesStorage();
                        messagesStorage6.I();
                        int i7 = messagesStorage6.x;
                        pj7 messagesStorage7 = h3aVar.getMessagesStorage();
                        messagesStorage7.I();
                        int i8 = messagesStorage7.E;
                        pj7 messagesStorage8 = h3aVar.getMessagesStorage();
                        messagesStorage8.I();
                        messagesStorage5.a.c(new br1(messagesStorage5, i7, i8, messagesStorage8.y, (byte) 10));
                    }
                    byte[] bArr3 = new byte[256];
                    for (int i9 = 0; i9 < 256; i9++) {
                        bArr3[i9] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ messages_dhconfig.random[i9]);
                    }
                    h3aVar.getMessagesStorage().I();
                    BigInteger valueOf = BigInteger.valueOf(messagesStorage.E);
                    BigInteger bigInteger = new BigInteger(1, bArr3);
                    pj7 messagesStorage9 = h3aVar.getMessagesStorage();
                    messagesStorage9.I();
                    byte[] byteArray = valueOf.modPow(bigInteger, new BigInteger(1, messagesStorage9.y)).toByteArray();
                    if (byteArray.length > 256) {
                        byte[] bArr4 = new byte[256];
                        System.arraycopy(byteArray, 1, bArr4, 0, 256);
                        byteArray = bArr4;
                    }
                    TLRPC.TL_messages_requestEncryption tL_messages_requestEncryption = new TLRPC.TL_messages_requestEncryption();
                    tL_messages_requestEncryption.g_a = byteArray;
                    tL_messages_requestEncryption.user_id = h3aVar.getMessagesController().q1(user3);
                    tL_messages_requestEncryption.random_id = Utilities.b.nextInt();
                    h3aVar.getConnectionsManager().sendRequest(tL_messages_requestEncryption, new fo0(h3aVar, activity, pdVar2, bArr3, user3, (byte) 14), 2);
                    return;
                }
                h3aVar.f.clear();
                ol.d3(new e3a(h3aVar, activity, pdVar2, (byte) 0));
                return;
            case 18:
                dda ddaVar = (dda) obj4;
                t87 t87Var = (t87) obj3;
                String str2 = (String) obj2;
                Runnable runnable = (Runnable) obj;
                am6 am6Var = ddaVar.x;
                if (tL_error == null) {
                    am6Var.k(t87Var.D1(), 0L);
                    ddaVar.getMessagesController().X3((TLRPC.Updates) tLObject, false);
                    am6Var.k(t87Var.D1(), Long.valueOf(SystemClock.elapsedRealtime()));
                }
                ol.d3(new is9(ddaVar, str2, runnable, (byte) 13));
                return;
            case 19:
                ol.d3(new d7a((Object) ((q0b) obj4), tLObject, (Object) ((k05[]) obj3), (Object) ((Long) obj2), (Object) ((is9) obj), tL_error, (byte) 5));
                return;
            case 20:
                q0b q0bVar = (q0b) obj4;
                q0bVar.getClass();
                ol.d3(new d7a((Object) q0bVar, tLObject, (Object) ((CharSequence) obj3), (Object) ((TL_stars.TL_starGiftUnique) obj2), (Object) ((TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails) obj), tL_error, (byte) 4));
                return;
            case 21:
                ol.d3(new m2b((c3b) obj4, (pd) obj3, tLObject, (TL_stars.InputSavedStarGift) obj2, (qic) obj, (byte) 1));
                return;
            case 22:
                ol.d3(new d7a((Object) ((c3b) obj4), tLObject, (Object) ((t87) obj3), (Object) ((TLRPC.TL_inputInvoiceMessage) obj2), (Object) ((ap1) obj), tL_error, (byte) 9));
                return;
            case 23:
                s2b s2bVar = (s2b) obj4;
                s2bVar.getClass();
                ol.d3(new d7a((Object) s2bVar, tLObject, (Object) ((TL_stars.TL_starGiftCollection) obj3), (Object) ((t2b) obj2), (Object) ((qic) obj), tL_error, (byte) 10));
                return;
            case 24:
                hg8 hg8Var = (hg8) obj4;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) obj2;
                zxa zxaVar = (zxa) obj;
                if (tL_error != null && qf4.r(tL_error.text) && obj3 != null) {
                    qf4.n(hg8Var.a).u(new Object[]{tL_messages_getAttachedStickers, zxaVar}, obj3);
                    return;
                } else {
                    zxaVar.run(tLObject, tL_error);
                    return;
                }
            case 25:
                ol.d3(new m2b((tab) obj4, (TLRPC.TL_messages_getStickers) obj3, tLObject, (ArrayList) obj2, (LongSparseArray) obj, (byte) 3));
                return;
            default:
                wdb wdbVar = (wdb) obj4;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers2 = (TLRPC.TL_messages_getAttachedStickers) obj2;
                iv9 iv9Var = (iv9) obj;
                if (tL_error != null && qf4.r(tL_error.text) && storyItem != null) {
                    qf4.n(wdbVar.a).u(new Object[]{tL_messages_getAttachedStickers2, iv9Var}, storyItem);
                    return;
                } else {
                    iv9Var.run(tLObject, tL_error);
                    return;
                }
        }
    }

    public yu0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public yu0(Object obj, Object obj2, Object obj3, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.d = obj3;
        this.c = str;
    }

    public yu0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = str;
        this.e = obj2;
        this.d = obj3;
    }
}

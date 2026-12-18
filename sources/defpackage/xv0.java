package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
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
public final class xv0 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public xv0(ut6 ut6Var, String str, String str2, String str3) {
        this.a = (byte) 8;
        this.b = ut6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        sr7 messagesStorage;
        byte b = this.a;
        TLRPC.TL_messages_exportedChatInvite tL_messages_exportedChatInvite = null;
        Object obj = this.d;
        Object obj2 = this.e;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                cm.f3(new nm7((nx0) obj4, tLObject, (kx0) obj2, (String) obj3, (String) obj, (byte) 6));
                return;
            case 1:
                nx0 nx0Var = (nx0) obj4;
                nx0Var.getClass();
                cm.f3(new rl7((Object) nx0Var, (Object) tLObject, (Object) ((TLRPC.TL_messages_requestUrlAuth) obj2), (String) obj3, (TLObject) tL_error, (Object) ((String) obj), (byte) 3));
                return;
            case 2:
                xh1 xh1Var = (xh1) obj4;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj2;
                boolean[] zArr = (boolean[]) obj3;
                ee eeVar = (ee) obj;
                ci1 ci1Var = xh1Var.a.n;
                if (tL_error == null) {
                    tL_messages_exportedChatInvite = (TLRPC.TL_messages_exportedChatInvite) tLObject;
                    for (int i = 0; i < tL_messages_exportedChatInvite.users.size(); i++) {
                        TLRPC.User user = tL_messages_exportedChatInvite.users.get(i);
                        if (ci1Var.E0 == null) {
                            ci1Var.E0 = new HashMap();
                        }
                        ci1Var.E0.put(Long.valueOf(user.id), user);
                    }
                }
                cm.f3(new nm7(xh1Var, tL_chatInviteExported, tL_messages_exportedChatInvite, zArr, eeVar, (byte) 14));
                return;
            case 3:
                cm.f3(new eq1((sd2) obj4, (ee[]) obj2, (TLRPC.Chat) obj3, (co5) obj, (byte) 8));
                return;
            case 4:
                cm.f3(new nm7((ah2) obj4, tL_error, (TLRPC.TL_inputCheckPasswordSRP) obj2, (TwoStepVerificationActivity) obj3, (TLRPC.TL_channels_editCreator) obj, (byte) 23));
                return;
            case 5:
                cm.f3(new nm7((bf4) obj4, tLObject, (TLRPC.TL_getFactCheck) obj2, (ArrayList) obj3, (HashMap) obj, (byte) 28));
                return;
            case 6:
                cm.f3(new rl7((u75) obj4, (ee) obj2, tLObject, (tj7) obj3, (yvc) obj, tL_error, (byte) 10));
                return;
            case 7:
                jp6 jp6Var = (jp6) obj4;
                ip6 ip6Var = (ip6) obj2;
                int[] iArr = (int[]) obj3;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                if (tL_error != null) {
                    if (tL_error.text.equals("MESSAGE_ID_INVALID")) {
                        jp6Var.b.remove(ip6Var);
                        jp6Var.a.l(ip6Var.a);
                        jp6Var.l(ip6Var, 1);
                        jp6Var.J.delete(iArr[0]);
                        cm.f3(new ep6(jp6Var, ip6Var, (byte) 1));
                        return;
                    }
                    return;
                }
                if ((tL_messages_editMessage.flags & 8) != 0) {
                    ip6Var.g = tL_messages_editMessage.media.proximity_notification_radius;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                boolean z = false;
                for (int i2 = 0; i2 < updates.updates.size(); i2++) {
                    TLRPC.Update update = updates.updates.get(i2);
                    if (update instanceof TL_update.TL_updateEditMessage) {
                        ip6Var.h.k = ((TL_update.TL_updateEditMessage) update).message;
                    } else if (update instanceof TL_update.TL_updateEditChannelMessage) {
                        ip6Var.h.k = ((TL_update.TL_updateEditChannelMessage) update).message;
                    }
                    z = true;
                }
                if (z) {
                    jp6Var.l(ip6Var, 0);
                }
                jp6Var.getMessagesController().Z3(updates, false);
                return;
            case 8:
                ut6 ut6Var = (ut6) obj4;
                ut6Var.getClass();
                cm.f3(new q65((byte) 15, ut6Var, (String) obj3, (String) obj, (String) obj2, tL_error));
                return;
            case 9:
                cm.f3(new rl7((id7) obj4, (String) obj3, tL_error, tLObject, (ep7) obj2, (sr7) obj));
                return;
            case 10:
                ep7 ep7Var = (ep7) obj4;
                e6c e6cVar = (e6c) obj2;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) obj;
                String str = (String) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject;
                File e = pgd.e(e6cVar.b);
                if (wallPaper != null) {
                    try {
                        kj4 fileLoader = ep7Var.getFileLoader();
                        TLRPC.Document document = wallPaper.document;
                        fileLoader.getClass();
                        cm.E(e, kj4.L(document, null, true, true));
                    } catch (Exception unused) {
                    }
                }
                cm.f3(new rl7(ep7Var, wallPaper, tL_wallPaperSettings, e6cVar, e, str, (byte) 0));
                return;
            case 11:
                ep7 ep7Var2 = (ep7) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.User user2 = (TLRPC.User) obj3;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i3 = tL_messages_affectedHistory.offset;
                    if (i3 > 0) {
                        ep7Var2.i0(chat, user2, chat2, i3);
                    }
                    ep7Var2.W3(tL_messages_affectedHistory.pts, tL_messages_affectedHistory.pts_count, chat.id);
                    return;
                }
                return;
            case 12:
                cm.f3(new rl7((v08) obj4, (r08) obj2, tLObject, tL_error, (ArrayList) obj, (String) obj3, (byte) 25));
                return;
            case 13:
                cm.f3(new rl7((lg8) obj4, tL_error, (String) obj3, (qf8) obj2, tLObject, (TL_account.sendVerifyPhoneCode) obj));
                return;
            case 14:
                cm.f3(new uf8((vf8) obj4, tL_error, (p88) obj2, (lu4) obj3, (TL_account.verifyEmail) obj, (byte) 0));
                return;
            case 15:
                cm.f3(new uf8((byte) 3, (xl8) obj4, (hob) obj2, (TL_stories.StoryItem) obj3, (srb) obj, tL_error));
                return;
            case 16:
                cm.f3(new uf8((PrivacyControlActivity) obj4, tL_error, (boolean[]) obj2, (TLRPC.GlobalPrivacySettings) obj3, (TL_account.setGlobalPrivacySettings) obj, (byte) 7));
                return;
            case 17:
                cm.f3(new rl7((or9) obj4, tLObject, (CharSequence) obj2, tL_error, (byte[]) obj, (String) obj3, (byte) 27));
                return;
            case 18:
                cm.f3(new uf8(tLObject, (HashMap) obj4, (boolean[]) obj2, (c55) obj3, (es9) obj, (byte) 17));
                return;
            case 19:
                lea leaVar = (lea) obj4;
                Activity activity = (Activity) obj2;
                ee eeVar2 = (ee) obj3;
                TLRPC.User user3 = (TLRPC.User) obj;
                if (tL_error == null) {
                    TLRPC.messages_DhConfig messages_dhconfig = (TLRPC.messages_DhConfig) tLObject;
                    if (tLObject instanceof TLRPC.TL_messages_dhConfig) {
                        byte[] bArr = messages_dhconfig.p;
                        int i4 = messages_dhconfig.g;
                        Pattern pattern = Utilities.a;
                        if (!ConnectionsManager.native_isGoodPrime(bArr, i4)) {
                            cm.f3(new pn7(activity, eeVar2, (byte) 1));
                            return;
                        }
                        sr7 messagesStorage2 = leaVar.getMessagesStorage();
                        byte[] bArr2 = messages_dhconfig.p;
                        messagesStorage2.I();
                        messagesStorage2.y = bArr2;
                        sr7 messagesStorage3 = leaVar.getMessagesStorage();
                        int i5 = messages_dhconfig.g;
                        messagesStorage3.I();
                        messagesStorage3.H = i5;
                        sr7 messagesStorage4 = leaVar.getMessagesStorage();
                        int i6 = messages_dhconfig.version;
                        messagesStorage4.I();
                        messagesStorage4.x = i6;
                        sr7 messagesStorage5 = leaVar.getMessagesStorage();
                        sr7 messagesStorage6 = leaVar.getMessagesStorage();
                        messagesStorage6.I();
                        int i7 = messagesStorage6.x;
                        sr7 messagesStorage7 = leaVar.getMessagesStorage();
                        messagesStorage7.I();
                        int i8 = messagesStorage7.H;
                        sr7 messagesStorage8 = leaVar.getMessagesStorage();
                        messagesStorage8.I();
                        messagesStorage5.a.b(new cs1(messagesStorage5, i7, i8, messagesStorage8.y, (byte) 10));
                    }
                    byte[] bArr3 = new byte[256];
                    for (int i9 = 0; i9 < 256; i9++) {
                        bArr3[i9] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ messages_dhconfig.random[i9]);
                    }
                    leaVar.getMessagesStorage().I();
                    BigInteger valueOf = BigInteger.valueOf(messagesStorage.H);
                    BigInteger bigInteger = new BigInteger(1, bArr3);
                    sr7 messagesStorage9 = leaVar.getMessagesStorage();
                    messagesStorage9.I();
                    byte[] byteArray = valueOf.modPow(bigInteger, new BigInteger(1, messagesStorage9.y)).toByteArray();
                    if (byteArray.length > 256) {
                        byte[] bArr4 = new byte[256];
                        System.arraycopy(byteArray, 1, bArr4, 0, 256);
                        byteArray = bArr4;
                    }
                    TLRPC.TL_messages_requestEncryption tL_messages_requestEncryption = new TLRPC.TL_messages_requestEncryption();
                    tL_messages_requestEncryption.g_a = byteArray;
                    tL_messages_requestEncryption.user_id = leaVar.getMessagesController().q1(user3);
                    tL_messages_requestEncryption.random_id = Utilities.b.nextInt();
                    leaVar.getConnectionsManager().sendRequest(tL_messages_requestEncryption, new hp0(leaVar, activity, eeVar2, bArr3, user3, (byte) 14), 2);
                    return;
                }
                leaVar.f.clear();
                cm.f3(new iea(leaVar, activity, eeVar2, (byte) 0));
                return;
            case 20:
                noa noaVar = (noa) obj4;
                ug7 ug7Var = (ug7) obj2;
                String str2 = (String) obj3;
                Runnable runnable = (Runnable) obj;
                cu6 cu6Var = noaVar.x;
                if (tL_error == null) {
                    cu6Var.k(ug7Var.E1(), 0L);
                    noaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    cu6Var.k(ug7Var.E1(), Long.valueOf(SystemClock.elapsedRealtime()));
                }
                cm.f3(new es9(noaVar, str2, runnable, (byte) 20));
                return;
            case 21:
                pcb pcbVar = (pcb) obj4;
                pcbVar.getClass();
                cm.f3(new aaa(pcbVar, tLObject, (CharSequence) obj2, (TL_stars.TL_starGiftUnique) obj3, (TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails) obj, tL_error, (byte) 7));
                return;
            case 22:
                cm.f3(new aaa((pcb) obj4, tLObject, (y65[]) obj2, (Long) obj3, (eza) obj, tL_error, (byte) 6));
                return;
            case 23:
                cm.f3(new keb((Object) ((afb) obj4), (Object) ((ee) obj2), tLObject, (Object) ((TL_stars.InputSavedStarGift) obj3), (Object) ((yvc) obj), (byte) 2));
                return;
            case 24:
                cm.f3(new aaa((afb) obj4, tLObject, (ug7) obj2, (TLRPC.TL_inputInvoiceMessage) obj3, (fq1) obj, tL_error, (byte) 11));
                return;
            case 25:
                qeb qebVar = (qeb) obj4;
                qebVar.getClass();
                cm.f3(new aaa(qebVar, tLObject, (TL_stars.TL_starGiftCollection) obj2, (reb) obj3, (yvc) obj, tL_error, (byte) 12));
                return;
            case 26:
                oq8 oq8Var = (oq8) obj4;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) obj3;
                x9b x9bVar = (x9b) obj;
                if (tL_error != null && mk4.r(tL_error.text) && obj2 != null) {
                    mk4.n(oq8Var.a).u(new Object[]{tL_messages_getAttachedStickers, x9bVar}, obj2);
                    return;
                } else {
                    x9bVar.run(tLObject, tL_error);
                    return;
                }
            case 27:
                cm.f3(new keb((Object) ((rmb) obj4), (Object) ((TLRPC.TL_messages_getStickers) obj2), tLObject, (Object) ((ArrayList) obj3), (Object) ((LongSparseArray) obj), (byte) 4));
                return;
            case 28:
                aqb aqbVar = (aqb) obj4;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj2;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers2 = (TLRPC.TL_messages_getAttachedStickers) obj3;
                u2a u2aVar = (u2a) obj;
                if (tL_error != null && mk4.r(tL_error.text) && storyItem != null) {
                    mk4.n(aqbVar.a).u(new Object[]{tL_messages_getAttachedStickers2, u2aVar}, storyItem);
                    return;
                } else {
                    u2aVar.run(tLObject, tL_error);
                    return;
                }
            default:
                cm.f3(new aaa(tLObject, (Context) obj4, (String) obj3, (f6c) obj2, (SpannableStringBuilder) obj, tL_error, (byte) 15));
                return;
        }
    }

    public xv0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public xv0(Object obj, Object obj2, Object obj3, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.d = obj3;
        this.c = str;
    }

    public xv0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = str;
        this.e = obj2;
        this.d = obj3;
    }
}

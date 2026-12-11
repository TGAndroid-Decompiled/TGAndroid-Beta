package defpackage;

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.Toast;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.p;
public final class zb5 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public zb5(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        xl1 xl1Var;
        xl1 xl1Var2;
        long j;
        byte b = this.a;
        xl1 xl1Var3 = null;
        int i = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                am.f3(new tb5(tLObject, (ArrayList) obj3, (ArrayList) obj2, (v15) obj, (byte) 2));
                return;
            case 1:
                yi5 yi5Var = (yi5) obj3;
                String str = (String) obj;
                zi5 zi5Var = yi5Var.r;
                if (Objects.equals(yi5Var.h, (String) obj2) && (tLObject instanceof TLRPC.TL_messages_foundStickerSets)) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList<TLRPC.StickerSetCovered> arrayList2 = ((TLRPC.TL_messages_foundStickerSets) tLObject).sets;
                    int size = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size) {
                        TLRPC.StickerSetCovered stickerSetCovered = arrayList2.get(i2);
                        i2++;
                        TLRPC.StickerSetCovered stickerSetCovered2 = stickerSetCovered;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = new TLRPC.TL_messages_stickerSet();
                        TLRPC.StickerSet stickerSet = stickerSetCovered2.set;
                        tL_messages_stickerSet.set = stickerSet;
                        tL_messages_stickerSet.documents = stickerSetCovered2.covers;
                        if (!zi5Var.O || stickerSet.emojis) {
                            arrayList.add(tL_messages_stickerSet);
                        }
                    }
                    String trim = str.toLowerCase(Locale.ROOT).trim();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList t0 = rx6.d0(zi5.b0(zi5Var)).t0(zi5Var.f0());
                    int size2 = t0.size();
                    while (i < size2) {
                        Object obj4 = t0.get(i);
                        i++;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj4;
                        String str2 = tL_messages_stickerSet2.set.short_name;
                        Locale locale = Locale.ROOT;
                        if (str2.toLowerCase(locale).contains(trim) || tL_messages_stickerSet2.set.title.toLowerCase(locale).contains(trim)) {
                            arrayList3.add(tL_messages_stickerSet2);
                        }
                    }
                    am.f3(new tb5(yi5Var, arrayList, arrayList3, str, (byte) 5));
                    return;
                }
                return;
            case 2:
                String str3 = LaunchActivity.D1;
                am.f3(new v15((LaunchActivity) obj3, tLObject, (TLRPC.TL_messages_requestUrlAuth) obj2, (String) obj, tL_error, (byte) 13));
                return;
            case 3:
                String str4 = LaunchActivity.D1;
                am.f3(new v15((Object) ((LaunchActivity) obj3), (Object) ((b76) obj2), tLObject, (TLObject) ((TLRPC.TL_wallPaper) obj), tL_error, (byte) 11));
                return;
            case 4:
                String str5 = LaunchActivity.D1;
                am.f3(new v15((LaunchActivity) obj3, tLObject, (ce) obj2, (b76) obj, tL_error, (byte) 10));
                return;
            case 5:
                am.f3(new v15((byte) 14, (wb6) obj3, tLObject, (TLRPC.TL_inputInvoiceSlug) obj2, (String) obj, tL_error));
                return;
            case 6:
                am.f3(new ty5((pi6) obj3, (ce[]) obj2, (TLRPC.TL_messageMediaVenue) obj, (byte) 20));
                return;
            case 7:
                am.f3(new v15((KeyEvent.Callback) ((zk6) obj3), tLObject, (Object) ((Bundle) obj2), tL_error, (TLObject) ((TLRPC.TL_auth_resendCode) obj), (byte) 16));
                return;
            case 8:
                am.f3(new v15((KeyEvent.Callback) ((cm6) obj3), tLObject, (Object) ((Bundle) obj2), tL_error, (TLObject) ((TL_account.verifyEmail) obj), (byte) 18));
                return;
            case 9:
                am.f3(new v15((KeyEvent.Callback) ((cm6) obj3), tLObject, (Object) ((Bundle) obj2), tL_error, (TLObject) ((TL_account.sendVerifyEmailCode) obj), (byte) 17));
                return;
            case 10:
                am.f3(new v15((Object) ((wm6) obj3), (Object) tLObject, (Object) ((TLRPC.TL_inputInvoicePremiumAuthCode) obj2), (Object) ((TLRPC.TL_inputStorePaymentAuthCode) obj), (Object) tL_error, (byte) 19));
                return;
            case 11:
                rx6 rx6Var = (rx6) obj3;
                TLRPC.TL_messages_faveSticker tL_messages_faveSticker = (TLRPC.TL_messages_faveSticker) obj;
                if (tL_error != null && hg4.r(tL_error.text) && obj2 != null) {
                    rx6Var.getFileRefController().u(new Object[]{tL_messages_faveSticker}, obj2);
                    return;
                } else {
                    am.f3(new qu6(rx6Var, (byte) 7));
                    return;
                }
            case 12:
                rx6 rx6Var2 = (rx6) obj3;
                TLRPC.TL_messages_saveRecentSticker tL_messages_saveRecentSticker = (TLRPC.TL_messages_saveRecentSticker) obj;
                if (tL_error != null && hg4.r(tL_error.text) && obj2 != null) {
                    rx6Var2.getFileRefController().u(new Object[]{tL_messages_saveRecentSticker}, obj2);
                    return;
                }
                return;
            case 13:
                am.f3(new u37(tL_error, (l61) obj3, (z71) obj2, (Runnable) obj, (byte) 4));
                return;
            case 14:
                nc7 nc7Var = (nc7) obj3;
                String str6 = (String) obj2;
                TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = (TL_stats.TL_loadAsyncGraph) obj;
                nc7Var.getClass();
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        xl1Var2 = cab.g0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), 1, false);
                    } catch (JSONException e) {
                        e.printStackTrace();
                        xl1Var2 = null;
                    }
                    xl1Var = xl1Var2;
                } else {
                    if (tLObject instanceof TL_stats.TL_statsGraphError) {
                        am.f3(new jn6(nc7Var, (TL_stats.TL_statsGraphError) tLObject, (byte) 23));
                    }
                    xl1Var = null;
                }
                am.f3(new v15((byte) 20, nc7Var, xl1Var, str6, tL_loadAsyncGraph, tL_error));
                return;
            case 15:
                kc7 kc7Var = (kc7) obj3;
                String str7 = (String) obj2;
                bab babVar = (bab) obj;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        xl1Var3 = cab.g0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), kc7Var.r.i, false);
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(kc7Var.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                am.f3(new u37(kc7Var, xl1Var3, str7, babVar, (byte) 5));
                return;
            case 16:
                li7 li7Var = (li7) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_messages_createChat tL_messages_createChat = (TLRPC.TL_messages_createChat) obj;
                if (tL_error != null) {
                    am.f3(new bf7(li7Var, tL_error, eVar, tL_messages_createChat, (byte) 2));
                    return;
                } else if (tLObject instanceof TLRPC.TL_messages_invitedUsers) {
                    TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) tLObject;
                    li7Var.Z3(tL_messages_invitedUsers.updates, false);
                    am.f3(new tg2(li7Var, tL_messages_invitedUsers, (byte) 9));
                    return;
                } else {
                    return;
                }
            case 17:
                li7 li7Var2 = (li7) obj3;
                e eVar2 = (e) obj2;
                TLRPC.TL_channels_createChannel tL_channels_createChannel = (TLRPC.TL_channels_createChannel) obj;
                if (tL_error != null) {
                    am.f3(new bf7(li7Var2, tL_error, eVar2, tL_channels_createChannel, (byte) 1));
                    return;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                li7Var2.Z3(updates, false);
                am.f3(new zd7(li7Var2, updates, (byte) 8));
                return;
            case 18:
                li7 li7Var3 = (li7) obj3;
                TLRPC.TL_messages_saveGif tL_messages_saveGif = (TLRPC.TL_messages_saveGif) obj;
                if (tL_error != null && hg4.r(tL_error.text)) {
                    li7Var3.getFileRefController().u(new Object[]{tL_messages_saveGif}, obj2);
                    return;
                }
                return;
            case 19:
                am.f3(new v15((byte) 22, (li7) obj3, tLObject, (Long) obj2, (n14) obj, tL_error));
                return;
            case 20:
                li7 li7Var4 = (li7) obj3;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) obj2;
                String str8 = (String) obj;
                if ((tLObject instanceof TLRPC.TL_boolTrue) && chatFull != null) {
                    am.f3(new vm6(li7Var4, chatFull, str8, (byte) 29));
                    return;
                }
                return;
            case 21:
                li7 li7Var5 = (li7) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                if (tLObject != null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    boolean T = ve2.T(chat);
                    int i3 = tL_messages_affectedHistory.pts;
                    int i4 = tL_messages_affectedHistory.pts_count;
                    if (T) {
                        li7Var5.W3(i3, i4, chat.id);
                    } else {
                        li7Var5.X3(i3, -1, i4);
                    }
                    zk7 messagesStorage = li7Var5.getMessagesStorage();
                    if (chat != null) {
                        j = -chat.id;
                    } else {
                        j = user.id;
                    }
                    messagesStorage.f2(j, null, false, 0, 0, false, null);
                    return;
                }
                return;
            case 22:
                li7 li7Var6 = (li7) obj3;
                pf7 pf7Var = (pf7) obj2;
                bc2 bc2Var = (bc2) obj;
                li7Var6.getClass();
                if (tLObject != null) {
                    li7Var6.Z3((TLRPC.Updates) tLObject, false);
                    am.f3(new xf7(li7Var6, (byte) 12));
                    if (pf7Var != null) {
                        pf7Var.run();
                        return;
                    }
                    return;
                } else if (tL_error != null && !"CHAT_NOT_MODIFIED".equals(tL_error.text)) {
                    if (bc2Var != null) {
                        bc2Var.run();
                        return;
                    }
                    return;
                } else if (pf7Var != null) {
                    pf7Var.run();
                    return;
                } else {
                    return;
                }
            case 23:
                am.f3(new v15((KeyEvent.Callback) ((fr7) obj3), (TLObject) ((TLRPC.TL_contacts_importedContacts) tLObject), (Object) ((TLRPC.TL_inputPhoneContact) obj2), tL_error, (TLObject) ((TLRPC.TL_contacts_importContacts) obj), (byte) 28));
                return;
            case 24:
                am.f3(new u37((bt7) obj3, (iu1) obj2, tLObject, (z95) obj, (byte) 13));
                return;
            case 25:
                am.f3(new w78((i88) obj3, tL_error, (Bundle) obj2, tLObject, (TLRPC.TL_auth_resendCode) obj, (byte) 1));
                return;
            case 26:
                p pVar = (p) obj3;
                m38 m38Var = (m38) obj2;
                TLObject tLObject2 = (TLObject) obj;
                pVar.getClass();
                if (tLObject instanceof TLRPC.TL_payments_validatedRequestedInfo) {
                    am.f3(new fi7(pVar, (TLRPC.TL_payments_validatedRequestedInfo) tLObject, m38Var, (byte) 28));
                    return;
                } else {
                    am.f3(new n98(pVar, tL_error, tLObject2, (byte) 2));
                    return;
                }
            case 27:
                p pVar2 = (p) obj3;
                pVar2.getClass();
                am.f3(new w78(pVar2, tL_error, tLObject, (String) obj2, (TL_account.getPassword) obj, (byte) 2));
                return;
            case 28:
                am.f3(new u37((ud8) obj3, tLObject, (TL_stories.StoryItem) obj2, (xkc) obj, (byte) 19));
                return;
            default:
                am.f3(new u37((si8) obj3, tLObject, (djc) obj2, (TLRPC.Photo) obj, (byte) 23));
                return;
        }
    }
}

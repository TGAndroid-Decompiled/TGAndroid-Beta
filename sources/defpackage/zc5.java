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
public final class zc5 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public zc5(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        am1 am1Var;
        am1 am1Var2;
        long j;
        byte b = this.a;
        am1 am1Var3 = null;
        int i = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                bm.f3(new kb5(tLObject, (ArrayList) obj3, (ArrayList) obj2, (o25) obj, (byte) 3));
                return;
            case 1:
                yj5 yj5Var = (yj5) obj3;
                String str = (String) obj;
                zj5 zj5Var = yj5Var.r;
                if (Objects.equals(yj5Var.h, (String) obj2) && (tLObject instanceof TLRPC.TL_messages_foundStickerSets)) {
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
                        if (!zj5Var.O || stickerSet.emojis) {
                            arrayList.add(tL_messages_stickerSet);
                        }
                    }
                    String trim = str.toLowerCase(Locale.ROOT).trim();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList t0 = sy6.d0(zj5.b0(zj5Var)).t0(zj5Var.f0());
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
                    bm.f3(new kb5(yj5Var, arrayList, arrayList3, str, (byte) 6));
                    return;
                }
                return;
            case 2:
                String str3 = LaunchActivity.D1;
                bm.f3(new o25((LaunchActivity) obj3, tLObject, (TLRPC.TL_messages_requestUrlAuth) obj2, (String) obj, tL_error, (byte) 13));
                return;
            case 3:
                String str4 = LaunchActivity.D1;
                bm.f3(new o25((Object) ((LaunchActivity) obj3), (Object) ((d86) obj2), tLObject, (TLObject) ((TLRPC.TL_wallPaper) obj), tL_error, (byte) 11));
                return;
            case 4:
                String str5 = LaunchActivity.D1;
                bm.f3(new o25((LaunchActivity) obj3, tLObject, (de) obj2, (d86) obj, tL_error, (byte) 10));
                return;
            case 5:
                bm.f3(new o25((byte) 14, (xc6) obj3, tLObject, (TLRPC.TL_inputInvoiceSlug) obj2, (String) obj, tL_error));
                return;
            case 6:
                bm.f3(new uz5((qj6) obj3, (de[]) obj2, (TLRPC.TL_messageMediaVenue) obj, (byte) 20));
                return;
            case 7:
                bm.f3(new o25((KeyEvent.Callback) ((am6) obj3), tLObject, (Object) ((Bundle) obj2), tL_error, (TLObject) ((TLRPC.TL_auth_resendCode) obj), (byte) 16));
                return;
            case 8:
                bm.f3(new o25((KeyEvent.Callback) ((dn6) obj3), tLObject, (Object) ((Bundle) obj2), tL_error, (TLObject) ((TL_account.verifyEmail) obj), (byte) 18));
                return;
            case 9:
                bm.f3(new o25((KeyEvent.Callback) ((dn6) obj3), tLObject, (Object) ((Bundle) obj2), tL_error, (TLObject) ((TL_account.sendVerifyEmailCode) obj), (byte) 17));
                return;
            case 10:
                bm.f3(new o25((Object) ((xn6) obj3), (Object) tLObject, (Object) ((TLRPC.TL_inputInvoicePremiumAuthCode) obj2), (Object) ((TLRPC.TL_inputStorePaymentAuthCode) obj), (Object) tL_error, (byte) 19));
                return;
            case 11:
                sy6 sy6Var = (sy6) obj3;
                TLRPC.TL_messages_faveSticker tL_messages_faveSticker = (TLRPC.TL_messages_faveSticker) obj;
                if (tL_error != null && yg4.r(tL_error.text) && obj2 != null) {
                    sy6Var.getFileRefController().u(new Object[]{tL_messages_faveSticker}, obj2);
                    return;
                } else {
                    bm.f3(new rv6(sy6Var, (byte) 7));
                    return;
                }
            case 12:
                sy6 sy6Var2 = (sy6) obj3;
                TLRPC.TL_messages_saveRecentSticker tL_messages_saveRecentSticker = (TLRPC.TL_messages_saveRecentSticker) obj;
                if (tL_error != null && yg4.r(tL_error.text) && obj2 != null) {
                    sy6Var2.getFileRefController().u(new Object[]{tL_messages_saveRecentSticker}, obj2);
                    return;
                }
                return;
            case 13:
                bm.f3(new a47(tL_error, (o61) obj3, (c81) obj2, (Runnable) obj, (byte) 5));
                return;
            case 14:
                od7 od7Var = (od7) obj3;
                String str6 = (String) obj2;
                TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = (TL_stats.TL_loadAsyncGraph) obj;
                od7Var.getClass();
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        am1Var2 = vbb.g0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), 1, false);
                    } catch (JSONException e) {
                        e.printStackTrace();
                        am1Var2 = null;
                    }
                    am1Var = am1Var2;
                } else {
                    if (tLObject instanceof TL_stats.TL_statsGraphError) {
                        bm.f3(new qo6(od7Var, (TL_stats.TL_statsGraphError) tLObject, (byte) 22));
                    }
                    am1Var = null;
                }
                bm.f3(new o25((byte) 20, od7Var, am1Var, str6, tL_loadAsyncGraph, tL_error));
                return;
            case 15:
                ld7 ld7Var = (ld7) obj3;
                String str7 = (String) obj2;
                ubb ubbVar = (ubb) obj;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        am1Var3 = vbb.g0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), ld7Var.r.i, false);
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(ld7Var.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                bm.f3(new a47(ld7Var, am1Var3, str7, ubbVar, (byte) 6));
                return;
            case 16:
                oj7 oj7Var = (oj7) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_messages_createChat tL_messages_createChat = (TLRPC.TL_messages_createChat) obj;
                if (tL_error != null) {
                    bm.f3(new eg7(oj7Var, tL_error, eVar, tL_messages_createChat, (byte) 2));
                    return;
                } else if (tLObject instanceof TLRPC.TL_messages_invitedUsers) {
                    TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) tLObject;
                    oj7Var.Z3(tL_messages_invitedUsers.updates, false);
                    bm.f3(new ch2(oj7Var, tL_messages_invitedUsers, (byte) 9));
                    return;
                } else {
                    return;
                }
            case 17:
                oj7 oj7Var2 = (oj7) obj3;
                e eVar2 = (e) obj2;
                TLRPC.TL_channels_createChannel tL_channels_createChannel = (TLRPC.TL_channels_createChannel) obj;
                if (tL_error != null) {
                    bm.f3(new eg7(oj7Var2, tL_error, eVar2, tL_channels_createChannel, (byte) 1));
                    return;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                oj7Var2.Z3(updates, false);
                bm.f3(new df7(oj7Var2, updates, (byte) 7));
                return;
            case 18:
                oj7 oj7Var3 = (oj7) obj3;
                TLRPC.TL_messages_saveGif tL_messages_saveGif = (TLRPC.TL_messages_saveGif) obj;
                if (tL_error != null && yg4.r(tL_error.text)) {
                    oj7Var3.getFileRefController().u(new Object[]{tL_messages_saveGif}, obj2);
                    return;
                }
                return;
            case 19:
                bm.f3(new o25((byte) 22, (oj7) obj3, tLObject, (Long) obj2, (d24) obj, tL_error));
                return;
            case 20:
                oj7 oj7Var4 = (oj7) obj3;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) obj2;
                String str8 = (String) obj;
                if ((tLObject instanceof TLRPC.TL_boolTrue) && chatFull != null) {
                    bm.f3(new wn6(oj7Var4, chatFull, str8, (byte) 29));
                    return;
                }
                return;
            case 21:
                oj7 oj7Var5 = (oj7) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                if (tLObject != null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    boolean T = bf2.T(chat);
                    int i3 = tL_messages_affectedHistory.pts;
                    int i4 = tL_messages_affectedHistory.pts_count;
                    if (T) {
                        oj7Var5.W3(i3, i4, chat.id);
                    } else {
                        oj7Var5.X3(i3, -1, i4);
                    }
                    cm7 messagesStorage = oj7Var5.getMessagesStorage();
                    if (chat != null) {
                        j = -chat.id;
                    } else {
                        j = user.id;
                    }
                    messagesStorage.i2(j, null, false, 0, 0, false, null);
                    return;
                }
                return;
            case 22:
                oj7 oj7Var6 = (oj7) obj3;
                sg7 sg7Var = (sg7) obj2;
                kc2 kc2Var = (kc2) obj;
                oj7Var6.getClass();
                if (tLObject != null) {
                    oj7Var6.Z3((TLRPC.Updates) tLObject, false);
                    bm.f3(new ah7(oj7Var6, (byte) 12));
                    if (sg7Var != null) {
                        sg7Var.run();
                        return;
                    }
                    return;
                } else if (tL_error != null && !"CHAT_NOT_MODIFIED".equals(tL_error.text)) {
                    if (kc2Var != null) {
                        kc2Var.run();
                        return;
                    }
                    return;
                } else if (sg7Var != null) {
                    sg7Var.run();
                    return;
                } else {
                    return;
                }
            case 23:
                bm.f3(new o25((KeyEvent.Callback) ((hs7) obj3), (TLObject) ((TLRPC.TL_contacts_importedContacts) tLObject), (Object) ((TLRPC.TL_inputPhoneContact) obj2), tL_error, (TLObject) ((TLRPC.TL_contacts_importContacts) obj), (byte) 28));
                return;
            case 24:
                bm.f3(new a47((eu7) obj3, (hu1) obj2, tLObject, (wa5) obj, (byte) 14));
                return;
            case 25:
                bm.f3(new e98((q98) obj3, tL_error, (Bundle) obj2, tLObject, (TLRPC.TL_auth_resendCode) obj, (byte) 1));
                return;
            case 26:
                p pVar = (p) obj3;
                k28 k28Var = (k28) obj2;
                TLObject tLObject2 = (TLObject) obj;
                pVar.getClass();
                if (tLObject instanceof TLRPC.TL_payments_validatedRequestedInfo) {
                    bm.f3(new xa8(pVar, (TLRPC.TL_payments_validatedRequestedInfo) tLObject, k28Var, (byte) 0));
                    return;
                } else {
                    bm.f3(new va8(pVar, tL_error, tLObject2, (byte) 2));
                    return;
                }
            case 27:
                p pVar2 = (p) obj3;
                pVar2.getClass();
                bm.f3(new e98(pVar2, tL_error, tLObject, (String) obj2, (TL_account.getPassword) obj, (byte) 2));
                return;
            case 28:
                bm.f3(new a47((cf8) obj3, tLObject, (TL_stories.StoryItem) obj2, (cnc) obj, (byte) 20));
                return;
            default:
                bm.f3(new a47((zj8) obj3, tLObject, (ilc) obj2, (TLRPC.Photo) obj, (byte) 24));
                return;
        }
    }
}

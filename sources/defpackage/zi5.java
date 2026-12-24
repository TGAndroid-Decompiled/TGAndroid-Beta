package defpackage;

import android.os.Bundle;
import android.widget.Toast;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tlgen.TLMethod_account_sendVerifyEmailCode;
import org.telegram.tlgen.TLMethod_account_verifyEmail;
import org.telegram.tlgen.TLMethod_auth_resendCode;
import org.telegram.tlgen.TLMethod_channels_createChannel;
import org.telegram.tlgen.TLMethod_contacts_importContacts;
import org.telegram.tlgen.TLMethod_messages_createChat;
import org.telegram.tlgen.TLMethod_messages_faveSticker;
import org.telegram.tlgen.TLMethod_messages_requestUrlAuth;
import org.telegram.tlgen.TLMethod_messages_saveGif;
import org.telegram.tlgen.TLMethod_messages_saveRecentSticker;
import org.telegram.tlgen.TLMethod_stats_loadAsyncGraph;
import org.telegram.tlgen.TLMethod_upload_getCdnFile;
import org.telegram.tlgen.TLMethod_upload_getFile;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.p;
public final class zi5 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public zi5(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        long j;
        byte b = this.a;
        un1 un1Var = null;
        int i = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                cn.g3(new xi5(tLObject, (ArrayList) obj3, (ArrayList) obj2, (p75) obj, (byte) 1));
                return;
            case 1:
                xp5 xp5Var = (xp5) obj3;
                String str = (String) obj;
                yp5 yp5Var = xp5Var.r;
                if (Objects.equals(xp5Var.h, (String) obj2) && (tLObject instanceof TLRPC.TL_messages_foundStickerSets)) {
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
                        if (!yp5Var.R || stickerSet.emojis) {
                            arrayList.add(tL_messages_stickerSet);
                        }
                    }
                    String trim = str.toLowerCase(Locale.ROOT).trim();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList u0 = x57.e0(yp5.h0(yp5Var)).u0(yp5Var.l0());
                    int size2 = u0.size();
                    while (i < size2) {
                        Object obj4 = u0.get(i);
                        i++;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj4;
                        String str2 = tL_messages_stickerSet2.set.short_name;
                        Locale locale = Locale.ROOT;
                        if (str2.toLowerCase(locale).contains(trim) || tL_messages_stickerSet2.set.title.toLowerCase(locale).contains(trim)) {
                            arrayList3.add(tL_messages_stickerSet2);
                        }
                    }
                    cn.g3(new xi5(xp5Var, arrayList, arrayList3, str, (byte) 4));
                    return;
                }
                return;
            case 2:
                String str3 = LaunchActivity.J1;
                cn.g3(new p75((LaunchActivity) obj3, tLObject, (TLMethod_messages_requestUrlAuth) obj2, (String) obj, tL_error, (byte) 13));
                return;
            case 3:
                String str4 = LaunchActivity.J1;
                cn.g3(new p75((LaunchActivity) obj3, (pc6) obj2, tLObject, (TLRPC.TL_wallPaper) obj, tL_error, (byte) 14));
                return;
            case 4:
                String str5 = LaunchActivity.J1;
                cn.g3(new p75((LaunchActivity) obj3, tLObject, (ef) obj2, (pc6) obj, tL_error, (byte) 11));
                return;
            case 5:
                cn.g3(new p75((byte) 15, (kj6) obj3, tLObject, (TLRPC.TL_inputInvoiceSlug) obj2, (String) obj, tL_error));
                return;
            case 6:
                cn.g3(new k56((eq6) obj3, (ef[]) obj2, (TLRPC.TL_messageMediaVenue) obj, (byte) 23));
                return;
            case 7:
                cn.g3(new p75((o6b) ((ps6) obj3), tLObject, (Bundle) obj2, tL_error, (TLMethod) ((TLMethod_auth_resendCode) obj), (byte) 17));
                return;
            case 8:
                cn.g3(new p75((o6b) ((tt6) obj3), tLObject, (Bundle) obj2, tL_error, (TLMethod) ((TLMethod_account_verifyEmail) obj), (byte) 18));
                return;
            case 9:
                cn.g3(new p75((o6b) ((tt6) obj3), tLObject, (Bundle) obj2, tL_error, (TLMethod) ((TLMethod_account_sendVerifyEmailCode) obj), (byte) 19));
                return;
            case 10:
                cn.g3(new p75((nu6) obj3, tLObject, (TLRPC.TL_inputInvoicePremiumAuthCode) obj2, (TLRPC.TL_inputStorePaymentAuthCode) obj, tL_error, (byte) 21));
                return;
            case 11:
                ((by6) obj3).e((zx6) obj2, (TLMethod_upload_getCdnFile) obj, tLObject, tL_error);
                return;
            case 12:
                ((by6) obj3).e((zx6) obj2, (TLMethod_upload_getFile) obj, tLObject, tL_error);
                return;
            case 13:
                ((AtomicReference) obj3).set(tLObject);
                ((AtomicReference) obj2).set(tL_error);
                ((CountDownLatch) obj).countDown();
                return;
            case 14:
                x57 x57Var = (x57) obj3;
                TLMethod_messages_faveSticker tLMethod_messages_faveSticker = (TLMethod_messages_faveSticker) obj;
                if (tL_error != null && ql4.r(tL_error.text) && obj2 != null) {
                    x57Var.getFileRefController().u(new Object[]{tLMethod_messages_faveSticker}, obj2);
                    return;
                } else {
                    cn.g3(new w27(x57Var, (byte) 7));
                    return;
                }
            case 15:
                x57 x57Var2 = (x57) obj3;
                TLMethod_messages_saveRecentSticker tLMethod_messages_saveRecentSticker = (TLMethod_messages_saveRecentSticker) obj;
                if (tL_error != null && ql4.r(tL_error.text) && obj2 != null) {
                    x57Var2.getFileRefController().u(new Object[]{tLMethod_messages_saveRecentSticker}, obj2);
                    return;
                }
                return;
            case 16:
                cn.g3(new yb7(tL_error, (f81) obj3, (t91) obj2, (Runnable) obj, (byte) 4));
                return;
            case 17:
                qk7 qk7Var = (qk7) obj3;
                String str6 = (String) obj2;
                TLMethod_stats_loadAsyncGraph tLMethod_stats_loadAsyncGraph = (TLMethod_stats_loadAsyncGraph) obj;
                qk7Var.getClass();
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        un1Var = llb.m0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), 1, false);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    cn.g3(new fe7(qk7Var, (TL_stats.TL_statsGraphError) tLObject, (byte) 3));
                }
                cn.g3(new p75((byte) 22, qk7Var, un1Var, str6, tLMethod_stats_loadAsyncGraph, tL_error));
                return;
            case 18:
                nk7 nk7Var = (nk7) obj3;
                String str7 = (String) obj2;
                lz lzVar = (lz) obj;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        un1Var = llb.m0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), nk7Var.r.i, false);
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(nk7Var.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                cn.g3(new yb7(nk7Var, un1Var, str7, lzVar, (byte) 5));
                return;
            case 19:
                pq7 pq7Var = (pq7) obj3;
                e eVar = (e) obj2;
                TLMethod_messages_createChat tLMethod_messages_createChat = (TLMethod_messages_createChat) obj;
                if (tL_error != null) {
                    cn.g3(new om7(pq7Var, tL_error, eVar, tLMethod_messages_createChat, (byte) 2));
                    return;
                } else if (tLObject instanceof TLRPC.TL_messages_invitedUsers) {
                    TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) tLObject;
                    pq7Var.d4(tL_messages_invitedUsers.updates, false);
                    cn.g3(new jj2(pq7Var, tL_messages_invitedUsers, (byte) 9));
                    return;
                } else {
                    return;
                }
            case 20:
                pq7 pq7Var2 = (pq7) obj3;
                e eVar2 = (e) obj2;
                TLMethod_channels_createChannel tLMethod_channels_createChannel = (TLMethod_channels_createChannel) obj;
                if (tL_error != null) {
                    cn.g3(new om7(pq7Var2, tL_error, eVar2, tLMethod_channels_createChannel, (byte) 1));
                    return;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                pq7Var2.d4(updates, false);
                cn.g3(new fe7(pq7Var2, updates, (byte) 17));
                return;
            case 21:
                pq7 pq7Var3 = (pq7) obj3;
                TLMethod_messages_saveGif tLMethod_messages_saveGif = (TLMethod_messages_saveGif) obj;
                if (tL_error != null && ql4.r(tL_error.text)) {
                    pq7Var3.getFileRefController().u(new Object[]{tLMethod_messages_saveGif}, obj2);
                    return;
                }
                return;
            case 22:
                cn.g3(new p75((byte) 25, (pq7) obj3, tLObject, (Long) obj2, (f64) obj, tL_error));
                return;
            case 23:
                pq7 pq7Var4 = (pq7) obj3;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) obj2;
                String str8 = (String) obj;
                if ((tLObject instanceof TLRPC.TL_boolTrue) && chatFull != null) {
                    cn.g3(new vn7(pq7Var4, chatFull, str8, (byte) 3));
                    return;
                }
                return;
            case 24:
                pq7 pq7Var5 = (pq7) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                if (tLObject != null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    boolean T = hh2.T(chat);
                    int i3 = tL_messages_affectedHistory.pts;
                    int i4 = tL_messages_affectedHistory.pts_count;
                    if (T) {
                        pq7Var5.a4(i3, i4, chat.id);
                    } else {
                        pq7Var5.b4(i3, -1, i4);
                    }
                    et7 messagesStorage = pq7Var5.getMessagesStorage();
                    if (chat != null) {
                        j = -chat.id;
                    } else {
                        j = user.id;
                    }
                    messagesStorage.i2(j, null, false, 0, 0, false, null);
                    return;
                }
                return;
            case 25:
                pq7 pq7Var6 = (pq7) obj3;
                xn7 xn7Var = (xn7) obj2;
                ke2 ke2Var = (ke2) obj;
                pq7Var6.getClass();
                if (tLObject != null) {
                    pq7Var6.d4((TLRPC.Updates) tLObject, false);
                    cn.g3(new co7(pq7Var6, (byte) 13));
                    if (xn7Var != null) {
                        xn7Var.run();
                        return;
                    }
                    return;
                } else if (tL_error != null && !"CHAT_NOT_MODIFIED".equals(tL_error.text)) {
                    if (ke2Var != null) {
                        ke2Var.run();
                        return;
                    }
                    return;
                } else if (xn7Var != null) {
                    xn7Var.run();
                    return;
                } else {
                    return;
                }
            case 26:
                cn.g3(new tz7((vz7) obj3, (TLRPC.TL_contacts_importedContacts) tLObject, (TLRPC.TL_inputPhoneContact) obj2, tL_error, (TLMethod_contacts_importContacts) obj, (byte) 0));
                return;
            case 27:
                cn.g3(new yb7((r18) obj3, (xv1) obj2, tLObject, (tg5) obj, (byte) 13));
                return;
            case 28:
                cn.g3(new tz7((Object) ((sh8) obj3), tL_error, (Object) ((Bundle) obj2), (Object) tLObject, (TLObject) ((TLMethod_auth_resendCode) obj), (byte) 3));
                return;
            default:
                p pVar = (p) obj3;
                d28 d28Var = (d28) obj2;
                TLMethod tLMethod = (TLMethod) obj;
                pVar.getClass();
                if (tLObject instanceof TLRPC.TL_payments_validatedRequestedInfo) {
                    cn.g3(new r98(pVar, (TLRPC.TL_payments_validatedRequestedInfo) tLObject, d28Var, (byte) 6));
                    return;
                } else {
                    cn.g3(new r98(pVar, tL_error, tLMethod, (byte) 7));
                    return;
                }
        }
    }
}

package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import android.util.LruCache;
import android.util.SparseArray;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.OpenAttachedMenuBotReceiver;
import org.telegram.messenger.OpenChatReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_account_getChannelDefaultEmojiStatuses;
import org.telegram.tlgen.TLMethod_account_getDefaultEmojiStatuses;
import org.telegram.tlgen.TLMethod_account_getRecentEmojiStatuses;
import org.telegram.tlgen.TLMethod_channels_getMessages;
import org.telegram.tlgen.TLMethod_contacts_getTopPeers;
import org.telegram.tlgen.TLMethod_contacts_resetTopPeerRating;
import org.telegram.tlgen.TLMethod_help_getPremiumPromo;
import org.telegram.tlgen.TLMethod_messages_faveSticker;
import org.telegram.tlgen.TLMethod_messages_getAllDrafts;
import org.telegram.tlgen.TLMethod_messages_getAllStickers;
import org.telegram.tlgen.TLMethod_messages_getArchivedStickers;
import org.telegram.tlgen.TLMethod_messages_getAttachMenuBots;
import org.telegram.tlgen.TLMethod_messages_getAvailableReactions;
import org.telegram.tlgen.TLMethod_messages_getDefaultTagReactions;
import org.telegram.tlgen.TLMethod_messages_getEmojiStickers;
import org.telegram.tlgen.TLMethod_messages_getFeaturedEmojiStickers;
import org.telegram.tlgen.TLMethod_messages_getFeaturedStickers;
import org.telegram.tlgen.TLMethod_messages_getMaskStickers;
import org.telegram.tlgen.TLMethod_messages_getMessages;
import org.telegram.tlgen.TLMethod_messages_getRecentReactions;
import org.telegram.tlgen.TLMethod_messages_getSearchCounters;
import org.telegram.tlgen.TLMethod_messages_getStickerSet;
import org.telegram.tlgen.TLMethod_messages_getStickers;
import org.telegram.tlgen.TLMethod_messages_getTopReactions;
import org.telegram.tlgen.TLMethod_messages_installStickerSet;
import org.telegram.tlgen.TLMethod_messages_readFeaturedStickers;
import org.telegram.tlgen.TLMethod_messages_saveRecentSticker;
import org.telegram.tlgen.TLMethod_messages_search;
import org.telegram.tlgen.TLMethod_messages_searchEmojiStickerSets;
import org.telegram.tlgen.TLMethod_messages_searchStickerSets;
import org.telegram.tlgen.TLMethod_messages_uninstallStickerSet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.WalletEngine2;
public final class x57 extends li0 {
    public static final Pattern X1 = Pattern.compile("\\*\\*(.+?)\\*\\*");
    public static final Pattern Y1 = Pattern.compile("__(.+?)__");
    public static final Pattern Z1 = Pattern.compile("\\|\\|(.+?)\\|\\|");
    public static final Pattern a2 = Pattern.compile("~~(.+?)~~");
    public static final String b2 = "org.telegram.messenger.SHORTCUT_SHARE";
    public static volatile x57[] c2 = new x57[4];
    public static final Object[] d2 = new Object[4];
    public static Paint e2;
    public static Paint f2;
    public static RectF g2;
    private static Path h2;
    public static final boolean i2;
    public static final jm6 j2;
    public static final Pattern k2;
    public final boolean[] A0;
    public boolean A1;
    public final boolean[] B0;
    public final HashMap B1;
    public TLRPC.Document C0;
    public final mv6 C1;
    public final j4a D0;
    public final HashMap D1;
    public final ArrayList E0;
    public final mv6 E1;
    public final ArrayList F0;
    public final HashMap F1;
    public boolean G0;
    public final HashSet G1;
    public TLRPC.TL_help_premiumPromo H;
    public final long[] H0;
    public boolean H1;
    public boolean I;
    public final ArrayList[] I0;
    public final ArrayList I1;
    public int J;
    public final Long[] J0;
    public final ArrayList J1;
    public final ArrayList[] K;
    public final boolean[] K0;
    public final ArrayList K1;
    public final mv6[] L;
    public final boolean[] L0;
    public boolean L1;
    public final mv6 M;
    public final HashSet M0;
    public boolean M1;
    public final mv6 N;
    public boolean N0;
    public boolean N1;
    public final ArrayList O;
    public final HashMap O0;
    public boolean O1;
    public final ArrayList P;
    public int P0;
    public TLRPC.TL_emojiList P1;
    public final mv6 Q;
    public int Q0;
    public TLRPC.TL_emojiList Q1;
    public final ConcurrentHashMap R;
    public long R0;
    public TLRPC.TL_emojiList R1;
    public TLRPC.TL_messages_stickerSet S;
    public long S0;
    public TLRPC.TL_emojiList S1;
    public TLRPC.TL_messages_stickerSet T;
    public long T0;
    public boolean T1;
    public final HashMap U;
    public pm9 U0;
    public final mv6 U1;
    public final mv6 V;
    public int V0;
    public final HashMap V1;
    public final HashSet W;
    public int W0;
    public final LruCache W1;
    public final mv6 X;
    public TLRPC.User X0;
    public final Runnable[] Y;
    public TLRPC.Chat Y0;
    public final boolean[] Z;
    public int Z0;
    public long a;
    public final boolean[] a0;
    public final int[] a1;
    public TLRPC.TL_attachMenuBots b;
    public final long[] b0;
    public final boolean[] b1;
    public boolean c;
    public final int[] c0;
    public final ArrayList c1;
    public boolean d;
    public final HashMap d0;
    public final ArrayList d1;
    public int e;
    public final HashMap e0;
    public ArrayList e1;
    public int f;
    public final int[] f0;
    public final SparseArray[] f1;
    public mv6 g0;
    public final ArrayList g1;
    public final ArrayList h;
    public HashMap h0;
    public String h1;
    public HashMap i0;
    public int i1;
    public final ArrayList[] j0;
    public boolean j1;
    public final boolean[] k0;
    public boolean k1;
    public final boolean[] l0;
    public boolean l1;
    public ArrayList m0;
    public ArrayList m1;
    public final ArrayList n;
    public boolean n0;
    public ArrayList n1;
    public boolean o0;
    public ArrayList o1;
    public boolean p0;
    public ArrayList p1;
    public boolean q0;
    public boolean q1;
    public final HashMap r;
    public boolean r0;
    public boolean r1;
    public String s;
    public boolean s0;
    public final HashMap s1;
    public final long[] t0;
    public final mv6 t1;
    public final int[] u0;
    public final mv6 u1;
    public boolean v0;
    public SharedPreferences v1;
    public boolean w;
    public final ArrayList[] w0;
    public final mv6 w1;
    public int x;
    public final mv6[] x0;
    public final mv6 x1;
    public boolean y;
    public final ArrayList[] y0;
    public final mv6 y1;
    public final ArrayList[] z0;
    public final SharedPreferences z1;

    static {
        for (int i = 0; i < 4; i++) {
            d2[i] = new Object();
        }
        i2 = true;
        j2 = new jm6((byte) 10);
        k2 = Pattern.compile("(?<![A-Za-z0-9_+/=:-])(?:-?[0-9]{1,10}:[0-9a-fA-F]{64}|[A-Za-z0-9_+/-]{48})(?![A-Za-z0-9_+/=:-])");
    }

    public x57(int i) {
        super(i);
        SharedPreferences l;
        String key;
        long longValue;
        SerializedData serializedData;
        boolean z;
        int i3;
        long j;
        this.b = new TLRPC.TL_attachMenuBots();
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.r = new HashMap();
        this.K = new ArrayList[]{new ArrayList(), new ArrayList(), new ArrayList(0), new ArrayList(), new ArrayList(), new ArrayList()};
        this.L = new mv6[]{new mv6(), new mv6(), new mv6(), new mv6(), new mv6(), new mv6()};
        this.M = new mv6();
        this.N = new mv6();
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.Q = new mv6();
        this.R = new ConcurrentHashMap(100, 1.0f, 1);
        this.S = null;
        this.T = null;
        this.U = new HashMap();
        this.V = new mv6();
        this.W = new HashSet();
        this.X = new mv6();
        this.Y = new Runnable[7];
        this.Z = new boolean[7];
        this.a0 = new boolean[7];
        this.b0 = new long[7];
        this.c0 = new int[7];
        this.d0 = new HashMap();
        this.e0 = new HashMap();
        this.f0 = new int[7];
        this.g0 = new mv6();
        this.h0 = new HashMap();
        this.i0 = new HashMap();
        this.j0 = new ArrayList[]{new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList()};
        this.k0 = new boolean[9];
        this.l0 = new boolean[9];
        this.m0 = new ArrayList();
        this.t0 = new long[2];
        this.u0 = new int[2];
        this.w0 = new ArrayList[]{new ArrayList(), new ArrayList()};
        this.x0 = new mv6[]{new mv6(), new mv6()};
        this.y0 = new ArrayList[]{new ArrayList(), new ArrayList()};
        this.z0 = new ArrayList[]{new ArrayList(), new ArrayList()};
        this.A0 = new boolean[2];
        this.B0 = new boolean[2];
        this.E0 = new ArrayList();
        this.F0 = new ArrayList();
        this.H0 = new long[4];
        this.I0 = new ArrayList[4];
        this.J0 = new Long[4];
        this.K0 = new boolean[4];
        this.L0 = new boolean[4];
        this.M0 = new HashSet();
        this.O0 = new HashMap();
        this.a1 = new int[]{0, 0};
        this.b1 = new boolean[]{false, false};
        this.c1 = new ArrayList();
        this.d1 = new ArrayList();
        this.e1 = new ArrayList();
        this.f1 = new SparseArray[]{new SparseArray(), new SparseArray()};
        this.g1 = new ArrayList();
        this.m1 = new ArrayList();
        this.n1 = new ArrayList();
        this.o1 = new ArrayList();
        this.p1 = new ArrayList();
        this.s1 = new HashMap();
        this.t1 = new mv6();
        this.u1 = new mv6();
        this.w1 = new mv6();
        this.x1 = new mv6();
        this.y1 = new mv6();
        this.B1 = new HashMap();
        this.C1 = new mv6();
        this.D1 = new HashMap();
        this.E1 = new mv6();
        this.F1 = new HashMap();
        this.G1 = new HashSet();
        this.H1 = false;
        this.I1 = new ArrayList();
        this.J1 = new ArrayList();
        this.K1 = new ArrayList();
        this.T1 = false;
        this.U1 = new mv6();
        this.V1 = new HashMap();
        this.W1 = new LruCache(25);
        if (this.currentAccount == 0) {
            l = a.b.getSharedPreferences("drafts", 0);
            this.z1 = l;
        } else {
            l = ds1.l(new StringBuilder("drafts"), this.currentAccount, a.b, 0);
            this.z1 = l;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, ?> entry : l.getAll().entrySet()) {
            try {
                key = entry.getKey();
                longValue = Utilities.A(key).longValue();
                serializedData = new SerializedData(Utilities.v((String) entry.getValue()));
            } catch (Exception unused) {
            }
            if (!key.startsWith("r_")) {
                z = key.startsWith("rt_");
                if (!z) {
                    TLRPC.DraftMessage TLdeserialize = TLRPC.DraftMessage.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                    if (TLdeserialize != null) {
                        mv6 mv6Var = (mv6) this.x1.f(longValue);
                        if (mv6Var == null) {
                            mv6Var = new mv6();
                            this.x1.k(longValue, mv6Var);
                        }
                        if (key.startsWith("t_")) {
                            j = Utilities.A(key.substring(key.lastIndexOf(95) + 1)).longValue();
                        } else {
                            j = 0;
                        }
                        mv6Var.k(j, TLdeserialize);
                    }
                    serializedData.cleanup();
                }
            } else {
                z = false;
            }
            TLRPC.Message TLdeserialize2 = TLRPC.Message.TLdeserialize(serializedData, serializedData.readInt32(true), true);
            if (TLdeserialize2 != null) {
                TLdeserialize2.readAttachPath(serializedData, getUserConfig().n);
                mv6 mv6Var2 = (mv6) this.y1.f(longValue);
                if (mv6Var2 == null) {
                    mv6Var2 = new mv6();
                    this.y1.k(longValue, mv6Var2);
                }
                if (z) {
                    i3 = Utilities.z(key.substring(key.lastIndexOf(95) + 1)).intValue();
                } else {
                    i3 = 0;
                }
                mv6Var2.k(i3, TLdeserialize2);
                if (TLdeserialize2.reply_to != null) {
                    arrayList.add(TLdeserialize2);
                }
            }
            serializedData.cleanup();
        }
        if (!arrayList.isEmpty()) {
            getMessagesStorage().a.b(new i47(this, arrayList, (byte) 1));
        }
        f1("tg_placeholders_android", false, true);
        SharedPreferences l2 = ds1.l(new StringBuilder("emojithemes_config_"), this.currentAccount, a.b, 0);
        int i4 = l2.getInt("count", 0);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new bj2(h64.b(this.currentAccount)));
        for (int i5 = 0; i5 < i4; i5++) {
            SerializedData serializedData2 = new SerializedData(Utilities.v(l2.getString("theme_" + i5, "")));
            try {
                h64 c = h64.c(this.currentAccount, TLRPC.Theme.TLdeserialize(serializedData2, serializedData2.readInt32(true), true));
                if (c.f.size() >= 4) {
                    arrayList2.add(new bj2(c));
                }
                oj2.s.b(new f25((Object) this, (Object) arrayList2, false, (byte) 9));
            } catch (Throwable th) {
                tk4.g(th, true);
            }
        }
        Y0(false);
        J0(false);
        J0(true);
        this.D0 = new j4a(this.currentAccount);
        this.e = getMessagesController().d4.getInt("menuBotsUpdateDate", 0);
    }

    public static boolean B(int r5, java.util.ArrayList r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x57.B(int, java.util.ArrayList, boolean):boolean");
    }

    public static boolean B0(TL_aicompose.inputAiComposeStyle inputaicomposestyle) {
        if (inputaicomposestyle != null) {
            if (inputaicomposestyle.tone != null || !TextUtils.isEmpty(inputaicomposestyle.to_lang) || inputaicomposestyle.emojify) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean C0(int i, long j) {
        String str;
        if (Build.VERSION.SDK_INT >= 26) {
            if (i == 0) {
                str = "sdid_";
            } else {
                str = "bdid_";
            }
            String l = yz6.l(j, str);
            List l2 = g3b.l(a.b);
            for (int i3 = 0; i3 < l2.size(); i3++) {
                if (((b3b) l2.get(i3)).b.equals(l)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static CharacterStyle M(CharacterStyle characterStyle, c7c c7cVar, c7c c7cVar2, boolean z) {
        c7c c7cVar3 = new c7c(c7cVar);
        if (c7cVar2 != null) {
            if (z) {
                c7cVar3.c(c7cVar2);
            } else {
                c7cVar3.a = c7cVar2.a;
                c7cVar3.d = c7cVar2.d;
            }
        }
        if (characterStyle instanceof d7c) {
            return new d7c(c7cVar3, 0);
        }
        if (characterStyle instanceof ntc) {
            return new ntc(((ntc) characterStyle).getURL(), c7cVar3);
        }
        return null;
    }

    public static boolean N(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.size() != arrayList2.size()) {
            return false;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) arrayList.get(i);
            TLRPC.MessageEntity messageEntity2 = (TLRPC.MessageEntity) arrayList2.get(i);
            if (messageEntity.getClass() != messageEntity2.getClass() || messageEntity.offset != messageEntity2.offset || messageEntity.length != messageEntity2.length || !TextUtils.equals(messageEntity.url, messageEntity2.url) || !TextUtils.equals(messageEntity.language, messageEntity2.language) || (((messageEntity instanceof TLRPC.TL_inputMessageEntityMentionName) && ((TLRPC.TL_inputMessageEntityMentionName) messageEntity).user_id != ((TLRPC.TL_inputMessageEntityMentionName) messageEntity2).user_id) || (((messageEntity instanceof TLRPC.TL_messageEntityMentionName) && ((TLRPC.TL_messageEntityMentionName) messageEntity).user_id != ((TLRPC.TL_messageEntityMentionName) messageEntity2).user_id) || ((messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) && ((TLRPC.TL_messageEntityCustomEmoji) messageEntity).document_id != ((TLRPC.TL_messageEntityCustomEmoji) messageEntity2).document_id)))) {
                return false;
            }
        }
        return true;
    }

    public static void P1(ArrayList arrayList) {
        int i = 0;
        while (i < arrayList.size()) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
            if (message == null || (message instanceof TLRPC.TL_messageEmpty) || (message.action instanceof TLRPC.TL_messageActionHistoryClear)) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
    }

    public static ArrayList X0(SharedPreferences sharedPreferences) {
        int i = sharedPreferences.getInt("count", 0);
        ArrayList arrayList = new ArrayList(i);
        if (i > 0) {
            for (int i3 = 0; i3 < i; i3++) {
                SerializedData serializedData = new SerializedData(Utilities.v(sharedPreferences.getString("object_" + i3, "")));
                try {
                    arrayList.add(TLRPC.Reaction.TLdeserialize(serializedData, serializedData.readInt32(true), true));
                } catch (Throwable th) {
                    tk4.g(th, true);
                }
            }
        }
        return arrayList;
    }

    public static void X1(SharedPreferences sharedPreferences, long j, ArrayList arrayList) {
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", arrayList.size());
        edit.putLong("hash", j);
        for (int i = 0; i < arrayList.size(); i++) {
            TLObject tLObject = (TLObject) arrayList.get(i);
            SerializedData serializedData = new SerializedData(tLObject.getObjectSize());
            tLObject.serializeToStream(serializedData);
            edit.putString("object_" + i, Utilities.f(serializedData.toByteArray()));
        }
        edit.apply();
    }

    public static void a(ArrayList arrayList, CharSequence charSequence, Paint.FontMetricsInt fontMetricsInt) {
        co[] coVarArr;
        co coVar;
        if (arrayList != null) {
            Spannable spannable = (Spannable) charSequence;
            for (co coVar2 : (co[]) spannable.getSpans(0, spannable.length(), co.class)) {
                if (coVar2 != null) {
                    spannable.removeSpan(coVar2);
                }
            }
            for (int i = 0; i < arrayList.size(); i++) {
                TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) arrayList.get(i);
                if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                    TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                    int i3 = messageEntity.offset;
                    int i4 = messageEntity.length + i3;
                    if (i3 < i4 && i4 <= spannable.length()) {
                        if (tL_messageEntityCustomEmoji.document != null) {
                            coVar = new co(tL_messageEntityCustomEmoji.document, fontMetricsInt);
                        } else {
                            coVar = new co(tL_messageEntityCustomEmoji.document_id, fontMetricsInt);
                        }
                        spannable.setSpan(coVar, i3, i4, 33);
                    }
                }
            }
        }
    }

    public static TLRPC.TL_inputStickerSetID c0(TLRPC.StickerSet stickerSet) {
        if (stickerSet != null) {
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
            tL_inputStickerSetID.id = stickerSet.id;
            tL_inputStickerSetID.access_hash = stickerSet.access_hash;
            return tL_inputStickerSetID;
        }
        return null;
    }

    public static TLRPC.TL_inputStickerSetItem d0(TLRPC.Document document, String str) {
        TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem = new TLRPC.TL_inputStickerSetItem();
        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
        tL_inputStickerSetItem.document = tL_inputDocument;
        tL_inputDocument.id = document.id;
        tL_inputDocument.access_hash = document.access_hash;
        tL_inputDocument.file_reference = document.file_reference;
        tL_inputStickerSetItem.emoji = str;
        return tL_inputStickerSetItem;
    }

    public static void e(int i, int i3, int i4, ArrayList arrayList) {
        if ((i & 256) != 0) {
            TLRPC.TL_messageEntitySpoiler tL_messageEntitySpoiler = new TLRPC.TL_messageEntitySpoiler();
            tL_messageEntitySpoiler.offset = i3;
            tL_messageEntitySpoiler.length = i4 - i3;
            arrayList.add(tL_messageEntitySpoiler);
        }
        if ((i & 1) != 0) {
            TLRPC.TL_messageEntityBold tL_messageEntityBold = new TLRPC.TL_messageEntityBold();
            tL_messageEntityBold.offset = i3;
            tL_messageEntityBold.length = i4 - i3;
            arrayList.add(tL_messageEntityBold);
        }
        if ((i & 2) != 0) {
            TLRPC.TL_messageEntityItalic tL_messageEntityItalic = new TLRPC.TL_messageEntityItalic();
            tL_messageEntityItalic.offset = i3;
            tL_messageEntityItalic.length = i4 - i3;
            arrayList.add(tL_messageEntityItalic);
        }
        if ((i & 4) != 0) {
            TLRPC.TL_messageEntityCode tL_messageEntityCode = new TLRPC.TL_messageEntityCode();
            tL_messageEntityCode.offset = i3;
            tL_messageEntityCode.length = i4 - i3;
            arrayList.add(tL_messageEntityCode);
        }
        if ((i & 8) != 0) {
            TLRPC.TL_messageEntityStrike tL_messageEntityStrike = new TLRPC.TL_messageEntityStrike();
            tL_messageEntityStrike.offset = i3;
            tL_messageEntityStrike.length = i4 - i3;
            arrayList.add(tL_messageEntityStrike);
        }
        if ((i & 16) != 0) {
            TLRPC.TL_messageEntityUnderline tL_messageEntityUnderline = new TLRPC.TL_messageEntityUnderline();
            tL_messageEntityUnderline.offset = i3;
            tL_messageEntityUnderline.length = i4 - i3;
            arrayList.add(tL_messageEntityUnderline);
        }
    }

    public static x57 e0(int i) {
        x57 x57Var;
        x57 x57Var2 = c2[i];
        if (x57Var2 == null) {
            synchronized (d2) {
                x57Var = c2[i];
                if (x57Var == null) {
                    x57[] x57VarArr = c2;
                    x57 x57Var3 = new x57(i);
                    x57VarArr[i] = x57Var3;
                    x57Var = x57Var3;
                }
            }
            return x57Var;
        }
        return x57Var2;
    }

    public static void f(defpackage.d7c r16, int r17, int r18, android.text.Spannable r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x57.f(d7c, int, int, android.text.Spannable, boolean):void");
    }

    public static void g(fi7 fi7Var, Spannable spannable) {
        i(fi7Var.k.entities, fi7Var.v, spannable, -1);
    }

    public static void h(ArrayList arrayList, CharSequence charSequence, Spannable spannable) {
        i(arrayList, charSequence, spannable, -1);
    }

    public static CharSequence h2(int i, int i3, CharSequence charSequence) {
        if (charSequence instanceof SpannableStringBuilder) {
            return charSequence.subSequence(i, i3);
        }
        if (charSequence instanceof SpannedString) {
            return ((SpannedString) charSequence).subSequence(i, i3);
        }
        return TextUtils.substring(charSequence, i, i3);
    }

    public static void i(ArrayList arrayList, CharSequence charSequence, Spannable spannable, int i) {
        int i3;
        ArrayList arrayList2;
        ArrayList v0;
        int i4;
        int i5;
        int i6;
        int i7;
        for (d7c d7cVar : (d7c[]) spannable.getSpans(0, spannable.length(), d7c.class)) {
            spannable.removeSpan(d7cVar);
        }
        int i8 = 1;
        int i9 = 100;
        if (arrayList != null && arrayList.size() > 100) {
            v0 = v0(arrayList, charSequence, i);
            i3 = 1;
        } else {
            if (arrayList != null && !arrayList.isEmpty() && charSequence != null && charSequence.length() != 0 && arrayList.size() <= 1000) {
                ArrayList arrayList3 = new ArrayList(arrayList.size());
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) arrayList.get(i10);
                    if (messageEntity != null) {
                        arrayList3.add(messageEntity);
                    }
                }
                Collections.sort(arrayList3, new jm6((byte) 9));
                ArrayList arrayList4 = new ArrayList();
                int size2 = arrayList3.size();
                int i11 = 0;
                int i12 = 0;
                loop3: while (true) {
                    if (i11 < size2) {
                        TLRPC.MessageEntity messageEntity2 = (TLRPC.MessageEntity) arrayList3.get(i11);
                        if (messageEntity2.length > 0 && (i6 = messageEntity2.offset) >= 0 && i6 < charSequence.length() && !(messageEntity2 instanceof TLRPC.TL_messageEntityCustomEmoji)) {
                            ?? obj = new Object();
                            int i13 = messageEntity2.offset;
                            obj.b = i13;
                            obj.c = Math.min(messageEntity2.length, charSequence.length() - obj.b) + i13;
                            if (messageEntity2 instanceof TLRPC.TL_messageEntitySpoiler) {
                                i7 = 256;
                                obj.a = 256;
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityStrike) {
                                i7 = 8;
                                obj.a = 8;
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityUnderline) {
                                i7 = 16;
                                obj.a = 16;
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityBold) {
                                obj.a = i8;
                                i7 = i8;
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityItalic) {
                                i7 = 2;
                                obj.a = 2;
                            } else if (!(messageEntity2 instanceof TLRPC.TL_messageEntityCode) && !(messageEntity2 instanceof TLRPC.TL_messageEntityPre)) {
                                if (messageEntity2 instanceof TLRPC.TL_messageEntityMentionName) {
                                    obj.a = 64;
                                    obj.d = messageEntity2;
                                } else if (messageEntity2 instanceof TLRPC.TL_inputMessageEntityMentionName) {
                                    obj.a = 64;
                                    obj.d = messageEntity2;
                                } else {
                                    i7 = 128;
                                    obj.a = 128;
                                    obj.d = messageEntity2;
                                }
                                i7 = 64;
                            } else {
                                i7 = 4;
                                obj.a = 4;
                            }
                            if (messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl) {
                                i7 |= 1024;
                                obj.a = i7;
                            }
                            obj.a = i7 & i;
                            int size3 = arrayList4.size();
                            int i14 = 0;
                            while (true) {
                                if (i14 < size3) {
                                    i12++;
                                    if (i12 > 10000) {
                                        i3 = i8;
                                        break loop3;
                                    }
                                    c7c c7cVar = (c7c) arrayList4.get(i14);
                                    int i15 = obj.b;
                                    i3 = i8;
                                    int i16 = c7cVar.b;
                                    if (i15 > i16) {
                                        int i17 = c7cVar.c;
                                        if (i15 >= i17) {
                                            continue;
                                        } else if (obj.c < i17) {
                                            if (arrayList4.size() > 98) {
                                                break loop3;
                                            }
                                            c7c c7cVar2 = new c7c(obj);
                                            c7cVar2.c(c7cVar);
                                            arrayList4.add(i14 + 1, c7cVar2);
                                            c7c c7cVar3 = new c7c(c7cVar);
                                            c7cVar3.b = obj.c;
                                            i14 += 2;
                                            arrayList4.add(i14, c7cVar3);
                                            size3 += 2;
                                            int i18 = obj.b;
                                            obj.b = c7cVar.c;
                                            c7cVar.c = i18;
                                        } else if (arrayList4.size() >= i9) {
                                            break loop3;
                                        } else {
                                            c7c c7cVar4 = new c7c(obj);
                                            c7cVar4.c(c7cVar);
                                            c7cVar4.c = c7cVar.c;
                                            i14++;
                                            arrayList4.add(i14, c7cVar4);
                                            size3++;
                                            int i182 = obj.b;
                                            obj.b = c7cVar.c;
                                            c7cVar.c = i182;
                                        }
                                        i14++;
                                        i8 = i3;
                                        i9 = 100;
                                    } else {
                                        int i19 = obj.c;
                                        if (i16 >= i19) {
                                            continue;
                                        } else {
                                            int i20 = c7cVar.c;
                                            if (i19 == i20) {
                                                c7cVar.c(obj);
                                            } else if (i19 < i20) {
                                                if (arrayList4.size() >= 100) {
                                                    break loop3;
                                                }
                                                c7c c7cVar5 = new c7c(c7cVar);
                                                c7cVar5.c(obj);
                                                c7cVar5.c = obj.c;
                                                i14++;
                                                arrayList4.add(i14, c7cVar5);
                                                size3++;
                                                c7cVar.b = obj.c;
                                            } else if (arrayList4.size() >= 100) {
                                                break loop3;
                                            } else {
                                                c7c c7cVar6 = new c7c(obj);
                                                c7cVar6.b = c7cVar.c;
                                                i14++;
                                                arrayList4.add(i14, c7cVar6);
                                                size3++;
                                                c7cVar.c(obj);
                                            }
                                            obj.c = i16;
                                        }
                                        i14++;
                                        i8 = i3;
                                        i9 = 100;
                                    }
                                } else {
                                    i3 = i8;
                                    if (obj.b < obj.c) {
                                        i5 = 100;
                                        if (arrayList4.size() >= 100) {
                                            break;
                                        }
                                        arrayList4.add(obj);
                                    } else {
                                        i5 = 100;
                                    }
                                }
                            }
                        } else {
                            i3 = i8;
                            i5 = i9;
                        }
                        i11++;
                        i9 = i5;
                        i8 = i3;
                    } else {
                        i3 = i8;
                        int size4 = arrayList4.size();
                        for (int i21 = 0; i21 < size4; i21++) {
                            c7c c7cVar7 = (c7c) arrayList4.get(i21);
                            int i22 = c7cVar7.b;
                            if (i22 >= 0 && i22 < (i4 = c7cVar7.c) && i4 <= charSequence.length()) {
                            }
                        }
                        arrayList2 = arrayList4;
                    }
                }
            } else {
                i3 = 1;
                arrayList2 = new ArrayList();
            }
            if (arrayList2 != null) {
                v0 = arrayList2;
            } else {
                v0 = v0(arrayList, charSequence, i);
            }
        }
        for (int i23 = 0; i23 < Math.min(1000, v0.size()); i23++) {
            c7c c7cVar8 = (c7c) v0.get(i23);
            f(new d7c(c7cVar8, 0), c7cVar8.b, c7cVar8.c, spannable, i3);
        }
    }

    public static int i0(TLRPC.Message message) {
        if (message == null) {
            return -1;
        }
        TLRPC.MessageMedia r1 = fi7.r1(message);
        if (r1 instanceof TLRPC.TL_messageMediaPoll) {
            return 8;
        }
        if (r1 instanceof TLRPC.TL_messageMediaPhoto) {
            return 0;
        }
        if (r1 instanceof TLRPC.TL_messageMediaDocument) {
            TLRPC.Document document = r1.document;
            if (document == null) {
                return -1;
            }
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            boolean z4 = false;
            boolean z5 = false;
            boolean z6 = false;
            for (int i = 0; i < document.attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                    z = documentAttribute.round_message;
                    z3 = !z;
                    z2 = z;
                } else if (documentAttribute instanceof TLRPC.TL_documentAttributeAnimated) {
                    z4 = true;
                } else if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                    z = documentAttribute.voice;
                    z6 = !z;
                } else if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                    z5 = true;
                }
            }
            if (!z && !z2) {
                if (z3 && !z4 && !z5) {
                    return 0;
                }
                if (z5) {
                    return -1;
                }
                if (z4) {
                    return 5;
                }
                if (!z6) {
                    return 1;
                }
                return 4;
            }
            return 2;
        }
        if (!message.entities.isEmpty()) {
            for (int i3 = 0; i3 < message.entities.size(); i3++) {
                TLRPC.MessageEntity messageEntity = message.entities.get(i3);
                if ((messageEntity instanceof TLRPC.TL_messageEntityUrl) || (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) || (messageEntity instanceof TLRPC.TL_messageEntityEmail)) {
                    return 3;
                }
            }
        }
        return -1;
    }

    public static void j(TLRPC.DraftMessage draftMessage, SpannableString spannableString) {
        i(draftMessage.entities, draftMessage.message, spannableString, 264);
    }

    public static boolean k(TL_aicompose.inputAiComposeStyle inputaicomposestyle, TL_aicompose.inputAiComposeStyle inputaicomposestyle2) {
        if (!B0(inputaicomposestyle) && !B0(inputaicomposestyle2)) {
            if (inputaicomposestyle.emojify != inputaicomposestyle2.emojify || !TextUtils.equals(inputaicomposestyle.to_lang, inputaicomposestyle2.to_lang) || !TL_aicompose.InputAiComposeTone.equals(inputaicomposestyle.tone, inputaicomposestyle2.tone)) {
                return false;
            }
            return true;
        } else if (B0(inputaicomposestyle) != B0(inputaicomposestyle2)) {
            return false;
        } else {
            return true;
        }
    }

    public static TLRPC.TL_attachMenuBotIcon m0(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        ArrayList<TLRPC.TL_attachMenuBotIcon> arrayList = tL_attachMenuBot.icons;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.TL_attachMenuBotIcon tL_attachMenuBotIcon = arrayList.get(i);
            i++;
            TLRPC.TL_attachMenuBotIcon tL_attachMenuBotIcon2 = tL_attachMenuBotIcon;
            if (tL_attachMenuBotIcon2.name.equals("default_static")) {
                return tL_attachMenuBotIcon2;
            }
        }
        return null;
    }

    public static CharSequence m1(CharSequence charSequence, Pattern pattern, ArrayList arrayList, l45 l45Var) {
        boolean z;
        TLRPC.MessageEntity messageEntity;
        URLSpan[] uRLSpanArr;
        String str = charSequence;
        Matcher matcher = pattern.matcher(str);
        int i = 0;
        int i3 = 0;
        while (i <= matcher.regionEnd() && matcher.find(i)) {
            String group = matcher.group(1);
            if ((str instanceof Spannable) && (uRLSpanArr = (URLSpan[]) ((Spannable) str).getSpans(matcher.start() - i3, matcher.end() - i3, URLSpan.class)) != null && uRLSpanArr.length > 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                messageEntity = null;
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    TLRPC.MessageEntity messageEntity2 = (TLRPC.MessageEntity) arrayList.get(i4);
                    if (!(messageEntity2 instanceof TLRPC.TL_messageEntityPre) && !(messageEntity2 instanceof TLRPC.TL_messageEntityCode)) {
                        if ((messageEntity2 instanceof TLRPC.TL_messageEntityUrl) || (messageEntity2 instanceof TLRPC.TL_messageEntityTonAddress)) {
                            int i5 = messageEntity2.offset + messageEntity2.length;
                            if (!cn.D1(matcher.start() - i3, matcher.start(1) - i3, messageEntity2.offset, i5)) {
                                if (!cn.D1(matcher.end(1) - i3, matcher.end() - i3, messageEntity2.offset, i5)) {
                                    continue;
                                } else if ((messageEntity2 instanceof TLRPC.TL_messageEntityUrl) && i5 == matcher.end() - i3 && matcher.end(1) - i3 > messageEntity2.offset) {
                                    messageEntity = messageEntity2;
                                }
                            }
                            z = false;
                            break;
                        }
                    } else {
                        int i6 = messageEntity2.offset;
                        if (cn.D1(matcher.start() - i3, matcher.end() - i3, i6, messageEntity2.length + i6)) {
                            z = false;
                            break;
                        }
                    }
                }
            } else {
                messageEntity = null;
            }
            if (z) {
                str = ((Object) str.subSequence(0, matcher.start() - i3)) + group + ((Object) str.subSequence(matcher.end() - i3, str.length()));
                TLRPC.MessageEntity messageEntity3 = (TLRPC.MessageEntity) l45Var.l(null);
                messageEntity3.offset = matcher.start() - i3;
                int length = group.length();
                messageEntity3.length = length;
                int i7 = messageEntity3.offset;
                int i8 = length + i7;
                int size = arrayList.size();
                for (int i9 = 0; i9 < size; i9++) {
                    TLRPC.MessageEntity messageEntity4 = (TLRPC.MessageEntity) arrayList.get(i9);
                    int i10 = messageEntity4.offset;
                    if (i10 > i8) {
                        messageEntity4.offset = i10 - 4;
                    } else if (i10 > i7) {
                        messageEntity4.offset = i10 - 2;
                    }
                }
                if (messageEntity != null) {
                    messageEntity.length -= matcher.end() - matcher.end(1);
                    String substring = matcher.group().substring(matcher.end(1) - matcher.start());
                    String str2 = messageEntity.url;
                    if (str2 != null && str2.endsWith(substring)) {
                        String str3 = messageEntity.url;
                        messageEntity.url = str3.substring(0, str3.length() - substring.length());
                    }
                }
                arrayList.add(messageEntity3);
                i3 += (matcher.end() - matcher.start()) - group.length();
                i = matcher.end();
            } else {
                i = matcher.start() + 1;
            }
        }
        return str;
    }

    public static void p1(ImageReceiver imageReceiver, xz5 xz5Var, String str) {
        if (!ol6.e(8200)) {
            return;
        }
        imageReceiver.y1 = "preload";
        imageReceiver.R(0);
        imageReceiver.c0(xz5Var, str, null, null, 0, 11);
    }

    public static long q(int i, ArrayList arrayList) {
        long j = 0;
        if (arrayList == null) {
            return 0L;
        }
        int min = Math.min(i, arrayList.size());
        for (int i3 = 0; i3 < min; i3++) {
            TLRPC.Document document = (TLRPC.Document) arrayList.get(i3);
            if (document != null) {
                j = s(j, document.id);
            }
        }
        return j;
    }

    public static long s(long j, long j3) {
        long j4 = j ^ (j >>> 21);
        long j5 = j4 ^ (j4 << 35);
        return (j5 ^ (j5 >>> 4)) + j3;
    }

    public static long s0(TLRPC.Document document) {
        if (document == null) {
            return -1L;
        }
        for (int i = 0; i < document.attributes.size(); i++) {
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if ((documentAttribute instanceof TLRPC.TL_documentAttributeSticker) || (documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji)) {
                TLRPC.InputStickerSet inputStickerSet = documentAttribute.stickerset;
                if (!(inputStickerSet instanceof TLRPC.TL_inputStickerSetID)) {
                    return -1L;
                }
                return inputStickerSet.id;
            }
        }
        return -1L;
    }

    public static long t(ArrayList arrayList) {
        long j = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i) != null) {
                TLRPC.StickerSet stickerSet = ((TLRPC.TL_messages_stickerSet) arrayList.get(i)).set;
                if (!stickerSet.archived) {
                    j = s(j, stickerSet.hash);
                }
            }
        }
        return j;
    }

    public static boolean u(TLRPC.Message message) {
        boolean z = message instanceof TLRPC.TL_message_secret;
        if (z && (((fi7.r1(message) instanceof TLRPC.TL_messageMediaPhoto) || fi7.X4(message) || fi7.F3(message)) && fi7.r1(message).ttl_seconds != 0 && fi7.r1(message).ttl_seconds <= 60)) {
            return false;
        }
        if ((!z && (message instanceof TLRPC.TL_message) && (((fi7.r1(message) instanceof TLRPC.TL_messageMediaPhoto) || (fi7.r1(message) instanceof TLRPC.TL_messageMediaDocument)) && fi7.r1(message).ttl_seconds != 0)) || i0(message) == -1) {
            return false;
        }
        return true;
    }

    public static ArrayList v0(ArrayList arrayList, CharSequence charSequence, int i) {
        int i3;
        int i4;
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null && !arrayList.isEmpty() && charSequence != null && charSequence.length() != 0 && arrayList.size() <= 1000) {
            ArrayList arrayList3 = new ArrayList(arrayList.size());
            int size = arrayList.size();
            int i5 = 0;
            for (int i6 = 0; i6 < size; i6++) {
                TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) arrayList.get(i6);
                if (messageEntity != null) {
                    arrayList3.add(messageEntity);
                }
            }
            int i7 = 8;
            Collections.sort(arrayList3, new jm6((byte) 8));
            ArrayList arrayList4 = new ArrayList(arrayList3.size());
            int[] iArr = new int[arrayList3.size() << 1];
            int size2 = arrayList3.size();
            int i8 = 0;
            int i9 = 0;
            while (i8 < size2) {
                TLRPC.MessageEntity messageEntity2 = (TLRPC.MessageEntity) arrayList3.get(i8);
                if (messageEntity2.length > 0 && (i3 = messageEntity2.offset) >= 0 && i3 < charSequence.length()) {
                    int i10 = messageEntity2.offset;
                    int min = Math.min(messageEntity2.length, charSequence.length() - i10) + i10;
                    if (!(messageEntity2 instanceof TLRPC.TL_messageEntityCustomEmoji)) {
                        ?? obj = new Object();
                        obj.b = i10;
                        obj.c = min;
                        if (messageEntity2 instanceof TLRPC.TL_messageEntitySpoiler) {
                            i4 = 256;
                            obj.a = 256;
                        } else {
                            if (messageEntity2 instanceof TLRPC.TL_messageEntityStrike) {
                                obj.a = i7;
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityUnderline) {
                                i4 = 16;
                                obj.a = 16;
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityBold) {
                                obj.a = 1;
                                i4 = 1;
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityItalic) {
                                i4 = 2;
                                obj.a = 2;
                            } else if (!(messageEntity2 instanceof TLRPC.TL_messageEntityCode) && !(messageEntity2 instanceof TLRPC.TL_messageEntityPre)) {
                                i7 = 64;
                                if (messageEntity2 instanceof TLRPC.TL_messageEntityMentionName) {
                                    obj.a = 64;
                                    obj.d = messageEntity2;
                                } else if (messageEntity2 instanceof TLRPC.TL_inputMessageEntityMentionName) {
                                    obj.a = 64;
                                    obj.d = messageEntity2;
                                } else {
                                    i4 = 128;
                                    obj.a = 128;
                                    obj.d = messageEntity2;
                                }
                            } else {
                                i4 = 4;
                                obj.a = 4;
                            }
                            i4 = i7;
                        }
                        if (messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl) {
                            i4 |= 1024;
                            obj.a = i4;
                        }
                        obj.a = i4 & i;
                        arrayList4.add(obj);
                        int i11 = i9 + 1;
                        iArr[i9] = i10;
                        i9 += 2;
                        iArr[i11] = min;
                    }
                }
                i8++;
                i7 = 8;
            }
            if (i9 != 0) {
                Arrays.sort(iArr, 0, i9);
                int i12 = 0;
                loop2: while (i12 < i9) {
                    int i13 = iArr[i12];
                    while (i12 < i9) {
                        int i14 = iArr[i12];
                        if (i14 == i13) {
                            i12++;
                        } else {
                            int size3 = arrayList4.size();
                            c7c c7cVar = null;
                            int i15 = Integer.MIN_VALUE;
                            int i16 = i5;
                            while (i16 < size3) {
                                c7c c7cVar2 = (c7c) arrayList4.get(i16);
                                if (c7cVar2.b <= i13) {
                                    c7cVar = c7cVar;
                                    if (c7cVar2.c >= i14) {
                                        if (c7cVar == null) {
                                            ?? obj2 = new Object();
                                            obj2.b = i13;
                                            obj2.c = i14;
                                            c7cVar = obj2;
                                        }
                                        c7cVar.a |= c7cVar2.a;
                                        TLRPC.MessageEntity messageEntity3 = c7cVar2.d;
                                        if (messageEntity3 != null && (c7cVar.d == null || c7cVar2.b > i15)) {
                                            c7cVar.d = messageEntity3;
                                            i15 = c7cVar2.b;
                                        }
                                    }
                                }
                                i16++;
                                c7cVar = c7cVar;
                            }
                            if (c7cVar != null) {
                                if (!arrayList2.isEmpty()) {
                                    c7c c7cVar3 = (c7c) y50.g(1, arrayList2);
                                    if (c7cVar3.c == c7cVar.b && c7cVar3.a == c7cVar.a && c7cVar3.d == c7cVar.d) {
                                        c7cVar3.c = c7cVar.c;
                                    }
                                }
                                if (arrayList2.size() >= 1000) {
                                    arrayList2.clear();
                                    return arrayList2;
                                }
                                arrayList2.add(c7cVar);
                            }
                            i5 = 0;
                        }
                    }
                    break loop2;
                }
            }
        }
        return arrayList2;
    }

    public static boolean w(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLObject tLObject) {
        TLRPC.User user;
        TLRPC.Chat chat = null;
        if (tLObject instanceof TLRPC.User) {
            user = (TLRPC.User) tLObject;
        } else {
            user = null;
        }
        if (tLObject instanceof TLRPC.Chat) {
            chat = (TLRPC.Chat) tLObject;
        }
        ArrayList<TLRPC.AttachMenuPeerType> arrayList = tL_attachMenuBot.peer_types;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.AttachMenuPeerType attachMenuPeerType = arrayList.get(i);
            i++;
            TLRPC.AttachMenuPeerType attachMenuPeerType2 = attachMenuPeerType;
            if (!(attachMenuPeerType2 instanceof TLRPC.TL_attachMenuPeerTypeSameBotPM) || user == null || !user.bot || user.id != tL_attachMenuBot.bot_id) {
                if (!(attachMenuPeerType2 instanceof TLRPC.TL_attachMenuPeerTypeBotPM) || user == null || !user.bot || user.id == tL_attachMenuBot.bot_id) {
                    if (!(attachMenuPeerType2 instanceof TLRPC.TL_attachMenuPeerTypePM) || user == null || user.bot) {
                        if (!(attachMenuPeerType2 instanceof TLRPC.TL_attachMenuPeerTypeChat) || chat == null || hh2.V(chat)) {
                            if ((attachMenuPeerType2 instanceof TLRPC.TL_attachMenuPeerTypeBroadcast) && chat != null && hh2.V(chat)) {
                                return true;
                            }
                        } else {
                            return true;
                        }
                    } else {
                        return true;
                    }
                } else {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public static String z0(TLRPC.InputStickerSet inputStickerSet) {
        if (inputStickerSet instanceof TLRPC.TL_inputStickerSetID) {
            return "id" + inputStickerSet.id + "access_hash" + inputStickerSet.access_hash;
        } else if (inputStickerSet instanceof TLRPC.TL_inputStickerSetShortName) {
            return "short" + inputStickerSet.short_name;
        } else if (inputStickerSet instanceof TLRPC.TL_inputStickerSetEmpty) {
            return "empty";
        } else {
            if (inputStickerSet instanceof TLRPC.TL_inputStickerSetAnimatedEmoji) {
                return "animatedEmoji";
            }
            if (inputStickerSet instanceof TLRPC.TL_inputStickerSetEmojiGenericAnimations) {
                return "emojiGenericAnimations";
            }
            if (inputStickerSet instanceof TLRPC.TL_inputStickerSetEmojiChannelDefaultStatuses) {
                return "emojiChannelDefaultStatuses";
            }
            if (inputStickerSet instanceof TLRPC.TL_inputStickerSetDice) {
                return "dice" + ((TLRPC.TL_inputStickerSetDice) inputStickerSet).emoticon;
            } else if (inputStickerSet instanceof TLRPC.TL_inputStickerSetPremiumGifts) {
                return "premiumGifts";
            } else {
                if (inputStickerSet instanceof TLRPC.TL_inputStickerSetEmojiDefaultTopicIcons) {
                    return "defaultTopicIcons";
                }
                if (inputStickerSet instanceof TLRPC.TL_inputStickerSetEmojiDefaultStatuses) {
                    return "emojiDefaultStatuses";
                }
                if (inputStickerSet instanceof TLRPC.TL_inputStickerSetTonGifts) {
                    return "tonGifts";
                }
                return "null";
            }
        }
    }

    public final void A() {
        if (!this.A0[0]) {
            if (!this.B0[0] || Math.abs((System.currentTimeMillis() / 1000) - this.u0[0]) >= 3600) {
                O0(false, true);
            }
        }
    }

    public final void A0(long r20, int r22, defpackage.vw0 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x57.A0(long, int, vw0):void");
    }

    public final void A1(int i, int i3, ArrayList arrayList, boolean z) {
        ArrayList arrayList2;
        if (arrayList != null && i3 != 0) {
            ArrayList arrayList3 = this.h;
            arrayList3.clear();
            HashMap hashMap = this.r;
            hashMap.clear();
            ArrayList arrayList4 = this.n;
            arrayList4.clear();
            arrayList3.addAll(arrayList);
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                ((TLRPC.TL_availableReaction) arrayList3.get(i4)).positionInList = i4;
                hashMap.put(((TLRPC.TL_availableReaction) arrayList3.get(i4)).reaction, (TLRPC.TL_availableReaction) arrayList3.get(i4));
                if (!((TLRPC.TL_availableReaction) arrayList3.get(i4)).inactive) {
                    arrayList4.add((TLRPC.TL_availableReaction) arrayList3.get(i4));
                }
            }
            this.f = i;
        }
        this.x = i3;
        if (arrayList != null) {
            cn.g3(new w27(this, (byte) 8));
        }
        this.w = false;
        if (!z) {
            if (arrayList != null) {
                arrayList2 = new ArrayList(arrayList);
            } else {
                arrayList2 = null;
            }
            getMessagesStorage().a.b(new f37(this, arrayList2, i, i3, (byte) 1));
            return;
        }
        System.currentTimeMillis();
        W0(false, Integer.valueOf(i));
    }

    public final void B1(int i, ArrayList arrayList, boolean z, int i3, final boolean z2) {
        final x57 x57Var;
        final int i4;
        final ArrayList arrayList2;
        final boolean z3;
        final int i5;
        if (arrayList != null) {
            x57Var = this;
            i4 = i;
            arrayList2 = arrayList;
            z3 = z;
            i5 = i3;
            getMessagesStorage().a.b(new Runnable() {
                @Override
                public final void run() {
                    int i6;
                    int i7;
                    x57 x57Var2 = x57.this;
                    ArrayList arrayList3 = arrayList2;
                    try {
                        SQLiteDatabase sQLiteDatabase = x57Var2.getMessagesStorage().b;
                        boolean z4 = z3;
                        byte b = i4;
                        if (z4) {
                            i6 = x57Var2.getMessagesController().d3;
                        } else if (b != 3 && b != 7) {
                            if (b == 2) {
                                i6 = x57Var2.getMessagesController().c3;
                            } else {
                                i6 = x57Var2.getMessagesController().b3;
                            }
                        } else {
                            i6 = 200;
                        }
                        sQLiteDatabase.beginTransaction();
                        SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("REPLACE INTO web_recent_v3 VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                        int size = arrayList3.size();
                        if (z4) {
                            i7 = 2;
                        } else if (b == 0) {
                            i7 = 3;
                        } else if (b == 1) {
                            i7 = 4;
                        } else if (b == 3) {
                            i7 = 6;
                        } else if (b == 5) {
                            i7 = 7;
                        } else if (b == 7) {
                            i7 = 8;
                        } else {
                            i7 = 5;
                        }
                        boolean z5 = z2;
                        if (z5) {
                            sQLiteDatabase.executeFast("DELETE FROM web_recent_v3 WHERE type = " + i7).stepThis().dispose();
                        }
                        int i8 = 0;
                        while (i8 < size && i8 != i6) {
                            TLRPC.Document document = (TLRPC.Document) arrayList3.get(i8);
                            executeFast.requery();
                            StringBuilder sb = new StringBuilder();
                            sb.append("");
                            int i9 = i8;
                            sb.append(document.id);
                            executeFast.bindString(1, sb.toString());
                            executeFast.bindInteger(2, i7);
                            executeFast.bindString(3, "");
                            executeFast.bindString(4, "");
                            executeFast.bindString(5, "");
                            executeFast.bindInteger(6, 0);
                            executeFast.bindInteger(7, 0);
                            executeFast.bindInteger(8, 0);
                            int i10 = i5;
                            if (i10 == 0) {
                                i10 = size - i9;
                            }
                            executeFast.bindInteger(9, i10);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(document.getObjectSize());
                            document.serializeToStream(nativeByteBuffer);
                            executeFast.bindByteBuffer(10, nativeByteBuffer);
                            executeFast.step();
                            nativeByteBuffer.reuse();
                            i8 = i9 + 1;
                        }
                        executeFast.dispose();
                        sQLiteDatabase.commitTransaction();
                        if (!z5 && arrayList3.size() >= i6) {
                            sQLiteDatabase.beginTransaction();
                            while (i6 < arrayList3.size()) {
                                sQLiteDatabase.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + ((TLRPC.Document) arrayList3.get(i6)).id + "' AND type = " + i7).stepThis().dispose();
                                i6++;
                            }
                            sQLiteDatabase.commitTransaction();
                        }
                    } catch (Exception e) {
                        tk4.g(e, true);
                    }
                }
            });
        } else {
            x57Var = this;
            i4 = i;
            arrayList2 = arrayList;
            z3 = z;
            i5 = i3;
        }
        if (i5 == 0) {
            cn.g3(new n57(x57Var, z3, i4, arrayList2));
        }
    }

    public final void C() {
        if (getUserConfig().f0 != null) {
            String str = getUserConfig().f0;
            TLRPC.TL_messages_stickerSet r0 = r0(str);
            if (r0 == null) {
                r0 = p0(str);
            }
            if (r0 == null) {
                e0(this.currentAccount).f1(str, false, true);
            }
        }
        if (!this.p0 && System.currentTimeMillis() - getUserConfig().j0 >= 86400000) {
            this.p0 = true;
            TLMethod_messages_getStickerSet tLMethod_messages_getStickerSet = new TLMethod_messages_getStickerSet();
            tLMethod_messages_getStickerSet.stickerset = new TLRPC.TL_inputStickerSetPremiumGifts();
            getConnectionsManager().sendRequest(tLMethod_messages_getStickerSet, new t27(this, (byte) 5));
        }
    }

    public final void C1(int i, ArrayList arrayList, boolean z, int i3, long j, Runnable runnable) {
        cn.g3(new n53(this, i, (byte) 24));
        Utilities.d.b(new e37(this, z, arrayList, i3, j, i, runnable));
    }

    public final void D() {
        if (!this.w && Math.abs((System.currentTimeMillis() / 1000) - this.x) >= 3600) {
            W0(true, null);
        }
    }

    public final boolean D0(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        int i = 0;
        while (true) {
            ArrayList[] arrayListArr = this.j0;
            if (i >= arrayListArr[2].size()) {
                return false;
            }
            TLRPC.Document document2 = (TLRPC.Document) arrayListArr[2].get(i);
            if (document2.id == document.id && document2.dc_id == document.dc_id) {
                return true;
            }
            i++;
        }
    }

    public final void D1(long j, long j3, TLRPC.DraftMessage draftMessage) {
        TL_aicompose.inputAiComposeStyle inputaicomposestyle;
        if (draftMessage != null && (inputaicomposestyle = draftMessage.ai_style) != null) {
            H1(j, inputaicomposestyle);
        } else if (j3 == 0) {
            H1(j, null);
        }
    }

    public final void E(int i) {
        if (!this.Z[i]) {
            if (!this.a0[i] || Math.abs((System.currentTimeMillis() / 1000) - this.c0[i]) >= 3600) {
                d1(i, true, false);
            }
        }
    }

    public final boolean E0(long j, boolean z) {
        if (this.N.h(j) >= 0 || (z && this.O.contains(Long.valueOf(j)))) {
            if (z && this.P.contains(Long.valueOf(j))) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final void E1(e eVar, boolean z, int i, TLRPC.TL_messages_stickerSetInstallResultArchive tL_messages_stickerSetInstallResultArchive) {
        e eVar2;
        int size = tL_messages_stickerSetInstallResultArchive.sets.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.N.l(tL_messages_stickerSetInstallResultArchive.sets.get(i3).set.id);
        }
        G0(i, false);
        getNotificationCenter().k(j38.a1, tL_messages_stickerSetInstallResultArchive.sets);
        if (eVar != null && eVar.getParentActivity() != null) {
            Activity parentActivity = eVar.getParentActivity();
            if (z) {
                eVar2 = eVar;
            } else {
                eVar2 = null;
            }
            ArrayList<TLRPC.StickerSetCovered> arrayList = tL_messages_stickerSetInstallResultArchive.sets;
            ?? alertDialog$Builder = new AlertDialog$Builder(parentActivity);
            TLRPC.StickerSetCovered stickerSetCovered = arrayList.get(0);
            boolean z2 = stickerSetCovered.set.masks;
            ef efVar = alertDialog$Builder.a;
            if (z2) {
                alertDialog$Builder.d = true;
                efVar.V = xo6.M0(2131754084, null);
            } else {
                alertDialog$Builder.d = false;
                efVar.V = xo6.M0(2131754079, null);
            }
            alertDialog$Builder.c = new ArrayList(arrayList);
            alertDialog$Builder.e = eVar2;
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            alertDialog$Builder.n(linearLayout);
            TextView textView = new TextView(parentActivity);
            n9c.X(textView, l8c.A6, null);
            textView.setGravity(mgf.y());
            textView.setTextSize(1, 16.0f);
            textView.setPadding(cn.M(23.0f), cn.M(10.0f), cn.M(23.0f), 0);
            if (stickerSetCovered.set.masks) {
                textView.setText(xo6.M0(2131754085, null));
            } else {
                textView.setText(xo6.M0(2131754080, null));
            }
            linearLayout.addView(textView, mgf.o(-2, -2));
            uo9 uo9Var = new uo9(parentActivity, null);
            efVar.getContext();
            uo9Var.setLayoutManager(new di6(1, false));
            uo9Var.setAdapter(new job(alertDialog$Builder, parentActivity));
            uo9Var.setVerticalScrollBarEnabled(false);
            uo9Var.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
            uo9Var.setGlowColor(-657673);
            linearLayout.addView(uo9Var, mgf.k(0.0f, 10.0f, 0.0f, 0.0f, -1, -2));
            alertDialog$Builder.g(xo6.M0(2131751964, null), new vga((byte) 24));
            if (eVar2 != null) {
                alertDialog$Builder.j(xo6.M0(2131745048, null), new wka(alertDialog$Builder, (byte) 22));
            }
            eVar.showDialog(efVar);
        }
    }

    public final void F() {
        if (getUserConfig().g0 != null) {
            String str = getUserConfig().g0;
            TLRPC.TL_messages_stickerSet r0 = r0(str);
            if (r0 == null) {
                r0 = p0(str);
            }
            if (r0 == null) {
                e0(this.currentAccount).f1(str, false, true);
            }
        }
        if (!this.q0 && System.currentTimeMillis() - getUserConfig().k0 >= 86400000) {
            this.q0 = true;
            TLMethod_messages_getStickerSet tLMethod_messages_getStickerSet = new TLMethod_messages_getStickerSet();
            tLMethod_messages_getStickerSet.stickerset = new TLRPC.TL_inputStickerSetTonGifts();
            getConnectionsManager().sendRequest(tLMethod_messages_getStickerSet, new t27(this, (byte) 9));
        }
    }

    public final void F0(java.util.ArrayList r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x57.F0(java.util.ArrayList, boolean):void");
    }

    public final void F1(long j, long j3, s57 s57Var) {
        SharedPreferences l = ds1.l(new StringBuilder("2voicedrafts_"), this.currentAccount, a.b, 0);
        long hash = Objects.hash(Long.valueOf(j), Long.valueOf(j3));
        String str = hash + "";
        if (s57Var == null) {
            l.edit().remove(str).apply();
            this.U1.l(hash);
            return;
        }
        l.edit().putString(str, s57Var.toString()).apply();
        this.U1.k(hash, s57Var);
    }

    public final void G(long j, long j3, boolean z) {
        TLRPC.DraftMessage draftMessage;
        mv6 mv6Var = this.x1;
        mv6 mv6Var2 = (mv6) mv6Var.f(j);
        if (mv6Var2 != null) {
            draftMessage = (TLRPC.DraftMessage) mv6Var2.f(j3);
        } else {
            draftMessage = null;
        }
        if (draftMessage != null) {
            if (!z) {
                mv6 mv6Var3 = (mv6) mv6Var.f(j);
                if (mv6Var3 != null) {
                    mv6Var3.l(j3);
                    if (mv6Var3.m() == 0) {
                        mv6Var.l(j);
                    }
                }
                mv6 mv6Var4 = this.y1;
                mv6 mv6Var5 = (mv6) mv6Var4.f(j);
                if (mv6Var5 != null) {
                    mv6Var5.l(j3);
                    if (mv6Var5.m() == 0) {
                        mv6Var4.l(j);
                    }
                }
                int i = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                SharedPreferences sharedPreferences = this.z1;
                if (i == 0) {
                    sharedPreferences.edit().remove(String.valueOf(j)).remove("r_" + j).commit();
                    getMessagesController().m5(null);
                    getNotificationCenter().k(j38.r, new Object[0]);
                    return;
                }
                SharedPreferences.Editor edit = sharedPreferences.edit();
                StringBuilder o = j19.o(j, "t_", "_");
                o.append(j3);
                SharedPreferences.Editor remove = edit.remove(o.toString());
                StringBuilder o2 = j19.o(j, "rt_", "_");
                o2.append(j3);
                remove.remove(o2.toString()).commit();
                return;
            }
            TLRPC.InputReplyTo inputReplyTo = draftMessage.reply_to;
            if (inputReplyTo != null) {
                if (inputReplyTo.reply_to_msg_id != 0) {
                    inputReplyTo.reply_to_msg_id = 0;
                } else {
                    return;
                }
            }
            draftMessage.flags &= -2;
            V1(j, j3, draftMessage.message, draftMessage.entities, null, null, null, 0L, draftMessage.no_webpage, true, null);
        }
    }

    public final void G0(int i, boolean z) {
        boolean z2;
        boolean z3 = true;
        if (z) {
            int i3 = pq7.v1(this.currentAccount).c4.getInt("archivedStickersCount" + i, -1);
            if (i3 == -1) {
                G0(i, false);
                return;
            }
            this.f0[i] = i3;
            getNotificationCenter().k(j38.b1, Integer.valueOf(i));
            return;
        }
        TLMethod_messages_getArchivedStickers tLMethod_messages_getArchivedStickers = new TLMethod_messages_getArchivedStickers();
        tLMethod_messages_getArchivedStickers.limit = 0;
        if (i == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        tLMethod_messages_getArchivedStickers.masks = z2;
        if (i != 5) {
            z3 = false;
        }
        tLMethod_messages_getArchivedStickers.emojis = z3;
        getConnectionsManager().sendRequest(tLMethod_messages_getArchivedStickers, new n52(this, i, (byte) 2));
    }

    public final void G1(TLRPC.TL_emojiStatus tL_emojiStatus) {
        ArrayList<TLRPC.EmojiStatus>[] arrayListArr = this.I0;
        if (arrayListArr[0] != null) {
            long j = tL_emojiStatus.document_id;
            int i = 0;
            while (i < arrayListArr[0].size()) {
                if ((arrayListArr[0].get(i) instanceof TLRPC.TL_emojiStatus) && ((TLRPC.TL_emojiStatus) arrayListArr[0].get(i)).document_id == j) {
                    arrayListArr[0].remove(i);
                    i--;
                }
                i++;
            }
            arrayListArr[0].add(0, tL_emojiStatus);
            while (arrayListArr[0].size() > 50) {
                rl4.v(1, arrayListArr[0]);
            }
            TL_account.TL_emojiStatuses tL_emojiStatuses = new TL_account.TL_emojiStatuses();
            tL_emojiStatuses.hash = this.H0[0];
            tL_emojiStatuses.statuses = arrayListArr[0];
            getMessagesStorage().a.b(new jk4(this, 0, tL_emojiStatuses, (byte) 7));
        }
    }

    public final void H(boolean z) {
        this.x1.b();
        this.y1.b();
        this.w1.b();
        this.z1.edit().clear().commit();
        if (z) {
            getMessagesController().m5(null);
            getNotificationCenter().k(j38.r, new Object[0]);
        }
    }

    public final void H0() {
        I0(false, true, null);
    }

    public final void H1(long j, TL_aicompose.inputAiComposeStyle inputaicomposestyle) {
        l();
        if (B0(inputaicomposestyle)) {
            inputaicomposestyle = null;
        }
        mv6 mv6Var = this.u1;
        if (k((TL_aicompose.inputAiComposeStyle) mv6Var.f(j), inputaicomposestyle)) {
            return;
        }
        SharedPreferences.Editor edit = l().edit();
        if (inputaicomposestyle == null) {
            mv6Var.l(j);
            edit.remove(String.valueOf(j));
        } else {
            mv6Var.k(j, inputaicomposestyle);
            try {
                SerializedData serializedData = new SerializedData(inputaicomposestyle.getObjectSize());
                inputaicomposestyle.serializeToStream(serializedData);
                edit.putString(String.valueOf(j), Utilities.f(serializedData.toByteArray()));
                serializedData.cleanup();
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
        edit.apply();
        getNotificationCenter().k(j38.d6, Long.valueOf(j));
    }

    public final void I() {
        this.m1.clear();
        this.n1.clear();
        this.o1.clear();
        this.p1.clear();
        getNotificationCenter().k(j38.U0, new Object[0]);
        getNotificationCenter().k(j38.V0, new Object[0]);
        getNotificationCenter().k(j38.W0, new Object[0]);
        getNotificationCenter().k(j38.X0, new Object[0]);
        getMessagesStorage().a.b(new w27(this, (byte) 17));
        p();
    }

    public final void I0(boolean z, boolean z2, p75 p75Var) {
        long j;
        this.c = true;
        if (z) {
            getMessagesStorage().a.b(new w27(this, (byte) 16));
            return;
        }
        TLMethod_messages_getAttachMenuBots tLMethod_messages_getAttachMenuBots = new TLMethod_messages_getAttachMenuBots();
        if (z2) {
            j = 0;
        } else {
            j = this.a;
        }
        tLMethod_messages_getAttachMenuBots.hash = j;
        getConnectionsManager().sendRequest(tLMethod_messages_getAttachMenuBots, new q34(this, p75Var, (byte) 28));
    }

    public final void I1(long j, TL_bots.BotInfo botInfo) {
        if (botInfo == null) {
            return;
        }
        this.B1.put(botInfo.user_id + "_" + j, botInfo);
        getMessagesStorage().a.b(new gp6(this, botInfo, j, (byte) 1));
    }

    public final boolean J(long j) {
        for (int i = 0; i < this.m1.size(); i++) {
            if (km3.n(((TLRPC.TL_topPeer) this.m1.get(i)).peer) == j) {
                return true;
            }
        }
        return false;
    }

    public final void J0(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x57.J0(boolean):void");
    }

    public final void J1(dt7 dt7Var, TLRPC.Message message) {
        SQLiteCursor queryFinalized;
        SQLitePreparedStatement executeFast;
        if (dt7Var != null) {
            try {
                int i = 0;
                if (dt7Var.b != 0) {
                    SQLiteDatabase sQLiteDatabase = getMessagesStorage().b;
                    Locale locale = Locale.US;
                    long j = dt7Var.a;
                    long j3 = dt7Var.b;
                    queryFinalized = sQLiteDatabase.queryFinalized("SELECT mid FROM bot_keyboard_topics WHERE uid = " + j + " AND tid = " + j3, new Object[0]);
                } else {
                    SQLiteDatabase sQLiteDatabase2 = getMessagesStorage().b;
                    Locale locale2 = Locale.US;
                    long j4 = dt7Var.a;
                    queryFinalized = sQLiteDatabase2.queryFinalized("SELECT mid FROM bot_keyboard WHERE uid = " + j4, new Object[0]);
                }
                if (queryFinalized.next()) {
                    i = queryFinalized.intValue(0);
                }
                queryFinalized.dispose();
                if (i >= message.id && !fi7.r3(i) && !fi7.r3(message.id)) {
                    return;
                }
                if (dt7Var.b != 0) {
                    executeFast = getMessagesStorage().b.executeFast("REPLACE INTO bot_keyboard_topics VALUES(?, ?, ?, ?)");
                } else {
                    executeFast = getMessagesStorage().b.executeFast("REPLACE INTO bot_keyboard VALUES(?, ?, ?)");
                }
                executeFast.requery();
                fi7.E5(message);
                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(message.getObjectSize());
                message.serializeToStream(nativeByteBuffer);
                int i3 = (dt7Var.b > 0L ? 1 : (dt7Var.b == 0L ? 0 : -1));
                long j5 = dt7Var.a;
                if (i3 != 0) {
                    executeFast.bindLong(1, j5);
                    executeFast.bindLong(2, dt7Var.b);
                    executeFast.bindInteger(3, message.id);
                    executeFast.bindByteBuffer(4, nativeByteBuffer);
                } else {
                    executeFast.bindLong(1, j5);
                    executeFast.bindInteger(2, message.id);
                    executeFast.bindByteBuffer(3, nativeByteBuffer);
                }
                executeFast.step();
                nativeByteBuffer.reuse();
                executeFast.dispose();
                cn.g3(new i37(this, dt7Var, message));
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }

    public final Intent K(long j) {
        if (j != 0) {
            Intent intent = new Intent(a.b, OpenAttachedMenuBotReceiver.class);
            if (km3.D(j)) {
                intent.putExtra("botId", j);
                intent.putExtra("currentAccount", this.currentAccount);
                StringBuilder sb = new StringBuilder("com.tmessages.openshortcutbot");
                int i = OpenAttachedMenuBotReceiver.a;
                sb.append(j);
                intent.setAction(sb.toString());
                intent.addFlags(67108864);
                return intent;
            }
            return null;
        }
        return null;
    }

    public final void K0(long j, long j3, boolean z, int i, um7 um7Var) {
        if (z) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) this.B1.get(j + "_" + j3);
            if (botInfo != null) {
                getNotificationCenter().k(j38.F0, botInfo, Integer.valueOf(i));
                return;
            }
        }
        getMessagesStorage().a.b(new tg2(this, j, j3, um7Var, i, (byte) 1));
    }

    public final void K1(String str, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        getMessagesStorage().a.b(new dh6(this, tL_messages_stickerSet, str, i, (byte) 3));
    }

    public final Intent L(long j) {
        Intent intent = new Intent(a.b, OpenChatReceiver.class);
        if (km3.B(j)) {
            int i = (int) (4294967295L & j);
            intent.putExtra("encId", i);
            if (getMessagesController().b1(Integer.valueOf(i)) == null) {
                return null;
            }
        } else if (km3.D(j)) {
            intent.putExtra("userId", j);
        } else if (!km3.y(j)) {
            return null;
        } else {
            intent.putExtra("chatId", -j);
        }
        intent.putExtra("currentAccount", this.currentAccount);
        intent.setAction("com.tmessages.openchat" + j);
        intent.addFlags(67108864);
        return intent;
    }

    public final TL_bots.BotInfo L0(long j, long j3) {
        TL_bots.BotInfo botInfo;
        NativeByteBuffer byteBufferValue;
        SQLiteDatabase sQLiteDatabase = getMessagesStorage().b;
        Locale locale = Locale.US;
        StringBuilder o = j19.o(j, "SELECT info FROM bot_info_v2 WHERE uid = ", " AND dialogId = ");
        o.append(j3);
        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized(o.toString(), new Object[0]);
        if (queryFinalized.next() && !queryFinalized.isNull(0) && (byteBufferValue = queryFinalized.byteBufferValue(0)) != null) {
            botInfo = TL_bots.BotInfo.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
            byteBufferValue.reuse();
        } else {
            botInfo = null;
        }
        queryFinalized.dispose();
        return botInfo;
    }

    public final void L1(final boolean z, ArrayList arrayList, final ArrayList arrayList2, final int i, final long j, final boolean z2) {
        ArrayList arrayList3;
        if (arrayList != null) {
            arrayList3 = new ArrayList(arrayList);
        } else {
            arrayList3 = null;
        }
        final ArrayList arrayList4 = arrayList3;
        getMessagesStorage().a.b(new Runnable() {
            @Override
            public final void run() {
                int i3;
                int i4;
                ArrayList arrayList5 = arrayList2;
                long j3 = j;
                boolean z3 = z2;
                x57 x57Var = x57.this;
                ArrayList arrayList6 = arrayList4;
                boolean z4 = z;
                int i5 = i;
                try {
                    if (arrayList6 != null) {
                        SQLitePreparedStatement executeFast = x57Var.getMessagesStorage().b.executeFast("REPLACE INTO stickers_featured VALUES(?, ?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        int i6 = 4;
                        for (int i7 = 0; i7 < arrayList6.size(); i7++) {
                            i6 += ((TLRPC.StickerSetCovered) arrayList6.get(i7)).getObjectSize();
                        }
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(i6);
                        NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer((arrayList5.size() << 3) + 4);
                        nativeByteBuffer.writeInt32(arrayList6.size());
                        for (int i8 = 0; i8 < arrayList6.size(); i8++) {
                            ((TLRPC.StickerSetCovered) arrayList6.get(i8)).serializeToStream(nativeByteBuffer);
                        }
                        nativeByteBuffer2.writeInt32(arrayList5.size());
                        for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                            nativeByteBuffer2.writeInt64(((Long) arrayList5.get(i9)).longValue());
                        }
                        if (z4) {
                            i4 = 2;
                        } else {
                            i4 = 1;
                        }
                        executeFast.bindInteger(1, i4);
                        executeFast.bindByteBuffer(2, nativeByteBuffer);
                        executeFast.bindByteBuffer(3, nativeByteBuffer2);
                        executeFast.bindInteger(4, i5);
                        executeFast.bindLong(5, j3);
                        executeFast.bindInteger(6, z3 ? 1 : 0);
                        executeFast.bindInteger(7, z4 ? 1 : 0);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                        nativeByteBuffer2.reuse();
                        executeFast.dispose();
                        return;
                    }
                    SQLitePreparedStatement executeFast2 = x57Var.getMessagesStorage().b.executeFast("UPDATE stickers_featured SET date = ? WHERE id = ? AND emoji = ?");
                    executeFast2.requery();
                    executeFast2.bindInteger(1, i5);
                    if (z4) {
                        i3 = 2;
                    } else {
                        i3 = 1;
                    }
                    executeFast2.bindInteger(2, i3);
                    executeFast2.bindInteger(3, z4 ? 1 : 0);
                    executeFast2.step();
                    executeFast2.dispose();
                } catch (Exception e) {
                    tk4.g(e, true);
                }
            }
        });
    }

    public final void M0(dt7 dt7Var, boolean z) {
        TLRPC.Message message = (TLRPC.Message) this.D1.get(dt7Var);
        if (message != null) {
            getNotificationCenter().k(j38.I0, message, dt7Var);
        } else {
            getMessagesStorage().a.b(new f57(this, dt7Var, z, (byte) 0));
        }
    }

    public final void M1(int i, int i3, long j, long j3) {
        getMessagesStorage().a.b(new sd5(this, j3, j, i, i3, (byte) 1));
    }

    public final void N0() {
        if (!getUserConfig().w && !this.A1) {
            this.A1 = true;
            getConnectionsManager().sendRequest(new TLMethod_messages_getAllDrafts(), new t27(this, (byte) 1));
        }
    }

    public final void N1(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, boolean z) {
        TLRPC.StickerSet stickerSet;
        int i;
        TLRPC.StickerSet stickerSet2;
        if (tL_messages_stickerSet != null && (stickerSet = tL_messages_stickerSet.set) != null) {
            this.M.k(stickerSet.id, tL_messages_stickerSet);
            if (!TextUtils.isEmpty(tL_messages_stickerSet.set.short_name)) {
                this.R.put(tL_messages_stickerSet.set.short_name.toLowerCase(), tL_messages_stickerSet);
            }
            int i3 = 0;
            while (true) {
                ArrayList[] arrayListArr = this.K;
                if (i3 >= arrayListArr.length) {
                    break;
                }
                ArrayList arrayList = arrayListArr[i3];
                if (arrayList != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) arrayList.get(i4);
                        if (tL_messages_stickerSet2 != null && (stickerSet2 = tL_messages_stickerSet2.set) != null && stickerSet2.id == tL_messages_stickerSet.set.id) {
                            arrayList.set(i4, tL_messages_stickerSet);
                        }
                    }
                }
                i3++;
            }
            long j = tL_messages_stickerSet.set.id;
            mv6 mv6Var = this.Q;
            if (mv6Var.d(j)) {
                mv6Var.k(tL_messages_stickerSet.set.id, tL_messages_stickerSet);
            }
            Z1(tL_messages_stickerSet);
            TLRPC.StickerSet stickerSet3 = tL_messages_stickerSet.set;
            if (stickerSet3.masks) {
                i = 1;
            } else if (stickerSet3.emojis) {
                i = 5;
            } else {
                i = 0;
            }
            if (z) {
                getNotificationCenter().k(j38.z0, Integer.valueOf(i), Boolean.TRUE);
            }
        }
    }

    public final void O(int i, boolean z) {
        TLMethod_account_getChannelDefaultEmojiStatuses tLMethod_account_getChannelDefaultEmojiStatuses;
        boolean[] zArr = this.L0;
        if (zArr[i]) {
            return;
        }
        zArr[i] = true;
        if (z) {
            getMessagesStorage().a.b(new kz1(this, i, (byte) 4));
            return;
        }
        long[] jArr = this.H0;
        if (i == 0) {
            TLMethod_account_getRecentEmojiStatuses tLMethod_account_getRecentEmojiStatuses = new TLMethod_account_getRecentEmojiStatuses();
            tLMethod_account_getRecentEmojiStatuses.hash = jArr[i];
            tLMethod_account_getChannelDefaultEmojiStatuses = tLMethod_account_getRecentEmojiStatuses;
        } else if (i == 1) {
            TLMethod_account_getDefaultEmojiStatuses tLMethod_account_getDefaultEmojiStatuses = new TLMethod_account_getDefaultEmojiStatuses();
            tLMethod_account_getDefaultEmojiStatuses.hash = jArr[i];
            tLMethod_account_getChannelDefaultEmojiStatuses = tLMethod_account_getDefaultEmojiStatuses;
        } else {
            TLMethod_account_getChannelDefaultEmojiStatuses tLMethod_account_getChannelDefaultEmojiStatuses2 = new TLMethod_account_getChannelDefaultEmojiStatuses();
            tLMethod_account_getChannelDefaultEmojiStatuses2.hash = jArr[i];
            tLMethod_account_getChannelDefaultEmojiStatuses = tLMethod_account_getChannelDefaultEmojiStatuses2;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_getChannelDefaultEmojiStatuses, new t47(this, i, (byte) 0));
    }

    public final void O0(boolean z, boolean z2) {
        long j;
        TLMethod_messages_getFeaturedStickers tLMethod_messages_getFeaturedStickers;
        boolean[] zArr = this.A0;
        if (zArr[z ? 1 : 0]) {
            return;
        }
        zArr[z ? 1 : 0] = true;
        if (z2) {
            getMessagesStorage().a.b(new u47(this, z, (byte) 1));
            return;
        }
        long[] jArr = this.t0;
        if (z) {
            TLMethod_messages_getFeaturedEmojiStickers tLMethod_messages_getFeaturedEmojiStickers = new TLMethod_messages_getFeaturedEmojiStickers();
            j = jArr[1];
            tLMethod_messages_getFeaturedEmojiStickers.hash = j;
            tLMethod_messages_getFeaturedStickers = tLMethod_messages_getFeaturedEmojiStickers;
        } else {
            TLMethod_messages_getFeaturedStickers tLMethod_messages_getFeaturedStickers2 = new TLMethod_messages_getFeaturedStickers();
            j = jArr[0];
            tLMethod_messages_getFeaturedStickers2.hash = j;
            tLMethod_messages_getFeaturedStickers = tLMethod_messages_getFeaturedStickers2;
        }
        getConnectionsManager().sendRequest(tLMethod_messages_getFeaturedStickers, new l57(this, z, j, (byte) 0));
    }

    public final void O1(int i, int i3, long j, ArrayList arrayList) {
        ArrayList arrayList2;
        if (arrayList != null) {
            arrayList2 = new ArrayList(arrayList);
        } else {
            arrayList2 = null;
        }
        getMessagesStorage().a.b(new w90(this, arrayList2, i, i3, j));
    }

    public final void P(String[] strArr, boolean z) {
        if (strArr != null) {
            for (String str : strArr) {
                if (!TextUtils.isEmpty(str)) {
                    HashMap hashMap = this.F1;
                    if (hashMap.get(str) == null) {
                        if (!z || !this.G1.contains(str)) {
                            hashMap.put(str, Boolean.TRUE);
                            getMessagesStorage().a.b(new l37(this, str, (byte) 0));
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        }
    }

    public final void P0(TLRPC.StickerSet stickerSet, boolean z) {
        if (z) {
            getMessagesStorage().a.b(new kt6(this, stickerSet, (byte) 22));
            return;
        }
        TLMethod_messages_getStickerSet tLMethod_messages_getStickerSet = new TLMethod_messages_getStickerSet();
        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
        tLMethod_messages_getStickerSet.stickerset = tL_inputStickerSetID;
        tL_inputStickerSetID.id = stickerSet.id;
        tL_inputStickerSetID.access_hash = stickerSet.access_hash;
        getConnectionsManager().sendRequest(tLMethod_messages_getStickerSet, new t27(this, (byte) 7));
    }

    public final void Q(TLRPC.InputStickerSet inputStickerSet, dyc dycVar) {
        String z0 = z0(inputStickerSet);
        HashMap hashMap = this.O0;
        ArrayList arrayList = (ArrayList) hashMap.get(z0);
        if (arrayList != null) {
            if (arrayList.size() > 0) {
                arrayList.add(dycVar);
                return;
            }
        } else {
            arrayList = new ArrayList();
            hashMap.put(z0, arrayList);
        }
        arrayList.add(dycVar);
        TLMethod_messages_getStickerSet tLMethod_messages_getStickerSet = new TLMethod_messages_getStickerSet();
        tLMethod_messages_getStickerSet.stickerset = inputStickerSet;
        getConnectionsManager().sendRequest(tLMethod_messages_getStickerSet, new m37(this, z0, (byte) 1));
    }

    public final void Q0(boolean z) {
        if (!this.r1 && getUserConfig().Z) {
            if (z) {
                if (!this.q1) {
                    this.r1 = true;
                    getMessagesStorage().a.b(new w27(this, (byte) 14));
                    this.q1 = true;
                    return;
                }
                return;
            }
            this.r1 = true;
            TLMethod_contacts_getTopPeers tLMethod_contacts_getTopPeers = new TLMethod_contacts_getTopPeers();
            tLMethod_contacts_getTopPeers.hash = 0L;
            tLMethod_contacts_getTopPeers.bots_pm = false;
            tLMethod_contacts_getTopPeers.correspondents = true;
            tLMethod_contacts_getTopPeers.groups = false;
            tLMethod_contacts_getTopPeers.channels = false;
            tLMethod_contacts_getTopPeers.bots_inline = true;
            tLMethod_contacts_getTopPeers.bots_guestchat = true;
            tLMethod_contacts_getTopPeers.bots_app = true;
            tLMethod_contacts_getTopPeers.offset = 0;
            tLMethod_contacts_getTopPeers.limit = 20;
            getConnectionsManager().sendRequestTyped(tLMethod_contacts_getTopPeers, new oc((byte) 0), new o35(this, (byte) 17));
        }
    }

    public final void Q1(long j) {
        ArrayList arrayList = this.n1;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((TLRPC.TL_topPeer) arrayList.get(i)).peer.user_id == j) {
                arrayList.remove(i);
                TLMethod_contacts_resetTopPeerRating tLMethod_contacts_resetTopPeerRating = new TLMethod_contacts_resetTopPeerRating();
                tLMethod_contacts_resetTopPeerRating.category = new TLRPC.TL_topPeerCategoryBotsInline();
                tLMethod_contacts_resetTopPeerRating.peer = getMessagesController().m1(j);
                getConnectionsManager().sendRequest(tLMethod_contacts_resetTopPeerRating, new lj2((byte) 0));
                getMessagesStorage().a.b(new p47(this, j, 1));
                getNotificationCenter().k(j38.V0, new Object[0]);
                return;
            }
        }
    }

    public final void R(ArrayList arrayList, Integer num, boolean z, boolean z2, Runnable runnable) {
        if (arrayList.isEmpty()) {
            runnable.run();
            return;
        }
        ArrayList[] arrayListArr = {u0(5)};
        n47 n47Var = new n47(this, num, arrayList, z2, z, arrayListArr, runnable);
        ArrayList arrayList2 = arrayListArr[0];
        if ((arrayList2 == null || arrayList2.isEmpty()) && !this.H1) {
            this.H1 = true;
            boolean[] zArr = new boolean[1];
            cn.g3(new xi5(this, zArr, arrayListArr, n47Var, (byte) 26));
            cn.h3(new kt6(zArr, n47Var, (byte) 21), 900L);
            return;
        }
        n47Var.run();
    }

    public final void R0(final long r17, final int r19, final int r20, final int r21, final int r22, final long r23, int r25, final int r26, final int r27, defpackage.pm9 r28, java.lang.String r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x57.R0(long, int, int, int, int, long, int, int, int, pm9, java.lang.String):void");
    }

    public final void R1(int i) {
        int i3 = 0;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.c1;
            if (i4 >= arrayList.size()) {
                break;
            }
            if (i == ((fi7) arrayList.get(i4)).i1()) {
                this.g1.add((fi7) arrayList.remove(i4));
                i4--;
            }
            i4++;
        }
        int i5 = 0;
        while (true) {
            ArrayList arrayList2 = this.d1;
            if (i5 >= arrayList2.size()) {
                break;
            }
            if (i == ((fi7) arrayList2.get(i5)).i1()) {
                arrayList2.remove(i5);
                i5--;
            }
            i5++;
        }
        while (i3 < this.e1.size()) {
            if (i == ((fi7) this.e1.get(i3)).i1()) {
                this.e1.remove(i3);
                i3--;
            }
            i3++;
        }
    }

    public final java.util.ArrayList S() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x57.S():java.util.ArrayList");
    }

    public final void S0() {
        if (!this.j1 && this.P0 == 0) {
            boolean[] zArr = this.b1;
            if (!zArr[0] || this.R0 != 0 || !zArr[1]) {
                int i = this.i1;
                this.i1 = this.c1.size();
                this.j1 = true;
                b2(null, this.T0, this.R0, this.W0, 1, this.S0, false, this.X0, this.Y0, false, this.U0);
                this.i1 = i;
            }
        }
    }

    public final void S1(long j) {
        for (int i = 0; i < this.m1.size(); i++) {
            if (((TLRPC.TL_topPeer) this.m1.get(i)).peer.user_id == j) {
                this.m1.remove(i);
                getNotificationCenter().k(j38.U0, new Object[0]);
                TLMethod_contacts_resetTopPeerRating tLMethod_contacts_resetTopPeerRating = new TLMethod_contacts_resetTopPeerRating();
                tLMethod_contacts_resetTopPeerRating.category = new TLRPC.TL_topPeerCategoryCorrespondents();
                tLMethod_contacts_resetTopPeerRating.peer = getMessagesController().m1(j);
                getMessagesStorage().a.b(new p47(this, j, 0));
                getConnectionsManager().sendRequest(tLMethod_contacts_resetTopPeerRating, new lj2((byte) 0));
                return;
            }
        }
    }

    public final String T() {
        String str = this.s;
        if (str != null) {
            return str;
        }
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty()) {
            return null;
        }
        String string = pq7.v1(this.currentAccount).e4.getString("reaction_on_double_tap", null);
        if (string != null && (this.r.get(string) != null || string.startsWith("animated_"))) {
            this.s = string;
            return string;
        }
        return ((TLRPC.TL_availableReaction) arrayList.get(0)).reaction;
    }

    public final ArrayList T0(long j, long j3, ArrayList arrayList, boolean z) {
        ?? join;
        CharSequence charSequence;
        ArrayList arrayList2;
        ArrayList arrayList3;
        try {
            ArrayList arrayList4 = new ArrayList(arrayList);
            int i = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
            if (i != 0) {
                join = new StringBuilder();
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    Integer num = (Integer) arrayList.get(i3);
                    if (join.length() != 0) {
                        join.append(",");
                    }
                    join.append(num);
                }
            } else {
                join = TextUtils.join(",", arrayList);
            }
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            ArrayList arrayList7 = new ArrayList();
            ArrayList arrayList8 = new ArrayList();
            ArrayList arrayList9 = new ArrayList();
            int i4 = 1;
            long j4 = getUserConfig().n;
            ?? r10 = 0;
            SQLiteCursor queryFinalized = getMessagesStorage().b.queryFinalized(String.format(Locale.US, "SELECT data, mid, date FROM messages_v2 WHERE mid IN (%s) AND uid = %d", join, Long.valueOf(j)), new Object[0]);
            while (queryFinalized.next()) {
                NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(r10);
                if (byteBufferValue != null) {
                    TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r10), r10);
                    if (!(TLdeserialize.action instanceof TLRPC.TL_messageActionHistoryClear)) {
                        TLdeserialize.readAttachPath(byteBufferValue, j4);
                        TLdeserialize.id = queryFinalized.intValue(i4);
                        TLdeserialize.date = queryFinalized.intValue(2);
                        TLdeserialize.dialog_id = j;
                        et7.d(TLdeserialize, arrayList8, arrayList9, null);
                        arrayList5.add(TLdeserialize);
                        arrayList4.remove(Integer.valueOf(TLdeserialize.id));
                    }
                    byteBufferValue.reuse();
                }
                r10 = 0;
                i4 = 1;
            }
            queryFinalized.dispose();
            if (arrayList4.isEmpty()) {
                charSequence = ",";
            } else {
                SQLiteDatabase sQLiteDatabase = getMessagesStorage().b;
                Locale locale = Locale.US;
                charSequence = ",";
                ?? r11 = 0;
                SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT data FROM chat_pinned_v2 WHERE uid = " + j + " AND mid IN (" + TextUtils.join(charSequence, arrayList4) + ")", new Object[0]);
                while (queryFinalized2.next()) {
                    NativeByteBuffer byteBufferValue2 = queryFinalized2.byteBufferValue(r11);
                    if (byteBufferValue2 != null) {
                        TLRPC.Message TLdeserialize2 = TLRPC.Message.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(r11), r11);
                        if (!(TLdeserialize2.action instanceof TLRPC.TL_messageActionHistoryClear)) {
                            TLdeserialize2.readAttachPath(byteBufferValue2, j4);
                            TLdeserialize2.dialog_id = j;
                            et7.d(TLdeserialize2, arrayList8, arrayList9, null);
                            arrayList5.add(TLdeserialize2);
                            arrayList4.remove(Integer.valueOf(TLdeserialize2.id));
                        }
                        byteBufferValue2.reuse();
                    }
                    r11 = 0;
                }
                queryFinalized2.dispose();
            }
            if (!arrayList4.isEmpty()) {
                if (i != 0) {
                    TLMethod_channels_getMessages tLMethod_channels_getMessages = new TLMethod_channels_getMessages();
                    tLMethod_channels_getMessages.channel = getMessagesController().i1(j3);
                    tLMethod_channels_getMessages.id = pq7.l1(arrayList4);
                    arrayList2 = arrayList9;
                    getConnectionsManager().sendRequest(tLMethod_channels_getMessages, new b37(this, j3, j, arrayList4));
                } else {
                    arrayList2 = arrayList9;
                    TLMethod_messages_getMessages tLMethod_messages_getMessages = new TLMethod_messages_getMessages();
                    tLMethod_messages_getMessages.id = pq7.l1(arrayList4);
                    getConnectionsManager().sendRequest(tLMethod_messages_getMessages, new im7(this, j, arrayList4, (byte) 4));
                }
            } else {
                arrayList2 = arrayList9;
            }
            if (!arrayList5.isEmpty()) {
                if (!arrayList8.isEmpty()) {
                    getMessagesStorage().m0(arrayList8, arrayList6, false);
                }
                if (!arrayList2.isEmpty()) {
                    arrayList3 = arrayList7;
                    getMessagesStorage().R(TextUtils.join(charSequence, arrayList2), arrayList3);
                } else {
                    arrayList3 = arrayList7;
                }
                if (z) {
                    return n(arrayList5, arrayList6, arrayList3, true, true);
                }
                n(arrayList5, arrayList6, arrayList3, true, false);
                return null;
            }
            return null;
        } catch (Exception e) {
            tk4.g(e, true);
            return null;
        }
    }

    public final void T1(int i, ArrayList arrayList) {
        ArrayList[] arrayListArr = this.K;
        Collections.sort(arrayListArr[i], new w25(arrayList, (byte) 1));
        this.b0[i] = t(arrayListArr[i]);
        getNotificationCenter().k(j38.z0, Integer.valueOf(i), Boolean.FALSE);
    }

    public final TLRPC.DraftMessage U(long j, long j3) {
        mv6 mv6Var = (mv6) this.x1.f(j);
        if (mv6Var == null) {
            return null;
        }
        return (TLRPC.DraftMessage) mv6Var.f(j3);
    }

    public final void U0(final int i, final int i3, final long j) {
        mv6 mv6Var = this.t1;
        if (mv6Var.h(j) >= 0) {
            return;
        }
        mv6Var.k(j, Boolean.TRUE);
        final TLMethod_messages_search tLMethod_messages_search = new TLMethod_messages_search();
        tLMethod_messages_search.peer = getMessagesController().m1(j);
        tLMethod_messages_search.limit = 40;
        tLMethod_messages_search.offset_id = i;
        tLMethod_messages_search.q = "";
        tLMethod_messages_search.filter = new TLRPC.TL_inputMessagesFilterPinned();
        getConnectionsManager().sendRequest(tLMethod_messages_search, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                int i4;
                boolean z;
                mv6 mv6Var2;
                x57 x57Var = x57.this;
                x57Var.getClass();
                ArrayList arrayList = new ArrayList();
                HashMap hashMap = new HashMap();
                boolean z2 = tLObject instanceof TLRPC.messages_Messages;
                int i5 = i3;
                int i6 = 1;
                if (z2) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    mv6 mv6Var3 = new mv6();
                    for (int i7 = 0; i7 < messages_messages.users.size(); i7++) {
                        TLRPC.User user = messages_messages.users.get(i7);
                        mv6Var3.k(user.id, user);
                    }
                    mv6 mv6Var4 = new mv6();
                    for (int i8 = 0; i8 < messages_messages.chats.size(); i8++) {
                        TLRPC.Chat chat = messages_messages.chats.get(i8);
                        mv6Var4.k(chat.id, chat);
                    }
                    x57Var.getMessagesStorage().q1(messages_messages.users, messages_messages.chats, true, true);
                    x57Var.getMessagesController().o4(messages_messages.users, false);
                    x57Var.getMessagesController().h4(messages_messages.chats, false);
                    int size = messages_messages.messages.size();
                    int i9 = 0;
                    while (i9 < size) {
                        TLRPC.Message message = messages_messages.messages.get(i9);
                        if (!(message instanceof TLRPC.TL_messageService) && !(message instanceof TLRPC.TL_messageEmpty)) {
                            arrayList.add(Integer.valueOf(message.id));
                            mv6Var2 = mv6Var4;
                            hashMap.put(Integer.valueOf(message.id), new fi7(x57Var.currentAccount, message, mv6Var3, mv6Var2, false, false));
                        } else {
                            mv6Var2 = mv6Var4;
                        }
                        i9++;
                        mv6Var4 = mv6Var2;
                    }
                    if (i5 != 0 && arrayList.isEmpty()) {
                        arrayList.add(Integer.valueOf(i5));
                    }
                    if (messages_messages.messages.size() >= tLMethod_messages_search.limit) {
                        i6 = 0;
                    }
                    i4 = Math.max(messages_messages.count, messages_messages.messages.size());
                    z = i6;
                } else {
                    if (i5 != 0) {
                        arrayList.add(Integer.valueOf(i5));
                    } else {
                        i6 = 0;
                    }
                    i4 = i6;
                    z = false;
                }
                et7 messagesStorage = x57Var.getMessagesStorage();
                long j3 = j;
                messagesStorage.i2(j3, arrayList, true, i4, i, z, hashMap);
                cn.g3(new u37(x57Var, j3, (byte) 3));
            }
        });
    }

    public final void U1(org.telegram.tgnet.TLRPC.TL_messages_stickerSet r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x57.U1(org.telegram.tgnet.TLRPC$TL_messages_stickerSet):void");
    }

    public final s57 V(long j, long j3) {
        boolean z;
        boolean z2;
        if (!this.T1) {
            Set<Map.Entry<String, ?>> entrySet = a.b.getSharedPreferences("2voicedrafts_" + this.currentAccount, 0).getAll().entrySet();
            this.U1.b();
            for (Map.Entry<String, ?> entry : entrySet) {
                String key = entry.getKey();
                String str = (String) entry.getValue();
                s57 s57Var = null;
                if (str != null) {
                    try {
                        if (str.startsWith("@")) {
                            String[] split = str.substring(1).split("\n");
                            if (split.length >= 5) {
                                s57 s57Var2 = new s57();
                                s57Var2.a = split[0];
                                s57Var2.b = Long.parseLong(split[3]);
                                if (split[4].contains(";")) {
                                    String[] split2 = split[4].split(";");
                                    if (Integer.parseInt(split2[0]) != 0) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    s57Var2.c = z2;
                                    s57Var2.d = Float.parseFloat(split2[1]);
                                    s57Var2.e = Float.parseFloat(split2[2]);
                                } else {
                                    if (Integer.parseInt(split[4]) != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    s57Var2.c = z;
                                    s57Var2.d = 0.0f;
                                    s57Var2.e = 1.0f;
                                }
                                s57Var = s57Var2;
                            }
                        }
                    } catch (Exception e) {
                        tk4.g(e, true);
                    }
                }
                if (s57Var != null) {
                    this.U1.k(Long.parseLong(key), s57Var);
                }
            }
            this.T1 = true;
        }
        return (s57) this.U1.f(Objects.hash(Long.valueOf(j), Long.valueOf(j3)));
    }

    public final void V0(boolean z) {
        this.I = true;
        if (z) {
            getMessagesStorage().a.b(new w27(this, (byte) 18));
            return;
        }
        getConnectionsManager().sendRequest(new TLMethod_help_getPremiumPromo(), new t27(this, (byte) 8));
    }

    public final void V1(long r23, long r25, java.lang.CharSequence r27, java.util.ArrayList r28, org.telegram.tgnet.TLRPC.Message r29, defpackage.nx1 r30, org.telegram.tgnet.TLRPC.SuggestedPost r31, long r32, boolean r34, boolean r35, org.telegram.tgnet.tl.TL_iv.RichMessage r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x57.V1(long, long, java.lang.CharSequence, java.util.ArrayList, org.telegram.tgnet.TLRPC$Message, nx1, org.telegram.tgnet.TLRPC$SuggestedPost, long, boolean, boolean, org.telegram.tgnet.tl.TL_iv$RichMessage):void");
    }

    public final TLRPC.Document W(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        String replace = charSequence.toString().replace("️", "");
        ArrayList u0 = u0(4);
        int size = u0.size();
        for (int i = 0; i < size; i++) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) u0.get(i);
            int size2 = tL_messages_stickerSet.packs.size();
            for (int i3 = 0; i3 < size2; i3++) {
                TLRPC.TL_stickerPack tL_stickerPack = tL_messages_stickerSet.packs.get(i3);
                if (!tL_stickerPack.documents.isEmpty() && TextUtils.equals(tL_stickerPack.emoticon, replace)) {
                    return (TLRPC.Document) this.L[4].f(tL_stickerPack.documents.get(0).longValue());
                }
            }
        }
        return null;
    }

    public final void W0(boolean z, Integer num) {
        int i;
        this.w = true;
        if (z) {
            getMessagesStorage().a.b(new w27(this, (byte) 15));
            return;
        }
        TLMethod_messages_getAvailableReactions tLMethod_messages_getAvailableReactions = new TLMethod_messages_getAvailableReactions();
        if (num != null) {
            i = num.intValue();
        } else {
            i = this.f;
        }
        tLMethod_messages_getAvailableReactions.hash = i;
        getConnectionsManager().sendRequest(tLMethod_messages_getAvailableReactions, new t27(this, (byte) 4));
    }

    public final void W1(final long j, final long j3, TLRPC.DraftMessage draftMessage, TLRPC.Message message, boolean z) {
        TLRPC.Message message2;
        String str;
        TLRPC.InputReplyTo inputReplyTo;
        final long j4;
        TLRPC.Chat N0;
        final long j5;
        String str2;
        if (getMessagesController().y2(j) && j3 == 0 && TextUtils.isEmpty(draftMessage.message)) {
            TLRPC.InputReplyTo inputReplyTo2 = draftMessage.reply_to;
            if (inputReplyTo2 instanceof TLRPC.TL_inputReplyToMessage) {
                ((TLRPC.TL_inputReplyToMessage) inputReplyTo2).reply_to_msg_id = 0;
            }
        }
        SharedPreferences sharedPreferences = this.z1;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        pq7 messagesController = getMessagesController();
        mv6 mv6Var = this.x1;
        mv6 mv6Var2 = this.y1;
        if (draftMessage != null && !(draftMessage instanceof TLRPC.TL_draftMessageEmpty)) {
            mv6 mv6Var3 = (mv6) mv6Var.f(j);
            if (mv6Var3 == null) {
                mv6Var3 = new mv6();
                mv6Var.k(j, mv6Var3);
            }
            mv6Var3.k(j3, draftMessage);
            int i = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
            if (i == 0) {
                messagesController.j4(j, draftMessage);
            }
            try {
                SerializedData serializedData = new SerializedData(draftMessage.getObjectSize());
                draftMessage.serializeToStream(serializedData);
                if (i == 0) {
                    str2 = String.valueOf(j);
                } else {
                    str2 = "t_" + j + "_" + j3;
                }
                edit.putString(str2, Utilities.f(serializedData.toByteArray()));
                serializedData.cleanup();
            } catch (Exception e) {
                tk4.g(e, true);
            }
        } else {
            mv6 mv6Var4 = (mv6) mv6Var.f(j);
            if (mv6Var4 != null) {
                mv6Var4.l(j3);
                if (mv6Var4.m() == 0) {
                    mv6Var.l(j);
                }
            }
            mv6 mv6Var5 = (mv6) mv6Var2.f(j);
            if (mv6Var5 != null) {
                mv6Var5.l(j3);
                if (mv6Var5.m() == 0) {
                    mv6Var2.l(j);
                }
            }
            if (j3 == 0) {
                sharedPreferences.edit().remove(String.valueOf(j)).remove("r_" + j).commit();
            } else {
                SharedPreferences.Editor edit2 = sharedPreferences.edit();
                StringBuilder o = j19.o(j, "t_", "_");
                o.append(j3);
                SharedPreferences.Editor remove = edit2.remove(o.toString());
                StringBuilder o2 = j19.o(j, "rt_", "_");
                o2.append(j3);
                remove.remove(o2.toString()).commit();
            }
            mv6 mv6Var6 = messagesController.W;
            TLRPC.Dialog dialog = (TLRPC.Dialog) mv6Var6.f(j);
            if (dialog != null && dialog.top_message == 0) {
                mv6Var6.l(dialog.id);
                messagesController.y.remove(dialog);
            }
        }
        mv6 mv6Var7 = (mv6) mv6Var2.f(j);
        TLRPC.User user = null;
        if (message == null && draftMessage != null && draftMessage.reply_to != null) {
            if (mv6Var7 != null) {
                message2 = (TLRPC.Message) mv6Var7.f(j3);
            }
            message2 = message;
        } else {
            if (draftMessage != null && draftMessage.reply_to == null) {
                message2 = null;
            }
            message2 = message;
        }
        if (message2 == null) {
            if (mv6Var7 != null) {
                mv6Var7.l(j3);
                if (mv6Var7.m() == 0) {
                    mv6Var2.l(j);
                }
            }
            if (j3 == 0) {
                edit.remove("r_" + j);
            } else {
                StringBuilder o3 = j19.o(j, "rt_", "_");
                o3.append(j3);
                edit.remove(o3.toString());
            }
        } else {
            if (mv6Var7 == null) {
                mv6Var7 = new mv6();
                mv6Var2.k(j, mv6Var7);
            }
            mv6Var7.k(j3, message2);
            try {
                SerializedData serializedData2 = new SerializedData(message2.getObjectSize());
                message2.serializeToStream(serializedData2);
                if (j3 == 0) {
                    str = "r_" + j;
                } else {
                    str = "rt_" + j + "_" + j3;
                }
                edit.putString(str, Utilities.f(serializedData2.toByteArray()));
                serializedData2.cleanup();
            } catch (Exception e3) {
                tk4.g(e3, true);
            }
        }
        edit.commit();
        if (z) {
            if (j3 == 0 || getMessagesController().y2(j)) {
                if (draftMessage != null && (inputReplyTo = draftMessage.reply_to) != null && inputReplyTo.reply_to_msg_id != 0 && (message2 == 0 || ((message2.reply_to instanceof TLRPC.TL_messageReplyHeader) && message2.replyMessage == null))) {
                    if ((inputReplyTo.flags & 2) != 0) {
                        j4 = km3.m(inputReplyTo.reply_to_peer_id);
                    } else {
                        j4 = j;
                    }
                    if (km3.D(j4)) {
                        user = getMessagesController().a2(Long.valueOf(j4));
                        N0 = null;
                    } else {
                        N0 = getMessagesController().N0(Long.valueOf(-j4));
                    }
                    if (user != null || N0 != null) {
                        if (hh2.T(N0)) {
                            j5 = N0.id;
                        } else {
                            j5 = 0;
                        }
                        final int i3 = draftMessage.reply_to.reply_to_msg_id;
                        getMessagesStorage().a.b(new Runnable() {
                            @Override
                            public final void run() {
                                TLRPC.Message message3;
                                NativeByteBuffer byteBufferValue;
                                final x57 x57Var = x57.this;
                                int i4 = i3;
                                long j6 = j4;
                                try {
                                    SQLiteDatabase sQLiteDatabase = x57Var.getMessagesStorage().b;
                                    Locale locale = Locale.US;
                                    SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, replydata FROM messages_v2 WHERE mid = " + i4 + " and uid = " + j6, new Object[0]);
                                    TLRPC.Message message4 = null;
                                    if (queryFinalized.next()) {
                                        NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(0);
                                        if (byteBufferValue2 != null) {
                                            message3 = TLRPC.Message.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                            message3.readAttachPath(byteBufferValue2, x57Var.getUserConfig().n);
                                            byteBufferValue2.reuse();
                                        } else {
                                            message3 = null;
                                        }
                                        if (message3 != null) {
                                            ArrayList arrayList = new ArrayList();
                                            ArrayList arrayList2 = new ArrayList();
                                            mv6 mv6Var8 = new mv6();
                                            mv6 mv6Var9 = new mv6();
                                            try {
                                                TLRPC.MessageReplyHeader messageReplyHeader = message3.reply_to;
                                                if (messageReplyHeader != null && messageReplyHeader.reply_to_msg_id != 0) {
                                                    if (!queryFinalized.isNull(1) && (byteBufferValue = queryFinalized.byteBufferValue(1)) != null) {
                                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                                        message3.replyMessage = TLdeserialize;
                                                        TLdeserialize.readAttachPath(byteBufferValue, x57Var.getUserConfig().n);
                                                        byteBufferValue.reuse();
                                                        TLRPC.Message message5 = message3.replyMessage;
                                                        if (message5 != null) {
                                                            et7.d(message5, arrayList, arrayList2, null);
                                                        }
                                                    }
                                                    if (message3.replyMessage == null) {
                                                        et7.c(message3, mv6Var8, mv6Var9);
                                                    }
                                                }
                                            } catch (Exception e4) {
                                                x57Var.getMessagesStorage().p(e4, true);
                                            }
                                            x57Var.getMessagesStorage().N0(mv6Var8, mv6Var9, arrayList, arrayList2, 0);
                                        }
                                        message4 = message3;
                                    }
                                    queryFinalized.dispose();
                                    final long j7 = j;
                                    final long j8 = j3;
                                    if (message4 == null) {
                                        long j9 = j5;
                                        if (j9 != 0) {
                                            TLMethod_channels_getMessages tLMethod_channels_getMessages = new TLMethod_channels_getMessages();
                                            tLMethod_channels_getMessages.channel = x57Var.getMessagesController().i1(j9);
                                            tLMethod_channels_getMessages.id.add(pq7.k1(i4));
                                            x57Var.getConnectionsManager().sendRequest(tLMethod_channels_getMessages, new RequestDelegate() {
                                                @Override
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    TLRPC.Message message6;
                                                    TLRPC.Message message7;
                                                    switch (r6) {
                                                        case 0:
                                                            if (tL_error == null) {
                                                                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                                                                if (!messages_messages.messages.isEmpty() && (message6 = messages_messages.messages.get(0)) != null) {
                                                                    cn.g3(new g60(x57Var, j7, j8, message6, (byte) 7));
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                            return;
                                                        default:
                                                            if (tL_error == null) {
                                                                TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject;
                                                                if (!messages_messages2.messages.isEmpty() && (message7 = messages_messages2.messages.get(0)) != null) {
                                                                    cn.g3(new g60(x57Var, j7, j8, message7, (byte) 7));
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                            return;
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                        TLMethod_messages_getMessages tLMethod_messages_getMessages = new TLMethod_messages_getMessages();
                                        tLMethod_messages_getMessages.id.add(pq7.k1(i4));
                                        x57Var.getConnectionsManager().sendRequest(tLMethod_messages_getMessages, new RequestDelegate() {
                                            @Override
                                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                TLRPC.Message message6;
                                                TLRPC.Message message7;
                                                switch (r6) {
                                                    case 0:
                                                        if (tL_error == null) {
                                                            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                                                            if (!messages_messages.messages.isEmpty() && (message6 = messages_messages.messages.get(0)) != null) {
                                                                cn.g3(new g60(x57Var, j7, j8, message6, (byte) 7));
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (tL_error == null) {
                                                            TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject;
                                                            if (!messages_messages2.messages.isEmpty() && (message7 = messages_messages2.messages.get(0)) != null) {
                                                                cn.g3(new g60(x57Var, j7, j8, message7, (byte) 7));
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    }
                                    cn.g3(new g60(x57Var, j7, j8, message4, (byte) 7));
                                } catch (Exception e5) {
                                    tk4.g(e5, true);
                                }
                            }
                        });
                    }
                }
                getNotificationCenter().k(j38.Y0, Long.valueOf(j));
            }
        }
    }

    public final void X(String[] strArr, String str, boolean z, u57 u57Var, boolean z2) {
        Y(strArr, str, z, u57Var, z2, false, false, false, null);
    }

    public final void Y(final String[] strArr, final String str, final boolean z, final u57 u57Var, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final Integer num) {
        if (!TextUtils.isEmpty(str) && strArr != null) {
            final ArrayList arrayList = new ArrayList(u24.i);
            getMessagesStorage().a.b(new Runnable() {
                @Override
                public final void run() {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.f47.run():void");
                }
            });
            return;
        }
        u57Var.c(null, new ArrayList());
    }

    public final void Y0(boolean z) {
        if (!this.L1) {
            if (!this.M1 || z) {
                final SharedPreferences l = ds1.l(new StringBuilder("recent_reactions_"), this.currentAccount, a.b, 0);
                final SharedPreferences l2 = ds1.l(new StringBuilder("top_reactions_"), this.currentAccount, a.b, 0);
                this.I1.clear();
                this.J1.clear();
                this.I1.addAll(X0(l));
                this.J1.addAll(X0(l2));
                this.L1 = true;
                this.M1 = true;
                final boolean[] zArr = new boolean[2];
                TLMethod_messages_getRecentReactions tLMethod_messages_getRecentReactions = new TLMethod_messages_getRecentReactions();
                tLMethod_messages_getRecentReactions.hash = l.getLong("hash", 0L);
                tLMethod_messages_getRecentReactions.limit = 50;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_getRecentReactions, new RequestDelegate(this) {
                    public final x57 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r4) {
                            case 0:
                                final x57 x57Var = this.b;
                                final SharedPreferences sharedPreferences = l;
                                final boolean[] zArr2 = zArr;
                                cn.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        boolean[] zArr3 = zArr2;
                                        SharedPreferences sharedPreferences2 = sharedPreferences;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        x57 x57Var2 = x57Var;
                                        switch (b) {
                                            case 0:
                                                ArrayList arrayList = x57Var2.I1;
                                                if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_messages_reactions)) {
                                                    TLRPC.TL_messages_reactions tL_messages_reactions = (TLRPC.TL_messages_reactions) tLObject2;
                                                    arrayList.clear();
                                                    arrayList.addAll(tL_messages_reactions.reactions);
                                                    x57.X1(sharedPreferences2, tL_messages_reactions.hash, tL_messages_reactions.reactions);
                                                }
                                                zArr3[0] = true;
                                                if (zArr3[1]) {
                                                    x57Var2.L1 = false;
                                                    return;
                                                }
                                                return;
                                            default:
                                                ArrayList arrayList2 = x57Var2.J1;
                                                if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_messages_reactions)) {
                                                    TLRPC.TL_messages_reactions tL_messages_reactions2 = (TLRPC.TL_messages_reactions) tLObject2;
                                                    arrayList2.clear();
                                                    arrayList2.addAll(tL_messages_reactions2.reactions);
                                                    x57.X1(sharedPreferences2, tL_messages_reactions2.hash, tL_messages_reactions2.reactions);
                                                }
                                                zArr3[1] = true;
                                                if (zArr3[0]) {
                                                    x57Var2.L1 = false;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final x57 x57Var2 = this.b;
                                final SharedPreferences sharedPreferences2 = l;
                                final boolean[] zArr3 = zArr;
                                cn.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        boolean[] zArr32 = zArr3;
                                        SharedPreferences sharedPreferences22 = sharedPreferences2;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        x57 x57Var22 = x57Var2;
                                        switch (b) {
                                            case 0:
                                                ArrayList arrayList = x57Var22.I1;
                                                if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_messages_reactions)) {
                                                    TLRPC.TL_messages_reactions tL_messages_reactions = (TLRPC.TL_messages_reactions) tLObject2;
                                                    arrayList.clear();
                                                    arrayList.addAll(tL_messages_reactions.reactions);
                                                    x57.X1(sharedPreferences22, tL_messages_reactions.hash, tL_messages_reactions.reactions);
                                                }
                                                zArr32[0] = true;
                                                if (zArr32[1]) {
                                                    x57Var22.L1 = false;
                                                    return;
                                                }
                                                return;
                                            default:
                                                ArrayList arrayList2 = x57Var22.J1;
                                                if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_messages_reactions)) {
                                                    TLRPC.TL_messages_reactions tL_messages_reactions2 = (TLRPC.TL_messages_reactions) tLObject2;
                                                    arrayList2.clear();
                                                    arrayList2.addAll(tL_messages_reactions2.reactions);
                                                    x57.X1(sharedPreferences22, tL_messages_reactions2.hash, tL_messages_reactions2.reactions);
                                                }
                                                zArr32[1] = true;
                                                if (zArr32[0]) {
                                                    x57Var22.L1 = false;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                        }
                    }
                });
                TLMethod_messages_getTopReactions tLMethod_messages_getTopReactions = new TLMethod_messages_getTopReactions();
                tLMethod_messages_getTopReactions.hash = l2.getLong("hash", 0L);
                tLMethod_messages_getTopReactions.limit = 100;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_getTopReactions, new RequestDelegate(this) {
                    public final x57 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r4) {
                            case 0:
                                final x57 x57Var = this.b;
                                final SharedPreferences sharedPreferences = l2;
                                final boolean[] zArr2 = zArr;
                                cn.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        boolean[] zArr32 = zArr2;
                                        SharedPreferences sharedPreferences22 = sharedPreferences;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        x57 x57Var22 = x57Var;
                                        switch (b) {
                                            case 0:
                                                ArrayList arrayList = x57Var22.I1;
                                                if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_messages_reactions)) {
                                                    TLRPC.TL_messages_reactions tL_messages_reactions = (TLRPC.TL_messages_reactions) tLObject2;
                                                    arrayList.clear();
                                                    arrayList.addAll(tL_messages_reactions.reactions);
                                                    x57.X1(sharedPreferences22, tL_messages_reactions.hash, tL_messages_reactions.reactions);
                                                }
                                                zArr32[0] = true;
                                                if (zArr32[1]) {
                                                    x57Var22.L1 = false;
                                                    return;
                                                }
                                                return;
                                            default:
                                                ArrayList arrayList2 = x57Var22.J1;
                                                if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_messages_reactions)) {
                                                    TLRPC.TL_messages_reactions tL_messages_reactions2 = (TLRPC.TL_messages_reactions) tLObject2;
                                                    arrayList2.clear();
                                                    arrayList2.addAll(tL_messages_reactions2.reactions);
                                                    x57.X1(sharedPreferences22, tL_messages_reactions2.hash, tL_messages_reactions2.reactions);
                                                }
                                                zArr32[1] = true;
                                                if (zArr32[0]) {
                                                    x57Var22.L1 = false;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final x57 x57Var2 = this.b;
                                final SharedPreferences sharedPreferences2 = l2;
                                final boolean[] zArr3 = zArr;
                                cn.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        boolean[] zArr32 = zArr3;
                                        SharedPreferences sharedPreferences22 = sharedPreferences2;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        x57 x57Var22 = x57Var2;
                                        switch (b) {
                                            case 0:
                                                ArrayList arrayList = x57Var22.I1;
                                                if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_messages_reactions)) {
                                                    TLRPC.TL_messages_reactions tL_messages_reactions = (TLRPC.TL_messages_reactions) tLObject2;
                                                    arrayList.clear();
                                                    arrayList.addAll(tL_messages_reactions.reactions);
                                                    x57.X1(sharedPreferences22, tL_messages_reactions.hash, tL_messages_reactions.reactions);
                                                }
                                                zArr32[0] = true;
                                                if (zArr32[1]) {
                                                    x57Var22.L1 = false;
                                                    return;
                                                }
                                                return;
                                            default:
                                                ArrayList arrayList2 = x57Var22.J1;
                                                if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_messages_reactions)) {
                                                    TLRPC.TL_messages_reactions tL_messages_reactions2 = (TLRPC.TL_messages_reactions) tLObject2;
                                                    arrayList2.clear();
                                                    arrayList2.addAll(tL_messages_reactions2.reactions);
                                                    x57.X1(sharedPreferences22, tL_messages_reactions2.hash, tL_messages_reactions2.reactions);
                                                }
                                                zArr32[1] = true;
                                                if (zArr32[0]) {
                                                    x57Var22.L1 = false;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                        }
                    }
                });
            }
        }
    }

    public final void Y1(mv6 mv6Var, ArrayList arrayList, boolean z) {
        getMessagesStorage().a.b(new gi(this, z, arrayList, mv6Var, (byte) 25));
    }

    public final ArrayList Z(CharSequence[] charSequenceArr, boolean z, boolean z2) {
        boolean z3;
        int i;
        int min;
        String str;
        int i3;
        int i4;
        char c;
        int i5;
        String str2;
        char c3;
        int i6;
        int i7;
        ArrayList arrayList = null;
        if (charSequenceArr[0] == null) {
            return null;
        }
        int i8 = -1;
        int i9 = -1;
        boolean z4 = false;
        int i10 = 0;
        while (true) {
            int i11 = 1;
            if (!z2) {
                break;
            }
            CharSequence charSequence = charSequenceArr[0];
            if (!z4) {
                str = "`";
            } else {
                str = "```";
            }
            int indexOf = TextUtils.indexOf(charSequence, str, i10);
            if (indexOf == i8) {
                break;
            } else if (i9 == i8) {
                if (charSequenceArr[0].length() - indexOf > 2 && charSequenceArr[0].charAt(indexOf + 1) == '`' && charSequenceArr[0].charAt(indexOf + 2) == '`') {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    i11 = 3;
                }
                i9 = indexOf;
                i10 = indexOf + i11;
            } else {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                if (z4) {
                    i3 = 3;
                } else {
                    i3 = 1;
                }
                for (int i12 = i3 + indexOf; i12 < charSequenceArr[0].length() && charSequenceArr[0].charAt(i12) == '`'; i12++) {
                    indexOf++;
                }
                if (z4) {
                    i4 = 3;
                } else {
                    i4 = 1;
                }
                int i13 = i4 + indexOf;
                if (z4) {
                    if (i9 > 0) {
                        c = charSequenceArr[0].charAt(i9 - 1);
                    } else {
                        c = 0;
                    }
                    if (c != ' ' && c != '\n') {
                        i5 = 0;
                    } else {
                        i5 = 1;
                    }
                    int i14 = i9 + 3;
                    int indexOf2 = TextUtils.indexOf(charSequenceArr[0], '\n', i14);
                    String str3 = "";
                    if (indexOf2 < 0 || indexOf2 - i14 <= 0) {
                        str2 = "";
                    } else {
                        str2 = charSequenceArr[0].toString().substring(i14, indexOf2);
                    }
                    CharSequence h22 = h2(0, i9 - i5, charSequenceArr[0]);
                    int length = str2.length() + i14 + (!str2.isEmpty());
                    if (length >= 0 && length < charSequenceArr[0].length() && length <= indexOf) {
                        CharSequence h23 = h2(length, indexOf, charSequenceArr[0]);
                        int i15 = indexOf + 3;
                        if (i15 < charSequenceArr[0].length()) {
                            c3 = charSequenceArr[0].charAt(i15);
                        } else {
                            c3 = 0;
                        }
                        CharSequence charSequence2 = charSequenceArr[0];
                        if (c3 != ' ' && c3 != '\n') {
                            i6 = 0;
                        } else {
                            i6 = 1;
                        }
                        CharSequence h24 = h2(i15 + i6, charSequence2.length(), charSequence2);
                        if (h22.length() != 0) {
                            h22 = cn.C(h22, "\n");
                        } else {
                            i5 = 1;
                        }
                        if (h24.length() > 0 && h24.charAt(0) != '\n') {
                            h24 = cn.C("\n", h24);
                        }
                        if (h23.length() > 0 && h23.charAt(h23.length() - 1) == '\n') {
                            h23 = h2(0, h23.length() - 1, h23);
                            i7 = 1;
                        } else {
                            i7 = 0;
                        }
                        if (!TextUtils.isEmpty(h23)) {
                            if (h23.length() > 1 && h23.charAt(0) == '\n') {
                                h23 = h23.subSequence(1, h23.length());
                                indexOf--;
                            }
                            charSequenceArr[0] = cn.C(h22, h23, h24);
                            TLRPC.TL_messageEntityPre tL_messageEntityPre = new TLRPC.TL_messageEntityPre();
                            int i16 = i5 ^ 1;
                            tL_messageEntityPre.offset = i9 + i16;
                            tL_messageEntityPre.length = ((((indexOf - i9) - 3) - (str2.length() + (!str2.isEmpty()))) + i16) - i7;
                            if (!TextUtils.isEmpty(str2) && str2.trim().length() != 0) {
                                str3 = str2;
                            }
                            tL_messageEntityPre.language = str3;
                            arrayList.add(tL_messageEntityPre);
                            i13 -= 6;
                        }
                        i10 = i13;
                        z4 = false;
                        i8 = -1;
                        i9 = -1;
                    }
                    i10 = i13;
                    i8 = -1;
                } else {
                    int i17 = i9 + 1;
                    if (i17 != indexOf) {
                        CharSequence charSequence3 = charSequenceArr[0];
                        if ((charSequence3 instanceof Spanned) && ((zo2[]) ((Spanned) charSequence3).getSpans(Utilities.j(i9, charSequence3.length(), 0), Utilities.j(i17, charSequenceArr[0].length(), 0), zo2.class)).length > 0) {
                            i10 = i13;
                            i8 = -1;
                        } else {
                            CharSequence h25 = h2(0, i9, charSequenceArr[0]);
                            CharSequence h26 = h2(i17, indexOf, charSequenceArr[0]);
                            CharSequence charSequence4 = charSequenceArr[0];
                            charSequenceArr[0] = cn.C(h25, h26, h2(indexOf + 1, charSequence4.length(), charSequence4));
                            TLRPC.TL_messageEntityCode tL_messageEntityCode = new TLRPC.TL_messageEntityCode();
                            tL_messageEntityCode.offset = i9;
                            tL_messageEntityCode.length = (indexOf - i9) - 1;
                            arrayList.add(tL_messageEntityCode);
                            i13 -= 2;
                        }
                    }
                    i10 = i13;
                    z4 = false;
                    i8 = -1;
                    i9 = -1;
                }
            }
        }
        if (i9 != i8 && z4) {
            CharSequence h27 = h2(0, i9, charSequenceArr[0]);
            CharSequence charSequence5 = charSequenceArr[0];
            charSequenceArr[0] = cn.C(h27, h2(i9 + 2, charSequence5.length(), charSequence5));
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            TLRPC.TL_messageEntityCode tL_messageEntityCode2 = new TLRPC.TL_messageEntityCode();
            tL_messageEntityCode2.offset = i9;
            tL_messageEntityCode2.length = 1;
            arrayList.add(tL_messageEntityCode2);
        }
        CharSequence charSequence6 = charSequenceArr[0];
        if (charSequence6 instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence6;
            d7c[] d7cVarArr = (d7c[]) spanned.getSpans(0, charSequence6.length(), d7c.class);
            if (d7cVarArr != null && d7cVarArr.length > 0) {
                for (d7c d7cVar : d7cVarArr) {
                    int spanStart = spanned.getSpanStart(d7cVar);
                    int spanEnd = spanned.getSpanEnd(d7cVar);
                    if (!B(spanStart, arrayList, false) && !B(spanEnd, arrayList, true)) {
                        if (arrayList != null && !arrayList.isEmpty()) {
                            int size = arrayList.size();
                            for (int i18 = 0; i18 < size; i18++) {
                                TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) arrayList.get(i18);
                                int i19 = messageEntity.offset;
                                if (i19 <= spanStart || i19 + messageEntity.length > spanEnd) {
                                }
                            }
                        }
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        e(d7cVar.b.a, spanStart, spanEnd, arrayList);
                    }
                }
            }
            otc[] otcVarArr = (otc[]) spanned.getSpans(0, charSequenceArr[0].length(), otc.class);
            if (otcVarArr != null && otcVarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (int i20 = 0; i20 < otcVarArr.length; i20++) {
                    TLRPC.TL_inputMessageEntityMentionName tL_inputMessageEntityMentionName = new TLRPC.TL_inputMessageEntityMentionName();
                    pq7 messagesController = getMessagesController();
                    tL_inputMessageEntityMentionName.user_id = messagesController.t1(messagesController.a2(Utilities.A(otcVarArr[i20].getURL())));
                    tL_inputMessageEntityMentionName.offset = spanned.getSpanStart(otcVarArr[i20]);
                    tL_inputMessageEntityMentionName.length = Math.min(spanned.getSpanEnd(otcVarArr[i20]), charSequenceArr[0].length()) - tL_inputMessageEntityMentionName.offset;
                    if (charSequenceArr[0].charAt((i + min) - 1) == ' ') {
                        tL_inputMessageEntityMentionName.length--;
                    }
                    arrayList.add(tL_inputMessageEntityMentionName);
                }
            }
            ntc[] ntcVarArr = (ntc[]) spanned.getSpans(0, charSequenceArr[0].length(), ntc.class);
            if (ntcVarArr != null && ntcVarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (int i21 = 0; i21 < ntcVarArr.length; i21++) {
                    TLRPC.TL_messageEntityTextUrl tL_messageEntityTextUrl = new TLRPC.TL_messageEntityTextUrl();
                    tL_messageEntityTextUrl.offset = spanned.getSpanStart(ntcVarArr[i21]);
                    tL_messageEntityTextUrl.length = Math.min(spanned.getSpanEnd(ntcVarArr[i21]), charSequenceArr[0].length()) - tL_messageEntityTextUrl.offset;
                    tL_messageEntityTextUrl.url = ntcVarArr[i21].getURL();
                    arrayList.add(tL_messageEntityTextUrl);
                    c7c c7cVar = ntcVarArr[i21].a;
                    if (c7cVar != null) {
                        int i22 = c7cVar.a;
                        int i23 = tL_messageEntityTextUrl.offset;
                        e(i22, i23, tL_messageEntityTextUrl.length + i23, arrayList);
                    }
                }
            }
            co[] coVarArr = (co[]) spanned.getSpans(0, charSequenceArr[0].length(), co.class);
            if (coVarArr != null && coVarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (co coVar : coVarArr) {
                    if (coVar != null) {
                        try {
                            TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
                            tL_messageEntityCustomEmoji.offset = spanned.getSpanStart(coVar);
                            tL_messageEntityCustomEmoji.length = Math.min(spanned.getSpanEnd(coVar), charSequenceArr[0].length()) - tL_messageEntityCustomEmoji.offset;
                            tL_messageEntityCustomEmoji.document_id = coVar.getDocumentId();
                            tL_messageEntityCustomEmoji.document = coVar.document;
                            arrayList.add(tL_messageEntityCustomEmoji);
                        } catch (Exception e) {
                            tk4.g(e, true);
                        }
                    }
                }
            }
            zo2[] zo2VarArr = (zo2[]) spanned.getSpans(0, charSequenceArr[0].length(), zo2.class);
            if (zo2VarArr != null && zo2VarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (zo2 zo2Var : zo2VarArr) {
                    if (zo2Var != null) {
                        try {
                            TLRPC.TL_messageEntityPre tL_messageEntityPre2 = new TLRPC.TL_messageEntityPre();
                            tL_messageEntityPre2.offset = spanned.getSpanStart(zo2Var);
                            tL_messageEntityPre2.length = Math.min(spanned.getSpanEnd(zo2Var), charSequenceArr[0].length()) - tL_messageEntityPre2.offset;
                            tL_messageEntityPre2.language = zo2Var.a;
                            arrayList.add(tL_messageEntityPre2);
                        } catch (Exception e3) {
                            tk4.g(e3, true);
                        }
                    }
                }
            }
            lj9[] lj9VarArr = (lj9[]) spanned.getSpans(0, charSequenceArr[0].length(), lj9.class);
            if (lj9VarArr != null && lj9VarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (lj9 lj9Var : lj9VarArr) {
                    if (lj9Var != null) {
                        try {
                            TLRPC.TL_messageEntityBlockquote tL_messageEntityBlockquote = new TLRPC.TL_messageEntityBlockquote();
                            tL_messageEntityBlockquote.offset = spanned.getSpanStart(lj9Var);
                            tL_messageEntityBlockquote.length = Math.min(spanned.getSpanEnd(lj9Var), charSequenceArr[0].length()) - tL_messageEntityBlockquote.offset;
                            tL_messageEntityBlockquote.collapsed = lj9Var.e;
                            arrayList.add(tL_messageEntityBlockquote);
                        } catch (Exception e4) {
                            tk4.g(e4, true);
                        }
                    }
                }
            }
            lx4[] lx4VarArr = (lx4[]) spanned.getSpans(0, charSequenceArr[0].length(), lx4.class);
            if (lx4VarArr != null && lx4VarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (lx4 lx4Var : lx4VarArr) {
                    if (lx4Var != null) {
                        try {
                            TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = new TLRPC.TL_messageEntityFormattedDate();
                            tL_messageEntityFormattedDate.offset = spanned.getSpanStart(lx4Var);
                            tL_messageEntityFormattedDate.length = Math.min(spanned.getSpanEnd(lx4Var), charSequenceArr[0].length()) - tL_messageEntityFormattedDate.offset;
                            TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate2 = lx4Var.b;
                            tL_messageEntityFormattedDate.relative = tL_messageEntityFormattedDate2.relative;
                            tL_messageEntityFormattedDate.short_time = tL_messageEntityFormattedDate2.short_time;
                            tL_messageEntityFormattedDate.long_time = tL_messageEntityFormattedDate2.long_time;
                            tL_messageEntityFormattedDate.long_date = tL_messageEntityFormattedDate2.long_date;
                            tL_messageEntityFormattedDate.short_date = tL_messageEntityFormattedDate2.short_date;
                            tL_messageEntityFormattedDate.day_of_week = tL_messageEntityFormattedDate2.day_of_week;
                            tL_messageEntityFormattedDate.date = tL_messageEntityFormattedDate2.date;
                            arrayList.add(tL_messageEntityFormattedDate);
                        } catch (Exception e5) {
                            tk4.g(e5, true);
                        }
                    }
                }
            }
            if (spanned instanceof Spannable) {
                Spannable spannable = (Spannable) spanned;
                cn.c(spannable, 1, false, false);
                URLSpan[] uRLSpanArr = (URLSpan[]) spannable.getSpans(0, charSequenceArr[0].length(), URLSpan.class);
                if (uRLSpanArr != null && uRLSpanArr.length > 0) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    for (int i24 = 0; i24 < uRLSpanArr.length; i24++) {
                        URLSpan uRLSpan = uRLSpanArr[i24];
                        if (!(uRLSpan instanceof ntc) && !(uRLSpan instanceof otc) && !(uRLSpan instanceof lx4)) {
                            TLRPC.TL_messageEntityUrl tL_messageEntityUrl = new TLRPC.TL_messageEntityUrl();
                            tL_messageEntityUrl.offset = spanned.getSpanStart(uRLSpanArr[i24]);
                            tL_messageEntityUrl.length = Math.min(spanned.getSpanEnd(uRLSpanArr[i24]), charSequenceArr[0].length()) - tL_messageEntityUrl.offset;
                            tL_messageEntityUrl.url = uRLSpanArr[i24].getURL();
                            arrayList.add(tL_messageEntityUrl);
                            spannable.removeSpan(uRLSpanArr[i24]);
                        }
                    }
                }
            }
        }
        CharSequence charSequence7 = charSequenceArr[0];
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        if (charSequence7 != null && charSequence7.length() >= 48) {
            Matcher matcher = k2.matcher(charSequence7);
            while (matcher.find()) {
                int start = matcher.start();
                int end = matcher.end();
                int i25 = 0;
                while (true) {
                    if (i25 < arrayList.size()) {
                        TLRPC.MessageEntity messageEntity2 = (TLRPC.MessageEntity) arrayList.get(i25);
                        int i26 = messageEntity2.offset;
                        if (!cn.D1(start, end, i26, messageEntity2.length + i26) || (!(messageEntity2 instanceof TLRPC.TL_messageEntityPre) && !(messageEntity2 instanceof TLRPC.TL_messageEntityCode) && !(messageEntity2 instanceof TLRPC.TL_messageEntityUrl) && !(messageEntity2 instanceof TLRPC.TL_messageEntityTonAddress) && !(messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl))) {
                            i25++;
                        }
                    } else {
                        try {
                            z3 = WalletEngine2.isValidAddress(matcher.group());
                        } catch (Throwable th) {
                            tk4.g(th, true);
                            z3 = false;
                        }
                        if (z3) {
                            TLRPC.TL_messageEntityTonAddress tL_messageEntityTonAddress = new TLRPC.TL_messageEntityTonAddress();
                            tL_messageEntityTonAddress.offset = start;
                            tL_messageEntityTonAddress.length = end - start;
                            arrayList.add(tL_messageEntityTonAddress);
                        }
                    }
                }
            }
        }
        if (z2) {
            charSequence7 = m1(m1(m1(charSequence7, X1, arrayList, new wo6((byte) 13)), Y1, arrayList, new wo6((byte) 14)), Z1, arrayList, new wo6((byte) 15));
            if (z) {
                charSequence7 = m1(charSequence7, a2, arrayList, new wo6((byte) 16));
            }
        }
        while (charSequence7.length() > 0 && (charSequence7.charAt(0) == '\n' || charSequence7.charAt(0) == ' ')) {
            int i27 = 1;
            charSequence7 = charSequence7.subSequence(1, charSequence7.length());
            int i28 = 0;
            while (i28 < arrayList.size()) {
                TLRPC.MessageEntity messageEntity3 = (TLRPC.MessageEntity) arrayList.get(i28);
                int i29 = messageEntity3.offset;
                if (i29 == 0) {
                    messageEntity3.length -= i27;
                }
                messageEntity3.offset = Math.max(0, i29 - 1);
                i28++;
                i27 = 1;
            }
        }
        while (charSequence7.length() > 0 && (charSequence7.charAt(charSequence7.length() - 1) == '\n' || charSequence7.charAt(charSequence7.length() - 1) == ' ')) {
            charSequence7 = charSequence7.subSequence(0, charSequence7.length() - 1);
            for (int i30 = 0; i30 < arrayList.size(); i30++) {
                TLRPC.MessageEntity messageEntity4 = (TLRPC.MessageEntity) arrayList.get(i30);
                if (messageEntity4.offset + messageEntity4.length > charSequence7.length()) {
                    messageEntity4.length--;
                }
            }
        }
        charSequenceArr[0] = charSequence7;
        return arrayList;
    }

    public final void Z0(boolean r8, boolean r9, boolean r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x57.Z0(boolean, boolean, boolean, int):void");
    }

    public final void Z1(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
            getMessagesStorage().a.b(new s27(this, tL_messages_stickerSet, (byte) 4));
            if (!this.N0) {
                this.N0 = true;
                getMessagesStorage().a.b(new w27(this, (byte) 4));
            }
        }
    }

    public final long a0() {
        long j = 0;
        int i = 0;
        while (true) {
            ArrayList[] arrayListArr = this.w0;
            if (i < arrayListArr[0].size()) {
                TLRPC.StickerSet stickerSet = ((TLRPC.StickerSetCovered) arrayListArr[0].get(i)).set;
                if (!stickerSet.archived) {
                    j = s(j, stickerSet.id);
                }
                i++;
            } else {
                return j;
            }
        }
    }

    public final void a1(java.util.ArrayList r21, long r22, int r24, long r25, java.lang.Runnable r27, int r28, defpackage.qdc r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x57.a1(java.util.ArrayList, long, int, long, java.lang.Runnable, int, qdc):void");
    }

    public final boolean a2() {
        boolean[] zArr = this.b1;
        if ((!zArr[0] || this.R0 != 0 || !zArr[1]) && !this.k1 && !this.l1) {
            return false;
        }
        return true;
    }

    public final void b(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        int i;
        long j = tL_messages_stickerSet.set.id;
        mv6 mv6Var = this.M;
        if (mv6Var.h(j) < 0) {
            String str = tL_messages_stickerSet.set.short_name;
            ConcurrentHashMap concurrentHashMap = this.R;
            if (!concurrentHashMap.containsKey(str)) {
                TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                if (stickerSet.masks) {
                    i = 1;
                } else if (stickerSet.emojis) {
                    i = 5;
                } else {
                    i = 0;
                }
                ArrayList[] arrayListArr = this.K;
                arrayListArr[i].add(0, tL_messages_stickerSet);
                mv6Var.k(tL_messages_stickerSet.set.id, tL_messages_stickerSet);
                this.N.k(tL_messages_stickerSet.set.id, tL_messages_stickerSet);
                concurrentHashMap.put(tL_messages_stickerSet.set.short_name, tL_messages_stickerSet);
                mv6 mv6Var2 = new mv6();
                for (int i3 = 0; i3 < tL_messages_stickerSet.documents.size(); i3++) {
                    TLRPC.Document document = tL_messages_stickerSet.documents.get(i3);
                    mv6Var2.k(document.id, document);
                }
                for (int i4 = 0; i4 < tL_messages_stickerSet.packs.size(); i4++) {
                    TLRPC.TL_stickerPack tL_stickerPack = tL_messages_stickerSet.packs.get(i4);
                    String replace = tL_stickerPack.emoticon.replace("️", "");
                    tL_stickerPack.emoticon = replace;
                    ArrayList arrayList = (ArrayList) this.h0.get(replace);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        this.h0.put(tL_stickerPack.emoticon, arrayList);
                    }
                    for (int i5 = 0; i5 < tL_stickerPack.documents.size(); i5++) {
                        Long l = tL_stickerPack.documents.get(i5);
                        if (this.g0.h(l.longValue()) < 0) {
                            this.g0.k(l.longValue(), tL_stickerPack.emoticon);
                        }
                        TLRPC.Document document2 = (TLRPC.Document) mv6Var2.f(l.longValue());
                        if (document2 != null) {
                            arrayList.add(document2);
                        }
                    }
                }
                this.b0[i] = t(arrayListArr[i]);
                getNotificationCenter().k(j38.z0, Integer.valueOf(i), Boolean.TRUE);
                d1(i, false, true);
            }
        }
    }

    public final TLRPC.TL_messages_stickerSet b0(TLRPC.StickerSet stickerSet) {
        TLRPC.StickerSet stickerSet2;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.M.f(stickerSet.id);
        if (tL_messages_stickerSet == null) {
            tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.Q.f(stickerSet.id);
            if (tL_messages_stickerSet != null && (stickerSet2 = tL_messages_stickerSet.set) != null) {
                if (stickerSet2.hash != stickerSet.hash) {
                    P0(stickerSet, false);
                }
                return tL_messages_stickerSet;
            }
            P0(stickerSet, true);
        }
        return tL_messages_stickerSet;
    }

    public final void b1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x57.b1():void");
    }

    public final void b2(java.lang.String r37, final long r38, final long r40, final int r42, final int r43, final long r44, boolean r46, final org.telegram.tgnet.TLRPC.User r47, final org.telegram.tgnet.TLRPC.Chat r48, final boolean r49, final defpackage.pm9 r50) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x57.b2(java.lang.String, long, long, int, int, long, boolean, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, boolean, pm9):void");
    }

    public final void c(TLRPC.Document document, int i, boolean z) {
        if (document == null) {
            return;
        }
        int i3 = 0;
        while (true) {
            int size = this.m0.size();
            ArrayList arrayList = this.m0;
            if (i3 < size) {
                TLRPC.Document document2 = (TLRPC.Document) arrayList.get(i3);
                if (document2.id == document.id) {
                    this.m0.remove(i3);
                    this.m0.add(0, document2);
                    break;
                }
                i3++;
            } else {
                arrayList.add(0, document);
                break;
            }
        }
        if ((this.m0.size() > getMessagesController().r4.i1.f() && !hwc.h(this.currentAccount).p()) || this.m0.size() > getMessagesController().r4.j1.f()) {
            getMessagesStorage().a.b(new z27(this, (TLRPC.Document) rl4.n(1, this.m0), (byte) 1));
            if (z) {
                cn.g3(new j57(document, (byte) 1));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(document);
        B1(0, arrayList2, true, i, false);
    }

    public final void c1(boolean z) {
        if (!this.N1) {
            if (!this.O1 || z) {
                SharedPreferences l = ds1.l(new StringBuilder("saved_reactions_"), this.currentAccount, a.b, 0);
                this.K1.clear();
                this.K1.addAll(X0(l));
                this.N1 = true;
                this.O1 = true;
                TLMethod_messages_getDefaultTagReactions tLMethod_messages_getDefaultTagReactions = new TLMethod_messages_getDefaultTagReactions();
                tLMethod_messages_getDefaultTagReactions.hash = l.getLong("hash", 0L);
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_getDefaultTagReactions, new v27(this, l, (byte) 0));
            }
        }
    }

    public final void c2(boolean z, String str, kyc kycVar) {
        TLMethod_messages_searchStickerSets tLMethod_messages_searchStickerSets;
        if (z) {
            TLMethod_messages_searchEmojiStickerSets tLMethod_messages_searchEmojiStickerSets = new TLMethod_messages_searchEmojiStickerSets();
            tLMethod_messages_searchEmojiStickerSets.q = str;
            tLMethod_messages_searchStickerSets = tLMethod_messages_searchEmojiStickerSets;
        } else {
            TLMethod_messages_searchStickerSets tLMethod_messages_searchStickerSets2 = new TLMethod_messages_searchStickerSets();
            tLMethod_messages_searchStickerSets2.q = str;
            tLMethod_messages_searchStickerSets = tLMethod_messages_searchStickerSets2;
        }
        getConnectionsManager().sendRequestTyped(tLMethod_messages_searchStickerSets, new oc((byte) 0), new h55(kycVar, (byte) 1));
    }

    public final void d(int i, Object obj, TLRPC.Document document, int i3, boolean z) {
        ArrayList[] arrayListArr;
        int i4;
        TLRPC.Document document2;
        boolean z2;
        int i5;
        if (i != 3) {
            if (fi7.F4(document) || fi7.U2(document, true)) {
                int i6 = 0;
                while (true) {
                    arrayListArr = this.j0;
                    if (i6 < arrayListArr[i].size()) {
                        TLRPC.Document document3 = (TLRPC.Document) arrayListArr[i].get(i6);
                        if (document3.id == document.id) {
                            arrayListArr[i].remove(i6);
                            if (!z) {
                                arrayListArr[i].add(0, document3);
                            }
                        } else {
                            i6++;
                        }
                    } else if (!z) {
                        arrayListArr[i].add(0, document);
                    }
                }
                int i7 = j38.Y4;
                if (i == 2) {
                    if (z) {
                        j38.e().k(i7, 0, document, 4);
                    } else {
                        if (arrayListArr[i].size() > getMessagesController().c3) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        j38 e = j38.e();
                        if (z2) {
                            i5 = 6;
                        } else {
                            i5 = 5;
                        }
                        e.k(i7, 0, document, Integer.valueOf(i5));
                    }
                    TLMethod_messages_faveSticker tLMethod_messages_faveSticker = new TLMethod_messages_faveSticker();
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    tLMethod_messages_faveSticker.id = tL_inputDocument;
                    tL_inputDocument.id = document.id;
                    tL_inputDocument.access_hash = document.access_hash;
                    byte[] bArr = document.file_reference;
                    tL_inputDocument.file_reference = bArr;
                    if (bArr == null) {
                        tL_inputDocument.file_reference = new byte[0];
                    }
                    tLMethod_messages_faveSticker.unfave = z;
                    getConnectionsManager().sendRequest(tLMethod_messages_faveSticker, new zi5(this, obj, tLMethod_messages_faveSticker, (byte) 14));
                    i4 = getMessagesController().c3;
                } else {
                    if (i == 0 && z) {
                        j38.e().k(i7, 0, document, 3);
                        TLMethod_messages_saveRecentSticker tLMethod_messages_saveRecentSticker = new TLMethod_messages_saveRecentSticker();
                        TLRPC.TL_inputDocument tL_inputDocument2 = new TLRPC.TL_inputDocument();
                        tLMethod_messages_saveRecentSticker.id = tL_inputDocument2;
                        tL_inputDocument2.id = document.id;
                        tL_inputDocument2.access_hash = document.access_hash;
                        byte[] bArr2 = document.file_reference;
                        tL_inputDocument2.file_reference = bArr2;
                        if (bArr2 == null) {
                            tL_inputDocument2.file_reference = new byte[0];
                        }
                        tLMethod_messages_saveRecentSticker.unsave = true;
                        getConnectionsManager().sendRequest(tLMethod_messages_saveRecentSticker, new zi5(this, obj, tLMethod_messages_saveRecentSticker, (byte) 15));
                    }
                    i4 = getMessagesController().b3;
                }
                if (arrayListArr[i].size() > i4 || z) {
                    if (z) {
                        document2 = document;
                    } else {
                        document2 = (TLRPC.Document) rl4.n(1, arrayListArr[i]);
                    }
                    getMessagesStorage().a.b(new jk4(this, i, document2, (byte) 6));
                }
                if (!z) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(document);
                    B1(i, arrayList, false, i3, false);
                }
                if (i == 2 || (i == 0 && z)) {
                    getNotificationCenter().k(j38.Z0, Boolean.FALSE, Integer.valueOf(i));
                }
            }
        }
    }

    public final void d1(int i, boolean z, boolean z2) {
        e1(i, z, z2, false, null);
    }

    public final v57 d2(boolean z, String str, String str2, kyc kycVar, boolean z2) {
        v57 v57Var = new v57(str, str2, z);
        w57 w57Var = (w57) this.W1.get(v57Var);
        if (w57Var == null || (w57Var.b != null && z2)) {
            HashMap hashMap = this.V1;
            if (!hashMap.containsKey(v57Var)) {
                hashMap.put(v57Var, 0);
                e0(this.currentAccount).X(new String[]{str}, str2, true, new ov(this, v57Var, w57Var, kycVar, (byte) 15), false);
                return v57Var;
            }
        }
        if (w57Var != null) {
            kycVar.a(w57Var.a);
            return v57Var;
        }
        kycVar.a(new ArrayList());
        return v57Var;
    }

    public final void e1(int i, boolean z, boolean z2, boolean z3, kyc kycVar) {
        TLMethod_messages_getMaskStickers tLMethod_messages_getMaskStickers;
        boolean[] zArr = this.Z;
        if (zArr[i]) {
            if (z3) {
                this.Y[i] = new mv1(this, i, z2, kycVar);
                return;
            } else if (kycVar != null) {
                kycVar.a(null);
                return;
            } else {
                return;
            }
        }
        char c = 1;
        ArrayList[] arrayListArr = this.w0;
        if (i == 3) {
            if (arrayListArr[0].isEmpty() || !getMessagesController().r3) {
                if (kycVar != null) {
                    kycVar.a(null);
                    return;
                }
                return;
            }
        } else if (i == 6) {
            if (arrayListArr[1].isEmpty() || !getMessagesController().r3) {
                if (kycVar != null) {
                    kycVar.a(null);
                    return;
                }
                return;
            }
        } else if (i != 4) {
            G0(i, z);
        }
        zArr[i] = true;
        if (z) {
            getMessagesStorage().a.b(new xf5(this, i, kycVar, (byte) 8));
        } else if (i != 3 && i != 6) {
            if (i == 4) {
                TLMethod_messages_getStickerSet tLMethod_messages_getStickerSet = new TLMethod_messages_getStickerSet();
                tLMethod_messages_getStickerSet.stickerset = new TLRPC.TL_inputStickerSetAnimatedEmoji();
                getConnectionsManager().sendRequest(tLMethod_messages_getStickerSet, new ap7(this, i, kycVar, (byte) 9));
                return;
            }
            long[] jArr = this.b0;
            long j = 0;
            if (i == 0) {
                TLMethod_messages_getAllStickers tLMethod_messages_getAllStickers = new TLMethod_messages_getAllStickers();
                if (!z2) {
                    j = jArr[i];
                }
                tLMethod_messages_getAllStickers.hash = j;
                tLMethod_messages_getMaskStickers = tLMethod_messages_getAllStickers;
            } else if (i == 5) {
                TLMethod_messages_getEmojiStickers tLMethod_messages_getEmojiStickers = new TLMethod_messages_getEmojiStickers();
                if (!z2) {
                    j = jArr[i];
                }
                tLMethod_messages_getEmojiStickers.hash = j;
                tLMethod_messages_getMaskStickers = tLMethod_messages_getEmojiStickers;
            } else {
                TLMethod_messages_getMaskStickers tLMethod_messages_getMaskStickers2 = new TLMethod_messages_getMaskStickers();
                if (!z2) {
                    j = jArr[i];
                }
                tLMethod_messages_getMaskStickers2.hash = j;
                tLMethod_messages_getMaskStickers = tLMethod_messages_getMaskStickers2;
            }
            getConnectionsManager().sendRequest(tLMethod_messages_getMaskStickers, new bi(this, i, kycVar, j, (byte) 3));
        } else {
            if (i != 6) {
                c = 0;
            }
            TLRPC.TL_messages_allStickers tL_messages_allStickers = new TLRPC.TL_messages_allStickers();
            tL_messages_allStickers.hash2 = this.t0[c];
            int size = arrayListArr[c].size();
            for (int i3 = 0; i3 < size; i3++) {
                tL_messages_allStickers.sets.add(((TLRPC.StickerSetCovered) arrayListArr[c].get(i3)).set);
            }
            u1(i, tL_messages_allStickers, new iq0(kycVar, (byte) 6));
        }
    }

    public final void e2(String str) {
        pq7.v1(this.currentAccount).e4.edit().putString("reaction_on_double_tap", str).apply();
        this.s = str;
    }

    public final int f0() {
        int i = 1;
        if (this.i1 >= this.c1.size() - 1) {
            boolean[] zArr = this.b1;
            if (zArr[0] && zArr[1]) {
                i = 0;
            }
        }
        if (this.i1 > 0) {
            return i | 2;
        }
        return i;
    }

    public final void f1(String str, boolean z, boolean z2) {
        HashSet hashSet = this.W;
        if (!hashSet.contains(str)) {
            if (!z || this.U.get(str) == null) {
                hashSet.add(str);
                if (z2) {
                    getMessagesStorage().a.b(new c37(this, str, z, (byte) 1));
                    return;
                }
                TLMethod_messages_getStickerSet tLMethod_messages_getStickerSet = new TLMethod_messages_getStickerSet();
                if (Objects.equals(getUserConfig().f0, str)) {
                    tLMethod_messages_getStickerSet.stickerset = new TLRPC.TL_inputStickerSetPremiumGifts();
                } else if (z) {
                    TLRPC.TL_inputStickerSetDice tL_inputStickerSetDice = new TLRPC.TL_inputStickerSetDice();
                    tL_inputStickerSetDice.emoticon = str;
                    tLMethod_messages_getStickerSet.stickerset = tL_inputStickerSetDice;
                } else {
                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                    tL_inputStickerSetShortName.short_name = str;
                    tLMethod_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                }
                getConnectionsManager().sendRequest(tLMethod_messages_getStickerSet, new cm1(this, str, z, (byte) 6));
            }
        }
    }

    public final void f2(float f, float f3, long j, long j3) {
        s57 V = V(j, j3);
        if (V != null) {
            if (Math.abs(V.d - f) >= 0.001f || Math.abs(V.e - f3) >= 0.001f) {
                V.d = f;
                V.e = f3;
                Context context = a.b;
                SharedPreferences.Editor edit = context.getSharedPreferences("2voicedrafts_" + this.currentAccount, 0).edit();
                edit.putString(Objects.hash(Long.valueOf(j), Long.valueOf(j3)) + "", V.toString()).apply();
            }
        }
    }

    public final void g0(final int i, final int i3, final long j, final long j3, boolean z) {
        if (!z && !km3.B(j)) {
            TLMethod_messages_getSearchCounters tLMethod_messages_getSearchCounters = new TLMethod_messages_getSearchCounters();
            if (i == 0) {
                tLMethod_messages_getSearchCounters.filters.add(new TLRPC.TL_inputMessagesFilterPhotoVideo());
            } else if (i == 1) {
                tLMethod_messages_getSearchCounters.filters.add(new TLRPC.TL_inputMessagesFilterDocument());
            } else if (i == 2) {
                tLMethod_messages_getSearchCounters.filters.add(new TLRPC.TL_inputMessagesFilterRoundVoice());
            } else if (i == 3) {
                tLMethod_messages_getSearchCounters.filters.add(new TLRPC.TL_inputMessagesFilterUrl());
            } else if (i == 4) {
                tLMethod_messages_getSearchCounters.filters.add(new TLRPC.TL_inputMessagesFilterMusic());
            } else if (i == 5) {
                tLMethod_messages_getSearchCounters.filters.add(new TLRPC.TL_inputMessagesFilterGif());
            } else if (i == 8) {
                tLMethod_messages_getSearchCounters.filters.add(new TLRPC.TL_inputMessagesFilterPoll());
            }
            if (j3 != 0) {
                if (j == getUserConfig().e()) {
                    tLMethod_messages_getSearchCounters.saved_peer_id = getMessagesController().m1(j3);
                    tLMethod_messages_getSearchCounters.flags |= 4;
                } else {
                    tLMethod_messages_getSearchCounters.top_msg_id = (int) j3;
                    tLMethod_messages_getSearchCounters.flags |= 1;
                }
            }
            tLMethod_messages_getSearchCounters.peer = getMessagesController().m1(j);
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_messages_getSearchCounters, new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    if (tLObject instanceof Vector) {
                        Vector vector = (Vector) tLObject;
                        if (!vector.objects.isEmpty()) {
                            cn.g3(new q37(x57.this, j, false, ((TLRPC.TL_messages_searchCounter) vector.objects.get(0)).count, i, 0, j3, i3));
                        }
                    }
                }
            }), i3);
            return;
        }
        getMessagesStorage().a.b(new Runnable() {
            @Override
            public final void run() {
                boolean z2;
                SQLiteCursor queryFinalized;
                int i4;
                int i5;
                long j4;
                x57 x57Var;
                int i6 = i3;
                long j5 = j3;
                int i7 = (j5 > 0L ? 1 : (j5 == 0L ? 0 : -1));
                x57 x57Var2 = x57.this;
                long j6 = j;
                byte b = i;
                try {
                    if (i7 != 0) {
                        SQLiteDatabase sQLiteDatabase = x57Var2.getMessagesStorage().b;
                        Locale locale = Locale.US;
                        queryFinalized = sQLiteDatabase.queryFinalized("SELECT count, old FROM media_counts_topics WHERE uid = " + j6 + " AND topic_id = " + j5 + " AND type = " + ((int) b) + " LIMIT 1", new Object[0]);
                    } else {
                        SQLiteDatabase sQLiteDatabase2 = x57Var2.getMessagesStorage().b;
                        Locale locale2 = Locale.US;
                        queryFinalized = sQLiteDatabase2.queryFinalized("SELECT count, old FROM media_counts_v2 WHERE uid = " + j6 + " AND type = " + ((int) b) + " LIMIT 1", new Object[0]);
                    }
                    if (queryFinalized.next()) {
                        i4 = queryFinalized.intValue(0);
                        i5 = queryFinalized.intValue(1);
                    } else {
                        i4 = -1;
                        i5 = 0;
                    }
                    queryFinalized.dispose();
                    if (i4 == -1 && km3.B(j6)) {
                        SQLiteCursor queryFinalized2 = x57Var2.getMessagesStorage().b.queryFinalized("SELECT COUNT(mid) FROM media_v4 WHERE uid = " + j6 + " AND type = " + ((int) b) + " LIMIT 1", new Object[0]);
                        if (queryFinalized2.next()) {
                            i4 = queryFinalized2.intValue(0);
                        }
                        int i8 = i4;
                        queryFinalized2.dispose();
                        if (i8 != -1) {
                            j4 = j5;
                            x57Var2.M1(b, i8, j6, j4);
                            x57Var = x57Var2;
                        } else {
                            j4 = j5;
                            x57Var = x57Var2;
                        }
                        i4 = i8;
                    } else {
                        j4 = j5;
                        x57Var = x57Var2;
                    }
                    z2 = true;
                } catch (Exception e) {
                    e = e;
                    z2 = true;
                }
                try {
                    cn.g3(new q37(x57Var, j6, true, i4, b, i5, j4, i6));
                } catch (Exception e3) {
                    e = e3;
                    tk4.g(e, z2);
                }
            }
        });
    }

    public final void g1(boolean z, boolean z2) {
        int i;
        ArrayList[] arrayListArr = this.y0;
        if (!arrayListArr[z ? 1 : 0].isEmpty()) {
            arrayListArr[z ? 1 : 0].clear();
            ArrayList[] arrayListArr2 = this.w0;
            long r = r(arrayListArr2[z ? 1 : 0], z);
            long[] jArr = this.t0;
            jArr[z ? 1 : 0] = r;
            j38 notificationCenter = getNotificationCenter();
            if (z) {
                i = j38.C0;
            } else {
                i = j38.B0;
            }
            notificationCenter.k(i, new Object[0]);
            L1(z, arrayListArr2[z ? 1 : 0], arrayListArr[z ? 1 : 0], this.u0[z ? 1 : 0], jArr[z ? 1 : 0], this.v0);
            if (z2) {
                getConnectionsManager().sendRequest(new TLMethod_messages_readFeaturedStickers(), new lj2((byte) 0));
            }
        }
    }

    public final void g2(yg0 yg0Var, String str, String str2, String str3) {
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        tL_inputStickerSetShortName.short_name = str;
        e0(this.currentAccount).n0(tL_inputStickerSetShortName, 0, false, false, new se(str2, yg0Var, str3, (byte) 28));
    }

    public final void h0(long j, int i, long j3) {
        getMessagesStorage().a.b(new e60(this, j3, j, i, (byte) 3));
    }

    public final void h1(long j) {
        if (this.y0[0].contains(Long.valueOf(j))) {
            ArrayList[] arrayListArr = this.z0;
            if (!arrayListArr[0].contains(Long.valueOf(j))) {
                arrayListArr[0].add(Long.valueOf(j));
                TLMethod_messages_readFeaturedStickers tLMethod_messages_readFeaturedStickers = new TLMethod_messages_readFeaturedStickers();
                tLMethod_messages_readFeaturedStickers.id.add(Long.valueOf(j));
                getConnectionsManager().sendRequest(tLMethod_messages_readFeaturedStickers, new lj2((byte) 0));
                cn.h3(new u37(this, j, (byte) 1), 1000L);
            }
        }
    }

    public final void i1(long j, boolean z) {
        this.P.remove(Long.valueOf(j));
        ArrayList arrayList = this.O;
        if (z && !arrayList.contains(Long.valueOf(j))) {
            arrayList.add(Long.valueOf(j));
        }
        if (!z) {
            arrayList.remove(Long.valueOf(j));
        }
    }

    public final void i2(long j, long j3, boolean z) {
        s57 V = V(j, j3);
        if (V != null && V.c != z) {
            V.c = z;
            Context context = a.b;
            SharedPreferences.Editor edit = context.getSharedPreferences("2voicedrafts_" + this.currentAccount, 0).edit();
            edit.putString(Objects.hash(Long.valueOf(j), Long.valueOf(j3)) + "", V.toString()).apply();
        }
    }

    public final Integer j0(boolean z) {
        TLRPC.TL_help_premiumPromo tL_help_premiumPromo;
        ArrayList<TLRPC.TL_premiumSubscriptionOption> arrayList;
        double d;
        int i;
        double d3;
        b69 b69Var;
        a69 a69Var;
        a69 a69Var2;
        double d4;
        int i3;
        b69 b69Var2;
        a69 a69Var3;
        if ((z && (!yk0.h().j() || yk0.h().e == null)) || (tL_help_premiumPromo = this.H) == null) {
            return null;
        }
        ArrayList<TLRPC.TL_premiumSubscriptionOption> arrayList2 = tL_help_premiumPromo.period_options;
        int size = arrayList2.size();
        int i4 = 0;
        double d5 = 0.0d;
        boolean z2 = false;
        int i5 = 0;
        while (i5 < size) {
            TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption = arrayList2.get(i5);
            i5++;
            TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption2 = tL_premiumSubscriptionOption;
            if (z) {
                if (tL_premiumSubscriptionOption2.current) {
                    a69Var2 = null;
                    if (Objects.equals(tL_premiumSubscriptionOption2.transaction.replaceAll("^(.*?)(?:\\.\\.\\d*|)$", "$1"), yk0.h().e)) {
                        if (g41.b() && (b69Var2 = yk0.l) != null) {
                            ArrayList arrayList3 = b69Var2.h;
                            int size2 = arrayList3.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 < size2) {
                                    Object obj = arrayList3.get(i6);
                                    i6++;
                                    a69Var3 = (a69) obj;
                                    String str = ((z59) ((ArrayList) a69Var3.b.b).get(0)).d;
                                    int i7 = tL_premiumSubscriptionOption2.months;
                                    if (i7 == 12) {
                                        if (str.equals("P1Y")) {
                                            break;
                                        }
                                    } else {
                                        Locale locale = Locale.ROOT;
                                        if (str.equals("P" + i7 + "M")) {
                                            break;
                                        }
                                    }
                                } else {
                                    a69Var3 = a69Var2;
                                    break;
                                }
                            }
                            if (a69Var3 == null) {
                                d4 = tL_premiumSubscriptionOption2.amount;
                                i3 = tL_premiumSubscriptionOption2.months;
                            } else {
                                d4 = ((z59) ((ArrayList) a69Var3.b.b).get(0)).b;
                                i3 = tL_premiumSubscriptionOption2.months;
                            }
                        } else {
                            d4 = tL_premiumSubscriptionOption2.amount;
                            i3 = tL_premiumSubscriptionOption2.months;
                        }
                        d5 = d4 / i3;
                        z2 = true;
                    }
                }
            } else {
                a69Var2 = null;
                if (tL_premiumSubscriptionOption2.months == 1) {
                    if (g41.b()) {
                    }
                    d4 = tL_premiumSubscriptionOption2.amount;
                    i3 = tL_premiumSubscriptionOption2.months;
                    d5 = d4 / i3;
                    z2 = true;
                }
            }
        }
        ArrayList<TLRPC.TL_premiumSubscriptionOption> arrayList4 = this.H.period_options;
        int size3 = arrayList4.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size3) {
            TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption3 = arrayList4.get(i9);
            i9++;
            TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption4 = tL_premiumSubscriptionOption3;
            if (z2 && tL_premiumSubscriptionOption4.months == 12) {
                if (!g41.b() && (b69Var = yk0.l) != null) {
                    ArrayList arrayList5 = b69Var.h;
                    int size4 = arrayList5.size();
                    int i10 = i4;
                    while (true) {
                        if (i10 < size4) {
                            Object obj2 = arrayList5.get(i10);
                            i10++;
                            a69Var = (a69) obj2;
                            String str2 = ((z59) ((ArrayList) a69Var.b.b).get(i4)).d;
                            int i11 = tL_premiumSubscriptionOption4.months;
                            arrayList = arrayList4;
                            if (i11 == 12) {
                                if (str2.equals("P1Y")) {
                                    break;
                                }
                                arrayList4 = arrayList;
                                i4 = 0;
                            } else {
                                Locale locale2 = Locale.ROOT;
                                if (str2.equals("P" + i11 + "M")) {
                                    break;
                                }
                                arrayList4 = arrayList;
                                i4 = 0;
                            }
                        } else {
                            arrayList = arrayList4;
                            a69Var = null;
                            break;
                        }
                    }
                    if (a69Var == null) {
                        d3 = tL_premiumSubscriptionOption4.amount / tL_premiumSubscriptionOption4.months;
                        i4 = 0;
                        i8 = (int) ((1.0d - (d3 / d5)) * 100.0d);
                    } else {
                        i4 = 0;
                        d = ((z59) ((ArrayList) a69Var.b.b).get(0)).b;
                        i = tL_premiumSubscriptionOption4.months;
                    }
                } else {
                    arrayList = arrayList4;
                    d = tL_premiumSubscriptionOption4.amount;
                    i = tL_premiumSubscriptionOption4.months;
                }
                d3 = d / i;
                i8 = (int) ((1.0d - (d3 / d5)) * 100.0d);
            } else {
                arrayList = arrayList4;
            }
            arrayList4 = arrayList;
        }
        if (!z2 || i8 <= 0) {
            return null;
        }
        return Integer.valueOf(i8);
    }

    public final void j1(long j, boolean z) {
        this.O.remove(Long.valueOf(j));
        ArrayList arrayList = this.P;
        if (z && !arrayList.contains(Long.valueOf(j))) {
            arrayList.add(Long.valueOf(j));
        }
        if (!z) {
            arrayList.remove(Long.valueOf(j));
        }
    }

    public final void j2(Context context, TLObject tLObject, int i, e eVar, boolean z, boolean z2) {
        k2(context, tLObject, null, i, eVar, null, z, z2, null, true);
    }

    public final ArrayList k0(int i, boolean z) {
        ArrayList[] arrayListArr = this.j0;
        ArrayList arrayList = arrayListArr[i];
        if (i == 7) {
            return new ArrayList(arrayListArr[i]);
        }
        ArrayList arrayList2 = new ArrayList(arrayList.subList(0, Math.min(arrayList.size(), 20)));
        if (z && !arrayList2.isEmpty()) {
            arrayList2.add(0, new TLRPC.TL_documentEmpty());
        }
        return arrayList2;
    }

    public final void k1(long j, boolean z, boolean z2) {
        int i;
        if (z) {
            i = 5;
        } else if (z2) {
            i = 1;
        } else {
            i = 0;
        }
        ArrayList u0 = u0(i);
        if (u0 != null) {
            for (int i3 = 0; i3 < u0.size(); i3++) {
                if (((TLRPC.TL_messages_stickerSet) u0.get(i3)).set.id == j) {
                    u0.remove(i3);
                    u0.add(0, (TLRPC.TL_messages_stickerSet) u0.get(i3));
                    getNotificationCenter().k(j38.z0, Integer.valueOf(i), Boolean.FALSE);
                    return;
                }
            }
        }
    }

    public final void k2(final android.content.Context r22, final org.telegram.tgnet.TLObject r23, final org.telegram.tgnet.TLRPC.Document r24, final int r25, final org.telegram.ui.ActionBar.e r26, final android.widget.FrameLayout r27, final boolean r28, boolean r29, final java.lang.Runnable r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x57.k2(android.content.Context, org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$Document, int, org.telegram.ui.ActionBar.e, android.widget.FrameLayout, boolean, boolean, java.lang.Runnable, boolean):void");
    }

    public final SharedPreferences l() {
        if (this.v1 == null) {
            SharedPreferences l = ds1.l(new StringBuilder("ai_chat_styles"), this.currentAccount, a.b, 0);
            this.v1 = l;
            for (Map.Entry<String, ?> entry : l.getAll().entrySet()) {
                try {
                    SerializedData serializedData = new SerializedData(Utilities.v((String) entry.getValue()));
                    TL_aicompose.inputAiComposeStyle TLdeserialize = TL_aicompose.inputAiComposeStyle.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                    serializedData.cleanup();
                    if (TLdeserialize != null) {
                        this.u1.k(Utilities.A(entry.getKey()).longValue(), TLdeserialize);
                    }
                } catch (Exception e) {
                    tk4.g(e, true);
                }
            }
        }
        return this.v1;
    }

    public final int l0() {
        ArrayList arrayList = this.d1;
        boolean isEmpty = arrayList.isEmpty();
        int[] iArr = this.a1;
        if (isEmpty) {
            return Math.max(Math.max(iArr[0] + iArr[1], this.Z0), arrayList.size());
        }
        return Math.max(iArr[0] + iArr[1], arrayList.size());
    }

    public final void l1(String str, TLRPC.Document document, boolean z) {
        this.d0.remove(str);
        j4a j4aVar = this.D0;
        ArrayList arrayList = j4aVar.e;
        boolean z2 = true;
        if (z) {
            int i = 0;
            while (true) {
                if (i < arrayList.size()) {
                    if (((i4a) arrayList.get(i)).d && str.equals(((i4a) arrayList.get(i)).b)) {
                        arrayList.remove(i);
                        break;
                    }
                    i++;
                } else {
                    z2 = false;
                    break;
                }
            }
        } else {
            int i3 = 0;
            while (true) {
                if (i3 < arrayList.size()) {
                    if (((i4a) arrayList.get(i3)).d && str.equals(((i4a) arrayList.get(i3)).b)) {
                        ((i4a) arrayList.get(i3)).d = false;
                        ((i4a) arrayList.get(i3)).a = document;
                        break;
                    }
                    i3++;
                } else {
                    z2 = false;
                    break;
                }
            }
            if (z2) {
                j4aVar.h();
            }
        }
        if (z2) {
            j38.f(j4aVar.c).k(j38.n5, new Object[0]);
        }
    }

    public final void l2(final Context context, int i, final e eVar, final FrameLayout frameLayout, final boolean z, final TLObject tLObject, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final int i3, final boolean z2) {
        boolean z3;
        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
        tL_inputStickerSetID.access_hash = stickerSet.access_hash;
        long j = stickerSet.id;
        tL_inputStickerSetID.id = j;
        if (i != 0) {
            TLMethod_messages_installStickerSet tLMethod_messages_installStickerSet = new TLMethod_messages_installStickerSet();
            tLMethod_messages_installStickerSet.stickerset = tL_inputStickerSetID;
            if (i == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            tLMethod_messages_installStickerSet.archived = z3;
            i1(stickerSet.id, true);
            getConnectionsManager().sendRequest(tLMethod_messages_installStickerSet, new RequestDelegate() {
                @Override
                public final void run(final TLObject tLObject2, final TLRPC.TL_error tL_error) {
                    final x57 x57Var = x57.this;
                    final TLRPC.StickerSet stickerSet2 = stickerSet;
                    final e eVar2 = eVar;
                    final boolean z4 = z;
                    final byte b = i3;
                    final boolean z5 = z2;
                    final FrameLayout frameLayout2 = frameLayout;
                    final Context context2 = context;
                    final TLObject tLObject3 = tLObject;
                    final TLRPC.Document document2 = document;
                    cn.g3(new Runnable() {
                        @Override
                        public final void run() {
                            x57 x57Var2 = x57.this;
                            mv6 mv6Var = x57Var2.X;
                            TLRPC.StickerSet stickerSet3 = stickerSet2;
                            mv6Var.l(stickerSet3.id);
                            TLObject tLObject4 = tLObject2;
                            boolean z6 = tLObject4 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive;
                            e eVar3 = eVar2;
                            byte b3 = b;
                            if (z6) {
                                x57Var2.E1(eVar3, z4, b3, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject4);
                            }
                            x57Var2.e1(b3, false, false, true, new s47(x57Var2, stickerSet3, (byte) 0));
                            if (tL_error == null && z5) {
                                FrameLayout frameLayout3 = frameLayout2;
                                Context context3 = context2;
                                TLObject tLObject5 = tLObject3;
                                TLRPC.Document document3 = document2;
                                if (frameLayout3 != null) {
                                    w51.f(frameLayout3, new cnb(context3, tLObject5, 1, 2, document3, eVar3.getResourceProvider()), 1500).j();
                                } else if (eVar3 != null) {
                                    w51.g(eVar3, new cnb(context3, tLObject5, 1, 2, document3, eVar3.getResourceProvider()), 1500).j();
                                }
                            }
                        }
                    });
                }
            });
            return;
        }
        j1(j, true);
        TLMethod_messages_uninstallStickerSet tLMethod_messages_uninstallStickerSet = new TLMethod_messages_uninstallStickerSet();
        tLMethod_messages_uninstallStickerSet.stickerset = tL_inputStickerSetID;
        getConnectionsManager().sendRequest(tLMethod_messages_uninstallStickerSet, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                cn.g3(new jk4(x57.this, stickerSet, i3, (byte) 8));
            }
        });
    }

    public final boolean m(long j) {
        for (int i = 0; i < this.b.bots.size(); i++) {
            if (this.b.bots.get(i).bot_id == j) {
                return true;
            }
        }
        return false;
    }

    public final void m2(int r7, long r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x57.m2(int, long):void");
    }

    public final ArrayList n(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, boolean z, boolean z2) {
        boolean z3;
        if (arrayList.isEmpty()) {
            return null;
        }
        mv6 mv6Var = new mv6();
        for (int i = 0; i < arrayList2.size(); i++) {
            TLRPC.User user = (TLRPC.User) arrayList2.get(i);
            mv6Var.k(user.id, user);
        }
        mv6 mv6Var2 = new mv6();
        for (int i3 = 0; i3 < arrayList3.size(); i3++) {
            TLRPC.Chat chat = (TLRPC.Chat) arrayList3.get(i3);
            mv6Var2.k(chat.id, chat);
        }
        ArrayList arrayList4 = new ArrayList();
        if (z2) {
            cn.g3(new gi(this, arrayList2, z, arrayList3, (byte) 24));
            int size = arrayList.size();
            int i4 = 0;
            int i5 = 0;
            while (i5 < size) {
                TLRPC.Message message = (TLRPC.Message) arrayList.get(i5);
                if ((fi7.r1(message) instanceof TLRPC.TL_messageMediaDocument) || (fi7.r1(message) instanceof TLRPC.TL_messageMediaPhoto)) {
                    i4++;
                }
                mv6 mv6Var3 = mv6Var2;
                int i6 = i4;
                int i7 = this.currentAccount;
                if (i6 < 30) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                arrayList4.add(new fi7(i7, message, mv6Var, mv6Var3, false, z3));
                i5++;
                mv6Var2 = mv6Var3;
                i4 = i6;
            }
            return arrayList4;
        }
        cn.g3(new x37(this, arrayList2, z, arrayList3, arrayList, arrayList4, mv6Var, mv6Var2, (byte) 0));
        return null;
    }

    public final org.telegram.tgnet.TLRPC.TL_messages_stickerSet n0(final org.telegram.tgnet.TLRPC.InputStickerSet r11, final java.lang.Integer r12, final boolean r13, boolean r14, final defpackage.kyc r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x57.n0(org.telegram.tgnet.TLRPC$InputStickerSet, java.lang.Integer, boolean, boolean, kyc):org.telegram.tgnet.TLRPC$TL_messages_stickerSet");
    }

    public final void n1() {
        ArrayList arrayList = this.h;
        if (arrayList != null && !this.y && ol6.e(8200) && this.currentAccount == hwc.w0) {
            this.y = true;
            ArrayList arrayList2 = new ArrayList(arrayList);
            int min = Math.min(arrayList2.size(), 10);
            for (int i = 0; i < min; i++) {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) arrayList2.get(i);
                o1(xz5.b(tL_availableReaction.activate_animation), 0);
                o1(xz5.b(tL_availableReaction.appear_animation), 0);
            }
            for (int i3 = 0; i3 < min; i3++) {
                o1(xz5.b(((TLRPC.TL_availableReaction) arrayList2.get(i3)).effect_animation), 0);
            }
        }
    }

    public final void n2(long j, TL_update.TL_updateBotCommands tL_updateBotCommands) {
        TL_bots.BotInfo botInfo = (TL_bots.BotInfo) this.B1.get(tL_updateBotCommands.bot_id + "_" + j);
        if (botInfo != null) {
            botInfo.commands = tL_updateBotCommands.commands;
            getNotificationCenter().k(j38.F0, botInfo, 0);
        }
        getMessagesStorage().a.b(new gp6(this, tL_updateBotCommands, j, (byte) 2));
    }

    public final void o(ArrayList arrayList, mv6 mv6Var, ArrayList arrayList2, ArrayList arrayList3, long j, boolean z) {
        mv6 mv6Var2 = new mv6();
        for (int i = 0; i < arrayList2.size(); i++) {
            TLRPC.User user = (TLRPC.User) arrayList2.get(i);
            mv6Var2.k(user.id, user);
        }
        mv6 mv6Var3 = new mv6();
        for (int i3 = 0; i3 < arrayList3.size(); i3++) {
            TLRPC.Chat chat = (TLRPC.Chat) arrayList3.get(i3);
            mv6Var3.k(chat.id, chat);
        }
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            arrayList4.add(new fi7(this.currentAccount, (TLRPC.Message) arrayList.get(i4), mv6Var2, mv6Var3, false, false));
        }
        cn.g3(new pv0(this, arrayList2, z, arrayList3, arrayList4, mv6Var, j));
    }

    public final TLRPC.TL_messages_stickerSet o0(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        return n0(inputStickerSet, null, z, false, null);
    }

    public final void o1(xz5 xz5Var, int i) {
        getFileLoader().Y(xz5Var, null, null, i, 11);
    }

    public final void o2() {
        fi7 fi7Var;
        ArrayList arrayList = this.c1;
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList.clear();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = this.d1;
            fi7 fi7Var2 = null;
            if (i >= arrayList3.size()) {
                break;
            }
            fi7 fi7Var3 = (fi7) arrayList3.get(i);
            if ((!fi7Var3.J2() || fi7Var3.V2) && !hashSet.contains(Integer.valueOf(fi7Var3.i1()))) {
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList2.size()) {
                        break;
                    } else if (((fi7) arrayList2.get(i3)).i1() == fi7Var3.i1()) {
                        fi7Var2 = (fi7) arrayList2.get(i3);
                        break;
                    } else {
                        i3++;
                    }
                }
                if (fi7Var2 != null) {
                    fi7Var3.O(fi7Var2);
                    fi7Var3.z0 = fi7Var2.z0;
                    fi7Var3.y0 = fi7Var2.y0;
                }
                fi7Var3.p2 = true;
                arrayList.add(fi7Var3);
                hashSet.add(Integer.valueOf(fi7Var3.i1()));
            }
            i++;
        }
        for (int i4 = 0; i4 < this.e1.size(); i4++) {
            fi7 fi7Var4 = (fi7) this.e1.get(i4);
            if (!hashSet.contains(Integer.valueOf(fi7Var4.i1()))) {
                int i5 = 0;
                while (true) {
                    if (i5 < arrayList2.size()) {
                        if (((fi7) arrayList2.get(i5)).i1() == fi7Var4.i1()) {
                            fi7Var = (fi7) arrayList2.get(i5);
                            break;
                        }
                        i5++;
                    } else {
                        fi7Var = null;
                        break;
                    }
                }
                if (fi7Var != null) {
                    fi7Var4.O(fi7Var);
                    fi7Var4.z0 = fi7Var.z0;
                    fi7Var4.y0 = fi7Var.y0;
                }
                fi7Var4.p2 = true;
                arrayList.add(fi7Var4);
                hashSet.add(Integer.valueOf(fi7Var4.i1()));
            }
        }
    }

    public final void p() {
        int h = g3b.h(a.b) - 2;
        if (h <= 0) {
            h = 5;
        }
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        if (yxa.q.length() <= 0) {
            for (int i = 0; i < this.m1.size(); i++) {
                arrayList.add((TLRPC.TL_topPeer) this.m1.get(i));
                if (arrayList.size() == h - 2) {
                    break;
                }
            }
        }
        if (Build.VERSION.SDK_INT >= 30) {
            z = true;
        }
        Utilities.e.b(new f57(this, z, arrayList, (byte) 1));
    }

    public final TLRPC.TL_messages_stickerSet p0(String str) {
        return (TLRPC.TL_messages_stickerSet) this.U.get(str);
    }

    public final void p2(String str) {
        HashMap hashMap = this.d0;
        if (hashMap.containsKey(str)) {
            return;
        }
        hashMap.put(str, new k4a(str, this.currentAccount));
        j4a j4aVar = this.D0;
        j4aVar.getClass();
        ?? obj = new Object();
        obj.b = str;
        int i = j4aVar.d;
        j4aVar.d = i + 1;
        obj.c = i;
        obj.d = true;
        j4aVar.e.add(obj);
    }

    public final TLRPC.TL_messages_stickerSet q0(long j) {
        return (TLRPC.TL_messages_stickerSet) this.M.f(j);
    }

    public final void q1() {
        ArrayList[] arrayListArr = this.j0;
        if (arrayListArr[3].isEmpty()) {
            return;
        }
        ArrayList arrayList = arrayListArr[3];
        this.C0 = (TLRPC.Document) arrayList.get(Utilities.b.nextInt(arrayList.size()));
        getFileLoader().Y(xz5.b(this.C0), this.C0, null, 0, 1);
    }

    public final void q2(TLRPC.Message message) {
        r2(message, false);
    }

    public final long r(ArrayList arrayList, boolean z) {
        long j = 0;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                TLRPC.StickerSet stickerSet = ((TLRPC.StickerSetCovered) arrayList.get(i)).set;
                if (!stickerSet.archived) {
                    j = s(j, stickerSet.id);
                    if (this.y0[z ? 1 : 0].contains(Long.valueOf(stickerSet.id))) {
                        j = s(j, 1L);
                    }
                }
            }
        }
        return j;
    }

    public final TLRPC.TL_messages_stickerSet r0(String str) {
        if (str == null) {
            return null;
        }
        return (TLRPC.TL_messages_stickerSet) this.R.get(str.toLowerCase());
    }

    public final void r1() {
        int i;
        boolean z = this.G0;
        ArrayList arrayList = this.F0;
        if (!z && arrayList.isEmpty()) {
            TLMethod_messages_getStickers tLMethod_messages_getStickers = new TLMethod_messages_getStickers();
            tLMethod_messages_getStickers.emoticon = u24.c("⭐").concat(u24.c("⭐"));
            tLMethod_messages_getStickers.hash = 0L;
            this.G0 = true;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_getStickers, new t27(this, (byte) 3));
            return;
        }
        for (int i3 = 0; i3 < Math.min(arrayList.size(), 3); i3++) {
            if (i3 == 2) {
                i = arrayList.size() - 1;
            } else {
                i = i3;
            }
            TLRPC.Document document = (TLRPC.Document) arrayList.get(i);
            if (fi7.i4(document)) {
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.C1 = false;
                imageReceiver.c0(xz5.b(document), null, null, "webp", null, 1);
                wz5.z().J(imageReceiver, null);
                ImageReceiver imageReceiver2 = new ImageReceiver(null);
                imageReceiver2.C1 = false;
                imageReceiver2.a0(xz5.d(fi7.J1(document), document), null, null, null, "tgs", null, 1);
                wz5.z().J(imageReceiver2, null);
            }
        }
    }

    public final void r2(TLRPC.Message message, boolean z) {
        if (message != null) {
            TLRPC.Document J0 = fi7.J0(message);
            String str = null;
            if (J0 != null) {
                int i = 0;
                while (true) {
                    if (i >= J0.attributes.size()) {
                        break;
                    }
                    TLRPC.DocumentAttribute documentAttribute = J0.attributes.get(i);
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                        TLRPC.InputStickerSet inputStickerSet = documentAttribute.stickerset;
                        if (!(inputStickerSet instanceof TLRPC.TL_inputStickerSetEmpty)) {
                            str = inputStickerSet.short_name;
                        }
                    } else {
                        i++;
                    }
                }
            }
            if (!TextUtils.isEmpty(str)) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.R.get(str);
                if (tL_messages_stickerSet != null) {
                    int size = tL_messages_stickerSet.documents.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        TLRPC.Document document = tL_messages_stickerSet.documents.get(i3);
                        if (document.id == J0.id && document.dc_id == J0.dc_id) {
                            message.stickerVerified = 1;
                            return;
                        }
                    }
                } else if (z) {
                    cn.g3(new yt6(this, message, str, (byte) 9));
                } else {
                    s2(message, str);
                }
            }
        }
    }

    public final void s1(TLRPC.StickerSetCovered stickerSetCovered) {
        TLRPC.StickerSet stickerSet;
        TLRPC.PhotoSize y;
        String str;
        if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && (y = ok4.y(stickerSet.thumbs, 90, false, null, false)) != null) {
            TLRPC.Document document = stickerSetCovered.cover;
            if (document == null) {
                if (!stickerSetCovered.covers.isEmpty()) {
                    document = stickerSetCovered.covers.get(0);
                } else {
                    return;
                }
            }
            xz5 k = xz5.k(y, document, stickerSetCovered.set.thumb_version);
            if (k != null) {
                if (k.p == 1) {
                    str = "tgs";
                } else {
                    str = "webp";
                }
                getFileLoader().Y(k, stickerSetCovered, str, 3, 1);
            }
        }
    }

    public final void s2(TLRPC.Message message, String str) {
        HashMap hashMap = this.e0;
        ArrayList arrayList = (ArrayList) hashMap.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            hashMap.put(str, arrayList);
        }
        arrayList.add(message);
        TLMethod_messages_getStickerSet tLMethod_messages_getStickerSet = new TLMethod_messages_getStickerSet();
        tLMethod_messages_getStickerSet.stickerset = fi7.n1(message);
        getConnectionsManager().sendRequest(tLMethod_messages_getStickerSet, new m37(this, str, (byte) 0));
    }

    public final String t0(long j) {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.M.f(j);
        if (tL_messages_stickerSet != null) {
            return tL_messages_stickerSet.set.short_name;
        }
        mv6[] mv6VarArr = this.x0;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) mv6VarArr[0].f(j);
        if (stickerSetCovered != null) {
            return stickerSetCovered.set.short_name;
        }
        TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) mv6VarArr[1].f(j);
        if (stickerSetCovered2 != null) {
            return stickerSetCovered2.set.short_name;
        }
        return null;
    }

    public final void t1(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        TLRPC.StickerSet stickerSet;
        TLRPC.PhotoSize y;
        ArrayList<TLRPC.Document> arrayList;
        xz5 k;
        String str;
        if (tL_messages_stickerSet != null && (stickerSet = tL_messages_stickerSet.set) != null && (y = ok4.y(stickerSet.thumbs, 90, false, null, false)) != null && (arrayList = tL_messages_stickerSet.documents) != null && !arrayList.isEmpty() && (k = xz5.k(y, arrayList.get(0), tL_messages_stickerSet.set.thumb_version)) != null) {
            if (k.p == 1) {
                str = "tgs";
            } else {
                str = "webp";
            }
            getFileLoader().Y(k, tL_messages_stickerSet, str, 3, 1);
        }
    }

    public final ArrayList u0(int i) {
        ArrayList[] arrayListArr = this.K;
        if (i == 3) {
            return arrayListArr[2];
        }
        return arrayListArr[i];
    }

    public final void u1(int i, TLRPC.TL_messages_allStickers tL_messages_allStickers, Runnable runnable) {
        final mv6 mv6Var;
        final TLRPC.TL_messages_allStickers tL_messages_allStickers2;
        final int i3;
        final ArrayList arrayList = new ArrayList();
        if (tL_messages_allStickers.sets.isEmpty()) {
            C1(i, arrayList, false, (int) (System.currentTimeMillis() / 1000), tL_messages_allStickers.hash2, runnable);
            return;
        }
        x57 x57Var = this;
        int i4 = i;
        mv6 mv6Var2 = new mv6();
        int i5 = 0;
        while (i5 < tL_messages_allStickers.sets.size()) {
            final TLRPC.StickerSet stickerSet = tL_messages_allStickers.sets.get(i5);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) x57Var.M.f(stickerSet.id);
            if (tL_messages_stickerSet != null) {
                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet.set;
                if (stickerSet2.hash == stickerSet.hash) {
                    stickerSet2.archived = stickerSet.archived;
                    stickerSet2.installed = stickerSet.installed;
                    stickerSet2.official = stickerSet.official;
                    mv6Var2.k(stickerSet2.id, tL_messages_stickerSet);
                    arrayList.add(tL_messages_stickerSet);
                    if (mv6Var2.m() == tL_messages_allStickers.sets.size()) {
                        x57Var.C1(i4, arrayList, false, (int) (System.currentTimeMillis() / 1000), tL_messages_allStickers.hash2, null);
                    }
                    mv6Var = mv6Var2;
                    tL_messages_allStickers2 = tL_messages_allStickers;
                    i3 = i5;
                    i5 = i3 + 1;
                    mv6Var2 = mv6Var;
                    tL_messages_allStickers = tL_messages_allStickers2;
                }
            }
            arrayList.add(null);
            TLMethod_messages_getStickerSet tLMethod_messages_getStickerSet = new TLMethod_messages_getStickerSet();
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
            tLMethod_messages_getStickerSet.stickerset = tL_inputStickerSetID;
            tL_inputStickerSetID.id = stickerSet.id;
            tL_inputStickerSetID.access_hash = stickerSet.access_hash;
            ConnectionsManager connectionsManager = x57Var.getConnectionsManager();
            final int i6 = i4;
            final x57 x57Var2 = x57Var;
            mv6Var = mv6Var2;
            tL_messages_allStickers2 = tL_messages_allStickers;
            i3 = i5;
            RequestDelegate requestDelegate = new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    cn.g3(new ur3(x57.this, tLObject, arrayList, i3, mv6Var, stickerSet, tL_messages_allStickers2, i6));
                }
            };
            x57Var = x57Var2;
            i4 = i6;
            connectionsManager.sendRequest(tLMethod_messages_getStickerSet, requestDelegate);
            i5 = i3 + 1;
            mv6Var2 = mv6Var;
            tL_messages_allStickers = tL_messages_allStickers2;
        }
        runnable.run();
    }

    public final boolean v() {
        if (this.a0[0] && this.K[0].size() < 5 && this.j0[2].isEmpty()) {
            return false;
        }
        return true;
    }

    public final void v1(String str, boolean z, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, boolean z2, int i) {
        cn.g3(new l37(this, str, (byte) 5));
        Utilities.d.b(new w47(this, z2, tL_messages_stickerSet, i, str, z));
    }

    public final void w0(long j) {
        x0(j, true);
    }

    public final void w1(final boolean z, final ArrayList arrayList, final ArrayList arrayList2, final boolean z2, final boolean z3, final int i, final long j) {
        cn.g3(new u47(this, z, (byte) 0));
        Utilities.d.b(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.v47.run():void");
            }
        });
    }

    public final void x(boolean z) {
        if (z) {
            this.x = 0;
            int[] iArr = this.u0;
            iArr[0] = 0;
            iArr[1] = 0;
        }
        Z0(false, true, false, 2);
        Z0(false, true, false, 3);
        Z0(false, false, true, 7);
        A();
        z();
        D();
        if (!this.c && (!this.d || Math.abs((System.currentTimeMillis() / 1000) - this.e) >= 3600)) {
            I0(true, false, null);
        }
        if (!this.I && (this.H == null || Math.abs((System.currentTimeMillis() / 1000) - this.J) >= 3600)) {
            V0(true);
        }
        C();
        F();
        if (getUserConfig().h0 != null) {
            String str = getUserConfig().h0;
            TLRPC.TL_messages_stickerSet r0 = r0(str);
            if (r0 == null) {
                r0 = p0(str);
            }
            if (r0 == null) {
                e0(this.currentAccount).f1(str, false, true);
            }
        }
        if (!this.r0 && System.currentTimeMillis() - getUserConfig().l0 >= 86400000) {
            this.r0 = true;
            TLMethod_messages_getStickerSet tLMethod_messages_getStickerSet = new TLMethod_messages_getStickerSet();
            tLMethod_messages_getStickerSet.stickerset = new TLRPC.TL_inputStickerSetEmojiGenericAnimations();
            getConnectionsManager().sendRequest(tLMethod_messages_getStickerSet, new t27(this, (byte) 0));
        }
        getMessagesController().F0();
    }

    public final void x0(long j, boolean z) {
        int i;
        int i3;
        ArrayList arrayList;
        TLRPC.TL_topPeer tL_topPeer;
        int i4;
        if (!getUserConfig().Z) {
            return;
        }
        hwc userConfig = getUserConfig();
        if (z) {
            i = userConfig.J;
        } else {
            i = userConfig.I;
        }
        int i5 = 1;
        if (i != 0) {
            i3 = Math.max(1, ((int) (System.currentTimeMillis() / 1000)) - i);
        } else {
            i3 = 60;
        }
        if (z) {
            arrayList = this.o1;
        } else {
            arrayList = this.n1;
        }
        int i6 = 0;
        while (true) {
            if (i6 < arrayList.size()) {
                tL_topPeer = (TLRPC.TL_topPeer) arrayList.get(i6);
                if (tL_topPeer.peer.user_id == j) {
                    break;
                }
                i6++;
            } else {
                tL_topPeer = null;
                break;
            }
        }
        if (tL_topPeer == null) {
            tL_topPeer = new TLRPC.TL_topPeer();
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_topPeer.peer = tL_peerUser;
            tL_peerUser.user_id = j;
            arrayList.add(tL_topPeer);
        }
        tL_topPeer.rating = Math.exp(i3 / getMessagesController().X2) + tL_topPeer.rating;
        Collections.sort(arrayList, new jm6((byte) 5));
        if (arrayList.size() > 20) {
            rl4.v(1, arrayList);
        }
        if (z) {
            i5 = 3;
        }
        getMessagesStorage().a.b(new l47(this, j, i5, tL_topPeer.rating));
        j38 notificationCenter = getNotificationCenter();
        if (z) {
            i4 = j38.W0;
        } else {
            i4 = j38.V0;
        }
        notificationCenter.k(i4, new Object[0]);
    }

    public final void x1(final TLRPC.messages_Messages messages_messages, final long j, int i, int i3, final int i4, final int i5, long j3, final int i6, final int i7, final boolean z, final int i8) {
        long j4;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z2;
        ArrayList<TLRPC.Message> arrayList;
        int i13;
        if (g41.a) {
            ArrayList<TLRPC.Message> arrayList2 = messages_messages.messages;
            if (arrayList2 != null) {
                i13 = arrayList2.size();
            } else {
                i13 = 0;
            }
            StringBuilder sb = new StringBuilder("process load media messagesCount ");
            sb.append(i13);
            sb.append(" did ");
            j4 = j;
            sb.append(j4);
            sb.append(" topicId ");
            sb.append(j3);
            sb.append(" count = ");
            i9 = i;
            i10 = i3;
            ax2.w(sb, i9, " max_id=", i10, " min_id=");
            i11 = i5;
            ax2.w(sb, i4, " type = ", i11, " cache = ");
            i12 = i7;
            ax2.w(sb, i6, " classGuid = ", i12, " topReached=");
            z2 = z;
            sb.append(z2);
            tk4.b(sb.toString());
        } else {
            j4 = j;
            i9 = i;
            i10 = i3;
            i11 = i5;
            i12 = i7;
            z2 = z;
        }
        if (i6 != 0 && (arrayList = messages_messages.messages) != null && (((arrayList.isEmpty() && i4 == 0) || (messages_messages.messages.size() <= 1 && i4 != 0)) && !km3.B(j4))) {
            if (i6 == 2) {
                return;
            }
            R0(j, i9, i10, i4, i11, j3, 0, i12, i8, null, null);
            return;
        }
        if (i6 == 0) {
            wz5.T(messages_messages.messages);
            getMessagesStorage().q1(messages_messages.users, messages_messages.chats, true, true);
            getMessagesStorage().a.b(new g47(this, i4, messages_messages.messages, z2, j, i3, i5, j3));
        }
        Utilities.g.b(new Runnable() {
            @Override
            public final void run() {
                TLRPC.messages_Messages messages_messages2;
                x57 x57Var;
                mv6 mv6Var = new mv6();
                int i14 = 0;
                while (true) {
                    messages_messages2 = messages_messages;
                    if (i14 >= messages_messages2.users.size()) {
                        break;
                    }
                    TLRPC.User user = messages_messages2.users.get(i14);
                    mv6Var.k(user.id, user);
                    i14++;
                }
                ArrayList arrayList3 = new ArrayList();
                int i15 = 0;
                while (true) {
                    int size = messages_messages2.messages.size();
                    x57Var = x57.this;
                    if (i15 >= size) {
                        break;
                    }
                    fi7 fi7Var = new fi7(x57Var.currentAccount, messages_messages2.messages.get(i15), mv6Var, (mv6) null, true, false);
                    fi7Var.R();
                    arrayList3.add(fi7Var);
                    i15++;
                }
                x57Var.getFileLoader().m(arrayList3);
                boolean z3 = i6;
                long j5 = j;
                r37 r37Var = new r37(x57Var, messages_messages2, z3 ? 1 : 0, j5, arrayList3, i7, i5, z, i4, i8, (byte) 0);
                if (x57Var.getMessagesController().o4.v(j5)) {
                    x57Var.getMessagesStorage().a.b(new yt6(x57Var, arrayList3, r37Var, (byte) 10));
                } else {
                    r37Var.run();
                }
            }
        });
    }

    public final void y() {
        if (getUserConfig().i0 != null) {
            String str = getUserConfig().i0;
            TLRPC.TL_messages_stickerSet r0 = r0(str);
            if (r0 == null) {
                r0 = p0(str);
            }
            if (r0 == null) {
                e0(this.currentAccount).f1(str, false, true);
            }
        }
        if (!this.s0 && System.currentTimeMillis() - getUserConfig().m0 >= 86400000) {
            this.s0 = true;
            TLMethod_messages_getStickerSet tLMethod_messages_getStickerSet = new TLMethod_messages_getStickerSet();
            tLMethod_messages_getStickerSet.stickerset = new TLRPC.TL_inputStickerSetEmojiDefaultTopicIcons();
            getConnectionsManager().sendRequest(tLMethod_messages_getStickerSet, new t27(this, (byte) 6));
        }
    }

    public final void y0(long j) {
        TLRPC.User a22;
        if (getUserConfig().Z && km3.D(j) && (a22 = getMessagesController().a2(Long.valueOf(j))) != null && !a22.bot && !a22.self) {
            getMessagesStorage().a.b(new u37(this, j, (byte) 2));
        }
    }

    public final void y1(TLRPC.TL_attachMenuBots tL_attachMenuBots, long j, int i, boolean z) {
        boolean z2;
        if (tL_attachMenuBots != null && i != 0) {
            this.b = tL_attachMenuBots;
            this.a = j;
        }
        SharedPreferences.Editor edit = getMessagesController().d4.edit();
        this.e = i;
        edit.putInt("menuBotsUpdateDate", i).commit();
        this.d = true;
        if (tL_attachMenuBots != null) {
            if (!z) {
                getMessagesStorage().q1(tL_attachMenuBots.users, null, true, true);
            }
            getMessagesController().o4(tL_attachMenuBots.users, z);
            cn.g3(new w27(this, (byte) 0));
            z2 = false;
            for (int i3 = 0; i3 < tL_attachMenuBots.bots.size(); i3++) {
                if (tL_attachMenuBots.bots.get(i3) instanceof TLRPC.TL_attachMenuBot_layer162) {
                    tL_attachMenuBots.bots.get(i3).show_in_attach_menu = true;
                    z2 = true;
                }
            }
        } else {
            z2 = false;
        }
        if (!z) {
            getMessagesStorage().a.b(new ll7(this, tL_attachMenuBots, j, i, (byte) 7));
        } else if (z2 || Math.abs((System.currentTimeMillis() / 1000) - i) >= 3600) {
            I0(false, true, null);
        }
    }

    public final void z() {
        if (!this.A0[1]) {
            if (!this.B0[1] || Math.abs((System.currentTimeMillis() / 1000) - this.u0[1]) >= 3600) {
                O0(true, true);
            }
        }
    }

    public final void z1(TLRPC.TL_help_premiumPromo tL_help_premiumPromo, int i, boolean z) {
        if (tL_help_premiumPromo != null) {
            this.H = tL_help_premiumPromo;
            this.J = i;
            getMessagesController().o4(tL_help_premiumPromo.users, z);
            cn.g3(new w27(this, (byte) 3));
        }
        if (!z) {
            if (tL_help_premiumPromo != null) {
                getMessagesStorage().a.b(new xf5(this, tL_help_premiumPromo, i, (byte) 9));
            }
            this.I = false;
        } else if (tL_help_premiumPromo != null && Math.abs((System.currentTimeMillis() / 1000) - i) < 86400) {
            this.I = false;
        } else {
            V0(false);
        }
    }
}

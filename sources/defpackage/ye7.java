package defpackage;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.app.Activity;
import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.LongSparseArray;
import android.util.LruCache;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import j$.util.Collection;
import j$.util.DesugarArrays;
import j$.util.DesugarCollections;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import j$.util.stream.Collectors;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.ChatsWidgetProvider;
import org.telegram.messenger.ContactsWidgetProvider;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.messenger.support.LongSparseLongArray;
import org.telegram.messenger.voip.VoIPDebugToSend;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_communities;
import org.telegram.tgnet.tl.TL_ephemeral;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class ye7 extends rg0 implements kp7 {
    public static volatile long r5 = 0;
    public static volatile long s5 = 0;
    public static final int t5 = 1050111;
    public static final int u5 = 31;
    public static volatile ye7[] v5 = new ye7[4];
    public static final Object[] w5 = new Object[4];
    public final zj6 A0;
    public final HashMap A1;
    public final qi6 A2;
    public String A3;
    public final zj6 A4;
    public final zj6 B0;
    public final zj6 B1;
    public final oa7 B2;
    public HashMap B3;
    public final zj6 B4;
    public int C0;
    public final zj6 C1;
    public long C2;
    public HashMap C3;
    public long C4;
    public long D0;
    public final zj6 D1;
    public int D2;
    public boolean D3;
    public final Set D4;
    public final ArrayList E;
    public final SparseIntArray E0;
    public final zj6 E1;
    public byte E2;
    public boolean E3;
    public final boolean E4;
    public final ArrayList F;
    public final SparseIntArray F0;
    public final zj6 F1;
    public boolean F2;
    public pe7 F3;
    public final byte F4;
    public final ArrayList G;
    public ArrayList G0;
    public final zj6 G1;
    public String G2;
    public pe7 G3;
    public final byte G4;
    public final ArrayList H;
    public ArrayList H0;
    public final zj6 H1;
    public final zj6 H2;
    public int H3;
    public ArrayList H4;
    public final ArrayList I;
    public final ArrayList I0;
    public final ArrayList I1;
    public final HashMap I2;
    public int I3;
    public final LongSparseIntArray I4;
    public final ArrayList J;
    public final SparseArray J0;
    public final zj6 J1;
    public String J2;
    public int J3;
    public final LongSparseIntArray J4;
    public final ArrayList K;
    public boolean K0;
    public final ArrayList K1;
    public vqb K2;
    public Set K3;
    public final LongSparseIntArray K4;
    public final ArrayList L;
    public boolean L0;
    public final HashMap L1;
    public mec L2;
    public Set L3;
    public final zj6 L4;
    public final ArrayList M;
    public final ArrayList M0;
    public boolean M1;
    public final wd7 M2;
    public long M3;
    public final HashSet M4;
    public final ee7[] N;
    public final zj6 N0;
    public int N1;
    public String N2;
    public Set N3;
    public boolean N4;
    public int O;
    public final LongSparseLongArray O0;
    public zj6 O1;
    public int O2;
    public long O3;
    public TLRPC.TL_exportedContactToken O4;
    public final ConcurrentHashMap P;
    public final LongSparseIntArray P0;
    public zj6 P1;
    public final byte P2;
    public Long P3;
    public HashMap P4;
    public final ConcurrentHashMap Q;
    public final zj6 Q0;
    public tc7 Q1;
    public int Q2;
    public boolean Q3;
    public HashSet Q4;
    public final zj6 R;
    public final zj6 R0;
    public boolean R1;
    public int R2;
    public boolean R3;
    public zj6 R4;
    public final zj6 S;
    public final zj6 S0;
    public final SparseIntArray S1;
    public int S2;
    public String S3;
    public boolean S4;
    public final zj6 T;
    public final zj6 T0;
    public final SparseBooleanArray T1;
    public int T2;
    public HashSet T3;
    public boolean T4;
    public final LongSparseIntArray U;
    public final zj6 U0;
    public final SparseBooleanArray U1;
    public int U2;
    public int[] U3;
    public final zj6 U4;
    public final SparseArray V;
    public final ArrayList V0;
    public final SparseBooleanArray V1;
    public boolean V2;
    public long[] V3;
    public final HashSet V4;
    public final ConcurrentHashMap W;
    public final ArrayList W0;
    public boolean W1;
    public int W2;
    public int[][] W3;
    public final oa7 W4;
    public zj6 X;
    public final ArrayList X0;
    public boolean X1;
    public final int X2;
    public final SharedPreferences X3;
    public boolean X4;
    public zj6 Y;
    public long Y0;
    public boolean Y1;
    public final int Y2;
    public final SharedPreferences Y3;
    public TLRPC.messages_AvailableEffects Y4;
    public final zj6[] Z;
    public long Z0;
    public boolean Z1;
    public int Z2;
    public final SharedPreferences Z3;
    public final yd7 Z4;
    public int a;
    public final ConcurrentHashMap a0;
    public long a1;
    public boolean a2;
    public int a3;
    public volatile boolean a4;
    public boolean a5;
    public final ConcurrentHashMap b;
    public final LongSparseIntArray b0;
    public final zj6 b1;
    public boolean b2;
    public int b3;
    public int b4;
    public ArrayList b5;
    public final ConcurrentHashMap c;
    public int c0;
    public final zj6 c1;
    public boolean c2;
    public int c3;
    public kv2 c4;
    public long c5;
    public final ConcurrentHashMap d;
    public final SparseArray d0;
    public final zj6 d1;
    public long d2;
    public final int d3;
    public long d4;
    public TL_account.contentSettings d5;
    public final ConcurrentHashMap e;
    public z8b e0;
    public final zj6 e1;
    public boolean e2;
    public final int e3;
    public long e4;
    public boolean e5;
    public final ConcurrentHashMap f;
    public gw9 f0;
    public VoIPDebugToSend f1;
    public TLRPC.TL_messages_peerDialogs f2;
    public int f3;
    public oa7 f4;
    public final HashSet f5;
    public xbc g0;
    public final zj6 g1;
    public TLRPC.messages_Dialogs g2;
    public int g3;
    public final ConcurrentHashMap g4;
    public final HashSet g5;
    public final HashMap h;
    public boolean h0;
    public final HashSet h1;
    public final SparseIntArray h2;
    public int h3;
    public final s1c h4;
    public final oa7 h5;
    public xh1 i0;
    public final LongSparseLongArray i1;
    public ArrayList i2;
    public String i3;
    public final w61 i4;
    public final LongSparseArray i5;
    public boolean j0;
    public final ConcurrentHashMap j1;
    public TLRPC.WebPage j2;
    public int j3;
    public final b8c j4;
    public final HashMap j5;
    public final zj6 k0;
    public final int k1;
    public int k2;
    public int k3;
    public jd k4;
    public se7 k5;
    public final ArrayList l0;
    public final HashSet l1;
    public boolean l2;
    public boolean l3;
    public nc l4;
    public boolean l5;
    public final ArrayList m0;
    public final HashSet m1;
    public int m2;
    public boolean m3;
    public final gs m4;
    public ArrayList m5;
    public final ArrayList n;
    public final ArrayList n0;
    public final HashSet n1;
    public boolean n2;
    public boolean n3;
    public boolean n4;
    public TLRPC.EmojiGameInfo n5;
    public final ArrayList o0;
    public final HashSet o1;
    public int o2;
    public volatile boolean o3;
    public final SparseArray o4;
    public final oa7 o5;
    public final ArrayList p0;
    public final LongSparseLongArray p1;
    public int p2;
    public String p3;
    public final HashSet p4;
    public TL_account.TL_webBrowserSettings p5;
    public final LongSparseIntArray q0;
    public final zj6 q1;
    public TLRPC.Dialog q2;
    public String q3;
    public final HashMap q4;
    public final zd7 q5;
    public final zj6 r;
    public final zj6 r0;
    public final LongSparseIntArray r1;
    public boolean r2;
    public String r3;
    public final ArrayList r4;
    public final ArrayList s;
    public final LongSparseIntArray s0;
    public final SparseIntArray s1;
    public long s2;
    public int s3;
    public ee7 s4;
    public final zj6 t0;
    public final zj6 t1;
    public int t2;
    public String t3;
    public final mb7 t4;
    public final zj6 u0;
    public final zj6 u1;
    public String u2;
    public String u3;
    public final mb7 u4;
    public final zj6 v0;
    public final zj6 v1;
    public String v2;
    public Set v3;
    public final mb7 v4;
    public final SparseArray w;
    public boolean w0;
    public final HashMap w1;
    public String w2;
    public Set w3;
    public final cb6 w4;
    public final zj6 x;
    public final LongSparseIntArray x0;
    public final zj6 x1;
    public boolean x2;
    public TLRPC.TL_pendingSuggestion x3;
    public i71 x4;
    public final ArrayList y;
    public int y0;
    public final HashMap y1;
    public int y2;
    public ArrayList y3;
    public final oa7 y4;
    public boolean z0;
    public final zj6 z1;
    public int z2;
    public HashSet z3;
    public final oa7 z4;

    static {
        for (int i = 0; i < 4; i++) {
            w5[i] = new Object();
        }
    }

    public ye7(int i) {
        super(i);
        SharedPreferences k;
        boolean z;
        int[] a;
        int i2;
        this.b = new ConcurrentHashMap(100, 1.0f, 2);
        this.c = new ConcurrentHashMap(10, 1.0f, 2);
        this.d = new ConcurrentHashMap(100, 1.0f, 3);
        this.e = new ConcurrentHashMap(100, 1.0f, 2);
        this.f = new ConcurrentHashMap(3, 1.0f, 2);
        this.h = new HashMap();
        this.n = new ArrayList();
        this.r = new zj6();
        this.s = new ArrayList();
        this.w = new SparseArray();
        this.x = new zj6();
        this.y = new ArrayList();
        this.E = new ArrayList();
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new ArrayList();
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.N = new ee7[2];
        this.O = Integer.MAX_VALUE;
        this.P = new ConcurrentHashMap(100, 1.0f, 2);
        this.Q = new ConcurrentHashMap(100, 1.0f, 2);
        this.R = new zj6();
        this.S = new zj6();
        this.T = new zj6();
        this.U = new LongSparseIntArray();
        this.V = new SparseArray();
        this.W = new ConcurrentHashMap(20, 1.0f, 2);
        this.X = new zj6();
        this.Y = new zj6();
        this.Z = new zj6[12];
        this.a0 = new ConcurrentHashMap(20, 1.0f, 2);
        this.b0 = new LongSparseIntArray();
        this.d0 = new SparseArray();
        this.k0 = new zj6();
        this.l0 = new ArrayList();
        this.m0 = new ArrayList();
        this.n0 = new ArrayList();
        this.o0 = new ArrayList();
        this.p0 = new ArrayList();
        this.q0 = new LongSparseIntArray();
        this.r0 = new zj6();
        this.s0 = new LongSparseIntArray();
        this.t0 = new zj6();
        this.u0 = new zj6();
        this.v0 = new zj6();
        this.w0 = false;
        this.x0 = new LongSparseIntArray();
        this.y0 = -1;
        this.A0 = new zj6();
        this.B0 = new zj6();
        this.E0 = new SparseIntArray();
        this.F0 = new SparseIntArray();
        this.G0 = new ArrayList();
        this.H0 = null;
        this.I0 = new ArrayList();
        this.J0 = new SparseArray();
        this.M0 = new ArrayList();
        this.N0 = new zj6();
        this.O0 = new LongSparseLongArray();
        this.P0 = new LongSparseIntArray();
        this.Q0 = new zj6();
        this.R0 = new zj6();
        this.S0 = new zj6();
        this.T0 = new zj6();
        this.U0 = new zj6();
        this.V0 = new ArrayList();
        this.W0 = new ArrayList();
        this.X0 = new ArrayList();
        this.b1 = new zj6();
        this.c1 = new zj6();
        this.d1 = new zj6();
        this.e1 = new zj6();
        this.g1 = new zj6();
        this.h1 = new HashSet();
        this.i1 = new LongSparseLongArray();
        this.j1 = new ConcurrentHashMap();
        this.k1 = ConnectionsManager.generateClassGuid();
        this.l1 = new HashSet();
        this.m1 = new HashSet();
        this.n1 = new HashSet();
        this.o1 = new HashSet();
        this.p1 = new LongSparseLongArray();
        this.q1 = new zj6();
        this.r1 = new LongSparseIntArray();
        this.s1 = new SparseIntArray();
        this.t1 = new zj6();
        this.u1 = new zj6();
        this.v1 = new zj6();
        this.w1 = new HashMap();
        this.x1 = new zj6();
        this.y1 = new HashMap();
        this.z1 = new zj6();
        this.A1 = new HashMap();
        this.B1 = new zj6();
        this.C1 = new zj6();
        this.D1 = new zj6();
        this.E1 = new zj6();
        this.F1 = new zj6();
        this.G1 = new zj6();
        this.H1 = new zj6();
        this.I1 = new ArrayList();
        this.J1 = new zj6();
        this.K1 = new ArrayList();
        this.L1 = new HashMap();
        this.S1 = new SparseIntArray();
        this.T1 = new SparseBooleanArray();
        this.U1 = new SparseBooleanArray();
        this.V1 = new SparseBooleanArray();
        this.Z1 = true;
        this.h2 = new SparseIntArray();
        this.i2 = new ArrayList();
        this.A2 = new qi6((byte) 4);
        this.B2 = new oa7(this, (byte) 12);
        this.H2 = new zj6();
        this.I2 = new HashMap();
        this.M2 = new wd7(this);
        this.P2 = (byte) 100;
        this.o3 = true;
        this.y3 = new ArrayList();
        this.B3 = new HashMap();
        this.C3 = new HashMap();
        this.N3 = new HashSet();
        this.g4 = new ConcurrentHashMap();
        this.m4 = new gs(this.currentAccount);
        this.o4 = new SparseArray();
        HashSet hashSet = new HashSet();
        this.p4 = hashSet;
        this.q4 = new HashMap();
        this.r4 = new ArrayList();
        this.t4 = new mb7(this, (byte) 0);
        this.u4 = new mb7(this, (byte) 1);
        this.v4 = new mb7(this, (byte) 2);
        this.w4 = new cb6(this, (byte) 18);
        this.y4 = new oa7(this, (byte) 14);
        this.z4 = new oa7(this, (byte) 22);
        this.A4 = new zj6();
        this.B4 = new zj6();
        this.D4 = DesugarCollections.synchronizedSet(new HashSet());
        this.E4 = true;
        this.F4 = (byte) 2;
        this.G4 = (byte) 3;
        this.H4 = new ArrayList();
        this.I4 = new LongSparseIntArray();
        this.J4 = new LongSparseIntArray();
        this.K4 = new LongSparseIntArray();
        this.L4 = new zj6();
        this.M4 = new HashSet();
        this.U4 = new zj6();
        this.V4 = new HashSet();
        this.W4 = new oa7(this, (byte) 24);
        this.Z4 = new yd7(this);
        this.f5 = new HashSet();
        this.g5 = new HashSet();
        this.h5 = new oa7(this, (byte) 25);
        this.i5 = new LongSparseArray();
        this.j5 = new HashMap();
        this.o5 = new oa7(this, (byte) 6);
        this.q5 = new zd7(this);
        dp5.z();
        getMessagesStorage();
        getLocationController();
        hm.c3(new oa7(this, (byte) 7));
        h();
        if (this.currentAccount == 0) {
            this.X3 = a.b.getSharedPreferences("Notifications", 0);
            k = a.b.getSharedPreferences("mainconfig", 0);
            this.Y3 = k;
            this.Z3 = a.b.getSharedPreferences("emoji", 0);
        } else {
            this.X3 = bq1.k(new StringBuilder("Notifications"), this.currentAccount, a.b, 0);
            k = bq1.k(new StringBuilder("mainconfig"), this.currentAccount, a.b, 0);
            this.Y3 = k;
            this.Z3 = bq1.k(new StringBuilder("emoji"), this.currentAccount, a.b, 0);
        }
        System.currentTimeMillis();
        this.D3 = k.getBoolean("remoteConfigLoaded", false);
        this.E3 = k.getBoolean("fpnvAllowed", false);
        this.z2 = k.getInt("secretWebpage2", 2);
        this.O2 = k.getInt("maxGroupCount", 200);
        this.Q2 = k.getInt("maxMegagroupCount", 10000);
        this.Y2 = k.getInt("maxRecentGifsCount", 200);
        this.W2 = k.getInt("maxRecentStickersCount", 30);
        this.X2 = k.getInt("maxFaveStickersCount", 5);
        this.R2 = k.getInt("maxEditTime", 3600);
        this.S2 = k.getInt("ratingDecay", 2419200);
        this.N2 = k.getString("linkPrefix", "t.me");
        hashSet.clear();
        String string = k.getString("unreadOnlyFilters", null);
        if (!TextUtils.isEmpty(string)) {
            for (String str : string.split(",")) {
                try {
                    hashSet.add(Integer.valueOf(Integer.parseInt(str)));
                } catch (NumberFormatException unused) {
                }
            }
        }
        this.Z2 = this.Y3.getInt("callReceiveTimeout", 20000);
        this.a3 = this.Y3.getInt("callRingTimeout", 90000);
        this.b3 = this.Y3.getInt("callConnectTimeout", 30000);
        this.c3 = this.Y3.getInt("callPacketTimeout", 10000);
        this.h3 = this.Y3.getInt("updateCheckDelay", 86400);
        this.d3 = this.Y3.getInt("maxFolderPinnedDialogsCountDefault", 100);
        this.e3 = this.Y3.getInt("maxFolderPinnedDialogsCountPremium", 100);
        this.j3 = this.Y3.getInt("maxMessageLength", 4096);
        this.k3 = this.Y3.getInt("maxCaptionLength", 1024);
        this.f3 = this.Y3.getInt("mapProvider", 0);
        this.g3 = this.Y3.getInt("availableMapProviders", 3);
        this.i3 = this.Y3.getString("pk", null);
        this.u3 = this.Y3.getString("installReferer", null);
        this.T2 = this.Y3.getInt("revokeTimeLimit", Integer.MAX_VALUE);
        this.U2 = this.Y3.getInt("revokeTimePmLimit", Integer.MAX_VALUE);
        this.V2 = this.Y3.getBoolean("canRevokePmInbox", this.V2);
        this.m3 = this.Y3.getBoolean("preloadFeaturedStickers", false);
        this.s2 = this.Y3.getLong("proxy_dialog", 0L);
        this.m2 = this.Y3.getInt("nextPromoInfoCheckTime", 0);
        this.t2 = this.Y3.getInt("promo_dialog_type", 0);
        this.u2 = this.Y3.getString("promo_psa_message", null);
        this.v2 = this.Y3.getString("promo_psa_type", null);
        this.w2 = this.Y3.getString("proxyDialogAddress", null);
        this.p3 = this.Y3.getString("gifSearchBot", "gif");
        this.q3 = this.Y3.getString("imageSearchBot", "pic");
        this.l3 = this.Y3.getBoolean("blockedCountry", false);
        this.t3 = this.Y3.getString("suggestedLangCode", "en");
        this.n3 = this.Y3.getBoolean("showFiltersTooltip", false);
        this.o3 = this.Y3.getBoolean("databaseMigrationEnabled", true);
        this.v3 = this.Y3.getStringSet("pendingSuggestions", null);
        this.w3 = this.Y3.getStringSet("dismissedSuggestions", null);
        this.b4 = this.Y3.getInt("transcribeButtonPressed", 0);
        this.M3 = this.Y3.getLong("telegramAntispamUserId", -1L);
        if (ConnectionsManager.native_isTestBackend(this.currentAccount) != 0) {
            z = true;
        } else {
            z = false;
        }
        this.T3 = (HashSet) Collection.EL.stream(this.Y3.getStringSet("whitelistedBots", new HashSet())).map(new x00((byte) 11)).collect(Collectors.toCollection(new zm1((byte) 1)));
        String string2 = this.Y3.getString("starsGroupcallMessageLimits", null);
        if (string2 != null && string2.length() != 0) {
            try {
                a = DesugarArrays.stream(string2.split(",")).mapToInt(new nn((byte) 8)).toArray();
            } catch (Exception e) {
                fd4.g(e, true);
                a = xh5.a();
            }
        } else {
            a = xh5.a();
        }
        this.U3 = a;
        this.S3 = this.Y3.getString("storiesPosting", "enabled");
        this.F3 = pe7.b(0, this.Y3.getString("peerColors", ""));
        this.G3 = pe7.b(1, this.Y3.getString("profilePeerColors", ""));
        SharedPreferences sharedPreferences = this.Y3;
        boolean z2 = f21.a;
        int i3 = sharedPreferences.getInt("transcribeAudioTrialWeeklyNumber", 0);
        this.H3 = i3;
        this.J3 = this.Y3.getInt("transcribeAudioTrialCurrentNumber", i3);
        this.I3 = this.Y3.getInt("transcribeAudioTrialCooldownUntil", 0);
        this.R3 = this.Y3.getBoolean("storyQualityFull", true);
        this.Q3 = this.Y3.getBoolean("savedViewAsChats", false);
        this.n4 = this.Y3.getBoolean("folderTags", false);
        this.K3 = this.Y3.getStringSet("webAppAllowedProtocols", new HashSet(Arrays.asList("http", "https")));
        this.L3 = this.Y3.getStringSet("ignoreRestrictionReasons", new HashSet(Arrays.asList(new String[0])));
        this.N3 = this.Y3.getStringSet("starrefStartParamPrefixes", new HashSet(Arrays.asList("_tgr_")));
        this.O3 = this.Y3.getLong("paidReactionsAnonymousTime", 0L);
        this.V3 = DesugarArrays.stream(this.Y3.getString("tonStakediceStakeSuggestedAmounts", "100000000,1000000000,2000000000,5000000000,10000000000,20000000000").split(",")).mapToLong(new fi((byte) 1)).toArray();
        this.W3 = (int[][]) DesugarArrays.stream(this.Y3.getString("stargiftsCraftAttributesPermilles", "90,,80,200,,70,190,460,,60,180,450,1000").split(",,")).map(new x00((byte) 12)).toArray(new ja7((byte) 0));
        gs gsVar = this.m4;
        SharedPreferences sharedPreferences2 = this.Y3;
        gsVar.getClass();
        String[] strArr = gs.O3;
        SharedPreferences.Editor editor = null;
        for (int i4 = 0; i4 < 4; i4++) {
            String str2 = strArr[i4];
            if (sharedPreferences2.contains(str2)) {
                editor = editor == null ? sharedPreferences2.edit() : editor;
                editor.remove(str2);
            }
        }
        if (editor != null) {
            editor.apply();
        }
        for (et2 et2Var : gsVar.a.a.values()) {
            et2Var.d(sharedPreferences2);
        }
        this.m4.J0.a(new oa7(this, (byte) 0));
        this.m4.B1.a(new oa7(this, (byte) 1));
        oa7 oa7Var = new oa7(this, (byte) 11);
        this.m4.G3.a(oa7Var);
        this.m4.H3.a(oa7Var);
        this.m4.I3.a(new qi6((byte) 5));
        this.m4.A0.a(new oa7(this, (byte) 13));
        System.currentTimeMillis();
        this.P3 = null;
        if (System.currentTimeMillis() - this.O3 < 7200000) {
            boolean contains = this.Y3.contains("paidReactionsDialogId");
            SharedPreferences sharedPreferences3 = this.Y3;
            if (contains) {
                this.P3 = Long.valueOf(sharedPreferences3.getLong("paidReactionsDialogId", 0L));
            } else {
                this.P3 = Long.valueOf(sharedPreferences3.getBoolean("paidReactionsAnonymous", false) ? 2666000L : 0L);
            }
        }
        hm.c3(new oa7(this, (byte) 8));
        f21.h = this.Y3.getString("googleAuthClientId", f21.h);
        if (this.Y3.contains("dcDomainName2")) {
            this.r3 = this.Y3.getString("dcDomainName2", "apv3.stel.com");
        } else {
            this.r3 = z ? "tapv3.stel.com" : "apv3.stel.com";
        }
        if (this.Y3.contains("webFileDatacenterId")) {
            this.s3 = this.Y3.getInt("webFileDatacenterId", 4);
        } else {
            if (z) {
                i2 = 2;
            } else {
                i2 = 4;
            }
            this.s3 = i2;
        }
        SparseIntArray sparseIntArray = this.E0;
        String string3 = this.Y3.getString("premiumFeaturesTypesToPosition", null);
        sparseIntArray.clear();
        if (string3 != null) {
            String[] split = string3.split("_");
            for (int i5 = 0; i5 < split.length; i5++) {
                sparseIntArray.put(Integer.parseInt(split[i5]), i5);
            }
        }
        SparseIntArray sparseIntArray2 = this.F0;
        String string4 = this.Y3.getString("businessFeaturesTypesToPosition", null);
        sparseIntArray2.clear();
        if (string4 != null) {
            String[] split2 = string4.split("_");
            for (int i6 = 0; i6 < split2.length; i6++) {
                sparseIntArray2.put(Integer.parseInt(split2[i6]), i6);
            }
        }
        if (this.v3 != null) {
            this.v3 = new HashSet(this.v3);
        } else {
            this.v3 = new HashSet();
        }
        if (this.w3 != null) {
            this.w3 = new HashSet(this.w3);
        } else {
            this.w3 = new HashSet();
        }
        this.A3 = this.Y3.getString("autologinToken", null);
        Set<String> stringSet = this.Y3.getStringSet("diceEmojies", null);
        if (stringSet == null) {
            HashSet hashSet2 = new HashSet();
            this.z3 = hashSet2;
            hashSet2.add("🎲");
            this.z3.add("🎯");
        } else {
            this.z3 = new HashSet(stringSet);
        }
        String string5 = this.Y3.getString("diceSuccess", null);
        if (string5 == null) {
            this.B3.put("🎯", new ie7(62, 6));
        } else {
            try {
                byte[] decode = Base64.decode(string5, 0);
                if (decode != null) {
                    SerializedData serializedData = new SerializedData(decode);
                    int readInt32 = serializedData.readInt32(true);
                    for (int i7 = 0; i7 < readInt32; i7++) {
                        this.B3.put(serializedData.readString(true), new ie7(serializedData.readInt32(true), serializedData.readInt32(true)));
                    }
                    serializedData.cleanup();
                }
            } catch (Exception e2) {
                fd4.g(e2, true);
            }
        }
        String string6 = this.Y3.getString("emojiSounds", null);
        if (string6 != null) {
            try {
                byte[] decode2 = Base64.decode(string6, 0);
                if (decode2 != null) {
                    SerializedData serializedData2 = new SerializedData(decode2);
                    int readInt322 = serializedData2.readInt32(true);
                    for (int i8 = 0; i8 < readInt322; i8++) {
                        HashMap hashMap = this.C3;
                        String readString = serializedData2.readString(true);
                        long readInt64 = serializedData2.readInt64(true);
                        long readInt642 = serializedData2.readInt64(true);
                        byte[] readByteArray = serializedData2.readByteArray(true);
                        ?? obj = new Object();
                        obj.a = readInt64;
                        obj.b = readInt642;
                        obj.c = readByteArray;
                        hashMap.put(readString, obj);
                    }
                    serializedData2.cleanup();
                }
            } catch (Exception e3) {
                fd4.g(e3, true);
            }
        }
        String string7 = this.Y3.getString("gifSearchEmojies", null);
        if (string7 == null) {
            this.y3.add("👍");
            this.y3.add("👎");
            this.y3.add("😍");
            this.y3.add("😂");
            this.y3.add("😮");
            this.y3.add("🙄");
            this.y3.add("😥");
            this.y3.add("😡");
            this.y3.add("🥳");
            this.y3.add("😎");
        } else {
            try {
                byte[] decode3 = Base64.decode(string7, 0);
                if (decode3 != null) {
                    SerializedData serializedData3 = new SerializedData(decode3);
                    int readInt323 = serializedData3.readInt32(true);
                    for (int i9 = 0; i9 < readInt323; i9++) {
                        this.y3.add(serializedData3.readString(true));
                    }
                    serializedData3.cleanup();
                }
            } catch (Exception e4) {
                fd4.g(e4, true);
            }
        }
        hm.d3(new oa7(this, (byte) 14), 2000L);
        hm.d3(new oa7(this, (byte) 6), 2000L);
        hm.d3(new oa7(this, (byte) 17), 400L);
        ?? rg0Var = new rg0(i);
        rg0Var.a = new zj6();
        rg0Var.b = new zj6();
        rg0Var.c = new LongSparseIntArray();
        rg0Var.d = new LongSparseIntArray();
        rg0Var.e = new zj6();
        rg0Var.f = new zj6();
        rg0Var.h = new LongSparseLongArray();
        rg0Var.n = new LongSparseIntArray();
        new LongSparseIntArray();
        rg0Var.r = new LongSparseIntArray();
        rg0Var.s = new zj6();
        this.h4 = rg0Var;
        this.i4 = new w61(i);
        this.j4 = new b8c(this);
        Utilities.e.c(new oa7(this, (byte) 19));
    }

    public static int E3(ArrayList arrayList) {
        TLRPC.Message message;
        int i;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; arrayList != null && i3 < arrayList.size(); i3++) {
            s67 s67Var = (s67) arrayList.get(i3);
            if (s67Var != null && (message = s67Var.k) != null && (i = message.date) > i2) {
                i2 = i;
            }
        }
        return i2;
    }

    public static boolean G2(TLRPC.User user) {
        if (user != null && user.premium && !L2(user)) {
            return true;
        }
        return false;
    }

    public static boolean L2(TLRPC.User user) {
        if (user != null) {
            if (!user.support) {
                long j = user.id;
                if (j == 777000 || j == 333000 || j == 4240000 || j == 4244000 || j == 4245000 || j == 4246000 || j == 410000 || j == 420000 || j == 431000 || j == 431415000 || j == 434000 || j == 4243000 || j == 439000 || j == 449000 || j == 450000 || j == 452000 || j == 454000 || j == 4254000 || j == 455000 || j == 460000 || j == 470000 || j == 479000 || j == 796000 || j == 482000 || j == 490000 || j == 496000 || j == 497000 || j == 498000 || j == 4298000) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public static long Q1(TLRPC.Reaction reaction) {
        int i;
        if (reaction == null) {
            return 0L;
        }
        long j = reaction.tag_long_id;
        if (j != 0) {
            return j;
        }
        if (reaction instanceof TLRPC.TL_reactionEmoji) {
            int i2 = 0;
            String substring = Utilities.a(((TLRPC.TL_reactionEmoji) reaction).emoticon).substring(0, 16);
            int length = substring.length();
            if (length != 0) {
                if (substring.charAt(0) == '+' && length > 1) {
                    i2 = 1;
                }
                long j2 = 0;
                while (i2 < length) {
                    int digit = Character.digit(substring.charAt(i2), 16);
                    if (digit != -1) {
                        if (j2 >= 0 && j2 <= 1152921504606846975L && (i != 0 || digit <= 15)) {
                            j2 = (j2 << 4) + digit;
                            i2++;
                        } else {
                            throw new NumberFormatException("Too large for unsigned long: ".concat(substring.toString()));
                        }
                    } else {
                        throw new NumberFormatException(substring.toString());
                    }
                }
                reaction.tag_long_id = j2;
                return j2;
            }
            throw new NumberFormatException("empty string");
        } else if (!(reaction instanceof TLRPC.TL_reactionCustomEmoji)) {
            return 0L;
        } else {
            long j3 = ((TLRPC.TL_reactionCustomEmoji) reaction).document_id;
            reaction.tag_long_id = j3;
            return j3;
        }
    }

    public static boolean R2(TLRPC.UserFull userFull) {
        if (userFull != null) {
            if (!userFull.noforwards_peer_enabled && !userFull.noforwards_my_enabled) {
                return false;
            }
            return true;
        }
        return false;
    }

    public static long T1(TLRPC.Update update) {
        if (update instanceof TL_update.TL_updateNewChannelMessage) {
            return ((TL_update.TL_updateNewChannelMessage) update).message.peer_id.channel_id;
        }
        if (update instanceof TL_update.TL_updateEditChannelMessage) {
            return ((TL_update.TL_updateEditChannelMessage) update).message.peer_id.channel_id;
        }
        if (update instanceof TL_update.TL_updateReadChannelOutbox) {
            return ((TL_update.TL_updateReadChannelOutbox) update).channel_id;
        }
        if (update instanceof TL_update.TL_updateChannelMessageViews) {
            return ((TL_update.TL_updateChannelMessageViews) update).channel_id;
        }
        if (update instanceof TL_update.TL_updateChannelMessageForwards) {
            return ((TL_update.TL_updateChannelMessageForwards) update).channel_id;
        }
        if (update instanceof TL_update.TL_updateChannelTooLong) {
            return ((TL_update.TL_updateChannelTooLong) update).channel_id;
        }
        if (update instanceof TL_update.TL_updateChannelReadMessagesContents) {
            return ((TL_update.TL_updateChannelReadMessagesContents) update).channel_id;
        }
        if (update instanceof TL_update.TL_updateChannelAvailableMessages) {
            return ((TL_update.TL_updateChannelAvailableMessages) update).channel_id;
        }
        if (update instanceof TL_update.TL_updateChannel) {
            return ((TL_update.TL_updateChannel) update).channel_id;
        }
        if (update instanceof TL_update.TL_updateChannelWebPage) {
            return ((TL_update.TL_updateChannelWebPage) update).channel_id;
        }
        if (update instanceof TL_update.TL_updateDeleteChannelMessages) {
            return ((TL_update.TL_updateDeleteChannelMessages) update).channel_id;
        }
        if (update instanceof TL_update.TL_updateReadChannelInbox) {
            return ((TL_update.TL_updateReadChannelInbox) update).channel_id;
        }
        if (update instanceof TL_update.TL_updatePinnedForumTopic) {
            return ((TL_update.TL_updatePinnedForumTopic) update).peer.channel_id;
        }
        if (update instanceof TL_update.TL_updatePinnedForumTopics) {
            return ((TL_update.TL_updatePinnedForumTopics) update).peer.channel_id;
        }
        if (update instanceof TL_update.TL_updateReadChannelDiscussionInbox) {
            return ((TL_update.TL_updateReadChannelDiscussionInbox) update).channel_id;
        }
        if (update instanceof TL_update.TL_updateReadChannelDiscussionOutbox) {
            return ((TL_update.TL_updateReadChannelDiscussionOutbox) update).channel_id;
        }
        if (update instanceof TL_update.TL_updateChannelUserTyping) {
            return ((TL_update.TL_updateChannelUserTyping) update).channel_id;
        }
        if (update instanceof TL_update.TL_updatePinnedChannelMessages) {
            return ((TL_update.TL_updatePinnedChannelMessages) update).channel_id;
        }
        if (update instanceof TL_update.TL_updateChannelViewForumAsMessages) {
            return ((TL_update.TL_updateChannelViewForumAsMessages) update).channel_id;
        }
        if (f21.a) {
            fd4.d("trying to get unknown update channel_id for " + update);
            return 0L;
        }
        return 0L;
    }

    public static int U1(TLRPC.Update update) {
        if (update instanceof TL_update.TL_updateDeleteMessages) {
            return ((TL_update.TL_updateDeleteMessages) update).pts;
        }
        if (update instanceof TL_update.TL_updateNewChannelMessage) {
            return ((TL_update.TL_updateNewChannelMessage) update).pts;
        }
        if (update instanceof TL_update.TL_updateReadHistoryOutbox) {
            return ((TL_update.TL_updateReadHistoryOutbox) update).pts;
        }
        if (update instanceof TL_update.TL_updateNewMessage) {
            return ((TL_update.TL_updateNewMessage) update).pts;
        }
        if (update instanceof TL_update.TL_updateEditMessage) {
            return ((TL_update.TL_updateEditMessage) update).pts;
        }
        if (update instanceof TL_update.TL_updateWebPage) {
            return ((TL_update.TL_updateWebPage) update).pts;
        }
        if (update instanceof TL_update.TL_updateReadHistoryInbox) {
            return ((TL_update.TL_updateReadHistoryInbox) update).pts;
        }
        if (update instanceof TL_update.TL_updateChannelWebPage) {
            return ((TL_update.TL_updateChannelWebPage) update).pts;
        }
        if (update instanceof TL_update.TL_updateDeleteChannelMessages) {
            return ((TL_update.TL_updateDeleteChannelMessages) update).pts;
        }
        if (update instanceof TL_update.TL_updateEditChannelMessage) {
            return ((TL_update.TL_updateEditChannelMessage) update).pts;
        }
        if (update instanceof TL_update.TL_updateReadMessagesContents) {
            return ((TL_update.TL_updateReadMessagesContents) update).pts;
        }
        if (update instanceof TL_update.TL_updateChannelTooLong) {
            return ((TL_update.TL_updateChannelTooLong) update).pts;
        }
        if (update instanceof TL_update.TL_updateFolderPeers) {
            return ((TL_update.TL_updateFolderPeers) update).pts;
        }
        if (update instanceof TL_update.TL_updatePinnedChannelMessages) {
            return ((TL_update.TL_updatePinnedChannelMessages) update).pts;
        }
        if (update instanceof TL_update.TL_updatePinnedMessages) {
            return ((TL_update.TL_updatePinnedMessages) update).pts;
        }
        if (update instanceof TL_update.TL_updateMessageWidgetData) {
            return ((TL_update.TL_updateMessageWidgetData) update).pts;
        }
        return 0;
    }

    public static int V1(TLRPC.Update update) {
        if (update instanceof TL_update.TL_updateDeleteMessages) {
            return ((TL_update.TL_updateDeleteMessages) update).pts_count;
        }
        if (update instanceof TL_update.TL_updateNewChannelMessage) {
            return ((TL_update.TL_updateNewChannelMessage) update).pts_count;
        }
        if (update instanceof TL_update.TL_updateReadHistoryOutbox) {
            return ((TL_update.TL_updateReadHistoryOutbox) update).pts_count;
        }
        if (update instanceof TL_update.TL_updateNewMessage) {
            return ((TL_update.TL_updateNewMessage) update).pts_count;
        }
        if (update instanceof TL_update.TL_updateEditMessage) {
            return ((TL_update.TL_updateEditMessage) update).pts_count;
        }
        if (update instanceof TL_update.TL_updateWebPage) {
            return ((TL_update.TL_updateWebPage) update).pts_count;
        }
        if (update instanceof TL_update.TL_updateReadHistoryInbox) {
            return ((TL_update.TL_updateReadHistoryInbox) update).pts_count;
        }
        if (update instanceof TL_update.TL_updateChannelWebPage) {
            return ((TL_update.TL_updateChannelWebPage) update).pts_count;
        }
        if (update instanceof TL_update.TL_updateDeleteChannelMessages) {
            return ((TL_update.TL_updateDeleteChannelMessages) update).pts_count;
        }
        if (update instanceof TL_update.TL_updateEditChannelMessage) {
            return ((TL_update.TL_updateEditChannelMessage) update).pts_count;
        }
        if (update instanceof TL_update.TL_updateReadMessagesContents) {
            return ((TL_update.TL_updateReadMessagesContents) update).pts_count;
        }
        if (update instanceof TL_update.TL_updateFolderPeers) {
            return ((TL_update.TL_updateFolderPeers) update).pts_count;
        }
        if (update instanceof TL_update.TL_updatePinnedChannelMessages) {
            return ((TL_update.TL_updatePinnedChannelMessages) update).pts_count;
        }
        if (update instanceof TL_update.TL_updatePinnedMessages) {
            return ((TL_update.TL_updatePinnedMessages) update).pts_count;
        }
        if (update instanceof TL_update.TL_updateMessageWidgetData) {
            return ((TL_update.TL_updateMessageWidgetData) update).pts_count;
        }
        return 0;
    }

    public static int W1(TLRPC.Update update) {
        if (!(update instanceof TL_update.TL_updateNewMessage) && !(update instanceof TL_update.TL_updateReadMessagesContents) && !(update instanceof TL_update.TL_updateReadHistoryInbox) && !(update instanceof TL_update.TL_updateReadHistoryOutbox) && !(update instanceof TL_update.TL_updateDeleteMessages) && !(update instanceof TL_update.TL_updateWebPage) && !(update instanceof TL_update.TL_updateEditMessage) && !(update instanceof TL_update.TL_updateFolderPeers) && !(update instanceof TL_update.TL_updatePinnedMessages) && !(update instanceof TL_update.TL_updateMessageWidgetData)) {
            if (update instanceof TL_update.TL_updateNewEncryptedMessage) {
                return 1;
            }
            if (!(update instanceof TL_update.TL_updateNewChannelMessage) && !(update instanceof TL_update.TL_updateDeleteChannelMessages) && !(update instanceof TL_update.TL_updateEditChannelMessage) && !(update instanceof TL_update.TL_updateChannelWebPage) && !(update instanceof TL_update.TL_updatePinnedChannelMessages)) {
                return 3;
            }
            return 2;
        }
        return 0;
    }

    public static String W2(int[] iArr) {
        return (String) DesugarArrays.stream(iArr).mapToObj(new ja7((byte) 1)).collect(Collectors.joining(","));
    }

    public static String a2(TLRPC.User user) {
        String str = user.first_name;
        if (str != null && str.length() > 0) {
            return hm.A2(user.first_name);
        }
        String str2 = user.last_name;
        if (str2 != null && str2.length() > 0) {
            return hm.A2(user.last_name);
        }
        return "";
    }

    public static SharedPreferences e1() {
        return t1(0).Z3;
    }

    public static TLRPC.TL_wallPaperSettings e2(vqb vqbVar) {
        TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
        tL_wallPaperSettings.blur = vqbVar.i;
        tL_wallPaperSettings.motion = vqbVar.j;
        int i = vqbVar.d;
        if (i != 0) {
            tL_wallPaperSettings.background_color = i & 16777215;
            int i2 = tL_wallPaperSettings.flags;
            tL_wallPaperSettings.intensity = (int) (vqbVar.k * 100.0f);
            tL_wallPaperSettings.flags = i2 | 9;
        } else {
            float f = vqbVar.k;
            if (f > 0.0f) {
                tL_wallPaperSettings.intensity = (int) (f * 100.0f);
                tL_wallPaperSettings.flags |= 8;
            }
        }
        int i3 = vqbVar.e;
        if (i3 != 0) {
            tL_wallPaperSettings.second_background_color = i3 & 16777215;
            tL_wallPaperSettings.rotation = hm.q1(vqbVar.h, true);
            tL_wallPaperSettings.flags |= 16;
        }
        int i4 = vqbVar.f;
        if (i4 != 0) {
            tL_wallPaperSettings.third_background_color = i4 & 16777215;
            tL_wallPaperSettings.flags |= 32;
        }
        int i5 = vqbVar.g;
        if (i5 != 0) {
            tL_wallPaperSettings.fourth_background_color = i5 & 16777215;
            tL_wallPaperSettings.flags |= 64;
        }
        return tL_wallPaperSettings;
    }

    public static SharedPreferences f1() {
        return t1(0).Y3;
    }

    public static boolean f2(String str, ArrayList arrayList) {
        String lowerCase = str.toLowerCase();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            String lowerCase2 = ((TL_account.WebDomainException) arrayList.get(i)).domain.toLowerCase();
            if (!TextUtils.equals(lowerCase2, lowerCase)) {
                if (lowerCase.endsWith("." + lowerCase2)) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public static SharedPreferences g1() {
        return t1(0).X3;
    }

    public static void g5(String str, e eVar) {
        if (eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar.getResourceProvider(), eVar.getParentActivity());
            String M0 = nd6.M0(2131751387, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            HashMap hashMap = new HashMap();
            int i = brb.L5;
            hashMap.put("info1", Integer.valueOf(eVar.getThemedColor(i)));
            hashMap.put("info2", Integer.valueOf(eVar.getThemedColor(i)));
            alertDialog$Builder.l(2131624108, 52, eVar.getThemedColor(i), hashMap);
            ieVar.X = true;
            alertDialog$Builder.j(nd6.M0(2131751974, null), null);
            ieVar.U = str;
            eVar.showDialog(ieVar);
        }
    }

    public static TLRPC.InputChannel j1(TLRPC.Chat chat) {
        if (de2.T(chat)) {
            if (chat.access_hash == 0 && chat.fromMessageDialogId != 0 && chat.fromMessageId != 0) {
                TLRPC.TL_inputChannelFromMessage tL_inputChannelFromMessage = new TLRPC.TL_inputChannelFromMessage();
                tL_inputChannelFromMessage.channel_id = chat.id;
                tL_inputChannelFromMessage.peer = t1(aec.t0).k1(chat.fromMessageDialogId);
                tL_inputChannelFromMessage.msg_id = chat.fromMessageId;
                return tL_inputChannelFromMessage;
            }
            TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
            tL_inputChannel.channel_id = chat.id;
            tL_inputChannel.access_hash = chat.access_hash;
            return tL_inputChannel;
        }
        return new TLRPC.TL_inputChannelEmpty();
    }

    public static void k0(ArrayList arrayList, TL_account.WebDomainException webDomainException) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            if (TL_account.WebDomainException.equalsByDomain((TL_account.WebDomainException) arrayList.get(i), webDomainException)) {
                arrayList.remove(i);
                i--;
                size--;
            }
            i++;
        }
    }

    public static TLRPC.InputPeer l1(TLObject tLObject) {
        if (tLObject instanceof TLRPC.User) {
            return o1((TLRPC.User) tLObject);
        }
        if (tLObject instanceof TLRPC.Chat) {
            return m1((TLRPC.Chat) tLObject);
        }
        return null;
    }

    public static TLRPC.InputPeer m1(TLRPC.Chat chat) {
        if (de2.T(chat)) {
            if (chat != null && chat.access_hash == 0 && chat.fromMessageDialogId != 0 && chat.fromMessageId != 0) {
                TLRPC.TL_inputPeerChannelFromMessage tL_inputPeerChannelFromMessage = new TLRPC.TL_inputPeerChannelFromMessage();
                tL_inputPeerChannelFromMessage.channel_id = chat.id;
                tL_inputPeerChannelFromMessage.peer = t1(aec.t0).k1(chat.fromMessageDialogId);
                tL_inputPeerChannelFromMessage.msg_id = chat.fromMessageId;
                return tL_inputPeerChannelFromMessage;
            }
            TLRPC.TL_inputPeerChannel tL_inputPeerChannel = new TLRPC.TL_inputPeerChannel();
            tL_inputPeerChannel.channel_id = chat.id;
            tL_inputPeerChannel.access_hash = chat.access_hash;
            return tL_inputPeerChannel;
        }
        TLRPC.TL_inputPeerChat tL_inputPeerChat = new TLRPC.TL_inputPeerChat();
        tL_inputPeerChat.chat_id = chat.id;
        return tL_inputPeerChat;
    }

    public static TLRPC.InputPeer o1(TLRPC.User user) {
        if (user != null && user.access_hash == 0 && user.fromMessageDialogId != 0 && user.fromMessageId != 0) {
            TLRPC.TL_inputPeerUserFromMessage tL_inputPeerUserFromMessage = new TLRPC.TL_inputPeerUserFromMessage();
            tL_inputPeerUserFromMessage.user_id = user.id;
            tL_inputPeerUserFromMessage.peer = t1(aec.t0).k1(user.fromMessageDialogId);
            tL_inputPeerUserFromMessage.msg_id = user.fromMessageId;
            return tL_inputPeerUserFromMessage;
        }
        TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
        tL_inputPeerUser.user_id = user.id;
        tL_inputPeerUser.access_hash = user.access_hash;
        return tL_inputPeerUser;
    }

    public static TLRPC.InputMedia o5(TLRPC.MessageMedia messageMedia) {
        if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
            TLRPC.TL_inputMediaDocument tL_inputMediaDocument = new TLRPC.TL_inputMediaDocument();
            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
            tL_inputMediaDocument.id = tL_inputDocument;
            TLRPC.Document document = messageMedia.document;
            tL_inputDocument.id = document.id;
            tL_inputDocument.access_hash = document.access_hash;
            tL_inputDocument.file_reference = document.file_reference;
            return tL_inputMediaDocument;
        } else if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
            TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto = new TLRPC.TL_inputMediaPhoto();
            TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
            tL_inputMediaPhoto.id = tL_inputPhoto;
            TLRPC.Photo photo = messageMedia.photo;
            tL_inputPhoto.id = photo.id;
            tL_inputPhoto.access_hash = photo.access_hash;
            tL_inputPhoto.file_reference = photo.file_reference;
            return tL_inputMediaPhoto;
        } else {
            return null;
        }
    }

    public static TLRPC.TL_emojiStatusCollectible p0(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = new TLRPC.TL_emojiStatusCollectible();
        tL_emojiStatusCollectible.collectible_id = tL_starGiftUnique.id;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) e0b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) e0b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) e0b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        tL_emojiStatusCollectible.title = tL_starGiftUnique.title + " #" + tL_starGiftUnique.num;
        if (stargiftattributemodel != null) {
            tL_emojiStatusCollectible.document_id = stargiftattributemodel.document.id;
        }
        if (stargiftattributepattern != null) {
            tL_emojiStatusCollectible.pattern_document_id = stargiftattributepattern.document.id;
        }
        if (stargiftattributebackdrop != null) {
            tL_emojiStatusCollectible.center_color = stargiftattributebackdrop.center_color;
            tL_emojiStatusCollectible.edge_color = stargiftattributebackdrop.edge_color;
            tL_emojiStatusCollectible.text_color = stargiftattributebackdrop.text_color;
            tL_emojiStatusCollectible.pattern_color = stargiftattributebackdrop.pattern_color;
        }
        return tL_emojiStatusCollectible;
    }

    public static boolean s0(TLRPC.MessageMedia messageMedia, TLRPC.MessageMedia messageMedia2) {
        if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
            if ((messageMedia2 instanceof TLRPC.TL_messageMediaDocument) && messageMedia.document.id == messageMedia2.document.id) {
                return true;
            }
            return false;
        } else if ((messageMedia2 instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo.id == messageMedia2.photo.id) {
            return true;
        } else {
            return false;
        }
    }

    public static TLRPC.InputWallPaper s1(vqb vqbVar) {
        if (vqbVar.l > 0) {
            TLRPC.TL_inputWallPaper tL_inputWallPaper = new TLRPC.TL_inputWallPaper();
            tL_inputWallPaper.id = vqbVar.l;
            tL_inputWallPaper.access_hash = vqbVar.m;
            return tL_inputWallPaper;
        }
        TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
        tL_inputWallPaperSlug.slug = vqbVar.c;
        return tL_inputWallPaperSlug;
    }

    public static void t0(long j, TLObject tLObject, ArrayList arrayList) {
        int i = 0;
        if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            if (user.access_hash == 0 && user.fromMessageDialogId == 0 && arrayList != null) {
                while (i < arrayList.size()) {
                    TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
                    if (fh3.n(message.from_id) == user.id) {
                        user.fromMessageDialogId = j;
                        user.fromMessageId = message.id;
                        return;
                    }
                    i++;
                }
            }
        } else if (tLObject instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
            if (chat.access_hash == 0 && chat.fromMessageDialogId == 0 && arrayList != null) {
                while (i < arrayList.size()) {
                    TLRPC.Message message2 = (TLRPC.Message) arrayList.get(i);
                    if (fh3.n(message2.from_id) == (-chat.id)) {
                        chat.fromMessageDialogId = j;
                        chat.fromMessageId = message2.id;
                        return;
                    }
                    i++;
                }
            }
        }
    }

    public static ye7 t1(int i) {
        ye7 ye7Var;
        ye7 ye7Var2 = v5[i];
        if (ye7Var2 == null) {
            synchronized (w5[i]) {
                ye7Var = v5[i];
                if (ye7Var == null) {
                    ye7[] ye7VarArr = v5;
                    ye7 ye7Var3 = new ye7(i);
                    ye7VarArr[i] = ye7Var3;
                    ye7Var = ye7Var3;
                }
            }
            return ye7Var;
        }
        return ye7Var2;
    }

    public static SharedPreferences x1(int i) {
        return t1(i).X3;
    }

    public static ArrayList y0(TLRPC.Updates updates, Class cls) {
        ArrayList arrayList = new ArrayList();
        if (updates != null) {
            if (cls.isInstance(updates.update)) {
                arrayList.add((TLRPC.Update) cls.cast(updates.update));
            }
            if (updates.updates != null) {
                for (int i = 0; i < updates.updates.size(); i++) {
                    TLRPC.Update update = updates.updates.get(i);
                    if (cls.isInstance(update)) {
                        arrayList.add((TLRPC.Update) cls.cast(update));
                    }
                }
            }
        }
        return arrayList;
    }

    public static ArrayList z0(TLRPC.Updates updates, Class cls) {
        ArrayList arrayList = new ArrayList();
        if (updates != null) {
            if (cls.isInstance(updates.update)) {
                TLRPC.Update update = updates.update;
                updates.update = null;
                arrayList.add((TLRPC.Update) cls.cast(update));
            }
            if (updates.updates != null) {
                int i = 0;
                while (i < updates.updates.size()) {
                    if (cls.isInstance(updates.updates.get(i))) {
                        arrayList.add((TLRPC.Update) cls.cast(updates.updates.remove(i)));
                        i--;
                    }
                    i++;
                }
            }
        }
        return arrayList;
    }

    public final void A(long j, String str, yo2 yo2Var) {
        TLRPC.TL_messages_editChatTitle tL_messages_editChatTitle;
        if (de2.S(this.currentAccount, j)) {
            TLRPC.TL_channels_editTitle tL_channels_editTitle = new TLRPC.TL_channels_editTitle();
            tL_channels_editTitle.channel = i1(j);
            tL_channels_editTitle.title = str;
            tL_messages_editChatTitle = tL_channels_editTitle;
        } else {
            TLRPC.TL_messages_editChatTitle tL_messages_editChatTitle2 = new TLRPC.TL_messages_editChatTitle();
            tL_messages_editChatTitle2.chat_id = j;
            tL_messages_editChatTitle2.title = str;
            tL_messages_editChatTitle = tL_messages_editChatTitle2;
        }
        getConnectionsManager().sendRequest(tL_messages_editChatTitle, new sx3(this, yo2Var, (byte) 29), 64);
    }

    public final void A0() {
        nh7 messagesStorage = getMessagesStorage();
        messagesStorage.I();
        int i = messagesStorage.w;
        nh7 messagesStorage2 = getMessagesStorage();
        messagesStorage2.I();
        int i2 = messagesStorage2.r;
        nh7 messagesStorage3 = getMessagesStorage();
        messagesStorage3.I();
        int i3 = messagesStorage3.n;
        nh7 messagesStorage4 = getMessagesStorage();
        messagesStorage4.I();
        B4(true, i, i2, i3, messagesStorage4.s);
        nr7 notificationsController = getNotificationsController();
        notificationsController.getClass();
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        nr7.l0.c(new ar7(notificationsController, (byte) 7));
    }

    public final String A1(long j) {
        return B1(j, false);
    }

    public final boolean A2(TLRPC.Chat chat, TLRPC.User user) {
        TLRPC.ChatParticipants chatParticipants;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        if (chat != null && user != null) {
            if (nec.D(user)) {
                return !de2.r0(chat);
            }
            TLRPC.ChatFull O0 = O0(chat.id);
            if (O0 != null && (chatParticipants = O0.participants) != null && (arrayList = chatParticipants.participants) != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.ChatParticipant chatParticipant = arrayList.get(i);
                    if (chatParticipant != null && chatParticipant.user_id == user.id) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void A3(s67 s67Var) {
        if (s67Var.r1) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (s67Var.k.mentioned) {
            nh7 messagesStorage = getMessagesStorage();
            messagesStorage.a.c(new eg7(messagesStorage, s67Var.e1(), -s67Var.k.peer_id.channel_id, s67.B0(s67Var.k), (byte) 0));
        }
        arrayList.add(Integer.valueOf(s67Var.e1()));
        long B0 = s67.B0(s67Var.k);
        getMessagesStorage().S0(0, 0, B0, arrayList);
        getNotificationCenter().k(op7.C0, Long.valueOf(B0), arrayList);
        int e1 = s67Var.e1();
        TLRPC.Message message = s67Var.k;
        if (e1 < 0) {
            y3(s67.B0(message), Integer.MIN_VALUE, s67Var.k.random_id);
        } else if (message.peer_id.channel_id != 0) {
            TLRPC.TL_channels_readMessageContents tL_channels_readMessageContents = new TLRPC.TL_channels_readMessageContents();
            tL_channels_readMessageContents.channel = i1(s67Var.k.peer_id.channel_id);
            tL_channels_readMessageContents.id.add(Integer.valueOf(s67Var.e1()));
            getConnectionsManager().sendRequest(tL_channels_readMessageContents, new dg2((byte) 0));
        } else {
            TLRPC.TL_messages_readMessageContents tL_messages_readMessageContents = new TLRPC.TL_messages_readMessageContents();
            tL_messages_readMessageContents.id.add(Integer.valueOf(s67Var.e1()));
            getConnectionsManager().sendRequest(tL_messages_readMessageContents, new k97(this, (byte) 1));
        }
    }

    public final void A4(long j, TLRPC.User user, TLRPC.Chat chat, TLRPC.EncryptedChat encryptedChat, boolean z) {
        if (user != null || chat != null || encryptedChat != null) {
            SharedPreferences.Editor edit = this.X3.edit();
            edit.putInt("dialog_bar_vis3" + j, 3);
            edit.commit();
            if (fh3.B(j)) {
                if (encryptedChat != null && encryptedChat.access_hash != 0) {
                    TLRPC.TL_messages_reportEncryptedSpam tL_messages_reportEncryptedSpam = new TLRPC.TL_messages_reportEncryptedSpam();
                    TLRPC.TL_inputEncryptedChat tL_inputEncryptedChat = new TLRPC.TL_inputEncryptedChat();
                    tL_messages_reportEncryptedSpam.peer = tL_inputEncryptedChat;
                    tL_inputEncryptedChat.chat_id = encryptedChat.id;
                    tL_inputEncryptedChat.access_hash = encryptedChat.access_hash;
                    getConnectionsManager().sendRequest(tL_messages_reportEncryptedSpam, new dg2((byte) 0), 2);
                }
            } else if (z) {
                TL_account.reportPeer reportpeer = new TL_account.reportPeer();
                if (chat != null) {
                    reportpeer.peer = k1(-chat.id);
                } else if (user != null) {
                    reportpeer.peer = k1(user.id);
                }
                reportpeer.message = "";
                reportpeer.reason = new TLRPC.TL_inputReportReasonGeoIrrelevant();
                getConnectionsManager().sendRequest(reportpeer, new dg2((byte) 0), 2);
            } else {
                TLRPC.TL_messages_reportSpam tL_messages_reportSpam = new TLRPC.TL_messages_reportSpam();
                if (chat != null) {
                    tL_messages_reportSpam.peer = k1(-chat.id);
                } else if (user != null) {
                    tL_messages_reportSpam.peer = k1(user.id);
                }
                getConnectionsManager().sendRequest(tL_messages_reportSpam, new dg2((byte) 0), 2);
            }
        }
    }

    public final boolean A5(int r30, long r31, java.util.ArrayList r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye7.A5(int, long, java.util.ArrayList):boolean");
    }

    public final void B() {
        if (!this.h0 && P1().h.isEmpty()) {
            u4(1);
        } else {
            boolean[] zArr = {false};
            q0(1, zArr);
            if (zArr[0]) {
                i5(null);
                getNotificationCenter().k(op7.r, new Object[0]);
            }
        }
        getNotificationCenter().k(2, 0);
    }

    public final void B0(long j, boolean z) {
        TLRPC.Chat N0 = N0(Long.valueOf(j));
        if (N0 != null && de2.S(this.currentAccount, j)) {
            if ((!de2.r0(N0) || z) && !N0.creator && !de2.p0(N0)) {
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.flags = 256;
                int i = getUserConfig().i();
                tL_messageService.id = i;
                tL_messageService.local_id = i;
                if ((N0 instanceof TLRPC.TL_channel) && !z) {
                    tL_messageService.date = N0.date;
                } else {
                    tL_messageService.date = getConnectionsManager().getCurrentTime();
                }
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_messageService.from_id = tL_peerUser;
                tL_peerUser.user_id = getUserConfig().e();
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                tL_messageService.peer_id = tL_peerChannel;
                tL_peerChannel.channel_id = j;
                tL_messageService.dialog_id = -j;
                tL_messageService.post = true;
                TLRPC.TL_messageActionChatAddUser tL_messageActionChatAddUser = new TLRPC.TL_messageActionChatAddUser();
                tL_messageService.action = tL_messageActionChatAddUser;
                tL_messageActionChatAddUser.users.add(Long.valueOf(getUserConfig().e()));
                getUserConfig().u(false);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(tL_messageService);
                arrayList.add(new s67(this.currentAccount, tL_messageService, true, false));
                getMessagesStorage().k1(arrayList2, true, true, false, 0, false, 0, 0L);
                hm.c3(new s97(this, j, arrayList, (byte) 3));
            }
        }
    }

    public final String B1(long j, boolean z) {
        String str;
        if (j >= 0) {
            TLRPC.User Y1 = Y1(Long.valueOf(j));
            if (z) {
                return hm.C2(hm.A2(nec.k(Y1, true)));
            }
            return hm.C2(hm.A2(nec.r(Y1)));
        }
        TLRPC.Chat N0 = N0(Long.valueOf(-j));
        if (N0 == null) {
            str = "";
        } else {
            str = N0.title;
        }
        return hm.C2(hm.A2(str));
    }

    public final boolean B2(TLRPC.Dialog dialog, long j) {
        long j2;
        HashMap hashMap = this.q4;
        if (!hashMap.isEmpty()) {
            if (!hashMap.containsKey(Long.valueOf(dialog.id)) && !hashMap.containsKey(Long.valueOf(j))) {
                if (dialog instanceof TLRPC.TL_dialogCommunity) {
                    for (Long l : hashMap.keySet()) {
                        if (l.longValue() > 0) {
                            TLRPC.User Y1 = Y1(l);
                            if (Y1 != null) {
                                j2 = Y1.linked_community_id;
                            }
                            j2 = 0;
                        } else {
                            TLRPC.Chat N0 = N0(Long.valueOf(-l.longValue()));
                            if (N0 != null) {
                                j2 = N0.linked_community_id;
                            }
                            j2 = 0;
                        }
                        if (j2 != 0 && (-j2) == dialog.id) {
                            return true;
                        }
                    }
                    return false;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void B3(long j, long j2) {
        long j3;
        ArrayList l;
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        s1c s1cVar = this.h4;
        if (i == 0) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) this.R.f(j);
            if (dialog != null) {
                dialog.unread_poll_votes_count = 0;
            }
            if ((w2(j) || D2(j)) && (l = s1cVar.l((j3 = -j))) != null) {
                for (int i2 = 0; i2 < l.size(); i2++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) l.get(i2);
                    if (tL_forumTopic != null) {
                        tL_forumTopic.unread_poll_votes_count = 0;
                    }
                }
                s1cVar.y(j3, true);
            }
        } else {
            long j4 = -j;
            TLRPC.TL_forumTopic f = s1cVar.f(j4, j2);
            if (f != null && f.unread_poll_votes_count > 0) {
                f.unread_poll_votes_count = 0;
                s1cVar.y(j4, true);
            }
        }
        getMessagesStorage().j2(0, j, j2, false);
        TLRPC.TL_messages_readPollVotes tL_messages_readPollVotes = new TLRPC.TL_messages_readPollVotes();
        tL_messages_readPollVotes.peer = k1(j);
        if (i != 0 && !C2(j)) {
            tL_messages_readPollVotes.top_msg_id = (int) j2;
            tL_messages_readPollVotes.flags |= 1;
        }
        getConnectionsManager().sendRequest(tL_messages_readPollVotes, new dg2((byte) 0));
        op7.f(this.currentAccount).k(2, 1048576);
    }

    public final void B4(boolean r23, final int r24, final int r25, final int r26, final int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye7.B4(boolean, int, int, int, int):void");
    }

    public final void B5(boolean z) {
        if (this.G0.isEmpty()) {
            return;
        }
        if (!z) {
            if (!((ee7) this.G0.get(0)).d()) {
                int i = 1;
                while (true) {
                    if (i >= this.G0.size()) {
                        break;
                    } else if (((ee7) this.G0.get(i)).d()) {
                        this.G0.add(0, (ee7) this.G0.remove(i));
                        break;
                    } else {
                        i++;
                    }
                }
            }
            r3();
        } else {
            for (int i2 = 0; i2 < this.G0.size(); i2++) {
                ((ee7) this.G0.get(i2)).p = false;
            }
        }
        getMessagesStorage().z1();
        getNotificationCenter().k(op7.N2, new Object[0]);
        P1().x.b();
    }

    public final boolean C(Bundle bundle, e eVar, s67 s67Var, dr1 dr1Var) {
        TLRPC.User user;
        TLRPC.Chat chat;
        String F1;
        ie ieVar;
        TLRPC.TL_messages_getMessages tL_messages_getMessages;
        if (eVar != null) {
            long j = bundle.getLong("user_id", 0L);
            long j2 = bundle.getLong("chat_id", 0L);
            int i = bundle.getInt("message_id", 0);
            if (j != 0) {
                user = Y1(Long.valueOf(j));
                chat = null;
            } else if (j2 != 0) {
                chat = N0(Long.valueOf(j2));
                user = null;
            } else {
                user = null;
                chat = null;
            }
            if (user != null || chat != null) {
                if (chat != null) {
                    F1 = F1(chat.restriction_reason);
                } else {
                    F1 = F1(user.restriction_reason);
                }
                if (F1 != null) {
                    g5(F1, eVar);
                    return false;
                } else if (i != 0 && s67Var != null && chat != null && chat.access_hash == 0) {
                    long B0 = s67.B0(s67Var.k);
                    if (!fh3.B(B0)) {
                        if (dr1Var != null) {
                            dr1Var.d();
                            ieVar = null;
                        } else {
                            ieVar = new ie(3, null, eVar.getParentActivity());
                        }
                        int i2 = (B0 > 0L ? 1 : (B0 == 0L ? 0 : -1));
                        if (i2 < 0) {
                            chat = N0(Long.valueOf(-B0));
                        }
                        if (i2 <= 0 && de2.T(chat)) {
                            TLRPC.Chat N0 = N0(Long.valueOf(-B0));
                            TLRPC.TL_channels_getMessages tL_channels_getMessages = new TLRPC.TL_channels_getMessages();
                            tL_channels_getMessages.channel = j1(N0);
                            tL_channels_getMessages.id.add(Integer.valueOf(s67Var.e1()));
                            tL_messages_getMessages = tL_channels_getMessages;
                        } else {
                            TLRPC.TL_messages_getMessages tL_messages_getMessages2 = new TLRPC.TL_messages_getMessages();
                            tL_messages_getMessages2.id.add(Integer.valueOf(s67Var.e1()));
                            tL_messages_getMessages = tL_messages_getMessages2;
                        }
                        int sendRequest = getConnectionsManager().sendRequest(tL_messages_getMessages, new io0(this, (Object) ieVar, (Object) dr1Var, (Object) eVar, (Object) bundle, (byte) 11));
                        if (ieVar != null) {
                            ieVar.setOnCancelListener(new fg(this, sendRequest, eVar, (byte) 2));
                            eVar.setVisibleDialog(ieVar);
                            ieVar.show();
                            return false;
                        }
                        dr1Var.b = new d85(this, sendRequest, eVar, (byte) 12);
                        dr1Var.d();
                        return false;
                    }
                    return true;
                } else if (i != 0 && s67Var != null && dr1Var != null) {
                    dr1Var.d();
                    dr1Var.b = r0(-j2, i, new wn3(dr1Var, eVar, bundle, (byte) 21));
                    return false;
                } else {
                    return true;
                }
            }
            return true;
        }
        return true;
    }

    public final String C0(long j, long j2) {
        TLRPC.ChannelParticipant channelParticipant;
        TLRPC.ChannelParticipant channelParticipant2;
        if (j == j2) {
            return "";
        }
        zj6 zj6Var = (zj6) this.q1.f(j);
        if (zj6Var != null && (channelParticipant2 = (TLRPC.ChannelParticipant) zj6Var.f(j2)) != null) {
            String str = channelParticipant2.rank;
            if (str != null) {
                return str;
            }
            if (channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator) {
                return nd6.M0(2131752140, null);
            }
            if (channelParticipant2 instanceof TLRPC.TL_channelParticipantAdmin) {
                return nd6.M0(2131752141, null);
            }
        }
        TLRPC.ChatFull O0 = O0(j);
        if (O0 != null && O0.participants != null) {
            int i = 0;
            while (true) {
                if (i >= O0.participants.participants.size()) {
                    break;
                }
                TLRPC.ChatParticipant chatParticipant = O0.participants.participants.get(i);
                if (chatParticipant.user_id == j2) {
                    String str2 = chatParticipant.rank;
                    if (str2 != null) {
                        return str2;
                    }
                    if ((chatParticipant instanceof TLRPC.TL_chatChannelParticipant) && (channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant) != null) {
                        return channelParticipant.rank;
                    }
                    if (chatParticipant instanceof TLRPC.TL_chatParticipantCreator) {
                        return nd6.M0(2131752140, null);
                    }
                    if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                        return nd6.M0(2131752141, null);
                    }
                } else {
                    i++;
                }
            }
        }
        return null;
    }

    public final TLRPC.PeerSettings C1(long j) {
        TLRPC.PeerSettings peerSettings;
        TLRPC.UserFull Z1 = Z1(j);
        if (Z1 != null && (peerSettings = Z1.settings) != null) {
            return peerSettings;
        }
        return (TLRPC.PeerSettings) this.g1.f(j);
    }

    public final boolean C2(long j) {
        TLRPC.Chat N0 = N0(Long.valueOf(-j));
        if (N0 != null && N0.monoforum) {
            return true;
        }
        return false;
    }

    public final void C3(long j, long j2) {
        long j3;
        ArrayList l;
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        s1c s1cVar = this.h4;
        if (i == 0) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) this.R.f(j);
            if (dialog != null) {
                dialog.unread_reactions_count = 0;
            }
            if ((w2(j) || D2(j)) && (l = s1cVar.l((j3 = -j))) != null) {
                for (int i2 = 0; i2 < l.size(); i2++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) l.get(i2);
                    if (tL_forumTopic != null) {
                        tL_forumTopic.unread_reactions_count = 0;
                    }
                }
                s1cVar.y(j3, true);
            }
        } else {
            long j4 = -j;
            TLRPC.TL_forumTopic f = s1cVar.f(j4, j2);
            if (f != null && f.unread_reactions_count > 0) {
                f.unread_reactions_count = 0;
                s1cVar.y(j4, true);
            }
        }
        getMessagesStorage().k2(0, j, j2, false);
        TLRPC.TL_messages_readReactions tL_messages_readReactions = new TLRPC.TL_messages_readReactions();
        tL_messages_readReactions.peer = k1(j);
        if (i != 0) {
            if (C2(j)) {
                tL_messages_readReactions.saved_peer_id = k1(j2);
                tL_messages_readReactions.flags |= 2;
            } else {
                tL_messages_readReactions.top_msg_id = (int) j2;
                tL_messages_readReactions.flags |= 1;
            }
        }
        getConnectionsManager().sendRequest(tL_messages_readReactions, new dg2((byte) 0));
        op7.f(this.currentAccount).k(2, 1048576);
    }

    public final boolean C4(long j) {
        if (j != 0 && hm.O1()) {
            Long valueOf = Long.valueOf(j);
            HashMap hashMap = this.q4;
            Integer num = (Integer) hashMap.get(valueOf);
            if (num != null) {
                hashMap.put(Long.valueOf(j), Integer.valueOf(num.intValue() + 1));
                return true;
            } else if (t2((TLRPC.Dialog) this.R.f(j))) {
                hashMap.put(Long.valueOf(j), 1);
                return true;
            } else {
                return false;
            }
        }
        return false;
    }

    public final void C5() {
        Iterator it;
        Iterator it2;
        boolean z;
        String M0;
        String M02;
        String str;
        int i;
        String M03;
        String M04;
        String M05;
        int i2;
        String M06;
        int i3;
        String a0;
        zj6 zj6Var = new zj6();
        zj6 zj6Var2 = new zj6();
        Iterator it3 = this.W.entrySet().iterator();
        while (true) {
            int i4 = 1;
            if (it3.hasNext()) {
                Map.Entry entry = (Map.Entry) it3.next();
                Long l = (Long) entry.getKey();
                boolean B = fh3.B(l.longValue());
                Iterator it4 = ((ConcurrentHashMap) entry.getValue()).entrySet().iterator();
                while (it4.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it4.next();
                    Integer num = (Integer) entry2.getKey();
                    ArrayList arrayList = (ArrayList) entry2.getValue();
                    zj6 zj6Var3 = new zj6();
                    zj6 zj6Var4 = new zj6();
                    zj6Var.k(l.longValue(), zj6Var3);
                    zj6Var2.k(l.longValue(), zj6Var4);
                    if (l.longValue() <= 0 && !B && arrayList.size() != i4) {
                        StringBuilder sb = new StringBuilder();
                        int size = arrayList.size();
                        int i5 = 0;
                        int i6 = 0;
                        while (true) {
                            if (i5 < size) {
                                Object obj = arrayList.get(i5);
                                i5++;
                                it = it3;
                                it2 = it4;
                                TLRPC.User Y1 = Y1(Long.valueOf(((qe7) obj).b));
                                if (Y1 != null) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(a2(Y1));
                                    i6++;
                                }
                                i3 = i6;
                                if (i3 == 2) {
                                    break;
                                }
                                i6 = i3;
                                it3 = it;
                                it4 = it2;
                            } else {
                                it = it3;
                                it2 = it4;
                                i3 = i6;
                                break;
                            }
                        }
                        if (sb.length() != 0) {
                            if (i3 == 1) {
                                a0 = nd6.a0("IsTypingGroup", null, 2131748810, sb.toString());
                            } else if (arrayList.size() > 2) {
                                try {
                                    a0 = String.format(nd6.J0(arrayList.size() - 2, "AndMoreTypingGroup"), sb.toString(), Integer.valueOf(arrayList.size() - 2));
                                } catch (Exception unused) {
                                    a0 = "LOC_ERR: AndMoreTypingGroup";
                                }
                            } else {
                                a0 = nd6.a0("AreTypingGroup", null, 2131754082, sb.toString());
                            }
                            str = a0;
                            i2 = 0;
                        } else {
                            i2 = 0;
                            str = null;
                        }
                    } else {
                        it = it3;
                        it2 = it4;
                        qe7 qe7Var = (qe7) arrayList.get(0);
                        TLRPC.User Y12 = Y1(Long.valueOf(qe7Var.b));
                        if (Y12 != null) {
                            if (l.longValue() < 0 && !B) {
                                z = true;
                            } else {
                                z = false;
                            }
                            TLRPC.SendMessageAction sendMessageAction = qe7Var.c;
                            if (sendMessageAction instanceof TLRPC.TL_sendMessageRecordAudioAction) {
                                if (z) {
                                    M06 = nd6.a0("IsRecordingAudio", null, 2131748821, a2(Y12));
                                } else {
                                    M06 = nd6.M0(2131746046, null);
                                }
                                str = M06;
                                i = 1;
                            } else {
                                if (sendMessageAction instanceof TLRPC.TL_sendMessageRecordRoundAction) {
                                    if (z) {
                                        M05 = nd6.a0("IsRecordingRound", null, 2131748820, a2(Y12));
                                    } else {
                                        M05 = nd6.M0(2131746045, null);
                                    }
                                    str = M05;
                                } else if (sendMessageAction instanceof TLRPC.TL_sendMessageUploadRoundAction) {
                                    if (z) {
                                        str = nd6.a0("IsSendingVideo", null, 2131748812, a2(Y12));
                                    } else {
                                        str = nd6.M0(2131745271, null);
                                    }
                                } else {
                                    if (sendMessageAction instanceof TLRPC.TL_sendMessageUploadAudioAction) {
                                        if (z) {
                                            M04 = nd6.a0("IsSendingAudio", null, 2131748816, a2(Y12));
                                        } else {
                                            M04 = nd6.M0(2131745278, null);
                                        }
                                    } else if (sendMessageAction instanceof TLRPC.TL_sendMessageUploadVideoAction) {
                                        if (z) {
                                            M04 = nd6.a0("IsSendingVideo", null, 2131748812, a2(Y12));
                                        } else {
                                            M04 = nd6.M0(2131745271, null);
                                        }
                                    } else if (sendMessageAction instanceof TLRPC.TL_sendMessageRecordVideoAction) {
                                        if (z) {
                                            M04 = nd6.a0("IsRecordingVideo", null, 2131748819, a2(Y12));
                                        } else {
                                            M04 = nd6.M0(2131746042, null);
                                        }
                                    } else if (sendMessageAction instanceof TLRPC.TL_sendMessageUploadDocumentAction) {
                                        if (z) {
                                            M04 = nd6.a0("IsSendingFile", null, 2131748815, a2(Y12));
                                        } else {
                                            M04 = nd6.M0(2131745277, null);
                                        }
                                    } else if (sendMessageAction instanceof TLRPC.TL_sendMessageUploadPhotoAction) {
                                        if (z) {
                                            M04 = nd6.a0("IsSendingPhoto", null, 2131748813, a2(Y12));
                                        } else {
                                            M04 = nd6.M0(2131745274, null);
                                        }
                                    } else if (sendMessageAction instanceof TLRPC.TL_sendMessageGamePlayAction) {
                                        if (z) {
                                            M03 = nd6.a0("IsSendingGame", null, 2131748814, a2(Y12));
                                        } else {
                                            M03 = nd6.M0(2131745276, null);
                                        }
                                        i = 3;
                                        str = M03;
                                    } else {
                                        if (sendMessageAction instanceof TLRPC.TL_sendMessageGeoLocationAction) {
                                            if (z) {
                                                M0 = nd6.a0("IsSelectingLocation", null, 2131748817, a2(Y12));
                                            } else {
                                                M0 = nd6.M0(2131745342, null);
                                            }
                                        } else if (sendMessageAction instanceof TLRPC.TL_sendMessageChooseContactAction) {
                                            if (z) {
                                                M0 = nd6.a0("IsSelectingContact", null, 2131748818, a2(Y12));
                                            } else {
                                                M0 = nd6.M0(2131745343, null);
                                            }
                                        } else {
                                            if (sendMessageAction instanceof TLRPC.TL_sendMessageEmojiInteractionSeen) {
                                                String str2 = ((TLRPC.TL_sendMessageEmojiInteractionSeen) sendMessageAction).emoticon;
                                                if (z) {
                                                    M02 = nd6.a0("IsEnjoyngAnimations", null, 2131748822, a2(Y12), str2);
                                                } else {
                                                    M02 = nd6.a0("EnjoyngAnimations", null, 2131751058, str2);
                                                }
                                            } else if (sendMessageAction instanceof TLRPC.TL_sendMessageChooseStickerAction) {
                                                if (z) {
                                                    M02 = nd6.a0("IsChoosingSticker", null, 2131748823, a2(Y12));
                                                } else {
                                                    M02 = nd6.M0(2131752039, null);
                                                }
                                            } else if (z) {
                                                M0 = nd6.a0("IsTypingGroup", null, 2131748810, a2(Y12));
                                            } else {
                                                M0 = nd6.M0(2131743541, null);
                                            }
                                            str = M02;
                                            i = 5;
                                        }
                                        str = M0;
                                        i = 0;
                                    }
                                    str = M04;
                                    i = 2;
                                }
                                i = 4;
                            }
                            i2 = i;
                        } else {
                            it3 = it;
                            it4 = it2;
                            i4 = 1;
                        }
                    }
                    if (str != null) {
                        Paint paint = brb.F0;
                        if (paint == null) {
                            paint = new Paint();
                            paint.setTypeface(hm.o());
                            paint.setTextSize(hm.L(14.0f));
                        }
                        zj6Var3.k(num.intValue(), uw3.m(str, paint.getFontMetricsInt(), false, null, 0));
                        zj6Var4.k(num.intValue(), Integer.valueOf(i2));
                    }
                    it3 = it;
                    it4 = it2;
                    i4 = 1;
                }
            } else {
                this.c0 = zj6Var.m();
                hm.c3(new g97(this, zj6Var, zj6Var2, (byte) 1));
                return;
            }
        }
    }

    public final void D(long j, String str) {
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1809401834:
                if (str.equals("USER_BANNED_IN_CHANNEL")) {
                    c = 0;
                    break;
                }
                break;
            case -795226617:
                if (str.equals("CHANNEL_PRIVATE")) {
                    c = 1;
                    break;
                }
                break;
            case -471086771:
                if (str.equals("CHANNEL_PUBLIC_GROUP_NA")) {
                    c = 2;
                    break;
                }
                break;
        }
        int i = op7.U;
        switch (c) {
            case 0:
                getNotificationCenter().k(i, Long.valueOf(j), 2);
                return;
            case 1:
                getNotificationCenter().k(i, Long.valueOf(j), 0);
                return;
            case 2:
                getNotificationCenter().k(i, Long.valueOf(j), 1);
                return;
            default:
                return;
        }
    }

    public final nc D0() {
        nc ncVar = this.l4;
        if (ncVar == null) {
            nc ncVar2 = new nc(this.currentAccount);
            this.l4 = ncVar2;
            return ncVar2;
        }
        return ncVar;
    }

    public final CharSequence D1(long j, long j2, boolean z) {
        zj6 zj6Var;
        TLRPC.User Y1;
        TLRPC.UserStatus userStatus;
        if ((z && fh3.D(j) && (Y1 = Y1(Long.valueOf(j))) != null && (userStatus = Y1.status) != null && userStatus.expires < 0) || (zj6Var = (zj6) this.X.f(j)) == null) {
            return null;
        }
        return (CharSequence) zj6Var.f(j2);
    }

    public final boolean D2(long j) {
        TLRPC.Chat N0 = N0(Long.valueOf(-j));
        if (de2.p0(N0) && de2.A(this.currentAccount, N0, 24)) {
            return true;
        }
        return false;
    }

    public final boolean D3(TLRPC.Chat chat, TLRPC.User user, TLRPC.TL_chatAdminRights tL_chatAdminRights) {
        TLRPC.ChatParticipants chatParticipants;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        TLRPC.ChannelParticipant channelParticipant;
        if (tL_chatAdminRights != null) {
            TLRPC.TL_chatAdminRights tL_chatAdminRights2 = null;
            if (chat != null && user != null) {
                if (nec.D(user)) {
                    tL_chatAdminRights2 = chat.admin_rights;
                } else {
                    TLRPC.ChatFull O0 = O0(chat.id);
                    if (O0 != null && (chatParticipants = O0.participants) != null && (arrayList = chatParticipants.participants) != null) {
                        int i = 0;
                        while (true) {
                            if (i >= arrayList.size()) {
                                break;
                            }
                            TLRPC.ChatParticipant chatParticipant = arrayList.get(i);
                            if (chatParticipant != null && chatParticipant.user_id == user.id) {
                                if ((chatParticipant instanceof TLRPC.TL_chatChannelParticipant) && (channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant) != null) {
                                    tL_chatAdminRights2 = channelParticipant.admin_rights;
                                }
                            } else {
                                i++;
                            }
                        }
                    }
                }
            }
            if ((!tL_chatAdminRights.change_info || (tL_chatAdminRights2 != null && tL_chatAdminRights2.change_info)) && ((!tL_chatAdminRights.post_messages || (tL_chatAdminRights2 != null && tL_chatAdminRights2.post_messages)) && ((!tL_chatAdminRights.edit_messages || (tL_chatAdminRights2 != null && tL_chatAdminRights2.edit_messages)) && ((!tL_chatAdminRights.delete_messages || (tL_chatAdminRights2 != null && tL_chatAdminRights2.delete_messages)) && ((!tL_chatAdminRights.ban_users || (tL_chatAdminRights2 != null && tL_chatAdminRights2.ban_users)) && ((!tL_chatAdminRights.invite_users || (tL_chatAdminRights2 != null && tL_chatAdminRights2.invite_users)) && ((!tL_chatAdminRights.pin_messages || (tL_chatAdminRights2 != null && tL_chatAdminRights2.pin_messages)) && ((!tL_chatAdminRights.add_admins || (tL_chatAdminRights2 != null && tL_chatAdminRights2.add_admins)) && ((!tL_chatAdminRights.anonymous || (tL_chatAdminRights2 != null && tL_chatAdminRights2.anonymous)) && ((!tL_chatAdminRights.manage_call || (tL_chatAdminRights2 != null && tL_chatAdminRights2.manage_call)) && ((!tL_chatAdminRights.other || (tL_chatAdminRights2 != null && tL_chatAdminRights2.other)) && (!tL_chatAdminRights.manage_linked_peers || (tL_chatAdminRights2 != null && tL_chatAdminRights2.manage_linked_peers))))))))))))) {
                if (tL_chatAdminRights.manage_topics) {
                    if (tL_chatAdminRights2 != null && tL_chatAdminRights2.manage_topics) {
                        return true;
                    }
                } else {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public final void D4(s67 s67Var) {
        long j;
        if (s67Var == null) {
            return;
        }
        nh7 messagesStorage = getMessagesStorage();
        long B0 = s67.B0(s67Var.k);
        int P0 = s67Var.P0();
        messagesStorage.getClass();
        zj6 zj6Var = new zj6(1);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(P0));
        zj6Var.k(B0, arrayList);
        messagesStorage.J(new ec7((Object) messagesStorage, (Object) zj6Var, false, (byte) 2));
        TL_ephemeral.TL_deleteMessage tL_deleteMessage = new TL_ephemeral.TL_deleteMessage();
        tL_deleteMessage.peer = k1(s67.B0(s67Var.k));
        TLRPC.Message message = s67Var.k;
        if (message != null) {
            j = message.ephemeralReceiverBotId;
        } else {
            j = 0;
        }
        tL_deleteMessage.receiver_id = p1(j);
        tL_deleteMessage.id = s67Var.P0();
        getConnectionsManager().sendRequestTyped(tL_deleteMessage, new pq0((byte) 0));
    }

    public final boolean D5(ArrayList arrayList, long j) {
        boolean z;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        ConcurrentHashMap concurrentHashMap = this.W;
        if (i > 0) {
            if (((ConcurrentHashMap) concurrentHashMap.get(Long.valueOf(j))) != null) {
                concurrentHashMap.remove(Long.valueOf(j));
                return true;
            }
        } else if (i < 0) {
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                s67 s67Var = (s67) obj;
                if (s67Var.p3() && !arrayList2.contains(Long.valueOf(s67Var.k.from_id.user_id))) {
                    arrayList2.add(Long.valueOf(s67Var.k.from_id.user_id));
                }
            }
            ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) concurrentHashMap.get(Long.valueOf(j));
            if (concurrentHashMap2 != null) {
                ArrayList arrayList3 = null;
                z = false;
                for (Map.Entry entry : concurrentHashMap2.entrySet()) {
                    Integer num = (Integer) entry.getKey();
                    ArrayList arrayList4 = (ArrayList) entry.getValue();
                    int i3 = 0;
                    while (i3 < arrayList4.size()) {
                        if (arrayList2.contains(Long.valueOf(((qe7) arrayList4.get(i3)).b))) {
                            arrayList4.remove(i3);
                            i3--;
                            if (arrayList4.isEmpty()) {
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                }
                                arrayList3.add(num);
                            }
                            z = true;
                        }
                        i3++;
                    }
                }
                if (arrayList3 != null) {
                    int size2 = arrayList3.size();
                    for (int i4 = 0; i4 < size2; i4++) {
                        concurrentHashMap2.remove(arrayList3.get(i4));
                    }
                    if (concurrentHashMap2.isEmpty()) {
                        concurrentHashMap.remove(Long.valueOf(j));
                    }
                }
            } else {
                z = false;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public final void E(long j, boolean z) {
        TLRPC.Chat N0 = N0(Long.valueOf(j));
        if (de2.T(N0) && !N0.creator) {
            zj6 zj6Var = this.R0;
            if (zj6Var.h(j) < 0) {
                if (de2.p0(N0)) {
                    z = false;
                }
                boolean z2 = z;
                zj6Var.k(j, Boolean.TRUE);
                TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                tL_channels_getParticipant.channel = i1(j);
                tL_channels_getParticipant.participant = k1(getUserConfig().e());
                getConnectionsManager().sendRequest(tL_channels_getParticipant, new ha7((byte) 0, j, this, N0, z2));
            }
        }
    }

    public final int E0() {
        int i = 0;
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.w;
            if (i < sparseArray.size()) {
                List list = (List) sparseArray.get(sparseArray.keyAt(i));
                if (list != null) {
                    i2 = list.size() + i2;
                }
                i++;
            } else {
                return i2;
            }
        }
    }

    public final Integer E1(long j, long j2) {
        zj6 zj6Var = (zj6) this.Y.f(j);
        if (zj6Var == null) {
            return null;
        }
        return (Integer) zj6Var.f(j2);
    }

    public final boolean E2(long j) {
        TLRPC.Chat chat;
        if (j < 0) {
            chat = N0(Long.valueOf(-j));
        } else {
            chat = null;
        }
        if (de2.V(chat) && chat.in_news) {
            return true;
        }
        return false;
    }

    public final boolean E4() {
        String str = this.m4.l0.f;
        int hashCode = str.hashCode();
        if (hashCode != -1609594047) {
            if (hashCode != -318452137) {
                if (hashCode == 270940796) {
                    str.equals("disabled");
                    return false;
                }
                return false;
            } else if (str.equals("premium")) {
                return getUserConfig().p();
            } else {
                return false;
            }
        } else if (str.equals("enabled")) {
            return true;
        } else {
            return false;
        }
    }

    public final void E5(long j, long j2, String str) {
        TLRPC.ChannelParticipant channelParticipant;
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        String str2 = str;
        N0(Long.valueOf(j));
        zj6 zj6Var = (zj6) this.q1.f(j);
        if (zj6Var != null && (channelParticipant = (TLRPC.ChannelParticipant) zj6Var.f(j2)) != null) {
            channelParticipant.rank = str2;
        }
        TLRPC.ChatFull O0 = O0(j);
        if (O0 != null && O0.participants != null) {
            for (int i = 0; i < O0.participants.participants.size(); i++) {
                TLRPC.ChatParticipant chatParticipant = O0.participants.participants.get(i);
                chatParticipant.setRank(j2, str2);
                if (chatParticipant.user_id == j2) {
                    if (chatParticipant instanceof TLRPC.TL_chatChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant2 = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        if (channelParticipant2 != null) {
                            channelParticipant2.rank = str2;
                        }
                    } else {
                        chatParticipant.rank = str2;
                    }
                }
            }
        }
        op7.f(this.currentAccount).k(2, 0);
        op7.f(this.currentAccount).k(op7.Y3, Long.valueOf(j), Long.valueOf(j2), str2);
        nh7 a0 = nh7.a0(this.currentAccount);
        a0.a.c(new sf7(a0, -j, j2, str2, (byte) 0));
    }

    public final void F(int i, boolean z) {
        if (i >= 0) {
            SparseArray sparseArray = this.d0;
            be7 be7Var = (be7) sparseArray.get(i);
            if (be7Var != 0) {
                if (!be7Var.a) {
                    if (System.currentTimeMillis() - be7Var.b <= this.m4.A1.f() * 1000 && !z) {
                        return;
                    }
                } else {
                    return;
                }
            }
            if (be7Var == 0) {
                be7Var = new Object();
                be7Var.a = true;
                sparseArray.put(i, be7Var);
            }
            be7Var.a = false;
            TL_chatlists.TL_chatlists_getChatlistUpdates tL_chatlists_getChatlistUpdates = new TL_chatlists.TL_chatlists_getChatlistUpdates();
            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
            tL_chatlists_getChatlistUpdates.chatlist = tL_inputChatlistDialogFilter;
            tL_inputChatlistDialogFilter.filter_id = i;
            getConnectionsManager().sendRequest(tL_chatlists_getChatlistUpdates, new ld7(this, i, be7Var, (byte) 10));
        }
    }

    public final TLRPC.messages_AvailableEffects F0() {
        if (!this.X4) {
            this.X4 = true;
            this.Z4.c(this.currentAccount, 0, new qd7(this, (byte) 0));
        }
        return this.Y4;
    }

    public final String F1(ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                TLRPC.RestrictionReason restrictionReason = (TLRPC.RestrictionReason) arrayList.get(i);
                Set set = this.L3;
                if ((set == null || !set.contains(restrictionReason.reason)) && !"sensitive".equals(restrictionReason.reason)) {
                    if (!"all".equals(restrictionReason.platform)) {
                        if ("android".equals(restrictionReason.platform) || "android-ios".equals(restrictionReason.platform) || "ios-android".equals(restrictionReason.platform)) {
                            a.t();
                            if (!f21.a()) {
                            }
                        }
                        if (!"android-all".equals(restrictionReason.platform)) {
                        }
                    }
                    return restrictionReason.text;
                }
            }
            return null;
        }
        return null;
    }

    public final boolean F2(long j) {
        if (j > 0) {
            return R2(Z1(j));
        }
        return n2(N0(Long.valueOf(-j)));
    }

    public final boolean F3() {
        String str = this.m4.n0.f;
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != -1609594047) {
                if (hashCode != -318452137) {
                    if (hashCode == 270940796) {
                        str.equals("disabled");
                        return false;
                    }
                } else if (str.equals("premium")) {
                    return getUserConfig().p();
                }
            } else if (str.equals("enabled")) {
                return true;
            }
        }
        return false;
    }

    public final void F4(Object obj, TLRPC.Document document) {
        if (obj != null && s67.s3(document, false)) {
            TLRPC.TL_messages_saveGif tL_messages_saveGif = new TLRPC.TL_messages_saveGif();
            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
            tL_messages_saveGif.id = tL_inputDocument;
            tL_inputDocument.id = document.id;
            tL_inputDocument.access_hash = document.access_hash;
            byte[] bArr = document.file_reference;
            tL_inputDocument.file_reference = bArr;
            if (bArr == null) {
                tL_inputDocument.file_reference = new byte[0];
            }
            tL_messages_saveGif.unsave = false;
            getConnectionsManager().sendRequest(tL_messages_saveGif, new e85(this, obj, tL_messages_saveGif, (byte) 18));
        }
    }

    public final void F5(long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye7.F5(long):void");
    }

    public final boolean G(boolean z) {
        zj6 zj6Var;
        int i;
        int currentTime = getConnectionsManager().getCurrentTime();
        if ((this.O1 == null && this.P1 == null) || (!z && ((i = this.N1) == 0 || i > currentTime))) {
            return false;
        }
        this.N1 = 0;
        if (this.Q1 != null && !z) {
            Utilities.d.a(this.Q1);
        }
        zj6 zj6Var2 = null;
        this.Q1 = null;
        zj6 zj6Var3 = this.O1;
        if (zj6Var3 != null) {
            zj6Var = zj6Var3.clone();
        } else {
            zj6Var = null;
        }
        zj6 zj6Var4 = this.P1;
        if (zj6Var4 != null) {
            zj6Var2 = zj6Var4.clone();
        }
        hm.c3(new g97(this, zj6Var, zj6Var2, (byte) 0));
        return true;
    }

    public final void G0(boolean z) {
        int size;
        int i;
        if (getUserConfig().o() && !this.w0) {
            this.w0 = true;
            TLRPC.TL_contacts_getBlocked tL_contacts_getBlocked = new TLRPC.TL_contacts_getBlocked();
            if (z) {
                size = 0;
            } else {
                size = this.x0.size();
            }
            tL_contacts_getBlocked.offset = size;
            if (z) {
                i = 20;
            } else {
                i = 100;
            }
            tL_contacts_getBlocked.limit = i;
            getConnectionsManager().sendRequest(tL_contacts_getBlocked, new wj1(this, z, tL_contacts_getBlocked, (byte) 8));
        }
    }

    public final gw9 G1() {
        gw9 gw9Var = this.f0;
        if (gw9Var != null) {
            return gw9Var;
        }
        synchronized (w5[this.currentAccount]) {
            gw9 gw9Var2 = this.f0;
            if (gw9Var2 != null) {
                return gw9Var2;
            }
            gw9 gw9Var3 = new gw9(this.currentAccount);
            this.f0 = gw9Var3;
            return gw9Var3;
        }
    }

    public final void G3(ee7 ee7Var) {
        for (int i = 0; i < 2; i++) {
            if (this.N[i] == ee7Var) {
                i5(null);
                getNotificationCenter().k(op7.r, Boolean.TRUE);
                return;
            }
        }
    }

    public final void G4(long j, TLRPC.PeerSettings peerSettings) {
        Object[] objArr;
        boolean z;
        int i;
        if (peerSettings == null) {
            return;
        }
        SharedPreferences sharedPreferences = this.X3;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        int i2 = 2;
        if (peerSettings.business_bot_id != 0) {
            edit.putLong(ow6.n(j, "dialog_botid"), peerSettings.business_bot_id);
            edit.putString("dialog_boturl" + j, peerSettings.business_bot_manage_url);
            String str = "dialog_botflags" + j;
            boolean z2 = peerSettings.business_bot_paused;
            if (peerSettings.business_bot_can_reply) {
                i = 2;
            } else {
                i = 0;
            }
            edit.putInt(str, (z2 ? 1 : 0) + i);
        } else {
            edit.remove("dialog_botid" + j).remove("dialog_boturl" + j).remove("dialog_botflags" + j);
        }
        edit.putLong(ow6.n(j, "dialog_bar_paying_"), peerSettings.charge_paid_message_stars);
        if (peerSettings.spam && j > 0 && !s2(j)) {
            objArr = 1;
        } else {
            objArr = null;
        }
        boolean e4 = e4(edit, j, peerSettings.spam);
        int i3 = op7.Q0;
        int i4 = op7.r;
        if (objArr == null) {
            if (sharedPreferences.getInt("dialog_bar_vis3" + j, 0) == 3) {
                edit.apply();
                if (e4) {
                    getNotificationCenter().k(i4, new Object[0]);
                }
                getNotificationCenter().k(i3, Long.valueOf(j));
                return;
            }
        }
        if (peerSettings.flags == 0) {
            z = true;
        } else {
            z = false;
        }
        if (f21.a) {
            StringBuilder o = um8.o(j, "peer settings loaded for ", " add = ");
            o.append(peerSettings.add_contact);
            o.append(" block = ");
            o.append(peerSettings.block_contact);
            o.append(" spam = ");
            o.append(peerSettings.report_spam);
            o.append(" share = ");
            o.append(peerSettings.share_contact);
            o.append(" geo = ");
            o.append(peerSettings.report_geo);
            o.append(" hide = ");
            o.append(z);
            o.append(" distance = ");
            o.append(peerSettings.geo_distance);
            o.append(" invite = ");
            o.append(peerSettings.invite_members);
            fd4.b(o.toString());
        }
        String n = ow6.n(j, "dialog_bar_vis3");
        if (z) {
            i2 = 1;
        }
        edit.putInt(n, i2);
        edit.putBoolean("dialog_bar_share" + j, peerSettings.share_contact);
        edit.putBoolean("dialog_bar_report" + j, peerSettings.report_spam);
        edit.putBoolean("dialog_bar_add" + j, peerSettings.add_contact);
        edit.putBoolean("dialog_bar_block" + j, peerSettings.block_contact);
        edit.putBoolean("dialog_bar_exception" + j, peerSettings.need_contacts_exception);
        edit.putBoolean("dialog_bar_location" + j, peerSettings.report_geo);
        edit.putBoolean("dialog_bar_archived" + j, peerSettings.autoarchived);
        edit.putBoolean("dialog_bar_invite" + j, peerSettings.invite_members);
        edit.putString("dialog_bar_chat_with_admin_title" + j, peerSettings.request_chat_title);
        edit.putBoolean("dialog_bar_chat_with_channel" + j, peerSettings.request_chat_broadcast);
        edit.putInt("dialog_bar_chat_with_date" + j, peerSettings.request_chat_date);
        if (sharedPreferences.getInt("dialog_bar_distance" + j, -1) != -2) {
            if ((peerSettings.flags & 64) != 0) {
                edit.putInt(ow6.n(j, "dialog_bar_distance"), peerSettings.geo_distance);
            } else {
                edit.remove("dialog_bar_distance" + j);
            }
        }
        if (j == getUserConfig().e()) {
            peerSettings.business_bot_id = 1271266957L;
            peerSettings.business_bot_manage_url = "https://telegram.org/";
        }
        edit.apply();
        this.g1.k(j, peerSettings);
        if (e4) {
            getNotificationCenter().k(i4, new Object[0]);
        }
        getNotificationCenter().k(i3, Long.valueOf(j));
    }

    public final void G5(HashSet hashSet) {
        F5(0L);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            F5(((Long) it.next()).longValue());
        }
    }

    public final void H(int i) {
        if (i == 0) {
            return;
        }
        nh7 messagesStorage = getMessagesStorage();
        messagesStorage.a.c(new ff7(messagesStorage, i, (byte) 0));
    }

    public final xh1 H0() {
        xh1 xh1Var = this.i0;
        if (xh1Var != null) {
            return xh1Var;
        }
        synchronized (w5[this.currentAccount]) {
            xh1 xh1Var2 = this.i0;
            if (xh1Var2 != null) {
                return xh1Var2;
            }
            xh1 xh1Var3 = new xh1(this.currentAccount);
            this.i0 = xh1Var3;
            return xh1Var3;
        }
    }

    public final se7 H1() {
        se7 se7Var = this.k5;
        if (se7Var == null) {
            se7 se7Var2 = new se7(this.currentAccount);
            this.k5 = se7Var2;
            return se7Var2;
        }
        return se7Var;
    }

    public final boolean H2(long j, boolean z) {
        TLRPC.Dialog dialog = this.q2;
        if (dialog != null && dialog.id == j) {
            if (!z || this.r2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void H3(e eVar, TLRPC.User user, String str, int i, l11 l11Var, boolean z, boolean z2) {
        if (user == null) {
            return;
        }
        boolean[] zArr = {false};
        if (l11Var != null) {
            l11Var.b = new on1(zArr, (byte) 6);
            l11Var.d();
        }
        eb7 eb7Var = new eb7(this, eVar, l11Var, zArr, user, str, z, z2, r9);
        iu6 mediaDataController = getMediaDataController();
        long j = user.id;
        HashMap hashMap = mediaDataController.y1;
        TL_bots.BotInfo botInfo = (TL_bots.BotInfo) hashMap.get(j + "_" + j);
        TL_bots.BotInfo[] botInfoArr = {botInfo};
        if (user.bot_has_main_app) {
            eb7Var.run();
        } else if (botInfo == null) {
            iu6 mediaDataController2 = getMediaDataController();
            long j2 = user.id;
            mediaDataController2.J0(j2, j2, false, i, new fb7(this, zArr, botInfoArr, user, i, eb7Var));
        } else {
            eb7Var.run();
        }
    }

    public final boolean H4(String str, SparseIntArray sparseIntArray, SharedPreferences.Editor editor, ArrayList arrayList) {
        char c;
        StringBuilder sb = new StringBuilder();
        sparseIntArray.clear();
        int i = 0;
        while (true) {
            String str2 = null;
            int i2 = 1;
            if (i < arrayList.size()) {
                if (arrayList.get(i) instanceof TLRPC.TL_jsonString) {
                    str2 = ((TLRPC.TL_jsonString) arrayList.get(i)).value;
                }
                if (str2 != null) {
                    switch (str2.hashCode()) {
                        case -2145993328:
                            if (str2.equals("animated_userpics")) {
                                c = 0;
                                break;
                            }
                            c = 65535;
                            break;
                        case -2080028929:
                            if (str2.equals("infinite_reactions")) {
                                c = 1;
                                break;
                            }
                            c = 65535;
                            break;
                        case -2022719725:
                            if (str2.equals("stories__caption")) {
                                c = 2;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1975141450:
                            if (str2.equals("away_message")) {
                                c = 3;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1953490480:
                            if (str2.equals("business_hours")) {
                                c = 4;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1952597715:
                            if (str2.equals("business_intro")) {
                                c = 5;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1949982086:
                            if (str2.equals("business_links")) {
                                c = 6;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1924078036:
                            if (str2.equals("stories__quality")) {
                                c = 7;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1919626711:
                            if (str2.equals("stories__save_stories_to_gallery")) {
                                c = '\b';
                                break;
                            }
                            c = 65535;
                            break;
                        case -1884266413:
                            if (str2.equals("stories")) {
                                c = '\t';
                                break;
                            }
                            c = 65535;
                            break;
                        case -1833928446:
                            if (str2.equals("effects")) {
                                c = '\n';
                                break;
                            }
                            c = 65535;
                            break;
                        case -1777612460:
                            if (str2.equals("business_location")) {
                                c = 11;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1761847571:
                            if (str2.equals("peer_colors")) {
                                c = '\f';
                                break;
                            }
                            c = 65535;
                            break;
                        case -1755514268:
                            if (str2.equals("voice_to_text")) {
                                c = '\r';
                                break;
                            }
                            c = 65535;
                            break;
                        case -1529105743:
                            if (str2.equals("wallpapers")) {
                                c = 14;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1516580016:
                            if (str2.equals("message_privacy")) {
                                c = 15;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1425144150:
                            if (str2.equals("animated_emoji")) {
                                c = 16;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1225497630:
                            if (str2.equals("translations")) {
                                c = 17;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1146830912:
                            if (str2.equals("business")) {
                                c = 18;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1040323278:
                            if (str2.equals("no_ads")) {
                                c = 19;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1023650261:
                            if (str2.equals("more_upload")) {
                                c = 20;
                                break;
                            }
                            c = 65535;
                            break;
                        case -969043445:
                            if (str2.equals("emoji_status")) {
                                c = 21;
                                break;
                            }
                            c = 65535;
                            break;
                        case -730864243:
                            if (str2.equals("profile_badge")) {
                                c = 22;
                                break;
                            }
                            c = 65535;
                            break;
                        case -448825858:
                            if (str2.equals("faster_download")) {
                                c = 23;
                                break;
                            }
                            c = 65535;
                            break;
                        case -294265343:
                            if (str2.equals("greeting_message")) {
                                c = 24;
                                break;
                            }
                            c = 65535;
                            break;
                        case -165039170:
                            if (str2.equals("premium_stickers")) {
                                c = 25;
                                break;
                            }
                            c = 65535;
                            break;
                        case -96210874:
                            if (str2.equals("double_limits")) {
                                c = 26;
                                break;
                            }
                            c = 65535;
                            break;
                        case 3565638:
                            if (str2.equals("todo")) {
                                c = 27;
                                break;
                            }
                            c = 65535;
                            break;
                        case 98352451:
                            if (str2.equals("gifts")) {
                                c = 28;
                                break;
                            }
                            c = 65535;
                            break;
                        case 110781770:
                            if (str2.equals("folder_tags")) {
                                c = 29;
                                break;
                            }
                            c = 65535;
                            break;
                        case 234735554:
                            if (str2.equals("stories__expiration_durations")) {
                                c = 30;
                                break;
                            }
                            c = 65535;
                            break;
                        case 388416338:
                            if (str2.equals("stories__stealth_mode")) {
                                c = 31;
                                break;
                            }
                            c = 65535;
                            break;
                        case 480338102:
                            if (str2.equals("quick_replies")) {
                                c = ' ';
                                break;
                            }
                            c = 65535;
                            break;
                        case 622623867:
                            if (str2.equals("ai_compose")) {
                                c = '!';
                                break;
                            }
                            c = 65535;
                            break;
                        case 629542059:
                            if (str2.equals("business_bots")) {
                                c = '\"';
                                break;
                            }
                            c = 65535;
                            break;
                        case 705083174:
                            if (str2.equals("stories__priority_order")) {
                                c = '#';
                                break;
                            }
                            c = 65535;
                            break;
                        case 1054743185:
                            if (str2.equals("pm_noforwards")) {
                                c = '$';
                                break;
                            }
                            c = 65535;
                            break;
                        case 1080006662:
                            if (str2.equals("stories__links_and_formatting")) {
                                c = '%';
                                break;
                            }
                            c = 65535;
                            break;
                        case 1219849581:
                            if (str2.equals("advanced_chat_management")) {
                                c = '&';
                                break;
                            }
                            c = 65535;
                            break;
                        case 1438966047:
                            if (str2.equals("stories__permanent_views_history")) {
                                c = '\'';
                                break;
                            }
                            c = 65535;
                            break;
                        case 1488814760:
                            if (str2.equals("rich_formatting")) {
                                c = '(';
                                break;
                            }
                            c = 65535;
                            break;
                        case 1537309393:
                            if (str2.equals("saved_tags")) {
                                c = ')';
                                break;
                            }
                            c = 65535;
                            break;
                        case 1832801148:
                            if (str2.equals("app_icons")) {
                                c = '*';
                                break;
                            }
                            c = 65535;
                            break;
                        case 2013274756:
                            if (str2.equals("last_seen")) {
                                c = '+';
                                break;
                            }
                            c = 65535;
                            break;
                        default:
                            c = 65535;
                            break;
                    }
                    switch (c) {
                        case 0:
                            i2 = 7;
                            break;
                        case 1:
                            i2 = 4;
                            break;
                        case 2:
                            i2 = 21;
                            break;
                        case 3:
                            i2 = 33;
                            break;
                        case 4:
                            i2 = 30;
                            break;
                        case 5:
                            i2 = 36;
                            break;
                        case 6:
                            i2 = 37;
                            break;
                        case 7:
                            i2 = 25;
                            break;
                        case '\b':
                            i2 = 18;
                            break;
                        case '\t':
                            i2 = 14;
                            break;
                        case '\n':
                            i2 = 38;
                            break;
                        case 11:
                            i2 = 29;
                            break;
                        case '\f':
                            i2 = 23;
                            break;
                        case '\r':
                            i2 = 8;
                            break;
                        case 14:
                            i2 = 22;
                            break;
                        case 15:
                            i2 = 27;
                            break;
                        case 16:
                            i2 = 11;
                            break;
                        case 17:
                            i2 = 13;
                            break;
                        case 18:
                            i2 = 28;
                            break;
                        case 19:
                            i2 = 3;
                            break;
                        case 20:
                            break;
                        case 21:
                            i2 = 12;
                            break;
                        case 22:
                            i2 = 6;
                            break;
                        case 23:
                            i2 = 2;
                            break;
                        case 24:
                            i2 = 32;
                            break;
                        case 25:
                            i2 = 5;
                            break;
                        case 26:
                            i2 = 0;
                            break;
                        case 27:
                            i2 = 39;
                            break;
                        case 28:
                            i2 = 40;
                            break;
                        case 29:
                            i2 = 35;
                            break;
                        case 30:
                            i2 = 17;
                            break;
                        case 31:
                            i2 = 15;
                            break;
                        case ' ':
                            i2 = 31;
                            break;
                        case '!':
                            i2 = 42;
                            break;
                        case '\"':
                            i2 = 34;
                            break;
                        case '#':
                            i2 = 20;
                            break;
                        case '$':
                            i2 = 41;
                            break;
                        case '%':
                            i2 = 19;
                            break;
                        case '&':
                            i2 = 9;
                            break;
                        case '\'':
                            i2 = 16;
                            break;
                        case '(':
                            i2 = 43;
                            break;
                        case ')':
                            i2 = 24;
                            break;
                        case '*':
                            i2 = 10;
                            break;
                        case '+':
                            i2 = 26;
                            break;
                        default:
                            i2 = -1;
                            break;
                    }
                    if (i2 >= 0) {
                        sparseIntArray.put(i2, i);
                        if (sb.length() > 0) {
                            sb.append('_');
                        }
                        sb.append(i2);
                    }
                }
                i++;
            } else {
                int length = sb.length();
                SharedPreferences sharedPreferences = this.Y3;
                if (length > 0) {
                    String sb2 = sb.toString();
                    boolean z = !sb2.equals(sharedPreferences.getString(str, null));
                    editor.putString(str, sb2);
                    return z;
                }
                editor.remove(str);
                if (sharedPreferences.getString(str, null) == null) {
                    return false;
                }
                return true;
            }
        }
    }

    public final boolean H5(long j, l79 l79Var, boolean z) {
        long j2;
        int i;
        if (this.R4 == null) {
            return false;
        }
        boolean z2 = false;
        for (int i2 = 0; i2 < 2; i2++) {
            if (i2 == 0) {
                j2 = 0;
            } else {
                j2 = j;
            }
            if (i2 != 1 || j2 != 0) {
                TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) this.R4.f(j2);
                if (tL_messages_savedReactionsTags == null) {
                    if (j2 != 0) {
                        zj6 zj6Var = this.R4;
                        tL_messages_savedReactionsTags = new TLRPC.TL_messages_savedReactionsTags();
                        zj6Var.k(j2, tL_messages_savedReactionsTags);
                    }
                }
                int i3 = 0;
                boolean z3 = false;
                while (i3 < tL_messages_savedReactionsTags.tags.size()) {
                    TLRPC.TL_savedReactionTag tL_savedReactionTag = tL_messages_savedReactionsTags.tags.get(i3);
                    if (l79Var.f(tL_savedReactionTag.reaction)) {
                        int i4 = tL_savedReactionTag.count;
                        if (z) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        int max = Math.max(0, i + i4);
                        tL_savedReactionTag.count = max;
                        if (max <= 0) {
                            tL_messages_savedReactionsTags.tags.remove(i3);
                            i3--;
                        } else if (max == i4) {
                            z3 = true;
                        }
                        z2 = true;
                        z3 = true;
                    }
                    i3++;
                }
                if (!z3 && z) {
                    TLRPC.TL_savedReactionTag tL_savedReactionTag2 = new TLRPC.TL_savedReactionTag();
                    tL_savedReactionTag2.reaction = l79Var.g();
                    tL_savedReactionTag2.count = 1;
                    tL_messages_savedReactionsTags.tags.add(tL_savedReactionTag2);
                    z2 = true;
                }
            }
        }
        return z2;
    }

    public final void I(TLRPC.Chat chat, TLRPC.User user, me7 me7Var) {
        TLRPC.ChatParticipant chatParticipant;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        if (!chat.megagroup && !de2.T(chat)) {
            TLRPC.ChatFull O0 = O0(chat.id);
            boolean z = false;
            if (O0 != null) {
                TLRPC.ChatParticipants chatParticipants = O0.participants;
                if (chatParticipants != null && (arrayList = chatParticipants.participants) != null) {
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        chatParticipant = O0.participants.participants.get(i);
                        if (chatParticipant != null && chatParticipant.user_id == user.id) {
                            break;
                        }
                    }
                }
                chatParticipant = null;
                if (chatParticipant != null) {
                    z = true;
                }
                TLRPC.ChatParticipants chatParticipants2 = O0.participants;
                if (chatParticipants2 != null && chatParticipants2.admin_id == user.id) {
                    tL_chatAdminRights = we2.e0(true);
                } else {
                    tL_chatAdminRights = null;
                }
                me7Var.a(z, tL_chatAdminRights, null);
                return;
            }
            me7Var.a(false, null, null);
            return;
        }
        TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
        tL_channels_getParticipant.channel = i1(chat.id);
        tL_channels_getParticipant.participant = o1(user);
        getConnectionsManager().sendRequest(tL_channels_getParticipant, new o35(me7Var, (byte) 12));
    }

    public final int I0() {
        jt2 jt2Var;
        boolean p = getUserConfig().p();
        gs gsVar = this.m4;
        if (p) {
            jt2Var = gsVar.p1;
        } else {
            jt2Var = gsVar.o1;
        }
        return jt2Var.f();
    }

    public final TLRPC.TL_messages_savedReactionsTags I1(long j, boolean z) {
        HashSet hashSet = this.Q4;
        if (hashSet != null && hashSet.contains(Long.valueOf(j)) && !z) {
            zj6 zj6Var = this.R4;
            if (zj6Var == null) {
                return null;
            }
            return (TLRPC.TL_messages_savedReactionsTags) zj6Var.f(j);
        }
        HashSet hashSet2 = this.Q4;
        if (hashSet2 == null) {
            hashSet2 = new HashSet();
            this.Q4 = hashSet2;
        }
        hashSet2.add(Long.valueOf(j));
        getMessagesStorage().a.c(new w97(this, j, (byte) 9));
        return null;
    }

    public final boolean I2(int i, long j, boolean z) {
        Boolean bool = (Boolean) this.j5.get(j + "_" + i);
        if (bool != null && bool.booleanValue() == z) {
            return true;
        }
        return false;
    }

    public final void I3(String str, final e eVar, final int i, final l11 l11Var) {
        TLRPC.Chat chat;
        TLRPC.User user;
        if (str != null && eVar != null) {
            TLObject d2 = d2(str);
            if (d2 instanceof TLRPC.User) {
                user = (TLRPC.User) d2;
                if (!user.min) {
                    chat = null;
                }
                user = null;
                chat = null;
            } else {
                if (d2 instanceof TLRPC.Chat) {
                    TLRPC.Chat chat2 = (TLRPC.Chat) d2;
                    if (!chat2.min) {
                        chat = chat2;
                        user = null;
                    }
                }
                user = null;
                chat = null;
            }
            if (user != null) {
                J3(user, null, eVar, i);
            } else if (chat != null) {
                J3(null, chat, eVar, 1);
            } else if (eVar.getParentActivity() != null) {
                final ie[] ieVarArr = {new ie(3, null, eVar.getParentActivity())};
                final boolean[] zArr = {false};
                getMessagesController().b2().a(str, null, new rfc() {
                    @Override
                    public final void a(Object obj) {
                        Long l = (Long) obj;
                        l11 l11Var2 = l11Var;
                        ie[] ieVarArr2 = ieVarArr;
                        try {
                            if (l11Var2 != null) {
                                l11Var2.b();
                            } else {
                                ieVarArr2[0].dismiss();
                            }
                        } catch (Exception unused) {
                        }
                        ieVarArr2[0] = null;
                        e eVar2 = eVar;
                        eVar2.setVisibleDialog(null);
                        if (!zArr[0]) {
                            if (l != null) {
                                int i2 = (l.longValue() > 0L ? 1 : (l.longValue() == 0L ? 0 : -1));
                                ye7 ye7Var = ye7.this;
                                if (i2 < 0) {
                                    ye7Var.J3(null, ye7Var.N0(Long.valueOf(-l.longValue())), eVar2, 1);
                                } else {
                                    ye7Var.J3(ye7Var.Y1(l), null, eVar2, i);
                                }
                            } else if (eVar2.getParentActivity() != null) {
                                try {
                                    if (eVar2 instanceof zv1) {
                                        ((zv1) eVar2).Qb();
                                    }
                                    d41.b0(eVar2).t(nd6.M0(2131747833, null), null).j();
                                } catch (Exception e) {
                                    fd4.g(e, true);
                                }
                            }
                        }
                    }
                });
                if (l11Var != null) {
                    l11Var.b = new on1(zArr, (byte) 5);
                    l11Var.d();
                    return;
                }
                hm.d3(new aj6(ieVarArr, zArr, eVar, (byte) 20), 500L);
            }
        }
    }

    public final void I4(long j, TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags) {
        getMessagesStorage().a.c(new as6(this, j, tL_messages_savedReactionsTags, (byte) 7));
    }

    public final void I5(TLObject tLObject, String str, boolean z) {
        if (!TextUtils.isEmpty(str)) {
            ConcurrentHashMap concurrentHashMap = this.e;
            concurrentHashMap.remove(str);
            if (z) {
                concurrentHashMap.put(str.toLowerCase(), tLObject);
            }
        }
    }

    public final void J(TLRPC.Dialog dialog, TLRPC.InputPeer inputPeer, long j) {
        NativeByteBuffer nativeByteBuffer;
        Exception exc;
        if (!fh3.B(dialog.id)) {
            long j2 = dialog.id;
            zj6 zj6Var = this.U0;
            if (zj6Var.h(j2) < 0) {
                TLRPC.TL_messages_getHistory tL_messages_getHistory = new TLRPC.TL_messages_getHistory();
                if (inputPeer == null) {
                    inputPeer = k1(dialog.id);
                }
                tL_messages_getHistory.peer = inputPeer;
                tL_messages_getHistory.limit = 1;
                zj6Var.k(dialog.id, Boolean.TRUE);
                if (f21.a) {
                    um8.q(dialog.id, new StringBuilder("checkLastDialogMessage for "));
                }
                if (j == 0) {
                    try {
                        nativeByteBuffer = new NativeByteBuffer(tL_messages_getHistory.peer.getObjectSize() + 60);
                    } catch (Exception e) {
                        nativeByteBuffer = null;
                        exc = e;
                    }
                    try {
                        nativeByteBuffer.writeInt32(14);
                        nativeByteBuffer.writeInt64(dialog.id);
                        nativeByteBuffer.writeInt32(dialog.top_message);
                        nativeByteBuffer.writeInt32(dialog.read_inbox_max_id);
                        nativeByteBuffer.writeInt32(dialog.read_outbox_max_id);
                        nativeByteBuffer.writeInt32(dialog.unread_count);
                        nativeByteBuffer.writeInt32(dialog.last_message_date);
                        nativeByteBuffer.writeInt32(dialog.pts);
                        nativeByteBuffer.writeInt32(dialog.flags);
                        nativeByteBuffer.writeBool(dialog.pinned);
                        nativeByteBuffer.writeInt32(dialog.pinnedNum);
                        nativeByteBuffer.writeInt32(dialog.unread_mentions_count);
                        nativeByteBuffer.writeBool(dialog.unread_mark);
                        nativeByteBuffer.writeInt32(dialog.folder_id);
                        tL_messages_getHistory.peer.serializeToStream(nativeByteBuffer);
                    } catch (Exception e2) {
                        exc = e2;
                        fd4.g(exc, true);
                        j = getMessagesStorage().A(nativeByteBuffer);
                        getConnectionsManager().sendRequest(tL_messages_getHistory, new ta7(this, dialog, j, (byte) 12));
                    }
                    j = getMessagesStorage().A(nativeByteBuffer);
                }
                getConnectionsManager().sendRequest(tL_messages_getHistory, new ta7(this, dialog, j, (byte) 12));
            }
        }
    }

    public final void J0(long j) {
        K0(j, 0, 0L, null);
    }

    public final void J1() {
        I1(0L, false);
    }

    public final boolean J2(java.util.ArrayList r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye7.J2(java.util.ArrayList):boolean");
    }

    public final void J3(org.telegram.tgnet.TLRPC.User r8, org.telegram.tgnet.TLRPC.Chat r9, org.telegram.ui.ActionBar.e r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye7.J3(org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.ui.ActionBar.e, int):void");
    }

    public final void J4(arb arbVar, zqb zqbVar, boolean z, boolean z2) {
        TLRPC.TL_theme tL_theme;
        if (zqbVar != null) {
            tL_theme = zqbVar.r;
        } else {
            tL_theme = arbVar.G;
        }
        if (tL_theme != null) {
            TL_account.saveTheme savetheme = new TL_account.saveTheme();
            TLRPC.TL_inputTheme tL_inputTheme = new TLRPC.TL_inputTheme();
            tL_inputTheme.id = tL_theme.id;
            tL_inputTheme.access_hash = tL_theme.access_hash;
            savetheme.theme = tL_inputTheme;
            savetheme.unsave = z2;
            getConnectionsManager().sendRequest(savetheme, new dg2((byte) 0));
            getConnectionsManager().resumeNetworkMaybe();
        }
        if (!z2) {
            i2(arbVar, zqbVar, z);
        }
    }

    public final void J5(boolean z, boolean z2) {
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.p5;
        if (tL_webBrowserSettings != null) {
            tL_webBrowserSettings.open_external_browser = z;
            tL_webBrowserSettings.display_close_button = z2;
            f5(tL_webBrowserSettings);
        }
        TL_account.updateWebBrowserSettings updatewebbrowsersettings = new TL_account.updateWebBrowserSettings();
        updatewebbrowsersettings.open_external_browser = z;
        updatewebbrowsersettings.display_close_button = z2;
        getConnectionsManager().sendRequestTyped(updatewebbrowsersettings, new lc((byte) 0), new ia7(this, (byte) 1));
    }

    public final void K(boolean z) {
        int i;
        pe7 pe7Var;
        int i2;
        if (getUserConfig().f() != null) {
            if (!this.S4 && ((pe7Var = this.F3) == null || pe7Var.g() || z)) {
                this.S4 = true;
                TLRPC.TL_help_getPeerColors tL_help_getPeerColors = new TLRPC.TL_help_getPeerColors();
                pe7 pe7Var2 = this.F3;
                if (pe7Var2 != null) {
                    i2 = pe7Var2.b;
                } else {
                    i2 = 0;
                }
                tL_help_getPeerColors.hash = i2;
                if (pe7Var2 != null && pe7Var2.g()) {
                    tL_help_getPeerColors.hash = 0;
                }
                getConnectionsManager().sendRequest(tL_help_getPeerColors, new k97(this, (byte) 20));
            }
            if (!this.T4) {
                pe7 pe7Var3 = this.G3;
                if (pe7Var3 == null || pe7Var3.g() || z) {
                    this.T4 = true;
                    TLRPC.TL_help_getPeerProfileColors tL_help_getPeerProfileColors = new TLRPC.TL_help_getPeerProfileColors();
                    pe7 pe7Var4 = this.G3;
                    if (pe7Var4 != null) {
                        i = pe7Var4.b;
                    } else {
                        i = 0;
                    }
                    tL_help_getPeerProfileColors.hash = i;
                    if (pe7Var4 != null && pe7Var4.g()) {
                        tL_help_getPeerProfileColors.hash = 0;
                    }
                    getConnectionsManager().sendRequest(tL_help_getPeerProfileColors, new k97(this, (byte) 21));
                }
            }
        }
    }

    public final void K0(final long r19, final int r21, long r22, org.telegram.tgnet.TLRPC.InputChannel r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye7.K0(long, int, long, org.telegram.tgnet.TLRPC$InputChannel):void");
    }

    public final String K1(TLRPC.Reaction reaction) {
        TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags;
        boolean z;
        zj6 zj6Var = this.R4;
        if (zj6Var == null || (tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) zj6Var.f(0L)) == null) {
            return null;
        }
        for (int i = 0; i < tL_messages_savedReactionsTags.tags.size(); i++) {
            TLRPC.Reaction reaction2 = tL_messages_savedReactionsTags.tags.get(i).reaction;
            Paint paint = m79.S;
            if (reaction instanceof TLRPC.TL_reactionEmoji) {
                if (reaction2 instanceof TLRPC.TL_reactionEmoji) {
                    z = TextUtils.equals(((TLRPC.TL_reactionEmoji) reaction).emoticon, ((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                }
                z = false;
            } else {
                if ((reaction instanceof TLRPC.TL_reactionCustomEmoji) && (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) && ((TLRPC.TL_reactionCustomEmoji) reaction).document_id == ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id) {
                    z = true;
                }
                z = false;
            }
            if (z) {
                return tL_messages_savedReactionsTags.tags.get(i).title;
            }
        }
        return null;
    }

    public final boolean K2() {
        TLRPC.UserFull Z1 = Z1(getUserConfig().e());
        if (Z1 == null) {
            return false;
        }
        return !Z1.sponsored_enabled;
    }

    public final void K3(int i) {
        boolean z;
        ArrayList arrayList;
        TLRPC.User f;
        if (i == 1) {
            Context context = a.b;
            int i2 = this.currentAccount;
            long e = getUserConfig().e();
            if (e == 0) {
                Object obj = d55.g;
            } else {
                synchronized (d55.g) {
                    ArrayList o = d55.o(context, e);
                    int size = o.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj2 = o.get(i3);
                        i3++;
                        new d55(i2, context, (String) obj2).C();
                    }
                }
            }
            if (getUserConfig().d && rha.f.length() == 0) {
                TL_account.unregisterDevice unregisterdevice = new TL_account.unregisterDevice();
                unregisterdevice.token = rha.f;
                unregisterdevice.token_type = rha.e;
                for (int i4 = 0; i4 < 4; i4++) {
                    aec h = aec.h(i4);
                    if (i4 != this.currentAccount && h.o()) {
                        unregisterdevice.other_uids.add(Long.valueOf(h.e()));
                    }
                }
                getConnectionsManager().sendRequest(unregisterdevice, new dg2((byte) 0));
            }
            getConnectionsManager().sendRequest(new TLRPC.TL_auth_logOut(), new k97(this, (byte) 18));
        } else {
            ConnectionsManager connectionsManager = getConnectionsManager();
            if (i == 2) {
                z = true;
            } else {
                z = false;
            }
            connectionsManager.cleanup(z);
        }
        getUserConfig().b();
        hb4.a(hb4.j.d(this.currentAccount, 0, 0, false));
        f2f.a(this.currentAccount);
        ArrayList arrayList2 = (ArrayList) getNotificationCenter().a.get(op7.H2);
        if (arrayList2 == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(arrayList2.size());
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                kp7 kp7Var = (kp7) arrayList2.get(i5);
                if (kp7Var instanceof np7) {
                    kp7Var = (kp7) ((np7) kp7Var).b.get();
                }
                if (kp7Var != null) {
                    arrayList.add(kp7Var);
                }
            }
        }
        if (arrayList != null) {
            int size2 = arrayList.size();
            for (int i6 = 0; i6 < size2; i6++) {
                if (arrayList.get(i6) instanceof LaunchActivity) {
                    break;
                }
            }
        }
        if (aec.t0 == this.currentAccount) {
            int i7 = 0;
            while (true) {
                if (i7 < 4) {
                    if (aec.h(i7).o()) {
                        break;
                    }
                    i7++;
                } else {
                    i7 = -1;
                    break;
                }
            }
            if (i7 != -1) {
                aec.t0 = i7;
                aec.h(0).u(false);
                LaunchActivity launchActivity = LaunchActivity.H1;
                if (launchActivity != null) {
                    launchActivity.J();
                }
            }
        }
        getNotificationCenter().k(op7.H2, new Object[0]);
        nh7 messagesStorage = getMessagesStorage();
        messagesStorage.a.c(new ng7(messagesStorage, false, (byte) 1));
        O();
        rw2 contactsController = getContactsController();
        contactsController.getClass();
        try {
            contactsController.a = null;
            AccountManager accountManager = AccountManager.get(a.b);
            Account[] accountsByType = accountManager.getAccountsByType("org.telegram.messenger");
            for (int i8 = 0; i8 < accountsByType.length; i8++) {
                Account account = accountsByType[i8];
                int i9 = 0;
                while (true) {
                    if (i9 < 4) {
                        if (aec.h(i9).f() != null) {
                            if (!account.name.equals("" + f.id)) {
                            }
                        }
                        i9++;
                    } else {
                        try {
                            accountManager.removeAccount(accountsByType[i8], null, null);
                            break;
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void K4(defpackage.arb r20, defpackage.zqb r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye7.K4(arb, zqb):void");
    }

    public final void L(boolean z) {
        String str;
        boolean z2 = false;
        if (z && this.n2) {
            this.n2 = false;
        }
        if ((z || this.m2 <= getConnectionsManager().getCurrentTime()) && !this.n2) {
            if (this.o2 != 0) {
                getConnectionsManager().cancelRequest(this.o2, true);
                this.o2 = 0;
            }
            SharedPreferences f1 = f1();
            f1.getBoolean("proxy_enabled", false);
            String string = f1.getString("proxy_ip", "");
            String string2 = f1.getString("proxy_secret", "");
            if (this.s2 != 0 && this.t2 == 0 && (str = this.w2) != null) {
                if (!str.equals(string + string2)) {
                    z2 = true;
                }
            }
            int i = this.p2 + 1;
            this.p2 = i;
            this.n2 = true;
            this.o2 = getConnectionsManager().sendRequest(new TLRPC.TL_help_getPromoData(), new li(this, i, string, string2, (byte) 6));
            if (z2) {
                this.s2 = 0L;
                this.w2 = null;
                this.m2 = getConnectionsManager().getCurrentTime() + 3600;
                f1().edit().putLong("proxy_dialog", this.s2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", this.m2).commit();
                hm.c3(new tc7(this, (byte) 16));
            }
        }
    }

    public final void L0(TLRPC.Chat chat, TLRPC.User user, rfc rfcVar) {
        if (chat != null) {
            TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
            tL_channels_getParticipant.channel = i1(chat.id);
            tL_channels_getParticipant.participant = o1(user);
            getConnectionsManager().sendRequest(tL_channels_getParticipant, new uh1(rfcVar, (byte) 1));
            return;
        }
        rfcVar.a(null);
    }

    public final TLRPC.TL_channels_sendAsPeers L1(long j) {
        return M1(j, false);
    }

    public final boolean L3(long j, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        TLRPC.InputPeer inputPeer2;
        NativeByteBuffer nativeByteBuffer;
        long A;
        TLRPC.Dialog dialog = (TLRPC.Dialog) this.R.f(j);
        if (dialog != null) {
            if (dialog.pinned == z) {
                return true;
            }
            int i = dialog.folder_id;
            ArrayList X0 = X0(i);
            dialog.pinned = z;
            if (z) {
                int i2 = 0;
                for (int i3 = 0; i3 < X0.size(); i3++) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) X0.get(i3);
                    if (!(dialog2 instanceof TLRPC.TL_dialogFolder)) {
                        if (!dialog2.pinned) {
                            if (dialog2.id != this.s2) {
                                break;
                            }
                        } else {
                            i2 = Math.max(dialog2.pinnedNum, i2);
                        }
                    }
                }
                dialog.pinnedNum = i2 + 1;
            } else {
                dialog.pinnedNum = 0;
            }
            NativeByteBuffer nativeByteBuffer2 = null;
            i5(null);
            if (!z && !X0.isEmpty() && b10.g(1, X0) == dialog && !this.U1.get(i)) {
                te4.v(1, X0);
            }
            getNotificationCenter().k(op7.r, new Object[0]);
            if (!fh3.B(j) && j2 != -1) {
                TLRPC.TL_messages_toggleDialogPin tL_messages_toggleDialogPin = new TLRPC.TL_messages_toggleDialogPin();
                tL_messages_toggleDialogPin.pinned = z;
                if (inputPeer == null) {
                    inputPeer2 = k1(j);
                } else {
                    inputPeer2 = inputPeer;
                }
                if (!(inputPeer2 instanceof TLRPC.TL_inputPeerEmpty)) {
                    TLRPC.TL_inputDialogPeer tL_inputDialogPeer = new TLRPC.TL_inputDialogPeer();
                    tL_inputDialogPeer.peer = inputPeer2;
                    tL_messages_toggleDialogPin.peer = tL_inputDialogPeer;
                    if (j2 == 0) {
                        try {
                            nativeByteBuffer = new NativeByteBuffer(inputPeer2.getObjectSize() + 16);
                        } catch (Exception e) {
                            e = e;
                        }
                        try {
                            nativeByteBuffer.writeInt32(4);
                            nativeByteBuffer.writeInt64(j);
                            nativeByteBuffer.writeBool(z);
                            inputPeer2.serializeToStream(nativeByteBuffer);
                        } catch (Exception e2) {
                            e = e2;
                            nativeByteBuffer2 = nativeByteBuffer;
                            fd4.g(e, true);
                            nativeByteBuffer = nativeByteBuffer2;
                            A = getMessagesStorage().A(nativeByteBuffer);
                            getConnectionsManager().sendRequest(tL_messages_toggleDialogPin, new h97(this, A, (byte) 9));
                            nh7 messagesStorage = getMessagesStorage();
                            messagesStorage.a.c(new mf7(messagesStorage, dialog.pinnedNum, j, (byte) 3));
                            return true;
                        }
                        A = getMessagesStorage().A(nativeByteBuffer);
                    } else {
                        A = j2;
                    }
                    getConnectionsManager().sendRequest(tL_messages_toggleDialogPin, new h97(this, A, (byte) 9));
                }
            }
            nh7 messagesStorage2 = getMessagesStorage();
            messagesStorage2.a.c(new mf7(messagesStorage2, dialog.pinnedNum, j, (byte) 3));
            return true;
        }
        return false;
    }

    public final void L4() {
        StringBuilder sb = new StringBuilder();
        Iterator it = this.p4.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if (sb.length() > 0) {
                sb.append(',');
            }
            sb.append(num);
        }
        this.Y3.edit().putString("unreadOnlyFilters", sb.toString()).apply();
    }

    public final void M(long j, long j2, SparseBooleanArray sparseBooleanArray) {
        N(j, j2, sparseBooleanArray, false);
    }

    public final ae7 M0(long j) {
        ae7 ae7Var;
        TLRPC.TL_channels_getChannelRecommendations tL_channels_getChannelRecommendations;
        if (this.P4 == null) {
            this.P4 = new HashMap();
        }
        boolean p = getUserConfig().p();
        if (this.P4.containsKey(Long.valueOf(j))) {
            ae7Var = (ae7) this.P4.get(Long.valueOf(j));
            if (ae7Var == null || ae7Var.a == p) {
                return ae7Var;
            }
        } else {
            ae7Var = null;
        }
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i > 0) {
            TL_bots.getBotRecommendations getbotrecommendations = new TL_bots.getBotRecommendations();
            getbotrecommendations.bot = p1(j);
            tL_channels_getChannelRecommendations = getbotrecommendations;
        } else {
            TLRPC.TL_channels_getChannelRecommendations tL_channels_getChannelRecommendations2 = new TLRPC.TL_channels_getChannelRecommendations();
            if (i != 0) {
                tL_channels_getChannelRecommendations2.flags |= 1;
                tL_channels_getChannelRecommendations2.channel = i1(-j);
            }
            tL_channels_getChannelRecommendations = tL_channels_getChannelRecommendations2;
        }
        this.P4.put(Long.valueOf(j), null);
        getConnectionsManager().sendRequest(tL_channels_getChannelRecommendations, new zt6(this, p, j, (byte) 1));
        return ae7Var;
    }

    public final TLRPC.TL_channels_sendAsPeers M1(long j, boolean z) {
        zj6 zj6Var;
        TLRPC.Chat N0;
        if (z) {
            zj6Var = this.v1;
        } else {
            zj6Var = this.u1;
        }
        zj6 zj6Var2 = zj6Var;
        ue7 ue7Var = (ue7) zj6Var2.f(j);
        if (ue7Var != null) {
            return ue7Var.a;
        }
        if (!z && ((N0 = N0(Long.valueOf(-j))) == null || !de2.k(N0))) {
            return null;
        }
        ?? obj = new Object();
        zj6Var2.k(j, obj);
        TLRPC.TL_channels_getSendAs tL_channels_getSendAs = new TLRPC.TL_channels_getSendAs();
        tL_channels_getSendAs.peer = k1(j);
        tL_channels_getSendAs.for_live_stories = z;
        getConnectionsManager().sendRequest(tL_channels_getSendAs, new st0(this, zj6Var2, j, (ue7) obj, z));
        return null;
    }

    public final boolean M2(long j) {
        String str = "dialog_bar_vis3" + j;
        SharedPreferences sharedPreferences = this.X3;
        if (sharedPreferences.getInt(str, 0) != 2 || (!ow6.v("dialog_bar_report", j, sharedPreferences, false) && !ow6.v("dialog_bar_block", j, sharedPreferences, false))) {
            return false;
        }
        return true;
    }

    public final void M3(TLRPC.Chat chat, TLRPC.User user, int i, boolean z, boolean z2, boolean z3) {
        long j;
        if (chat == null && user == null) {
            return;
        }
        TLRPC.TL_messages_updatePinnedMessage tL_messages_updatePinnedMessage = new TLRPC.TL_messages_updatePinnedMessage();
        if (chat != null) {
            j = -chat.id;
        } else {
            j = user.id;
        }
        tL_messages_updatePinnedMessage.peer = k1(j);
        tL_messages_updatePinnedMessage.id = i;
        tL_messages_updatePinnedMessage.unpin = z;
        tL_messages_updatePinnedMessage.silent = !z3;
        tL_messages_updatePinnedMessage.pm_oneside = z2;
        getConnectionsManager().sendRequest(tL_messages_updatePinnedMessage, new uc7(this, i, chat, user, z));
    }

    public final void M4(java.io.File r9, defpackage.vqb r10, boolean r11, long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye7.M4(java.io.File, vqb, boolean, long):void");
    }

    public final void N(final long j, final long j2, final SparseBooleanArray sparseBooleanArray, final boolean z) {
        String str;
        String str2;
        if (z) {
            str = "reaction_mentions";
            str2 = "reaction_mentions_topics";
        } else {
            str = "poll_votes_mentions";
            str2 = "poll_votes_mentions_topics";
        }
        final String str3 = str;
        final String str4 = str2;
        final boolean z2 = !z;
        getMessagesStorage().a.c(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.j97.run():void");
            }
        });
    }

    public final TLRPC.Chat N0(Long l) {
        return (TLRPC.Chat) this.b.get(l);
    }

    public final long N1(long j) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i > 0) {
            if (j == getUserConfig().e()) {
                return 0L;
            }
            TLRPC.UserFull Z1 = Z1(j);
            if (Z1 != null) {
                return Z1.send_paid_messages_stars;
            }
            TLRPC.User Y1 = Y1(Long.valueOf(j));
            if (Y1 != null && Y1.send_paid_messages_stars > 0) {
                return fh3.j(Q2(Y1.id));
            }
        } else if (i < 0) {
            long j2 = -j;
            TLRPC.Chat N0 = N0(Long.valueOf(j2));
            if (de2.N(N0)) {
                return 0L;
            }
            if (de2.p0(N0) && de2.A(this.currentAccount, N0, 24)) {
                return 0L;
            }
            TLRPC.ChatFull O0 = O0(j2);
            if (O0 != null) {
                return O0.send_paid_messages_stars;
            }
            if (N0 != null) {
                return N0.send_paid_messages_stars;
            }
        }
        return 0L;
    }

    public final boolean N2() {
        return !"disabled".equals(this.m4.S2.f);
    }

    public final boolean N3() {
        if (this.m4.i3.f && !getUserConfig().p()) {
            return true;
        }
        return false;
    }

    public final void N4(String str, TLRPC.User user) {
        if (user == null) {
            return;
        }
        TLRPC.TL_messages_startBot tL_messages_startBot = new TLRPC.TL_messages_startBot();
        tL_messages_startBot.bot = r1(user);
        tL_messages_startBot.peer = k1(user.id);
        tL_messages_startBot.start_param = str;
        tL_messages_startBot.random_id = Utilities.b.nextLong();
        getConnectionsManager().sendRequest(tL_messages_startBot, new k97(this, (byte) 19));
    }

    public final void O() {
        rw2 contactsController = getContactsController();
        contactsController.Z.clear();
        contactsController.a0.clear();
        contactsController.b0.clear();
        contactsController.f0.clear();
        contactsController.g0.clear();
        contactsController.h0.clear();
        contactsController.j0.clear();
        contactsController.i0.clear();
        contactsController.k0.clear();
        contactsController.x.clear();
        contactsController.l0.clear();
        contactsController.m0.clear();
        contactsController.c0.clear();
        contactsController.d0.clear();
        contactsController.e0.clear();
        contactsController.b = false;
        contactsController.e = false;
        contactsController.n = false;
        contactsController.h = false;
        contactsController.r = false;
        contactsController.w = "";
        contactsController.G = (byte) 0;
        contactsController.H = (byte) 0;
        contactsController.I = 0;
        Arrays.fill(contactsController.J, 0);
        contactsController.K = null;
        contactsController.L = null;
        contactsController.M = null;
        contactsController.N = null;
        contactsController.O = null;
        contactsController.P = null;
        contactsController.Q = null;
        contactsController.V = null;
        contactsController.W = null;
        contactsController.R = null;
        contactsController.S = null;
        Utilities.e.c(new vv2(contactsController, (byte) 4));
        MediaController.z().k();
        nr7 notificationsController = getNotificationsController();
        notificationsController.w.clear();
        notificationsController.x.clear();
        notificationsController.R = false;
        nr7.l0.c(new ar7(notificationsController, (byte) 2));
        jaa sendMessagesHelper = getSendMessagesHelper();
        sendMessagesHelper.a.clear();
        sendMessagesHelper.b.clear();
        sendMessagesHelper.c.clear();
        sendMessagesHelper.d.clear();
        sendMessagesHelper.f.b();
        sendMessagesHelper.e.clear();
        sendMessagesHelper.h.b();
        sendMessagesHelper.n.clear();
        sendMessagesHelper.r.clear();
        sendMessagesHelper.w.clear();
        sendMessagesHelper.y.clear();
        sendMessagesHelper.E.b();
        sendMessagesHelper.F.clear();
        sendMessagesHelper.G.clear();
        sendMessagesHelper.H.o();
        p0a secretChatHelper = getSecretChatHelper();
        secretChatHelper.a.clear();
        secretChatHelper.e.clear();
        secretChatHelper.b.clear();
        secretChatHelper.c.clear();
        secretChatHelper.d.clear();
        secretChatHelper.f.clear();
        secretChatHelper.h.clear();
        secretChatHelper.n = false;
        hf6 locationController = getLocationController();
        locationController.J.clear();
        locationController.K.b();
        locationController.c.b();
        locationController.H.b();
        locationController.d.b();
        hf6.s();
        Utilities.d.c(new ye6(locationController, (byte) 2));
        iu6 mediaDataController = getMediaDataController();
        int i = 0;
        while (true) {
            ArrayList[] arrayListArr = mediaDataController.g0;
            if (i >= arrayListArr.length) {
                break;
            }
            ArrayList arrayList = arrayListArr[i];
            if (arrayList != null) {
                arrayList.clear();
            }
            mediaDataController.h0[i] = false;
            mediaDataController.i0[i] = false;
            i++;
        }
        for (int i2 = 0; i2 < 4; i2++) {
            mediaDataController.Y[i2] = 0;
            mediaDataController.Z[i2] = 0;
            mediaDataController.H[i2].clear();
            mediaDataController.W[i2] = false;
            mediaDataController.X[i2] = false;
        }
        mediaDataController.q1.b();
        int[] iArr = mediaDataController.r0;
        iArr[0] = 0;
        long[] jArr = mediaDataController.q0;
        jArr[0] = 0;
        iArr[1] = 0;
        jArr[1] = 0;
        mediaDataController.e0.clear();
        mediaDataController.f0.clear();
        mediaDataController.d0.b();
        mediaDataController.u0[0].b();
        mediaDataController.t0[0].clear();
        mediaDataController.u0[1].b();
        mediaDataController.t0[1].clear();
        mediaDataController.v0[0].clear();
        mediaDataController.v0[1].clear();
        mediaDataController.j0.clear();
        mediaDataController.J.b();
        mediaDataController.K.b();
        mediaDataController.O.clear();
        mediaDataController.R.clear();
        mediaDataController.S.b();
        mediaDataController.T.clear();
        boolean[] zArr = mediaDataController.x0;
        zArr[0] = false;
        boolean[] zArr2 = mediaDataController.y0;
        zArr2[0] = false;
        zArr[1] = false;
        zArr2[1] = false;
        mediaDataController.k0 = false;
        mediaDataController.l0 = false;
        mediaDataController.C1.clear();
        if (Build.VERSION.SDK_INT >= 25) {
            Utilities.e.c(new qi6((byte) 3));
        }
        mediaDataController.b0.clear();
        mediaDataController.o1 = false;
        mediaDataController.n1 = false;
        mediaDataController.j1.clear();
        mediaDataController.k1.clear();
        mediaDataController.l1.clear();
        mediaDataController.m1.clear();
        hm.c3(new gr6(mediaDataController, (byte) 5));
        mediaDataController.u1.b();
        mediaDataController.v1.b();
        mediaDataController.w1.edit().clear().apply();
        mediaDataController.r1.b();
        mediaDataController.k().edit().clear().apply();
        mediaDataController.y1.clear();
        mediaDataController.A1.clear();
        mediaDataController.B1.b();
        getColorPalette().a();
        this.j4.h();
        G1().a();
        c cVar = c.T[this.currentAccount];
        if (cVar != null) {
            d55.A(cVar.M);
            cVar.J.clear();
            cVar.Q.clear();
            WalletEngine2 walletEngine2 = cVar.b;
            if (walletEngine2 != null) {
                walletEngine2.close();
                cVar.b = null;
                cVar.d = null;
            }
            q45 q45Var = cVar.o;
            if (q45Var != null) {
                q45Var.b();
            }
            int i3 = cVar.a;
            if (cVar.C >= 0) {
                ConnectionsManager.getInstance(i3).cancelRequest(cVar.C, true);
                cVar.C = -1;
            }
            if (cVar.D >= 0) {
                ConnectionsManager.getInstance(i3).cancelRequest(cVar.D, true);
                cVar.D = -1;
            }
            if (cVar.E >= 0) {
                ConnectionsManager.getInstance(i3).cancelRequest(cVar.E, true);
                cVar.E = -1;
            }
            cVar.r0();
            cVar.G.clear();
            m55 m55Var = cVar.t;
            if (m55Var != null) {
                m55Var.h();
                cVar.t = null;
            }
            hm.r(cVar.H);
            hm.r(cVar.I);
            synchronized (c.class) {
                if (c.T[cVar.a] == cVar) {
                    c.T[cVar.a] = null;
                }
            }
        }
        z8b z8bVar = this.e0;
        if (z8bVar != null) {
            z8bVar.p();
        }
        xbc xbcVar = this.g0;
        if (xbcVar != null) {
            xbcVar.a();
        }
        this.n3 = false;
        bl3.F4[this.currentAccount] = false;
        this.X3.edit().clear().commit();
        this.Z3.edit().putLong("lastGifLoadTime", 0L).putLong("lastStickersLoadTime", 0L).putLong("lastStickersLoadTimeMask", 0L).putLong("lastStickersLoadTimeFavs", 0L).commit();
        ow6.i(this.Y3.edit().remove("archivehint").remove("proximityhint").remove("archivehint_l").remove("gifhint"), "reminderhint", "soundHint", "dcDomainName2", "webFileDatacenterId").remove("themehint").remove("showFiltersTooltip").remove("transcribeButtonPressed").commit();
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("shortcut_widget", 0);
        SharedPreferences.Editor editor = null;
        ArrayList arrayList2 = null;
        ArrayList arrayList3 = null;
        AppWidgetManager appWidgetManager = null;
        for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
            String key = entry.getKey();
            if (key.startsWith("account") && ((Integer) entry.getValue()).intValue() == this.currentAccount) {
                Integer z = Utilities.z(key);
                int intValue = z.intValue();
                if (editor == null) {
                    editor = sharedPreferences.edit();
                    appWidgetManager = AppWidgetManager.getInstance(a.b);
                }
                editor.putBoolean("deleted" + intValue, true);
                if (sharedPreferences.getInt("type" + intValue, 0) == 0) {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(z);
                } else {
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    arrayList3.add(z);
                }
            }
        }
        if (editor != null) {
            editor.commit();
        }
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i4 = 0; i4 < size; i4++) {
                ChatsWidgetProvider.a(a.b, appWidgetManager, ((Integer) arrayList2.get(i4)).intValue());
            }
        }
        if (arrayList3 != null) {
            int size2 = arrayList3.size();
            for (int i5 = 0; i5 < size2; i5++) {
                ContactsWidgetProvider.a(a.b, appWidgetManager, ((Integer) arrayList3.get(i5)).intValue());
            }
        }
        this.C1.b();
        this.D1.b();
        this.E1.b();
        this.F1.b();
        this.G1.b();
        this.w1.clear();
        this.x1.b();
        this.y1.clear();
        this.z1.b();
        this.A1.clear();
        this.B1.b();
        this.t1.b();
        this.u1.b();
        this.v1.b();
        this.R.b();
        this.P.clear();
        this.h2.clear();
        this.Q.clear();
        this.r.b();
        this.b1.b();
        this.c1.b();
        this.h.clear();
        this.m1.clear();
        this.e1.b();
        this.w.clear();
        this.x.b();
        this.J4.clear();
        this.I4.clear();
        this.L4.b();
        this.K4.clear();
        this.n.clear();
        this.s1.clear();
        this.A0.b();
        this.B0.b();
        this.C0 = 0;
        this.F.clear();
        this.E.clear();
        this.r4.clear();
        this.q4.clear();
        this.y.clear();
        this.O = Integer.MAX_VALUE;
        this.G.clear();
        this.H.clear();
        this.I.clear();
        this.J.clear();
        this.M.clear();
        this.K.clear();
        this.L.clear();
        this.V.clear();
        this.T.b();
        this.q1.b();
        this.r1.clear();
        this.d.clear();
        this.e.clear();
        this.L2 = null;
        this.U4.b();
        this.V4.clear();
        this.b.clear();
        this.S.b();
        this.U.clear();
        this.W.clear();
        this.X.b();
        this.Y.b();
        this.a0.clear();
        this.k0.b();
        this.u0.b();
        this.v0.b();
        this.c0 = 0;
        ee7[] ee7VarArr = this.N;
        ee7VarArr[1] = null;
        ee7VarArr[0] = null;
        this.G0.clear();
        this.J0.clear();
        this.K0 = false;
        this.M0.clear();
        this.L0 = false;
        this.a4 = false;
        Utilities.d.c(new tc7(this, (byte) 13));
        this.n0.clear();
        this.o0.clear();
        this.p0.clear();
        this.x0.clear();
        int i6 = 0;
        while (true) {
            zj6[] zj6VarArr = this.Z;
            if (i6 >= zj6VarArr.length) {
                break;
            }
            zj6 zj6Var = zj6VarArr[i6];
            if (zj6Var != null) {
                zj6Var.b();
            }
            i6++;
        }
        this.h1.clear();
        this.i1.clear();
        this.j1.clear();
        this.H1.b();
        this.l1.clear();
        this.n1.clear();
        this.o1.clear();
        this.p1.clear();
        this.R1 = false;
        this.S1.clear();
        this.T1.clear();
        this.U1.clear();
        this.V1.clear();
        this.x2 = false;
        this.y2 = 0;
        this.m2 = 0;
        this.n2 = false;
        this.W1 = false;
        this.N1 = 0;
        this.O1 = null;
        this.P1 = null;
        this.M1 = false;
        this.w0 = false;
        this.y0 = -1;
        this.z0 = false;
        this.b2 = false;
        this.a2 = false;
        this.e2 = false;
        this.C2 = 0L;
        this.F2 = false;
        this.c2 = false;
        this.Z1 = true;
        this.G2 = null;
        this.J2 = null;
        this.K2 = null;
        this.I2.clear();
        this.R0.b();
        this.D2 = 0;
        this.E2 = (byte) 0;
        Utilities.d.c(new tc7(this, (byte) 14));
        if (this.Q1 != null) {
            Utilities.d.a(this.Q1);
            this.Q1 = null;
        }
        h();
        hm.c3(new tc7(this, (byte) 15));
    }

    public final TLRPC.ChatFull O0(long j) {
        return (TLRPC.ChatFull) this.c1.f(j);
    }

    public final ve7 O1(long j) {
        zj6 zj6Var = this.t1;
        ve7 ve7Var = (ve7) zj6Var.f(j);
        if (ve7Var != null && (ve7Var.d || Math.abs(SystemClock.elapsedRealtime() - ve7Var.c) <= 300000)) {
            return ve7Var;
        }
        if (j >= 0 ? !nec.v(Y1(Long.valueOf(j))) : !de2.T(N0(Long.valueOf(-j)))) {
            return null;
        }
        ?? obj = new Object();
        obj.d = true;
        zj6Var.k(j, obj);
        TLRPC.TL_messages_getSponsoredMessages tL_messages_getSponsoredMessages = new TLRPC.TL_messages_getSponsoredMessages();
        tL_messages_getSponsoredMessages.peer = k1(j);
        getConnectionsManager().sendRequest(tL_messages_getSponsoredMessages, new ta7(this, j, (Object) obj, (byte) 0));
        return null;
    }

    public final boolean O2() {
        return !"disabled".equals(this.m4.R2.f);
    }

    public final boolean O3() {
        return this.m4.i3.f;
    }

    public final void O4(final TLObject tLObject, final ArrayList arrayList, final TLRPC.TL_messages_dialogs tL_messages_dialogs, final TLRPC.TL_messages_dialogs tL_messages_dialogs2, final ArrayList arrayList2, final ArrayList arrayList3, final ArrayList arrayList4, final SparseArray sparseArray, final ArrayList arrayList5, final HashMap hashMap, final HashSet hashSet, final Runnable runnable) {
        getConnectionsManager().sendRequest(tLObject, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                boolean z = tLObject2 instanceof TLRPC.TL_messages_chats;
                final ArrayList arrayList6 = arrayList3;
                final ArrayList arrayList7 = arrayList2;
                final TLRPC.TL_messages_dialogs tL_messages_dialogs3 = tL_messages_dialogs;
                final TLRPC.TL_messages_dialogs tL_messages_dialogs4 = tL_messages_dialogs2;
                if (z) {
                    arrayList6.addAll(((TLRPC.TL_messages_chats) tLObject2).chats);
                } else if (tLObject2 instanceof Vector) {
                    Vector vector = (Vector) tLObject2;
                    int size = vector.objects.size();
                    for (int i = 0; i < size; i++) {
                        arrayList7.add((TLRPC.User) vector.objects.get(i));
                    }
                } else if (tLObject2 instanceof TLRPC.TL_messages_peerDialogs) {
                    TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject2;
                    tL_messages_dialogs3.dialogs.addAll(tL_messages_peerDialogs.dialogs);
                    tL_messages_dialogs3.messages.addAll(tL_messages_peerDialogs.messages);
                    tL_messages_dialogs4.dialogs.addAll(tL_messages_peerDialogs.dialogs);
                    tL_messages_dialogs4.messages.addAll(tL_messages_peerDialogs.messages);
                    arrayList7.addAll(tL_messages_peerDialogs.users);
                    arrayList6.addAll(tL_messages_peerDialogs.chats);
                }
                ArrayList arrayList8 = arrayList;
                arrayList8.remove(tLObject);
                if (arrayList8.isEmpty()) {
                    final nh7 messagesStorage = ye7.this.getMessagesStorage();
                    aq3 aq3Var = messagesStorage.a;
                    final ArrayList arrayList9 = arrayList4;
                    final SparseArray sparseArray2 = sparseArray;
                    final ArrayList arrayList10 = arrayList5;
                    final HashMap hashMap2 = hashMap;
                    final HashSet hashSet2 = hashSet;
                    final Runnable runnable2 = runnable;
                    aq3Var.c(new Runnable() {
                        @Override
                        public final void run() {
                            nh7.this.Z0(tL_messages_dialogs3, tL_messages_dialogs4, arrayList7, arrayList6, arrayList9, sparseArray2, arrayList10, hashMap2, hashSet2, runnable2);
                        }
                    });
                }
            }
        });
    }

    public final void P(re7 re7Var) {
        TLRPC.TL_messages_readHistory tL_messages_readHistory;
        if (re7Var.b != 0 && re7Var.c == 0) {
            TLRPC.TL_messages_readDiscussion tL_messages_readDiscussion = new TLRPC.TL_messages_readDiscussion();
            tL_messages_readDiscussion.msg_id = (int) re7Var.b;
            tL_messages_readDiscussion.peer = k1(re7Var.a);
            tL_messages_readDiscussion.read_max_id = re7Var.d;
            getConnectionsManager().sendRequest(tL_messages_readDiscussion, new dg2((byte) 0));
            return;
        }
        boolean B = fh3.B(re7Var.a);
        long j = re7Var.a;
        if (!B) {
            TLRPC.InputPeer k1 = k1(j);
            if (re7Var.c != 0) {
                TLRPC.TL_messages_readSavedHistory tL_messages_readSavedHistory = new TLRPC.TL_messages_readSavedHistory();
                tL_messages_readSavedHistory.parent_peer = k1(re7Var.a);
                tL_messages_readSavedHistory.peer = k1(re7Var.c);
                tL_messages_readSavedHistory.max_id = re7Var.d;
                tL_messages_readHistory = tL_messages_readSavedHistory;
            } else if (k1 instanceof TLRPC.TL_inputPeerChannel) {
                TLRPC.TL_channels_readHistory tL_channels_readHistory = new TLRPC.TL_channels_readHistory();
                tL_channels_readHistory.channel = i1(-re7Var.a);
                tL_channels_readHistory.max_id = re7Var.d;
                tL_messages_readHistory = tL_channels_readHistory;
            } else {
                TLRPC.TL_messages_readHistory tL_messages_readHistory2 = new TLRPC.TL_messages_readHistory();
                tL_messages_readHistory2.peer = k1;
                tL_messages_readHistory2.max_id = re7Var.d;
                tL_messages_readHistory = tL_messages_readHistory2;
            }
            getConnectionsManager().sendRequest(tL_messages_readHistory, new k97(this, (byte) 25));
            return;
        }
        TLRPC.EncryptedChat b1 = b1(Integer.valueOf((int) (j & 4294967295L)));
        byte[] bArr = b1.auth_key;
        if (bArr != null && bArr.length > 1 && (b1 instanceof TLRPC.TL_encryptedChat)) {
            TLRPC.TL_messages_readEncryptedHistory tL_messages_readEncryptedHistory = new TLRPC.TL_messages_readEncryptedHistory();
            TLRPC.TL_inputEncryptedChat tL_inputEncryptedChat = new TLRPC.TL_inputEncryptedChat();
            tL_messages_readEncryptedHistory.peer = tL_inputEncryptedChat;
            tL_inputEncryptedChat.chat_id = b1.id;
            tL_inputEncryptedChat.access_hash = b1.access_hash;
            tL_messages_readEncryptedHistory.max_date = re7Var.e;
            getConnectionsManager().sendRequest(tL_messages_readEncryptedHistory, new dg2((byte) 0));
        }
    }

    public final int P0(long j) {
        TLRPC.ChatFull O0 = t1(this.currentAccount).O0(-j);
        if (O0 != null && (!(O0 instanceof TLRPC.TL_chatFull) ? (O0.flags2 & 8192) != 0 : (O0.flags & 1048576) != 0)) {
            return O0.reactions_limit;
        }
        return this.m4.r3.f();
    }

    public final z8b P1() {
        z8b z8bVar = this.e0;
        if (z8bVar != null) {
            return z8bVar;
        }
        synchronized (w5[this.currentAccount]) {
            z8b z8bVar2 = this.e0;
            if (z8bVar2 != null) {
                return z8bVar2;
            }
            z8b z8bVar3 = new z8b(this.currentAccount);
            this.e0 = z8bVar3;
            return z8bVar3;
        }
    }

    public final boolean P2(long j) {
        if (j != 0 && !fh3.B(j) && j != getUserConfig().e()) {
            String str = "dialog_bar_vis3" + j;
            SharedPreferences sharedPreferences = this.X3;
            if (sharedPreferences.getInt(str, 0) == 2 && ow6.v("dialog_bar_report", j, sharedPreferences, false) && !ow6.v("dialog_bar_replied", j, sharedPreferences, false)) {
                return true;
            }
        }
        return false;
    }

    public final void P3() {
        int i = this.b4;
        if (i < 2) {
            this.b4 = i + 1;
            SharedPreferences sharedPreferences = this.Y3;
            if (sharedPreferences != null) {
                sharedPreferences.edit().putInt("transcribeButtonPressed", this.b4).apply();
            }
        }
    }

    public final void P4(long j, long j2) {
        Q4(2, 0, j, j2, null);
    }

    public final void Q(Activity activity, TLRPC.Chat chat, e eVar, fh7 fh7Var) {
        ie ieVar;
        TLRPC.TL_channels_convertToGigagroup tL_channels_convertToGigagroup = new TLRPC.TL_channels_convertToGigagroup();
        tL_channels_convertToGigagroup.channel = j1(chat);
        if (activity != null) {
            ieVar = new ie(3, null, activity);
        } else {
            ieVar = null;
        }
        int sendRequest = getConnectionsManager().sendRequest(tL_channels_convertToGigagroup, new mo0(this, activity, ieVar, fh7Var, eVar, tL_channels_convertToGigagroup, (byte) 2));
        if (ieVar != null) {
            ieVar.setOnCancelListener(new tb7(this, sendRequest, (byte) 1));
            try {
                ieVar.q(400L);
            } catch (Exception unused) {
            }
        }
    }

    public final ce7 Q0(long j) {
        LongSparseArray longSparseArray = this.i5;
        ce7 ce7Var = (ce7) longSparseArray.get(j);
        if (ce7Var == null) {
            ce7 ce7Var2 = new ce7(this.currentAccount, j);
            longSparseArray.put(j, ce7Var2);
            return ce7Var2;
        }
        return ce7Var;
    }

    public final TL_account.RequirementToContact Q2(long j) {
        if (!getUserConfig().p() && getUserConfig().e() != j) {
            TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) this.U4.f(j);
            if (requirementToContact != null) {
                return requirementToContact;
            }
            TLRPC.User Y1 = Y1(Long.valueOf(j));
            if (Y1 == null || Y1.contact_require_premium || Y1.send_paid_messages_stars != 0) {
                TLRPC.UserFull Z1 = Z1(j);
                if (Z1 != null) {
                    return nec.q(Z1);
                }
                p1(j);
                this.V4.add(Long.valueOf(j));
                oa7 oa7Var = this.W4;
                hm.r(oa7Var);
                hm.d3(oa7Var, 60L);
            }
        }
        return null;
    }

    public final void Q3(int r11, long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye7.Q3(int, long):void");
    }

    public final boolean Q4(final int r17, int r18, final long r19, final long r21, java.lang.String r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye7.Q4(int, int, long, long, java.lang.String):boolean");
    }

    public final void R(Context context, long j, e eVar, ih7 ih7Var, hb2 hb2Var) {
        ie ieVar;
        TLRPC.TL_messages_migrateChat tL_messages_migrateChat = new TLRPC.TL_messages_migrateChat();
        tL_messages_migrateChat.chat_id = j;
        if (context != null) {
            ieVar = new ie(3, null, context);
        } else {
            ieVar = null;
        }
        int sendRequest = getConnectionsManager().sendRequest(tL_messages_migrateChat, new sb7(this, context, ieVar, ih7Var, j, hb2Var, eVar, tL_messages_migrateChat));
        if (ieVar != null) {
            ieVar.setOnCancelListener(new tb7(this, sendRequest, (byte) 0));
            try {
                ieVar.show();
            } catch (Exception unused) {
            }
        }
    }

    public final fc6 R0(long j) {
        TLRPC.Chat N0;
        ?? obj = new Object();
        ArrayList arrayList = (ArrayList) this.x.f(j);
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i);
                long j2 = dialog.id;
                boolean z = true;
                if (j2 < 0 && (N0 = N0(Long.valueOf(-j2))) != null && (N0.forum || (N0.monoforum && de2.A(this.currentAccount, N0, 24)))) {
                    t1(this.currentAccount).h4.h(N0.id);
                    int i2 = obj.a;
                    int[] iArr = s1c.w;
                    int i3 = iArr[0];
                    obj.a = i2 + i3;
                    obj.b += iArr[1];
                    obj.c += iArr[2];
                    obj.d += iArr[4];
                    boolean z2 = obj.e;
                    if (!z2 && i3 > 0) {
                        if (iArr[3] == 0) {
                            z = false;
                        }
                        obj.e = z2 | z;
                    }
                } else {
                    int i4 = obj.a;
                    int i5 = dialog.unread_count;
                    obj.a = i4 + i5;
                    obj.b += dialog.unread_mentions_count;
                    obj.c += dialog.unread_reactions_count;
                    obj.d += dialog.unread_poll_votes_count;
                    boolean z3 = obj.e;
                    if (!z3 && i5 > 0) {
                        obj.e = z3 | (!q2(dialog.id, 0L, null));
                    }
                }
            }
        }
        return obj;
    }

    public final jd R1() {
        jd jdVar = this.k4;
        if (jdVar == null) {
            jd jdVar2 = new jd(this.currentAccount);
            this.k4 = jdVar2;
            return jdVar2;
        }
        return jdVar;
    }

    public final boolean R3(TLRPC.Message message) {
        TLRPC.TL_messageReactions tL_messageReactions;
        if (message == null || fh3.n(message.peer_id) != getUserConfig().e() || (tL_messageReactions = message.reactions) == null || !tL_messageReactions.reactions_as_tags || tL_messageReactions.results == null) {
            return false;
        }
        long Q1 = s67.Q1(getUserConfig().e(), message);
        boolean z = false;
        for (int i = 0; i < message.reactions.results.size(); i++) {
            if (H5(Q1, l79.d(message.reactions.results.get(i).reaction), false)) {
                z = true;
            }
        }
        return z;
    }

    public final void R4(int i, long j) {
        TLRPC.TL_channels_setBoostsToUnblockRestrictions tL_channels_setBoostsToUnblockRestrictions = new TLRPC.TL_channels_setBoostsToUnblockRestrictions();
        tL_channels_setBoostsToUnblockRestrictions.boosts = i;
        tL_channels_setBoostsToUnblockRestrictions.channel = i1(j);
        getConnectionsManager().sendRequest(tL_channels_setBoostsToUnblockRestrictions, new h97(this, j, (byte) 14));
    }

    public final int S(String str, ArrayList arrayList, String str2, int i, boolean z, Location location, String str3, int i2, e eVar) {
        boolean z2 = false;
        if (i == 0 && !z) {
            TLRPC.TL_messages_createChat tL_messages_createChat = new TLRPC.TL_messages_createChat();
            tL_messages_createChat.title = str;
            if (i2 >= 0) {
                tL_messages_createChat.ttl_period = i2;
                tL_messages_createChat.flags |= 1;
            }
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                TLRPC.User Y1 = Y1((Long) arrayList.get(i3));
                if (Y1 != null) {
                    tL_messages_createChat.users.add(r1(Y1));
                }
            }
            return getConnectionsManager().sendRequest(tL_messages_createChat, new e85(this, eVar, tL_messages_createChat, (byte) 16), 2);
        } else if (!z && i != 2 && i != 4 && i != 5) {
            return 0;
        } else {
            TLRPC.TL_channels_createChannel tL_channels_createChannel = new TLRPC.TL_channels_createChannel();
            tL_channels_createChannel.title = str;
            if (str2 == null) {
                str2 = "";
            }
            tL_channels_createChannel.about = str2;
            tL_channels_createChannel.for_import = z;
            if (!z && i != 4 && i != 5) {
                tL_channels_createChannel.broadcast = true;
            } else {
                tL_channels_createChannel.megagroup = true;
            }
            if (i == 5) {
                z2 = true;
            }
            tL_channels_createChannel.forum = z2;
            if (location != null) {
                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                tL_channels_createChannel.geo_point = tL_inputGeoPoint;
                tL_inputGeoPoint.lat = location.getLatitude();
                tL_channels_createChannel.geo_point._long = location.getLongitude();
                tL_channels_createChannel.address = str3;
                tL_channels_createChannel.flags |= 4;
            }
            return getConnectionsManager().sendRequest(tL_channels_createChannel, new e85(this, eVar, tL_channels_createChannel, (byte) 17), 2);
        }
    }

    public final void S0(rfc rfcVar) {
        if (this.d5 != null && System.currentTimeMillis() - this.c5 < 3600000) {
            if (rfcVar != null) {
                rfcVar.a(this.d5);
                return;
            }
            return;
        }
        ArrayList arrayList = this.b5;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.b5 = arrayList;
        }
        if (rfcVar != null) {
            arrayList.add(rfcVar);
        }
        if (this.a5) {
            return;
        }
        this.a5 = true;
        getConnectionsManager().sendRequest(new TL_account.getContentSettings(), new k97(this, (byte) 23));
    }

    public final xbc S1() {
        xbc xbcVar = this.g0;
        if (xbcVar != null) {
            return xbcVar;
        }
        synchronized (w5[this.currentAccount]) {
            xbc xbcVar2 = this.g0;
            if (xbcVar2 != null) {
                return xbcVar2;
            }
            xbc xbcVar3 = new xbc(this.currentAccount);
            this.g0 = xbcVar3;
            return xbcVar3;
        }
    }

    public final boolean S2(boolean z) {
        ArrayList<TL_account.WebDomainException> arrayList;
        int i;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.p5;
        if (tL_webBrowserSettings == null) {
            return false;
        }
        if (z) {
            arrayList = tL_webBrowserSettings.external_exceptions;
        } else {
            arrayList = tL_webBrowserSettings.inapp_exceptions;
        }
        int size = arrayList.size();
        if (getConnectionsManager().isTestBackend()) {
            i = 5;
        } else {
            i = 100;
        }
        if (size < i) {
            return false;
        }
        return true;
    }

    public final void S3(LongSparseIntArray longSparseIntArray, LongSparseIntArray longSparseIntArray2) {
        hm.c3(new aj6(this, longSparseIntArray, longSparseIntArray2, (byte) 21));
    }

    public final void S4(int i, long j) {
        SharedPreferences.Editor edit = this.Y3.edit();
        edit.putInt("chatPendingRequests" + j, i).apply();
    }

    public final long T(int i, long j) {
        NativeByteBuffer nativeByteBuffer;
        NativeByteBuffer nativeByteBuffer2 = null;
        try {
            nativeByteBuffer = new NativeByteBuffer(16);
        } catch (Exception e) {
            e = e;
        }
        try {
            nativeByteBuffer.writeInt32(102);
            nativeByteBuffer.writeInt64(j);
            nativeByteBuffer.writeInt32(i);
        } catch (Exception e2) {
            e = e2;
            nativeByteBuffer2 = nativeByteBuffer;
            fd4.g(e, true);
            nativeByteBuffer = nativeByteBuffer2;
            return getMessagesStorage().A(nativeByteBuffer);
        }
        return getMessagesStorage().A(nativeByteBuffer);
    }

    public final TLRPC.Dialog T0(long j) {
        return (TLRPC.Dialog) this.R.f(j);
    }

    public final boolean T2() {
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.p5;
        if (tL_webBrowserSettings != null && !tL_webBrowserSettings.open_external_browser) {
            return true;
        }
        return false;
    }

    public final void T3(long j, TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants) {
        zj6 zj6Var = new zj6(tL_channels_channelParticipants.participants.size());
        for (int i = 0; i < tL_channels_channelParticipants.participants.size(); i++) {
            TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i);
            zj6Var.k(s67.B1(channelParticipant.peer), channelParticipant);
        }
        nh7 messagesStorage = getMessagesStorage();
        messagesStorage.a.c(new as6(messagesStorage, j, zj6Var, (byte) 10));
        hm.c3(new j71((Object) this, j, (Object) zj6Var, false, (byte) 6));
    }

    public final void T4(boolean z) {
        TL_account.contentSettings contentsettings = this.d5;
        if (contentsettings != null) {
            if (!contentsettings.sensitive_can_change) {
                return;
            }
            contentsettings.sensitive_enabled = z;
        }
        if (this.L3 == null) {
            this.L3 = new HashSet();
        }
        Set set = this.L3;
        if (z) {
            set.add("sensitive");
        } else {
            set.remove("sensitive");
        }
        SharedPreferences sharedPreferences = this.Y3;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putStringSet("ignoreRestrictionReasons", this.L3).apply();
        }
        TL_account.setContentSettings setcontentsettings = new TL_account.setContentSettings();
        setcontentsettings.sensitive_enabled = z;
        getConnectionsManager().sendRequest(setcontentsettings, new dg2((byte) 2));
    }

    public final void U(long j, long j2) {
        nh7 messagesStorage = getMessagesStorage();
        messagesStorage.getClass();
        messagesStorage.J(new eg7(messagesStorage, 0, j, j2, (byte) 5));
        TLRPC.TL_messages_deleteParticipantReactions tL_messages_deleteParticipantReactions = new TLRPC.TL_messages_deleteParticipantReactions();
        tL_messages_deleteParticipantReactions.peer = k1(j);
        tL_messages_deleteParticipantReactions.participant = k1(j2);
        getConnectionsManager().sendRequestTyped(tL_messages_deleteParticipantReactions, new pq0((byte) 0));
    }

    public final ArrayList U0() {
        ArrayList arrayList = this.H0;
        if (arrayList != null) {
            return arrayList;
        }
        return this.G0;
    }

    public final boolean U2(String str) {
        boolean f2;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.p5;
        if (tL_webBrowserSettings != null && str != null) {
            String J0 = hm.J0(str, false);
            if (J0 == null) {
                J0 = hm.J0("//".concat(str), false);
            }
            if (tL_webBrowserSettings.open_external_browser) {
                f2 = !f2(J0, tL_webBrowserSettings.inapp_exceptions);
            } else {
                f2 = f2(J0, tL_webBrowserSettings.external_exceptions);
            }
            if (!f2) {
                return true;
            }
        }
        return false;
    }

    public final void U3(final TLRPC.messages_Dialogs messages_dialogs, final ArrayList arrayList, final ArrayList arrayList2, final int i, final int i2, final int i3, final int i4, final boolean z, final boolean z2, final boolean z3) {
        Utilities.d.c(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.hb7.run():void");
            }
        });
    }

    public final void U4(long j, int i, ArrayList arrayList, int i2, Boolean bool, p92 p92Var, o92 o92Var) {
        TLRPC.TL_messages_setChatAvailableReactions tL_messages_setChatAvailableReactions = new TLRPC.TL_messages_setChatAvailableReactions();
        tL_messages_setChatAvailableReactions.peer = k1(-j);
        if (i != 2 && !arrayList.isEmpty()) {
            if (i == 0) {
                tL_messages_setChatAvailableReactions.available_reactions = new TLRPC.TL_chatReactionsAll();
            } else {
                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = new TLRPC.TL_chatReactionsSome();
                tL_messages_setChatAvailableReactions.available_reactions = tL_chatReactionsSome;
                tL_chatReactionsSome.reactions.addAll(arrayList);
            }
        } else {
            tL_messages_setChatAvailableReactions.available_reactions = new TLRPC.TL_chatReactionsNone();
        }
        if (bool != null) {
            tL_messages_setChatAvailableReactions.flags |= 2;
            tL_messages_setChatAvailableReactions.paid_enabled = bool.booleanValue();
        }
        tL_messages_setChatAvailableReactions.flags |= 1;
        tL_messages_setChatAvailableReactions.reactions_limit = i2;
        getConnectionsManager().sendRequest(tL_messages_setChatAvailableReactions, new xs2(this, j, tL_messages_setChatAvailableReactions, o92Var, p92Var, (byte) 1));
        TLRPC.ChatFull O0 = O0(j);
        if (O0 != null) {
            if (O0 instanceof TLRPC.TL_channelFull) {
                O0.flags2 |= 8192;
            } else {
                O0.flags |= 1048576;
            }
            O0.reactions_limit = i2;
            if (bool != null) {
                O0.paid_reactions_available = bool.booleanValue();
            }
            getMessagesStorage().P1(O0, false);
        }
    }

    public final void V(int i, long j, boolean z) {
        W(j, 1, i, 0, z, null, 0L);
    }

    public final he7 V0(long j) {
        zj6 zj6Var = this.B4;
        he7 he7Var = (he7) zj6Var.f(j);
        if (he7Var == null) {
            he7 he7Var2 = new he7(this, j);
            zj6Var.k(j, he7Var2);
            return he7Var2;
        }
        return he7Var;
    }

    public final boolean V2() {
        if (!T2()) {
            TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.p5;
            if (tL_webBrowserSettings == null || tL_webBrowserSettings.display_close_button) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void V3(final org.telegram.tgnet.TLRPC.messages_Messages r50, final int r51, long r52, final long r54, final int r56, final int r57, final int r58, final boolean r59, final int r60, final int r61, final int r62, final int r63, final int r64, final int r65, final boolean r66, final int r67, long r68, final int r70, final boolean r71, final int r72, final boolean r73, final boolean r74, final defpackage.svb r75) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye7.V3(org.telegram.tgnet.TLRPC$messages_Messages, int, long, long, int, int, int, boolean, int, int, int, int, int, int, boolean, int, long, int, boolean, int, boolean, boolean, svb):void");
    }

    public final void V4(long j, TLRPC.TL_chatBannedRights tL_chatBannedRights, boolean z, e eVar) {
        if (tL_chatBannedRights == null) {
            return;
        }
        TLRPC.TL_messages_editChatDefaultBannedRights tL_messages_editChatDefaultBannedRights = new TLRPC.TL_messages_editChatDefaultBannedRights();
        tL_messages_editChatDefaultBannedRights.peer = k1(-j);
        tL_messages_editChatDefaultBannedRights.banned_rights = tL_chatBannedRights;
        getConnectionsManager().sendRequestTypedAndProcessUpdates(tL_messages_editChatDefaultBannedRights, new lc((byte) 0), new yc7(this, j, eVar, tL_messages_editChatDefaultBannedRights, z));
    }

    public final void W(long r32, int r34, int r35, int r36, boolean r37, org.telegram.tgnet.TLRPC.InputPeer r38, long r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye7.W(long, int, int, int, boolean, org.telegram.tgnet.TLRPC$InputPeer, long):void");
    }

    public final int W0(TLRPC.Dialog dialog) {
        if (dialog == null) {
            return 0;
        }
        int i = dialog.unread_count;
        TLRPC.Chat N0 = N0(Long.valueOf(-dialog.id));
        if (N0 != null && (N0.forum || N0.monoforum)) {
            this.h4.h(-dialog.id);
            return s1c.w[0];
        }
        return i;
    }

    public final void W3(int i, int i2, long j) {
        if (f21.a) {
            um8.q(j, ht2.p("processNewChannelDifferenceParams pts = ", i, " pts_count = ", i2, " channeldId = "));
        }
        LongSparseIntArray longSparseIntArray = this.P0;
        int i3 = longSparseIntArray.get(j);
        if (i3 == 0) {
            i3 = getMessagesStorage().O(j);
            if (i3 == 0) {
                i3 = 1;
            }
            longSparseIntArray.put(j, i3);
        }
        if (i3 + i2 == i) {
            if (f21.a) {
                fd4.b("APPLY CHANNEL PTS");
            }
            longSparseIntArray.put(j, i);
            nh7 messagesStorage = getMessagesStorage();
            messagesStorage.a.c(new mf7(messagesStorage, i, j, (byte) 5));
        } else if (i3 != i) {
            LongSparseLongArray longSparseLongArray = this.O0;
            long j2 = longSparseLongArray.get(j);
            if (!((Boolean) this.Q0.g(j, Boolean.FALSE)).booleanValue() && j2 != 0 && Math.abs(System.currentTimeMillis() - j2) > 1500) {
                J0(j);
                return;
            }
            if (f21.a) {
                fd4.b("ADD CHANNEL UPDATE TO QUEUE pts = " + i + " pts_count = " + i2);
            }
            if (j2 == 0) {
                longSparseLongArray.put(j, System.currentTimeMillis());
            }
            TLRPC.Updates updates = new TLRPC.Updates();
            updates.pts = i;
            updates.pts_count = i2;
            updates.chat_id = j;
            zj6 zj6Var = this.N0;
            ArrayList arrayList = (ArrayList) zj6Var.f(j);
            if (arrayList == null) {
                arrayList = te4.s(zj6Var, j);
            }
            arrayList.add(updates);
        }
    }

    public final void W4(int i, long j) {
        TLRPC.UserFull userFull;
        TLRPC.TL_messages_setHistoryTTL tL_messages_setHistoryTTL = new TLRPC.TL_messages_setHistoryTTL();
        tL_messages_setHistoryTTL.peer = k1(j);
        tL_messages_setHistoryTTL.period = i;
        getConnectionsManager().sendRequest(tL_messages_setHistoryTTL, new k97(this, (byte) 4));
        TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().R.f(j);
        if (dialog != null) {
            dialog.ttl_period = i;
        }
        nh7 messagesStorage = getMessagesStorage();
        messagesStorage.a.c(new mf7(messagesStorage, i, j, (byte) 1));
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        TLRPC.ChatFull chatFull = null;
        if (i2 > 0) {
            userFull = Z1(j);
            if (userFull != null) {
                userFull.ttl_period = i;
                userFull.flags |= 16384;
            }
        } else {
            TLRPC.ChatFull O0 = O0(-j);
            if (O0 != null) {
                O0.ttl_period = i;
                boolean z = O0 instanceof TLRPC.TL_channelFull;
                int i3 = O0.flags;
                if (z) {
                    O0.flags = i3 | 16777216;
                } else {
                    O0.flags = i3 | 16384;
                }
            }
            chatFull = O0;
            userFull = null;
        }
        if (chatFull != null) {
            op7 notificationCenter = getNotificationCenter();
            Boolean bool = Boolean.FALSE;
            notificationCenter.k(op7.T, chatFull, 0, bool, bool);
        } else if (userFull != null) {
            getNotificationCenter().k(op7.E0, Long.valueOf(j), userFull);
        }
    }

    public final void X(ArrayList arrayList, ArrayList arrayList2, TLRPC.EncryptedChat encryptedChat, long j, int i, boolean z, int i2) {
        Y(arrayList, arrayList2, encryptedChat, j, z, i2, false, 0L, null, i);
    }

    public final ArrayList X0(int i) {
        ArrayList arrayList = (ArrayList) this.w.get(i);
        if (arrayList == null) {
            return new ArrayList();
        }
        return arrayList;
    }

    public final long X1(int i) {
        if (i == 0) {
            return this.Y0;
        }
        if (i == 1) {
            return this.Z0;
        }
        if (i == 2) {
            return this.a1;
        }
        return 0L;
    }

    public final void X2(TLRPC.TL_help_appConfig tL_help_appConfig) {
        boolean z;
        int i;
        char c;
        TLRPC.TL_jsonObject tL_jsonObject;
        int i2;
        boolean z2;
        int i3;
        int i4;
        TLRPC.TL_jsonObject tL_jsonObject2;
        boolean z3;
        long parseLong;
        int i5;
        boolean H4;
        HashMap hashMap;
        TLRPC.TL_jsonObject tL_jsonObject3;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        char c2;
        int i11;
        int i12;
        ArrayList<TLRPC.TL_jsonObjectValue> arrayList;
        char c3;
        int i13;
        HashMap hashMap2;
        int i14;
        int i15;
        if (tL_help_appConfig != null) {
            TLRPC.JSONValue jSONValue = tL_help_appConfig.config;
            if (jSONValue instanceof TLRPC.TL_jsonObject) {
                TLRPC.TL_jsonObject tL_jsonObject4 = (TLRPC.TL_jsonObject) jSONValue;
                SharedPreferences.Editor edit = this.Y3.edit();
                this.L3 = new HashSet();
                this.Y3.edit().remove("ignoreRestrictionReasons").apply();
                pt2 pt2Var = this.m4.a;
                HashMap hashMap3 = pt2Var.a;
                ArrayList arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                int size = tL_jsonObject4.value.size();
                for (int i16 = 0; i16 < size; i16++) {
                    TLRPC.TL_jsonObjectValue tL_jsonObjectValue = tL_jsonObject4.value.get(i16);
                    et2 et2Var = (et2) hashMap3.get(tL_jsonObjectValue.key);
                    if (et2Var != null && tL_jsonObjectValue.value != null) {
                        hashSet.add(et2Var);
                        if (et2Var.b(edit, tL_jsonObjectValue.value) && !arrayList2.contains(et2Var)) {
                            arrayList2.add(et2Var);
                        }
                    }
                }
                for (et2 et2Var2 : hashMap3.values()) {
                    if (!hashSet.contains(et2Var2) && et2Var2.c(edit)) {
                        arrayList2.add(et2Var2);
                    }
                }
                pt2Var.c.addAll(arrayList2);
                int size2 = tL_jsonObject4.value.size();
                boolean z4 = !arrayList2.isEmpty();
                int i17 = 0;
                int i18 = 0;
                int i19 = 0;
                TLRPC.TL_jsonObject tL_jsonObject5 = null;
                boolean z5 = false;
                while (i17 < size2) {
                    TLRPC.TL_jsonObjectValue tL_jsonObjectValue2 = tL_jsonObject4.value.get(i17);
                    String str = tL_jsonObjectValue2.key;
                    str.getClass();
                    switch (str.hashCode()) {
                        case -2031587591:
                            if (str.equals("telegram_antispam_user_id")) {
                                c = 0;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1688620344:
                            if (str.equals("dialog_filters_tooltip")) {
                                c = 1;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1318497457:
                            if (str.equals("ignore_restriction_reasons")) {
                                c = 2;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1133154193:
                            if (str.equals("lite_app_options")) {
                                c = 3;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1086302656:
                            if (str.equals("lite_device_class")) {
                                c = 4;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1032177933:
                            if (str.equals("emojies_send_dice")) {
                                c = 5;
                                break;
                            }
                            c = 65535;
                            break;
                        case -538467216:
                            if (str.equals("ton_stakedice_stake_suggested_amounts")) {
                                c = 6;
                                break;
                            }
                            c = 65535;
                            break;
                        case -381432266:
                            if (str.equals("premium_promo_order")) {
                                c = 7;
                                break;
                            }
                            c = 65535;
                            break;
                        case -297801185:
                            if (str.equals("business_promo_order")) {
                                c = '\b';
                                break;
                            }
                            c = 65535;
                            break;
                        case -232883529:
                            if (str.equals("emojies_send_dice_success")) {
                                c = '\t';
                                break;
                            }
                            c = 65535;
                            break;
                        case 59202071:
                            if (str.equals("stargifts_craft_attribute_permilles")) {
                                c = '\n';
                                break;
                            }
                            c = 65535;
                            break;
                        case 222975416:
                            if (str.equals("gif_search_emojies")) {
                                c = 11;
                                break;
                            }
                            c = 65535;
                            break;
                        case 280936278:
                            if (str.equals("stories_posting")) {
                                c = '\f';
                                break;
                            }
                            c = 65535;
                            break;
                        case 812427767:
                            if (str.equals("login_google_oauth_client_id")) {
                                c = '\r';
                                break;
                            }
                            c = 65535;
                            break;
                        case 992898905:
                            if (str.equals("inapp_update_check_delay")) {
                                c = 14;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1181024400:
                            if (str.equals("stars_groupcall_message_limits")) {
                                c = 15;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1366527782:
                            if (str.equals("transcribe_audio_trial_cooldown_until")) {
                                c = 16;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1468149675:
                            if (str.equals("transcribe_audio_trial_weekly_number")) {
                                c = 17;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1520575749:
                            if (str.equals("whitelisted_bots")) {
                                c = 18;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1620518362:
                            if (str.equals("android_database_migration")) {
                                c = 19;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1637671355:
                            if (str.equals("web_app_allowed_protocols")) {
                                c = 20;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1850325103:
                            if (str.equals("emojies_sounds")) {
                                c = 21;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1953570861:
                            if (str.equals("starref_start_param_prefixes")) {
                                c = 22;
                                break;
                            }
                            c = 65535;
                            break;
                        default:
                            c = 65535;
                            break;
                    }
                    switch (c) {
                        case 0:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size2;
                            z2 = z4;
                            i3 = i17;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z5;
                            TLRPC.JSONValue jSONValue2 = tL_jsonObjectValue2.value;
                            if (jSONValue2 instanceof TLRPC.TL_jsonString) {
                                try {
                                    parseLong = Long.parseLong(((TLRPC.TL_jsonString) jSONValue2).value);
                                } catch (Exception e) {
                                    fd4.g(e, true);
                                }
                                if (parseLong != this.M3) {
                                    this.M3 = parseLong;
                                    edit.putLong("telegramAntispamUserId", parseLong);
                                    z4 = true;
                                    tL_jsonObject5 = tL_jsonObject2;
                                    z5 = z3;
                                    i18 = i4;
                                    i17 = i3 + 1;
                                    tL_jsonObject4 = tL_jsonObject;
                                    size2 = i2;
                                }
                                z4 = z2;
                                tL_jsonObject5 = tL_jsonObject2;
                                z5 = z3;
                                i18 = i4;
                                i17 = i3 + 1;
                                tL_jsonObject4 = tL_jsonObject;
                                size2 = i2;
                            }
                            tL_jsonObject5 = tL_jsonObject2;
                            z5 = z3;
                            i18 = i4;
                            z4 = z2;
                            i17 = i3 + 1;
                            tL_jsonObject4 = tL_jsonObject;
                            size2 = i2;
                        case 1:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size2;
                            z2 = z4;
                            i3 = i17;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z5;
                            TLRPC.JSONValue jSONValue3 = tL_jsonObjectValue2.value;
                            if (jSONValue3 instanceof TLRPC.TL_jsonBool) {
                                boolean z6 = ((TLRPC.TL_jsonBool) jSONValue3).value;
                                if (z6 != this.n3) {
                                    this.n3 = z6;
                                    edit.putBoolean("showFiltersTooltip", z6);
                                    getNotificationCenter().k(op7.Q2, new Object[0]);
                                    z4 = true;
                                    tL_jsonObject5 = tL_jsonObject2;
                                    z5 = z3;
                                    i18 = i4;
                                    i17 = i3 + 1;
                                    tL_jsonObject4 = tL_jsonObject;
                                    size2 = i2;
                                }
                                z4 = z2;
                                tL_jsonObject5 = tL_jsonObject2;
                                z5 = z3;
                                i18 = i4;
                                i17 = i3 + 1;
                                tL_jsonObject4 = tL_jsonObject;
                                size2 = i2;
                            }
                            tL_jsonObject5 = tL_jsonObject2;
                            z5 = z3;
                            i18 = i4;
                            z4 = z2;
                            i17 = i3 + 1;
                            tL_jsonObject4 = tL_jsonObject;
                            size2 = i2;
                        case 2:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size2;
                            z2 = z4;
                            i3 = i17;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z5;
                            HashSet hashSet2 = new HashSet();
                            TLRPC.JSONValue jSONValue4 = tL_jsonObjectValue2.value;
                            if (jSONValue4 instanceof TLRPC.TL_jsonArray) {
                                TLRPC.TL_jsonArray tL_jsonArray = (TLRPC.TL_jsonArray) jSONValue4;
                                int size3 = tL_jsonArray.value.size();
                                for (int i20 = 0; i20 < size3; i20++) {
                                    TLRPC.JSONValue jSONValue5 = tL_jsonArray.value.get(i20);
                                    if (jSONValue5 instanceof TLRPC.TL_jsonString) {
                                        hashSet2.add(((TLRPC.TL_jsonString) jSONValue5).value.toLowerCase());
                                    }
                                }
                            }
                            if (!this.L3.equals(hashSet2)) {
                                this.L3 = hashSet2;
                                edit.putStringSet("ignoreRestrictionReasons", hashSet2);
                                tL_jsonObject5 = tL_jsonObject2;
                                z5 = z3;
                                i18 = i4;
                                z4 = true;
                                i17 = i3 + 1;
                                tL_jsonObject4 = tL_jsonObject;
                                size2 = i2;
                            }
                            tL_jsonObject5 = tL_jsonObject2;
                            z5 = z3;
                            i18 = i4;
                            z4 = z2;
                            i17 = i3 + 1;
                            tL_jsonObject4 = tL_jsonObject;
                            size2 = i2;
                        case 3:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size2;
                            z2 = z4;
                            i3 = i17;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z5;
                            TLRPC.JSONValue jSONValue6 = tL_jsonObjectValue2.value;
                            if (jSONValue6 instanceof TLRPC.TL_jsonObject) {
                                tL_jsonObject5 = (TLRPC.TL_jsonObject) jSONValue6;
                                z5 = z3;
                                i18 = i4;
                                z4 = z2;
                                i17 = i3 + 1;
                                tL_jsonObject4 = tL_jsonObject;
                                size2 = i2;
                            }
                            tL_jsonObject5 = tL_jsonObject2;
                            z5 = z3;
                            i18 = i4;
                            z4 = z2;
                            i17 = i3 + 1;
                            tL_jsonObject4 = tL_jsonObject;
                            size2 = i2;
                        case 4:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size2;
                            z2 = z4;
                            i3 = i17;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z5;
                            TLRPC.JSONValue jSONValue7 = tL_jsonObjectValue2.value;
                            if ((jSONValue7 instanceof TLRPC.TL_jsonNumber) && (i5 = (int) ((TLRPC.TL_jsonNumber) jSONValue7).value) > 0) {
                                rha.v(i5 - 1);
                            }
                            tL_jsonObject5 = tL_jsonObject2;
                            z5 = z3;
                            i18 = i4;
                            z4 = z2;
                            i17 = i3 + 1;
                            tL_jsonObject4 = tL_jsonObject;
                            size2 = i2;
                            break;
                        case 5:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size2;
                            z2 = z4;
                            i3 = i17;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z5;
                            HashSet hashSet3 = new HashSet();
                            TLRPC.JSONValue jSONValue8 = tL_jsonObjectValue2.value;
                            if (jSONValue8 instanceof TLRPC.TL_jsonArray) {
                                TLRPC.TL_jsonArray tL_jsonArray2 = (TLRPC.TL_jsonArray) jSONValue8;
                                int size4 = tL_jsonArray2.value.size();
                                for (int i21 = 0; i21 < size4; i21++) {
                                    TLRPC.JSONValue jSONValue9 = tL_jsonArray2.value.get(i21);
                                    if (jSONValue9 instanceof TLRPC.TL_jsonString) {
                                        hashSet3.add(((TLRPC.TL_jsonString) jSONValue9).value.replace("️", ""));
                                    }
                                }
                            }
                            if (!this.z3.equals(hashSet3)) {
                                this.z3 = hashSet3;
                                edit.putStringSet("diceEmojies", hashSet3);
                                tL_jsonObject5 = tL_jsonObject2;
                                z5 = z3;
                                i18 = i4;
                                z4 = true;
                                i17 = i3 + 1;
                                tL_jsonObject4 = tL_jsonObject;
                                size2 = i2;
                            }
                            tL_jsonObject5 = tL_jsonObject2;
                            z5 = z3;
                            i18 = i4;
                            z4 = z2;
                            i17 = i3 + 1;
                            tL_jsonObject4 = tL_jsonObject;
                            size2 = i2;
                        case 6:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size2;
                            z2 = z4;
                            i3 = i17;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z5;
                            TLRPC.JSONValue jSONValue10 = tL_jsonObjectValue2.value;
                            if (jSONValue10 instanceof TLRPC.TL_jsonArray) {
                                TLRPC.TL_jsonArray tL_jsonArray3 = (TLRPC.TL_jsonArray) jSONValue10;
                                long[] jArr = new long[tL_jsonArray3.value.size()];
                                for (int i22 = 0; i22 < tL_jsonArray3.value.size(); i22++) {
                                    if (tL_jsonArray3.value.get(i22) instanceof TLRPC.TL_jsonNumber) {
                                        jArr[i22] = (long) ((TLRPC.TL_jsonNumber) tL_jsonArray3.value.get(i22)).value;
                                    }
                                }
                                if (!Arrays.equals(jArr, this.V3)) {
                                    this.V3 = jArr;
                                    edit.putString("tonStakediceStakeSuggestedAmounts", (String) DesugarArrays.stream(jArr).mapToObj(new Object()).collect(Collectors.joining(",")));
                                    z4 = true;
                                    tL_jsonObject5 = tL_jsonObject2;
                                    z5 = z3;
                                    i18 = i4;
                                    i17 = i3 + 1;
                                    tL_jsonObject4 = tL_jsonObject;
                                    size2 = i2;
                                }
                                z4 = z2;
                                tL_jsonObject5 = tL_jsonObject2;
                                z5 = z3;
                                i18 = i4;
                                i17 = i3 + 1;
                                tL_jsonObject4 = tL_jsonObject;
                                size2 = i2;
                            }
                            tL_jsonObject5 = tL_jsonObject2;
                            z5 = z3;
                            i18 = i4;
                            z4 = z2;
                            i17 = i3 + 1;
                            tL_jsonObject4 = tL_jsonObject;
                            size2 = i2;
                        case 7:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size2;
                            z2 = z4;
                            i3 = i17;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z5;
                            TLRPC.JSONValue jSONValue11 = tL_jsonObjectValue2.value;
                            if (jSONValue11 instanceof TLRPC.TL_jsonArray) {
                                H4 = H4("premiumFeaturesTypesToPosition", this.E0, edit, ((TLRPC.TL_jsonArray) jSONValue11).value);
                                z4 = z2 | H4;
                                tL_jsonObject5 = tL_jsonObject2;
                                z5 = z3;
                                i18 = i4;
                                i17 = i3 + 1;
                                tL_jsonObject4 = tL_jsonObject;
                                size2 = i2;
                            }
                            tL_jsonObject5 = tL_jsonObject2;
                            z5 = z3;
                            i18 = i4;
                            z4 = z2;
                            i17 = i3 + 1;
                            tL_jsonObject4 = tL_jsonObject;
                            size2 = i2;
                        case '\b':
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size2;
                            z2 = z4;
                            i3 = i17;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z5;
                            TLRPC.JSONValue jSONValue12 = tL_jsonObjectValue2.value;
                            if (jSONValue12 instanceof TLRPC.TL_jsonArray) {
                                H4 = H4("businessFeaturesTypesToPosition", this.F0, edit, ((TLRPC.TL_jsonArray) jSONValue12).value);
                                z4 = z2 | H4;
                                tL_jsonObject5 = tL_jsonObject2;
                                z5 = z3;
                                i18 = i4;
                                i17 = i3 + 1;
                                tL_jsonObject4 = tL_jsonObject;
                                size2 = i2;
                            }
                            tL_jsonObject5 = tL_jsonObject2;
                            z5 = z3;
                            i18 = i4;
                            z4 = z2;
                            i17 = i3 + 1;
                            tL_jsonObject4 = tL_jsonObject;
                            size2 = i2;
                        case '\t':
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size2;
                            z2 = z4;
                            i3 = i17;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z5;
                            try {
                                hashMap = new HashMap();
                                TLRPC.JSONValue jSONValue13 = tL_jsonObjectValue2.value;
                                if (jSONValue13 instanceof TLRPC.TL_jsonObject) {
                                    TLRPC.TL_jsonObject tL_jsonObject6 = (TLRPC.TL_jsonObject) jSONValue13;
                                    int size5 = tL_jsonObject6.value.size();
                                    int i23 = 0;
                                    while (i23 < size5) {
                                        TLRPC.TL_jsonObjectValue tL_jsonObjectValue3 = tL_jsonObject6.value.get(i23);
                                        TLRPC.JSONValue jSONValue14 = tL_jsonObjectValue3.value;
                                        if (jSONValue14 instanceof TLRPC.TL_jsonObject) {
                                            TLRPC.TL_jsonObject tL_jsonObject7 = (TLRPC.TL_jsonObject) jSONValue14;
                                            int size6 = tL_jsonObject7.value.size();
                                            int i24 = 0;
                                            int i25 = Integer.MAX_VALUE;
                                            int i26 = Integer.MAX_VALUE;
                                            while (i24 < size6) {
                                                TLRPC.TL_jsonObjectValue tL_jsonObjectValue4 = tL_jsonObject7.value.get(i24);
                                                TLRPC.TL_jsonObject tL_jsonObject8 = tL_jsonObject6;
                                                if (tL_jsonObjectValue4.value instanceof TLRPC.TL_jsonNumber) {
                                                    i9 = size5;
                                                    if ("value".equals(tL_jsonObjectValue4.key)) {
                                                        i10 = i23;
                                                        i26 = (int) ((TLRPC.TL_jsonNumber) tL_jsonObjectValue4.value).value;
                                                    } else {
                                                        i10 = i23;
                                                        if ("frame_start".equals(tL_jsonObjectValue4.key)) {
                                                            i25 = (int) ((TLRPC.TL_jsonNumber) tL_jsonObjectValue4.value).value;
                                                        }
                                                    }
                                                } else {
                                                    i9 = size5;
                                                    i10 = i23;
                                                }
                                                i24++;
                                                tL_jsonObject6 = tL_jsonObject8;
                                                size5 = i9;
                                                i23 = i10;
                                            }
                                            tL_jsonObject3 = tL_jsonObject6;
                                            i6 = size5;
                                            i7 = i23;
                                            if (i25 != Integer.MAX_VALUE && (i8 = i26) != Integer.MAX_VALUE) {
                                                hashMap.put(tL_jsonObjectValue3.key.replace("️", ""), new ie7(i25, i8));
                                            }
                                        } else {
                                            tL_jsonObject3 = tL_jsonObject6;
                                            i6 = size5;
                                            i7 = i23;
                                        }
                                        i23 = i7 + 1;
                                        tL_jsonObject6 = tL_jsonObject3;
                                        size5 = i6;
                                    }
                                }
                            } catch (Exception e2) {
                                fd4.g(e2, true);
                                break;
                            }
                            if (!this.B3.equals(hashMap)) {
                                this.B3 = hashMap;
                                SerializedData serializedData = new SerializedData();
                                serializedData.writeInt32(this.B3.size());
                                for (Map.Entry entry : this.B3.entrySet()) {
                                    serializedData.writeString((String) entry.getKey());
                                    ie7 ie7Var = (ie7) entry.getValue();
                                    serializedData.writeInt32(ie7Var.a);
                                    serializedData.writeInt32(ie7Var.b);
                                }
                                edit.putString("diceSuccess", Base64.encodeToString(serializedData.toByteArray(), 0));
                                serializedData.cleanup();
                                z4 = true;
                                tL_jsonObject5 = tL_jsonObject2;
                                z5 = z3;
                                i18 = i4;
                                i17 = i3 + 1;
                                tL_jsonObject4 = tL_jsonObject;
                                size2 = i2;
                            }
                            z4 = z2;
                            tL_jsonObject5 = tL_jsonObject2;
                            z5 = z3;
                            i18 = i4;
                            i17 = i3 + 1;
                            tL_jsonObject4 = tL_jsonObject;
                            size2 = i2;
                            break;
                        case '\n':
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size2;
                            z2 = z4;
                            i3 = i17;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z5;
                            TLRPC.JSONValue jSONValue15 = tL_jsonObjectValue2.value;
                            if (jSONValue15 instanceof TLRPC.TL_jsonArray) {
                                TLRPC.TL_jsonArray tL_jsonArray4 = (TLRPC.TL_jsonArray) jSONValue15;
                                int[][] iArr = new int[tL_jsonArray4.value.size()];
                                for (int i27 = 0; i27 < tL_jsonArray4.value.size(); i27++) {
                                    if (tL_jsonArray4.value.get(i27) instanceof TLRPC.TL_jsonArray) {
                                        TLRPC.TL_jsonArray tL_jsonArray5 = (TLRPC.TL_jsonArray) tL_jsonArray4.value.get(i27);
                                        iArr[i27] = new int[tL_jsonArray5.value.size()];
                                        for (int i28 = 0; i28 < tL_jsonArray5.value.size(); i28++) {
                                            if (tL_jsonArray5.value.get(i28) instanceof TLRPC.TL_jsonNumber) {
                                                iArr[i27][i28] = (int) ((TLRPC.TL_jsonNumber) tL_jsonArray5.value.get(i28)).value;
                                            }
                                        }
                                    }
                                }
                                if (!Arrays.deepEquals(iArr, this.W3)) {
                                    this.W3 = iArr;
                                    edit.putString("stargiftsCraftAttributesPermilles", (String) DesugarArrays.stream(iArr).map(new x00((byte) 14)).collect(Collectors.joining(",,")));
                                    tL_jsonObject5 = tL_jsonObject2;
                                    z5 = z3;
                                    i18 = i4;
                                    z4 = true;
                                    i17 = i3 + 1;
                                    tL_jsonObject4 = tL_jsonObject;
                                    size2 = i2;
                                }
                            }
                            tL_jsonObject5 = tL_jsonObject2;
                            z5 = z3;
                            i18 = i4;
                            z4 = z2;
                            i17 = i3 + 1;
                            tL_jsonObject4 = tL_jsonObject;
                            size2 = i2;
                        case 11:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size2;
                            z2 = z4;
                            i3 = i17;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z5;
                            ArrayList arrayList3 = new ArrayList();
                            TLRPC.JSONValue jSONValue16 = tL_jsonObjectValue2.value;
                            if (jSONValue16 instanceof TLRPC.TL_jsonArray) {
                                TLRPC.TL_jsonArray tL_jsonArray6 = (TLRPC.TL_jsonArray) jSONValue16;
                                int size7 = tL_jsonArray6.value.size();
                                for (int i29 = 0; i29 < size7; i29++) {
                                    TLRPC.JSONValue jSONValue17 = tL_jsonArray6.value.get(i29);
                                    if (jSONValue17 instanceof TLRPC.TL_jsonString) {
                                        arrayList3.add(((TLRPC.TL_jsonString) jSONValue17).value.replace("️", ""));
                                    }
                                }
                            }
                            if (!this.y3.equals(arrayList3)) {
                                this.y3 = arrayList3;
                                SerializedData serializedData2 = new SerializedData();
                                serializedData2.writeInt32(this.y3.size());
                                int size8 = this.y3.size();
                                for (int i30 = 0; i30 < size8; i30++) {
                                    serializedData2.writeString((String) this.y3.get(i30));
                                }
                                edit.putString("gifSearchEmojies", Base64.encodeToString(serializedData2.toByteArray(), 0));
                                serializedData2.cleanup();
                                tL_jsonObject5 = tL_jsonObject2;
                                z5 = z3;
                                i18 = i4;
                                z4 = true;
                                i17 = i3 + 1;
                                tL_jsonObject4 = tL_jsonObject;
                                size2 = i2;
                            }
                            tL_jsonObject5 = tL_jsonObject2;
                            z5 = z3;
                            i18 = i4;
                            z4 = z2;
                            i17 = i3 + 1;
                            tL_jsonObject4 = tL_jsonObject;
                            size2 = i2;
                        case '\f':
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size2;
                            z2 = z4;
                            i3 = i17;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z5;
                            TLRPC.JSONValue jSONValue18 = tL_jsonObjectValue2.value;
                            if (jSONValue18 instanceof TLRPC.TL_jsonString) {
                                TLRPC.TL_jsonString tL_jsonString = (TLRPC.TL_jsonString) jSONValue18;
                                if (!TextUtils.equals(tL_jsonString.value, this.S3)) {
                                    String str2 = tL_jsonString.value;
                                    this.S3 = str2;
                                    edit.putString("storiesPosting", str2);
                                    z4 = true;
                                    z5 = true;
                                } else {
                                    z5 = z3;
                                    z4 = z2;
                                }
                                tL_jsonObject5 = tL_jsonObject2;
                                i18 = i4;
                                i17 = i3 + 1;
                                tL_jsonObject4 = tL_jsonObject;
                                size2 = i2;
                            }
                            tL_jsonObject5 = tL_jsonObject2;
                            z5 = z3;
                            i18 = i4;
                            z4 = z2;
                            i17 = i3 + 1;
                            tL_jsonObject4 = tL_jsonObject;
                            size2 = i2;
                        case '\r':
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size2;
                            z2 = z4;
                            i3 = i17;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z5;
                            TLRPC.JSONValue jSONValue19 = tL_jsonObjectValue2.value;
                            if (jSONValue19 instanceof TLRPC.TL_jsonString) {
                                String str3 = ((TLRPC.TL_jsonString) jSONValue19).value;
                                if (!Objects.equals(f21.h, str3)) {
                                    f21.h = str3;
                                    edit.putString("googleAuthClientId", str3);
                                    z4 = true;
                                    tL_jsonObject5 = tL_jsonObject2;
                                    z5 = z3;
                                    i18 = i4;
                                    i17 = i3 + 1;
                                    tL_jsonObject4 = tL_jsonObject;
                                    size2 = i2;
                                }
                                z4 = z2;
                                tL_jsonObject5 = tL_jsonObject2;
                                z5 = z3;
                                i18 = i4;
                                i17 = i3 + 1;
                                tL_jsonObject4 = tL_jsonObject;
                                size2 = i2;
                            }
                            tL_jsonObject5 = tL_jsonObject2;
                            z5 = z3;
                            i18 = i4;
                            z4 = z2;
                            i17 = i3 + 1;
                            tL_jsonObject4 = tL_jsonObject;
                            size2 = i2;
                        case 14:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size2;
                            z2 = z4;
                            i3 = i17;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z5;
                            TLRPC.JSONValue jSONValue20 = tL_jsonObjectValue2.value;
                            if (jSONValue20 instanceof TLRPC.TL_jsonNumber) {
                                double d = ((TLRPC.TL_jsonNumber) jSONValue20).value;
                                if (d != this.h3) {
                                    int i31 = (int) d;
                                    this.h3 = i31;
                                    edit.putInt("updateCheckDelay", i31);
                                }
                                z4 = z2;
                                tL_jsonObject5 = tL_jsonObject2;
                                z5 = z3;
                                i18 = i4;
                                i17 = i3 + 1;
                                tL_jsonObject4 = tL_jsonObject;
                                size2 = i2;
                            } else {
                                if (jSONValue20 instanceof TLRPC.TL_jsonString) {
                                    int intValue = Utilities.z(((TLRPC.TL_jsonString) jSONValue20).value).intValue();
                                    if (intValue != this.h3) {
                                        this.h3 = intValue;
                                        edit.putInt("updateCheckDelay", intValue);
                                    }
                                    z4 = z2;
                                    tL_jsonObject5 = tL_jsonObject2;
                                    z5 = z3;
                                    i18 = i4;
                                    i17 = i3 + 1;
                                    tL_jsonObject4 = tL_jsonObject;
                                    size2 = i2;
                                }
                                tL_jsonObject5 = tL_jsonObject2;
                                z5 = z3;
                                i18 = i4;
                                z4 = z2;
                                i17 = i3 + 1;
                                tL_jsonObject4 = tL_jsonObject;
                                size2 = i2;
                            }
                            z4 = true;
                            tL_jsonObject5 = tL_jsonObject2;
                            z5 = z3;
                            i18 = i4;
                            i17 = i3 + 1;
                            tL_jsonObject4 = tL_jsonObject;
                            size2 = i2;
                        case 15:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size2;
                            z2 = z4;
                            i3 = i17;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z5;
                            TLRPC.JSONValue jSONValue21 = tL_jsonObjectValue2.value;
                            if (jSONValue21 instanceof TLRPC.TL_jsonArray) {
                                TLRPC.TL_jsonArray tL_jsonArray7 = (TLRPC.TL_jsonArray) jSONValue21;
                                int size9 = tL_jsonArray7.value.size() * 7;
                                int[] iArr2 = new int[size9];
                                int i32 = 0;
                                while (i32 < tL_jsonArray7.value.size()) {
                                    TLRPC.JSONValue jSONValue22 = tL_jsonArray7.value.get(i32);
                                    if (jSONValue22 instanceof TLRPC.TL_jsonObject) {
                                        ArrayList<TLRPC.TL_jsonObjectValue> arrayList4 = ((TLRPC.TL_jsonObject) jSONValue22).value;
                                        int size10 = arrayList4.size();
                                        int i33 = 0;
                                        while (i33 < size10) {
                                            int i34 = i33 + 1;
                                            TLRPC.TL_jsonObjectValue tL_jsonObjectValue5 = arrayList4.get(i33);
                                            TLRPC.JSONValue jSONValue23 = tL_jsonObjectValue5.value;
                                            if (jSONValue23 instanceof TLRPC.TL_jsonNumber) {
                                                int i35 = (int) ((TLRPC.TL_jsonNumber) jSONValue23).value;
                                                String str4 = tL_jsonObjectValue5.key;
                                                str4.getClass();
                                                switch (str4.hashCode()) {
                                                    case -1544802595:
                                                        if (str4.equals("text_length_max")) {
                                                            c3 = 0;
                                                            break;
                                                        }
                                                        c3 = 65535;
                                                        break;
                                                    case -1186480213:
                                                        if (str4.equals("pin_period")) {
                                                            c3 = 1;
                                                            break;
                                                        }
                                                        c3 = 65535;
                                                        break;
                                                    case 109757537:
                                                        if (str4.equals("stars")) {
                                                            c3 = 2;
                                                            break;
                                                        }
                                                        c3 = 65535;
                                                        break;
                                                    case 1686749675:
                                                        if (str4.equals("emoji_max")) {
                                                            c3 = 3;
                                                            break;
                                                        }
                                                        c3 = 65535;
                                                        break;
                                                    default:
                                                        c3 = 65535;
                                                        break;
                                                }
                                                switch (c3) {
                                                    case 0:
                                                        i13 = 2;
                                                        break;
                                                    case 1:
                                                        i13 = 1;
                                                        break;
                                                    case 2:
                                                        i13 = 0;
                                                        break;
                                                    case 3:
                                                        i13 = 3;
                                                        break;
                                                    default:
                                                        i13 = -1;
                                                        break;
                                                }
                                                if (i13 >= 0) {
                                                    iArr2[(i32 * 7) + i13] = i35;
                                                }
                                            } else if (jSONValue23 instanceof TLRPC.TL_jsonString) {
                                                String str5 = ((TLRPC.TL_jsonString) jSONValue23).value;
                                                String str6 = tL_jsonObjectValue5.key;
                                                str6.getClass();
                                                switch (str6.hashCode()) {
                                                    case -1354842834:
                                                        if (str6.equals("color1")) {
                                                            c2 = 0;
                                                            break;
                                                        }
                                                        c2 = 65535;
                                                        break;
                                                    case -1354842833:
                                                        if (str6.equals("color2")) {
                                                            c2 = 1;
                                                            break;
                                                        }
                                                        c2 = 65535;
                                                        break;
                                                    case -628825439:
                                                        if (str6.equals("color_bg")) {
                                                            c2 = 2;
                                                            break;
                                                        }
                                                        c2 = 65535;
                                                        break;
                                                    default:
                                                        c2 = 65535;
                                                        break;
                                                }
                                                switch (c2) {
                                                    case 0:
                                                        i11 = 4;
                                                        break;
                                                    case 1:
                                                        i11 = 5;
                                                        break;
                                                    case 2:
                                                        i11 = 6;
                                                        break;
                                                    default:
                                                        i11 = -1;
                                                        break;
                                                }
                                                if (i11 >= 0) {
                                                    try {
                                                        i12 = i32;
                                                        arrayList = arrayList4;
                                                        try {
                                                            iArr2[(i12 * 7) + i11] = (int) Long.parseLong("FF" + str5, 16);
                                                        } catch (Exception e3) {
                                                            e = e3;
                                                            fd4.g(e, true);
                                                            i33 = i34;
                                                            i32 = i12;
                                                            arrayList4 = arrayList;
                                                        }
                                                    } catch (Exception e4) {
                                                        e = e4;
                                                        i12 = i32;
                                                        arrayList = arrayList4;
                                                    }
                                                    i33 = i34;
                                                    i32 = i12;
                                                    arrayList4 = arrayList;
                                                }
                                            }
                                            i12 = i32;
                                            arrayList = arrayList4;
                                            i33 = i34;
                                            i32 = i12;
                                            arrayList4 = arrayList;
                                        }
                                    }
                                    i32++;
                                }
                                int[] iArr3 = this.U3;
                                if (iArr3 != null && size9 == iArr3.length) {
                                    for (int i36 = 0; i36 < size9; i36++) {
                                        if (iArr2[i36] == iArr3[i36]) {
                                        }
                                    }
                                    z4 = z2;
                                    tL_jsonObject5 = tL_jsonObject2;
                                    z5 = z3;
                                    i18 = i4;
                                    i17 = i3 + 1;
                                    tL_jsonObject4 = tL_jsonObject;
                                    size2 = i2;
                                }
                                this.U3 = iArr2;
                                edit.putString("starsGroupcallMessageLimits", (String) DesugarArrays.stream(iArr2).mapToObj(new ja7((byte) 1)).collect(Collectors.joining(",")));
                                z4 = true;
                                tL_jsonObject5 = tL_jsonObject2;
                                z5 = z3;
                                i18 = i4;
                                i17 = i3 + 1;
                                tL_jsonObject4 = tL_jsonObject;
                                size2 = i2;
                            }
                            tL_jsonObject5 = tL_jsonObject2;
                            z5 = z3;
                            i18 = i4;
                            z4 = z2;
                            i17 = i3 + 1;
                            tL_jsonObject4 = tL_jsonObject;
                            size2 = i2;
                            break;
                        case 16:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size2;
                            z2 = z4;
                            i3 = i17;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z5;
                            TLRPC.JSONValue jSONValue24 = tL_jsonObjectValue2.value;
                            if (jSONValue24 instanceof TLRPC.TL_jsonNumber) {
                                i19 = (int) ((TLRPC.TL_jsonNumber) jSONValue24).value;
                            }
                            tL_jsonObject5 = tL_jsonObject2;
                            z5 = z3;
                            i18 = i4;
                            z4 = z2;
                            i17 = i3 + 1;
                            tL_jsonObject4 = tL_jsonObject;
                            size2 = i2;
                        case 17:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size2;
                            z2 = z4;
                            i3 = i17;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z5;
                            TLRPC.JSONValue jSONValue25 = tL_jsonObjectValue2.value;
                            if (jSONValue25 instanceof TLRPC.TL_jsonNumber) {
                                i18 = (int) ((TLRPC.TL_jsonNumber) jSONValue25).value;
                                tL_jsonObject5 = tL_jsonObject2;
                                z5 = z3;
                                z4 = z2;
                                i17 = i3 + 1;
                                tL_jsonObject4 = tL_jsonObject;
                                size2 = i2;
                            }
                            tL_jsonObject5 = tL_jsonObject2;
                            z5 = z3;
                            i18 = i4;
                            z4 = z2;
                            i17 = i3 + 1;
                            tL_jsonObject4 = tL_jsonObject;
                            size2 = i2;
                        case 18:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size2;
                            z2 = z4;
                            i3 = i17;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z5;
                            HashSet hashSet4 = new HashSet();
                            TLRPC.JSONValue jSONValue26 = tL_jsonObjectValue2.value;
                            if (jSONValue26 instanceof TLRPC.TL_jsonArray) {
                                ArrayList<TLRPC.JSONValue> arrayList5 = ((TLRPC.TL_jsonArray) jSONValue26).value;
                                for (int i37 = 0; i37 < arrayList5.size(); i37++) {
                                    if (arrayList5.get(i37) instanceof TLRPC.TL_jsonNumber) {
                                        hashSet4.add(Long.valueOf((long) ((TLRPC.TL_jsonNumber) arrayList5.get(i37)).value));
                                    }
                                }
                            }
                            if (!hashSet4.equals(this.T3)) {
                                this.T3 = hashSet4;
                                edit.putStringSet("whitelistedBots", (Set) Collection.EL.stream(hashSet4).map(new x00((byte) 13)).collect(Collectors.toCollection(new zm1((byte) 1))));
                                tL_jsonObject5 = tL_jsonObject2;
                                z5 = z3;
                                i18 = i4;
                                z4 = true;
                                i17 = i3 + 1;
                                tL_jsonObject4 = tL_jsonObject;
                                size2 = i2;
                            }
                            tL_jsonObject5 = tL_jsonObject2;
                            z5 = z3;
                            i18 = i4;
                            z4 = z2;
                            i17 = i3 + 1;
                            tL_jsonObject4 = tL_jsonObject;
                            size2 = i2;
                        case 19:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size2;
                            z2 = z4;
                            i3 = i17;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z5;
                            TLRPC.JSONValue jSONValue27 = tL_jsonObjectValue2.value;
                            if (jSONValue27 instanceof TLRPC.TL_jsonBool) {
                                TLRPC.TL_jsonBool tL_jsonBool = (TLRPC.TL_jsonBool) jSONValue27;
                                if (tL_jsonBool.value != this.o3) {
                                    this.o3 = tL_jsonBool.value;
                                    edit.putBoolean("databaseMigrationEnabled", this.o3);
                                    if (this.o3) {
                                        nh7 messagesStorage = getMessagesStorage();
                                        messagesStorage.a.c(new lf7(messagesStorage, (byte) 20));
                                    }
                                    z4 = true;
                                    tL_jsonObject5 = tL_jsonObject2;
                                    z5 = z3;
                                    i18 = i4;
                                    i17 = i3 + 1;
                                    tL_jsonObject4 = tL_jsonObject;
                                    size2 = i2;
                                }
                                z4 = z2;
                                tL_jsonObject5 = tL_jsonObject2;
                                z5 = z3;
                                i18 = i4;
                                i17 = i3 + 1;
                                tL_jsonObject4 = tL_jsonObject;
                                size2 = i2;
                            }
                            tL_jsonObject5 = tL_jsonObject2;
                            z5 = z3;
                            i18 = i4;
                            z4 = z2;
                            i17 = i3 + 1;
                            tL_jsonObject4 = tL_jsonObject;
                            size2 = i2;
                        case 20:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size2;
                            z2 = z4;
                            i3 = i17;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z5;
                            HashSet hashSet5 = new HashSet();
                            TLRPC.JSONValue jSONValue28 = tL_jsonObjectValue2.value;
                            if (jSONValue28 instanceof TLRPC.TL_jsonArray) {
                                TLRPC.TL_jsonArray tL_jsonArray8 = (TLRPC.TL_jsonArray) jSONValue28;
                                int size11 = tL_jsonArray8.value.size();
                                for (int i38 = 0; i38 < size11; i38++) {
                                    TLRPC.JSONValue jSONValue29 = tL_jsonArray8.value.get(i38);
                                    if (jSONValue29 instanceof TLRPC.TL_jsonString) {
                                        hashSet5.add(((TLRPC.TL_jsonString) jSONValue29).value.toLowerCase());
                                    }
                                }
                            }
                            if (!this.K3.equals(hashSet5)) {
                                this.K3 = hashSet5;
                                edit.putStringSet("webAppAllowedProtocols", hashSet5);
                                tL_jsonObject5 = tL_jsonObject2;
                                z5 = z3;
                                i18 = i4;
                                z4 = true;
                                i17 = i3 + 1;
                                tL_jsonObject4 = tL_jsonObject;
                                size2 = i2;
                            }
                            tL_jsonObject5 = tL_jsonObject2;
                            z5 = z3;
                            i18 = i4;
                            z4 = z2;
                            i17 = i3 + 1;
                            tL_jsonObject4 = tL_jsonObject;
                            size2 = i2;
                        case 21:
                            tL_jsonObject = tL_jsonObject4;
                            try {
                                hashMap2 = new HashMap();
                                TLRPC.JSONValue jSONValue30 = tL_jsonObjectValue2.value;
                                if (jSONValue30 instanceof TLRPC.TL_jsonObject) {
                                    TLRPC.TL_jsonObject tL_jsonObject9 = (TLRPC.TL_jsonObject) jSONValue30;
                                    int size12 = tL_jsonObject9.value.size();
                                    int i39 = 0;
                                    while (i39 < size12) {
                                        int i40 = size12;
                                        TLRPC.TL_jsonObjectValue tL_jsonObjectValue6 = tL_jsonObject9.value.get(i39);
                                        TLRPC.TL_jsonObject tL_jsonObject10 = tL_jsonObject9;
                                        TLRPC.JSONValue jSONValue31 = tL_jsonObjectValue6.value;
                                        i2 = size2;
                                        try {
                                            if (jSONValue31 instanceof TLRPC.TL_jsonObject) {
                                                TLRPC.TL_jsonObject tL_jsonObject11 = (TLRPC.TL_jsonObject) jSONValue31;
                                                int size13 = tL_jsonObject11.value.size();
                                                i14 = i39;
                                                z2 = z4;
                                                i3 = i17;
                                                i4 = i18;
                                                tL_jsonObject2 = tL_jsonObject5;
                                                z3 = z5;
                                                long j = 0;
                                                long j2 = 0;
                                                int i41 = 0;
                                                String str7 = null;
                                                while (i41 < size13) {
                                                    int i42 = size13;
                                                    try {
                                                        TLRPC.TL_jsonObjectValue tL_jsonObjectValue7 = tL_jsonObject11.value.get(i41);
                                                        TLRPC.TL_jsonObject tL_jsonObject12 = tL_jsonObject11;
                                                        if (tL_jsonObjectValue7.value instanceof TLRPC.TL_jsonString) {
                                                            i15 = i41;
                                                            if ("id".equals(tL_jsonObjectValue7.key)) {
                                                                j2 = Utilities.A(((TLRPC.TL_jsonString) tL_jsonObjectValue7.value).value).longValue();
                                                            } else if ("access_hash".equals(tL_jsonObjectValue7.key)) {
                                                                j = Utilities.A(((TLRPC.TL_jsonString) tL_jsonObjectValue7.value).value).longValue();
                                                            } else if ("file_reference_base64".equals(tL_jsonObjectValue7.key)) {
                                                                str7 = ((TLRPC.TL_jsonString) tL_jsonObjectValue7.value).value;
                                                            }
                                                        } else {
                                                            i15 = i41;
                                                        }
                                                        i41 = i15 + 1;
                                                        size13 = i42;
                                                        tL_jsonObject11 = tL_jsonObject12;
                                                    } catch (Exception e5) {
                                                        e = e5;
                                                        fd4.g(e, true);
                                                        tL_jsonObject5 = tL_jsonObject2;
                                                        z5 = z3;
                                                        i18 = i4;
                                                        z4 = z2;
                                                        i17 = i3 + 1;
                                                        tL_jsonObject4 = tL_jsonObject;
                                                        size2 = i2;
                                                    }
                                                }
                                                if (j2 != 0 && j != 0 && str7 != null) {
                                                    String replace = tL_jsonObjectValue6.key.replace("️", "");
                                                    ?? obj = new Object();
                                                    obj.a = j2;
                                                    obj.b = j;
                                                    obj.c = Base64.decode(str7, 8);
                                                    hashMap2.put(replace, obj);
                                                }
                                            } else {
                                                i14 = i39;
                                                z2 = z4;
                                                i3 = i17;
                                                i4 = i18;
                                                tL_jsonObject2 = tL_jsonObject5;
                                                z3 = z5;
                                            }
                                            i39 = i14 + 1;
                                            size12 = i40;
                                            tL_jsonObject9 = tL_jsonObject10;
                                            size2 = i2;
                                            tL_jsonObject5 = tL_jsonObject2;
                                            z5 = z3;
                                            i17 = i3;
                                            i18 = i4;
                                            z4 = z2;
                                        } catch (Exception e6) {
                                            e = e6;
                                            z2 = z4;
                                            i3 = i17;
                                            i4 = i18;
                                            tL_jsonObject2 = tL_jsonObject5;
                                            z3 = z5;
                                            fd4.g(e, true);
                                            tL_jsonObject5 = tL_jsonObject2;
                                            z5 = z3;
                                            i18 = i4;
                                            z4 = z2;
                                            i17 = i3 + 1;
                                            tL_jsonObject4 = tL_jsonObject;
                                            size2 = i2;
                                        }
                                    }
                                }
                                i2 = size2;
                                z2 = z4;
                                i3 = i17;
                                i4 = i18;
                                tL_jsonObject2 = tL_jsonObject5;
                                z3 = z5;
                            } catch (Exception e7) {
                                e = e7;
                                i2 = size2;
                            }
                            if (!this.C3.equals(hashMap2)) {
                                this.C3 = hashMap2;
                                SerializedData serializedData3 = new SerializedData();
                                serializedData3.writeInt32(this.C3.size());
                                for (Map.Entry entry2 : this.C3.entrySet()) {
                                    serializedData3.writeString((String) entry2.getKey());
                                    je7 je7Var = (je7) entry2.getValue();
                                    serializedData3.writeInt64(je7Var.a);
                                    serializedData3.writeInt64(je7Var.b);
                                    serializedData3.writeByteArray(je7Var.c);
                                }
                                edit.putString("emojiSounds", Base64.encodeToString(serializedData3.toByteArray(), 0));
                                serializedData3.cleanup();
                                z4 = true;
                                tL_jsonObject5 = tL_jsonObject2;
                                z5 = z3;
                                i18 = i4;
                                i17 = i3 + 1;
                                tL_jsonObject4 = tL_jsonObject;
                                size2 = i2;
                            }
                            z4 = z2;
                            tL_jsonObject5 = tL_jsonObject2;
                            z5 = z3;
                            i18 = i4;
                            i17 = i3 + 1;
                            tL_jsonObject4 = tL_jsonObject;
                            size2 = i2;
                            break;
                        case 22:
                            HashSet hashSet6 = new HashSet();
                            TLRPC.JSONValue jSONValue32 = tL_jsonObjectValue2.value;
                            if (jSONValue32 instanceof TLRPC.TL_jsonArray) {
                                TLRPC.TL_jsonArray tL_jsonArray9 = (TLRPC.TL_jsonArray) jSONValue32;
                                int size14 = tL_jsonArray9.value.size();
                                int i43 = 0;
                                while (i43 < size14) {
                                    TLRPC.JSONValue jSONValue33 = tL_jsonArray9.value.get(i43);
                                    TLRPC.TL_jsonObject tL_jsonObject13 = tL_jsonObject4;
                                    if (jSONValue33 instanceof TLRPC.TL_jsonString) {
                                        hashSet6.add(((TLRPC.TL_jsonString) jSONValue33).value.toLowerCase());
                                    }
                                    i43++;
                                    tL_jsonObject4 = tL_jsonObject13;
                                }
                            }
                            tL_jsonObject = tL_jsonObject4;
                            if (!this.N3.equals(hashSet6)) {
                                this.N3 = hashSet6;
                                edit.putStringSet("starrefStartParamPrefixes", hashSet6);
                                i2 = size2;
                                i3 = i17;
                                z4 = true;
                                i17 = i3 + 1;
                                tL_jsonObject4 = tL_jsonObject;
                                size2 = i2;
                            }
                            i2 = size2;
                            z2 = z4;
                            i3 = i17;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z5;
                            tL_jsonObject5 = tL_jsonObject2;
                            z5 = z3;
                            i18 = i4;
                            z4 = z2;
                            i17 = i3 + 1;
                            tL_jsonObject4 = tL_jsonObject;
                            size2 = i2;
                        default:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size2;
                            z2 = z4;
                            i3 = i17;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z5;
                            tL_jsonObject5 = tL_jsonObject2;
                            z5 = z3;
                            i18 = i4;
                            z4 = z2;
                            i17 = i3 + 1;
                            tL_jsonObject4 = tL_jsonObject;
                            size2 = i2;
                    }
                }
                boolean z7 = z4;
                int i44 = i18;
                TLRPC.TL_jsonObject tL_jsonObject14 = tL_jsonObject5;
                boolean z8 = z5;
                if (i44 != this.H3) {
                    this.H3 = i44;
                    edit.putInt("transcribeAudioTrialWeeklyNumber", i44);
                    if (this.J3 <= 0 && (i19 == 0 || getConnectionsManager().getCurrentTime() > i19)) {
                        this.J3 = i44;
                        edit.putInt("transcribeAudioTrialCurrentNumber", i44);
                    } else if (this.J3 > i44) {
                        this.J3 = i44;
                        edit.putInt("transcribeAudioTrialCurrentNumber", i44);
                    }
                    z = true;
                } else {
                    z = z7;
                }
                if (i19 != this.I3) {
                    this.I3 = i19;
                    edit.putInt("transcribeAudioTrialCooldownUntil", i19);
                    hm.c3(new oa7(this, (byte) 8));
                    z = true;
                }
                if (z) {
                    edit.apply();
                    hm.c3(new oa7(this, (byte) 21));
                }
                if (tL_jsonObject14 != null) {
                    for (int i45 = 0; i45 < tL_jsonObject14.value.size(); i45++) {
                        TLRPC.TL_jsonObjectValue tL_jsonObjectValue8 = tL_jsonObject14.value.get(i45);
                        if ("settings_mask".equals(tL_jsonObjectValue8.key)) {
                            TLRPC.JSONValue jSONValue34 = tL_jsonObjectValue8.value;
                            if (jSONValue34 instanceof TLRPC.TL_jsonArray) {
                                ArrayList<TLRPC.JSONValue> arrayList6 = ((TLRPC.TL_jsonArray) jSONValue34).value;
                                try {
                                    ga6.a = (int) ((TLRPC.TL_jsonNumber) arrayList6.get(0)).value;
                                    ga6.b = (int) ((TLRPC.TL_jsonNumber) arrayList6.get(1)).value;
                                    ga6.c = (int) ((TLRPC.TL_jsonNumber) arrayList6.get(2)).value;
                                } catch (Exception e8) {
                                    fd4.g(e8, true);
                                }
                            }
                        }
                        if ("battery_low".equals(tL_jsonObjectValue8.key)) {
                            TLRPC.JSONValue jSONValue35 = tL_jsonObjectValue8.value;
                            if (jSONValue35 instanceof TLRPC.TL_jsonArray) {
                                ArrayList<TLRPC.JSONValue> arrayList7 = ((TLRPC.TL_jsonArray) jSONValue35).value;
                                try {
                                    ga6.d = (int) ((TLRPC.TL_jsonNumber) arrayList7.get(0)).value;
                                    ga6.e = (int) ((TLRPC.TL_jsonNumber) arrayList7.get(1)).value;
                                    ga6.f = (int) ((TLRPC.TL_jsonNumber) arrayList7.get(2)).value;
                                } catch (Exception e9) {
                                    fd4.g(e9, true);
                                }
                            }
                        }
                    }
                    i = 0;
                    ga6.g();
                } else {
                    i = 0;
                }
                pt2 pt2Var2 = this.m4.a;
                pt2Var2.getClass();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                ArrayList arrayList8 = pt2Var2.c;
                int size15 = arrayList8.size();
                for (int i46 = i; i46 < size15; i46++) {
                    linkedHashSet.addAll(((et2) arrayList8.get(i46)).c);
                }
                arrayList8.clear();
                Iterator it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    try {
                        ((Runnable) it.next()).run();
                    } catch (Exception e10) {
                        fd4.g(e10, true);
                    }
                }
                if (z8) {
                    hm.c3(new oa7(this, (byte) 23));
                }
            }
        }
        hm.r(this.y4);
        hm.d3(this.y4, 240010L);
    }

    public final void X3(int i, int i2, int i3) {
        if (f21.a) {
            b10.q(i3, ht2.p("processNewDifferenceParams seq = -1 pts = ", i, " date = ", i2, " pts_count = "));
        }
        if (i != -1) {
            nh7 messagesStorage = getMessagesStorage();
            messagesStorage.I();
            if (messagesStorage.r + i3 == i) {
                if (f21.a) {
                    fd4.b("APPLY PTS");
                }
                getMessagesStorage().K1(i);
                nh7 messagesStorage2 = getMessagesStorage();
                nh7 messagesStorage3 = getMessagesStorage();
                messagesStorage3.I();
                int i4 = messagesStorage3.w;
                nh7 messagesStorage4 = getMessagesStorage();
                messagesStorage4.I();
                int i5 = messagesStorage4.r;
                nh7 messagesStorage5 = getMessagesStorage();
                messagesStorage5.I();
                int i6 = messagesStorage5.n;
                nh7 messagesStorage6 = getMessagesStorage();
                messagesStorage6.I();
                messagesStorage2.B1(i4, i5, i6, messagesStorage6.s);
                return;
            }
            nh7 messagesStorage7 = getMessagesStorage();
            messagesStorage7.I();
            if (messagesStorage7.r != i) {
                if (!this.Y1 && this.Z0 != 0 && Math.abs(System.currentTimeMillis() - this.Z0) > 1500) {
                    Y0();
                    return;
                }
                if (f21.a) {
                    fd4.b("ADD UPDATE TO QUEUE pts = " + i + " pts_count = " + i3);
                }
                if (this.Z0 == 0) {
                    this.Z0 = System.currentTimeMillis();
                }
                TLRPC.Updates updates = new TLRPC.Updates();
                updates.pts = i;
                updates.pts_count = i3;
                this.W0.add(updates);
            }
        }
    }

    public final void X4(ee7 ee7Var, boolean z) {
        if (ee7Var != null) {
            Integer valueOf = Integer.valueOf(ee7Var.a);
            HashSet hashSet = this.p4;
            if (z != hashSet.contains(valueOf)) {
                int i = ee7Var.a;
                if (z) {
                    hashSet.add(Integer.valueOf(i));
                } else {
                    hashSet.remove(Integer.valueOf(i));
                }
                L4();
                i5(null);
                getNotificationCenter().k(op7.O2, Integer.valueOf(ee7Var.a));
            }
        }
    }

    public final void Y(ArrayList arrayList, ArrayList arrayList2, TLRPC.EncryptedChat encryptedChat, long j, boolean z, int i, boolean z2, long j2, TLObject tLObject, int i2) {
        Z(arrayList, arrayList2, encryptedChat, j, z, i, z2, j2, tLObject, i2, false, 0);
    }

    public final void Y0() {
        nh7 messagesStorage = getMessagesStorage();
        messagesStorage.I();
        int i = messagesStorage.r;
        nh7 messagesStorage2 = getMessagesStorage();
        messagesStorage2.I();
        int i2 = messagesStorage2.n;
        nh7 messagesStorage3 = getMessagesStorage();
        messagesStorage3.I();
        Z0(i, i2, messagesStorage3.s, false);
    }

    public final TLRPC.User Y1(Long l) {
        if (l.longValue() == 0) {
            return aec.h(this.currentAccount).f();
        }
        return (TLRPC.User) this.d.get(l);
    }

    public final boolean Y3(java.util.ArrayList r98, final java.util.ArrayList r99, final java.util.ArrayList r100, boolean r101, final int r102) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye7.Y3(java.util.ArrayList, java.util.ArrayList, java.util.ArrayList, boolean, int):boolean");
    }

    public final void Y4(long j, long j2) {
        this.Y3.edit().putLong(ow6.n(j, "forumlasttopic"), j2).apply();
    }

    public final void Z(ArrayList arrayList, ArrayList arrayList2, TLRPC.EncryptedChat encryptedChat, long j, boolean z, int i, boolean z2, long j2, TLObject tLObject, int i2, boolean z3, int i3) {
        boolean z4;
        boolean z5;
        boolean z6;
        int i4;
        byte b;
        long j3;
        ArrayList<Integer> arrayList3;
        NativeByteBuffer nativeByteBuffer;
        NativeByteBuffer nativeByteBuffer2;
        NativeByteBuffer nativeByteBuffer3;
        long A;
        TLRPC.TL_messages_deleteMessages tL_messages_deleteMessages;
        boolean z7;
        NativeByteBuffer nativeByteBuffer4;
        NativeByteBuffer nativeByteBuffer5;
        long A2;
        TLRPC.TL_channels_deleteMessages tL_channels_deleteMessages;
        boolean z8;
        NativeByteBuffer nativeByteBuffer6;
        NativeByteBuffer nativeByteBuffer7;
        long A3;
        TLRPC.TL_messages_deleteQuickReplyMessages tL_messages_deleteQuickReplyMessages;
        boolean z9;
        NativeByteBuffer nativeByteBuffer8;
        NativeByteBuffer nativeByteBuffer9;
        boolean z10;
        long A4;
        TLRPC.TL_messages_deleteScheduledMessages tL_messages_deleteScheduledMessages;
        byte b2;
        long j4;
        char c;
        char c2;
        long j5;
        long j6 = j;
        if (i == 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        char c3 = 5;
        if (i == 5) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (i == 9) {
            z6 = true;
        } else {
            z6 = false;
        }
        if ((arrayList != null && !arrayList.isEmpty()) || j2 != 0) {
            if (j2 == 0) {
                if (j6 != 0 && fh3.y(j6)) {
                    TLRPC.Chat N0 = N0(Long.valueOf(-j6));
                    if (de2.T(N0)) {
                        j5 = N0.id;
                    } else {
                        j5 = 0;
                    }
                    j4 = j5;
                } else {
                    j4 = 0;
                }
                if (!z2) {
                    ArrayList<Integer> arrayList4 = new ArrayList<>();
                    int size = arrayList.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        Integer num = (Integer) arrayList.get(i5);
                        if (num.intValue() > 0) {
                            arrayList4.add(num);
                        }
                    }
                    arrayList3 = arrayList4;
                } else {
                    arrayList3 = null;
                }
                if (z4) {
                    getMessagesStorage().P0(j6, arrayList, true, false, 1, 0);
                    j6 = j;
                    i4 = i2;
                    c = 5;
                } else if (z5) {
                    if (i == 5) {
                        q39 f = q39.f(this.currentAccount);
                        int size2 = arrayList.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            Object obj = arrayList.get(i6);
                            i6++;
                            Integer num2 = (Integer) obj;
                            num2.getClass();
                            ArrayList arrayList5 = f.c;
                            int i7 = 0;
                            while (true) {
                                if (i7 < arrayList5.size()) {
                                    p39 p39Var = (p39) arrayList5.get(i7);
                                    c2 = c3;
                                    if (p39Var.h.contains(num2)) {
                                        p39Var.h.remove(num2);
                                        if (p39Var.a() <= 0) {
                                            arrayList5.remove(p39Var);
                                        }
                                        op7.f(f.a).k(op7.F1, new Object[0]);
                                    } else {
                                        i7++;
                                        c3 = c2;
                                    }
                                } else {
                                    c2 = c3;
                                    break;
                                }
                            }
                            c3 = c2;
                        }
                    }
                    c = c3;
                    j6 = j;
                    i4 = i2;
                    getMessagesStorage().P0(j6, arrayList, true, false, 5, i4);
                } else {
                    c = 5;
                    if (z6) {
                        j6 = j;
                        i4 = i2;
                        getMessagesStorage().P0(j6, arrayList, true, false, 9, i4);
                    } else {
                        if (j4 == 0) {
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                s67 s67Var = (s67) this.V.get(((Integer) arrayList.get(i8)).intValue());
                                if (s67Var != null) {
                                    s67Var.Z = true;
                                }
                            }
                        } else {
                            u3(arrayList, j);
                        }
                        i4 = i2;
                        getMessagesStorage().P0(j, arrayList, true, z, 0, i4);
                        j6 = j;
                        j3 = j4;
                        getMessagesStorage().T1(j6, j3, arrayList, null);
                        op7 notificationCenter = getNotificationCenter();
                        Long valueOf = Long.valueOf(j3);
                        Boolean valueOf2 = Boolean.valueOf(z4);
                        Boolean valueOf3 = Boolean.valueOf(z3);
                        Integer valueOf4 = Integer.valueOf(i3);
                        Object[] objArr = new Object[6];
                        objArr[0] = arrayList;
                        objArr[1] = valueOf;
                        objArr[2] = valueOf2;
                        b = 3;
                        objArr[3] = Boolean.FALSE;
                        objArr[4] = valueOf3;
                        objArr[c] = valueOf4;
                        notificationCenter.k(op7.v, objArr);
                    }
                }
                j3 = j4;
                op7 notificationCenter2 = getNotificationCenter();
                Long valueOf5 = Long.valueOf(j3);
                Boolean valueOf22 = Boolean.valueOf(z4);
                Boolean valueOf32 = Boolean.valueOf(z3);
                Integer valueOf42 = Integer.valueOf(i3);
                Object[] objArr2 = new Object[6];
                objArr2[0] = arrayList;
                objArr2[1] = valueOf5;
                objArr2[2] = valueOf22;
                b = 3;
                objArr2[3] = Boolean.FALSE;
                objArr2[4] = valueOf32;
                objArr2[c] = valueOf42;
                notificationCenter2.k(op7.v, objArr2);
            } else {
                i4 = i2;
                b = 3;
                if (tLObject instanceof TLRPC.TL_channels_deleteMessages) {
                    j3 = ((TLRPC.TL_channels_deleteMessages) tLObject).channel.channel_id;
                } else {
                    j3 = 0;
                }
                arrayList3 = null;
            }
            if (!z2) {
                if (z4) {
                    if (tLObject instanceof TLRPC.TL_messages_deleteScheduledMessages) {
                        tL_messages_deleteScheduledMessages = (TLRPC.TL_messages_deleteScheduledMessages) tLObject;
                        A4 = j2;
                        b2 = 1;
                    } else {
                        TLRPC.TL_messages_deleteScheduledMessages tL_messages_deleteScheduledMessages2 = new TLRPC.TL_messages_deleteScheduledMessages();
                        tL_messages_deleteScheduledMessages2.id = arrayList3;
                        tL_messages_deleteScheduledMessages2.peer = k1(j6);
                        try {
                            nativeByteBuffer9 = new NativeByteBuffer(tL_messages_deleteScheduledMessages2.getObjectSize() + 12);
                        } catch (Exception e) {
                            e = e;
                            z9 = true;
                            nativeByteBuffer8 = null;
                        }
                        try {
                            nativeByteBuffer9.writeInt32(24);
                            nativeByteBuffer9.writeInt64(j6);
                            tL_messages_deleteScheduledMessages2.serializeToStream(nativeByteBuffer9);
                            z10 = true;
                        } catch (Exception e2) {
                            e = e2;
                            nativeByteBuffer8 = nativeByteBuffer9;
                            z9 = true;
                            fd4.g(e, z9);
                            nativeByteBuffer9 = nativeByteBuffer8;
                            z10 = z9;
                            A4 = getMessagesStorage().A(nativeByteBuffer9);
                            tL_messages_deleteScheduledMessages = tL_messages_deleteScheduledMessages2;
                            b2 = z10;
                            getConnectionsManager().sendRequest(tL_messages_deleteScheduledMessages, new h97(this, A4, b2));
                        }
                        A4 = getMessagesStorage().A(nativeByteBuffer9);
                        tL_messages_deleteScheduledMessages = tL_messages_deleteScheduledMessages2;
                        b2 = z10;
                    }
                    getConnectionsManager().sendRequest(tL_messages_deleteScheduledMessages, new h97(this, A4, b2));
                } else if (z5) {
                    if (tLObject instanceof TLRPC.TL_messages_deleteQuickReplyMessages) {
                        tL_messages_deleteQuickReplyMessages = (TLRPC.TL_messages_deleteQuickReplyMessages) tLObject;
                        A3 = j2;
                    } else {
                        TLRPC.TL_messages_deleteQuickReplyMessages tL_messages_deleteQuickReplyMessages2 = new TLRPC.TL_messages_deleteQuickReplyMessages();
                        tL_messages_deleteQuickReplyMessages2.id = arrayList3;
                        tL_messages_deleteQuickReplyMessages2.shortcut_id = i4;
                        try {
                            nativeByteBuffer7 = new NativeByteBuffer(tL_messages_deleteQuickReplyMessages2.getObjectSize() + 16);
                        } catch (Exception e3) {
                            e = e3;
                            z8 = true;
                            nativeByteBuffer6 = null;
                        }
                        try {
                            nativeByteBuffer7.writeInt32(103);
                            nativeByteBuffer7.writeInt64(j6);
                            nativeByteBuffer7.writeInt32(i4);
                            tL_messages_deleteQuickReplyMessages2.serializeToStream(nativeByteBuffer7);
                        } catch (Exception e4) {
                            e = e4;
                            nativeByteBuffer6 = nativeByteBuffer7;
                            z8 = true;
                            fd4.g(e, z8);
                            nativeByteBuffer7 = nativeByteBuffer6;
                            A3 = getMessagesStorage().A(nativeByteBuffer7);
                            tL_messages_deleteQuickReplyMessages = tL_messages_deleteQuickReplyMessages2;
                            getConnectionsManager().sendRequest(tL_messages_deleteQuickReplyMessages, new h97(this, A3, (byte) 2));
                        }
                        A3 = getMessagesStorage().A(nativeByteBuffer7);
                        tL_messages_deleteQuickReplyMessages = tL_messages_deleteQuickReplyMessages2;
                    }
                    getConnectionsManager().sendRequest(tL_messages_deleteQuickReplyMessages, new h97(this, A3, (byte) 2));
                } else if (j3 != 0) {
                    if (tLObject != null) {
                        tL_channels_deleteMessages = (TLRPC.TL_channels_deleteMessages) tLObject;
                        A2 = j2;
                    } else {
                        TLRPC.TL_channels_deleteMessages tL_channels_deleteMessages2 = new TLRPC.TL_channels_deleteMessages();
                        tL_channels_deleteMessages2.id = arrayList3;
                        tL_channels_deleteMessages2.channel = i1(j3);
                        try {
                            nativeByteBuffer5 = new NativeByteBuffer(tL_channels_deleteMessages2.getObjectSize() + 12);
                        } catch (Exception e5) {
                            e = e5;
                            z7 = true;
                            nativeByteBuffer4 = null;
                        }
                        try {
                            nativeByteBuffer5.writeInt32(24);
                            nativeByteBuffer5.writeInt64(j6);
                            tL_channels_deleteMessages2.serializeToStream(nativeByteBuffer5);
                        } catch (Exception e6) {
                            e = e6;
                            nativeByteBuffer4 = nativeByteBuffer5;
                            z7 = true;
                            fd4.g(e, z7);
                            nativeByteBuffer5 = nativeByteBuffer4;
                            A2 = getMessagesStorage().A(nativeByteBuffer5);
                            tL_channels_deleteMessages = tL_channels_deleteMessages2;
                            getConnectionsManager().sendRequest(tL_channels_deleteMessages, new y97(this, j3, A2, (byte) 0));
                        }
                        A2 = getMessagesStorage().A(nativeByteBuffer5);
                        tL_channels_deleteMessages = tL_channels_deleteMessages2;
                    }
                    getConnectionsManager().sendRequest(tL_channels_deleteMessages, new y97(this, j3, A2, (byte) 0));
                } else {
                    if (arrayList2 != null && encryptedChat != null && !arrayList2.isEmpty()) {
                        nativeByteBuffer = null;
                        getSecretChatHelper().t(encryptedChat, arrayList2, null);
                    } else {
                        nativeByteBuffer = null;
                    }
                    if (tLObject instanceof TLRPC.TL_messages_deleteMessages) {
                        tL_messages_deleteMessages = (TLRPC.TL_messages_deleteMessages) tLObject;
                        A = j2;
                    } else {
                        TLRPC.TL_messages_deleteMessages tL_messages_deleteMessages2 = new TLRPC.TL_messages_deleteMessages();
                        tL_messages_deleteMessages2.id = arrayList3;
                        tL_messages_deleteMessages2.revoke = z;
                        try {
                            nativeByteBuffer3 = new NativeByteBuffer(tL_messages_deleteMessages2.getObjectSize() + 12);
                        } catch (Exception e7) {
                            e = e7;
                            nativeByteBuffer2 = nativeByteBuffer;
                        }
                        try {
                            nativeByteBuffer3.writeInt32(24);
                            nativeByteBuffer3.writeInt64(j6);
                            tL_messages_deleteMessages2.serializeToStream(nativeByteBuffer3);
                        } catch (Exception e8) {
                            e = e8;
                            nativeByteBuffer2 = nativeByteBuffer3;
                            fd4.g(e, true);
                            nativeByteBuffer3 = nativeByteBuffer2;
                            A = getMessagesStorage().A(nativeByteBuffer3);
                            tL_messages_deleteMessages = tL_messages_deleteMessages2;
                            getConnectionsManager().sendRequest(tL_messages_deleteMessages, new h97(this, A, b));
                        }
                        A = getMessagesStorage().A(nativeByteBuffer3);
                        tL_messages_deleteMessages = tL_messages_deleteMessages2;
                    }
                    getConnectionsManager().sendRequest(tL_messages_deleteMessages, new h97(this, A, b));
                }
            }
        }
    }

    public final void Z0(int i, int i2, int i3, boolean z) {
        l4(rha.e, rha.f);
        nh7 messagesStorage = getMessagesStorage();
        messagesStorage.I();
        if (messagesStorage.r == 0) {
            if (!this.a2) {
                this.a2 = true;
                getConnectionsManager().sendRequest(new TLRPC.TL_updates_getState(), new k97(this, (byte) 22));
            }
        } else if (!z && this.Y1) {
        } else {
            this.Y1 = true;
            TLRPC.TL_updates_getDifference tL_updates_getDifference = new TLRPC.TL_updates_getDifference();
            tL_updates_getDifference.pts = i;
            tL_updates_getDifference.date = i2;
            tL_updates_getDifference.qts = i3;
            if (this.Z1) {
                tL_updates_getDifference.flags |= 1;
                if (a.n()) {
                    tL_updates_getDifference.pts_total_limit = 5000;
                } else {
                    tL_updates_getDifference.pts_total_limit = 1000;
                }
                this.Z1 = false;
            }
            if (tL_updates_getDifference.date == 0) {
                tL_updates_getDifference.date = getConnectionsManager().getCurrentTime();
            }
            if (f21.a) {
                StringBuilder p = ht2.p("start getDifference with date = ", i2, " pts = ", i, " qts = ");
                p.append(i3);
                fd4.b(p.toString());
                fd4.b("getDifference: isUpdating = true");
            }
            getConnectionsManager().setIsUpdating(true);
            getConnectionsManager().sendRequest(tL_updates_getDifference, new kp6(this, i2, i3, (byte) 1));
        }
    }

    public final TLRPC.UserFull Z1(long j) {
        return (TLRPC.UserFull) this.b1.f(j);
    }

    public final void Z2(int r63, java.util.ArrayList r64, java.util.ArrayList r65, java.util.ArrayList r66, java.util.ArrayList r67, defpackage.zj6 r68, int r69, org.telegram.messenger.support.LongSparseIntArray r70, defpackage.zj6 r71, defpackage.zj6 r72, java.util.ArrayList r73, defpackage.zj6 r74, defpackage.zj6 r75, defpackage.s54 r76, defpackage.zj6 r77, boolean r78, java.util.ArrayList r79, java.util.ArrayList r80, defpackage.zj6 r81, defpackage.zj6 r82, defpackage.zj6 r83, java.util.ArrayList r84) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye7.Z2(int, java.util.ArrayList, java.util.ArrayList, java.util.ArrayList, java.util.ArrayList, zj6, int, org.telegram.messenger.support.LongSparseIntArray, zj6, zj6, java.util.ArrayList, zj6, zj6, s54, zj6, boolean, java.util.ArrayList, java.util.ArrayList, zj6, zj6, zj6, java.util.ArrayList):void");
    }

    public final void Z3(org.telegram.tgnet.TLRPC.Updates r36, boolean r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye7.Z3(org.telegram.tgnet.TLRPC$Updates, boolean):void");
    }

    public final void Z4(long j, boolean z, boolean z2) {
        if (!z) {
            ArrayList arrayList = this.n0;
            if (z2) {
                if (arrayList.contains(Long.valueOf(j))) {
                    return;
                }
                arrayList.add(Long.valueOf(j));
            } else {
                arrayList.remove(Long.valueOf(j));
                SparseArray sparseArray = (SparseArray) this.B0.f(j);
                if (sparseArray != null) {
                    int size = sparseArray.size();
                    for (int i = 0; i < size; i++) {
                        ((s67) sparseArray.valueAt(i)).v0 = false;
                    }
                }
            }
        }
        Utilities.d.c(new cn1(this, z, z2, j, (byte) 3));
    }

    public final void a(long j, boolean z) {
        TLRPC.Dialog dialog = (TLRPC.Dialog) this.R.f(j);
        if (dialog == null) {
            return;
        }
        if (z) {
            this.v0.k(j, dialog);
        } else {
            this.u0.k(j, dialog);
            this.y.remove(dialog);
            i5(null);
        }
        getNotificationCenter().k(op7.r, Boolean.TRUE);
    }

    public final void a0(long j, long j2, ArrayList arrayList) {
        getMessagesStorage().a.c(new t97(this, arrayList, j2, j));
    }

    public final TLRPC.TL_availableEffect a1(long j) {
        F0();
        if (this.Y4 != null) {
            for (int i = 0; i < this.Y4.effects.size(); i++) {
                if (this.Y4.effects.get(i).id == j) {
                    return this.Y4.effects.get(i);
                }
            }
            return null;
        }
        return null;
    }

    public final int a3(final long j, final long j2, final boolean z, boolean z2, final kfc kfcVar) {
        TL_communities.TL_communities_togglePeerLink tL_communities_togglePeerLink = new TL_communities.TL_communities_togglePeerLink();
        tL_communities_togglePeerLink.community = i1(j2);
        tL_communities_togglePeerLink.peer = k1(j);
        tL_communities_togglePeerLink.deleted = z;
        tL_communities_togglePeerLink.visible = !z2;
        tL_communities_togglePeerLink.hidden = z2;
        return getConnectionsManager().sendRequestTyped(tL_communities_togglePeerLink, new lc((byte) 0), new kfc() {
            @Override
            public final void a(Object obj, Object obj2) {
                TLRPC.Chat N0;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ye7 ye7Var = ye7.this;
                long j3 = j;
                kfc kfcVar2 = kfcVar;
                if (tL_error != null && TextUtils.equals("CHANNEL_ALREADY_LINKED", tL_error.text) && (N0 = ye7Var.N0(Long.valueOf(-j3))) != null) {
                    ye7Var.a3(j3, N0.linked_community_id, true, false, kfcVar2);
                    return;
                }
                boolean z3 = bool instanceof TLRPC.TL_boolTrue;
                long j4 = j2;
                if (z3) {
                    long j5 = 0;
                    int i = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                    boolean z4 = z;
                    if (i > 0) {
                        TLRPC.User Y1 = ye7Var.Y1(Long.valueOf(j3));
                        if (Y1 != null) {
                            if (!z4) {
                                j5 = j4;
                            }
                            Y1.linked_community_id = j5;
                            Y1.flags2 = nwd.b(Y1.flags2, 2097152, !z4);
                        }
                    } else {
                        TLRPC.Chat N02 = ye7Var.N0(Long.valueOf(-j3));
                        if (N02 != null) {
                            if (!z4) {
                                j5 = j4;
                            }
                            N02.linked_community_id = j5;
                            N02.flags2 = nwd.b(N02.flags2, 1048576, !z4);
                        }
                    }
                }
                ye7Var.f3(0, j4, true);
                kfcVar2.a(bool, tL_error);
            }
        });
    }

    public final void a4(int r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye7.a4(int, int):void");
    }

    public final void a5(long j, boolean z, boolean z2) {
        ArrayList arrayList;
        if (z) {
            arrayList = this.p0;
        } else {
            arrayList = this.o0;
        }
        if (z2) {
            if (arrayList.contains(Long.valueOf(j))) {
                return;
            }
            arrayList.add(Long.valueOf(j));
            return;
        }
        arrayList.remove(Long.valueOf(j));
    }

    public final int b(int i, int i2, long j) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Long.valueOf(j));
        return c(arrayList, i, i2, null, 0L);
    }

    public final void b0(long j, long j2, int i, int i2, boolean z, go1 go1Var) {
        TLRPC.TL_messages_deleteHistory tL_messages_deleteHistory = new TLRPC.TL_messages_deleteHistory();
        tL_messages_deleteHistory.peer = k1(j);
        tL_messages_deleteHistory.flags = 12;
        tL_messages_deleteHistory.min_date = i;
        tL_messages_deleteHistory.max_date = i2;
        tL_messages_deleteHistory.revoke = z;
        getConnectionsManager().sendRequest(tL_messages_deleteHistory, new fd7(this, j, i, i2, j2, z, go1Var));
    }

    public final TLRPC.EncryptedChat b1(Integer num) {
        return (TLRPC.EncryptedChat) this.c.get(num);
    }

    public final mec b2() {
        mec mecVar = this.L2;
        if (mecVar == null) {
            mec mecVar2 = new mec(this.currentAccount);
            this.L2 = mecVar2;
            return mecVar2;
        }
        return mecVar;
    }

    public final void b3(boolean z) {
        hm.r(this.y4);
        wd7 wd7Var = this.M2;
        if (z) {
            wd7Var.d(this.currentAccount, 0);
        }
        wd7Var.c(this.currentAccount, 0, new qd7(this, (byte) 1));
    }

    public final void b4(TLRPC.Chat chat, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        if (chat != null) {
            Long valueOf = Long.valueOf(chat.id);
            ConcurrentHashMap concurrentHashMap = this.b;
            TLRPC.Chat chat2 = (TLRPC.Chat) concurrentHashMap.get(valueOf);
            if (chat2 != chat) {
                ConcurrentHashMap concurrentHashMap2 = this.e;
                if (chat2 != null && !TextUtils.isEmpty(chat2.username)) {
                    concurrentHashMap2.remove(chat2.username.toLowerCase());
                }
                if (chat2 != null && chat2.usernames != null) {
                    for (int i9 = 0; i9 < chat2.usernames.size(); i9++) {
                        TLRPC.TL_username tL_username = chat2.usernames.get(i9);
                        if (tL_username != null && !TextUtils.isEmpty(tL_username.username)) {
                            concurrentHashMap2.remove(tL_username.username.toLowerCase());
                        }
                    }
                }
                if (!TextUtils.isEmpty(chat.username)) {
                    concurrentHashMap2.put(chat.username.toLowerCase(), chat);
                }
                if (chat.usernames != null) {
                    for (int i10 = 0; i10 < chat.usernames.size(); i10++) {
                        TLRPC.TL_username tL_username2 = chat.usernames.get(i10);
                        if (tL_username2 != null && !TextUtils.isEmpty(tL_username2.username) && tL_username2.active) {
                            concurrentHashMap2.put(tL_username2.username.toLowerCase(), chat);
                        }
                    }
                }
                y5(-chat.id, chat.emoji_status);
                if (chat2 != null && chat2.access_hash == 0) {
                    long j = chat.fromMessageDialogId;
                    if (j != 0 && (i8 = chat.fromMessageId) != 0) {
                        chat2.fromMessageDialogId = j;
                        chat2.fromMessageId = i8;
                    }
                }
                if (chat.min) {
                    if (chat2 != null) {
                        if (!z) {
                            LruCache lruCache = b2().b;
                            String str = chat2.username;
                            if (str != null && !TextUtils.equals(str, chat.username)) {
                                lruCache.remove(chat2.username);
                                String str2 = chat.username;
                                if (str2 != null) {
                                    lruCache.put(str2, new lec(-chat.id));
                                }
                            }
                            chat2.title = chat.title;
                            chat2.photo = chat.photo;
                            chat2.broadcast = chat.broadcast;
                            chat2.verified = chat.verified;
                            chat2.megagroup = chat.megagroup;
                            chat2.call_not_empty = chat.call_not_empty;
                            chat2.call_active = chat.call_active;
                            chat2.monoforum = chat.monoforum;
                            chat2.broadcast_messages_allowed = chat.broadcast_messages_allowed;
                            if ((chat.flags2 & 262144) != 0) {
                                chat2.linked_monoforum_id = chat.linked_monoforum_id;
                                chat2.flags2 |= 262144;
                            }
                            TLRPC.TL_chatBannedRights tL_chatBannedRights = chat.default_banned_rights;
                            if (tL_chatBannedRights != null) {
                                chat2.default_banned_rights = tL_chatBannedRights;
                                chat2.flags |= 262144;
                            }
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = chat.admin_rights;
                            if (tL_chatAdminRights != null) {
                                chat2.admin_rights = tL_chatAdminRights;
                                chat2.flags |= 16384;
                            }
                            TLRPC.TL_chatBannedRights tL_chatBannedRights2 = chat.banned_rights;
                            if (tL_chatBannedRights2 != null) {
                                chat2.banned_rights = tL_chatBannedRights2;
                                chat2.flags |= 32768;
                            }
                            String str3 = chat.username;
                            if (str3 != null) {
                                chat2.username = str3;
                                chat2.flags |= 64;
                            } else {
                                chat2.flags &= -65;
                                chat2.username = null;
                            }
                            int i11 = chat.participants_count;
                            if (i11 != 0) {
                                chat2.participants_count = i11;
                            }
                            f(chat2);
                            boolean z2 = chat2.forum;
                            boolean z3 = chat.forum;
                            if (z2 != z3) {
                                chat2.forum = z3;
                                int i12 = chat2.flags;
                                if (z3) {
                                    chat2.flags = i12 | 1073741824;
                                } else {
                                    chat2.flags = i12 & (-1073741825);
                                }
                                getNotificationCenter().k(op7.u5, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
                            }
                        }
                    } else {
                        concurrentHashMap.put(Long.valueOf(chat.id), chat);
                        f(chat);
                    }
                } else {
                    if (!z) {
                        if (chat2 != null) {
                            if (chat.version != chat2.version) {
                                this.p1.delete(chat.id);
                            }
                            int i13 = chat2.participants_count;
                            if (i13 != 0 && chat.participants_count == 0) {
                                chat.participants_count = i13;
                                chat.flags |= 131072;
                            }
                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = chat2.banned_rights;
                            if (tL_chatBannedRights3 != null) {
                                i2 = tL_chatBannedRights3.flags;
                            } else {
                                i2 = 0;
                            }
                            TLRPC.TL_chatBannedRights tL_chatBannedRights4 = chat.banned_rights;
                            if (tL_chatBannedRights4 != null) {
                                i3 = tL_chatBannedRights4.flags;
                            } else {
                                i3 = 0;
                            }
                            TLRPC.TL_chatBannedRights tL_chatBannedRights5 = chat2.default_banned_rights;
                            if (tL_chatBannedRights5 != null) {
                                i4 = tL_chatBannedRights5.flags;
                            } else {
                                i4 = 0;
                            }
                            TLRPC.TL_chatBannedRights tL_chatBannedRights6 = chat.default_banned_rights;
                            if (tL_chatBannedRights6 != null) {
                                i5 = tL_chatBannedRights6.flags;
                            } else {
                                i5 = 0;
                            }
                            chat2.default_banned_rights = tL_chatBannedRights6;
                            int i14 = chat2.flags;
                            if (tL_chatBannedRights6 == null) {
                                i6 = i14 & (-262145);
                                chat2.flags = i6;
                            } else {
                                i6 = i14 | 262144;
                                chat2.flags = i6;
                            }
                            chat2.banned_rights = tL_chatBannedRights4;
                            if (tL_chatBannedRights4 == null) {
                                i7 = i6 & (-32769);
                                chat2.flags = i7;
                            } else {
                                i7 = i6 | 32768;
                                chat2.flags = i7;
                            }
                            TLRPC.TL_chatAdminRights tL_chatAdminRights2 = chat.admin_rights;
                            chat2.admin_rights = tL_chatAdminRights2;
                            if (tL_chatAdminRights2 == null) {
                                chat2.flags = i7 & (-16385);
                            } else {
                                chat2.flags = i7 | 16384;
                            }
                            if (chat.stories_hidden_min) {
                                chat.stories_hidden = chat2.stories_hidden;
                            }
                            if (i2 != i3 || i4 != i5) {
                                hm.c3(new gb7(this, chat, (byte) 2));
                            }
                        }
                        concurrentHashMap.put(Long.valueOf(chat.id), chat);
                    } else if (chat2 == null) {
                        concurrentHashMap.put(Long.valueOf(chat.id), chat);
                    } else if (chat2.min) {
                        chat.title = chat2.title;
                        chat.photo = chat2.photo;
                        chat.broadcast = chat2.broadcast;
                        chat.verified = chat2.verified;
                        chat.megagroup = chat2.megagroup;
                        TLRPC.TL_chatBannedRights tL_chatBannedRights7 = chat2.default_banned_rights;
                        if (tL_chatBannedRights7 != null) {
                            chat.default_banned_rights = tL_chatBannedRights7;
                            chat.flags |= 262144;
                        }
                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = chat2.admin_rights;
                        if (tL_chatAdminRights3 != null) {
                            chat.admin_rights = tL_chatAdminRights3;
                            chat.flags |= 16384;
                        }
                        TLRPC.TL_chatBannedRights tL_chatBannedRights8 = chat2.banned_rights;
                        if (tL_chatBannedRights8 != null) {
                            chat.banned_rights = tL_chatBannedRights8;
                            chat.flags |= 32768;
                        }
                        String str4 = chat2.username;
                        if (str4 != null) {
                            chat.username = str4;
                            i = chat.flags | 64;
                            chat.flags = i;
                        } else {
                            i = chat.flags & (-65);
                            chat.flags = i;
                            chat.username = null;
                        }
                        int i15 = chat2.participants_count;
                        if (i15 != 0 && chat.participants_count == 0) {
                            chat.participants_count = i15;
                            chat.flags = i | 131072;
                        }
                        concurrentHashMap.put(Long.valueOf(chat.id), chat);
                    }
                    f(chat);
                }
                if (chat2 != null && chat2.forum != chat.forum) {
                    hm.c3(new gb7(this, chat, (byte) 3));
                }
                if (chat2 != null && chat2.collapsed_in_dialogs != chat.collapsed_in_dialogs) {
                    hm.c3(new gb7(this, chat, (byte) 4));
                }
                if (chat instanceof TLRPC.TL_community) {
                    long j2 = chat.id;
                    if (O0(j2) == null) {
                        getMessagesStorage().F0(j2, false, null, false, false, 0);
                        f3(0, j2, false);
                    }
                }
            }
        }
    }

    public final void b5(long j, TLRPC.User user, TLRPC.Chat chat, TLRPC.TL_chatBannedRights tL_chatBannedRights, boolean z, e eVar, z31 z31Var) {
        if ((user == null && chat == null) || tL_chatBannedRights == null) {
            return;
        }
        TLRPC.TL_channels_editBanned tL_channels_editBanned = new TLRPC.TL_channels_editBanned();
        tL_channels_editBanned.channel = i1(j);
        if (user != null) {
            tL_channels_editBanned.participant = o1(user);
        } else {
            tL_channels_editBanned.participant = m1(chat);
        }
        tL_channels_editBanned.banned_rights = tL_chatBannedRights;
        getConnectionsManager().sendRequest(tL_channels_editBanned, new c85(this, j, z31Var, eVar, tL_channels_editBanned, z));
    }

    public final int c(java.util.ArrayList r23, int r24, int r25, java.util.ArrayList r26, long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye7.c(java.util.ArrayList, int, int, java.util.ArrayList, long):int");
    }

    public final void c0(final long j, TLRPC.InputPeer inputPeer, boolean z, final eg1 eg1Var) {
        final boolean z2;
        TLRPC.TL_messages_deleteChatUser tL_messages_deleteChatUser;
        TLRPC.Chat N0 = N0(Long.valueOf(j));
        if ((inputPeer instanceof TLRPC.TL_inputPeerUser) && nec.D(getMessagesController().Y1(Long.valueOf(inputPeer.user_id)))) {
            z2 = true;
        } else {
            z2 = false;
        }
        final boolean T = de2.T(N0);
        if (T) {
            if (z2) {
                boolean z3 = N0.creator;
                TLRPC.TL_channels_leaveChannel tL_channels_leaveChannel = new TLRPC.TL_channels_leaveChannel();
                tL_channels_leaveChannel.channel = j1(N0);
                tL_messages_deleteChatUser = tL_channels_leaveChannel;
            } else {
                TLRPC.TL_channels_editBanned tL_channels_editBanned = new TLRPC.TL_channels_editBanned();
                tL_channels_editBanned.channel = j1(N0);
                tL_channels_editBanned.participant = inputPeer;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = new TLRPC.TL_chatBannedRights();
                tL_channels_editBanned.banned_rights = tL_chatBannedRights;
                tL_chatBannedRights.view_messages = true;
                tL_chatBannedRights.send_media = true;
                tL_chatBannedRights.send_messages = true;
                tL_chatBannedRights.send_stickers = true;
                tL_chatBannedRights.send_gifs = true;
                tL_chatBannedRights.send_games = true;
                tL_chatBannedRights.send_inline = true;
                tL_chatBannedRights.embed_links = true;
                tL_chatBannedRights.pin_messages = true;
                tL_chatBannedRights.send_polls = true;
                tL_chatBannedRights.invite_users = true;
                tL_chatBannedRights.change_info = true;
                tL_chatBannedRights.edit_rank = true;
                tL_chatBannedRights.send_reactions = true;
                tL_messages_deleteChatUser = tL_channels_editBanned;
            }
        } else {
            TLRPC.TL_messages_deleteChatUser tL_messages_deleteChatUser2 = new TLRPC.TL_messages_deleteChatUser();
            tL_messages_deleteChatUser2.chat_id = j;
            tL_messages_deleteChatUser2.user_id = q1(inputPeer);
            tL_messages_deleteChatUser2.revoke_history = true;
            tL_messages_deleteChatUser = tL_messages_deleteChatUser2;
        }
        if (z2) {
            V(0, -j, z);
        }
        getConnectionsManager().sendRequest(tL_messages_deleteChatUser, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                if (tL_error == null) {
                    ye7 ye7Var = ye7.this;
                    ye7Var.Z3((TLRPC.Updates) tLObject, false);
                    if (T && !z2) {
                        hm.d3(new w97(ye7Var, j, (byte) 22), 1000L);
                    }
                    eg1 eg1Var2 = eg1Var;
                    if (eg1Var2 != null) {
                        hm.c3(eg1Var2);
                    }
                }
            }
        }, 64);
    }

    public final TLRPC.EncryptedChat c1(int i, boolean z) {
        TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.c.get(Integer.valueOf(i));
        if (encryptedChat != null) {
            if (z) {
                if (!(encryptedChat instanceof TLRPC.TL_encryptedChatWaiting) && !(encryptedChat instanceof TLRPC.TL_encryptedChatRequested)) {
                    return encryptedChat;
                }
            } else {
                return encryptedChat;
            }
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        ArrayList arrayList = new ArrayList();
        nh7 messagesStorage = getMessagesStorage();
        messagesStorage.getClass();
        messagesStorage.a.c(new gc7(messagesStorage, i, arrayList, countDownLatch, (byte) 26));
        try {
            countDownLatch.await();
        } catch (Exception e) {
            fd4.g(e, true);
        }
        if (arrayList.size() == 2) {
            TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) arrayList.get(0);
            g4(encryptedChat2, false);
            j4((TLRPC.User) arrayList.get(1), true, false);
            return encryptedChat2;
        }
        return encryptedChat;
    }

    public final TLObject c2(long j) {
        Long valueOf = Long.valueOf(j);
        ConcurrentHashMap concurrentHashMap = this.d;
        if (concurrentHashMap.containsKey(valueOf)) {
            return (TLObject) concurrentHashMap.get(Long.valueOf(j));
        }
        long j2 = -j;
        Long valueOf2 = Long.valueOf(j2);
        ConcurrentHashMap concurrentHashMap2 = this.b;
        if (concurrentHashMap2.containsKey(valueOf2)) {
            return (TLObject) concurrentHashMap2.get(Long.valueOf(j2));
        }
        return null;
    }

    public final void c3(long j, boolean z) {
        LongSparseIntArray longSparseIntArray = this.r1;
        if ((SystemClock.elapsedRealtime() / 1000) - longSparseIntArray.get(j) < 60) {
            return;
        }
        longSparseIntArray.put(j, (int) (SystemClock.elapsedRealtime() / 1000));
        if (z) {
            nh7 messagesStorage = getMessagesStorage();
            messagesStorage.a.c(new pg7(messagesStorage, j, (byte) 6));
            return;
        }
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = i1(j);
        tL_channels_getParticipants.limit = 100;
        tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsAdmins();
        getConnectionsManager().sendRequest(tL_channels_getParticipants, new h97(this, j, (byte) 0));
    }

    public final void c4(TLRPC.ChatFull chatFull) {
        this.c1.k(chatFull.id, chatFull);
        this.j4.M(-chatFull.id);
    }

    public final void c5(boolean z) {
        if (this.Q3 != z) {
            SharedPreferences.Editor edit = this.Y3.edit();
            this.Q3 = z;
            edit.putBoolean("savedViewAsChats", z).apply();
        }
    }

    public final void d(int i, TLRPC.Dialog dialog) {
        int i2;
        if (E2(dialog.id)) {
            return;
        }
        if (dialog instanceof TLRPC.TL_dialogFolder) {
            i2 = 0;
        } else {
            i2 = dialog.folder_id;
        }
        SparseArray sparseArray = this.w;
        ArrayList arrayList = (ArrayList) sparseArray.get(i2);
        if (arrayList == null) {
            arrayList = new ArrayList();
            sparseArray.put(i2, arrayList);
        }
        if (i == -1) {
            arrayList.add(dialog);
        } else if (i == -2) {
            if (!arrayList.isEmpty() && (arrayList.get(0) instanceof TLRPC.TL_dialogFolder)) {
                arrayList.add(1, dialog);
            } else {
                arrayList.add(0, dialog);
            }
        } else {
            arrayList.add(i, dialog);
        }
    }

    public final void d0(long j, TLRPC.User user) {
        e0(j, user, null, false, false);
    }

    public final String d1(long j) {
        if (j > 0) {
            TLRPC.User Y1 = Y1(Long.valueOf(j));
            if (Y1 != null) {
                return rw2.m(0, Y1.first_name, Y1.last_name);
            }
            return null;
        }
        TLRPC.Chat N0 = N0(Long.valueOf(-j));
        if (N0 != null) {
            return N0.title;
        }
        return null;
    }

    public final TLObject d2(String str) {
        if (str != null && str.length() != 0) {
            return (TLObject) this.e.get(str.toLowerCase());
        }
        return null;
    }

    public final void d3(Long l, h04 h04Var, int i) {
        HashSet hashSet = this.n1;
        if (h04Var == null && (hashSet.contains(l) || this.o1.contains(l))) {
            return;
        }
        hashSet.add(l);
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        l.getClass();
        tL_channels_getParticipants.channel = j1(N0(l));
        tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
        tL_channels_getParticipants.offset = 0;
        tL_channels_getParticipants.limit = i;
        getConnectionsManager().sendRequest(tL_channels_getParticipants, new e85(this, l, h04Var, (byte) 19));
    }

    public final void d4(ArrayList arrayList, boolean z) {
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                b4((TLRPC.Chat) arrayList.get(i), z);
            }
        }
    }

    public final void d5(int i, long j) {
        if (i == 0) {
            this.Y0 = j;
        } else if (i == 1) {
            this.Z0 = j;
        } else if (i == 2) {
            this.a1 = j;
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        s67 s67Var;
        arb arbVar;
        TLRPC.InputFile inputFile;
        zqb zqbVar;
        TLRPC.InputFile inputFile2;
        TLRPC.TL_theme tL_theme;
        TLRPC.TL_inputThemeSettings tL_inputThemeSettings;
        ye7 ye7Var = this;
        int i3 = op7.U1;
        HashMap hashMap = ye7Var.I2;
        TLRPC.BaseTheme baseTheme = null;
        if (i == i3) {
            String str = (String) objArr[0];
            TLRPC.InputFile inputFile3 = (TLRPC.InputFile) objArr[1];
            String str2 = ye7Var.G2;
            if (str2 != null && str2.equals(str)) {
                TLRPC.TL_photos_uploadProfilePhoto tL_photos_uploadProfilePhoto = new TLRPC.TL_photos_uploadProfilePhoto();
                tL_photos_uploadProfilePhoto.file = inputFile3;
                tL_photos_uploadProfilePhoto.flags |= 1;
                ye7Var.getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new k97(ye7Var, (byte) 2));
            } else {
                String str3 = ye7Var.J2;
                if (str3 != null && str3.equals(str)) {
                    TL_account.uploadWallPaper uploadwallpaper = new TL_account.uploadWallPaper();
                    uploadwallpaper.file = inputFile3;
                    uploadwallpaper.mime_type = "image/jpeg";
                    vqb vqbVar = ye7Var.K2;
                    String str4 = ye7Var.J2;
                    TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
                    tL_wallPaperSettings.blur = vqbVar.i;
                    tL_wallPaperSettings.motion = vqbVar.j;
                    uploadwallpaper.settings = tL_wallPaperSettings;
                    vqb vqbVar2 = ye7Var.K2;
                    vqbVar2.r = 1.0f;
                    vqbVar2.s = new ArrayList();
                    ye7Var.K2.s.add(Integer.valueOf(ye7Var.getConnectionsManager().sendRequest(uploadwallpaper, new av0((Object) ye7Var, (Object) vqbVar, (Object) tL_wallPaperSettings, str4, (byte) 10))));
                } else {
                    Object obj = hashMap.get(str);
                    if (obj instanceof arb) {
                        arbVar = (arb) obj;
                        if (str.equals(arbVar.I)) {
                            arbVar.K = inputFile3;
                            arbVar.I = null;
                        } else if (str.equals(arbVar.J)) {
                            arbVar.L = inputFile3;
                            arbVar.J = null;
                        }
                        inputFile = arbVar.K;
                        inputFile2 = arbVar.L;
                        zqbVar = null;
                    } else if (obj instanceof zqb) {
                        zqb zqbVar2 = (zqb) obj;
                        if (str.equals(zqbVar2.u)) {
                            zqbVar2.w = inputFile3;
                            zqbVar2.u = null;
                        } else if (str.equals(zqbVar2.v)) {
                            zqbVar2.x = inputFile3;
                            zqbVar2.v = null;
                        }
                        arb arbVar2 = zqbVar2.b;
                        TLRPC.InputFile inputFile4 = zqbVar2.w;
                        inputFile2 = zqbVar2.x;
                        zqbVar = zqbVar2;
                        arbVar = arbVar2;
                        inputFile = inputFile4;
                    } else {
                        arbVar = null;
                        inputFile = null;
                        zqbVar = null;
                        inputFile2 = null;
                    }
                    hashMap.remove(str);
                    if (inputFile2 != null && inputFile != null) {
                        new File(str);
                        TL_account.uploadTheme uploadtheme = new TL_account.uploadTheme();
                        uploadtheme.mime_type = "application/x-tgtheme-android";
                        uploadtheme.file_name = "theme.attheme";
                        uploadtheme.file = inputFile2;
                        inputFile2.name = "theme.attheme";
                        uploadtheme.thumb = inputFile;
                        inputFile.name = "theme-preview.jpg";
                        uploadtheme.flags |= 1;
                        if (zqbVar != null) {
                            zqbVar.x = null;
                            zqbVar.w = null;
                            tL_theme = zqbVar.r;
                            TLRPC.TL_inputThemeSettings tL_inputThemeSettings2 = new TLRPC.TL_inputThemeSettings();
                            String str5 = arbVar.a;
                            int i4 = brb.a;
                            if ("Blue".equals(str5)) {
                                baseTheme = new TLRPC.TL_baseThemeClassic();
                            } else if ("Day".equals(str5)) {
                                baseTheme = new TLRPC.TL_baseThemeDay();
                            } else if ("Dark Blue".equals(str5)) {
                                baseTheme = new TLRPC.TL_baseThemeTinted();
                            } else if ("Arctic Blue".equals(str5)) {
                                baseTheme = new TLRPC.TL_baseThemeArctic();
                            } else if ("Night".equals(str5)) {
                                baseTheme = new TLRPC.TL_baseThemeNight();
                            }
                            tL_inputThemeSettings2.base_theme = baseTheme;
                            tL_inputThemeSettings2.accent_color = zqbVar.c;
                            int i5 = zqbVar.d;
                            if (i5 != 0) {
                                tL_inputThemeSettings2.flags |= 8;
                                tL_inputThemeSettings2.outbox_accent_color = i5;
                            }
                            int i6 = zqbVar.e;
                            if (i6 != 0) {
                                tL_inputThemeSettings2.message_colors.add(Integer.valueOf(i6));
                                tL_inputThemeSettings2.flags |= 1;
                                int i7 = zqbVar.f;
                                if (i7 != 0) {
                                    tL_inputThemeSettings2.message_colors.add(Integer.valueOf(i7));
                                    int i8 = zqbVar.g;
                                    if (i8 != 0) {
                                        tL_inputThemeSettings2.message_colors.add(Integer.valueOf(i8));
                                        int i9 = zqbVar.h;
                                        if (i9 != 0) {
                                            tL_inputThemeSettings2.message_colors.add(Integer.valueOf(i9));
                                        }
                                    }
                                }
                                tL_inputThemeSettings2.message_colors_animated = zqbVar.i;
                            }
                            tL_inputThemeSettings2.flags |= 2;
                            tL_inputThemeSettings2.wallpaper_settings = new TLRPC.TL_wallPaperSettings();
                            if (!TextUtils.isEmpty(zqbVar.o)) {
                                TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                                tL_inputWallPaperSlug.slug = zqbVar.o;
                                tL_inputThemeSettings2.wallpaper = tL_inputWallPaperSlug;
                                TLRPC.WallPaperSettings wallPaperSettings = tL_inputThemeSettings2.wallpaper_settings;
                                wallPaperSettings.intensity = (int) (zqbVar.p * 100.0f);
                                wallPaperSettings.flags |= 8;
                            } else {
                                TLRPC.TL_inputWallPaperNoFile tL_inputWallPaperNoFile = new TLRPC.TL_inputWallPaperNoFile();
                                tL_inputWallPaperNoFile.id = 0L;
                                tL_inputThemeSettings2.wallpaper = tL_inputWallPaperNoFile;
                            }
                            TLRPC.WallPaperSettings wallPaperSettings2 = tL_inputThemeSettings2.wallpaper_settings;
                            wallPaperSettings2.motion = zqbVar.q;
                            long j = zqbVar.j;
                            if (j != 0) {
                                wallPaperSettings2.background_color = (int) j;
                                wallPaperSettings2.flags |= 1;
                            }
                            long j2 = zqbVar.k;
                            if (j2 != 0) {
                                wallPaperSettings2.second_background_color = (int) j2;
                                wallPaperSettings2.flags |= 16;
                                wallPaperSettings2.rotation = hm.q1(zqbVar.n, true);
                            }
                            long j3 = zqbVar.l;
                            if (j3 != 0) {
                                TLRPC.WallPaperSettings wallPaperSettings3 = tL_inputThemeSettings2.wallpaper_settings;
                                wallPaperSettings3.third_background_color = (int) j3;
                                wallPaperSettings3.flags |= 32;
                            }
                            long j4 = zqbVar.m;
                            if (j4 != 0) {
                                TLRPC.WallPaperSettings wallPaperSettings4 = tL_inputThemeSettings2.wallpaper_settings;
                                wallPaperSettings4.fourth_background_color = (int) j4;
                                wallPaperSettings4.flags |= 64;
                            }
                            tL_inputThemeSettings = tL_inputThemeSettings2;
                        } else {
                            arbVar.L = null;
                            arbVar.K = null;
                            tL_theme = arbVar.G;
                            tL_inputThemeSettings = null;
                        }
                        arb arbVar3 = arbVar;
                        ye7Var = this;
                        getConnectionsManager().sendRequest(uploadtheme, new io0(ye7Var, (Object) tL_theme, (Object) arbVar3, (Object) tL_inputThemeSettings, (Object) zqbVar, (byte) 10));
                    }
                }
                ye7Var = this;
            }
        } else if (i == op7.V1) {
            String str6 = (String) objArr[0];
            String str7 = ye7Var.G2;
            if (str7 != null && str7.equals(str6)) {
                ye7Var.G2 = null;
            } else {
                String str8 = ye7Var.J2;
                if (str8 != null && str8.equals(str6)) {
                    ye7Var.J2 = null;
                    ye7Var.K2 = null;
                } else {
                    Object remove = hashMap.remove(str6);
                    boolean z = remove instanceof arb;
                    int i10 = op7.M2;
                    if (z) {
                        arb arbVar4 = (arb) remove;
                        arbVar4.L = null;
                        arbVar4.K = null;
                        ye7Var.getNotificationCenter().k(i10, arbVar4, 0);
                    } else if (remove instanceof zqb) {
                        zqb zqbVar3 = (zqb) remove;
                        zqbVar3.u = null;
                        ye7Var.getNotificationCenter().k(i10, zqbVar3.b, zqbVar3);
                    }
                }
            }
        }
        if (i == op7.W1) {
            String str9 = (String) objArr[0];
            String str10 = ye7Var.J2;
            if (str10 != null && str10.equals(str9)) {
                ye7Var.K2.r = ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue());
                return;
            }
            return;
        }
        int i11 = op7.J;
        SparseArray sparseArray = ye7Var.V;
        if (i == i11) {
            if (!((Boolean) objArr[6]).booleanValue()) {
                Integer num = (Integer) objArr[0];
                Integer num2 = (Integer) objArr[1];
                Long l = (Long) objArr[3];
                ArrayList arrayList = (ArrayList) ye7Var.S.f(l.longValue());
                for (int i12 = 0; arrayList != null && i12 < arrayList.size(); i12++) {
                    s67 s67Var2 = (s67) arrayList.get(i12);
                    if (s67Var2 != null && (s67Var2.e1() == num.intValue() || s67Var2.k.local_id == num.intValue())) {
                        s67Var2.k.id = num2.intValue();
                        s67Var2.k.send_state = 0;
                    }
                    s67 s67Var3 = (s67) sparseArray.get(num.intValue());
                    if (s67Var3 != null) {
                        sparseArray.remove(num.intValue());
                        sparseArray.put(num2.intValue(), s67Var3);
                    }
                }
                TLRPC.Dialog dialog = (TLRPC.Dialog) ye7Var.R.f(l.longValue());
                if (dialog != null && dialog.top_message == num.intValue()) {
                    dialog.top_message = num2.intValue();
                    ye7Var.getNotificationCenter().k(op7.r, new Object[0]);
                }
                if (fh3.y(l.longValue())) {
                    TLRPC.ChatFull chatFull = (TLRPC.ChatFull) ye7Var.c1.f(-l.longValue());
                    TLRPC.Chat N0 = ye7Var.N0(Long.valueOf(-l.longValue()));
                    if (N0 != null && !de2.N(N0) && !s67.f3(num2.intValue()) && chatFull != null && chatFull.slowmode_seconds != 0) {
                        chatFull.slowmode_next_send_date = ye7Var.getConnectionsManager().getCurrentTime() + chatFull.slowmode_seconds;
                        chatFull.flags |= 262144;
                        ye7Var.getMessagesStorage().P1(chatFull, false);
                    }
                }
            }
        } else if (i == op7.l0) {
            TLRPC.Message message = (TLRPC.Message) objArr[0];
            if (message.peer_id.channel_id == 0 && (s67Var = (s67) sparseArray.get(message.id)) != null) {
                s67Var.k.media = s67.n1(message);
                if (s67.n1(message).ttl_seconds != 0) {
                    if ((s67.n1(message).photo instanceof TLRPC.TL_photoEmpty) || (s67.n1(message).document instanceof TLRPC.TL_documentEmpty)) {
                        s67Var.K5();
                        ye7Var.getNotificationCenter().k(op7.f0, new Object[0]);
                    }
                }
            }
        } else if (i == op7.i5) {
            ye7Var.b3(false);
            ye7Var.getContactsController().J(true);
            if ((ye7Var.R3 && !ye7Var.getUserConfig().p()) || ye7Var.getUserConfig().p()) {
                ye7Var.getNotificationCenter().k(op7.n3, new Object[0]);
            }
        }
    }

    public final void e(s67 s67Var, TLRPC.SuggestedPost suggestedPost) {
        s67 s67Var2 = s67Var;
        if (s67Var2 != null && s67Var2.k != null) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(s67Var2);
            jaa sendMessagesHelper = getSendMessagesHelper();
            long B0 = s67.B0(s67Var2.k);
            boolean z = !s67.l3(s67Var2.k);
            TLRPC.Message message = s67Var2.k;
            if (message.suggested_post == null) {
                s67Var2 = null;
            }
            sendMessagesHelper.p0(arrayList, B0, z, false, true, 0, 0, s67Var2, -1, 0L, fh3.n(message.saved_peer_id), e97.b(suggestedPost));
        }
    }

    public final void e0(long j, TLRPC.User user, TLRPC.Chat chat, boolean z, boolean z2) {
        TLRPC.InputPeer o1;
        TLRPC.TL_messages_deleteChatUser tL_messages_deleteChatUser;
        TLRPC.TL_messages_deleteChatUser tL_messages_deleteChatUser2;
        if (user == null) {
            if (chat == null) {
                return;
            }
            o1 = m1(chat);
        } else {
            o1 = o1(user);
        }
        TLRPC.Chat N0 = N0(Long.valueOf(j));
        boolean T = de2.T(N0);
        if (T) {
            if (nec.D(user)) {
                if (N0.creator && z) {
                    TLRPC.TL_channels_deleteChannel tL_channels_deleteChannel = new TLRPC.TL_channels_deleteChannel();
                    tL_channels_deleteChannel.channel = j1(N0);
                    tL_messages_deleteChatUser = tL_channels_deleteChannel;
                } else {
                    TLRPC.TL_channels_leaveChannel tL_channels_leaveChannel = new TLRPC.TL_channels_leaveChannel();
                    tL_channels_leaveChannel.channel = j1(N0);
                    tL_messages_deleteChatUser = tL_channels_leaveChannel;
                }
            } else {
                if (de2.Y(N0)) {
                    TL_communities.TL_communities_toggleParticipantBanned tL_communities_toggleParticipantBanned = new TL_communities.TL_communities_toggleParticipantBanned();
                    tL_communities_toggleParticipantBanned.participant = o1;
                    tL_communities_toggleParticipantBanned.community = j1(N0);
                    tL_messages_deleteChatUser2 = tL_communities_toggleParticipantBanned;
                } else {
                    TLRPC.TL_channels_editBanned tL_channels_editBanned = new TLRPC.TL_channels_editBanned();
                    tL_channels_editBanned.channel = j1(N0);
                    tL_channels_editBanned.participant = o1;
                    TLRPC.TL_chatBannedRights tL_chatBannedRights = new TLRPC.TL_chatBannedRights();
                    tL_channels_editBanned.banned_rights = tL_chatBannedRights;
                    tL_chatBannedRights.view_messages = true;
                    tL_chatBannedRights.send_media = true;
                    tL_chatBannedRights.send_messages = true;
                    tL_chatBannedRights.send_stickers = true;
                    tL_chatBannedRights.send_gifs = true;
                    tL_chatBannedRights.send_games = true;
                    tL_chatBannedRights.send_inline = true;
                    tL_chatBannedRights.embed_links = true;
                    tL_chatBannedRights.pin_messages = true;
                    tL_chatBannedRights.send_polls = true;
                    tL_chatBannedRights.invite_users = true;
                    tL_chatBannedRights.change_info = true;
                    tL_chatBannedRights.edit_rank = true;
                    tL_chatBannedRights.send_reactions = true;
                    tL_messages_deleteChatUser2 = tL_channels_editBanned;
                }
                tL_messages_deleteChatUser = tL_messages_deleteChatUser2;
            }
        } else if (z) {
            TLRPC.TL_messages_deleteChat tL_messages_deleteChat = new TLRPC.TL_messages_deleteChat();
            tL_messages_deleteChat.chat_id = j;
            getConnectionsManager().sendRequest(tL_messages_deleteChat, new dg2((byte) 0));
            return;
        } else {
            TLRPC.TL_messages_deleteChatUser tL_messages_deleteChatUser3 = new TLRPC.TL_messages_deleteChatUser();
            tL_messages_deleteChatUser3.chat_id = j;
            tL_messages_deleteChatUser3.user_id = r1(user);
            tL_messages_deleteChatUser3.revoke_history = true;
            tL_messages_deleteChatUser = tL_messages_deleteChatUser3;
        }
        if (nec.D(user)) {
            V(0, -j, z2);
        }
        getConnectionsManager().sendRequest(tL_messages_deleteChatUser, new ha7(this, T, user, j), 64);
    }

    public final void e3(final int i, int i2, final int i3, boolean z, final ba7 ba7Var) {
        long j;
        TLRPC.InputPeer tL_inputPeerChat;
        final int i4;
        zj6 zj6Var;
        int m;
        SparseBooleanArray sparseBooleanArray = this.T1;
        if (!sparseBooleanArray.get(i) && !this.e2) {
            sparseBooleanArray.put(i, true);
            int i5 = op7.r;
            getNotificationCenter().k(i5, new Object[0]);
            if (f21.a) {
                StringBuilder p = ht2.p("folderId = ", i, " load cacheOffset = ", i2, " count = ");
                p.append(i3);
                p.append(" cache = ");
                p.append(z);
                fd4.b(p.toString());
            }
            long[] jArr = null;
            if (z) {
                final nh7 messagesStorage = getMessagesStorage();
                if (i2 == 0) {
                    i4 = 0;
                } else {
                    i4 = this.S1.get(i, 0);
                }
                if (i == 0 && i2 == 0 && (m = (zj6Var = messagesStorage.getMediaDataController().u1).m()) > 0) {
                    jArr = new long[m];
                    for (int i6 = 0; i6 < m; i6++) {
                        if (((zj6) zj6Var.n(i6)).f(0L) != null) {
                            jArr[i6] = zj6Var.j(i6);
                        }
                    }
                }
                final long[] jArr2 = jArr;
                messagesStorage.a.c(new Runnable() {
                    @Override
                    public final void run() {
                        nh7.this.B0(i, i4, i3, jArr2);
                    }
                });
                return;
            }
            TLRPC.TL_messages_getDialogs tL_messages_getDialogs = new TLRPC.TL_messages_getDialogs();
            tL_messages_getDialogs.limit = i3;
            tL_messages_getDialogs.exclude_pinned = true;
            if (i != 0) {
                tL_messages_getDialogs.flags |= 2;
                tL_messages_getDialogs.folder_id = i;
            }
            long[] g = getUserConfig().g(i);
            long j2 = g[0];
            if (j2 != -1) {
                if (j2 == 2147483647L) {
                    this.U1.put(i, true);
                    this.V1.put(i, true);
                    sparseBooleanArray.put(i, false);
                    getNotificationCenter().k(i5, new Object[0]);
                    return;
                }
                int i7 = (int) j2;
                tL_messages_getDialogs.offset_id = i7;
                tL_messages_getDialogs.offset_date = (int) g[1];
                if (i7 == 0) {
                    tL_messages_getDialogs.offset_peer = new TLRPC.TL_inputPeerEmpty();
                } else {
                    if (g[4] != 0) {
                        tL_inputPeerChat = new TLRPC.TL_inputPeerChannel();
                        tL_messages_getDialogs.offset_peer = tL_inputPeerChat;
                        tL_inputPeerChat.channel_id = g[4];
                    } else if (g[2] != 0) {
                        TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
                        tL_messages_getDialogs.offset_peer = tL_inputPeerUser;
                        tL_inputPeerUser.user_id = g[2];
                        tL_inputPeerChat = tL_inputPeerUser;
                    } else {
                        tL_inputPeerChat = new TLRPC.TL_inputPeerChat();
                        tL_messages_getDialogs.offset_peer = tL_inputPeerChat;
                        tL_inputPeerChat.chat_id = g[3];
                    }
                    tL_inputPeerChat.access_hash = g[5];
                }
            } else {
                ArrayList X0 = X0(i);
                int size = X0.size() - 1;
                while (true) {
                    if (size >= 0) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) X0.get(size);
                        if (!dialog.pinned && !fh3.B(dialog.id) && dialog.top_message > 0) {
                            ArrayList arrayList = (ArrayList) this.S.f(dialog.id);
                            s67 s67Var = null;
                            if (arrayList != null) {
                                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                    s67 s67Var2 = (s67) arrayList.get(i8);
                                    if (s67Var2 != null && (s67Var == null || s67Var2.e1() > s67Var.e1())) {
                                        s67Var = (s67) arrayList.get(i8);
                                    }
                                }
                            }
                            if (s67Var != null && s67Var.e1() > 0) {
                                TLRPC.Message message = s67Var.k;
                                tL_messages_getDialogs.offset_date = message.date;
                                tL_messages_getDialogs.offset_id = message.id;
                                TLRPC.Peer peer = message.peer_id;
                                long j3 = peer.channel_id;
                                if (j3 == 0) {
                                    j3 = peer.chat_id;
                                    if (j3 == 0) {
                                        j = peer.user_id;
                                        tL_messages_getDialogs.offset_peer = k1(j);
                                    }
                                }
                                j = -j3;
                                tL_messages_getDialogs.offset_peer = k1(j);
                            }
                        }
                        size--;
                    } else {
                        tL_messages_getDialogs.offset_peer = new TLRPC.TL_inputPeerEmpty();
                        break;
                    }
                }
            }
            getConnectionsManager().sendRequest(tL_messages_getDialogs, new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    if (tL_error == null) {
                        TLRPC.messages_Dialogs messages_dialogs = (TLRPC.messages_Dialogs) tLObject;
                        ye7.this.U3(messages_dialogs, null, null, i, 0, i3, 0, false, false, false);
                        ba7 ba7Var2 = ba7Var;
                        if (ba7Var2 != null && messages_dialogs.dialogs.isEmpty()) {
                            hm.c3(ba7Var2);
                        }
                    }
                }
            });
        }
    }

    public final boolean e4(SharedPreferences.Editor editor, long j, boolean z) {
        if (j > 0 && s2(j) != z) {
            if (z) {
                editor.putBoolean("dialog_bar_spam" + j, true);
            } else {
                editor.remove("dialog_bar_spam" + j);
            }
            return true;
        }
        return false;
    }

    public final void e5(final long j, final TLRPC.User user, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str, final boolean z, final e eVar, boolean z2, boolean z3, String str2, final Runnable runnable, final ke7 ke7Var) {
        if (user != null && tL_chatAdminRights != null) {
            final TLRPC.Chat N0 = N0(Long.valueOf(j));
            final boolean Y = de2.Y(N0);
            boolean z4 = true;
            if (de2.T(N0)) {
                final TLRPC.TL_channels_editAdmin tL_channels_editAdmin = new TLRPC.TL_channels_editAdmin();
                tL_channels_editAdmin.channel = j1(N0);
                tL_channels_editAdmin.user_id = r1(user);
                tL_channels_editAdmin.admin_rights = tL_chatAdminRights;
                if (!TextUtils.isEmpty(str)) {
                    tL_channels_editAdmin.flags |= 1;
                    tL_channels_editAdmin.rank = str;
                }
                RequestDelegate requestDelegate = new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        ye7 ye7Var = ye7.this;
                        if (tL_error == null) {
                            ye7Var.Z3((TLRPC.Updates) tLObject, false);
                            hm.d3(new oc7(ye7Var, j, runnable, (byte) 0), 1000L);
                            return;
                        }
                        boolean equals = "USER_PRIVACY_RESTRICTED".equals(tL_error.text);
                        ke7 ke7Var2 = ke7Var;
                        if (equals) {
                            TLRPC.Chat chat = N0;
                            if (!de2.Y(chat) && de2.y(3, chat)) {
                                hm.c3(new pc7(ye7Var, user, chat, ke7Var2, tL_error, (byte) 0));
                                return;
                            }
                        }
                        hm.c3(new qc7(ye7Var, tL_error, eVar, tL_channels_editAdmin, z, Y));
                        if (ke7Var2 != null) {
                            hm.c3(new rc7(ke7Var2, tL_error, (byte) 0));
                        }
                    }
                };
                if (!user.bot && z2) {
                    k(j, user, str2, eVar, true, new aj6(this, tL_channels_editAdmin, requestDelegate, (byte) 23), ke7Var);
                    return;
                } else {
                    getConnectionsManager().sendRequest(tL_channels_editAdmin, requestDelegate);
                    return;
                }
            }
            TLRPC.TL_messages_editChatAdmin tL_messages_editChatAdmin = new TLRPC.TL_messages_editChatAdmin();
            tL_messages_editChatAdmin.chat_id = j;
            tL_messages_editChatAdmin.user_id = r1(user);
            if (!z3 && !tL_chatAdminRights.change_info && !tL_chatAdminRights.delete_messages && !tL_chatAdminRights.ban_users && !tL_chatAdminRights.invite_users && !tL_chatAdminRights.pin_messages && !tL_chatAdminRights.add_admins && !tL_chatAdminRights.manage_call) {
                z4 = false;
            }
            boolean z5 = z4;
            tL_messages_editChatAdmin.is_admin = z5;
            xi3 xi3Var = new xi3(this, j, runnable, eVar, tL_messages_editChatAdmin, ke7Var);
            if (!z5 && !z2 && TextUtils.isEmpty(str2)) {
                getConnectionsManager().sendRequest(tL_messages_editChatAdmin, xi3Var);
            } else {
                k(j, user, str2, eVar, true, new aj6(this, tL_messages_editChatAdmin, xi3Var, (byte) 24), ke7Var);
            }
        }
    }

    public final void f(TLRPC.Chat chat) {
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            hm.c3(new gb7(this, chat, (byte) 5));
        } else {
            g(chat);
        }
    }

    public final void f0(long j, int i, long j2) {
        nh7 messagesStorage = getMessagesStorage();
        messagesStorage.getClass();
        messagesStorage.J(new eg7(messagesStorage, i, j, j2, (byte) 5));
        TLRPC.TL_messages_deleteParticipantReaction tL_messages_deleteParticipantReaction = new TLRPC.TL_messages_deleteParticipantReaction();
        tL_messages_deleteParticipantReaction.peer = k1(j);
        tL_messages_deleteParticipantReaction.participant = k1(j2);
        tL_messages_deleteParticipantReaction.msg_id = i;
        getConnectionsManager().sendRequestTyped(tL_messages_deleteParticipantReaction, new lc((byte) 0), new ia7(this, (byte) 6));
    }

    public final void f3(final int r11, final long r12, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye7.f3(int, long, boolean):void");
    }

    public final void f4(long j, TLRPC.DraftMessage draftMessage) {
        zj6 zj6Var = this.R;
        if (zj6Var.h(j) < 0) {
            if (!de2.o0(this.currentAccount, j) || de2.z(this.currentAccount, 24, j)) {
                iu6 mediaDataController = getMediaDataController();
                ArrayList arrayList = this.y;
                int size = arrayList.size();
                int i = 1;
                if (size > 0) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(size - 1);
                    if (draftMessage.date < fh3.i(dialog, mediaDataController.T(dialog.id, 0L))) {
                        return;
                    }
                }
                TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                tL_dialog.id = j;
                tL_dialog.draft = draftMessage;
                tL_dialog.folder_id = ((Integer) mediaDataController.t1.g(j, 0)).intValue();
                if (j >= 0 || !de2.T(N0(Long.valueOf(-j)))) {
                    i = 0;
                }
                tL_dialog.flags = i;
                zj6Var.k(j, tL_dialog);
                arrayList.add(tL_dialog);
                i5(null);
            }
        }
    }

    public final void f5(TL_account.TL_webBrowserSettings tL_webBrowserSettings) {
        this.p5 = tL_webBrowserSettings;
        int i = this.currentAccount;
        long j = tL_webBrowserSettings.hash;
        this.q5.g(i, null, tL_webBrowserSettings);
        getNotificationCenter().k(op7.U5, new Object[0]);
    }

    public final void g(TLRPC.Chat chat) {
        Long valueOf = Long.valueOf(chat.id);
        HashMap hashMap = this.h;
        TLRPC.Chat chat2 = (TLRPC.Chat) hashMap.get(valueOf);
        boolean z = chat.call_active;
        int i = op7.z2;
        if (z && chat.call_not_empty && chat.migrated_to == null && !de2.r0(chat)) {
            if (chat2 == null) {
                hashMap.put(Long.valueOf(chat.id), chat);
                getNotificationCenter().k(i, new Object[0]);
            }
        } else if (chat2 == null) {
        } else {
            hashMap.remove(Long.valueOf(chat.id));
            getNotificationCenter().k(i, new Object[0]);
        }
    }

    public final void g0(long j, int i, TLRPC.InputPeer inputPeer) {
        long m = fh3.m(inputPeer);
        int[] iArr = {i};
        nd2 nd2Var = new nd2(this, m, j, inputPeer, i, iArr);
        if (iArr[0] <= 0 && m == 0) {
            nh7 messagesStorage = getMessagesStorage();
            messagesStorage.a.c(new as6(messagesStorage, j, new wu1(iArr, nd2Var, (byte) 1), (byte) 17));
            return;
        }
        nd2Var.run();
    }

    public final void g2(long j, TLRPC.User user, TLRPC.Chat chat) {
        if (user != null || chat != null) {
            SharedPreferences.Editor edit = this.X3.edit();
            edit.putInt("dialog_bar_vis3" + j, 3);
            edit.remove("dialog_bar_invite" + j);
            edit.commit();
            if (!fh3.B(j)) {
                TLRPC.TL_messages_hidePeerSettingsBar tL_messages_hidePeerSettingsBar = new TLRPC.TL_messages_hidePeerSettingsBar();
                if (user != null) {
                    tL_messages_hidePeerSettingsBar.peer = k1(user.id);
                } else {
                    tL_messages_hidePeerSettingsBar.peer = k1(-chat.id);
                }
                getConnectionsManager().sendRequest(tL_messages_hidePeerSettingsBar, new dg2((byte) 0));
            }
        }
    }

    public final void g3(TLRPC.User user, int i, boolean z, rfc rfcVar) {
        if (user != null) {
            HashSet hashSet = this.h1;
            if (rfcVar == null) {
                if (!hashSet.contains(Long.valueOf(user.id))) {
                    if (!z && this.i1.get(user.id) > 0) {
                        return;
                    }
                } else {
                    return;
                }
            }
            hashSet.add(Long.valueOf(user.id));
            TLRPC.TL_users_getFullUser tL_users_getFullUser = new TLRPC.TL_users_getFullUser();
            tL_users_getFullUser.id = r1(user);
            long j = user.id;
            if (this.P.get(Long.valueOf(j)) == null || this.Q.get(Long.valueOf(j)) == null) {
                n4(null, j);
            }
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_users_getFullUser, new od7(this, user, j, rfcVar, i)), i);
        }
    }

    public final void g4(TLRPC.EncryptedChat encryptedChat, boolean z) {
        if (encryptedChat == null) {
            return;
        }
        int i = encryptedChat.id;
        ConcurrentHashMap concurrentHashMap = this.c;
        if (z) {
            concurrentHashMap.putIfAbsent(Integer.valueOf(i), encryptedChat);
        } else {
            concurrentHashMap.put(Integer.valueOf(i), encryptedChat);
        }
    }

    public final void h() {
        TLRPC.TL_userForeign_old2 tL_userForeign_old2 = new TLRPC.TL_userForeign_old2();
        tL_userForeign_old2.phone = "333";
        tL_userForeign_old2.id = 333000L;
        tL_userForeign_old2.first_name = "Telegram";
        tL_userForeign_old2.last_name = "";
        tL_userForeign_old2.status = null;
        tL_userForeign_old2.photo = new TLRPC.TL_userProfilePhotoEmpty();
        j4(tL_userForeign_old2, true, false);
        TLRPC.TL_userForeign_old2 tL_userForeign_old22 = new TLRPC.TL_userForeign_old2();
        tL_userForeign_old22.phone = "42777";
        tL_userForeign_old22.id = 777000L;
        tL_userForeign_old22.verified = true;
        tL_userForeign_old22.first_name = "Telegram";
        tL_userForeign_old22.last_name = "Notifications";
        tL_userForeign_old22.status = null;
        tL_userForeign_old22.photo = new TLRPC.TL_userProfilePhotoEmpty();
        j4(tL_userForeign_old22, true, false);
    }

    public final void h0(TLRPC.Chat chat, TLRPC.User user, TLRPC.Chat chat2) {
        long j;
        if (user != null) {
            j = user.id;
        } else if (chat2 != null) {
            j = chat2.id;
        } else {
            j = 0;
        }
        U(-chat.id, j);
    }

    public final be2 h1(long j, boolean z, q36 q36Var) {
        TLRPC.InputGroupCall inputGroupCall;
        TLRPC.ChatFull O0 = O0(j);
        if (O0 != null && (inputGroupCall = O0.call) != null) {
            be2 be2Var = (be2) this.d1.f(inputGroupCall.id);
            if (be2Var == null && z) {
                Long valueOf = Long.valueOf(j);
                HashSet hashSet = this.m1;
                if (!hashSet.contains(valueOf)) {
                    hashSet.add(Long.valueOf(j));
                    if (O0.call != null) {
                        TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
                        getgroupcall.call = O0.call;
                        getgroupcall.limit = 20;
                        getConnectionsManager().sendRequest(getgroupcall, new ta7(this, j, q36Var, (byte) 11));
                    }
                }
            }
            if (be2Var == null || !(be2Var.b instanceof TLRPC.TL_groupCallDiscarded)) {
                return be2Var;
            }
            return null;
        }
        return null;
    }

    public final void h2() {
        if (this.q2 == null) {
            return;
        }
        TLRPC.TL_help_hidePromoData tL_help_hidePromoData = new TLRPC.TL_help_hidePromoData();
        tL_help_hidePromoData.peer = k1(this.q2.id);
        getConnectionsManager().sendRequest(tL_help_hidePromoData, new dg2((byte) 0));
        Utilities.d.c(new oa7(this, (byte) 26));
        v4();
    }

    public final void h3(long j, long j2, boolean z, int i, int i2, int i3, boolean z2, int i4, int i5, int i6, int i7, long j3, int i8, int i9, boolean z3) {
        int i10;
        if (j3 != 0) {
            i10 = i8;
        } else {
            i10 = 0;
        }
        i3(j, j2, z, i, i2, i3, z2, i4, i5, i6, 0, i7, j3, i9, i10, 0, 0, false, 0, true, true, z3, null, 0L);
    }

    public final void h4(ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                g4((TLRPC.EncryptedChat) arrayList.get(i), true);
            }
        }
    }

    public final boolean h5() {
        if (this.d5 != null && System.currentTimeMillis() - this.c5 < 3600000) {
            return this.d5.sensitive_enabled;
        }
        Set set = this.L3;
        if (set != null && !set.contains("sensitive")) {
            return false;
        }
        return true;
    }

    public final void i(ArrayList arrayList, long j) {
        int i;
        zj6 zj6Var = this.B0;
        SparseArray sparseArray = (SparseArray) zj6Var.f(j);
        if (sparseArray == null) {
            sparseArray = new SparseArray();
            zj6Var.k(j, sparseArray);
            this.C0++;
        }
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((s67) sparseArray.valueAt(i2)).v0 = false;
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        int size2 = arrayList.size();
        int i3 = Integer.MAX_VALUE;
        boolean z = false;
        for (int i4 = 0; i4 < size2; i4++) {
            s67 s67Var = (s67) arrayList.get(i4);
            if (s67Var.D == 17) {
                TLRPC.MessageMedia messageMedia = s67Var.k.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                    TLRPC.Poll poll = ((TLRPC.TL_messageMediaPoll) messageMedia).poll;
                    if (!poll.closed && (i = poll.close_date) != 0) {
                        if (i <= currentTime) {
                            z = true;
                        } else {
                            i3 = Math.min(i3, i - currentTime);
                        }
                    }
                    int e1 = s67Var.e1();
                    s67 s67Var2 = (s67) sparseArray.get(e1);
                    if (s67Var2 != null) {
                        s67Var2.v0 = true;
                    } else {
                        sparseArray.put(e1, s67Var);
                    }
                }
            }
        }
        if (z) {
            this.D0 = 0L;
        } else if (i3 < 5) {
            this.D0 = Math.min(this.D0, System.currentTimeMillis() - ((5 - i3) * 1000));
        }
    }

    public final void i0(TLRPC.Chat chat, TLRPC.User user, TLRPC.Chat chat2, int i) {
        long j;
        TLRPC.InputPeer m1;
        if (user != null) {
            j = user.id;
        } else if (chat2 != null) {
            j = chat2.id;
        } else {
            j = 0;
        }
        long j2 = j;
        if (i == 0) {
            nh7 messagesStorage = getMessagesStorage();
            messagesStorage.a.c(new cg7(messagesStorage, -chat.id, j2, (byte) 3));
        }
        TLRPC.TL_channels_deleteParticipantHistory tL_channels_deleteParticipantHistory = new TLRPC.TL_channels_deleteParticipantHistory();
        tL_channels_deleteParticipantHistory.channel = j1(chat);
        if (user != null) {
            m1 = o1(user);
        } else {
            m1 = m1(chat2);
        }
        tL_channels_deleteParticipantHistory.participant = m1;
        getConnectionsManager().sendRequest(tL_channels_deleteParticipantHistory, new av0(this, chat, user, chat2, (byte) 11));
    }

    public final TLRPC.InputChannel i1(long j) {
        return j1(N0(Long.valueOf(j)));
    }

    public final void i2(arb arbVar, zqb zqbVar, boolean z) {
        TLRPC.TL_theme tL_theme;
        String str;
        boolean z2;
        boolean z3;
        if (zqbVar != null) {
            tL_theme = zqbVar.r;
            str = zqbVar.o;
        } else {
            tL_theme = arbVar.G;
            str = arbVar.e;
        }
        if (zqbVar == null && arbVar.h) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (zqbVar != null) {
            z3 = zqbVar.q;
        } else {
            z3 = arbVar.n;
        }
        TL_account.installTheme installtheme = new TL_account.installTheme();
        installtheme.dark = z;
        if (tL_theme != null) {
            installtheme.format = "android";
            TLRPC.TL_inputTheme tL_inputTheme = new TLRPC.TL_inputTheme();
            tL_inputTheme.id = tL_theme.id;
            tL_inputTheme.access_hash = tL_theme.access_hash;
            installtheme.theme = tL_inputTheme;
            installtheme.flags |= 2;
        }
        getConnectionsManager().sendRequest(installtheme, new dg2((byte) 0));
        if (!TextUtils.isEmpty(str)) {
            TL_account.installWallPaper installwallpaper = new TL_account.installWallPaper();
            TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
            tL_inputWallPaperSlug.slug = str;
            installwallpaper.wallpaper = tL_inputWallPaperSlug;
            TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
            installwallpaper.settings = tL_wallPaperSettings;
            tL_wallPaperSettings.blur = z2;
            tL_wallPaperSettings.motion = z3;
            getConnectionsManager().sendRequest(installwallpaper, new dg2((byte) 0));
        }
    }

    public final void i3(final long j, final long j2, final boolean z, final int i, final int i2, final int i3, boolean z2, final int i4, final int i5, final int i6, final int i7, final int i8, final long j3, final int i9, final int i10, final int i11, final int i12, final boolean z3, final int i13, boolean z4, final boolean z5, final boolean z6, svb svbVar, long j4) {
        int i14;
        svb svbVar2;
        TLRPC.TL_forumTopic f;
        if (f21.a) {
            StringBuilder o = um8.o(j, "load messages in chat ", " topic_id ");
            o.append(j3);
            o.append(" count ");
            o.append(i);
            o.append(" max_id ");
            o.append(i2);
            o.append(" cache ");
            o.append(z2);
            o.append(" mindate = ");
            i14 = i4;
            o.append(i14);
            o.append(" guid ");
            o.append(i5);
            o.append(" load_type ");
            o.append(i6);
            o.append(" last_message_id ");
            o.append(i7);
            o.append(" mode ");
            o.append(i8);
            o.append(" index ");
            o.append(i9);
            o.append(" firstUnread ");
            o.append(i10);
            o.append(" unread_count ");
            o.append(i11);
            o.append(" last_date ");
            o.append(i12);
            o.append(" queryFromServer ");
            o.append(z3);
            o.append(" isTopic ");
            o.append(z6);
            fd4.b(o.toString());
        } else {
            i14 = i4;
        }
        if (f21.a && svbVar == null && i8 == 0) {
            svbVar2 = new svb("MessageLoaderLogger dialogId=" + j + " index=" + i9 + " count=" + i);
        } else {
            svbVar2 = svbVar;
        }
        int i15 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
        if ((i15 == 0 || z6 || i8 == 8 || i8 == 3 || i8 == 5 || i8 == 9) && i8 != 2 && (z2 || fh3.B(j))) {
            nh7 messagesStorage = getMessagesStorage();
            messagesStorage.getClass();
            messagesStorage.a.c(new hg7(messagesStorage, svb.d(svbVar2, "MessagesStorage.getMessages: storageQueue.postRunnable"), svbVar2, j, j2, i, i2, i3, i14, i5, i6, i8, j3, i9, z5, z6));
            return;
        }
        svb svbVar3 = svbVar2;
        int i16 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        TLRPC.Chat N0 = i16 < 0 ? N0(Long.valueOf(-j)) : null;
        if (i8 == 9) {
            TL_ephemeral.TL_getWelcomeMessages tL_getWelcomeMessages = new TL_ephemeral.TL_getWelcomeMessages();
            tL_getWelcomeMessages.peer = k1(j);
            tL_getWelcomeMessages.hash = j4;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequestTyped(tL_getWelcomeMessages, new kfc() {
                @Override
                public final void a(Object obj, Object obj2) {
                    TL_ephemeral.WelcomeMessages welcomeMessages = (TL_ephemeral.WelcomeMessages) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    if (welcomeMessages != null && !(welcomeMessages instanceof TL_ephemeral.TL_welcomeMessagesNotModified)) {
                        TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                        ArrayList<TL_ephemeral.EphemeralMessage> arrayList = welcomeMessages.messages;
                        int size = arrayList.size();
                        int i17 = 0;
                        while (i17 < size) {
                            TL_ephemeral.EphemeralMessage ephemeralMessage = arrayList.get(i17);
                            i17++;
                            tL_messages_messages.messages.add(t54.b(ephemeralMessage));
                        }
                        ye7.this.V3(tL_messages_messages, tL_messages_messages.messages.size(), j, j2, i, i2, i3, false, i5, i10, i7, i11, i12, i6, false, i8, j3, i9, z3, i13, z5, z6, null);
                    }
                }
            }), i5);
        } else if (i8 == 5) {
            TLRPC.TL_messages_getQuickReplyMessages tL_messages_getQuickReplyMessages = new TLRPC.TL_messages_getQuickReplyMessages();
            tL_messages_getQuickReplyMessages.shortcut_id = (int) j3;
            tL_messages_getQuickReplyMessages.hash = j4;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_getQuickReplyMessages, new kb7(this, j, j2, i, i2, i3, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z5, z6)), i5);
        } else if (i15 == 0) {
            if (i8 == 2) {
                return;
            }
            if (i8 == 1) {
                TLRPC.TL_messages_getScheduledHistory tL_messages_getScheduledHistory = new TLRPC.TL_messages_getScheduledHistory();
                tL_messages_getScheduledHistory.peer = k1(j);
                tL_messages_getScheduledHistory.hash = j4;
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_getScheduledHistory, new kb7(this, i2, i3, j, j2, i, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z5, z6)), i5);
                return;
            }
            boolean z7 = this.D4.contains(Integer.valueOf(i5)) && this.R.f(j) == null;
            if (!de2.p0(N0) && z4 && !z7 && ((i6 == 3 || i6 == 2) && i7 == 0)) {
                final TLRPC.TL_messages_getPeerDialogs tL_messages_getPeerDialogs = new TLRPC.TL_messages_getPeerDialogs();
                TLRPC.InputPeer k1 = k1(j);
                TLRPC.TL_inputDialogPeer tL_inputDialogPeer = new TLRPC.TL_inputDialogPeer();
                tL_inputDialogPeer.peer = k1;
                tL_messages_getPeerDialogs.peers.add(tL_inputDialogPeer);
                getConnectionsManager().sendRequest(tL_messages_getPeerDialogs, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        ye7 ye7Var = ye7.this;
                        int i17 = i5;
                        if (tLObject != null) {
                            TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                            if (!tL_messages_peerDialogs.dialogs.isEmpty()) {
                                TLRPC.Dialog dialog = tL_messages_peerDialogs.dialogs.get(0);
                                if (dialog.top_message != 0) {
                                    TLRPC.TL_messages_dialogs tL_messages_dialogs = new TLRPC.TL_messages_dialogs();
                                    tL_messages_dialogs.chats = tL_messages_peerDialogs.chats;
                                    tL_messages_dialogs.users = tL_messages_peerDialogs.users;
                                    tL_messages_dialogs.dialogs = tL_messages_peerDialogs.dialogs;
                                    tL_messages_dialogs.messages = tL_messages_peerDialogs.messages;
                                    ye7Var.getMessagesStorage().e1(tL_messages_dialogs, 2);
                                }
                                ye7Var.i3(j, j2, z, i, i2, i3, false, i4, i17, i6, dialog.top_message, 0, j3, i9, i10, dialog.unread_count, i12, z3, dialog.unread_mentions_count, false, z5, z6, null, 0L);
                                return;
                            }
                            return;
                        }
                        hm.c3(new v56(ye7Var, i17, tL_messages_getPeerDialogs, tL_error, (byte) 8));
                    }
                });
                return;
            }
            TLRPC.TL_messages_getHistory tL_messages_getHistory = new TLRPC.TL_messages_getHistory();
            tL_messages_getHistory.peer = k1(j);
            if (i6 == 4) {
                tL_messages_getHistory.add_offset = (-i) + 5;
            } else if (i6 == 3) {
                tL_messages_getHistory.add_offset = (-i) / 2;
            } else if (i6 == 1) {
                tL_messages_getHistory.add_offset = (-i) - 1;
            } else if (i6 == 2 && i2 != 0) {
                tL_messages_getHistory.add_offset = (-i) + 6;
            } else if (i16 < 0 && i2 != 0 && de2.T(N0)) {
                tL_messages_getHistory.add_offset = -1;
                tL_messages_getHistory.limit++;
            }
            tL_messages_getHistory.limit = i;
            tL_messages_getHistory.offset_id = i2;
            tL_messages_getHistory.offset_date = i3;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_getHistory, new lb7(this, j, i, i2, i3, j2, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z5, z6, tL_messages_getHistory, (byte) 2)), i5);
        } else if (i8 == 3 || de2.p0(N0)) {
            TLRPC.TL_messages_getSavedHistory tL_messages_getSavedHistory = new TLRPC.TL_messages_getSavedHistory();
            tL_messages_getSavedHistory.peer = k1(j3);
            if (de2.p0(N0)) {
                tL_messages_getSavedHistory.parent_peer = k1(j);
            }
            if (i6 == 4) {
                tL_messages_getSavedHistory.add_offset = (-i) + 5;
            } else if (i6 == 3) {
                tL_messages_getSavedHistory.add_offset = (-i) / 2;
            } else if (i6 == 1) {
                tL_messages_getSavedHistory.add_offset = (-i) - 1;
            } else if (i6 == 2 && i2 != 0) {
                tL_messages_getSavedHistory.add_offset = (-i) + 6;
            } else if (i16 < 0 && i2 != 0 && de2.T(N0)) {
                tL_messages_getSavedHistory.add_offset = -1;
                tL_messages_getSavedHistory.limit++;
            }
            tL_messages_getSavedHistory.limit = i;
            tL_messages_getSavedHistory.offset_id = i2;
            tL_messages_getSavedHistory.offset_date = i3;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_getSavedHistory, new lb7(this, j, i, i2, i3, j2, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z5, z6, tL_messages_getSavedHistory, (byte) 0)), i5);
        } else if (z4 && z6 && i6 == 2 && i7 == 0 && (f = this.h4.f(-j, j3)) != null) {
            i3(j, j2, z, i, i2, i3, false, i4, i5, i6, f.top_message, i8, j3, i9, i10, f.unread_count, i12, z3, f.unread_mentions_count, false, z5, z6, svbVar3, 0L);
        } else if (i8 == 0) {
            TLRPC.TL_messages_getReplies tL_messages_getReplies = new TLRPC.TL_messages_getReplies();
            tL_messages_getReplies.peer = k1(j);
            tL_messages_getReplies.msg_id = (int) j3;
            tL_messages_getReplies.offset_date = i3;
            if (i6 == 4) {
                tL_messages_getReplies.add_offset = (-i) + 5;
            } else if (i6 == 3) {
                tL_messages_getReplies.add_offset = (-i) / 2;
            } else if (i6 == 1) {
                tL_messages_getReplies.add_offset = (-i) - 1;
            } else if (i6 == 2 && i2 != 0) {
                tL_messages_getReplies.add_offset = (-i) + 10;
            } else if (i16 < 0 && i2 != 0 && de2.T(N0)) {
                tL_messages_getReplies.add_offset = -1;
                tL_messages_getReplies.limit++;
            }
            tL_messages_getReplies.limit = i;
            tL_messages_getReplies.offset_id = i2;
            tL_messages_getReplies.hash = j4;
            System.currentTimeMillis();
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_getReplies, new lb7(this, i, i2, i3, i10, i6, j, j2, i5, i7, i11, i12, i8, j3, i9, z3, i13, z5, z6, tL_messages_getReplies)), i5);
        }
    }

    public final void i4(long j, be2 be2Var) {
        this.d1.k(be2Var.b.id, be2Var);
        this.e1.k(j, be2Var);
        TLRPC.ChatFull O0 = O0(j);
        if (O0 != null) {
            O0.call = be2Var.h(be2Var.a);
        }
        getNotificationCenter().k(op7.v2, Long.valueOf(j), Long.valueOf(be2Var.b.id), Boolean.FALSE);
        f3(0, j, true);
    }

    public final void i5(defpackage.zj6 r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye7.i5(zj6):void");
    }

    public final void j(final long j, final TLRPC.User user, int i, String str, final e eVar, final boolean z, final Runnable runnable, final ke7 ke7Var, final rfc rfcVar, boolean z2) {
        boolean z3;
        final boolean z4;
        TLRPC.TL_messages_addChatUser tL_messages_addChatUser;
        if (user == null) {
            if (ke7Var != null) {
                ke7Var.b(null);
            }
            if (rfcVar != null) {
                rfcVar.a(null);
                return;
            }
            return;
        }
        final TLRPC.Chat N0 = N0(Long.valueOf(j));
        final boolean T = de2.T(N0);
        if (T && N0.megagroup) {
            z3 = true;
        } else {
            z3 = false;
        }
        final boolean z5 = z3;
        final TLRPC.InputUser r1 = r1(user);
        if (str != null && (!T || z5)) {
            TLRPC.TL_messages_startBot tL_messages_startBot = new TLRPC.TL_messages_startBot();
            tL_messages_startBot.bot = r1;
            if (T) {
                tL_messages_startBot.peer = k1(-j);
            } else {
                TLRPC.TL_inputPeerChat tL_inputPeerChat = new TLRPC.TL_inputPeerChat();
                tL_messages_startBot.peer = tL_inputPeerChat;
                tL_inputPeerChat.chat_id = j;
            }
            tL_messages_startBot.start_param = str;
            tL_messages_startBot.random_id = Utilities.b.nextLong();
            z4 = z2;
            tL_messages_addChatUser = tL_messages_startBot;
        } else if (T) {
            if (r1 instanceof TLRPC.TL_inputUserSelf) {
                Long valueOf = Long.valueOf(j);
                ArrayList arrayList = this.n;
                if (arrayList.contains(valueOf)) {
                    if (ke7Var != null) {
                        ke7Var.b(null);
                        return;
                    }
                    return;
                }
                TLRPC.TL_channels_joinChannel tL_channels_joinChannel = new TLRPC.TL_channels_joinChannel();
                tL_channels_joinChannel.channel = i1(j);
                z4 = z2;
                tL_channels_joinChannel.for_news = z4;
                arrayList.add(Long.valueOf(j));
                tL_messages_addChatUser = tL_channels_joinChannel;
            } else {
                z4 = z2;
                TLRPC.TL_channels_inviteToChannel tL_channels_inviteToChannel = new TLRPC.TL_channels_inviteToChannel();
                tL_channels_inviteToChannel.channel = i1(j);
                tL_channels_inviteToChannel.users.add(r1);
                tL_messages_addChatUser = tL_channels_inviteToChannel;
            }
        } else {
            z4 = z2;
            TLRPC.TL_messages_addChatUser tL_messages_addChatUser2 = new TLRPC.TL_messages_addChatUser();
            tL_messages_addChatUser2.chat_id = j;
            tL_messages_addChatUser2.fwd_limit = i;
            tL_messages_addChatUser2.user_id = r1;
            tL_messages_addChatUser = tL_messages_addChatUser2;
        }
        final TLRPC.TL_messages_addChatUser tL_messages_addChatUser3 = tL_messages_addChatUser;
        getConnectionsManager().sendRequest(tL_messages_addChatUser3, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                TLRPC.Updates updates;
                boolean z6;
                TLRPC.User user2;
                ye7 ye7Var;
                e eVar2;
                ye7 ye7Var2 = ye7.this;
                boolean z7 = T;
                TLRPC.InputUser inputUser = r1;
                long j2 = j;
                if (z7 && (inputUser instanceof TLRPC.TL_inputUserSelf)) {
                    hm.c3(new w97(ye7Var2, j2, (byte) 10));
                }
                rfc rfcVar2 = rfcVar;
                Runnable runnable2 = runnable;
                TLRPC.User user3 = user;
                if (tL_error != null) {
                    if ("JOIN_GUARD_TIMEOUT".equals(tL_error.text)) {
                        hm.c3(new sa7(rfcVar2, runnable2, (byte) 7));
                        return;
                    } else if ("PRIVACY_PREMIUM_REQUIRED".equals(tL_error.text)) {
                        TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = new TLRPC.TL_messages_invitedUsers();
                        tL_messages_invitedUsers.updates = new TLRPC.TL_updates();
                        TLRPC.TL_missingInvitee tL_missingInvitee = new TLRPC.TL_missingInvitee();
                        tL_missingInvitee.user_id = user3.id;
                        tL_missingInvitee.premium_would_allow_invite = true;
                        tL_missingInvitee.premium_required_for_pm = true;
                        tL_messages_invitedUsers.missing_invitees.add(tL_missingInvitee);
                        hm.c3(new gc7(ye7Var2, rfcVar2, tL_messages_invitedUsers, j2, (byte) 0));
                        return;
                    } else {
                        hm.c3(new jo0(rfcVar2, (byte) 10));
                        if ("USER_ALREADY_PARTICIPANT".equals(tL_error.text) && z) {
                            if (runnable2 != null) {
                                hm.c3(runnable2);
                                return;
                            }
                            return;
                        }
                        ke7 ke7Var2 = ke7Var;
                        e eVar3 = eVar;
                        TLObject tLObject2 = tL_messages_addChatUser3;
                        boolean z8 = z5;
                        if (ke7Var2 != null) {
                            ct6 ct6Var = new ct6(ye7Var2, ke7Var2, tL_error, eVar3, tLObject2, z7, z8);
                            ye7Var = ye7Var2;
                            eVar2 = eVar3;
                            hm.c3(ct6Var);
                        } else {
                            ye7Var = ye7Var2;
                            eVar2 = eVar3;
                        }
                        hm.c3(new hc7(ye7Var, ke7Var2, tL_error, eVar2, tLObject2, z7, z8, inputUser, (byte) 0));
                        return;
                    }
                }
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers2 = null;
                if (tLObject instanceof TLRPC.TL_chatInviteJoinResultOk) {
                    updates = ((TLRPC.TL_chatInviteJoinResultOk) tLObject).updates;
                } else if (tLObject instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                    hm.c3(new ag2(ye7Var2, (TLRPC.TL_chatInviteJoinResultWebView) tLObject, j2, (byte) 3));
                    return;
                } else if (tLObject instanceof TLRPC.TL_messages_invitedUsers) {
                    tL_messages_invitedUsers2 = (TLRPC.TL_messages_invitedUsers) tLObject;
                    updates = tL_messages_invitedUsers2.updates;
                } else if (tLObject instanceof TLRPC.Updates) {
                    updates = (TLRPC.Updates) tLObject;
                } else {
                    fd4.d("unexpected " + tLObject + " in addUserToChat");
                    hm.c3(new jo0(rfcVar2, (byte) 11));
                    return;
                }
                int i2 = 0;
                while (true) {
                    if (i2 < updates.updates.size()) {
                        TLRPC.Update update = updates.updates.get(i2);
                        if ((update instanceof TL_update.TL_updateNewChannelMessage) && (((TL_update.TL_updateNewChannelMessage) update).message.action instanceof TLRPC.TL_messageActionChatAddUser)) {
                            z6 = true;
                            break;
                        }
                        i2++;
                    } else {
                        z6 = false;
                        break;
                    }
                }
                ye7Var2.Z3(updates, false);
                if (tL_messages_invitedUsers2 != null && !tL_messages_invitedUsers2.missing_invitees.isEmpty()) {
                    hm.c3(new ic7(ye7Var2, updates, rfcVar2, tL_messages_invitedUsers2, j2, (byte) 0));
                    return;
                }
                TLRPC.Updates updates2 = updates;
                if (z7) {
                    if (!z4 && !z6 && (inputUser instanceof TLRPC.TL_inputUserSelf)) {
                        ye7Var2.B0(j2, true);
                    }
                    hm.d3(new w97(ye7Var2, j2, (byte) 13), 1000L);
                }
                if (z7 && (inputUser instanceof TLRPC.TL_inputUserSelf)) {
                    hm.c3(new w97(ye7Var2, j2, (byte) 11));
                    user2 = user3;
                    ye7Var2.getMessagesStorage().T1(-j2, j2, new ArrayList(), null);
                } else {
                    user2 = user3;
                }
                if (runnable2 != null) {
                    hm.c3(new aj6(ye7Var2, updates2, runnable2, (byte) 25));
                }
                if (rfcVar2 != null) {
                    hm.c3(new jo0(rfcVar2, (byte) 9));
                }
                if (nec.D(user2) && !de2.V(N0) && z6) {
                    hm.c3(new w97(ye7Var2, j2, (byte) 12));
                }
            }
        });
    }

    public final void j0(TLRPC.TL_inputPhoto tL_inputPhoto) {
        TLRPC.Photo photo;
        long e = getUserConfig().e();
        if (tL_inputPhoto == null) {
            he7 V0 = V0(e);
            ArrayList arrayList = V0.b;
            if (arrayList.size() > 0 && (photo = (TLRPC.Photo) arrayList.get(0)) != null) {
                V0.e(photo.id);
            }
            TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
            tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
            TLRPC.User Y1 = Y1(Long.valueOf(getUserConfig().e()));
            if (Y1 == null) {
                Y1 = getUserConfig().f();
            }
            if (Y1 == null) {
                return;
            }
            if (Y1.photo != null) {
                nh7 messagesStorage = getMessagesStorage();
                messagesStorage.a.c(new cg7(messagesStorage, Y1.id, Y1.photo.photo_id, (byte) 0));
            }
            getNotificationCenter().k(op7.j0, new Object[0]);
            getNotificationCenter().k(2, Integer.valueOf(t5));
            getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new h97(this, e, (byte) 6));
            return;
        }
        TLRPC.TL_photos_deletePhotos tL_photos_deletePhotos = new TLRPC.TL_photos_deletePhotos();
        tL_photos_deletePhotos.id.add(tL_inputPhoto);
        V0(e).e(tL_inputPhoto.id);
        getConnectionsManager().sendRequest(tL_photos_deletePhotos, null);
    }

    public final void j2(int i) {
        this.d0.remove(i);
        getNotificationCenter().k(op7.C5, Integer.valueOf(i));
    }

    public final void j3(TLRPC.User user, TLRPC.Chat chat, boolean z) {
        long j;
        if (user == null) {
            if (chat != null) {
                j = -chat.id;
            } else {
                return;
            }
        } else {
            j = user.id;
        }
        zj6 zj6Var = this.k0;
        if (zj6Var.h(j) < 0) {
            if (f21.a) {
                fd4.b("request spam button for " + j);
            }
            int i = this.X3.getInt("dialog_bar_vis3" + j, 0);
            if (!z && (i == 1 || i == 3)) {
                if (f21.a) {
                    fd4.b("dialog bar already hidden for " + j);
                    return;
                }
                return;
            }
            zj6Var.k(j, Boolean.TRUE);
            TLRPC.TL_messages_getPeerSettings tL_messages_getPeerSettings = new TLRPC.TL_messages_getPeerSettings();
            if (user != null) {
                tL_messages_getPeerSettings.peer = k1(user.id);
            } else {
                tL_messages_getPeerSettings.peer = k1(-chat.id);
            }
            getConnectionsManager().sendRequest(tL_messages_getPeerSettings, new h97(this, j, (byte) 17));
        }
    }

    public final boolean j4(org.telegram.tgnet.TLRPC.User r9, boolean r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye7.j4(org.telegram.tgnet.TLRPC$User, boolean, boolean):boolean");
    }

    public final boolean j5() {
        return !this.m4.W2.f;
    }

    public final void k(long j, TLRPC.User user, String str, e eVar, boolean z, Runnable runnable, ke7 ke7Var) {
        j(j, user, 0, str, eVar, z, runnable, ke7Var, null, false);
    }

    public final TLRPC.InputPeer k1(long j) {
        if (j == getUserConfig().e()) {
            return new TLRPC.TL_inputPeerSelf();
        }
        if (j < 0) {
            long j2 = -j;
            TLRPC.Chat N0 = N0(Long.valueOf(j2));
            if (de2.T(N0)) {
                if (N0 != null && N0.access_hash == 0) {
                    long j3 = N0.fromMessageDialogId;
                    if (j3 != 0 && j3 != j && N0.fromMessageId != 0) {
                        TLRPC.TL_inputPeerChannelFromMessage tL_inputPeerChannelFromMessage = new TLRPC.TL_inputPeerChannelFromMessage();
                        tL_inputPeerChannelFromMessage.channel_id = j2;
                        tL_inputPeerChannelFromMessage.peer = k1(N0.fromMessageDialogId);
                        tL_inputPeerChannelFromMessage.msg_id = N0.fromMessageId;
                        return tL_inputPeerChannelFromMessage;
                    }
                }
                TLRPC.TL_inputPeerChannel tL_inputPeerChannel = new TLRPC.TL_inputPeerChannel();
                tL_inputPeerChannel.channel_id = j2;
                tL_inputPeerChannel.access_hash = N0.access_hash;
                return tL_inputPeerChannel;
            }
            TLRPC.TL_inputPeerChat tL_inputPeerChat = new TLRPC.TL_inputPeerChat();
            tL_inputPeerChat.chat_id = j2;
            return tL_inputPeerChat;
        }
        TLRPC.User Y1 = Y1(Long.valueOf(j));
        if (Y1 != null && Y1.access_hash == 0) {
            long j4 = Y1.fromMessageDialogId;
            if (j4 != 0 && j4 != j && Y1.fromMessageId != 0) {
                TLRPC.TL_inputPeerUserFromMessage tL_inputPeerUserFromMessage = new TLRPC.TL_inputPeerUserFromMessage();
                tL_inputPeerUserFromMessage.user_id = j;
                tL_inputPeerUserFromMessage.peer = k1(Y1.fromMessageDialogId);
                tL_inputPeerUserFromMessage.msg_id = Y1.fromMessageId;
                return tL_inputPeerUserFromMessage;
            }
        }
        TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
        tL_inputPeerUser.user_id = j;
        if (Y1 != null) {
            tL_inputPeerUser.access_hash = Y1.access_hash;
        }
        return tL_inputPeerUser;
    }

    public final void k2() {
        this.d5 = null;
        this.c5 = 0L;
    }

    public final void k3(int i) {
        SparseIntArray sparseIntArray = this.h2;
        if (sparseIntArray.indexOfKey(i) < 0) {
            SharedPreferences j = getUserConfig().j();
            if (!j.getBoolean("2pinnedDialogsLoaded" + i, false)) {
                sparseIntArray.put(i, 1);
                TLRPC.TL_messages_getPinnedDialogs tL_messages_getPinnedDialogs = new TLRPC.TL_messages_getPinnedDialogs();
                tL_messages_getPinnedDialogs.folder_id = i;
                getConnectionsManager().sendRequest(tL_messages_getPinnedDialogs, new ea7(this, i, (byte) 0));
            }
        }
    }

    public final void k4(ArrayList arrayList, boolean z) {
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            boolean z2 = false;
            for (int i = 0; i < size; i++) {
                if (j4((TLRPC.User) arrayList.get(i), z, false)) {
                    z2 = true;
                }
            }
            if (z2) {
                hm.c3(new tc7(this, (byte) 12));
            }
        }
    }

    public final void k5(TLRPC.Chat chat, int i, boolean z, tn1 tn1Var) {
        if (chat == null) {
            return;
        }
        Utilities.d.c(new nl3(this, chat, z, i, tn1Var));
    }

    public final void l(TLRPC.Chat chat, e eVar, ArrayList arrayList, int i, uu2 uu2Var, uu2 uu2Var2, bd8 bd8Var) {
        int size = arrayList.size();
        int[] iArr = {0};
        TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = new TLRPC.TL_messages_invitedUsers();
        tL_messages_invitedUsers.updates = new TLRPC.TL_updates();
        TLRPC.Chat chat2 = chat;
        long j = chat2.id;
        for (int i2 = 0; i2 < size; i2++) {
            TLRPC.User user = (TLRPC.User) arrayList.get(i2);
            j(j, user, i, null, eVar, false, new sa7(uu2Var, user, (byte) 11), new qo6(uu2Var2, user, (byte) 9), new fb7(this, tL_messages_invitedUsers, iArr, size, chat2, bd8Var), false);
            j4(user, false, false);
            chat2 = chat;
        }
    }

    public final boolean l0() {
        int i = 0;
        while (true) {
            ee7[] ee7VarArr = this.N;
            if (i < ee7VarArr.length) {
                if (v0(ee7VarArr[i])) {
                    return true;
                }
                i++;
            } else {
                return m2();
            }
        }
    }

    public final void l2(int i, long j) {
        if (this.h1.contains(Long.valueOf(j))) {
            return;
        }
        LongSparseLongArray longSparseLongArray = this.i1;
        int indexOfKey = longSparseLongArray.indexOfKey(j);
        if (indexOfKey >= 0) {
            longSparseLongArray.removeAt(indexOfKey);
        }
        g3(Y1(Long.valueOf(j)), i, true, null);
    }

    public final void l3(boolean z, i71 i71Var) {
        if (i71Var != null) {
            this.x4 = i71Var;
        }
        if (getUserConfig().o()) {
            if (!z) {
                if (getUserConfig().Q) {
                    return;
                }
            } else {
                getUserConfig().Q = false;
                getUserConfig().u(false);
            }
            getConnectionsManager().sendRequest(new TLRPC.TL_messages_getDialogFilters(), new k97(this, (byte) 17));
        }
    }

    public final void l4(int i, String str) {
        if (!TextUtils.isEmpty(str) && !this.c2 && getUserConfig().e() != 0) {
            if (!getUserConfig().d || !str.equals(rha.f)) {
                this.c2 = true;
                this.d2 = SystemClock.elapsedRealtime();
                if (rha.k == null) {
                    rha.k = new byte[256];
                    Utilities.b.nextBytes(rha.k);
                    rha.x();
                }
                TL_account.registerDevice registerdevice = new TL_account.registerDevice();
                registerdevice.token_type = i;
                registerdevice.token = str;
                registerdevice.no_muted = false;
                registerdevice.secret = rha.k;
                for (int i2 = 0; i2 < 4; i2++) {
                    aec h = aec.h(i2);
                    if (i2 != this.currentAccount && h.o()) {
                        long e = h.e();
                        registerdevice.other_uids.add(Long.valueOf(e));
                        if (f21.a) {
                            b10.q(this.currentAccount, um8.o(e, "add other uid = ", " for account "));
                        }
                    }
                }
                getConnectionsManager().sendRequest(registerdevice, new ld7(this, i, str, (byte) 0));
            }
        }
    }

    public final boolean l5() {
        String str = this.S3;
        int hashCode = str.hashCode();
        if (hashCode != -1609594047) {
            if (hashCode != -318452137) {
                if (hashCode == 270940796) {
                    str.equals("disabled");
                    return false;
                }
                return false;
            } else if (str.equals("premium")) {
                return getUserConfig().p();
            } else {
                return false;
            }
        } else if (str.equals("enabled")) {
            return true;
        } else {
            return false;
        }
    }

    public final void m(String str, boolean z) {
        TL_account.toggleWebBrowserSettingsException togglewebbrowsersettingsexception = new TL_account.toggleWebBrowserSettingsException();
        togglewebbrowsersettingsexception.flags |= 1;
        togglewebbrowsersettingsexception.open_external_browser = z;
        togglewebbrowsersettingsexception.url = str;
        getConnectionsManager().sendRequestTyped(togglewebbrowsersettingsexception, new ia7(this, (byte) 3));
    }

    public final void m0(int i, long j, SparseArray sparseArray) {
        Utilities.d.c(new ba7(this, i, (byte) 1));
        if (sparseArray != null) {
            hm.c3(new as6(this, j, sparseArray, (byte) 3));
        }
    }

    public final boolean m2() {
        if (this.G0.size() <= 1 || !this.p4.contains(0)) {
            return false;
        }
        return true;
    }

    public final void m3() {
        if (this.K0) {
            return;
        }
        this.K0 = true;
        getConnectionsManager().sendRequest(new TLRPC.TL_messages_getSuggestedDialogFilters(), new k97(this, (byte) 26));
    }

    public final void m4(long j) {
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.q4;
        Integer num = (Integer) hashMap.get(valueOf);
        if (num != null) {
            if (num.intValue() > 1) {
                hashMap.put(Long.valueOf(j), Integer.valueOf(num.intValue() - 1));
                return;
            }
            hashMap.remove(Long.valueOf(j));
            if (!t2((TLRPC.Dialog) this.R.f(j)) && l0()) {
                i5(null);
                getNotificationCenter().k(op7.P2, Long.valueOf(j));
            }
        }
    }

    public final boolean m5() {
        String str = this.m4.U1.f;
        int hashCode = str.hashCode();
        if (hashCode != -1609594047) {
            if (hashCode != -318452137) {
                if (hashCode == 270940796) {
                    str.equals("disabled");
                    return false;
                }
                return false;
            } else if (str.equals("premium")) {
                return getUserConfig().p();
            } else {
                return false;
            }
        } else if (str.equals("enabled")) {
            return true;
        } else {
            return false;
        }
    }

    public final void n(ArrayList arrayList) {
        SharedPreferences.Editor edit = t1(this.currentAccount).X3.edit();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i);
            if (dialog.peer != null && (dialog.notify_settings instanceof TLRPC.TL_peerNotifySettings)) {
                cs7 cs7Var = getNotificationsController().h0;
                cs7Var.getClass();
                long B1 = s67.B1(dialog.peer);
                if ((dialog.notify_settings.flags & 2) != 0) {
                    edit.putBoolean(ow6.n(B1, "silent_"), dialog.notify_settings.silent);
                } else {
                    edit.remove("silent_" + B1);
                }
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(cs7Var.a);
                TLRPC.PeerNotifySettings peerNotifySettings = dialog.notify_settings;
                if ((peerNotifySettings.flags & 4) != 0) {
                    if (peerNotifySettings.mute_until > connectionsManager.getCurrentTime()) {
                        if (dialog.notify_settings.mute_until > connectionsManager.getCurrentTime() + 31536000) {
                            edit.putInt("notify2_" + B1, 2);
                            dialog.notify_settings.mute_until = Integer.MAX_VALUE;
                        } else {
                            edit.putInt("notify2_" + B1, 3);
                            edit.putInt(ow6.n(B1, "notifyuntil_"), dialog.notify_settings.mute_until);
                        }
                    } else {
                        edit.putInt("notify2_" + B1, 0);
                    }
                } else {
                    edit.remove("notify2_" + B1);
                }
            }
        }
        edit.apply();
    }

    public final void n0(boolean z) {
        TLRPC.UserFull Z1 = Z1(getUserConfig().e());
        if (Z1 != null) {
            Z1.sponsored_enabled = false;
            getMessagesStorage().l2(Z1, false);
            if (z) {
                TL_account.toggleSponsoredMessages togglesponsoredmessages = new TL_account.toggleSponsoredMessages();
                togglesponsoredmessages.enabled = false;
                getConnectionsManager().sendRequest(togglesponsoredmessages, null);
            }
        }
    }

    public final TLRPC.InputPeer n1(TLRPC.Peer peer) {
        if (peer instanceof TLRPC.TL_peerChat) {
            TLRPC.TL_inputPeerChat tL_inputPeerChat = new TLRPC.TL_inputPeerChat();
            tL_inputPeerChat.chat_id = peer.chat_id;
            return tL_inputPeerChat;
        } else if (peer instanceof TLRPC.TL_peerChannel) {
            TLRPC.Chat N0 = N0(Long.valueOf(peer.channel_id));
            if (N0 != null && N0.access_hash == 0) {
                long j = N0.fromMessageDialogId;
                if (j != 0 && j != peer.channel_id && N0.fromMessageId != 0) {
                    TLRPC.TL_inputPeerChannelFromMessage tL_inputPeerChannelFromMessage = new TLRPC.TL_inputPeerChannelFromMessage();
                    tL_inputPeerChannelFromMessage.channel_id = peer.channel_id;
                    tL_inputPeerChannelFromMessage.peer = k1(N0.fromMessageDialogId);
                    tL_inputPeerChannelFromMessage.msg_id = N0.fromMessageId;
                    return tL_inputPeerChannelFromMessage;
                }
            }
            TLRPC.TL_inputPeerChannel tL_inputPeerChannel = new TLRPC.TL_inputPeerChannel();
            tL_inputPeerChannel.channel_id = peer.channel_id;
            if (N0 != null) {
                tL_inputPeerChannel.access_hash = N0.access_hash;
            }
            return tL_inputPeerChannel;
        } else {
            TLRPC.User Y1 = Y1(Long.valueOf(peer.user_id));
            if (Y1 != null && Y1.access_hash == 0 && Y1.fromMessageDialogId != 0 && Y1.fromMessageId != 0) {
                TLRPC.TL_inputPeerUserFromMessage tL_inputPeerUserFromMessage = new TLRPC.TL_inputPeerUserFromMessage();
                tL_inputPeerUserFromMessage.user_id = peer.user_id;
                tL_inputPeerUserFromMessage.peer = k1(Y1.fromMessageDialogId);
                tL_inputPeerUserFromMessage.msg_id = Y1.fromMessageId;
                return tL_inputPeerUserFromMessage;
            }
            TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
            tL_inputPeerUser.user_id = peer.user_id;
            if (Y1 != null) {
                tL_inputPeerUser.access_hash = Y1.access_hash;
            }
            return tL_inputPeerUser;
        }
    }

    public final boolean n2(TLRPC.Chat chat) {
        TLRPC.Chat N0;
        if (chat == null) {
            return false;
        }
        TLRPC.InputChannel inputChannel = chat.migrated_to;
        if (inputChannel != null && (N0 = N0(Long.valueOf(inputChannel.channel_id))) != null) {
            return N0.noforwards;
        }
        return chat.noforwards;
    }

    public final void n3(long j, TLRPC.Chat chat) {
        TLRPC.InputPeer tL_inputPeerChannel;
        NativeByteBuffer nativeByteBuffer;
        Exception exc;
        if (chat instanceof TLRPC.TL_channel) {
            long j2 = chat.id;
            zj6 zj6Var = this.S0;
            if (zj6Var.h(j2) < 0) {
                int i = (chat.access_hash > 0L ? 1 : (chat.access_hash == 0L ? 0 : -1));
                if (i == 0 && chat.fromMessageDialogId != 0 && chat.fromMessageId != 0) {
                    tL_inputPeerChannel = new TLRPC.TL_inputPeerChannelFromMessage();
                    tL_inputPeerChannel.channel_id = chat.id;
                    tL_inputPeerChannel.peer = k1(chat.fromMessageDialogId);
                    tL_inputPeerChannel.msg_id = chat.fromMessageId;
                } else if (i == 0) {
                    if (j != 0) {
                        getMessagesStorage().r1(j);
                        return;
                    }
                    return;
                } else {
                    tL_inputPeerChannel = new TLRPC.TL_inputPeerChannel();
                    tL_inputPeerChannel.channel_id = chat.id;
                    tL_inputPeerChannel.access_hash = chat.access_hash;
                }
                zj6Var.k(chat.id, Boolean.TRUE);
                TLRPC.TL_messages_getPeerDialogs tL_messages_getPeerDialogs = new TLRPC.TL_messages_getPeerDialogs();
                TLRPC.TL_inputDialogPeer tL_inputDialogPeer = new TLRPC.TL_inputDialogPeer();
                tL_inputDialogPeer.peer = tL_inputPeerChannel;
                tL_messages_getPeerDialogs.peers.add(tL_inputDialogPeer);
                if (j == 0) {
                    try {
                        nativeByteBuffer = new NativeByteBuffer(chat.getObjectSize() + 4);
                    } catch (Exception e) {
                        nativeByteBuffer = null;
                        exc = e;
                    }
                    try {
                        nativeByteBuffer.writeInt32(0);
                        chat.serializeToStream(nativeByteBuffer);
                    } catch (Exception e2) {
                        exc = e2;
                        fd4.g(exc, true);
                        j = getMessagesStorage().A(nativeByteBuffer);
                        getConnectionsManager().sendRequest(tL_messages_getPeerDialogs, new ta7(this, j, chat, (byte) 13));
                    }
                    j = getMessagesStorage().A(nativeByteBuffer);
                }
                getConnectionsManager().sendRequest(tL_messages_getPeerDialogs, new ta7(this, j, chat, (byte) 13));
            }
        }
    }

    public final void n4(ArrayList arrayList, long j) {
        if (j != 0 || (arrayList != null && !arrayList.isEmpty())) {
            TLRPC.TL_messages_getPeerDialogs tL_messages_getPeerDialogs = new TLRPC.TL_messages_getPeerDialogs();
            zj6 zj6Var = this.A4;
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.InputPeer k1 = k1(((TLRPC.Dialog) arrayList.get(i)).id);
                    if (!(k1 instanceof TLRPC.TL_inputPeerChannel) || k1.access_hash != 0) {
                        TLRPC.TL_inputDialogPeer tL_inputDialogPeer = new TLRPC.TL_inputDialogPeer();
                        tL_inputDialogPeer.peer = k1;
                        long m = fh3.m(k1);
                        Long l = (Long) zj6Var.f(m);
                        if (l == null || System.currentTimeMillis() - l.longValue() > 240000) {
                            tL_messages_getPeerDialogs.peers.add(tL_inputDialogPeer);
                            zj6Var.k(m, Long.valueOf(System.currentTimeMillis()));
                        }
                    }
                }
            } else {
                TLRPC.InputPeer k12 = k1(j);
                if (!(k12 instanceof TLRPC.TL_inputPeerChannel) || k12.access_hash != 0) {
                    TLRPC.TL_inputDialogPeer tL_inputDialogPeer2 = new TLRPC.TL_inputDialogPeer();
                    tL_inputDialogPeer2.peer = k12;
                    long m2 = fh3.m(k12);
                    Long l2 = (Long) zj6Var.f(m2);
                    if (l2 == null || System.currentTimeMillis() - l2.longValue() > 240000) {
                        tL_messages_getPeerDialogs.peers.add(tL_inputDialogPeer2);
                        zj6Var.k(m2, Long.valueOf(System.currentTimeMillis()));
                    }
                } else {
                    return;
                }
            }
            if (tL_messages_getPeerDialogs.peers.isEmpty()) {
                return;
            }
            getConnectionsManager().sendRequest(tL_messages_getPeerDialogs, new k97(this, (byte) 24));
        }
    }

    public final boolean n5(TLRPC.User user) {
        if (user == null || user.id != this.m4.k3.f()) {
            String str = this.m4.U1.f;
            int hashCode = str.hashCode();
            if (hashCode != -1609594047) {
                if (hashCode != -318452137) {
                    if (hashCode == 270940796) {
                        str.equals("disabled");
                        return false;
                    }
                } else if (str.equals("premium") && user != null && user.premium) {
                    return true;
                }
            } else if (str.equals("enabled")) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void o(ArrayList arrayList) {
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            SharedPreferences.Editor editor = null;
            ArrayList arrayList2 = null;
            for (int i = 0; i < size; i++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i);
                if (dialog instanceof TLRPC.TL_dialog) {
                    TLRPC.Peer peer = dialog.peer;
                    if (peer instanceof TLRPC.TL_peerUser) {
                        long j = peer.user_id;
                        if (s2(j) != dialog.spam) {
                            if (editor == null) {
                                editor = this.X3.edit();
                            }
                            e4(editor, j, dialog.spam);
                            if (dialog.spam) {
                                editor.remove("dialog_bar_vis3" + j);
                            }
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            arrayList2.add(Long.valueOf(j));
                        }
                    }
                }
            }
            if (editor != null) {
                editor.apply();
            }
            if (arrayList2 != null) {
                hm.c3(new n97(this, arrayList2, (byte) 4));
            }
        }
    }

    public final void o0(long j, int i, long j2) {
        getMessagesStorage().r1(j);
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(i));
        nh7 messagesStorage = getMessagesStorage();
        messagesStorage.a.c(new wg7(messagesStorage, arrayList, j2, (byte) 2));
    }

    public final boolean o2(long j) {
        if (j < 0) {
            return de2.Y(N0(Long.valueOf(-j)));
        }
        return false;
    }

    public final void o3(TLRPC.InputPeer inputPeer, long j) {
        Exception exc;
        NativeByteBuffer nativeByteBuffer;
        if (inputPeer != null) {
            long m = fh3.m(inputPeer);
            zj6 zj6Var = this.T0;
            if (zj6Var.h(m) >= 0) {
                return;
            }
            zj6Var.k(m, Boolean.TRUE);
            if (f21.a) {
                fd4.b("load unknown dialog " + m);
            }
            TLRPC.TL_messages_getPeerDialogs tL_messages_getPeerDialogs = new TLRPC.TL_messages_getPeerDialogs();
            TLRPC.TL_inputDialogPeer tL_inputDialogPeer = new TLRPC.TL_inputDialogPeer();
            tL_inputDialogPeer.peer = inputPeer;
            tL_messages_getPeerDialogs.peers.add(tL_inputDialogPeer);
            if (j == 0) {
                NativeByteBuffer nativeByteBuffer2 = null;
                try {
                    nativeByteBuffer = new NativeByteBuffer(inputPeer.getObjectSize() + 4);
                } catch (Exception e) {
                    exc = e;
                }
                try {
                    nativeByteBuffer.writeInt32(15);
                    inputPeer.serializeToStream(nativeByteBuffer);
                } catch (Exception e2) {
                    exc = e2;
                    nativeByteBuffer2 = nativeByteBuffer;
                    fd4.g(exc, true);
                    nativeByteBuffer = nativeByteBuffer2;
                    j = getMessagesStorage().A(nativeByteBuffer);
                    getConnectionsManager().sendRequest(tL_messages_getPeerDialogs, new y97(this, j, m, (byte) 1));
                }
                j = getMessagesStorage().A(nativeByteBuffer);
            }
            getConnectionsManager().sendRequest(tL_messages_getPeerDialogs, new y97(this, j, m, (byte) 1));
        }
    }

    public final void o4(TLRPC.InputPeer inputPeer, long j) {
        NativeByteBuffer nativeByteBuffer;
        Exception exc;
        if (j == 0) {
            try {
                nativeByteBuffer = new NativeByteBuffer(inputPeer.getObjectSize() + 4);
            } catch (Exception e) {
                nativeByteBuffer = null;
                exc = e;
            }
            try {
                nativeByteBuffer.writeInt32(22);
                inputPeer.serializeToStream(nativeByteBuffer);
            } catch (Exception e2) {
                exc = e2;
                fd4.g(exc, true);
                j = getMessagesStorage().A(nativeByteBuffer);
                long j2 = j;
                TLRPC.TL_messages_getUnreadMentions tL_messages_getUnreadMentions = new TLRPC.TL_messages_getUnreadMentions();
                tL_messages_getUnreadMentions.peer = inputPeer;
                tL_messages_getUnreadMentions.limit = 1;
                getConnectionsManager().sendRequest(tL_messages_getUnreadMentions, new ta7(this, inputPeer, j2, (byte) 10));
            }
            j = getMessagesStorage().A(nativeByteBuffer);
        }
        long j22 = j;
        TLRPC.TL_messages_getUnreadMentions tL_messages_getUnreadMentions2 = new TLRPC.TL_messages_getUnreadMentions();
        tL_messages_getUnreadMentions2.peer = inputPeer;
        tL_messages_getUnreadMentions2.limit = 1;
        getConnectionsManager().sendRequest(tL_messages_getUnreadMentions2, new ta7(this, inputPeer, j22, (byte) 10));
    }

    public final boolean p(ArrayList arrayList) {
        if (arrayList == null) {
            return false;
        }
        int size = arrayList.size();
        int i = 0;
        boolean z = false;
        while (i < size) {
            TL_update.TL_updateFolderPeers tL_updateFolderPeers = (TL_update.TL_updateFolderPeers) arrayList.get(i);
            int size2 = tL_updateFolderPeers.folder_peers.size();
            for (int i2 = 0; i2 < size2; i2++) {
                TLRPC.TL_folderPeer tL_folderPeer = tL_updateFolderPeers.folder_peers.get(i2);
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.R.f(fh3.n(tL_folderPeer.peer));
                if (dialog != null) {
                    int i3 = dialog.folder_id;
                    int i4 = tL_folderPeer.folder_id;
                    if (i3 != i4) {
                        dialog.pinned = false;
                        dialog.pinnedNum = 0;
                        dialog.folder_id = i4;
                        this.h0 = true;
                        B();
                    }
                }
            }
            getMessagesStorage().I1(((TL_update.TL_updateFolderPeers) arrayList.get(i)).folder_peers, null, 0L, 0);
            i++;
            z = true;
        }
        return z;
    }

    public final TLRPC.InputUser p1(long j) {
        return r1(Y1(Long.valueOf(j)));
    }

    public final boolean p2(long j, long j2) {
        return q2(j, j2, null);
    }

    public final void p3(int i, TLRPC.User user, boolean z) {
        nh7 messagesStorage = getMessagesStorage();
        if (user == null) {
            messagesStorage.getClass();
        } else {
            messagesStorage.a.c(new pt1(messagesStorage, user, z, i, (byte) 8));
        }
    }

    public final void p4(long j, HashMap hashMap, int i) {
        boolean z;
        HashMap hashMap2;
        zj6 zj6Var;
        boolean z2 = false;
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        if (i == 3) {
            z2 = true;
        }
        if (z) {
            hashMap2 = this.y1;
            zj6Var = this.z1;
        } else if (z2) {
            hashMap2 = this.A1;
            zj6Var = this.B1;
        } else {
            hashMap2 = this.w1;
            zj6Var = this.x1;
        }
        HashMap hashMap3 = hashMap2;
        zj6 zj6Var2 = zj6Var;
        for (Map.Entry entry : hashMap.entrySet()) {
            String str = (String) entry.getKey();
            ArrayList arrayList = (ArrayList) entry.getValue();
            ArrayList arrayList2 = (ArrayList) hashMap3.get(str);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                hashMap3.put(str, arrayList2);
            }
            arrayList2.addAll(arrayList);
            TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
            getwebpagepreview.message = str;
            getConnectionsManager().sendRequest(getwebpagepreview, new k35(this, hashMap3, str, zj6Var2, j, i));
        }
    }

    public final void p5(long j, boolean z, boolean z2, boolean z3) {
        TLRPC.TL_channels_toggleForum tL_channels_toggleForum = new TLRPC.TL_channels_toggleForum();
        tL_channels_toggleForum.channel = i1(j);
        tL_channels_toggleForum.enabled = z;
        tL_channels_toggleForum.tabs = z2;
        tL_channels_toggleForum.sidebar = z3;
        getConnectionsManager().sendRequest(tL_channels_toggleForum, new k97(this, (byte) 15), 64);
        getNotificationCenter().k(op7.u5, Long.valueOf(j), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3));
    }

    public final void q(ArrayList arrayList, ArrayList arrayList2, TLRPC.TL_pendingSuggestion tL_pendingSuggestion) {
        HashSet hashSet;
        if (arrayList != null) {
            hashSet = new HashSet(arrayList);
        } else {
            hashSet = new HashSet();
        }
        this.v3 = hashSet;
        if (arrayList2 != null) {
            this.w3 = new HashSet(arrayList2);
        }
        this.x3 = tL_pendingSuggestion;
        getNotificationCenter().k(op7.s1, new Object[0]);
        SharedPreferences.Editor edit = this.Y3.edit();
        edit.putStringSet("pendingSuggestions", this.v3);
        edit.putStringSet("dismissedSuggestions", this.w3);
        edit.apply();
    }

    public final void q0(int i, boolean[] zArr) {
        ArrayList arrayList;
        if (i == 0) {
            return;
        }
        long j = i | 2305843009213693952L;
        zj6 zj6Var = this.R;
        if (((TLRPC.Dialog) zj6Var.f(j)) instanceof TLRPC.TL_dialogFolder) {
            zArr[0] = false;
            return;
        }
        zArr[0] = true;
        TLRPC.TL_dialogFolder tL_dialogFolder = new TLRPC.TL_dialogFolder();
        tL_dialogFolder.id = j;
        tL_dialogFolder.peer = new TLRPC.TL_peerUser();
        TLRPC.TL_folder tL_folder = new TLRPC.TL_folder();
        tL_dialogFolder.folder = tL_folder;
        tL_folder.id = i;
        tL_folder.title = nd6.M0(2131754097, null);
        tL_dialogFolder.pinned = true;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            arrayList = this.y;
            if (i2 >= arrayList.size()) {
                break;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i2);
            if (!dialog.pinned) {
                if (dialog.id != this.s2) {
                    break;
                }
            } else {
                i3 = Math.max(dialog.pinnedNum, i3);
            }
            i2++;
        }
        tL_dialogFolder.pinnedNum = i3 + 1;
        TLRPC.TL_messages_dialogs tL_messages_dialogs = new TLRPC.TL_messages_dialogs();
        tL_messages_dialogs.dialogs.add(tL_dialogFolder);
        getMessagesStorage().e1(tL_messages_dialogs, 1);
        zj6Var.k(j, tL_dialogFolder);
        arrayList.add(0, tL_dialogFolder);
    }

    public final TLRPC.InputUser q1(TLRPC.InputPeer inputPeer) {
        if (inputPeer == null) {
            return new TLRPC.TL_inputUserEmpty();
        }
        if (inputPeer instanceof TLRPC.TL_inputPeerSelf) {
            return new TLRPC.TL_inputUserSelf();
        }
        if (inputPeer.access_hash == 0) {
            TLRPC.User Y1 = Y1(Long.valueOf(inputPeer.user_id));
            if (Y1.access_hash == 0 && Y1.fromMessageDialogId != 0 && Y1.fromMessageId != 0) {
                TLRPC.TL_inputUserFromMessage tL_inputUserFromMessage = new TLRPC.TL_inputUserFromMessage();
                tL_inputUserFromMessage.user_id = inputPeer.user_id;
                tL_inputUserFromMessage.peer = k1(Y1.fromMessageDialogId);
                tL_inputUserFromMessage.msg_id = Y1.fromMessageId;
                return tL_inputUserFromMessage;
            }
        }
        TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
        tL_inputUser.user_id = inputPeer.user_id;
        tL_inputUser.access_hash = inputPeer.access_hash;
        return tL_inputUser;
    }

    public final boolean q2(long j, long j2, TLRPC.Chat chat) {
        Boolean bool;
        StringBuilder sb = new StringBuilder("notify2_");
        boolean z = false;
        sb.append(nr7.p(j, j2, false));
        String sb2 = sb.toString();
        SharedPreferences sharedPreferences = this.X3;
        int i = sharedPreferences.getInt(sb2, -1);
        if (i == -1) {
            if (chat != null) {
                if (de2.T(chat) && !chat.megagroup) {
                    z = true;
                }
                bool = Boolean.valueOf(z);
            } else {
                bool = null;
            }
            Boolean bool2 = bool;
            if (j2 != 0) {
                return q2(j, 0L, chat);
            }
            return !getNotificationsController().x(j, bool2, false, false);
        } else if (i == 2) {
            return true;
        } else {
            if (i == 3) {
                if (sharedPreferences.getInt("notifyuntil_" + nr7.p(j, j2, false), 0) >= getConnectionsManager().getCurrentTime()) {
                    return true;
                }
            }
            return false;
        }
    }

    public final void q3() {
        hm.r(this.o5);
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.p5;
        zd7 zd7Var = this.q5;
        if (tL_webBrowserSettings == null) {
            zd7Var.e(this.currentAccount, null, new ia7(this, (byte) 0));
        }
        zd7Var.d(this.currentAccount, null);
        zd7Var.c(this.currentAccount, null, new qd7(this, (byte) 2));
    }

    public final void q4(ArrayList arrayList, long j) {
        int i = 0;
        int i2 = this.U.get(j, 0);
        if (i2 != 0) {
            int size = arrayList.size();
            while (i < size) {
                if (((TLRPC.Message) arrayList.get(i)).id <= i2) {
                    arrayList.remove(i);
                    i--;
                    size--;
                }
                i++;
            }
        }
    }

    public final void q5(long j, boolean z) {
        TLRPC.TL_channels_togglePreHistoryHidden tL_channels_togglePreHistoryHidden = new TLRPC.TL_channels_togglePreHistoryHidden();
        tL_channels_togglePreHistoryHidden.channel = i1(j);
        tL_channels_togglePreHistoryHidden.enabled = z;
        getConnectionsManager().sendRequest(tL_channels_togglePreHistoryHidden, new k97(this, (byte) 10), 64);
    }

    public final void r(TL_update.TL_updateWebBrowserException tL_updateWebBrowserException) {
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.p5;
        if (tL_webBrowserSettings == null) {
            return;
        }
        if (tL_updateWebBrowserException.delete) {
            if (nwd.a(tL_updateWebBrowserException.flags, 1)) {
                boolean z = tL_updateWebBrowserException.open_external_browser;
                TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = this.p5;
                if (z) {
                    k0(tL_webBrowserSettings2.external_exceptions, tL_updateWebBrowserException.exception);
                } else {
                    k0(tL_webBrowserSettings2.inapp_exceptions, tL_updateWebBrowserException.exception);
                }
            } else {
                k0(this.p5.external_exceptions, tL_updateWebBrowserException.exception);
                k0(this.p5.inapp_exceptions, tL_updateWebBrowserException.exception);
            }
        } else if (tL_updateWebBrowserException.open_external_browser) {
            ArrayList<TL_account.WebDomainException> arrayList = tL_webBrowserSettings.external_exceptions;
            TL_account.WebDomainException webDomainException = tL_updateWebBrowserException.exception;
            k0(arrayList, webDomainException);
            arrayList.add(webDomainException);
            k0(this.p5.inapp_exceptions, tL_updateWebBrowserException.exception);
        } else {
            ArrayList<TL_account.WebDomainException> arrayList2 = tL_webBrowserSettings.inapp_exceptions;
            TL_account.WebDomainException webDomainException2 = tL_updateWebBrowserException.exception;
            k0(arrayList2, webDomainException2);
            arrayList2.add(webDomainException2);
            k0(this.p5.external_exceptions, tL_updateWebBrowserException.exception);
        }
        f5(this.p5);
    }

    public final Runnable r0(long j, int i, ne7 ne7Var) {
        int i2;
        long j2;
        int i3;
        int i4;
        ye7 ye7Var;
        SharedPreferences sharedPreferences = t1(this.currentAccount).X3;
        if (i == 0) {
            i2 = sharedPreferences.getInt("diditem" + j, 0);
        } else {
            i2 = i;
        }
        int generateClassGuid = ConnectionsManager.generateClassGuid();
        if (fh3.y(j)) {
            j2 = -j;
        } else {
            j2 = 0;
        }
        if (j2 != 0 && getMessagesController().N0(Long.valueOf(j2)) == null) {
            boolean[] zArr = new boolean[1];
            Runnable[] runnableArr = new Runnable[1];
            nh7 messagesStorage = getMessagesStorage();
            messagesStorage.a.c(new z97(this, zArr, messagesStorage, j2, runnableArr, j, i2, ne7Var));
            return new aa7(zArr, runnableArr, (byte) 0);
        }
        if (hm.O1()) {
            i3 = 30;
        } else {
            i3 = 20;
        }
        int i5 = i3;
        int i6 = i2;
        xd7 xd7Var = new xd7(this, generateClassGuid, i5, i6, j, ne7Var);
        getNotificationCenter().a(xd7Var, op7.G);
        getNotificationCenter().a(xd7Var, op7.H);
        if (i6 != 0) {
            ye7Var = this;
            i4 = generateClassGuid;
            ye7Var.i3(j, 0L, true, i5, i6, 0, true, 0, i4, 3, 0, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        } else {
            i4 = generateClassGuid;
            ye7Var = this;
            ye7Var.i3(j, 0L, true, i5, i6, 0, true, 0, i4, 2, 0, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        }
        return new ba7(ye7Var, i4, (byte) 0);
    }

    public final TLRPC.InputUser r1(TLRPC.User user) {
        if (user == null) {
            return new TLRPC.TL_inputUserEmpty();
        }
        if (user.id == getUserConfig().e()) {
            return new TLRPC.TL_inputUserSelf();
        }
        if (user.access_hash == 0 && user.fromMessageDialogId != 0 && user.fromMessageId != 0) {
            TLRPC.TL_inputUserFromMessage tL_inputUserFromMessage = new TLRPC.TL_inputUserFromMessage();
            tL_inputUserFromMessage.user_id = user.id;
            tL_inputUserFromMessage.peer = k1(user.fromMessageDialogId);
            tL_inputUserFromMessage.msg_id = user.fromMessageId;
            return tL_inputUserFromMessage;
        }
        TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
        tL_inputUser.user_id = user.id;
        tL_inputUser.access_hash = user.access_hash;
        return tL_inputUser;
    }

    public final boolean r2(long j, long j2) {
        return this.X3.getBoolean("sound_enabled_" + nr7.p(j, j2, false), true);
    }

    public final void r3() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye7.r3():void");
    }

    public final void r4(TLRPC.Dialog dialog) {
        if (dialog == null) {
            return;
        }
        long j = dialog.id;
        if (this.F.remove(dialog) && fh3.x(dialog)) {
            Utilities.d.c(new w97(this, j, (byte) 7));
        }
        this.y.remove(dialog);
        this.H.remove(dialog);
        this.I.remove(dialog);
        this.G.remove(dialog);
        this.J.remove(dialog);
        this.M.remove(dialog);
        this.K.remove(dialog);
        this.L.remove(dialog);
        this.E.remove(dialog);
        int i = 0;
        while (true) {
            ee7[] ee7VarArr = this.N;
            if (i >= ee7VarArr.length) {
                break;
            }
            ee7 ee7Var = ee7VarArr[i];
            if (ee7Var != null) {
                ee7Var.k.remove(dialog);
                this.N[i].l.remove(dialog);
            }
            i++;
        }
        this.r4.remove(dialog);
        this.R.l(j);
        ArrayList arrayList = (ArrayList) this.w.get(dialog.folder_id);
        if (arrayList != null) {
            arrayList.remove(dialog);
        }
        s4(dialog);
    }

    public final void r5(final long j, final long j2, boolean z, boolean z2, final boolean z3, final Runnable runnable, final Runnable runnable2) {
        TLRPC.InputUser tL_inputUserEmpty;
        TLRPC.TL_channels_toggleJoinRequest tL_channels_toggleJoinRequest = new TLRPC.TL_channels_toggleJoinRequest();
        tL_channels_toggleJoinRequest.channel = i1(j);
        tL_channels_toggleJoinRequest.enabled = z;
        tL_channels_toggleJoinRequest.apply_to_invites = z2;
        if (z3) {
            if (j2 != 0) {
                tL_inputUserEmpty = p1(j2);
            } else {
                tL_inputUserEmpty = new TLRPC.TL_inputUserEmpty();
            }
            tL_channels_toggleJoinRequest.guard_bot = tL_inputUserEmpty;
        }
        getConnectionsManager().sendRequest(tL_channels_toggleJoinRequest, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                Runnable runnable3 = runnable;
                if (tLObject != null) {
                    final ye7 ye7Var = ye7.this;
                    ye7Var.Z3((TLRPC.Updates) tLObject, false);
                    final boolean z4 = z3;
                    final long j3 = j;
                    final long j4 = j2;
                    hm.d3(new Runnable() {
                        @Override
                        public final void run() {
                            TLRPC.ChatFull O0;
                            boolean z5;
                            ye7 ye7Var2 = ye7.this;
                            if (z4 && (O0 = ye7Var2.O0(j3)) != null) {
                                int i = O0.flags2;
                                long j5 = j4;
                                if (j5 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                O0.flags2 = nwd.b(i, 8388608, z5);
                                O0.guard_bot_id = j5;
                                ye7Var2.getMessagesStorage().P1(O0, false);
                                op7 notificationCenter = ye7Var2.getNotificationCenter();
                                Boolean bool = Boolean.FALSE;
                                notificationCenter.k(op7.T, O0, 0, bool, bool);
                            }
                            ye7Var2.getNotificationCenter().k(2, 8192);
                        }
                    }, 100L);
                    if (runnable3 != null) {
                        runnable3.run();
                    }
                } else if (tL_error != null && !"CHAT_NOT_MODIFIED".equals(tL_error.text)) {
                    Runnable runnable4 = runnable2;
                    if (runnable4 != null) {
                        runnable4.run();
                    }
                } else if (runnable3 != null) {
                    runnable3.run();
                }
            }
        }, 64);
    }

    public final void s(TL_update.TL_updateWebBrowserSettings tL_updateWebBrowserSettings) {
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.p5;
        if (tL_webBrowserSettings == null) {
            return;
        }
        tL_webBrowserSettings.open_external_browser = tL_updateWebBrowserSettings.open_external_browser;
        tL_webBrowserSettings.display_close_button = tL_updateWebBrowserSettings.display_close_button;
        f5(tL_webBrowserSettings);
    }

    public final boolean s2(long j) {
        if (j <= 0 || !ow6.v("dialog_bar_spam", j, this.X3, false)) {
            return false;
        }
        return true;
    }

    public final void s3(final long r18, final int r20, int r21, final int r22, boolean r23, final long r24, int r26, final boolean r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye7.s3(long, int, int, int, boolean, long, int, boolean, int):void");
    }

    public final void s4(TLRPC.Dialog dialog) {
        ArrayList arrayList;
        ArrayList arrayList2;
        long j = dialog.id;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        zj6 zj6Var = this.x;
        if (i > 0) {
            TLRPC.User Y1 = Y1(Long.valueOf(j));
            if (Y1 != null) {
                long j2 = Y1.linked_community_id;
                if (j2 != 0 && (arrayList2 = (ArrayList) zj6Var.f(j2)) != null) {
                    arrayList2.remove(dialog);
                    return;
                }
                return;
            }
            return;
        }
        TLRPC.Chat N0 = N0(Long.valueOf(-j));
        if (N0 != null) {
            long j3 = N0.linked_community_id;
            if (j3 != 0 && (arrayList = (ArrayList) zj6Var.f(j3)) != null) {
                arrayList.remove(dialog);
            }
        }
    }

    public final void s5(long j, int i, boolean z, up2 up2Var) {
        TLRPC.TL_messages_toggleNoForwards tL_messages_toggleNoForwards = new TLRPC.TL_messages_toggleNoForwards();
        tL_messages_toggleNoForwards.peer = k1(j);
        tL_messages_toggleNoForwards.enabled = z;
        if (i > 0) {
            tL_messages_toggleNoForwards.request_msg_id = i;
            tL_messages_toggleNoForwards.flags |= 1;
        }
        getConnectionsManager().sendRequestTyped(tL_messages_toggleNoForwards, null, new yb7(this, up2Var, (byte) 1), 64);
    }

    public final void t(int i, int i2, long j, String str, boolean z) {
        String str2 = j + "_" + i;
        HashMap hashMap = this.j5;
        if (hashMap.containsKey(str2)) {
            return;
        }
        TLRPC.TL_messages_toggleSuggestedPostApproval tL_messages_toggleSuggestedPostApproval = new TLRPC.TL_messages_toggleSuggestedPostApproval();
        tL_messages_toggleSuggestedPostApproval.reject = z;
        tL_messages_toggleSuggestedPostApproval.peer = getMessagesController().k1(j);
        tL_messages_toggleSuggestedPostApproval.msg_id = i;
        if (i2 > 0) {
            tL_messages_toggleSuggestedPostApproval.schedule_date = i2;
            tL_messages_toggleSuggestedPostApproval.flags |= 1;
        }
        if (z && !TextUtils.isEmpty(str)) {
            tL_messages_toggleSuggestedPostApproval.reject_comment = str;
        }
        hashMap.put(j + "_" + i, Boolean.valueOf(!z));
        getConnectionsManager().sendRequest(tL_messages_toggleSuggestedPostApproval, new mu(this, j, i));
    }

    public final boolean t2(TLRPC.Dialog dialog) {
        TLRPC.Chat chat;
        if (dialog != null) {
            if (!dialog.unread_mark) {
                boolean z = dialog instanceof TLRPC.TL_dialogCommunity;
                long j = dialog.id;
                if (z) {
                    fc6 R0 = R0(-j);
                    if (R0.a > 0 || R0.b > 0) {
                    }
                } else {
                    if (j < 0) {
                        chat = N0(Long.valueOf(-j));
                    } else {
                        chat = null;
                    }
                    if (chat != null && (chat.forum || (chat.monoforum && de2.A(this.currentAccount, chat, 24)))) {
                        long j2 = chat.id;
                        s1c s1cVar = this.h4;
                        if (s1cVar.l(j2) == null) {
                            if (dialog.unread_count > 0 || (dialog.unread_mentions_count > 0 && !chat.monoforum)) {
                            }
                        } else {
                            s1cVar.h(chat.id);
                            int[] iArr = s1c.w;
                            if (iArr[0] > 0 || (iArr[1] > 0 && !chat.monoforum)) {
                            }
                        }
                    } else if (dialog.unread_count > 0 || (dialog.unread_mentions_count > 0 && !de2.p0(chat))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final void t3(long j, TLRPC.InputPeer inputPeer, long j2) {
        ye7 ye7Var;
        long j3;
        Exception exc;
        NativeByteBuffer nativeByteBuffer;
        TLRPC.Dialog dialog = (TLRPC.Dialog) this.R.f(j);
        NativeByteBuffer nativeByteBuffer2 = null;
        if (dialog != null) {
            dialog.unread_mark = true;
            if (dialog.unread_count == 0) {
                ye7Var = this;
                j3 = j;
                ye7Var.q2(j3, 0L, null);
            } else {
                ye7Var = this;
                j3 = j;
            }
            ye7Var.getNotificationCenter().k(2, 256);
            ye7Var.getMessagesStorage().H1(j3, true);
            if (ye7Var.l0()) {
                ye7Var.i5(null);
                ye7Var.getNotificationCenter().k(op7.r, new Object[0]);
            }
        } else {
            ye7Var = this;
            j3 = j;
        }
        if (!fh3.B(j3)) {
            TLRPC.TL_messages_markDialogUnread tL_messages_markDialogUnread = new TLRPC.TL_messages_markDialogUnread();
            tL_messages_markDialogUnread.unread = true;
            if (inputPeer == null) {
                inputPeer = ye7Var.k1(j3);
            }
            if (!(inputPeer instanceof TLRPC.TL_inputPeerEmpty)) {
                TLRPC.TL_inputDialogPeer tL_inputDialogPeer = new TLRPC.TL_inputDialogPeer();
                tL_inputDialogPeer.peer = inputPeer;
                tL_messages_markDialogUnread.peer = tL_inputDialogPeer;
                if (j2 == 0) {
                    try {
                        nativeByteBuffer = new NativeByteBuffer(inputPeer.getObjectSize() + 12);
                    } catch (Exception e) {
                        exc = e;
                    }
                    try {
                        nativeByteBuffer.writeInt32(9);
                        nativeByteBuffer.writeInt64(j3);
                        inputPeer.serializeToStream(nativeByteBuffer);
                    } catch (Exception e2) {
                        exc = e2;
                        nativeByteBuffer2 = nativeByteBuffer;
                        fd4.g(exc, true);
                        nativeByteBuffer = nativeByteBuffer2;
                        j2 = ye7Var.getMessagesStorage().A(nativeByteBuffer);
                        ye7Var.getConnectionsManager().sendRequest(tL_messages_markDialogUnread, new h97(ye7Var, j2, (byte) 8));
                    }
                    j2 = ye7Var.getMessagesStorage().A(nativeByteBuffer);
                }
                ye7Var.getConnectionsManager().sendRequest(tL_messages_markDialogUnread, new h97(ye7Var, j2, (byte) 8));
            }
        }
    }

    public final void t4(ee7 ee7Var) {
        this.G0.remove(ee7Var);
        this.J0.remove(ee7Var.a);
        Integer valueOf = Integer.valueOf(ee7Var.a);
        HashSet hashSet = this.p4;
        if (hashSet.remove(valueOf)) {
            L4();
        }
        if (hashSet.contains(0)) {
            i5(null);
        }
        getNotificationCenter().k(op7.N2, new Object[0]);
    }

    public final void t5(long j, boolean z) {
        TL_communities.TL_communities_toggleCommunityCollapsedInDialogs tL_communities_toggleCommunityCollapsedInDialogs = new TL_communities.TL_communities_toggleCommunityCollapsedInDialogs();
        tL_communities_toggleCommunityCollapsedInDialogs.community = i1(j);
        tL_communities_toggleCommunityCollapsedInDialogs.collapsed = z;
        TLRPC.Chat N0 = N0(Long.valueOf(j));
        if (N0 != null) {
            N0.collapsed_in_dialogs = z;
            b4(N0, true);
            i5(null);
            getNotificationCenter().k(op7.W5, Long.valueOf(j), Boolean.valueOf(z));
            getNotificationCenter().k(op7.r, new Object[0]);
        }
        getConnectionsManager().sendRequestTypedAndProcessUpdates(tL_communities_toggleCommunityCollapsedInDialogs, new lc((byte) 0), new pq0((byte) 2));
    }

    public final void u(long j) {
        TLRPC.Chat N0;
        TLRPC.User user = null;
        if (j > 0) {
            TLRPC.User Y1 = Y1(Long.valueOf(j));
            if (Y1 != null) {
                user = Y1;
                N0 = null;
            } else {
                return;
            }
        } else {
            N0 = N0(Long.valueOf(-j));
            if (N0 == null) {
                return;
            }
        }
        LongSparseIntArray longSparseIntArray = this.x0;
        if (longSparseIntArray.indexOfKey(j) >= 0) {
            return;
        }
        longSparseIntArray.put(j, 1);
        if (user != null) {
            if (user.bot) {
                getMediaDataController().P1(j);
            } else {
                getMediaDataController().R1(j);
            }
        }
        int i = this.y0;
        if (i >= 0) {
            this.y0 = i + 1;
        }
        getNotificationCenter().k(op7.g0, new Object[0]);
        TLRPC.TL_contacts_block tL_contacts_block = new TLRPC.TL_contacts_block();
        if (user != null) {
            tL_contacts_block.id = o1(user);
        } else {
            tL_contacts_block.id = m1(N0);
        }
        getConnectionsManager().sendRequest(tL_contacts_block, new dg2((byte) 0));
    }

    public final void u0(TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs) {
        TLRPC.InputPeer tL_inputPeerUser;
        int size = tL_messages_peerDialogs.dialogs.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            TLRPC.Dialog dialog = tL_messages_peerDialogs.dialogs.get(i2);
            if (dialog instanceof TLRPC.TL_dialogFolder) {
                TLRPC.TL_dialogFolder tL_dialogFolder = (TLRPC.TL_dialogFolder) dialog;
                long n = fh3.n(dialog.peer);
                if (tL_dialogFolder.top_message != 0 && n != 0) {
                    int size2 = tL_messages_peerDialogs.messages.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        TLRPC.Message message = tL_messages_peerDialogs.messages.get(i3);
                        if (n == s67.B0(message) && dialog.top_message == message.id) {
                            TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                            tL_dialog.peer = dialog.peer;
                            tL_dialog.top_message = dialog.top_message;
                            tL_dialog.folder_id = tL_dialogFolder.folder.id;
                            tL_dialog.flags |= 16;
                            tL_messages_peerDialogs.dialogs.add(tL_dialog);
                            TLRPC.Peer peer = dialog.peer;
                            if (peer instanceof TLRPC.TL_peerChannel) {
                                tL_inputPeerUser = new TLRPC.TL_inputPeerChannel();
                                tL_inputPeerUser.channel_id = dialog.peer.channel_id;
                                int size3 = tL_messages_peerDialogs.chats.size();
                                while (true) {
                                    if (i >= size3) {
                                        break;
                                    }
                                    TLRPC.Chat chat = tL_messages_peerDialogs.chats.get(i);
                                    if (chat.id == tL_inputPeerUser.channel_id) {
                                        tL_inputPeerUser.access_hash = chat.access_hash;
                                        break;
                                    }
                                    i++;
                                }
                            } else if (peer instanceof TLRPC.TL_peerChat) {
                                tL_inputPeerUser = new TLRPC.TL_inputPeerChat();
                                tL_inputPeerUser.chat_id = dialog.peer.chat_id;
                            } else {
                                tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
                                tL_inputPeerUser.user_id = dialog.peer.user_id;
                                int size4 = tL_messages_peerDialogs.users.size();
                                while (true) {
                                    if (i >= size4) {
                                        break;
                                    }
                                    TLRPC.User user = tL_messages_peerDialogs.users.get(i);
                                    if (user.id == tL_inputPeerUser.user_id) {
                                        tL_inputPeerUser.access_hash = user.access_hash;
                                        break;
                                    }
                                    i++;
                                }
                            }
                            o3(tL_inputPeerUser, 0L);
                            return;
                        }
                    }
                    return;
                }
                tL_messages_peerDialogs.dialogs.remove(tL_dialogFolder);
            }
        }
    }

    public final int u1() {
        jt2 jt2Var;
        boolean p = getUserConfig().p();
        gs gsVar = this.m4;
        if (p) {
            jt2Var = gsVar.p0;
        } else {
            jt2Var = gsVar.o0;
        }
        return jt2Var.f();
    }

    public final boolean u2(long j, boolean z) {
        ArrayList arrayList;
        if (z) {
            arrayList = this.p0;
        } else {
            arrayList = this.o0;
        }
        return arrayList.contains(Long.valueOf(j));
    }

    public final void u3(ArrayList arrayList, long j) {
        ArrayList arrayList2 = (ArrayList) this.S.f(j);
        if (arrayList2 != null) {
            for (int i = 0; i < arrayList2.size(); i++) {
                s67 s67Var = (s67) arrayList2.get(i);
                if (s67Var != null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            break;
                        } else if (s67Var.e1() == ((Integer) arrayList.get(i2)).intValue()) {
                            s67Var.Z = true;
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
    }

    public final void u4(int i) {
        long j = i | 2305843009213693952L;
        zj6 zj6Var = this.R;
        TLRPC.Dialog dialog = (TLRPC.Dialog) zj6Var.f(j);
        if (dialog == null) {
            return;
        }
        zj6Var.l(j);
        this.y.remove(dialog);
        i5(null);
        getNotificationCenter().k(op7.r, new Object[0]);
        getNotificationCenter().k(op7.d0, Integer.valueOf(i));
    }

    public final void u5(Runnable runnable, long j) {
        TLRPC.Chat N0;
        TLRPC.TL_contacts_unblock tL_contacts_unblock = new TLRPC.TL_contacts_unblock();
        TLRPC.User user = null;
        if (j > 0) {
            TLRPC.User Y1 = Y1(Long.valueOf(j));
            if (Y1 != null) {
                user = Y1;
                N0 = null;
            } else {
                return;
            }
        } else {
            N0 = N0(Long.valueOf(-j));
            if (N0 == null) {
                return;
            }
        }
        this.y0--;
        this.x0.delete(j);
        if (user != null) {
            tL_contacts_unblock.id = o1(user);
        } else {
            tL_contacts_unblock.id = m1(N0);
        }
        getNotificationCenter().k(op7.g0, new Object[0]);
        getConnectionsManager().sendRequest(tL_contacts_unblock, new o35(runnable, (byte) 11));
    }

    public final t1d v(long j) {
        ArrayList<TL_communities.CommunityPeer> arrayList;
        TLRPC.ChatFull O0 = O0(j);
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        if (O0 != null && (arrayList = O0.linked_peers) != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                TL_communities.CommunityPeer communityPeer = arrayList.get(i2);
                i2++;
                TL_communities.CommunityPeer communityPeer2 = communityPeer;
                long n = fh3.n(communityPeer2.peer);
                TLRPC.Chat N0 = N0(Long.valueOf(-n));
                TLRPC.User Y1 = Y1(Long.valueOf(n));
                if (N0 != null || Y1 != null) {
                    arrayList2.add(new de7(N0, T0(n), Y1, communityPeer2));
                }
            }
        }
        t1d t1dVar = new t1d((byte) 8);
        ArrayList arrayList3 = (ArrayList) t1dVar.d;
        ArrayList arrayList4 = (ArrayList) t1dVar.e;
        ArrayList arrayList5 = (ArrayList) t1dVar.c;
        ArrayList arrayList6 = (ArrayList) t1dVar.b;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            de7 de7Var = (de7) obj;
            int c = mq2.c(de7Var.b, de7Var.d, de7Var.c, de7Var.a);
            if (c == 1) {
                arrayList6.add(de7Var);
            } else if (c == 2) {
                arrayList5.add(de7Var);
            } else if (c == 4) {
                arrayList4.add(de7Var);
            } else if (c == 3) {
                arrayList3.add(de7Var);
            }
        }
        mb7 mb7Var = this.v4;
        Collections.sort(arrayList6, mb7Var);
        Collections.sort(arrayList5, mb7Var);
        Collections.sort(arrayList3, mb7Var);
        Collections.sort(arrayList4, mb7Var);
        return t1dVar;
    }

    public final boolean v0(ee7 ee7Var) {
        if (ee7Var != null) {
            if ((ee7Var.g & 64) == 0) {
                if (this.p4.contains(Integer.valueOf(ee7Var.a))) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final TLRPC.Chat v1(long j) {
        TLRPC.Chat N0;
        TLRPC.Chat N02;
        TLRPC.Chat N03 = N0(Long.valueOf(j));
        if (N03 != null && (N02 = N0(Long.valueOf(N03.linked_monoforum_id))) != null) {
            return N02;
        }
        Long l = (Long) this.f.get(Long.valueOf(j));
        if (l != null && (N0 = N0(l)) != null) {
            return N0;
        }
        return null;
    }

    public final boolean v2(ee7 ee7Var) {
        if (ee7Var != null && (ee7Var.g & 64) == 0) {
            if (this.p4.contains(Integer.valueOf(ee7Var.a))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void v3(long j) {
        SharedPreferences.Editor edit = this.X3.edit();
        edit.putBoolean("dialog_bar_replied" + j, true).apply();
        hm.c3(new w97(this, j, (byte) 8));
    }

    public final void v4() {
        TLRPC.Dialog dialog = this.q2;
        if (dialog == null) {
            return;
        }
        long j = dialog.id;
        if (j < 0) {
            TLRPC.Chat N0 = N0(Long.valueOf(-j));
            if (de2.r0(N0) || N0.restricted) {
                r4(this.q2);
            }
        } else {
            r4(dialog);
        }
        this.q2 = null;
        i5(null);
        getNotificationCenter().k(op7.r, new Object[0]);
    }

    public final void v5(long j, TLRPC.EmojiStatus emojiStatus, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        boolean z;
        TLRPC.EmojiStatus emojiStatus2;
        TLRPC.TL_channels_updateEmojiStatus tL_channels_updateEmojiStatus;
        if (j != 0 && j != getUserConfig().e()) {
            z = false;
        } else {
            z = true;
        }
        if ((emojiStatus instanceof TLRPC.TL_inputEmojiStatusCollectible) && um8.A(tL_starGiftUnique)) {
            emojiStatus2 = p0(tL_starGiftUnique);
        } else {
            emojiStatus2 = emojiStatus;
        }
        if (z) {
            TL_account.updateEmojiStatus updateemojistatus = new TL_account.updateEmojiStatus();
            updateemojistatus.emoji_status = emojiStatus;
            TLRPC.User f = getUserConfig().f();
            tL_channels_updateEmojiStatus = updateemojistatus;
            if (f != null) {
                f.emoji_status = emojiStatus2;
                getNotificationCenter().k(op7.p5, f);
                tL_channels_updateEmojiStatus = updateemojistatus;
            }
        } else {
            TLRPC.TL_channels_updateEmojiStatus tL_channels_updateEmojiStatus2 = new TLRPC.TL_channels_updateEmojiStatus();
            long j2 = -j;
            tL_channels_updateEmojiStatus2.channel = i1(j2);
            tL_channels_updateEmojiStatus2.emoji_status = emojiStatus;
            TLRPC.Chat N0 = N0(Long.valueOf(j2));
            tL_channels_updateEmojiStatus = tL_channels_updateEmojiStatus2;
            if (N0 != null) {
                N0.flags |= 512;
                N0.emoji_status = emojiStatus2;
                b4(N0, true);
                tL_channels_updateEmojiStatus = tL_channels_updateEmojiStatus2;
            }
        }
        getMessagesController().y5(j, emojiStatus2);
        getNotificationCenter().k(2, 524288);
        getConnectionsManager().sendRequest(tL_channels_updateEmojiStatus, null);
    }

    public final boolean w() {
        if (getUserConfig().X && !F3()) {
            return true;
        }
        return false;
    }

    public final ArrayList w0(ArrayList arrayList) {
        if (!N3()) {
            return arrayList;
        }
        int i = 0;
        while (i < arrayList.size()) {
            TLRPC.TL_messages_stickerSet x0 = t1(this.currentAccount).x0((TLRPC.TL_messages_stickerSet) arrayList.get(i));
            if (x0 == null) {
                arrayList.remove(i);
                i--;
            } else {
                arrayList.set(i, x0);
            }
            i++;
        }
        return arrayList;
    }

    public final void w1(final long j, final long j2, final int i, final boolean z, final uu2 uu2Var) {
        String str;
        String str2;
        if (z) {
            str = "reaction_mentions";
            str2 = "reaction_mentions_topics";
        } else {
            str = "poll_votes_mentions";
            str2 = "poll_votes_mentions_topics";
        }
        final String str3 = str;
        final String str4 = str2;
        final boolean z2 = !z;
        getMessagesStorage().a.c(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.xb7.run():void");
            }
        });
    }

    public final boolean w2(long j) {
        if (j < 0) {
            TLRPC.Chat N0 = N0(Long.valueOf(-j));
            if (N0 != null && N0.forum) {
                return true;
            }
            return false;
        }
        return nec.w(Y1(Long.valueOf(j)));
    }

    public final void w3(long j, int i, long j2) {
        nh7 messagesStorage = getMessagesStorage();
        messagesStorage.a.c(new eg7(messagesStorage, i, -j, j2, (byte) 0));
        if (j != 0) {
            TLRPC.TL_channels_readMessageContents tL_channels_readMessageContents = new TLRPC.TL_channels_readMessageContents();
            tL_channels_readMessageContents.channel = i1(j);
            tL_channels_readMessageContents.id.add(Integer.valueOf(i));
            getConnectionsManager().sendRequest(tL_channels_readMessageContents, new dg2((byte) 0));
            return;
        }
        TLRPC.TL_messages_readMessageContents tL_messages_readMessageContents = new TLRPC.TL_messages_readMessageContents();
        tL_messages_readMessageContents.id.add(Integer.valueOf(i));
        getConnectionsManager().sendRequest(tL_messages_readMessageContents, new k97(this, (byte) 14));
    }

    public final void w4(long j, String str) {
        if (!TextUtils.isEmpty(str)) {
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i == 0) {
                TLRPC.TL_pendingSuggestion tL_pendingSuggestion = this.x3;
                int i2 = op7.s1;
                if (tL_pendingSuggestion != null && TextUtils.equals(str, tL_pendingSuggestion.suggestion)) {
                    this.x3 = null;
                    getNotificationCenter().k(i2, new Object[0]);
                } else if (!this.v3.remove(str) && this.w3.contains(str)) {
                    return;
                } else {
                    this.w3.add(str);
                    SharedPreferences.Editor edit = this.Y3.edit();
                    edit.putStringSet("pendingSuggestions", this.v3);
                    edit.putStringSet("dismissedSuggestions", this.w3);
                    edit.commit();
                    getNotificationCenter().k(i2, new Object[0]);
                }
            }
            TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
            tL_help_dismissSuggestion.suggestion = str;
            if (i == 0) {
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
            } else {
                tL_help_dismissSuggestion.peer = k1(j);
            }
            getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new dg2((byte) 0));
        }
    }

    public final void w5(TLRPC.EmojiStatus emojiStatus, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        v5(0L, emojiStatus, tL_starGiftUnique);
    }

    public final boolean x(TLRPC.Dialog dialog) {
        if (dialog != null) {
            if (!fh3.B(dialog.id)) {
                boolean x = fh3.x(dialog);
                long j = dialog.id;
                if (x) {
                    TLRPC.Chat N0 = N0(Long.valueOf(-j));
                    if (!de2.X(this.currentAccount, N0)) {
                        if (N0 != null && N0.megagroup) {
                            if (N0.gigagroup && !de2.N(N0)) {
                                return false;
                            }
                            return true;
                        } else if (!de2.N(N0) || !de2.w(5, N0)) {
                            return false;
                        } else {
                            return true;
                        }
                    }
                    return false;
                } else if (j > 0) {
                    if (de2.v0(this.currentAccount, Y1(Long.valueOf(j)))) {
                        return false;
                    }
                    return true;
                } else {
                    return true;
                }
            }
            return true;
        }
        return false;
    }

    public final TLRPC.TL_messages_stickerSet x0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        if (N3() && tL_messages_stickerSet != null) {
            int i = 0;
            for (int i2 = 0; i2 < tL_messages_stickerSet.documents.size(); i2++) {
                try {
                    if (s67.W3(tL_messages_stickerSet.documents.get(i2))) {
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_messages_stickerSet.getObjectSize());
                        tL_messages_stickerSet.serializeToStream(nativeByteBuffer);
                        nativeByteBuffer.position(0);
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = new TLRPC.TL_messages_stickerSet();
                        nativeByteBuffer.readInt32(true);
                        tL_messages_stickerSet2.readParams(nativeByteBuffer, true);
                        nativeByteBuffer.reuse();
                        while (i < tL_messages_stickerSet2.documents.size()) {
                            try {
                                if (s67.W3(tL_messages_stickerSet2.documents.get(i))) {
                                    tL_messages_stickerSet2.documents.remove(i);
                                    tL_messages_stickerSet2.packs.remove(i);
                                    i--;
                                    if (tL_messages_stickerSet2.documents.isEmpty()) {
                                        return null;
                                    }
                                }
                                i++;
                            } catch (Exception e) {
                                e = e;
                                tL_messages_stickerSet = tL_messages_stickerSet2;
                                e.printStackTrace();
                                return tL_messages_stickerSet;
                            }
                        }
                        return tL_messages_stickerSet2;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            }
            return tL_messages_stickerSet;
        }
        return tL_messages_stickerSet;
    }

    public final boolean x2(s67 s67Var) {
        if (s67Var != null && w2(s67.B0(s67Var.k))) {
            return true;
        }
        return false;
    }

    public final void x3(long j, long j2) {
        if (!fh3.B(j) && j != getUserConfig().e()) {
            nh7 messagesStorage = getMessagesStorage();
            messagesStorage.a.c(new eg7(messagesStorage, j2, j, 0, (byte) 1));
            TLRPC.TL_messages_readMentions tL_messages_readMentions = new TLRPC.TL_messages_readMentions();
            tL_messages_readMentions.peer = k1(j);
            if (j2 != 0) {
                tL_messages_readMentions.top_msg_id = (int) j2;
                tL_messages_readMentions.flags |= 1;
            }
            getConnectionsManager().sendRequest(tL_messages_readMentions, null);
        }
    }

    public final void x4(l79 l79Var, String str) {
        int i;
        l79 l79Var2;
        boolean z;
        boolean z2;
        long j;
        int i2;
        long j2;
        String str2;
        int i3;
        int i4;
        int i5;
        int i6;
        zj6 zj6Var = this.R4;
        if (zj6Var != null) {
            long j3 = 0;
            TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) zj6Var.f(0L);
            if (tL_messages_savedReactionsTags == null) {
                zj6 zj6Var2 = this.R4;
                TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags2 = new TLRPC.TL_messages_savedReactionsTags();
                zj6Var2.k(0L, tL_messages_savedReactionsTags2);
                tL_messages_savedReactionsTags = tL_messages_savedReactionsTags2;
            }
            int i7 = 0;
            int i8 = 0;
            while (true) {
                i = 1;
                if (i8 < tL_messages_savedReactionsTags.tags.size()) {
                    TLRPC.TL_savedReactionTag tL_savedReactionTag = tL_messages_savedReactionsTags.tags.get(i8);
                    l79Var2 = l79Var;
                    if (l79Var2.f(tL_savedReactionTag.reaction)) {
                        boolean isEmpty = TextUtils.isEmpty(str);
                        String str3 = tL_savedReactionTag.title;
                        if (isEmpty) {
                            if (str3 != null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            tL_savedReactionTag.flags &= -2;
                            tL_savedReactionTag.title = null;
                        } else {
                            z = !TextUtils.equals(str3, str);
                            tL_savedReactionTag.flags |= 1;
                            tL_savedReactionTag.title = str;
                        }
                        z2 = true;
                    } else {
                        i8++;
                    }
                } else {
                    l79Var2 = l79Var;
                    z = false;
                    z2 = false;
                    break;
                }
            }
            if (!z2) {
                TLRPC.TL_savedReactionTag tL_savedReactionTag2 = new TLRPC.TL_savedReactionTag();
                tL_savedReactionTag2.reaction = l79Var2.g();
                if (!TextUtils.isEmpty(str)) {
                    tL_savedReactionTag2.title = str;
                }
                tL_savedReactionTag2.count = 1;
                tL_messages_savedReactionsTags.tags.add(tL_savedReactionTag2);
                z = true;
            }
            if (z) {
                TLRPC.TL_messages_updateSavedReactionTag tL_messages_updateSavedReactionTag = new TLRPC.TL_messages_updateSavedReactionTag();
                tL_messages_updateSavedReactionTag.reaction = l79Var2.g();
                if (!TextUtils.isEmpty(str)) {
                    tL_messages_updateSavedReactionTag.flags |= 1;
                    tL_messages_updateSavedReactionTag.title = str;
                }
                getConnectionsManager().sendRequest(tL_messages_updateSavedReactionTag, null);
                Collections.sort(tL_messages_savedReactionsTags.tags, new cb6(this, (byte) 19));
                long j4 = 0;
                int i9 = 0;
                while (i9 < tL_messages_savedReactionsTags.tags.size()) {
                    TLRPC.TL_savedReactionTag tL_savedReactionTag3 = tL_messages_savedReactionsTags.tags.get(i9);
                    if (tL_savedReactionTag3.count <= 0) {
                        j = j3;
                    } else {
                        TLRPC.Reaction reaction = tL_savedReactionTag3.reaction;
                        int i10 = -1;
                        j = j3;
                        int i11 = 16;
                        if (reaction instanceof TLRPC.TL_reactionEmoji) {
                            String substring = Utilities.a(((TLRPC.TL_reactionEmoji) reaction).emoticon).substring(i7, 16);
                            int length = substring.length();
                            if (length != 0) {
                                if (substring.charAt(i7) == '+' && length > i) {
                                    i5 = i;
                                } else {
                                    i5 = i7;
                                }
                                long j5 = j4;
                                long j6 = j;
                                while (i5 < length) {
                                    int digit = Character.digit(substring.charAt(i5), 16);
                                    if (digit != i10) {
                                        if (j6 >= j && j6 <= 1152921504606846975L && (i6 != 0 || digit <= 15)) {
                                            j6 = (j6 << 4) + digit;
                                            i5++;
                                            i = i;
                                            substring = substring;
                                            i10 = -1;
                                        } else {
                                            throw new NumberFormatException("Too large for unsigned long: ".concat(substring.toString()));
                                        }
                                    } else {
                                        throw new NumberFormatException(substring.toString());
                                    }
                                }
                                i2 = i;
                                j2 = iu6.r(j5, j6);
                            } else {
                                throw new NumberFormatException("empty string");
                            }
                        } else {
                            long j7 = j4;
                            i2 = i;
                            if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
                                j2 = iu6.r(j7, ((TLRPC.TL_reactionCustomEmoji) reaction).document_id);
                            } else {
                                j2 = j7;
                            }
                        }
                        if ((tL_savedReactionTag3.flags & i2) != 0 && (str2 = tL_savedReactionTag3.title) != null) {
                            String substring2 = Utilities.a(str2).substring(0, 16);
                            int length2 = substring2.length();
                            if (length2 != 0) {
                                if (substring2.charAt(0) == '+' && length2 > i2) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                long j8 = j;
                                while (i3 < length2) {
                                    int digit2 = Character.digit(substring2.charAt(i3), i11);
                                    if (digit2 != -1) {
                                        if (j8 >= j && j8 <= 1152921504606846975L && (i4 != 0 || digit2 <= 15)) {
                                            j8 = (j8 << 4) + digit2;
                                            i3++;
                                            substring2 = substring2;
                                            i11 = 16;
                                        } else {
                                            throw new NumberFormatException("Too large for unsigned long: ".concat(substring2.toString()));
                                        }
                                    } else {
                                        throw new NumberFormatException(substring2.toString());
                                    }
                                }
                                j2 = iu6.r(j2, j8);
                            } else {
                                throw new NumberFormatException("empty string");
                            }
                        }
                        j4 = iu6.r(j2, tL_savedReactionTag3.count);
                    }
                    i9++;
                    j3 = j;
                    i7 = 0;
                    i = 1;
                }
                tL_messages_savedReactionsTags.hash = j4;
                I4(j3, tL_messages_savedReactionsTags);
                getNotificationCenter().k(op7.i3, Long.valueOf(j3));
            }
        }
    }

    public final void x5() {
        int intValue;
        long longValue;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        ConcurrentHashMap concurrentHashMap = this.g4;
        Iterator it = concurrentHashMap.keySet().iterator();
        Long l = null;
        while (it.hasNext()) {
            if (((Integer) concurrentHashMap.get(it.next())).intValue() > currentTimeMillis) {
                if (l == null) {
                    longValue = Long.MAX_VALUE;
                } else {
                    longValue = l.longValue();
                }
                l = Long.valueOf(Math.min(longValue, intValue - currentTimeMillis));
            } else {
                it.remove();
            }
        }
        if (l != null) {
            long longValue2 = l.longValue() + 2;
            long j = currentTimeMillis;
            if (j + longValue2 != this.e4 + this.d4) {
                hm.r(this.f4);
                this.e4 = j;
                this.d4 = longValue2;
                oa7 oa7Var = new oa7(this, (byte) 9);
                this.f4 = oa7Var;
                hm.d3(oa7Var, longValue2 * 1000);
                return;
            }
            return;
        }
        oa7 oa7Var2 = this.f4;
        if (oa7Var2 != null) {
            this.e4 = -1L;
            this.d4 = -1L;
            hm.r(oa7Var2);
        }
    }

    public final void y(long j, int i, long j2) {
        zj6 zj6Var;
        zj6 zj6Var2;
        if (i >= 0) {
            zj6[] zj6VarArr = this.Z;
            if (i < zj6VarArr.length && (zj6Var = zj6VarArr[i]) != null && (zj6Var2 = (zj6) zj6Var.f(j)) != null) {
                zj6Var2.l(j2);
                if (zj6Var2.m() == 0) {
                    zj6Var.l(j);
                }
            }
        }
    }

    public final Long y1() {
        if (this.P3 == null && !this.e5) {
            this.e5 = true;
            getConnectionsManager().sendRequest(new TLRPC.TL_messages_getPaidReactionPrivacy(), null);
        }
        return this.P3;
    }

    public final boolean y2() {
        gs gsVar = this.m4;
        if (gsVar.f3.f() != 0 && gsVar.g3.f() != 0) {
            return true;
        }
        return false;
    }

    public final void y3(long j, int i, long j2) {
        TLRPC.EncryptedChat b1;
        if (j2 != 0 && j != 0) {
            if ((i > 0 || i == Integer.MIN_VALUE) && fh3.B(j) && (b1 = b1(Integer.valueOf((int) (j & 4294967295L)))) != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(j2));
                getSecretChatHelper().u(b1, arrayList, null);
                if (i > 0) {
                    int currentTime = getConnectionsManager().getCurrentTime();
                    nh7 messagesStorage = getMessagesStorage();
                    messagesStorage.a.c(new ah7(messagesStorage, b1.id, arrayList, 0, currentTime, currentTime));
                }
            }
        }
    }

    public final void y4(int i, long j, ArrayList arrayList) {
        NativeByteBuffer nativeByteBuffer;
        int objectSize;
        TLRPC.TL_messages_reorderPinnedDialogs tL_messages_reorderPinnedDialogs = new TLRPC.TL_messages_reorderPinnedDialogs();
        tL_messages_reorderPinnedDialogs.folder_id = i;
        tL_messages_reorderPinnedDialogs.force = true;
        if (j == 0) {
            ArrayList X0 = X0(i);
            if (X0.isEmpty()) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            int size = X0.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) X0.get(i3);
                if (!(dialog instanceof TLRPC.TL_dialogFolder)) {
                    boolean z = dialog.pinned;
                    long j2 = dialog.id;
                    if (!z) {
                        if (j2 != this.s2) {
                            break;
                        }
                    } else {
                        arrayList2.add(Long.valueOf(j2));
                        arrayList3.add(Integer.valueOf(dialog.pinnedNum));
                        if (!fh3.B(dialog.id)) {
                            TLRPC.InputPeer k1 = k1(dialog.id);
                            TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-dialog.id));
                            if (de2.Y(N0)) {
                                TLRPC.TL_inputDialogPeerCommunity tL_inputDialogPeerCommunity = new TLRPC.TL_inputDialogPeerCommunity();
                                tL_inputDialogPeerCommunity.community = getMessagesController().i1(N0.id);
                                tL_messages_reorderPinnedDialogs.order.add(tL_inputDialogPeerCommunity);
                                objectSize = tL_inputDialogPeerCommunity.getObjectSize();
                            } else {
                                TLRPC.TL_inputDialogPeer tL_inputDialogPeer = new TLRPC.TL_inputDialogPeer();
                                tL_inputDialogPeer.peer = k1;
                                tL_messages_reorderPinnedDialogs.order.add(tL_inputDialogPeer);
                                objectSize = tL_inputDialogPeer.getObjectSize();
                            }
                            i2 += objectSize;
                        }
                    }
                }
            }
            nh7 messagesStorage = getMessagesStorage();
            messagesStorage.a.c(new ig7(messagesStorage, arrayList2, arrayList3, (byte) 1));
            NativeByteBuffer nativeByteBuffer2 = null;
            try {
                nativeByteBuffer = new NativeByteBuffer(i2 + 12);
            } catch (Exception e) {
                e = e;
            }
            try {
                nativeByteBuffer.writeInt32(16);
                nativeByteBuffer.writeInt32(i);
                nativeByteBuffer.writeInt32(tL_messages_reorderPinnedDialogs.order.size());
                int size2 = tL_messages_reorderPinnedDialogs.order.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    tL_messages_reorderPinnedDialogs.order.get(i4).serializeToStream(nativeByteBuffer);
                }
            } catch (Exception e2) {
                e = e2;
                nativeByteBuffer2 = nativeByteBuffer;
                fd4.g(e, true);
                nativeByteBuffer = nativeByteBuffer2;
                j = getMessagesStorage().A(nativeByteBuffer);
                getConnectionsManager().sendRequest(tL_messages_reorderPinnedDialogs, new h97(this, j, (byte) 7));
            }
            j = getMessagesStorage().A(nativeByteBuffer);
        } else {
            tL_messages_reorderPinnedDialogs.order = arrayList;
        }
        getConnectionsManager().sendRequest(tL_messages_reorderPinnedDialogs, new h97(this, j, (byte) 7));
    }

    public final void y5(long j, TLRPC.EmojiStatus emojiStatus) {
        int g = fh3.g(emojiStatus);
        ConcurrentHashMap concurrentHashMap = this.g4;
        if (g != 0) {
            concurrentHashMap.put(Long.valueOf(j), Integer.valueOf(g));
        } else if (!concurrentHashMap.containsKey(Long.valueOf(j))) {
            return;
        } else {
            concurrentHashMap.remove(Long.valueOf(j));
        }
        x5();
    }

    public final void z(long j, TLRPC.TL_inputChatPhoto tL_inputChatPhoto, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, na5 na5Var) {
        TLRPC.InputChatPhoto inputChatPhoto;
        TLRPC.TL_messages_editChatPhoto tL_messages_editChatPhoto;
        if (tL_inputChatPhoto != null) {
            inputChatPhoto = tL_inputChatPhoto;
        } else if (inputFile == null && inputFile2 == null && videoSize == null) {
            inputChatPhoto = new TLRPC.TL_inputChatPhotoEmpty();
        } else {
            TLRPC.TL_inputChatUploadedPhoto tL_inputChatUploadedPhoto = new TLRPC.TL_inputChatUploadedPhoto();
            if (inputFile != null) {
                tL_inputChatUploadedPhoto.file = inputFile;
                tL_inputChatUploadedPhoto.flags |= 1;
            }
            if (inputFile2 != null) {
                tL_inputChatUploadedPhoto.video = inputFile2;
                int i = tL_inputChatUploadedPhoto.flags;
                tL_inputChatUploadedPhoto.video_start_ts = d;
                tL_inputChatUploadedPhoto.flags = i | 6;
            }
            if (videoSize != null) {
                tL_inputChatUploadedPhoto.video_emoji_markup = videoSize;
                tL_inputChatUploadedPhoto.flags |= 8;
            }
            inputChatPhoto = tL_inputChatUploadedPhoto;
        }
        if (de2.S(this.currentAccount, j)) {
            TLRPC.TL_channels_editPhoto tL_channels_editPhoto = new TLRPC.TL_channels_editPhoto();
            tL_channels_editPhoto.channel = i1(j);
            tL_channels_editPhoto.photo = inputChatPhoto;
            tL_messages_editChatPhoto = tL_channels_editPhoto;
        } else {
            TLRPC.TL_messages_editChatPhoto tL_messages_editChatPhoto2 = new TLRPC.TL_messages_editChatPhoto();
            tL_messages_editChatPhoto2.chat_id = j;
            tL_messages_editChatPhoto2.photo = inputChatPhoto;
            tL_messages_editChatPhoto = tL_messages_editChatPhoto2;
        }
        getConnectionsManager().sendRequest(tL_messages_editChatPhoto, new zb7(this, tL_inputChatPhoto, fileLocation, fileLocation2, str, j, na5Var), 64);
    }

    public final TLRPC.Peer z1(long j) {
        if (j < 0) {
            long j2 = -j;
            if (de2.T(N0(Long.valueOf(j2)))) {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                tL_peerChannel.channel_id = j2;
                return tL_peerChannel;
            }
            TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
            tL_peerChat.chat_id = j2;
            return tL_peerChat;
        }
        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
        tL_peerUser.user_id = j;
        return tL_peerUser;
    }

    public final boolean z2(long j) {
        ArrayList arrayList = this.I0;
        if (!arrayList.isEmpty() && arrayList.contains(Long.valueOf(j))) {
            return true;
        }
        return false;
    }

    public final void z3(long r13, int r15, org.telegram.tgnet.TLRPC.InputChannel r16, int r17, long r18, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye7.z3(long, int, org.telegram.tgnet.TLRPC$InputChannel, int, long, boolean):void");
    }

    public final void z4(int i, long j, boolean z) {
        xza xzaVar = new xza(j, i);
        HashSet hashSet = this.f5;
        if (hashSet.contains(xzaVar)) {
            return;
        }
        hashSet.add(xzaVar);
        this.g5.add(new Pair(xzaVar, new AtomicBoolean(z)));
        oa7 oa7Var = this.h5;
        hm.r(oa7Var);
        hm.c3(oa7Var);
    }

    public final void z5(ee7 ee7Var) {
        ee7 ee7Var2;
        TLRPC.EncryptedChat b1;
        TLRPC.Chat N0;
        ArrayList arrayList = this.y;
        if (ee7Var != null) {
            ArrayList arrayList2 = ee7Var.k;
            ArrayList arrayList3 = ee7Var.l;
            arrayList2.clear();
            arrayList3.clear();
            this.s4 = ee7Var;
            try {
                Collections.sort(arrayList, this.t4);
            } catch (Exception e) {
                fd4.g(e, true);
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i);
                boolean z = dialog instanceof TLRPC.TL_dialogCommunity;
                if ((dialog instanceof TLRPC.TL_dialog) || z) {
                    long j = dialog.id;
                    if (!z || (N0 = N0(Long.valueOf(-j))) == null || N0.collapsed_in_dialogs) {
                        if (fh3.B(j) && (b1 = b1(Integer.valueOf((int) (4294967295L & j)))) != null) {
                            j = b1.user_id;
                        }
                        long j2 = j;
                        ee7Var2 = ee7Var;
                        if (ee7Var2.b(getAccountInstance(), j2, dialog, false)) {
                            if (x(dialog)) {
                                arrayList3.add(dialog);
                            }
                            arrayList2.add(dialog);
                        }
                        i++;
                        ee7Var = ee7Var2;
                    }
                }
                ee7Var2 = ee7Var;
                i++;
                ee7Var = ee7Var2;
            }
            try {
                Collections.sort(arrayList, this.u4);
            } catch (Exception unused) {
            }
        }
    }
}

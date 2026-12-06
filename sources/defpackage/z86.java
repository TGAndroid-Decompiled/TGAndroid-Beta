package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public class z86 extends rz0 implements ut7 {
    public static final int N2 = 0;
    public gd9 A2;
    public final e B2;
    public vb C2;
    public y86 D2;
    public boolean E2;
    public TLRPC.Chat F2;
    public final xm4 G2;
    public Runnable H2;
    public int I2;
    public final g61 J2;
    public int K2;
    public int L2;
    public String M2;
    public int O1;
    public boolean P1;
    public int Q1;
    public long R1;
    public TL_stories.TL_premium_boostsStatus S1;
    public di1 T1;
    public x86 U1;
    public boolean V1;
    public boolean W1;
    public qd2 X1;
    public final int Y1;
    public final ArrayList Z1;
    public boolean a2;
    public int b2;
    public int c2;
    public int d2;
    public int e2;
    public int f2;
    public int g2;
    public int h2;
    public int i2;
    public int j2;
    public int k2;
    public ArrayList l2;
    public boolean m2;
    public int n2;
    public w86 o2;
    public final HashSet p2;
    public final ArrayList q2;
    public final ArrayList r2;
    public ArrayList s2;
    public ArrayList t2;
    public ArrayList u2;
    public n86 v2;
    public final TextView w2;
    public g61 x2;
    public Runnable y2;
    public boolean z2;

    public z86(int i, int i2, nvb nvbVar, Context context, e eVar) {
        super(context, eVar, false, b1(i), nvbVar);
        this.Q1 = -1;
        this.W1 = false;
        this.Z1 = new ArrayList();
        this.c2 = -1;
        this.d2 = -1;
        this.e2 = -1;
        this.f2 = -1;
        this.g2 = -1;
        this.h2 = -1;
        this.i2 = -1;
        this.j2 = -1;
        this.k2 = -1;
        this.n2 = -1;
        this.p2 = new HashSet();
        this.q2 = new ArrayList();
        this.r2 = new ArrayList();
        this.s2 = new ArrayList();
        this.t2 = new ArrayList();
        this.u2 = new ArrayList();
        this.z2 = false;
        this.I2 = 0;
        this.L2 = -4;
        G(svb.w0(svb.h5, this.H0));
        this.K2 = this.F0;
        this.B2 = eVar;
        this.a = i2;
        this.Y1 = i;
        R0();
        s1();
        if (i == 2) {
            this.z2 = true;
            s1();
            ConnectionsManager.getInstance(this.a).sendRequest(new TLRPC.TL_channels_getAdminedPublicChannels(), new h86(this, (byte) 0));
        } else if (i == 5) {
            this.z2 = true;
            s1();
            ConnectionsManager.getInstance(this.a).sendRequest(new TLRPC.TL_channels_getInactiveChannels(), new h86(this, (byte) 2));
        }
        r1();
        if (i == 32 || c1()) {
            xm4 xm4Var = new xm4(getContext());
            this.G2 = xm4Var;
            this.c.addView(xm4Var, n0f.c(-1.0f, -1));
        }
        if (i == 18 || i == 20 || i == 24 || i == 25 || i == 26 || i == 29 || i == 22 || i == 23 || i == 21 || i == 27 || i == 28 || i == 30 || i == 35 || i == 31) {
            ((ViewGroup) this.v2.getParent()).removeView(this.v2);
            vb vbVar = this.C2;
            if (vbVar != null) {
                ((ViewGroup) vbVar.getParent()).removeView(this.C2);
            }
            this.j1.setPadding(0, 0, 0, 0);
            TextView textView = new TextView(context);
            this.w2 = textView;
            textView.setGravity(17);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setSingleLine(true);
            textView.setTextSize(1, 14.0f);
            textView.setTypeface(ul.o());
            textView.setText(this.v2.getTextView().getText());
            qwb.X(textView, svb.Hi, nvbVar);
            textView.setOnClickListener(new g86(this, (byte) 0));
            int M = ul.M(8.0f);
            int i3 = svb.Di;
            int w0 = svb.w0(i3, nvbVar);
            int i4 = svb.d6;
            int o = qo2.o(svb.w0(i4, nvbVar), 120);
            kg0 i0 = svb.i0(M, M, M, M, w0, o, o);
            mwb M2 = qwb.M(i3);
            mwb g = qwb.g(i4, 120);
            textView.setBackground(i0);
            qwb.j(textView, i0, M2, g, nvbVar);
        }
        if (i == 32) {
            ((ViewGroup) this.v2.getParent()).removeView(this.v2);
            g61 g61Var = new g61(nvbVar, context, true);
            this.J2 = g61Var;
            g61Var.k();
            g61Var.i(fg6.M0(2131753611, null), false, true);
            g61Var.setOnClickListener(new g86(this, (byte) 1));
            this.b.addView(g61Var, n0f.d(-1, 48.0f, 80, 16.0f, 2.0f, 16.0f, 12.0f));
            this.b.post(new i86(this, (byte) 3));
        }
        if (i != 19 && i != 18) {
            return;
        }
        this.b.post(new i86(this, (byte) 4));
    }

    public static y86 a1(int i, int i2) {
        ?? obj = new Object();
        obj.a = 0;
        obj.b = null;
        obj.c = null;
        obj.d = null;
        obj.e = 0;
        obj.f = 0;
        if (i == 0) {
            obj.e = qh7.s1(i2).n4.o1.f();
            obj.f = qh7.s1(i2).n4.p1.f();
            obj.a = 2131232209;
            obj.b = fg6.a0("LimitReachedPinDialogs", null, 2131748698, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = fg6.a0("LimitReachedPinDialogsPremium", null, 2131748696, Integer.valueOf(obj.f));
            obj.d = fg6.a0("LimitReachedPinDialogsLocked", null, 2131748697, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 33) {
            obj.e = qh7.s1(i2).n4.s2.f();
            obj.f = qh7.s1(i2).n4.t2.f();
            obj.a = 2131232209;
            obj.b = fg6.a0(null, null, 2131748695, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = fg6.a0(null, null, 2131748693, Integer.valueOf(obj.f));
            obj.d = fg6.a0(null, null, 2131748694, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 2) {
            obj.e = qh7.s1(i2).n4.s3.f();
            obj.f = qh7.s1(i2).n4.q1.f();
            obj.a = 2131232208;
            obj.b = fg6.a0("LimitReachedPublicLinks", null, 2131748691, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = fg6.a0("LimitReachedPublicLinksPremium", null, 2131748689, Integer.valueOf(obj.f));
            obj.d = fg6.a0("LimitReachedPublicLinksLocked", null, 2131748690, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 12) {
            obj.e = qh7.s1(i2).n4.F1.f();
            obj.f = qh7.s1(i2).n4.E3.f();
            obj.a = 2131232208;
            obj.b = fg6.a0("LimitReachedFolderLinks", null, 2131748704, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = fg6.a0("LimitReachedFolderLinksPremium", null, 2131748702, Integer.valueOf(obj.f));
            obj.d = fg6.a0("LimitReachedFolderLinksLocked", null, 2131748703, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 13) {
            obj.e = qh7.s1(i2).n4.O1.f();
            obj.f = qh7.s1(i2).n4.F3.f();
            obj.a = 2131232206;
            obj.b = fg6.a0("LimitReachedSharedFolders", null, 2131748687, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = fg6.a0("LimitReachedSharedFoldersPremium", null, 2131748685, Integer.valueOf(obj.f));
            obj.d = fg6.a0("LimitReachedSharedFoldersLocked", null, 2131748686, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 3) {
            obj.e = qh7.s1(i2).n4.k1.f();
            obj.f = qh7.s1(i2).n4.l1.f();
            obj.a = 2131232206;
            obj.b = fg6.a0("LimitReachedFolders", null, 2131748701, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = fg6.a0("LimitReachedFoldersPremium", null, 2131748699, Integer.valueOf(obj.f));
            obj.d = fg6.a0("LimitReachedFoldersLocked", null, 2131748700, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 4) {
            obj.e = qh7.s1(i2).n4.m1.f();
            obj.f = qh7.s1(i2).n4.n1.f();
            obj.a = 2131232205;
            obj.b = fg6.a0("LimitReachedChatInFolders", null, 2131748719, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = fg6.a0("LimitReachedChatInFoldersPremium", null, 2131748717, Integer.valueOf(obj.f));
            obj.d = fg6.a0("LimitReachedChatInFoldersLocked", null, 2131748718, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 5) {
            obj.e = qh7.s1(i2).n4.w3.f();
            obj.f = qh7.s1(i2).n4.x3.f();
            obj.a = 2131232207;
            obj.b = fg6.a0("LimitReachedCommunities", null, 2131748716, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = fg6.a0("LimitReachedCommunitiesPremium", null, 2131748714, Integer.valueOf(obj.f));
            obj.d = fg6.a0("LimitReachedCommunitiesLocked", null, 2131748715, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 6) {
            obj.e = 100;
            obj.f = 200;
            obj.a = 2131232206;
            obj.b = fg6.a0("LimitReachedFileSize", null, 2131748707, "2 GB", "4 GB");
            obj.c = fg6.a0("LimitReachedFileSizePremium", null, 2131748705, "4 GB");
            obj.d = fg6.a0("LimitReachedFileSizeLocked", null, 2131748706, "2 GB");
            return obj;
        } else if (i == 7) {
            obj.e = 3;
            obj.f = 4;
            obj.a = 2131232204;
            obj.b = fg6.a0("LimitReachedAccounts", null, 2131748721, 3, Integer.valueOf(obj.f));
            obj.c = fg6.a0("LimitReachedAccountsPremium", null, 2131748720, Integer.valueOf(obj.f));
            obj.d = fg6.a0("LimitReachedAccountsPremium", null, 2131748720, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 11) {
            obj.e = 0;
            obj.f = 0;
            obj.a = 2131232208;
            obj.b = fg6.a0("LimitReachedAccounts", null, 2131748721, 0, Integer.valueOf(obj.f));
            obj.c = "";
            obj.d = "";
            return obj;
        } else if (i == 14) {
            obj.e = qh7.s1(i2).n4.G1.f();
            obj.f = qh7.s1(i2).n4.H1.f();
            obj.a = 2131232210;
            obj.b = fg6.H(',', "LimitReachedStoriesCount2First", obj.e) + "\n" + fg6.H(',', "LimitReachedStoriesCount2Second", obj.f);
            obj.c = fg6.H(',', "LimitReachedStoriesCount2Premium", obj.f);
            obj.d = fg6.H(',', "LimitReachedStoriesCount2Premium", obj.e);
            return obj;
        } else if (i == 15) {
            obj.e = qh7.s1(i2).n4.K1.f();
            obj.f = qh7.s1(i2).n4.L1.f();
            obj.a = 2131232210;
            obj.b = fg6.a0("LimitReachedStoriesWeekly", null, 2131748673, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = fg6.a0("LimitReachedStoriesWeeklyPremium", null, 2131748672, Integer.valueOf(obj.f));
            obj.d = fg6.a0("LimitReachedStoriesWeeklyPremium", null, 2131748672, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 16) {
            obj.e = qh7.s1(i2).n4.M1.f();
            obj.f = qh7.s1(i2).n4.N1.f();
            obj.a = 2131232210;
            obj.b = fg6.a0("LimitReachedStoriesMonthly", null, 2131748675, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = fg6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748674, Integer.valueOf(obj.f));
            obj.d = fg6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748674, Integer.valueOf(obj.e));
            return obj;
        } else if (i != 18 && i != 32 && i != 20 && i != 24 && i != 27 && i != 28 && i != 25 && i != 30 && i != 35 && i != 29 && i != 22 && i != 23 && i != 19 && i != 21 && i != 26) {
            return obj;
        } else {
            obj.e = qh7.s1(i2).n4.M1.f();
            obj.f = qh7.s1(i2).n4.N1.f();
            obj.a = 2131231132;
            obj.b = fg6.a0("LimitReachedStoriesMonthly", null, 2131748675, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = fg6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748674, Integer.valueOf(obj.f));
            obj.d = fg6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748674, Integer.valueOf(obj.e));
            return obj;
        }
    }

    public static boolean b1(int i) {
        if (i != 0 && i != 33 && i != 3 && i != 4 && i != 6 && i != 7 && i != 12 && i != 13 && i != 14 && i != 15 && i != 16) {
            return false;
        }
        return true;
    }

    public static String g1(int i) {
        switch (i) {
            case 0:
                return "double_limits__dialog_pinned";
            case 1:
            case 7:
            case 11:
            default:
                return null;
            case 2:
                return "double_limits__channels_public";
            case 3:
                return "double_limits__dialog_filters";
            case 4:
                return "double_limits__dialog_filters_chats";
            case 5:
                return "double_limits__channels";
            case 6:
                return "double_limits__upload_max_fileparts";
            case 8:
                return "double_limits__caption_length";
            case 9:
                return "double_limits__saved_gifs";
            case 10:
                return "double_limits__stickers_faved";
            case 12:
                return "double_limits__chatlist_invites";
            case 13:
                return "double_limits__chatlists_joined";
        }
    }

    public static void i1(e eVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, di1 di1Var, long j, boolean z) {
        if (tL_premium_boostsStatus != null && di1Var != null && eVar.getContext() != null) {
            z86 z86Var = new z86(32, eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getContext(), eVar);
            z86Var.m1(di1Var);
            z86Var.l1(tL_premium_boostsStatus, true);
            z86Var.n1(j);
            if (z) {
                eVar.showDialog(z86Var);
            } else {
                z86Var.show();
            }
        }
    }

    @Override
    public final be9 B0(ce9 ce9Var) {
        return new r86(this);
    }

    @Override
    public final CharSequence E0() {
        int i = this.Y1;
        if (i != 11) {
            if (i != 34) {
                if (i != 35) {
                    int i2 = 2131753611;
                    switch (i) {
                        case 18:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                            return fg6.M0(2131743471, null);
                        case 19:
                        case 30:
                            if (!d1()) {
                                i2 = 2131753649;
                            }
                            return fg6.M0(i2, null);
                        case 31:
                            return fg6.M0(2131753586, null);
                        case 32:
                            return fg6.M0(2131753611, null);
                        default:
                            return fg6.M0(2131748722, null);
                    }
                }
                return fg6.M0(2131743471, null);
            }
            return fg6.M0(2131752596, null);
        }
        return fg6.M0(2131752366, null);
    }

    @Override
    public final void K0(kua kuaVar) {
        int i;
        Context context = kuaVar.getContext();
        g61 g61Var = new g61(this.H0, context, true);
        this.x2 = g61Var;
        g61Var.setFlickeringLoading(true);
        this.x2.i(fg6.M0(2131753650, null), false, true);
        this.x2.setOnClickListener(new g86(this, (byte) 2));
        n86 n86Var = new n86(this, context, this.H0);
        this.v2 = n86Var;
        b7f.b(n86Var, 0.02f, 1.2f);
        if (!this.o1 && (i = this.Y1) != 18 && i != 20 && i != 24 && i != 25 && i != 26 && i != 29 && i != 22 && i != 23 && i != 21 && i != 27 && i != 28 && i != 30 && i != 35) {
            vb vbVar = new vb((byte) 20, context, this);
            this.C2 = vbVar;
            qwb.h(svb.h5, this.H0, vbVar);
            kuaVar.addView(this.C2, n0f.d(-1, 72.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        n86 n86Var2 = this.v2;
        float f = (this.s0 / ul.p) + 16.0f;
        kuaVar.addView(n86Var2, n0f.d(-1, 48.0f, 80, f, 0.0f, f, 12.0f));
        int M = ul.M(72.0f);
        ce9 ce9Var = this.j1;
        ce9Var.setPadding(0, 0, 0, M);
        ce9Var.setClipToPadding(false);
        ce9Var.setClipChildren(false);
        ce9Var.setOnItemClickListener(new hk4(this, (byte) 9));
        ce9Var.setOnItemLongClickListener(new k86(this, (byte) 2));
        this.v2.w.setOnClickListener(new hy5(this, context, (byte) 4));
        this.v2.h.setOnClickListener(new g86(this, (byte) 3));
        this.A2 = new gd9(ce9Var, true);
    }

    public final void T0(final af6 af6Var, boolean z) {
        if (af6Var.a() && !z) {
            return;
        }
        af6Var.setLoading(true);
        qh7.s1(this.a).G0();
        long j = this.R1;
        int i = this.T1.g;
        ro0.a(-j, Arrays.asList(Integer.valueOf(i)), new mkc(this) {
            public final z86 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r3;
                af6 af6Var2 = af6Var;
                z86 z86Var = this.b;
                switch (b) {
                    case 0:
                        qh7.s1(z86Var.a).G0().a(z86Var.R1, new yt(z86Var, af6Var2, (TL_stories.TL_premium_myBoosts) obj, (byte) 25));
                        return;
                    default:
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                        if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            int intValue = Utilities.z(tL_error.text).intValue();
                            if (intValue <= 5) {
                                ul.f3(new j86(z86Var, af6Var2, (byte) 1), intValue * 1000);
                                return;
                            }
                            bo0.g(intValue);
                        }
                        af6Var2.setLoading(false);
                        return;
                }
            }
        }, new mkc(this) {
            public final z86 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r3;
                af6 af6Var2 = af6Var;
                z86 z86Var = this.b;
                switch (b) {
                    case 0:
                        qh7.s1(z86Var.a).G0().a(z86Var.R1, new yt(z86Var, af6Var2, (TL_stories.TL_premium_myBoosts) obj, (byte) 25));
                        return;
                    default:
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                        if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            int intValue = Utilities.z(tL_error.text).intValue();
                            if (intValue <= 5) {
                                ul.f3(new j86(z86Var, af6Var2, (byte) 1), intValue * 1000);
                                return;
                            }
                            bo0.g(intValue);
                        }
                        af6Var2.setLoading(false);
                        return;
                }
            }
        });
    }

    public final void U0() {
        if (this.x2.isAttachedToWindow()) {
            T0(this.x2, false);
            return;
        }
        g61 g61Var = this.J2;
        if (g61Var != null && g61Var.isAttachedToWindow()) {
            T0(g61Var, false);
        } else {
            T0(this.v2, false);
        }
    }

    public int V0() {
        return 0;
    }

    public final String W0() {
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.S1;
        if (tL_premium_boostsStatus != null && !TextUtils.isEmpty(tL_premium_boostsStatus.boost_url)) {
            return this.S1.boost_url;
        }
        int i = this.a;
        long j = this.R1;
        qh7 s1 = qh7.s1(i);
        long j2 = -j;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(j2));
        if (!TextUtils.isEmpty(se2.K(M0, false))) {
            return "https://t.me/boost/" + se2.K(M0, false);
        }
        return ez6.n(j2, "https://t.me/boost/?c=");
    }

    public final String X0(boolean z) {
        String str;
        boolean z2;
        int i;
        int i2;
        String str2;
        if (this.Y1 == 32) {
            TLRPC.Chat Z0 = Z0();
            TLRPC.ChatFull N0 = qh7.s1(this.a).N0(-this.R1);
            int max = Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0);
            if (Z0 == null) {
                str2 = "";
            } else {
                str2 = Z0.title;
            }
            return fg6.G(max, "BoostingRemoveRestrictionsSubtitle", str2);
        }
        TLRPC.Chat M0 = qh7.s1(this.a).M0(Long.valueOf(-this.R1));
        if (M0 == null) {
            if (d1()) {
                i2 = 2131754872;
            } else {
                i2 = 2131754900;
            }
            str = fg6.M0(i2, null);
        } else {
            str = M0.title;
        }
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.S1;
        if (tL_premium_boostsStatus.boosts == tL_premium_boostsStatus.current_level_boosts) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = 2131752317;
        if (e1() && this.S1.next_level_boosts != 0 && z) {
            if (d1()) {
                i3 = 2131749167;
            }
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.S1;
            int i4 = tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts;
            return fg6.a0(null, null, i3, str, fg6.G(i4, "MoreBoosts", Integer.valueOf(i4)));
        }
        int i5 = 2131752416;
        if (z2 && this.T1.d) {
            if (this.S1.level == 1) {
                if (d1()) {
                    i = 2131749240;
                } else {
                    i = 2131752417;
                }
                return fg6.a0(null, null, i, new Object[0]);
            }
            if (d1()) {
                i5 = 2131749239;
            }
            return fg6.a0(null, null, i5, Integer.valueOf(this.S1.level), fg6.G(this.S1.level, "BoostStories", new Object[0]));
        }
        boolean z3 = this.T1.d;
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus3 = this.S1;
        if (z3) {
            if (tL_premium_boostsStatus3.level == 0) {
                if (d1()) {
                    i3 = 2131749167;
                }
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus4 = this.S1;
                int i6 = tL_premium_boostsStatus4.next_level_boosts - tL_premium_boostsStatus4.boosts;
                return fg6.a0(null, null, i3, str, fg6.G(i6, "MoreBoosts", Integer.valueOf(i6)));
            } else if (tL_premium_boostsStatus3.next_level_boosts == 0) {
                if (d1()) {
                    i5 = 2131749239;
                }
                return fg6.a0(null, null, i5, Integer.valueOf(this.S1.level), fg6.G(this.S1.level + 1, "BoostStories", new Object[0]));
            } else {
                if (d1()) {
                    i3 = 2131749167;
                }
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus5 = this.S1;
                int i7 = tL_premium_boostsStatus5.next_level_boosts - tL_premium_boostsStatus5.boosts;
                return fg6.a0(null, null, i3, str, fg6.G(i7, "MoreBoosts", Integer.valueOf(i7)));
            }
        } else if (tL_premium_boostsStatus3.level == 0) {
            if (d1()) {
                i3 = 2131749167;
            }
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus6 = this.S1;
            int i8 = tL_premium_boostsStatus6.next_level_boosts - tL_premium_boostsStatus6.boosts;
            return fg6.a0(null, null, i3, str, fg6.G(i8, "MoreBoosts", Integer.valueOf(i8)));
        } else if (tL_premium_boostsStatus3.next_level_boosts == 0) {
            if (d1()) {
                i5 = 2131749239;
            }
            return fg6.a0(null, null, i5, Integer.valueOf(this.S1.level), fg6.G(this.S1.level + 1, "BoostStories", new Object[0]));
        } else {
            if (d1()) {
                i3 = 2131749167;
            }
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus7 = this.S1;
            int i9 = tL_premium_boostsStatus7.next_level_boosts - tL_premium_boostsStatus7.boosts;
            return fg6.a0(null, null, i3, str, fg6.G(i9, "MoreBoosts", Integer.valueOf(i9)));
        }
    }

    public final String Y0() {
        int i;
        int i2;
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.S1;
        if (tL_premium_boostsStatus.next_level_boosts == 0) {
            return fg6.a0("BoostsMaxLevelReached", null, 2131753144, new Object[0]);
        }
        int i3 = 2131753649;
        if (tL_premium_boostsStatus.level > 0 && !this.T1.d) {
            if (d1()) {
                i3 = 2131753611;
            }
            return fg6.M0(i3, null);
        }
        boolean z = this.V1;
        int i4 = this.Y1;
        if (z) {
            if (i4 == 32) {
                if (d1()) {
                    i3 = 2131753611;
                }
                return fg6.M0(i3, null);
            }
            TLRPC.Chat M0 = qh7.s1(this.a).M0(Long.valueOf(-this.R1));
            if (this.T1.d) {
                return fg6.a0("YouBoostedChannel2", null, 2131742340, M0.title);
            }
            if (d1()) {
                i3 = 2131753611;
            }
            return fg6.M0(i3, null);
        } else if (i4 == 32) {
            if (d1()) {
                i3 = 2131753611;
            }
            return fg6.M0(i3, null);
        } else if (this.T1.d) {
            if (d1()) {
                i2 = 2131742339;
            } else {
                i2 = 2131742341;
            }
            return fg6.M0(i2, null);
        } else {
            if (d1()) {
                i = 2131753513;
            } else {
                i = 2131753514;
            }
            return fg6.M0(i, null);
        }
    }

    public final TLRPC.Chat Z0() {
        return qh7.s1(this.a).M0(Long.valueOf(-this.R1));
    }

    public final boolean c1() {
        int i = this.Y1;
        if (i != 19 && i != 18 && i != 20 && i != 24 && i != 25 && i != 26 && i != 29 && i != 22 && i != 27 && i != 28 && i != 23 && i != 30 && i != 35) {
            return false;
        }
        return true;
    }

    public final boolean d1() {
        return !se2.V(qh7.s1(this.a).M0(Long.valueOf(-this.R1)));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        TLRPC.ChatFull N0;
        e eVar;
        e eVar2;
        if (i == yt7.Y2) {
            TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            e eVar3 = this.n1;
            e lastFragment = eVar3.getParentLayout().getLastFragment();
            e eVar4 = null;
            if (lastFragment instanceof ma2) {
                List fragmentStack = eVar3.getParentLayout().getFragmentStack();
                if (fragmentStack.size() >= 2) {
                    eVar = (e) iq1.o(2, fragmentStack);
                } else {
                    eVar = null;
                }
                if (fragmentStack.size() >= 3) {
                    eVar2 = (e) iq1.o(3, fragmentStack);
                } else {
                    eVar2 = null;
                }
                if (fragmentStack.size() >= 4) {
                    eVar4 = (e) iq1.o(4, fragmentStack);
                }
                if (eVar instanceof za2) {
                    ((ActionBarLayout) eVar3.getParentLayout()).c0(eVar, false);
                }
                dismiss();
                if (booleanValue) {
                    if (eVar2 instanceof ProfileActivity) {
                        ((ActionBarLayout) eVar3.getParentLayout()).c0(eVar2, false);
                    }
                    lastFragment.finishFragment();
                    bo0.f(eVar4, chat, true);
                    return;
                }
                lastFragment.finishFragment();
                bo0.f(eVar2, chat, false);
            } else if ((lastFragment instanceof gw1) && booleanValue) {
                bo0.f(lastFragment, chat, true);
            } else if ((lastFragment instanceof dj1) && booleanValue) {
                List fragmentStack2 = eVar3.getParentLayout().getFragmentStack();
                ArrayList arrayList = new ArrayList();
                for (int size = fragmentStack2.size() - 2; size >= 0; size--) {
                    e eVar5 = (e) fragmentStack2.get(size);
                    if (!(eVar5 instanceof gw1) && !(eVar5 instanceof xl3)) {
                        arrayList.add(eVar5);
                    } else {
                        eVar4 = eVar5;
                        break;
                    }
                }
                if (eVar4 != null) {
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        ((ActionBarLayout) eVar3.getParentLayout()).c0((e) obj, false);
                    }
                    eVar3.finishFragment();
                    dismiss();
                    bo0.f(eVar4, chat, true);
                }
            } else {
                kjb kjbVar = kjb.H2;
                if (booleanValue) {
                    if (kjbVar != null && kjbVar.d) {
                        gw1 ga = gw1.ga(-chat.id);
                        LaunchActivity.Q().presentFragment(ga, false, false);
                        kjb.w();
                        dismiss();
                        bo0.f(ga, chat, true);
                        return;
                    }
                    List fragmentStack3 = eVar3.getParentLayout().getFragmentStack();
                    if (fragmentStack3.size() >= 2) {
                        eVar4 = (e) iq1.o(2, fragmentStack3);
                    }
                    eVar3.finishFragment();
                    dismiss();
                    if (eVar4 instanceof gw1) {
                        bo0.f(eVar4, chat, true);
                    }
                } else if (kjbVar != null && kjbVar.d) {
                    gw1 ga2 = gw1.ga(-chat.id);
                    LaunchActivity.Q().presentFragment(ga2, false, false);
                    kjb.w();
                    dismiss();
                    bo0.f(ga2, chat, false);
                } else {
                    dismiss();
                    bo0.f(LaunchActivity.Q(), chat, false);
                }
            }
        } else if (i == yt7.X2) {
            TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) objArr[0];
            int intValue = ((Integer) objArr[1]).intValue();
            int intValue2 = ((Integer) objArr[2]).intValue();
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) objArr[3];
            if (tL_premium_boostsStatus != null && this.T1 != null) {
                this.S1.boosts += intValue;
                if (this.Y1 == 32 && (N0 = qh7.s1(this.a).N0(-this.R1)) != null) {
                    N0.boosts_applied += intValue;
                }
                f1();
                l1(tL_premium_boostsStatus, this.V1);
                di1 di1Var = this.T1;
                if (this.S1.next_level_boosts <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                di1Var.m = z;
                di1Var.l = true;
                di1Var.a(tL_premium_myBoosts);
                if (h1()) {
                    z31 Q = new h41(this.c, this.H0).Q(2131624052, 30, fg6.G(intValue, "BoostingReassignedFromPlural", fg6.G(intValue2, "BoostingFromOtherChannel", new Object[0])));
                    Q.j = 4000;
                    Q.k(true);
                }
            }
        } else if (i == yt7.W2) {
            dismiss();
        }
    }

    public final boolean e1() {
        if (c1() && se2.N(Z0())) {
            return true;
        }
        return false;
    }

    public final void f1() {
        int i;
        w86 w86Var = this.o2;
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.S1;
        int i2 = tL_premium_boostsStatus.boosts;
        int i3 = tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.current_level_boosts;
        w86Var.b++;
        w86Var.a = t1f.a((i2 - i) / i3, 0.0f, 1.0f);
        w86Var.a0 = true;
        w86Var.b0 = w86Var.n;
        w86Var.j(i2, true);
        w86Var.J.requestLayout();
        w86Var.requestLayout();
    }

    public final boolean h1() {
        int f;
        int i;
        int f2;
        int i2;
        int f3;
        int i3;
        int i4;
        int f4;
        int i5;
        int f5;
        int i6;
        int i7;
        int i8;
        yt7 f6 = yt7.f(this.a);
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.S1;
        di1 di1Var = this.T1;
        di1Var.getClass();
        di1 di1Var2 = new di1();
        di1Var2.a = di1Var.a;
        di1Var2.b = di1Var.b;
        di1Var2.c = di1Var.c;
        di1Var2.d = di1Var.d;
        di1Var2.e = di1Var.e;
        di1Var2.g = di1Var.g;
        di1Var2.h = di1Var.h;
        di1Var2.i = di1Var.i;
        di1Var2.j = di1Var.j;
        di1Var2.k = di1Var.k;
        di1Var2.m = di1Var.m;
        f6.m(yt7.s3, tL_premium_boostsStatus, di1Var2, Long.valueOf(this.R1));
        g61 g61Var = this.J2;
        if (g61Var != null) {
            TLRPC.ChatFull N0 = qh7.s1(this.a).N0(-this.R1);
            int max = Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0);
            if (max == 0) {
                yt7.f(this.a).m(yt7.r3, new Object[0]);
                dismiss();
                return false;
            }
            g61Var.c(max, true);
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition(new j7((byte) 2));
        transitionSet.setOrdering(0);
        TransitionManager.beginDelayedTransition(this.U1, transitionSet);
        x86 x86Var = this.U1;
        pn0 pn0Var = x86Var.c;
        int indexOfChild = x86Var.indexOfChild(x86Var.b);
        z86 z86Var = x86Var.e;
        if (z86Var.V1) {
            int indexOfChild2 = x86Var.indexOfChild(x86Var.d);
            x86Var.removeView(x86Var.d);
            x86Var.d.removeView(x86Var.a);
            x86Var.d.removeView(pn0Var);
            LinearLayout linearLayout = new LinearLayout(x86Var.getContext());
            x86Var.d = linearLayout;
            linearLayout.setOrientation(0);
            x86Var.d.setWeightSum(1.0f);
            x86Var.d.addView(x86Var.a, n0f.p(-2, -2, 1.0f, 0));
            x86Var.d.addView(pn0Var, n0f.t(-2, -2, 48, 0, 2, 0, 0));
            x86Var.addView(x86Var.d, indexOfChild2, n0f.t(-2, -2, 1, 25, 22, 12, 9));
        } else {
            int indexOfChild3 = x86Var.indexOfChild(x86Var.a);
            x86Var.removeView(x86Var.a);
            TextView textView = new TextView(x86Var.getContext());
            x86Var.a = textView;
            textView.setTypeface(ul.o());
            x86Var.a.setTextSize(1, 20.0f);
            qwb.X(x86Var.a, svb.G6, z86Var.H0);
            x86Var.a.setGravity(17);
            x86Var.addView(x86Var.a, indexOfChild3, n0f.t(-2, -2, 1, 0, 22, 0, 0));
        }
        x86Var.removeView(x86Var.b);
        TextView textView2 = new TextView(x86Var.getContext());
        x86Var.b = textView2;
        textView2.setTextSize(1, 14.0f);
        TextView textView3 = x86Var.b;
        textView3.setLineSpacing(textView3.getLineSpacingExtra(), x86Var.b.getLineSpacingMultiplier() * 1.1f);
        x86Var.b.setGravity(1);
        qwb.X(x86Var.b, svb.G6, z86Var.H0);
        x86Var.addView(x86Var.b, indexOfChild, n0f.t(-2, -2, 1, 24, -2, 24, 17));
        this.U1.a.setText(Y0());
        TextView textView4 = this.U1.b;
        yr yrVar = qh7.s1(this.a).n4;
        boolean d1 = d1();
        int i9 = this.Y1;
        String str = null;
        if (i9 == 20) {
            if (d1) {
                i8 = 2131749165;
            } else {
                i8 = 2131752314;
            }
            str = fg6.a0(null, null, i8, Integer.valueOf(V0()));
        } else if (i9 == 24) {
            if (d1) {
                i7 = 2131749161;
            } else {
                i7 = 2131752311;
            }
            str = fg6.a0(null, null, i7, Integer.valueOf(V0()));
        } else if (i9 == 29) {
            str = fg6.a0(null, null, 2131749164, Integer.valueOf(yrVar.o2.f()));
        } else if (i9 == 30) {
            str = fg6.a0(null, null, 2131752308, Integer.valueOf(yrVar.e2.f()));
        } else if (i9 == 35) {
            str = fg6.a0(null, null, 2131752315, Integer.valueOf(yrVar.f2.f()));
        } else if (i9 == 25) {
            if (d1) {
                f5 = yrVar.n2.f();
                i6 = 2131749162;
            } else {
                f5 = yrVar.i2.f();
                i6 = 2131752312;
            }
            str = fg6.a0(null, null, i6, Integer.valueOf(f5));
        } else if (i9 == 26) {
            if (d1) {
                f4 = yrVar.n2.f();
                i5 = 2131749157;
            } else {
                f4 = yrVar.i2.f();
                i5 = 2131752306;
            }
            str = fg6.a0(null, null, i5, Integer.valueOf(f4));
        } else if (i9 == 27) {
            if (d1) {
                i4 = 2131749159;
            } else {
                i4 = 2131752309;
            }
            str = fg6.a0(null, null, i4, Integer.valueOf(yrVar.g2.f()));
        } else if (i9 == 28) {
            if (d1) {
                f3 = yrVar.p2.f();
                i3 = 2131749160;
            } else {
                f3 = yrVar.h2.f();
                i3 = 2131752310;
            }
            str = fg6.a0(null, null, i3, Integer.valueOf(f3));
        } else if (i9 == 22) {
            if (d1) {
                f2 = yrVar.m2.f();
                i2 = 2131749158;
            } else {
                f2 = yrVar.q2.f();
                i2 = 2131752307;
            }
            str = fg6.a0(null, null, i2, Integer.valueOf(f2));
        } else if (i9 == 23) {
            if (d1) {
                f = yrVar.j2.f();
                i = 2131749163;
            } else {
                f = yrVar.r2.f();
                i = 2131752313;
            }
            str = fg6.a0(null, null, i, Integer.valueOf(f));
        }
        if (str == null) {
            str = X0(false);
        }
        textView4.setText(ul.U2(str));
        q1();
        xm4 xm4Var = this.G2;
        xm4Var.c(false);
        try {
            xm4Var.performHapticFeedback(3);
        } catch (Exception unused) {
        }
        this.U1.c.a(this.T1.i, true);
        this.j1.C0(0);
        if (i9 == 32) {
            this.U1.c.setVisibility(8);
        }
        return true;
    }

    public final void j1(ArrayList arrayList) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String G = fg6.G(arrayList.size(), "RevokeLinks", new Object[0]);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = G;
        if (arrayList.size() == 1) {
            TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(0);
            boolean z = this.m2;
            int i = this.a;
            if (z) {
                wdVar.U = ul.U2(fg6.a0("RevokeLinkAlertChannel", null, 2131745693, qh7.s1(i).P2 + "/" + se2.K(chat, false), chat.title));
            } else {
                wdVar.U = ul.U2(fg6.a0("RevokeLinkAlert", null, 2131745694, qh7.s1(i).P2 + "/" + se2.K(chat, false), chat.title));
            }
        } else if (this.m2) {
            wdVar.U = ul.U2(fg6.a0("RevokeLinksAlertChannel", null, 2131745690, new Object[0]));
        } else {
            wdVar.U = ul.U2(fg6.a0("RevokeLinksAlert", null, 2131745691, new Object[0]));
        }
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        alertDialog$Builder.j(fg6.M0(2131745696, null), new c64(this, arrayList, (byte) 17));
        wdVar.show();
        TextView textView = (TextView) wdVar.f(-1);
        if (textView != null) {
            qwb.X(textView, svb.q7, this.H0);
        }
    }

    public final void k1(HashMap hashMap) {
        String str;
        long longValue;
        ArrayList arrayList;
        HashMap hashMap2 = hashMap;
        if (!TextUtils.isEmpty(this.M2)) {
            str = this.M2;
        } else {
            TLRPC.ChatFull N0 = qh7.s1(this.a).N0(this.F2.id);
            if (N0 == null) {
                dismiss();
                return;
            } else if (this.F2.username != null) {
                str = "@" + this.F2.username;
            } else {
                TLRPC.TL_chatInviteExported tL_chatInviteExported = N0.exported_invite;
                if (tL_chatInviteExported != null) {
                    str = tL_chatInviteExported.link;
                } else {
                    dismiss();
                    return;
                }
            }
        }
        String str2 = str;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        HashSet hashSet = this.p2;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            TLRPC.User user = (TLRPC.User) it.next();
            long M1 = qh7.s1(this.a).M1(user.id);
            if (M1 <= 0) {
                M1 = ai3.j(qh7.s1(this.a).P2(user.id));
            }
            if (M1 >= 0) {
                arrayList = arrayList2;
            } else {
                arrayList = arrayList3;
            }
            arrayList.add(user);
        }
        int i = 0;
        boolean z = true;
        if (hashMap2 == null && !arrayList2.isEmpty()) {
            ArrayList arrayList4 = new ArrayList();
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                arrayList4.add(Long.valueOf(((TLRPC.User) obj).id));
            }
            xj.Z(this.a, arrayList4, 1, new cm3(this, (byte) 21));
            return;
        }
        Iterator it2 = hashSet.iterator();
        boolean z2 = false;
        while (it2.hasNext()) {
            TLRPC.User user2 = (TLRPC.User) it2.next();
            if (hashMap2 == null) {
                longValue = 0;
            } else {
                longValue = ((Long) hashMap2.get(Long.valueOf(user2.id))).longValue();
            }
            boolean z3 = z;
            Iterator it3 = it2;
            tea b = tea.b(str2, user2.id, null, null, null, true, null, null, null, false, 0, 0, null, false);
            b.Q = longValue;
            vea.B(this.a).q0(b);
            if (b.Q > 0) {
                z2 = z3;
            }
            hashMap2 = hashMap;
            z = z3;
            it2 = it3;
        }
        if (!z2) {
            ul.e3(new i86(this, (byte) 2));
        }
        dismiss();
    }

    @Override
    public final void l0() {
        int w0;
        super.l0();
        try {
            if (this.E0 < 0 && this.F0 == this.K2 && (w0 = svb.w0(svb.h5, this.H0)) != this.F0) {
                this.F0 = w0;
                this.K2 = w0;
                t0(w0);
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void l1(TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, boolean z) {
        this.S1 = tL_premium_boostsStatus;
        this.V1 = z;
        s1();
    }

    public final void m1(di1 di1Var) {
        this.T1 = di1Var;
        q1();
        r1();
    }

    public final void n1(long j) {
        this.R1 = j;
        s1();
    }

    public final void o1(TLRPC.Chat chat, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, String str) {
        boolean z;
        this.F2 = chat;
        this.M2 = str;
        if (TextUtils.isEmpty(str) && !se2.y(3, chat)) {
            z = false;
        } else {
            z = true;
        }
        this.P1 = z;
        this.s2 = new ArrayList(arrayList);
        this.t2 = arrayList2;
        this.u2 = arrayList3;
        HashSet hashSet = this.p2;
        hashSet.clear();
        if (this.P1) {
            ArrayList arrayList4 = this.s2;
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                TLRPC.User user = (TLRPC.User) obj;
                if (arrayList2 == null || !arrayList2.contains(Long.valueOf(user.id))) {
                    hashSet.add(user);
                }
            }
        }
        s1();
        q1();
        int i2 = this.Y1;
        if ((i2 == 11 || i2 == 34) && !qh7.s1(this.a).N3()) {
            if (((arrayList3 != null && !arrayList3.isEmpty()) || (arrayList2 != null && arrayList2.size() >= this.s2.size())) && arrayList3 != null && arrayList2 != null) {
                if ((arrayList3.size() == 1 && arrayList2.size() == 1) || arrayList2.size() >= arrayList3.size()) {
                    n86 n86Var = this.v2;
                    if (n86Var != null && n86Var.getParent() != null) {
                        ((ViewGroup) this.v2.getParent()).removeView(this.v2);
                    }
                    vb vbVar = this.C2;
                    if (vbVar != null && vbVar.getParent() != null) {
                        ((ViewGroup) this.C2.getParent()).removeView(this.C2);
                    }
                    ce9 ce9Var = this.j1;
                    if (ce9Var != null) {
                        ce9Var.setPadding(0, 0, 0, 0);
                    }
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yt7.f(this.a).b(this, yt7.Y2);
        yt7.f(this.a).b(this, yt7.X2);
        yt7.f(this.a).b(this, yt7.W2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.f(this.a).n(this, yt7.Y2);
        yt7.f(this.a).n(this, yt7.X2);
        yt7.f(this.a).n(this, yt7.W2);
    }

    public final void p1() {
        int i;
        int i2;
        int i3;
        int max;
        int i4;
        int i5;
        int i6;
        String str;
        int i7;
        String str2;
        this.l2 = new ArrayList();
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.S1;
        if (tL_premium_boostsStatus != null) {
            i = tL_premium_boostsStatus.level + 1;
        } else {
            i = 1;
        }
        if (this.Y1 == 31) {
            i = 1;
        }
        qh7 s1 = qh7.s1(this.a);
        yr yrVar = s1.n4;
        hh7 hh7Var = s1.H3;
        if (hh7Var != null) {
            i2 = hh7Var.e(d1());
        } else {
            i2 = 0;
        }
        int max2 = Math.max(10, i2);
        hh7 hh7Var2 = s1.I3;
        if (hh7Var2 != null) {
            i3 = hh7Var2.e(d1());
        } else {
            i3 = 0;
        }
        int max3 = Math.max(max2, i3);
        if (d1()) {
            max = Math.max(Math.max(Math.max(Math.max(Math.max(max3, yrVar.k2.f()), yrVar.m2.f()), yrVar.j2.f()), yrVar.n2.f()), yrVar.p2.f());
        } else {
            max = Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(max3, yrVar.g2.f()), yrVar.h2.f()), yrVar.i2.f()), yrVar.q2.f()), yrVar.r2.f()), yrVar.e2.f()), yrVar.f2.f());
        }
        ArrayList arrayList = null;
        while (i <= max) {
            boolean d1 = d1();
            ArrayList arrayList2 = new ArrayList();
            qh7 s12 = qh7.s1(this.a);
            yr yrVar2 = s12.n4;
            if (!d1 && i >= yrVar2.f2.f()) {
                arrayList2.add(t86.a(2131231826, 2131753646));
            }
            t86 b = t86.b(2131231823, i, "BoostFeatureStoriesPerDay");
            b.f = true;
            arrayList2.add(b);
            if (!d1) {
                t86 b2 = t86.b(2131231818, i, "BoostFeatureCustomReaction");
                b2.f = true;
                arrayList2.add(b2);
            }
            hh7 hh7Var3 = s12.H3;
            if (hh7Var3 != null) {
                i4 = hh7Var3.a(i, false);
            } else {
                i4 = 0;
            }
            hh7 hh7Var4 = s12.I3;
            if (hh7Var4 != null) {
                i5 = hh7Var4.a(i, d1);
            } else {
                i5 = 0;
            }
            if (!d1 && i4 > 0) {
                arrayList2.add(t86.b(2131231804, 7, "BoostFeatureNameColor"));
            }
            if (!d1 && i4 > 0) {
                arrayList2.add(t86.b(2131231812, i4, "BoostFeatureReplyColor"));
            }
            if (!d1 && i >= yrVar2.g2.f()) {
                arrayList2.add(t86.a(2131231813, 2131753619));
            }
            if (i5 > 0) {
                if (d1) {
                    str2 = "BoostFeatureProfileColorGroup";
                } else {
                    str2 = "BoostFeatureProfileColor";
                }
                arrayList2.add(t86.b(2131231805, i5, str2));
            }
            if (d1 && i >= yrVar2.o2.f()) {
                arrayList2.add(t86.a(2131231815, 2131753637));
            }
            if (d1 ? i >= yrVar2.p2.f() : i >= yrVar2.h2.f()) {
                if (d1) {
                    i7 = 2131753623;
                } else {
                    i7 = 2131753624;
                }
                arrayList2.add(t86.a(2131231806, i7));
            }
            if (d1 && i >= yrVar2.k2.f()) {
                arrayList2.add(t86.a(2131231829, 2131753614));
            }
            if (d1 ? i >= yrVar2.n2.f() : i >= yrVar2.i2.f()) {
                arrayList2.add(new t86(2131231822, 2131753633, -1, "1000+", null));
            }
            if (d1 ? i >= yrVar2.m2.f() : i >= yrVar2.q2.f()) {
                if (d1) {
                    str = "BoostFeatureBackgroundGroup";
                } else {
                    str = "BoostFeatureBackground";
                }
                arrayList2.add(t86.b(2131231830, 8, str));
            }
            if (d1 ? i >= yrVar2.j2.f() : i >= yrVar2.r2.f()) {
                if (d1) {
                    i6 = 2131753638;
                } else {
                    i6 = 2131753639;
                }
                arrayList2.add(t86.a(2131231808, i6));
            }
            if (!d1 && i >= yrVar2.e2.f()) {
                arrayList2.add(t86.a(2131231814, 2131753615));
            }
            Collections.reverse(arrayList2);
            if (arrayList != null && arrayList.size() == arrayList2.size()) {
                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                    t86 t86Var = (t86) arrayList.get(i8);
                    t86 t86Var2 = (t86) arrayList2.get(i8);
                    int i9 = t86Var.e;
                    if (t86Var2 != null && ((t86Var.f && i9 > 2) || (t86Var.a == t86Var2.a && t86Var.b == t86Var2.b && TextUtils.equals(t86Var.c, t86Var2.c) && TextUtils.equals(t86Var.d, t86Var2.d) && i9 == t86Var2.e))) {
                    }
                }
                i++;
            }
            ArrayList arrayList3 = this.l2;
            arrayList3.add(new s86(i, arrayList3.isEmpty()));
            this.l2.addAll(arrayList2);
            arrayList = arrayList2;
            i++;
        }
    }

    public final void q1() {
        int i;
        String str = null;
        if (this.a2) {
            this.v2.c(fg6.M0(2131748877, null), false, false);
            return;
        }
        int i2 = this.Y1;
        if (i2 != 19 && i2 != 32 && !e1()) {
            HashSet hashSet = this.p2;
            if (i2 != 11 && i2 != 34) {
                if (hashSet.size() > 0) {
                    if (i2 == 2) {
                        str = fg6.G(hashSet.size(), "RevokeLinks", new Object[0]);
                    } else if (i2 == 5) {
                        str = fg6.G(hashSet.size(), "LeaveCommunities", new Object[0]);
                    }
                    this.v2.c(str, true, true);
                    return;
                }
                n86 n86Var = this.v2;
                n86Var.r = false;
                n86Var.d(true);
                return;
            }
            n86 n86Var2 = this.v2;
            if (n86Var2.J == null) {
                g03 g03Var = new g03(n86Var2.getContext(), null);
                n86Var2.J = g03Var;
                g03Var.setGravity(3);
                g03 g03Var2 = n86Var2.J;
                int i3 = svb.Di;
                int i4 = svb.Hi;
                f03 f03Var = g03Var2.a;
                f03Var.v = i3;
                f03Var.w = i4;
                f03Var.b = 0.8f;
                n86Var2.setClipChildren(false);
                n86Var2.addView(n86Var2.J, n0f.e(-1, 24, 16));
            }
            if (!this.P1) {
                this.v2.c(fg6.M0(2131751999, null), true, true);
            } else {
                int size = hashSet.size();
                n86 n86Var3 = this.v2;
                if (size > 0) {
                    n86Var3.c(fg6.M0(2131745292, null), true, true);
                } else {
                    n86Var3.c(fg6.M0(2131754550, null), true, true);
                }
            }
            this.v2.J.a.c(hashSet.size(), true);
            this.v2.invalidate();
            return;
        }
        di1 di1Var = this.T1;
        boolean z = di1Var.a;
        if ((z || di1Var.b) && !di1Var.l && !di1Var.d) {
            boolean z2 = di1Var.m;
            n86 n86Var4 = this.v2;
            if (z2) {
                n86Var4.c(fg6.M0(2131747506, null), true, true);
                return;
            }
            n86Var4.r = false;
            n86Var4.d(true);
            return;
        }
        g61 g61Var = this.J2;
        if (z) {
            boolean k = ro0.k();
            n86 n86Var5 = this.v2;
            if (k) {
                n86Var5.c(fg6.M0(2131753577, null), true, true);
            } else {
                if (d1()) {
                    i = 2131753611;
                } else {
                    i = 2131753649;
                }
                n86Var5.c(fg6.M0(i, null), true, true);
            }
            this.x2.i(fg6.M0(2131753650, null), true, true);
            if (g61Var != null) {
                g61Var.i(fg6.M0(2131753611, null), true, true);
            }
        } else if (di1Var.m) {
            this.x2.i(fg6.M0(2131747506, null), true, true);
            if (g61Var != null) {
                g61Var.i(fg6.M0(2131747506, null), true, true);
            }
            this.v2.c(fg6.M0(2131747506, null), true, true);
        } else if (ro0.k()) {
            if (g61Var != null) {
                g61Var.i(fg6.M0(2131753611, null), true, true);
            }
            this.x2.i(fg6.M0(2131753650, null), true, true);
            this.v2.c(fg6.M0(2131753577, null), true, true);
        } else {
            if (g61Var != null) {
                g61Var.i(fg6.M0(2131747506, null), true, true);
            }
            this.x2.i(fg6.M0(2131747506, null), true, true);
            this.v2.c(fg6.M0(2131747506, null), true, true);
        }
    }

    public final void r1() {
        String M0;
        if (this.a2) {
            this.v2.c(fg6.M0(2131748877, null), false, false);
            return;
        }
        int i = this.Y1;
        if (i != 19 && i != 32 && !e1()) {
            if (i != 18 && i != 20 && i != 24 && i != 25 && i != 26 && i != 29 && i != 22 && i != 23 && i != 21 && i != 27 && i != 28 && i != 30 && i != 35) {
                if (!uic.h(this.a).p() && !qh7.s1(this.a).N3() && !this.E2) {
                    this.v2.f.setText(fg6.M0(2131748946, null));
                    y86 y86Var = this.D2;
                    if (y86Var != null) {
                        int i2 = y86Var.e;
                        int i3 = i2 + 1;
                        int i4 = y86Var.f;
                        if (i3 == i4) {
                            this.v2.setIcon(2131623936);
                            return;
                        }
                        if (i2 != 0 && i4 != 0) {
                            float f = i4 / i2;
                            if (f >= 1.6f && f <= 2.5f) {
                                this.v2.setIcon(2131624002);
                                return;
                            }
                        }
                        n86 n86Var = this.v2;
                        n86Var.E.p = null;
                        n86Var.G.setVisibility(8);
                        return;
                    }
                    n86 n86Var2 = this.v2;
                    n86Var2.E.p = null;
                    n86Var2.G.setVisibility(8);
                    return;
                }
                this.v2.f.setText(fg6.M0(2131747506, null));
                n86 n86Var3 = this.v2;
                n86Var3.E.p = null;
                n86Var3.G.setVisibility(8);
                return;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
            spannableStringBuilder.setSpan(new ro2(2131232112, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) fg6.M0(2131751720, null));
            this.v2.f.setText(spannableStringBuilder);
            return;
        }
        boolean k = ro0.k();
        n86 n86Var4 = this.v2;
        int i5 = 2131753649;
        if (k) {
            ir8 ir8Var = n86Var4.f;
            di1 di1Var = this.T1;
            if (di1Var != null && di1Var.d) {
                M0 = fg6.M0(2131753577, null);
            } else {
                if (d1()) {
                    i5 = 2131753611;
                }
                M0 = fg6.M0(i5, null);
            }
            ir8Var.setText(M0);
            di1 di1Var2 = this.T1;
            if (di1Var2 != null && di1Var2.m) {
                this.v2.f.setText(fg6.M0(2131747506, null));
                return;
            }
            return;
        }
        ir8 ir8Var2 = n86Var4.f;
        if (d1()) {
            i5 = 2131753611;
        }
        ir8Var2.setText(fg6.M0(i5, null));
    }

    public final void s1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z86.s1():void");
    }
}

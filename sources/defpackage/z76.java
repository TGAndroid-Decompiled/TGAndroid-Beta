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
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public class z76 extends sz0 implements ss7 {
    public static final int Q2 = 0;
    public k61 A2;
    public Runnable B2;
    public boolean C2;
    public wa9 D2;
    public final e E2;
    public wb F2;
    public y76 G2;
    public boolean H2;
    public iqb I2;
    public final zl4 J2;
    public Runnable K2;
    public int L2;
    public final k61 M2;
    public int N2;
    public int O2;
    public String P2;
    public int R1;
    public boolean S1;
    public int T1;
    public long U1;
    public osd V1;
    public vh1 W1;
    public x76 X1;
    public boolean Y1;
    public boolean Z1;
    public hc2 a2;
    public final int b2;
    public final ArrayList c2;
    public boolean d2;
    public int e2;
    public int f2;
    public int g2;
    public int h2;
    public int i2;
    public int j2;
    public int k2;
    public int l2;
    public int m2;
    public int n2;
    public ArrayList o2;
    public boolean p2;
    public int q2;
    public w76 r2;
    public final HashSet s2;
    public final ArrayList t2;
    public final ArrayList u2;
    public ArrayList v2;
    public ArrayList w2;
    public ArrayList x2;
    public p76 y2;
    public final TextView z2;

    public z76(int i, int i2, wue wueVar, Context context, e eVar) {
        super(context, eVar, false, c1(i), wueVar);
        this.T1 = -1;
        this.Z1 = false;
        this.c2 = new ArrayList();
        this.f2 = -1;
        this.g2 = -1;
        this.h2 = -1;
        this.i2 = -1;
        this.j2 = -1;
        this.k2 = -1;
        this.l2 = -1;
        this.m2 = -1;
        this.n2 = -1;
        this.q2 = -1;
        this.s2 = new HashSet();
        this.t2 = new ArrayList();
        this.u2 = new ArrayList();
        this.v2 = new ArrayList();
        this.w2 = new ArrayList();
        this.x2 = new ArrayList();
        this.C2 = false;
        this.L2 = 0;
        this.O2 = -4;
        E(ave.u0(ave.b5, this.K0));
        this.N2 = this.I0;
        this.E2 = eVar;
        this.a = i2;
        this.b2 = i;
        S0();
        t1();
        if (i == 2) {
            this.C2 = true;
            t1();
            ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod<>(), new k76(this, (byte) 0));
        } else if (i == 5) {
            this.C2 = true;
            t1();
            ConnectionsManager.getInstance(this.a).sendRequest(new ewd((byte) 19), new k76(this, (byte) 2));
        }
        s1();
        if (i == 32 || d1()) {
            zl4 zl4Var = new zl4(getContext());
            this.J2 = zl4Var;
            this.c.addView(zl4Var, g2i.c(-1.0f, -1));
        }
        if (i == 18 || i == 20 || i == 24 || i == 25 || i == 26 || i == 29 || i == 22 || i == 23 || i == 21 || i == 27 || i == 28 || i == 30 || i == 35 || i == 31) {
            ((ViewGroup) this.y2.getParent()).removeView(this.y2);
            wb wbVar = this.F2;
            if (wbVar != null) {
                ((ViewGroup) wbVar.getParent()).removeView(this.F2);
            }
            this.m1.setPadding(0, 0, 0, 0);
            TextView textView = new TextView(context);
            this.z2 = textView;
            textView.setGravity(17);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setSingleLine(true);
            textView.setTextSize(1, 14.0f);
            textView.setTypeface(pm.o());
            textView.setText(this.y2.getTextView().getText());
            bwe.X(textView, ave.Bi, wueVar);
            textView.setOnClickListener(new j76(this, (byte) 0));
            int M = pm.M(8.0f);
            int i3 = ave.xi;
            int u0 = ave.u0(i3, wueVar);
            int i4 = ave.X5;
            int p = en2.p(ave.u0(i4, wueVar), 120);
            rq9 h0 = ave.h0(M, M, M, M, u0, p, p);
            xve M2 = bwe.M(i3);
            xve g = bwe.g(i4, 120);
            textView.setBackground(h0);
            bwe.j(textView, h0, M2, g, wueVar);
        }
        if (i == 32) {
            ((ViewGroup) this.y2.getParent()).removeView(this.y2);
            k61 k61Var = new k61(wueVar, context, true);
            this.M2 = k61Var;
            k61Var.k();
            k61Var.i(rf6.M0(2131753580, null), false, true);
            k61Var.setOnClickListener(new j76(this, (byte) 1));
            this.b.addView(k61Var, g2i.d(-1, 48.0f, 80, 16.0f, 2.0f, 16.0f, 12.0f));
            this.b.post(new m76(this, (byte) 3));
        }
        if (i != 19 && i != 18) {
            return;
        }
        this.b.post(new m76(this, (byte) 4));
    }

    public static y76 b1(int i, int i2) {
        ?? obj = new Object();
        obj.a = 0;
        obj.d = null;
        obj.e = null;
        obj.f = null;
        obj.b = 0;
        obj.c = 0;
        if (i == 0) {
            obj.b = gg7.w1(i2).r4.v1.f();
            obj.c = gg7.w1(i2).r4.w1.f();
            obj.a = 2131232216;
            obj.d = rf6.a0("LimitReachedPinDialogs", null, 2131748590, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = rf6.a0("LimitReachedPinDialogsPremium", null, 2131748588, Integer.valueOf(obj.c));
            obj.f = rf6.a0("LimitReachedPinDialogsLocked", null, 2131748589, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 33) {
            obj.b = gg7.w1(i2).r4.z2.f();
            obj.c = gg7.w1(i2).r4.A2.f();
            obj.a = 2131232216;
            obj.d = rf6.a0(null, null, 2131748587, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = rf6.a0(null, null, 2131748585, Integer.valueOf(obj.c));
            obj.f = rf6.a0(null, null, 2131748586, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 2) {
            obj.b = gg7.w1(i2).r4.z3.f();
            obj.c = gg7.w1(i2).r4.x1.f();
            obj.a = 2131232215;
            obj.d = rf6.a0("LimitReachedPublicLinks", null, 2131748583, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = rf6.a0("LimitReachedPublicLinksPremium", null, 2131748581, Integer.valueOf(obj.c));
            obj.f = rf6.a0("LimitReachedPublicLinksLocked", null, 2131748582, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 12) {
            obj.b = gg7.w1(i2).r4.M1.f();
            obj.c = gg7.w1(i2).r4.L3.f();
            obj.a = 2131232215;
            obj.d = rf6.a0("LimitReachedFolderLinks", null, 2131748596, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = rf6.a0("LimitReachedFolderLinksPremium", null, 2131748594, Integer.valueOf(obj.c));
            obj.f = rf6.a0("LimitReachedFolderLinksLocked", null, 2131748595, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 13) {
            obj.b = gg7.w1(i2).r4.V1.f();
            obj.c = gg7.w1(i2).r4.M3.f();
            obj.a = 2131232213;
            obj.d = rf6.a0("LimitReachedSharedFolders", null, 2131748579, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = rf6.a0("LimitReachedSharedFoldersPremium", null, 2131748577, Integer.valueOf(obj.c));
            obj.f = rf6.a0("LimitReachedSharedFoldersLocked", null, 2131748578, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 3) {
            obj.b = gg7.w1(i2).r4.r1.f();
            obj.c = gg7.w1(i2).r4.s1.f();
            obj.a = 2131232213;
            obj.d = rf6.a0("LimitReachedFolders", null, 2131748593, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = rf6.a0("LimitReachedFoldersPremium", null, 2131748591, Integer.valueOf(obj.c));
            obj.f = rf6.a0("LimitReachedFoldersLocked", null, 2131748592, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 4) {
            obj.b = gg7.w1(i2).r4.t1.f();
            obj.c = gg7.w1(i2).r4.u1.f();
            obj.a = 2131232212;
            obj.d = rf6.a0("LimitReachedChatInFolders", null, 2131748611, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = rf6.a0("LimitReachedChatInFoldersPremium", null, 2131748609, Integer.valueOf(obj.c));
            obj.f = rf6.a0("LimitReachedChatInFoldersLocked", null, 2131748610, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 5) {
            obj.b = gg7.w1(i2).r4.D3.f();
            obj.c = gg7.w1(i2).r4.E3.f();
            obj.a = 2131232214;
            obj.d = rf6.a0("LimitReachedCommunities", null, 2131748608, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = rf6.a0("LimitReachedCommunitiesPremium", null, 2131748606, Integer.valueOf(obj.c));
            obj.f = rf6.a0("LimitReachedCommunitiesLocked", null, 2131748607, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 6) {
            obj.b = 100;
            obj.c = 200;
            obj.a = 2131232213;
            obj.d = rf6.a0("LimitReachedFileSize", null, 2131748599, "2 GB", "4 GB");
            obj.e = rf6.a0("LimitReachedFileSizePremium", null, 2131748597, "4 GB");
            obj.f = rf6.a0("LimitReachedFileSizeLocked", null, 2131748598, "2 GB");
            return obj;
        } else if (i == 7) {
            obj.b = 3;
            obj.c = 4;
            obj.a = 2131232211;
            obj.d = rf6.a0("LimitReachedAccounts", null, 2131748613, 3, Integer.valueOf(obj.c));
            obj.e = rf6.a0("LimitReachedAccountsPremium", null, 2131748612, Integer.valueOf(obj.c));
            obj.f = rf6.a0("LimitReachedAccountsPremium", null, 2131748612, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 11) {
            obj.b = 0;
            obj.c = 0;
            obj.a = 2131232215;
            obj.d = rf6.a0("LimitReachedAccounts", null, 2131748613, 0, Integer.valueOf(obj.c));
            obj.e = "";
            obj.f = "";
            return obj;
        } else if (i == 14) {
            obj.b = gg7.w1(i2).r4.N1.f();
            obj.c = gg7.w1(i2).r4.O1.f();
            obj.a = 2131232217;
            obj.d = rf6.H(',', "LimitReachedStoriesCount2First", obj.b) + "\n" + rf6.H(',', "LimitReachedStoriesCount2Second", obj.c);
            obj.e = rf6.H(',', "LimitReachedStoriesCount2Premium", obj.c);
            obj.f = rf6.H(',', "LimitReachedStoriesCount2Premium", obj.b);
            return obj;
        } else if (i == 15) {
            obj.b = gg7.w1(i2).r4.R1.f();
            obj.c = gg7.w1(i2).r4.S1.f();
            obj.a = 2131232217;
            obj.d = rf6.a0("LimitReachedStoriesWeekly", null, 2131748565, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = rf6.a0("LimitReachedStoriesWeeklyPremium", null, 2131748564, Integer.valueOf(obj.c));
            obj.f = rf6.a0("LimitReachedStoriesWeeklyPremium", null, 2131748564, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 16) {
            obj.b = gg7.w1(i2).r4.T1.f();
            obj.c = gg7.w1(i2).r4.U1.f();
            obj.a = 2131232217;
            obj.d = rf6.a0("LimitReachedStoriesMonthly", null, 2131748567, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = rf6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748566, Integer.valueOf(obj.c));
            obj.f = rf6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748566, Integer.valueOf(obj.b));
            return obj;
        } else if (i != 18 && i != 32 && i != 20 && i != 24 && i != 27 && i != 28 && i != 25 && i != 30 && i != 35 && i != 29 && i != 22 && i != 23 && i != 19 && i != 21 && i != 26) {
            return obj;
        } else {
            obj.b = gg7.w1(i2).r4.T1.f();
            obj.c = gg7.w1(i2).r4.U1.f();
            obj.a = 2131231133;
            obj.d = rf6.a0("LimitReachedStoriesMonthly", null, 2131748567, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = rf6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748566, Integer.valueOf(obj.c));
            obj.f = rf6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748566, Integer.valueOf(obj.b));
            return obj;
        }
    }

    public static boolean c1(int i) {
        if (i != 0 && i != 33 && i != 3 && i != 4 && i != 6 && i != 7 && i != 12 && i != 13 && i != 14 && i != 15 && i != 16) {
            return false;
        }
        return true;
    }

    public static String h1(int i) {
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

    public static void j1(e eVar, osd osdVar, vh1 vh1Var, long j, boolean z) {
        if (osdVar != null && vh1Var != null && eVar.getContext() != null) {
            z76 z76Var = new z76(32, eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getContext(), eVar);
            z76Var.n1(vh1Var);
            z76Var.m1(osdVar, true);
            z76Var.o1(j);
            if (z) {
                eVar.showDialog(z76Var);
            } else {
                z76Var.show();
            }
        }
    }

    @Override
    public final CharSequence E0() {
        int i = this.b2;
        if (i != 11) {
            if (i != 34) {
                if (i != 35) {
                    int i2 = 2131753580;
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
                            return rf6.M0(2131743287, null);
                        case 19:
                        case 30:
                            if (!e1()) {
                                i2 = 2131753618;
                            }
                            return rf6.M0(i2, null);
                        case 31:
                            return rf6.M0(2131753555, null);
                        case 32:
                            return rf6.M0(2131753580, null);
                        default:
                            return rf6.M0(2131748614, null);
                    }
                }
                return rf6.M0(2131743287, null);
            }
            return rf6.M0(2131752565, null);
        }
        return rf6.M0(2131752332, null);
    }

    @Override
    public final void L0(cqa cqaVar) {
        int i;
        Context context = cqaVar.getContext();
        k61 k61Var = new k61(this.K0, context, true);
        this.A2 = k61Var;
        k61Var.setFlickeringLoading(true);
        this.A2.i(rf6.M0(2131753619, null), false, true);
        this.A2.setOnClickListener(new j76(this, (byte) 2));
        p76 p76Var = new p76(this, context, this.K0);
        this.y2 = p76Var;
        u8i.b(p76Var, 0.02f, 1.2f);
        if (!this.r1 && (i = this.b2) != 18 && i != 20 && i != 24 && i != 25 && i != 26 && i != 29 && i != 22 && i != 23 && i != 21 && i != 27 && i != 28 && i != 30 && i != 35) {
            wb wbVar = new wb((byte) 22, context, this);
            this.F2 = wbVar;
            bwe.h(ave.b5, this.K0, wbVar);
            cqaVar.addView(this.F2, g2i.d(-1, 72.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        p76 p76Var2 = this.y2;
        float f = (this.v0 / pm.p) + 16.0f;
        cqaVar.addView(p76Var2, g2i.d(-1, 48.0f, 80, f, 0.0f, f, 12.0f));
        int M = pm.M(72.0f);
        rb9 rb9Var = this.m1;
        rb9Var.setPadding(0, 0, 0, M);
        rb9Var.setClipToPadding(false);
        rb9Var.setClipChildren(false);
        rb9Var.setOnItemClickListener(new si4(this, (byte) 11));
        rb9Var.setOnItemLongClickListener(new n76(this, (byte) 2));
        this.y2.y.setOnClickListener(new kx5(this, context, (byte) 5));
        this.y2.r.setOnClickListener(new j76(this, (byte) 3));
        this.D2 = new wa9(rb9Var, true);
    }

    public final void U0(final vd6 vd6Var, boolean z) {
        if (vd6Var.a() && !z) {
            return;
        }
        vd6Var.setLoading(true);
        gg7.w1(this.a).I0();
        long j = this.U1;
        int i = this.W1.g;
        fp0.a(-j, Arrays.asList(Integer.valueOf(i)), new yjf(this) {
            public final z76 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r3;
                vd6 vd6Var2 = vd6Var;
                z76 z76Var = this.b;
                switch (b) {
                    case 0:
                        gg7.w1(z76Var.a).I0().j(z76Var.U1, new se7(z76Var, vd6Var2, (psd) obj, (byte) 27));
                        return;
                    default:
                        jxb jxbVar = (jxb) obj;
                        if (jxbVar.text.startsWith("FLOOD_WAIT")) {
                            int intValue = Utilities.A(jxbVar.text).intValue();
                            if (intValue <= 5) {
                                pm.i3(new b36(z76Var, vd6Var2, (byte) 12), intValue * 1000);
                                return;
                            }
                            x3h.g(intValue);
                        }
                        vd6Var2.setLoading(false);
                        return;
                }
            }
        }, new yjf(this) {
            public final z76 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r3;
                vd6 vd6Var2 = vd6Var;
                z76 z76Var = this.b;
                switch (b) {
                    case 0:
                        gg7.w1(z76Var.a).I0().j(z76Var.U1, new se7(z76Var, vd6Var2, (psd) obj, (byte) 27));
                        return;
                    default:
                        jxb jxbVar = (jxb) obj;
                        if (jxbVar.text.startsWith("FLOOD_WAIT")) {
                            int intValue = Utilities.A(jxbVar.text).intValue();
                            if (intValue <= 5) {
                                pm.i3(new b36(z76Var, vd6Var2, (byte) 12), intValue * 1000);
                                return;
                            }
                            x3h.g(intValue);
                        }
                        vd6Var2.setLoading(false);
                        return;
                }
            }
        });
    }

    public final void V0() {
        if (this.A2.isAttachedToWindow()) {
            U0(this.A2, false);
            return;
        }
        k61 k61Var = this.M2;
        if (k61Var != null && k61Var.isAttachedToWindow()) {
            U0(k61Var, false);
        } else {
            U0(this.y2, false);
        }
    }

    public int W0() {
        return 0;
    }

    public final String X0() {
        osd osdVar = this.V1;
        if (osdVar != null && !TextUtils.isEmpty(osdVar.boost_url)) {
            return this.V1.boost_url;
        }
        int i = this.a;
        long j = this.U1;
        gg7 w1 = gg7.w1(i);
        long j2 = -j;
        iqb O0 = w1.O0(Long.valueOf(j2));
        if (!TextUtils.isEmpty(gd2.K(false, O0))) {
            return "https://t.me/boost/" + gd2.K(false, O0);
        }
        return zo6.n(j2, "https://t.me/boost/?c=");
    }

    public final String Y0(boolean z) {
        String str;
        boolean z2;
        int i;
        int i2;
        String str2;
        if (this.b2 == 32) {
            iqb a1 = a1();
            lqb P0 = gg7.w1(this.a).P0(-this.U1);
            int max = Math.max(P0.boosts_unrestrict - P0.boosts_applied, 0);
            if (a1 == null) {
                str2 = "";
            } else {
                str2 = a1.title;
            }
            return rf6.G(max, "BoostingRemoveRestrictionsSubtitle", str2);
        }
        iqb O0 = gg7.w1(this.a).O0(Long.valueOf(-this.U1));
        if (O0 == null) {
            if (e1()) {
                i2 = 2131754872;
            } else {
                i2 = 2131754900;
            }
            str = rf6.M0(i2, null);
        } else {
            str = O0.title;
        }
        osd osdVar = this.V1;
        if (osdVar.boosts == osdVar.current_level_boosts) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = 2131752283;
        if (f1() && this.V1.next_level_boosts != 0 && z) {
            if (e1()) {
                i3 = 2131749062;
            }
            osd osdVar2 = this.V1;
            int i4 = osdVar2.next_level_boosts - osdVar2.boosts;
            return rf6.a0(null, null, i3, str, rf6.G(i4, "MoreBoosts", Integer.valueOf(i4)));
        }
        int i5 = 2131752385;
        if (z2 && this.W1.d) {
            if (this.V1.level == 1) {
                if (e1()) {
                    i = 2131749135;
                } else {
                    i = 2131752386;
                }
                return rf6.a0(null, null, i, new Object[0]);
            }
            if (e1()) {
                i5 = 2131749134;
            }
            return rf6.a0(null, null, i5, Integer.valueOf(this.V1.level), rf6.G(this.V1.level, "BoostStories", new Object[0]));
        }
        boolean z3 = this.W1.d;
        osd osdVar3 = this.V1;
        if (z3) {
            if (osdVar3.level == 0) {
                if (e1()) {
                    i3 = 2131749062;
                }
                osd osdVar4 = this.V1;
                int i6 = osdVar4.next_level_boosts - osdVar4.boosts;
                return rf6.a0(null, null, i3, str, rf6.G(i6, "MoreBoosts", Integer.valueOf(i6)));
            } else if (osdVar3.next_level_boosts == 0) {
                if (e1()) {
                    i5 = 2131749134;
                }
                return rf6.a0(null, null, i5, Integer.valueOf(this.V1.level), rf6.G(this.V1.level + 1, "BoostStories", new Object[0]));
            } else {
                if (e1()) {
                    i3 = 2131749062;
                }
                osd osdVar5 = this.V1;
                int i7 = osdVar5.next_level_boosts - osdVar5.boosts;
                return rf6.a0(null, null, i3, str, rf6.G(i7, "MoreBoosts", Integer.valueOf(i7)));
            }
        } else if (osdVar3.level == 0) {
            if (e1()) {
                i3 = 2131749062;
            }
            osd osdVar6 = this.V1;
            int i8 = osdVar6.next_level_boosts - osdVar6.boosts;
            return rf6.a0(null, null, i3, str, rf6.G(i8, "MoreBoosts", Integer.valueOf(i8)));
        } else if (osdVar3.next_level_boosts == 0) {
            if (e1()) {
                i5 = 2131749134;
            }
            return rf6.a0(null, null, i5, Integer.valueOf(this.V1.level), rf6.G(this.V1.level + 1, "BoostStories", new Object[0]));
        } else {
            if (e1()) {
                i3 = 2131749062;
            }
            osd osdVar7 = this.V1;
            int i9 = osdVar7.next_level_boosts - osdVar7.boosts;
            return rf6.a0(null, null, i3, str, rf6.G(i9, "MoreBoosts", Integer.valueOf(i9)));
        }
    }

    public final String Z0() {
        int i;
        int i2;
        osd osdVar = this.V1;
        if (osdVar.next_level_boosts == 0) {
            return rf6.a0("BoostsMaxLevelReached", null, 2131753113, new Object[0]);
        }
        int i3 = 2131753618;
        if (osdVar.level > 0 && !this.W1.d) {
            if (e1()) {
                i3 = 2131753580;
            }
            return rf6.M0(i3, null);
        }
        boolean z = this.Y1;
        int i4 = this.b2;
        if (z) {
            if (i4 == 32) {
                if (e1()) {
                    i3 = 2131753580;
                }
                return rf6.M0(i3, null);
            }
            iqb O0 = gg7.w1(this.a).O0(Long.valueOf(-this.U1));
            if (this.W1.d) {
                return rf6.a0("YouBoostedChannel2", null, 2131742149, O0.title);
            }
            if (e1()) {
                i3 = 2131753580;
            }
            return rf6.M0(i3, null);
        } else if (i4 == 32) {
            if (e1()) {
                i3 = 2131753580;
            }
            return rf6.M0(i3, null);
        } else if (this.W1.d) {
            if (e1()) {
                i2 = 2131742148;
            } else {
                i2 = 2131742150;
            }
            return rf6.M0(i2, null);
        } else {
            if (e1()) {
                i = 2131753482;
            } else {
                i = 2131753483;
            }
            return rf6.M0(i, null);
        }
    }

    public final iqb a1() {
        return gg7.w1(this.a).O0(Long.valueOf(-this.U1));
    }

    public final boolean d1() {
        int i = this.b2;
        if (i != 19 && i != 18 && i != 20 && i != 24 && i != 25 && i != 26 && i != 29 && i != 22 && i != 27 && i != 28 && i != 23 && i != 30 && i != 35) {
            return false;
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        lqb P0;
        e eVar;
        e eVar2;
        if (i == ws7.Y2) {
            iqb iqbVar = (iqb) objArr[0];
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            e eVar3 = this.q1;
            e lastFragment = eVar3.getParentLayout().getLastFragment();
            e eVar4 = null;
            if (lastFragment instanceof f92) {
                List fragmentStack = eVar3.getParentLayout().getFragmentStack();
                if (fragmentStack.size() >= 2) {
                    eVar = (e) vp1.n(2, fragmentStack);
                } else {
                    eVar = null;
                }
                if (fragmentStack.size() >= 3) {
                    eVar2 = (e) vp1.n(3, fragmentStack);
                } else {
                    eVar2 = null;
                }
                if (fragmentStack.size() >= 4) {
                    eVar4 = (e) vp1.n(4, fragmentStack);
                }
                if (eVar instanceof u92) {
                    ((ActionBarLayout) eVar3.getParentLayout()).c0(eVar, false);
                }
                dismiss();
                if (booleanValue) {
                    if (eVar2 instanceof ProfileActivity) {
                        ((ActionBarLayout) eVar3.getParentLayout()).c0(eVar2, false);
                    }
                    lastFragment.finishFragment();
                    x3h.f(eVar4, iqbVar, true);
                    return;
                }
                lastFragment.finishFragment();
                x3h.f(eVar2, iqbVar, false);
            } else if ((lastFragment instanceof wu1) && booleanValue) {
                x3h.f(lastFragment, iqbVar, true);
            } else if ((lastFragment instanceof ti1) && booleanValue) {
                List fragmentStack2 = eVar3.getParentLayout().getFragmentStack();
                ArrayList arrayList = new ArrayList();
                for (int size = fragmentStack2.size() - 2; size >= 0; size--) {
                    e eVar5 = (e) fragmentStack2.get(size);
                    if (!(eVar5 instanceof wu1) && !(eVar5 instanceof jl3)) {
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
                    x3h.f(eVar4, iqbVar, true);
                }
            } else {
                neb nebVar = neb.K2;
                if (booleanValue) {
                    if (nebVar != null && nebVar.d) {
                        wu1 ra = wu1.ra(-iqbVar.id);
                        LaunchActivity.R().presentFragment(ra, false, false);
                        neb.w();
                        dismiss();
                        x3h.f(ra, iqbVar, true);
                        return;
                    }
                    List fragmentStack3 = eVar3.getParentLayout().getFragmentStack();
                    if (fragmentStack3.size() >= 2) {
                        eVar4 = (e) vp1.n(2, fragmentStack3);
                    }
                    eVar3.finishFragment();
                    dismiss();
                    if (eVar4 instanceof wu1) {
                        x3h.f(eVar4, iqbVar, true);
                    }
                } else if (nebVar != null && nebVar.d) {
                    wu1 ra2 = wu1.ra(-iqbVar.id);
                    LaunchActivity.R().presentFragment(ra2, false, false);
                    neb.w();
                    dismiss();
                    x3h.f(ra2, iqbVar, false);
                } else {
                    dismiss();
                    x3h.f(LaunchActivity.R(), iqbVar, false);
                }
            }
        } else if (i == ws7.X2) {
            psd psdVar = (psd) objArr[0];
            int intValue = ((Integer) objArr[1]).intValue();
            int intValue2 = ((Integer) objArr[2]).intValue();
            osd osdVar = (osd) objArr[3];
            if (osdVar != null && this.W1 != null) {
                this.V1.boosts += intValue;
                if (this.b2 == 32 && (P0 = gg7.w1(this.a).P0(-this.U1)) != null) {
                    P0.boosts_applied += intValue;
                }
                g1();
                m1(osdVar, this.Y1);
                vh1 vh1Var = this.W1;
                if (this.V1.next_level_boosts <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                vh1Var.m = z;
                vh1Var.l = true;
                vh1Var.a(psdVar);
                if (i1()) {
                    c41 Q = new j41(this.c, this.K0).Q(2131624067, 30, rf6.G(intValue, "BoostingReassignedFromPlural", rf6.G(intValue2, "BoostingFromOtherChannel", new Object[0])));
                    Q.j = 4000;
                    Q.k(true);
                }
            }
        } else if (i == ws7.W2) {
            dismiss();
        }
    }

    public final boolean e1() {
        return !gd2.V(gg7.w1(this.a).O0(Long.valueOf(-this.U1)));
    }

    public final boolean f1() {
        if (d1() && gd2.N(a1())) {
            return true;
        }
        return false;
    }

    public final void g1() {
        int i;
        w76 w76Var = this.r2;
        osd osdVar = this.V1;
        int i2 = osdVar.boosts;
        int i3 = osdVar.next_level_boosts - osdVar.current_level_boosts;
        w76Var.b++;
        w76Var.a = o3i.a((i2 - i) / i3, 0.0f, 1.0f);
        w76Var.d0 = true;
        w76Var.e0 = w76Var.n;
        w76Var.j(i2, true);
        w76Var.M.requestLayout();
        w76Var.requestLayout();
    }

    public final boolean i1() {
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
        ws7 f6 = ws7.f(this.a);
        osd osdVar = this.V1;
        vh1 vh1Var = this.W1;
        vh1Var.getClass();
        vh1 vh1Var2 = new vh1();
        vh1Var2.a = vh1Var.a;
        vh1Var2.b = vh1Var.b;
        vh1Var2.c = vh1Var.c;
        vh1Var2.d = vh1Var.d;
        vh1Var2.e = vh1Var.e;
        vh1Var2.g = vh1Var.g;
        vh1Var2.h = vh1Var.h;
        vh1Var2.i = vh1Var.i;
        vh1Var2.j = vh1Var.j;
        vh1Var2.k = vh1Var.k;
        vh1Var2.m = vh1Var.m;
        f6.m(ws7.v3, osdVar, vh1Var2, Long.valueOf(this.U1));
        k61 k61Var = this.M2;
        if (k61Var != null) {
            lqb P0 = gg7.w1(this.a).P0(-this.U1);
            int max = Math.max(P0.boosts_unrestrict - P0.boosts_applied, 0);
            if (max == 0) {
                ws7.f(this.a).m(ws7.u3, new Object[0]);
                dismiss();
                return false;
            }
            k61Var.c(max, true);
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition(new j7((byte) 2));
        transitionSet.setOrdering(0);
        TransitionManager.beginDelayedTransition(this.X1, transitionSet);
        x76 x76Var = this.X1;
        go0 go0Var = x76Var.c;
        int indexOfChild = x76Var.indexOfChild(x76Var.b);
        z76 z76Var = x76Var.e;
        if (z76Var.Y1) {
            int indexOfChild2 = x76Var.indexOfChild(x76Var.d);
            x76Var.removeView(x76Var.d);
            x76Var.d.removeView(x76Var.a);
            x76Var.d.removeView(go0Var);
            LinearLayout linearLayout = new LinearLayout(x76Var.getContext());
            x76Var.d = linearLayout;
            linearLayout.setOrientation(0);
            x76Var.d.setWeightSum(1.0f);
            x76Var.d.addView(x76Var.a, g2i.p(-2, -2, 1.0f, 0));
            x76Var.d.addView(go0Var, g2i.t(-2, -2, 48, 0, 2, 0, 0));
            x76Var.addView(x76Var.d, indexOfChild2, g2i.t(-2, -2, 1, 25, 22, 12, 9));
        } else {
            int indexOfChild3 = x76Var.indexOfChild(x76Var.a);
            x76Var.removeView(x76Var.a);
            TextView textView = new TextView(x76Var.getContext());
            x76Var.a = textView;
            textView.setTypeface(pm.o());
            x76Var.a.setTextSize(1, 20.0f);
            bwe.X(x76Var.a, ave.A6, z76Var.K0);
            x76Var.a.setGravity(17);
            x76Var.addView(x76Var.a, indexOfChild3, g2i.t(-2, -2, 1, 0, 22, 0, 0));
        }
        x76Var.removeView(x76Var.b);
        TextView textView2 = new TextView(x76Var.getContext());
        x76Var.b = textView2;
        textView2.setTextSize(1, 14.0f);
        TextView textView3 = x76Var.b;
        textView3.setLineSpacing(textView3.getLineSpacingExtra(), x76Var.b.getLineSpacingMultiplier() * 1.1f);
        x76Var.b.setGravity(1);
        bwe.X(x76Var.b, ave.A6, z76Var.K0);
        x76Var.addView(x76Var.b, indexOfChild, g2i.t(-2, -2, 1, 24, -2, 24, 17));
        this.X1.a.setText(Z0());
        TextView textView4 = this.X1.b;
        us usVar = gg7.w1(this.a).r4;
        boolean e1 = e1();
        int i9 = this.b2;
        String str = null;
        if (i9 == 20) {
            if (e1) {
                i8 = 2131749060;
            } else {
                i8 = 2131752280;
            }
            str = rf6.a0(null, null, i8, Integer.valueOf(W0()));
        } else if (i9 == 24) {
            if (e1) {
                i7 = 2131749056;
            } else {
                i7 = 2131752277;
            }
            str = rf6.a0(null, null, i7, Integer.valueOf(W0()));
        } else if (i9 == 29) {
            str = rf6.a0(null, null, 2131749059, Integer.valueOf(usVar.v2.f()));
        } else if (i9 == 30) {
            str = rf6.a0(null, null, 2131752274, Integer.valueOf(usVar.l2.f()));
        } else if (i9 == 35) {
            str = rf6.a0(null, null, 2131752281, Integer.valueOf(usVar.m2.f()));
        } else if (i9 == 25) {
            if (e1) {
                f5 = usVar.u2.f();
                i6 = 2131749057;
            } else {
                f5 = usVar.p2.f();
                i6 = 2131752278;
            }
            str = rf6.a0(null, null, i6, Integer.valueOf(f5));
        } else if (i9 == 26) {
            if (e1) {
                f4 = usVar.u2.f();
                i5 = 2131749052;
            } else {
                f4 = usVar.p2.f();
                i5 = 2131752272;
            }
            str = rf6.a0(null, null, i5, Integer.valueOf(f4));
        } else if (i9 == 27) {
            if (e1) {
                i4 = 2131749054;
            } else {
                i4 = 2131752275;
            }
            str = rf6.a0(null, null, i4, Integer.valueOf(usVar.n2.f()));
        } else if (i9 == 28) {
            if (e1) {
                f3 = usVar.w2.f();
                i3 = 2131749055;
            } else {
                f3 = usVar.o2.f();
                i3 = 2131752276;
            }
            str = rf6.a0(null, null, i3, Integer.valueOf(f3));
        } else if (i9 == 22) {
            if (e1) {
                f2 = usVar.t2.f();
                i2 = 2131749053;
            } else {
                f2 = usVar.x2.f();
                i2 = 2131752273;
            }
            str = rf6.a0(null, null, i2, Integer.valueOf(f2));
        } else if (i9 == 23) {
            if (e1) {
                f = usVar.q2.f();
                i = 2131749058;
            } else {
                f = usVar.y2.f();
                i = 2131752279;
            }
            str = rf6.a0(null, null, i, Integer.valueOf(f));
        }
        if (str == null) {
            str = Y0(false);
        }
        textView4.setText(pm.X2(str));
        r1();
        zl4 zl4Var = this.J2;
        zl4Var.c(false);
        try {
            zl4Var.performHapticFeedback(3);
        } catch (Exception unused) {
        }
        this.X1.c.a(this.W1.i, true);
        this.m1.E0(0);
        if (i9 == 32) {
            this.X1.c.setVisibility(8);
        }
        return true;
    }

    public final void k1(ArrayList arrayList) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String G = rf6.G(arrayList.size(), "RevokeLinks", new Object[0]);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = G;
        if (arrayList.size() == 1) {
            iqb iqbVar = (iqb) arrayList.get(0);
            boolean z = this.p2;
            int i = this.a;
            if (z) {
                bfVar.X = pm.X2(rf6.a0("RevokeLinkAlertChannel", null, 2131745549, gg7.w1(i).S2 + "/" + gd2.K(false, iqbVar), iqbVar.title));
            } else {
                bfVar.X = pm.X2(rf6.a0("RevokeLinkAlert", null, 2131745550, gg7.w1(i).S2 + "/" + gd2.K(false, iqbVar), iqbVar.title));
            }
        } else if (this.p2) {
            bfVar.X = pm.X2(rf6.a0("RevokeLinksAlertChannel", null, 2131745546, new Object[0]));
        } else {
            bfVar.X = pm.X2(rf6.a0("RevokeLinksAlert", null, 2131745547, new Object[0]));
        }
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        alertDialog$Builder.j(rf6.M0(2131745552, null), new sv3(this, arrayList, (byte) 21));
        bfVar.show();
        TextView textView = (TextView) bfVar.d(-1);
        if (textView != null) {
            bwe.X(textView, ave.k7, this.K0);
        }
    }

    @Override
    public final void l0() {
        int u0;
        super.l0();
        try {
            if (this.H0 < 0 && this.I0 == this.N2 && (u0 = ave.u0(ave.b5, this.K0)) != this.I0) {
                this.I0 = u0;
                this.N2 = u0;
                t0(u0);
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void l1(HashMap hashMap) {
        String str;
        long longValue;
        ArrayList arrayList;
        HashMap hashMap2 = hashMap;
        if (!TextUtils.isEmpty(this.P2)) {
            str = this.P2;
        } else {
            lqb P0 = gg7.w1(this.a).P0(this.I2.id);
            if (P0 == null) {
                dismiss();
                return;
            } else if (this.I2.username != null) {
                str = "@" + this.I2.username;
            } else {
                kxb kxbVar = P0.exported_invite;
                if (kxbVar != null) {
                    str = kxbVar.link;
                } else {
                    dismiss();
                    return;
                }
            }
        }
        String str2 = str;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        HashSet hashSet = this.s2;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            s8d s8dVar = (s8d) it.next();
            long Q1 = gg7.w1(this.a).Q1(s8dVar.id);
            if (Q1 <= 0) {
                Q1 = nth.j(gg7.w1(this.a).R2(s8dVar.id));
            }
            if (Q1 >= 0) {
                arrayList = arrayList2;
            } else {
                arrayList = arrayList3;
            }
            arrayList.add(s8dVar);
        }
        int i = 0;
        boolean z = true;
        if (hashMap2 == null && !arrayList2.isEmpty()) {
            ArrayList arrayList4 = new ArrayList();
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                arrayList4.add(Long.valueOf(((s8d) obj).id));
            }
            sk.Z(this.a, arrayList4, 1, new ol3(this, (byte) 23));
            return;
        }
        Iterator it2 = hashSet.iterator();
        boolean z2 = false;
        while (it2.hasNext()) {
            s8d s8dVar2 = (s8d) it2.next();
            if (hashMap2 == null) {
                longValue = 0;
            } else {
                longValue = ((Long) hashMap2.get(Long.valueOf(s8dVar2.id))).longValue();
            }
            boolean z3 = z;
            Iterator it3 = it2;
            fba d = fba.d(str2, s8dVar2.id, null, null, null, true, null, null, null, false, 0, 0, null, false);
            d.S = longValue;
            hba.B(this.a).q0(d);
            if (d.S > 0) {
                z2 = z3;
            }
            hashMap2 = hashMap;
            z = z3;
            it2 = it3;
        }
        if (!z2) {
            pm.h3(new m76(this, (byte) 2));
        }
        dismiss();
    }

    public final void m1(osd osdVar, boolean z) {
        this.V1 = osdVar;
        this.Y1 = z;
        t1();
    }

    public final void n1(vh1 vh1Var) {
        this.W1 = vh1Var;
        r1();
        s1();
    }

    public final void o1(long j) {
        this.U1 = j;
        t1();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ws7.f(this.a).b(this, ws7.Y2);
        ws7.f(this.a).b(this, ws7.X2);
        ws7.f(this.a).b(this, ws7.W2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.f(this.a).n(this, ws7.Y2);
        ws7.f(this.a).n(this, ws7.X2);
        ws7.f(this.a).n(this, ws7.W2);
    }

    public final void p1(iqb iqbVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, String str) {
        boolean z;
        this.I2 = iqbVar;
        this.P2 = str;
        if (TextUtils.isEmpty(str) && !gd2.y(3, iqbVar)) {
            z = false;
        } else {
            z = true;
        }
        this.S1 = z;
        this.v2 = new ArrayList(arrayList);
        this.w2 = arrayList2;
        this.x2 = arrayList3;
        HashSet hashSet = this.s2;
        hashSet.clear();
        if (this.S1) {
            ArrayList arrayList4 = this.v2;
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                s8d s8dVar = (s8d) obj;
                if (arrayList2 == null || !arrayList2.contains(Long.valueOf(s8dVar.id))) {
                    hashSet.add(s8dVar);
                }
            }
        }
        t1();
        r1();
        int i2 = this.b2;
        if ((i2 == 11 || i2 == 34) && !gg7.w1(this.a).R3()) {
            if (((arrayList3 != null && !arrayList3.isEmpty()) || (arrayList2 != null && arrayList2.size() >= this.v2.size())) && arrayList3 != null && arrayList2 != null) {
                if ((arrayList3.size() == 1 && arrayList2.size() == 1) || arrayList2.size() >= arrayList3.size()) {
                    p76 p76Var = this.y2;
                    if (p76Var != null && p76Var.getParent() != null) {
                        ((ViewGroup) this.y2.getParent()).removeView(this.y2);
                    }
                    wb wbVar = this.F2;
                    if (wbVar != null && wbVar.getParent() != null) {
                        ((ViewGroup) this.F2.getParent()).removeView(this.F2);
                    }
                    rb9 rb9Var = this.m1;
                    if (rb9Var != null) {
                        rb9Var.setPadding(0, 0, 0, 0);
                    }
                }
            }
        }
    }

    public final void q1() {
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
        this.o2 = new ArrayList();
        osd osdVar = this.V1;
        if (osdVar != null) {
            i = osdVar.level + 1;
        } else {
            i = 1;
        }
        if (this.b2 == 31) {
            i = 1;
        }
        gg7 w1 = gg7.w1(this.a);
        us usVar = w1.r4;
        a01 a01Var = w1.K3;
        if (a01Var != null) {
            i2 = a01Var.i(e1());
        } else {
            i2 = 0;
        }
        int max2 = Math.max(10, i2);
        a01 a01Var2 = w1.L3;
        if (a01Var2 != null) {
            i3 = a01Var2.i(e1());
        } else {
            i3 = 0;
        }
        int max3 = Math.max(max2, i3);
        if (e1()) {
            max = Math.max(Math.max(Math.max(Math.max(Math.max(max3, usVar.r2.f()), usVar.t2.f()), usVar.q2.f()), usVar.u2.f()), usVar.w2.f());
        } else {
            max = Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(max3, usVar.n2.f()), usVar.o2.f()), usVar.p2.f()), usVar.x2.f()), usVar.y2.f()), usVar.l2.f()), usVar.m2.f());
        }
        ArrayList arrayList = null;
        while (i <= max) {
            boolean e1 = e1();
            ArrayList arrayList2 = new ArrayList();
            gg7 w12 = gg7.w1(this.a);
            us usVar2 = w12.r4;
            if (!e1 && i >= usVar2.m2.f()) {
                arrayList2.add(t76.a(2131231832, 2131753615));
            }
            t76 b = t76.b(2131231829, i, "BoostFeatureStoriesPerDay");
            b.f = true;
            arrayList2.add(b);
            if (!e1) {
                t76 b2 = t76.b(2131231824, i, "BoostFeatureCustomReaction");
                b2.f = true;
                arrayList2.add(b2);
            }
            a01 a01Var3 = w12.K3;
            if (a01Var3 != null) {
                i4 = a01Var3.a(i, false);
            } else {
                i4 = 0;
            }
            a01 a01Var4 = w12.L3;
            if (a01Var4 != null) {
                i5 = a01Var4.a(i, e1);
            } else {
                i5 = 0;
            }
            if (!e1 && i4 > 0) {
                arrayList2.add(t76.b(2131231810, 7, "BoostFeatureNameColor"));
            }
            if (!e1 && i4 > 0) {
                arrayList2.add(t76.b(2131231818, i4, "BoostFeatureReplyColor"));
            }
            if (!e1 && i >= usVar2.n2.f()) {
                arrayList2.add(t76.a(2131231819, 2131753588));
            }
            if (i5 > 0) {
                if (e1) {
                    str2 = "BoostFeatureProfileColorGroup";
                } else {
                    str2 = "BoostFeatureProfileColor";
                }
                arrayList2.add(t76.b(2131231811, i5, str2));
            }
            if (e1 && i >= usVar2.v2.f()) {
                arrayList2.add(t76.a(2131231821, 2131753606));
            }
            if (e1 ? i >= usVar2.w2.f() : i >= usVar2.o2.f()) {
                if (e1) {
                    i7 = 2131753592;
                } else {
                    i7 = 2131753593;
                }
                arrayList2.add(t76.a(2131231812, i7));
            }
            if (e1 && i >= usVar2.r2.f()) {
                arrayList2.add(t76.a(2131231835, 2131753583));
            }
            if (e1 ? i >= usVar2.u2.f() : i >= usVar2.p2.f()) {
                arrayList2.add(new t76(2131231828, 2131753602, -1, "1000+", null));
            }
            if (e1 ? i >= usVar2.t2.f() : i >= usVar2.x2.f()) {
                if (e1) {
                    str = "BoostFeatureBackgroundGroup";
                } else {
                    str = "BoostFeatureBackground";
                }
                arrayList2.add(t76.b(2131231836, 8, str));
            }
            if (e1 ? i >= usVar2.q2.f() : i >= usVar2.y2.f()) {
                if (e1) {
                    i6 = 2131753607;
                } else {
                    i6 = 2131753608;
                }
                arrayList2.add(t76.a(2131231814, i6));
            }
            if (!e1 && i >= usVar2.l2.f()) {
                arrayList2.add(t76.a(2131231820, 2131753584));
            }
            Collections.reverse(arrayList2);
            if (arrayList != null && arrayList.size() == arrayList2.size()) {
                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                    t76 t76Var = (t76) arrayList.get(i8);
                    t76 t76Var2 = (t76) arrayList2.get(i8);
                    int i9 = t76Var.e;
                    if (t76Var2 != null && ((t76Var.f && i9 > 2) || (t76Var.a == t76Var2.a && t76Var.b == t76Var2.b && TextUtils.equals(t76Var.c, t76Var2.c) && TextUtils.equals(t76Var.d, t76Var2.d) && i9 == t76Var2.e))) {
                    }
                }
                i++;
            }
            ArrayList arrayList3 = this.o2;
            arrayList3.add(new s76(i, arrayList3.isEmpty()));
            this.o2.addAll(arrayList2);
            arrayList = arrayList2;
            i++;
        }
    }

    public final void r1() {
        int i;
        String str = null;
        if (this.d2) {
            this.y2.c(rf6.M0(2131748772, null), false, false);
            return;
        }
        int i2 = this.b2;
        if (i2 != 19 && i2 != 32 && !f1()) {
            HashSet hashSet = this.s2;
            if (i2 != 11 && i2 != 34) {
                if (hashSet.size() > 0) {
                    if (i2 == 2) {
                        str = rf6.G(hashSet.size(), "RevokeLinks", new Object[0]);
                    } else if (i2 == 5) {
                        str = rf6.G(hashSet.size(), "LeaveCommunities", new Object[0]);
                    }
                    this.y2.c(str, true, true);
                    return;
                }
                p76 p76Var = this.y2;
                p76Var.w = false;
                p76Var.d(true);
                return;
            }
            p76 p76Var2 = this.y2;
            if (p76Var2.O == null) {
                my2 my2Var = new my2(p76Var2.getContext(), null);
                p76Var2.O = my2Var;
                my2Var.setGravity(3);
                my2 my2Var2 = p76Var2.O;
                int i3 = ave.xi;
                int i4 = ave.Bi;
                ly2 ly2Var = my2Var2.a;
                ly2Var.u = i3;
                ly2Var.v = i4;
                ly2Var.b = 0.8f;
                p76Var2.setClipChildren(false);
                p76Var2.addView(p76Var2.O, g2i.e(-1, 24, 16));
            }
            if (!this.S1) {
                this.y2.c(rf6.M0(2131751964, null), true, true);
            } else {
                int size = hashSet.size();
                p76 p76Var3 = this.y2;
                if (size > 0) {
                    p76Var3.c(rf6.M0(2131745142, null), true, true);
                } else {
                    p76Var3.c(rf6.M0(2131754550, null), true, true);
                }
            }
            this.y2.O.a.c(hashSet.size(), true);
            this.y2.invalidate();
            return;
        }
        vh1 vh1Var = this.W1;
        boolean z = vh1Var.a;
        if ((z || vh1Var.b) && !vh1Var.l && !vh1Var.d) {
            boolean z2 = vh1Var.m;
            p76 p76Var4 = this.y2;
            if (z2) {
                p76Var4.c(rf6.M0(2131747363, null), true, true);
                return;
            }
            p76Var4.w = false;
            p76Var4.d(true);
            return;
        }
        k61 k61Var = this.M2;
        if (z) {
            boolean k = fp0.k();
            p76 p76Var5 = this.y2;
            if (k) {
                p76Var5.c(rf6.M0(2131753546, null), true, true);
            } else {
                if (e1()) {
                    i = 2131753580;
                } else {
                    i = 2131753618;
                }
                p76Var5.c(rf6.M0(i, null), true, true);
            }
            this.A2.i(rf6.M0(2131753619, null), true, true);
            if (k61Var != null) {
                k61Var.i(rf6.M0(2131753580, null), true, true);
            }
        } else if (vh1Var.m) {
            this.A2.i(rf6.M0(2131747363, null), true, true);
            if (k61Var != null) {
                k61Var.i(rf6.M0(2131747363, null), true, true);
            }
            this.y2.c(rf6.M0(2131747363, null), true, true);
        } else if (fp0.k()) {
            if (k61Var != null) {
                k61Var.i(rf6.M0(2131753580, null), true, true);
            }
            this.A2.i(rf6.M0(2131753619, null), true, true);
            this.y2.c(rf6.M0(2131753546, null), true, true);
        } else {
            if (k61Var != null) {
                k61Var.i(rf6.M0(2131747363, null), true, true);
            }
            this.A2.i(rf6.M0(2131747363, null), true, true);
            this.y2.c(rf6.M0(2131747363, null), true, true);
        }
    }

    public final void s1() {
        String M0;
        if (this.d2) {
            this.y2.c(rf6.M0(2131748772, null), false, false);
            return;
        }
        int i = this.b2;
        if (i != 19 && i != 32 && !f1()) {
            if (i != 18 && i != 20 && i != 24 && i != 25 && i != 26 && i != 29 && i != 22 && i != 23 && i != 21 && i != 27 && i != 28 && i != 30 && i != 35) {
                if (!zhf.h(this.a).p() && !gg7.w1(this.a).R3() && !this.H2) {
                    this.y2.n.setText(rf6.M0(2131748841, null));
                    y76 y76Var = this.G2;
                    if (y76Var != null) {
                        int i2 = y76Var.b;
                        int i3 = i2 + 1;
                        int i4 = y76Var.c;
                        if (i3 == i4) {
                            this.y2.setIcon(2131623936);
                            return;
                        }
                        if (i2 != 0 && i4 != 0) {
                            float f = i4 / i2;
                            if (f >= 1.6f && f <= 2.5f) {
                                this.y2.setIcon(2131624002);
                                return;
                            }
                        }
                        p76 p76Var = this.y2;
                        p76Var.J.p = null;
                        p76Var.L.setVisibility(8);
                        return;
                    }
                    p76 p76Var2 = this.y2;
                    p76Var2.J.p = null;
                    p76Var2.L.setVisibility(8);
                    return;
                }
                this.y2.n.setText(rf6.M0(2131747363, null));
                p76 p76Var3 = this.y2;
                p76Var3.J.p = null;
                p76Var3.L.setVisibility(8);
                return;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
            spannableStringBuilder.setSpan(new fn2(2131232119, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) rf6.M0(2131751685, null));
            this.y2.n.setText(spannableStringBuilder);
            return;
        }
        boolean k = fp0.k();
        p76 p76Var4 = this.y2;
        int i5 = 2131753618;
        if (k) {
            vp8 vp8Var = p76Var4.n;
            vh1 vh1Var = this.W1;
            if (vh1Var != null && vh1Var.d) {
                M0 = rf6.M0(2131753546, null);
            } else {
                if (e1()) {
                    i5 = 2131753580;
                }
                M0 = rf6.M0(i5, null);
            }
            vp8Var.setText(M0);
            vh1 vh1Var2 = this.W1;
            if (vh1Var2 != null && vh1Var2.m) {
                this.y2.n.setText(rf6.M0(2131747363, null));
                return;
            }
            return;
        }
        vp8 vp8Var2 = p76Var4.n;
        if (e1()) {
            i5 = 2131753580;
        }
        vp8Var2.setText(rf6.M0(i5, null));
    }

    public final void t1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z76.t1():void");
    }
}

package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Random;
import java.util.regex.Pattern;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public abstract class zla extends FrameLayout implements tqb, kp7, tg3, o99 {
    public static final int[] t2 = {0, 1, 2, 4};
    public static final hh3 u2 = new hh3((byte) 3);
    public static final int v2 = hm.L(7.0f);
    public static final int w2 = hm.L(7.0f) + hm.L(14.0f);
    public byte A0;
    public boolean A1;
    public final Drawable B0;
    public boolean B1;
    public boolean C0;
    public int C1;
    public final NumberTextView D0;
    public int D1;
    public final xl4 E;
    public final LinearLayout E0;
    public VelocityTracker E1;
    public final boolean F;
    public final ImageView F0;
    public boolean F1;
    public final long G;
    public final ge0 G0;
    public final oka G1;
    public final a H;
    public final ArrayList H0;
    public ei5 H1;
    public final eoa I;
    public final ArrayList I0;
    public final wqb I1;
    public final moa J;
    public final ArrayList J0;
    public final h15 J1;
    public final gka K;
    public final ArrayList K0;
    public final nba K1;
    public final tla L;
    public final wja L0;
    public boolean L1;
    public final nla M;
    public final tja M0;
    public final qo M1;
    public final mla N;
    public final dm1 N0;
    public p59 N1;
    public final mla O;
    public AnimatorSet O0;
    public int O1;
    public final mla P;
    public final aia P0;
    public boolean P1;
    public final ila Q;
    public final ArrayList Q0;
    public int Q1;
    public final pka R;
    public float R0;
    public AnimatorSet R1;
    public final nka S;
    public final el3 S0;
    public final SparseArray S1;
    public final lka T;
    public final FrameLayout T0;
    public long T1;
    public final kla U;
    public final sja U0;
    public boolean U1;
    public final lla V;
    public final int V0;
    public int V1;
    public final hka W;
    public final Paint W0;
    public final dka W1;
    public boolean X0;
    public s8b X1;
    public boolean Y0;
    public float Y1;
    public l79 Z0;
    public boolean Z1;
    public boolean a;
    public final wia a0;
    public final int[] a1;
    public SpannableStringBuilder a2;
    public boolean b;
    public final xia b0;
    public int b1;
    public int b2;
    public boolean c;
    public final aja c0;
    public final SparseArray[] c1;
    public boolean c2;
    public boolean d;
    public final mka d0;
    public int d1;
    public int d2;
    public int e;
    public final hw5 e0;
    public boolean e1;
    public int e2;
    public int f;
    public final jka f0;
    public long f1;
    public int f2;
    public final wla g0;
    public TLRPC.ChatFull g1;
    public int g2;
    public float h;
    public final via h0;
    public TLRPC.UserFull h1;
    public o05 h2;
    public final wla i0;
    public AnimatorSet i1;
    public float i2;
    public final wka j0;
    public boolean j1;
    public final RectF j2;
    public final wka k0;
    public boolean k1;
    public Runnable k2;
    public final wka l0;
    public boolean l1;
    public int l2;
    public final ska m0;
    public final long m1;
    public final HashMap m2;
    public float n;
    public final uka[] n0;
    public boolean n1;
    public final HashMap n2;
    public final r7 o0;
    public boolean o1;
    public int o2;
    public final r7 p0;
    public final int[] p1;
    public int p2;
    public final r7 q0;
    public float q1;
    public boolean q2;
    public boolean r;
    public float r0;
    public boolean r1;
    public int r2;
    public int s;
    public float s0;
    public int s1;
    public int s2;
    public final TextView t0;
    public int t1;
    public final ImageView u0;
    public final gja u1;
    public final t49 v0;
    public float v1;
    public int w;
    public final r7 w0;
    public final ola[] w1;
    public int x;
    public final r7 x0;
    public final rla x1;
    public final Rect y;
    public final r7 y0;
    public final e y1;
    public final r7 z0;
    public int z1;

    public zla(Context context, long j, rla rlaVar, int i, ArrayList arrayList, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i2, int i3, e eVar, oka okaVar, int i4, wqb wqbVar, lm0 lm0Var) {
        super(context);
        TLRPC.ProfileTab profileTab;
        float f;
        float f2;
        lm0 lm0Var2;
        int i5;
        boolean z;
        ?? r14;
        zla zlaVar;
        boolean z2;
        uka ukaVar;
        cja cjaVar;
        e99 e99Var;
        r7 a;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        TL_bots.BotInfo botInfo;
        zla zlaVar2 = this;
        TLRPC.ChatFull chatFull2 = chatFull;
        wqb wqbVar2 = wqbVar;
        zlaVar2.y = new Rect();
        zlaVar2.n0 = new uka[2];
        zlaVar2.H0 = new ArrayList(10);
        zlaVar2.I0 = new ArrayList(10);
        zlaVar2.J0 = new ArrayList(10);
        zlaVar2.K0 = new ArrayList(10);
        zlaVar2.P0 = new aia(zlaVar2, (byte) 14);
        zlaVar2.Q0 = new ArrayList();
        zlaVar2.W0 = new Paint();
        zlaVar2.c1 = new SparseArray[]{new SparseArray(), new SparseArray()};
        zlaVar2.n1 = false;
        zlaVar2.o1 = false;
        zlaVar2.p1 = new int[]{3, 3};
        zlaVar2.u1 = new gja(zlaVar2);
        zlaVar2.v1 = -5.0f;
        zlaVar2.w1 = new ola[9];
        zlaVar2.M1 = new qo((int[]) null);
        zlaVar2.S1 = new SparseArray();
        zlaVar2.V1 = -1;
        zlaVar2.W1 = new dka(zlaVar2);
        zlaVar2.Y1 = 0.0f;
        zlaVar2.g2 = Integer.MAX_VALUE;
        zlaVar2.j2 = new RectF();
        zlaVar2.l2 = -1;
        zlaVar2.m2 = new HashMap();
        zlaVar2.n2 = new HashMap();
        zlaVar2.q2 = true;
        h15 h15Var = new h15();
        zlaVar2.J1 = h15Var;
        h15Var.a(zlaVar2.c0(brb.d6));
        lm0 lm0Var3 = lm0Var == null ? new lm0(h15Var, h15Var, h15Var) : lm0Var;
        zlaVar2.F = i4;
        zlaVar2.I1 = wqbVar2;
        xl4 xl4Var = new xl4(context, null);
        zlaVar2.E = xl4Var;
        xl4Var.setIsSingleCell(true);
        TLRPC.User Y1 = eVar.getMessagesController().Y1(Long.valueOf(j));
        zlaVar2.x1 = rlaVar;
        zlaVar2.G1 = okaVar;
        int[] iArr = rlaVar.c;
        long j2 = rlaVar.s;
        zlaVar2.G = j2;
        int i11 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        int[] iArr2 = {iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5], i11 == 0 ? i : 0, iArr[7], iArr[8]};
        zlaVar2.a1 = iArr2;
        if (userFull != null) {
            profileTab = userFull.main_tab;
        } else {
            profileTab = chatFull2 != null ? chatFull2.main_tab : null;
        }
        if (i2 != 14 && i2 != 10 && i2 != 11 && i2 != 6) {
            if (Y1 != null && Y1.bot && Y1.bot_has_main_app && Y1.bot_can_edit) {
                zlaVar2.b1 = 13;
            } else if (userFull != null && (botInfo = userFull.bot_info) != null && botInfo.has_preview_medias) {
                zlaVar2.b1 = 8;
            } else if ((profileTab instanceof TLRPC.TL_profileTabPosts) && ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || zlaVar2.s0()))) {
                zlaVar2.b1 = 8;
            } else if ((profileTab instanceof TLRPC.TL_profileTabGifts) && ((userFull != null && userFull.stargifts_count > 0) || (chatFull2 != null && chatFull2.stargifts_count > 0))) {
                zlaVar2.b1 = 14;
            } else {
                if (profileTab instanceof TLRPC.TL_profileTabFiles) {
                    int i12 = iArr2[1];
                    i6 = -1;
                    if (i12 == -1 || i12 > 0) {
                        zlaVar2.b1 = 1;
                    }
                } else {
                    i6 = -1;
                }
                if ((profileTab instanceof TLRPC.TL_profileTabGifs) && ((i10 = iArr2[5]) == i6 || i10 > 0)) {
                    zlaVar2.b1 = 5;
                } else if ((profileTab instanceof TLRPC.TL_profileTabLinks) && ((i9 = iArr2[3]) == i6 || i9 > 0)) {
                    zlaVar2.b1 = 3;
                } else if ((profileTab instanceof TLRPC.TL_profileTabMusic) && ((i8 = iArr2[4]) == i6 || i8 > 0)) {
                    zlaVar2.b1 = 4;
                } else if ((profileTab instanceof TLRPC.TL_profileTabVoice) && ((i7 = iArr2[2]) == i6 || i7 > 0)) {
                    zlaVar2.b1 = 2;
                } else if ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || zlaVar2.s0())) {
                    zlaVar2.b1 = zlaVar2.getInitialTab();
                } else if ((userFull == null || userFull.stargifts_count <= 0) && (chatFull2 == null || chatFull2.stargifts_count <= 0)) {
                    int i13 = -1;
                    if (i2 != -1 && i11 == 0) {
                        zlaVar2.b1 = i2;
                    } else {
                        int i14 = 0;
                        while (true) {
                            int[] iArr3 = zlaVar2.a1;
                            if (i14 >= iArr3.length) {
                                break;
                            }
                            int i15 = iArr3[i14];
                            if (i15 == i13 || i15 > 0) {
                                break;
                            }
                            i14++;
                            i13 = -1;
                        }
                        zlaVar2.b1 = i14;
                    }
                } else {
                    zlaVar2.b1 = 14;
                }
            }
        } else {
            zlaVar2.b1 = i2;
        }
        zlaVar2.T0(i2);
        zlaVar2.g1 = chatFull2;
        zlaVar2.h1 = userFull;
        if (chatFull2 != null) {
            zlaVar2.f1 = -chatFull2.migrated_from_chat_id;
        }
        long j3 = j;
        zlaVar2.m1 = j3;
        int i16 = 0;
        while (true) {
            ola[] olaVarArr = zlaVar2.w1;
            if (i16 >= olaVarArr.length) {
                break;
            }
            olaVarArr[i16] = new ola();
            zlaVar2.w1[i16].j[0] = fh3.B(zlaVar2.m1) ? Integer.MIN_VALUE : Integer.MAX_VALUE;
            zlaVar2.w1[i16].j[1] = Integer.MAX_VALUE;
            zlaVar2.J(i16);
            if (zlaVar2.f1 != 0 && zlaVar2.g1 != null && zlaVar2.w1[i16].b[1].size() == 0) {
                ola olaVar = zlaVar2.w1[i16];
                olaVar.j[1] = zlaVar2.g1.migrated_from_max_id;
                olaVar.i[1] = false;
            }
            i16++;
        }
        zlaVar2.y1 = eVar;
        zlaVar2.H = eVar.getActionBar();
        zlaVar2.I = eVar.getSimpleActionBar();
        zlaVar2.p1[0] = zlaVar2.Z0() <= 0 ? rha.p1 : zlaVar2.Z0();
        zlaVar2.p1[1] = zlaVar2.Z0() <= 0 ? rha.q1 : zlaVar2.Z0();
        op7 notificationCenter = eVar.getNotificationCenter();
        notificationCenter.getClass();
        nba nbaVar = new nba(notificationCenter, zlaVar2);
        nbaVar.b(op7.V);
        nbaVar.b(op7.v);
        nbaVar.b(1);
        nbaVar.b(op7.J);
        nbaVar.b(op7.f2);
        nbaVar.b(op7.g2);
        nbaVar.b(op7.h2);
        nbaVar.b(op7.A5);
        nbaVar.b(op7.y5);
        nbaVar.b(op7.g3);
        nbaVar.b(op7.h3);
        nbaVar.b(op7.r);
        nbaVar.b(op7.H3);
        nbaVar.b(op7.Y3);
        nbaVar.b(op7.f1);
        zlaVar2.K1 = nbaVar;
        for (int i17 = 0; i17 < 10; i17++) {
            if (i2 == 4) {
                rja rjaVar = new rja(zlaVar2, context);
                rjaVar.U.c();
                zlaVar2.J0.add(rjaVar);
            }
        }
        zlaVar2.V0 = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        zlaVar2.Y0 = false;
        zlaVar2.Z0 = null;
        tja tjaVar = zlaVar2.M0;
        if (tjaVar != null) {
            tjaVar.g(false);
        }
        zlaVar2.X0 = false;
        Drawable drawable = context.getResources().getDrawable(2131232552);
        zlaVar2.B0 = drawable;
        asb.x(zlaVar2, drawable, brb.b7, wqbVar2, PorterDuff.Mode.MULTIPLY);
        wja wjaVar = zlaVar2.L0;
        int currentTabId = wjaVar != null ? wjaVar.getCurrentTabId() : i2;
        wja wjaVar2 = new wja(zlaVar2, context, zlaVar2.I1);
        int i18 = zlaVar2.b1;
        if (i18 != -1) {
            wjaVar2.setInitialTabId(i18);
            zlaVar2.b1 = -1;
        }
        wjaVar2.c0 = (short) 320;
        int i19 = brb.wi;
        int i20 = brb.vi;
        wjaVar2.M = i19;
        wjaVar2.N = i20;
        wjaVar2.updateColors();
        wjaVar2.setUseMinimalWidth(true);
        wjaVar2.setDelegate(new yja(zlaVar2));
        zlaVar2.L0 = wjaVar2;
        for (int i21 = 1; i21 >= 0; i21--) {
            zlaVar2.c1[i21].clear();
        }
        zlaVar2.d1 = 0;
        zlaVar2.Q0.clear();
        kla klaVar = zlaVar2.U;
        if (klaVar != null) {
            klaVar.x.clear();
        }
        if (zlaVar2 instanceof kg5) {
            f = 10.0f;
        } else {
            eoa eoaVar = zlaVar2.I;
            if (eoaVar != null) {
                loa v = eoaVar.v();
                a = v.a(0, 2131232503);
                if (zlaVar2.k0() || zlaVar2.q0()) {
                    f = 10.0f;
                } else {
                    moa a2 = v.a(0, 2131231248);
                    zlaVar2.J = a2;
                    f = 10.0f;
                    a2.setContentDescription(nd6.M0(2131754834, null));
                    a2.Y(false, false);
                }
            } else {
                f = 10.0f;
                r6 u = zlaVar2.H.u();
                u.addOnLayoutChangeListener(new xja(zlaVar2));
                if (zlaVar2.m1 == zlaVar2.y1.getUserConfig().e() && (zlaVar2.y1 instanceof co6) && zlaVar2.q()) {
                    zlaVar2.p0 = u.a(11, 2131232503);
                }
                a = u.a(0, 0);
            }
            r7 K = a.M().K(new eka(zlaVar2));
            zlaVar2.q0 = K;
            tja tjaVar2 = zlaVar2.M0;
            K.setSearchFieldHint(nd6.M0((tjaVar2 != null && tjaVar2.a() && zlaVar2.getSelectedTab() == 11) ? 2131745564 : 2131745532, null));
            K.setContentDescription(nd6.M0(2131745532, "Search"));
            if (zlaVar2.I != null) {
                ((moa) K).Y(false, false);
            } else {
                K.setTranslationY(hm.L(f));
                zlaVar2.setSearchItemVisibility(zlaVar2.s0() ? 8 : 4);
            }
        }
        ImageView imageView = new ImageView(context);
        zlaVar2.u0 = imageView;
        imageView.setContentDescription(nd6.M0(2131754834, "AccDescrMoreOptions"));
        imageView.setTranslationY(hm.L(f));
        imageView.setVisibility(4);
        if (zlaVar2.I != null || zlaVar2.k0() || zlaVar2.q0()) {
            f2 = 2.0f;
        } else {
            f2 = 2.0f;
            zlaVar2.H.addView(imageView, dve.e(48, 56, 85));
            ?? imageView2 = new ImageView(context);
            zlaVar2.v0 = imageView2;
            imageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            imageView2.e(2131624111, 24, 24);
            imageView2.getAnimatedDrawable().G *= 2.0f;
            imageView2.getAnimatedDrawable().h = true;
            asb.s(imageView2, brb.y8, wqbVar2, PorterDuff.Mode.SRC_IN);
            imageView2.setVisibility(8);
            zlaVar2.H.addView((View) imageView2, dve.e(48, 56, 85));
        }
        imageView.setOnClickListener(new zha(zlaVar2, (byte) 4));
        moa moaVar = zlaVar2.J;
        if (moaVar != null) {
            moaVar.setOnClickListener(new zha(zlaVar2, (byte) 0));
        }
        r7 r7Var = zlaVar2.q0;
        if (r7Var != null && zlaVar2.I == null) {
            EditTextBoldCursor searchField = r7Var.getSearchField();
            int i22 = brb.G6;
            asb.X(searchField, i22, wqbVar2);
            asb.D(searchField, brb.Jj, wqbVar2);
            asb.v(searchField, i22, wqbVar2);
        }
        zlaVar2.A0 = (byte) 0;
        LinearLayout linearLayout = new LinearLayout(context);
        zlaVar2.E0 = linearLayout;
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        linearLayout.setVisibility(4);
        ImageView imageView3 = new ImageView(context);
        zlaVar2.F0 = imageView3;
        imageView3.setScaleType(ImageView.ScaleType.CENTER);
        ge0 ge0Var = new ge0(true);
        zlaVar2.G0 = ge0Var;
        imageView3.setImageDrawable(ge0Var);
        int i23 = brb.y8;
        ge0Var.a(zlaVar2.c0(i23));
        int i24 = brb.z8;
        asb.R(imageView3, brb.e0(zlaVar2.c0(i24), 1), null, asb.M(i24), wqbVar2);
        imageView3.setContentDescription(nd6.M0(2131751974, "Close"));
        linearLayout.addView(imageView3, new LinearLayout.LayoutParams(hm.L(54.0f), -1));
        zlaVar2.Q0.add(imageView3);
        imageView3.setOnClickListener(new zha(zlaVar2, (byte) 1));
        NumberTextView numberTextView = new NumberTextView(context);
        zlaVar2.D0 = numberTextView;
        numberTextView.setTextSize(18);
        numberTextView.setTypeface(hm.o());
        numberTextView.setTextColor(zlaVar2.c0(i23));
        linearLayout.addView(numberTextView, dve.m(1.0f, 0, -1, 18, 0, 0));
        zlaVar2.Q0.add(numberTextView);
        if (!fh3.B(zlaVar2.m1)) {
            if (!zlaVar2.s0()) {
                zlaVar2.x0 = zlaVar2.F(context, 102, 2131232230, nd6.L0(2131754873));
                zlaVar2.w0 = zlaVar2.F(context, 100, 2131232171, nd6.L0(2131750515));
            }
            r7 F = zlaVar2.F(context, 103, 2131232299, nd6.L0(2131746940));
            zlaVar2.y0 = F;
            F.setVisibility(8);
            r7 F2 = zlaVar2.F(context, 104, 2131232419, nd6.L0(2131743467));
            zlaVar2.z0 = F2;
            F2.setVisibility(8);
            zlaVar2.E1();
        }
        zlaVar2.o0 = zlaVar2.F(context, 101, 2131232114, nd6.M0(2131751531, "Delete"));
        zlaVar2.K = new gka(zlaVar2, context);
        zlaVar2.L = new tla(zlaVar2, context);
        zlaVar2.N = new mla(zlaVar2, context, 1);
        zlaVar2.O = new mla(zlaVar2, context, 2);
        zlaVar2.P = new mla(zlaVar2, context, 4);
        zlaVar2.Q = new ila(zlaVar2, context, zlaVar2.y1.getCurrentAccount(), zlaVar2.y1.getResourceProvider());
        zlaVar2.R = new pka(zlaVar2, context);
        zlaVar2.j0 = new wka(zlaVar2, context, 1);
        zlaVar2.k0 = new wka(zlaVar2, context, 4);
        zlaVar2.l0 = new wka(zlaVar2, context, 3);
        zlaVar2.m0 = new ska(zlaVar2, context);
        zlaVar2.S = new nka(zlaVar2, context);
        zlaVar2.T = new lka(zlaVar2, context);
        zlaVar2.U = new kla(zlaVar2, context);
        zlaVar2.V = new lla(zlaVar2, context);
        if (!zlaVar2.s0() && !zlaVar2.h0() && zlaVar2.G == 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", zlaVar2.y1.getUserConfig().e());
            bundle.putInt("chatMode", 3);
            hka hkaVar = new hka(zlaVar2, context, zlaVar2.y1.getParentLayout(), bundle);
            zlaVar2.W = hkaVar;
            long j4 = zlaVar2.m1;
            gw1 gw1Var = hkaVar.a;
            gw1Var.s4 = j4;
            gw1Var.ob = true;
            hkaVar.setClipToOutline(true);
            hkaVar.setOutlineProvider(new ViewOutlineProvider());
        }
        mka mkaVar = new mka(zlaVar2, context);
        zlaVar2.d0 = mkaVar;
        if (zlaVar2.G == 0) {
            mkaVar.e = arrayList;
            mkaVar.d = currentTabId != 7 ? null : chatFull2;
        }
        zlaVar2.f0 = new jka(zlaVar2, context);
        zlaVar2.e0 = new hw5(new kka(zlaVar2));
        zlaVar2.g0 = new wla(zlaVar2, context, false);
        zlaVar2.h0 = new via(zlaVar2, context);
        zlaVar2.i0 = new wla(zlaVar2, context, true);
        zlaVar2.M = new nla(zlaVar2, context);
        boolean l0 = zlaVar2.l0();
        e eVar2 = zlaVar2.y1;
        if (l0) {
            zlaVar2.a0 = new wia(zlaVar2, context, eVar2, zlaVar2.m1);
            lm0Var2 = lm0Var3;
            z = false;
            i5 = 1;
        } else {
            if (eVar2 instanceof ProfileActivity) {
                TextView textView = new TextView(context);
                zlaVar2.t0 = textView;
                textView.setText(nd6.L0(2131745642).toUpperCase());
                textView.setTypeface(hm.o());
                int i25 = brb.Fi;
                asb.X(textView, i25, wqbVar2);
                textView.setTextSize(1, 15.0f);
                textView.setGravity(17);
                asb.R(textView, brb.e0(brb.p1(0.15f, zlaVar2.c0(i25)), 3), null, asb.K(0.15f, i25), wqbVar2);
                textView.setPadding(hm.L(19.0f), 0, hm.L(19.0f), 0);
                ViewGroup viewGroup = zlaVar2.I;
                (viewGroup == null ? zlaVar2.H : viewGroup).addView(textView, dve.e(-2, 56, 85));
                textView.setOnClickListener(new zha(zlaVar2, (byte) 2));
                textView.setVisibility(8);
                textView.setAlpha(0.0f);
                textView.setScaleX(0.4f);
                textView.setScaleY(0.4f);
                e eVar3 = zlaVar2.y1;
                lm0Var2 = lm0Var3;
                i5 = 1;
                xia xiaVar = new xia(zlaVar2, eVar3, context, eVar3.getCurrentAccount(), ((ProfileActivity) zlaVar2.y1).a(), wqbVar2, lm0Var2);
                wqbVar2 = wqbVar2;
                zlaVar2.b0 = xiaVar;
                zlaVar2.F1();
                zlaVar2.c0 = new aja(zlaVar2, context, zlaVar2.getStoriesController().A(zlaVar2.m1, true), new zia(zlaVar2, context, eVar, wqbVar2));
            } else {
                lm0Var2 = lm0Var3;
                i5 = 1;
            }
            z = false;
        }
        zlaVar2.setWillNotDraw(z);
        int i26 = 0;
        int i27 = -1;
        int i28 = 0;
        while (true) {
            uka[] ukaVarArr = zlaVar2.n0;
            if (i28 >= ukaVarArr.length) {
                break;
            }
            if (i28 == 0 && (ukaVar = ukaVarArr[i28]) != null && (cjaVar = ukaVar.x) != null) {
                i27 = cjaVar.K0();
                if (i27 == zlaVar2.n0[i28].x.A() - i5 || (e99Var = (e99) zlaVar2.n0[i28].h.L(i27)) == null) {
                    i27 = -1;
                } else {
                    i26 = e99Var.a.getTop();
                }
            }
            bja bjaVar = new bja(zlaVar2, context);
            zlaVar2.addView(bjaVar, dve.d(-1, -1.0f, 51, 0.0f, zlaVar2.I0(), 0.0f, 0.0f));
            if (i28 == i5) {
                bjaVar.setTranslationX(hm.q.x);
            }
            zlaVar2.n0[i28] = bjaVar;
            bjaVar.O = wqbVar2;
            cja cjaVar2 = new cja(zlaVar2, bjaVar);
            bjaVar.x = cjaVar2;
            cjaVar2.O = new dja(zlaVar2, bjaVar);
            zlaVar2.n0[i28].d = new hd3();
            zlaVar2.n0[i28].d.n(280L);
            zlaVar2.n0[i28].d.o(r53.h);
            uka ukaVar2 = zlaVar2.n0[i28];
            ukaVar2.d.m = false;
            eja ejaVar = new eja(zlaVar2, context, wqbVar2, bjaVar, cjaVar2);
            int i29 = i27;
            ukaVar2.h = ejaVar;
            zlaVar2.n0[i28].h.setFastScrollEnabled(1);
            zlaVar2.n0[i28].h.setScrollingTouchSlop(1);
            zlaVar2.n0[i28].h.setPinnedSectionOffsetY(-hm.L(f2));
            zlaVar2.n0[i28].h.setPadding(0, hm.L(54.0f), 0, 0);
            zlaVar2.n0[i28].h.setItemAnimator(null);
            zlaVar2.n0[i28].h.setClipToPadding(false);
            zlaVar2.n0[i28].h.setSectionsType(2);
            zlaVar2.n0[i28].h.setLayoutManager(cjaVar2);
            uka ukaVar3 = zlaVar2.n0[i28];
            int i30 = i26;
            ukaVar3.addView(ukaVar3.h, dve.c(-1.0f, -1));
            zlaVar2.n0[i28].n = new u99(context);
            uka ukaVar4 = zlaVar2.n0[i28];
            tka tkaVar = ukaVar4.n;
            fja fjaVar = new fja(zlaVar2);
            ukaVar4.r = fjaVar;
            tkaVar.setLayoutManager(fjaVar);
            uka ukaVar5 = zlaVar2.n0[i28];
            ukaVar5.addView(ukaVar5.n, dve.c(-1.0f, -1));
            zlaVar2.n0[i28].n.setVisibility(8);
            zlaVar2.n0[i28].n.i(new hja(bjaVar));
            zlaVar2.n0[i28].h.i(new ija(zlaVar2, bjaVar));
            zlaVar2.n0[i28].h.setOnItemClickListener(new op1(zlaVar2, bjaVar, context, j3, wqbVar, (byte) 1));
            zlaVar2.n0[i28].h.setOnScrollListener(new lja(zlaVar2, bjaVar, cjaVar2));
            zlaVar2.n0[i28].h.setOnItemLongClickListener(new mja(zlaVar2, bjaVar));
            if (i28 == 0 && i29 != -1) {
                cjaVar2.g1(i29, i30);
            }
            uka ukaVar6 = zlaVar2.n0[i28];
            ukaVar6.y = new nja(context, ukaVar6.h);
            zlaVar2.n0[i28].y.setVisibility(8);
            uka ukaVar7 = zlaVar2.n0[i28];
            eja ejaVar2 = ukaVar7.h;
            nja njaVar = ukaVar7.y;
            FrameLayout.LayoutParams c = dve.c(-1.0f, -1);
            a46 a46Var = ejaVar2.c1;
            if (a46Var == null) {
                a46Var = new a46((byte) 17, ejaVar2.getContext(), ejaVar2);
                ejaVar2.c1 = a46Var;
            }
            a46Var.addView(njaVar, c);
            zlaVar2.n0[i28].s = new oja(zlaVar2, context, bjaVar);
            oja ojaVar = zlaVar2.n0[i28].s;
            ojaVar.x = false;
            ojaVar.setClipToOutline(true);
            zlaVar2.n0[i28].s.setOutlineProvider(new ViewOutlineProvider());
            if (i28 != 0) {
                zlaVar2.n0[i28].setVisibility(8);
            }
            uka ukaVar8 = zlaVar2.n0[i28];
            ukaVar8.w = new qja(zlaVar2, context, ukaVar8.s);
            zlaVar2.n0[i28].w.d(8, false);
            zlaVar2.n0[i28].w.setAnimateLayoutChange(true);
            uka ukaVar9 = zlaVar2.n0[i28];
            ukaVar9.addView(ukaVar9.w, dve.c(-1.0f, -1));
            zlaVar2.n0[i28].w.setOnTouchListener(new a12((byte) 25));
            zlaVar2.n0[i28].w.e(true, false);
            zlaVar2.n0[i28].w.d.setText(nd6.M0(2131747866, "NoResult"));
            zlaVar2.n0[i28].w.f.setVisibility(8);
            zlaVar2.n0[i28].w.e.setText(nd6.L0(2131745503));
            zlaVar2.n0[i28].w.f.setVisibility(8);
            uka ukaVar10 = zlaVar2.n0[i28];
            ukaVar10.w.addView(ukaVar10.s, dve.d(-1, -1.0f, 119, 12.0f, 60.0f, 12.0f, 12.0f));
            uka ukaVar11 = zlaVar2.n0[i28];
            ukaVar11.h.setEmptyView(ukaVar11.w);
            zlaVar2.n0[i28].h.r1(0, true);
            uka[] ukaVarArr2 = zlaVar2.n0;
            uka ukaVar12 = ukaVarArr2[i28];
            ukaVar12.E = new ey6(ukaVar12.h, ukaVarArr2[i28].x);
            i28++;
            wqbVar2 = wqbVar;
            i27 = i29;
            i26 = i30;
            i5 = 1;
            j3 = j;
        }
        View view = zlaVar2.c0;
        if (view != null) {
            zlaVar2.addView(view, dve.d(-1, 42.0f, 48, 0.0f, 48.0f, 0.0f, 0.0f));
        }
        dm1 dm1Var = new dm1(context);
        zlaVar2.N0 = dm1Var;
        dm1Var.i0((int) (System.currentTimeMillis() / 1000), false, false);
        dm1Var.setAlpha(0.0f);
        int i31 = brb.nd;
        int i32 = brb.be;
        dm1Var.U0 = i31;
        dm1Var.V0 = i32;
        dm1Var.setTranslationY(-hm.L(48.0f));
        zlaVar2.addView(dm1Var, dve.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
        for (uka ukaVar13 : zlaVar2.n0) {
            b99 fastScroll = ukaVar13.h.getFastScroll();
            if (fastScroll != null) {
                fastScroll.a(lm0Var2, zlaVar2.I != null ? swd.l(wqbVar) : swd.n(wqbVar));
            }
        }
        if (zlaVar2.H()) {
            r14 = 0;
            zlaVar = zlaVar2;
        } else {
            om0 l = zlaVar2.I != null ? swd.l(wqbVar) : swd.n(wqbVar);
            el3 el3Var = new el3(context);
            zlaVar2.S0 = el3Var;
            int L = hm.L(11.0f);
            int i33 = w2;
            el3Var.setPadding(L, i33, hm.L(11.0f), i33);
            jm0 b = lm0Var2.b(el3Var, l);
            b.s(hm.L(24.0f));
            b.r(hm.L(7.0f));
            el3Var.setBlurredBackground(b);
            FrameLayout frameLayout = new FrameLayout(context);
            zlaVar2.T0 = frameLayout;
            el3Var.addView(frameLayout);
            el3Var.j(frameLayout, true, false);
            el3Var.setOnAnimatedHeightChangedListener(new aia(zlaVar2, (byte) 0));
            sja sjaVar = new sja(zlaVar2, context, eVar, this, wqbVar);
            zlaVar2.U0 = sjaVar;
            frameLayout.addView(sjaVar);
            el3Var.setCallFragmentContextView(sjaVar);
            zlaVar2.addView(el3Var, dve.d(-1, -2.0f, 48, -5.0f, 0.0f, -5.0f, 0.0f));
            sjaVar.setDelegate(new bia(zlaVar2));
            jm0 b2 = lm0Var2.b(zlaVar2.L0, l);
            um8.r(b2, hm.L(18.0f), 6.666f);
            zlaVar2.L0.setPadding(0, hm.L(7.0f), 0, hm.L(7.0f));
            zlaVar2.L0.setClipToPadding(false);
            zlaVar2.L0.setBackground(null);
            zlaVar2.L0.setBlurredBackground(b2);
            zlaVar2.L0.setOpen(false);
            zlaVar2.addView(zlaVar2.L0, dve.d(-2, 50.0f, 49, -0.6659999f, 0.0f, -0.6659999f, 0.0f));
            Context context2 = zlaVar2.getContext();
            e eVar4 = zlaVar2.y1;
            tja tjaVar3 = new tja(zlaVar2, context2, eVar4, eVar4.getCurrentAccount(), zlaVar2.h0() ? 0L : zlaVar2.m1, wqbVar);
            zla zlaVar3 = zlaVar2;
            zlaVar3.M0 = tjaVar3;
            tjaVar3.d(lm0Var2, l);
            tjaVar3.setShown(0.0f);
            zlaVar3.addView(tjaVar3, dve.d(-1, 38.0f, 51, 0.0f, 4.0f, 0.0f, 0.0f));
            if (zlaVar3.I == null) {
                jm0 b3 = lm0Var2.b(zlaVar3.E0, l);
                um8.r(b3, hm.L(18.0f), 6.666f);
                zlaVar3.E0.setBackground(b3);
                z2 = false;
                zlaVar3.E0.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
                zlaVar3.addView(zlaVar3.E0, dve.e(-1, 50, 51));
            } else {
                z2 = false;
            }
            zlaVar3.n();
            zlaVar = zlaVar3;
            r14 = z2;
        }
        zlaVar.N1(r14);
        zlaVar.z1(r14);
        zlaVar.B(r14, r14);
        if (zlaVar.a1[r14] >= 0) {
            zlaVar.G0(r14);
        }
        aja ajaVar = zlaVar.c0;
        if (ajaVar == null || i3 <= 0) {
            return;
        }
        ajaVar.setInitialTabId(i3);
    }

    public static cj G(int i, long j, wqb wqbVar, Context context) {
        cj cjVar = new cj(context, wqbVar);
        ImageView imageView = (ImageView) cjVar.d;
        TextView textView = (TextView) cjVar.c;
        if (i == 0) {
            if (fh3.B(j)) {
                textView.setText(nd6.M0(2131747895, null));
                return cjVar;
            }
            textView.setText(nd6.M0(2131747897, null));
            return cjVar;
        } else if (i == 1) {
            if (fh3.B(j)) {
                textView.setText(nd6.M0(2131747856, null));
                return cjVar;
            }
            textView.setText(nd6.M0(2131747857, null));
            return cjVar;
        } else if (i == 2) {
            if (fh3.B(j)) {
                textView.setText(nd6.M0(2131747851, null));
                return cjVar;
            }
            textView.setText(nd6.M0(2131747852, null));
            return cjVar;
        } else if (i == 3) {
            if (fh3.B(j)) {
                textView.setText(nd6.M0(2131747853, null));
                return cjVar;
            }
            textView.setText(nd6.M0(2131747854, null));
            return cjVar;
        } else if (i == 4) {
            if (fh3.B(j)) {
                textView.setText(nd6.M0(2131747858, null));
                return cjVar;
            }
            textView.setText(nd6.M0(2131747859, null));
            return cjVar;
        } else if (i == 5) {
            if (fh3.B(j)) {
                textView.setText(nd6.M0(2131747855, null));
                return cjVar;
            }
            textView.setText(nd6.M0(2131747907, null));
            return cjVar;
        } else if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(nd6.M0(2131747905, null));
            return cjVar;
        } else {
            if (i == 7) {
                imageView.setImageDrawable(null);
                textView.setText("");
            }
            return cjVar;
        }
    }

    public static int Q(View view) {
        if (view instanceof dma) {
            return ((dma) view).getMessageId();
        }
        if (view instanceof tha) {
            return ((tha) view).getMessage().e1();
        }
        if (view instanceof pha) {
            return ((pha) view).getMessage().e1();
        }
        return 0;
    }

    public static TLRPC.ProfileTab Y(int i, boolean z) {
        if (i != 8 && i != 14 && !z) {
            return null;
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                if (i != 8) {
                                    if (i != 14) {
                                        return null;
                                    }
                                    return new TLRPC.TL_profileTabGifts();
                                }
                                return new TLRPC.TL_profileTabPosts();
                            }
                            return new TLRPC.TL_profileTabGifs();
                        }
                        return new TLRPC.TL_profileTabMusic();
                    }
                    return new TLRPC.TL_profileTabLinks();
                }
                return new TLRPC.TL_profileTabVoice();
            }
            return new TLRPC.TL_profileTabFiles();
        }
        return new TLRPC.TL_profileTabMedia();
    }

    public static int Z(TLRPC.ProfileTab profileTab) {
        if (profileTab instanceof TLRPC.TL_profileTabPosts) {
            return 8;
        }
        if (profileTab instanceof TLRPC.TL_profileTabMedia) {
            return 0;
        }
        if (profileTab instanceof TLRPC.TL_profileTabGifts) {
            return 14;
        }
        if (profileTab instanceof TLRPC.TL_profileTabMusic) {
            return 4;
        }
        if (profileTab instanceof TLRPC.TL_profileTabVoice) {
            return 2;
        }
        if (profileTab instanceof TLRPC.TL_profileTabLinks) {
            return 3;
        }
        if (profileTab instanceof TLRPC.TL_profileTabFiles) {
            return 1;
        }
        if (profileTab instanceof TLRPC.TL_profileTabGifs) {
            return 5;
        }
        return -1;
    }

    public static z8b b(zla zlaVar) {
        return zlaVar.getStoriesController();
    }

    public long getPlaylistTopicId() {
        if (de2.b0(this.y1.getCurrentAccount(), this.m1)) {
            return this.G;
        }
        return 0L;
    }

    public z8b getStoriesController() {
        return ye7.t1(this.y1.getCurrentAccount()).P1();
    }

    public static boolean j0(int i) {
        if (i != 8 && i != 9 && !t0(i)) {
            return false;
        }
        return true;
    }

    public static void k1(int i, View view) {
        if (view != null && (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            if (marginLayoutParams.topMargin != i) {
                marginLayoutParams.topMargin = i;
                view.setLayoutParams(marginLayoutParams);
            }
        }
    }

    public static void m1(uka ukaVar, ola[] olaVarArr, boolean z) {
        naa naaVar;
        if (z) {
            if (rha.r1 > 0 && ukaVar.G == null && !ukaVar.I && ukaVar.h.getFastScroll() != null && ukaVar.h.getFastScroll().b0 && ukaVar.h.getFastScroll().getVisibility() == 0 && olaVarArr[0].e() >= 50) {
                int i = rha.r1;
                int i2 = i - 1;
                if (i != i2) {
                    rha.r1 = i2;
                    org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", rha.r1).apply();
                }
                ukaVar.I = true;
                Context context = ukaVar.getContext();
                xt8 xt8Var = new xt8(context, (byte) 7);
                TextView textView = new TextView(context);
                te4.u(14.0f, 2131745104, 1, textView, null);
                textView.setMaxLines(3);
                int i3 = brb.gg;
                asb.X(textView, i3, null);
                int L = hm.L(6.0f);
                int i4 = brb.hg;
                ShapeDrawable b0 = brb.b0(L, brb.w0(null, i4, false));
                wrb M = asb.M(i4);
                xt8Var.setBackground(b0);
                asb.j(xt8Var, b0, M, null, null);
                xt8Var.addView(textView, dve.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
                ?? view = new View(context);
                view.a = new Random();
                Paint paint = new Paint(1);
                view.b = paint;
                Paint paint2 = new Paint(1);
                view.c = paint2;
                view.f = 1.0f;
                view.h = 0.0f;
                paint.setColor(co2.p(brb.w0(null, i3, false), 76));
                paint2.setColor(brb.w0(null, i3, false));
                Paint paint3 = new Paint();
                view.d = paint3;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint3.setShader(new LinearGradient(0.0f, hm.L(4.0f), 0.0f, 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
                PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
                paint3.setXfermode(new PorterDuffXfermode(mode));
                Paint paint4 = new Paint();
                view.e = paint4;
                paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, hm.L(4.0f), new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
                paint4.setXfermode(new PorterDuffXfermode(mode));
                xt8Var.addView((View) view, dve.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                ukaVar.G = xt8Var;
                ukaVar.addView(xt8Var, dve.c(-2.0f, -2));
                ukaVar.G.setAlpha(0.0f);
                ukaVar.G.setScaleX(0.8f);
                ukaVar.G.setScaleY(0.8f);
                ukaVar.G.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                ukaVar.invalidate();
                naa naaVar2 = new naa(ukaVar, xt8Var, (byte) 4);
                ukaVar.H = naaVar2;
                hm.d3(naaVar2, 4000L);
            }
        } else if (ukaVar.G != null && (naaVar = ukaVar.H) != null) {
            hm.r(naaVar);
            ukaVar.H.run();
            ukaVar.H = null;
            ukaVar.G = null;
        }
    }

    public void setHeaderEnabled(boolean z) {
        eoa eoaVar = this.I;
        if (eoaVar != null) {
            eoaVar.setEnabled(z);
        } else {
            this.H.setEnabled(z);
        }
    }

    private void setPageOverscan(tka tkaVar) {
        if (this.c2 && tkaVar != null) {
            tkaVar.j3 = true;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) tkaVar.getLayoutParams();
            if (marginLayoutParams != null) {
                int i = marginLayoutParams.topMargin;
                int i2 = -this.e2;
                if (i != i2 || marginLayoutParams.bottomMargin != (-this.f2)) {
                    marginLayoutParams.topMargin = i2;
                    marginLayoutParams.bottomMargin = -this.f2;
                    tkaVar.setLayoutParams(marginLayoutParams);
                }
            }
        }
    }

    public void setSearchItemVisibility(int i) {
        r7 r7Var = this.q0;
        if (r7Var == null) {
            return;
        }
        if (this.I != null) {
            B(true, true);
        } else {
            r7Var.setVisibility(i);
        }
    }

    public static boolean t0(int i) {
        if ((i & (-65536)) == 65536) {
            return true;
        }
        return false;
    }

    public final boolean A(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zla.A(android.view.MotionEvent):boolean");
    }

    public final void A0(int i, TL_stories.StoryItem storyItem) {
        getStoriesController().b(i, this.m1, storyItem);
    }

    public final void A1(a8 a8Var, a8 a8Var2, Runnable runnable) {
        if (this.L1) {
            return;
        }
        if (!a8Var2.getCheckView().a.q && a8Var.getCheckView().a.q) {
            float f = -this.v1;
            this.v1 = f;
            hm.A3(f, a8Var, null);
            return;
        }
        a8Var.setChecked(!a8Var.getCheckView().a.q);
        runnable.run();
    }

    public final void B(boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        if (this.I != null) {
            int closestTab = getClosestTab();
            boolean z5 = false;
            if (this.q2 && !o0()) {
                z3 = true;
            } else {
                z3 = false;
            }
            r7 r7Var = this.q0;
            if (r7Var != null) {
                if (z3 && q() && (p0(closestTab) || (closestTab == 11 && h0()))) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                ((moa) r7Var).Y(z4, z);
            }
            moa moaVar = this.J;
            if (moaVar != null) {
                if (z3 && q() && !k0() && f0(closestTab)) {
                    z5 = true;
                }
                moaVar.Y(z5, z2);
            }
        }
    }

    public final void B0(int i, TL_stories.StoryItem storyItem, String str) {
        p59 p59Var = new p59(this, i, storyItem, (byte) 7);
        z8b storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        storiesController.e0(i, this.m1, arrayList);
        d41.b0(this.y1).K(2131623980, hm.S2(nd6.G(1, "StoryRemovedFromAlbumTitle", str)), nd6.M0(2131743508, null), p59Var).j();
    }

    public final void B1() {
        if (this.I == null) {
            try {
                int c0 = c0(brb.y8);
                int c02 = c0(brb.z8);
                if (c0 != this.r2 || c02 != this.s2) {
                    this.r2 = c0;
                    this.s2 = c02;
                    r7[] r7VarArr = {this.x0, this.w0, this.y0, this.z0, this.o0};
                    for (int i = 0; i < 5; i++) {
                        r7 r7Var = r7VarArr[i];
                        if (r7Var != null) {
                            r7Var.setIconColor(c0);
                            if (r7Var.getBackground() != null) {
                                brb.F1(r7Var.getBackground(), c02, true);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }

    public final void C() {
        char c;
        char c2;
        float abs;
        View childAt;
        int S;
        float f;
        float measuredWidth;
        uka[] ukaVarArr = this.n0;
        uka ukaVar = ukaVarArr[0];
        if (ukaVar != null && ukaVarArr[1] != null) {
            float f2 = 0.0f;
            aja ajaVar = this.c0;
            if (ajaVar != null) {
                if (j0(ukaVar.F) && ukaVarArr[0].F != 9) {
                    c = 1;
                } else {
                    c = 0;
                }
                if (ukaVarArr[1].getVisibility() == 0) {
                    if (j0(ukaVarArr[1].F) && ukaVarArr[1].F != 9) {
                        c2 = 1;
                    } else {
                        c2 = 0;
                    }
                } else {
                    c2 = c;
                }
                if (c == c2) {
                    if (c != 0) {
                        measuredWidth = 0.0f;
                        abs = 1.0f;
                    } else {
                        measuredWidth = ukaVarArr[0].getMeasuredWidth();
                        abs = 0.0f;
                    }
                    ajaVar.setTranslationX(measuredWidth);
                } else {
                    ajaVar.setTranslationX(ukaVarArr[c ^ 1].getTranslationX());
                    abs = 1.0f - (Math.abs(ajaVar.getTranslationX()) / ajaVar.getMeasuredWidth());
                }
                float f3 = 0.0f;
                for (int i = 0; i < ukaVarArr.length; i++) {
                    if (ukaVarArr[i].getVisibility() == 0) {
                        eja ejaVar = ukaVarArr[i].h;
                        if (ejaVar.getChildCount() == 0) {
                            childAt = null;
                        } else {
                            childAt = ejaVar.getChildAt(0);
                        }
                        if (childAt == null) {
                            S = -1;
                        } else {
                            S = RecyclerView.S(childAt);
                        }
                        if (S == 0) {
                            f = childAt.getY() - ejaVar.getPaddingTop();
                        } else if (ejaVar.getChildCount() == 0) {
                            f = 0.0f;
                        } else {
                            f = -hm.L(48.0f);
                        }
                        f3 += Utilities.l(1.0f - (ukaVarArr[i].getTranslationX() / ukaVarArr[i].getMeasuredWidth())) * f;
                    }
                }
                float l = Utilities.l(1.0f - ((-f3) / hm.N(48.0f)));
                float R1 = hm.R1(0.9f, 1.0f, l);
                ajaVar.setAlpha(l);
                ajaVar.setScaleX(R1);
                ajaVar.setScaleY(R1);
                ajaVar.setTranslationY(this.O1 + f3);
                f2 = abs;
            }
            el3 el3Var = this.S0;
            if (el3Var != null) {
                el3Var.setTranslationY(this.O1);
            }
            if (this.Y1 != f2) {
                this.Y1 = f2;
                invalidate();
            }
        }
    }

    public final void C0(TL_stories.StoryItem storyItem) {
        getStoriesController().r0(this.m1, new ArrayList(Collections.singletonList(storyItem)), false, null);
        d41.b0(this.y1).G(2131623980, 5000, nd6.G(1, "StoryArchived", new Object[0])).j();
    }

    public final void C1() {
        if (n0()) {
            post(new aia(this, (byte) 12));
            return;
        }
        gka gkaVar = this.K;
        if (gkaVar != null) {
            gkaVar.f();
        }
        mla mlaVar = this.N;
        if (mlaVar != null) {
            mlaVar.f();
        }
        mla mlaVar2 = this.O;
        if (mlaVar2 != null) {
            mlaVar2.f();
        }
        nla nlaVar = this.M;
        if (nlaVar != null) {
            nlaVar.X(false);
        }
        mla mlaVar3 = this.P;
        if (mlaVar3 != null) {
            mlaVar3.f();
        }
        ila ilaVar = this.Q;
        if (ilaVar != null) {
            ilaVar.f();
        }
        pka pkaVar = this.R;
        if (pkaVar != null) {
            pkaVar.f();
        }
        jka jkaVar = this.f0;
        if (jkaVar != null) {
            jkaVar.f();
        }
        for (yla ylaVar : this.m2.values()) {
            ylaVar.c.f();
        }
    }

    public final boolean D() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zla.D():boolean");
    }

    public final void D0(int i, long j, ArrayList arrayList) {
        getStoriesController().a(i, j, arrayList);
    }

    public final void D1(uka ukaVar, boolean z) {
        boolean z2;
        Integer num = 1;
        int i = 0;
        if (ukaVar.b && this.d) {
            z2 = true;
        } else {
            z2 = false;
        }
        b99 fastScroll = ukaVar.h.getFastScroll();
        ObjectAnimator objectAnimator = ukaVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            ukaVar.c.cancel();
        }
        if (!z) {
            fastScroll.animate().setListener(null).cancel();
            if (!z2) {
                i = 8;
            }
            fastScroll.setVisibility(i);
            if (!z2) {
                num = null;
            }
            fastScroll.setTag(num);
            fastScroll.setAlpha(1.0f);
            fastScroll.setScaleX(1.0f);
            fastScroll.setScaleY(1.0f);
            return;
        }
        Property property = View.ALPHA;
        if (z2) {
            if (fastScroll.getTag() == null) {
                fastScroll.animate().setListener(null).cancel();
                if (fastScroll.getVisibility() != 0) {
                    fastScroll.setVisibility(0);
                    fastScroll.setAlpha(0.0f);
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScroll, property, fastScroll.getAlpha(), 1.0f);
                ukaVar.c = ofFloat;
                ofFloat.setDuration(150L).start();
                fastScroll.setTag(num);
            }
        } else if (fastScroll.getTag() != null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, property, fastScroll.getAlpha(), 0.0f);
            ofFloat2.addListener(new kg4(fastScroll));
            ukaVar.c = ofFloat2;
            ofFloat2.setDuration(150L).start();
            fastScroll.animate().setListener(null).cancel();
            fastScroll.setTag(null);
        }
    }

    public final boolean E(boolean z) {
        SparseArray[] sparseArrayArr;
        if (!this.F1) {
            return false;
        }
        int i = 1;
        while (true) {
            sparseArrayArr = this.c1;
            if (i < 0) {
                break;
            }
            sparseArrayArr[i].clear();
            i--;
        }
        this.d1 = 0;
        J0(sparseArrayArr[0]);
        wia wiaVar = this.a0;
        if (wiaVar != null) {
            wiaVar.h();
            wiaVar.j();
        }
        l1(false);
        J1(z);
        kla klaVar = this.U;
        if (klaVar != null) {
            klaVar.x.clear();
        }
        return true;
    }

    public final void E0(int i, long j) {
        o8b A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        TL_stories.TL_deleteAlbum tL_deleteAlbum = new TL_stories.TL_deleteAlbum();
        tL_deleteAlbum.peer = ye7.t1(i2).k1(A.b);
        tL_deleteAlbum.album_id = ((t8b) A.h.remove(c)).a;
        ConnectionsManager.getInstance(i2).sendRequest(tL_deleteAlbum, null);
        A.f(true);
    }

    public final void E1() {
        boolean z;
        float f;
        r7 r7Var = this.w0;
        if (r7Var != null) {
            if (!this.y1.getMessagesController().F2(this.m1) && !e0()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                f = 0.5f;
            } else {
                f = 1.0f;
            }
            r7Var.setAlpha(f);
            if (z) {
                if (r7Var.getBackground() != null) {
                    r7Var.setBackground(null);
                }
            } else if (r7Var.getBackground() == null) {
                int i = brb.z8;
                hg0 f0 = brb.f0(c0(i), 5, -1);
                wrb M = asb.M(i);
                r7Var.setBackground(f0);
                asb.j(r7Var, f0, null, M, this.I1);
            }
        }
    }

    public final r7 F(Context context, int i, int i2, String str) {
        r7 r7Var;
        eoa eoaVar = this.I;
        if (eoaVar != null) {
            r7Var = eoaVar.s().a(i, i2);
        } else {
            int i3 = brb.z8;
            int c0 = c0(i3);
            int i4 = brb.y8;
            r7 r7Var2 = new r7(context, null, c0, c0(i4), false, null);
            r7Var2.setIcon(i2);
            r7Var2.setDuplicateParentStateEnabled(false);
            this.E0.addView(r7Var2, new LinearLayout.LayoutParams(hm.L(54.0f), -1));
            this.Q0.add(r7Var2);
            t49 iconView = r7Var2.getIconView();
            wqb wqbVar = this.I1;
            if (iconView != null) {
                asb.s(r7Var2.getIconView(), i4, wqbVar, PorterDuff.Mode.SRC_IN);
            }
            if (r7Var2.getBackground() != null) {
                Drawable background = r7Var2.getBackground();
                wrb M = asb.M(i3);
                r7Var2.setBackground(background);
                asb.j(r7Var2, background, null, M, wqbVar);
            }
            r7Var = r7Var2;
        }
        r7Var.setContentDescription(str);
        r7Var.setOnClickListener(new ib(this, i, (byte) 7));
        return r7Var;
    }

    public final void F0(int i, String str, long j) {
        o8b A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((t8b) A.h.get(c)).b = str;
        TL_stories.TL_updateAlbum tL_updateAlbum = new TL_stories.TL_updateAlbum();
        tL_updateAlbum.peer = ye7.t1(i2).k1(A.b);
        tL_updateAlbum.album_id = i;
        tL_updateAlbum.title = str;
        ConnectionsManager.getInstance(i2).sendRequest(tL_updateAlbum, null);
        A.f(true);
    }

    public final void F1() {
        int i;
        xia xiaVar = this.b0;
        if (xiaVar != null) {
            int L = hm.L(48.0f) + this.d2;
            el3 el3Var = this.S0;
            if (el3Var != null) {
                i = (int) el3Var.c(hm.L(7.0f));
            } else {
                i = 0;
            }
            xiaVar.setPaddingTop(L + i);
        }
    }

    public final void G0(boolean z) {
        long j = this.G;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0 && !q0()) {
            for (int i2 = 0; i2 < 4; i2++) {
                int i3 = t2[i2];
                ola[] olaVarArr = this.w1;
                if (!olaVarArr[i3].h || z) {
                    long j2 = this.m1;
                    if (!fh3.B(j2)) {
                        olaVarArr[i3].h = false;
                        TLRPC.TL_messages_getSearchResultsPositions tL_messages_getSearchResultsPositions = new TLRPC.TL_messages_getSearchResultsPositions();
                        if (i3 == 0) {
                            byte b = olaVarArr[i3].q;
                            if (b == 1) {
                                tL_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterPhotos();
                            } else if (b == 2) {
                                tL_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterVideo();
                            } else {
                                tL_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterPhotoVideo();
                            }
                        } else if (i3 == 1) {
                            tL_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterDocument();
                        } else if (i3 == 2) {
                            tL_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterRoundVoice();
                        } else {
                            tL_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterMusic();
                        }
                        tL_messages_getSearchResultsPositions.limit = 100;
                        e eVar = this.y1;
                        tL_messages_getSearchResultsPositions.peer = eVar.getMessagesController().k1(j2);
                        if (i != 0 && eVar.getUserConfig().e() == j2) {
                            tL_messages_getSearchResultsPositions.flags |= 4;
                            tL_messages_getSearchResultsPositions.saved_peer_id = eVar.getMessagesController().k1(j);
                        }
                        ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(tL_messages_getSearchResultsPositions, new kp6(this, olaVarArr[i3].p, i3, (byte) 2)), eVar.getClassGuid());
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        }
    }

    public final void G1(boolean z) {
        xia xiaVar;
        aja ajaVar;
        boolean z2 = true;
        B(true, true);
        t49 t49Var = this.v0;
        if (t49Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.Y0 && (((xiaVar = this.b0) == null || !xiaVar.g()) && ((ajaVar = this.c0) == null || !ajaVar.f))) {
            f = Utilities.i(this.r0 + this.s0, 1.0f, 0.0f);
        }
        t49Var.setAlpha(f);
        if (z) {
            if (U(1.0f) <= 0.5f) {
                z2 = false;
            }
            j(z2);
        } else if (this.A0 == 2) {
            if (this.s0 <= 0.1f) {
                z2 = false;
            }
            j(z2);
        } else {
            if (this.r0 >= 0.1f) {
                z2 = false;
            }
            j(z2);
        }
    }

    public boolean H() {
        return this instanceof kg5;
    }

    public final void H0(int i) {
        int i2;
        int i3 = 2;
        ola[] olaVarArr = this.w1;
        if (i == 0) {
            byte b = olaVarArr[0].q;
            if (b == 1) {
                i3 = 6;
            } else if (b == 2) {
                i3 = 7;
            } else {
                i2 = 0;
            }
            i2 = i3;
        } else if (i == 1) {
            i2 = 1;
        } else {
            if (i != 2) {
                i3 = 4;
                if (i != 4) {
                    i3 = 5;
                    if (i != 5) {
                        i3 = 3;
                    }
                }
            }
            i2 = i3;
        }
        olaVarArr[i].g = true;
        e eVar = this.y1;
        eVar.getMediaDataController().Q0(this.m1, 50, 0, olaVarArr[i].k, i2, this.G, 1, eVar.getClassGuid(), olaVarArr[i].p, null, null);
    }

    public final void H1(uka ukaVar) {
        boolean z;
        boolean e1 = ukaVar.h.e1();
        if (e1) {
            ukaVar.h.setSectionsDrawBackground(this.c2);
        }
        if (this.c2 && !e1 && ukaVar.F != 15) {
            z = true;
        } else {
            z = false;
        }
        ukaVar.setDrawPageBackground(z);
        if (ukaVar.F == 15) {
            Drawable drawable = ukaVar.P;
            if (drawable == null) {
                drawable = ukaVar.getBackground();
            }
            Drawable d = ap8.d(drawable, this.y1.getCurrentAccount(), this.m1, brb.I.o());
            if (!this.c2) {
                ukaVar.setWallpaper(null);
                ukaVar.setBackground(d);
                ukaVar.setOutlineProvider(new yj((byte) 17));
                ukaVar.setClipToOutline(true);
                return;
            }
            ukaVar.setBackground(null);
            ukaVar.setClipToOutline(false);
            ukaVar.setWallpaper(d);
            return;
        }
        ukaVar.setClipToOutline(false);
        ukaVar.setBackground(null);
        ukaVar.setWallpaper(null);
    }

    public final boolean I(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        uka[] ukaVarArr = this.n0;
        motionEvent.offsetLocation(x - ukaVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - ukaVarArr[0].getY()) - ukaVarArr[0].h.getFastScroll().getY());
        return ukaVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public int I0() {
        return 0;
    }

    public final void I1(uka ukaVar) {
        boolean z;
        float f;
        int i;
        float f2;
        int i2 = ukaVar.F;
        if (i2 != 0 && !j0(i2)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            f = 0.0f;
        } else {
            f = 12.0f;
        }
        if (z) {
            i = 8;
        } else {
            i = 12;
        }
        float f3 = i + 48;
        if (z) {
            f2 = 0.0f;
        } else {
            f2 = 12.0f;
        }
        FrameLayout.LayoutParams d = dve.d(-1, -1.0f, 119, f, f3, f2, f2);
        d.topMargin = X(ukaVar.F) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = ukaVar.s.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        ukaVar.s.setLayoutParams(d);
    }

    public final boolean J(int i) {
        ola[] olaVarArr = this.x1.n;
        if (olaVarArr == null) {
            return false;
        }
        ola[] olaVarArr2 = this.w1;
        if (i == 0) {
            ola olaVar = olaVarArr2[i];
            if (!olaVar.h) {
                int[] iArr = olaVar.f;
                int[] iArr2 = olaVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = olaVarArr2[i].f;
            int[] iArr4 = olaVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        olaVarArr2[i].a.addAll(olaVarArr[i].a);
        olaVarArr2[i].c.addAll(olaVarArr[i].c);
        for (Map.Entry entry : olaVarArr[i].d.entrySet()) {
            olaVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i2 = 0; i2 < 2; i2++) {
            olaVarArr2[i].b[i2] = olaVarArr[i].b[i2].clone();
            ola olaVar2 = olaVarArr2[i];
            int[] iArr5 = olaVar2.j;
            ola olaVar3 = olaVarArr[i];
            iArr5[i2] = olaVar3.j[i2];
            olaVar2.i[i2] = olaVar3.i[i2];
        }
        olaVarArr2[i].e.addAll(olaVarArr[i].e);
        return !olaVarArr[i].a.isEmpty();
    }

    public final void J1(boolean z) {
        int i = 0;
        while (true) {
            uka[] ukaVarArr = this.n0;
            if (i < ukaVarArr.length) {
                int childCount = ukaVarArr[i].h.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = ukaVarArr[i].h.getChildAt(i2);
                    if (childAt instanceof tha) {
                        ((tha) childAt).b(false, z);
                    } else if (childAt instanceof dma) {
                        ((dma) childAt).i(false, z);
                    } else if (childAt instanceof wha) {
                        ((wha) childAt).f(false, z);
                    } else if (childAt instanceof pha) {
                        ((pha) childAt).e(false, z);
                    } else if (childAt instanceof by2) {
                        ((by2) childAt).c(false, z);
                    } else if (childAt instanceof xg3) {
                        ((xg3) childAt).e0(false, z);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final boolean K(int i, yka ykaVar) {
        final ?? r15;
        yka ykaVar2;
        yka ykaVar3;
        boolean z;
        boolean z2;
        s8b s8bVar;
        TLRPC.Chat N0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        wia wiaVar;
        wia wiaVar2;
        ?? r11;
        byte b;
        int i2;
        vza vzaVar;
        boolean w;
        String str;
        a8 a8Var;
        boolean z3;
        yka ykaVar4;
        a8 a8Var2;
        a8 a8Var3;
        yla u1;
        boolean j0 = j0(i);
        e eVar = this.y1;
        int currentAccount = eVar.getCurrentAccount();
        ye7 t1 = ye7.t1(currentAccount);
        long j = this.m1;
        TLRPC.User Y1 = t1.Y1(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        if (t0(i) && h && (u1 = u1(i)) != null) {
            int i3 = u1.b;
            ykaVar.Y(2131231768, new eia(this, i3, (byte) 0), nd6.M0(2131744423, null), false, true);
            g(ykaVar, eVar, this.m1, i3);
            ykaVar.Y(2131232798, new eia(this, i3, (byte) 2), nd6.M0(2131744415, null), false, true);
            ykaVar.Y(2131232114, new eia(this, i3, (byte) 3), nd6.M0(2131744421, null), true, true);
            ykaVar.C();
            h(ykaVar);
            return true;
        }
        if (i == 14) {
            xia xiaVar = this.b0;
            if (xiaVar != null) {
                qw8 currentPage = xiaVar.getCurrentPage();
                if (currentPage == null) {
                    vzaVar = null;
                } else {
                    vzaVar = currentPage.e;
                }
                if (vzaVar != null) {
                    long j2 = xiaVar.c;
                    int i4 = xiaVar.b;
                    if (j2 == aec.h(i4).e()) {
                        w = true;
                    } else if (j2 >= 0) {
                        w = false;
                    } else {
                        w = de2.w(5, ye7.t1(i4).N0(Long.valueOf(-j2)));
                    }
                    Runnable[] runnableArr = new Runnable[1];
                    if (!vzaVar.c) {
                        str = 0;
                        a8Var = ykaVar.Y(2131231895, new naa(vzaVar, runnableArr, (byte) 5), nd6.M0(2131750124, null), false, false);
                        z3 = true;
                    } else {
                        str = 0;
                        a8Var = null;
                        z3 = false;
                    }
                    if (xiaVar.b()) {
                        ykaVar.Y(2131231830, new aia(this, (byte) 10), nd6.M0(2131750025, str), false, true);
                        z3 = true;
                    }
                    if (xiaVar.e.h()) {
                        if (vzaVar.i().isEmpty() && !currentPage.d) {
                            ykaVar4 = ykaVar;
                        } else {
                            ykaVar.Y(2131232798, new aia(this, (byte) 11), nd6.M0(2131749959, str), false, true);
                            ykaVar4 = ykaVar;
                        }
                        z3 = true;
                    } else {
                        ykaVar4 = ykaVar;
                    }
                    if (z3) {
                        ykaVar4.C();
                    }
                    a8 H = ykaVar4.H(nd6.M0(2131750122, str));
                    a8 H2 = ykaVar4.H(nd6.M0(2131750126, str));
                    a8 H3 = ykaVar4.H(nd6.M0(2131750121, str));
                    a8 H4 = ykaVar4.H(nd6.M0(2131750123, str));
                    if (w) {
                        ykaVar4.C();
                        a8 H5 = ykaVar4.H(nd6.M0(2131750128, str));
                        a8Var3 = ykaVar4.H(nd6.M0(2131750127, str));
                        a8Var2 = H5;
                    } else {
                        a8Var2 = str;
                        a8Var3 = a8Var2;
                    }
                    vza vzaVar2 = vzaVar;
                    x4a x4aVar = new x4a(a8Var, vzaVar2, H, H2, H3, H4, w, a8Var2, a8Var3);
                    a8 a8Var4 = a8Var2;
                    a8 a8Var5 = a8Var3;
                    runnableArr[0] = x4aVar;
                    x4aVar.run();
                    uw8.j(H, vzaVar2, runnableArr[0], 1);
                    uw8.j(H2, vzaVar2, runnableArr[0], 2);
                    uw8.j(H3, vzaVar2, runnableArr[0], 4);
                    uw8.j(H4, vzaVar2, runnableArr[0], 8);
                    if (w) {
                        uw8.j(a8Var4, vzaVar2, runnableArr[0], 256);
                        uw8.j(a8Var5, vzaVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        } else if (i == 13 && Y1 != null && Y1.bot && Y1.bot_has_main_app && Y1.bot_can_edit && (wiaVar = this.a0) != null) {
            int itemsCount = wiaVar.getItemsCount();
            if (itemsCount < eVar.getMessagesController().m4.A2.f()) {
                r11 = 0;
                wiaVar2 = wiaVar;
                b = 5;
                ykaVar.Y(2131232050, new aia(this, (byte) 3), nd6.M0(2131746412, null), false, true);
            } else {
                wiaVar2 = wiaVar;
                r11 = 0;
                b = 5;
            }
            if (itemsCount > 1 && !wiaVar2.d()) {
                ykaVar.Y(2131232798, new aia(this, (byte) 4), nd6.M0(2131746385, r11), false, true);
            }
            if (itemsCount > 0) {
                if (wiaVar2.d()) {
                    i2 = 2131746383;
                } else {
                    i2 = 2131746384;
                }
                ykaVar.Y(2131232363, new aia(this, b), nd6.M0(i2, r11), false, true);
            }
            if (!TextUtils.isEmpty(wiaVar2.getCurrentLang())) {
                ykaVar.Y(2131232114, new aia(this, (byte) 6), nd6.a0(r11, r11, 2131746386, s6c.K0(wiaVar2.getCurrentLang(), r11, r11)), true, true);
                return true;
            }
        } else if (i == 11) {
            ykaVar.Y(2131232119, new aia(this, (byte) 7), nd6.M0(2131745560, null), false, true);
            ykaVar.C();
            ykaVar.Y(2131232189, new aia(this, (byte) 8), nd6.M0(2131754383, null), false, true);
            ykaVar.Y(2131232114, new aia(this, (byte) 9), nd6.M0(2131751523, null), false, true);
            return true;
        } else {
            if ((i == 8 || t0(i)) && h) {
                r15 = 1;
                ykaVar2 = ykaVar;
                ykaVar2.Y(2131231770, new aia(this, (byte) 1), nd6.M0(2131744432, null), false, true);
                ykaVar2.C();
            } else {
                ykaVar2 = ykaVar;
                r15 = 1;
            }
            h(ykaVar2);
            if (!fh3.B(j)) {
                if (Y1 == null || !Y1.bot) {
                    ykaVar2.Y(2131232083, new eia(this, i, r15), nd6.M0(2131752591, null), false, true);
                    if (this.g1 != null && !s0() && (N0 = ye7.t1(currentAccount).N0(Long.valueOf(this.g1.id))) != null && (tL_chatAdminRights = N0.admin_rights) != null && tL_chatAdminRights.edit_stories) {
                        ykaVar3 = ykaVar;
                        ykaVar3.Y(2131232057, new aia(this, (byte) 2), nd6.M0(2131747505, null), false, true);
                    } else {
                        ykaVar3 = ykaVar;
                    }
                    ola[] olaVarArr = this.w1;
                    if (!j0) {
                        ola olaVar = olaVarArr[0];
                        if (!olaVar.w || !olaVar.v) {
                            boolean[] zArr = olaVar.i;
                            if (zArr[0] && zArr[r15] && olaVar.l) {
                                return r15;
                            }
                        }
                    }
                    ykaVar3.C();
                    final a8 H6 = ykaVar3.H(nd6.M0(2131748375, null));
                    final a8 H7 = ykaVar3.H(nd6.M0(2131748374, null));
                    if (j0) {
                        final wla v1 = v1(i);
                        if (v1 != null && (s8bVar = v1.s) != null) {
                            H6.setChecked(s8bVar.n);
                            H7.setChecked(v1.s.o);
                        }
                        H6.setOnClickListener(new View.OnClickListener(this) {
                            public final zla b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b2 = r5;
                                final wla wlaVar = v1;
                                final a8 a8Var6 = H7;
                                final a8 a8Var7 = H6;
                                zla zlaVar = this.b;
                                switch (b2) {
                                    case 0:
                                        zlaVar.A1(a8Var7, a8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                s8b s8bVar2;
                                                s8b s8bVar3;
                                                byte b3 = r4;
                                                a8 a8Var8 = a8Var6;
                                                a8 a8Var9 = a8Var7;
                                                wla wlaVar2 = wlaVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (wlaVar2 != null && (s8bVar2 = wlaVar2.s) != null) {
                                                            boolean z4 = a8Var9.getCheckView().a.q;
                                                            boolean z5 = a8Var8.getCheckView().a.q;
                                                            s8bVar2.n = z4;
                                                            s8bVar2.o = z5;
                                                            s8bVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (wlaVar2 != null && (s8bVar3 = wlaVar2.s) != null) {
                                                            boolean z6 = a8Var9.getCheckView().a.q;
                                                            boolean z7 = a8Var8.getCheckView().a.q;
                                                            s8bVar3.n = z6;
                                                            s8bVar3.o = z7;
                                                            s8bVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        zlaVar.A1(a8Var7, a8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                s8b s8bVar2;
                                                s8b s8bVar3;
                                                byte b3 = r4;
                                                a8 a8Var8 = a8Var7;
                                                a8 a8Var9 = a8Var6;
                                                wla wlaVar2 = wlaVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (wlaVar2 != null && (s8bVar2 = wlaVar2.s) != null) {
                                                            boolean z4 = a8Var9.getCheckView().a.q;
                                                            boolean z5 = a8Var8.getCheckView().a.q;
                                                            s8bVar2.n = z4;
                                                            s8bVar2.o = z5;
                                                            s8bVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (wlaVar2 != null && (s8bVar3 = wlaVar2.s) != null) {
                                                            boolean z6 = a8Var9.getCheckView().a.q;
                                                            boolean z7 = a8Var8.getCheckView().a.q;
                                                            s8bVar3.n = z6;
                                                            s8bVar3.o = z7;
                                                            s8bVar3.d(true);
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
                        H7.setOnClickListener(new View.OnClickListener(this) {
                            public final zla b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b2 = r5;
                                final wla wlaVar = v1;
                                final a8 a8Var6 = H6;
                                final a8 a8Var7 = H7;
                                zla zlaVar = this.b;
                                switch (b2) {
                                    case 0:
                                        zlaVar.A1(a8Var7, a8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                s8b s8bVar2;
                                                s8b s8bVar3;
                                                byte b3 = r4;
                                                a8 a8Var8 = a8Var6;
                                                a8 a8Var9 = a8Var7;
                                                wla wlaVar2 = wlaVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (wlaVar2 != null && (s8bVar2 = wlaVar2.s) != null) {
                                                            boolean z4 = a8Var9.getCheckView().a.q;
                                                            boolean z5 = a8Var8.getCheckView().a.q;
                                                            s8bVar2.n = z4;
                                                            s8bVar2.o = z5;
                                                            s8bVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (wlaVar2 != null && (s8bVar3 = wlaVar2.s) != null) {
                                                            boolean z6 = a8Var9.getCheckView().a.q;
                                                            boolean z7 = a8Var8.getCheckView().a.q;
                                                            s8bVar3.n = z6;
                                                            s8bVar3.o = z7;
                                                            s8bVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        zlaVar.A1(a8Var7, a8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                s8b s8bVar2;
                                                s8b s8bVar3;
                                                byte b3 = r4;
                                                a8 a8Var8 = a8Var7;
                                                a8 a8Var9 = a8Var6;
                                                wla wlaVar2 = wlaVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (wlaVar2 != null && (s8bVar2 = wlaVar2.s) != null) {
                                                            boolean z4 = a8Var9.getCheckView().a.q;
                                                            boolean z5 = a8Var8.getCheckView().a.q;
                                                            s8bVar2.n = z4;
                                                            s8bVar2.o = z5;
                                                            s8bVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (wlaVar2 != null && (s8bVar3 = wlaVar2.s) != null) {
                                                            boolean z6 = a8Var9.getCheckView().a.q;
                                                            boolean z7 = a8Var8.getCheckView().a.q;
                                                            s8bVar3.n = z6;
                                                            s8bVar3.o = z7;
                                                            s8bVar3.d(true);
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
                        return r15;
                    }
                    byte b2 = olaVarArr[0].q;
                    if (b2 != 0 && b2 != r15) {
                        z = false;
                    } else {
                        z = r15;
                    }
                    H6.setChecked(z);
                    byte b3 = olaVarArr[0].q;
                    if (b3 != 0 && b3 != 2) {
                        z2 = false;
                    } else {
                        z2 = r15;
                    }
                    H7.setChecked(z2);
                    H6.setOnClickListener(new View.OnClickListener(this) {
                        public final zla b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b4 = r4;
                            final a8 a8Var6 = H7;
                            final a8 a8Var7 = H6;
                            final zla zlaVar = this.b;
                            switch (b4) {
                                case 0:
                                    zlaVar.A1(a8Var7, a8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            a8 a8Var8 = a8Var6;
                                            a8 a8Var9 = a8Var7;
                                            zla zlaVar2 = zlaVar;
                                            switch (b5) {
                                                case 0:
                                                    zlaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    zlaVar2.x();
                                                    return;
                                                default:
                                                    zlaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    zlaVar2.x();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    zlaVar.A1(a8Var7, a8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            a8 a8Var8 = a8Var7;
                                            a8 a8Var9 = a8Var6;
                                            zla zlaVar2 = zlaVar;
                                            switch (b5) {
                                                case 0:
                                                    zlaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    zlaVar2.x();
                                                    return;
                                                default:
                                                    zlaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    zlaVar2.x();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                            }
                        }
                    });
                    H7.setOnClickListener(new View.OnClickListener(this) {
                        public final zla b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b4 = r15;
                            final a8 a8Var6 = H6;
                            final a8 a8Var7 = H7;
                            final zla zlaVar = this.b;
                            switch (b4) {
                                case 0:
                                    zlaVar.A1(a8Var7, a8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            a8 a8Var8 = a8Var6;
                                            a8 a8Var9 = a8Var7;
                                            zla zlaVar2 = zlaVar;
                                            switch (b5) {
                                                case 0:
                                                    zlaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    zlaVar2.x();
                                                    return;
                                                default:
                                                    zlaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    zlaVar2.x();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    zlaVar.A1(a8Var7, a8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            a8 a8Var8 = a8Var7;
                                            a8 a8Var9 = a8Var6;
                                            zla zlaVar2 = zlaVar;
                                            switch (b5) {
                                                case 0:
                                                    zlaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    zlaVar2.x();
                                                    return;
                                                default:
                                                    zlaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    zlaVar2.x();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                            }
                        }
                    });
                    return r15;
                }
                return r15;
            }
            return r15;
        }
        return true;
    }

    public final void K1(float f) {
        r7 r7Var = this.p0;
        if (r7Var == null) {
            return;
        }
        uka[] ukaVarArr = this.n0;
        uka ukaVar = ukaVarArr[1];
        float f2 = 0.0f;
        if (ukaVar != null && ukaVar.F == 11) {
            f2 = 0.0f + f;
        }
        int i = 0;
        uka ukaVar2 = ukaVarArr[0];
        if (ukaVar2 != null && ukaVar2.F == 11) {
            f2 += 1.0f - f;
        }
        r7Var.setAlpha(f2);
        float f3 = (0.15f * f2) + 0.85f;
        r7Var.setScaleX(f3);
        r7Var.setScaleY(f3);
        if (f2 <= 0.01f) {
            i = 8;
        }
        r7Var.setVisibility(i);
    }

    public final void L(int i, u99 u99Var, boolean z) {
        zka zkaVar;
        ArrayList arrayList = this.w1[i].e;
        int K0 = ((v66) u99Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    if (K0 <= ((zka) arrayList.get(i2)).b) {
                        zkaVar = (zka) arrayList.get(i2);
                        break;
                    }
                    i2++;
                } else {
                    zkaVar = null;
                    break;
                }
            }
            if (zkaVar == null) {
                zkaVar = (zka) b10.g(1, arrayList);
            }
            if (zkaVar != null) {
                v0(i, zkaVar.d, zkaVar.b + 1, z);
            }
        }
    }

    public final void L0() {
        s8b s8bVar;
        s8b s8bVar2;
        this.K1.a();
        jka jkaVar = this.f0;
        if (jkaVar != null && (s8bVar2 = jkaVar.s) != null && s8bVar2 != null) {
            s8bVar2.z(jkaVar.w);
        }
        via viaVar = this.h0;
        if (viaVar != null && (s8bVar = viaVar.s) != null && s8bVar != null) {
            s8bVar.z(viaVar.w);
        }
        for (yla ylaVar : this.m2.values()) {
            xla xlaVar = ylaVar.c;
            s8b s8bVar3 = xlaVar.s;
            if (s8bVar3 != null && s8bVar3 != null) {
                s8bVar3.z(xlaVar.w);
            }
        }
    }

    public final void L1() {
        float f;
        float f2;
        r7 r7Var = this.p0;
        if (r7Var == null) {
            return;
        }
        boolean z = true;
        uka ukaVar = this.n0[1];
        if (ukaVar == null || ukaVar.F != 11) {
            z = false;
        }
        if (z) {
            r7Var.setVisibility(0);
        }
        ViewPropertyAnimator animate = r7Var.animate();
        float f3 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator alpha = animate.alpha(f);
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.85f;
        }
        ViewPropertyAnimator scaleX = alpha.scaleX(f2);
        if (!z) {
            f3 = 0.85f;
        }
        scaleX.scaleY(f3).withEndAction(new z58((byte) 12, this, z)).setDuration(420L).setInterpolator(r53.h).start();
    }

    public final void M() {
        uka[] ukaVarArr;
        uka ukaVar;
        boolean z;
        int i;
        aa9 adapter;
        if (this.r1) {
            int i2 = 0;
            while (true) {
                ukaVarArr = this.n0;
                if (i2 < ukaVarArr.length) {
                    ukaVar = ukaVarArr[i2];
                    if (ukaVar.F == this.s1) {
                        break;
                    }
                    i2++;
                } else {
                    ukaVar = null;
                    break;
                }
            }
            if (ukaVar != null) {
                boolean j0 = j0(ukaVar.F);
                float f = this.q1;
                float f2 = 1.0f;
                int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                ola[] olaVarArr = this.w1;
                if (i3 == 0) {
                    this.r1 = false;
                    int i4 = this.t1;
                    int[] iArr = this.p1;
                    iArr[j0 ? 1 : 0] = i4;
                    if (!j0) {
                        rha.A(i4);
                    } else if (W(ukaVar.F) >= 5) {
                        rha.E(this.t1);
                    }
                    for (int i5 = 0; i5 < ukaVarArr.length; i5++) {
                        uka ukaVar2 = ukaVarArr[i5];
                        if (ukaVar2 != null && ukaVar2.h != null && (((i = ukaVar2.F) == 0 || j0(i)) && (adapter = ukaVarArr[i5].h.getAdapter()) != null)) {
                            int b = adapter.b();
                            if (i5 == 0) {
                                olaVarArr[0].g(false);
                            }
                            ukaVarArr[i5].n.setVisibility(8);
                            ukaVarArr[i5].x.x1(iArr[j0 ? 1 : 0]);
                            ukaVarArr[i5].h.c0();
                            ukaVarArr[i5].h.invalidate();
                            if (adapter.b() == b) {
                                hm.V3(ukaVarArr[i5].h);
                            } else {
                                adapter.f();
                            }
                        }
                    }
                    if (this.s >= 0) {
                        for (int i6 = 0; i6 < ukaVarArr.length; i6++) {
                            uka ukaVar3 = ukaVarArr[i6];
                            if (ukaVar3.F == this.s1) {
                                View m = ukaVar3.r.m(this.s);
                                if (m != null) {
                                    this.w = m.getTop();
                                }
                                uka ukaVar4 = ukaVarArr[i6];
                                ukaVar4.x.g1(this.s, (-ukaVar4.h.getPaddingTop()) + this.w);
                            }
                        }
                        return;
                    }
                    e1();
                } else if (f == 0.0f) {
                    this.r1 = false;
                    if (this.s1 == 0) {
                        olaVarArr[0].g(false);
                    }
                    ukaVar.n.setVisibility(8);
                    ukaVar.h.invalidate();
                } else {
                    if (f > 0.2f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        f2 = 0.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
                    ofFloat.addUpdateListener(new vja(this, ukaVar, (byte) 0));
                    ofFloat.addListener(new fr1(this, z, j0 ? 1 : 0, ukaVar));
                    ofFloat.setInterpolator(r53.f);
                    ofFloat.setDuration(200L);
                    ofFloat.start();
                }
            }
        }
    }

    public final void M0(int i, View view, s67 s67Var, int i2) {
        TLRPC.WebPage webPage;
        String str;
        char c;
        int i3;
        int i4;
        boolean z;
        if (s67Var != null && !this.r1) {
            aja ajaVar = this.c0;
            if (ajaVar == null || !ajaVar.f) {
                int i5 = 0;
                boolean z2 = false;
                boolean z3 = false;
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = false;
                i5 = 0;
                String str2 = null;
                s8b s8bVar = null;
                if (this.F1) {
                    int i6 = 8;
                    if (i2 != 8 || p()) {
                        if (s67.B0(s67Var.k) == this.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        SparseArray[] sparseArrayArr = this.c1;
                        if (sparseArrayArr[c].indexOfKey(s67Var.e1()) >= 0) {
                            sparseArrayArr[c].remove(s67Var.e1());
                            if (!s67Var.s(null, false)) {
                                this.d1--;
                            }
                        } else {
                            if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                                sparseArrayArr[c].put(s67Var.e1(), s67Var);
                                if (!s67Var.s(null, false)) {
                                    this.d1++;
                                }
                            } else {
                                return;
                            }
                        }
                        J0(sparseArrayArr[0]);
                        if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                            l1(false);
                        } else {
                            j1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                            if (this.d1 == 0) {
                                i3 = 0;
                            } else {
                                i3 = 8;
                            }
                            this.o0.setVisibility(i3);
                            r7 r7Var = this.x0;
                            if (r7Var != null) {
                                if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14 && sparseArrayArr[0].size() == 1) {
                                    i4 = 0;
                                } else {
                                    i4 = 8;
                                }
                                r7Var.setVisibility(i4);
                            }
                            r7 r7Var2 = this.w0;
                            if (r7Var2 != null) {
                                if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14) {
                                    i6 = 0;
                                }
                                r7Var2.setVisibility(i6);
                            }
                            M1();
                        }
                        this.e1 = false;
                        if (view instanceof tha) {
                            tha thaVar = (tha) view;
                            if (sparseArrayArr[c].indexOfKey(s67Var.e1()) >= 0) {
                                z2 = true;
                            }
                            thaVar.b(z2, true);
                        } else if (view instanceof ema) {
                            ema emaVar = (ema) view;
                            if (sparseArrayArr[c].indexOfKey(s67Var.e1()) >= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            emaVar.b(0, z, true);
                        } else if (view instanceof wha) {
                            wha whaVar = (wha) view;
                            if (sparseArrayArr[c].indexOfKey(s67Var.e1()) >= 0) {
                                z3 = true;
                            }
                            whaVar.f(z3, true);
                        } else if (view instanceof pha) {
                            pha phaVar = (pha) view;
                            if (sparseArrayArr[c].indexOfKey(s67Var.e1()) >= 0) {
                                z4 = true;
                            }
                            phaVar.e(z4, true);
                        } else if (view instanceof by2) {
                            by2 by2Var = (by2) view;
                            if (sparseArrayArr[c].indexOfKey(s67Var.e1()) >= 0) {
                                z5 = true;
                            }
                            by2Var.c(z5, true);
                        } else if (view instanceof dma) {
                            dma dmaVar = (dma) view;
                            if (sparseArrayArr[c].indexOfKey(s67Var.e1()) >= 0) {
                                z6 = true;
                            }
                            dmaVar.i(z6, true);
                        }
                    } else {
                        return;
                    }
                } else {
                    gja gjaVar = this.u1;
                    ola[] olaVarArr = this.w1;
                    e eVar = this.y1;
                    if (i2 == 0) {
                        ola olaVar = olaVarArr[i2];
                        int i7 = i - olaVar.m;
                        if (i7 >= 0 && i7 < olaVar.a.size()) {
                            PhotoViewer.r0().T1(null, eVar, null);
                            PhotoViewer.r0().n1(olaVarArr[i2].a, i7, this.m1, this.f1, this.G, gjaVar);
                        }
                    } else if (i2 != 2 && i2 != 4) {
                        if (i2 == 5) {
                            PhotoViewer.r0().T1(null, eVar, null);
                            int indexOf = olaVarArr[i2].a.indexOf(s67Var);
                            if (indexOf < 0) {
                                PhotoViewer.r0().n1(te4.t(s67Var), 0, 0L, 0L, 0L, gjaVar);
                            } else {
                                PhotoViewer.r0().n1(olaVarArr[i2].a, indexOf, this.m1, this.f1, this.G, gjaVar);
                            }
                        } else if (i2 == 1) {
                            if (view instanceof tha) {
                                tha thaVar2 = (tha) view;
                                TLRPC.Document F0 = s67Var.F0();
                                if (thaVar2.H) {
                                    if (s67Var.x()) {
                                        PhotoViewer.r0().T1(null, eVar, null);
                                        int indexOf2 = olaVarArr[i2].a.indexOf(s67Var);
                                        if (indexOf2 < 0) {
                                            PhotoViewer.r0().n1(te4.t(s67Var), 0, 0L, 0L, 0L, gjaVar);
                                            return;
                                        }
                                        PhotoViewer.r0().n1(olaVarArr[i2].a, indexOf2, this.m1, this.f1, this.G, gjaVar);
                                        return;
                                    }
                                    hm.q2(s67Var, eVar.getParentActivity(), eVar);
                                } else if (!thaVar2.G) {
                                    s67 message = thaVar2.getMessage();
                                    message.P = true;
                                    eVar.getFileLoader().X(F0, message, 0, 0);
                                    thaVar2.f(true);
                                } else {
                                    eVar.getFileLoader().f(F0);
                                    thaVar2.f(true);
                                }
                            }
                        } else if (i2 == 3) {
                            try {
                                if (s67.n1(s67Var.k) != null) {
                                    webPage = s67.n1(s67Var.k).webpage;
                                } else {
                                    webPage = null;
                                }
                                if (webPage != null && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                                    if (webPage.cached_page != null) {
                                        LaunchActivity launchActivity = LaunchActivity.H1;
                                        if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(s67Var) == null) {
                                            eVar.createArticleViewer(false).L(s67Var, null, null, null);
                                            return;
                                        }
                                        return;
                                    }
                                    String str3 = webPage.embed_url;
                                    if (str3 != null && str3.length() != 0) {
                                        nw3.J0(eVar, s67Var, this.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                        return;
                                    }
                                    str = webPage.url;
                                } else {
                                    str = null;
                                }
                                if (str == null) {
                                    ArrayList arrayList = ((wha) view).F;
                                    if (arrayList.size() > 0) {
                                        str2 = ((CharSequence) arrayList.get(0)).toString();
                                    }
                                    str = str2;
                                }
                                if (str != null) {
                                    Y0(str);
                                }
                            } catch (Exception e) {
                                fd4.g(e, true);
                            }
                        } else if (j0(i2)) {
                            wla v1 = v1(i2);
                            if (v1 != null) {
                                s8bVar = v1.s;
                            }
                            if (s8bVar != null) {
                                lfb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                                Context context = getContext();
                                int e1 = s67Var.e1();
                                i9b a = i9b.a(this.n0[0].h);
                                a.e = new eha(s8bVar, (byte) 1);
                                if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                                    i5 = hm.L(68.0f);
                                }
                                a.s += i5;
                                orCreateStoryViewer.G(context, e1, s8bVar, a);
                            } else {
                                return;
                            }
                        }
                    } else if (view instanceof pha) {
                        ((pha) view).a();
                    }
                }
                E1();
            }
        }
    }

    public final void M1() {
        boolean z;
        int i;
        s8b s8bVar;
        boolean l0 = l0();
        r7 r7Var = this.z0;
        r7 r7Var2 = this.y0;
        int i2 = 8;
        if (l0) {
            if (r7Var2 != null) {
                r7Var2.setVisibility(8);
            }
            if (r7Var != null) {
                r7Var.setVisibility(8);
            }
        } else if (getClosestTab() == 9) {
            if (r7Var2 != null) {
                r7Var2.setVisibility(8);
            }
            if (r7Var != null) {
                r7Var.setVisibility(8);
            }
        } else if (getClosestTab() == 8) {
            int i3 = 0;
            while (true) {
                SparseArray[] sparseArrayArr = this.c1;
                if (i3 < sparseArrayArr[0].size()) {
                    s67 s67Var = (s67) sparseArrayArr[0].valueAt(i3);
                    jka jkaVar = this.f0;
                    if (jkaVar != null && (s8bVar = jkaVar.s) != null && !s8bVar.m(s67Var.e1())) {
                        z = true;
                        break;
                    }
                    i3++;
                } else {
                    z = false;
                    break;
                }
            }
            if (r7Var2 != null) {
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                r7Var2.setVisibility(i);
            }
            if (r7Var != null) {
                if (!z) {
                    i2 = 0;
                }
                r7Var.setVisibility(i2);
            }
        } else if (t0(getClosestTab())) {
            if (r7Var2 != null) {
                r7Var2.setVisibility(8);
            }
            if (r7Var != null) {
                r7Var.setVisibility(8);
            }
        }
    }

    public final void N(int i) {
        ((WindowManager) org.telegram.messenger.a.b.getSystemService("window")).getDefaultDisplay().getRotation();
        if (i == 0) {
            if (!hm.O1() && org.telegram.messenger.a.b.getResources().getConfiguration().orientation == 2) {
                this.D0.setTextSize(18);
            } else {
                this.D0.setTextSize(20);
            }
        }
        if (i == 0) {
            this.K.f();
        }
    }

    public final boolean N0(s67 s67Var, View view, int i, boolean z) {
        aja ajaVar;
        char c;
        int i2;
        int i3;
        int i4;
        final TL_stories.StoryItem storyItem;
        jka jkaVar;
        s8b s8bVar;
        if (!this.F1) {
            e eVar = this.y1;
            if (eVar.getParentActivity() != null && s67Var != null && ((ajaVar = this.c0) == null || !ajaVar.f)) {
                hm.t1(eVar.getParentActivity().getCurrentFocus());
                long j = this.m1;
                if (z && ((t0(getClosestTab()) || getClosestTab() == 8) && !this.F1)) {
                    if (view instanceof dma) {
                        dma dmaVar = (dma) view;
                        dmaVar.k(dmaVar.r, dmaVar.n, true);
                    }
                    TL_stories.StoryItem storyItem2 = s67Var.l;
                    if (storyItem2 != null) {
                        HashSet hashSet = new HashSet();
                        ArrayList<Integer> arrayList = storyItem2.albums;
                        if (arrayList != null) {
                            hashSet.addAll(arrayList);
                        }
                        boolean t0 = t0(getClosestTab());
                        bw5 J = bw5.J(eVar, view);
                        bw5 K = J.K();
                        K.b(2131231244, nd6.M0(2131753717, null), new vo1(J, (byte) 0), false);
                        K.j();
                        bw5.e(K, getStoriesController().A(j, true), hashSet, true, new cu9(this, storyItem2, J, (byte) 14), new kv0(this, hashSet, storyItem2, J, (byte) 21));
                        J.b(2131231770, nd6.M0(2131744430, null), new b20(J, K, (byte) 10), false);
                        J.j();
                        J.b(2131232363, nd6.M0(2131744414, null), new yha(this, s67Var, view, i, (byte) 1), false);
                        if (t0) {
                            int s1 = s1(getClosestTab());
                            String v = getStoriesController().v(s1, j);
                            J.b(2131232798, nd6.M0(2131744415, null), new eia(this, s1, (byte) 4), false);
                            storyItem = storyItem2;
                            J.b(2131232335, nd6.M0(2131744416, null), new yha(this, s1, storyItem, v, (byte) 2), false);
                        } else {
                            storyItem = storyItem2;
                            if (getClosestTab() == 8 && (jkaVar = this.f0) != null && (s8bVar = jkaVar.s) != null) {
                                if (s8bVar.m(storyItem.id)) {
                                    J.b(2131231005, nd6.M0(2131744412, null), new Runnable(this) {
                                        public final zla b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            TL_stories.StoryItem storyItem3 = storyItem;
                                            zla zlaVar = this.b;
                                            switch (b) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zlaVar.I1, zlaVar.getContext());
                                                    String M0 = nd6.M0(2131751420, null);
                                                    ie ieVar = alertDialog$Builder.a;
                                                    ieVar.S = M0;
                                                    ieVar.U = nd6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(nd6.M0(2131751531, null), new qia(zlaVar, storyItem3));
                                                    alertDialog$Builder.g(nd6.M0(2131752538, null), new ou9((byte) 25));
                                                    ieVar.show();
                                                    ieVar.h();
                                                    return;
                                                case 1:
                                                    zlaVar.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                    return;
                                                case 2:
                                                    zlaVar.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                    return;
                                                default:
                                                    zlaVar.C0(storyItem3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                } else {
                                    J.b(2131231001, nd6.M0(2131744417, null), new Runnable(this) {
                                        public final zla b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            TL_stories.StoryItem storyItem3 = storyItem;
                                            zla zlaVar = this.b;
                                            switch (b) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zlaVar.I1, zlaVar.getContext());
                                                    String M0 = nd6.M0(2131751420, null);
                                                    ie ieVar = alertDialog$Builder.a;
                                                    ieVar.S = M0;
                                                    ieVar.U = nd6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(nd6.M0(2131751531, null), new qia(zlaVar, storyItem3));
                                                    alertDialog$Builder.g(nd6.M0(2131752538, null), new ou9((byte) 25));
                                                    ieVar.show();
                                                    ieVar.h();
                                                    return;
                                                case 1:
                                                    zlaVar.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                    return;
                                                case 2:
                                                    zlaVar.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                    return;
                                                default:
                                                    zlaVar.C0(storyItem3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                }
                            }
                            J.b(2131232057, nd6.M0(2131744422, null), new Runnable(this) {
                                public final zla b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    TL_stories.StoryItem storyItem3 = storyItem;
                                    zla zlaVar = this.b;
                                    switch (b) {
                                        case 0:
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zlaVar.I1, zlaVar.getContext());
                                            String M0 = nd6.M0(2131751420, null);
                                            ie ieVar = alertDialog$Builder.a;
                                            ieVar.S = M0;
                                            ieVar.U = nd6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                            alertDialog$Builder.j(nd6.M0(2131751531, null), new qia(zlaVar, storyItem3));
                                            alertDialog$Builder.g(nd6.M0(2131752538, null), new ou9((byte) 25));
                                            ieVar.show();
                                            ieVar.h();
                                            return;
                                        case 1:
                                            zlaVar.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                            return;
                                        case 2:
                                            zlaVar.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                            return;
                                        default:
                                            zlaVar.C0(storyItem3);
                                            return;
                                    }
                                }
                            }, false);
                        }
                        J.b(2131232114, nd6.M0(2131751531, null), new Runnable(this) {
                            public final zla b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r3;
                                TL_stories.StoryItem storyItem3 = storyItem;
                                zla zlaVar = this.b;
                                switch (b) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zlaVar.I1, zlaVar.getContext());
                                        String M0 = nd6.M0(2131751420, null);
                                        ie ieVar = alertDialog$Builder.a;
                                        ieVar.S = M0;
                                        ieVar.U = nd6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(nd6.M0(2131751531, null), new qia(zlaVar, storyItem3));
                                        alertDialog$Builder.g(nd6.M0(2131752538, null), new ou9((byte) 25));
                                        ieVar.show();
                                        ieVar.h();
                                        return;
                                    case 1:
                                        zlaVar.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                        return;
                                    case 2:
                                        zlaVar.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                        return;
                                    default:
                                        zlaVar.C0(storyItem3);
                                        return;
                                }
                            }
                        }, true);
                        J.i = (byte) 3;
                        J.u = true;
                        J.v = true;
                        J.L = true;
                        J.M = (byte) 3;
                        Point point = hm.q;
                        int min = Math.min((int) (Math.min(point.x, point.y) * 0.6777f), (int) (((Math.max(point.x, point.y) * 0.4333f) * 3.0f) / 4.0f));
                        J.N = min;
                        J.O = (min << 2) / 3;
                        J.t = true;
                        J.V = true;
                        J.c0 = true;
                        J.a0();
                        return true;
                    }
                } else {
                    if (s67.B0(s67Var.k) == j) {
                        c = 0;
                    } else {
                        c = 1;
                    }
                    SparseArray[] sparseArrayArr = this.c1;
                    sparseArrayArr[c].put(s67Var.e1(), s67Var);
                    if (!s67Var.s(null, false)) {
                        this.d1++;
                    }
                    if (this.d1 == 0) {
                        i2 = 0;
                    } else {
                        i2 = 8;
                    }
                    this.o0.setVisibility(i2);
                    r7 r7Var = this.x0;
                    if (r7Var != null) {
                        if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14) {
                            i4 = 0;
                        } else {
                            i4 = 8;
                        }
                        r7Var.setVisibility(i4);
                    }
                    r7 r7Var2 = this.w0;
                    if (r7Var2 != null) {
                        if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14) {
                            i3 = 0;
                        } else {
                            i3 = 8;
                        }
                        r7Var2.setVisibility(i3);
                    }
                    j1(1, false);
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    int i5 = 0;
                    while (true) {
                        ArrayList arrayList3 = this.Q0;
                        if (i5 >= arrayList3.size()) {
                            break;
                        }
                        View view2 = (View) arrayList3.get(i5);
                        hm.y(view2);
                        arrayList2.add(ObjectAnimator.ofFloat(view2, View.SCALE_Y, 0.1f, 1.0f));
                        i5++;
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    this.e1 = false;
                    if (view instanceof tha) {
                        ((tha) view).b(true, true);
                    } else if (view instanceof ema) {
                        ((ema) view).b(i, true, true);
                    } else if (view instanceof wha) {
                        ((wha) view).f(true, true);
                    } else if (view instanceof pha) {
                        ((pha) view).e(true, true);
                    } else if (view instanceof by2) {
                        ((by2) view).c(true, true);
                    } else if (view instanceof dma) {
                        ((dma) view).i(true, true);
                    }
                    if (!this.F1) {
                        l1(true);
                    }
                    J0(sparseArrayArr[0]);
                    E1();
                    return true;
                }
            }
        }
        return false;
    }

    public void N1(boolean r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zla.N1(boolean):void");
    }

    public final String O(boolean z) {
        int i;
        int i2;
        TLRPC.MessageMedia messageMedia;
        wia wiaVar;
        if (!l0()) {
            return nd6.M0(2131752966, null);
        }
        if (z && (wiaVar = this.a0) != null) {
            return wiaVar.getBotPreviewsSubtitle();
        }
        jka jkaVar = this.f0;
        if (jkaVar != null && jkaVar.s != null) {
            i = 0;
            i2 = 0;
            for (int i3 = 0; i3 < jkaVar.s.i.size(); i3++) {
                s67 s67Var = (s67) jkaVar.s.i.get(i3);
                TL_stories.StoryItem storyItem = s67Var.l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    if (s67.J4(messageMedia.document)) {
                        i2++;
                    } else if (s67Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        } else {
            i = 0;
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return nd6.M0(2131752966, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(nd6.G(i, "Images", new Object[0]));
        }
        if (i2 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(nd6.G(i2, "Videos", new Object[0]));
        }
        return sb.toString();
    }

    public boolean O0(TLRPC.ChatParticipant chatParticipant, boolean z, View view) {
        return false;
    }

    public final Boolean O1(View view, View view2) {
        if (!this.r1) {
            uka[] ukaVarArr = this.n0;
            boolean z = false;
            uka ukaVar = ukaVarArr[0];
            if (ukaVar != null) {
                int i = ukaVar.F;
                this.s1 = i;
                boolean j0 = j0(i);
                int[] iArr = this.p1;
                int R = R(j0 ? 1 : 0, iArr[j0 ? 1 : 0], true);
                if (view != null && R == R(j0 ? 1 : 0, R, true)) {
                    view.setEnabled(false);
                    view.animate().alpha(0.5f).start();
                }
                if (iArr[j0 ? 1 : 0] != R) {
                    if (view2 != null && !view2.isEnabled()) {
                        view2.setEnabled(true);
                        view2.animate().alpha(1.0f).start();
                    }
                    if (!j0) {
                        rha.A(R);
                    } else if (W(ukaVarArr[0].F) >= 5 || t0(ukaVarArr[0].F)) {
                        rha.E(R);
                    }
                    l(R);
                }
                if (R != R(j0 ? 1 : 0, R, true)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
            return null;
        }
        return null;
    }

    public final uka P(int i) {
        int i2 = 0;
        while (true) {
            uka[] ukaVarArr = this.n0;
            if (i2 < ukaVarArr.length) {
                uka ukaVar = ukaVarArr[i2];
                if (ukaVar != null && ukaVar.F == i) {
                    return ukaVar;
                }
                i2++;
            } else {
                return null;
            }
        }
    }

    public final void P0(float f) {
        uka ukaVar;
        int i;
        int i2;
        uka ukaVar2;
        int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        uka[] ukaVarArr = this.n0;
        if (i3 != 0 || ukaVarArr[1].getVisibility() == 0) {
            if (this.k1) {
                ukaVarArr[0].setTranslationX((-f) * ukaVar2.getMeasuredWidth());
                ukaVarArr[1].setTranslationX(ukaVarArr[0].getMeasuredWidth() - (ukaVarArr[0].getMeasuredWidth() * f));
            } else {
                ukaVarArr[0].setTranslationX(ukaVar.getMeasuredWidth() * f);
                ukaVarArr[1].setTranslationX((ukaVarArr[0].getMeasuredWidth() * f) - ukaVarArr[0].getMeasuredWidth());
            }
            T0(getTabProgress());
            float U = U(f);
            this.s0 = U;
            int i4 = 4;
            if (U != 0.0f && q() && !k0()) {
                i = 0;
            } else {
                i = 4;
            }
            this.u0.setVisibility(i);
            r7 r7Var = this.q0;
            if (r7Var != null && !q()) {
                if (s0()) {
                    i2 = 8;
                } else {
                    i2 = 4;
                }
                setSearchItemVisibility(i2);
                this.r0 = 0.0f;
            } else {
                this.r0 = V(f);
                L1();
            }
            G1(false);
            if (i3 == 0) {
                uka ukaVar3 = ukaVarArr[0];
                ukaVarArr[0] = ukaVarArr[1];
                ukaVarArr[1] = ukaVar3;
                ukaVar3.setVisibility(8);
                if (r7Var != null && this.A0 == 2) {
                    if (s0()) {
                        i4 = 8;
                    }
                    setSearchItemVisibility(i4);
                }
                this.A0 = (byte) 0;
                q1();
            }
        }
    }

    public final Boolean P1(View view, View view2) {
        if (!this.r1) {
            uka[] ukaVarArr = this.n0;
            boolean z = false;
            uka ukaVar = ukaVarArr[0];
            if (ukaVar != null) {
                if (!this.n1 || !j0(ukaVar.F)) {
                    int i = ukaVarArr[0].F;
                    this.s1 = i;
                    boolean j0 = j0(i);
                    int[] iArr = this.p1;
                    int R = R(j0 ? 1 : 0, iArr[j0 ? 1 : 0], false);
                    if (view2 != null && R == R(j0 ? 1 : 0, R, false)) {
                        view2.setEnabled(false);
                        view2.animate().alpha(0.5f).start();
                    }
                    if (iArr[j0 ? 1 : 0] != R) {
                        if (view != null && !view.isEnabled()) {
                            view.setEnabled(true);
                            view.animate().alpha(1.0f).start();
                        }
                        if (!j0) {
                            rha.A(R);
                        } else if (W(ukaVarArr[0].F) >= 5 || t0(ukaVarArr[0].F)) {
                            rha.E(R);
                        }
                        l(R);
                    }
                    if (R != R(j0 ? 1 : 0, R, false)) {
                        z = true;
                    }
                    return Boolean.valueOf(z);
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public final int R(int i, int i2, boolean z) {
        int i3;
        int i4 = 1;
        if (!z) {
            i3 = 1;
        } else {
            i3 = -1;
        }
        int i5 = i2 + i3;
        if (i5 > 6) {
            if (!z) {
                i5 = 9;
            } else {
                i5 = 6;
            }
        }
        return Utilities.j(i5, 9, (this.n1 && i == 1) ? 2 : 2);
    }

    public final int S(boolean z) {
        int i;
        int i2 = this.b2 + this.f2;
        if (z) {
            i = hm.L(52.0f);
        } else {
            i = 0;
        }
        return i2 + i;
    }

    public void S0() {
        boolean z;
        int i;
        boolean z2;
        boolean z3;
        boolean z4;
        if (!s0() && !k0()) {
            z = false;
        } else {
            z = true;
        }
        ula ulaVar = this.h0.x;
        if (ulaVar != null) {
            if (z && getClosestTab() == 9) {
                z4 = true;
            } else {
                z4 = false;
            }
            ulaVar.b(z4);
        }
        ula ulaVar2 = this.f0.x;
        if (ulaVar2 != null) {
            if (z && getClosestTab() == 8) {
                z3 = true;
            } else {
                z3 = false;
            }
            ulaVar2.b(z3);
        }
        for (yla ylaVar : this.m2.values()) {
            xla xlaVar = ylaVar.c;
            if (xlaVar.s != null) {
                ula ulaVar3 = xlaVar.x;
                if (z && getClosestTab() == ylaVar.a) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ulaVar3.b(z2);
            }
        }
        r7 r7Var = this.q0;
        if (r7Var != null) {
            tja tjaVar = this.M0;
            if (tjaVar != null && tjaVar.a() && getSelectedTab() == 11) {
                i = 2131745564;
            } else {
                i = 2131745532;
            }
            r7Var.setSearchFieldHint(nd6.M0(i, null));
        }
        C();
        B(true, true);
    }

    public final int T(int i) {
        int i2;
        int i3 = this.d2 + this.e2;
        int X = X(i) + hm.L(54.0f) + i3 + this.p2;
        if (i == 9) {
            i2 = hm.L(64.0f);
        } else {
            i2 = 0;
        }
        return X + i2;
    }

    public void T0(float f) {
        K0();
    }

    public final float U(float f) {
        float f2 = 0.0f;
        if (k0()) {
            return 0.0f;
        }
        uka[] ukaVarArr = this.n0;
        uka ukaVar = ukaVarArr[1];
        if (ukaVar != null && f0(ukaVar.F)) {
            f2 = 0.0f + f;
        }
        uka ukaVar2 = ukaVarArr[0];
        if (ukaVar2 != null && f0(ukaVar2.F)) {
            return (1.0f - f) + f2;
        }
        return f2;
    }

    public final void U0(int i, long j, e eVar) {
        new c5a(eVar, j, this.p1[1], new rv7(this, j, i, (byte) 1)).show();
    }

    public final float V(float f) {
        float f2 = 0.0f;
        if (k0()) {
            return 0.0f;
        }
        uka[] ukaVarArr = this.n0;
        uka ukaVar = ukaVarArr[1];
        if (ukaVar != null && p0(ukaVar.F) && ukaVarArr[1].F != 11) {
            f2 = 0.0f + f;
        }
        uka ukaVar2 = ukaVarArr[0];
        if (ukaVar2 != null && p0(ukaVar2.F) && ukaVarArr[0].F != 11) {
            return (1.0f - f) + f2;
        }
        return f2;
    }

    public final void V0(int i, long j, e eVar) {
        jk.s0(eVar, nd6.M0(2131751531, null), hm.S2(nd6.a0(null, null, 2131744420, getStoriesController().v(i, j))), nd6.M0(2131751531, null), true, new pc2(this, j, i, (byte) 5));
    }

    public final int W(int i) {
        wla v1;
        s8b s8bVar;
        if (j0(i) && (v1 = v1(i)) != null && (s8bVar = v1.s) != null) {
            return s8bVar.g();
        }
        return 0;
    }

    public final void W0(int i, long j, e eVar) {
        String v = getStoriesController().v(i, j);
        Context context = eVar.getContext();
        wqb resourceProvider = eVar.getResourceProvider();
        lg lgVar = new lg(this, j, i, (byte) 6);
        Pattern pattern = jk.a;
        jk.O(context, eVar, nd6.M0(2131744407, null), nd6.M0(2131744406, null), nd6.M0(2131744405, null), v, 12, nd6.M0(2131745973, null), resourceProvider, lgVar);
    }

    public final int X(int i) {
        float f;
        aja ajaVar = this.c0;
        if (ajaVar != null && (t0(i) || i == 8)) {
            f = ajaVar.getVisibilityFactor() * hm.L(40.0f);
        } else {
            f = 0.0f;
        }
        return (int) f;
    }

    public final void X0(int i, boolean z) {
        uka[] ukaVarArr = this.n0;
        if (ukaVarArr[0].F == i) {
            return;
        }
        uka ukaVar = ukaVarArr[1];
        ukaVar.F = i;
        ukaVar.setVisibility(0);
        g0();
        z1(true);
        this.k1 = z;
        S0();
        j(!p0(i));
        G1(true);
    }

    public final void Y0(String str) {
        boolean D3 = hm.D3(str);
        e eVar = this.y1;
        if (D3) {
            jk.n0(eVar, str, true, true);
        } else {
            m11.u(eVar.getParentActivity(), str);
        }
    }

    public int Z0() {
        return -1;
    }

    public final float a0(int i, boolean z) {
        float width = getWidth();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            uka[] ukaVarArr = this.n0;
            if (i2 >= ukaVarArr.length) {
                break;
            }
            uka ukaVar = ukaVarArr[i2];
            if (ukaVar != null) {
                int i4 = ukaVar.F;
                if ((z && i == 8 && t0(i4)) || i4 == i) {
                    i3++;
                    width = ukaVarArr[i2].getTranslationX();
                }
            }
            i2++;
        }
        if (i3 == 2) {
            return 0.0f;
        }
        return width;
    }

    public final void a1(ArrayList arrayList, boolean z) {
        boolean z2;
        boolean z3;
        jka jkaVar = this.f0;
        if (jkaVar != null && jkaVar.s != null) {
            e eVar = this.y1;
            if (z && arrayList.size() > eVar.getMessagesController().m4.x2.f()) {
                b10.v(nd6.G(eVar.getMessagesController().m4.x2.f(), "StoriesPinLimit", new Object[0]), d41.b0(eVar), 2131623982, 36);
                return;
            }
            s8b s8bVar = jkaVar.s;
            int i = s8bVar.c;
            ArrayList arrayList2 = s8bVar.g;
            ArrayList arrayList3 = new ArrayList(arrayList2);
            boolean z4 = true;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Integer num = (Integer) arrayList.get(size);
                num.getClass();
                if (z) {
                    if (!arrayList3.contains(num)) {
                        arrayList3.add(0, num);
                    }
                } else if (arrayList3.contains(num)) {
                    arrayList3.remove(num);
                }
            }
            if (arrayList3.size() > ye7.t1(i).m4.x2.f()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                if (arrayList2.size() != arrayList3.size()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList2.size()) {
                            break;
                        } else if (arrayList2.get(i2) != arrayList3.get(i2)) {
                            z3 = true;
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
                if (z3) {
                    arrayList2.clear();
                    arrayList2.addAll(arrayList3);
                    s8bVar.d(true);
                    TL_stories.TL_togglePinnedToTop tL_togglePinnedToTop = new TL_stories.TL_togglePinnedToTop();
                    tL_togglePinnedToTop.id.addAll(arrayList2);
                    tL_togglePinnedToTop.peer = ye7.t1(i).k1(s8bVar.d);
                    ConnectionsManager.getInstance(i).sendRequest(tL_togglePinnedToTop, new dg2((byte) 11));
                }
                z4 = z2;
            }
            if (z4) {
                b10.v(nd6.G(eVar.getMessagesController().m4.x2.f(), "StoriesPinLimit", new Object[0]), d41.b0(eVar), 2131623982, 36);
            } else if (z) {
                d41.b0(eVar).I(2131624055, hm.S2(nd6.G(arrayList.size(), "StoriesPinned", new Object[0])), nd6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
            } else {
                b10.v(nd6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), d41.b0(eVar), 2131624061, 36);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.Ci));
        hashSet.add(Integer.valueOf(brb.d6));
        hashSet.add(Integer.valueOf(brb.Ai));
        hashSet.add(Integer.valueOf(brb.Bi));
        hashSet.add(Integer.valueOf(brb.K6));
        hashSet.add(Integer.valueOf(brb.J6));
        hashSet.add(Integer.valueOf(brb.z6));
        hashSet.add(Integer.valueOf(brb.sj));
        hashSet.add(Integer.valueOf(brb.zi));
        hashSet.add(Integer.valueOf(brb.A6));
        hashSet.add(Integer.valueOf(brb.J7));
        hashSet.add(Integer.valueOf(brb.Z8));
        hashSet.add(Integer.valueOf(brb.X8));
        hashSet.add(Integer.valueOf(brb.y6));
        hashSet.add(Integer.valueOf(brb.m6));
        hashSet.add(Integer.valueOf(brb.li));
        hashSet.add(Integer.valueOf(brb.e7));
        hashSet.add(Integer.valueOf(brb.f7));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.x7));
        hashSet.add(Integer.valueOf(brb.t7));
        hashSet.add(Integer.valueOf(brb.w7));
        hashSet.add(Integer.valueOf(brb.be));
        hashSet.add(Integer.valueOf(brb.nd));
    }

    public final float b0(int i, boolean z) {
        float f = 0.0f;
        int i2 = 0;
        while (true) {
            uka[] ukaVarArr = this.n0;
            if (i2 < ukaVarArr.length) {
                uka ukaVar = ukaVarArr[i2];
                if (ukaVar != null) {
                    int i3 = ukaVar.F;
                    if ((z && i == 8 && t0(i3)) || i3 == i) {
                        f = (1.0f - Math.abs(ukaVarArr[i2].getTranslationX() / getWidth())) + f;
                    }
                }
                i2++;
            } else {
                return f;
            }
        }
    }

    public final boolean b1(MotionEvent motionEvent, boolean z) {
        int i;
        uka ukaVar;
        wia wiaVar;
        int i2;
        int i3;
        int closestTab = getClosestTab();
        wja wjaVar = this.L0;
        SparseIntArray sparseIntArray = wjaVar.P;
        int i4 = wjaVar.n;
        int i5 = -1;
        if (z) {
            i = 1;
        } else {
            i = -1;
        }
        int i6 = sparseIntArray.get(i4 + i, -1);
        aja ajaVar = this.c0;
        if (ajaVar != null) {
            if (!t0(closestTab) && closestTab != 8) {
                if (t0(i6) || i6 == 8) {
                    i5 = ajaVar.getCurrentAlbumId();
                }
            } else {
                wlc wlcVar = ajaVar.b;
                SparseIntArray sparseIntArray2 = wlcVar.c0;
                int i7 = wlcVar.G;
                if (z) {
                    i3 = 1;
                } else {
                    i3 = -1;
                }
                i5 = sparseIntArray2.get(i7 + i3, -1);
            }
            if (i5 == 0) {
                i6 = 8;
            } else if (i5 > 0) {
                i6 = t1(i5).a;
            }
        }
        if (i6 >= 0) {
            if (this.q0 != null && !q()) {
                if (s0()) {
                    i2 = 8;
                } else {
                    i2 = 4;
                }
                setSearchItemVisibility(i2);
                this.r0 = 0.0f;
            } else {
                this.r0 = V(0.0f);
                K1(0.0f);
            }
            if ((!this.Y0 || getSelectedTab() != 11) && (!p() || !this.F1 || (getClosestTab() != 8 && !t0(getClosestTab())))) {
                uka[] ukaVarArr = this.n0;
                uka ukaVar2 = ukaVarArr[0];
                if (ukaVar2 != null && ukaVar2.F == 13 && (wiaVar = this.a0) != null) {
                    ur0 ur0Var = wiaVar.n;
                    if (!z) {
                    }
                }
                uka ukaVar3 = ukaVarArr[0];
                xia xiaVar = this.b0;
                if (ukaVar3 != null && ukaVar3.F == 14 && xiaVar != null) {
                    ur0 ur0Var2 = xiaVar.h;
                    if (!z) {
                    }
                }
                if ((!this.F1 || (ukaVar = ukaVarArr[0]) == null || ukaVar.F != 13) && ((xiaVar == null || !xiaVar.g()) && (ajaVar == null || !ajaVar.f))) {
                    G1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    g0();
                    this.B1 = false;
                    this.A1 = true;
                    this.C1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    wjaVar.setEnabled(false);
                    uka ukaVar4 = ukaVarArr[1];
                    ukaVar4.F = i6;
                    ukaVar4.setVisibility(0);
                    this.k1 = z;
                    z1(true);
                    if (z) {
                        ukaVarArr[1].setTranslationX(ukaVarArr[0].getMeasuredWidth());
                    } else {
                        ukaVarArr[1].setTranslationX(-ukaVarArr[0].getMeasuredWidth());
                    }
                    T0(getTabProgress());
                    return true;
                }
            }
        }
        return false;
    }

    public final int c0(int i) {
        wqb wqbVar = this.I1;
        if (wqbVar != null) {
            return wqbVar.h(i);
        }
        return brb.w0(null, i, false);
    }

    public final boolean d0() {
        if (this.y1.getConnectionsManager().getConnectionState() == 3) {
            return true;
        }
        return false;
    }

    public final void d1(aa9 aa9Var) {
        if (aa9Var instanceof tla) {
            ArrayList arrayList = this.H0;
            ArrayList arrayList2 = this.I0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
        } else if (aa9Var == this.P) {
            ArrayList arrayList3 = this.J0;
            ArrayList arrayList4 = this.K0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
        } else {
            ila ilaVar = this.Q;
            if (aa9Var == ilaVar) {
                ilaVar.r = null;
            }
        }
    }

    @Override
    public final void didReceivedNotification(int r42, int r43, java.lang.Object... r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zla.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        wja wjaVar = this.L0;
        if (wjaVar != null) {
            canvas.save();
            canvas.translate(wjaVar.getX(), wjaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        sja sjaVar = this.U0;
        if (sjaVar != null) {
            int i = sjaVar.U;
            if ((i == 3 || i == 1) && this.S0 == null) {
                canvas.save();
                canvas.translate(sjaVar.getX(), sjaVar.getY());
                sjaVar.setDrawOverlay(true);
                sjaVar.draw(canvas);
                sjaVar.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.c2 && (view instanceof uka) && this.g2 < this.e2) {
            canvas.save();
            canvas.clipRect(0, -this.g2, getWidth(), getHeight() + this.f2);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        } else if (view == this.U0 && this.S0 == null) {
            canvas.save();
            uka[] ukaVarArr = this.n0;
            float top = ukaVarArr[0].getTop();
            aja ajaVar = this.c0;
            if (ajaVar != null && ((i = ukaVarArr[0].F) == 8 || t0(i))) {
                top -= ajaVar.getVisualHeight();
            }
            canvas.clipRect(0.0f, top, view.getMeasuredWidth(), view.getMeasuredHeight() + top + hm.L(12.0f));
            boolean drawChild2 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild2;
        } else {
            return super.drawChild(canvas, view, j);
        }
    }

    public final void e(View view) {
        uka[] ukaVarArr = this.n0;
        addView(view, Math.max(indexOfChild(ukaVarArr[0]), indexOfChild(ukaVarArr[1])) + 1, dve.e(-1, 0, 48));
        view.getLayoutParams().height = 0;
    }

    public final boolean e0() {
        SparseArray[] sparseArrayArr;
        s67 s67Var;
        TLRPC.Message message;
        boolean z = false;
        for (int i = 1; i >= 0; i--) {
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            while (true) {
                sparseArrayArr = this.c1;
                if (i2 >= sparseArrayArr[i].size()) {
                    break;
                }
                arrayList.add(Integer.valueOf(sparseArrayArr[i].keyAt(i2)));
                i2++;
            }
            int size = arrayList.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    break;
                }
                Object obj = arrayList.get(i3);
                i3++;
                Integer num = (Integer) obj;
                if (num.intValue() > 0 && (s67Var = (s67) sparseArrayArr[i].get(num.intValue())) != null && (message = s67Var.k) != null && message.noforwards) {
                    z = true;
                    break;
                }
            }
            if (z) {
                return z;
            }
        }
        return z;
    }

    public final void e1() {
        int i;
        int i2 = 0;
        while (true) {
            uka[] ukaVarArr = this.n0;
            if (i2 < ukaVarArr.length) {
                eja ejaVar = ukaVarArr[i2].h;
                if (ejaVar != null) {
                    int i3 = 0;
                    int i4 = 0;
                    for (int i5 = 0; i5 < ejaVar.getChildCount(); i5++) {
                        View childAt = ejaVar.getChildAt(i5);
                        if (childAt instanceof dma) {
                            dma dmaVar = (dma) childAt;
                            int messageId = dmaVar.getMessageId();
                            i4 = dmaVar.getTop();
                            i3 = messageId;
                        }
                        if (childAt instanceof tha) {
                            tha thaVar = (tha) childAt;
                            int e1 = thaVar.getMessage().e1();
                            i4 = thaVar.getTop();
                            i3 = e1;
                        }
                        if (childAt instanceof pha) {
                            pha phaVar = (pha) childAt;
                            i3 = phaVar.getMessage().e1();
                            i4 = phaVar.getTop();
                        }
                        if (i3 != 0) {
                            break;
                        }
                    }
                    if (i3 != 0) {
                        int i6 = ukaVarArr[i2].F;
                        int i7 = -1;
                        if (j0(i6)) {
                            wla v1 = v1(i6);
                            if (v1 != null && v1.s != null) {
                                int i8 = 0;
                                while (true) {
                                    if (i8 >= v1.s.i.size()) {
                                        break;
                                    } else if (i3 == ((s67) v1.s.i.get(i8)).e1()) {
                                        i7 = i8;
                                        break;
                                    } else {
                                        i8++;
                                    }
                                }
                            }
                            i = i7;
                        } else if (i6 >= 0) {
                            ola[] olaVarArr = this.w1;
                            if (i6 < olaVarArr.length) {
                                int i9 = 0;
                                while (true) {
                                    if (i9 >= olaVarArr[i6].a.size()) {
                                        break;
                                    } else if (i3 == ((s67) olaVarArr[i6].a.get(i9)).e1()) {
                                        i7 = i9;
                                        break;
                                    } else {
                                        i9++;
                                    }
                                }
                                i = olaVarArr[i6].m + i7;
                            }
                        }
                        if (i7 >= 0) {
                            ((v66) ejaVar.getLayoutManager()).g1(i, (-ukaVarArr[i2].h.getPaddingTop()) + i4);
                            if (this.r1) {
                                uka ukaVar = ukaVarArr[i2];
                                ukaVar.r.g1(i, (-ukaVar.h.getPaddingTop()) + i4);
                            }
                        }
                    }
                }
                i2++;
            } else {
                return;
            }
        }
    }

    public final SpannableStringBuilder f() {
        if (this.a2 == null) {
            this.a2 = new SpannableStringBuilder();
            boolean l0 = l0();
            SpannableStringBuilder spannableStringBuilder = this.a2;
            if (l0) {
                spannableStringBuilder.append((CharSequence) nd6.M0(2131746397, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.a2.setSpan(new do2(2131231149, 0), 0, 1, 33);
                this.a2.append((CharSequence) "  ").append((CharSequence) nd6.M0(2131744434, null));
            }
        }
        return this.a2;
    }

    public final boolean f0(int i) {
        if (i != 0) {
            if (((i != 8 && !t0(i)) || !TextUtils.isEmpty(getStoriesHashtag())) && i != 9 && i != 11 && i != 13) {
                if (i != 14 || this.b0 == null) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public final void f1(int i) {
        wja wjaVar;
        if (!this.P1 && (wjaVar = this.L0) != null) {
            wjaVar.g(null, i, wjaVar.Q.get(i));
        }
    }

    public final void g(yka ykaVar, e eVar, long j, int i) {
        String K;
        if (j > 0) {
            K = nec.p(ye7.t1(eVar.getCurrentAccount()).Y1(Long.valueOf(j)));
        } else {
            K = de2.K(ye7.t1(eVar.getCurrentAccount()).N0(Long.valueOf(-j)), false);
        }
        if (K == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        ow6.u(sb, ye7.t1(eVar.getCurrentAccount()).N2, "/", K, "/a/");
        sb.append(i);
        String sb2 = sb.toString();
        ykaVar.Y(2131231762, new cu9(this, sb2, eVar, (byte) 13), nd6.M0(2131744413, null), false, true);
    }

    public final void g0() {
        hm.r(this.P0);
        dm1 dm1Var = this.N0;
        if (dm1Var.getTag() == null) {
            return;
        }
        dm1Var.setTag(null);
        AnimatorSet animatorSet = this.O0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.O0 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.O0 = animatorSet2;
        animatorSet2.setDuration(180L);
        this.O0.playTogether(ObjectAnimator.ofFloat(dm1Var, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(dm1Var, View.TRANSLATION_Y, (-hm.L(48.0f)) + this.R0));
        this.O0.setInterpolator(r53.g);
        this.O0.addListener(new zja(this, (byte) 0));
        this.O0.start();
    }

    public final void g1(float f, int i) {
        int i2;
        wja wjaVar = this.L0;
        if (wjaVar != null) {
            if (t0(i)) {
                i2 = 8;
            } else {
                i2 = i;
            }
            wjaVar.i(f, i2);
        }
        aja ajaVar = this.c0;
        if (ajaVar != null) {
            wlc wlcVar = ajaVar.b;
            if (t0(i)) {
                wlcVar.g(f, s1(i));
            } else if (i == 8) {
                wlcVar.g(f, 0);
            }
        }
    }

    public SparseArray<s67> getActionModeSelected() {
        return this.c1[0];
    }

    public float getBottomButtonStoriesVisibility() {
        uka ukaVar;
        uka ukaVar2;
        boolean z;
        boolean z2;
        s8b s8bVar;
        s8b s8bVar2;
        float f = 1.0f;
        uka[] ukaVarArr = this.n0;
        if (ukaVarArr != null && (ukaVar = ukaVarArr[0]) != null && (ukaVar2 = ukaVarArr[1]) != null && ukaVar.w != null && ukaVar2.w != null) {
            int i = ukaVar.F;
            int i2 = ukaVar2.F;
            if (!t0(i) && i != 8) {
                z = false;
            } else {
                z = true;
            }
            if (!t0(i2) && i2 != 8) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z || z2) {
                float visibilityFactor = 1.0f - ukaVarArr[0].w.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - ukaVarArr[1].w.getVisibilityFactor();
                wla v1 = v1(ukaVarArr[0].F);
                if (i == 8 || (v1 != null && (s8bVar2 = v1.s) != null && s8bVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                wla v12 = v1(i2);
                if (i2 != 8 && (v12 == null || (s8bVar = v12.s) == null || s8bVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z2) {
                    f = visibilityFactor;
                }
                return hm.R1(visibilityFactor, f, Math.abs(ukaVarArr[0].getTranslationX() / ukaVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        uka[] ukaVarArr = this.n0;
        uka ukaVar = ukaVarArr[1];
        if (ukaVar != null && ukaVar.getVisibility() == 0) {
            if (this.j1 && !this.l1) {
                return ukaVarArr[1].F;
            }
            if (Math.abs(ukaVarArr[1].getTranslationX()) < ukaVarArr[1].getMeasuredWidth() / 2.0f) {
                return ukaVarArr[1].F;
            }
        }
        return getSelectedTab();
    }

    public u99 getCurrentListView() {
        hka hkaVar;
        uka ukaVar = this.n0[0];
        int i = ukaVar.F;
        if (i == 13) {
            return this.a0.getCurrentListView();
        }
        if (i == 14) {
            return this.b0.getCurrentListView();
        }
        if (i == 12 && (hkaVar = this.W) != null) {
            return hkaVar.a.A0;
        }
        return ukaVar.h;
    }

    public int getInitialTab() {
        return 0;
    }

    public int getPhotosVideosTypeFilter() {
        return this.w1[0].q;
    }

    public TextView getSaveItem() {
        return this.t0;
    }

    public r7 getSearchItem() {
        return this.q0;
    }

    public t49 getSearchOptionsItem() {
        return this.v0;
    }

    public int getSelectedTab() {
        int currentTabId = this.L0.getCurrentTabId();
        aja ajaVar = this.c0;
        if (ajaVar != null && currentTabId == 8) {
            int currentAlbumId = ajaVar.getCurrentAlbumId();
            if (currentAlbumId == 0) {
                return 8;
            }
            if (currentAlbumId > 0) {
                return t1(currentAlbumId).a;
            }
        }
        return currentTabId;
    }

    public TL_stories.MediaArea getStoriesArea() {
        return null;
    }

    public String getStoriesHashtag() {
        return null;
    }

    public String getStoriesHashtagUsername() {
        return null;
    }

    @Deprecated
    public float getTabProgress() {
        float f = 0.0f;
        int i = 0;
        while (true) {
            uka[] ukaVarArr = this.n0;
            if (i < ukaVarArr.length) {
                uka ukaVar = ukaVarArr[i];
                if (ukaVar != null) {
                    f = ((1.0f - Math.abs(ukaVar.getTranslationX() / getWidth())) * ukaVar.F) + f;
                }
                i++;
            } else {
                return f;
            }
        }
    }

    public ArrayList<csb> getThemeDescriptions() {
        ArrayList<csb> arrayList = new ArrayList<>();
        arrayList.add(new csb(this.D0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.z6));
        int i = brb.z8;
        arrayList.add(new csb(this.o0, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        r7 r7Var = this.x0;
        if (r7Var != null) {
            arrayList.add(new csb(r7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        }
        r7 r7Var2 = this.w0;
        if (r7Var2 != null) {
            arrayList.add(new csb(r7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        }
        Drawable[] drawableArr = {this.G0};
        int i2 = brb.y8;
        ImageView imageView = this.F0;
        arrayList.add(new csb(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (bsb) null, i2));
        arrayList.add(new csb(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(this.E0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.d6));
        arrayList.add(new csb(this.L0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (bsb) null, brb.xi));
        wja wjaVar = this.L0;
        arrayList.add(new csb(wjaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.wi));
        arrayList.add(new csb(wjaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.vi));
        arrayList.add(new csb(wjaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.yi));
        sja sjaVar = this.U0;
        if (sjaVar != null) {
            arrayList.add(new csb(sjaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (bsb) null, brb.v7));
            arrayList.add(new csb(sjaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (bsb) null, brb.u7));
            arrayList.add(new csb(sjaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (bsb) null, brb.y7));
            arrayList.add(new csb(sjaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (bsb) null, brb.A7));
        }
        final int i3 = 0;
        while (true) {
            uka[] ukaVarArr = this.n0;
            if (i3 < ukaVarArr.length) {
                bsb bsbVar = new bsb() {
                    @Override
                    public final void b() {
                        uka[] ukaVarArr2 = zla.this.n0;
                        int i4 = i3;
                        eja ejaVar = ukaVarArr2[i4].h;
                        if (ejaVar != null) {
                            int childCount = ejaVar.getChildCount();
                            for (int i5 = 0; i5 < childCount; i5++) {
                                View childAt = ukaVarArr2[i4].h.getChildAt(i5);
                                if (childAt instanceof ema) {
                                    ema emaVar = (ema) childAt;
                                    for (int i6 = 0; i6 < 6; i6++) {
                                        emaVar.a[i6].e.invalidate();
                                    }
                                } else if (childAt instanceof rx8) {
                                    ((rx8) childAt).C(0);
                                } else if (childAt instanceof xdc) {
                                    ((xdc) childAt).i(0);
                                }
                            }
                        }
                    }

                    @Override
                    public final void a(float f) {
                    }
                };
                arrayList.add(new csb(ukaVarArr[i3].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.s8));
                arrayList.add(new csb(ukaVarArr[i3].h, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.i6));
                arrayList.add(new csb(ukaVarArr[i3].w, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.c7));
                int i4 = brb.h6;
                arrayList.add(new csb(ukaVarArr[i3].h, 0, new Class[]{tc6.class}, new String[]{"progressBar"}, (Drawable[]) null, (bsb) null, i4));
                arrayList.add(new csb(ukaVarArr[i3].h, 0, new Class[]{xdc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, bsbVar, brb.n6));
                arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bsbVar, brb.O7));
                arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bsbVar, brb.P7));
                arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bsbVar, brb.Q7));
                arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bsbVar, brb.R7));
                arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bsbVar, brb.S7));
                arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bsbVar, brb.T7));
                arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bsbVar, brb.U7));
                int i5 = brb.i7;
                arrayList.add(new csb(ukaVarArr[i3].h, 8192, new Class[]{tha.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i5));
                int i6 = brb.k7;
                arrayList.add(new csb(ukaVarArr[i3].h, 16384, new Class[]{tha.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i6));
                arrayList.add(new csb(ukaVarArr[i3].h, 8, new Class[]{tha.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (bsb) null, brb.qj));
                arrayList.add(new csb(ukaVarArr[i3].h, 0, new Class[]{tc6.class}, new String[]{"progressBar"}, (Drawable[]) null, (bsb) null, i4));
                arrayList.add(new csb(ukaVarArr[i3].h, 8192, new Class[]{pha.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i5));
                arrayList.add(new csb(ukaVarArr[i3].h, 16384, new Class[]{pha.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i6));
                arrayList.add(new csb(ukaVarArr[i3].h, 8192, new Class[]{wha.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i5));
                arrayList.add(new csb(ukaVarArr[i3].h, 16384, new Class[]{wha.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i6));
                arrayList.add(new csb(ukaVarArr[i3].h, 8192, new Class[]{ema.class}, (Paint) null, (Drawable[]) null, bsbVar, i5));
                arrayList.add(new csb(ukaVarArr[i3].h, 16384, new Class[]{ema.class}, (Paint) null, (Drawable[]) null, bsbVar, i6));
                arrayList.add(new csb(ukaVarArr[i3].h, 0, new Class[]{by2.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (bsb) null, brb.Ci));
                arrayList.add(new csb(ukaVarArr[i3].h, 8192, new Class[]{by2.class}, (Paint) null, (Drawable[]) null, bsbVar, i5));
                arrayList.add(new csb(ukaVarArr[i3].h, 16384, new Class[]{by2.class}, (Paint) null, (Drawable[]) null, bsbVar, i6));
                arrayList.add(new csb(ukaVarArr[i3].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.B0}, (bsb) null, brb.b7));
                arrayList.add(new csb(ukaVarArr[i3].w.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.G6));
                arrayList.add(new csb(ukaVarArr[i3].w.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.y6));
                i3++;
            } else {
                return arrayList;
            }
        }
    }

    public int getTopPanelShift() {
        return this.p2;
    }

    public final void h(yka ykaVar) {
        float f;
        final View[] viewArr = {ykaVar.Y(2131232444, new Runnable(this) {
            public final zla b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                zla zlaVar = this.b;
                switch (b) {
                    case 0:
                        zlaVar.O1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        zlaVar.P1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, nd6.M0(2131748372, null), false, false), ykaVar.Y(2131232445, new Runnable(this) {
            public final zla b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                zla zlaVar = this.b;
                switch (b) {
                    case 0:
                        zlaVar.O1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        zlaVar.P1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, nd6.M0(2131748371, null), false, false)};
        View view = viewArr[0];
        float f2 = 0.5f;
        if (view != null) {
            view.setEnabled(s());
            View view2 = viewArr[0];
            if (s()) {
                f = 1.0f;
            } else {
                f = 0.5f;
            }
            view2.setAlpha(f);
        }
        View view3 = viewArr[1];
        if (view3 != null) {
            view3.setEnabled(t());
            View view4 = viewArr[1];
            if (t()) {
                f2 = 1.0f;
            }
            view4.setAlpha(f2);
        }
    }

    public boolean h0() {
        return false;
    }

    public final void h1(ArrayList arrayList, TLRPC.ChatFull chatFull) {
        int i = 0;
        while (true) {
            uka[] ukaVarArr = this.n0;
            if (i < ukaVarArr.length) {
                uka ukaVar = ukaVarArr[i];
                if (ukaVar.F != 7 || ukaVar.h.getAdapter() == null || ukaVarArr[i].h.getAdapter().b() == 0 || this.y1.getMessagesController().P1().j.size() <= 0) {
                    i++;
                } else {
                    return;
                }
            } else {
                if (this.G == 0) {
                    mka mkaVar = this.d0;
                    mkaVar.d = chatFull;
                    mkaVar.e = arrayList;
                }
                N1(true);
                for (int i2 = 0; i2 < ukaVarArr.length; i2++) {
                    uka ukaVar2 = ukaVarArr[i2];
                    if (ukaVar2.F == 7 && ukaVar2.h.getAdapter() != null) {
                        hm.p2(ukaVarArr[i2].h);
                    }
                }
                return;
            }
        }
    }

    public final void i(eja ejaVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = ejaVar.getChildCount();
        xl4 xl4Var = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = ejaVar.getChildAt(i2);
            if (childAt instanceof xl4) {
                xl4Var = childAt;
            }
        }
        if (xl4Var != null) {
            ejaVar.removeView(xl4Var);
        }
        getViewTreeObserver().addOnPreDrawListener(new bka(this, ejaVar, sparseBooleanArray, xl4Var, i));
    }

    public boolean i0() {
        return !(this instanceof kg5);
    }

    public final void i1(int i, int i2, int i3, int i4) {
        uka[] ukaVarArr;
        boolean z;
        boolean z2;
        this.c2 = true;
        this.d2 = i;
        this.e2 = i2;
        this.f2 = i3;
        this.b2 = i4;
        n();
        xia xiaVar = this.b0;
        if (xiaVar != null) {
            if (xiaVar.M != i2 || xiaVar.N != i3) {
                xiaVar.M = i2;
                xiaVar.N = i3;
                if (i2 == 0 && i3 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                xiaVar.setClipChildren(z);
                ur0 ur0Var = xiaVar.h;
                if (i2 == 0 && i3 == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ur0Var.setClipChildren(z2);
                xiaVar.n();
            }
            F1();
        }
        for (uka ukaVar : this.n0) {
            if (ukaVar != null) {
                ukaVar.setClipChildren(false);
                H1(ukaVar);
                setPageOverscan(ukaVar.h);
                setPageOverscan(ukaVar.n);
                int paddingTop = ukaVar.h.getPaddingTop();
                eja ejaVar = ukaVar.h;
                int paddingLeft = ejaVar.getPaddingLeft();
                eja ejaVar2 = ukaVar.h;
                int T = T(ukaVar.F);
                ejaVar2.h3 = T;
                int paddingRight = ukaVar.h.getPaddingRight();
                eja ejaVar3 = ukaVar.h;
                int S = S(s0());
                ejaVar3.i3 = S;
                ejaVar.setPadding(paddingLeft, T, paddingRight, S);
                int paddingTop2 = paddingTop - ukaVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    hm.J(ukaVar.h, new dia(ukaVar, paddingTop2, (byte) 1));
                }
                ukaVar.w.setPadding(0, i, 0, i4);
                hka hkaVar = this.W;
                if (hkaVar != null && hkaVar.getParent() == ukaVar) {
                    k1(hm.L(56.0f) + i, hkaVar);
                }
                wia wiaVar = this.a0;
                if (wiaVar != null && wiaVar.getParent() == ukaVar) {
                    k1(i, wiaVar);
                }
            }
        }
        setClipChildren(false);
        requestLayout();
        invalidate();
    }

    public final void j(boolean z) {
        int i;
        t49 t49Var = this.v0;
        if (t49Var != null && this.Z1 != z) {
            this.Z1 = z;
            if (!z && t49Var.getAnimatedDrawable().b0 < 20) {
                t49Var.getAnimatedDrawable().K(0);
            } else {
                q49 animatedDrawable = t49Var.getAnimatedDrawable();
                if (this.Z1) {
                    i = 50;
                } else {
                    i = 100;
                }
                animatedDrawable.K(i);
            }
            t49Var.getAnimatedDrawable().start();
        }
    }

    public final void j1(int i, boolean z) {
        this.D0.a(i, z);
        eoa eoaVar = this.I;
        if (eoaVar != null) {
            eoaVar.I(i, z);
        }
    }

    @Override
    public final void k(xg3 xg3Var) {
        int i;
        e eVar = this.y1;
        if (eVar != null && eVar.getMessagesController().P1().J(xg3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            lfb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
            Context context = eVar.getContext();
            long dialogId = xg3Var.getDialogId();
            i9b a = i9b.a((u99) xg3Var.getParent());
            if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                i = hm.L(68.0f);
            } else {
                i = 0;
            }
            a.s += i;
            orCreateStoryViewer.H(context, dialogId, a);
        }
    }

    public boolean k0() {
        return false;
    }

    public final void l(int i) {
        int i2;
        uka P = P(this.s1);
        this.s = -1;
        if (P != null) {
            P.h.E0();
            this.t1 = i;
            P.n.setVisibility(0);
            boolean j0 = j0(this.s1);
            tka tkaVar = P.n;
            if (j0) {
                tkaVar.setAdapter(w1(this.s1));
            } else {
                tkaVar.setAdapter(this.L);
            }
            tka tkaVar2 = P.n;
            int paddingLeft = tkaVar2.getPaddingLeft();
            tka tkaVar3 = P.n;
            int T = T(P.F);
            tkaVar3.h3 = T;
            int paddingRight = P.n.getPaddingRight();
            tka tkaVar4 = P.n;
            int S = S(s0());
            tkaVar4.i3 = S;
            tkaVar2.setPadding(paddingLeft, T, paddingRight, S);
            P.r.x1(i);
            P.n.c0();
            int i3 = 0;
            while (true) {
                uka[] ukaVarArr = this.n0;
                if (i3 >= ukaVarArr.length) {
                    break;
                }
                uka ukaVar = ukaVarArr[i3];
                if (ukaVar != null && ((i2 = ukaVar.F) == 0 || j0(i2))) {
                    hm.V3(ukaVarArr[i3].h);
                }
                i3++;
            }
            this.r1 = true;
            if (this.s1 == 0) {
                this.w1[0].g(true);
            }
            this.q1 = 0.0f;
            e1();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.M1.d();
            ofFloat.addUpdateListener(new vja(this, P, (byte) 1));
            ofFloat.addListener(new lx0(this, j0(P.F) ? 1 : 0, i, (byte) 3));
            ofFloat.setInterpolator(r53.f);
            ofFloat.setStartDelay(100L);
            ofFloat.setDuration(350L);
            ofFloat.start();
        }
    }

    public final boolean l0() {
        TLRPC.User Y1;
        long j = this.m1;
        if (j > 0 && (Y1 = ye7.t1(this.y1.getCurrentAccount()).Y1(Long.valueOf(j))) != null && Y1.bot) {
            return true;
        }
        return false;
    }

    public void l1(boolean z) {
        float f;
        if (this.F1 != z) {
            this.F1 = z;
            eoa eoaVar = this.I;
            if (eoaVar != null) {
                if (z) {
                    M1();
                    eoaVar.M();
                } else {
                    eoaVar.y();
                }
                B(true, true);
                return;
            }
            AnimatorSet animatorSet = this.R1;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            LinearLayout linearLayout = this.E0;
            if (z) {
                linearLayout.setVisibility(0);
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.R1 = animatorSet2;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet2.playTogether(ObjectAnimator.ofFloat(linearLayout, View.ALPHA, f));
            this.R1.setDuration(180L);
            this.R1.addListener(new b4a((byte) 2, this, z));
            this.R1.start();
            if (z) {
                M1();
            }
        }
    }

    @Override
    public final boolean m() {
        return false;
    }

    public final boolean m0() {
        e eVar;
        if (this.g1 != null && (eVar = this.y1) != null) {
            return de2.V(eVar.getMessagesController().N0(Long.valueOf(this.g1.id)));
        }
        return false;
    }

    public final void n() {
        int i = this.d2;
        int i2 = this.p2;
        k1((hm.L(6.666f) + i) - w2, this.S0);
        int i3 = i + i2;
        k1(i3, this.L0);
        k1(i3, this.E0);
        k1(hm.L(52.0f) + i + i2, this.N0);
        k1(hm.L(4.0f) + i + i2, this.M0);
        k1(hm.L(48.0f) + i + i2, this.c0);
        if (this.l2 != i2) {
            this.l2 = i2;
            Runnable runnable = this.k2;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final boolean n0() {
        int i = 0;
        while (true) {
            uka[] ukaVarArr = this.n0;
            if (i >= ukaVarArr.length) {
                return false;
            }
            uka ukaVar = ukaVarArr[i];
            if (ukaVar != null) {
                eja ejaVar = ukaVar.h;
                if (ejaVar == null || !ejaVar.e0()) {
                    tka tkaVar = ukaVarArr[i].n;
                    if (tkaVar != null && tkaVar.e0()) {
                        return true;
                    }
                } else {
                    return true;
                }
            }
            i++;
        }
    }

    public final void n1(int r8, boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zla.n1(int, boolean):void");
    }

    public final boolean o0() {
        xia xiaVar = this.b0;
        if (xiaVar == null || !xiaVar.g()) {
            aja ajaVar = this.c0;
            if (ajaVar != null && ajaVar.f) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void o1(int i) {
        int s1 = s1(getClosestTab());
        aja ajaVar = this.c0;
        if (s1 != i) {
            if (ajaVar != null) {
                ajaVar.b.e(i, ajaVar.d.i(i));
                return;
            }
            return;
        }
        ajaVar.setReorderingAlbums(true);
        yla t1 = t1(i);
        uka P = P(t1.a);
        if (P == null) {
            return;
        }
        eja ejaVar = P.h;
        for (int i2 = 0; i2 < ejaVar.getChildCount(); i2++) {
            View childAt = ejaVar.getChildAt(i2);
            if (childAt instanceof dma) {
                ((dma) childAt).l(true, true);
            }
        }
        xla xlaVar = t1.c;
        if (xlaVar != null && !xlaVar.y) {
            xlaVar.y = true;
        }
        G1(true);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i = 0;
        while (true) {
            uka[] ukaVarArr = this.n0;
            if (i < ukaVarArr.length) {
                eja ejaVar = ukaVarArr[i].h;
                if (ejaVar != null) {
                    ejaVar.getViewTreeObserver().addOnPreDrawListener(new cka(this, i, (byte) 0));
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!D() && !this.L0.I && !onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        zla zlaVar;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i);
        oka okaVar = this.G1;
        if (okaVar.d() != null) {
            i3 = okaVar.d().getHeight();
        } else {
            i3 = 0;
        }
        if (i3 == 0) {
            i3 = View.MeasureSpec.getSize(i2);
        }
        setMeasuredDimension(size, i3);
        int childCount = getChildCount();
        int i6 = 0;
        while (i6 < childCount) {
            View childAt = this.getChildAt(i6);
            if (childAt != null && childAt.getVisibility() != 8) {
                if (childAt instanceof uka) {
                    zlaVar = this;
                    i4 = i;
                    zlaVar.measureChildWithMargins(childAt, i4, 0, View.MeasureSpec.makeMeasureSpec(i3, 1073741824), 0);
                    eja ejaVar = ((uka) childAt).h;
                    ejaVar.setPadding(0, ejaVar.f3, 0, ejaVar.g3);
                } else {
                    zlaVar = this;
                    i4 = i;
                    i5 = i2;
                    zlaVar.measureChildWithMargins(childAt, i4, 0, i5, 0);
                    i6++;
                    this = zlaVar;
                    i = i4;
                    i2 = i5;
                }
            } else {
                zlaVar = this;
                i4 = i;
            }
            i5 = i2;
            i6++;
            this = zlaVar;
            i = i4;
            i2 = i5;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        boolean z;
        int i2;
        boolean z2 = false;
        if (!this.P1) {
            e eVar = this.y1;
            if (eVar.getParentLayout() != null && !((ActionBarLayout) eVar.getParentLayout()).h() && !D() && !this.a) {
                if (motionEvent != null) {
                    VelocityTracker velocityTracker = this.E1;
                    if (velocityTracker == null) {
                        velocityTracker = VelocityTracker.obtain();
                        this.E1 = velocityTracker;
                    }
                    velocityTracker.addMovement(motionEvent);
                    ei5 ei5Var = this.H1;
                    if (ei5Var != null) {
                        ei5Var.f(true);
                    }
                }
                if (motionEvent != null && motionEvent.getAction() == 0 && !this.A1 && !this.B1) {
                    if (motionEvent.getY() >= hm.L(90.0f) + this.d2) {
                        this.z1 = motionEvent.getPointerId(0);
                        this.B1 = true;
                        this.C1 = (int) motionEvent.getX();
                        this.D1 = (int) motionEvent.getY();
                        this.E1.clear();
                        return this.A1;
                    }
                }
                if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.z1) {
                    int x = (int) (motionEvent.getX() - this.C1);
                    int abs = Math.abs(((int) motionEvent.getY()) - this.D1);
                    boolean z3 = this.A1;
                    uka[] ukaVarArr = this.n0;
                    if (z3 && (!this.k1 ? x < 0 : x > 0)) {
                        if (x < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!b1(motionEvent, z)) {
                            this.B1 = true;
                            this.A1 = false;
                            ukaVarArr[0].setTranslationX(0.0f);
                            uka ukaVar = ukaVarArr[1];
                            if (this.k1) {
                                i2 = ukaVarArr[0].getMeasuredWidth();
                            } else {
                                i2 = -ukaVarArr[0].getMeasuredWidth();
                            }
                            ukaVar.setTranslationX(i2);
                            g1(0.0f, ukaVarArr[1].F);
                            T0(getTabProgress());
                        }
                    }
                    if (this.B1 && !this.A1) {
                        if (Math.abs(x) >= hm.Z0(true, 0.3f) && Math.abs(x) > abs) {
                            if (x < 0) {
                                z2 = true;
                            }
                            b1(motionEvent, z2);
                        }
                    } else if (this.A1) {
                        ukaVarArr[0].setTranslationX(x);
                        if (this.k1) {
                            ukaVarArr[1].setTranslationX(ukaVarArr[0].getMeasuredWidth() + x);
                        } else {
                            ukaVarArr[1].setTranslationX(x - ukaVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / ukaVarArr[0].getMeasuredWidth();
                        if (!q()) {
                            this.r0 = 0.0f;
                        } else {
                            this.r0 = V(abs2);
                            K1(abs2);
                            float U = U(abs2);
                            this.s0 = U;
                            if (U != 0.0f && q() && !k0()) {
                                i = 0;
                            } else {
                                i = 4;
                            }
                            this.u0.setVisibility(i);
                        }
                        G1(false);
                        g1(abs2, ukaVarArr[1].F);
                        T0(getTabProgress());
                        S0();
                    }
                } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.z1 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                    r1(motionEvent);
                }
                return this.A1;
            }
        }
        return false;
    }

    public final boolean p() {
        boolean l0 = l0();
        long j = this.m1;
        e eVar = this.y1;
        if (l0) {
            TLRPC.User Y1 = ye7.t1(eVar.getCurrentAccount()).Y1(Long.valueOf(j));
            if (Y1 == null || !Y1.bot || !Y1.bot_can_edit) {
                return false;
            }
            return true;
        } else if (!s0()) {
            if (eVar == null || !eVar.getMessagesController().P1().g(j)) {
                return false;
            }
            return true;
        } else {
            return true;
        }
    }

    public final boolean p0(int i) {
        if (i == 7) {
            return this.G1.Y();
        }
        if (!q0() && i != 0 && !j0(i) && i != 2 && i != 5 && i != 6 && i != 11 && i != 10 && i != 13 && i != 14 && i != 15) {
            return true;
        }
        return false;
    }

    public final void p1(boolean z) {
        uka[] ukaVarArr;
        uka ukaVar;
        if (!this.r1) {
            int i = 0;
            while (true) {
                ukaVarArr = this.n0;
                if (i < ukaVarArr.length) {
                    int i2 = ukaVarArr[i].F;
                    if (i2 == 0 || j0(i2)) {
                        break;
                    }
                    i++;
                } else {
                    ukaVar = null;
                    break;
                }
            }
            ukaVar = ukaVarArr[i];
            if (ukaVar != null) {
                int i3 = ukaVar.F;
                this.s1 = i3;
                boolean j0 = j0(i3);
                int[] iArr = this.p1;
                int R = R(j0 ? 1 : 0, iArr[j0 ? 1 : 0], z);
                this.t1 = R;
                if (R != iArr[j0 ? 1 : 0]) {
                    if (!this.n1 || !j0(this.s1)) {
                        ukaVar.n.setVisibility(0);
                        boolean j02 = j0(this.s1);
                        tka tkaVar = ukaVar.n;
                        if (j02) {
                            tkaVar.setAdapter(w1(this.s1));
                        } else {
                            tkaVar.setAdapter(this.L);
                        }
                        tka tkaVar2 = ukaVar.n;
                        tkaVar2.setPadding(tkaVar2.getPaddingLeft(), T(this.s1), ukaVar.n.getPaddingRight(), S(s0()));
                        ukaVar.r.x1(R);
                        ukaVar.n.c0();
                        ukaVar.r.O = new uja(this, ukaVar, (byte) 0);
                        hm.V3(ukaVar.h);
                        this.r1 = true;
                        if (this.s1 == 0) {
                            this.w1[0].g(true);
                        }
                        this.q1 = 0.0f;
                        if (this.s >= 0) {
                            for (uka ukaVar2 : ukaVarArr) {
                                if (ukaVar2.F == this.s1) {
                                    ukaVar2.r.g1(this.s, this.w - ukaVar2.n.getPaddingTop());
                                }
                            }
                            return;
                        }
                        e1();
                    }
                }
            }
        }
    }

    public boolean q() {
        return !(this instanceof kg5);
    }

    public boolean q0() {
        if (TextUtils.isEmpty(getStoriesHashtag()) && getStoriesArea() == null) {
            return false;
        }
        return true;
    }

    public final void q1() {
        int i = 0;
        while (true) {
            uka[] ukaVarArr = this.n0;
            if (i < ukaVarArr.length) {
                int childCount = ukaVarArr[i].h.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = ukaVarArr[i].h.getChildAt(i2);
                    if (childAt instanceof by2) {
                        ImageReceiver photoImage = ((by2) childAt).getPhotoImage();
                        if (i == 0) {
                            photoImage.u0 = true;
                            photoImage.w0(false);
                        } else {
                            photoImage.u0 = false;
                            photoImage.x0();
                        }
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    public boolean r0() {
        return false;
    }

    public final void r1(MotionEvent motionEvent) {
        float f;
        float f2;
        boolean z;
        float measuredWidth;
        uka ukaVar;
        uka ukaVar2;
        int measuredWidth2;
        uka ukaVar3;
        uka ukaVar4;
        boolean z2;
        VelocityTracker velocityTracker = this.E1;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(1000, this.V0);
            if (motionEvent != null && motionEvent.getAction() != 3) {
                f = this.E1.getXVelocity();
                f2 = this.E1.getYVelocity();
                if (!this.A1 && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                    if (f < 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    b1(motionEvent, z2);
                }
            } else {
                f = 0.0f;
                f2 = 0.0f;
            }
            if (this.A1) {
                uka[] ukaVarArr = this.n0;
                float x = ukaVarArr[0].getX();
                this.i1 = new AnimatorSet();
                if (Math.abs(x) < ukaVarArr[0].getMeasuredWidth() / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2))) {
                    z = true;
                } else {
                    z = false;
                }
                this.l1 = z;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new o69(this, (byte) 29));
                boolean z3 = this.l1;
                Property property = View.TRANSLATION_X;
                if (z3) {
                    measuredWidth = Math.abs(x);
                    boolean z4 = this.k1;
                    AnimatorSet animatorSet = this.i1;
                    if (z4) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(ukaVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(ukaVarArr[1], property, ukaVar4.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(ukaVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(ukaVarArr[1], property, -ukaVar3.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = ukaVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z5 = this.k1;
                    AnimatorSet animatorSet2 = this.i1;
                    if (z5) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(ukaVarArr[0], property, -ukaVar2.getMeasuredWidth()), ObjectAnimator.ofFloat(ukaVarArr[1], property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(ukaVarArr[0], property, ukaVar.getMeasuredWidth()), ObjectAnimator.ofFloat(ukaVarArr[1], property, 0.0f), ofFloat);
                    }
                }
                this.i1.setInterpolator(u2);
                int measuredWidth3 = getMeasuredWidth();
                float f3 = measuredWidth3 / 2;
                float I = (hm.I(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth3)) * f3) + f3;
                float abs = Math.abs(f);
                if (abs > 0.0f) {
                    measuredWidth2 = Math.round(Math.abs(I / abs) * 1000.0f) << 2;
                } else {
                    measuredWidth2 = (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f);
                }
                this.i1.setDuration(Math.max(150, Math.min(measuredWidth2, 600)));
                this.i1.addListener(new zja(this, (byte) 1));
                this.i1.start();
                this.j1 = true;
                this.A1 = false;
                S0();
            } else {
                this.B1 = false;
                setHeaderEnabled(true);
                this.L0.setEnabled(true);
            }
            VelocityTracker velocityTracker2 = this.E1;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.E1 = null;
            }
        }
    }

    public final boolean s() {
        uka ukaVar;
        uka[] ukaVarArr = this.n0;
        if (ukaVarArr != null && (ukaVar = ukaVarArr[0]) != null) {
            boolean j0 = j0(ukaVar.F);
            int i = this.p1[j0 ? 1 : 0];
            if (i != R(j0 ? 1 : 0, i, true)) {
                return true;
            }
        }
        return false;
    }

    public boolean s0() {
        return false;
    }

    public final int s1(int i) {
        yla u1 = u1(i);
        if (u1 == null) {
            return -1;
        }
        return u1.b;
    }

    public void setChatInfo(TLRPC.ChatFull chatFull) {
        boolean z;
        int i;
        TLRPC.ChatFull chatFull2 = this.g1;
        if (chatFull2 != null && chatFull2.stories_pinned_available) {
            z = true;
        } else {
            z = false;
        }
        this.g1 = chatFull;
        if (chatFull != null) {
            long j = chatFull.migrated_from_chat_id;
            if (j != 0 && this.f1 == 0) {
                this.f1 = -j;
                int i2 = 0;
                while (true) {
                    ola[] olaVarArr = this.w1;
                    if (i2 >= olaVarArr.length) {
                        break;
                    }
                    if (olaVarArr[i2].b[1].size() == 0) {
                        ola olaVar = olaVarArr[i2];
                        olaVar.j[1] = this.g1.migrated_from_max_id;
                        olaVar.i[1] = false;
                    }
                    i2++;
                }
            }
        }
        TLRPC.ChatFull chatFull3 = this.g1;
        if (chatFull3 != null && z != chatFull3.stories_pinned_available) {
            wja wjaVar = this.L0;
            if (wjaVar != null) {
                if (k0()) {
                    i = 9;
                } else {
                    i = 8;
                }
                wjaVar.setInitialTabId(i);
            }
            N1(true);
            z1(false);
        }
    }

    public void setCommonGroupsCount(int i) {
        if (this.G == 0) {
            this.a1[6] = i;
        }
        N1(true);
        y();
    }

    public void setForwardRestrictedHint(ei5 ei5Var) {
        this.H1 = ei5Var;
    }

    public void setMergeDialogId(long j) {
        this.f1 = j;
    }

    public void setNewMediaCounts(int[] iArr) {
        int[] iArr2;
        int i = 0;
        while (true) {
            iArr2 = this.a1;
            if (i > 6 || iArr2[i] >= 0) {
                break;
            }
            i++;
        }
        System.arraycopy(iArr, 0, iArr2, 0, 6);
        N1(true);
        y();
        if (iArr2[0] >= 0) {
            G0(false);
        }
    }

    public void setOnTopPanelShiftChanged(Runnable runnable) {
        this.k2 = runnable;
    }

    @Override
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.O1 = i2;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            uka[] ukaVarArr = this.n0;
            if (i6 >= ukaVarArr.length) {
                break;
            }
            ukaVarArr[i6].setTranslationY(this.O1);
            i6++;
        }
        el3 el3Var = this.S0;
        if (el3Var != null) {
            if (el3Var != null) {
                el3Var.setTranslationY(this.O1);
            }
        } else {
            sja sjaVar = this.U0;
            if (sjaVar != null) {
                sjaVar.setTranslationY(hm.L(48.0f) + i2);
            }
        }
        this.R0 = i2;
        dm1 dm1Var = this.N0;
        if (dm1Var.getTag() == null) {
            i5 = -hm.L(48.0f);
        }
        dm1Var.setTranslationY(i5 + this.R0);
    }

    public void setPagesGlassEngine(o05 o05Var) {
        uka[] ukaVarArr;
        this.h2 = o05Var;
        xia xiaVar = this.b0;
        if (xiaVar != null) {
            xiaVar.setGlassEngine(o05Var);
        }
        for (uka ukaVar : this.n0) {
            if (ukaVar != null) {
                ukaVar.h.setCaptureSectionsDecoratorAllowed(true);
                o05Var.b(ukaVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.b2 != i) {
            this.b2 = i;
            uka[] ukaVarArr = this.n0;
            if (ukaVarArr != null) {
                for (uka ukaVar : ukaVarArr) {
                    if (ukaVar != null) {
                        eja ejaVar = ukaVar.h;
                        int paddingLeft = ejaVar.getPaddingLeft();
                        eja ejaVar2 = ukaVar.h;
                        int i2 = ejaVar2.f3;
                        int paddingRight = ejaVar2.getPaddingRight();
                        eja ejaVar3 = ukaVar.h;
                        int S = S(s0());
                        ejaVar3.i3 = S;
                        ejaVar.setPadding(paddingLeft, i2, paddingRight, S);
                    }
                }
            }
        }
    }

    public void setPagesVisibleOverscanTop(int i) {
        if (this.g2 != i) {
            this.g2 = i;
            invalidate();
            if (getParent() instanceof View) {
                ((View) getParent()).invalidate();
            }
        }
    }

    public void setPinnedToTop(boolean z) {
        if (this.d != z) {
            this.d = z;
            int i = 0;
            while (true) {
                uka[] ukaVarArr = this.n0;
                if (i < ukaVarArr.length) {
                    D1(ukaVarArr[i], true);
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public void setUserInfo(TLRPC.UserFull userFull) {
        boolean z;
        TLRPC.UserFull userFull2 = this.h1;
        if (userFull2 != null && userFull2.stories_pinned_available) {
            z = true;
        } else {
            z = false;
        }
        this.h1 = userFull;
        N1(true);
        if (userFull != null && z != userFull.stories_pinned_available) {
            f1(8);
        }
    }

    public void setVisibleHeight(int i) {
        float f;
        this.Q1 = i;
        int i2 = 0;
        while (true) {
            uka[] ukaVarArr = this.n0;
            if (i2 >= ukaVarArr.length) {
                break;
            }
            int measuredHeight = getMeasuredHeight();
            if (ukaVarArr[i2].F == 8) {
                f = 280.0f;
            } else {
                f = 120.0f;
            }
            float f2 = (-(measuredHeight - Math.max(i, hm.L(f)))) / 2.0f;
            ukaVarArr[i2].w.setTranslationY(f2);
            ukaVarArr[i2].s.setTranslationY(-f2);
            i2++;
        }
        wia wiaVar = this.a0;
        if (wiaVar != null) {
            wiaVar.setVisibleHeight(i);
        }
        xia xiaVar = this.b0;
        if (xiaVar != null) {
            xiaVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        uka ukaVar;
        uka[] ukaVarArr = this.n0;
        if (ukaVarArr != null && (ukaVar = ukaVarArr[0]) != null && (!this.n1 || !j0(ukaVar.F))) {
            boolean j0 = j0(ukaVarArr[0].F);
            int i = this.p1[j0 ? 1 : 0];
            if (i != R(j0 ? 1 : 0, i, false)) {
                return true;
            }
        }
        return false;
    }

    public final yla t1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.m2;
        yla ylaVar = (yla) hashMap.get(valueOf);
        if (ylaVar == null) {
            yla ylaVar2 = new yla(this, getContext(), i);
            hashMap.put(Integer.valueOf(i), ylaVar2);
            this.n2.put(Integer.valueOf(ylaVar2.a), Integer.valueOf(i));
            return ylaVar2;
        }
        return ylaVar;
    }

    public final boolean u0() {
        if (!p() || ((getClosestTab() != 8 && getClosestTab() != 13 && !t0(getClosestTab())) || !this.F1)) {
            xia xiaVar = this.b0;
            if (xiaVar == null || !xiaVar.g()) {
                aja ajaVar = this.c0;
                if ((ajaVar == null || !ajaVar.f) && !this.r1 && !this.j1) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final yla u1(int i) {
        Integer num = (Integer) this.n2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (yla) this.m2.get(num);
    }

    @Override
    public final void updateColors() {
        uka[] ukaVarArr;
        try {
            this.J1.a(c0(brb.d6));
            ge0 ge0Var = this.G0;
            if (ge0Var != null) {
                ge0Var.a(c0(brb.y8));
            }
            NumberTextView numberTextView = this.D0;
            if (numberTextView != null) {
                numberTextView.setTextColor(c0(brb.y8));
            }
            B1();
            invalidate();
            for (uka ukaVar : this.n0) {
                if (ukaVar != null && ukaVar.M) {
                    ukaVar.invalidate();
                }
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final void v0(int i, int i2, int i3, boolean z) {
        ola[] olaVarArr = this.w1;
        olaVarArr[i].a.clear();
        olaVarArr[i].b[0].clear();
        olaVarArr[i].b[1].clear();
        ola olaVar = olaVarArr[i];
        olaVar.j[0] = i2;
        olaVar.i[0] = false;
        olaVar.l = false;
        olaVar.m = i3;
        olaVar.n = (olaVar.e() - i3) - 1;
        ola olaVar2 = olaVarArr[i];
        if (olaVar2.n < 0) {
            olaVar2.n = 0;
        }
        olaVar2.k = i2;
        olaVar2.o = true;
        olaVar2.g = false;
        olaVar2.p++;
        uka P = P(i);
        if (P != null && P.h.getAdapter() != null) {
            P.h.getAdapter().f();
        }
        if (z) {
            int i4 = 0;
            while (true) {
                uka[] ukaVarArr = this.n0;
                if (i4 < ukaVarArr.length) {
                    uka ukaVar = ukaVarArr[i4];
                    if (ukaVar.F == i) {
                        ukaVar.x.g1(Math.min(olaVarArr[i].e() - 1, olaVarArr[i].m), 0);
                    }
                    i4++;
                } else {
                    return;
                }
            }
        }
    }

    public final wla v1(int i) {
        yla u1;
        if (i == 8) {
            return this.f0;
        }
        if (i == 9) {
            return this.h0;
        }
        if (t0(i) && (u1 = u1(i)) != null) {
            return u1.c;
        }
        return null;
    }

    public final void w(Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        uka[] ukaVarArr;
        u99 u99Var;
        wia wiaVar;
        hka hkaVar;
        xia xiaVar;
        View[] viewPages;
        for (uka ukaVar : this.n0) {
            if (ukaVar != null && ukaVar.getVisibility() == 0) {
                if (ukaVar.P != null) {
                    RectF rectF2 = this.j2;
                    if (amc.c(ukaVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        ukaVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (ukaVar.F == 14 && (xiaVar = this.b0) != null && xiaVar.getParent() == ukaVar) {
                    for (View view : xiaVar.h.getViewPages()) {
                        if ((view instanceof qw8) && view.getVisibility() == 0) {
                            wa waVar = ((qw8) view).f;
                            ul0.a(waVar, canvas, rectF, waVar, viewGroup);
                        }
                    }
                } else {
                    if (ukaVar.F == 12 && (hkaVar = this.W) != null && hkaVar.getParent() == ukaVar) {
                        u99Var = hkaVar.a.A0;
                    } else if (ukaVar.F == 13 && (wiaVar = this.a0) != null && wiaVar.getParent() == ukaVar) {
                        u99Var = wiaVar.getCurrentListView();
                    } else {
                        u99Var = ukaVar.h;
                    }
                    if (u99Var != null && u99Var.getVisibility() == 0) {
                        ul0.a(u99Var, canvas, rectF, u99Var, viewGroup);
                    }
                }
            }
        }
    }

    public final void w0(String str) {
        getStoriesController().q(this.m1, str, new tia(this, (byte) 0));
    }

    public final wla w1(int i) {
        yla u1;
        if (i == 8) {
            return this.g0;
        }
        if (i == 9) {
            return this.i0;
        }
        if (!t0(i) || (u1 = u1(i)) == null) {
            return null;
        }
        return u1.d;
    }

    public final void x() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zla.x():void");
    }

    public final void x0(TL_stories.StoryItem storyItem, t8b t8bVar) {
        getStoriesController().b(t8bVar.a, this.m1, storyItem);
        hm.d3(new naa(this, t8bVar, (byte) 6), 100L);
    }

    public final int x1(aa9 aa9Var) {
        if (aa9Var == this.f0) {
            return 8;
        }
        if (aa9Var == this.h0) {
            return 9;
        }
        for (yla ylaVar : this.m2.values()) {
            if (ylaVar.c == aa9Var) {
                return ylaVar.a;
            }
        }
        return -1;
    }

    public final void y() {
        wja wjaVar = this.L0;
        if (!wjaVar.d(wjaVar.getCurrentTabId())) {
            int firstTabId = wjaVar.getFirstTabId();
            wjaVar.setInitialTabId(firstTabId);
            this.n0[0].F = firstTabId;
            z1(false);
        }
    }

    public final void y0(TL_stories.StoryItem storyItem, String str) {
        getStoriesController().q(this.m1, str, new xt9(this, storyItem, (byte) 7));
    }

    public final int y1(aa9 aa9Var) {
        if (aa9Var == this.g0) {
            return 8;
        }
        if (aa9Var == this.i0) {
            return 9;
        }
        for (yla ylaVar : this.m2.values()) {
            if (ylaVar.d == aa9Var) {
                return ylaVar.a;
            }
        }
        return -1;
    }

    public final void z(uka ukaVar, u99 u99Var, v66 v66Var) {
        int abs;
        int b;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        xa9 L;
        boolean z;
        s67 s67Var;
        eja ejaVar;
        s8b s8bVar;
        if (!this.r1 && this.N1 == null) {
            long currentTimeMillis = System.currentTimeMillis();
            if (u99Var.getFastScroll() == null || !u99Var.getFastScroll().n || currentTimeMillis - ukaVar.a >= 300) {
                ukaVar.a = currentTimeMillis;
                if ((!this.Y0 || !this.X0 || ukaVar.F == 11) && ukaVar.F != 7) {
                    int K0 = v66Var.K0();
                    if (K0 == -1) {
                        abs = 0;
                    } else {
                        abs = Math.abs(v66Var.M0() - K0) + 1;
                    }
                    if (u99Var.getAdapter() == null) {
                        b = 0;
                    } else {
                        b = u99Var.getAdapter().b();
                    }
                    int i6 = ukaVar.F;
                    int[] iArr = this.p1;
                    ola[] olaVarArr = this.w1;
                    if (i6 != 0 && i6 != 1 && i6 != 2 && i6 != 4) {
                        i = false;
                    } else {
                        b = olaVarArr[i6].d() + olaVarArr[i6].a.size();
                        ola olaVar = olaVarArr[i6];
                        i = false;
                        if (olaVar.h && olaVar.e.size() > 2 && ukaVar.F == 0 && olaVarArr[i6].a.size() != 0) {
                            if (i6 == 0) {
                                i2 = iArr[0];
                            } else {
                                i2 = 1;
                            }
                            float f = i2;
                            int measuredHeight = (int) ((u99Var.getMeasuredHeight() / (u99Var.getMeasuredWidth() / f)) * f * 1.5f);
                            if (measuredHeight < 100) {
                                measuredHeight = 100;
                            }
                            if (measuredHeight < ((zka) olaVarArr[i6].e.get(1)).b) {
                                measuredHeight = ((zka) olaVarArr[i6].e.get(1)).b;
                            }
                            if ((K0 > b && K0 - b > measuredHeight) || ((i3 = K0 + abs) < olaVarArr[i6].m && olaVarArr[0].m - i3 > measuredHeight)) {
                                p59 p59Var = new p59(this, i6, u99Var, (byte) 6);
                                this.N1 = p59Var;
                                hm.c3(p59Var);
                                return;
                            }
                        }
                    }
                    int i7 = ukaVar.F;
                    if (i7 != 7) {
                        boolean j0 = j0(i7);
                        int i8 = ukaVar.F;
                        if (j0) {
                            wla v1 = v1(i8);
                            if (v1 != null && (s8bVar = v1.s) != null && K0 + abs > s8bVar.i() - iArr[1]) {
                                v1.P();
                            }
                        } else if (i8 == 6) {
                            if (abs > 0) {
                                nka nkaVar = this.S;
                                boolean z2 = nkaVar.h;
                                ArrayList arrayList = nkaVar.d;
                                if (!z2 && !nkaVar.e && !arrayList.isEmpty() && K0 + abs >= b - 5) {
                                    nkaVar.E(((TLRPC.Chat) b10.g(1, arrayList)).id);
                                }
                            }
                        } else {
                            e eVar = this.y1;
                            if (i8 == 11) {
                                int i9 = i;
                                int i10 = -1;
                                while (true) {
                                    int childCount = ukaVar.h.getChildCount();
                                    ejaVar = ukaVar.h;
                                    if (i9 >= childCount) {
                                        break;
                                    }
                                    View childAt = ejaVar.getChildAt(i9);
                                    ukaVar.h.getClass();
                                    i10 = Math.max(RecyclerView.S(childAt), i10);
                                    i9++;
                                }
                                aa9 adapter = ejaVar.getAdapter();
                                lla llaVar = this.V;
                                int i11 = i10 + 1;
                                if (adapter == llaVar) {
                                    if (i11 >= llaVar.h.size() + llaVar.e.size() && !llaVar.s && !llaVar.r) {
                                        llaVar.r = true;
                                        llaVar.F();
                                        return;
                                    }
                                    return;
                                } else if (i11 >= eVar.getMessagesController().G1().i.size()) {
                                    eVar.getMessagesController().G1().g(i);
                                    return;
                                } else {
                                    return;
                                }
                            }
                            int i12 = 10;
                            if (i8 != 10 && i8 != 12 && i8 != 13 && i8 != 14) {
                                if (i8 == 0) {
                                    i12 = 3;
                                } else if (i8 != 5) {
                                    i12 = 6;
                                }
                                if (i8 == 15) {
                                    i4 = 8;
                                } else {
                                    i4 = i8;
                                }
                                if (abs + K0 > b - i12 || olaVarArr[i4].o) {
                                    ola olaVar2 = olaVarArr[i4];
                                    if (!olaVar2.g) {
                                        if (i8 == 0) {
                                            byte b2 = olaVarArr[0].q;
                                            if (b2 == 1) {
                                                i5 = 6;
                                            } else if (b2 == 2) {
                                                i5 = 7;
                                            } else {
                                                i5 = 0;
                                            }
                                        } else {
                                            int i13 = 2;
                                            if (i8 == 1) {
                                                i5 = 1;
                                            } else {
                                                if (i8 != 2) {
                                                    i13 = 4;
                                                    if (i8 != 4) {
                                                        if (i8 == 5) {
                                                            i5 = 5;
                                                        } else if (i8 == 15) {
                                                            i5 = 8;
                                                        } else {
                                                            i5 = 3;
                                                        }
                                                    }
                                                }
                                                i5 = i13;
                                            }
                                        }
                                        boolean[] zArr = olaVar2.i;
                                        if (!zArr[0]) {
                                            olaVar2.g = true;
                                            eVar.getMediaDataController().Q0(this.m1, 50, olaVarArr[i4].j[0], 0, i5, this.G, 1, eVar.getClassGuid(), olaVarArr[i4].p, null, null);
                                        } else if (this.f1 != 0 && !zArr[1]) {
                                            olaVar2.g = true;
                                            eVar.getMediaDataController().Q0(this.f1, 50, olaVarArr[i4].j[1], 0, i5, this.G, 1, eVar.getClassGuid(), olaVarArr[i4].p, null, null);
                                        }
                                    }
                                }
                                int i14 = olaVarArr[i4].m;
                                if (i4 == 0) {
                                    i14 = this.K.L(0);
                                }
                                if (K0 - i14 < i12 + 1) {
                                    ola olaVar3 = olaVarArr[i4];
                                    if (!olaVar3.g && !olaVar3.l && !olaVar3.o) {
                                        H0(ukaVar.F);
                                    }
                                }
                                uka ukaVar2 = this.n0[0];
                                if (ukaVar2.h == u99Var) {
                                    int i15 = ukaVar2.F;
                                    if ((i15 == 0 || i15 == 5) && K0 != -1 && (L = u99Var.L(K0)) != null) {
                                        int i16 = L.f;
                                        if (i16 == 0 || i16 == 12) {
                                            View view = L.a;
                                            boolean z3 = view instanceof ema;
                                            dm1 dm1Var = this.N0;
                                            if (z3) {
                                                ema emaVar = (ema) view;
                                                if (emaVar.e <= 0) {
                                                    s67Var = null;
                                                    z = false;
                                                } else {
                                                    z = false;
                                                    s67Var = emaVar.b[0];
                                                }
                                                if (s67Var != null) {
                                                    dm1Var.i0(s67Var.k.date, z, true);
                                                }
                                            } else if (view instanceof by2) {
                                                dm1Var.i0(((by2) view).getDate(), false, true);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void z0(HashSet hashSet, TL_stories.StoryItem storyItem, bw5 bw5Var, t8b t8bVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(t8bVar.a));
        long j = this.m1;
        if (contains) {
            getStoriesController().b(t8bVar.a, j, storyItem);
            a0 = nd6.a0(null, null, 2131744356, t8bVar.b);
        } else {
            z8b storiesController = getStoriesController();
            int i = t8bVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(storyItem);
            storiesController.e0(i, j, arrayList);
            a0 = nd6.a0(null, null, 2131744116, t8bVar.b);
        }
        d41.b0(this.y1).Q(2131623990, 36, hm.S2(a0)).j();
        bw5Var.u();
    }

    public final void z1(boolean z) {
        uka[] ukaVarArr;
        uka[] ukaVarArr2;
        r7 r7Var;
        pa9 pa9Var;
        boolean z2;
        boolean z3;
        boolean z4;
        pa9 pa9Var2;
        int i;
        int i2;
        int i3;
        boolean z5;
        boolean z6;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z7;
        pa9 pa9Var3;
        int i8;
        int i9;
        boolean z8;
        int i10;
        boolean z9;
        int i11;
        boolean z10;
        boolean z11;
        int i12;
        pa9 pa9Var4;
        xia xiaVar = this.b0;
        if (xiaVar != null) {
            xiaVar.i();
        }
        int i13 = 0;
        while (true) {
            ukaVarArr = this.n0;
            if (i13 >= ukaVarArr.length) {
                break;
            }
            ukaVarArr[i13].h.E0();
            i13++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ukaVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = hm.L(I0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        aa9 adapter = ukaVarArr[z ? 1 : 0].h.getAdapter();
        aa9 aa9Var = this.f0;
        hw5 hw5Var = this.e0;
        if (adapter == aa9Var) {
            hw5Var.h(null);
        }
        boolean z12 = this.Y0;
        eoa eoaVar = this.I;
        oka okaVar = this.G1;
        a aVar = this.H;
        String str = "";
        ila ilaVar = this.Q;
        r7 r7Var2 = this.q0;
        int i14 = 100;
        if (z12 && this.X0) {
            uka ukaVar = ukaVarArr[z ? 1 : 0];
            if (ukaVar.f == null) {
                ukaVar.f = new pa9();
            }
            uka ukaVar2 = ukaVarArr[z ? 1 : 0];
            pa9 pa9Var5 = ukaVar2.f;
            lla llaVar = this.V;
            ska skaVar = this.m0;
            wka wkaVar = this.k0;
            wka wkaVar2 = this.l0;
            wka wkaVar3 = this.j0;
            if (z) {
                int i15 = ukaVar2.F;
                if (i15 != 0) {
                    pa9Var4 = pa9Var5;
                    if (i15 != 2 && i15 != 5 && i15 != 6 && (i15 != 7 || okaVar.Y())) {
                        if (r7Var2 != null) {
                            str = r7Var2.getSearchField().getText().toString();
                        }
                        String str2 = str;
                        int i16 = ukaVarArr[z ? 1 : 0].F;
                        if (i16 == 1) {
                            if (wkaVar3 != null) {
                                wkaVar3.G(str2, false);
                                if (adapter != wkaVar3) {
                                    d1(adapter);
                                    ukaVarArr[z ? 1 : 0].h.setAdapter(wkaVar3);
                                }
                            }
                        } else if (i16 == 3) {
                            if (wkaVar2 != null) {
                                wkaVar2.G(str2, false);
                                if (adapter != wkaVar2) {
                                    d1(adapter);
                                    ukaVarArr[z ? 1 : 0].h.setAdapter(wkaVar2);
                                }
                            }
                        } else if (i16 == 4) {
                            if (wkaVar != null) {
                                wkaVar.G(str2, false);
                                if (adapter != wkaVar) {
                                    d1(adapter);
                                    ukaVarArr[z ? 1 : 0].h.setAdapter(wkaVar);
                                }
                            }
                        } else if (i16 == 7) {
                            if (skaVar != null) {
                                skaVar.F(str2, false);
                                if (adapter != skaVar) {
                                    d1(adapter);
                                    ukaVarArr[z ? 1 : 0].h.setAdapter(skaVar);
                                }
                            }
                        } else if (i16 == 11) {
                            if (llaVar != null) {
                                llaVar.E(this.Z0, str2);
                                if (adapter != llaVar) {
                                    d1(adapter);
                                    ukaVarArr[z ? 1 : 0].h.setAdapter(llaVar);
                                }
                            }
                        } else if (i16 == 15 && ilaVar != null && adapter != ilaVar) {
                            d1(adapter);
                            eja ejaVar = ukaVarArr[z ? 1 : 0].h;
                            ilaVar.r = ejaVar;
                            ejaVar.setAdapter(ilaVar);
                        }
                    }
                }
                this.Y0 = false;
                tja tjaVar = this.M0;
                if (tjaVar != null) {
                    tjaVar.g(false);
                }
                this.X0 = false;
                z1(true);
                return;
            }
            pa9Var4 = pa9Var5;
            if (ukaVar2.h != null) {
                int i17 = ukaVar2.F;
                if (i17 == 1) {
                    if (adapter != wkaVar3) {
                        d1(adapter);
                        ukaVarArr[z ? 1 : 0].h.setAdapter(wkaVar3);
                    }
                    wkaVar3.f();
                } else if (i17 == 3) {
                    if (adapter != wkaVar2) {
                        d1(adapter);
                        ukaVarArr[z ? 1 : 0].h.setAdapter(wkaVar2);
                    }
                    wkaVar2.f();
                } else if (i17 == 4) {
                    if (adapter != wkaVar) {
                        d1(adapter);
                        ukaVarArr[z ? 1 : 0].h.setAdapter(wkaVar);
                    }
                    wkaVar.f();
                } else if (i17 == 7) {
                    if (adapter != skaVar) {
                        d1(adapter);
                        ukaVarArr[z ? 1 : 0].h.setAdapter(skaVar);
                    }
                    skaVar.f();
                } else if (i17 == 11) {
                    if (adapter != llaVar) {
                        d1(adapter);
                        ukaVarArr[z ? 1 : 0].h.setAdapter(llaVar);
                    }
                    llaVar.f();
                }
            }
            ukaVarArr2 = ukaVarArr;
            r7Var = r7Var2;
            pa9Var3 = pa9Var4;
            i = 4;
            z4 = false;
            z7 = false;
            i5 = 8;
        } else {
            uka ukaVar3 = ukaVarArr[z ? 1 : 0];
            if (ukaVar3.e == null) {
                ukaVar3.e = new pa9();
            }
            uka ukaVar4 = ukaVarArr[z ? 1 : 0];
            pa9 pa9Var6 = ukaVar4.e;
            ukaVar4.h.setPinnedHeaderShadowDrawable(null);
            int i18 = ukaVarArr[z ? 1 : 0].F;
            if (i18 == 8 || t0(i18)) {
                layoutParams.topMargin = hm.L(I0());
            }
            eja ejaVar2 = ukaVarArr[z ? 1 : 0].h;
            int paddingLeft = ejaVar2.getPaddingLeft();
            uka ukaVar5 = ukaVarArr[z ? 1 : 0];
            ukaVarArr2 = ukaVarArr;
            eja ejaVar3 = ukaVar5.h;
            int T = T(ukaVar5.F);
            ejaVar3.h3 = T;
            int paddingRight = ukaVarArr2[z ? 1 : 0].h.getPaddingRight();
            eja ejaVar4 = ukaVarArr2[z ? 1 : 0].h;
            int S = S(s0());
            ejaVar4.i3 = S;
            ejaVar2.setPadding(paddingLeft, T, paddingRight, S);
            int i19 = ukaVarArr2[z ? 1 : 0].F;
            int[] iArr = this.p1;
            aa9 aa9Var2 = this.N;
            nka nkaVar = this.S;
            kla klaVar = this.U;
            View view = this.a0;
            hka hkaVar = this.W;
            r7Var = r7Var2;
            ola[] olaVarArr = this.w1;
            if (i19 == 0) {
                aa9 aa9Var3 = this.K;
                if (adapter != aa9Var3) {
                    d1(adapter);
                    ukaVarArr2[z ? 1 : 0].h.setAdapter(aa9Var3);
                }
                int i20 = -hm.L(1.0f);
                layoutParams.rightMargin = i20;
                layoutParams.leftMargin = i20;
                ola olaVar = olaVarArr[0];
                if (olaVar.h && !olaVar.e.isEmpty()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                i14 = iArr[0];
                ukaVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.B0);
                pa9Var = olaVarArr[0].x;
                z4 = z10;
                z2 = false;
            } else {
                if (i19 == 1) {
                    ola olaVar2 = olaVarArr[1];
                    if (olaVar2.h && !olaVar2.e.isEmpty()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (adapter != aa9Var2) {
                        d1(adapter);
                        ukaVarArr2[z ? 1 : 0].h.setAdapter(aa9Var2);
                    }
                } else if (i19 == 2) {
                    ola olaVar3 = olaVarArr[2];
                    if (olaVar3.h && !olaVar3.e.isEmpty()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    aa9 aa9Var4 = this.O;
                    if (adapter != aa9Var4) {
                        d1(adapter);
                        ukaVarArr2[z ? 1 : 0].h.setAdapter(aa9Var4);
                    }
                } else {
                    if (i19 == 3) {
                        aa9 aa9Var5 = this.M;
                        if (adapter != aa9Var5) {
                            d1(adapter);
                            ukaVarArr2[z ? 1 : 0].h.setAdapter(aa9Var5);
                        }
                    } else if (i19 == 4) {
                        ola olaVar4 = olaVarArr[4];
                        if (olaVar4.h && !olaVar4.e.isEmpty()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        aa9 aa9Var6 = this.P;
                        if (adapter != aa9Var6) {
                            d1(adapter);
                            ukaVarArr2[z ? 1 : 0].h.setAdapter(aa9Var6);
                        }
                    } else {
                        if (i19 == 5) {
                            aa9 aa9Var7 = this.R;
                            if (adapter != aa9Var7) {
                                d1(adapter);
                                ukaVarArr2[z ? 1 : 0].h.setAdapter(aa9Var7);
                            }
                        } else if (i19 == 15) {
                            if (adapter != ilaVar) {
                                d1(adapter);
                                eja ejaVar5 = ukaVarArr2[z ? 1 : 0].h;
                                ilaVar.r = ejaVar5;
                                ejaVar5.setAdapter(ilaVar);
                            }
                        } else if (i19 == 6) {
                            if (adapter != nkaVar) {
                                d1(adapter);
                                ukaVarArr2[z ? 1 : 0].h.setAdapter(nkaVar);
                            }
                        } else if (i19 == 7) {
                            aa9 aa9Var8 = this.d0;
                            if (adapter != aa9Var8) {
                                d1(adapter);
                                ukaVarArr2[z ? 1 : 0].h.setAdapter(aa9Var8);
                            }
                        } else if (j0(i19)) {
                            aa9 v1 = v1(ukaVarArr2[z ? 1 : 0].F);
                            if (adapter != v1) {
                                d1(adapter);
                                ukaVarArr2[z ? 1 : 0].h.setAdapter(v1);
                                ukaVarArr2[z ? 1 : 0].h.getClass();
                            }
                            uka ukaVar6 = ukaVarArr2[z ? 1 : 0];
                            if (ukaVar6.F != 9) {
                                hw5Var.h(ukaVar6.h);
                            }
                            i14 = iArr[1];
                        } else {
                            int i21 = ukaVarArr2[z ? 1 : 0].F;
                            if (i21 == 10) {
                                aa9 aa9Var9 = this.T;
                                if (adapter != aa9Var9) {
                                    d1(adapter);
                                    ukaVarArr2[z ? 1 : 0].h.setAdapter(aa9Var9);
                                }
                            } else if (i21 == 11) {
                                if (adapter != klaVar) {
                                    d1(adapter);
                                    ukaVarArr2[z ? 1 : 0].h.setAdapter(klaVar);
                                    hw5 hw5Var2 = klaVar.w;
                                    eja ejaVar6 = ukaVarArr2[z ? 1 : 0].h;
                                    klaVar.s = ejaVar6;
                                    hw5Var2.h(ejaVar6);
                                }
                                pa9Var = klaVar.r;
                                z2 = true;
                                z4 = false;
                            } else if (i21 == 12) {
                                if (adapter != null) {
                                    d1(adapter);
                                    ukaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (hkaVar.getParent() != ukaVarArr2[z ? 1 : 0]) {
                                    hm.B2(hkaVar);
                                    ukaVarArr2[z ? 1 : 0].addView(hkaVar, dve.d(-1, -1.0f, 119, 0.0f, 56.0f, 0.0f, 0.0f));
                                    k1(hm.L(56.0f) + this.d2, hkaVar);
                                }
                            } else if (i21 == 13) {
                                if (adapter != null) {
                                    d1(adapter);
                                    ukaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != ukaVarArr2[z ? 1 : 0]) {
                                    hm.B2(view);
                                    ukaVarArr2[z ? 1 : 0].addView(view);
                                    k1(this.d2, view);
                                }
                            } else if (i21 == 14) {
                                if (adapter != null) {
                                    d1(adapter);
                                    ukaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (xiaVar != null && xiaVar.getParent() != ukaVarArr2[z ? 1 : 0]) {
                                    hm.B2(xiaVar);
                                    ukaVarArr2[z ? 1 : 0].addView(xiaVar);
                                    ukaVarArr2[z ? 1 : 0].w.setVisibility(4);
                                }
                            }
                        }
                        pa9Var = pa9Var6;
                        z2 = false;
                        z4 = false;
                    }
                    pa9Var = pa9Var6;
                    z2 = true;
                    z4 = false;
                }
                z4 = z3;
                pa9Var = pa9Var6;
                z2 = true;
            }
            I1(ukaVarArr2[z ? 1 : 0]);
            if (z2) {
                ukaVarArr2[z ? 1 : 0].h.setSections(false);
                pa9Var2 = pa9Var;
            } else {
                eja ejaVar7 = ukaVarArr2[z ? 1 : 0].h;
                ejaVar7.getClass();
                pa9Var2 = pa9Var;
                asb.l(ejaVar7, 20, brb.i6, ejaVar7.o2);
                ejaVar7.U2 = false;
                ejaVar7.I2 = null;
                ejaVar7.J2 = null;
                ejaVar7.M2 = 0.0f;
                ejaVar7.N2 = null;
                ejaVar7.O2 = null;
                ejaVar7.K2 = null;
                g99 g99Var = ejaVar7.H2;
                if (g99Var != null) {
                    ejaVar7.s0(g99Var);
                    ejaVar7.H2 = null;
                }
                zk0 zk0Var = ejaVar7.S2;
                if (zk0Var != null) {
                    ejaVar7.s0(zk0Var);
                    ejaVar7.S2 = null;
                }
            }
            H1(ukaVarArr2[z ? 1 : 0]);
            uka ukaVar7 = ukaVarArr2[z ? 1 : 0];
            int i22 = ukaVar7.F;
            eja ejaVar8 = ukaVar7.h;
            if (i22 == 11) {
                ejaVar8.setItemAnimator(ukaVar7.d);
            } else {
                ejaVar8.setItemAnimator(null);
                if (klaVar != null && ukaVarArr2[z ? 1 : 0].h == klaVar.s) {
                    hw5 hw5Var3 = klaVar.w;
                    klaVar.s = null;
                    hw5Var3.h(null);
                }
            }
            if (hkaVar != null && ukaVarArr2[z ? 1 : 0].F != 12 && hkaVar.getParent() == ukaVarArr2[z ? 1 : 0]) {
                hkaVar.a.onRemoveFromParent();
                ukaVarArr2[z ? 1 : 0].removeView(hkaVar);
            }
            if (view != null && ukaVarArr2[z ? 1 : 0].F != 13) {
                ViewParent parent = view.getParent();
                uka ukaVar8 = ukaVarArr2[z ? 1 : 0];
                if (parent == ukaVar8) {
                    ukaVar8.removeView(view);
                }
            }
            if (xiaVar != null && ukaVarArr2[z ? 1 : 0].F != 14) {
                ViewParent parent2 = xiaVar.getParent();
                uka ukaVar9 = ukaVarArr2[z ? 1 : 0];
                if (parent2 == ukaVar9) {
                    ukaVar9.removeView(xiaVar);
                }
            }
            int i23 = ukaVarArr2[z ? 1 : 0].F;
            if (i23 != 0 && i23 != 11 && !j0(i23) && (i8 = ukaVarArr2[z ? 1 : 0].F) != 2 && i8 != 5 && i8 != 6 && ((i8 != 7 || okaVar.Y()) && (i9 = ukaVarArr2[z ? 1 : 0].F) != 10 && i9 != 13 && i9 != 14)) {
                if (z) {
                    if (r7Var != null && r7Var.getVisibility() == 4) {
                        if (eoaVar != null) {
                            z9 = eoaVar.L;
                        } else {
                            z9 = aVar.o0;
                        }
                        if (!z9) {
                            if (q()) {
                                this.A0 = (byte) 1;
                                setSearchItemVisibility(0);
                            } else {
                                if (s0()) {
                                    i11 = 8;
                                } else {
                                    i11 = 4;
                                }
                                setSearchItemVisibility(i11);
                            }
                            float f = z ? 1.0f : 0.0f;
                            this.r0 = V(f);
                            K1(1.0f - f);
                            i = 4;
                            z8 = false;
                            G1(z8);
                        }
                    }
                    z8 = false;
                    this.A0 = (byte) 0;
                    this.r0 = 1.0f;
                    i = 4;
                    G1(z8);
                } else {
                    z8 = false;
                    if (r7Var != null) {
                        i = 4;
                        if (r7Var.getVisibility() == 4) {
                            if (q()) {
                                this.A0 = (byte) 0;
                                this.r0 = 1.0f;
                                setSearchItemVisibility(0);
                            } else {
                                if (s0()) {
                                    i10 = 8;
                                } else {
                                    i10 = 4;
                                }
                                setSearchItemVisibility(i10);
                                this.r0 = 0.0f;
                            }
                        }
                        G1(z8);
                    }
                    i = 4;
                    G1(z8);
                }
            } else {
                i = 4;
                if (z) {
                    this.A0 = (byte) 2;
                } else {
                    this.A0 = (byte) 0;
                    if (r7Var != null) {
                        if (!s0() && !this.Y0) {
                            i2 = 4;
                        } else {
                            i2 = 8;
                        }
                        setSearchItemVisibility(i2);
                    }
                }
            }
            int i24 = ukaVarArr2[z ? 1 : 0].F;
            if (i24 == 6) {
                if (!nkaVar.e && !nkaVar.h && nkaVar.d.isEmpty()) {
                    nkaVar.E(0L);
                }
            } else if (i24 != 7) {
                if (j0(i24)) {
                    wla v12 = v1(ukaVarArr2[z ? 1 : 0].F);
                    if (v12 != null) {
                        s8b s8bVar = v12.s;
                        v12.P();
                        qja qjaVar = ukaVarArr2[z ? 1 : 0].w;
                        if (s8bVar != null && (s8bVar.k() || (d0() && s8bVar.g() > 0))) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        qjaVar.e(z5, z);
                        if (s8bVar != null && s8bVar.g() > 0 && !q0()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        z4 = z6;
                    }
                } else {
                    int i25 = ukaVarArr2[z ? 1 : 0].F;
                    if (i25 != 10 && i25 != 11 && i25 != 12 && i25 != 13 && i25 != 14) {
                        if (i25 == 15) {
                            i25 = 8;
                        }
                        ola olaVar5 = olaVarArr[i25];
                        if (!olaVar5.g && !olaVar5.i[0] && olaVar5.a.isEmpty()) {
                            olaVarArr[i25].g = true;
                            aa9Var2.f();
                            if (i25 == 0) {
                                byte b = olaVarArr[0].q;
                                if (b == 1) {
                                    i3 = 6;
                                } else if (b == 2) {
                                    i3 = 7;
                                }
                                e eVar = this.y1;
                                eVar.getMediaDataController().Q0(this.m1, 50, 0, 0, i3, this.G, 1, eVar.getClassGuid(), olaVarArr[i3].p, null, null);
                            }
                            i3 = i25;
                            e eVar2 = this.y1;
                            eVar2.getMediaDataController().Q0(this.m1, 50, 0, 0, i3, this.G, 1, eVar2.getClassGuid(), olaVarArr[i3].p, null, null);
                        }
                    }
                }
            }
            int i26 = ukaVarArr2[z ? 1 : 0].F;
            if (i26 != 8 && !t0(i26)) {
                uka ukaVar10 = ukaVarArr2[z ? 1 : 0];
                if (ukaVar10.F == 9) {
                    if (r0()) {
                        ukaVarArr2[z ? 1 : 0].w.b.setVisibility(8);
                        ukaVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                    } else {
                        ukaVarArr2[z ? 1 : 0].w.b.setVisibility(0);
                        ukaVarArr2[z ? 1 : 0].w.setStickerType(11);
                        ukaVarArr2[z ? 1 : 0].w.f.setVisibility(0);
                        ukaVarArr2[z ? 1 : 0].w.f.h(f(), false);
                    }
                    ukaVarArr2[z ? 1 : 0].w.d.setText(nd6.M0(2131747945, null));
                    n86 n86Var = ukaVarArr2[z ? 1 : 0].w.e;
                    if (s0()) {
                        str = nd6.M0(2131747946, null);
                    }
                    n86Var.setText(str);
                    ukaVarArr2[z ? 1 : 0].w.f.setOnClickListener(new zha(this, (byte) 3));
                    i5 = 8;
                } else {
                    ukaVar10.w.b.setVisibility(0);
                    ukaVarArr2[z ? 1 : 0].w.setStickerType(1);
                    ukaVarArr2[z ? 1 : 0].w.d.setText(nd6.M0(2131747866, null));
                    ukaVarArr2[z ? 1 : 0].w.e.setText(nd6.M0(2131745503, null));
                    i5 = 8;
                    ukaVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                }
            } else {
                uka ukaVar11 = ukaVarArr2[z ? 1 : 0];
                qja qjaVar2 = ukaVar11.w;
                boolean t0 = t0(ukaVar11.F);
                int s1 = s1(ukaVarArr2[z ? 1 : 0].F);
                df0 df0Var = qjaVar2.b;
                c61 c61Var = qjaVar2.f;
                if (!t0 && !r0() && !l0()) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
                df0Var.setVisibility(i4);
                if (t0) {
                    c61Var.setVisibility(0);
                    c61Var.h(nd6.M0(2131744430, null), false);
                    i5 = 8;
                } else if (r0()) {
                    i5 = 8;
                    c61Var.setVisibility(8);
                } else {
                    i5 = 8;
                    qjaVar2.setStickerType(11);
                    if (!q0()) {
                        i6 = 0;
                    } else {
                        i6 = 8;
                    }
                    c61Var.setVisibility(i6);
                    c61Var.h(f(), false);
                }
                osa osaVar = qjaVar2.d;
                if (t0) {
                    osaVar.setText(nd6.M0(2131744408, null));
                    qjaVar2.e.setText(nd6.M0(2131744409, null));
                } else {
                    if (!q0()) {
                        if (s0()) {
                            i7 = 2131747875;
                        } else {
                            i7 = 2131747846;
                        }
                    } else {
                        i7 = 2131747903;
                    }
                    osaVar.setText(nd6.M0(i7, null));
                    n86 n86Var2 = qjaVar2.e;
                    if (s0()) {
                        str = nd6.M0(2131747847, null);
                    }
                    n86Var2.setText(str);
                }
                c61Var.setOnClickListener(new zv8(this, t0, s1, (byte) 1));
            }
            z7 = false;
            ukaVarArr2[z ? 1 : 0].h.setVisibility(0);
            pa9Var3 = pa9Var2;
        }
        int i27 = i14;
        uka ukaVar12 = ukaVarArr2[z ? 1 : 0];
        ukaVar12.b = z4;
        D1(ukaVar12, z7);
        ukaVarArr2[z ? 1 : 0].x.x1(i27);
        ukaVarArr2[z ? 1 : 0].h.c0();
        if (pa9Var3 != null) {
            ukaVarArr2[z ? 1 : 0].h.setRecycledViewPool(pa9Var3);
            ukaVarArr2[z ? 1 : 0].n.setRecycledViewPool(pa9Var3);
        }
        if (this.A0 == 2) {
            if (eoaVar != null) {
                z11 = eoaVar.L;
            } else {
                z11 = aVar.o0;
            }
            if (z11) {
                this.C0 = true;
                if (eoaVar != null) {
                    eoaVar.p(true);
                } else {
                    aVar.p(true);
                }
                this.A0 = (byte) 0;
                this.r0 = 0.0f;
                if (r7Var != null) {
                    if (s0()) {
                        i12 = i5;
                    } else {
                        i12 = i;
                    }
                    setSearchItemVisibility(i12);
                }
                G1(false);
            }
        }
    }

    public void K0() {
    }

    public void Q0() {
    }

    @Override
    public final void r() {
    }

    public void J0(SparseArray sparseArray) {
    }

    public void R0(boolean z) {
    }

    public int c1(int i) {
        return i;
    }

    @Override
    public final void o(xg3 xg3Var) {
    }

    @Override
    public final void u(xg3 xg3Var) {
    }

    @Override
    public final void v(xg3 xg3Var) {
    }
}

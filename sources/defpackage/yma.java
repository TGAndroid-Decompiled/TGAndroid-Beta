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
public abstract class yma extends FrameLayout implements qrb, hq7, wf3, la9 {
    public static final int[] t2 = {0, 1, 2, 4};
    public static final kg3 u2 = new kg3((byte) 3);
    public static final int v2 = hl.M(7.0f);
    public static final int w2 = hl.M(7.0f) + hl.M(14.0f);
    public byte A0;
    public boolean A1;
    public final Drawable B0;
    public boolean B1;
    public boolean C0;
    public int C1;
    public final NumberTextView D0;
    public int D1;
    public final ul4 E;
    public final LinearLayout E0;
    public VelocityTracker E1;
    public final boolean F;
    public final ImageView F0;
    public boolean F1;
    public final long G;
    public final gd0 G0;
    public final nla G1;
    public final a H;
    public final ArrayList H0;
    public ni5 H1;
    public final cpa I;
    public final ArrayList I0;
    public final trb I1;
    public final kpa J;
    public final ArrayList J0;
    public final g15 J1;
    public final fla K;
    public final ArrayList K0;
    public final nca K1;
    public final sma L;
    public final vka L0;
    public boolean L1;
    public final mma M;
    public final ska M0;
    public final pn M1;
    public final lma N;
    public final fl1 N0;
    public o69 N1;
    public final lma O;
    public AnimatorSet O0;
    public int O1;
    public final lma P;
    public final yia P0;
    public boolean P1;
    public final hma Q;
    public final ArrayList Q0;
    public int Q1;
    public final ola R;
    public float R0;
    public AnimatorSet R1;
    public final mla S;
    public final jk3 S0;
    public final SparseArray S1;
    public final kla T;
    public final FrameLayout T0;
    public long T1;
    public final jma U;
    public final rka U0;
    public boolean U1;
    public final kma V;
    public final int V0;
    public int V1;
    public final gla W;
    public final Paint W0;
    public final cla W1;
    public boolean X0;
    public s9b X1;
    public boolean Y0;
    public float Y1;
    public k89 Z0;
    public boolean Z1;
    public boolean a;
    public final vja a0;
    public final int[] a1;
    public SpannableStringBuilder a2;
    public boolean b;
    public final wja b0;
    public int b1;
    public int b2;
    public boolean c;
    public final zja c0;
    public final SparseArray[] c1;
    public boolean c2;
    public boolean d;
    public final lla d0;
    public int d1;
    public int d2;
    public int e;
    public final pw5 e0;
    public boolean e1;
    public int e2;
    public int f;
    public final ila f0;
    public long f1;
    public int f2;
    public final vma g0;
    public TLRPC.ChatFull g1;
    public int g2;
    public float h;
    public final uja h0;
    public TLRPC.UserFull h1;
    public n05 h2;
    public final vma i0;
    public AnimatorSet i1;
    public float i2;
    public final vla j0;
    public boolean j1;
    public final RectF j2;
    public final vla k0;
    public boolean k1;
    public Runnable k2;
    public final vla l0;
    public boolean l1;
    public int l2;
    public final rla m0;
    public final long m1;
    public final HashMap m2;
    public float n;
    public final tla[] n0;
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
    public final fka u1;
    public final s59 v0;
    public float v1;
    public int w;
    public final r7 w0;
    public final nma[] w1;
    public int x;
    public final r7 x0;
    public final qma x1;
    public final Rect y;
    public final r7 y0;
    public final e y1;
    public final r7 z0;
    public int z1;

    public yma(Context context, long j, qma qmaVar, int i, ArrayList arrayList, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i2, int i3, e eVar, nla nlaVar, int i4, trb trbVar, ll0 ll0Var) {
        super(context);
        TLRPC.ProfileTab profileTab;
        float f;
        float f2;
        ll0 ll0Var2;
        int i5;
        boolean z;
        ?? r14;
        yma ymaVar;
        boolean z2;
        tla tlaVar;
        bka bkaVar;
        ba9 ba9Var;
        r7 a;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        TL_bots.BotInfo botInfo;
        yma ymaVar2 = this;
        TLRPC.ChatFull chatFull2 = chatFull;
        trb trbVar2 = trbVar;
        ymaVar2.y = new Rect();
        ymaVar2.n0 = new tla[2];
        ymaVar2.H0 = new ArrayList(10);
        ymaVar2.I0 = new ArrayList(10);
        ymaVar2.J0 = new ArrayList(10);
        ymaVar2.K0 = new ArrayList(10);
        ymaVar2.P0 = new yia(ymaVar2, (byte) 14);
        ymaVar2.Q0 = new ArrayList();
        ymaVar2.W0 = new Paint();
        ymaVar2.c1 = new SparseArray[]{new SparseArray(), new SparseArray()};
        ymaVar2.n1 = false;
        ymaVar2.o1 = false;
        ymaVar2.p1 = new int[]{3, 3};
        ymaVar2.u1 = new fka(ymaVar2);
        ymaVar2.v1 = -5.0f;
        ymaVar2.w1 = new nma[9];
        ymaVar2.M1 = new pn((int[]) null);
        ymaVar2.S1 = new SparseArray();
        ymaVar2.V1 = -1;
        ymaVar2.W1 = new cla(ymaVar2);
        ymaVar2.Y1 = 0.0f;
        ymaVar2.g2 = Integer.MAX_VALUE;
        ymaVar2.j2 = new RectF();
        ymaVar2.l2 = -1;
        ymaVar2.m2 = new HashMap();
        ymaVar2.n2 = new HashMap();
        ymaVar2.q2 = true;
        g15 g15Var = new g15();
        ymaVar2.J1 = g15Var;
        g15Var.a(ymaVar2.c0(xrb.d6));
        ll0 ll0Var3 = ll0Var == null ? new ll0(g15Var, g15Var, g15Var) : ll0Var;
        ymaVar2.F = i4;
        ymaVar2.I1 = trbVar2;
        ul4 ul4Var = new ul4(context, null);
        ymaVar2.E = ul4Var;
        ul4Var.setIsSingleCell(true);
        TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(j));
        ymaVar2.x1 = qmaVar;
        ymaVar2.G1 = nlaVar;
        int[] iArr = qmaVar.c;
        long j2 = qmaVar.s;
        ymaVar2.G = j2;
        int i11 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        int[] iArr2 = {iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5], i11 == 0 ? i : 0, iArr[7], iArr[8]};
        ymaVar2.a1 = iArr2;
        if (userFull != null) {
            profileTab = userFull.main_tab;
        } else {
            profileTab = chatFull2 != null ? chatFull2.main_tab : null;
        }
        if (i2 != 14 && i2 != 10 && i2 != 11 && i2 != 6) {
            if (X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
                ymaVar2.b1 = 13;
            } else if (userFull != null && (botInfo = userFull.bot_info) != null && botInfo.has_preview_medias) {
                ymaVar2.b1 = 8;
            } else if ((profileTab instanceof TLRPC.TL_profileTabPosts) && ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || ymaVar2.s0()))) {
                ymaVar2.b1 = 8;
            } else if ((profileTab instanceof TLRPC.TL_profileTabGifts) && ((userFull != null && userFull.stargifts_count > 0) || (chatFull2 != null && chatFull2.stargifts_count > 0))) {
                ymaVar2.b1 = 14;
            } else {
                if (profileTab instanceof TLRPC.TL_profileTabFiles) {
                    int i12 = iArr2[1];
                    i6 = -1;
                    if (i12 == -1 || i12 > 0) {
                        ymaVar2.b1 = 1;
                    }
                } else {
                    i6 = -1;
                }
                if ((profileTab instanceof TLRPC.TL_profileTabGifs) && ((i10 = iArr2[5]) == i6 || i10 > 0)) {
                    ymaVar2.b1 = 5;
                } else if ((profileTab instanceof TLRPC.TL_profileTabLinks) && ((i9 = iArr2[3]) == i6 || i9 > 0)) {
                    ymaVar2.b1 = 3;
                } else if ((profileTab instanceof TLRPC.TL_profileTabMusic) && ((i8 = iArr2[4]) == i6 || i8 > 0)) {
                    ymaVar2.b1 = 4;
                } else if ((profileTab instanceof TLRPC.TL_profileTabVoice) && ((i7 = iArr2[2]) == i6 || i7 > 0)) {
                    ymaVar2.b1 = 2;
                } else if ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || ymaVar2.s0())) {
                    ymaVar2.b1 = ymaVar2.getInitialTab();
                } else if ((userFull == null || userFull.stargifts_count <= 0) && (chatFull2 == null || chatFull2.stargifts_count <= 0)) {
                    int i13 = -1;
                    if (i2 != -1 && i11 == 0) {
                        ymaVar2.b1 = i2;
                    } else {
                        int i14 = 0;
                        while (true) {
                            int[] iArr3 = ymaVar2.a1;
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
                        ymaVar2.b1 = i14;
                    }
                } else {
                    ymaVar2.b1 = 14;
                }
            }
        } else {
            ymaVar2.b1 = i2;
        }
        ymaVar2.T0(i2);
        ymaVar2.g1 = chatFull2;
        ymaVar2.h1 = userFull;
        if (chatFull2 != null) {
            ymaVar2.f1 = -chatFull2.migrated_from_chat_id;
        }
        long j3 = j;
        ymaVar2.m1 = j3;
        int i16 = 0;
        while (true) {
            nma[] nmaVarArr = ymaVar2.w1;
            if (i16 >= nmaVarArr.length) {
                break;
            }
            nmaVarArr[i16] = new nma();
            ymaVar2.w1[i16].j[0] = ig3.B(ymaVar2.m1) ? Integer.MIN_VALUE : Integer.MAX_VALUE;
            ymaVar2.w1[i16].j[1] = Integer.MAX_VALUE;
            ymaVar2.J(i16);
            if (ymaVar2.f1 != 0 && ymaVar2.g1 != null && ymaVar2.w1[i16].b[1].size() == 0) {
                nma nmaVar = ymaVar2.w1[i16];
                nmaVar.j[1] = ymaVar2.g1.migrated_from_max_id;
                nmaVar.i[1] = false;
            }
            i16++;
        }
        ymaVar2.y1 = eVar;
        ymaVar2.H = eVar.getActionBar();
        ymaVar2.I = eVar.getSimpleActionBar();
        ymaVar2.p1[0] = ymaVar2.Z0() <= 0 ? qia.p1 : ymaVar2.Z0();
        ymaVar2.p1[1] = ymaVar2.Z0() <= 0 ? qia.q1 : ymaVar2.Z0();
        lq7 notificationCenter = eVar.getNotificationCenter();
        notificationCenter.getClass();
        nca ncaVar = new nca(notificationCenter, ymaVar2);
        ncaVar.b(lq7.V);
        ncaVar.b(lq7.v);
        ncaVar.b(1);
        ncaVar.b(lq7.J);
        ncaVar.b(lq7.f2);
        ncaVar.b(lq7.g2);
        ncaVar.b(lq7.h2);
        ncaVar.b(lq7.A5);
        ncaVar.b(lq7.y5);
        ncaVar.b(lq7.g3);
        ncaVar.b(lq7.h3);
        ncaVar.b(lq7.r);
        ncaVar.b(lq7.H3);
        ncaVar.b(lq7.Y3);
        ncaVar.b(lq7.f1);
        ymaVar2.K1 = ncaVar;
        for (int i17 = 0; i17 < 10; i17++) {
            if (i2 == 4) {
                qka qkaVar = new qka(ymaVar2, context);
                qkaVar.U.c();
                ymaVar2.J0.add(qkaVar);
            }
        }
        ymaVar2.V0 = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        ymaVar2.Y0 = false;
        ymaVar2.Z0 = null;
        ska skaVar = ymaVar2.M0;
        if (skaVar != null) {
            skaVar.g(false);
        }
        ymaVar2.X0 = false;
        Drawable drawable = context.getResources().getDrawable(2131232554);
        ymaVar2.B0 = drawable;
        vsb.x(ymaVar2, drawable, xrb.b7, trbVar2, PorterDuff.Mode.MULTIPLY);
        vka vkaVar = ymaVar2.L0;
        int currentTabId = vkaVar != null ? vkaVar.getCurrentTabId() : i2;
        vka vkaVar2 = new vka(ymaVar2, context, ymaVar2.I1);
        int i18 = ymaVar2.b1;
        if (i18 != -1) {
            vkaVar2.setInitialTabId(i18);
            ymaVar2.b1 = -1;
        }
        vkaVar2.c0 = (short) 320;
        int i19 = xrb.wi;
        int i20 = xrb.vi;
        vkaVar2.M = i19;
        vkaVar2.N = i20;
        vkaVar2.updateColors();
        vkaVar2.setUseMinimalWidth(true);
        vkaVar2.setDelegate(new xka(ymaVar2));
        ymaVar2.L0 = vkaVar2;
        for (int i21 = 1; i21 >= 0; i21--) {
            ymaVar2.c1[i21].clear();
        }
        ymaVar2.d1 = 0;
        ymaVar2.Q0.clear();
        jma jmaVar = ymaVar2.U;
        if (jmaVar != null) {
            jmaVar.x.clear();
        }
        if (ymaVar2 instanceof tg5) {
            f = 10.0f;
        } else {
            cpa cpaVar = ymaVar2.I;
            if (cpaVar != null) {
                jpa u = cpaVar.u();
                a = u.a(0, 2131232505);
                if (ymaVar2.k0() || ymaVar2.q0()) {
                    f = 10.0f;
                } else {
                    kpa a2 = u.a(0, 2131231250);
                    ymaVar2.J = a2;
                    f = 10.0f;
                    a2.setContentDescription(xd6.M0(2131754834, null));
                    a2.Y(false, false);
                }
            } else {
                f = 10.0f;
                r6 t = ymaVar2.H.t();
                t.addOnLayoutChangeListener(new wka(ymaVar2));
                if (ymaVar2.m1 == ymaVar2.y1.getUserConfig().e() && (ymaVar2.y1 instanceof lo6) && ymaVar2.q()) {
                    ymaVar2.p0 = t.a(11, 2131232505);
                }
                a = t.a(0, 0);
            }
            r7 K = a.M().K(new dla(ymaVar2));
            ymaVar2.q0 = K;
            ska skaVar2 = ymaVar2.M0;
            K.setSearchFieldHint(xd6.M0((skaVar2 != null && skaVar2.a() && ymaVar2.getSelectedTab() == 11) ? 2131745588 : 2131745556, null));
            K.setContentDescription(xd6.M0(2131745556, "Search"));
            if (ymaVar2.I != null) {
                ((kpa) K).Y(false, false);
            } else {
                K.setTranslationY(hl.M(f));
                ymaVar2.setSearchItemVisibility(ymaVar2.s0() ? 8 : 4);
            }
        }
        ImageView imageView = new ImageView(context);
        ymaVar2.u0 = imageView;
        imageView.setContentDescription(xd6.M0(2131754834, "AccDescrMoreOptions"));
        imageView.setTranslationY(hl.M(f));
        imageView.setVisibility(4);
        if (ymaVar2.I != null || ymaVar2.k0() || ymaVar2.q0()) {
            f2 = 2.0f;
        } else {
            f2 = 2.0f;
            ymaVar2.H.addView(imageView, rwe.e(48, 56, 85));
            ?? imageView2 = new ImageView(context);
            ymaVar2.v0 = imageView2;
            imageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            imageView2.e(2131624113, 24, 24);
            imageView2.getAnimatedDrawable().G *= 2.0f;
            imageView2.getAnimatedDrawable().h = true;
            vsb.s(imageView2, xrb.y8, trbVar2, PorterDuff.Mode.SRC_IN);
            imageView2.setVisibility(8);
            ymaVar2.H.addView((View) imageView2, rwe.e(48, 56, 85));
        }
        imageView.setOnClickListener(new xia(ymaVar2, (byte) 4));
        kpa kpaVar = ymaVar2.J;
        if (kpaVar != null) {
            kpaVar.setOnClickListener(new xia(ymaVar2, (byte) 0));
        }
        r7 r7Var = ymaVar2.q0;
        if (r7Var != null && ymaVar2.I == null) {
            EditTextBoldCursor searchField = r7Var.getSearchField();
            int i22 = xrb.G6;
            vsb.X(searchField, i22, trbVar2);
            vsb.D(searchField, xrb.Jj, trbVar2);
            vsb.v(searchField, i22, trbVar2);
        }
        ymaVar2.A0 = (byte) 0;
        LinearLayout linearLayout = new LinearLayout(context);
        ymaVar2.E0 = linearLayout;
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        linearLayout.setVisibility(4);
        ImageView imageView3 = new ImageView(context);
        ymaVar2.F0 = imageView3;
        imageView3.setScaleType(ImageView.ScaleType.CENTER);
        gd0 gd0Var = new gd0(true);
        ymaVar2.G0 = gd0Var;
        imageView3.setImageDrawable(gd0Var);
        int i23 = xrb.y8;
        gd0Var.a(ymaVar2.c0(i23));
        int i24 = xrb.z8;
        vsb.R(imageView3, xrb.e0(ymaVar2.c0(i24), 1), null, vsb.M(i24), trbVar2);
        imageView3.setContentDescription(xd6.M0(2131751998, "Close"));
        linearLayout.addView(imageView3, new LinearLayout.LayoutParams(hl.M(54.0f), -1));
        ymaVar2.Q0.add(imageView3);
        imageView3.setOnClickListener(new xia(ymaVar2, (byte) 1));
        NumberTextView numberTextView = new NumberTextView(context);
        ymaVar2.D0 = numberTextView;
        numberTextView.setTextSize(18);
        numberTextView.setTypeface(hl.o());
        numberTextView.setTextColor(ymaVar2.c0(i23));
        linearLayout.addView(numberTextView, rwe.m(1.0f, 0, -1, 18, 0, 0));
        ymaVar2.Q0.add(numberTextView);
        if (!ig3.B(ymaVar2.m1)) {
            if (!ymaVar2.s0()) {
                ymaVar2.x0 = ymaVar2.F(context, 102, 2131232232, xd6.L0(2131754873));
                ymaVar2.w0 = ymaVar2.F(context, 100, 2131232173, xd6.L0(2131750539));
            }
            r7 F = ymaVar2.F(context, 103, 2131232301, xd6.L0(2131746964));
            ymaVar2.y0 = F;
            F.setVisibility(8);
            r7 F2 = ymaVar2.F(context, 104, 2131232421, xd6.L0(2131743491));
            ymaVar2.z0 = F2;
            F2.setVisibility(8);
            ymaVar2.E1();
        }
        ymaVar2.o0 = ymaVar2.F(context, 101, 2131232116, xd6.M0(2131751555, "Delete"));
        ymaVar2.K = new fla(ymaVar2, context);
        ymaVar2.L = new sma(ymaVar2, context);
        ymaVar2.N = new lma(ymaVar2, context, 1);
        ymaVar2.O = new lma(ymaVar2, context, 2);
        ymaVar2.P = new lma(ymaVar2, context, 4);
        ymaVar2.Q = new hma(ymaVar2, context, ymaVar2.y1.getCurrentAccount(), ymaVar2.y1.getResourceProvider());
        ymaVar2.R = new ola(ymaVar2, context);
        ymaVar2.j0 = new vla(ymaVar2, context, 1);
        ymaVar2.k0 = new vla(ymaVar2, context, 4);
        ymaVar2.l0 = new vla(ymaVar2, context, 3);
        ymaVar2.m0 = new rla(ymaVar2, context);
        ymaVar2.S = new mla(ymaVar2, context);
        ymaVar2.T = new kla(ymaVar2, context);
        ymaVar2.U = new jma(ymaVar2, context);
        ymaVar2.V = new kma(ymaVar2, context);
        if (!ymaVar2.s0() && !ymaVar2.h0() && ymaVar2.G == 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", ymaVar2.y1.getUserConfig().e());
            bundle.putInt("chatMode", 3);
            gla glaVar = new gla(ymaVar2, context, ymaVar2.y1.getParentLayout(), bundle);
            ymaVar2.W = glaVar;
            long j4 = ymaVar2.m1;
            jv1 jv1Var = glaVar.a;
            jv1Var.s4 = j4;
            jv1Var.pb = true;
            glaVar.setClipToOutline(true);
            glaVar.setOutlineProvider(new ViewOutlineProvider());
        }
        lla llaVar = new lla(ymaVar2, context);
        ymaVar2.d0 = llaVar;
        if (ymaVar2.G == 0) {
            llaVar.e = arrayList;
            llaVar.d = currentTabId != 7 ? null : chatFull2;
        }
        ymaVar2.f0 = new ila(ymaVar2, context);
        ymaVar2.e0 = new pw5(new jla(ymaVar2));
        ymaVar2.g0 = new vma(ymaVar2, context, false);
        ymaVar2.h0 = new uja(ymaVar2, context);
        ymaVar2.i0 = new vma(ymaVar2, context, true);
        ymaVar2.M = new mma(ymaVar2, context);
        boolean l0 = ymaVar2.l0();
        e eVar2 = ymaVar2.y1;
        if (l0) {
            ymaVar2.a0 = new vja(ymaVar2, context, eVar2, ymaVar2.m1);
            ll0Var2 = ll0Var3;
            z = false;
            i5 = 1;
        } else {
            if (eVar2 instanceof ProfileActivity) {
                TextView textView = new TextView(context);
                ymaVar2.t0 = textView;
                textView.setText(xd6.L0(2131745666).toUpperCase());
                textView.setTypeface(hl.o());
                int i25 = xrb.Fi;
                vsb.X(textView, i25, trbVar2);
                textView.setTextSize(1, 15.0f);
                textView.setGravity(17);
                vsb.R(textView, xrb.e0(xrb.p1(0.15f, ymaVar2.c0(i25)), 3), null, vsb.K(0.15f, i25), trbVar2);
                textView.setPadding(hl.M(19.0f), 0, hl.M(19.0f), 0);
                ViewGroup viewGroup = ymaVar2.I;
                (viewGroup == null ? ymaVar2.H : viewGroup).addView(textView, rwe.e(-2, 56, 85));
                textView.setOnClickListener(new xia(ymaVar2, (byte) 2));
                textView.setVisibility(8);
                textView.setAlpha(0.0f);
                textView.setScaleX(0.4f);
                textView.setScaleY(0.4f);
                e eVar3 = ymaVar2.y1;
                ll0Var2 = ll0Var3;
                i5 = 1;
                wja wjaVar = new wja(ymaVar2, eVar3, context, eVar3.getCurrentAccount(), ((ProfileActivity) ymaVar2.y1).a(), trbVar2, ll0Var2);
                trbVar2 = trbVar2;
                ymaVar2.b0 = wjaVar;
                ymaVar2.F1();
                ymaVar2.c0 = new zja(ymaVar2, context, ymaVar2.getStoriesController().A(ymaVar2.m1, true), new yja(ymaVar2, context, eVar, trbVar2));
            } else {
                ll0Var2 = ll0Var3;
                i5 = 1;
            }
            z = false;
        }
        ymaVar2.setWillNotDraw(z);
        int i26 = 0;
        int i27 = -1;
        int i28 = 0;
        while (true) {
            tla[] tlaVarArr = ymaVar2.n0;
            if (i28 >= tlaVarArr.length) {
                break;
            }
            if (i28 == 0 && (tlaVar = tlaVarArr[i28]) != null && (bkaVar = tlaVar.x) != null) {
                i27 = bkaVar.K0();
                if (i27 == ymaVar2.n0[i28].x.A() - i5 || (ba9Var = (ba9) ymaVar2.n0[i28].h.L(i27)) == null) {
                    i27 = -1;
                } else {
                    i26 = ba9Var.a.getTop();
                }
            }
            aka akaVar = new aka(ymaVar2, context);
            ymaVar2.addView(akaVar, rwe.d(-1, -1.0f, 51, 0.0f, ymaVar2.I0(), 0.0f, 0.0f));
            if (i28 == i5) {
                akaVar.setTranslationX(hl.q.x);
            }
            ymaVar2.n0[i28] = akaVar;
            akaVar.O = trbVar2;
            bka bkaVar2 = new bka(ymaVar2, akaVar);
            akaVar.x = bkaVar2;
            bkaVar2.O = new cka(ymaVar2, akaVar);
            ymaVar2.n0[i28].d = new lc3();
            ymaVar2.n0[i28].d.n(280L);
            ymaVar2.n0[i28].d.o(v43.h);
            tla tlaVar2 = ymaVar2.n0[i28];
            tlaVar2.d.m = false;
            dka dkaVar = new dka(ymaVar2, context, trbVar2, akaVar, bkaVar2);
            int i29 = i27;
            tlaVar2.h = dkaVar;
            ymaVar2.n0[i28].h.setFastScrollEnabled(1);
            ymaVar2.n0[i28].h.setScrollingTouchSlop(1);
            ymaVar2.n0[i28].h.setPinnedSectionOffsetY(-hl.M(f2));
            ymaVar2.n0[i28].h.setPadding(0, hl.M(54.0f), 0, 0);
            ymaVar2.n0[i28].h.setItemAnimator(null);
            ymaVar2.n0[i28].h.setClipToPadding(false);
            ymaVar2.n0[i28].h.setSectionsType(2);
            ymaVar2.n0[i28].h.setLayoutManager(bkaVar2);
            tla tlaVar3 = ymaVar2.n0[i28];
            int i30 = i26;
            tlaVar3.addView(tlaVar3.h, rwe.c(-1.0f, -1));
            ymaVar2.n0[i28].n = new ra9(context);
            tla tlaVar4 = ymaVar2.n0[i28];
            sla slaVar = tlaVar4.n;
            eka ekaVar = new eka(ymaVar2);
            tlaVar4.r = ekaVar;
            slaVar.setLayoutManager(ekaVar);
            tla tlaVar5 = ymaVar2.n0[i28];
            tlaVar5.addView(tlaVar5.n, rwe.c(-1.0f, -1));
            ymaVar2.n0[i28].n.setVisibility(8);
            ymaVar2.n0[i28].n.i(new gka(akaVar));
            ymaVar2.n0[i28].h.i(new hka(ymaVar2, akaVar));
            ymaVar2.n0[i28].h.setOnItemClickListener(new qo1(ymaVar2, akaVar, context, j3, trbVar, (byte) 1));
            ymaVar2.n0[i28].h.setOnScrollListener(new kka(ymaVar2, akaVar, bkaVar2));
            ymaVar2.n0[i28].h.setOnItemLongClickListener(new lka(ymaVar2, akaVar));
            if (i28 == 0 && i29 != -1) {
                bkaVar2.g1(i29, i30);
            }
            tla tlaVar6 = ymaVar2.n0[i28];
            tlaVar6.y = new mka(context, tlaVar6.h);
            ymaVar2.n0[i28].y.setVisibility(8);
            tla tlaVar7 = ymaVar2.n0[i28];
            dka dkaVar2 = tlaVar7.h;
            mka mkaVar = tlaVar7.y;
            FrameLayout.LayoutParams c = rwe.c(-1.0f, -1);
            i46 i46Var = dkaVar2.c1;
            if (i46Var == null) {
                i46Var = new i46((byte) 17, dkaVar2.getContext(), dkaVar2);
                dkaVar2.c1 = i46Var;
            }
            i46Var.addView(mkaVar, c);
            ymaVar2.n0[i28].s = new nka(ymaVar2, context, akaVar);
            nka nkaVar = ymaVar2.n0[i28].s;
            nkaVar.x = false;
            nkaVar.setClipToOutline(true);
            ymaVar2.n0[i28].s.setOutlineProvider(new ViewOutlineProvider());
            if (i28 != 0) {
                ymaVar2.n0[i28].setVisibility(8);
            }
            tla tlaVar8 = ymaVar2.n0[i28];
            tlaVar8.w = new pka(ymaVar2, context, tlaVar8.s);
            ymaVar2.n0[i28].w.d(8, false);
            ymaVar2.n0[i28].w.setAnimateLayoutChange(true);
            tla tlaVar9 = ymaVar2.n0[i28];
            tlaVar9.addView(tlaVar9.w, rwe.c(-1.0f, -1));
            ymaVar2.n0[i28].w.setOnTouchListener(new e02((byte) 25));
            ymaVar2.n0[i28].w.e(true, false);
            ymaVar2.n0[i28].w.d.setText(xd6.M0(2131747890, "NoResult"));
            ymaVar2.n0[i28].w.f.setVisibility(8);
            ymaVar2.n0[i28].w.e.setText(xd6.L0(2131745527));
            ymaVar2.n0[i28].w.f.setVisibility(8);
            tla tlaVar10 = ymaVar2.n0[i28];
            tlaVar10.w.addView(tlaVar10.s, rwe.d(-1, -1.0f, 119, 12.0f, 60.0f, 12.0f, 12.0f));
            tla tlaVar11 = ymaVar2.n0[i28];
            tlaVar11.h.setEmptyView(tlaVar11.w);
            ymaVar2.n0[i28].h.s1(0, true);
            tla[] tlaVarArr2 = ymaVar2.n0;
            tla tlaVar12 = tlaVarArr2[i28];
            tlaVar12.E = new my6(tlaVar12.h, tlaVarArr2[i28].x);
            i28++;
            trbVar2 = trbVar;
            i27 = i29;
            i26 = i30;
            i5 = 1;
            j3 = j;
        }
        View view = ymaVar2.c0;
        if (view != null) {
            ymaVar2.addView(view, rwe.d(-1, 42.0f, 48, 0.0f, 48.0f, 0.0f, 0.0f));
        }
        fl1 fl1Var = new fl1(context);
        ymaVar2.N0 = fl1Var;
        fl1Var.i0((int) (System.currentTimeMillis() / 1000), false, false);
        fl1Var.setAlpha(0.0f);
        int i31 = xrb.nd;
        int i32 = xrb.be;
        fl1Var.U0 = i31;
        fl1Var.V0 = i32;
        fl1Var.setTranslationY(-hl.M(48.0f));
        ymaVar2.addView(fl1Var, rwe.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
        for (tla tlaVar13 : ymaVar2.n0) {
            y99 fastScroll = tlaVar13.h.getFastScroll();
            if (fastScroll != null) {
                fastScroll.a(ll0Var2, ymaVar2.I != null ? cyd.l(trbVar) : cyd.n(trbVar));
            }
        }
        if (ymaVar2.H()) {
            r14 = 0;
            ymaVar = ymaVar2;
        } else {
            ol0 l = ymaVar2.I != null ? cyd.l(trbVar) : cyd.n(trbVar);
            jk3 jk3Var = new jk3(context);
            ymaVar2.S0 = jk3Var;
            int M = hl.M(11.0f);
            int i33 = w2;
            jk3Var.setPadding(M, i33, hl.M(11.0f), i33);
            jl0 b = ll0Var2.b(jk3Var, l);
            b.s(hl.M(24.0f));
            b.r(hl.M(7.0f));
            jk3Var.setBlurredBackground(b);
            FrameLayout frameLayout = new FrameLayout(context);
            ymaVar2.T0 = frameLayout;
            jk3Var.addView(frameLayout);
            jk3Var.j(frameLayout, true, false);
            jk3Var.setOnAnimatedHeightChangedListener(new yia(ymaVar2, (byte) 0));
            rka rkaVar = new rka(ymaVar2, context, eVar, this, trbVar);
            ymaVar2.U0 = rkaVar;
            frameLayout.addView(rkaVar);
            jk3Var.setCallFragmentContextView(rkaVar);
            ymaVar2.addView(jk3Var, rwe.d(-1, -2.0f, 48, -5.0f, 0.0f, -5.0f, 0.0f));
            rkaVar.setDelegate(new zia(ymaVar2));
            jl0 b2 = ll0Var2.b(ymaVar2.L0, l);
            tn8.r(b2, hl.M(18.0f), 6.666f);
            ymaVar2.L0.setPadding(0, hl.M(7.0f), 0, hl.M(7.0f));
            ymaVar2.L0.setClipToPadding(false);
            ymaVar2.L0.setBackground(null);
            ymaVar2.L0.setBlurredBackground(b2);
            ymaVar2.L0.setOpen(false);
            ymaVar2.addView(ymaVar2.L0, rwe.d(-2, 50.0f, 49, -0.6659999f, 0.0f, -0.6659999f, 0.0f));
            Context context2 = ymaVar2.getContext();
            e eVar4 = ymaVar2.y1;
            ska skaVar3 = new ska(ymaVar2, context2, eVar4, eVar4.getCurrentAccount(), ymaVar2.h0() ? 0L : ymaVar2.m1, trbVar);
            yma ymaVar3 = ymaVar2;
            ymaVar3.M0 = skaVar3;
            skaVar3.d(ll0Var2, l);
            skaVar3.setShown(0.0f);
            ymaVar3.addView(skaVar3, rwe.d(-1, 38.0f, 51, 0.0f, 4.0f, 0.0f, 0.0f));
            if (ymaVar3.I == null) {
                jl0 b3 = ll0Var2.b(ymaVar3.E0, l);
                tn8.r(b3, hl.M(18.0f), 6.666f);
                ymaVar3.E0.setBackground(b3);
                z2 = false;
                ymaVar3.E0.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
                ymaVar3.addView(ymaVar3.E0, rwe.e(-1, 50, 51));
            } else {
                z2 = false;
            }
            ymaVar3.n();
            ymaVar = ymaVar3;
            r14 = z2;
        }
        ymaVar.N1(r14);
        ymaVar.z1(r14);
        ymaVar.B(r14, r14);
        if (ymaVar.a1[r14] >= 0) {
            ymaVar.G0(r14);
        }
        zja zjaVar = ymaVar.c0;
        if (zjaVar == null || i3 <= 0) {
            return;
        }
        zjaVar.setInitialTabId(i3);
    }

    public static ci G(int i, long j, trb trbVar, Context context) {
        ci ciVar = new ci(context, trbVar);
        ImageView imageView = (ImageView) ciVar.d;
        TextView textView = (TextView) ciVar.c;
        if (i == 0) {
            if (ig3.B(j)) {
                textView.setText(xd6.M0(2131747919, null));
                return ciVar;
            }
            textView.setText(xd6.M0(2131747921, null));
            return ciVar;
        } else if (i == 1) {
            if (ig3.B(j)) {
                textView.setText(xd6.M0(2131747880, null));
                return ciVar;
            }
            textView.setText(xd6.M0(2131747881, null));
            return ciVar;
        } else if (i == 2) {
            if (ig3.B(j)) {
                textView.setText(xd6.M0(2131747875, null));
                return ciVar;
            }
            textView.setText(xd6.M0(2131747876, null));
            return ciVar;
        } else if (i == 3) {
            if (ig3.B(j)) {
                textView.setText(xd6.M0(2131747877, null));
                return ciVar;
            }
            textView.setText(xd6.M0(2131747878, null));
            return ciVar;
        } else if (i == 4) {
            if (ig3.B(j)) {
                textView.setText(xd6.M0(2131747882, null));
                return ciVar;
            }
            textView.setText(xd6.M0(2131747883, null));
            return ciVar;
        } else if (i == 5) {
            if (ig3.B(j)) {
                textView.setText(xd6.M0(2131747879, null));
                return ciVar;
            }
            textView.setText(xd6.M0(2131747931, null));
            return ciVar;
        } else if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(xd6.M0(2131747929, null));
            return ciVar;
        } else {
            if (i == 7) {
                imageView.setImageDrawable(null);
                textView.setText("");
            }
            return ciVar;
        }
    }

    public static int Q(View view) {
        if (view instanceof cna) {
            return ((cna) view).getMessageId();
        }
        if (view instanceof sia) {
            return ((sia) view).getMessage().e1();
        }
        if (view instanceof oia) {
            return ((oia) view).getMessage().e1();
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

    public static z9b b(yma ymaVar) {
        return ymaVar.getStoriesController();
    }

    public long getPlaylistTopicId() {
        if (gd2.b0(this.y1.getCurrentAccount(), this.m1)) {
            return this.G;
        }
        return 0L;
    }

    public z9b getStoriesController() {
        return ef7.s1(this.y1.getCurrentAccount()).O1();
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

    public static void m1(tla tlaVar, nma[] nmaVarArr, boolean z) {
        yaa yaaVar;
        if (z) {
            if (qia.r1 > 0 && tlaVar.G == null && !tlaVar.I && tlaVar.h.getFastScroll() != null && tlaVar.h.getFastScroll().b0 && tlaVar.h.getFastScroll().getVisibility() == 0 && nmaVarArr[0].e() >= 50) {
                int i = qia.r1;
                int i2 = i - 1;
                if (i != i2) {
                    qia.r1 = i2;
                    org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", qia.r1).apply();
                }
                tlaVar.I = true;
                Context context = tlaVar.getContext();
                xu8 xu8Var = new xu8(context, (byte) 7);
                TextView textView = new TextView(context);
                se4.v(14.0f, 2131745128, 1, textView, null);
                textView.setMaxLines(3);
                int i3 = xrb.gg;
                vsb.X(textView, i3, null);
                int M = hl.M(6.0f);
                int i4 = xrb.hg;
                ShapeDrawable b0 = xrb.b0(M, xrb.w0(null, i4, false));
                rsb M2 = vsb.M(i4);
                xu8Var.setBackground(b0);
                vsb.j(xu8Var, b0, M2, null, null);
                xu8Var.addView(textView, rwe.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
                ?? view = new View(context);
                view.a = new Random();
                Paint paint = new Paint(1);
                view.b = paint;
                Paint paint2 = new Paint(1);
                view.c = paint2;
                view.f = 1.0f;
                view.h = 0.0f;
                paint.setColor(fn2.o(xrb.w0(null, i3, false), 76));
                paint2.setColor(xrb.w0(null, i3, false));
                Paint paint3 = new Paint();
                view.d = paint3;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint3.setShader(new LinearGradient(0.0f, hl.M(4.0f), 0.0f, 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
                PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
                paint3.setXfermode(new PorterDuffXfermode(mode));
                Paint paint4 = new Paint();
                view.e = paint4;
                paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, hl.M(4.0f), new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
                paint4.setXfermode(new PorterDuffXfermode(mode));
                xu8Var.addView((View) view, rwe.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                tlaVar.G = xu8Var;
                tlaVar.addView(xu8Var, rwe.c(-2.0f, -2));
                tlaVar.G.setAlpha(0.0f);
                tlaVar.G.setScaleX(0.8f);
                tlaVar.G.setScaleY(0.8f);
                tlaVar.G.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                tlaVar.invalidate();
                yaa yaaVar2 = new yaa(tlaVar, xu8Var, (byte) 7);
                tlaVar.H = yaaVar2;
                hl.e3(yaaVar2, 4000L);
            }
        } else if (tlaVar.G != null && (yaaVar = tlaVar.H) != null) {
            hl.r(yaaVar);
            tlaVar.H.run();
            tlaVar.H = null;
            tlaVar.G = null;
        }
    }

    public void setHeaderEnabled(boolean z) {
        cpa cpaVar = this.I;
        if (cpaVar != null) {
            cpaVar.setEnabled(z);
        } else {
            this.H.setEnabled(z);
        }
    }

    private void setPageOverscan(sla slaVar) {
        if (this.c2 && slaVar != null) {
            slaVar.j3 = true;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) slaVar.getLayoutParams();
            if (marginLayoutParams != null) {
                int i = marginLayoutParams.topMargin;
                int i2 = -this.e2;
                if (i != i2 || marginLayoutParams.bottomMargin != (-this.f2)) {
                    marginLayoutParams.topMargin = i2;
                    marginLayoutParams.bottomMargin = -this.f2;
                    slaVar.setLayoutParams(marginLayoutParams);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yma.A(android.view.MotionEvent):boolean");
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
            hl.B3(f, a8Var, null);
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
                ((kpa) r7Var).Y(z4, z);
            }
            kpa kpaVar = this.J;
            if (kpaVar != null) {
                if (z3 && q() && !k0() && f0(closestTab)) {
                    z5 = true;
                }
                kpaVar.Y(z5, z2);
            }
        }
    }

    public final void B0(int i, TL_stories.StoryItem storyItem, String str) {
        o69 o69Var = new o69(this, i, storyItem, (byte) 7);
        z9b storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        storiesController.e0(i, this.m1, arrayList);
        e31.b0(this.y1).K(2131623980, hl.T2(xd6.G(1, "StoryRemovedFromAlbumTitle", str)), xd6.M0(2131743532, null), o69Var).j();
    }

    public final void B1() {
        if (this.I == null) {
            try {
                int c0 = c0(xrb.y8);
                int c02 = c0(xrb.z8);
                if (c0 != this.r2 || c02 != this.s2) {
                    this.r2 = c0;
                    this.s2 = c02;
                    r7[] r7VarArr = {this.x0, this.w0, this.y0, this.z0, this.o0};
                    for (int i = 0; i < 5; i++) {
                        r7 r7Var = r7VarArr[i];
                        if (r7Var != null) {
                            r7Var.setIconColor(c0);
                            if (r7Var.getBackground() != null) {
                                xrb.F1(r7Var.getBackground(), c02, true);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                ed4.g(e, true);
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
        tla[] tlaVarArr = this.n0;
        tla tlaVar = tlaVarArr[0];
        if (tlaVar != null && tlaVarArr[1] != null) {
            float f2 = 0.0f;
            zja zjaVar = this.c0;
            if (zjaVar != null) {
                if (j0(tlaVar.F) && tlaVarArr[0].F != 9) {
                    c = 1;
                } else {
                    c = 0;
                }
                if (tlaVarArr[1].getVisibility() == 0) {
                    if (j0(tlaVarArr[1].F) && tlaVarArr[1].F != 9) {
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
                        measuredWidth = tlaVarArr[0].getMeasuredWidth();
                        abs = 0.0f;
                    }
                    zjaVar.setTranslationX(measuredWidth);
                } else {
                    zjaVar.setTranslationX(tlaVarArr[c ^ 1].getTranslationX());
                    abs = 1.0f - (Math.abs(zjaVar.getTranslationX()) / zjaVar.getMeasuredWidth());
                }
                float f3 = 0.0f;
                for (int i = 0; i < tlaVarArr.length; i++) {
                    if (tlaVarArr[i].getVisibility() == 0) {
                        dka dkaVar = tlaVarArr[i].h;
                        if (dkaVar.getChildCount() == 0) {
                            childAt = null;
                        } else {
                            childAt = dkaVar.getChildAt(0);
                        }
                        if (childAt == null) {
                            S = -1;
                        } else {
                            S = RecyclerView.S(childAt);
                        }
                        if (S == 0) {
                            f = childAt.getY() - dkaVar.getPaddingTop();
                        } else if (dkaVar.getChildCount() == 0) {
                            f = 0.0f;
                        } else {
                            f = -hl.M(48.0f);
                        }
                        f3 += Utilities.l(1.0f - (tlaVarArr[i].getTranslationX() / tlaVarArr[i].getMeasuredWidth())) * f;
                    }
                }
                float l = Utilities.l(1.0f - ((-f3) / hl.O(48.0f)));
                float S1 = hl.S1(0.9f, 1.0f, l);
                zjaVar.setAlpha(l);
                zjaVar.setScaleX(S1);
                zjaVar.setScaleY(S1);
                zjaVar.setTranslationY(this.O1 + f3);
                f2 = abs;
            }
            jk3 jk3Var = this.S0;
            if (jk3Var != null) {
                jk3Var.setTranslationY(this.O1);
            }
            if (this.Y1 != f2) {
                this.Y1 = f2;
                invalidate();
            }
        }
    }

    public final void C0(TL_stories.StoryItem storyItem) {
        getStoriesController().r0(this.m1, new ArrayList(Collections.singletonList(storyItem)), false, null);
        e31.b0(this.y1).G(2131623980, 5000, xd6.G(1, "StoryArchived", new Object[0])).j();
    }

    public final void C1() {
        if (n0()) {
            post(new yia(this, (byte) 12));
            return;
        }
        fla flaVar = this.K;
        if (flaVar != null) {
            flaVar.f();
        }
        lma lmaVar = this.N;
        if (lmaVar != null) {
            lmaVar.f();
        }
        lma lmaVar2 = this.O;
        if (lmaVar2 != null) {
            lmaVar2.f();
        }
        mma mmaVar = this.M;
        if (mmaVar != null) {
            mmaVar.X(false);
        }
        lma lmaVar3 = this.P;
        if (lmaVar3 != null) {
            lmaVar3.f();
        }
        hma hmaVar = this.Q;
        if (hmaVar != null) {
            hmaVar.f();
        }
        ola olaVar = this.R;
        if (olaVar != null) {
            olaVar.f();
        }
        ila ilaVar = this.f0;
        if (ilaVar != null) {
            ilaVar.f();
        }
        for (xma xmaVar : this.m2.values()) {
            xmaVar.c.f();
        }
    }

    public final boolean D() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yma.D():boolean");
    }

    public final void D0(int i, long j, ArrayList arrayList) {
        getStoriesController().a(i, j, arrayList);
    }

    public final void D1(tla tlaVar, boolean z) {
        boolean z2;
        Integer num = 1;
        int i = 0;
        if (tlaVar.b && this.d) {
            z2 = true;
        } else {
            z2 = false;
        }
        y99 fastScroll = tlaVar.h.getFastScroll();
        ObjectAnimator objectAnimator = tlaVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            tlaVar.c.cancel();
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
                tlaVar.c = ofFloat;
                ofFloat.setDuration(150L).start();
                fastScroll.setTag(num);
            }
        } else if (fastScroll.getTag() != null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, property, fastScroll.getAlpha(), 0.0f);
            ofFloat2.addListener(new jg4(fastScroll));
            tlaVar.c = ofFloat2;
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
        vja vjaVar = this.a0;
        if (vjaVar != null) {
            vjaVar.h();
            vjaVar.j();
        }
        l1(false);
        J1(z);
        jma jmaVar = this.U;
        if (jmaVar != null) {
            jmaVar.x.clear();
        }
        return true;
    }

    public final void E0(int i, long j) {
        o9b A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        TL_stories.TL_deleteAlbum tL_deleteAlbum = new TL_stories.TL_deleteAlbum();
        tL_deleteAlbum.peer = ef7.s1(i2).j1(A.b);
        tL_deleteAlbum.album_id = ((t9b) A.h.remove(c)).a;
        ConnectionsManager.getInstance(i2).sendRequest(tL_deleteAlbum, null);
        A.f(true);
    }

    public final void E1() {
        boolean z;
        float f;
        r7 r7Var = this.w0;
        if (r7Var != null) {
            if (!this.y1.getMessagesController().E2(this.m1) && !e0()) {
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
                int i = xrb.z8;
                hf0 f0 = xrb.f0(c0(i), 5, -1);
                rsb M = vsb.M(i);
                r7Var.setBackground(f0);
                vsb.j(r7Var, f0, null, M, this.I1);
            }
        }
    }

    public final r7 F(Context context, int i, int i2, String str) {
        r7 r7Var;
        cpa cpaVar = this.I;
        if (cpaVar != null) {
            r7Var = cpaVar.r().a(i, i2);
        } else {
            int i3 = xrb.z8;
            int c0 = c0(i3);
            int i4 = xrb.y8;
            r7 r7Var2 = new r7(context, null, c0, c0(i4), false, null);
            r7Var2.setIcon(i2);
            r7Var2.setDuplicateParentStateEnabled(false);
            this.E0.addView(r7Var2, new LinearLayout.LayoutParams(hl.M(54.0f), -1));
            this.Q0.add(r7Var2);
            s59 iconView = r7Var2.getIconView();
            trb trbVar = this.I1;
            if (iconView != null) {
                vsb.s(r7Var2.getIconView(), i4, trbVar, PorterDuff.Mode.SRC_IN);
            }
            if (r7Var2.getBackground() != null) {
                Drawable background = r7Var2.getBackground();
                rsb M = vsb.M(i3);
                r7Var2.setBackground(background);
                vsb.j(r7Var2, background, null, M, trbVar);
            }
            r7Var = r7Var2;
        }
        r7Var.setContentDescription(str);
        r7Var.setOnClickListener(new ib(this, i, (byte) 7));
        return r7Var;
    }

    public final void F0(int i, String str, long j) {
        o9b A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((t9b) A.h.get(c)).b = str;
        TL_stories.TL_updateAlbum tL_updateAlbum = new TL_stories.TL_updateAlbum();
        tL_updateAlbum.peer = ef7.s1(i2).j1(A.b);
        tL_updateAlbum.album_id = i;
        tL_updateAlbum.title = str;
        ConnectionsManager.getInstance(i2).sendRequest(tL_updateAlbum, null);
        A.f(true);
    }

    public final void F1() {
        int i;
        wja wjaVar = this.b0;
        if (wjaVar != null) {
            int M = hl.M(48.0f) + this.d2;
            jk3 jk3Var = this.S0;
            if (jk3Var != null) {
                i = (int) jk3Var.c(hl.M(7.0f));
            } else {
                i = 0;
            }
            wjaVar.setPaddingTop(M + i);
        }
    }

    public final void G0(boolean z) {
        long j = this.G;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0 && !q0()) {
            for (int i2 = 0; i2 < 4; i2++) {
                int i3 = t2[i2];
                nma[] nmaVarArr = this.w1;
                if (!nmaVarArr[i3].h || z) {
                    long j2 = this.m1;
                    if (!ig3.B(j2)) {
                        nmaVarArr[i3].h = false;
                        TLRPC.TL_messages_getSearchResultsPositions tL_messages_getSearchResultsPositions = new TLRPC.TL_messages_getSearchResultsPositions();
                        if (i3 == 0) {
                            byte b = nmaVarArr[i3].q;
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
                        tL_messages_getSearchResultsPositions.peer = eVar.getMessagesController().j1(j2);
                        if (i != 0 && eVar.getUserConfig().e() == j2) {
                            tL_messages_getSearchResultsPositions.flags |= 4;
                            tL_messages_getSearchResultsPositions.saved_peer_id = eVar.getMessagesController().j1(j);
                        }
                        ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(tL_messages_getSearchResultsPositions, new tp6(this, nmaVarArr[i3].p, i3, (byte) 2)), eVar.getClassGuid());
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
        wja wjaVar;
        zja zjaVar;
        boolean z2 = true;
        B(true, true);
        s59 s59Var = this.v0;
        if (s59Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.Y0 && (((wjaVar = this.b0) == null || !wjaVar.g()) && ((zjaVar = this.c0) == null || !zjaVar.f))) {
            f = Utilities.i(this.r0 + this.s0, 1.0f, 0.0f);
        }
        s59Var.setAlpha(f);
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
        return this instanceof tg5;
    }

    public final void H0(int i) {
        int i2;
        int i3 = 2;
        nma[] nmaVarArr = this.w1;
        if (i == 0) {
            byte b = nmaVarArr[0].q;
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
        nmaVarArr[i].g = true;
        e eVar = this.y1;
        eVar.getMediaDataController().Q0(this.m1, 50, 0, nmaVarArr[i].k, i2, this.G, 1, eVar.getClassGuid(), nmaVarArr[i].p, null, null);
    }

    public final void H1(tla tlaVar) {
        boolean z;
        boolean f1 = tlaVar.h.f1();
        if (f1) {
            tlaVar.h.setSectionsDrawBackground(this.c2);
        }
        if (this.c2 && !f1 && tlaVar.F != 15) {
            z = true;
        } else {
            z = false;
        }
        tlaVar.setDrawPageBackground(z);
        if (tlaVar.F == 15) {
            Drawable drawable = tlaVar.P;
            if (drawable == null) {
                drawable = tlaVar.getBackground();
            }
            Drawable d = zp8.d(drawable, this.y1.getCurrentAccount(), this.m1, xrb.I.o());
            if (!this.c2) {
                tlaVar.setWallpaper(null);
                tlaVar.setBackground(d);
                tlaVar.setOutlineProvider(new yi((byte) 17));
                tlaVar.setClipToOutline(true);
                return;
            }
            tlaVar.setBackground(null);
            tlaVar.setClipToOutline(false);
            tlaVar.setWallpaper(d);
            return;
        }
        tlaVar.setClipToOutline(false);
        tlaVar.setBackground(null);
        tlaVar.setWallpaper(null);
    }

    public final boolean I(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        tla[] tlaVarArr = this.n0;
        motionEvent.offsetLocation(x - tlaVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - tlaVarArr[0].getY()) - tlaVarArr[0].h.getFastScroll().getY());
        return tlaVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public int I0() {
        return 0;
    }

    public final void I1(tla tlaVar) {
        boolean z;
        float f;
        int i;
        float f2;
        int i2 = tlaVar.F;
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
        FrameLayout.LayoutParams d = rwe.d(-1, -1.0f, 119, f, f3, f2, f2);
        d.topMargin = X(tlaVar.F) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = tlaVar.s.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        tlaVar.s.setLayoutParams(d);
    }

    public final boolean J(int i) {
        nma[] nmaVarArr = this.x1.n;
        if (nmaVarArr == null) {
            return false;
        }
        nma[] nmaVarArr2 = this.w1;
        if (i == 0) {
            nma nmaVar = nmaVarArr2[i];
            if (!nmaVar.h) {
                int[] iArr = nmaVar.f;
                int[] iArr2 = nmaVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = nmaVarArr2[i].f;
            int[] iArr4 = nmaVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        nmaVarArr2[i].a.addAll(nmaVarArr[i].a);
        nmaVarArr2[i].c.addAll(nmaVarArr[i].c);
        for (Map.Entry entry : nmaVarArr[i].d.entrySet()) {
            nmaVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i2 = 0; i2 < 2; i2++) {
            nmaVarArr2[i].b[i2] = nmaVarArr[i].b[i2].clone();
            nma nmaVar2 = nmaVarArr2[i];
            int[] iArr5 = nmaVar2.j;
            nma nmaVar3 = nmaVarArr[i];
            iArr5[i2] = nmaVar3.j[i2];
            nmaVar2.i[i2] = nmaVar3.i[i2];
        }
        nmaVarArr2[i].e.addAll(nmaVarArr[i].e);
        return !nmaVarArr[i].a.isEmpty();
    }

    public final void J1(boolean z) {
        int i = 0;
        while (true) {
            tla[] tlaVarArr = this.n0;
            if (i < tlaVarArr.length) {
                int childCount = tlaVarArr[i].h.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = tlaVarArr[i].h.getChildAt(i2);
                    if (childAt instanceof sia) {
                        ((sia) childAt).b(false, z);
                    } else if (childAt instanceof cna) {
                        ((cna) childAt).i(false, z);
                    } else if (childAt instanceof via) {
                        ((via) childAt).f(false, z);
                    } else if (childAt instanceof oia) {
                        ((oia) childAt).e(false, z);
                    } else if (childAt instanceof gx2) {
                        ((gx2) childAt).c(false, z);
                    } else if (childAt instanceof ag3) {
                        ((ag3) childAt).e0(false, z);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final boolean K(int i, xla xlaVar) {
        final ?? r15;
        xla xlaVar2;
        xla xlaVar3;
        boolean z;
        boolean z2;
        s9b s9bVar;
        TLRPC.Chat M0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        vja vjaVar;
        vja vjaVar2;
        ?? r11;
        byte b;
        int i2;
        v0b v0bVar;
        boolean w;
        String str;
        a8 a8Var;
        boolean z3;
        xla xlaVar4;
        a8 a8Var2;
        a8 a8Var3;
        xma u1;
        boolean j0 = j0(i);
        e eVar = this.y1;
        int currentAccount = eVar.getCurrentAccount();
        ef7 s1 = ef7.s1(currentAccount);
        long j = this.m1;
        TLRPC.User X1 = s1.X1(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        if (t0(i) && h && (u1 = u1(i)) != null) {
            int i3 = u1.b;
            xlaVar.Y(2131231770, new cja(this, i3, (byte) 0), xd6.M0(2131744447, null), false, true);
            g(xlaVar, eVar, this.m1, i3);
            xlaVar.Y(2131232800, new cja(this, i3, (byte) 2), xd6.M0(2131744439, null), false, true);
            xlaVar.Y(2131232116, new cja(this, i3, (byte) 3), xd6.M0(2131744445, null), true, true);
            xlaVar.C();
            h(xlaVar);
            return true;
        }
        if (i == 14) {
            wja wjaVar = this.b0;
            if (wjaVar != null) {
                px8 currentPage = wjaVar.getCurrentPage();
                if (currentPage == null) {
                    v0bVar = null;
                } else {
                    v0bVar = currentPage.e;
                }
                if (v0bVar != null) {
                    long j2 = wjaVar.c;
                    int i4 = wjaVar.b;
                    if (j2 == wec.h(i4).e()) {
                        w = true;
                    } else if (j2 >= 0) {
                        w = false;
                    } else {
                        w = gd2.w(5, ef7.s1(i4).M0(Long.valueOf(-j2)));
                    }
                    Runnable[] runnableArr = new Runnable[1];
                    if (!v0bVar.c) {
                        str = 0;
                        a8Var = xlaVar.Y(2131231897, new yaa(v0bVar, runnableArr, (byte) 8), xd6.M0(2131750148, null), false, false);
                        z3 = true;
                    } else {
                        str = 0;
                        a8Var = null;
                        z3 = false;
                    }
                    if (wjaVar.b()) {
                        xlaVar.Y(2131231832, new yia(this, (byte) 10), xd6.M0(2131750049, str), false, true);
                        z3 = true;
                    }
                    if (wjaVar.e.h()) {
                        if (v0bVar.i().isEmpty() && !currentPage.d) {
                            xlaVar4 = xlaVar;
                        } else {
                            xlaVar.Y(2131232800, new yia(this, (byte) 11), xd6.M0(2131749983, str), false, true);
                            xlaVar4 = xlaVar;
                        }
                        z3 = true;
                    } else {
                        xlaVar4 = xlaVar;
                    }
                    if (z3) {
                        xlaVar4.C();
                    }
                    a8 H = xlaVar4.H(xd6.M0(2131750146, str));
                    a8 H2 = xlaVar4.H(xd6.M0(2131750150, str));
                    a8 H3 = xlaVar4.H(xd6.M0(2131750145, str));
                    a8 H4 = xlaVar4.H(xd6.M0(2131750147, str));
                    if (w) {
                        xlaVar4.C();
                        a8 H5 = xlaVar4.H(xd6.M0(2131750152, str));
                        a8Var3 = xlaVar4.H(xd6.M0(2131750151, str));
                        a8Var2 = H5;
                    } else {
                        a8Var2 = str;
                        a8Var3 = a8Var2;
                    }
                    v0b v0bVar2 = v0bVar;
                    x5a x5aVar = new x5a(a8Var, v0bVar2, H, H2, H3, H4, w, a8Var2, a8Var3);
                    a8 a8Var4 = a8Var2;
                    a8 a8Var5 = a8Var3;
                    runnableArr[0] = x5aVar;
                    x5aVar.run();
                    tx8.j(H, v0bVar2, runnableArr[0], 1);
                    tx8.j(H2, v0bVar2, runnableArr[0], 2);
                    tx8.j(H3, v0bVar2, runnableArr[0], 4);
                    tx8.j(H4, v0bVar2, runnableArr[0], 8);
                    if (w) {
                        tx8.j(a8Var4, v0bVar2, runnableArr[0], 256);
                        tx8.j(a8Var5, v0bVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        } else if (i == 13 && X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit && (vjaVar = this.a0) != null) {
            int itemsCount = vjaVar.getItemsCount();
            if (itemsCount < eVar.getMessagesController().l4.B2.f()) {
                r11 = 0;
                vjaVar2 = vjaVar;
                b = 5;
                xlaVar.Y(2131232052, new yia(this, (byte) 3), xd6.M0(2131746436, null), false, true);
            } else {
                vjaVar2 = vjaVar;
                r11 = 0;
                b = 5;
            }
            if (itemsCount > 1 && !vjaVar2.d()) {
                xlaVar.Y(2131232800, new yia(this, (byte) 4), xd6.M0(2131746409, r11), false, true);
            }
            if (itemsCount > 0) {
                if (vjaVar2.d()) {
                    i2 = 2131746407;
                } else {
                    i2 = 2131746408;
                }
                xlaVar.Y(2131232365, new yia(this, b), xd6.M0(i2, r11), false, true);
            }
            if (!TextUtils.isEmpty(vjaVar2.getCurrentLang())) {
                xlaVar.Y(2131232116, new yia(this, (byte) 6), xd6.a0(r11, r11, 2131746410, p7c.K0(vjaVar2.getCurrentLang(), r11, r11)), true, true);
                return true;
            }
        } else if (i == 11) {
            xlaVar.Y(2131232121, new yia(this, (byte) 7), xd6.M0(2131745584, null), false, true);
            xlaVar.C();
            xlaVar.Y(2131232191, new yia(this, (byte) 8), xd6.M0(2131754383, null), false, true);
            xlaVar.Y(2131232116, new yia(this, (byte) 9), xd6.M0(2131751547, null), false, true);
            return true;
        } else {
            if ((i == 8 || t0(i)) && h) {
                r15 = 1;
                xlaVar2 = xlaVar;
                xlaVar2.Y(2131231772, new yia(this, (byte) 1), xd6.M0(2131744456, null), false, true);
                xlaVar2.C();
            } else {
                xlaVar2 = xlaVar;
                r15 = 1;
            }
            h(xlaVar2);
            if (!ig3.B(j)) {
                if (X1 == null || !X1.bot) {
                    xlaVar2.Y(2131232085, new cja(this, i, r15), xd6.M0(2131752615, null), false, true);
                    if (this.g1 != null && !s0() && (M0 = ef7.s1(currentAccount).M0(Long.valueOf(this.g1.id))) != null && (tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.edit_stories) {
                        xlaVar3 = xlaVar;
                        xlaVar3.Y(2131232059, new yia(this, (byte) 2), xd6.M0(2131747529, null), false, true);
                    } else {
                        xlaVar3 = xlaVar;
                    }
                    nma[] nmaVarArr = this.w1;
                    if (!j0) {
                        nma nmaVar = nmaVarArr[0];
                        if (!nmaVar.w || !nmaVar.v) {
                            boolean[] zArr = nmaVar.i;
                            if (zArr[0] && zArr[r15] && nmaVar.l) {
                                return r15;
                            }
                        }
                    }
                    xlaVar3.C();
                    final a8 H6 = xlaVar3.H(xd6.M0(2131748399, null));
                    final a8 H7 = xlaVar3.H(xd6.M0(2131748398, null));
                    if (j0) {
                        final vma v1 = v1(i);
                        if (v1 != null && (s9bVar = v1.s) != null) {
                            H6.setChecked(s9bVar.n);
                            H7.setChecked(v1.s.o);
                        }
                        H6.setOnClickListener(new View.OnClickListener(this) {
                            public final yma b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b2 = r5;
                                final vma vmaVar = v1;
                                final a8 a8Var6 = H7;
                                final a8 a8Var7 = H6;
                                yma ymaVar = this.b;
                                switch (b2) {
                                    case 0:
                                        ymaVar.A1(a8Var7, a8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                s9b s9bVar2;
                                                s9b s9bVar3;
                                                byte b3 = r4;
                                                a8 a8Var8 = a8Var6;
                                                a8 a8Var9 = a8Var7;
                                                vma vmaVar2 = vmaVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (vmaVar2 != null && (s9bVar2 = vmaVar2.s) != null) {
                                                            boolean z4 = a8Var9.getCheckView().a.q;
                                                            boolean z5 = a8Var8.getCheckView().a.q;
                                                            s9bVar2.n = z4;
                                                            s9bVar2.o = z5;
                                                            s9bVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (vmaVar2 != null && (s9bVar3 = vmaVar2.s) != null) {
                                                            boolean z6 = a8Var9.getCheckView().a.q;
                                                            boolean z7 = a8Var8.getCheckView().a.q;
                                                            s9bVar3.n = z6;
                                                            s9bVar3.o = z7;
                                                            s9bVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        ymaVar.A1(a8Var7, a8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                s9b s9bVar2;
                                                s9b s9bVar3;
                                                byte b3 = r4;
                                                a8 a8Var8 = a8Var7;
                                                a8 a8Var9 = a8Var6;
                                                vma vmaVar2 = vmaVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (vmaVar2 != null && (s9bVar2 = vmaVar2.s) != null) {
                                                            boolean z4 = a8Var9.getCheckView().a.q;
                                                            boolean z5 = a8Var8.getCheckView().a.q;
                                                            s9bVar2.n = z4;
                                                            s9bVar2.o = z5;
                                                            s9bVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (vmaVar2 != null && (s9bVar3 = vmaVar2.s) != null) {
                                                            boolean z6 = a8Var9.getCheckView().a.q;
                                                            boolean z7 = a8Var8.getCheckView().a.q;
                                                            s9bVar3.n = z6;
                                                            s9bVar3.o = z7;
                                                            s9bVar3.d(true);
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
                            public final yma b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b2 = r5;
                                final vma vmaVar = v1;
                                final a8 a8Var6 = H6;
                                final a8 a8Var7 = H7;
                                yma ymaVar = this.b;
                                switch (b2) {
                                    case 0:
                                        ymaVar.A1(a8Var7, a8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                s9b s9bVar2;
                                                s9b s9bVar3;
                                                byte b3 = r4;
                                                a8 a8Var8 = a8Var6;
                                                a8 a8Var9 = a8Var7;
                                                vma vmaVar2 = vmaVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (vmaVar2 != null && (s9bVar2 = vmaVar2.s) != null) {
                                                            boolean z4 = a8Var9.getCheckView().a.q;
                                                            boolean z5 = a8Var8.getCheckView().a.q;
                                                            s9bVar2.n = z4;
                                                            s9bVar2.o = z5;
                                                            s9bVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (vmaVar2 != null && (s9bVar3 = vmaVar2.s) != null) {
                                                            boolean z6 = a8Var9.getCheckView().a.q;
                                                            boolean z7 = a8Var8.getCheckView().a.q;
                                                            s9bVar3.n = z6;
                                                            s9bVar3.o = z7;
                                                            s9bVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        ymaVar.A1(a8Var7, a8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                s9b s9bVar2;
                                                s9b s9bVar3;
                                                byte b3 = r4;
                                                a8 a8Var8 = a8Var7;
                                                a8 a8Var9 = a8Var6;
                                                vma vmaVar2 = vmaVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (vmaVar2 != null && (s9bVar2 = vmaVar2.s) != null) {
                                                            boolean z4 = a8Var9.getCheckView().a.q;
                                                            boolean z5 = a8Var8.getCheckView().a.q;
                                                            s9bVar2.n = z4;
                                                            s9bVar2.o = z5;
                                                            s9bVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (vmaVar2 != null && (s9bVar3 = vmaVar2.s) != null) {
                                                            boolean z6 = a8Var9.getCheckView().a.q;
                                                            boolean z7 = a8Var8.getCheckView().a.q;
                                                            s9bVar3.n = z6;
                                                            s9bVar3.o = z7;
                                                            s9bVar3.d(true);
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
                    byte b2 = nmaVarArr[0].q;
                    if (b2 != 0 && b2 != r15) {
                        z = false;
                    } else {
                        z = r15;
                    }
                    H6.setChecked(z);
                    byte b3 = nmaVarArr[0].q;
                    if (b3 != 0 && b3 != 2) {
                        z2 = false;
                    } else {
                        z2 = r15;
                    }
                    H7.setChecked(z2);
                    H6.setOnClickListener(new View.OnClickListener(this) {
                        public final yma b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b4 = r4;
                            final a8 a8Var6 = H7;
                            final a8 a8Var7 = H6;
                            final yma ymaVar = this.b;
                            switch (b4) {
                                case 0:
                                    ymaVar.A1(a8Var7, a8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            a8 a8Var8 = a8Var6;
                                            a8 a8Var9 = a8Var7;
                                            yma ymaVar2 = ymaVar;
                                            switch (b5) {
                                                case 0:
                                                    ymaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    ymaVar2.x();
                                                    return;
                                                default:
                                                    ymaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    ymaVar2.x();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    ymaVar.A1(a8Var7, a8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            a8 a8Var8 = a8Var7;
                                            a8 a8Var9 = a8Var6;
                                            yma ymaVar2 = ymaVar;
                                            switch (b5) {
                                                case 0:
                                                    ymaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    ymaVar2.x();
                                                    return;
                                                default:
                                                    ymaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    ymaVar2.x();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                            }
                        }
                    });
                    H7.setOnClickListener(new View.OnClickListener(this) {
                        public final yma b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b4 = r15;
                            final a8 a8Var6 = H6;
                            final a8 a8Var7 = H7;
                            final yma ymaVar = this.b;
                            switch (b4) {
                                case 0:
                                    ymaVar.A1(a8Var7, a8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            a8 a8Var8 = a8Var6;
                                            a8 a8Var9 = a8Var7;
                                            yma ymaVar2 = ymaVar;
                                            switch (b5) {
                                                case 0:
                                                    ymaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    ymaVar2.x();
                                                    return;
                                                default:
                                                    ymaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    ymaVar2.x();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    ymaVar.A1(a8Var7, a8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            a8 a8Var8 = a8Var7;
                                            a8 a8Var9 = a8Var6;
                                            yma ymaVar2 = ymaVar;
                                            switch (b5) {
                                                case 0:
                                                    ymaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    ymaVar2.x();
                                                    return;
                                                default:
                                                    ymaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    ymaVar2.x();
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
        tla[] tlaVarArr = this.n0;
        tla tlaVar = tlaVarArr[1];
        float f2 = 0.0f;
        if (tlaVar != null && tlaVar.F == 11) {
            f2 = 0.0f + f;
        }
        int i = 0;
        tla tlaVar2 = tlaVarArr[0];
        if (tlaVar2 != null && tlaVar2.F == 11) {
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

    public final void L(int i, ra9 ra9Var, boolean z) {
        yla ylaVar;
        ArrayList arrayList = this.w1[i].e;
        int K0 = ((e76) ra9Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    if (K0 <= ((yla) arrayList.get(i2)).b) {
                        ylaVar = (yla) arrayList.get(i2);
                        break;
                    }
                    i2++;
                } else {
                    ylaVar = null;
                    break;
                }
            }
            if (ylaVar == null) {
                ylaVar = (yla) b00.g(1, arrayList);
            }
            if (ylaVar != null) {
                v0(i, ylaVar.d, ylaVar.b + 1, z);
            }
        }
    }

    public final void L0() {
        s9b s9bVar;
        s9b s9bVar2;
        this.K1.a();
        ila ilaVar = this.f0;
        if (ilaVar != null && (s9bVar2 = ilaVar.s) != null && s9bVar2 != null) {
            s9bVar2.z(ilaVar.w);
        }
        uja ujaVar = this.h0;
        if (ujaVar != null && (s9bVar = ujaVar.s) != null && s9bVar != null) {
            s9bVar.z(ujaVar.w);
        }
        for (xma xmaVar : this.m2.values()) {
            wma wmaVar = xmaVar.c;
            s9b s9bVar3 = wmaVar.s;
            if (s9bVar3 != null && s9bVar3 != null) {
                s9bVar3.z(wmaVar.w);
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
        tla tlaVar = this.n0[1];
        if (tlaVar == null || tlaVar.F != 11) {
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
        scaleX.scaleY(f3).withEndAction(new x68((byte) 12, this, z)).setDuration(420L).setInterpolator(v43.h).start();
    }

    public final void M() {
        tla[] tlaVarArr;
        tla tlaVar;
        boolean z;
        int i;
        xa9 adapter;
        if (this.r1) {
            int i2 = 0;
            while (true) {
                tlaVarArr = this.n0;
                if (i2 < tlaVarArr.length) {
                    tlaVar = tlaVarArr[i2];
                    if (tlaVar.F == this.s1) {
                        break;
                    }
                    i2++;
                } else {
                    tlaVar = null;
                    break;
                }
            }
            if (tlaVar != null) {
                boolean j0 = j0(tlaVar.F);
                float f = this.q1;
                float f2 = 1.0f;
                int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                nma[] nmaVarArr = this.w1;
                if (i3 == 0) {
                    this.r1 = false;
                    int i4 = this.t1;
                    int[] iArr = this.p1;
                    iArr[j0 ? 1 : 0] = i4;
                    if (!j0) {
                        qia.A(i4);
                    } else if (W(tlaVar.F) >= 5) {
                        qia.E(this.t1);
                    }
                    for (int i5 = 0; i5 < tlaVarArr.length; i5++) {
                        tla tlaVar2 = tlaVarArr[i5];
                        if (tlaVar2 != null && tlaVar2.h != null && (((i = tlaVar2.F) == 0 || j0(i)) && (adapter = tlaVarArr[i5].h.getAdapter()) != null)) {
                            int b = adapter.b();
                            if (i5 == 0) {
                                nmaVarArr[0].g(false);
                            }
                            tlaVarArr[i5].n.setVisibility(8);
                            tlaVarArr[i5].x.x1(iArr[j0 ? 1 : 0]);
                            tlaVarArr[i5].h.c0();
                            tlaVarArr[i5].h.invalidate();
                            if (adapter.b() == b) {
                                hl.W3(tlaVarArr[i5].h);
                            } else {
                                adapter.f();
                            }
                        }
                    }
                    if (this.s >= 0) {
                        for (int i6 = 0; i6 < tlaVarArr.length; i6++) {
                            tla tlaVar3 = tlaVarArr[i6];
                            if (tlaVar3.F == this.s1) {
                                View m = tlaVar3.r.m(this.s);
                                if (m != null) {
                                    this.w = m.getTop();
                                }
                                tla tlaVar4 = tlaVarArr[i6];
                                tlaVar4.x.g1(this.s, (-tlaVar4.h.getPaddingTop()) + this.w);
                            }
                        }
                        return;
                    }
                    e1();
                } else if (f == 0.0f) {
                    this.r1 = false;
                    if (this.s1 == 0) {
                        nmaVarArr[0].g(false);
                    }
                    tlaVar.n.setVisibility(8);
                    tlaVar.h.invalidate();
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
                    ofFloat.addUpdateListener(new uka(this, tlaVar, (byte) 0));
                    ofFloat.addListener(new hq1(this, z, j0 ? 1 : 0, tlaVar));
                    ofFloat.setInterpolator(v43.f);
                    ofFloat.setDuration(200L);
                    ofFloat.start();
                }
            }
        }
    }

    public final void M0(int i, View view, a77 a77Var, int i2) {
        TLRPC.WebPage webPage;
        String str;
        char c;
        int i3;
        int i4;
        boolean z;
        if (a77Var != null && !this.r1) {
            zja zjaVar = this.c0;
            if (zjaVar == null || !zjaVar.f) {
                int i5 = 0;
                boolean z2 = false;
                boolean z3 = false;
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = false;
                i5 = 0;
                String str2 = null;
                s9b s9bVar = null;
                if (this.F1) {
                    int i6 = 8;
                    if (i2 != 8 || p()) {
                        if (a77.B0(a77Var.k) == this.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        SparseArray[] sparseArrayArr = this.c1;
                        if (sparseArrayArr[c].indexOfKey(a77Var.e1()) >= 0) {
                            sparseArrayArr[c].remove(a77Var.e1());
                            if (!a77Var.s(null, false)) {
                                this.d1--;
                            }
                        } else {
                            if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                                sparseArrayArr[c].put(a77Var.e1(), a77Var);
                                if (!a77Var.s(null, false)) {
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
                        if (view instanceof sia) {
                            sia siaVar = (sia) view;
                            if (sparseArrayArr[c].indexOfKey(a77Var.e1()) >= 0) {
                                z2 = true;
                            }
                            siaVar.b(z2, true);
                        } else if (view instanceof dna) {
                            dna dnaVar = (dna) view;
                            if (sparseArrayArr[c].indexOfKey(a77Var.e1()) >= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            dnaVar.b(0, z, true);
                        } else if (view instanceof via) {
                            via viaVar = (via) view;
                            if (sparseArrayArr[c].indexOfKey(a77Var.e1()) >= 0) {
                                z3 = true;
                            }
                            viaVar.f(z3, true);
                        } else if (view instanceof oia) {
                            oia oiaVar = (oia) view;
                            if (sparseArrayArr[c].indexOfKey(a77Var.e1()) >= 0) {
                                z4 = true;
                            }
                            oiaVar.e(z4, true);
                        } else if (view instanceof gx2) {
                            gx2 gx2Var = (gx2) view;
                            if (sparseArrayArr[c].indexOfKey(a77Var.e1()) >= 0) {
                                z5 = true;
                            }
                            gx2Var.c(z5, true);
                        } else if (view instanceof cna) {
                            cna cnaVar = (cna) view;
                            if (sparseArrayArr[c].indexOfKey(a77Var.e1()) >= 0) {
                                z6 = true;
                            }
                            cnaVar.i(z6, true);
                        }
                    } else {
                        return;
                    }
                } else {
                    fka fkaVar = this.u1;
                    nma[] nmaVarArr = this.w1;
                    e eVar = this.y1;
                    if (i2 == 0) {
                        nma nmaVar = nmaVarArr[i2];
                        int i7 = i - nmaVar.m;
                        if (i7 >= 0 && i7 < nmaVar.a.size()) {
                            PhotoViewer.r0().T1(null, eVar, null);
                            PhotoViewer.r0().n1(nmaVarArr[i2].a, i7, this.m1, this.f1, this.G, fkaVar);
                        }
                    } else if (i2 != 2 && i2 != 4) {
                        if (i2 == 5) {
                            PhotoViewer.r0().T1(null, eVar, null);
                            int indexOf = nmaVarArr[i2].a.indexOf(a77Var);
                            if (indexOf < 0) {
                                PhotoViewer.r0().n1(se4.u(a77Var), 0, 0L, 0L, 0L, fkaVar);
                            } else {
                                PhotoViewer.r0().n1(nmaVarArr[i2].a, indexOf, this.m1, this.f1, this.G, fkaVar);
                            }
                        } else if (i2 == 1) {
                            if (view instanceof sia) {
                                sia siaVar2 = (sia) view;
                                TLRPC.Document F0 = a77Var.F0();
                                if (siaVar2.H) {
                                    if (a77Var.x()) {
                                        PhotoViewer.r0().T1(null, eVar, null);
                                        int indexOf2 = nmaVarArr[i2].a.indexOf(a77Var);
                                        if (indexOf2 < 0) {
                                            PhotoViewer.r0().n1(se4.u(a77Var), 0, 0L, 0L, 0L, fkaVar);
                                            return;
                                        }
                                        PhotoViewer.r0().n1(nmaVarArr[i2].a, indexOf2, this.m1, this.f1, this.G, fkaVar);
                                        return;
                                    }
                                    hl.r2(a77Var, eVar.getParentActivity(), eVar);
                                } else if (!siaVar2.G) {
                                    a77 message = siaVar2.getMessage();
                                    message.P = true;
                                    eVar.getFileLoader().Y(F0, message, 0, 0);
                                    siaVar2.f(true);
                                } else {
                                    eVar.getFileLoader().g(F0);
                                    siaVar2.f(true);
                                }
                            }
                        } else if (i2 == 3) {
                            try {
                                if (a77.n1(a77Var.k) != null) {
                                    webPage = a77.n1(a77Var.k).webpage;
                                } else {
                                    webPage = null;
                                }
                                if (webPage != null && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                                    if (webPage.cached_page != null) {
                                        LaunchActivity launchActivity = LaunchActivity.H1;
                                        if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(a77Var) == null) {
                                            eVar.createArticleViewer(false).L(a77Var, null, null, null);
                                            return;
                                        }
                                        return;
                                    }
                                    String str3 = webPage.embed_url;
                                    if (str3 != null && str3.length() != 0) {
                                        uv3.J0(eVar, a77Var, this.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                        return;
                                    }
                                    str = webPage.url;
                                } else {
                                    str = null;
                                }
                                if (str == null) {
                                    ArrayList arrayList = ((via) view).F;
                                    if (arrayList.size() > 0) {
                                        str2 = ((CharSequence) arrayList.get(0)).toString();
                                    }
                                    str = str2;
                                }
                                if (str != null) {
                                    Y0(str);
                                }
                            } catch (Exception e) {
                                ed4.g(e, true);
                            }
                        } else if (j0(i2)) {
                            vma v1 = v1(i2);
                            if (v1 != null) {
                                s9bVar = v1.s;
                            }
                            if (s9bVar != null) {
                                jgb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                                Context context = getContext();
                                int e1 = a77Var.e1();
                                hab a = hab.a(this.n0[0].h);
                                a.e = new pi9(s9bVar, (byte) 28);
                                if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                                    i5 = hl.M(68.0f);
                                }
                                a.s += i5;
                                orCreateStoryViewer.G(context, e1, s9bVar, a);
                            } else {
                                return;
                            }
                        }
                    } else if (view instanceof oia) {
                        ((oia) view).a();
                    }
                }
                E1();
            }
        }
    }

    public final void M1() {
        boolean z;
        int i;
        s9b s9bVar;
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
                    a77 a77Var = (a77) sparseArrayArr[0].valueAt(i3);
                    ila ilaVar = this.f0;
                    if (ilaVar != null && (s9bVar = ilaVar.s) != null && !s9bVar.m(a77Var.e1())) {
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
            if (!hl.P1() && org.telegram.messenger.a.b.getResources().getConfiguration().orientation == 2) {
                this.D0.setTextSize(18);
            } else {
                this.D0.setTextSize(20);
            }
        }
        if (i == 0) {
            this.K.f();
        }
    }

    public final boolean N0(a77 a77Var, View view, int i, boolean z) {
        zja zjaVar;
        char c;
        int i2;
        int i3;
        final TL_stories.StoryItem storyItem;
        ila ilaVar;
        s9b s9bVar;
        if (!this.F1) {
            e eVar = this.y1;
            if (eVar.getParentActivity() != null && a77Var != null && ((zjaVar = this.c0) == null || !zjaVar.f)) {
                hl.u1(eVar.getParentActivity().getCurrentFocus());
                long j = this.m1;
                int i4 = 8;
                if (z && ((t0(getClosestTab()) || getClosestTab() == 8) && !this.F1)) {
                    if (view instanceof cna) {
                        cna cnaVar = (cna) view;
                        cnaVar.k(cnaVar.r, cnaVar.n, true);
                    }
                    TL_stories.StoryItem storyItem2 = a77Var.l;
                    if (storyItem2 != null) {
                        HashSet hashSet = new HashSet();
                        ArrayList<Integer> arrayList = storyItem2.albums;
                        if (arrayList != null) {
                            hashSet.addAll(arrayList);
                        }
                        boolean t0 = t0(getClosestTab());
                        jw5 L = jw5.L(eVar, view);
                        jw5 M = L.M();
                        M.b(2131231246, xd6.M0(2131753741, null), new xn1(L, (byte) 0), false);
                        M.k();
                        jw5.e(M, getStoriesController().A(j, true), hashSet, true, new oq9(this, storyItem2, L, (byte) 20), new ku0(this, hashSet, storyItem2, L, (byte) 21));
                        L.b(2131231772, xd6.M0(2131744454, null), new b10(L, M, (byte) 12), false);
                        L.k();
                        yma ymaVar = this;
                        L.b(2131232365, xd6.M0(2131744438, null), new lja(ymaVar, a77Var, view, i, (byte) 0), false);
                        if (t0) {
                            int s1 = ymaVar.s1(ymaVar.getClosestTab());
                            String v = ymaVar.getStoriesController().v(s1, j);
                            L.b(2131232800, xd6.M0(2131744439, null), new cja(ymaVar, s1, (byte) 4), false);
                            String M0 = xd6.M0(2131744440, null);
                            lja ljaVar = new lja((byte) 1, s1, v, this, storyItem2);
                            ymaVar = this;
                            storyItem = storyItem2;
                            L.b(2131232337, M0, ljaVar, false);
                        } else {
                            storyItem = storyItem2;
                            if (ymaVar.getClosestTab() == 8 && (ilaVar = ymaVar.f0) != null && (s9bVar = ilaVar.s) != null) {
                                if (s9bVar.m(storyItem.id)) {
                                    L.b(2131231007, xd6.M0(2131744436, null), new Runnable(ymaVar) {
                                        public final yma b;

                                        {
                                            this.b = ymaVar;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            TL_stories.StoryItem storyItem3 = storyItem;
                                            yma ymaVar2 = this.b;
                                            switch (b) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ymaVar2.I1, ymaVar2.getContext());
                                                    String M02 = xd6.M0(2131751444, null);
                                                    id idVar = alertDialog$Builder.a;
                                                    idVar.S = M02;
                                                    idVar.U = xd6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(xd6.M0(2131751555, null), new oja(ymaVar2, storyItem3));
                                                    alertDialog$Builder.g(xd6.M0(2131752562, null), new qja((byte) 0));
                                                    idVar.show();
                                                    idVar.h();
                                                    return;
                                                case 1:
                                                    ymaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                    return;
                                                case 2:
                                                    ymaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                    return;
                                                default:
                                                    ymaVar2.C0(storyItem3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                } else {
                                    L.b(2131231003, xd6.M0(2131744441, null), new Runnable(ymaVar) {
                                        public final yma b;

                                        {
                                            this.b = ymaVar;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            TL_stories.StoryItem storyItem3 = storyItem;
                                            yma ymaVar2 = this.b;
                                            switch (b) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ymaVar2.I1, ymaVar2.getContext());
                                                    String M02 = xd6.M0(2131751444, null);
                                                    id idVar = alertDialog$Builder.a;
                                                    idVar.S = M02;
                                                    idVar.U = xd6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(xd6.M0(2131751555, null), new oja(ymaVar2, storyItem3));
                                                    alertDialog$Builder.g(xd6.M0(2131752562, null), new qja((byte) 0));
                                                    idVar.show();
                                                    idVar.h();
                                                    return;
                                                case 1:
                                                    ymaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                    return;
                                                case 2:
                                                    ymaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                    return;
                                                default:
                                                    ymaVar2.C0(storyItem3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                }
                            }
                            L.b(2131232059, xd6.M0(2131744446, null), new Runnable(ymaVar) {
                                public final yma b;

                                {
                                    this.b = ymaVar;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    TL_stories.StoryItem storyItem3 = storyItem;
                                    yma ymaVar2 = this.b;
                                    switch (b) {
                                        case 0:
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ymaVar2.I1, ymaVar2.getContext());
                                            String M02 = xd6.M0(2131751444, null);
                                            id idVar = alertDialog$Builder.a;
                                            idVar.S = M02;
                                            idVar.U = xd6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                            alertDialog$Builder.j(xd6.M0(2131751555, null), new oja(ymaVar2, storyItem3));
                                            alertDialog$Builder.g(xd6.M0(2131752562, null), new qja((byte) 0));
                                            idVar.show();
                                            idVar.h();
                                            return;
                                        case 1:
                                            ymaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                            return;
                                        case 2:
                                            ymaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                            return;
                                        default:
                                            ymaVar2.C0(storyItem3);
                                            return;
                                    }
                                }
                            }, false);
                        }
                        L.b(2131232116, xd6.M0(2131751555, null), new Runnable(ymaVar) {
                            public final yma b;

                            {
                                this.b = ymaVar;
                            }

                            @Override
                            public final void run() {
                                byte b = r3;
                                TL_stories.StoryItem storyItem3 = storyItem;
                                yma ymaVar2 = this.b;
                                switch (b) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ymaVar2.I1, ymaVar2.getContext());
                                        String M02 = xd6.M0(2131751444, null);
                                        id idVar = alertDialog$Builder.a;
                                        idVar.S = M02;
                                        idVar.U = xd6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(xd6.M0(2131751555, null), new oja(ymaVar2, storyItem3));
                                        alertDialog$Builder.g(xd6.M0(2131752562, null), new qja((byte) 0));
                                        idVar.show();
                                        idVar.h();
                                        return;
                                    case 1:
                                        ymaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                        return;
                                    case 2:
                                        ymaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                        return;
                                    default:
                                        ymaVar2.C0(storyItem3);
                                        return;
                                }
                            }
                        }, true);
                        L.i = (byte) 3;
                        L.u = true;
                        L.v = true;
                        L.Q = true;
                        L.R = (byte) 3;
                        Point point = hl.q;
                        int min = Math.min((int) (Math.min(point.x, point.y) * 0.6777f), (int) (((Math.max(point.x, point.y) * 0.4333f) * 3.0f) / 4.0f));
                        L.S = min;
                        L.T = (min << 2) / 3;
                        L.t = true;
                        L.a0 = true;
                        L.h0 = true;
                        L.c0();
                        return true;
                    }
                } else {
                    if (a77.B0(a77Var.k) == j) {
                        c = 0;
                    } else {
                        c = 1;
                    }
                    SparseArray[] sparseArrayArr = this.c1;
                    sparseArrayArr[c].put(a77Var.e1(), a77Var);
                    if (!a77Var.s(null, false)) {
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
                            i3 = 0;
                        } else {
                            i3 = 8;
                        }
                        r7Var.setVisibility(i3);
                    }
                    r7 r7Var2 = this.w0;
                    if (r7Var2 != null) {
                        if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14) {
                            i4 = 0;
                        }
                        r7Var2.setVisibility(i4);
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
                        hl.y(view2);
                        arrayList2.add(ObjectAnimator.ofFloat(view2, View.SCALE_Y, 0.1f, 1.0f));
                        i5++;
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    this.e1 = false;
                    if (view instanceof sia) {
                        ((sia) view).b(true, true);
                    } else if (view instanceof dna) {
                        ((dna) view).b(i, true, true);
                    } else if (view instanceof via) {
                        ((via) view).f(true, true);
                    } else if (view instanceof oia) {
                        ((oia) view).e(true, true);
                    } else if (view instanceof gx2) {
                        ((gx2) view).c(true, true);
                    } else if (view instanceof cna) {
                        ((cna) view).i(true, true);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yma.N1(boolean):void");
    }

    public final String O(boolean z) {
        int i;
        int i2;
        TLRPC.MessageMedia messageMedia;
        vja vjaVar;
        if (!l0()) {
            return xd6.M0(2131752990, null);
        }
        if (z && (vjaVar = this.a0) != null) {
            return vjaVar.getBotPreviewsSubtitle();
        }
        ila ilaVar = this.f0;
        if (ilaVar != null && ilaVar.s != null) {
            i = 0;
            i2 = 0;
            for (int i3 = 0; i3 < ilaVar.s.i.size(); i3++) {
                a77 a77Var = (a77) ilaVar.s.i.get(i3);
                TL_stories.StoryItem storyItem = a77Var.l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    if (a77.J4(messageMedia.document)) {
                        i2++;
                    } else if (a77Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        } else {
            i = 0;
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return xd6.M0(2131752990, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(xd6.G(i, "Images", new Object[0]));
        }
        if (i2 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(xd6.G(i2, "Videos", new Object[0]));
        }
        return sb.toString();
    }

    public boolean O0(TLRPC.ChatParticipant chatParticipant, boolean z, View view) {
        return false;
    }

    public final Boolean O1(View view, View view2) {
        if (!this.r1) {
            tla[] tlaVarArr = this.n0;
            boolean z = false;
            tla tlaVar = tlaVarArr[0];
            if (tlaVar != null) {
                int i = tlaVar.F;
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
                        qia.A(R);
                    } else if (W(tlaVarArr[0].F) >= 5 || t0(tlaVarArr[0].F)) {
                        qia.E(R);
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

    public final tla P(int i) {
        int i2 = 0;
        while (true) {
            tla[] tlaVarArr = this.n0;
            if (i2 < tlaVarArr.length) {
                tla tlaVar = tlaVarArr[i2];
                if (tlaVar != null && tlaVar.F == i) {
                    return tlaVar;
                }
                i2++;
            } else {
                return null;
            }
        }
    }

    public final void P0(float f) {
        tla tlaVar;
        int i;
        int i2;
        tla tlaVar2;
        int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        tla[] tlaVarArr = this.n0;
        if (i3 != 0 || tlaVarArr[1].getVisibility() == 0) {
            if (this.k1) {
                tlaVarArr[0].setTranslationX((-f) * tlaVar2.getMeasuredWidth());
                tlaVarArr[1].setTranslationX(tlaVarArr[0].getMeasuredWidth() - (tlaVarArr[0].getMeasuredWidth() * f));
            } else {
                tlaVarArr[0].setTranslationX(tlaVar.getMeasuredWidth() * f);
                tlaVarArr[1].setTranslationX((tlaVarArr[0].getMeasuredWidth() * f) - tlaVarArr[0].getMeasuredWidth());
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
                tla tlaVar3 = tlaVarArr[0];
                tlaVarArr[0] = tlaVarArr[1];
                tlaVarArr[1] = tlaVar3;
                tlaVar3.setVisibility(8);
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
            tla[] tlaVarArr = this.n0;
            boolean z = false;
            tla tlaVar = tlaVarArr[0];
            if (tlaVar != null) {
                if (!this.n1 || !j0(tlaVar.F)) {
                    int i = tlaVarArr[0].F;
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
                            qia.A(R);
                        } else if (W(tlaVarArr[0].F) >= 5 || t0(tlaVarArr[0].F)) {
                            qia.E(R);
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
            i = hl.M(52.0f);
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
        tma tmaVar = this.h0.x;
        if (tmaVar != null) {
            if (z && getClosestTab() == 9) {
                z4 = true;
            } else {
                z4 = false;
            }
            tmaVar.b(z4);
        }
        tma tmaVar2 = this.f0.x;
        if (tmaVar2 != null) {
            if (z && getClosestTab() == 8) {
                z3 = true;
            } else {
                z3 = false;
            }
            tmaVar2.b(z3);
        }
        for (xma xmaVar : this.m2.values()) {
            wma wmaVar = xmaVar.c;
            if (wmaVar.s != null) {
                tma tmaVar3 = wmaVar.x;
                if (z && getClosestTab() == xmaVar.a) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                tmaVar3.b(z2);
            }
        }
        r7 r7Var = this.q0;
        if (r7Var != null) {
            ska skaVar = this.M0;
            if (skaVar != null && skaVar.a() && getSelectedTab() == 11) {
                i = 2131745588;
            } else {
                i = 2131745556;
            }
            r7Var.setSearchFieldHint(xd6.M0(i, null));
        }
        C();
        B(true, true);
    }

    public final int T(int i) {
        int i2;
        int i3 = this.d2 + this.e2;
        int X = X(i) + hl.M(54.0f) + i3 + this.p2;
        if (i == 9) {
            i2 = hl.M(64.0f);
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
        tla[] tlaVarArr = this.n0;
        tla tlaVar = tlaVarArr[1];
        if (tlaVar != null && f0(tlaVar.F)) {
            f2 = 0.0f + f;
        }
        tla tlaVar2 = tlaVarArr[0];
        if (tlaVar2 != null && f0(tlaVar2.F)) {
            return (1.0f - f) + f2;
        }
        return f2;
    }

    public final void U0(int i, long j, e eVar) {
        new c6a(eVar, j, this.p1[1], new pw7(this, j, i, (byte) 1)).show();
    }

    public final float V(float f) {
        float f2 = 0.0f;
        if (k0()) {
            return 0.0f;
        }
        tla[] tlaVarArr = this.n0;
        tla tlaVar = tlaVarArr[1];
        if (tlaVar != null && p0(tlaVar.F) && tlaVarArr[1].F != 11) {
            f2 = 0.0f + f;
        }
        tla tlaVar2 = tlaVarArr[0];
        if (tlaVar2 != null && p0(tlaVar2.F) && tlaVarArr[0].F != 11) {
            return (1.0f - f) + f2;
        }
        return f2;
    }

    public final void V0(int i, long j, e eVar) {
        jj.s0(eVar, xd6.M0(2131751555, null), hl.T2(xd6.a0(null, null, 2131744444, getStoriesController().v(i, j))), xd6.M0(2131751555, null), true, new tb2(this, j, i, (byte) 5));
    }

    public final int W(int i) {
        vma v1;
        s9b s9bVar;
        if (j0(i) && (v1 = v1(i)) != null && (s9bVar = v1.s) != null) {
            return s9bVar.g();
        }
        return 0;
    }

    public final void W0(int i, long j, e eVar) {
        String v = getStoriesController().v(i, j);
        Context context = eVar.getContext();
        trb resourceProvider = eVar.getResourceProvider();
        lf lfVar = new lf(this, j, i, (byte) 6);
        Pattern pattern = jj.a;
        jj.O(context, eVar, xd6.M0(2131744431, null), xd6.M0(2131744430, null), xd6.M0(2131744429, null), v, 12, xd6.M0(2131745997, null), resourceProvider, lfVar);
    }

    public final int X(int i) {
        float f;
        zja zjaVar = this.c0;
        if (zjaVar != null && (t0(i) || i == 8)) {
            f = zjaVar.getVisibilityFactor() * hl.M(40.0f);
        } else {
            f = 0.0f;
        }
        return (int) f;
    }

    public final void X0(int i, boolean z) {
        tla[] tlaVarArr = this.n0;
        if (tlaVarArr[0].F == i) {
            return;
        }
        tla tlaVar = tlaVarArr[1];
        tlaVar.F = i;
        tlaVar.setVisibility(0);
        g0();
        z1(true);
        this.k1 = z;
        S0();
        j(!p0(i));
        G1(true);
    }

    public final void Y0(String str) {
        boolean E3 = hl.E3(str);
        e eVar = this.y1;
        if (E3) {
            jj.n0(eVar, str, true, true);
        } else {
            n01.u(eVar.getParentActivity(), str);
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
            tla[] tlaVarArr = this.n0;
            if (i2 >= tlaVarArr.length) {
                break;
            }
            tla tlaVar = tlaVarArr[i2];
            if (tlaVar != null) {
                int i4 = tlaVar.F;
                if ((z && i == 8 && t0(i4)) || i4 == i) {
                    i3++;
                    width = tlaVarArr[i2].getTranslationX();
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
        ila ilaVar = this.f0;
        if (ilaVar != null && ilaVar.s != null) {
            e eVar = this.y1;
            if (z && arrayList.size() > eVar.getMessagesController().l4.y2.f()) {
                b00.v(xd6.G(eVar.getMessagesController().l4.y2.f(), "StoriesPinLimit", new Object[0]), e31.b0(eVar), 2131623982, 36);
                return;
            }
            s9b s9bVar = ilaVar.s;
            int i = s9bVar.c;
            ArrayList arrayList2 = s9bVar.g;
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
            if (arrayList3.size() > ef7.s1(i).l4.y2.f()) {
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
                    s9bVar.d(true);
                    TL_stories.TL_togglePinnedToTop tL_togglePinnedToTop = new TL_stories.TL_togglePinnedToTop();
                    tL_togglePinnedToTop.id.addAll(arrayList2);
                    tL_togglePinnedToTop.peer = ef7.s1(i).j1(s9bVar.d);
                    ConnectionsManager.getInstance(i).sendRequest(tL_togglePinnedToTop, new hf2((byte) 11));
                }
                z4 = z2;
            }
            if (z4) {
                b00.v(xd6.G(eVar.getMessagesController().l4.y2.f(), "StoriesPinLimit", new Object[0]), e31.b0(eVar), 2131623982, 36);
            } else if (z) {
                e31.b0(eVar).I(2131624055, hl.T2(xd6.G(arrayList.size(), "StoriesPinned", new Object[0])), xd6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
            } else {
                b00.v(xd6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), e31.b0(eVar), 2131624061, 36);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.Ci));
        hashSet.add(Integer.valueOf(xrb.d6));
        hashSet.add(Integer.valueOf(xrb.Ai));
        hashSet.add(Integer.valueOf(xrb.Bi));
        hashSet.add(Integer.valueOf(xrb.K6));
        hashSet.add(Integer.valueOf(xrb.J6));
        hashSet.add(Integer.valueOf(xrb.z6));
        hashSet.add(Integer.valueOf(xrb.sj));
        hashSet.add(Integer.valueOf(xrb.zi));
        hashSet.add(Integer.valueOf(xrb.A6));
        hashSet.add(Integer.valueOf(xrb.J7));
        hashSet.add(Integer.valueOf(xrb.Z8));
        hashSet.add(Integer.valueOf(xrb.X8));
        hashSet.add(Integer.valueOf(xrb.y6));
        hashSet.add(Integer.valueOf(xrb.m6));
        hashSet.add(Integer.valueOf(xrb.li));
        hashSet.add(Integer.valueOf(xrb.e7));
        hashSet.add(Integer.valueOf(xrb.f7));
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.x7));
        hashSet.add(Integer.valueOf(xrb.t7));
        hashSet.add(Integer.valueOf(xrb.w7));
        hashSet.add(Integer.valueOf(xrb.be));
        hashSet.add(Integer.valueOf(xrb.nd));
    }

    public final float b0(int i, boolean z) {
        float f = 0.0f;
        int i2 = 0;
        while (true) {
            tla[] tlaVarArr = this.n0;
            if (i2 < tlaVarArr.length) {
                tla tlaVar = tlaVarArr[i2];
                if (tlaVar != null) {
                    int i3 = tlaVar.F;
                    if ((z && i == 8 && t0(i3)) || i3 == i) {
                        f = (1.0f - Math.abs(tlaVarArr[i2].getTranslationX() / getWidth())) + f;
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
        tla tlaVar;
        vja vjaVar;
        int i2;
        int i3;
        int closestTab = getClosestTab();
        vka vkaVar = this.L0;
        SparseIntArray sparseIntArray = vkaVar.P;
        int i4 = vkaVar.n;
        int i5 = -1;
        if (z) {
            i = 1;
        } else {
            i = -1;
        }
        int i6 = sparseIntArray.get(i4 + i, -1);
        zja zjaVar = this.c0;
        if (zjaVar != null) {
            if (!t0(closestTab) && closestTab != 8) {
                if (t0(i6) || i6 == 8) {
                    i5 = zjaVar.getCurrentAlbumId();
                }
            } else {
                tmc tmcVar = zjaVar.b;
                SparseIntArray sparseIntArray2 = tmcVar.c0;
                int i7 = tmcVar.G;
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
                tla[] tlaVarArr = this.n0;
                tla tlaVar2 = tlaVarArr[0];
                if (tlaVar2 != null && tlaVar2.F == 13 && (vjaVar = this.a0) != null) {
                    uq0 uq0Var = vjaVar.n;
                    if (!z) {
                    }
                }
                tla tlaVar3 = tlaVarArr[0];
                wja wjaVar = this.b0;
                if (tlaVar3 != null && tlaVar3.F == 14 && wjaVar != null) {
                    uq0 uq0Var2 = wjaVar.h;
                    if (!z) {
                    }
                }
                if ((!this.F1 || (tlaVar = tlaVarArr[0]) == null || tlaVar.F != 13) && ((wjaVar == null || !wjaVar.g()) && (zjaVar == null || !zjaVar.f))) {
                    G1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    g0();
                    this.B1 = false;
                    this.A1 = true;
                    this.C1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    vkaVar.setEnabled(false);
                    tla tlaVar4 = tlaVarArr[1];
                    tlaVar4.F = i6;
                    tlaVar4.setVisibility(0);
                    this.k1 = z;
                    z1(true);
                    if (z) {
                        tlaVarArr[1].setTranslationX(tlaVarArr[0].getMeasuredWidth());
                    } else {
                        tlaVarArr[1].setTranslationX(-tlaVarArr[0].getMeasuredWidth());
                    }
                    T0(getTabProgress());
                    return true;
                }
            }
        }
        return false;
    }

    public final int c0(int i) {
        trb trbVar = this.I1;
        if (trbVar != null) {
            return trbVar.h(i);
        }
        return xrb.w0(null, i, false);
    }

    public final boolean d0() {
        if (this.y1.getConnectionsManager().getConnectionState() == 3) {
            return true;
        }
        return false;
    }

    public final void d1(xa9 xa9Var) {
        if (xa9Var instanceof sma) {
            ArrayList arrayList = this.H0;
            ArrayList arrayList2 = this.I0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
        } else if (xa9Var == this.P) {
            ArrayList arrayList3 = this.J0;
            ArrayList arrayList4 = this.K0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
        } else {
            hma hmaVar = this.Q;
            if (xa9Var == hmaVar) {
                hmaVar.r = null;
            }
        }
    }

    @Override
    public final void didReceivedNotification(int r42, int r43, java.lang.Object... r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yma.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        vka vkaVar = this.L0;
        if (vkaVar != null) {
            canvas.save();
            canvas.translate(vkaVar.getX(), vkaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        rka rkaVar = this.U0;
        if (rkaVar != null) {
            int i = rkaVar.U;
            if ((i == 3 || i == 1) && this.S0 == null) {
                canvas.save();
                canvas.translate(rkaVar.getX(), rkaVar.getY());
                rkaVar.setDrawOverlay(true);
                rkaVar.draw(canvas);
                rkaVar.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.c2 && (view instanceof tla) && this.g2 < this.e2) {
            canvas.save();
            canvas.clipRect(0, -this.g2, getWidth(), getHeight() + this.f2);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        } else if (view == this.U0 && this.S0 == null) {
            canvas.save();
            tla[] tlaVarArr = this.n0;
            float top = tlaVarArr[0].getTop();
            zja zjaVar = this.c0;
            if (zjaVar != null && ((i = tlaVarArr[0].F) == 8 || t0(i))) {
                top -= zjaVar.getVisualHeight();
            }
            canvas.clipRect(0.0f, top, view.getMeasuredWidth(), view.getMeasuredHeight() + top + hl.M(12.0f));
            boolean drawChild2 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild2;
        } else {
            return super.drawChild(canvas, view, j);
        }
    }

    public final void e(View view) {
        tla[] tlaVarArr = this.n0;
        addView(view, Math.max(indexOfChild(tlaVarArr[0]), indexOfChild(tlaVarArr[1])) + 1, rwe.e(-1, 0, 48));
        view.getLayoutParams().height = 0;
    }

    public final boolean e0() {
        SparseArray[] sparseArrayArr;
        a77 a77Var;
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
                if (num.intValue() > 0 && (a77Var = (a77) sparseArrayArr[i].get(num.intValue())) != null && (message = a77Var.k) != null && message.noforwards) {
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
            tla[] tlaVarArr = this.n0;
            if (i2 < tlaVarArr.length) {
                dka dkaVar = tlaVarArr[i2].h;
                if (dkaVar != null) {
                    int i3 = 0;
                    int i4 = 0;
                    for (int i5 = 0; i5 < dkaVar.getChildCount(); i5++) {
                        View childAt = dkaVar.getChildAt(i5);
                        if (childAt instanceof cna) {
                            cna cnaVar = (cna) childAt;
                            int messageId = cnaVar.getMessageId();
                            i4 = cnaVar.getTop();
                            i3 = messageId;
                        }
                        if (childAt instanceof sia) {
                            sia siaVar = (sia) childAt;
                            int e1 = siaVar.getMessage().e1();
                            i4 = siaVar.getTop();
                            i3 = e1;
                        }
                        if (childAt instanceof oia) {
                            oia oiaVar = (oia) childAt;
                            i3 = oiaVar.getMessage().e1();
                            i4 = oiaVar.getTop();
                        }
                        if (i3 != 0) {
                            break;
                        }
                    }
                    if (i3 != 0) {
                        int i6 = tlaVarArr[i2].F;
                        int i7 = -1;
                        if (j0(i6)) {
                            vma v1 = v1(i6);
                            if (v1 != null && v1.s != null) {
                                int i8 = 0;
                                while (true) {
                                    if (i8 >= v1.s.i.size()) {
                                        break;
                                    } else if (i3 == ((a77) v1.s.i.get(i8)).e1()) {
                                        i7 = i8;
                                        break;
                                    } else {
                                        i8++;
                                    }
                                }
                            }
                            i = i7;
                        } else if (i6 >= 0) {
                            nma[] nmaVarArr = this.w1;
                            if (i6 < nmaVarArr.length) {
                                int i9 = 0;
                                while (true) {
                                    if (i9 >= nmaVarArr[i6].a.size()) {
                                        break;
                                    } else if (i3 == ((a77) nmaVarArr[i6].a.get(i9)).e1()) {
                                        i7 = i9;
                                        break;
                                    } else {
                                        i9++;
                                    }
                                }
                                i = nmaVarArr[i6].m + i7;
                            }
                        }
                        if (i7 >= 0) {
                            ((e76) dkaVar.getLayoutManager()).g1(i, (-tlaVarArr[i2].h.getPaddingTop()) + i4);
                            if (this.r1) {
                                tla tlaVar = tlaVarArr[i2];
                                tlaVar.r.g1(i, (-tlaVar.h.getPaddingTop()) + i4);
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
                spannableStringBuilder.append((CharSequence) xd6.M0(2131746421, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.a2.setSpan(new gn2(2131231151, 0), 0, 1, 33);
                this.a2.append((CharSequence) "  ").append((CharSequence) xd6.M0(2131744458, null));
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
        vka vkaVar;
        if (!this.P1 && (vkaVar = this.L0) != null) {
            vkaVar.g(null, i, vkaVar.Q.get(i));
        }
    }

    public final void g(xla xlaVar, e eVar, long j, int i) {
        String K;
        if (j > 0) {
            K = jfc.p(ef7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j)));
        } else {
            K = gd2.K(ef7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j)), false);
        }
        if (K == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        uv6.v(sb, ef7.s1(eVar.getCurrentAccount()).N2, "/", K, "/a/");
        sb.append(i);
        String sb2 = sb.toString();
        xlaVar.Y(2131231764, new oq9(this, sb2, eVar, (byte) 19), xd6.M0(2131744437, null), false, true);
    }

    public final void g0() {
        hl.r(this.P0);
        fl1 fl1Var = this.N0;
        if (fl1Var.getTag() == null) {
            return;
        }
        fl1Var.setTag(null);
        AnimatorSet animatorSet = this.O0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.O0 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.O0 = animatorSet2;
        animatorSet2.setDuration(180L);
        this.O0.playTogether(ObjectAnimator.ofFloat(fl1Var, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(fl1Var, View.TRANSLATION_Y, (-hl.M(48.0f)) + this.R0));
        this.O0.setInterpolator(v43.g);
        this.O0.addListener(new yka(this, (byte) 0));
        this.O0.start();
    }

    public final void g1(float f, int i) {
        int i2;
        vka vkaVar = this.L0;
        if (vkaVar != null) {
            if (t0(i)) {
                i2 = 8;
            } else {
                i2 = i;
            }
            vkaVar.i(f, i2);
        }
        zja zjaVar = this.c0;
        if (zjaVar != null) {
            tmc tmcVar = zjaVar.b;
            if (t0(i)) {
                tmcVar.g(f, s1(i));
            } else if (i == 8) {
                tmcVar.g(f, 0);
            }
        }
    }

    public SparseArray<a77> getActionModeSelected() {
        return this.c1[0];
    }

    public float getBottomButtonStoriesVisibility() {
        tla tlaVar;
        tla tlaVar2;
        boolean z;
        boolean z2;
        s9b s9bVar;
        s9b s9bVar2;
        float f = 1.0f;
        tla[] tlaVarArr = this.n0;
        if (tlaVarArr != null && (tlaVar = tlaVarArr[0]) != null && (tlaVar2 = tlaVarArr[1]) != null && tlaVar.w != null && tlaVar2.w != null) {
            int i = tlaVar.F;
            int i2 = tlaVar2.F;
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
                float visibilityFactor = 1.0f - tlaVarArr[0].w.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - tlaVarArr[1].w.getVisibilityFactor();
                vma v1 = v1(tlaVarArr[0].F);
                if (i == 8 || (v1 != null && (s9bVar2 = v1.s) != null && s9bVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                vma v12 = v1(i2);
                if (i2 != 8 && (v12 == null || (s9bVar = v12.s) == null || s9bVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z2) {
                    f = visibilityFactor;
                }
                return hl.S1(visibilityFactor, f, Math.abs(tlaVarArr[0].getTranslationX() / tlaVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        tla[] tlaVarArr = this.n0;
        tla tlaVar = tlaVarArr[1];
        if (tlaVar != null && tlaVar.getVisibility() == 0) {
            if (this.j1 && !this.l1) {
                return tlaVarArr[1].F;
            }
            if (Math.abs(tlaVarArr[1].getTranslationX()) < tlaVarArr[1].getMeasuredWidth() / 2.0f) {
                return tlaVarArr[1].F;
            }
        }
        return getSelectedTab();
    }

    public ra9 getCurrentListView() {
        gla glaVar;
        tla tlaVar = this.n0[0];
        int i = tlaVar.F;
        if (i == 13) {
            return this.a0.getCurrentListView();
        }
        if (i == 14) {
            return this.b0.getCurrentListView();
        }
        if (i == 12 && (glaVar = this.W) != null) {
            return glaVar.a.A0;
        }
        return tlaVar.h;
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

    public s59 getSearchOptionsItem() {
        return this.v0;
    }

    public int getSelectedTab() {
        int currentTabId = this.L0.getCurrentTabId();
        zja zjaVar = this.c0;
        if (zjaVar != null && currentTabId == 8) {
            int currentAlbumId = zjaVar.getCurrentAlbumId();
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
            tla[] tlaVarArr = this.n0;
            if (i < tlaVarArr.length) {
                tla tlaVar = tlaVarArr[i];
                if (tlaVar != null) {
                    f = ((1.0f - Math.abs(tlaVar.getTranslationX() / getWidth())) * tlaVar.F) + f;
                }
                i++;
            } else {
                return f;
            }
        }
    }

    public ArrayList<xsb> getThemeDescriptions() {
        ArrayList<xsb> arrayList = new ArrayList<>();
        arrayList.add(new xsb(this.D0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.z6));
        int i = xrb.z8;
        arrayList.add(new xsb(this.o0, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        r7 r7Var = this.x0;
        if (r7Var != null) {
            arrayList.add(new xsb(r7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        }
        r7 r7Var2 = this.w0;
        if (r7Var2 != null) {
            arrayList.add(new xsb(r7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        }
        Drawable[] drawableArr = {this.G0};
        int i2 = xrb.y8;
        ImageView imageView = this.F0;
        arrayList.add(new xsb(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (wsb) null, i2));
        arrayList.add(new xsb(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(this.E0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.d6));
        arrayList.add(new xsb(this.L0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (wsb) null, xrb.xi));
        vka vkaVar = this.L0;
        arrayList.add(new xsb(vkaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.wi));
        arrayList.add(new xsb(vkaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.vi));
        arrayList.add(new xsb(vkaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.yi));
        rka rkaVar = this.U0;
        if (rkaVar != null) {
            arrayList.add(new xsb(rkaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (wsb) null, xrb.v7));
            arrayList.add(new xsb(rkaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (wsb) null, xrb.u7));
            arrayList.add(new xsb(rkaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (wsb) null, xrb.y7));
            arrayList.add(new xsb(rkaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (wsb) null, xrb.A7));
        }
        final int i3 = 0;
        while (true) {
            tla[] tlaVarArr = this.n0;
            if (i3 < tlaVarArr.length) {
                wsb wsbVar = new wsb() {
                    @Override
                    public final void b() {
                        tla[] tlaVarArr2 = yma.this.n0;
                        int i4 = i3;
                        dka dkaVar = tlaVarArr2[i4].h;
                        if (dkaVar != null) {
                            int childCount = dkaVar.getChildCount();
                            for (int i5 = 0; i5 < childCount; i5++) {
                                View childAt = tlaVarArr2[i4].h.getChildAt(i5);
                                if (childAt instanceof dna) {
                                    dna dnaVar = (dna) childAt;
                                    for (int i6 = 0; i6 < 6; i6++) {
                                        dnaVar.a[i6].e.invalidate();
                                    }
                                } else if (childAt instanceof qy8) {
                                    ((qy8) childAt).C(0);
                                } else if (childAt instanceof tec) {
                                    ((tec) childAt).i(0);
                                }
                            }
                        }
                    }

                    @Override
                    public final void a(float f) {
                    }
                };
                arrayList.add(new xsb(tlaVarArr[i3].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.s8));
                arrayList.add(new xsb(tlaVarArr[i3].h, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.i6));
                arrayList.add(new xsb(tlaVarArr[i3].w, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.c7));
                int i4 = xrb.h6;
                arrayList.add(new xsb(tlaVarArr[i3].h, 0, new Class[]{cd6.class}, new String[]{"progressBar"}, (Drawable[]) null, (wsb) null, i4));
                arrayList.add(new xsb(tlaVarArr[i3].h, 0, new Class[]{tec.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, wsbVar, xrb.n6));
                arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, wsbVar, xrb.O7));
                arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, wsbVar, xrb.P7));
                arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, wsbVar, xrb.Q7));
                arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, wsbVar, xrb.R7));
                arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, wsbVar, xrb.S7));
                arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, wsbVar, xrb.T7));
                arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, wsbVar, xrb.U7));
                int i5 = xrb.i7;
                arrayList.add(new xsb(tlaVarArr[i3].h, 8192, new Class[]{sia.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i5));
                int i6 = xrb.k7;
                arrayList.add(new xsb(tlaVarArr[i3].h, 16384, new Class[]{sia.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i6));
                arrayList.add(new xsb(tlaVarArr[i3].h, 8, new Class[]{sia.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (wsb) null, xrb.qj));
                arrayList.add(new xsb(tlaVarArr[i3].h, 0, new Class[]{cd6.class}, new String[]{"progressBar"}, (Drawable[]) null, (wsb) null, i4));
                arrayList.add(new xsb(tlaVarArr[i3].h, 8192, new Class[]{oia.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i5));
                arrayList.add(new xsb(tlaVarArr[i3].h, 16384, new Class[]{oia.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i6));
                arrayList.add(new xsb(tlaVarArr[i3].h, 8192, new Class[]{via.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i5));
                arrayList.add(new xsb(tlaVarArr[i3].h, 16384, new Class[]{via.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i6));
                arrayList.add(new xsb(tlaVarArr[i3].h, 8192, new Class[]{dna.class}, (Paint) null, (Drawable[]) null, wsbVar, i5));
                arrayList.add(new xsb(tlaVarArr[i3].h, 16384, new Class[]{dna.class}, (Paint) null, (Drawable[]) null, wsbVar, i6));
                arrayList.add(new xsb(tlaVarArr[i3].h, 0, new Class[]{gx2.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (wsb) null, xrb.Ci));
                arrayList.add(new xsb(tlaVarArr[i3].h, 8192, new Class[]{gx2.class}, (Paint) null, (Drawable[]) null, wsbVar, i5));
                arrayList.add(new xsb(tlaVarArr[i3].h, 16384, new Class[]{gx2.class}, (Paint) null, (Drawable[]) null, wsbVar, i6));
                arrayList.add(new xsb(tlaVarArr[i3].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.B0}, (wsb) null, xrb.b7));
                arrayList.add(new xsb(tlaVarArr[i3].w.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.G6));
                arrayList.add(new xsb(tlaVarArr[i3].w.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.y6));
                i3++;
            } else {
                return arrayList;
            }
        }
    }

    public int getTopPanelShift() {
        return this.p2;
    }

    public final void h(xla xlaVar) {
        float f;
        final View[] viewArr = {xlaVar.Y(2131232446, new Runnable(this) {
            public final yma b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                yma ymaVar = this.b;
                switch (b) {
                    case 0:
                        ymaVar.O1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        ymaVar.P1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, xd6.M0(2131748396, null), false, false), xlaVar.Y(2131232447, new Runnable(this) {
            public final yma b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                yma ymaVar = this.b;
                switch (b) {
                    case 0:
                        ymaVar.O1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        ymaVar.P1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, xd6.M0(2131748395, null), false, false)};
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
            tla[] tlaVarArr = this.n0;
            if (i < tlaVarArr.length) {
                tla tlaVar = tlaVarArr[i];
                if (tlaVar.F != 7 || tlaVar.h.getAdapter() == null || tlaVarArr[i].h.getAdapter().b() == 0 || this.y1.getMessagesController().O1().j.size() <= 0) {
                    i++;
                } else {
                    return;
                }
            } else {
                if (this.G == 0) {
                    lla llaVar = this.d0;
                    llaVar.d = chatFull;
                    llaVar.e = arrayList;
                }
                N1(true);
                for (int i2 = 0; i2 < tlaVarArr.length; i2++) {
                    tla tlaVar2 = tlaVarArr[i2];
                    if (tlaVar2.F == 7 && tlaVar2.h.getAdapter() != null) {
                        hl.q2(tlaVarArr[i2].h);
                    }
                }
                return;
            }
        }
    }

    public final void i(dka dkaVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = dkaVar.getChildCount();
        ul4 ul4Var = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = dkaVar.getChildAt(i2);
            if (childAt instanceof ul4) {
                ul4Var = childAt;
            }
        }
        if (ul4Var != null) {
            dkaVar.removeView(ul4Var);
        }
        getViewTreeObserver().addOnPreDrawListener(new ala(this, dkaVar, sparseBooleanArray, ul4Var, i));
    }

    public boolean i0() {
        return !(this instanceof tg5);
    }

    public final void i1(int i, int i2, int i3, int i4) {
        tla[] tlaVarArr;
        boolean z;
        boolean z2;
        this.c2 = true;
        this.d2 = i;
        this.e2 = i2;
        this.f2 = i3;
        this.b2 = i4;
        n();
        wja wjaVar = this.b0;
        if (wjaVar != null) {
            if (wjaVar.M != i2 || wjaVar.N != i3) {
                wjaVar.M = i2;
                wjaVar.N = i3;
                if (i2 == 0 && i3 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                wjaVar.setClipChildren(z);
                uq0 uq0Var = wjaVar.h;
                if (i2 == 0 && i3 == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                uq0Var.setClipChildren(z2);
                wjaVar.n();
            }
            F1();
        }
        for (tla tlaVar : this.n0) {
            if (tlaVar != null) {
                tlaVar.setClipChildren(false);
                H1(tlaVar);
                setPageOverscan(tlaVar.h);
                setPageOverscan(tlaVar.n);
                int paddingTop = tlaVar.h.getPaddingTop();
                dka dkaVar = tlaVar.h;
                int paddingLeft = dkaVar.getPaddingLeft();
                dka dkaVar2 = tlaVar.h;
                int T = T(tlaVar.F);
                dkaVar2.h3 = T;
                int paddingRight = tlaVar.h.getPaddingRight();
                dka dkaVar3 = tlaVar.h;
                int S = S(s0());
                dkaVar3.i3 = S;
                dkaVar.setPadding(paddingLeft, T, paddingRight, S);
                int paddingTop2 = paddingTop - tlaVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    hl.K(tlaVar.h, new bja(tlaVar, paddingTop2, (byte) 1));
                }
                tlaVar.w.setPadding(0, i, 0, i4);
                gla glaVar = this.W;
                if (glaVar != null && glaVar.getParent() == tlaVar) {
                    k1(hl.M(56.0f) + i, glaVar);
                }
                vja vjaVar = this.a0;
                if (vjaVar != null && vjaVar.getParent() == tlaVar) {
                    k1(i, vjaVar);
                }
            }
        }
        setClipChildren(false);
        requestLayout();
        invalidate();
    }

    public final void j(boolean z) {
        int i;
        s59 s59Var = this.v0;
        if (s59Var != null && this.Z1 != z) {
            this.Z1 = z;
            if (!z && s59Var.getAnimatedDrawable().b0 < 20) {
                s59Var.getAnimatedDrawable().K(0);
            } else {
                p59 animatedDrawable = s59Var.getAnimatedDrawable();
                if (this.Z1) {
                    i = 50;
                } else {
                    i = 100;
                }
                animatedDrawable.K(i);
            }
            s59Var.getAnimatedDrawable().start();
        }
    }

    public final void j1(int i, boolean z) {
        this.D0.a(i, z);
        cpa cpaVar = this.I;
        if (cpaVar != null) {
            cpaVar.H(i, z);
        }
    }

    @Override
    public final void k(ag3 ag3Var) {
        int i;
        e eVar = this.y1;
        if (eVar != null && eVar.getMessagesController().O1().J(ag3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            jgb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
            Context context = eVar.getContext();
            long dialogId = ag3Var.getDialogId();
            hab a = hab.a((ra9) ag3Var.getParent());
            if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                i = hl.M(68.0f);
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
        tla P = P(this.s1);
        this.s = -1;
        if (P != null) {
            P.h.F0();
            this.t1 = i;
            P.n.setVisibility(0);
            boolean j0 = j0(this.s1);
            sla slaVar = P.n;
            if (j0) {
                slaVar.setAdapter(w1(this.s1));
            } else {
                slaVar.setAdapter(this.L);
            }
            sla slaVar2 = P.n;
            int paddingLeft = slaVar2.getPaddingLeft();
            sla slaVar3 = P.n;
            int T = T(P.F);
            slaVar3.h3 = T;
            int paddingRight = P.n.getPaddingRight();
            sla slaVar4 = P.n;
            int S = S(s0());
            slaVar4.i3 = S;
            slaVar2.setPadding(paddingLeft, T, paddingRight, S);
            P.r.x1(i);
            P.n.c0();
            int i3 = 0;
            while (true) {
                tla[] tlaVarArr = this.n0;
                if (i3 >= tlaVarArr.length) {
                    break;
                }
                tla tlaVar = tlaVarArr[i3];
                if (tlaVar != null && ((i2 = tlaVar.F) == 0 || j0(i2))) {
                    hl.W3(tlaVarArr[i3].h);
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
            ofFloat.addUpdateListener(new uka(this, P, (byte) 1));
            ofFloat.addListener(new mw0(this, j0(P.F) ? 1 : 0, i, (byte) 3));
            ofFloat.setInterpolator(v43.f);
            ofFloat.setStartDelay(100L);
            ofFloat.setDuration(350L);
            ofFloat.start();
        }
    }

    public final boolean l0() {
        TLRPC.User X1;
        long j = this.m1;
        if (j > 0 && (X1 = ef7.s1(this.y1.getCurrentAccount()).X1(Long.valueOf(j))) != null && X1.bot) {
            return true;
        }
        return false;
    }

    public void l1(boolean z) {
        float f;
        if (this.F1 != z) {
            this.F1 = z;
            cpa cpaVar = this.I;
            if (cpaVar != null) {
                if (z) {
                    M1();
                    cpaVar.L();
                } else {
                    cpaVar.x();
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
            this.R1.addListener(new a5a((byte) 2, this, z));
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
            return gd2.V(eVar.getMessagesController().M0(Long.valueOf(this.g1.id)));
        }
        return false;
    }

    public final void n() {
        int i = this.d2;
        int i2 = this.p2;
        k1((hl.M(6.666f) + i) - w2, this.S0);
        int i3 = i + i2;
        k1(i3, this.L0);
        k1(i3, this.E0);
        k1(hl.M(52.0f) + i + i2, this.N0);
        k1(hl.M(4.0f) + i + i2, this.M0);
        k1(hl.M(48.0f) + i + i2, this.c0);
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
            tla[] tlaVarArr = this.n0;
            if (i >= tlaVarArr.length) {
                return false;
            }
            tla tlaVar = tlaVarArr[i];
            if (tlaVar != null) {
                dka dkaVar = tlaVar.h;
                if (dkaVar == null || !dkaVar.e0()) {
                    sla slaVar = tlaVarArr[i].n;
                    if (slaVar != null && slaVar.e0()) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yma.n1(int, boolean):void");
    }

    public final boolean o0() {
        wja wjaVar = this.b0;
        if (wjaVar == null || !wjaVar.g()) {
            zja zjaVar = this.c0;
            if (zjaVar != null && zjaVar.f) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void o1(int i) {
        int s1 = s1(getClosestTab());
        zja zjaVar = this.c0;
        if (s1 != i) {
            if (zjaVar != null) {
                zjaVar.b.e(i, zjaVar.d.i(i));
                return;
            }
            return;
        }
        zjaVar.setReorderingAlbums(true);
        xma t1 = t1(i);
        tla P = P(t1.a);
        if (P == null) {
            return;
        }
        dka dkaVar = P.h;
        for (int i2 = 0; i2 < dkaVar.getChildCount(); i2++) {
            View childAt = dkaVar.getChildAt(i2);
            if (childAt instanceof cna) {
                ((cna) childAt).l(true, true);
            }
        }
        wma wmaVar = t1.c;
        if (wmaVar != null && !wmaVar.y) {
            wmaVar.y = true;
        }
        G1(true);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i = 0;
        while (true) {
            tla[] tlaVarArr = this.n0;
            if (i < tlaVarArr.length) {
                dka dkaVar = tlaVarArr[i].h;
                if (dkaVar != null) {
                    dkaVar.getViewTreeObserver().addOnPreDrawListener(new bla(this, i, (byte) 0));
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
        yma ymaVar;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i);
        nla nlaVar = this.G1;
        if (nlaVar.d() != null) {
            i3 = nlaVar.d().getHeight();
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
                if (childAt instanceof tla) {
                    ymaVar = this;
                    i4 = i;
                    ymaVar.measureChildWithMargins(childAt, i4, 0, View.MeasureSpec.makeMeasureSpec(i3, 1073741824), 0);
                    dka dkaVar = ((tla) childAt).h;
                    dkaVar.setPadding(0, dkaVar.f3, 0, dkaVar.g3);
                } else {
                    ymaVar = this;
                    i4 = i;
                    i5 = i2;
                    ymaVar.measureChildWithMargins(childAt, i4, 0, i5, 0);
                    i6++;
                    this = ymaVar;
                    i = i4;
                    i2 = i5;
                }
            } else {
                ymaVar = this;
                i4 = i;
            }
            i5 = i2;
            i6++;
            this = ymaVar;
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
                    ni5 ni5Var = this.H1;
                    if (ni5Var != null) {
                        ni5Var.f(true);
                    }
                }
                if (motionEvent != null && motionEvent.getAction() == 0 && !this.A1 && !this.B1) {
                    if (motionEvent.getY() >= hl.M(90.0f) + this.d2) {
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
                    tla[] tlaVarArr = this.n0;
                    if (z3 && (!this.k1 ? x < 0 : x > 0)) {
                        if (x < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!b1(motionEvent, z)) {
                            this.B1 = true;
                            this.A1 = false;
                            tlaVarArr[0].setTranslationX(0.0f);
                            tla tlaVar = tlaVarArr[1];
                            if (this.k1) {
                                i2 = tlaVarArr[0].getMeasuredWidth();
                            } else {
                                i2 = -tlaVarArr[0].getMeasuredWidth();
                            }
                            tlaVar.setTranslationX(i2);
                            g1(0.0f, tlaVarArr[1].F);
                            T0(getTabProgress());
                        }
                    }
                    if (this.B1 && !this.A1) {
                        if (Math.abs(x) >= hl.a1(true, 0.3f) && Math.abs(x) > abs) {
                            if (x < 0) {
                                z2 = true;
                            }
                            b1(motionEvent, z2);
                        }
                    } else if (this.A1) {
                        tlaVarArr[0].setTranslationX(x);
                        if (this.k1) {
                            tlaVarArr[1].setTranslationX(tlaVarArr[0].getMeasuredWidth() + x);
                        } else {
                            tlaVarArr[1].setTranslationX(x - tlaVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / tlaVarArr[0].getMeasuredWidth();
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
                        g1(abs2, tlaVarArr[1].F);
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
            TLRPC.User X1 = ef7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j));
            if (X1 == null || !X1.bot || !X1.bot_can_edit) {
                return false;
            }
            return true;
        } else if (!s0()) {
            if (eVar == null || !eVar.getMessagesController().O1().g(j)) {
                return false;
            }
            return true;
        } else {
            return true;
        }
    }

    public final boolean p0(int i) {
        if (i == 7) {
            return this.G1.W();
        }
        if (!q0() && i != 0 && !j0(i) && i != 2 && i != 5 && i != 6 && i != 11 && i != 10 && i != 13 && i != 14 && i != 15) {
            return true;
        }
        return false;
    }

    public final void p1(boolean z) {
        tla[] tlaVarArr;
        tla tlaVar;
        if (!this.r1) {
            int i = 0;
            while (true) {
                tlaVarArr = this.n0;
                if (i < tlaVarArr.length) {
                    int i2 = tlaVarArr[i].F;
                    if (i2 == 0 || j0(i2)) {
                        break;
                    }
                    i++;
                } else {
                    tlaVar = null;
                    break;
                }
            }
            tlaVar = tlaVarArr[i];
            if (tlaVar != null) {
                int i3 = tlaVar.F;
                this.s1 = i3;
                boolean j0 = j0(i3);
                int[] iArr = this.p1;
                int R = R(j0 ? 1 : 0, iArr[j0 ? 1 : 0], z);
                this.t1 = R;
                if (R != iArr[j0 ? 1 : 0]) {
                    if (!this.n1 || !j0(this.s1)) {
                        tlaVar.n.setVisibility(0);
                        boolean j02 = j0(this.s1);
                        sla slaVar = tlaVar.n;
                        if (j02) {
                            slaVar.setAdapter(w1(this.s1));
                        } else {
                            slaVar.setAdapter(this.L);
                        }
                        sla slaVar2 = tlaVar.n;
                        slaVar2.setPadding(slaVar2.getPaddingLeft(), T(this.s1), tlaVar.n.getPaddingRight(), S(s0()));
                        tlaVar.r.x1(R);
                        tlaVar.n.c0();
                        tlaVar.r.O = new tka(this, tlaVar, (byte) 0);
                        hl.W3(tlaVar.h);
                        this.r1 = true;
                        if (this.s1 == 0) {
                            this.w1[0].g(true);
                        }
                        this.q1 = 0.0f;
                        if (this.s >= 0) {
                            for (tla tlaVar2 : tlaVarArr) {
                                if (tlaVar2.F == this.s1) {
                                    tlaVar2.r.g1(this.s, this.w - tlaVar2.n.getPaddingTop());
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
        return !(this instanceof tg5);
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
            tla[] tlaVarArr = this.n0;
            if (i < tlaVarArr.length) {
                int childCount = tlaVarArr[i].h.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = tlaVarArr[i].h.getChildAt(i2);
                    if (childAt instanceof gx2) {
                        ImageReceiver photoImage = ((gx2) childAt).getPhotoImage();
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
        tla tlaVar;
        tla tlaVar2;
        int measuredWidth2;
        tla tlaVar3;
        tla tlaVar4;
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
                tla[] tlaVarArr = this.n0;
                float x = tlaVarArr[0].getX();
                this.i1 = new AnimatorSet();
                if (Math.abs(x) < tlaVarArr[0].getMeasuredWidth() / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2))) {
                    z = true;
                } else {
                    z = false;
                }
                this.l1 = z;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new q79(this, (byte) 27));
                boolean z3 = this.l1;
                Property property = View.TRANSLATION_X;
                if (z3) {
                    measuredWidth = Math.abs(x);
                    boolean z4 = this.k1;
                    AnimatorSet animatorSet = this.i1;
                    if (z4) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(tlaVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(tlaVarArr[1], property, tlaVar4.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(tlaVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(tlaVarArr[1], property, -tlaVar3.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = tlaVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z5 = this.k1;
                    AnimatorSet animatorSet2 = this.i1;
                    if (z5) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(tlaVarArr[0], property, -tlaVar2.getMeasuredWidth()), ObjectAnimator.ofFloat(tlaVarArr[1], property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(tlaVarArr[0], property, tlaVar.getMeasuredWidth()), ObjectAnimator.ofFloat(tlaVarArr[1], property, 0.0f), ofFloat);
                    }
                }
                this.i1.setInterpolator(u2);
                int measuredWidth3 = getMeasuredWidth();
                float f3 = measuredWidth3 / 2;
                float J = (hl.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth3)) * f3) + f3;
                float abs = Math.abs(f);
                if (abs > 0.0f) {
                    measuredWidth2 = Math.round(Math.abs(J / abs) * 1000.0f) << 2;
                } else {
                    measuredWidth2 = (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f);
                }
                this.i1.setDuration(Math.max(150, Math.min(measuredWidth2, 600)));
                this.i1.addListener(new yka(this, (byte) 1));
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
        tla tlaVar;
        tla[] tlaVarArr = this.n0;
        if (tlaVarArr != null && (tlaVar = tlaVarArr[0]) != null) {
            boolean j0 = j0(tlaVar.F);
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
        xma u1 = u1(i);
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
                    nma[] nmaVarArr = this.w1;
                    if (i2 >= nmaVarArr.length) {
                        break;
                    }
                    if (nmaVarArr[i2].b[1].size() == 0) {
                        nma nmaVar = nmaVarArr[i2];
                        nmaVar.j[1] = this.g1.migrated_from_max_id;
                        nmaVar.i[1] = false;
                    }
                    i2++;
                }
            }
        }
        TLRPC.ChatFull chatFull3 = this.g1;
        if (chatFull3 != null && z != chatFull3.stories_pinned_available) {
            vka vkaVar = this.L0;
            if (vkaVar != null) {
                if (k0()) {
                    i = 9;
                } else {
                    i = 8;
                }
                vkaVar.setInitialTabId(i);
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

    public void setForwardRestrictedHint(ni5 ni5Var) {
        this.H1 = ni5Var;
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
            tla[] tlaVarArr = this.n0;
            if (i6 >= tlaVarArr.length) {
                break;
            }
            tlaVarArr[i6].setTranslationY(this.O1);
            i6++;
        }
        jk3 jk3Var = this.S0;
        if (jk3Var != null) {
            if (jk3Var != null) {
                jk3Var.setTranslationY(this.O1);
            }
        } else {
            rka rkaVar = this.U0;
            if (rkaVar != null) {
                rkaVar.setTranslationY(hl.M(48.0f) + i2);
            }
        }
        this.R0 = i2;
        fl1 fl1Var = this.N0;
        if (fl1Var.getTag() == null) {
            i5 = -hl.M(48.0f);
        }
        fl1Var.setTranslationY(i5 + this.R0);
    }

    public void setPagesGlassEngine(n05 n05Var) {
        tla[] tlaVarArr;
        this.h2 = n05Var;
        wja wjaVar = this.b0;
        if (wjaVar != null) {
            wjaVar.setGlassEngine(n05Var);
        }
        for (tla tlaVar : this.n0) {
            if (tlaVar != null) {
                tlaVar.h.setCaptureSectionsDecoratorAllowed(true);
                n05Var.b(tlaVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.b2 != i) {
            this.b2 = i;
            tla[] tlaVarArr = this.n0;
            if (tlaVarArr != null) {
                for (tla tlaVar : tlaVarArr) {
                    if (tlaVar != null) {
                        dka dkaVar = tlaVar.h;
                        int paddingLeft = dkaVar.getPaddingLeft();
                        dka dkaVar2 = tlaVar.h;
                        int i2 = dkaVar2.f3;
                        int paddingRight = dkaVar2.getPaddingRight();
                        dka dkaVar3 = tlaVar.h;
                        int S = S(s0());
                        dkaVar3.i3 = S;
                        dkaVar.setPadding(paddingLeft, i2, paddingRight, S);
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
                tla[] tlaVarArr = this.n0;
                if (i < tlaVarArr.length) {
                    D1(tlaVarArr[i], true);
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
            tla[] tlaVarArr = this.n0;
            if (i2 >= tlaVarArr.length) {
                break;
            }
            int measuredHeight = getMeasuredHeight();
            if (tlaVarArr[i2].F == 8) {
                f = 280.0f;
            } else {
                f = 120.0f;
            }
            float f2 = (-(measuredHeight - Math.max(i, hl.M(f)))) / 2.0f;
            tlaVarArr[i2].w.setTranslationY(f2);
            tlaVarArr[i2].s.setTranslationY(-f2);
            i2++;
        }
        vja vjaVar = this.a0;
        if (vjaVar != null) {
            vjaVar.setVisibleHeight(i);
        }
        wja wjaVar = this.b0;
        if (wjaVar != null) {
            wjaVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        tla tlaVar;
        tla[] tlaVarArr = this.n0;
        if (tlaVarArr != null && (tlaVar = tlaVarArr[0]) != null && (!this.n1 || !j0(tlaVar.F))) {
            boolean j0 = j0(tlaVarArr[0].F);
            int i = this.p1[j0 ? 1 : 0];
            if (i != R(j0 ? 1 : 0, i, false)) {
                return true;
            }
        }
        return false;
    }

    public final xma t1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.m2;
        xma xmaVar = (xma) hashMap.get(valueOf);
        if (xmaVar == null) {
            xma xmaVar2 = new xma(this, getContext(), i);
            hashMap.put(Integer.valueOf(i), xmaVar2);
            this.n2.put(Integer.valueOf(xmaVar2.a), Integer.valueOf(i));
            return xmaVar2;
        }
        return xmaVar;
    }

    public final boolean u0() {
        if (!p() || ((getClosestTab() != 8 && getClosestTab() != 13 && !t0(getClosestTab())) || !this.F1)) {
            wja wjaVar = this.b0;
            if (wjaVar == null || !wjaVar.g()) {
                zja zjaVar = this.c0;
                if ((zjaVar == null || !zjaVar.f) && !this.r1 && !this.j1) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final xma u1(int i) {
        Integer num = (Integer) this.n2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (xma) this.m2.get(num);
    }

    @Override
    public final void updateColors() {
        tla[] tlaVarArr;
        try {
            this.J1.a(c0(xrb.d6));
            gd0 gd0Var = this.G0;
            if (gd0Var != null) {
                gd0Var.a(c0(xrb.y8));
            }
            NumberTextView numberTextView = this.D0;
            if (numberTextView != null) {
                numberTextView.setTextColor(c0(xrb.y8));
            }
            B1();
            invalidate();
            for (tla tlaVar : this.n0) {
                if (tlaVar != null && tlaVar.M) {
                    tlaVar.invalidate();
                }
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void v0(int i, int i2, int i3, boolean z) {
        nma[] nmaVarArr = this.w1;
        nmaVarArr[i].a.clear();
        nmaVarArr[i].b[0].clear();
        nmaVarArr[i].b[1].clear();
        nma nmaVar = nmaVarArr[i];
        nmaVar.j[0] = i2;
        nmaVar.i[0] = false;
        nmaVar.l = false;
        nmaVar.m = i3;
        nmaVar.n = (nmaVar.e() - i3) - 1;
        nma nmaVar2 = nmaVarArr[i];
        if (nmaVar2.n < 0) {
            nmaVar2.n = 0;
        }
        nmaVar2.k = i2;
        nmaVar2.o = true;
        nmaVar2.g = false;
        nmaVar2.p++;
        tla P = P(i);
        if (P != null && P.h.getAdapter() != null) {
            P.h.getAdapter().f();
        }
        if (z) {
            int i4 = 0;
            while (true) {
                tla[] tlaVarArr = this.n0;
                if (i4 < tlaVarArr.length) {
                    tla tlaVar = tlaVarArr[i4];
                    if (tlaVar.F == i) {
                        tlaVar.x.g1(Math.min(nmaVarArr[i].e() - 1, nmaVarArr[i].m), 0);
                    }
                    i4++;
                } else {
                    return;
                }
            }
        }
    }

    public final vma v1(int i) {
        xma u1;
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
        tla[] tlaVarArr;
        ra9 ra9Var;
        vja vjaVar;
        gla glaVar;
        wja wjaVar;
        View[] viewPages;
        for (tla tlaVar : this.n0) {
            if (tlaVar != null && tlaVar.getVisibility() == 0) {
                if (tlaVar.P != null) {
                    RectF rectF2 = this.j2;
                    if (xmc.c(tlaVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        tlaVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (tlaVar.F == 14 && (wjaVar = this.b0) != null && wjaVar.getParent() == tlaVar) {
                    for (View view : wjaVar.h.getViewPages()) {
                        if ((view instanceof px8) && view.getVisibility() == 0) {
                            wa waVar = ((px8) view).f;
                            uk0.a(waVar, canvas, rectF, waVar, viewGroup);
                        }
                    }
                } else {
                    if (tlaVar.F == 12 && (glaVar = this.W) != null && glaVar.getParent() == tlaVar) {
                        ra9Var = glaVar.a.A0;
                    } else if (tlaVar.F == 13 && (vjaVar = this.a0) != null && vjaVar.getParent() == tlaVar) {
                        ra9Var = vjaVar.getCurrentListView();
                    } else {
                        ra9Var = tlaVar.h;
                    }
                    if (ra9Var != null && ra9Var.getVisibility() == 0) {
                        uk0.a(ra9Var, canvas, rectF, ra9Var, viewGroup);
                    }
                }
            }
        }
    }

    public final void w0(String str) {
        getStoriesController().q(this.m1, str, new sja(this, (byte) 0));
    }

    public final vma w1(int i) {
        xma u1;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yma.x():void");
    }

    public final void x0(TL_stories.StoryItem storyItem, t9b t9bVar) {
        getStoriesController().b(t9bVar.a, this.m1, storyItem);
        hl.e3(new yaa(this, t9bVar, (byte) 9), 100L);
    }

    public final int x1(xa9 xa9Var) {
        if (xa9Var == this.f0) {
            return 8;
        }
        if (xa9Var == this.h0) {
            return 9;
        }
        for (xma xmaVar : this.m2.values()) {
            if (xmaVar.c == xa9Var) {
                return xmaVar.a;
            }
        }
        return -1;
    }

    public final void y() {
        vka vkaVar = this.L0;
        if (!vkaVar.d(vkaVar.getCurrentTabId())) {
            int firstTabId = vkaVar.getFirstTabId();
            vkaVar.setInitialTabId(firstTabId);
            this.n0[0].F = firstTabId;
            z1(false);
        }
    }

    public final void y0(TL_stories.StoryItem storyItem, String str) {
        getStoriesController().q(this.m1, str, new wu9(this, storyItem, (byte) 7));
    }

    public final int y1(xa9 xa9Var) {
        if (xa9Var == this.g0) {
            return 8;
        }
        if (xa9Var == this.i0) {
            return 9;
        }
        for (xma xmaVar : this.m2.values()) {
            if (xmaVar.d == xa9Var) {
                return xmaVar.a;
            }
        }
        return -1;
    }

    public final void z(tla tlaVar, ra9 ra9Var, e76 e76Var) {
        int abs;
        int b;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        ub9 L;
        boolean z;
        a77 a77Var;
        dka dkaVar;
        s9b s9bVar;
        if (!this.r1 && this.N1 == null) {
            long currentTimeMillis = System.currentTimeMillis();
            if (ra9Var.getFastScroll() == null || !ra9Var.getFastScroll().n || currentTimeMillis - tlaVar.a >= 300) {
                tlaVar.a = currentTimeMillis;
                if ((!this.Y0 || !this.X0 || tlaVar.F == 11) && tlaVar.F != 7) {
                    int K0 = e76Var.K0();
                    if (K0 == -1) {
                        abs = 0;
                    } else {
                        abs = Math.abs(e76Var.M0() - K0) + 1;
                    }
                    if (ra9Var.getAdapter() == null) {
                        b = 0;
                    } else {
                        b = ra9Var.getAdapter().b();
                    }
                    int i6 = tlaVar.F;
                    int[] iArr = this.p1;
                    nma[] nmaVarArr = this.w1;
                    if (i6 != 0 && i6 != 1 && i6 != 2 && i6 != 4) {
                        i = false;
                    } else {
                        b = nmaVarArr[i6].d() + nmaVarArr[i6].a.size();
                        nma nmaVar = nmaVarArr[i6];
                        i = false;
                        if (nmaVar.h && nmaVar.e.size() > 2 && tlaVar.F == 0 && nmaVarArr[i6].a.size() != 0) {
                            if (i6 == 0) {
                                i2 = iArr[0];
                            } else {
                                i2 = 1;
                            }
                            float f = i2;
                            int measuredHeight = (int) ((ra9Var.getMeasuredHeight() / (ra9Var.getMeasuredWidth() / f)) * f * 1.5f);
                            if (measuredHeight < 100) {
                                measuredHeight = 100;
                            }
                            if (measuredHeight < ((yla) nmaVarArr[i6].e.get(1)).b) {
                                measuredHeight = ((yla) nmaVarArr[i6].e.get(1)).b;
                            }
                            if ((K0 > b && K0 - b > measuredHeight) || ((i3 = K0 + abs) < nmaVarArr[i6].m && nmaVarArr[0].m - i3 > measuredHeight)) {
                                o69 o69Var = new o69(this, i6, ra9Var, (byte) 6);
                                this.N1 = o69Var;
                                hl.d3(o69Var);
                                return;
                            }
                        }
                    }
                    int i7 = tlaVar.F;
                    if (i7 != 7) {
                        boolean j0 = j0(i7);
                        int i8 = tlaVar.F;
                        if (j0) {
                            vma v1 = v1(i8);
                            if (v1 != null && (s9bVar = v1.s) != null && K0 + abs > s9bVar.i() - iArr[1]) {
                                v1.P();
                            }
                        } else if (i8 == 6) {
                            if (abs > 0) {
                                mla mlaVar = this.S;
                                boolean z2 = mlaVar.h;
                                ArrayList arrayList = mlaVar.d;
                                if (!z2 && !mlaVar.e && !arrayList.isEmpty() && K0 + abs >= b - 5) {
                                    mlaVar.E(((TLRPC.Chat) b00.g(1, arrayList)).id);
                                }
                            }
                        } else {
                            e eVar = this.y1;
                            if (i8 == 11) {
                                int i9 = i;
                                int i10 = -1;
                                while (true) {
                                    int childCount = tlaVar.h.getChildCount();
                                    dkaVar = tlaVar.h;
                                    if (i9 >= childCount) {
                                        break;
                                    }
                                    View childAt = dkaVar.getChildAt(i9);
                                    tlaVar.h.getClass();
                                    i10 = Math.max(RecyclerView.S(childAt), i10);
                                    i9++;
                                }
                                xa9 adapter = dkaVar.getAdapter();
                                kma kmaVar = this.V;
                                int i11 = i10 + 1;
                                if (adapter == kmaVar) {
                                    if (i11 >= kmaVar.h.size() + kmaVar.e.size() && !kmaVar.s && !kmaVar.r) {
                                        kmaVar.r = true;
                                        kmaVar.F();
                                        return;
                                    }
                                    return;
                                } else if (i11 >= eVar.getMessagesController().F1().i.size()) {
                                    eVar.getMessagesController().F1().g(i);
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
                                if (abs + K0 > b - i12 || nmaVarArr[i4].o) {
                                    nma nmaVar2 = nmaVarArr[i4];
                                    if (!nmaVar2.g) {
                                        if (i8 == 0) {
                                            byte b2 = nmaVarArr[0].q;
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
                                        boolean[] zArr = nmaVar2.i;
                                        if (!zArr[0]) {
                                            nmaVar2.g = true;
                                            eVar.getMediaDataController().Q0(this.m1, 50, nmaVarArr[i4].j[0], 0, i5, this.G, 1, eVar.getClassGuid(), nmaVarArr[i4].p, null, null);
                                        } else if (this.f1 != 0 && !zArr[1]) {
                                            nmaVar2.g = true;
                                            eVar.getMediaDataController().Q0(this.f1, 50, nmaVarArr[i4].j[1], 0, i5, this.G, 1, eVar.getClassGuid(), nmaVarArr[i4].p, null, null);
                                        }
                                    }
                                }
                                int i14 = nmaVarArr[i4].m;
                                if (i4 == 0) {
                                    i14 = this.K.L(0);
                                }
                                if (K0 - i14 < i12 + 1) {
                                    nma nmaVar3 = nmaVarArr[i4];
                                    if (!nmaVar3.g && !nmaVar3.l && !nmaVar3.o) {
                                        H0(tlaVar.F);
                                    }
                                }
                                tla tlaVar2 = this.n0[0];
                                if (tlaVar2.h == ra9Var) {
                                    int i15 = tlaVar2.F;
                                    if ((i15 == 0 || i15 == 5) && K0 != -1 && (L = ra9Var.L(K0)) != null) {
                                        int i16 = L.f;
                                        if (i16 == 0 || i16 == 12) {
                                            View view = L.a;
                                            boolean z3 = view instanceof dna;
                                            fl1 fl1Var = this.N0;
                                            if (z3) {
                                                dna dnaVar = (dna) view;
                                                if (dnaVar.e <= 0) {
                                                    a77Var = null;
                                                    z = false;
                                                } else {
                                                    z = false;
                                                    a77Var = dnaVar.b[0];
                                                }
                                                if (a77Var != null) {
                                                    fl1Var.i0(a77Var.k.date, z, true);
                                                }
                                            } else if (view instanceof gx2) {
                                                fl1Var.i0(((gx2) view).getDate(), false, true);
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

    public final void z0(HashSet hashSet, TL_stories.StoryItem storyItem, jw5 jw5Var, t9b t9bVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(t9bVar.a));
        long j = this.m1;
        if (contains) {
            getStoriesController().b(t9bVar.a, j, storyItem);
            a0 = xd6.a0(null, null, 2131744380, t9bVar.b);
        } else {
            z9b storiesController = getStoriesController();
            int i = t9bVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(storyItem);
            storiesController.e0(i, j, arrayList);
            a0 = xd6.a0(null, null, 2131744140, t9bVar.b);
        }
        e31.b0(this.y1).Q(2131623990, 36, hl.T2(a0)).j();
        jw5Var.v();
    }

    public final void z1(boolean z) {
        tla[] tlaVarArr;
        tla[] tlaVarArr2;
        r7 r7Var;
        mb9 mb9Var;
        boolean z2;
        boolean z3;
        boolean z4;
        mb9 mb9Var2;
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
        mb9 mb9Var3;
        int i8;
        int i9;
        boolean z8;
        int i10;
        boolean z9;
        int i11;
        boolean z10;
        boolean z11;
        int i12;
        mb9 mb9Var4;
        wja wjaVar = this.b0;
        if (wjaVar != null) {
            wjaVar.i();
        }
        int i13 = 0;
        while (true) {
            tlaVarArr = this.n0;
            if (i13 >= tlaVarArr.length) {
                break;
            }
            tlaVarArr[i13].h.F0();
            i13++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) tlaVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = hl.M(I0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        xa9 adapter = tlaVarArr[z ? 1 : 0].h.getAdapter();
        xa9 xa9Var = this.f0;
        pw5 pw5Var = this.e0;
        if (adapter == xa9Var) {
            pw5Var.h(null);
        }
        boolean z12 = this.Y0;
        cpa cpaVar = this.I;
        nla nlaVar = this.G1;
        a aVar = this.H;
        String str = "";
        hma hmaVar = this.Q;
        r7 r7Var2 = this.q0;
        int i14 = 100;
        if (z12 && this.X0) {
            tla tlaVar = tlaVarArr[z ? 1 : 0];
            if (tlaVar.f == null) {
                tlaVar.f = new mb9();
            }
            tla tlaVar2 = tlaVarArr[z ? 1 : 0];
            mb9 mb9Var5 = tlaVar2.f;
            kma kmaVar = this.V;
            rla rlaVar = this.m0;
            vla vlaVar = this.k0;
            vla vlaVar2 = this.l0;
            vla vlaVar3 = this.j0;
            if (z) {
                int i15 = tlaVar2.F;
                if (i15 != 0) {
                    mb9Var4 = mb9Var5;
                    if (i15 != 2 && i15 != 5 && i15 != 6 && (i15 != 7 || nlaVar.W())) {
                        if (r7Var2 != null) {
                            str = r7Var2.getSearchField().getText().toString();
                        }
                        String str2 = str;
                        int i16 = tlaVarArr[z ? 1 : 0].F;
                        if (i16 == 1) {
                            if (vlaVar3 != null) {
                                vlaVar3.G(str2, false);
                                if (adapter != vlaVar3) {
                                    d1(adapter);
                                    tlaVarArr[z ? 1 : 0].h.setAdapter(vlaVar3);
                                }
                            }
                        } else if (i16 == 3) {
                            if (vlaVar2 != null) {
                                vlaVar2.G(str2, false);
                                if (adapter != vlaVar2) {
                                    d1(adapter);
                                    tlaVarArr[z ? 1 : 0].h.setAdapter(vlaVar2);
                                }
                            }
                        } else if (i16 == 4) {
                            if (vlaVar != null) {
                                vlaVar.G(str2, false);
                                if (adapter != vlaVar) {
                                    d1(adapter);
                                    tlaVarArr[z ? 1 : 0].h.setAdapter(vlaVar);
                                }
                            }
                        } else if (i16 == 7) {
                            if (rlaVar != null) {
                                rlaVar.F(str2, false);
                                if (adapter != rlaVar) {
                                    d1(adapter);
                                    tlaVarArr[z ? 1 : 0].h.setAdapter(rlaVar);
                                }
                            }
                        } else if (i16 == 11) {
                            if (kmaVar != null) {
                                kmaVar.E(this.Z0, str2);
                                if (adapter != kmaVar) {
                                    d1(adapter);
                                    tlaVarArr[z ? 1 : 0].h.setAdapter(kmaVar);
                                }
                            }
                        } else if (i16 == 15 && hmaVar != null && adapter != hmaVar) {
                            d1(adapter);
                            dka dkaVar = tlaVarArr[z ? 1 : 0].h;
                            hmaVar.r = dkaVar;
                            dkaVar.setAdapter(hmaVar);
                        }
                    }
                }
                this.Y0 = false;
                ska skaVar = this.M0;
                if (skaVar != null) {
                    skaVar.g(false);
                }
                this.X0 = false;
                z1(true);
                return;
            }
            mb9Var4 = mb9Var5;
            if (tlaVar2.h != null) {
                int i17 = tlaVar2.F;
                if (i17 == 1) {
                    if (adapter != vlaVar3) {
                        d1(adapter);
                        tlaVarArr[z ? 1 : 0].h.setAdapter(vlaVar3);
                    }
                    vlaVar3.f();
                } else if (i17 == 3) {
                    if (adapter != vlaVar2) {
                        d1(adapter);
                        tlaVarArr[z ? 1 : 0].h.setAdapter(vlaVar2);
                    }
                    vlaVar2.f();
                } else if (i17 == 4) {
                    if (adapter != vlaVar) {
                        d1(adapter);
                        tlaVarArr[z ? 1 : 0].h.setAdapter(vlaVar);
                    }
                    vlaVar.f();
                } else if (i17 == 7) {
                    if (adapter != rlaVar) {
                        d1(adapter);
                        tlaVarArr[z ? 1 : 0].h.setAdapter(rlaVar);
                    }
                    rlaVar.f();
                } else if (i17 == 11) {
                    if (adapter != kmaVar) {
                        d1(adapter);
                        tlaVarArr[z ? 1 : 0].h.setAdapter(kmaVar);
                    }
                    kmaVar.f();
                }
            }
            tlaVarArr2 = tlaVarArr;
            r7Var = r7Var2;
            mb9Var3 = mb9Var4;
            i = 4;
            z4 = false;
            z7 = false;
            i5 = 8;
        } else {
            tla tlaVar3 = tlaVarArr[z ? 1 : 0];
            if (tlaVar3.e == null) {
                tlaVar3.e = new mb9();
            }
            tla tlaVar4 = tlaVarArr[z ? 1 : 0];
            mb9 mb9Var6 = tlaVar4.e;
            tlaVar4.h.setPinnedHeaderShadowDrawable(null);
            int i18 = tlaVarArr[z ? 1 : 0].F;
            if (i18 == 8 || t0(i18)) {
                layoutParams.topMargin = hl.M(I0());
            }
            dka dkaVar2 = tlaVarArr[z ? 1 : 0].h;
            int paddingLeft = dkaVar2.getPaddingLeft();
            tla tlaVar5 = tlaVarArr[z ? 1 : 0];
            tlaVarArr2 = tlaVarArr;
            dka dkaVar3 = tlaVar5.h;
            int T = T(tlaVar5.F);
            dkaVar3.h3 = T;
            int paddingRight = tlaVarArr2[z ? 1 : 0].h.getPaddingRight();
            dka dkaVar4 = tlaVarArr2[z ? 1 : 0].h;
            int S = S(s0());
            dkaVar4.i3 = S;
            dkaVar2.setPadding(paddingLeft, T, paddingRight, S);
            int i19 = tlaVarArr2[z ? 1 : 0].F;
            int[] iArr = this.p1;
            xa9 xa9Var2 = this.N;
            mla mlaVar = this.S;
            jma jmaVar = this.U;
            View view = this.a0;
            gla glaVar = this.W;
            r7Var = r7Var2;
            nma[] nmaVarArr = this.w1;
            if (i19 == 0) {
                xa9 xa9Var3 = this.K;
                if (adapter != xa9Var3) {
                    d1(adapter);
                    tlaVarArr2[z ? 1 : 0].h.setAdapter(xa9Var3);
                }
                int i20 = -hl.M(1.0f);
                layoutParams.rightMargin = i20;
                layoutParams.leftMargin = i20;
                nma nmaVar = nmaVarArr[0];
                if (nmaVar.h && !nmaVar.e.isEmpty()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                i14 = iArr[0];
                tlaVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.B0);
                mb9Var = nmaVarArr[0].x;
                z4 = z10;
                z2 = false;
            } else {
                if (i19 == 1) {
                    nma nmaVar2 = nmaVarArr[1];
                    if (nmaVar2.h && !nmaVar2.e.isEmpty()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (adapter != xa9Var2) {
                        d1(adapter);
                        tlaVarArr2[z ? 1 : 0].h.setAdapter(xa9Var2);
                    }
                } else if (i19 == 2) {
                    nma nmaVar3 = nmaVarArr[2];
                    if (nmaVar3.h && !nmaVar3.e.isEmpty()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    xa9 xa9Var4 = this.O;
                    if (adapter != xa9Var4) {
                        d1(adapter);
                        tlaVarArr2[z ? 1 : 0].h.setAdapter(xa9Var4);
                    }
                } else {
                    if (i19 == 3) {
                        xa9 xa9Var5 = this.M;
                        if (adapter != xa9Var5) {
                            d1(adapter);
                            tlaVarArr2[z ? 1 : 0].h.setAdapter(xa9Var5);
                        }
                    } else if (i19 == 4) {
                        nma nmaVar4 = nmaVarArr[4];
                        if (nmaVar4.h && !nmaVar4.e.isEmpty()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        xa9 xa9Var6 = this.P;
                        if (adapter != xa9Var6) {
                            d1(adapter);
                            tlaVarArr2[z ? 1 : 0].h.setAdapter(xa9Var6);
                        }
                    } else {
                        if (i19 == 5) {
                            xa9 xa9Var7 = this.R;
                            if (adapter != xa9Var7) {
                                d1(adapter);
                                tlaVarArr2[z ? 1 : 0].h.setAdapter(xa9Var7);
                            }
                        } else if (i19 == 15) {
                            if (adapter != hmaVar) {
                                d1(adapter);
                                dka dkaVar5 = tlaVarArr2[z ? 1 : 0].h;
                                hmaVar.r = dkaVar5;
                                dkaVar5.setAdapter(hmaVar);
                            }
                        } else if (i19 == 6) {
                            if (adapter != mlaVar) {
                                d1(adapter);
                                tlaVarArr2[z ? 1 : 0].h.setAdapter(mlaVar);
                            }
                        } else if (i19 == 7) {
                            xa9 xa9Var8 = this.d0;
                            if (adapter != xa9Var8) {
                                d1(adapter);
                                tlaVarArr2[z ? 1 : 0].h.setAdapter(xa9Var8);
                            }
                        } else if (j0(i19)) {
                            xa9 v1 = v1(tlaVarArr2[z ? 1 : 0].F);
                            if (adapter != v1) {
                                d1(adapter);
                                tlaVarArr2[z ? 1 : 0].h.setAdapter(v1);
                                tlaVarArr2[z ? 1 : 0].h.getClass();
                            }
                            tla tlaVar6 = tlaVarArr2[z ? 1 : 0];
                            if (tlaVar6.F != 9) {
                                pw5Var.h(tlaVar6.h);
                            }
                            i14 = iArr[1];
                        } else {
                            int i21 = tlaVarArr2[z ? 1 : 0].F;
                            if (i21 == 10) {
                                xa9 xa9Var9 = this.T;
                                if (adapter != xa9Var9) {
                                    d1(adapter);
                                    tlaVarArr2[z ? 1 : 0].h.setAdapter(xa9Var9);
                                }
                            } else if (i21 == 11) {
                                if (adapter != jmaVar) {
                                    d1(adapter);
                                    tlaVarArr2[z ? 1 : 0].h.setAdapter(jmaVar);
                                    pw5 pw5Var2 = jmaVar.w;
                                    dka dkaVar6 = tlaVarArr2[z ? 1 : 0].h;
                                    jmaVar.s = dkaVar6;
                                    pw5Var2.h(dkaVar6);
                                }
                                mb9Var = jmaVar.r;
                                z2 = true;
                                z4 = false;
                            } else if (i21 == 12) {
                                if (adapter != null) {
                                    d1(adapter);
                                    tlaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (glaVar.getParent() != tlaVarArr2[z ? 1 : 0]) {
                                    hl.C2(glaVar);
                                    tlaVarArr2[z ? 1 : 0].addView(glaVar, rwe.d(-1, -1.0f, 119, 0.0f, 56.0f, 0.0f, 0.0f));
                                    k1(hl.M(56.0f) + this.d2, glaVar);
                                }
                            } else if (i21 == 13) {
                                if (adapter != null) {
                                    d1(adapter);
                                    tlaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != tlaVarArr2[z ? 1 : 0]) {
                                    hl.C2(view);
                                    tlaVarArr2[z ? 1 : 0].addView(view);
                                    k1(this.d2, view);
                                }
                            } else if (i21 == 14) {
                                if (adapter != null) {
                                    d1(adapter);
                                    tlaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (wjaVar != null && wjaVar.getParent() != tlaVarArr2[z ? 1 : 0]) {
                                    hl.C2(wjaVar);
                                    tlaVarArr2[z ? 1 : 0].addView(wjaVar);
                                    tlaVarArr2[z ? 1 : 0].w.setVisibility(4);
                                }
                            }
                        }
                        mb9Var = mb9Var6;
                        z2 = false;
                        z4 = false;
                    }
                    mb9Var = mb9Var6;
                    z2 = true;
                    z4 = false;
                }
                z4 = z3;
                mb9Var = mb9Var6;
                z2 = true;
            }
            I1(tlaVarArr2[z ? 1 : 0]);
            if (z2) {
                tlaVarArr2[z ? 1 : 0].h.setSections(false);
                mb9Var2 = mb9Var;
            } else {
                dka dkaVar7 = tlaVarArr2[z ? 1 : 0].h;
                dkaVar7.getClass();
                mb9Var2 = mb9Var;
                vsb.l(dkaVar7, 20, xrb.i6, dkaVar7.o2);
                dkaVar7.U2 = false;
                dkaVar7.I2 = null;
                dkaVar7.J2 = null;
                dkaVar7.M2 = 0.0f;
                dkaVar7.N2 = null;
                dkaVar7.O2 = null;
                dkaVar7.K2 = null;
                da9 da9Var = dkaVar7.H2;
                if (da9Var != null) {
                    dkaVar7.t0(da9Var);
                    dkaVar7.H2 = null;
                }
                zj0 zj0Var = dkaVar7.S2;
                if (zj0Var != null) {
                    dkaVar7.t0(zj0Var);
                    dkaVar7.S2 = null;
                }
            }
            H1(tlaVarArr2[z ? 1 : 0]);
            tla tlaVar7 = tlaVarArr2[z ? 1 : 0];
            int i22 = tlaVar7.F;
            dka dkaVar8 = tlaVar7.h;
            if (i22 == 11) {
                dkaVar8.setItemAnimator(tlaVar7.d);
            } else {
                dkaVar8.setItemAnimator(null);
                if (jmaVar != null && tlaVarArr2[z ? 1 : 0].h == jmaVar.s) {
                    pw5 pw5Var3 = jmaVar.w;
                    jmaVar.s = null;
                    pw5Var3.h(null);
                }
            }
            if (glaVar != null && tlaVarArr2[z ? 1 : 0].F != 12 && glaVar.getParent() == tlaVarArr2[z ? 1 : 0]) {
                glaVar.a.onRemoveFromParent();
                tlaVarArr2[z ? 1 : 0].removeView(glaVar);
            }
            if (view != null && tlaVarArr2[z ? 1 : 0].F != 13) {
                ViewParent parent = view.getParent();
                tla tlaVar8 = tlaVarArr2[z ? 1 : 0];
                if (parent == tlaVar8) {
                    tlaVar8.removeView(view);
                }
            }
            if (wjaVar != null && tlaVarArr2[z ? 1 : 0].F != 14) {
                ViewParent parent2 = wjaVar.getParent();
                tla tlaVar9 = tlaVarArr2[z ? 1 : 0];
                if (parent2 == tlaVar9) {
                    tlaVar9.removeView(wjaVar);
                }
            }
            int i23 = tlaVarArr2[z ? 1 : 0].F;
            if (i23 != 0 && i23 != 11 && !j0(i23) && (i8 = tlaVarArr2[z ? 1 : 0].F) != 2 && i8 != 5 && i8 != 6 && ((i8 != 7 || nlaVar.W()) && (i9 = tlaVarArr2[z ? 1 : 0].F) != 10 && i9 != 13 && i9 != 14)) {
                if (z) {
                    if (r7Var != null && r7Var.getVisibility() == 4) {
                        if (cpaVar != null) {
                            z9 = cpaVar.L;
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
            int i24 = tlaVarArr2[z ? 1 : 0].F;
            if (i24 == 6) {
                if (!mlaVar.e && !mlaVar.h && mlaVar.d.isEmpty()) {
                    mlaVar.E(0L);
                }
            } else if (i24 != 7) {
                if (j0(i24)) {
                    vma v12 = v1(tlaVarArr2[z ? 1 : 0].F);
                    if (v12 != null) {
                        s9b s9bVar = v12.s;
                        v12.P();
                        pka pkaVar = tlaVarArr2[z ? 1 : 0].w;
                        if (s9bVar != null && (s9bVar.k() || (d0() && s9bVar.g() > 0))) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        pkaVar.e(z5, z);
                        if (s9bVar != null && s9bVar.g() > 0 && !q0()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        z4 = z6;
                    }
                } else {
                    int i25 = tlaVarArr2[z ? 1 : 0].F;
                    if (i25 != 10 && i25 != 11 && i25 != 12 && i25 != 13 && i25 != 14) {
                        if (i25 == 15) {
                            i25 = 8;
                        }
                        nma nmaVar5 = nmaVarArr[i25];
                        if (!nmaVar5.g && !nmaVar5.i[0] && nmaVar5.a.isEmpty()) {
                            nmaVarArr[i25].g = true;
                            xa9Var2.f();
                            if (i25 == 0) {
                                byte b = nmaVarArr[0].q;
                                if (b == 1) {
                                    i3 = 6;
                                } else if (b == 2) {
                                    i3 = 7;
                                }
                                e eVar = this.y1;
                                eVar.getMediaDataController().Q0(this.m1, 50, 0, 0, i3, this.G, 1, eVar.getClassGuid(), nmaVarArr[i3].p, null, null);
                            }
                            i3 = i25;
                            e eVar2 = this.y1;
                            eVar2.getMediaDataController().Q0(this.m1, 50, 0, 0, i3, this.G, 1, eVar2.getClassGuid(), nmaVarArr[i3].p, null, null);
                        }
                    }
                }
            }
            int i26 = tlaVarArr2[z ? 1 : 0].F;
            if (i26 != 8 && !t0(i26)) {
                tla tlaVar10 = tlaVarArr2[z ? 1 : 0];
                if (tlaVar10.F == 9) {
                    if (r0()) {
                        tlaVarArr2[z ? 1 : 0].w.b.setVisibility(8);
                        tlaVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                    } else {
                        tlaVarArr2[z ? 1 : 0].w.b.setVisibility(0);
                        tlaVarArr2[z ? 1 : 0].w.setStickerType(11);
                        tlaVarArr2[z ? 1 : 0].w.f.setVisibility(0);
                        tlaVarArr2[z ? 1 : 0].w.f.h(f(), false);
                    }
                    tlaVarArr2[z ? 1 : 0].w.d.setText(xd6.M0(2131747969, null));
                    v86 v86Var = tlaVarArr2[z ? 1 : 0].w.e;
                    if (s0()) {
                        str = xd6.M0(2131747970, null);
                    }
                    v86Var.setText(str);
                    tlaVarArr2[z ? 1 : 0].w.f.setOnClickListener(new xia(this, (byte) 3));
                    i5 = 8;
                } else {
                    tlaVar10.w.b.setVisibility(0);
                    tlaVarArr2[z ? 1 : 0].w.setStickerType(1);
                    tlaVarArr2[z ? 1 : 0].w.d.setText(xd6.M0(2131747890, null));
                    tlaVarArr2[z ? 1 : 0].w.e.setText(xd6.M0(2131745527, null));
                    i5 = 8;
                    tlaVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                }
            } else {
                tla tlaVar11 = tlaVarArr2[z ? 1 : 0];
                pka pkaVar2 = tlaVar11.w;
                boolean t0 = t0(tlaVar11.F);
                int s1 = s1(tlaVarArr2[z ? 1 : 0].F);
                de0 de0Var = pkaVar2.b;
                d51 d51Var = pkaVar2.f;
                if (!t0 && !r0() && !l0()) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
                de0Var.setVisibility(i4);
                if (t0) {
                    d51Var.setVisibility(0);
                    d51Var.h(xd6.M0(2131744454, null), false);
                    i5 = 8;
                } else if (r0()) {
                    i5 = 8;
                    d51Var.setVisibility(8);
                } else {
                    i5 = 8;
                    pkaVar2.setStickerType(11);
                    if (!q0()) {
                        i6 = 0;
                    } else {
                        i6 = 8;
                    }
                    d51Var.setVisibility(i6);
                    d51Var.h(f(), false);
                }
                nta ntaVar = pkaVar2.d;
                if (t0) {
                    ntaVar.setText(xd6.M0(2131744432, null));
                    pkaVar2.e.setText(xd6.M0(2131744433, null));
                } else {
                    if (!q0()) {
                        if (s0()) {
                            i7 = 2131747899;
                        } else {
                            i7 = 2131747870;
                        }
                    } else {
                        i7 = 2131747927;
                    }
                    ntaVar.setText(xd6.M0(i7, null));
                    v86 v86Var2 = pkaVar2.e;
                    if (s0()) {
                        str = xd6.M0(2131747871, null);
                    }
                    v86Var2.setText(str);
                }
                d51Var.setOnClickListener(new zw8(this, t0, s1, (byte) 1));
            }
            z7 = false;
            tlaVarArr2[z ? 1 : 0].h.setVisibility(0);
            mb9Var3 = mb9Var2;
        }
        int i27 = i14;
        tla tlaVar12 = tlaVarArr2[z ? 1 : 0];
        tlaVar12.b = z4;
        D1(tlaVar12, z7);
        tlaVarArr2[z ? 1 : 0].x.x1(i27);
        tlaVarArr2[z ? 1 : 0].h.c0();
        if (mb9Var3 != null) {
            tlaVarArr2[z ? 1 : 0].h.setRecycledViewPool(mb9Var3);
            tlaVarArr2[z ? 1 : 0].n.setRecycledViewPool(mb9Var3);
        }
        if (this.A0 == 2) {
            if (cpaVar != null) {
                z11 = cpaVar.L;
            } else {
                z11 = aVar.o0;
            }
            if (z11) {
                this.C0 = true;
                if (cpaVar != null) {
                    cpaVar.o(true);
                } else {
                    aVar.o(true);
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

    public void J0(SparseArray sparseArray) {
    }

    public void K0() {
    }

    public void Q0() {
    }

    public void R0(boolean z) {
    }

    public int c1(int i) {
        return i;
    }

    @Override
    public final void o(ag3 ag3Var) {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void u(ag3 ag3Var) {
    }

    @Override
    public final void v(ag3 ag3Var) {
    }
}

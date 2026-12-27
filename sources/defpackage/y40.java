package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
public final class y40 extends d01 implements a38, ax3 {
    public static y40 R2;
    public static final float[] S2 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public final o40 A1;
    public float A2;
    public final p40 B1;
    public int B2;
    public final d40 C1;
    public long C2;
    public final e40 D1;
    public long D2;
    public final p40 E1;
    public boolean E2;
    public final t7 F1;
    public float F2;
    public final ll2 G1;
    public final o1 G2;
    public c8 H1;
    public j40 H2;
    public final f40 I1;
    public long I2;
    public final boolean J1;
    public float J2;
    public final mh6 K1;
    public final l40 K2;
    public final q40 L1;
    public ValueAnimator L2;
    public final i5b M1;
    public int M2;
    public final t7 N1;
    public boolean N2;
    public final c8b O1;
    public int O2;
    public final x7 P1;
    public int P2;
    public boolean Q1;
    public int Q2;
    public final c8[] R1;
    public final TextView S1;
    public final t7 T1;
    public final c8 U1;
    public final c8 V1;
    public final c8 W1;
    public final c8 X1;
    public final ImageView Y1;
    public final hw8 Z1;
    public final b40 a2;
    public final vg0 b2;
    public final t7 c2;
    public final t7 d2;
    public boolean e2;
    public final View[] f2;
    public final z8b g2;
    public long h2;
    public boolean i2;
    public boolean j2;
    public final View k1;
    public int k2;
    public final n40 l1;
    public int l2;
    public final View m1;
    public final boolean m2;
    public final View n1;
    public final boolean n2;
    public boolean o1;
    public fq7 o2;
    public boolean p1;
    public ArrayList p2;
    public final g40 q1;
    public vh7 q2;
    public final xh6 r1;
    public boolean r2;
    public final x40 s1;
    public int s2;
    public final LinearLayout t1;
    public String t2;
    public final TextView u1;
    public AnimatorSet u2;
    public final TextView v1;
    public int v2;
    public final b40 w1;
    public int w2;
    public final z71 x1;
    public final int x2;
    public final z71 y1;
    public final LaunchActivity y2;
    public final e76 z1;
    public int z2;

    public y40(Activity activity, final krd krdVar) {
        super(1, krdVar, (Context) activity, true);
        int i;
        boolean z;
        s6 s6Var;
        boolean z2;
        TLRPC.User b2;
        int i2;
        int i3;
        c8[] c8VarArr = new c8[6];
        this.R1 = c8VarArr;
        View[] viewArr = new View[5];
        this.f2 = viewArr;
        this.j2 = true;
        this.k2 = -1;
        this.s2 = Integer.MAX_VALUE;
        this.A2 = -1.0f;
        this.F2 = -1.0f;
        this.G2 = new o1(this, (byte) 5);
        this.K2 = new l40(this);
        this.n = true;
        D();
        vh7 vh7Var = MediaController.x().y0;
        if (vh7Var != null) {
            i = vh7Var.K1;
            this.a = i;
        } else {
            i = mfe.w0;
            this.a = i;
        }
        this.y2 = (LaunchActivity) activity;
        this.x2 = cx3.q(i).k();
        e38.f(this.a).b(this, e38.h2);
        e38.f(this.a).b(this, e38.i2);
        e38.f(this.a).b(this, e38.j2);
        e38.f(this.a).b(this, e38.g2);
        e38.f(this.a).b(this, e38.a2);
        e38.f(this.a).b(this, e38.Z1);
        e38.f(this.a).b(this, e38.M0);
        e38.f(this.a).b(this, e38.N0);
        e38.f(this.a).b(this, e38.b4);
        e38.e().b(this, e38.S4);
        m40 m40Var = new m40(this, activity);
        this.b = m40Var;
        m40Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i4 = this.v0;
        viewGroup.setPadding(i4, 0, i4, 0);
        n40 n40Var = new n40(this, activity, krdVar, (byte) 0);
        this.l1 = n40Var;
        n40Var.setBackgroundColor(0);
        n40Var.setBackButtonImage(2131231249);
        int i5 = ord.xj;
        qsd.l(n40Var, 1, i5, krdVar);
        qsd.l(n40Var, 3, ord.wj, krdVar);
        qsd.l(n40Var, 5, i5, krdVar);
        qsd.l(n40Var, 6, ord.yj, krdVar);
        n40Var.setOccupyStatusBar(true);
        s6 y = n40Var.y();
        y.setLayoutParams(tzg.e(-1, -1, 119));
        View view = new View(activity);
        this.k1 = view;
        qsd.h(ord.b5, krdVar, view);
        n40Var.addView(view, 0, tzg.e(-1, -1, 119));
        view.setAlpha(0.0f);
        n40Var.setAlpha(0.0f);
        n40Var.setActionBarMenuOnItemClick(new u8(this, (byte) 3));
        View view2 = new View(activity);
        this.m1 = view2;
        view2.setAlpha(0.0f);
        view2.setBackgroundResource(2131231246);
        View view3 = new View(activity);
        this.n1 = view3;
        qsd.h(ord.P5, krdVar, view3);
        b40 b40Var = new b40(this, activity, (byte) 2);
        this.w1 = b40Var;
        o40 o40Var = new o40(this, activity);
        this.A1 = o40Var;
        b40Var.addView(o40Var, tzg.d(44, 44.0f, 53, 0.0f, 20.0f, 20.0f, 0.0f));
        p40 p40Var = new p40(this, activity, activity, (byte) 0);
        this.B1 = p40Var;
        b40Var.addView(p40Var, tzg.d(-1, -2.0f, 51, 20.0f, 20.0f, 20.0f, 0.0f));
        p40 p40Var2 = new p40(this, activity, activity, (byte) 1);
        this.E1 = p40Var2;
        b40Var.addView(p40Var2, tzg.d(-1, -2.0f, 51, 14.0f, 47.0f, 20.0f, 0.0f));
        q40 q40Var = new q40(this, activity, krdVar);
        this.L1 = q40Var;
        q40Var.setLineWidth(4);
        q40Var.setDelegate(new g4a(this, (byte) 7));
        q40Var.setReportChanges(true);
        b40Var.addView(q40Var, tzg.d(-1, 44.0f, 51, 5.0f, 67.0f, 5.0f, 0.0f));
        z8b z8bVar = new z8b(new mt4(0.0f));
        a9b a9bVar = new a9b();
        a9bVar.b(750.0f);
        a9bVar.a(1.0f);
        z8bVar.m = a9bVar;
        z8bVar.b(new y30(this, (byte) 0));
        this.g2 = z8bVar;
        mh6 mh6Var = new mh6(activity);
        this.K1 = mh6Var;
        mh6Var.setVisibility(4);
        qsd.h(ord.Cj, krdVar, mh6Var);
        mh6Var.setProgressColor(ord.u0(ord.Ej, this.K0));
        b40Var.addView(mh6Var, tzg.d(-1, 2.0f, 51, 21.0f, 90.0f, 21.0f, 0.0f));
        i5b i5bVar = new i5b(activity);
        this.M1 = i5bVar;
        i5bVar.setTextSize(12);
        i5bVar.l("0:00", false);
        int i6 = ord.Bj;
        qsd.W(i5bVar, i6, krdVar);
        i5bVar.setImportantForAccessibility(2);
        b40Var.addView(i5bVar, tzg.d(100, -2.0f, 51, 20.0f, 98.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.S1 = textView;
        textView.setTextSize(1, 12.0f);
        qsd.X(textView, i6, krdVar);
        textView.setGravity(17);
        textView.setImportantForAccessibility(2);
        b40Var.addView(textView, tzg.d(-2, -2.0f, 53, 0.0f, 96.0f, 20.0f, 0.0f));
        t7 t7Var = new t7(activity, null, 0, ord.u0(i6, this.K0), false, krdVar);
        this.N1 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setShowSubmenuByMove(false);
        t7Var.setAdditionalYOffset(-an.M(224.0f));
        t7Var.setContentDescription(qo6.M0(2131754800, null));
        t7Var.setDelegate(new l30(this, (byte) 0));
        c8b c8bVar = new c8b();
        this.O1 = c8bVar;
        t7Var.setIcon(c8bVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        x7 x7Var = new x7(getContext(), krdVar);
        this.P1 = x7Var;
        x7Var.setRoundRadiusDp(6.0f);
        x7Var.setDrawShadow(true);
        x7Var.setOnValueChange(new m30(this, (byte) 0));
        c8VarArr[0] = t7Var.e(0, 2131232388, qo6.M0(2131744719, null));
        c8VarArr[1] = t7Var.e(1, 2131232387, qo6.M0(2131744720, null));
        c8VarArr[2] = t7Var.e(2, 2131232386, qo6.M0(2131744721, null));
        c8VarArr[3] = t7Var.e(3, 2131232385, qo6.M0(2131744723, null));
        c8VarArr[4] = t7Var.e(4, 2131232390, qo6.M0(2131744717, null));
        c8VarArr[5] = t7Var.e(5, 2131232389, qo6.M0(2131744718, null));
        if (an.p >= 3.0f) {
            t7Var.setPadding(0, 1, 0, 0);
        }
        t7Var.setAdditionalXOffset(an.M(8.0f));
        t7Var.setAdditionalYOffset(-an.M(400.0f));
        t7Var.setShowedFromBottom(true);
        b40Var.addView(t7Var, tzg.d(36, 36.0f, 53, 0.0f, 86.0f, 20.0f, 0.0f));
        t7Var.setOnClickListener(new s(this, fArr, (byte) 19));
        t7Var.setOnLongClickListener(new u0(this, krdVar, (byte) 1));
        R0(false);
        b40 b40Var2 = new b40(this, activity, (byte) 0);
        b40Var.addView(b40Var2, tzg.d(-1, 66.0f, 51, 0.0f, 111.0f, 0.0f, 0.0f));
        t7 t7Var2 = new t7(activity, null, 0, 0, false, krdVar);
        this.T1 = t7Var2;
        viewArr[0] = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setShowSubmenuByMove(false);
        t7Var2.setAdditionalYOffset(-an.M(166.0f));
        int i7 = ord.c6;
        e4a d0 = ord.d0(ord.u0(i7, this.K0), 1, an.M(18.0f));
        msd M = qsd.M(i7);
        t7Var2.setBackground(d0);
        qsd.j(t7Var2, d0, null, M, krdVar);
        b40Var2.addView(t7Var2, tzg.e(48, 48, 51));
        t7Var2.setOnClickListener(new View.OnClickListener(this) {
            public final y40 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r2;
                y40 y40Var = this.b;
                switch (b) {
                    case 0:
                        y40Var.U0();
                        y40Var.T1.U(null, null);
                        return;
                    default:
                        f40 f40Var = y40Var.I1;
                        vh7 vh7Var2 = MediaController.x().y0;
                        if (vh7Var2 != null) {
                            boolean z3 = true;
                            y66 J = y66.J(y40Var.c, y40Var.K0, view4, true);
                            y66 z0 = y40Var.z0(J, vh7Var2);
                            if (!y40Var.E0()) {
                                J.l(2131232405, qo6.M0(2131753870, null), new s30(J, z0, (byte) 0), !y40Var.r2);
                                if (!y40Var.r2 && J.B() != null) {
                                    J.B().setRightIcon(2131232074);
                                }
                                J.k();
                            }
                            J.l(2131232180, qo6.M0(2131750505, null), new t30(y40Var, J, (byte) 0), !y40Var.r2);
                            J.l(2131232380, qo6.M0(2131745015, null), new t30(y40Var, J, (byte) 1), !y40Var.r2);
                            if (vh7Var2.i1() <= 0) {
                                z3 = false;
                            }
                            J.l(2131232239, qo6.M0(2131744898, null), new t30(y40Var, J, (byte) 2), z3);
                            if (y40Var.J1) {
                                c8 c8Var = new c8(0, J.d, J.e, false, false);
                                J.c(c8Var);
                                y40Var.H1 = c8Var;
                                c8Var.k(qo6.M0(2131743038, null), 2131231925, null);
                                y40Var.H1.setOnClickListener(new s(y40Var, J, (byte) 20));
                                an.F2(f40Var);
                                y40Var.H1.addView(f40Var, 0, tzg.c(-1.0f, -1));
                                y40Var.updateColors();
                            }
                            J.m(2131232123, new t30(y40Var, J, (byte) 3), qo6.M0(2131746209, null), y40Var.E0(), true);
                            J.a0(an.M(64.0f));
                            J.c0();
                            return;
                        }
                        return;
                }
            }
        });
        this.U1 = t7Var2.e(3, 2131232587, qo6.M0(2131745835, null));
        this.V1 = t7Var2.e(4, 2131232586, qo6.M0(2131745838, null));
        t7Var2.a(-1).getLayoutParams().height = an.M(4.0f);
        this.W1 = t7Var2.e(2, 2131232588, qo6.M0(2131744878, null));
        t7Var2.a(-1).getLayoutParams().height = an.M(4.0f);
        this.X1 = t7Var2.e(1, 2131232582, qo6.M0(2131745588, null));
        t7Var2.setShowedFromBottom(true);
        t7Var2.setDelegate(new l30(this, (byte) 1));
        int i8 = ord.Fj;
        int u0 = ord.u0(i8, this.K0);
        float scaledTouchSlop = ViewConfiguration.get(activity).getScaledTouchSlop();
        d40 d40Var = new d40(this, activity, scaledTouchSlop);
        this.C1 = d40Var;
        viewArr[1] = d40Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        d40Var.setScaleType(scaleType);
        d40Var.f(2131624157, 20, 20, null);
        d40Var.h(u0, "Triangle 3");
        d40Var.h(u0, "Triangle 4");
        d40Var.h(u0, "Rectangle 4");
        e4a d02 = ord.d0(ord.u0(i7, this.K0), 1, an.M(22.0f));
        msd M2 = qsd.M(i7);
        d40Var.setBackground(d02);
        qsd.j(d40Var, d02, null, M2, krdVar);
        b40Var2.addView(d40Var, tzg.e(48, 48, 51));
        d40Var.setContentDescription(qo6.M0(2131754795, null));
        ImageView imageView = new ImageView(activity);
        this.Y1 = imageView;
        viewArr[2] = imageView;
        imageView.setScaleType(scaleType);
        hw8 hw8Var = new hw8(28);
        this.Z1 = hw8Var;
        imageView.setImageDrawable(hw8Var);
        hw8Var.a(!MediaController.x().G(), false);
        qsd.s(imageView, i8, krdVar, PorterDuff.Mode.MULTIPLY);
        e4a d03 = ord.d0(ord.u0(i7, this.K0), 1, an.M(24.0f));
        msd M3 = qsd.M(i7);
        imageView.setBackground(d03);
        qsd.j(imageView, d03, null, M3, krdVar);
        b40Var2.addView(imageView, tzg.e(48, 48, 51));
        imageView.setOnClickListener(new o30((byte) 0));
        e40 e40Var = new e40(this, activity, scaledTouchSlop);
        this.D1 = e40Var;
        viewArr[3] = e40Var;
        e40Var.setScaleType(scaleType);
        e40Var.f(2131624157, 20, 20, null);
        e40Var.h(u0, "Triangle 3");
        e40Var.h(u0, "Triangle 4");
        e40Var.h(u0, "Rectangle 4");
        e40Var.setRotation(180.0f);
        e4a d04 = ord.d0(ord.u0(i7, this.K0), 1, an.M(22.0f));
        msd M4 = qsd.M(i7);
        e40Var.setBackground(d04);
        qsd.j(e40Var, d04, null, M4, krdVar);
        b40Var2.addView(e40Var, tzg.e(48, 48, 51));
        e40Var.setContentDescription(qo6.M0(2131747819, null));
        t7 t7Var3 = new t7(activity, null, 0, u0, false, krdVar);
        this.F1 = t7Var3;
        viewArr[4] = t7Var3;
        ll2 ll2Var = new ll2(activity, 2131231253, krdVar);
        this.G1 = ll2Var;
        t7Var3.setIcon(ll2Var);
        t7Var3.setLongClickEnabled(false);
        t7Var3.setAdditionalYOffset(-an.M(197.0f));
        e4a d05 = ord.d0(ord.u0(i7, this.K0), 1, an.M(18.0f));
        msd M5 = qsd.M(i7);
        t7Var3.setBackground(d05);
        qsd.j(t7Var3, d05, null, M5, krdVar);
        t7Var3.setOnClickListener(new View.OnClickListener(this) {
            public final y40 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r2;
                y40 y40Var = this.b;
                switch (b) {
                    case 0:
                        y40Var.U0();
                        y40Var.T1.U(null, null);
                        return;
                    default:
                        f40 f40Var = y40Var.I1;
                        vh7 vh7Var2 = MediaController.x().y0;
                        if (vh7Var2 != null) {
                            boolean z3 = true;
                            y66 J = y66.J(y40Var.c, y40Var.K0, view4, true);
                            y66 z0 = y40Var.z0(J, vh7Var2);
                            if (!y40Var.E0()) {
                                J.l(2131232405, qo6.M0(2131753870, null), new s30(J, z0, (byte) 0), !y40Var.r2);
                                if (!y40Var.r2 && J.B() != null) {
                                    J.B().setRightIcon(2131232074);
                                }
                                J.k();
                            }
                            J.l(2131232180, qo6.M0(2131750505, null), new t30(y40Var, J, (byte) 0), !y40Var.r2);
                            J.l(2131232380, qo6.M0(2131745015, null), new t30(y40Var, J, (byte) 1), !y40Var.r2);
                            if (vh7Var2.i1() <= 0) {
                                z3 = false;
                            }
                            J.l(2131232239, qo6.M0(2131744898, null), new t30(y40Var, J, (byte) 2), z3);
                            if (y40Var.J1) {
                                c8 c8Var = new c8(0, J.d, J.e, false, false);
                                J.c(c8Var);
                                y40Var.H1 = c8Var;
                                c8Var.k(qo6.M0(2131743038, null), 2131231925, null);
                                y40Var.H1.setOnClickListener(new s(y40Var, J, (byte) 20));
                                an.F2(f40Var);
                                y40Var.H1.addView(f40Var, 0, tzg.c(-1.0f, -1));
                                y40Var.updateColors();
                            }
                            J.m(2131232123, new t30(y40Var, J, (byte) 3), qo6.M0(2131746209, null), y40Var.E0(), true);
                            J.a0(an.M(64.0f));
                            J.c0();
                            return;
                        }
                        return;
                }
            }
        });
        b40Var2.addView(t7Var3, tzg.e(48, 48, 51));
        f40 f40Var = new f40(this, activity, (byte) 0);
        this.I1 = f40Var;
        this.J1 = true;
        try {
            f40Var.setRouteSelector(hg1.c(activity).a());
        } catch (Exception e) {
            mk4.g(e, true);
            this.J1 = false;
        }
        this.I1.setVisibility(4);
        ll2 ll2Var2 = this.G1;
        if (ll2Var2 != null) {
            ll2Var2.a(fq.w());
        }
        this.F1.setShowedFromBottom(true);
        this.F1.setDelegate(new l30(this, (byte) 2));
        this.F1.setContentDescription(qo6.M0(2131754834, null));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.t1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        int i9 = 8;
        linearLayout.setVisibility(8);
        this.b.addView(linearLayout, tzg.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new s8((byte) 15));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(2131232456);
        qsd.s(imageView2, ord.Q5, krdVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView2, tzg.o(-2, -2));
        TextView textView2 = new TextView(activity);
        this.u1 = textView2;
        int i10 = ord.R5;
        qsd.X(textView2, i10, krdVar);
        textView2.setGravity(17);
        textView2.setText(qo6.M0(2131747812, null));
        textView2.setTypeface(an.o());
        textView2.setTextSize(1, 17.0f);
        textView2.setPadding(an.M(40.0f), 0, an.M(40.0f), 0);
        linearLayout.addView(textView2, tzg.t(-2, -2, 17, 0, 11, 0, 0));
        TextView textView3 = new TextView(activity);
        this.v1 = textView3;
        qsd.X(textView3, i10, krdVar);
        textView3.setGravity(17);
        textView3.setTextSize(1, 15.0f);
        textView3.setPadding(an.M(40.0f), 0, an.M(40.0f), 0);
        linearLayout.addView(textView3, tzg.t(-2, -2, 17, 0, 6, 0, 0));
        g40 g40Var = new g40(this, activity);
        this.q1 = g40Var;
        g40Var.setClipToPadding(false);
        getContext();
        xh6 xh6Var = new xh6(1, false);
        this.r1 = xh6Var;
        g40Var.setLayoutManager(xh6Var);
        g40Var.setHorizontalScrollBarEnabled(false);
        g40Var.setVerticalScrollBarEnabled(false);
        this.b.addView(g40Var, tzg.e(-1, -1, 51));
        x40 x40Var = new x40(this, activity);
        this.s1 = x40Var;
        g40Var.setAdapter(x40Var);
        qsd.l(g40Var, 21, ord.u5, krdVar);
        g40Var.setOnItemClickListener(new m5((byte) 1));
        g40Var.setOnItemLongClickListener(new l30(this, (byte) 3));
        g40Var.setOnScrollListener(new x(this, (byte) 6));
        z71 z71Var = new z71(krdVar, activity, true);
        z71Var.setRoundRadius(24);
        this.x1 = z71Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "+ ");
        spannableStringBuilder.setSpan(new hr2(2131231184, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) qo6.M0(2131753878, null));
        z71Var.setText(spannableStringBuilder);
        z71Var.setOnClickListener(new View.OnClickListener(this) {
            public final y40 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r3;
                krd krdVar2 = krdVar;
                y40 y40Var = this.b;
                switch (b) {
                    case 0:
                        vh7 vh7Var2 = MediaController.x().y0;
                        if (vh7Var2 != null && y40Var.y2 != null) {
                            y40Var.H0(vh7Var2, true, new wd((byte) 10), false);
                            y40Var.K0(true);
                            sw2.v(null, 2131753866, new x51((FrameLayout) y40Var.b, krdVar2), 2131624202, 36);
                            return;
                        }
                        return;
                    default:
                        vh7 vh7Var3 = MediaController.x().y0;
                        if (vh7Var3 != null && y40Var.y2 != null) {
                            y40Var.H0(vh7Var3, false, new wd((byte) 10), false);
                            y40Var.K0(false);
                            sw2.v(null, 2131753865, new x51((FrameLayout) y40Var.b, krdVar2), 2131624068, 36);
                            return;
                        }
                        return;
                }
            }
        });
        this.w1.addView(z71Var, tzg.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        z71 z71Var2 = new z71(krdVar, activity, true);
        z71Var2.setRoundRadius(24);
        z71Var2.e();
        this.y1 = z71Var2;
        z71Var2.setText(qo6.M0(2131753871, null));
        z71Var2.setOnClickListener(new View.OnClickListener(this) {
            public final y40 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r3;
                krd krdVar2 = krdVar;
                y40 y40Var = this.b;
                switch (b) {
                    case 0:
                        vh7 vh7Var2 = MediaController.x().y0;
                        if (vh7Var2 != null && y40Var.y2 != null) {
                            y40Var.H0(vh7Var2, true, new wd((byte) 10), false);
                            y40Var.K0(true);
                            sw2.v(null, 2131753866, new x51((FrameLayout) y40Var.b, krdVar2), 2131624202, 36);
                            return;
                        }
                        return;
                    default:
                        vh7 vh7Var3 = MediaController.x().y0;
                        if (vh7Var3 != null && y40Var.y2 != null) {
                            y40Var.H0(vh7Var3, false, new wd((byte) 10), false);
                            y40Var.K0(false);
                            sw2.v(null, 2131753865, new x51((FrameLayout) y40Var.b, krdVar2), 2131624068, 36);
                            return;
                        }
                        return;
                }
            }
        });
        this.w1.addView(z71Var2, tzg.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        fq7 fq7Var = MediaController.x().U0;
        this.o2 = fq7Var;
        if (fq7Var != null) {
            z = true;
        } else {
            z = false;
        }
        this.m2 = z;
        this.l1.q0 = z;
        this.n2 = E0();
        this.p2 = MediaController.x().V0;
        if (E0()) {
            s6Var = y;
            this.c2 = s6Var.a(8, 2131232057);
        } else {
            s6Var = y;
        }
        t7 a = s6Var.a(0, 2131232517);
        a.N();
        a.L = new h40(this, (byte) 0);
        this.d2 = a;
        a.setContentDescription(qo6.M0(2131745398, null));
        EditTextBoldCursor searchField = a.getSearchField();
        searchField.setHint(qo6.M0(2131745398, null));
        int i11 = ord.xj;
        qsd.X(searchField, i11, krdVar);
        qsd.D(searchField, ord.Bj, krdVar);
        qsd.l(searchField, 30, i11, krdVar);
        if (z) {
            g40Var.z1();
            p0(ord.u0(ord.U6, krdVar));
            this.l1.setAlpha(1.0f);
            this.k1.setAlpha(0.0f);
            l40 l40Var = this.K2;
            n40 n40Var2 = this.l1;
            Float valueOf = Float.valueOf(0.0f);
            l40Var.getClass();
            l40Var.a(n40Var2, valueOf);
        }
        if (this.p2.size() > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        x40Var.h = z2;
        if (z2) {
            g40Var.setVisibility(0);
            g40Var.setTranslationY(0.0f);
        } else {
            g40Var.setVisibility(8);
            g40Var.setTranslationY(an.q.y);
        }
        x40Var.f();
        this.l1.setTitle(qo6.M0(2131753905, null));
        fq7 fq7Var2 = this.o2;
        if (fq7Var2 != null) {
            int i12 = (fq7Var2.b > mfe.h(this.a).e() ? 1 : (fq7Var2.b == mfe.h(this.a).e() ? 0 : -1));
            n40 n40Var3 = this.l1;
            if (i12 == 0) {
                n40Var3.setTitle(qo6.M0(2131746207, null));
            } else {
                n40Var3.setTitle(qo6.a0(null, null, 2131746208, dm3.s(this.o2.b)));
            }
        } else if (vh7Var != null && MediaController.x().G0 == null) {
            long E0 = vh7.E0(vh7Var.k);
            boolean B = dm3.B(E0);
            int i13 = this.a;
            if (B) {
                TLRPC.EncryptedChat c1 = kq7.w1(i13).c1(Integer.valueOf((int) (E0 & 4294967295L)));
                if (c1 != null && (b2 = kq7.w1(this.a).b2(Long.valueOf(c1.user_id))) != null) {
                    this.l1.setTitle(b03.m(0, b2.first_name, b2.last_name));
                }
            } else if (E0 == mfe.h(i13).e()) {
                int i14 = (vh7Var.W1() > 2666000L ? 1 : (vh7Var.W1() == 2666000L ? 0 : -1));
                n40 n40Var4 = this.l1;
                if (i14 == 0) {
                    n40Var4.setTitle(qo6.M0(2131754205, null));
                } else {
                    n40Var4.setTitle(qo6.M0(2131745463, null));
                }
            } else {
                boolean D = dm3.D(E0);
                int i15 = this.a;
                if (D) {
                    TLRPC.User b22 = kq7.w1(i15).b2(Long.valueOf(E0));
                    if (b22 != null) {
                        this.l1.setTitle(b03.m(0, b22.first_name, b22.last_name));
                    }
                } else {
                    TLRPC.Chat O0 = kq7.w1(i15).O0(Long.valueOf(-E0));
                    if (O0 != null) {
                        this.l1.setTitle(O0.title);
                    }
                }
            }
        }
        if (E0()) {
            z71Var.setVisibility(8);
            z71Var2.setVisibility(8);
            e76 e76Var = new e76(new i40(this, (byte) 0));
            this.z1 = e76Var;
            e76Var.h(g40Var);
        }
        ViewGroup viewGroup2 = this.b;
        b40 b40Var3 = this.w1;
        int i16 = 52;
        if (!E0() && !this.r2) {
            i2 = 52;
        } else {
            i2 = 0;
        }
        viewGroup2.addView(b40Var3, tzg.e(-1, i2 + 179, 83));
        this.b.addView(this.n1, new FrameLayout.LayoutParams(-1, an.i1(), 83));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.w1.getLayoutParams();
        if (!E0() && !this.r2) {
            i3 = 52;
        } else {
            i3 = 0;
        }
        layoutParams.height = an.M(i3 + 179);
        ((FrameLayout.LayoutParams) this.n1.getLayoutParams()).bottomMargin = an.M(179 + ((E0() || this.r2) ? 0 : 0));
        this.b.addView(this.m1, tzg.c(3.0f, -1));
        this.b.addView(this.l1);
        b40 b40Var4 = new b40(this, activity, (byte) 1);
        this.a2 = b40Var4;
        b40Var4.setAlpha(0.0f);
        b40Var4.setVisibility(4);
        this.c.addView(b40Var4);
        vg0 vg0Var = new vg0(activity);
        this.b2 = vg0Var;
        vg0Var.setAspectFit(true);
        vg0Var.setRoundRadius(an.M(8.0f));
        vg0Var.setScaleX(0.9f);
        vg0Var.setScaleY(0.9f);
        b40Var4.addView(vg0Var, tzg.d(-1, -1.0f, 51, 30.0f, 30.0f, 30.0f, 30.0f));
        W0(false);
        T0();
        if (this.p1 && x40Var.b() == 0) {
            i9 = 0;
        }
        linearLayout.setVisibility(i9);
        P0();
    }

    public static boolean B0(float f, float f2) {
        if (Math.abs(f - f2) < 0.05f) {
            return true;
        }
        return false;
    }

    public static oz5 D0(vh7 vh7Var) {
        TLRPC.PhotoSize photoSize;
        TLRPC.Document I0 = vh7Var.I0();
        if (I0 != null) {
            photoSize = hk4.y(I0.thumbs, 360, false, null, false);
        } else {
            photoSize = null;
        }
        if (!(photoSize instanceof TLRPC.TL_photoSize) && !(photoSize instanceof TLRPC.TL_photoSizeProgressive)) {
            photoSize = null;
        }
        if (photoSize != null) {
            return oz5.c(photoSize, I0);
        }
        String v0 = vh7Var.v0(true);
        if (v0 == null) {
            return null;
        }
        return oz5.g(v0);
    }

    public final void A0() {
        t7 t7Var = this.T1;
        int u0 = ord.u0(((Integer) t7Var.getTag()).intValue(), this.K0);
        int u02 = ord.u0(ord.Fj, this.K0);
        int u03 = ord.u0(ord.c6, this.K0);
        if (!this.N2 || u0 != this.O2) {
            this.O2 = u0;
            t7Var.setIconColor(u0);
        }
        boolean z = this.N2;
        t7 t7Var2 = this.F1;
        if (!z || u02 != this.P2) {
            this.P2 = u02;
            t7Var2.setIconColor(u02);
        }
        if (!this.N2 || u03 != this.Q2) {
            this.Q2 = u03;
            ord.G1(t7Var.getBackground(), u03, true);
            ord.G1(t7Var2.getBackground(), u03, true);
        }
        this.N2 = true;
        this.K1.setProgressColor(ord.u0(ord.Ej, this.K0));
        U0();
        int i = ord.A8;
        t7Var.I(ord.u0(i, this.K0));
        int i2 = ord.y8;
        t7Var2.O(ord.u0(i2, this.K0), false);
        t7Var2.O(ord.u0(i2, this.K0), true);
        t7Var2.I(ord.u0(i, this.K0));
    }

    public final void C0(vh7 vh7Var) {
        ArrayList s;
        TLRPC.TL_document tL_document;
        int i = mfe.w0;
        int i2 = this.a;
        LaunchActivity launchActivity = this.y2;
        if (i != i2) {
            launchActivity.P0(i2);
        }
        Bundle k = kl4.k(3, "onlySelect", "dialogsType", true);
        k.putBoolean("canSelectTopics", true);
        zp3 zp3Var = new zp3(k);
        if (vh7Var.i1() < 0) {
            if (!(vh7Var.I0() instanceof TLRPC.TL_document)) {
                return;
            }
            tL_document = (TLRPC.TL_document) vh7Var.I0();
            s = null;
        } else {
            s = qz6.s(vh7Var);
            tL_document = null;
        }
        zp3Var.H2 = new mv(this, s, tL_document, vh7Var, (byte) 1);
        launchActivity.u0(zp3Var);
        dismiss();
    }

    public final boolean E0() {
        fq7 fq7Var = this.o2;
        if (fq7Var != null && fq7Var.b == mfe.h(this.a).e()) {
            return true;
        }
        return false;
    }

    public final void F0(int i) {
        LaunchActivity launchActivity;
        vh7 vh7Var = MediaController.x().y0;
        if (vh7Var != null && (launchActivity = this.y2) != null) {
            if (i == 1) {
                C0(vh7Var);
            } else if (i == 2) {
                L0(vh7Var);
            } else if (i == 4) {
                int i2 = mfe.w0;
                int i3 = this.a;
                if (i2 != i3) {
                    launchActivity.P0(i3);
                }
                Bundle bundle = new Bundle();
                long E0 = vh7.E0(vh7Var.k);
                if (dm3.B(E0)) {
                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                } else if (dm3.D(E0)) {
                    bundle.putLong("user_id", E0);
                } else {
                    TLRPC.Chat O0 = kq7.w1(this.a).O0(Long.valueOf(-E0));
                    if (O0 != null && O0.migrated_to != null) {
                        bundle.putLong("migrated_to", E0);
                        E0 = -O0.migrated_to.channel_id;
                    }
                    bundle.putLong("chat_id", -E0);
                }
                bundle.putInt("message_id", vh7Var.i1());
                e38.f(this.a).k(e38.s, new Object[0]);
                launchActivity.v0(new rx1(bundle), false, false);
                dismiss();
            } else if (i == 5) {
                G0(vh7Var);
            } else if (i == 6) {
                sl2.R().a0(MediaController.x().v());
                this.I1.performClick();
            } else if (i == 7) {
                H0(vh7Var, false, new p30(this, vh7Var, (byte) 0), false);
            } else if (i == 8) {
                vja vjaVar = new vja(getContext(), true, null, new r30(this, (byte) 0), null);
                vjaVar.b2 = true;
                vjaVar.T1 = false;
                vjaVar.i2.O(true);
                vjaVar.show();
            }
        }
    }

    public final void G0(vh7 vh7Var) {
        String str;
        if (Build.VERSION.SDK_INT <= 28 || a41.b) {
            LaunchActivity launchActivity = this.y2;
            if (launchActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                launchActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
        }
        String D = hk4.D(vh7Var.I0());
        if (TextUtils.isEmpty(D)) {
            D = vh7Var.W0();
        }
        String str2 = D;
        String str3 = vh7Var.k.attachPath;
        if (str3 != null && str3.length() > 0 && !xr1.t(str3)) {
            str3 = null;
        }
        if (str3 == null || str3.length() == 0) {
            hk4.I(this.a);
            str3 = hk4.P(vh7Var.k, false, true).toString();
        }
        if (vh7Var.I0() != null) {
            str = vh7Var.I0().mime_type;
        } else {
            str = "";
        }
        String str4 = str;
        String str5 = str3;
        MediaController.b0(str5, this.y2, 3, str2, str4, new r30(this, (byte) 1));
    }

    public final void H0(vh7 vh7Var, boolean z, Runnable runnable, boolean z2) {
        TLRPC.Document I0 = vh7Var.I0();
        if (I0 == null) {
            return;
        }
        long j = I0.id;
        ?? tLMethod = new TLMethod();
        tLMethod.unsave = !z;
        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
        tLMethod.id = tL_inputDocument;
        tL_inputDocument.id = j;
        tL_inputDocument.access_hash = I0.access_hash;
        byte[] bArr = I0.file_reference;
        tL_inputDocument.file_reference = bArr;
        if (bArr == null) {
            tL_inputDocument.file_reference = new byte[0];
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new v30(this, z2, vh7Var, z, runnable, j, I0));
    }

    public final boolean I0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y40.I0(boolean):boolean");
    }

    public final void J0(c8 c8Var, boolean z) {
        if (z) {
            int i = ord.Gj;
            c8Var.setTextColor(ord.u0(i, this.K0));
            c8Var.setIconColor(ord.u0(i, this.K0));
            return;
        }
        int i2 = ord.y8;
        c8Var.setTextColor(ord.u0(i2, this.K0));
        c8Var.setIconColor(ord.u0(i2, this.K0));
    }

    @Override
    public final int K() {
        b40 b40Var = this.w1;
        if (b40Var == null) {
            return 0;
        }
        if (this.p2.size() <= 1) {
            return b40Var.getMeasuredHeight() + this.u0;
        }
        int M = an.M(13.0f);
        int translationY = (int) (this.q1.getTranslationY() + ((this.s2 - this.u0) - M));
        if (this.u0 + translationY < a.getCurrentActionBarHeight()) {
            float M2 = an.M(4.0f) + M;
            translationY -= (int) ((a.getCurrentActionBarHeight() - M2) * Math.min(1.0f, ((a.getCurrentActionBarHeight() - translationY) - this.u0) / M2));
        }
        return this.c.getMeasuredHeight() - (translationY + an.m);
    }

    public final void K0(final boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        boolean E0 = E0();
        z71 z71Var = this.y1;
        z71 z71Var2 = this.x1;
        if (!E0 && !this.r2) {
            z71Var2.setVisibility(0);
            z71Var.setVisibility(0);
            ViewPropertyAnimator animate = z71Var2.animate();
            float f5 = 0.0f;
            float f6 = 1.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f);
            if (z) {
                f2 = 0.8f;
            } else {
                f2 = 1.0f;
            }
            ViewPropertyAnimator scaleX = alpha.scaleX(f2);
            if (z) {
                f3 = 0.8f;
            } else {
                f3 = 1.0f;
            }
            ViewPropertyAnimator duration = scaleX.scaleY(f3).setDuration(420L);
            d93 d93Var = d93.h;
            duration.setInterpolator(d93Var).withEndAction(new Runnable(this) {
                public final y40 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    int i = 8;
                    boolean z2 = z;
                    y40 y40Var = this.b;
                    switch (b) {
                        case 0:
                            z71 z71Var3 = y40Var.x1;
                            if (!z2) {
                                i = 0;
                            }
                            z71Var3.setVisibility(i);
                            return;
                        default:
                            z71 z71Var4 = y40Var.y1;
                            if (z2) {
                                i = 0;
                            }
                            z71Var4.setVisibility(i);
                            return;
                    }
                }
            }).start();
            ViewPropertyAnimator animate2 = z71Var.animate();
            if (z) {
                f5 = 1.0f;
            }
            ViewPropertyAnimator alpha2 = animate2.alpha(f5);
            if (!z) {
                f4 = 0.8f;
            } else {
                f4 = 1.0f;
            }
            ViewPropertyAnimator scaleX2 = alpha2.scaleX(f4);
            if (!z) {
                f6 = 0.8f;
            }
            scaleX2.scaleY(f6).setDuration(420L).setInterpolator(d93Var).withEndAction(new Runnable(this) {
                public final y40 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    int i = 8;
                    boolean z2 = z;
                    y40 y40Var = this.b;
                    switch (b) {
                        case 0:
                            z71 z71Var3 = y40Var.x1;
                            if (!z2) {
                                i = 0;
                            }
                            z71Var3.setVisibility(i);
                            return;
                        default:
                            z71 z71Var4 = y40Var.y1;
                            if (z2) {
                                i = 0;
                            }
                            z71Var4.setVisibility(i);
                            return;
                    }
                }
            }).start();
            return;
        }
        z71Var2.setVisibility(8);
        z71Var.setVisibility(8);
    }

    public final void L0(defpackage.vh7 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y40.L0(vh7):void");
    }

    public final void M0(boolean z, boolean z2) {
        vg0 vg0Var = this.b2;
        b40 b40Var = this.a2;
        if (z) {
            if (b40Var.getVisibility() != 0 && !this.e2) {
                b40Var.setTag(1);
                o40 o40Var = this.A1;
                vg0Var.setImageBitmap(o40Var.a[o40Var.b ? 1 : 0].getImageReceiver().m());
                this.e2 = true;
                ica.d(new m30(this, (byte) 1));
                b40Var.setVisibility(0);
                b40Var.animate().alpha(1.0f).setDuration(180L).setListener(new k40(this, (byte) 0)).start();
                vg0Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(180L).start();
            }
        } else if (b40Var.getVisibility() != 0) {
        } else {
            b40Var.setTag(null);
            if (z2) {
                this.e2 = true;
                b40Var.animate().alpha(0.0f).setDuration(180L).setListener(new k40(this, (byte) 1)).start();
                vg0Var.animate().scaleX(0.9f).scaleY(0.9f).setDuration(180L).start();
                return;
            }
            b40Var.setAlpha(0.0f);
            b40Var.setVisibility(4);
            vg0Var.setImageBitmap(null);
            vg0Var.setScaleX(0.9f);
            vg0Var.setScaleY(0.9f);
        }
    }

    @Override
    public final ArrayList N() {
        ArrayList arrayList = new ArrayList();
        k30 k30Var = new k30(this, (byte) 0);
        int i = ord.xj;
        n40 n40Var = this.l1;
        arrayList.add(new ssd(n40Var, 1024, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        int i2 = ord.Bj;
        arrayList.add(new ssd(n40Var, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i2));
        arrayList.add(new ssd(this.b, 0, (Class[]) null, (Paint) null, new Drawable[]{this.t0}, (rsd) null, ord.b5));
        arrayList.add(new ssd(this.K1, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Ej));
        int i3 = ord.q7;
        t7 t7Var = this.N1;
        arrayList.add(new ssd(t7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i3));
        arrayList.add(new ssd(t7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.r7));
        int i4 = ord.Fj;
        t7 t7Var2 = this.T1;
        arrayList.add(new ssd(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var, i4));
        arrayList.add(new ssd(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var, ord.Gj));
        int i5 = ord.y8;
        arrayList.add(new ssd(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var, i5));
        int i6 = ord.A8;
        arrayList.add(new ssd(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var, i6));
        t7 t7Var3 = this.F1;
        arrayList.add(new ssd(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var, i4));
        arrayList.add(new ssd(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var, i5));
        arrayList.add(new ssd(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var, i6));
        d40 d40Var = this.C1;
        arrayList.add(new ssd(d40Var, new qj9[]{d40Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new ssd(d40Var, new qj9[]{d40Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new ssd(d40Var, new qj9[]{d40Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        int i7 = ord.c6;
        arrayList.add(new ssd(d40Var, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i7));
        arrayList.add(new ssd(this.Y1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i7));
        e40 e40Var = this.D1;
        arrayList.add(new ssd(e40Var, new qj9[]{e40Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new ssd(e40Var, new qj9[]{e40Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new ssd(e40Var, new qj9[]{e40Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        arrayList.add(new ssd(e40Var, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i7));
        int i8 = ord.R5;
        arrayList.add(new ssd(this.u1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i8));
        arrayList.add(new ssd(this.v1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i8));
        arrayList.add(new ssd(this.K1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.W6));
        arrayList.add(new ssd(this.K1, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.b6));
        p40 p40Var = this.B1;
        arrayList.add(new ssd(p40Var.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(p40Var.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        p40 p40Var2 = this.E1;
        arrayList.add(new ssd(p40Var2.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i2));
        arrayList.add(new ssd(p40Var2.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i2));
        arrayList.add(new ssd(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.rj));
        return arrayList;
    }

    public final void N0(z40 z40Var, vh7 vh7Var) {
        boolean z;
        y66 J = y66.J(this.c, this.K0, z40Var, true);
        int i = 5;
        if (E0()) {
            J.l(2131232180, qo6.M0(2131750505, null), new u30(this, J, vh7Var, (byte) 3), !this.r2);
            J.l(2131232380, qo6.M0(2131745015, null), new u30(this, J, vh7Var, (byte) 4), !this.r2);
            J.b(2131232123, qo6.M0(2131751521, null), new u30(this, vh7Var, J, (byte) 5), true);
        } else {
            J.l(2131232405, qo6.M0(2131753870, null), new s30(J, z0(J, vh7Var), (byte) 1), !this.r2);
            if (!this.r2 && J.B() != null) {
                J.B().setRightIcon(2131232074);
            }
            J.k();
            J.l(2131232180, qo6.M0(2131750505, null), new u30(this, J, vh7Var, (byte) 6), !this.r2);
            J.l(2131232378, qo6.M0(2131745015, null), new u30(this, J, vh7Var, (byte) 7), !this.r2);
            if (vh7Var.i1() > 0) {
                z = true;
            } else {
                z = false;
            }
            J.l(2131232435, qo6.M0(2131744898, null), new p30(this, vh7Var, (byte) 1), z);
        }
        if (qo6.a0) {
            i = 3;
        }
        J.Y(i);
        J.c0();
    }

    public final void O0() {
        if (this.z2 == 1) {
            this.C2 = System.currentTimeMillis();
            this.A2 = MediaController.x().y0.b0;
            o1 o1Var = this.G2;
            an.r(o1Var);
            an.h3(o1Var);
        }
    }

    public final void P0() {
        int i;
        LinearLayout linearLayout = this.t1;
        if (linearLayout.getVisibility() != 0) {
            return;
        }
        if (this.w1.getVisibility() == 0) {
            i = an.M(150.0f);
        } else {
            i = -an.M(30.0f);
        }
        linearLayout.setTranslationY(((linearLayout.getMeasuredHeight() - this.b.getMeasuredHeight()) - i) / 2);
    }

    @Override
    public final boolean Q(float f, float f2) {
        int i;
        FrameLayout frameLayout = this.H;
        if (frameLayout != null && frameLayout.getChildCount() > 0) {
            View childAt = this.H.getChildAt(0);
            if (f2 >= childAt.getY() + this.H.getY()) {
                if (f2 <= childAt.getY() + this.H.getY() + childAt.getHeight()) {
                    if (f >= childAt.getX() + this.H.getX()) {
                        if (f <= childAt.getX() + this.H.getX() + childAt.getWidth()) {
                            return false;
                        }
                    }
                }
            }
        }
        int top = this.b.getTop();
        Drawable drawable = this.t0;
        if (drawable != null) {
            i = drawable.getBounds().top;
        } else {
            i = 0;
        }
        if (f2 >= top + i && f >= this.b.getLeft() && f <= this.b.getRight()) {
            return false;
        }
        return true;
    }

    public final void Q0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y40.Q0():void");
    }

    public final void R0(boolean z) {
        if (this.N1 != null) {
            float f = MediaController.x().u0;
            this.O1.b(z, f);
            this.P1.e(z, f);
            updateColors();
            boolean z2 = this.Q1;
            int i = 0;
            this.Q1 = false;
            while (true) {
                c8[] c8VarArr = this.R1;
                if (i < c8VarArr.length) {
                    if (!z2 && B0(f, S2[i])) {
                        c8 c8Var = c8VarArr[i];
                        int i2 = ord.zi;
                        c8Var.d(ord.u0(i2, this.K0), ord.u0(i2, this.K0));
                    } else {
                        c8 c8Var2 = c8VarArr[i];
                        int i3 = ord.y8;
                        c8Var2.d(ord.u0(i3, this.K0), ord.u0(i3, this.K0));
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void S0(defpackage.vh7 r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y40.S0(vh7, boolean):void");
    }

    public final void T0() {
        int i = pxa.O0;
        t7 t7Var = this.T1;
        if (i != 0 && i != 1) {
            if (i == 2) {
                t7Var.setIcon(2131232587);
                int i2 = ord.Gj;
                t7Var.setTag(Integer.valueOf(i2));
                t7Var.setIconColor(ord.u0(i2, this.K0));
                ord.G1(t7Var.getBackground(), ord.u0(i2, this.K0) & 436207615, true);
                t7Var.setContentDescription(qo6.M0(2131754780, null));
                return;
            }
            return;
        }
        if (pxa.J0) {
            if (i == 0) {
                t7Var.setIcon(2131232588);
            } else {
                t7Var.setIcon(2131232585);
            }
        } else if (pxa.K0) {
            if (i == 0) {
                t7Var.setIcon(2131232582);
            } else {
                t7Var.setIcon(2131232584);
            }
        } else {
            t7Var.setIcon(2131232586);
        }
        if (i == 0 && !pxa.J0 && !pxa.K0) {
            int i3 = ord.Fj;
            t7Var.setTag(Integer.valueOf(i3));
            t7Var.setIconColor(ord.u0(i3, this.K0));
            ord.G1(t7Var.getBackground(), ord.u0(ord.c6, this.K0), true);
            t7Var.setContentDescription(qo6.M0(2131754781, null));
            return;
        }
        int i4 = ord.Gj;
        t7Var.setTag(Integer.valueOf(i4));
        t7Var.setIconColor(ord.u0(i4, this.K0));
        ord.G1(t7Var.getBackground(), ord.u0(i4, this.K0) & 436207615, true);
        if (i == 0) {
            if (pxa.J0) {
                t7Var.setContentDescription(qo6.M0(2131744878, null));
                return;
            } else {
                t7Var.setContentDescription(qo6.M0(2131745588, null));
                return;
            }
        }
        t7Var.setContentDescription(qo6.M0(2131754782, null));
    }

    public final void U0() {
        boolean z;
        J0(this.W1, pxa.J0);
        J0(this.X1, pxa.K0);
        boolean z2 = false;
        if (pxa.O0 == 1) {
            z = true;
        } else {
            z = false;
        }
        J0(this.V1, z);
        if (pxa.O0 == 2) {
            z2 = true;
        }
        J0(this.U1, z2);
    }

    public final void V0() {
        int i;
        int u0;
        int i2;
        int i3;
        if (this.m2) {
            i = ord.U6;
        } else {
            i = ord.b5;
        }
        int u02 = ord.u0(i, this.K0);
        if (u02 != this.M2) {
            this.M2 = u02;
            p0(u02);
        }
        int u03 = ord.u0(ord.Fj, this.K0);
        d40 d40Var = this.C1;
        if (d40Var != null) {
            d40Var.h(u03, "Triangle 3");
            d40Var.h(u03, "Triangle 4");
            d40Var.h(u03, "Rectangle 4");
        }
        e40 e40Var = this.D1;
        if (e40Var != null) {
            e40Var.h(u03, "Triangle 3");
            e40Var.h(u03, "Triangle 4");
            e40Var.h(u03, "Rectangle 4");
        }
        q40 q40Var = this.L1;
        if (q40Var != null) {
            q40Var.setOuterColor(ord.u0(ord.Ej, this.K0));
        }
        boolean z = false;
        t7 t7Var = this.N1;
        if (t7Var != null) {
            float f = MediaController.x().u0;
            if (!B0(f, 1.0f)) {
                i2 = ord.zi;
            } else {
                i2 = ord.r7;
            }
            int u04 = ord.u0(i2, this.K0);
            c8b c8bVar = this.O1;
            if (c8bVar != null) {
                c8bVar.a.u(u04);
                Paint paint = c8bVar.b;
                if (paint != null) {
                    paint.setColor(u04);
                }
            }
            ord.G1(t7Var.getBackground(), u04 & 436207615, true);
            int i4 = 0;
            while (true) {
                c8[] c8VarArr = this.R1;
                if (i4 >= c8VarArr.length) {
                    break;
                }
                if (c8VarArr[i4] != null) {
                    if (B0(f, S2[i4])) {
                        i3 = ord.zi;
                    } else {
                        i3 = ord.y8;
                    }
                    int u05 = ord.u0(i3, this.K0);
                    c8VarArr[i4].d(u05, u05);
                }
                i4++;
            }
        }
        c8 c8Var = this.H1;
        if (c8Var != null) {
            f40 f40Var = this.I1;
            if (f40Var != null && f40Var.b()) {
                z = true;
            }
            int u06 = ord.u0(ord.y8, this.K0);
            int u07 = ord.u0(ord.z8, this.K0);
            int i5 = ord.xi;
            c8Var.f(u06, u07, ord.u0(i5, this.K0), z);
            c8 c8Var2 = this.H1;
            if (f40Var != null && f40Var.b()) {
                u0 = ord.q1(0.1f, ord.u0(i5, this.K0));
            } else {
                u0 = ord.u0(ord.c6, this.K0);
            }
            c8Var2.setSelectorColor(u0);
        }
    }

    public final void W0(boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y40.W0(boolean):void");
    }

    @Override
    public final boolean d0(View view) {
        b40 b40Var = this.a2;
        if (view != b40Var) {
            return false;
        }
        b40Var.layout(0, 0, b40Var.getMeasuredWidth(), b40Var.getMeasuredHeight());
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        z40 z40Var;
        vh7 messageObject;
        z40 z40Var2;
        vh7 messageObject2;
        vh7 vh7Var;
        int i3 = e38.j2;
        int i4 = e38.h2;
        int i5 = e38.i2;
        g40 g40Var = this.q1;
        int i6 = 0;
        if (i != i3 && i != i5 && i != i4) {
            if (i == e38.g2) {
                vh7 vh7Var2 = MediaController.x().y0;
                if (vh7Var2 != null && vh7Var2.U3()) {
                    S0(vh7Var2, false);
                    return;
                }
                return;
            } else if (i == e38.S4) {
                R0(true);
                return;
            } else {
                int i7 = e38.M0;
                x40 x40Var = this.s1;
                if (i == i7) {
                    this.o2 = MediaController.x().U0;
                    this.p2 = MediaController.x().V0;
                    x40Var.f();
                    return;
                } else if (i == e38.N0) {
                    this.o2 = MediaController.x().U0;
                    this.p2 = MediaController.x().V0;
                    x40Var.f();
                    if (pxa.K0) {
                        g40Var.I0();
                        int intValue = ((Integer) objArr[0]).intValue();
                        xh6 xh6Var = this.r1;
                        xh6Var.K0();
                        int M0 = xh6Var.M0();
                        if (M0 != -1) {
                            View m = xh6Var.m(M0);
                            if (m != null) {
                                i6 = m.getTop();
                            }
                            xh6Var.g1(M0 + intValue, i6);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == e38.a2) {
                    if (((String) objArr[0]).equals(this.t2)) {
                        W0(false);
                        this.i2 = true;
                        return;
                    }
                    return;
                } else if (i == e38.Z1) {
                    if (((String) objArr[0]).equals(this.t2) && (vh7Var = MediaController.x().y0) != null) {
                        Long l = (Long) objArr[1];
                        Long l2 = (Long) objArr[2];
                        float f = 1.0f;
                        if (!this.i2) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (Math.abs(elapsedRealtime - this.h2) >= 500) {
                                if (MediaController.x().p0) {
                                    f = hk4.I(this.a).v(this.t2, vh7Var.b0);
                                }
                                this.h2 = elapsedRealtime;
                            } else {
                                f = -1.0f;
                            }
                        }
                        if (f != -1.0f) {
                            z8b z8bVar = this.g2;
                            z8bVar.m.i = f * 1000.0f;
                            z8bVar.h();
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == e38.b4) {
                    W0(false);
                    return;
                } else {
                    return;
                }
            }
        }
        if (i == i4 && ((Boolean) objArr[1]).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        W0(z);
        if (i != i4 && i != i5) {
            if (((vh7) objArr[0]).T == 0) {
                int childCount = g40Var.getChildCount();
                for (int i8 = 0; i8 < childCount; i8++) {
                    View childAt = g40Var.getChildAt(i8);
                    if ((childAt instanceof z40) && (messageObject2 = (z40Var2 = (z40) childAt).getMessageObject()) != null && (vh7.d5(messageObject2.k) || messageObject2.U3())) {
                        z40Var2.b(false, true);
                    }
                }
            } else {
                return;
            }
        } else {
            int childCount2 = g40Var.getChildCount();
            for (int i9 = 0; i9 < childCount2; i9++) {
                View childAt2 = g40Var.getChildAt(i9);
                if ((childAt2 instanceof z40) && (messageObject = (z40Var = (z40) childAt2).getMessageObject()) != null && (vh7.d5(messageObject.k) || messageObject.U3())) {
                    z40Var.b(false, true);
                }
            }
            if (i == i5 && MediaController.x().y0 != null) {
                if (MediaController.x().G()) {
                    O0();
                } else if (this.z2 == 1 && this.A2 != -1.0f) {
                    o1 o1Var = this.G2;
                    an.r(o1Var);
                    this.D2 = 0L;
                    o1Var.run();
                    this.A2 = -1.0f;
                }
            }
        }
        ll2 ll2Var = this.G1;
        if (ll2Var != null) {
            ll2Var.a(fq.w());
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        e38.f(this.a).n(this, e38.h2);
        e38.f(this.a).n(this, e38.i2);
        e38.f(this.a).n(this, e38.j2);
        e38.f(this.a).n(this, e38.g2);
        e38.f(this.a).n(this, e38.a2);
        e38.f(this.a).n(this, e38.Z1);
        e38.f(this.a).n(this, e38.M0);
        e38.f(this.a).n(this, e38.N0);
        e38.f(this.a).n(this, e38.b4);
        e38.e().n(this, e38.S4);
        cx3.q(this.a).v(this);
        if (R2 == this) {
            R2 = null;
        }
    }

    @Override
    public final boolean f0(View view) {
        b40 b40Var = this.a2;
        if (view == b40Var) {
            uz0 uz0Var = this.c;
            b40Var.measure(View.MeasureSpec.makeMeasureSpec(uz0Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(uz0Var.getMeasuredHeight(), 1073741824));
            return true;
        }
        return false;
    }

    @Override
    public final int getObserverTag() {
        return this.x2;
    }

    @Override
    public final void i(long j, long j2) {
        this.K1.a(true, Math.min(1.0f, ((float) j) / ((float) j2)));
    }

    @Override
    public final void m0() {
        boolean z;
        super.m0();
        try {
            if (this.d2 != null && this.T1 != null && this.F1 != null && this.K1 != null) {
                A0();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
        try {
            V0();
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
        try {
            float f = this.F2;
            if (f >= 0.0f) {
                if (f <= 0.5f && gr2.h(ord.u0(ord.b5, this.K0)) > 0.699999988079071d) {
                    z = true;
                } else {
                    z = false;
                }
                if (z != this.E2) {
                    this.E2 = z;
                    an.q3(this, z);
                }
            }
        } catch (Exception e3) {
            mk4.g(e3, true);
        }
    }

    @Override
    public final void onBackPressed() {
        n40 n40Var = this.l1;
        if (n40Var != null && n40Var.r0) {
            n40Var.t(true);
        } else if (this.a2.getTag() != null) {
            M0(false, true);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void show() {
        super.show();
        R2 = this;
    }

    public final void updateColors() {
        int u0;
        int i;
        boolean z = true;
        t7 t7Var = this.N1;
        if (t7Var != null) {
            if (!B0(MediaController.x().u0, 1.0f)) {
                i = ord.zi;
            } else {
                i = ord.r7;
            }
            int u02 = ord.u0(i, this.K0);
            c8b c8bVar = this.O1;
            if (c8bVar != null) {
                c8bVar.a.u(u02);
                Paint paint = c8bVar.b;
                if (paint != null) {
                    paint.setColor(u02);
                }
            }
            t7Var.setBackground(ord.d0(u02 & 436207615, 1, an.M(14.0f)));
        }
        c8 c8Var = this.H1;
        if (c8Var != null) {
            f40 f40Var = this.I1;
            z = (f40Var == null || !f40Var.b()) ? false : false;
            int u03 = ord.u0(ord.y8, this.K0);
            int u04 = ord.u0(ord.z8, this.K0);
            int i2 = ord.xi;
            c8Var.f(u03, u04, ord.u0(i2, this.K0), z);
            c8 c8Var2 = this.H1;
            if (f40Var != null && f40Var.b()) {
                u0 = ord.q1(0.1f, ord.u0(i2, this.K0));
            } else {
                u0 = ord.u0(ord.c6, this.K0);
            }
            c8Var2.setSelectorColor(u0);
        }
    }

    @Override
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.Aj));
        hashSet.add(Integer.valueOf(ord.Ej));
        hashSet.add(Integer.valueOf(ord.Dj));
        hashSet.add(Integer.valueOf(ord.Td));
        hashSet.add(Integer.valueOf(ord.Ud));
        hashSet.add(Integer.valueOf(ord.t6));
        hashSet.add(Integer.valueOf(ord.gd));
        hashSet.add(Integer.valueOf(ord.fd));
        hashSet.add(Integer.valueOf(ord.Ue));
        hashSet.add(Integer.valueOf(ord.yc));
        hashSet.add(Integer.valueOf(ord.Te));
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final y66 z0(y66 y66Var, vh7 vh7Var) {
        long j;
        eq7 K1 = kq7.w1(this.a).K1();
        TLRPC.Document I0 = vh7Var.I0();
        if (I0 != null) {
            j = I0.id;
        } else {
            j = 0;
        }
        y66 M = y66Var.M();
        M.b(2131231249, qo6.M0(2131753710, null), new sq1(y66Var, (byte) 0), false);
        M.k();
        M.l(2131231631, qo6.M0(2131753867, null), new u30(this, vh7Var, y66Var, (byte) 0), !K1.b.contains(Long.valueOf(j)));
        M.b(2131232366, qo6.M0(2131753864, null), new u30(this, vh7Var, y66Var, (byte) 1), false);
        M.b(2131231802, qo6.M0(2131753868, null), new u30(this, vh7Var, y66Var, (byte) 2), false);
        M.k();
        M.p(12, an.M(200.0f), qo6.M0(2131753869, null));
        return M;
    }

    @Override
    public final void F(boolean z) {
    }

    @Override
    public final void S(String str) {
    }

    @Override
    public final void n(long j, long j2) {
    }
}

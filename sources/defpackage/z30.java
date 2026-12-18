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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
public final class z30 extends jz0 implements r18, zv3 {
    public static z30 R2;
    public static final float[] S2 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public final p30 A1;
    public float A2;
    public final q30 B1;
    public int B2;
    public final e30 C1;
    public long C2;
    public final f30 D1;
    public long D2;
    public final q30 E1;
    public boolean E2;
    public final t7 F1;
    public float F2;
    public final rk2 G1;
    public final o1 G2;
    public c8 H1;
    public k30 H2;
    public final g30 I1;
    public long I2;
    public final boolean J1;
    public float J2;
    public final kg6 K1;
    public final m30 K2;
    public final r30 L1;
    public ValueAnimator L2;
    public final t3b M1;
    public int M2;
    public final t7 N1;
    public boolean N2;
    public final n6b O1;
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
    public final zu8 Z1;
    public final c30 a2;
    public final xf0 b2;
    public final t7 c2;
    public final t7 d2;
    public boolean e2;
    public final View[] f2;
    public final j7b g2;
    public long h2;
    public boolean i2;
    public boolean j2;
    public final View k1;
    public int k2;
    public final o30 l1;
    public int l2;
    public final View m1;
    public final boolean m2;
    public final View n1;
    public final boolean n2;
    public boolean o1;
    public zo7 o2;
    public boolean p1;
    public ArrayList p2;
    public final h30 q1;
    public ug7 q2;
    public final ug6 r1;
    public boolean r2;
    public final y30 s1;
    public int s2;
    public final LinearLayout t1;
    public String t2;
    public final TextView u1;
    public AnimatorSet u2;
    public final TextView v1;
    public int v2;
    public final c30 w1;
    public int w2;
    public final f71 x1;
    public final int x2;
    public final f71 y1;
    public final LaunchActivity y2;
    public final e66 z1;
    public int z2;

    public z30(Activity activity, final f6c f6cVar) {
        super(1, f6cVar, (Context) activity, true);
        int i;
        boolean z;
        s6 s6Var;
        boolean z2;
        TLRPC.User X1;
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
        this.K2 = new m30(this);
        this.n = true;
        D();
        ug7 ug7Var = MediaController.x().y0;
        if (ug7Var != null) {
            i = ug7Var.K1;
            this.a = i;
        } else {
            i = ztc.w0;
            this.a = i;
        }
        this.y2 = (LaunchActivity) activity;
        this.x2 = bw3.q(i).k();
        v18.f(this.a).b(this, v18.h2);
        v18.f(this.a).b(this, v18.i2);
        v18.f(this.a).b(this, v18.j2);
        v18.f(this.a).b(this, v18.g2);
        v18.f(this.a).b(this, v18.a2);
        v18.f(this.a).b(this, v18.Z1);
        v18.f(this.a).b(this, v18.M0);
        v18.f(this.a).b(this, v18.N0);
        v18.f(this.a).b(this, v18.Y3);
        v18.e().b(this, v18.O4);
        n30 n30Var = new n30(this, activity);
        this.b = n30Var;
        n30Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i4 = this.v0;
        viewGroup.setPadding(i4, 0, i4, 0);
        o30 o30Var = new o30(this, activity, f6cVar, (byte) 0);
        this.l1 = o30Var;
        o30Var.setBackgroundColor(0);
        o30Var.setBackButtonImage(2131231248);
        int i5 = j6c.xj;
        m7c.l(o30Var, 1, i5, f6cVar);
        m7c.l(o30Var, 3, j6c.wj, f6cVar);
        m7c.l(o30Var, 5, i5, f6cVar);
        m7c.l(o30Var, 6, j6c.yj, f6cVar);
        o30Var.setOccupyStatusBar(true);
        s6 w = o30Var.w();
        w.setLayoutParams(zdf.e(-1, -1, 119));
        View view = new View(activity);
        this.k1 = view;
        m7c.h(j6c.b5, f6cVar, view);
        o30Var.addView(view, 0, zdf.e(-1, -1, 119));
        view.setAlpha(0.0f);
        o30Var.setAlpha(0.0f);
        o30Var.setActionBarMenuOnItemClick(new u8(this, (byte) 3));
        View view2 = new View(activity);
        this.m1 = view2;
        view2.setAlpha(0.0f);
        view2.setBackgroundResource(2131231245);
        View view3 = new View(activity);
        this.n1 = view3;
        m7c.h(j6c.P5, f6cVar, view3);
        c30 c30Var = new c30(this, activity, (byte) 2);
        this.w1 = c30Var;
        p30 p30Var = new p30(this, activity);
        this.A1 = p30Var;
        c30Var.addView(p30Var, zdf.d(44, 44.0f, 53, 0.0f, 20.0f, 20.0f, 0.0f));
        q30 q30Var = new q30(this, activity, activity, (byte) 0);
        this.B1 = q30Var;
        c30Var.addView(q30Var, zdf.d(-1, -2.0f, 51, 20.0f, 20.0f, 20.0f, 0.0f));
        q30 q30Var2 = new q30(this, activity, activity, (byte) 1);
        this.E1 = q30Var2;
        c30Var.addView(q30Var2, zdf.d(-1, -2.0f, 51, 14.0f, 47.0f, 20.0f, 0.0f));
        r30 r30Var = new r30(this, activity, f6cVar);
        this.L1 = r30Var;
        r30Var.setLineWidth(4);
        r30Var.setDelegate(new y2a(this, (byte) 7));
        r30Var.setReportChanges(true);
        c30Var.addView(r30Var, zdf.d(-1, 44.0f, 51, 5.0f, 67.0f, 5.0f, 0.0f));
        j7b j7bVar = new j7b(new ns4(0.0f));
        k7b k7bVar = new k7b();
        k7bVar.b(750.0f);
        k7bVar.a(1.0f);
        j7bVar.m = k7bVar;
        j7bVar.b(new z20(this, (byte) 0));
        this.g2 = j7bVar;
        kg6 kg6Var = new kg6(activity);
        this.K1 = kg6Var;
        kg6Var.setVisibility(4);
        m7c.h(j6c.Cj, f6cVar, kg6Var);
        kg6Var.setProgressColor(j6c.u0(j6c.Ej, this.K0));
        c30Var.addView(kg6Var, zdf.d(-1, 2.0f, 51, 21.0f, 90.0f, 21.0f, 0.0f));
        t3b t3bVar = new t3b(activity);
        this.M1 = t3bVar;
        t3bVar.setTextSize(12);
        t3bVar.l("0:00", false);
        int i6 = j6c.Bj;
        m7c.W(t3bVar, i6, f6cVar);
        t3bVar.setImportantForAccessibility(2);
        c30Var.addView(t3bVar, zdf.d(100, -2.0f, 51, 20.0f, 98.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.S1 = textView;
        textView.setTextSize(1, 12.0f);
        m7c.X(textView, i6, f6cVar);
        textView.setGravity(17);
        textView.setImportantForAccessibility(2);
        c30Var.addView(textView, zdf.d(-2, -2.0f, 53, 0.0f, 96.0f, 20.0f, 0.0f));
        t7 t7Var = new t7(activity, null, 0, j6c.u0(i6, this.K0), false, f6cVar);
        this.N1 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setShowSubmenuByMove(false);
        t7Var.setAdditionalYOffset(-cm.M(224.0f));
        t7Var.setContentDescription(on6.M0(2131754800, null));
        t7Var.setDelegate(new m20(this, (byte) 0));
        n6b n6bVar = new n6b();
        this.O1 = n6bVar;
        t7Var.setIcon(n6bVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        x7 x7Var = new x7(getContext(), f6cVar);
        this.P1 = x7Var;
        x7Var.setRoundRadiusDp(6.0f);
        x7Var.setDrawShadow(true);
        x7Var.setOnValueChange(new n20(this, (byte) 0));
        c8VarArr[0] = t7Var.e(0, 2131232387, on6.M0(2131744790, null));
        c8VarArr[1] = t7Var.e(1, 2131232386, on6.M0(2131744791, null));
        c8VarArr[2] = t7Var.e(2, 2131232385, on6.M0(2131744792, null));
        c8VarArr[3] = t7Var.e(3, 2131232384, on6.M0(2131744794, null));
        c8VarArr[4] = t7Var.e(4, 2131232389, on6.M0(2131744788, null));
        c8VarArr[5] = t7Var.e(5, 2131232388, on6.M0(2131744789, null));
        if (cm.p >= 3.0f) {
            t7Var.setPadding(0, 1, 0, 0);
        }
        t7Var.setAdditionalXOffset(cm.M(8.0f));
        t7Var.setAdditionalYOffset(-cm.M(400.0f));
        t7Var.setShowedFromBottom(true);
        c30Var.addView(t7Var, zdf.d(36, 36.0f, 53, 0.0f, 86.0f, 20.0f, 0.0f));
        t7Var.setOnClickListener(new s(this, fArr, (byte) 19));
        t7Var.setOnLongClickListener(new u0(this, f6cVar, (byte) 1));
        Q0(false);
        c30 c30Var2 = new c30(this, activity, (byte) 0);
        c30Var.addView(c30Var2, zdf.d(-1, 66.0f, 51, 0.0f, 111.0f, 0.0f, 0.0f));
        t7 t7Var2 = new t7(activity, null, 0, 0, false, f6cVar);
        this.T1 = t7Var2;
        viewArr[0] = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setShowSubmenuByMove(false);
        t7Var2.setAdditionalYOffset(-cm.M(166.0f));
        int i7 = j6c.c6;
        w2a c0 = j6c.c0(j6c.u0(i7, this.K0), 1, cm.M(18.0f));
        i7c M = m7c.M(i7);
        t7Var2.setBackground(c0);
        m7c.j(t7Var2, c0, null, M, f6cVar);
        c30Var2.addView(t7Var2, zdf.e(48, 48, 51));
        t7Var2.setOnClickListener(new View.OnClickListener(this) {
            public final z30 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r2;
                z30 z30Var = this.b;
                switch (b) {
                    case 0:
                        z30Var.T0();
                        z30Var.T1.U(null, null);
                        return;
                    default:
                        g30 g30Var = z30Var.I1;
                        ug7 ug7Var2 = MediaController.x().y0;
                        if (ug7Var2 != null) {
                            boolean z3 = true;
                            y56 J = y56.J(z30Var.c, z30Var.K0, view4, true);
                            y56 x0 = z30Var.x0(J, ug7Var2);
                            if (!z30Var.D0()) {
                                J.l(2131232404, on6.M0(2131753902, null), new t20(J, x0, (byte) 0), !z30Var.r2);
                                if (!z30Var.r2 && J.B() != null) {
                                    J.B().setRightIcon(2131232073);
                                }
                                J.k();
                            }
                            J.l(2131232179, on6.M0(2131750541, null), new u20(z30Var, J, (byte) 0), !z30Var.r2);
                            J.l(2131232379, on6.M0(2131745057, null), new u20(z30Var, J, (byte) 1), !z30Var.r2);
                            if (ug7Var2.f1() <= 0) {
                                z3 = false;
                            }
                            J.l(2131232238, on6.M0(2131744940, null), new u20(z30Var, J, (byte) 2), z3);
                            if (z30Var.J1) {
                                c8 c8Var = new c8(0, J.d, J.e, false, false);
                                J.c(c8Var);
                                z30Var.H1 = c8Var;
                                c8Var.k(on6.M0(2131743111, null), 2131231924, null);
                                z30Var.H1.setOnClickListener(new s(z30Var, J, (byte) 20));
                                cm.E2(g30Var);
                                z30Var.H1.addView(g30Var, 0, zdf.c(-1.0f, -1));
                                z30Var.updateColors();
                            }
                            J.m(2131232122, new u20(z30Var, J, (byte) 3), on6.M0(2131746251, null), z30Var.D0(), true);
                            J.a0(cm.M(64.0f));
                            J.c0();
                            return;
                        }
                        return;
                }
            }
        });
        this.U1 = t7Var2.e(3, 2131232586, on6.M0(2131745877, null));
        this.V1 = t7Var2.e(4, 2131232585, on6.M0(2131745880, null));
        t7Var2.a(-1).getLayoutParams().height = cm.M(4.0f);
        this.W1 = t7Var2.e(2, 2131232587, on6.M0(2131744920, null));
        t7Var2.a(-1).getLayoutParams().height = cm.M(4.0f);
        this.X1 = t7Var2.e(1, 2131232581, on6.M0(2131745630, null));
        t7Var2.setShowedFromBottom(true);
        t7Var2.setDelegate(new m20(this, (byte) 1));
        int i8 = j6c.Fj;
        int u0 = j6c.u0(i8, this.K0);
        float scaledTouchSlop = ViewConfiguration.get(activity).getScaledTouchSlop();
        e30 e30Var = new e30(this, activity, scaledTouchSlop);
        this.C1 = e30Var;
        viewArr[1] = e30Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        e30Var.setScaleType(scaleType);
        e30Var.f(2131624156, 20, 20, null);
        e30Var.h(u0, "Triangle 3");
        e30Var.h(u0, "Triangle 4");
        e30Var.h(u0, "Rectangle 4");
        w2a c02 = j6c.c0(j6c.u0(i7, this.K0), 1, cm.M(22.0f));
        i7c M2 = m7c.M(i7);
        e30Var.setBackground(c02);
        m7c.j(e30Var, c02, null, M2, f6cVar);
        c30Var2.addView(e30Var, zdf.e(48, 48, 51));
        e30Var.setContentDescription(on6.M0(2131754795, null));
        ImageView imageView = new ImageView(activity);
        this.Y1 = imageView;
        viewArr[2] = imageView;
        imageView.setScaleType(scaleType);
        zu8 zu8Var = new zu8(28);
        this.Z1 = zu8Var;
        imageView.setImageDrawable(zu8Var);
        zu8Var.a(!MediaController.x().G(), false);
        m7c.s(imageView, i8, f6cVar, PorterDuff.Mode.MULTIPLY);
        w2a c03 = j6c.c0(j6c.u0(i7, this.K0), 1, cm.M(24.0f));
        i7c M3 = m7c.M(i7);
        imageView.setBackground(c03);
        m7c.j(imageView, c03, null, M3, f6cVar);
        c30Var2.addView(imageView, zdf.e(48, 48, 51));
        imageView.setOnClickListener(new p20((byte) 0));
        f30 f30Var = new f30(this, activity, scaledTouchSlop);
        this.D1 = f30Var;
        viewArr[3] = f30Var;
        f30Var.setScaleType(scaleType);
        f30Var.f(2131624156, 20, 20, null);
        f30Var.h(u0, "Triangle 3");
        f30Var.h(u0, "Triangle 4");
        f30Var.h(u0, "Rectangle 4");
        f30Var.setRotation(180.0f);
        w2a c04 = j6c.c0(j6c.u0(i7, this.K0), 1, cm.M(22.0f));
        i7c M4 = m7c.M(i7);
        f30Var.setBackground(c04);
        m7c.j(f30Var, c04, null, M4, f6cVar);
        c30Var2.addView(f30Var, zdf.e(48, 48, 51));
        f30Var.setContentDescription(on6.M0(2131747860, null));
        t7 t7Var3 = new t7(activity, null, 0, u0, false, f6cVar);
        this.F1 = t7Var3;
        viewArr[4] = t7Var3;
        rk2 rk2Var = new rk2(activity, 2131231252, f6cVar);
        this.G1 = rk2Var;
        t7Var3.setIcon(rk2Var);
        t7Var3.setLongClickEnabled(false);
        t7Var3.setAdditionalYOffset(-cm.M(197.0f));
        w2a c05 = j6c.c0(j6c.u0(i7, this.K0), 1, cm.M(18.0f));
        i7c M5 = m7c.M(i7);
        t7Var3.setBackground(c05);
        m7c.j(t7Var3, c05, null, M5, f6cVar);
        t7Var3.setOnClickListener(new View.OnClickListener(this) {
            public final z30 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r2;
                z30 z30Var = this.b;
                switch (b) {
                    case 0:
                        z30Var.T0();
                        z30Var.T1.U(null, null);
                        return;
                    default:
                        g30 g30Var = z30Var.I1;
                        ug7 ug7Var2 = MediaController.x().y0;
                        if (ug7Var2 != null) {
                            boolean z3 = true;
                            y56 J = y56.J(z30Var.c, z30Var.K0, view4, true);
                            y56 x0 = z30Var.x0(J, ug7Var2);
                            if (!z30Var.D0()) {
                                J.l(2131232404, on6.M0(2131753902, null), new t20(J, x0, (byte) 0), !z30Var.r2);
                                if (!z30Var.r2 && J.B() != null) {
                                    J.B().setRightIcon(2131232073);
                                }
                                J.k();
                            }
                            J.l(2131232179, on6.M0(2131750541, null), new u20(z30Var, J, (byte) 0), !z30Var.r2);
                            J.l(2131232379, on6.M0(2131745057, null), new u20(z30Var, J, (byte) 1), !z30Var.r2);
                            if (ug7Var2.f1() <= 0) {
                                z3 = false;
                            }
                            J.l(2131232238, on6.M0(2131744940, null), new u20(z30Var, J, (byte) 2), z3);
                            if (z30Var.J1) {
                                c8 c8Var = new c8(0, J.d, J.e, false, false);
                                J.c(c8Var);
                                z30Var.H1 = c8Var;
                                c8Var.k(on6.M0(2131743111, null), 2131231924, null);
                                z30Var.H1.setOnClickListener(new s(z30Var, J, (byte) 20));
                                cm.E2(g30Var);
                                z30Var.H1.addView(g30Var, 0, zdf.c(-1.0f, -1));
                                z30Var.updateColors();
                            }
                            J.m(2131232122, new u20(z30Var, J, (byte) 3), on6.M0(2131746251, null), z30Var.D0(), true);
                            J.a0(cm.M(64.0f));
                            J.c0();
                            return;
                        }
                        return;
                }
            }
        });
        c30Var2.addView(t7Var3, zdf.e(48, 48, 51));
        g30 g30Var = new g30(this, activity, (byte) 0);
        this.I1 = g30Var;
        this.J1 = true;
        try {
            g30Var.setRouteSelector(nf1.c(activity).a());
        } catch (Exception e) {
            pj4.g(e, true);
            this.J1 = false;
        }
        this.I1.setVisibility(4);
        rk2 rk2Var2 = this.G1;
        if (rk2Var2 != null) {
            rk2Var2.a(hp.w());
        }
        this.F1.setShowedFromBottom(true);
        this.F1.setDelegate(new m20(this, (byte) 2));
        this.F1.setContentDescription(on6.M0(2131754834, null));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.t1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        int i9 = 8;
        linearLayout.setVisibility(8);
        this.b.addView(linearLayout, zdf.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new s8((byte) 15));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(2131232455);
        m7c.s(imageView2, j6c.Q5, f6cVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView2, zdf.o(-2, -2));
        TextView textView2 = new TextView(activity);
        this.u1 = textView2;
        int i10 = j6c.R5;
        m7c.X(textView2, i10, f6cVar);
        textView2.setGravity(17);
        textView2.setText(on6.M0(2131747853, null));
        textView2.setTypeface(cm.o());
        textView2.setTextSize(1, 17.0f);
        textView2.setPadding(cm.M(40.0f), 0, cm.M(40.0f), 0);
        linearLayout.addView(textView2, zdf.t(-2, -2, 17, 0, 11, 0, 0));
        TextView textView3 = new TextView(activity);
        this.v1 = textView3;
        m7c.X(textView3, i10, f6cVar);
        textView3.setGravity(17);
        textView3.setTextSize(1, 15.0f);
        textView3.setPadding(cm.M(40.0f), 0, cm.M(40.0f), 0);
        linearLayout.addView(textView3, zdf.t(-2, -2, 17, 0, 6, 0, 0));
        h30 h30Var = new h30(this, activity);
        this.q1 = h30Var;
        h30Var.setClipToPadding(false);
        getContext();
        ug6 ug6Var = new ug6(1, false);
        this.r1 = ug6Var;
        h30Var.setLayoutManager(ug6Var);
        h30Var.setHorizontalScrollBarEnabled(false);
        h30Var.setVerticalScrollBarEnabled(false);
        this.b.addView(h30Var, zdf.e(-1, -1, 51));
        y30 y30Var = new y30(this, activity);
        this.s1 = y30Var;
        h30Var.setAdapter(y30Var);
        m7c.l(h30Var, 21, j6c.u5, f6cVar);
        h30Var.setOnItemClickListener(new m5((byte) 1));
        h30Var.setOnItemLongClickListener(new m20(this, (byte) 3));
        h30Var.setOnScrollListener(new x(this, (byte) 5));
        f71 f71Var = new f71(f6cVar, activity, true);
        f71Var.setRoundRadius(24);
        this.x1 = f71Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "+ ");
        spannableStringBuilder.setSpan(new mq2(2131231183, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) on6.M0(2131753910, null));
        f71Var.setText(spannableStringBuilder);
        f71Var.setOnClickListener(new View.OnClickListener(this) {
            public final z30 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r3;
                f6c f6cVar2 = f6cVar;
                z30 z30Var = this.b;
                switch (b) {
                    case 0:
                        ug7 ug7Var2 = MediaController.x().y0;
                        if (ug7Var2 != null && z30Var.y2 != null) {
                            z30Var.G0(ug7Var2, true, new vc((byte) 10), false);
                            z30Var.J0(true);
                            xv2.v(null, 2131753898, new d51((FrameLayout) z30Var.b, f6cVar2), 2131624201, 36);
                            return;
                        }
                        return;
                    default:
                        ug7 ug7Var3 = MediaController.x().y0;
                        if (ug7Var3 != null && z30Var.y2 != null) {
                            z30Var.G0(ug7Var3, false, new vc((byte) 10), false);
                            z30Var.J0(false);
                            xv2.v(null, 2131753897, new d51((FrameLayout) z30Var.b, f6cVar2), 2131624067, 36);
                            return;
                        }
                        return;
                }
            }
        });
        this.w1.addView(f71Var, zdf.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        f71 f71Var2 = new f71(f6cVar, activity, true);
        f71Var2.setRoundRadius(24);
        f71Var2.e();
        this.y1 = f71Var2;
        f71Var2.setText(on6.M0(2131753903, null));
        f71Var2.setOnClickListener(new View.OnClickListener(this) {
            public final z30 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r3;
                f6c f6cVar2 = f6cVar;
                z30 z30Var = this.b;
                switch (b) {
                    case 0:
                        ug7 ug7Var2 = MediaController.x().y0;
                        if (ug7Var2 != null && z30Var.y2 != null) {
                            z30Var.G0(ug7Var2, true, new vc((byte) 10), false);
                            z30Var.J0(true);
                            xv2.v(null, 2131753898, new d51((FrameLayout) z30Var.b, f6cVar2), 2131624201, 36);
                            return;
                        }
                        return;
                    default:
                        ug7 ug7Var3 = MediaController.x().y0;
                        if (ug7Var3 != null && z30Var.y2 != null) {
                            z30Var.G0(ug7Var3, false, new vc((byte) 10), false);
                            z30Var.J0(false);
                            xv2.v(null, 2131753897, new d51((FrameLayout) z30Var.b, f6cVar2), 2131624067, 36);
                            return;
                        }
                        return;
                }
            }
        });
        this.w1.addView(f71Var2, zdf.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        zo7 zo7Var = MediaController.x().U0;
        this.o2 = zo7Var;
        if (zo7Var != null) {
            z = true;
        } else {
            z = false;
        }
        this.m2 = z;
        this.l1.q0 = z;
        this.n2 = D0();
        this.p2 = MediaController.x().V0;
        if (D0()) {
            s6Var = w;
            this.c2 = s6Var.a(8, 2131232056);
        } else {
            s6Var = w;
        }
        t7 a = s6Var.a(0, 2131232516);
        a.N();
        a.L = new i30(this, (byte) 0);
        this.d2 = a;
        a.setContentDescription(on6.M0(2131745440, null));
        EditTextBoldCursor searchField = a.getSearchField();
        searchField.setHint(on6.M0(2131745440, null));
        int i11 = j6c.xj;
        m7c.X(searchField, i11, f6cVar);
        m7c.D(searchField, j6c.Bj, f6cVar);
        m7c.l(searchField, 30, i11, f6cVar);
        if (z) {
            h30Var.y1();
            n0(j6c.u0(j6c.U6, f6cVar));
            this.l1.setAlpha(1.0f);
            this.k1.setAlpha(0.0f);
            m30 m30Var = this.K2;
            o30 o30Var2 = this.l1;
            m30Var.getClass();
            m30Var.b(o30Var2, 0.0f);
        }
        if (this.p2.size() > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        y30Var.h = z2;
        if (z2) {
            h30Var.setVisibility(0);
            h30Var.setTranslationY(0.0f);
        } else {
            h30Var.setVisibility(8);
            h30Var.setTranslationY(cm.q.y);
        }
        y30Var.f();
        this.l1.setTitle(on6.M0(2131753937, null));
        zo7 zo7Var2 = this.o2;
        if (zo7Var2 != null) {
            int i12 = (zo7Var2.b > ztc.h(this.a).e() ? 1 : (zo7Var2.b == ztc.h(this.a).e() ? 0 : -1));
            o30 o30Var3 = this.l1;
            if (i12 == 0) {
                o30Var3.setTitle(on6.M0(2131746249, null));
            } else {
                o30Var3.setTitle(on6.a0(null, null, 2131746250, gl3.s(this.o2.b)));
            }
        } else if (ug7Var != null && MediaController.x().G0 == null) {
            long B0 = ug7.B0(ug7Var.k);
            boolean B = gl3.B(B0);
            int i13 = this.a;
            if (B) {
                TLRPC.EncryptedChat a1 = ep7.s1(i13).a1(Integer.valueOf((int) (B0 & 4294967295L)));
                if (a1 != null && (X1 = ep7.s1(this.a).X1(Long.valueOf(a1.user_id))) != null) {
                    this.l1.setTitle(gz2.m(0, X1.first_name, X1.last_name));
                }
            } else if (B0 == ztc.h(i13).e()) {
                int i14 = (ug7Var.S1() > 2666000L ? 1 : (ug7Var.S1() == 2666000L ? 0 : -1));
                o30 o30Var4 = this.l1;
                if (i14 == 0) {
                    o30Var4.setTitle(on6.M0(2131754237, null));
                } else {
                    o30Var4.setTitle(on6.M0(2131745505, null));
                }
            } else {
                boolean D = gl3.D(B0);
                int i15 = this.a;
                if (D) {
                    TLRPC.User X12 = ep7.s1(i15).X1(Long.valueOf(B0));
                    if (X12 != null) {
                        this.l1.setTitle(gz2.m(0, X12.first_name, X12.last_name));
                    }
                } else {
                    TLRPC.Chat M0 = ep7.s1(i15).M0(Long.valueOf(-B0));
                    if (M0 != null) {
                        this.l1.setTitle(M0.title);
                    }
                }
            }
        }
        if (D0()) {
            f71Var.setVisibility(8);
            f71Var2.setVisibility(8);
            e66 e66Var = new e66(new j30(this, (byte) 0));
            this.z1 = e66Var;
            e66Var.h(h30Var);
        }
        ViewGroup viewGroup2 = this.b;
        c30 c30Var3 = this.w1;
        int i16 = 52;
        if (!D0() && !this.r2) {
            i2 = 52;
        } else {
            i2 = 0;
        }
        viewGroup2.addView(c30Var3, zdf.e(-1, i2 + 179, 83));
        this.b.addView(this.n1, new FrameLayout.LayoutParams(-1, cm.h1(), 83));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.w1.getLayoutParams();
        if (!D0() && !this.r2) {
            i3 = 52;
        } else {
            i3 = 0;
        }
        layoutParams.height = cm.M(i3 + 179);
        ((FrameLayout.LayoutParams) this.n1.getLayoutParams()).bottomMargin = cm.M(179 + ((D0() || this.r2) ? 0 : 0));
        this.b.addView(this.m1, zdf.c(3.0f, -1));
        this.b.addView(this.l1);
        c30 c30Var4 = new c30(this, activity, (byte) 1);
        this.a2 = c30Var4;
        c30Var4.setAlpha(0.0f);
        c30Var4.setVisibility(4);
        this.c.addView(c30Var4);
        xf0 xf0Var = new xf0(activity);
        this.b2 = xf0Var;
        xf0Var.setAspectFit(true);
        xf0Var.setRoundRadius(cm.M(8.0f));
        xf0Var.setScaleX(0.9f);
        xf0Var.setScaleY(0.9f);
        c30Var4.addView(xf0Var, zdf.d(-1, -1.0f, 51, 30.0f, 30.0f, 30.0f, 30.0f));
        V0(false);
        S0();
        if (this.p1 && y30Var.b() == 0) {
            i9 = 0;
        }
        linearLayout.setVisibility(i9);
        O0();
    }

    public static boolean A0(float f, float f2) {
        if (Math.abs(f - f2) < 0.05f) {
            return true;
        }
        return false;
    }

    public static qy5 C0(ug7 ug7Var) {
        TLRPC.PhotoSize photoSize;
        TLRPC.Document F0 = ug7Var.F0();
        if (F0 != null) {
            photoSize = kj4.x(F0.thumbs, 360, false, null, false);
        } else {
            photoSize = null;
        }
        if (!(photoSize instanceof TLRPC.TL_photoSize) && !(photoSize instanceof TLRPC.TL_photoSizeProgressive)) {
            photoSize = null;
        }
        if (photoSize != null) {
            return qy5.c(photoSize, F0);
        }
        String u0 = ug7Var.u0(true);
        if (u0 == null) {
            return null;
        }
        return qy5.g(u0);
    }

    public final void B0(ug7 ug7Var) {
        ArrayList r;
        TLRPC.TL_document tL_document;
        int i = ztc.w0;
        int i2 = this.a;
        LaunchActivity launchActivity = this.y2;
        if (i != i2) {
            launchActivity.N0(i2);
        }
        Bundle k = nk4.k(3, "onlySelect", "dialogsType", true);
        k.putBoolean("canSelectTopics", true);
        bp3 bp3Var = new bp3(k);
        if (ug7Var.f1() < 0) {
            if (!(ug7Var.F0() instanceof TLRPC.TL_document)) {
                return;
            }
            tL_document = (TLRPC.TL_document) ug7Var.F0();
            r = null;
        } else {
            r = ny6.r(ug7Var);
            tL_document = null;
        }
        bp3Var.H2 = new ou(this, r, tL_document, ug7Var, (byte) 1);
        launchActivity.t0(bp3Var);
        dismiss();
    }

    public final boolean D0() {
        zo7 zo7Var = this.o2;
        if (zo7Var != null && zo7Var.b == ztc.h(this.a).e()) {
            return true;
        }
        return false;
    }

    public final void E0(int i) {
        LaunchActivity launchActivity;
        ug7 ug7Var = MediaController.x().y0;
        if (ug7Var != null && (launchActivity = this.y2) != null) {
            if (i == 1) {
                B0(ug7Var);
            } else if (i == 2) {
                K0(ug7Var);
            } else if (i == 4) {
                int i2 = ztc.w0;
                int i3 = this.a;
                if (i2 != i3) {
                    launchActivity.N0(i3);
                }
                Bundle bundle = new Bundle();
                long B0 = ug7.B0(ug7Var.k);
                if (gl3.B(B0)) {
                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                } else if (gl3.D(B0)) {
                    bundle.putLong("user_id", B0);
                } else {
                    TLRPC.Chat M0 = ep7.s1(this.a).M0(Long.valueOf(-B0));
                    if (M0 != null && M0.migrated_to != null) {
                        bundle.putLong("migrated_to", B0);
                        B0 = -M0.migrated_to.channel_id;
                    }
                    bundle.putLong("chat_id", -B0);
                }
                bundle.putInt("message_id", ug7Var.f1());
                v18.f(this.a).k(v18.s, new Object[0]);
                launchActivity.u0(new zw1(bundle), false, false);
                dismiss();
            } else if (i == 5) {
                F0(ug7Var);
            } else if (i == 6) {
                yk2.A().b0(MediaController.x().v());
                this.I1.performClick();
            } else if (i == 7) {
                G0(ug7Var, false, new q20(this, ug7Var, (byte) 0), false);
            } else if (i == 8) {
                mia miaVar = new mia(getContext(), true, null, new s20(this, (byte) 0), null);
                miaVar.b2 = true;
                miaVar.T1 = false;
                miaVar.i2.O(true);
                miaVar.show();
            }
        }
    }

    public final void F0(ug7 ug7Var) {
        String str;
        if (Build.VERSION.SDK_INT <= 28 || g31.b) {
            LaunchActivity launchActivity = this.y2;
            if (launchActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                launchActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
        }
        String C = kj4.C(ug7Var.F0());
        if (TextUtils.isEmpty(C)) {
            C = ug7Var.T0();
        }
        String str2 = C;
        String str3 = ug7Var.k.attachPath;
        if (str3 != null && str3.length() > 0 && !fr1.t(str3)) {
            str3 = null;
        }
        if (str3 == null || str3.length() == 0) {
            kj4.H(this.a);
            str3 = kj4.O(ug7Var.k, false, true).toString();
        }
        if (ug7Var.F0() != null) {
            str = ug7Var.F0().mime_type;
        } else {
            str = "";
        }
        String str4 = str;
        String str5 = str3;
        MediaController.b0(str5, this.y2, 3, str2, str4, new s20(this, (byte) 1));
    }

    public final void G0(ug7 ug7Var, boolean z, Runnable runnable, boolean z2) {
        TLRPC.Document F0 = ug7Var.F0();
        if (F0 == null) {
            return;
        }
        long j = F0.id;
        TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
        tL_account_saveMusic.unsave = !z;
        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
        tL_account_saveMusic.id = tL_inputDocument;
        tL_inputDocument.id = j;
        tL_inputDocument.access_hash = F0.access_hash;
        byte[] bArr = F0.file_reference;
        tL_inputDocument.file_reference = bArr;
        if (bArr == null) {
            tL_inputDocument.file_reference = new byte[0];
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tL_account_saveMusic, new w20(this, z2, ug7Var, z, runnable, j, F0));
    }

    public final boolean H0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z30.H0(boolean):boolean");
    }

    public final void I0(c8 c8Var, boolean z) {
        if (z) {
            int i = j6c.Gj;
            c8Var.setTextColor(j6c.u0(i, this.K0));
            c8Var.setIconColor(j6c.u0(i, this.K0));
            return;
        }
        int i2 = j6c.y8;
        c8Var.setTextColor(j6c.u0(i2, this.K0));
        c8Var.setIconColor(j6c.u0(i2, this.K0));
    }

    @Override
    public final int J() {
        c30 c30Var = this.w1;
        if (c30Var == null) {
            return 0;
        }
        if (this.p2.size() <= 1) {
            return c30Var.getMeasuredHeight() + this.u0;
        }
        int M = cm.M(13.0f);
        int translationY = (int) (this.q1.getTranslationY() + ((this.s2 - this.u0) - M));
        if (this.u0 + translationY < a.getCurrentActionBarHeight()) {
            float M2 = cm.M(4.0f) + M;
            translationY -= (int) ((a.getCurrentActionBarHeight() - M2) * Math.min(1.0f, ((a.getCurrentActionBarHeight() - translationY) - this.u0) / M2));
        }
        return this.c.getMeasuredHeight() - (translationY + cm.m);
    }

    public final void J0(final boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        boolean D0 = D0();
        f71 f71Var = this.y1;
        f71 f71Var2 = this.x1;
        if (!D0 && !this.r2) {
            f71Var2.setVisibility(0);
            f71Var.setVisibility(0);
            ViewPropertyAnimator animate = f71Var2.animate();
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
            i83 i83Var = i83.h;
            duration.setInterpolator(i83Var).withEndAction(new Runnable(this) {
                public final z30 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    int i = 8;
                    boolean z2 = z;
                    z30 z30Var = this.b;
                    switch (b) {
                        case 0:
                            f71 f71Var3 = z30Var.x1;
                            if (!z2) {
                                i = 0;
                            }
                            f71Var3.setVisibility(i);
                            return;
                        default:
                            f71 f71Var4 = z30Var.y1;
                            if (z2) {
                                i = 0;
                            }
                            f71Var4.setVisibility(i);
                            return;
                    }
                }
            }).start();
            ViewPropertyAnimator animate2 = f71Var.animate();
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
            scaleX2.scaleY(f6).setDuration(420L).setInterpolator(i83Var).withEndAction(new Runnable(this) {
                public final z30 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    int i = 8;
                    boolean z2 = z;
                    z30 z30Var = this.b;
                    switch (b) {
                        case 0:
                            f71 f71Var3 = z30Var.x1;
                            if (!z2) {
                                i = 0;
                            }
                            f71Var3.setVisibility(i);
                            return;
                        default:
                            f71 f71Var4 = z30Var.y1;
                            if (z2) {
                                i = 0;
                            }
                            f71Var4.setVisibility(i);
                            return;
                    }
                }
            }).start();
            return;
        }
        f71Var2.setVisibility(8);
        f71Var.setVisibility(8);
    }

    public final void K0(defpackage.ug7 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z30.K0(ug7):void");
    }

    public final void L0(boolean z, boolean z2) {
        xf0 xf0Var = this.b2;
        c30 c30Var = this.a2;
        if (z) {
            if (c30Var.getVisibility() != 0 && !this.e2) {
                c30Var.setTag(1);
                p30 p30Var = this.A1;
                xf0Var.setImageBitmap(p30Var.a[p30Var.b ? 1 : 0].getImageReceiver().m());
                this.e2 = true;
                cba.d(new n20(this, (byte) 1));
                c30Var.setVisibility(0);
                c30Var.animate().alpha(1.0f).setDuration(180L).setListener(new l30(this, (byte) 0)).start();
                xf0Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(180L).start();
            }
        } else if (c30Var.getVisibility() != 0) {
        } else {
            c30Var.setTag(null);
            if (z2) {
                this.e2 = true;
                c30Var.animate().alpha(0.0f).setDuration(180L).setListener(new l30(this, (byte) 1)).start();
                xf0Var.animate().scaleX(0.9f).scaleY(0.9f).setDuration(180L).start();
                return;
            }
            c30Var.setAlpha(0.0f);
            c30Var.setVisibility(4);
            xf0Var.setImageBitmap(null);
            xf0Var.setScaleX(0.9f);
            xf0Var.setScaleY(0.9f);
        }
    }

    public final void M0(a40 a40Var, ug7 ug7Var) {
        boolean z;
        y56 J = y56.J(this.c, this.K0, a40Var, true);
        int i = 5;
        if (D0()) {
            J.l(2131232179, on6.M0(2131750541, null), new v20(this, J, ug7Var, (byte) 3), !this.r2);
            J.l(2131232379, on6.M0(2131745057, null), new v20(this, J, ug7Var, (byte) 4), !this.r2);
            J.b(2131232122, on6.M0(2131751557, null), new v20(this, ug7Var, J, (byte) 5), true);
        } else {
            J.l(2131232404, on6.M0(2131753902, null), new t20(J, x0(J, ug7Var), (byte) 1), !this.r2);
            if (!this.r2 && J.B() != null) {
                J.B().setRightIcon(2131232073);
            }
            J.k();
            J.l(2131232179, on6.M0(2131750541, null), new v20(this, J, ug7Var, (byte) 6), !this.r2);
            J.l(2131232377, on6.M0(2131745057, null), new v20(this, J, ug7Var, (byte) 7), !this.r2);
            if (ug7Var.f1() > 0) {
                z = true;
            } else {
                z = false;
            }
            J.l(2131232434, on6.M0(2131744940, null), new q20(this, ug7Var, (byte) 1), z);
        }
        if (on6.a0) {
            i = 3;
        }
        J.Y(i);
        J.c0();
    }

    @Override
    public final ArrayList N() {
        ArrayList arrayList = new ArrayList();
        l20 l20Var = new l20(this, (byte) 0);
        int i = j6c.xj;
        arrayList.add(new o7c(this.l1, 1024, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        int i2 = j6c.Bj;
        arrayList.add(new o7c(this.l1, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i2));
        arrayList.add(new o7c(this.b, 0, (Class[]) null, (Paint) null, new Drawable[]{this.t0}, (n7c) null, j6c.b5));
        arrayList.add(new o7c(this.K1, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Ej));
        int i3 = j6c.q7;
        t7 t7Var = this.N1;
        arrayList.add(new o7c(t7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i3));
        arrayList.add(new o7c(t7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.r7));
        int i4 = j6c.Fj;
        t7 t7Var2 = this.T1;
        arrayList.add(new o7c(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, l20Var, i4));
        arrayList.add(new o7c(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, l20Var, j6c.Gj));
        int i5 = j6c.y8;
        arrayList.add(new o7c(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, l20Var, i5));
        int i6 = j6c.A8;
        arrayList.add(new o7c(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, l20Var, i6));
        t7 t7Var3 = this.F1;
        arrayList.add(new o7c(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, l20Var, i4));
        arrayList.add(new o7c(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, l20Var, i5));
        arrayList.add(new o7c(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, l20Var, i6));
        e30 e30Var = this.C1;
        arrayList.add(new o7c(e30Var, new bi9[]{e30Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new o7c(e30Var, new bi9[]{e30Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new o7c(e30Var, new bi9[]{e30Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        int i7 = j6c.c6;
        arrayList.add(new o7c(this.C1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i7));
        arrayList.add(new o7c(this.Y1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i7));
        f30 f30Var = this.D1;
        arrayList.add(new o7c(f30Var, new bi9[]{f30Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new o7c(f30Var, new bi9[]{f30Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new o7c(f30Var, new bi9[]{f30Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        arrayList.add(new o7c(this.D1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i7));
        int i8 = j6c.R5;
        arrayList.add(new o7c(this.u1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i8));
        arrayList.add(new o7c(this.v1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i8));
        arrayList.add(new o7c(this.K1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.W6));
        arrayList.add(new o7c(this.K1, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.b6));
        q30 q30Var = this.B1;
        arrayList.add(new o7c(q30Var.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(q30Var.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        q30 q30Var2 = this.E1;
        arrayList.add(new o7c(q30Var2.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i2));
        arrayList.add(new o7c(q30Var2.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i2));
        arrayList.add(new o7c(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.rj));
        return arrayList;
    }

    public final void N0() {
        if (this.z2 == 1) {
            this.C2 = System.currentTimeMillis();
            this.A2 = MediaController.x().y0.b0;
            o1 o1Var = this.G2;
            cm.r(o1Var);
            cm.f3(o1Var);
        }
    }

    public final void O0() {
        int i;
        LinearLayout linearLayout = this.t1;
        if (linearLayout.getVisibility() != 0) {
            return;
        }
        if (this.w1.getVisibility() == 0) {
            i = cm.M(150.0f);
        } else {
            i = -cm.M(30.0f);
        }
        linearLayout.setTranslationY(((linearLayout.getMeasuredHeight() - this.b.getMeasuredHeight()) - i) / 2);
    }

    @Override
    public final boolean P(float f, float f2) {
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

    public final void P0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z30.P0():void");
    }

    public final void Q0(boolean z) {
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
                    if (!z2 && A0(f, S2[i])) {
                        c8 c8Var = c8VarArr[i];
                        int i2 = j6c.zi;
                        c8Var.d(j6c.u0(i2, this.K0), j6c.u0(i2, this.K0));
                    } else {
                        c8 c8Var2 = c8VarArr[i];
                        int i3 = j6c.y8;
                        c8Var2.d(j6c.u0(i3, this.K0), j6c.u0(i3, this.K0));
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void R0(defpackage.ug7 r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z30.R0(ug7, boolean):void");
    }

    public final void S0() {
        int i = hwa.O0;
        t7 t7Var = this.T1;
        if (i != 0 && i != 1) {
            if (i == 2) {
                t7Var.setIcon(2131232586);
                int i2 = j6c.Gj;
                t7Var.setTag(Integer.valueOf(i2));
                t7Var.setIconColor(j6c.u0(i2, this.K0));
                j6c.F1(t7Var.getBackground(), j6c.u0(i2, this.K0) & 436207615, true);
                t7Var.setContentDescription(on6.M0(2131754780, null));
                return;
            }
            return;
        }
        if (hwa.J0) {
            if (i == 0) {
                t7Var.setIcon(2131232587);
            } else {
                t7Var.setIcon(2131232584);
            }
        } else if (hwa.K0) {
            if (i == 0) {
                t7Var.setIcon(2131232581);
            } else {
                t7Var.setIcon(2131232583);
            }
        } else {
            t7Var.setIcon(2131232585);
        }
        if (i == 0 && !hwa.J0 && !hwa.K0) {
            int i3 = j6c.Fj;
            t7Var.setTag(Integer.valueOf(i3));
            t7Var.setIconColor(j6c.u0(i3, this.K0));
            j6c.F1(t7Var.getBackground(), j6c.u0(j6c.c6, this.K0), true);
            t7Var.setContentDescription(on6.M0(2131754781, null));
            return;
        }
        int i4 = j6c.Gj;
        t7Var.setTag(Integer.valueOf(i4));
        t7Var.setIconColor(j6c.u0(i4, this.K0));
        j6c.F1(t7Var.getBackground(), j6c.u0(i4, this.K0) & 436207615, true);
        if (i == 0) {
            if (hwa.J0) {
                t7Var.setContentDescription(on6.M0(2131744920, null));
                return;
            } else {
                t7Var.setContentDescription(on6.M0(2131745630, null));
                return;
            }
        }
        t7Var.setContentDescription(on6.M0(2131754782, null));
    }

    public final void T0() {
        boolean z;
        I0(this.W1, hwa.J0);
        I0(this.X1, hwa.K0);
        boolean z2 = false;
        if (hwa.O0 == 1) {
            z = true;
        } else {
            z = false;
        }
        I0(this.V1, z);
        if (hwa.O0 == 2) {
            z2 = true;
        }
        I0(this.U1, z2);
    }

    public final void U0() {
        int i;
        int u0;
        int i2;
        int i3;
        if (this.m2) {
            i = j6c.U6;
        } else {
            i = j6c.b5;
        }
        int u02 = j6c.u0(i, this.K0);
        if (u02 != this.M2) {
            this.M2 = u02;
            n0(u02);
        }
        int u03 = j6c.u0(j6c.Fj, this.K0);
        e30 e30Var = this.C1;
        if (e30Var != null) {
            e30Var.h(u03, "Triangle 3");
            e30Var.h(u03, "Triangle 4");
            e30Var.h(u03, "Rectangle 4");
        }
        f30 f30Var = this.D1;
        if (f30Var != null) {
            f30Var.h(u03, "Triangle 3");
            f30Var.h(u03, "Triangle 4");
            f30Var.h(u03, "Rectangle 4");
        }
        r30 r30Var = this.L1;
        if (r30Var != null) {
            r30Var.setOuterColor(j6c.u0(j6c.Ej, this.K0));
        }
        boolean z = false;
        t7 t7Var = this.N1;
        if (t7Var != null) {
            float f = MediaController.x().u0;
            if (!A0(f, 1.0f)) {
                i2 = j6c.zi;
            } else {
                i2 = j6c.r7;
            }
            int u04 = j6c.u0(i2, this.K0);
            n6b n6bVar = this.O1;
            if (n6bVar != null) {
                n6bVar.a.u(u04);
                Paint paint = n6bVar.b;
                if (paint != null) {
                    paint.setColor(u04);
                }
            }
            j6c.F1(t7Var.getBackground(), u04 & 436207615, true);
            int i4 = 0;
            while (true) {
                c8[] c8VarArr = this.R1;
                if (i4 >= c8VarArr.length) {
                    break;
                }
                if (c8VarArr[i4] != null) {
                    if (A0(f, S2[i4])) {
                        i3 = j6c.zi;
                    } else {
                        i3 = j6c.y8;
                    }
                    int u05 = j6c.u0(i3, this.K0);
                    c8VarArr[i4].d(u05, u05);
                }
                i4++;
            }
        }
        c8 c8Var = this.H1;
        if (c8Var != null) {
            g30 g30Var = this.I1;
            if (g30Var != null && g30Var.b()) {
                z = true;
            }
            int u06 = j6c.u0(j6c.y8, this.K0);
            int u07 = j6c.u0(j6c.z8, this.K0);
            int i5 = j6c.xi;
            c8Var.f(u06, u07, j6c.u0(i5, this.K0), z);
            c8 c8Var2 = this.H1;
            if (g30Var != null && g30Var.b()) {
                u0 = j6c.p1(0.1f, j6c.u0(i5, this.K0));
            } else {
                u0 = j6c.u0(j6c.c6, this.K0);
            }
            c8Var2.setSelectorColor(u0);
        }
    }

    public final void V0(boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z30.V0(boolean):void");
    }

    @Override
    public final boolean c0(View view) {
        c30 c30Var = this.a2;
        if (view != c30Var) {
            return false;
        }
        c30Var.layout(0, 0, c30Var.getMeasuredWidth(), c30Var.getMeasuredHeight());
        return true;
    }

    @Override
    public final boolean d0(View view) {
        c30 c30Var = this.a2;
        if (view == c30Var) {
            az0 az0Var = this.c;
            c30Var.measure(View.MeasureSpec.makeMeasureSpec(az0Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(az0Var.getMeasuredHeight(), 1073741824));
            return true;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        a40 a40Var;
        ug7 messageObject;
        a40 a40Var2;
        ug7 messageObject2;
        ug7 ug7Var;
        int i3 = v18.j2;
        int i4 = v18.h2;
        int i5 = v18.i2;
        h30 h30Var = this.q1;
        int i6 = 0;
        if (i != i3 && i != i5 && i != i4) {
            if (i == v18.g2) {
                ug7 ug7Var2 = MediaController.x().y0;
                if (ug7Var2 != null && ug7Var2.N3()) {
                    R0(ug7Var2, false);
                    return;
                }
                return;
            } else if (i == v18.O4) {
                Q0(true);
                return;
            } else {
                int i7 = v18.M0;
                y30 y30Var = this.s1;
                if (i == i7) {
                    this.o2 = MediaController.x().U0;
                    this.p2 = MediaController.x().V0;
                    y30Var.f();
                    return;
                } else if (i == v18.N0) {
                    this.o2 = MediaController.x().U0;
                    this.p2 = MediaController.x().V0;
                    y30Var.f();
                    if (hwa.K0) {
                        h30Var.I0();
                        int intValue = ((Integer) objArr[0]).intValue();
                        ug6 ug6Var = this.r1;
                        ug6Var.K0();
                        int M0 = ug6Var.M0();
                        if (M0 != -1) {
                            View m = ug6Var.m(M0);
                            if (m != null) {
                                i6 = m.getTop();
                            }
                            ug6Var.g1(M0 + intValue, i6);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == v18.a2) {
                    if (((String) objArr[0]).equals(this.t2)) {
                        V0(false);
                        this.i2 = true;
                        return;
                    }
                    return;
                } else if (i == v18.Z1) {
                    if (((String) objArr[0]).equals(this.t2) && (ug7Var = MediaController.x().y0) != null) {
                        Long l = (Long) objArr[1];
                        Long l2 = (Long) objArr[2];
                        float f = 1.0f;
                        if (!this.i2) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (Math.abs(elapsedRealtime - this.h2) >= 500) {
                                if (MediaController.x().p0) {
                                    f = kj4.H(this.a).u(this.t2, ug7Var.b0);
                                }
                                this.h2 = elapsedRealtime;
                            } else {
                                f = -1.0f;
                            }
                        }
                        if (f != -1.0f) {
                            j7b j7bVar = this.g2;
                            j7bVar.m.i = f * 1000.0f;
                            j7bVar.h();
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == v18.Y3) {
                    V0(false);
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
        V0(z);
        if (i != i4 && i != i5) {
            if (((ug7) objArr[0]).T == 0) {
                int childCount = h30Var.getChildCount();
                for (int i8 = 0; i8 < childCount; i8++) {
                    View childAt = h30Var.getChildAt(i8);
                    if ((childAt instanceof a40) && (messageObject2 = (a40Var2 = (a40) childAt).getMessageObject()) != null && (ug7.W4(messageObject2.k) || messageObject2.N3())) {
                        a40Var2.b(false, true);
                    }
                }
            } else {
                return;
            }
        } else {
            int childCount2 = h30Var.getChildCount();
            for (int i9 = 0; i9 < childCount2; i9++) {
                View childAt2 = h30Var.getChildAt(i9);
                if ((childAt2 instanceof a40) && (messageObject = (a40Var = (a40) childAt2).getMessageObject()) != null && (ug7.W4(messageObject.k) || messageObject.N3())) {
                    a40Var.b(false, true);
                }
            }
            if (i == i5 && MediaController.x().y0 != null) {
                if (MediaController.x().G()) {
                    N0();
                } else if (this.z2 == 1 && this.A2 != -1.0f) {
                    o1 o1Var = this.G2;
                    cm.r(o1Var);
                    this.D2 = 0L;
                    o1Var.run();
                    this.A2 = -1.0f;
                }
            }
        }
        rk2 rk2Var = this.G1;
        if (rk2Var != null) {
            rk2Var.a(hp.w());
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        v18.f(this.a).n(this, v18.h2);
        v18.f(this.a).n(this, v18.i2);
        v18.f(this.a).n(this, v18.j2);
        v18.f(this.a).n(this, v18.g2);
        v18.f(this.a).n(this, v18.a2);
        v18.f(this.a).n(this, v18.Z1);
        v18.f(this.a).n(this, v18.M0);
        v18.f(this.a).n(this, v18.N0);
        v18.f(this.a).n(this, v18.Y3);
        v18.e().n(this, v18.O4);
        bw3.q(this.a).v(this);
        if (R2 == this) {
            R2 = null;
        }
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
    public final void k0() {
        boolean z;
        super.k0();
        try {
            if (this.d2 != null && this.T1 != null && this.F1 != null && this.K1 != null) {
                y0();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
        try {
            U0();
        } catch (Exception e2) {
            pj4.g(e2, true);
        }
        try {
            float f = this.F2;
            if (f >= 0.0f) {
                if (f <= 0.5f && lq2.h(j6c.u0(j6c.b5, this.K0)) > 0.699999988079071d) {
                    z = true;
                } else {
                    z = false;
                }
                if (z != this.E2) {
                    this.E2 = z;
                    cm.o3(this, z);
                }
            }
        } catch (Exception e3) {
            pj4.g(e3, true);
        }
    }

    @Override
    public final void onBackPressed() {
        o30 o30Var = this.l1;
        if (o30Var != null && o30Var.r0) {
            o30Var.r(true);
        } else if (this.a2.getTag() != null) {
            L0(false, true);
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
            if (!A0(MediaController.x().u0, 1.0f)) {
                i = j6c.zi;
            } else {
                i = j6c.r7;
            }
            int u02 = j6c.u0(i, this.K0);
            n6b n6bVar = this.O1;
            if (n6bVar != null) {
                n6bVar.a.u(u02);
                Paint paint = n6bVar.b;
                if (paint != null) {
                    paint.setColor(u02);
                }
            }
            t7Var.setBackground(j6c.c0(u02 & 436207615, 1, cm.M(14.0f)));
        }
        c8 c8Var = this.H1;
        if (c8Var != null) {
            g30 g30Var = this.I1;
            z = (g30Var == null || !g30Var.b()) ? false : false;
            int u03 = j6c.u0(j6c.y8, this.K0);
            int u04 = j6c.u0(j6c.z8, this.K0);
            int i2 = j6c.xi;
            c8Var.f(u03, u04, j6c.u0(i2, this.K0), z);
            c8 c8Var2 = this.H1;
            if (g30Var != null && g30Var.b()) {
                u0 = j6c.p1(0.1f, j6c.u0(i2, this.K0));
            } else {
                u0 = j6c.u0(j6c.c6, this.K0);
            }
            c8Var2.setSelectorColor(u0);
        }
    }

    @Override
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.Aj));
        hashSet.add(Integer.valueOf(j6c.Ej));
        hashSet.add(Integer.valueOf(j6c.Dj));
        hashSet.add(Integer.valueOf(j6c.Td));
        hashSet.add(Integer.valueOf(j6c.Ud));
        hashSet.add(Integer.valueOf(j6c.t6));
        hashSet.add(Integer.valueOf(j6c.gd));
        hashSet.add(Integer.valueOf(j6c.fd));
        hashSet.add(Integer.valueOf(j6c.Ue));
        hashSet.add(Integer.valueOf(j6c.yc));
        hashSet.add(Integer.valueOf(j6c.Te));
    }

    public final y56 x0(y56 y56Var, ug7 ug7Var) {
        long j;
        yo7 G1 = ep7.s1(this.a).G1();
        TLRPC.Document F0 = ug7Var.F0();
        if (F0 != null) {
            j = F0.id;
        } else {
            j = 0;
        }
        y56 M = y56Var.M();
        M.b(2131231248, on6.M0(2131753742, null), new aq1(y56Var, (byte) 0), false);
        M.k();
        M.l(2131231630, on6.M0(2131753899, null), new v20(this, ug7Var, y56Var, (byte) 0), !G1.b.contains(Long.valueOf(j)));
        M.b(2131232365, on6.M0(2131753896, null), new v20(this, ug7Var, y56Var, (byte) 1), false);
        M.b(2131231801, on6.M0(2131753900, null), new v20(this, ug7Var, y56Var, (byte) 2), false);
        M.k();
        M.p(12, cm.M(200.0f), on6.M0(2131753901, null));
        return M;
    }

    public final void y0() {
        t7 t7Var = this.T1;
        int u0 = j6c.u0(((Integer) t7Var.getTag()).intValue(), this.K0);
        int u02 = j6c.u0(j6c.Fj, this.K0);
        int u03 = j6c.u0(j6c.c6, this.K0);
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
            j6c.F1(t7Var.getBackground(), u03, true);
            j6c.F1(t7Var2.getBackground(), u03, true);
        }
        this.N2 = true;
        this.K1.setProgressColor(j6c.u0(j6c.Ej, this.K0));
        T0();
        int i = j6c.A8;
        t7Var.I(j6c.u0(i, this.K0));
        int i2 = j6c.y8;
        t7Var2.O(j6c.u0(i2, this.K0), false);
        t7Var2.O(j6c.u0(i2, this.K0), true);
        t7Var2.I(j6c.u0(i, this.K0));
    }

    @Override
    public final boolean z() {
        return false;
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

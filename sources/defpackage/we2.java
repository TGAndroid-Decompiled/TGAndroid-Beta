package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;
public final class we2 extends sy0 implements ss7 {
    public static final int e2 = 0;
    public final View A1;
    public final xo B1;
    public final xo C1;
    public final TextView D1;
    public ve2 E1;
    public boolean F1;
    public boolean G1;
    public boolean H1;
    public int I1;
    public qxe J1;
    public float K1;
    public ValueAnimator L1;
    public xj5 M1;
    public boolean N1;
    public e14 O1;
    public e P1;
    public s12 Q1;
    public o2a R1;
    public xo S1;
    public boolean T1;
    public fn2 U1;
    public boolean V1;
    public boolean W1;
    public osd X1;
    public float Y1;
    public ValueAnimator Z1;
    public boolean a2;
    public boolean b2;
    public int c2;
    public int d2;
    public final ImageView k1;
    public final ze0 l1;
    public final TextView m1;
    public final TextView n1;
    public ibd o1;
    public final ue2 p1;
    public final uu1 q1;
    public final e14 r1;
    public final boolean s1;
    public final wu1 t1;
    public final rb9 u1;
    public final l86 v1;
    public final zm4 w1;
    public final a79 x1;
    public final aj1 y1;
    public final te2 z1;

    public we2(wu1 wu1Var, uu1 uu1Var) {
        super(1, (wue) uu1Var, (Context) wu1Var.getParentActivity(), true);
        String str;
        boolean z;
        this.I1 = -1;
        this.V1 = false;
        this.W1 = false;
        this.Y1 = 0.0f;
        this.t1 = wu1Var;
        this.q1 = uu1Var;
        this.r1 = uu1Var.f;
        this.o1 = uu1Var.g;
        this.s1 = ave.I.o();
        ue2 ue2Var = new ue2(this.a, wu1Var.a(), uu1Var, 0);
        this.p1 = ue2Var;
        this.q0 = false;
        this.e0 = false;
        this.x0 = false;
        if (Build.VERSION.SDK_INT >= 30) {
            this.H0 = -1;
            int i = ave.c5;
            this.I0 = ave.u0(i, this.K0);
            pm.t3(this, ave.u0(i, this.K0), false, null);
            if (pm.B(this.I0) > 0.721d) {
                z = true;
            } else {
                z = false;
            }
            pm.n3(this, z);
        } else {
            F(ave.c5);
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.Q = frameLayout;
        TextView textView = new TextView(getContext());
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setText(rf6.M0(2131745174, null));
        of4.x(textView, ave.d5, this.K0, 1, 20.0f);
        textView.setPadding(pm.M(12.0f), pm.M(6.0f), pm.M(12.0f), pm.M(8.0f));
        ImageView imageView = new ImageView(getContext());
        this.k1 = imageView;
        int M = pm.M(10.0f);
        imageView.setPadding(M, M, M, M);
        ze0 ze0Var = new ze0(false);
        this.l1 = ze0Var;
        imageView.setImageDrawable(ze0Var);
        imageView.setOnClickListener(new le2(this, (byte) 1));
        frameLayout.addView(imageView, g2i.d(44, 44.0f, 8388659, 4.0f, -2.0f, 62.0f, 12.0f));
        frameLayout.addView(textView, g2i.d(-1, -2.0f, 8388659, 44.0f, 0.0f, 62.0f, 0.0f));
        int i2 = ave.xi;
        int u0 = ave.u0(i2, this.K0);
        int M2 = pm.M(28.0f);
        a79 a79Var = new a79(2131624252, M2, M2, false, null);
        this.x1 = a79Var;
        this.F1 = !ave.I.o();
        K0(ave.I.o(), false);
        a79Var.F(true);
        a79Var.h = true;
        this.c2 = u0;
        a79Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        aj1 aj1Var = new aj1((byte) 1, getContext(), this);
        this.y1 = aj1Var;
        aj1Var.setAnimation(a79Var);
        aj1Var.setScaleType(ImageView.ScaleType.CENTER);
        aj1Var.setOnClickListener(new le2(this, (byte) 2));
        frameLayout.addView(aj1Var, g2i.d(44, 44.0f, 8388661, 0.0f, -2.0f, 7.0f, 0.0f));
        this.z1 = new m86(getContext());
        rb9 rb9Var = new rb9(getContext(), null);
        this.u1 = rb9Var;
        rb9Var.setAdapter(ue2Var);
        rb9Var.setDrawSelection(false);
        rb9Var.setClipChildren(false);
        rb9Var.setClipToPadding(false);
        rb9Var.setHasFixedSize(true);
        rb9Var.setItemAnimator(null);
        rb9Var.setNestedScrollingEnabled(false);
        getContext();
        l86 l86Var = new l86(0, false);
        this.v1 = l86Var;
        rb9Var.setLayoutManager(l86Var);
        rb9Var.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
        rb9Var.setOnItemClickListener(new t(this, (byte) 13));
        rb9Var.setOnScrollListener(new x(this, (byte) 28));
        zm4 zm4Var = new zm4(getContext(), this.K0);
        this.w1 = zm4Var;
        zm4Var.setViewType(14);
        zm4Var.setVisibility(0);
        frameLayout.addView(zm4Var, g2i.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        frameLayout.addView(rb9Var, g2i.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        this.A1 = view;
        int M3 = pm.M(24.0f);
        int u02 = ave.u0(i2, this.K0);
        int i3 = ave.zi;
        int u03 = ave.u0(i3, this.K0);
        Drawable h0 = ave.h0(M3, M3, M3, M3, u02, u03, u03);
        xve M4 = bwe.M(i2);
        xve M5 = bwe.M(i3);
        wue wueVar = this.K0;
        view.setBackground(h0);
        bwe.j(view, h0, M4, M5, wueVar);
        view.setOnClickListener(new le2(this, (byte) 3));
        frameLayout.addView(view, g2i.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(getContext());
        this.D1 = textView2;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        textView2.setLines(1);
        textView2.setSingleLine(true);
        if (this.o1 == null) {
            textView2.setText(rf6.M0(2131752061, null));
        } else {
            textView2.setText(rf6.M0(2131752063, null));
        }
        textView2.setTextSize(1, 15.0f);
        textView2.setOnClickListener(new i6(this, (byte) 4));
        frameLayout.addView(textView2, g2i.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        xo xoVar = new xo(getContext(), true, true, true);
        this.B1 = xoVar;
        xoVar.getDrawable().q(true);
        xoVar.n = false;
        xoVar.setGravity(17);
        int i4 = ave.Bi;
        bwe.U(xoVar, i4, this.K0);
        xoVar.setTextSize(pm.M(15.0f));
        xoVar.setTypeface(pm.o());
        frameLayout.addView(xoVar, g2i.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        xo xoVar2 = new xo(getContext(), true, true, true);
        this.C1 = xoVar2;
        xoVar2.getDrawable().q(true);
        xoVar2.n = false;
        xoVar2.setGravity(17);
        bwe.U(xoVar2, i4, this.K0);
        xoVar2.setTextSize(pm.M(12.0f));
        xoVar2.setAlpha(0.0f);
        xoVar2.setTranslationY(pm.M(11.0f));
        frameLayout.addView(xoVar2, g2i.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        if (this.o1 != null) {
            TextView textView3 = new TextView(getContext());
            this.m1 = textView3;
            textView3.setEllipsize(truncateAt);
            textView3.setGravity(17);
            textView3.setLines(1);
            textView3.setSingleLine(true);
            textView3.setText(rf6.M0(2131745613, null));
            textView3.setTextSize(1, 15.0f);
            textView3.setOnClickListener(new sc1(this, wu1Var, (byte) 19));
            frameLayout.addView(textView3, g2i.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
            TextView textView4 = new TextView(getContext());
            this.n1 = textView4;
            textView4.setEllipsize(truncateAt);
            textView4.setGravity(17);
            textView4.setLines(1);
            textView4.setSingleLine(true);
            if (wu1Var.h() != null) {
                str = iif.k(wu1Var.h(), true);
            } else {
                iqb iqbVar = wu1Var.e;
                if (iqbVar != null) {
                    str = iqbVar.title;
                } else {
                    str = "";
                }
            }
            textView4.setText(rf6.a0("ChatThemeApplyHint", null, 2131752129, str));
            textView4.setTextSize(1, 15.0f);
            frameLayout.addView(textView4, g2i.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
        }
        P0();
        Q0(false);
    }

    public static void N0(qxe qxeVar) {
        if (qxeVar == null) {
            return;
        }
        float width = qxeVar.getWidth() / 2.0f;
        float max = Math.max(width, qxeVar.getWidth() - width);
        float max2 = Math.max(0.0f, qxeVar.getHeight() - 0.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(qxeVar, qxe.x, 0.0f, ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f);
        ofFloat.setDuration(450L);
        ofFloat.setInterpolator(dv3.e);
        ofFloat.addListener(new hz0(qxeVar, (byte) 29));
        ofFloat.start();
    }

    public static zue y0(boolean z) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (ave.Q0(string) != null && !ave.Q0(string).o()) {
            str = string;
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (ave.Q0(string2) != null && ave.Q0(string2).o()) {
            str2 = string2;
        }
        if (z) {
            return ave.Q0(str2);
        }
        return ave.Q0(str);
    }

    public final defpackage.qxe A0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.we2.A0():qxe");
    }

    public final void B0() {
        if (E0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
            String M0 = rf6.M0(2131752119, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = rf6.M0(2131752120, null);
            alertDialog$Builder.j(rf6.M0(2131752122, null), new te(this) {
                public final we2 b;

                {
                    this.b = this;
                }

                @Override
                public final void q(bf bfVar2, int i) {
                    byte b = r2;
                    we2 we2Var = this.b;
                    switch (b) {
                        case 0:
                            we2Var.z0(false);
                            return;
                        default:
                            we2Var.dismiss();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(rf6.M0(2131752121, null), new te(this) {
                public final we2 b;

                {
                    this.b = this;
                }

                @Override
                public final void q(bf bfVar2, int i) {
                    byte b = r2;
                    we2 we2Var = this.b;
                    switch (b) {
                        case 0:
                            we2Var.z0(false);
                            return;
                        default:
                            we2Var.dismiss();
                            return;
                    }
                }
            });
            alertDialog$Builder.o();
            return;
        }
        dismiss();
    }

    public final void C0() {
        try {
            int u0 = ave.u0(ave.xi, this.K0);
            a79 a79Var = this.x1;
            if (a79Var != null && u0 != this.c2) {
                this.c2 = u0;
                a79Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
            }
            ze0 ze0Var = this.l1;
            if (ze0Var != null) {
                int i = ave.d5;
                ze0Var.a(ave.u0(i, this.K0));
                ze0Var.b(ave.u0(i, this.K0));
                ImageView imageView = this.k1;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
            int u02 = ave.u0(ave.b5, this.K0);
            if (u02 != this.d2) {
                this.d2 = u02;
                o0(u02);
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void D0() {
        ibd ibdVar;
        if (!this.L && !this.G1) {
            ave.b = false;
            if (E0()) {
                ibdVar = null;
            } else {
                ibdVar = this.q1.g;
            }
            ibd ibdVar2 = ibdVar;
            e14 e14Var = this.E1.a;
            boolean z = e14Var.a;
            boolean z2 = this.F1;
            uu1 uu1Var = this.q1;
            if (z) {
                uu1Var.s(null, ibdVar2, false, Boolean.valueOf(z2), true);
            } else {
                uu1Var.s(e14Var, ibdVar2, false, Boolean.valueOf(z2), true);
            }
            s12 s12Var = this.Q1;
            if (s12Var != null) {
                q22 q22Var = s12Var.A1;
                if (q22Var != null) {
                    boolean z3 = this.F1;
                    rq0 rq0Var = q22Var.P;
                    ((ArrayList) rq0Var.d).clear();
                    WallpapersListActivity.I0((ArrayList) rq0Var.d, z3);
                    rq0Var.f();
                }
                this.Q1.M();
            }
            ue2 ue2Var = this.p1;
            if (ue2Var != null && ue2Var.d != null) {
                for (int i = 0; i < ue2Var.d.size(); i++) {
                    ((ve2) ue2Var.d.get(i)).c = this.F1 ? 1 : 0;
                }
                ue2Var.f();
            }
        }
    }

    public final boolean E0() {
        gwe gweVar;
        if (this.E1 == null) {
            return false;
        }
        e14 e14Var = this.O1;
        gwe gweVar2 = null;
        if (e14Var != null) {
            gweVar = e14Var.c;
        } else {
            gweVar = null;
        }
        if (gweVar == null) {
            gweVar = gwe.d("❌");
        }
        e14 e14Var2 = this.E1.a;
        if (e14Var2 != null) {
            gweVar2 = e14Var2.c;
        }
        if (gweVar2 == null) {
            gweVar2 = gwe.d("❌");
        }
        return !gwe.a(gweVar, gweVar2);
    }

    public final void F0() {
        ArrayList arrayList;
        if (!this.T1) {
            gf2 e = gf2.e(this.a);
            if (e.f.c && (arrayList = e.b) != null && !arrayList.isEmpty()) {
                return;
            }
            boolean z = true;
            this.T1 = true;
            if (e.f.c) {
                e.o(new uh2(this, e, (byte) 18), false);
                return;
            }
            e17 e17Var = new e17(this, e, false, (byte) 18);
            long currentTimeMillis = System.currentTimeMillis();
            ff2 ff2Var = e.f;
            if (currentTimeMillis - ff2Var.b <= 7200000) {
                z = false;
            }
            if (((ArrayList) ff2Var.d) != null && ff2Var.c && !z) {
                return;
            }
            ?? tLMethod = new TLMethod();
            ff2 ff2Var2 = e.f;
            tLMethod.offset = (String) ff2Var2.e;
            tLMethod.hash = ff2Var2.a;
            tLMethod.limit = 50;
            ConnectionsManager connectionsManager = e.getConnectionsManager();
            tq3 tq3Var = gf2.s;
            Objects.requireNonNull(tq3Var);
            connectionsManager.sendRequestTyped(tLMethod, new xe2(tq3Var, (byte) 0), new ye2(e, e17Var, (byte) 0));
        }
    }

    public final void H0(ArrayList arrayList) {
        gwe gweVar;
        if (arrayList.isEmpty()) {
            return;
        }
        ve2 ve2Var = new ve2((e14) arrayList.get(0));
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        if (!this.N1) {
            e14 e14Var = this.q1.f;
            this.O1 = e14Var;
            if (e14Var != null) {
                e14Var.l();
            }
        }
        arrayList2.add(0, ve2Var);
        if (!this.N1) {
            this.E1 = ve2Var;
        }
        e14 e14Var2 = this.O1;
        if (e14Var2 != null) {
            gweVar = e14Var2.c;
        } else {
            gweVar = null;
        }
        boolean z = false;
        int i = 1;
        while (i < arrayList.size()) {
            e14 e14Var3 = (e14) arrayList.get(i);
            ve2 ve2Var2 = new ve2(e14Var3);
            e14Var3.n(this.a);
            ve2Var2.c = this.F1 ? 1 : 0;
            if (gwe.a(e14Var3.c, gweVar)) {
                arrayList2.add(1, ve2Var2);
                z = true;
            } else {
                arrayList2.add(ve2Var2);
            }
            i++;
            z = z;
        }
        e14 e14Var4 = this.O1;
        if (e14Var4 != null && !z) {
            ve2 ve2Var3 = new ve2(e14Var4);
            e14Var4.n(this.a);
            ve2Var3.c = this.F1 ? 1 : 0;
            arrayList2.add(1, ve2Var3);
        }
        ue2 ue2Var = this.p1;
        ue2Var.d = arrayList2;
        ue2Var.f();
        this.y1.setVisibility(0);
        if (!this.N1) {
            J0(false);
            this.u1.animate().alpha(1.0f).setDuration(150L).start();
        }
        this.N1 = true;
        Q0(true);
    }

    public final void I0() {
        ibd ibdVar;
        if (!this.L && !this.G1) {
            this.H1 = false;
            this.t1.getClass();
            if (E0()) {
                ibdVar = null;
            } else {
                ibdVar = this.o1;
            }
            ibd ibdVar2 = ibdVar;
            e14 e14Var = this.E1.a;
            boolean z = e14Var.a;
            boolean z2 = this.F1;
            uu1 uu1Var = this.q1;
            if (z) {
                uu1Var.s(null, ibdVar2, true, Boolean.valueOf(z2), false);
            } else {
                uu1Var.s(e14Var, ibdVar2, true, Boolean.valueOf(z2), false);
            }
        }
    }

    public final void J0(boolean z) {
        ue2 ue2Var = this.p1;
        ArrayList arrayList = ue2Var.d;
        e14 e14Var = this.O1;
        l86 l86Var = this.v1;
        rb9 rb9Var = this.u1;
        if (e14Var != null) {
            int i = 0;
            while (true) {
                if (i != arrayList.size()) {
                    if (gwe.a(((ve2) arrayList.get(i)).a.c, this.O1.c)) {
                        this.E1 = (ve2) arrayList.get(i);
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i != -1) {
                this.I1 = i;
                ue2Var.E(i);
                if (i > 0 && i < arrayList.size() / 2) {
                    i--;
                }
                int min = Math.min(i, ue2Var.d.size() - 1);
                if (z) {
                    rb9Var.E0(min);
                } else {
                    l86Var.g1(min, 0);
                }
            }
        } else {
            this.E1 = (ve2) arrayList.get(0);
            ue2Var.E(0);
            if (z) {
                rb9Var.E0(0);
            } else {
                l86Var.g1(0, 0);
            }
        }
        I0();
    }

    public final void K0(boolean z, boolean z2) {
        int i;
        if (this.F1 != z) {
            this.F1 = z;
            pm.r3(this.c, !z);
            aj1 aj1Var = this.y1;
            a79 a79Var = this.x1;
            int i2 = 0;
            if (z2) {
                if (z) {
                    i2 = a79Var.e[0];
                }
                a79Var.L(i2);
                if (aj1Var != null) {
                    aj1Var.d();
                    return;
                }
                return;
            }
            if (z) {
                i = a79Var.e[0] - 1;
            } else {
                i = 0;
            }
            a79Var.J(i, false, true);
            a79Var.L(i);
            if (aj1Var != null) {
                aj1Var.invalidate();
            }
        }
    }

    public final void L0(boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.we2.L0(boolean):void");
    }

    public final void M0(kxe kxeVar) {
        ?? obj = new Object();
        obj.a = true;
        wu1 wu1Var = this.t1;
        kxeVar.a.a = wu1Var.getResourceProvider();
        kxeVar.u1 = new jt2(this, (byte) 24);
        obj.c = new ud((byte) 24);
        obj.d = new je2(this, (byte) 5);
        obj.b = new je2(this, (byte) 6);
        obj.e = true;
        this.P1 = kxeVar;
        wu1Var.showAsSheet(kxeVar, obj);
    }

    @Override
    public final ArrayList N() {
        ne2 ne2Var = new ne2(this);
        ArrayList arrayList = new ArrayList();
        if (this.t1.B7) {
            e eVar = this.P1;
            if (eVar instanceof kxe) {
                arrayList.addAll(((kxe) eVar).c1());
                return arrayList;
            }
        }
        s12 s12Var = this.Q1;
        if (s12Var != null) {
            arrayList.addAll(s12Var.h());
        }
        int i = 0;
        arrayList.add(new dwe((View) null, 32, (Class[]) null, (Paint) null, new Drawable[]{this.t0}, ne2Var, ave.b5));
        int i2 = ave.xi;
        View view = this.A1;
        arrayList.add(new dwe(view, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i2));
        arrayList.add(new dwe(view, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.zi));
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((dwe) obj).n = this.q1;
        }
        return arrayList;
    }

    public final void O0(zue zueVar) {
        if (zueVar != null && zueVar != ave.I) {
            this.a2 = true;
            try {
                ws7.e().k(ws7.C4, zueVar, Boolean.FALSE, null, -1);
            } finally {
                this.a2 = false;
            }
        }
    }

    public final void P0() {
        TextView textView = this.n1;
        if (textView != null) {
            bwe.X(textView, ave.j5, this.K0);
            int M = pm.M(24.0f);
            int i = ave.xi;
            int p = en2.p(ave.u0(i, this.K0), 76);
            rq9 h0 = ave.h0(M, M, M, M, 0, p, p);
            xve g = bwe.g(i, 76);
            wue wueVar = this.K0;
            textView.setBackground(h0);
            bwe.j(textView, h0, null, g, wueVar);
        }
        TextView textView2 = this.m1;
        if (textView2 != null) {
            int i2 = ave.j7;
            bwe.X(textView2, i2, this.K0);
            int M2 = pm.M(24.0f);
            int p2 = en2.p(ave.u0(i2, this.K0), 76);
            rq9 h02 = ave.h0(M2, M2, M2, M2, 0, p2, p2);
            xve g2 = bwe.g(i2, 76);
            wue wueVar2 = this.K0;
            textView2.setBackground(h02);
            bwe.j(textView2, h02, null, g2, wueVar2);
        }
        int i3 = ave.d5;
        rq9 d0 = ave.d0(en2.p(ave.u0(i3, this.K0), 30), 1, -1);
        xve g3 = bwe.g(i3, 30);
        wue wueVar3 = this.K0;
        ImageView imageView = this.k1;
        bwe.R(imageView, d0, null, g3, wueVar3);
        int u0 = ave.u0(i3, this.K0);
        ze0 ze0Var = this.l1;
        ze0Var.a(u0);
        ze0Var.b(ave.u0(i3, this.K0));
        imageView.invalidate();
        int i4 = ave.xi;
        bwe.R(this.y1, ave.d0(en2.p(ave.u0(i4, this.K0), 30), 1, -1), null, bwe.g(i4, 30), this.K0);
        int i5 = ave.g5;
        wue wueVar4 = this.K0;
        TextView textView3 = this.D1;
        bwe.X(textView3, i5, wueVar4);
        int M3 = pm.M(24.0f);
        int p3 = en2.p(ave.u0(i4, this.K0), 76);
        bwe.R(textView3, ave.h0(M3, M3, M3, M3, 0, p3, p3), null, bwe.g(i4, 76), this.K0);
    }

    public final void Q0(boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.we2.Q0(boolean):void");
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        if (motionEvent != null && E0()) {
            int x = (int) motionEvent.getX();
            if (((int) motionEvent.getY()) < this.b.getTop() || x < this.b.getLeft() || x > this.b.getRight()) {
                this.t1.getFragmentView().dispatchTouchEvent(motionEvent);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void a0(float f) {
        xj5 xj5Var = this.M1;
        if (xj5Var != null) {
            xj5Var.a();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.r4) {
            ws7.f(this.a).d(new je2(this, (byte) 0));
        }
    }

    @Override
    public final void dismiss() {
        qxe qxeVar;
        zue y0;
        zpa zpaVar;
        boolean z;
        ws7.e().n(this, ws7.r4);
        super.dismiss();
        wu1 wu1Var = this.t1;
        wu1Var.getClass();
        boolean z2 = this.G1;
        boolean z3 = this.s1;
        if (!z2 && this.F1 != z3) {
            qxeVar = A0();
        } else {
            qxeVar = null;
        }
        if (!this.G1) {
            uu1 uu1Var = this.q1;
            ibd ibdVar = uu1Var.g;
            if (ibdVar == null) {
                ibdVar = this.o1;
            }
            ibd ibdVar2 = ibdVar;
            if (qxeVar == null) {
                z = true;
            } else {
                z = false;
            }
            uu1Var.s(this.r1, ibdVar2, z, Boolean.valueOf(z3), false);
        }
        if (this.F1 != z3) {
            if (ave.I.o() == z3) {
                y0 = ave.I;
            } else {
                y0 = y0(z3);
            }
            if (this.b2) {
                O0(y0);
            } else {
                ave.q(y0, false, z3);
            }
            if ((wu1Var.getFragmentView() instanceof cqa) && (zpaVar = ((cqa) wu1Var.getFragmentView()).P) != null) {
                zpaVar.invalidate();
            }
        }
        this.b2 = false;
        N0(qxeVar);
    }

    @Override
    public final void l0() {
        int u0;
        super.l0();
        C0();
        try {
            if (Build.VERSION.SDK_INT >= 30 && this.H0 == -1 && this.I0 != (u0 = ave.u0(ave.c5, this.K0))) {
                this.I0 = u0;
                boolean z = false;
                pm.t3(this, u0, false, null);
                if (pm.B(u0) > 0.721d) {
                    z = true;
                }
                pm.n3(this, z);
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        B0();
    }

    @Override
    public final void onCreate(Bundle bundle) {
        ArrayList arrayList;
        super.onCreate(bundle);
        gf2 e = gf2.e(this.a);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        ws7.e().b(this, ws7.r4);
        this.G1 = false;
        if (e.f.c && (arrayList = e.b) != null && !arrayList.isEmpty()) {
            H0(e.d(7));
        } else {
            F0();
        }
        if (this.t1.h() != null && oia.a1 > 0 && !this.t1.h().self) {
            oia.a1--;
            a.b.getSharedPreferences("mainconfig", 0).edit().putInt("dayNightThemeSwitchHintCount", oia.a1).apply();
            xj5 xj5Var = new xj5(9, this.t1.getResourceProvider(), getContext(), false);
            this.M1 = xj5Var;
            xj5Var.setVisibility(4);
            this.M1.setShowingDuration(5000L);
            this.M1.setBottomOffset(-pm.M(8.0f));
            boolean z = this.F1;
            xj5 xj5Var2 = this.M1;
            if (z) {
                xj5Var2.setText(pm.X2(rf6.a0("ChatThemeDaySwitchTooltip", null, 2131752126, new Object[0])));
            } else {
                xj5Var2.setText(pm.X2(rf6.a0("ChatThemeNightSwitchTooltip", null, 2131752123, new Object[0])));
            }
            pm.i3(new je2(this, (byte) 7), 1500L);
            this.c.addView(this.M1, g2i.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
    }

    @Override
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.c5));
    }

    public final void z0(boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.we2.z0(boolean):void");
    }
}

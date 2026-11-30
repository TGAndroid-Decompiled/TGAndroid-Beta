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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;
public final class ye2 extends nx0 implements hq7 {
    public static final int f2 = 0;
    public final te2 A1;
    public final View B1;
    public final in C1;
    public final in D1;
    public final TextView E1;
    public xe2 F1;
    public boolean G1;
    public boolean H1;
    public boolean I1;
    public int J1;
    public rub K1;
    public float L1;
    public ValueAnimator M1;
    public oi5 N1;
    public boolean O1;
    public qz3 P1;
    public e Q1;
    public s12 R1;
    public st S1;
    public in T1;
    public boolean U1;
    public gn2 V1;
    public boolean W1;
    public boolean X1;
    public TL_stories.TL_premium_boostsStatus Y1;
    public float Z1;
    public ValueAnimator a2;
    public boolean b2;
    public boolean c2;
    public int d2;
    public int e2;
    public final ImageView l1;
    public final gd0 m1;
    public final TextView n1;
    public final TextView o1;
    public TLRPC.WallPaper p1;
    public final we2 q1;
    public final av1 r1;
    public final qz3 s1;
    public final boolean t1;
    public final cv1 u1;
    public final ra9 v1;
    public final e76 w1;
    public final ul4 x1;
    public final p59 y1;
    public final fi1 z1;

    public ye2(cv1 cv1Var, av1 av1Var) {
        super(1, (trb) av1Var, (Context) cv1Var.getParentActivity(), true);
        String str;
        boolean z;
        this.J1 = -1;
        this.W1 = false;
        this.X1 = false;
        this.Z1 = 0.0f;
        this.u1 = cv1Var;
        this.r1 = av1Var;
        this.s1 = av1Var.f;
        this.p1 = av1Var.g;
        this.t1 = xrb.I.o();
        we2 we2Var = new we2(this.a, cv1Var.a(), av1Var, 0);
        this.q1 = we2Var;
        this.p0 = false;
        this.c0 = false;
        this.w0 = false;
        if (Build.VERSION.SDK_INT >= 30) {
            this.G0 = -1;
            int i = xrb.i5;
            this.H0 = xrb.v0(i, this.J0);
            hl.p3(this, xrb.v0(i, this.J0), false, null);
            if (hl.B(this.H0) > 0.721d) {
                z = true;
            } else {
                z = false;
            }
            hl.j3(this, z);
        } else {
            L(xrb.i5);
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.O = frameLayout;
        TextView textView = new TextView(getContext());
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setText(xd6.M0(2131745371, null));
        se4.x(textView, xrb.j5, this.J0, 1, 20.0f);
        textView.setPadding(hl.M(12.0f), hl.M(6.0f), hl.M(12.0f), hl.M(8.0f));
        ImageView imageView = new ImageView(getContext());
        this.l1 = imageView;
        int M = hl.M(10.0f);
        imageView.setPadding(M, M, M, M);
        gd0 gd0Var = new gd0(false);
        this.m1 = gd0Var;
        imageView.setImageDrawable(gd0Var);
        imageView.setOnClickListener(new je2(this, (byte) 1));
        frameLayout.addView(imageView, rwe.d(44, 44.0f, 8388659, 4.0f, -2.0f, 62.0f, 12.0f));
        frameLayout.addView(textView, rwe.d(-1, -2.0f, 8388659, 44.0f, 0.0f, 62.0f, 0.0f));
        int i2 = xrb.Fi;
        int v0 = xrb.v0(i2, this.J0);
        int M2 = hl.M(28.0f);
        p59 p59Var = new p59(2131624237, M2, M2, false, null);
        this.y1 = p59Var;
        this.G1 = !xrb.I.o();
        P0(xrb.I.o(), false);
        p59Var.E(true);
        p59Var.h = true;
        this.d2 = v0;
        p59Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
        fi1 fi1Var = new fi1((byte) 1, getContext(), this);
        this.z1 = fi1Var;
        fi1Var.setAnimation(p59Var);
        fi1Var.setScaleType(ImageView.ScaleType.CENTER);
        fi1Var.setOnClickListener(new je2(this, (byte) 2));
        frameLayout.addView(fi1Var, rwe.d(44, 44.0f, 8388661, 0.0f, -2.0f, 7.0f, 0.0f));
        this.A1 = new f76(getContext());
        ra9 ra9Var = new ra9(getContext(), null);
        this.v1 = ra9Var;
        ra9Var.setAdapter(we2Var);
        ra9Var.setDrawSelection(false);
        ra9Var.setClipChildren(false);
        ra9Var.setClipToPadding(false);
        ra9Var.setHasFixedSize(true);
        ra9Var.setItemAnimator(null);
        ra9Var.setNestedScrollingEnabled(false);
        getContext();
        e76 e76Var = new e76(0, false);
        this.w1 = e76Var;
        ra9Var.setLayoutManager(e76Var);
        ra9Var.setPadding(hl.M(12.0f), 0, hl.M(12.0f), 0);
        ra9Var.setOnItemClickListener(new u(this, (byte) 12));
        ra9Var.setOnScrollListener(new y(this, (byte) 26));
        ul4 ul4Var = new ul4(getContext(), this.J0);
        this.x1 = ul4Var;
        ul4Var.setViewType(14);
        ul4Var.setVisibility(0);
        frameLayout.addView(ul4Var, rwe.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        frameLayout.addView(ra9Var, rwe.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        this.B1 = view;
        int M3 = hl.M(6.0f);
        int v02 = xrb.v0(i2, this.J0);
        int i3 = xrb.Hi;
        int v03 = xrb.v0(i3, this.J0);
        Drawable i0 = xrb.i0(M3, M3, M3, M3, v02, v03, v03);
        rsb M4 = vsb.M(i2);
        rsb M5 = vsb.M(i3);
        trb trbVar = this.J0;
        view.setBackground(i0);
        vsb.j(view, i0, M4, M5, trbVar);
        view.setOnClickListener(new je2(this, (byte) 3));
        frameLayout.addView(view, rwe.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(getContext());
        this.E1 = textView2;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        textView2.setLines(1);
        textView2.setSingleLine(true);
        if (this.p1 == null) {
            textView2.setText(xd6.M0(2131752095, null));
        } else {
            textView2.setText(xd6.M0(2131752097, null));
        }
        textView2.setTextSize(1, 15.0f);
        textView2.setOnClickListener(new g6(this, (byte) 4));
        frameLayout.addView(textView2, rwe.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        in inVar = new in(getContext(), true, true, true);
        this.C1 = inVar;
        inVar.getDrawable().q(true);
        inVar.n = false;
        inVar.setGravity(17);
        int i4 = xrb.Ji;
        vsb.U(inVar, i4, this.J0);
        inVar.setTextSize(hl.M(15.0f));
        inVar.setTypeface(hl.o());
        frameLayout.addView(inVar, rwe.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        in inVar2 = new in(getContext(), true, true, true);
        this.D1 = inVar2;
        inVar2.getDrawable().q(true);
        inVar2.n = false;
        inVar2.setGravity(17);
        vsb.U(inVar2, i4, this.J0);
        inVar2.setTextSize(hl.M(12.0f));
        inVar2.setAlpha(0.0f);
        inVar2.setTranslationY(hl.M(11.0f));
        frameLayout.addView(inVar2, rwe.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        if (this.p1 != null) {
            TextView textView3 = new TextView(getContext());
            this.n1 = textView3;
            textView3.setEllipsize(truncateAt);
            textView3.setGravity(17);
            textView3.setLines(1);
            textView3.setSingleLine(true);
            textView3.setText(xd6.M0(2131745804, null));
            textView3.setTextSize(1, 15.0f);
            textView3.setOnClickListener(new ub1(this, cv1Var, (byte) 20));
            frameLayout.addView(textView3, rwe.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
            TextView textView4 = new TextView(getContext());
            this.o1 = textView4;
            textView4.setEllipsize(truncateAt);
            textView4.setGravity(17);
            textView4.setLines(1);
            textView4.setSingleLine(true);
            if (cv1Var.i() != null) {
                str = jfc.k(cv1Var.i(), true);
            } else {
                TLRPC.Chat chat = cv1Var.e;
                if (chat != null) {
                    str = chat.title;
                } else {
                    str = "";
                }
            }
            textView4.setText(xd6.a0("ChatThemeApplyHint", null, 2131752163, str));
            textView4.setTextSize(1, 15.0f);
            frameLayout.addView(textView4, rwe.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
        }
        U0();
        V0(false);
    }

    public static wrb E0(boolean z) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (xrb.O0(string) != null && !xrb.O0(string).o()) {
            str = string;
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (xrb.O0(string2) != null && xrb.O0(string2).o()) {
            str2 = string2;
        }
        if (z) {
            return xrb.O0(str2);
        }
        return xrb.O0(str);
    }

    public static void S0(rub rubVar) {
        if (rubVar == null) {
            return;
        }
        float width = rubVar.getWidth() / 2.0f;
        float max = Math.max(width, rubVar.getWidth() - width);
        float max2 = Math.max(0.0f, rubVar.getHeight() - 0.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(rubVar, rub.x, 0.0f, ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f);
        ofFloat.setDuration(450L);
        ofFloat.setInterpolator(rt3.e);
        ofFloat.addListener(new lb1(rubVar, (byte) 25));
        ofFloat.start();
    }

    public final void F0(boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye2.F0(boolean):void");
    }

    public final defpackage.rub G0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye2.G0():rub");
    }

    public final void H0() {
        if (K0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.J0, getContext());
            String M0 = xd6.M0(2131752153, null);
            id idVar = alertDialog$Builder.a;
            idVar.S = M0;
            idVar.U = xd6.M0(2131752154, null);
            alertDialog$Builder.j(xd6.M0(2131752156, null), new fd(this) {
                public final ye2 b;

                {
                    this.b = this;
                }

                @Override
                public final void u(id idVar2, int i) {
                    byte b = r2;
                    ye2 ye2Var = this.b;
                    switch (b) {
                        case 0:
                            ye2Var.F0(false);
                            return;
                        default:
                            ye2Var.dismiss();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(xd6.M0(2131752155, null), new fd(this) {
                public final ye2 b;

                {
                    this.b = this;
                }

                @Override
                public final void u(id idVar2, int i) {
                    byte b = r2;
                    ye2 ye2Var = this.b;
                    switch (b) {
                        case 0:
                            ye2Var.F0(false);
                            return;
                        default:
                            ye2Var.dismiss();
                            return;
                    }
                }
            });
            alertDialog$Builder.o();
            return;
        }
        dismiss();
    }

    public final void I0() {
        try {
            int v0 = xrb.v0(xrb.Fi, this.J0);
            p59 p59Var = this.y1;
            if (p59Var != null && v0 != this.d2) {
                this.d2 = v0;
                p59Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            }
            gd0 gd0Var = this.m1;
            if (gd0Var != null) {
                int i = xrb.j5;
                gd0Var.a(xrb.v0(i, this.J0));
                gd0Var.b(xrb.v0(i, this.J0));
                ImageView imageView = this.l1;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
            int v02 = xrb.v0(xrb.h5, this.J0);
            if (v02 != this.e2) {
                this.e2 = v02;
                t0(v02);
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void J0() {
        TLRPC.WallPaper wallPaper;
        if (!this.J && !this.H1) {
            xrb.b = false;
            if (K0()) {
                wallPaper = null;
            } else {
                wallPaper = this.r1.g;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            qz3 qz3Var = this.F1.a;
            boolean z = qz3Var.a;
            boolean z2 = this.G1;
            av1 av1Var = this.r1;
            if (z) {
                av1Var.q(null, wallPaper2, false, Boolean.valueOf(z2), true);
            } else {
                av1Var.q(qz3Var, wallPaper2, false, Boolean.valueOf(z2), true);
            }
            s12 s12Var = this.R1;
            if (s12Var != null) {
                r22 r22Var = s12Var.l2;
                if (r22Var != null) {
                    boolean z3 = this.G1;
                    my0 my0Var = r22Var.w;
                    ((ArrayList) my0Var.e).clear();
                    WallpapersListActivity.z0((ArrayList) my0Var.e, z3);
                    my0Var.f();
                }
                this.R1.I0();
            }
            we2 we2Var = this.q1;
            if (we2Var != null && we2Var.d != null) {
                for (int i = 0; i < we2Var.d.size(); i++) {
                    ((xe2) we2Var.d.get(i)).c = this.G1 ? 1 : 0;
                }
                we2Var.f();
            }
        }
    }

    public final boolean K0() {
        atb atbVar;
        if (this.F1 == null) {
            return false;
        }
        qz3 qz3Var = this.P1;
        atb atbVar2 = null;
        if (qz3Var != null) {
            atbVar = qz3Var.c;
        } else {
            atbVar = null;
        }
        if (atbVar == null) {
            atbVar = atb.d("❌");
        }
        qz3 qz3Var2 = this.F1.a;
        if (qz3Var2 != null) {
            atbVar2 = qz3Var2.c;
        }
        if (atbVar2 == null) {
            atbVar2 = atb.d("❌");
        }
        return !atb.a(atbVar, atbVar2);
    }

    public final void L0() {
        ArrayList arrayList;
        if (!this.U1) {
            kf2 e = kf2.e(this.a);
            if (e.f.c && (arrayList = e.b) != null && !arrayList.isEmpty()) {
                return;
            }
            boolean z = true;
            this.U1 = true;
            if (e.f.c) {
                e.o(new ue2(this, e), false);
                return;
            }
            ve2 ve2Var = new ve2(this, e);
            long currentTimeMillis = System.currentTimeMillis();
            jf2 jf2Var = e.f;
            if (currentTimeMillis - jf2Var.b <= 7200000) {
                z = false;
            }
            if (((ArrayList) jf2Var.d) != null && jf2Var.c && !z) {
                return;
            }
            TL_account.Tl_getUniqueGiftChatThemes tl_getUniqueGiftChatThemes = new TL_account.Tl_getUniqueGiftChatThemes();
            jf2 jf2Var2 = e.f;
            tl_getUniqueGiftChatThemes.offset = (String) jf2Var2.e;
            tl_getUniqueGiftChatThemes.hash = jf2Var2.a;
            tl_getUniqueGiftChatThemes.limit = 50;
            ConnectionsManager connectionsManager = e.getConnectionsManager();
            gp3 gp3Var = kf2.s;
            Objects.requireNonNull(gp3Var);
            connectionsManager.sendRequestTyped(tl_getUniqueGiftChatThemes, new ze2(gp3Var, (byte) 0), new af2(e, ve2Var, (byte) 0));
        }
    }

    public final void M0(ArrayList arrayList) {
        atb atbVar;
        if (arrayList.isEmpty()) {
            return;
        }
        xe2 xe2Var = new xe2((qz3) arrayList.get(0));
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        if (!this.O1) {
            qz3 qz3Var = this.r1.f;
            this.P1 = qz3Var;
            if (qz3Var != null) {
                qz3Var.k();
            }
        }
        arrayList2.add(0, xe2Var);
        if (!this.O1) {
            this.F1 = xe2Var;
        }
        qz3 qz3Var2 = this.P1;
        if (qz3Var2 != null) {
            atbVar = qz3Var2.c;
        } else {
            atbVar = null;
        }
        boolean z = false;
        int i = 1;
        while (i < arrayList.size()) {
            qz3 qz3Var3 = (qz3) arrayList.get(i);
            xe2 xe2Var2 = new xe2(qz3Var3);
            qz3Var3.m(this.a);
            xe2Var2.c = this.G1 ? 1 : 0;
            if (atb.a(qz3Var3.c, atbVar)) {
                arrayList2.add(1, xe2Var2);
                z = true;
            } else {
                arrayList2.add(xe2Var2);
            }
            i++;
            z = z;
        }
        qz3 qz3Var4 = this.P1;
        if (qz3Var4 != null && !z) {
            xe2 xe2Var3 = new xe2(qz3Var4);
            qz3Var4.m(this.a);
            xe2Var3.c = this.G1 ? 1 : 0;
            arrayList2.add(1, xe2Var3);
        }
        we2 we2Var = this.q1;
        we2Var.d = arrayList2;
        we2Var.f();
        this.z1.setVisibility(0);
        if (!this.O1) {
            O0(false);
            this.v1.animate().alpha(1.0f).setDuration(150L).start();
        }
        this.O1 = true;
        V0(true);
    }

    public final void N0() {
        TLRPC.WallPaper wallPaper;
        if (!this.J && !this.H1) {
            this.I1 = false;
            this.u1.getClass();
            if (K0()) {
                wallPaper = null;
            } else {
                wallPaper = this.p1;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            qz3 qz3Var = this.F1.a;
            boolean z = qz3Var.a;
            boolean z2 = this.G1;
            av1 av1Var = this.r1;
            if (z) {
                av1Var.q(null, wallPaper2, true, Boolean.valueOf(z2), false);
            } else {
                av1Var.q(qz3Var, wallPaper2, true, Boolean.valueOf(z2), false);
            }
        }
    }

    public final void O0(boolean z) {
        we2 we2Var = this.q1;
        ArrayList arrayList = we2Var.d;
        qz3 qz3Var = this.P1;
        e76 e76Var = this.w1;
        ra9 ra9Var = this.v1;
        if (qz3Var != null) {
            int i = 0;
            while (true) {
                if (i != arrayList.size()) {
                    if (atb.a(((xe2) arrayList.get(i)).a.c, this.P1.c)) {
                        this.F1 = (xe2) arrayList.get(i);
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i != -1) {
                this.J1 = i;
                we2Var.E(i);
                if (i > 0 && i < arrayList.size() / 2) {
                    i--;
                }
                int min = Math.min(i, we2Var.d.size() - 1);
                if (z) {
                    ra9Var.B0(min);
                } else {
                    e76Var.g1(min, 0);
                }
            }
        } else {
            this.F1 = (xe2) arrayList.get(0);
            we2Var.E(0);
            if (z) {
                ra9Var.B0(0);
            } else {
                e76Var.g1(0, 0);
            }
        }
        N0();
    }

    public final void P0(boolean z, boolean z2) {
        int i;
        if (this.G1 != z) {
            this.G1 = z;
            fi1 fi1Var = this.z1;
            p59 p59Var = this.y1;
            int i2 = 0;
            if (z2) {
                if (z) {
                    i2 = p59Var.e[0];
                }
                p59Var.K(i2);
                if (fi1Var != null) {
                    fi1Var.d();
                    return;
                }
                return;
            }
            if (z) {
                i = p59Var.e[0] - 1;
            } else {
                i = 0;
            }
            p59Var.I(i, false, true);
            p59Var.K(i);
            if (fi1Var != null) {
                fi1Var.invalidate();
            }
        }
    }

    public final void Q0(boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye2.Q0(boolean):void");
    }

    public final void R0(nub nubVar) {
        ?? obj = new Object();
        obj.a = true;
        cv1 cv1Var = this.u1;
        nubVar.a.a = cv1Var.getResourceProvider();
        nubVar.r1 = new se2(this);
        obj.c = new kc((byte) 24);
        obj.d = new he2(this, (byte) 5);
        obj.b = new he2(this, (byte) 6);
        obj.e = true;
        this.Q1 = nubVar;
        cv1Var.showAsSheet(nubVar, obj);
    }

    @Override
    public final ArrayList S() {
        le2 le2Var = new le2(this);
        ArrayList arrayList = new ArrayList();
        if (this.u1.w7) {
            e eVar = this.Q1;
            if (eVar instanceof nub) {
                arrayList.addAll(((nub) eVar).T0());
                return arrayList;
            }
        }
        s12 s12Var = this.R1;
        if (s12Var != null) {
            arrayList.addAll(s12Var.S());
        }
        int i = 0;
        arrayList.add(new xsb((View) null, 32, (Class[]) null, (Paint) null, new Drawable[]{this.s0}, le2Var, xrb.h5));
        int i2 = xrb.Fi;
        View view = this.B1;
        arrayList.add(new xsb(view, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i2));
        arrayList.add(new xsb(view, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Hi));
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((xsb) obj).n = this.r1;
        }
        return arrayList;
    }

    public final void T0(wrb wrbVar) {
        if (wrbVar != null && wrbVar != xrb.I) {
            this.b2 = true;
            try {
                lq7.e().k(lq7.w4, wrbVar, Boolean.FALSE, null, -1);
            } finally {
                this.b2 = false;
            }
        }
    }

    public final void U0() {
        TextView textView = this.o1;
        if (textView != null) {
            vsb.X(textView, xrb.p5, this.J0);
            int M = hl.M(6.0f);
            int i = xrb.Fi;
            int o = fn2.o(xrb.v0(i, this.J0), 76);
            hf0 i0 = xrb.i0(M, M, M, M, 0, o, o);
            rsb g = vsb.g(i, 76);
            trb trbVar = this.J0;
            textView.setBackground(i0);
            vsb.j(textView, i0, null, g, trbVar);
        }
        TextView textView2 = this.n1;
        if (textView2 != null) {
            int i2 = xrb.p7;
            vsb.X(textView2, i2, this.J0);
            int M2 = hl.M(6.0f);
            int o2 = fn2.o(xrb.v0(i2, this.J0), 76);
            hf0 i02 = xrb.i0(M2, M2, M2, M2, 0, o2, o2);
            rsb g2 = vsb.g(i2, 76);
            trb trbVar2 = this.J0;
            textView2.setBackground(i02);
            vsb.j(textView2, i02, null, g2, trbVar2);
        }
        int i3 = xrb.j5;
        hf0 f0 = xrb.f0(fn2.o(xrb.v0(i3, this.J0), 30), 1, -1);
        rsb g3 = vsb.g(i3, 30);
        trb trbVar3 = this.J0;
        ImageView imageView = this.l1;
        vsb.R(imageView, f0, null, g3, trbVar3);
        int v0 = xrb.v0(i3, this.J0);
        gd0 gd0Var = this.m1;
        gd0Var.a(v0);
        gd0Var.b(xrb.v0(i3, this.J0));
        imageView.invalidate();
        int i4 = xrb.Fi;
        vsb.R(this.z1, xrb.f0(fn2.o(xrb.v0(i4, this.J0), 30), 1, -1), null, vsb.g(i4, 30), this.J0);
        int i5 = xrb.m5;
        trb trbVar4 = this.J0;
        TextView textView3 = this.E1;
        vsb.X(textView3, i5, trbVar4);
        int M3 = hl.M(6.0f);
        int o3 = fn2.o(xrb.v0(i4, this.J0), 76);
        vsb.R(textView3, xrb.i0(M3, M3, M3, M3, 0, o3, o3), null, vsb.g(i4, 76), this.J0);
    }

    public final void V0(boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye2.V0(boolean):void");
    }

    @Override
    public final boolean d0(MotionEvent motionEvent) {
        if (motionEvent != null && K0()) {
            int x = (int) motionEvent.getX();
            if (((int) motionEvent.getY()) < this.b.getTop() || x < this.b.getLeft() || x > this.b.getRight()) {
                this.u1.getFragmentView().dispatchTouchEvent(motionEvent);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.l4) {
            lq7.f(this.a).d(new he2(this, (byte) 0));
        }
    }

    @Override
    public final void dismiss() {
        rub rubVar;
        wrb E0;
        boolean z;
        lq7.e().n(this, lq7.l4);
        super.dismiss();
        this.u1.getClass();
        boolean z2 = this.H1;
        boolean z3 = this.t1;
        if (!z2 && this.G1 != z3) {
            rubVar = G0();
        } else {
            rubVar = null;
        }
        if (!this.H1) {
            av1 av1Var = this.r1;
            TLRPC.WallPaper wallPaper = av1Var.g;
            if (wallPaper == null) {
                wallPaper = this.p1;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            if (rubVar == null) {
                z = true;
            } else {
                z = false;
            }
            av1Var.q(this.s1, wallPaper2, z, Boolean.valueOf(z3), false);
        }
        if (this.G1 != z3) {
            if (xrb.I.o() == z3) {
                E0 = xrb.I;
            } else {
                E0 = E0(z3);
            }
            if (this.c2) {
                T0(E0);
            } else {
                xrb.t(E0, false, z3);
            }
        }
        this.c2 = false;
        S0(rubVar);
    }

    @Override
    public final void e0(float f) {
        oi5 oi5Var = this.N1;
        if (oi5Var != null) {
            oi5Var.a();
        }
    }

    @Override
    public final void onBackPressed() {
        H0();
    }

    @Override
    public final void onCreate(Bundle bundle) {
        ArrayList arrayList;
        super.onCreate(bundle);
        kf2 e = kf2.e(this.a);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        lq7.e().b(this, lq7.l4);
        this.H1 = false;
        if (e.f.c && (arrayList = e.b) != null && !arrayList.isEmpty()) {
            M0(e.d(7));
        } else {
            L0();
        }
        if (this.u1.i() != null && qia.a1 > 0 && !this.u1.i().self) {
            qia.a1--;
            a.b.getSharedPreferences("mainconfig", 0).edit().putInt("dayNightThemeSwitchHintCount", qia.a1).apply();
            oi5 oi5Var = new oi5(9, this.u1.getResourceProvider(), getContext(), false);
            this.N1 = oi5Var;
            oi5Var.setVisibility(4);
            this.N1.setShowingDuration(5000L);
            this.N1.setBottomOffset(-hl.M(8.0f));
            boolean z = this.G1;
            oi5 oi5Var2 = this.N1;
            if (z) {
                oi5Var2.setText(hl.T2(xd6.a0("ChatThemeDaySwitchTooltip", null, 2131752160, new Object[0])));
            } else {
                oi5Var2.setText(hl.T2(xd6.a0("ChatThemeNightSwitchTooltip", null, 2131752157, new Object[0])));
            }
            hl.e3(new he2(this, (byte) 7), 1500L);
            this.c.addView(this.N1, rwe.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
    }

    @Override
    public final void q0() {
        int v0;
        super.q0();
        I0();
        try {
            if (Build.VERSION.SDK_INT >= 30 && this.G0 == -1 && this.H0 != (v0 = xrb.v0(xrb.i5, this.J0))) {
                this.H0 = v0;
                boolean z = false;
                hl.p3(this, v0, false, null);
                if (hl.B(v0) > 0.721d) {
                    z = true;
                }
                hl.j3(this, z);
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void z(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.i5));
    }
}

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
public final class xe2 extends nx0 implements ap7 {
    public static final int f2 = 0;
    public final se2 A1;
    public final View B1;
    public final hn C1;
    public final hn D1;
    public final TextView E1;
    public we2 F1;
    public boolean G1;
    public boolean H1;
    public boolean I1;
    public int J1;
    public jtb K1;
    public float L1;
    public ValueAnimator M1;
    public kh5 N1;
    public boolean O1;
    public nz3 P1;
    public e Q1;
    public s12 R1;
    public st S1;
    public hn T1;
    public boolean U1;
    public fn2 V1;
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
    public final ve2 q1;
    public final av1 r1;
    public final nz3 s1;
    public final boolean t1;
    public final cv1 u1;
    public final l99 v1;
    public final a66 w1;
    public final pl4 x1;
    public final j49 y1;
    public final fi1 z1;

    public xe2(cv1 cv1Var, av1 av1Var) {
        super(1, (kqb) av1Var, (Context) cv1Var.getParentActivity(), true);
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
        this.t1 = pqb.I.o();
        ve2 ve2Var = new ve2(this.a, cv1Var.a(), av1Var, 0);
        this.q1 = ve2Var;
        this.p0 = false;
        this.c0 = false;
        this.w0 = false;
        if (Build.VERSION.SDK_INT >= 30) {
            this.G0 = -1;
            int i = pqb.i5;
            this.H0 = pqb.v0(i, this.J0);
            gl.p3(this, pqb.v0(i, this.J0), false, null);
            if (gl.B(this.H0) > 0.721d) {
                z = true;
            } else {
                z = false;
            }
            gl.j3(this, z);
        } else {
            L(pqb.i5);
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.O = frameLayout;
        TextView textView = new TextView(getContext());
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setText(sc6.M0(2131745371, null));
        me4.w(textView, pqb.j5, this.J0, 1, 20.0f);
        textView.setPadding(gl.M(12.0f), gl.M(6.0f), gl.M(12.0f), gl.M(8.0f));
        ImageView imageView = new ImageView(getContext());
        this.l1 = imageView;
        int M = gl.M(10.0f);
        imageView.setPadding(M, M, M, M);
        gd0 gd0Var = new gd0(false);
        this.m1 = gd0Var;
        imageView.setImageDrawable(gd0Var);
        imageView.setOnClickListener(new ie2(this, (byte) 1));
        frameLayout.addView(imageView, que.d(44, 44.0f, 8388659, 4.0f, -2.0f, 62.0f, 12.0f));
        frameLayout.addView(textView, que.d(-1, -2.0f, 8388659, 44.0f, 0.0f, 62.0f, 0.0f));
        int i2 = pqb.Fi;
        int v0 = pqb.v0(i2, this.J0);
        int M2 = gl.M(28.0f);
        j49 j49Var = new j49(2131624237, M2, M2, false, null);
        this.y1 = j49Var;
        this.G1 = !pqb.I.o();
        P0(pqb.I.o(), false);
        j49Var.E(true);
        j49Var.h = true;
        this.d2 = v0;
        j49Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
        fi1 fi1Var = new fi1((byte) 1, getContext(), this);
        this.z1 = fi1Var;
        fi1Var.setAnimation(j49Var);
        fi1Var.setScaleType(ImageView.ScaleType.CENTER);
        fi1Var.setOnClickListener(new ie2(this, (byte) 2));
        frameLayout.addView(fi1Var, que.d(44, 44.0f, 8388661, 0.0f, -2.0f, 7.0f, 0.0f));
        this.A1 = new b66(getContext());
        l99 l99Var = new l99(getContext(), null);
        this.v1 = l99Var;
        l99Var.setAdapter(ve2Var);
        l99Var.setDrawSelection(false);
        l99Var.setClipChildren(false);
        l99Var.setClipToPadding(false);
        l99Var.setHasFixedSize(true);
        l99Var.setItemAnimator(null);
        l99Var.setNestedScrollingEnabled(false);
        getContext();
        a66 a66Var = new a66(0, false);
        this.w1 = a66Var;
        l99Var.setLayoutManager(a66Var);
        l99Var.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        l99Var.setOnItemClickListener(new u(this, (byte) 12));
        l99Var.setOnScrollListener(new y(this, (byte) 26));
        pl4 pl4Var = new pl4(getContext(), this.J0);
        this.x1 = pl4Var;
        pl4Var.setViewType(14);
        pl4Var.setVisibility(0);
        frameLayout.addView(pl4Var, que.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        frameLayout.addView(l99Var, que.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        this.B1 = view;
        int M3 = gl.M(6.0f);
        int v02 = pqb.v0(i2, this.J0);
        int i3 = pqb.Hi;
        int v03 = pqb.v0(i3, this.J0);
        Drawable i0 = pqb.i0(M3, M3, M3, M3, v02, v03, v03);
        jrb M4 = nrb.M(i2);
        jrb M5 = nrb.M(i3);
        kqb kqbVar = this.J0;
        view.setBackground(i0);
        nrb.j(view, i0, M4, M5, kqbVar);
        view.setOnClickListener(new ie2(this, (byte) 3));
        frameLayout.addView(view, que.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(getContext());
        this.E1 = textView2;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        textView2.setLines(1);
        textView2.setSingleLine(true);
        if (this.p1 == null) {
            textView2.setText(sc6.M0(2131752095, null));
        } else {
            textView2.setText(sc6.M0(2131752097, null));
        }
        textView2.setTextSize(1, 15.0f);
        textView2.setOnClickListener(new g6(this, (byte) 4));
        frameLayout.addView(textView2, que.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        hn hnVar = new hn(getContext(), true, true, true);
        this.C1 = hnVar;
        hnVar.getDrawable().q(true);
        hnVar.n = false;
        hnVar.setGravity(17);
        int i4 = pqb.Ji;
        nrb.U(hnVar, i4, this.J0);
        hnVar.setTextSize(gl.M(15.0f));
        hnVar.setTypeface(gl.o());
        frameLayout.addView(hnVar, que.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        hn hnVar2 = new hn(getContext(), true, true, true);
        this.D1 = hnVar2;
        hnVar2.getDrawable().q(true);
        hnVar2.n = false;
        hnVar2.setGravity(17);
        nrb.U(hnVar2, i4, this.J0);
        hnVar2.setTextSize(gl.M(12.0f));
        hnVar2.setAlpha(0.0f);
        hnVar2.setTranslationY(gl.M(11.0f));
        frameLayout.addView(hnVar2, que.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        if (this.p1 != null) {
            TextView textView3 = new TextView(getContext());
            this.n1 = textView3;
            textView3.setEllipsize(truncateAt);
            textView3.setGravity(17);
            textView3.setLines(1);
            textView3.setSingleLine(true);
            textView3.setText(sc6.M0(2131745804, null));
            textView3.setTextSize(1, 15.0f);
            textView3.setOnClickListener(new ub1(this, cv1Var, (byte) 20));
            frameLayout.addView(textView3, que.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
            TextView textView4 = new TextView(getContext());
            this.o1 = textView4;
            textView4.setEllipsize(truncateAt);
            textView4.setGravity(17);
            textView4.setLines(1);
            textView4.setSingleLine(true);
            if (cv1Var.h() != null) {
                str = cec.k(cv1Var.h(), true);
            } else {
                TLRPC.Chat chat = cv1Var.e;
                if (chat != null) {
                    str = chat.title;
                } else {
                    str = "";
                }
            }
            textView4.setText(sc6.a0("ChatThemeApplyHint", null, 2131752163, str));
            textView4.setTextSize(1, 15.0f);
            frameLayout.addView(textView4, que.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
        }
        U0();
        V0(false);
    }

    public static oqb E0(boolean z) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (pqb.O0(string) != null && !pqb.O0(string).o()) {
            str = string;
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (pqb.O0(string2) != null && pqb.O0(string2).o()) {
            str2 = string2;
        }
        if (z) {
            return pqb.O0(str2);
        }
        return pqb.O0(str);
    }

    public static void S0(jtb jtbVar) {
        if (jtbVar == null) {
            return;
        }
        float width = jtbVar.getWidth() / 2.0f;
        float max = Math.max(width, jtbVar.getWidth() - width);
        float max2 = Math.max(0.0f, jtbVar.getHeight() - 0.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(jtbVar, jtb.x, 0.0f, ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f);
        ofFloat.setDuration(450L);
        ofFloat.setInterpolator(nt3.e);
        ofFloat.addListener(new lb1(jtbVar, (byte) 25));
        ofFloat.start();
    }

    @Override
    public final void A(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.i5));
    }

    public final void F0(boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xe2.F0(boolean):void");
    }

    public final defpackage.jtb G0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xe2.G0():jtb");
    }

    public final void H0() {
        if (K0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.J0, getContext());
            String M0 = sc6.M0(2131752153, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = sc6.M0(2131752154, null);
            alertDialog$Builder.j(sc6.M0(2131752156, null), new ed(this) {
                public final xe2 b;

                {
                    this.b = this;
                }

                @Override
                public final void w(hd hdVar2, int i) {
                    byte b = r2;
                    xe2 xe2Var = this.b;
                    switch (b) {
                        case 0:
                            xe2Var.F0(false);
                            return;
                        default:
                            xe2Var.dismiss();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(sc6.M0(2131752155, null), new ed(this) {
                public final xe2 b;

                {
                    this.b = this;
                }

                @Override
                public final void w(hd hdVar2, int i) {
                    byte b = r2;
                    xe2 xe2Var = this.b;
                    switch (b) {
                        case 0:
                            xe2Var.F0(false);
                            return;
                        default:
                            xe2Var.dismiss();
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
            int v0 = pqb.v0(pqb.Fi, this.J0);
            j49 j49Var = this.y1;
            if (j49Var != null && v0 != this.d2) {
                this.d2 = v0;
                j49Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            }
            gd0 gd0Var = this.m1;
            if (gd0Var != null) {
                int i = pqb.j5;
                gd0Var.a(pqb.v0(i, this.J0));
                gd0Var.b(pqb.v0(i, this.J0));
                ImageView imageView = this.l1;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
            int v02 = pqb.v0(pqb.h5, this.J0);
            if (v02 != this.e2) {
                this.e2 = v02;
                s0(v02);
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final void J0() {
        TLRPC.WallPaper wallPaper;
        if (!this.J && !this.H1) {
            pqb.b = false;
            if (K0()) {
                wallPaper = null;
            } else {
                wallPaper = this.r1.g;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            nz3 nz3Var = this.F1.a;
            boolean z = nz3Var.a;
            boolean z2 = this.G1;
            av1 av1Var = this.r1;
            if (z) {
                av1Var.q(null, wallPaper2, false, Boolean.valueOf(z2), true);
            } else {
                av1Var.q(nz3Var, wallPaper2, false, Boolean.valueOf(z2), true);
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
            ve2 ve2Var = this.q1;
            if (ve2Var != null && ve2Var.d != null) {
                for (int i = 0; i < ve2Var.d.size(); i++) {
                    ((we2) ve2Var.d.get(i)).c = this.G1 ? 1 : 0;
                }
                ve2Var.f();
            }
        }
    }

    public final boolean K0() {
        srb srbVar;
        if (this.F1 == null) {
            return false;
        }
        nz3 nz3Var = this.P1;
        srb srbVar2 = null;
        if (nz3Var != null) {
            srbVar = nz3Var.c;
        } else {
            srbVar = null;
        }
        if (srbVar == null) {
            srbVar = srb.d("❌");
        }
        nz3 nz3Var2 = this.F1.a;
        if (nz3Var2 != null) {
            srbVar2 = nz3Var2.c;
        }
        if (srbVar2 == null) {
            srbVar2 = srb.d("❌");
        }
        return !srb.a(srbVar, srbVar2);
    }

    public final void L0() {
        ArrayList arrayList;
        if (!this.U1) {
            jf2 e = jf2.e(this.a);
            if (e.f.c && (arrayList = e.b) != null && !arrayList.isEmpty()) {
                return;
            }
            boolean z = true;
            this.U1 = true;
            if (e.f.c) {
                e.o(new te2(this, e), false);
                return;
            }
            ue2 ue2Var = new ue2(this, e);
            long currentTimeMillis = System.currentTimeMillis();
            if2 if2Var = e.f;
            if (currentTimeMillis - if2Var.b <= 7200000) {
                z = false;
            }
            if (((ArrayList) if2Var.d) != null && if2Var.c && !z) {
                return;
            }
            TL_account.Tl_getUniqueGiftChatThemes tl_getUniqueGiftChatThemes = new TL_account.Tl_getUniqueGiftChatThemes();
            if2 if2Var2 = e.f;
            tl_getUniqueGiftChatThemes.offset = (String) if2Var2.e;
            tl_getUniqueGiftChatThemes.hash = if2Var2.a;
            tl_getUniqueGiftChatThemes.limit = 50;
            ConnectionsManager connectionsManager = e.getConnectionsManager();
            dp3 dp3Var = jf2.s;
            Objects.requireNonNull(dp3Var);
            connectionsManager.sendRequestTyped(tl_getUniqueGiftChatThemes, new ye2(dp3Var, (byte) 0), new ze2(e, ue2Var, (byte) 0));
        }
    }

    public final void M0(ArrayList arrayList) {
        srb srbVar;
        if (arrayList.isEmpty()) {
            return;
        }
        we2 we2Var = new we2((nz3) arrayList.get(0));
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        if (!this.O1) {
            nz3 nz3Var = this.r1.f;
            this.P1 = nz3Var;
            if (nz3Var != null) {
                nz3Var.k();
            }
        }
        arrayList2.add(0, we2Var);
        if (!this.O1) {
            this.F1 = we2Var;
        }
        nz3 nz3Var2 = this.P1;
        if (nz3Var2 != null) {
            srbVar = nz3Var2.c;
        } else {
            srbVar = null;
        }
        boolean z = false;
        int i = 1;
        while (i < arrayList.size()) {
            nz3 nz3Var3 = (nz3) arrayList.get(i);
            we2 we2Var2 = new we2(nz3Var3);
            nz3Var3.m(this.a);
            we2Var2.c = this.G1 ? 1 : 0;
            if (srb.a(nz3Var3.c, srbVar)) {
                arrayList2.add(1, we2Var2);
                z = true;
            } else {
                arrayList2.add(we2Var2);
            }
            i++;
            z = z;
        }
        nz3 nz3Var4 = this.P1;
        if (nz3Var4 != null && !z) {
            we2 we2Var3 = new we2(nz3Var4);
            nz3Var4.m(this.a);
            we2Var3.c = this.G1 ? 1 : 0;
            arrayList2.add(1, we2Var3);
        }
        ve2 ve2Var = this.q1;
        ve2Var.d = arrayList2;
        ve2Var.f();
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
            nz3 nz3Var = this.F1.a;
            boolean z = nz3Var.a;
            boolean z2 = this.G1;
            av1 av1Var = this.r1;
            if (z) {
                av1Var.q(null, wallPaper2, true, Boolean.valueOf(z2), false);
            } else {
                av1Var.q(nz3Var, wallPaper2, true, Boolean.valueOf(z2), false);
            }
        }
    }

    public final void O0(boolean z) {
        ve2 ve2Var = this.q1;
        ArrayList arrayList = ve2Var.d;
        nz3 nz3Var = this.P1;
        a66 a66Var = this.w1;
        l99 l99Var = this.v1;
        if (nz3Var != null) {
            int i = 0;
            while (true) {
                if (i != arrayList.size()) {
                    if (srb.a(((we2) arrayList.get(i)).a.c, this.P1.c)) {
                        this.F1 = (we2) arrayList.get(i);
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
                ve2Var.E(i);
                if (i > 0 && i < arrayList.size() / 2) {
                    i--;
                }
                int min = Math.min(i, ve2Var.d.size() - 1);
                if (z) {
                    l99Var.B0(min);
                } else {
                    a66Var.g1(min, 0);
                }
            }
        } else {
            this.F1 = (we2) arrayList.get(0);
            ve2Var.E(0);
            if (z) {
                l99Var.B0(0);
            } else {
                a66Var.g1(0, 0);
            }
        }
        N0();
    }

    public final void P0(boolean z, boolean z2) {
        int i;
        if (this.G1 != z) {
            this.G1 = z;
            fi1 fi1Var = this.z1;
            j49 j49Var = this.y1;
            int i2 = 0;
            if (z2) {
                if (z) {
                    i2 = j49Var.e[0];
                }
                j49Var.K(i2);
                if (fi1Var != null) {
                    fi1Var.d();
                    return;
                }
                return;
            }
            if (z) {
                i = j49Var.e[0] - 1;
            } else {
                i = 0;
            }
            j49Var.I(i, false, true);
            j49Var.K(i);
            if (fi1Var != null) {
                fi1Var.invalidate();
            }
        }
    }

    public final void Q0(boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xe2.Q0(boolean):void");
    }

    public final void R0(ftb ftbVar) {
        ?? obj = new Object();
        obj.a = true;
        cv1 cv1Var = this.u1;
        ftbVar.a.a = cv1Var.getResourceProvider();
        ftbVar.r1 = new re2(this);
        obj.c = new jc((byte) 24);
        obj.d = new ge2(this, (byte) 5);
        obj.b = new ge2(this, (byte) 6);
        obj.e = true;
        this.Q1 = ftbVar;
        cv1Var.showAsSheet(ftbVar, obj);
    }

    @Override
    public final ArrayList S() {
        ke2 ke2Var = new ke2(this);
        ArrayList arrayList = new ArrayList();
        if (this.u1.w7) {
            e eVar = this.Q1;
            if (eVar instanceof ftb) {
                arrayList.addAll(((ftb) eVar).T0());
                return arrayList;
            }
        }
        s12 s12Var = this.R1;
        if (s12Var != null) {
            arrayList.addAll(s12Var.S());
        }
        int i = 0;
        arrayList.add(new prb((View) null, 32, (Class[]) null, (Paint) null, new Drawable[]{this.s0}, ke2Var, pqb.h5));
        int i2 = pqb.Fi;
        View view = this.B1;
        arrayList.add(new prb(view, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i2));
        arrayList.add(new prb(view, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Hi));
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((prb) obj).n = this.r1;
        }
        return arrayList;
    }

    public final void T0(oqb oqbVar) {
        if (oqbVar != null && oqbVar != pqb.I) {
            this.b2 = true;
            try {
                ep7.e().k(ep7.w4, oqbVar, Boolean.FALSE, null, -1);
            } finally {
                this.b2 = false;
            }
        }
    }

    public final void U0() {
        TextView textView = this.o1;
        if (textView != null) {
            nrb.X(textView, pqb.p5, this.J0);
            int M = gl.M(6.0f);
            int i = pqb.Fi;
            int o = en2.o(pqb.v0(i, this.J0), 76);
            hf0 i0 = pqb.i0(M, M, M, M, 0, o, o);
            jrb g = nrb.g(i, 76);
            kqb kqbVar = this.J0;
            textView.setBackground(i0);
            nrb.j(textView, i0, null, g, kqbVar);
        }
        TextView textView2 = this.n1;
        if (textView2 != null) {
            int i2 = pqb.p7;
            nrb.X(textView2, i2, this.J0);
            int M2 = gl.M(6.0f);
            int o2 = en2.o(pqb.v0(i2, this.J0), 76);
            hf0 i02 = pqb.i0(M2, M2, M2, M2, 0, o2, o2);
            jrb g2 = nrb.g(i2, 76);
            kqb kqbVar2 = this.J0;
            textView2.setBackground(i02);
            nrb.j(textView2, i02, null, g2, kqbVar2);
        }
        int i3 = pqb.j5;
        hf0 f0 = pqb.f0(en2.o(pqb.v0(i3, this.J0), 30), 1, -1);
        jrb g3 = nrb.g(i3, 30);
        kqb kqbVar3 = this.J0;
        ImageView imageView = this.l1;
        nrb.R(imageView, f0, null, g3, kqbVar3);
        int v0 = pqb.v0(i3, this.J0);
        gd0 gd0Var = this.m1;
        gd0Var.a(v0);
        gd0Var.b(pqb.v0(i3, this.J0));
        imageView.invalidate();
        int i4 = pqb.Fi;
        nrb.R(this.z1, pqb.f0(en2.o(pqb.v0(i4, this.J0), 30), 1, -1), null, nrb.g(i4, 30), this.J0);
        int i5 = pqb.m5;
        kqb kqbVar4 = this.J0;
        TextView textView3 = this.E1;
        nrb.X(textView3, i5, kqbVar4);
        int M3 = gl.M(6.0f);
        int o3 = en2.o(pqb.v0(i4, this.J0), 76);
        nrb.R(textView3, pqb.i0(M3, M3, M3, M3, 0, o3, o3), null, nrb.g(i4, 76), this.J0);
    }

    public final void V0(boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xe2.V0(boolean):void");
    }

    @Override
    public final boolean c0(MotionEvent motionEvent) {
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
    public final void d0(float f) {
        kh5 kh5Var = this.N1;
        if (kh5Var != null) {
            kh5Var.a();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.l4) {
            ep7.f(this.a).d(new ge2(this, (byte) 0));
        }
    }

    @Override
    public final void dismiss() {
        jtb jtbVar;
        oqb E0;
        boolean z;
        ep7.e().n(this, ep7.l4);
        super.dismiss();
        this.u1.getClass();
        boolean z2 = this.H1;
        boolean z3 = this.t1;
        if (!z2 && this.G1 != z3) {
            jtbVar = G0();
        } else {
            jtbVar = null;
        }
        if (!this.H1) {
            av1 av1Var = this.r1;
            TLRPC.WallPaper wallPaper = av1Var.g;
            if (wallPaper == null) {
                wallPaper = this.p1;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            if (jtbVar == null) {
                z = true;
            } else {
                z = false;
            }
            av1Var.q(this.s1, wallPaper2, z, Boolean.valueOf(z3), false);
        }
        if (this.G1 != z3) {
            if (pqb.I.o() == z3) {
                E0 = pqb.I;
            } else {
                E0 = E0(z3);
            }
            if (this.c2) {
                T0(E0);
            } else {
                pqb.t(E0, false, z3);
            }
        }
        this.c2 = false;
        S0(jtbVar);
    }

    @Override
    public final void onBackPressed() {
        H0();
    }

    @Override
    public final void onCreate(Bundle bundle) {
        ArrayList arrayList;
        super.onCreate(bundle);
        jf2 e = jf2.e(this.a);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        ep7.e().b(this, ep7.l4);
        this.H1 = false;
        if (e.f.c && (arrayList = e.b) != null && !arrayList.isEmpty()) {
            M0(e.d(7));
        } else {
            L0();
        }
        if (this.u1.h() != null && kha.a1 > 0 && !this.u1.h().self) {
            kha.a1--;
            a.b.getSharedPreferences("mainconfig", 0).edit().putInt("dayNightThemeSwitchHintCount", kha.a1).apply();
            kh5 kh5Var = new kh5(9, this.u1.getResourceProvider(), getContext(), false);
            this.N1 = kh5Var;
            kh5Var.setVisibility(4);
            this.N1.setShowingDuration(5000L);
            this.N1.setBottomOffset(-gl.M(8.0f));
            boolean z = this.G1;
            kh5 kh5Var2 = this.N1;
            if (z) {
                kh5Var2.setText(gl.T2(sc6.a0("ChatThemeDaySwitchTooltip", null, 2131752160, new Object[0])));
            } else {
                kh5Var2.setText(gl.T2(sc6.a0("ChatThemeNightSwitchTooltip", null, 2131752157, new Object[0])));
            }
            gl.e3(new ge2(this, (byte) 7), 1500L);
            this.c.addView(this.N1, que.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
    }

    @Override
    public final void p0() {
        int v0;
        super.p0();
        I0();
        try {
            if (Build.VERSION.SDK_INT >= 30 && this.G0 == -1 && this.H0 != (v0 = pqb.v0(pqb.i5, this.J0))) {
                this.H0 = v0;
                boolean z = false;
                gl.p3(this, v0, false, null);
                if (gl.B(v0) > 0.721d) {
                    z = true;
                }
                gl.j3(this, z);
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}

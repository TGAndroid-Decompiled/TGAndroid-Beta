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
public final class yh2 extends jz0 implements r18 {
    public static final int e2 = 0;
    public final View A1;
    public final ko B1;
    public final ko C1;
    public final TextView D1;
    public xh2 E1;
    public boolean F1;
    public boolean G1;
    public boolean H1;
    public int I1;
    public l9c J1;
    public float K1;
    public ValueAnimator L1;
    public qr5 M1;
    public boolean N1;
    public a54 O1;
    public e P1;
    public d42 Q1;
    public gfa R1;
    public ko S1;
    public boolean T1;
    public mq2 U1;
    public boolean V1;
    public boolean W1;
    public TL_stories.TL_premium_boostsStatus X1;
    public float Y1;
    public ValueAnimator Z1;
    public boolean a2;
    public boolean b2;
    public int c2;
    public int d2;
    public final ImageView k1;
    public final af0 l1;
    public final TextView m1;
    public final TextView n1;
    public TLRPC.WallPaper o1;
    public final wh2 p1;
    public final xw1 q1;
    public final a54 r1;
    public final boolean s1;
    public final zw1 t1;
    public final bn9 u1;
    public final ug6 v1;
    public final js4 w1;
    public final bi9 x1;
    public final ik1 y1;
    public final th2 z1;

    public yh2(zw1 zw1Var, xw1 xw1Var) {
        super(1, (f6c) xw1Var, (Context) zw1Var.getParentActivity(), true);
        String str;
        boolean z;
        this.I1 = -1;
        this.V1 = false;
        this.W1 = false;
        this.Y1 = 0.0f;
        this.t1 = zw1Var;
        this.q1 = xw1Var;
        this.r1 = xw1Var.f;
        this.o1 = xw1Var.g;
        this.s1 = j6c.I.o();
        wh2 wh2Var = new wh2(this.a, zw1Var.a(), xw1Var, 0);
        this.p1 = wh2Var;
        this.q0 = false;
        this.e0 = false;
        this.x0 = false;
        if (Build.VERSION.SDK_INT >= 30) {
            this.H0 = -1;
            int i = j6c.c5;
            this.I0 = j6c.u0(i, this.K0);
            cm.r3(this, j6c.u0(i, this.K0), false, null);
            if (cm.B(this.I0) > 0.721d) {
                z = true;
            } else {
                z = false;
            }
            cm.l3(this, z);
        } else {
            G(j6c.c5);
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.Q = frameLayout;
        TextView textView = new TextView(getContext());
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setText(on6.M0(2131745249, null));
        nk4.w(textView, j6c.d5, this.K0, 1, 20.0f);
        textView.setPadding(cm.M(12.0f), cm.M(6.0f), cm.M(12.0f), cm.M(8.0f));
        ImageView imageView = new ImageView(getContext());
        this.k1 = imageView;
        int M = cm.M(10.0f);
        imageView.setPadding(M, M, M, M);
        af0 af0Var = new af0(false);
        this.l1 = af0Var;
        imageView.setImageDrawable(af0Var);
        imageView.setOnClickListener(new jh2(this, (byte) 1));
        frameLayout.addView(imageView, zdf.d(44, 44.0f, 8388659, 4.0f, -2.0f, 62.0f, 12.0f));
        frameLayout.addView(textView, zdf.d(-1, -2.0f, 8388659, 44.0f, 0.0f, 62.0f, 0.0f));
        int i2 = j6c.xi;
        int u0 = j6c.u0(i2, this.K0);
        int M2 = cm.M(28.0f);
        bi9 bi9Var = new bi9(2131624251, M2, M2, false, null);
        this.x1 = bi9Var;
        this.F1 = !j6c.I.o();
        J0(j6c.I.o(), false);
        bi9Var.F(true);
        bi9Var.h = true;
        this.c2 = u0;
        bi9Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        ik1 ik1Var = new ik1((byte) 1, getContext(), this);
        this.y1 = ik1Var;
        ik1Var.setAnimation(bi9Var);
        ik1Var.setScaleType(ImageView.ScaleType.CENTER);
        ik1Var.setOnClickListener(new jh2(this, (byte) 2));
        frameLayout.addView(ik1Var, zdf.d(44, 44.0f, 8388661, 0.0f, -2.0f, 7.0f, 0.0f));
        this.z1 = new vg6(getContext());
        bn9 bn9Var = new bn9(getContext(), null);
        this.u1 = bn9Var;
        bn9Var.setAdapter(wh2Var);
        bn9Var.setDrawSelection(false);
        bn9Var.setClipChildren(false);
        bn9Var.setClipToPadding(false);
        bn9Var.setHasFixedSize(true);
        bn9Var.setItemAnimator(null);
        bn9Var.setNestedScrollingEnabled(false);
        getContext();
        ug6 ug6Var = new ug6(0, false);
        this.v1 = ug6Var;
        bn9Var.setLayoutManager(ug6Var);
        bn9Var.setPadding(cm.M(12.0f), 0, cm.M(12.0f), 0);
        bn9Var.setOnItemClickListener(new t(this, (byte) 12));
        bn9Var.setOnScrollListener(new x(this, (byte) 27));
        js4 js4Var = new js4(getContext(), this.K0);
        this.w1 = js4Var;
        js4Var.setViewType(14);
        js4Var.setVisibility(0);
        frameLayout.addView(js4Var, zdf.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        frameLayout.addView(bn9Var, zdf.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        this.A1 = view;
        int M3 = cm.M(6.0f);
        int u02 = j6c.u0(i2, this.K0);
        int i3 = j6c.zi;
        int u03 = j6c.u0(i3, this.K0);
        Drawable g0 = j6c.g0(M3, M3, M3, M3, u02, u03, u03);
        i7c M4 = m7c.M(i2);
        i7c M5 = m7c.M(i3);
        f6c f6cVar = this.K0;
        view.setBackground(g0);
        m7c.j(view, g0, M4, M5, f6cVar);
        view.setOnClickListener(new jh2(this, (byte) 3));
        frameLayout.addView(view, zdf.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(getContext());
        this.D1 = textView2;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        textView2.setLines(1);
        textView2.setSingleLine(true);
        if (this.o1 == null) {
            textView2.setText(on6.M0(2131752097, null));
        } else {
            textView2.setText(on6.M0(2131752099, null));
        }
        textView2.setTextSize(1, 15.0f);
        textView2.setOnClickListener(new h6(this, (byte) 4));
        frameLayout.addView(textView2, zdf.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        ko koVar = new ko(getContext(), true, true, true);
        this.B1 = koVar;
        koVar.getDrawable().q(true);
        koVar.n = false;
        koVar.setGravity(17);
        int i4 = j6c.Bi;
        m7c.U(koVar, i4, this.K0);
        koVar.setTextSize(cm.M(15.0f));
        koVar.setTypeface(cm.o());
        frameLayout.addView(koVar, zdf.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        ko koVar2 = new ko(getContext(), true, true, true);
        this.C1 = koVar2;
        koVar2.getDrawable().q(true);
        koVar2.n = false;
        koVar2.setGravity(17);
        m7c.U(koVar2, i4, this.K0);
        koVar2.setTextSize(cm.M(12.0f));
        koVar2.setAlpha(0.0f);
        koVar2.setTranslationY(cm.M(11.0f));
        frameLayout.addView(koVar2, zdf.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        if (this.o1 != null) {
            TextView textView3 = new TextView(getContext());
            this.m1 = textView3;
            textView3.setEllipsize(truncateAt);
            textView3.setGravity(17);
            textView3.setLines(1);
            textView3.setSingleLine(true);
            textView3.setText(on6.M0(2131745688, null));
            textView3.setTextSize(1, 15.0f);
            textView3.setOnClickListener(new wd1(this, zw1Var, (byte) 20));
            frameLayout.addView(textView3, zdf.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
            TextView textView4 = new TextView(getContext());
            this.n1 = textView4;
            textView4.setEllipsize(truncateAt);
            textView4.setGravity(17);
            textView4.setLines(1);
            textView4.setSingleLine(true);
            if (zw1Var.j() != null) {
                str = muc.k(zw1Var.j(), true);
            } else {
                TLRPC.Chat chat = zw1Var.e;
                if (chat != null) {
                    str = chat.title;
                } else {
                    str = "";
                }
            }
            textView4.setText(on6.a0("ChatThemeApplyHint", null, 2131752165, str));
            textView4.setTextSize(1, 15.0f);
            frameLayout.addView(textView4, zdf.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
        }
        O0();
        P0(false);
    }

    public static void M0(l9c l9cVar) {
        if (l9cVar == null) {
            return;
        }
        float width = l9cVar.getWidth() / 2.0f;
        float max = Math.max(width, l9cVar.getWidth() - width);
        float max2 = Math.max(0.0f, l9cVar.getHeight() - 0.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(l9cVar, l9c.x, 0.0f, ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f);
        ofFloat.setDuration(450L);
        ofFloat.setInterpolator(ry3.e);
        ofFloat.addListener(new fa1(l9cVar, (byte) 28));
        ofFloat.start();
    }

    public static i6c x0(boolean z) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (j6c.O0(string) != null && !j6c.O0(string).o()) {
            str = string;
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (j6c.O0(string2) != null && j6c.O0(string2).o()) {
            str2 = string2;
        }
        if (z) {
            return j6c.O0(str2);
        }
        return j6c.O0(str);
    }

    public final defpackage.l9c A0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yh2.A0():l9c");
    }

    public final void B0() {
        if (E0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
            String M0 = on6.M0(2131752155, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            eeVar.X = on6.M0(2131752156, null);
            alertDialog$Builder.j(on6.M0(2131752158, null), new wd(this) {
                public final yh2 b;

                {
                    this.b = this;
                }

                @Override
                public final void p(ee eeVar2, int i) {
                    byte b = r2;
                    yh2 yh2Var = this.b;
                    switch (b) {
                        case 0:
                            yh2Var.y0(false);
                            return;
                        default:
                            yh2Var.dismiss();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(on6.M0(2131752157, null), new wd(this) {
                public final yh2 b;

                {
                    this.b = this;
                }

                @Override
                public final void p(ee eeVar2, int i) {
                    byte b = r2;
                    yh2 yh2Var = this.b;
                    switch (b) {
                        case 0:
                            yh2Var.y0(false);
                            return;
                        default:
                            yh2Var.dismiss();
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
            int u0 = j6c.u0(j6c.xi, this.K0);
            bi9 bi9Var = this.x1;
            if (bi9Var != null && u0 != this.c2) {
                this.c2 = u0;
                bi9Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
            }
            af0 af0Var = this.l1;
            if (af0Var != null) {
                int i = j6c.d5;
                af0Var.a(j6c.u0(i, this.K0));
                af0Var.b(j6c.u0(i, this.K0));
                ImageView imageView = this.k1;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
            int u02 = j6c.u0(j6c.b5, this.K0);
            if (u02 != this.d2) {
                this.d2 = u02;
                n0(u02);
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void D0() {
        TLRPC.WallPaper wallPaper;
        if (!this.L && !this.G1) {
            j6c.b = false;
            if (E0()) {
                wallPaper = null;
            } else {
                wallPaper = this.q1.g;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            a54 a54Var = this.E1.a;
            boolean z = a54Var.a;
            boolean z2 = this.F1;
            xw1 xw1Var = this.q1;
            if (z) {
                xw1Var.r(null, wallPaper2, false, Boolean.valueOf(z2), true);
            } else {
                xw1Var.r(a54Var, wallPaper2, false, Boolean.valueOf(z2), true);
            }
            d42 d42Var = this.Q1;
            if (d42Var != null) {
                b52 b52Var = d42Var.A1;
                if (b52Var != null) {
                    boolean z3 = this.F1;
                    i01 i01Var = b52Var.P;
                    ((ArrayList) i01Var.e).clear();
                    WallpapersListActivity.I0((ArrayList) i01Var.e, z3);
                    i01Var.f();
                }
                this.Q1.N();
            }
            wh2 wh2Var = this.p1;
            if (wh2Var != null && wh2Var.d != null) {
                for (int i = 0; i < wh2Var.d.size(); i++) {
                    ((xh2) wh2Var.d.get(i)).c = this.F1 ? 1 : 0;
                }
                wh2Var.f();
            }
        }
    }

    public final boolean E0() {
        r7c r7cVar;
        if (this.E1 == null) {
            return false;
        }
        a54 a54Var = this.O1;
        r7c r7cVar2 = null;
        if (a54Var != null) {
            r7cVar = a54Var.c;
        } else {
            r7cVar = null;
        }
        if (r7cVar == null) {
            r7cVar = r7c.d("❌");
        }
        a54 a54Var2 = this.E1.a;
        if (a54Var2 != null) {
            r7cVar2 = a54Var2.c;
        }
        if (r7cVar2 == null) {
            r7cVar2 = r7c.d("❌");
        }
        return !r7c.a(r7cVar, r7cVar2);
    }

    public final void F0() {
        ArrayList arrayList;
        if (!this.T1) {
            ki2 e = ki2.e(this.a);
            if (e.f.c && (arrayList = e.b) != null && !arrayList.isEmpty()) {
                return;
            }
            boolean z = true;
            this.T1 = true;
            if (e.f.c) {
                e.o(new uh2(this, e), false);
                return;
            }
            vh2 vh2Var = new vh2(this, e);
            long currentTimeMillis = System.currentTimeMillis();
            ji2 ji2Var = e.f;
            if (currentTimeMillis - ji2Var.b <= 7200000) {
                z = false;
            }
            if (((ArrayList) ji2Var.d) != null && ji2Var.c && !z) {
                return;
            }
            TL_account.Tl_getUniqueGiftChatThemes tl_getUniqueGiftChatThemes = new TL_account.Tl_getUniqueGiftChatThemes();
            ji2 ji2Var2 = e.f;
            tl_getUniqueGiftChatThemes.offset = (String) ji2Var2.e;
            tl_getUniqueGiftChatThemes.hash = ji2Var2.a;
            tl_getUniqueGiftChatThemes.limit = 50;
            ConnectionsManager connectionsManager = e.getConnectionsManager();
            iu3 iu3Var = ki2.s;
            Objects.requireNonNull(iu3Var);
            connectionsManager.sendRequestTyped(tl_getUniqueGiftChatThemes, new zh2(iu3Var, (byte) 0), new ai2(e, vh2Var, (byte) 0));
        }
    }

    public final void G0(ArrayList arrayList) {
        r7c r7cVar;
        if (arrayList.isEmpty()) {
            return;
        }
        xh2 xh2Var = new xh2((a54) arrayList.get(0));
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        if (!this.N1) {
            a54 a54Var = this.q1.f;
            this.O1 = a54Var;
            if (a54Var != null) {
                a54Var.k();
            }
        }
        arrayList2.add(0, xh2Var);
        if (!this.N1) {
            this.E1 = xh2Var;
        }
        a54 a54Var2 = this.O1;
        if (a54Var2 != null) {
            r7cVar = a54Var2.c;
        } else {
            r7cVar = null;
        }
        boolean z = false;
        int i = 1;
        while (i < arrayList.size()) {
            a54 a54Var3 = (a54) arrayList.get(i);
            xh2 xh2Var2 = new xh2(a54Var3);
            a54Var3.m(this.a);
            xh2Var2.c = this.F1 ? 1 : 0;
            if (r7c.a(a54Var3.c, r7cVar)) {
                arrayList2.add(1, xh2Var2);
                z = true;
            } else {
                arrayList2.add(xh2Var2);
            }
            i++;
            z = z;
        }
        a54 a54Var4 = this.O1;
        if (a54Var4 != null && !z) {
            xh2 xh2Var3 = new xh2(a54Var4);
            a54Var4.m(this.a);
            xh2Var3.c = this.F1 ? 1 : 0;
            arrayList2.add(1, xh2Var3);
        }
        wh2 wh2Var = this.p1;
        wh2Var.d = arrayList2;
        wh2Var.f();
        this.y1.setVisibility(0);
        if (!this.N1) {
            I0(false);
            this.u1.animate().alpha(1.0f).setDuration(150L).start();
        }
        this.N1 = true;
        P0(true);
    }

    public final void H0() {
        TLRPC.WallPaper wallPaper;
        if (!this.L && !this.G1) {
            this.H1 = false;
            this.t1.getClass();
            if (E0()) {
                wallPaper = null;
            } else {
                wallPaper = this.o1;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            a54 a54Var = this.E1.a;
            boolean z = a54Var.a;
            boolean z2 = this.F1;
            xw1 xw1Var = this.q1;
            if (z) {
                xw1Var.r(null, wallPaper2, true, Boolean.valueOf(z2), false);
            } else {
                xw1Var.r(a54Var, wallPaper2, true, Boolean.valueOf(z2), false);
            }
        }
    }

    public final void I0(boolean z) {
        wh2 wh2Var = this.p1;
        ArrayList arrayList = wh2Var.d;
        a54 a54Var = this.O1;
        ug6 ug6Var = this.v1;
        bn9 bn9Var = this.u1;
        if (a54Var != null) {
            int i = 0;
            while (true) {
                if (i != arrayList.size()) {
                    if (r7c.a(((xh2) arrayList.get(i)).a.c, this.O1.c)) {
                        this.E1 = (xh2) arrayList.get(i);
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
                wh2Var.E(i);
                if (i > 0 && i < arrayList.size() / 2) {
                    i--;
                }
                int min = Math.min(i, wh2Var.d.size() - 1);
                if (z) {
                    bn9Var.E0(min);
                } else {
                    ug6Var.g1(min, 0);
                }
            }
        } else {
            this.E1 = (xh2) arrayList.get(0);
            wh2Var.E(0);
            if (z) {
                bn9Var.E0(0);
            } else {
                ug6Var.g1(0, 0);
            }
        }
        H0();
    }

    public final void J0(boolean z, boolean z2) {
        int i;
        if (this.F1 != z) {
            this.F1 = z;
            ik1 ik1Var = this.y1;
            bi9 bi9Var = this.x1;
            int i2 = 0;
            if (z2) {
                if (z) {
                    i2 = bi9Var.e[0];
                }
                bi9Var.L(i2);
                if (ik1Var != null) {
                    ik1Var.d();
                    return;
                }
                return;
            }
            if (z) {
                i = bi9Var.e[0] - 1;
            } else {
                i = 0;
            }
            bi9Var.J(i, false, true);
            bi9Var.L(i);
            if (ik1Var != null) {
                ik1Var.invalidate();
            }
        }
    }

    public final void K0(boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yh2.K0(boolean):void");
    }

    public final void L0(f9c f9cVar) {
        ?? obj = new Object();
        obj.a = true;
        zw1 zw1Var = this.t1;
        f9cVar.a.a = zw1Var.getResourceProvider();
        f9cVar.u1 = new sh2(this);
        obj.c = new vc((byte) 24);
        obj.d = new hh2(this, (byte) 5);
        obj.b = new hh2(this, (byte) 6);
        obj.e = true;
        this.P1 = f9cVar;
        zw1Var.showAsSheet(f9cVar, obj);
    }

    @Override
    public final ArrayList N() {
        lh2 lh2Var = new lh2(this);
        ArrayList arrayList = new ArrayList();
        if (this.t1.z7) {
            e eVar = this.P1;
            if (eVar instanceof f9c) {
                arrayList.addAll(((f9c) eVar).c1());
                return arrayList;
            }
        }
        d42 d42Var = this.Q1;
        if (d42Var != null) {
            arrayList.addAll(d42Var.h());
        }
        int i = 0;
        arrayList.add(new o7c((View) null, 32, (Class[]) null, (Paint) null, new Drawable[]{this.t0}, lh2Var, j6c.b5));
        int i2 = j6c.xi;
        View view = this.A1;
        arrayList.add(new o7c(view, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i2));
        arrayList.add(new o7c(view, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.zi));
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((o7c) obj).n = this.q1;
        }
        return arrayList;
    }

    public final void N0(i6c i6cVar) {
        if (i6cVar != null && i6cVar != j6c.I) {
            this.a2 = true;
            try {
                v18.e().k(v18.y4, i6cVar, Boolean.FALSE, null, -1);
            } finally {
                this.a2 = false;
            }
        }
    }

    public final void O0() {
        TextView textView = this.n1;
        if (textView != null) {
            m7c.X(textView, j6c.j5, this.K0);
            int M = cm.M(6.0f);
            int i = j6c.xi;
            int o = lq2.o(j6c.u0(i, this.K0), 76);
            w2a g0 = j6c.g0(M, M, M, M, 0, o, o);
            i7c g = m7c.g(i, 76);
            f6c f6cVar = this.K0;
            textView.setBackground(g0);
            m7c.j(textView, g0, null, g, f6cVar);
        }
        TextView textView2 = this.m1;
        if (textView2 != null) {
            int i2 = j6c.j7;
            m7c.X(textView2, i2, this.K0);
            int M2 = cm.M(6.0f);
            int o2 = lq2.o(j6c.u0(i2, this.K0), 76);
            w2a g02 = j6c.g0(M2, M2, M2, M2, 0, o2, o2);
            i7c g2 = m7c.g(i2, 76);
            f6c f6cVar2 = this.K0;
            textView2.setBackground(g02);
            m7c.j(textView2, g02, null, g2, f6cVar2);
        }
        int i3 = j6c.d5;
        w2a c0 = j6c.c0(lq2.o(j6c.u0(i3, this.K0), 30), 1, -1);
        i7c g3 = m7c.g(i3, 30);
        f6c f6cVar3 = this.K0;
        ImageView imageView = this.k1;
        m7c.R(imageView, c0, null, g3, f6cVar3);
        int u0 = j6c.u0(i3, this.K0);
        af0 af0Var = this.l1;
        af0Var.a(u0);
        af0Var.b(j6c.u0(i3, this.K0));
        imageView.invalidate();
        int i4 = j6c.xi;
        m7c.R(this.y1, j6c.c0(lq2.o(j6c.u0(i4, this.K0), 30), 1, -1), null, m7c.g(i4, 30), this.K0);
        int i5 = j6c.g5;
        f6c f6cVar4 = this.K0;
        TextView textView3 = this.D1;
        m7c.X(textView3, i5, f6cVar4);
        int M3 = cm.M(6.0f);
        int o3 = lq2.o(j6c.u0(i4, this.K0), 76);
        m7c.R(textView3, j6c.g0(M3, M3, M3, M3, 0, o3, o3), null, m7c.g(i4, 76), this.K0);
    }

    public final void P0(boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yh2.P0(boolean):void");
    }

    @Override
    public final boolean Y(MotionEvent motionEvent) {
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
    public final void Z(float f) {
        qr5 qr5Var = this.M1;
        if (qr5Var != null) {
            qr5Var.a();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.n4) {
            v18.f(this.a).d(new hh2(this, (byte) 0));
        }
    }

    @Override
    public final void dismiss() {
        l9c l9cVar;
        i6c x0;
        boolean z;
        v18.e().n(this, v18.n4);
        super.dismiss();
        this.t1.getClass();
        boolean z2 = this.G1;
        boolean z3 = this.s1;
        if (!z2 && this.F1 != z3) {
            l9cVar = A0();
        } else {
            l9cVar = null;
        }
        if (!this.G1) {
            xw1 xw1Var = this.q1;
            TLRPC.WallPaper wallPaper = xw1Var.g;
            if (wallPaper == null) {
                wallPaper = this.o1;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            if (l9cVar == null) {
                z = true;
            } else {
                z = false;
            }
            xw1Var.r(this.r1, wallPaper2, z, Boolean.valueOf(z3), false);
        }
        if (this.F1 != z3) {
            if (j6c.I.o() == z3) {
                x0 = j6c.I;
            } else {
                x0 = x0(z3);
            }
            if (this.b2) {
                N0(x0);
            } else {
                j6c.q(x0, false, z3);
            }
        }
        this.b2 = false;
        M0(l9cVar);
    }

    @Override
    public final void k0() {
        int u0;
        super.k0();
        C0();
        try {
            if (Build.VERSION.SDK_INT >= 30 && this.H0 == -1 && this.I0 != (u0 = j6c.u0(j6c.c5, this.K0))) {
                this.I0 = u0;
                boolean z = false;
                cm.r3(this, u0, false, null);
                if (cm.B(u0) > 0.721d) {
                    z = true;
                }
                cm.l3(this, z);
            }
        } catch (Exception e) {
            pj4.g(e, true);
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
        ki2 e = ki2.e(this.a);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        v18.e().b(this, v18.n4);
        this.G1 = false;
        if (e.f.c && (arrayList = e.b) != null && !arrayList.isEmpty()) {
            G0(e.d(7));
        } else {
            F0();
        }
        if (this.t1.j() != null && hwa.a1 > 0 && !this.t1.j().self) {
            hwa.a1--;
            a.b.getSharedPreferences("mainconfig", 0).edit().putInt("dayNightThemeSwitchHintCount", hwa.a1).apply();
            qr5 qr5Var = new qr5(9, this.t1.getResourceProvider(), getContext(), false);
            this.M1 = qr5Var;
            qr5Var.setVisibility(4);
            this.M1.setShowingDuration(5000L);
            this.M1.setBottomOffset(-cm.M(8.0f));
            boolean z = this.F1;
            qr5 qr5Var2 = this.M1;
            if (z) {
                qr5Var2.setText(cm.V2(on6.a0("ChatThemeDaySwitchTooltip", null, 2131752162, new Object[0])));
            } else {
                qr5Var2.setText(cm.V2(on6.a0("ChatThemeNightSwitchTooltip", null, 2131752159, new Object[0])));
            }
            cm.g3(new hh2(this, (byte) 7), 1500L);
            this.c.addView(this.M1, zdf.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
    }

    @Override
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.c5));
    }

    public final void y0(boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yh2.y0(boolean):void");
    }
}

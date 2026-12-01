package defpackage;

import android.app.Activity;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class ygc extends zy0 implements kr7 {
    public final byte O1;
    public final zl7 P1;
    public final yl7 Q1;
    public final iv8 R1;
    public final xl7 S1;
    public final qh2 T1;
    public final or0 U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public final HashSet X1;
    public final ArrayList Y1;
    public final ArrayList Z1;
    public final ArrayList a2;
    public final HashMap b2;
    public final ArrayList c2;
    public final LinkedHashMap d2;
    public String e2;
    public j7a f2;
    public int g2;
    public final ArrayList h2;
    public boolean i2;
    public float j2;
    public wh2 k2;
    public final apa l2;
    public int m2;
    public w85 n2;
    public final HashSet o2;
    public ohc p2;

    public ygc(Activity activity, int i, c73 c73Var) {
        super(activity, null, true, false, c73Var);
        this.V1 = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.W1 = arrayList;
        HashSet hashSet = new HashSet();
        this.X1 = hashSet;
        this.Y1 = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.Z1 = arrayList2;
        this.a2 = new ArrayList();
        this.b2 = new HashMap();
        this.c2 = new ArrayList();
        this.d2 = new LinkedHashMap();
        this.g2 = gl.M(120.0f);
        this.h2 = new ArrayList();
        this.i2 = false;
        this.l2 = new apa(this, (byte) 12);
        this.m2 = -1;
        this.o2 = new HashSet();
        this.a = i;
        int i2 = etb.h5;
        I(i2);
        this.r = false;
        this.O1 = (byte) 4;
        j7a j7aVar = this.f2;
        if (j7aVar != null) {
            j7aVar.y = true;
        }
        xl7 xl7Var = new xl7(getContext(), c73Var, (byte) 1);
        this.S1 = xl7Var;
        xl7Var.setOnCloseClickListener(new sgc(this, (byte) 10));
        xl7Var.setText(E0());
        xl7Var.setCloseImageVisible(false);
        xl7Var.f.c(false, 0.0f);
        this.k2 = new wh2(this, (byte) 4);
        yl7 yl7Var = new yl7(this, getContext(), c73Var, (byte) 1);
        this.Q1 = yl7Var;
        cub.h(i2, c73Var, yl7Var);
        yl7Var.setOnSearchTextChange(new tgc(this, (byte) 1));
        hashSet.isEmpty();
        yl7Var.b.r(ue6.M0(2131745554, null), false);
        iv8 iv8Var = new iv8((byte) 16, getContext(), this);
        this.R1 = iv8Var;
        ViewGroup viewGroup = this.b;
        int i3 = this.s0;
        viewGroup.addView(xl7Var, 0, vxe.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.s0;
        viewGroup2.addView(yl7Var, vxe.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.s0;
        viewGroup3.addView(iv8Var, vxe.f(1.0f, -1, 55, i5, 0, i5, 0));
        or0 or0Var = new or0(getContext(), c73Var, (ub9) null);
        this.U1 = or0Var;
        or0Var.setClickable(true);
        or0Var.setOrientation(1);
        or0Var.setPadding(gl.M(10.0f), gl.M(10.0f), gl.M(10.0f), gl.M(10.0f));
        cub.h(i2, c73Var, or0Var);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(gl.M(12.0f), gl.M(4.0f), gl.M(12.0f), gl.M(4.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i6 = etb.i6;
        rf0 Y = etb.Y(etb.v0(i6, this.H0), 6, 6);
        ytb M = cub.M(i6);
        linearLayout.setBackground(Y);
        cub.j(linearLayout, Y, null, M, c73Var);
        qh2 qh2Var = new qh2(24, c73Var, activity);
        this.T1 = qh2Var;
        qh2Var.b(etb.Fi, etb.j7, etb.k7);
        qh2Var.setDrawUnchecked(true);
        qh2Var.a(false, false);
        qh2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(qh2Var, vxe.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        cub.X(textView, etb.j5, c73Var);
        et2.q(14.0f, 1, 2131751782, textView, null);
        linearLayout.addView(textView, vxe.t(-2, -2, 16, 9, 0, 0, 0));
        g4f.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new View.OnClickListener(this) {
            public final ygc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                qh2 qh2Var2;
                byte b = r2;
                ygc ygcVar = this.b;
                boolean z = true;
                switch (b) {
                    case 0:
                        ygcVar.T1.a(!qh2Var2.a.q, true);
                        return;
                    default:
                        byte b2 = ygcVar.O1;
                        ArrayList arrayList3 = ygcVar.h2;
                        HashSet hashSet2 = ygcVar.X1;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b2 == 0 || b2 == 2 || b2 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : ygcVar.d2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                gl.u1(ygcVar.Q1.getEditText());
                                if (b2 != 1) {
                                    if (b2 == 4) {
                                        ohc ohcVar = ygcVar.p2;
                                        if (ohcVar != null) {
                                            qh2 qh2Var3 = ygcVar.T1;
                                            ohcVar.a(Boolean.valueOf((qh2Var3 == null || !qh2Var3.a.q) ? false : false), hashSet2);
                                            ygcVar.p2 = null;
                                        }
                                        ygcVar.dismiss();
                                        return;
                                    }
                                    List d = zn0.d(zn0.c(arrayList4.size(), arrayList3));
                                    if (arrayList4.size() == 1) {
                                        long j = ((TLRPC.User) arrayList4.get(0)).id;
                                        if (rgc.b(j)) {
                                            m00.v(ue6.a0(null, null, 2131743387, bh3.s(j)), new p31(ygcVar.c, ygcVar.H0), 2131624012, 36);
                                            return;
                                        }
                                        m05 m05Var = new m05(ygcVar.getContext(), ygcVar.a, j, d, new tgc(ygcVar, (byte) 0));
                                        m05Var.V0(false);
                                        m05Var.show();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        or0Var.addView(linearLayout, vxe.t(-2, -2, 17, 0, 0, 0, 8));
        zl7 zl7Var = new zl7(this, getContext(), c73Var, (byte) 1);
        this.P1 = zl7Var;
        or0Var.setAlpha(0.0f);
        or0Var.setVisibility(8);
        zl7Var.setOnClickListener(new View.OnClickListener(this) {
            public final ygc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                qh2 qh2Var2;
                byte b = r2;
                ygc ygcVar = this.b;
                boolean z = true;
                switch (b) {
                    case 0:
                        ygcVar.T1.a(!qh2Var2.a.q, true);
                        return;
                    default:
                        byte b2 = ygcVar.O1;
                        ArrayList arrayList3 = ygcVar.h2;
                        HashSet hashSet2 = ygcVar.X1;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b2 == 0 || b2 == 2 || b2 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : ygcVar.d2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                gl.u1(ygcVar.Q1.getEditText());
                                if (b2 != 1) {
                                    if (b2 == 4) {
                                        ohc ohcVar = ygcVar.p2;
                                        if (ohcVar != null) {
                                            qh2 qh2Var3 = ygcVar.T1;
                                            ohcVar.a(Boolean.valueOf((qh2Var3 == null || !qh2Var3.a.q) ? false : false), hashSet2);
                                            ygcVar.p2 = null;
                                        }
                                        ygcVar.dismiss();
                                        return;
                                    }
                                    List d = zn0.d(zn0.c(arrayList4.size(), arrayList3));
                                    if (arrayList4.size() == 1) {
                                        long j = ((TLRPC.User) arrayList4.get(0)).id;
                                        if (rgc.b(j)) {
                                            m00.v(ue6.a0(null, null, 2131743387, bh3.s(j)), new p31(ygcVar.c, ygcVar.H0), 2131624012, 36);
                                            return;
                                        }
                                        m05 m05Var = new m05(ygcVar.getContext(), ygcVar.a, j, d, new tgc(ygcVar, (byte) 0));
                                        m05Var.V0(false);
                                        m05Var.show();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        or0Var.addView(zl7Var, vxe.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i7 = this.s0;
        viewGroup4.addView(or0Var, vxe.f(-2.0f, -1, 87, i7, 0, i7, 0));
        FrameLayout frameLayout = new FrameLayout(getContext());
        ViewGroup viewGroup5 = this.b;
        int i8 = this.s0;
        viewGroup5.addView(frameLayout, vxe.f(300.0f, -1, 87, i8, 0, i8, gl.M(68.0f)));
        j7a j7aVar2 = this.f2;
        ub9 ub9Var = this.j1;
        j7aVar2.n = arrayList;
        j7aVar2.f = ub9Var;
        int i9 = this.s0;
        ub9Var.setPadding(i9, 0, i9, gl.M(60.0f));
        this.j1.j(new x5b(this, (byte) 7));
        this.j1.setOnItemClickListener(new xgc(this, c73Var, i));
        this.j1.setOnItemLongClickListener(new xgc(this));
        fd3 fd3Var = new fd3();
        fd3Var.n(350L);
        fd3Var.o(q53.h);
        fd3Var.C = false;
        fd3Var.m = false;
        this.j1.setItemAnimator(fd3Var);
        this.j1.i(new jr(this, (byte) 10));
        yl7Var.setText("");
        yl7Var.d.b(false);
        yl7Var.b(false, hashSet, new sgc(this, (byte) 11), null);
        xl7Var.setText(E0());
        vy0 vy0Var = this.k1;
        if (vy0Var != null) {
            vy0Var.setTitle(E0());
        }
        Z0(false);
        X0(false);
        if (arrayList2.isEmpty()) {
            arrayList2.addAll(nv6.d0(this.a).j1);
        }
        b1(false, true);
    }

    @Override
    public final tb9 B0(ub9 ub9Var) {
        j7a j7aVar = new j7a(this.H0, getContext(), false);
        this.f2 = j7aVar;
        j7aVar.s = true;
        return j7aVar;
    }

    @Override
    public final CharSequence E0() {
        byte b = this.O1;
        if (b != 0) {
            if (b != 1) {
                if (b != 2) {
                    if (b != 4) {
                        return ue6.M0(2131749363, null);
                    }
                    return ue6.M0(2131743067, null);
                }
            } else {
                return ue6.M0(2131749370, null);
            }
        }
        return ue6.M0(2131749364, null);
    }

    @Override
    public final void F() {
        super.F();
        gl.r(this.l2);
    }

    @Override
    public final void H0(Canvas canvas, int i) {
        float max = Math.max(i, gl.m - gl.M(8.0f)) + gl.M(8.0f);
        xl7 xl7Var = this.S1;
        xl7Var.setTranslationY(max);
        float translationY = xl7Var.getTranslationY() + xl7Var.getMeasuredHeight();
        yl7 yl7Var = this.Q1;
        yl7Var.setTranslationY(translationY);
        float translationY2 = yl7Var.getTranslationY() + yl7Var.getMeasuredHeight();
        iv8 iv8Var = this.R1;
        iv8Var.setTranslationY(translationY2);
        int measuredHeight = yl7Var.getMeasuredHeight() + xl7Var.getMeasuredHeight();
        this.j1.setTranslationY((iv8Var.getMeasuredHeight() + measuredHeight) - gl.M(8.0f));
    }

    public final void T0() {
        byte b;
        if (this.X1.isEmpty() && (b = this.O1) != 1 && b != 2 && b != 4) {
            if (this.i2) {
                this.i2 = false;
                gl.e3(new sgc(this, (byte) 4), 10L);
            }
        } else if (!this.i2) {
            this.i2 = true;
            gl.e3(new sgc(this, (byte) 3), 10L);
        }
    }

    public final void U0() {
        if (!TextUtils.isEmpty(this.e2)) {
            this.e2 = null;
            this.Q1.setText("");
            gl.r(this.l2);
            a1(true, true);
        }
    }

    public final i7a V0(i7a i7aVar) {
        TLRPC.User user = i7aVar.c;
        if (this.O1 == 4) {
            if (user == null) {
                return i7aVar;
            }
            final long j = user.id;
            ?? r2 = new View.OnClickListener(this) {
                public final ygc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    long j2 = j;
                    ygc ygcVar = this.b;
                    switch (b) {
                        case 0:
                            HashSet hashSet = ygcVar.X1;
                            hashSet.add(Long.valueOf(j2));
                            ohc ohcVar = ygcVar.p2;
                            if (ohcVar != null) {
                                ohcVar.a(Boolean.FALSE, hashSet);
                                ygcVar.p2 = null;
                            }
                            ygcVar.dismiss();
                            return;
                        default:
                            HashSet hashSet2 = ygcVar.X1;
                            hashSet2.add(Long.valueOf(j2));
                            ohc ohcVar2 = ygcVar.p2;
                            if (ohcVar2 != null) {
                                ohcVar2.a(Boolean.TRUE, hashSet2);
                                ygcVar.p2 = null;
                            }
                            ygcVar.dismiss();
                            return;
                    }
                }
            };
            ?? r3 = new View.OnClickListener(this) {
                public final ygc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    long j2 = j;
                    ygc ygcVar = this.b;
                    switch (b) {
                        case 0:
                            HashSet hashSet = ygcVar.X1;
                            hashSet.add(Long.valueOf(j2));
                            ohc ohcVar = ygcVar.p2;
                            if (ohcVar != null) {
                                ohcVar.a(Boolean.FALSE, hashSet);
                                ygcVar.p2 = null;
                            }
                            ygcVar.dismiss();
                            return;
                        default:
                            HashSet hashSet2 = ygcVar.X1;
                            hashSet2.add(Long.valueOf(j2));
                            ohc ohcVar2 = ygcVar.p2;
                            if (ohcVar2 != null) {
                                ohcVar2.a(Boolean.TRUE, hashSet2);
                                ygcVar.p2 = null;
                            }
                            ygcVar.dismiss();
                            return;
                    }
                }
            };
            i7aVar.n = r2;
            i7aVar.o = r3;
            return i7aVar;
        }
        i7aVar.m = new hnb(this, user, (byte) 12);
        return i7aVar;
    }

    @Override
    public final void W(Configuration configuration) {
        a1(false, true);
    }

    public final int W0() {
        if (this.O1 == 4) {
            return Math.max(0, (fg7.s1(this.a).l4.F3.f() - this.o2.size()) - 1);
        }
        return 10;
    }

    public final void X0(boolean z) {
        ArrayList arrayList = this.Y1;
        if (arrayList.isEmpty()) {
            arrayList.addAll(pw2.r(this.a).f0);
            this.b2.putAll(pw2.r(this.a).h0);
            this.c2.addAll(pw2.r(this.a).i0);
            if (z) {
                a1(true, true);
            }
        }
    }

    public final void Y0() {
        String M0;
        if (this.O1 == 4) {
            M0 = ue6.H(',', "UserSelectorLimit", W0());
        } else {
            M0 = ue6.M0(2131753257, null);
        }
        atb atbVar = this.H0;
        px0 px0Var = this.c;
        new p31(px0Var, atbVar).Q(2131623982, 36, M0).k(true);
        try {
            px0Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void Z0(boolean z) {
        zl7 zl7Var = this.P1;
        boolean z2 = false;
        zl7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b = this.O1;
        HashSet hashSet = this.X1;
        if (b == 4) {
            spannableStringBuilder.append((CharSequence) ue6.M0(2131752596, null));
        } else if (hashSet.size() == 0) {
            if (ue6.a0) {
                spannableStringBuilder.append((CharSequence) ue6.M0(2131749455, "GiftPremiumChooseRecipientsBtn"));
                spannableStringBuilder.append((CharSequence) "d").setSpan(this.k2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            } else {
                spannableStringBuilder.append((CharSequence) "d").setSpan(this.k2, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) ue6.M0(2131749455, "GiftPremiumChooseRecipientsBtn"));
            }
        } else {
            spannableStringBuilder.append((CharSequence) ue6.M0(2131749442, "GiftPremiumProceedBtn"));
        }
        zl7Var.c(hashSet.size(), true);
        zl7Var.i(spannableStringBuilder, z, false);
        if (hashSet.size() > 0) {
            z2 = true;
        }
        zl7Var.setEnabled(z2);
    }

    public final void a1(boolean r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ygc.a1(boolean, boolean):void");
    }

    public final void b1(boolean z, boolean z2) {
        int S;
        int S2;
        a1(z, z2);
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ub9 ub9Var = this.j1;
            if (i2 >= ub9Var.getChildCount()) {
                break;
            }
            View childAt = ub9Var.getChildAt(i2);
            if ((childAt instanceof a8a) && (S = RecyclerView.S(childAt)) - 1 >= 0) {
                ArrayList arrayList = this.W1;
                if (S2 < arrayList.size()) {
                    if (i == -1) {
                        i = S;
                    }
                    a8a a8aVar = (a8a) childAt;
                    a8aVar.c(((i7a) arrayList.get(S2)).j, z);
                    a8aVar.i(z, 1.0f);
                    i3 = S;
                }
            }
            i2++;
        }
        if (z) {
            this.f2.l(0, i);
            j7a j7aVar = this.f2;
            j7aVar.l(i3, j7aVar.b() - i3);
        }
        Z0(z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.T2) {
            dismiss();
        } else if (i == or7.N) {
            gl.d3(new sgc(this, (byte) 0));
        } else if (i == or7.S0) {
            gl.d3(new sgc(this, (byte) 7));
        } else if (i == or7.E0) {
            gl.d3(new sgc(this, (byte) 9));
        }
    }

    @Override
    public final void dismiss() {
        gl.u1(this.Q1.getEditText());
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        ub9 ub9Var = this.j1;
        if (ub9Var != null) {
            for (int i = 0; i < ub9Var.getChildCount(); i++) {
                try {
                    ub9Var.getChildAt(i).invalidate();
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        or7.f(this.a).b(this, or7.T2);
        or7.f(this.a).b(this, or7.E0);
        or7.f(this.a).b(this, or7.N);
        or7.f(this.a).b(this, or7.S0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        or7.f(this.a).n(this, or7.T2);
        or7.f(this.a).n(this, or7.E0);
        or7.f(this.a).n(this, or7.N);
        or7.f(this.a).n(this, or7.S0);
    }
}

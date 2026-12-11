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
public final class yjc extends wz0 implements nu7 {
    public final byte O1;
    public final zn7 P1;
    public final yn7 Q1;
    public final ly8 R1;
    public final xn7 S1;
    public final mi2 T1;
    public final ms0 U1;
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
    public daa f2;
    public int g2;
    public final ArrayList h2;
    public boolean i2;
    public float j2;
    public si2 k2;
    public final osa l2;
    public int m2;
    public lb5 n2;
    public final HashSet o2;
    public qkc p2;

    public yjc(Activity activity, int i, d83 d83Var) {
        super(activity, null, true, false, d83Var);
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
        this.g2 = am.M(120.0f);
        this.h2 = new ArrayList();
        this.i2 = false;
        this.l2 = new osa(this, (byte) 10);
        this.m2 = -1;
        this.o2 = new HashSet();
        this.a = i;
        int i2 = jwb.h5;
        H(i2);
        this.r = false;
        this.O1 = (byte) 4;
        daa daaVar = this.f2;
        if (daaVar != null) {
            daaVar.y = true;
        }
        xn7 xn7Var = new xn7(getContext(), d83Var, (byte) 1);
        this.S1 = xn7Var;
        xn7Var.setOnCloseClickListener(new sjc(this, (byte) 10));
        xn7Var.setText(E0());
        xn7Var.setCloseImageVisible(false);
        xn7Var.f.c(false, 0.0f);
        this.k2 = new si2(this, (byte) 4);
        yn7 yn7Var = new yn7(this, getContext(), d83Var, (byte) 1);
        this.Q1 = yn7Var;
        hxb.h(i2, d83Var, yn7Var);
        yn7Var.setOnSearchTextChange(new tjc(this, (byte) 1));
        hashSet.isEmpty();
        yn7Var.b.s(jh6.M0(2131745492, null), false);
        ly8 ly8Var = new ly8((byte) 16, getContext(), this);
        this.R1 = ly8Var;
        ViewGroup viewGroup = this.b;
        int i3 = this.s0;
        viewGroup.addView(xn7Var, 0, b1f.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.s0;
        viewGroup2.addView(yn7Var, b1f.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.s0;
        viewGroup3.addView(ly8Var, b1f.f(1.0f, -1, 55, i5, 0, i5, 0));
        ms0 ms0Var = new ms0(getContext(), d83Var, (ye9) null);
        this.U1 = ms0Var;
        ms0Var.setClickable(true);
        ms0Var.setOrientation(1);
        ms0Var.setPadding(am.M(10.0f), am.M(10.0f), am.M(10.0f), am.M(10.0f));
        hxb.h(i2, d83Var, ms0Var);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(am.M(12.0f), am.M(4.0f), am.M(12.0f), am.M(4.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i6 = jwb.i6;
        pg0 Y = jwb.Y(jwb.w0(i6, this.H0), 6, 6);
        dxb M = hxb.M(i6);
        linearLayout.setBackground(Y);
        hxb.j(linearLayout, Y, null, M, d83Var);
        mi2 mi2Var = new mi2(24, d83Var, activity);
        this.T1 = mi2Var;
        mi2Var.b(jwb.Di, jwb.j7, jwb.k7);
        mi2Var.setDrawUnchecked(true);
        mi2Var.a(false, false);
        mi2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(mi2Var, b1f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        hxb.X(textView, jwb.j5, d83Var);
        ku2.q(14.0f, 1, 2131751784, textView, null);
        linearLayout.addView(textView, b1f.t(-2, -2, 16, 9, 0, 0, 0));
        n7f.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new View.OnClickListener(this) {
            public final yjc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                mi2 mi2Var2;
                byte b = r2;
                yjc yjcVar = this.b;
                boolean z = true;
                switch (b) {
                    case 0:
                        yjcVar.T1.a(!mi2Var2.a.q, true);
                        return;
                    default:
                        byte b2 = yjcVar.O1;
                        ArrayList arrayList3 = yjcVar.h2;
                        HashSet hashSet2 = yjcVar.X1;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b2 == 0 || b2 == 2 || b2 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : yjcVar.d2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                am.w1(yjcVar.Q1.getEditText());
                                if (b2 != 1) {
                                    if (b2 == 4) {
                                        qkc qkcVar = yjcVar.p2;
                                        if (qkcVar != null) {
                                            mi2 mi2Var3 = yjcVar.T1;
                                            qkcVar.a(Boolean.valueOf((mi2Var3 == null || !mi2Var3.a.q) ? false : false), hashSet2);
                                            yjcVar.p2 = null;
                                        }
                                        yjcVar.dismiss();
                                        return;
                                    }
                                    List d = xo0.d(xo0.c(arrayList4.size(), arrayList3));
                                    if (arrayList4.size() == 1) {
                                        long j = ((TLRPC.User) arrayList4.get(0)).id;
                                        if (rjc.b(j)) {
                                            j10.v(jh6.a0(null, null, 2131743316, fi3.s(j)), new m41(yjcVar.c, yjcVar.H0), 2131624012, 36);
                                            return;
                                        }
                                        a35 a35Var = new a35(yjcVar.getContext(), yjcVar.a, j, d, new tjc(yjcVar, (byte) 0));
                                        a35Var.V0(false);
                                        a35Var.show();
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
        ms0Var.addView(linearLayout, b1f.t(-2, -2, 17, 0, 0, 0, 8));
        zn7 zn7Var = new zn7(this, getContext(), d83Var, (byte) 1);
        this.P1 = zn7Var;
        ms0Var.setAlpha(0.0f);
        ms0Var.setVisibility(8);
        zn7Var.setOnClickListener(new View.OnClickListener(this) {
            public final yjc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                mi2 mi2Var2;
                byte b = r2;
                yjc yjcVar = this.b;
                boolean z = true;
                switch (b) {
                    case 0:
                        yjcVar.T1.a(!mi2Var2.a.q, true);
                        return;
                    default:
                        byte b2 = yjcVar.O1;
                        ArrayList arrayList3 = yjcVar.h2;
                        HashSet hashSet2 = yjcVar.X1;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b2 == 0 || b2 == 2 || b2 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : yjcVar.d2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                am.w1(yjcVar.Q1.getEditText());
                                if (b2 != 1) {
                                    if (b2 == 4) {
                                        qkc qkcVar = yjcVar.p2;
                                        if (qkcVar != null) {
                                            mi2 mi2Var3 = yjcVar.T1;
                                            qkcVar.a(Boolean.valueOf((mi2Var3 == null || !mi2Var3.a.q) ? false : false), hashSet2);
                                            yjcVar.p2 = null;
                                        }
                                        yjcVar.dismiss();
                                        return;
                                    }
                                    List d = xo0.d(xo0.c(arrayList4.size(), arrayList3));
                                    if (arrayList4.size() == 1) {
                                        long j = ((TLRPC.User) arrayList4.get(0)).id;
                                        if (rjc.b(j)) {
                                            j10.v(jh6.a0(null, null, 2131743316, fi3.s(j)), new m41(yjcVar.c, yjcVar.H0), 2131624012, 36);
                                            return;
                                        }
                                        a35 a35Var = new a35(yjcVar.getContext(), yjcVar.a, j, d, new tjc(yjcVar, (byte) 0));
                                        a35Var.V0(false);
                                        a35Var.show();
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
        ms0Var.addView(zn7Var, b1f.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i7 = this.s0;
        viewGroup4.addView(ms0Var, b1f.f(-2.0f, -1, 87, i7, 0, i7, 0));
        FrameLayout frameLayout = new FrameLayout(getContext());
        ViewGroup viewGroup5 = this.b;
        int i8 = this.s0;
        viewGroup5.addView(frameLayout, b1f.f(300.0f, -1, 87, i8, 0, i8, am.M(68.0f)));
        daa daaVar2 = this.f2;
        ye9 ye9Var = this.j1;
        daaVar2.n = arrayList;
        daaVar2.f = ye9Var;
        int i9 = this.s0;
        ye9Var.setPadding(i9, 0, i9, am.M(60.0f));
        this.j1.j(new y6b(this, (byte) 9));
        this.j1.setOnItemClickListener(new xjc(this, d83Var, i));
        this.j1.setOnItemLongClickListener(new xjc(this));
        he3 he3Var = new he3();
        he3Var.n(350L);
        he3Var.o(r63.h);
        he3Var.C = false;
        he3Var.m = false;
        this.j1.setItemAnimator(he3Var);
        this.j1.i(new js(this, (byte) 10));
        yn7Var.setText("");
        yn7Var.d.b(false);
        yn7Var.b(false, hashSet, new sjc(this, (byte) 11), null);
        xn7Var.setText(E0());
        sz0 sz0Var = this.k1;
        if (sz0Var != null) {
            sz0Var.setTitle(E0());
        }
        Z0(false);
        X0(false);
        if (arrayList2.isEmpty()) {
            arrayList2.addAll(rx6.d0(this.a).j1);
        }
        b1(false, true);
    }

    @Override
    public final xe9 B0(ye9 ye9Var) {
        daa daaVar = new daa(this.H0, getContext(), false);
        this.f2 = daaVar;
        daaVar.s = true;
        return daaVar;
    }

    @Override
    public final void E() {
        super.E();
        am.r(this.l2);
    }

    @Override
    public final CharSequence E0() {
        byte b = this.O1;
        if (b != 0) {
            if (b != 1) {
                if (b != 2) {
                    if (b != 4) {
                        return jh6.M0(2131749347, null);
                    }
                    return jh6.M0(2131742996, null);
                }
            } else {
                return jh6.M0(2131749354, null);
            }
        }
        return jh6.M0(2131749348, null);
    }

    @Override
    public final void H0(Canvas canvas, int i) {
        float max = Math.max(i, am.m - am.M(8.0f)) + am.M(8.0f);
        xn7 xn7Var = this.S1;
        xn7Var.setTranslationY(max);
        float translationY = xn7Var.getTranslationY() + xn7Var.getMeasuredHeight();
        yn7 yn7Var = this.Q1;
        yn7Var.setTranslationY(translationY);
        float translationY2 = yn7Var.getTranslationY() + yn7Var.getMeasuredHeight();
        ly8 ly8Var = this.R1;
        ly8Var.setTranslationY(translationY2);
        int measuredHeight = yn7Var.getMeasuredHeight() + xn7Var.getMeasuredHeight();
        this.j1.setTranslationY((ly8Var.getMeasuredHeight() + measuredHeight) - am.M(8.0f));
    }

    public final void T0() {
        byte b;
        if (this.X1.isEmpty() && (b = this.O1) != 1 && b != 2 && b != 4) {
            if (this.i2) {
                this.i2 = false;
                am.g3(new sjc(this, (byte) 4), 10L);
            }
        } else if (!this.i2) {
            this.i2 = true;
            am.g3(new sjc(this, (byte) 3), 10L);
        }
    }

    public final void U0() {
        if (!TextUtils.isEmpty(this.e2)) {
            this.e2 = null;
            this.Q1.setText("");
            am.r(this.l2);
            a1(true, true);
        }
    }

    public final caa V0(caa caaVar) {
        TLRPC.User user = caaVar.c;
        if (this.O1 == 4) {
            if (user == null) {
                return caaVar;
            }
            final long j = user.id;
            ?? r2 = new View.OnClickListener(this) {
                public final yjc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    long j2 = j;
                    yjc yjcVar = this.b;
                    switch (b) {
                        case 0:
                            HashSet hashSet = yjcVar.X1;
                            hashSet.add(Long.valueOf(j2));
                            qkc qkcVar = yjcVar.p2;
                            if (qkcVar != null) {
                                qkcVar.a(Boolean.FALSE, hashSet);
                                yjcVar.p2 = null;
                            }
                            yjcVar.dismiss();
                            return;
                        default:
                            HashSet hashSet2 = yjcVar.X1;
                            hashSet2.add(Long.valueOf(j2));
                            qkc qkcVar2 = yjcVar.p2;
                            if (qkcVar2 != null) {
                                qkcVar2.a(Boolean.TRUE, hashSet2);
                                yjcVar.p2 = null;
                            }
                            yjcVar.dismiss();
                            return;
                    }
                }
            };
            ?? r3 = new View.OnClickListener(this) {
                public final yjc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    long j2 = j;
                    yjc yjcVar = this.b;
                    switch (b) {
                        case 0:
                            HashSet hashSet = yjcVar.X1;
                            hashSet.add(Long.valueOf(j2));
                            qkc qkcVar = yjcVar.p2;
                            if (qkcVar != null) {
                                qkcVar.a(Boolean.FALSE, hashSet);
                                yjcVar.p2 = null;
                            }
                            yjcVar.dismiss();
                            return;
                        default:
                            HashSet hashSet2 = yjcVar.X1;
                            hashSet2.add(Long.valueOf(j2));
                            qkc qkcVar2 = yjcVar.p2;
                            if (qkcVar2 != null) {
                                qkcVar2.a(Boolean.TRUE, hashSet2);
                                yjcVar.p2 = null;
                            }
                            yjcVar.dismiss();
                            return;
                    }
                }
            };
            caaVar.n = r2;
            caaVar.o = r3;
            return caaVar;
        }
        caaVar.m = new tib(this, user, (byte) 14);
        return caaVar;
    }

    @Override
    public final void W(Configuration configuration) {
        a1(false, true);
    }

    public final int W0() {
        if (this.O1 == 4) {
            return Math.max(0, (li7.s1(this.a).n4.G3.f() - this.o2.size()) - 1);
        }
        return 10;
    }

    public final void X0(boolean z) {
        ArrayList arrayList = this.Y1;
        if (arrayList.isEmpty()) {
            arrayList.addAll(px2.r(this.a).f0);
            this.b2.putAll(px2.r(this.a).h0);
            this.c2.addAll(px2.r(this.a).i0);
            if (z) {
                a1(true, true);
            }
        }
    }

    public final void Y0() {
        String M0;
        if (this.O1 == 4) {
            M0 = jh6.H(',', "UserSelectorLimit", W0());
        } else {
            M0 = jh6.M0(2131753259, null);
        }
        ewb ewbVar = this.H0;
        my0 my0Var = this.c;
        new m41(my0Var, ewbVar).Q(2131623982, 36, M0).k(true);
        try {
            my0Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void Z0(boolean z) {
        zn7 zn7Var = this.P1;
        boolean z2 = false;
        zn7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b = this.O1;
        HashSet hashSet = this.X1;
        if (b == 4) {
            spannableStringBuilder.append((CharSequence) jh6.M0(2131752598, null));
        } else if (hashSet.size() == 0) {
            if (jh6.a0) {
                spannableStringBuilder.append((CharSequence) jh6.M0(2131749439, "GiftPremiumChooseRecipientsBtn"));
                spannableStringBuilder.append((CharSequence) "d").setSpan(this.k2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            } else {
                spannableStringBuilder.append((CharSequence) "d").setSpan(this.k2, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) jh6.M0(2131749439, "GiftPremiumChooseRecipientsBtn"));
            }
        } else {
            spannableStringBuilder.append((CharSequence) jh6.M0(2131749426, "GiftPremiumProceedBtn"));
        }
        zn7Var.c(hashSet.size(), true);
        zn7Var.i(spannableStringBuilder, z, false);
        if (hashSet.size() > 0) {
            z2 = true;
        }
        zn7Var.setEnabled(z2);
    }

    public final void a1(boolean r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yjc.a1(boolean, boolean):void");
    }

    public final void b1(boolean z, boolean z2) {
        int S;
        int S2;
        a1(z, z2);
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ye9 ye9Var = this.j1;
            if (i2 >= ye9Var.getChildCount()) {
                break;
            }
            View childAt = ye9Var.getChildAt(i2);
            if ((childAt instanceof vaa) && (S = RecyclerView.S(childAt)) - 1 >= 0) {
                ArrayList arrayList = this.W1;
                if (S2 < arrayList.size()) {
                    if (i == -1) {
                        i = S;
                    }
                    vaa vaaVar = (vaa) childAt;
                    vaaVar.c(((caa) arrayList.get(S2)).j, z);
                    vaaVar.i(z, 1.0f);
                    i3 = S;
                }
            }
            i2++;
        }
        if (z) {
            this.f2.m(0, i);
            daa daaVar = this.f2;
            daaVar.m(i3, daaVar.b() - i3);
        }
        Z0(z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.V2) {
            dismiss();
        } else if (i == ru7.N) {
            am.f3(new sjc(this, (byte) 0));
        } else if (i == ru7.U0) {
            am.f3(new sjc(this, (byte) 7));
        } else if (i == ru7.G0) {
            am.f3(new sjc(this, (byte) 9));
        }
    }

    @Override
    public final void dismiss() {
        am.w1(this.Q1.getEditText());
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        ye9 ye9Var = this.j1;
        if (ye9Var != null) {
            for (int i = 0; i < ye9Var.getChildCount(); i++) {
                try {
                    ye9Var.getChildAt(i).invalidate();
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ru7.f(this.a).b(this, ru7.V2);
        ru7.f(this.a).b(this, ru7.G0);
        ru7.f(this.a).b(this, ru7.N);
        ru7.f(this.a).b(this, ru7.U0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ru7.f(this.a).n(this, ru7.V2);
        ru7.f(this.a).n(this, ru7.G0);
        ru7.f(this.a).n(this, ru7.N);
        ru7.f(this.a).n(this, ru7.U0);
    }
}

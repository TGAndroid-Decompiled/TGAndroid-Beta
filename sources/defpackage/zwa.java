package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
public final class zwa extends thc {
    public wwa e;
    public ywa f;
    public ywa[] h;
    public String[] n;
    public String r;
    public byte s;
    public final Runnable w;
    public boolean x;
    public LinearLayout y;

    public zwa(String str) {
        this.h = new ywa[0];
        this.n = new String[0];
        this.w = new vwa(this, (byte) 0);
        this.r = str;
    }

    @Override
    public final void a0(ArrayList arrayList, rhc rhcVar) {
        LinearLayout linearLayout = this.y;
        if (linearLayout == null) {
            linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            linearLayout.setPadding(am.M(21.0f), am.M(16.0f), am.M(21.0f), am.M(13.0f));
            FrameLayout e0 = e0(2131232780, jh6.M0(2131744896, null), jh6.M0(2131744897, null));
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            int i = jwb.q6;
            int w0 = jwb.w0(i, getResourceProvider());
            textView.setTextColor(w0);
            SpannableStringBuilder append = new SpannableStringBuilder(jh6.M0(2131744890, null)).append((CharSequence) " >");
            wo2 wo2Var = new wo2(2131232069, 0);
            wo2Var.a(i);
            wo2Var.c(am.M(16.0f));
            wo2Var.F = am.M(10.0f);
            wo2Var.r = -am.M(4.5f);
            wo2Var.s = am.M(1.0f);
            append.setSpan(wo2Var, append.length() - 1, append.length(), 33);
            textView.setText(append);
            textView.setPadding(am.M(6.75f), am.M(3.0f), am.M(5.0f), am.M(3.0f));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            gradientDrawable.setCornerRadius(am.M(8.0f));
            textView.setBackground(new RippleDrawable(ColorStateList.valueOf(jwb.r1(0.14f, w0)), null, gradientDrawable));
            textView.setOnClickListener(new xwa(this, (byte) 1));
            ((LinearLayout) e0.getChildAt(1)).addView(textView, b1f.s(-2, -2, 3, -6.75f, -1.0f, 0.0f, 0.0f));
            linearLayout.addView(e0(2131232781, jh6.M0(2131744877, null), jh6.M0(2131744898, null)));
            linearLayout.addView(e0(2131232779, jh6.M0(2131744911, null), jh6.M0(2131744899, null)), b1f.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.addView(e0, b1f.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.setBackgroundColor(jwb.w0(jwb.d6, getResourceProvider()));
            this.y = linearLayout;
        }
        arrayList.add(ggc.j(12, linearLayout));
        arrayList.add(ggc.D(null));
        ggc i2 = ggc.i(6, jh6.M0(2131744885, null));
        i2.M(li7.e1().getBoolean("asr_live_text", true));
        arrayList.add(i2);
        arrayList.add(ggc.D(jh6.M0(2131744884, null)));
        rhcVar.V();
        arrayList.add(ggc.u(2, jh6.M0(2131744893, null)));
        ywa ywaVar = this.f;
        if (ywaVar != null) {
            arrayList.add(ggc.j(1, ywaVar));
        }
        int i3 = 0;
        while (true) {
            ywa[] ywaVarArr = this.h;
            if (i3 >= ywaVarArr.length) {
                break;
            }
            ywa ywaVar2 = ywaVarArr[i3];
            if (ywaVar2 != null) {
                arrayList.add(ggc.j(i3 + 100, ywaVar2));
            }
            i3++;
        }
        boolean z = o21.a;
        this.x = DictationAsr.m();
        ywa[] ywaVarArr2 = this.h;
        if (ywaVarArr2.length > 0 && ywaVarArr2[ywaVarArr2.length - 1] != null) {
            ywa ywaVar3 = ywaVarArr2[ywaVarArr2.length - 1];
            if (!ywaVar3.f) {
                ywaVar3.f = true;
                ywaVar3.requestLayout();
                ywaVar3.invalidate();
            }
        }
        if (this.x) {
            ggc e = ggc.e(4, jh6.M0(2131744910, null));
            e.s = true;
            arrayList.add(e);
        }
        ggc e2 = ggc.e(5, jh6.M0(2131744909, null));
        e2.s = true;
        arrayList.add(e2);
        rhcVar.U();
        arrayList.add(ggc.D(null));
        boolean G = DictationAsr.G(this.currentAccount);
        rhcVar.V();
        arrayList.add(ggc.u(3, jh6.M0(2131744854, null)));
        ggc y = ggc.y(10, jh6.M0(2131744852, null));
        y.M(G);
        arrayList.add(y);
        SpannableStringBuilder append2 = new SpannableStringBuilder(jh6.M0(2131744856, null)).append((CharSequence) "  *");
        qs8 qs8Var = ss8.d().f;
        if (qs8Var != null) {
            om omVar = new om(am.M(18.0f), am.M(18.0f), qs8Var);
            omVar.setBounds(0, 0, am.M(18.0f), am.M(18.0f));
            append2.setSpan(new ImageSpan(omVar, 2), append2.length() - 1, append2.length(), 33);
        }
        ggc y2 = ggc.y(11, append2);
        y2.M(!G);
        arrayList.add(y2);
        rhcVar.U();
        arrayList.add(ggc.D(jh6.M0(2131744853, null)));
        ggc i4 = ggc.i(8, "Show Detected Languages");
        i4.M(DictationAsr.L());
        arrayList.add(i4);
        arrayList.add(ggc.D(null));
        ggc i5 = ggc.i(13, jh6.M0(2131744879, null));
        i5.M(DictationAsr.K());
        arrayList.add(i5);
        arrayList.add(ggc.D(jh6.M0(2131744878, null)));
        j0();
    }

    @Override
    public final CharSequence b0() {
        return jh6.M0(2131744880, null);
    }

    @Override
    public final void c0(ggc ggcVar, View view) {
        boolean z;
        uo3[] W;
        boolean z2;
        int i = ggcVar.d;
        if (i != 4) {
            if (i != 5) {
                if (i != 6) {
                    if (i != 8) {
                        if (i != 13) {
                            if (i != 10) {
                                if (i == 11) {
                                    z2 = false;
                                } else {
                                    return;
                                }
                            } else {
                                z2 = true;
                            }
                            if (!z2 && !djc.h(this.currentAccount).p()) {
                                e41 J = m41.b0(this).J(2131624214, am.V2(jh6.M0(2131744855, null)), jh6.M0(2131743134, null), 2750, false, new vwa(this, (byte) 1));
                                i31 i31Var = J.e;
                                if (i31Var instanceof l31) {
                                    ((l31) i31Var).b.setMaxLines(5);
                                }
                                J.j();
                                return;
                            } else if (z2 != DictationAsr.G(this.currentAccount)) {
                                if (djc.h(this.currentAccount).p()) {
                                    li7.e1().edit().putBoolean("asr_local_premium", z2).apply();
                                }
                                for (int i2 = 0; i2 < 4; i2++) {
                                    if (djc.h(i2).o()) {
                                        ru7.f(i2).k(ru7.G1, new Object[0]);
                                    }
                                }
                            } else {
                                return;
                            }
                        } else {
                            boolean K = DictationAsr.K();
                            boolean z3 = !K;
                            if (z3 != DictationAsr.K()) {
                                li7.e1().edit().putBoolean("asr_paragraphs", z3).apply();
                                if (!K && DictationAsr.m()) {
                                    DictationAsr.x(true);
                                }
                                if (K) {
                                    for (uo3 uo3Var : DictationAsr.W()) {
                                        synchronized (uo3Var) {
                                            DictationAsr.f0(uo3Var);
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        li7.e1().edit().putBoolean("asr_show_detected", !DictationAsr.L()).apply();
                    }
                } else {
                    li7.e1().edit().putBoolean("asr_live_text", !li7.e1().getBoolean("asr_live_text", true)).apply();
                }
            } else {
                for (int i3 = 0; i3 < 4; i3++) {
                    if (djc.h(i3).o()) {
                        if (i3 == this.currentAccount) {
                            z = true;
                        } else {
                            z = false;
                        }
                        zk7 a0 = zk7.a0(i3);
                        a0.a.b(new zd7(a0, new ua((byte) 7, this, z), (byte) 23));
                    }
                }
                return;
            }
        } else {
            DictationAsr.r();
        }
        this.a.h3.O(true);
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        ywa ywaVar = new ywa(context, null, jh6.M0(2131744912, null), false, true);
        this.f = ywaVar;
        ywaVar.setOnClickListener(new xwa(this, (byte) 0));
        f0(context);
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        DictationAsr.j(this.w);
        yp3.k();
        g0();
        h0();
        return this.fragmentView;
    }

    @Override
    public final boolean d0(ggc ggcVar, View view) {
        return false;
    }

    public final FrameLayout e0(int i, String str, String str2) {
        Activity parentActivity = getParentActivity();
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        ImageView imageView = new ImageView(parentActivity);
        imageView.setImageResource(i);
        int i2 = jwb.G6;
        imageView.setColorFilter(new PorterDuffColorFilter(jwb.w0(i2, getResourceProvider()), PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, b1f.d(26, 26.0f, 51, -1.0f, 5.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(am.o());
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(jwb.w0(i2, getResourceProvider()));
        textView.setText(str);
        linearLayout.addView(textView);
        hc6 hc6Var = new hc6(parentActivity, getResourceProvider());
        hc6Var.setTextSize(1, 14.0f);
        hc6Var.setTextColor(jwb.w0(jwb.B6, getResourceProvider()));
        hc6Var.setLineSpacing(am.M(1.5f), 1.0f);
        hc6Var.setText(str2);
        linearLayout.addView(hc6Var, b1f.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        frameLayout.addView(linearLayout, b1f.d(-1, -2.0f, 48, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void f0(Context context) {
        boolean z;
        boolean z2;
        String str;
        String[] P = DictationAsr.P();
        this.n = P;
        this.h = new ywa[P.length];
        int i = 0;
        while (i < P.length) {
            uo3 V = DictationAsr.V(P[i]);
            if (i != 0 && DictationAsr.V(P[i - 1]) == V) {
                z = false;
            } else {
                z = true;
            }
            if (i < P.length - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            String t = kp3.t(P[i]);
            ywa[] ywaVarArr = this.h;
            String str2 = P[i];
            if (t != null) {
                str = t;
            } else {
                str = str2;
            }
            Context context2 = context;
            ywa ywaVar = new ywa(context2, str2, str, z, z2);
            ywaVarArr[i] = ywaVar;
            ywaVar.l0 = new zpa(this, ywaVar, (byte) 4);
            ywaVar.m0 = new vwa(this, (byte) 2);
            ywaVar.setOnClickListener(new gx8(this, ywaVar, (byte) 16));
            i++;
            context = context2;
        }
    }

    public final void g0() {
        int i;
        int H1;
        if (this.r != null && this.a != null) {
            int i2 = 0;
            while (true) {
                String[] strArr = this.n;
                if (i2 < strArr.length) {
                    if (qp3.g(strArr[i2], this.r)) {
                        break;
                    }
                    i2++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            if (i2 >= 0 && (H1 = this.a.H1((i = i2 + 100))) >= 0) {
                this.r = null;
                boolean z = this.a.getLayoutManager() instanceof pa6;
                ya yaVar = this.a;
                if (z) {
                    ((pa6) yaVar.getLayoutManager()).g1(H1, am.M(120.0f));
                } else {
                    yaVar.z0(H1);
                }
                am.g3(new jh7(this, i, (byte) 23), 200L);
            }
        }
    }

    @Override
    public final ye9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ewb getResourceProvider() {
        wwa wwaVar = this.e;
        if (wwaVar == null) {
            final ewb resourceProvider = super.getResourceProvider();
            ?? r1 = new ewb() {
                @Override
                public final boolean b() {
                    return jwb.I.o();
                }

                @Override
                public final void c(float f, float f2, int i, int i2) {
                    jwb.q(f, f2, i, i2);
                }

                @Override
                public final ColorFilter d() {
                    return jwb.v3;
                }

                @Override
                public final Paint e(String str) {
                    return jwb.U0(str);
                }

                @Override
                public final boolean f() {
                    return uma.C0;
                }

                @Override
                public final int g(int i) {
                    return j(i);
                }

                @Override
                public final Drawable getDrawable(String str) {
                    return null;
                }

                @Override
                public final boolean h() {
                    return false;
                }

                @Override
                public final int j(int i) {
                    zwa zwaVar = zwa.this;
                    boolean i0 = zwaVar.i0();
                    ewb ewbVar = resourceProvider;
                    if (i0 && i == jwb.N6) {
                        return jwb.w0(jwb.Di, ewbVar);
                    }
                    if (zwaVar.i0() && i == jwb.L6) {
                        return vo2.f(0.28f, jwb.w0(jwb.Di, ewbVar), -1);
                    }
                    return jwb.w0(i, ewbVar);
                }

                @Override
                public final int l(int i) {
                    return j(i);
                }

                @Override
                public final ewb i() {
                    return this;
                }

                @Override
                public final void k(int i, int i2) {
                }
            };
            this.e = r1;
            return r1;
        }
        return wwaVar;
    }

    public final void h0() {
        ya yaVar;
        int H1;
        byte b = this.s;
        if (b != 0 && (yaVar = this.a) != null && (H1 = yaVar.H1(b)) >= 0) {
            this.s = (byte) 0;
            boolean z = this.a.getLayoutManager() instanceof pa6;
            ya yaVar2 = this.a;
            if (z) {
                ((pa6) yaVar2.getLayoutManager()).g1(H1, am.M(120.0f));
            } else {
                yaVar2.z0(H1);
            }
            am.g3(new nx1(this, b, (byte) 5), 200L);
        }
    }

    public final boolean i0() {
        if (am.B(jwb.w0(jwb.d6, super.getResourceProvider())) < 0.5f) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        ywa[] ywaVarArr;
        ywa ywaVar = this.f;
        if (ywaVar != null) {
            ywaVar.e();
        }
        for (ywa ywaVar2 : this.h) {
            if (ywaVar2 != null) {
                ywaVar2.e();
            }
        }
    }

    @Override
    public final void onFragmentDestroy() {
        DictationAsr.e0(this.w);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public zwa() {
        this.h = new ywa[0];
        this.n = new String[0];
        this.w = new vwa(this, (byte) 0);
    }
}

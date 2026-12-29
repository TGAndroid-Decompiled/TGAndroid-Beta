package defpackage;

import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class zh implements ubf {
    public final byte a = 0;
    public final int b;
    public final int c;
    public final int d;
    public final KeyEvent.Callback e;
    public final Object f;
    public final Object g;

    public zh(int i, int i2, kj kjVar, mj mjVar, int i3, lj ljVar) {
        this.b = i;
        this.c = i2;
        this.e = kjVar;
        this.f = mjVar;
        this.d = i3;
        this.g = ljVar;
    }

    @Override
    public final void a(Object obj) {
        int i;
        int i2;
        ?? r5;
        AlertDialog$Builder alertDialog$Builder;
        int i3;
        int i4;
        int i5;
        int M;
        boolean z;
        int i6;
        String str;
        AlertDialog$Builder alertDialog$Builder2;
        t0c t0cVar;
        byte b = this.a;
        Object obj2 = this.g;
        Object obj3 = this.f;
        int i7 = this.d;
        int i8 = this.c;
        int i9 = this.b;
        KeyEvent.Callback callback = this.e;
        switch (b) {
            case 0:
                kj kjVar = (kj) callback;
                mj mjVar = (mj) obj3;
                lj ljVar = (lj) obj2;
                Boolean bool = (Boolean) obj;
                int i10 = i9 % 60;
                int i11 = (i9 - i10) / 60;
                int i12 = i8 % 60;
                int i13 = (i8 - i12) / 60;
                int i14 = 59;
                if (i12 == 0 && i13 > 0) {
                    i13--;
                    i12 = 59;
                }
                if (bool.booleanValue()) {
                    i2 = kjVar.getValue();
                    i = mjVar.getValue();
                } else {
                    i = i7 % 60;
                    i2 = (i7 - i) / 60;
                    if (i2 == 24) {
                        i2--;
                        i = 59;
                    }
                }
                kjVar.setMinValue(i11);
                kjVar.setMaxValue(i13);
                if (i2 > i13) {
                    kjVar.setValue(i13);
                    i2 = i13;
                } else if (i2 < i11) {
                    kjVar.setValue(i11);
                    i2 = i11;
                }
                if (i2 <= i11) {
                    mjVar.setMinValue(i10);
                    if (i11 == i13) {
                        i14 = i12;
                    }
                    mjVar.setMaxValue(i14);
                } else if (i2 >= i13) {
                    if (i11 != i13) {
                        i10 = 0;
                    }
                    mjVar.setMinValue(i10);
                    mjVar.setMaxValue(i12);
                } else if (i11 == i13) {
                    mjVar.setMinValue(i10);
                    mjVar.setMaxValue(i12);
                } else {
                    mjVar.setMinValue(0);
                    mjVar.setMaxValue(59);
                }
                if (i > mjVar.getMaxValue()) {
                    i = mjVar.getMaxValue();
                    mjVar.setValue(i);
                } else if (i < mjVar.getMinValue()) {
                    i = mjVar.getMinValue();
                    mjVar.setValue(i);
                }
                if (!bool.booleanValue()) {
                    kjVar.setValue(i2);
                    mjVar.setValue(i);
                }
                ljVar.invalidate();
                return;
            default:
                final v4b v4bVar = (v4b) callback;
                final a45[] a45VarArr = (a45[]) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                Long l = (Long) obj;
                if (l.longValue() != -99 && l.longValue() != -98) {
                    uka ukaVar = new uka(v4bVar, l, a45VarArr, (byte) 13);
                    if (l.longValue() < 0) {
                        dxb P0 = mk7.w1(v4bVar.a).P0(-l.longValue());
                        if (P0 == null) {
                            ?? tLMethod = new TLMethod();
                            tLMethod.channel = mk7.w1(v4bVar.a).j1(-l.longValue());
                            ConnectionsManager.getInstance(v4bVar.a).sendRequest(tLMethod, new sua(v4bVar, ukaVar, (byte) 3));
                            return;
                        } else if (!P0.stargifts_available) {
                            alertDialog$Builder2 = new AlertDialog$Builder(0, v4bVar.K0, v4bVar.getContext());
                            String M0 = fj6.M0(2131750140, null);
                            ze zeVar = alertDialog$Builder2.a;
                            zeVar.V = M0;
                            zeVar.X = fj6.M0(2131750141, null);
                        }
                    } else if (l.longValue() >= 0) {
                        k2d b2 = mk7.w1(v4bVar.a).b2(l);
                        l2d c2 = mk7.w1(v4bVar.a).c2(l.longValue());
                        if (c2 != null && (t0cVar = c2.disallowed_stargifts) != null && t0cVar.disallow_unique_stargifts) {
                            h50.w(fj6.a0(null, null, 2131743157, gj3.s(l.longValue())), new v41(a45VarArr[0].c, v4bVar.K0), 2131624012, 36);
                            return;
                        } else if (c2 == null && b2 != null) {
                            ?? tLMethod2 = new TLMethod();
                            tLMethod2.id = mk7.w1(v4bVar.a).u1(b2);
                            ConnectionsManager.getInstance(v4bVar.a).sendRequest(tLMethod2, new rv0(v4bVar, a45VarArr, l, ukaVar, (byte) 21));
                            return;
                        }
                    }
                    ukaVar.run();
                    return;
                } else if (i9 < i8) {
                    alertDialog$Builder2 = new AlertDialog$Builder(0, v4bVar.K0, v4bVar.getContext());
                    String M02 = fj6.M0(2131750085, null);
                    ze zeVar2 = alertDialog$Builder2.a;
                    zeVar2.V = M02;
                    zeVar2.X = fj6.G(Math.max(1, i7), "Gift2ExportTONUnlocksAlertText", new Object[0]);
                } else {
                    if (l.longValue() == -98) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, v4bVar.K0, v4bVar.getContext());
                        String M03 = fj6.M0(2131749982, null);
                        ze zeVar3 = alertDialog$Builder3.a;
                        zeVar3.V = M03;
                        zeVar3.X = fj6.M0(2131749981, null);
                        String A = c.F(v4bVar.a).A();
                        LinearLayout linearLayout = new LinearLayout(v4bVar.getContext());
                        linearLayout.setOrientation(1);
                        if (!TextUtils.isEmpty(A)) {
                            TextView textView = new TextView(v4bVar.getContext());
                            textView.setTypeface(nm.r1("fonts/rmono.ttf"));
                            textView.setTextSize(1, 16.5f);
                            textView.setLetterSpacing(0.01818182f);
                            textView.setLineSpacing(nm.M(23.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
                            textView.setIncludeFontPadding(false);
                            textView.setGravity(17);
                            textView.setPadding(0, nm.M(14.0f), 0, nm.M(14.0f));
                            int i15 = yle.d5;
                            int u0 = yle.u0(i15, v4bVar.K0);
                            i3 = 3;
                            ShapeDrawable Z = yle.Z(nm.M(20.0f), yle.q1(0.045f, u0));
                            wme K = ane.K(0.045f, i15);
                            ule uleVar = v4bVar.K0;
                            textView.setBackground(Z);
                            ane.j(textView, Z, K, null, uleVar);
                            int u02 = yle.u0(yle.l5, v4bVar.K0);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            int length = (A.length() + 3) / 4;
                            for (int i16 = 0; i16 < length; i16++) {
                                if (i16 > 0) {
                                    if (i16 % 4 == 0) {
                                        str = "\n";
                                    } else {
                                        str = " ";
                                    }
                                    spannableStringBuilder.append((CharSequence) str);
                                }
                                int length2 = spannableStringBuilder.length();
                                int i17 = i16 << 2;
                                spannableStringBuilder.append((CharSequence) A, i17, Math.min(A.length(), i17 + 4));
                                if (((i16 / 4) + (i16 % 4)) % 2 == 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    i6 = u0;
                                } else {
                                    i6 = u02;
                                }
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(i6), length2, spannableStringBuilder.length(), 33);
                            }
                            textView.setText(spannableStringBuilder);
                            linearLayout.addView(textView, euh.k(20.0f, 0.0f, 20.0f, 14.0f, -1, -2));
                        } else {
                            i3 = 3;
                        }
                        TextView textView2 = new TextView(v4bVar.getContext());
                        textView2.setTextSize(1, 15.0f);
                        ane.X(textView2, yle.d5, v4bVar.K0);
                        y69.p(textView2, 17, null, 2131749986);
                        linearLayout.addView(textView2, euh.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(v4bVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        int i18 = yle.l5;
                        v4bVar.Y0(linearLayout2, 2131232375, 14, i18, fj6.M0(2131745018, null), true);
                        v4bVar.Y0(linearLayout2, 2131231967, 15, yle.xi, fj6.M0(2131742603, null), true);
                        v4bVar.Y0(linearLayout2, 2131231840, 14, i18, fj6.M0(2131742578, null), false);
                        linearLayout.addView(linearLayout2, euh.t(-2, -2, 1, 0, 7, 0, 3));
                        v4bVar.B3 = true;
                        oi2 oi2Var = new oi2(1, v4bVar.K0, v4bVar.getContext());
                        int i19 = yle.c6;
                        qw9 d0 = yle.d0(yle.u0(i19, v4bVar.K0), 7, nm.M(12.0f));
                        wme M2 = ane.M(i19);
                        ule uleVar2 = v4bVar.K0;
                        oi2Var.setBackground(d0);
                        ane.j(oi2Var, d0, null, M2, uleVar2);
                        oi2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) oi2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        if (fj6.a0) {
                            i4 = 5;
                        } else {
                            i4 = i3;
                        }
                        layoutParams.gravity = i4 | 16;
                        oi2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        oi2Var.e(fj6.M0(2131750016, null), "", true, false, false);
                        if (fj6.a0) {
                            i5 = nm.M(4.0f);
                        } else {
                            i5 = 0;
                        }
                        int M3 = nm.M(12.0f);
                        if (fj6.a0) {
                            M = 0;
                        } else {
                            M = nm.M(4.0f);
                        }
                        oi2Var.setPadding(i5, M3, M, nm.M(12.0f));
                        oi2Var.setOnClickListener(new rz8(v4bVar, oi2Var, (byte) 21));
                        linearLayout.addView(oi2Var, euh.k(8.0f, 4.0f, 8.0f, 0.0f, -1, -2));
                        alertDialog$Builder3.n(linearLayout);
                        zeVar3.K = (byte) 20;
                        r5 = 0;
                        alertDialog$Builder3.j(fj6.M0(2131749987, null), new re() {
                            @Override
                            public final void u(ze zeVar4, int i20) {
                                byte b3 = r3;
                                a45[] a45VarArr2 = a45VarArr;
                                v4b v4bVar2 = v4bVar;
                                switch (b3) {
                                    case 0:
                                        e21 h = zeVar4.h(i20, true, true);
                                        a45 a45Var = a45VarArr2[0];
                                        Objects.requireNonNull(a45Var);
                                        v4bVar2.C2(true, zeVar4, h, new q35(a45Var, (byte) 2));
                                        return;
                                    default:
                                        e21 h2 = zeVar4.h(i20, true, true);
                                        a45 a45Var2 = a45VarArr2[0];
                                        Objects.requireNonNull(a45Var2);
                                        v4bVar2.C2(false, zeVar4, h2, new q35(a45Var2, (byte) 2));
                                        return;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder3;
                    } else {
                        LinearLayout linearLayout3 = new LinearLayout(v4bVar.getContext());
                        linearLayout3.setOrientation(1);
                        linearLayout3.addView(new w3b(v4bVar.getContext(), tL_starGiftUnique), euh.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView3 = new TextView(v4bVar.getContext());
                        int i20 = yle.d5;
                        sh4.w(textView3, i20, v4bVar.K0, 1, 20.0f);
                        textView3.setText(fj6.M0(2131750090, null));
                        linearLayout3.addView(textView3, euh.t(-1, -2, 48, 24, 4, 24, 14));
                        TextView textView4 = new TextView(v4bVar.getContext());
                        ane.X(textView4, i20, v4bVar.K0);
                        textView4.setTextSize(1, 16.0f);
                        y69.q(null, null, 2131750091, new Object[]{v4bVar.r1()}, textView4);
                        linearLayout3.addView(textView4, euh.t(-1, -2, 48, 24, 0, 24, 4));
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, v4bVar.K0, v4bVar.getContext());
                        alertDialog$Builder4.n(linearLayout3);
                        r5 = 0;
                        alertDialog$Builder4.j(fj6.M0(2131750092, null), new re() {
                            @Override
                            public final void u(ze zeVar4, int i202) {
                                byte b3 = r3;
                                a45[] a45VarArr2 = a45VarArr;
                                v4b v4bVar2 = v4bVar;
                                switch (b3) {
                                    case 0:
                                        e21 h = zeVar4.h(i202, true, true);
                                        a45 a45Var = a45VarArr2[0];
                                        Objects.requireNonNull(a45Var);
                                        v4bVar2.C2(true, zeVar4, h, new q35(a45Var, (byte) 2));
                                        return;
                                    default:
                                        e21 h2 = zeVar4.h(i202, true, true);
                                        a45 a45Var2 = a45VarArr2[0];
                                        Objects.requireNonNull(a45Var2);
                                        v4bVar2.C2(false, zeVar4, h2, new q35(a45Var2, (byte) 2));
                                        return;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder4;
                    }
                    nu8.z(r5, 2131752532, alertDialog$Builder, r5);
                    return;
                }
                h50.v(null, 2131747363, alertDialog$Builder2, null);
                return;
        }
    }

    public zh(v4b v4bVar, int i, int i2, int i3, a45[] a45VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.e = v4bVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.f = a45VarArr;
        this.g = tL_starGiftUnique;
    }
}

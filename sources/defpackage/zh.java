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
public final class zh implements d8f {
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
        int M;
        boolean z;
        int i4;
        String str;
        AlertDialog$Builder alertDialog$Builder2;
        lyb lybVar;
        byte b = this.a;
        Object obj2 = this.g;
        Object obj3 = this.f;
        int i5 = this.d;
        int i6 = this.c;
        int i7 = this.b;
        KeyEvent.Callback callback = this.e;
        switch (b) {
            case 0:
                kj kjVar = (kj) callback;
                mj mjVar = (mj) obj3;
                lj ljVar = (lj) obj2;
                Boolean bool = (Boolean) obj;
                int i8 = i7 % 60;
                int i9 = (i7 - i8) / 60;
                int i10 = i6 % 60;
                int i11 = (i6 - i10) / 60;
                int i12 = 59;
                if (i10 == 0 && i11 > 0) {
                    i11--;
                    i10 = 59;
                }
                if (bool.booleanValue()) {
                    i2 = kjVar.getValue();
                    i = mjVar.getValue();
                } else {
                    i = i5 % 60;
                    i2 = (i5 - i) / 60;
                    if (i2 == 24) {
                        i2--;
                        i = 59;
                    }
                }
                kjVar.setMinValue(i9);
                kjVar.setMaxValue(i11);
                if (i2 > i11) {
                    kjVar.setValue(i11);
                    i2 = i11;
                } else if (i2 < i9) {
                    kjVar.setValue(i9);
                    i2 = i9;
                }
                if (i2 <= i9) {
                    mjVar.setMinValue(i8);
                    if (i9 == i11) {
                        i12 = i10;
                    }
                    mjVar.setMaxValue(i12);
                } else if (i2 >= i11) {
                    if (i9 != i11) {
                        i8 = 0;
                    }
                    mjVar.setMinValue(i8);
                    mjVar.setMaxValue(i10);
                } else if (i9 == i11) {
                    mjVar.setMinValue(i8);
                    mjVar.setMaxValue(i10);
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
                final c3b c3bVar = (c3b) callback;
                final z35[] z35VarArr = (z35[]) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                Long l = (Long) obj;
                if (l.longValue() != -99 && l.longValue() != -98) {
                    xna xnaVar = new xna(c3bVar, l, z35VarArr, (byte) 11);
                    if (l.longValue() < 0) {
                        vub P0 = gj7.w1(c3bVar.a).P0(-l.longValue());
                        if (P0 == null) {
                            ?? tLMethod = new TLMethod();
                            tLMethod.channel = gj7.w1(c3bVar.a).j1(-l.longValue());
                            ConnectionsManager.getInstance(c3bVar.a).sendRequest(tLMethod, new ata(c3bVar, xnaVar, (byte) 2));
                            return;
                        } else if (!P0.stargifts_available) {
                            alertDialog$Builder2 = new AlertDialog$Builder(0, c3bVar.K0, c3bVar.getContext());
                            String M0 = ki6.M0(2131750140, null);
                            ze zeVar = alertDialog$Builder2.a;
                            zeVar.V = M0;
                            zeVar.X = ki6.M0(2131750141, null);
                        }
                    } else if (l.longValue() >= 0) {
                        qzc b2 = gj7.w1(c3bVar.a).b2(l);
                        rzc c2 = gj7.w1(c3bVar.a).c2(l.longValue());
                        if (c2 != null && (lybVar = c2.disallowed_stargifts) != null && lybVar.disallow_unique_stargifts) {
                            h50.w(ki6.a0(null, null, 2131743191, fj3.s(l.longValue())), new u41(z35VarArr[0].c, c3bVar.K0), 2131624012, 36);
                            return;
                        } else if (c2 == null && b2 != null) {
                            ?? tLMethod2 = new TLMethod();
                            tLMethod2.id = gj7.w1(c3bVar.a).u1(b2);
                            ConnectionsManager.getInstance(c3bVar.a).sendRequest(tLMethod2, new rv0(c3bVar, z35VarArr, l, xnaVar, (byte) 21));
                            return;
                        }
                    }
                    xnaVar.run();
                    return;
                } else if (i7 < i6) {
                    alertDialog$Builder2 = new AlertDialog$Builder(0, c3bVar.K0, c3bVar.getContext());
                    String M02 = ki6.M0(2131750085, null);
                    ze zeVar2 = alertDialog$Builder2.a;
                    zeVar2.V = M02;
                    zeVar2.X = ki6.G(Math.max(1, i5), "Gift2ExportTONUnlocksAlertText", new Object[0]);
                } else {
                    if (l.longValue() == -98) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, c3bVar.K0, c3bVar.getContext());
                        String M03 = ki6.M0(2131749982, null);
                        ze zeVar3 = alertDialog$Builder3.a;
                        zeVar3.V = M03;
                        zeVar3.X = ki6.M0(2131749981, null);
                        String A = c.F(c3bVar.a).A();
                        LinearLayout linearLayout = new LinearLayout(c3bVar.getContext());
                        linearLayout.setOrientation(1);
                        int i13 = 3;
                        if (!TextUtils.isEmpty(A)) {
                            TextView textView = new TextView(c3bVar.getContext());
                            textView.setTypeface(nm.r1("fonts/rmono.ttf"));
                            textView.setTextSize(1, 16.5f);
                            textView.setLetterSpacing(0.01818182f);
                            textView.setLineSpacing(nm.M(23.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
                            textView.setIncludeFontPadding(false);
                            textView.setGravity(17);
                            textView.setPadding(0, nm.M(14.0f), 0, nm.M(14.0f));
                            int i14 = aje.d5;
                            int u0 = aje.u0(i14, c3bVar.K0);
                            ShapeDrawable Z = aje.Z(nm.M(20.0f), aje.q1(0.045f, u0));
                            yje K = cke.K(0.045f, i14);
                            wie wieVar = c3bVar.K0;
                            textView.setBackground(Z);
                            cke.j(textView, Z, K, null, wieVar);
                            int u02 = aje.u0(aje.l5, c3bVar.K0);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            int length = (A.length() + 3) / 4;
                            for (int i15 = 0; i15 < length; i15++) {
                                if (i15 > 0) {
                                    if (i15 % 4 == 0) {
                                        str = "\n";
                                    } else {
                                        str = " ";
                                    }
                                    spannableStringBuilder.append((CharSequence) str);
                                }
                                int length2 = spannableStringBuilder.length();
                                int i16 = i15 << 2;
                                spannableStringBuilder.append((CharSequence) A, i16, Math.min(A.length(), i16 + 4));
                                if (((i15 / 4) + (i15 % 4)) % 2 == 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    i4 = u0;
                                } else {
                                    i4 = u02;
                                }
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(i4), length2, spannableStringBuilder.length(), 33);
                            }
                            textView.setText(spannableStringBuilder);
                            linearLayout.addView(textView, nqh.k(20.0f, 0.0f, 20.0f, 14.0f, -1, -2));
                        }
                        TextView textView2 = new TextView(c3bVar.getContext());
                        textView2.setTextSize(1, 15.0f);
                        cke.X(textView2, aje.d5, c3bVar.K0);
                        g59.p(textView2, 17, null, 2131749986);
                        linearLayout.addView(textView2, nqh.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(c3bVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        int i17 = aje.l5;
                        c3bVar.Y0(linearLayout2, 2131232375, 14, i17, ki6.M0(2131745051, null), true);
                        c3bVar.Y0(linearLayout2, 2131231967, 15, aje.xi, ki6.M0(2131742638, null), true);
                        c3bVar.Y0(linearLayout2, 2131231840, 14, i17, ki6.M0(2131742613, null), false);
                        linearLayout.addView(linearLayout2, nqh.t(-2, -2, 1, 0, 7, 0, 3));
                        c3bVar.B3 = true;
                        ni2 ni2Var = new ni2(1, c3bVar.K0, c3bVar.getContext());
                        int i18 = aje.c6;
                        wu9 d0 = aje.d0(aje.u0(i18, c3bVar.K0), 7, nm.M(12.0f));
                        yje M2 = cke.M(i18);
                        wie wieVar2 = c3bVar.K0;
                        ni2Var.setBackground(d0);
                        cke.j(ni2Var, d0, null, M2, wieVar2);
                        ni2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ni2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        if (ki6.a0) {
                            i13 = 5;
                        }
                        layoutParams.gravity = i13 | 16;
                        ni2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        ni2Var.e(ki6.M0(2131750016, null), "", true, false, false);
                        if (ki6.a0) {
                            i3 = nm.M(4.0f);
                        } else {
                            i3 = 0;
                        }
                        int M3 = nm.M(12.0f);
                        if (ki6.a0) {
                            M = 0;
                        } else {
                            M = nm.M(4.0f);
                        }
                        ni2Var.setPadding(i3, M3, M, nm.M(12.0f));
                        ni2Var.setOnClickListener(new zx8(c3bVar, ni2Var, (byte) 21));
                        linearLayout.addView(ni2Var, nqh.k(8.0f, 4.0f, 8.0f, 0.0f, -1, -2));
                        alertDialog$Builder3.n(linearLayout);
                        zeVar3.K = (byte) 20;
                        r5 = 0;
                        alertDialog$Builder3.j(ki6.M0(2131749987, null), new re() {
                            @Override
                            public final void u(ze zeVar4, int i19) {
                                byte b3 = r3;
                                z35[] z35VarArr2 = z35VarArr;
                                c3b c3bVar2 = c3bVar;
                                switch (b3) {
                                    case 0:
                                        d21 h = zeVar4.h(i19, true, true);
                                        z35 z35Var = z35VarArr2[0];
                                        Objects.requireNonNull(z35Var);
                                        c3bVar2.C2(true, zeVar4, h, new p35(z35Var, (byte) 2));
                                        return;
                                    default:
                                        d21 h2 = zeVar4.h(i19, true, true);
                                        z35 z35Var2 = z35VarArr2[0];
                                        Objects.requireNonNull(z35Var2);
                                        c3bVar2.C2(false, zeVar4, h2, new p35(z35Var2, (byte) 2));
                                        return;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder3;
                    } else {
                        LinearLayout linearLayout3 = new LinearLayout(c3bVar.getContext());
                        linearLayout3.setOrientation(1);
                        linearLayout3.addView(new d2b(c3bVar.getContext(), tL_starGiftUnique), nqh.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView3 = new TextView(c3bVar.getContext());
                        int i19 = aje.d5;
                        rh4.w(textView3, i19, c3bVar.K0, 1, 20.0f);
                        textView3.setText(ki6.M0(2131750090, null));
                        linearLayout3.addView(textView3, nqh.t(-1, -2, 48, 24, 4, 24, 14));
                        TextView textView4 = new TextView(c3bVar.getContext());
                        cke.X(textView4, i19, c3bVar.K0);
                        textView4.setTextSize(1, 16.0f);
                        g59.q(null, null, 2131750091, new Object[]{c3bVar.r1()}, textView4);
                        linearLayout3.addView(textView4, nqh.t(-1, -2, 48, 24, 0, 24, 4));
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, c3bVar.K0, c3bVar.getContext());
                        alertDialog$Builder4.n(linearLayout3);
                        r5 = 0;
                        alertDialog$Builder4.j(ki6.M0(2131750092, null), new re() {
                            @Override
                            public final void u(ze zeVar4, int i192) {
                                byte b3 = r3;
                                z35[] z35VarArr2 = z35VarArr;
                                c3b c3bVar2 = c3bVar;
                                switch (b3) {
                                    case 0:
                                        d21 h = zeVar4.h(i192, true, true);
                                        z35 z35Var = z35VarArr2[0];
                                        Objects.requireNonNull(z35Var);
                                        c3bVar2.C2(true, zeVar4, h, new p35(z35Var, (byte) 2));
                                        return;
                                    default:
                                        d21 h2 = zeVar4.h(i192, true, true);
                                        z35 z35Var2 = z35VarArr2[0];
                                        Objects.requireNonNull(z35Var2);
                                        c3bVar2.C2(false, zeVar4, h2, new p35(z35Var2, (byte) 2));
                                        return;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder4;
                    }
                    vs8.z(r5, 2131752532, alertDialog$Builder, r5);
                    return;
                }
                h50.v(null, 2131747396, alertDialog$Builder2, null);
                return;
        }
    }

    public zh(c3b c3bVar, int i, int i2, int i3, z35[] z35VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.e = c3bVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.f = z35VarArr;
        this.g = tL_starGiftUnique;
    }
}

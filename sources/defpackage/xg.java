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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class xg implements mkc {
    public final byte a = 0;
    public final int b;
    public final int c;
    public final int d;
    public final KeyEvent.Callback e;
    public final Object f;
    public final Object g;

    public xg(int i, int i2, ni niVar, pi piVar, int i3, oi oiVar) {
        this.b = i;
        this.c = i2;
        this.e = niVar;
        this.f = piVar;
        this.d = i3;
        this.g = oiVar;
    }

    @Override
    public final void a(Object obj) {
        int i;
        int i2;
        ?? r4;
        AlertDialog$Builder alertDialog$Builder;
        int i3;
        int M;
        boolean z;
        int i4;
        String str;
        AlertDialog$Builder alertDialog$Builder2;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        byte b = this.a;
        Object obj2 = this.g;
        Object obj3 = this.f;
        int i5 = this.d;
        int i6 = this.c;
        int i7 = this.b;
        KeyEvent.Callback callback = this.e;
        switch (b) {
            case 0:
                ni niVar = (ni) callback;
                pi piVar = (pi) obj3;
                oi oiVar = (oi) obj2;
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
                    i2 = niVar.getValue();
                    i = piVar.getValue();
                } else {
                    i = i5 % 60;
                    i2 = (i5 - i) / 60;
                    if (i2 == 24) {
                        i2--;
                        i = 59;
                    }
                }
                niVar.setMinValue(i9);
                niVar.setMaxValue(i11);
                if (i2 > i11) {
                    niVar.setValue(i11);
                    i2 = i11;
                } else if (i2 < i9) {
                    niVar.setValue(i9);
                    i2 = i9;
                }
                if (i2 <= i9) {
                    piVar.setMinValue(i8);
                    if (i9 == i11) {
                        i12 = i10;
                    }
                    piVar.setMaxValue(i12);
                } else if (i2 >= i11) {
                    if (i9 != i11) {
                        i8 = 0;
                    }
                    piVar.setMinValue(i8);
                    piVar.setMaxValue(i10);
                } else if (i9 == i11) {
                    piVar.setMinValue(i8);
                    piVar.setMaxValue(i10);
                } else {
                    piVar.setMinValue(0);
                    piVar.setMaxValue(59);
                }
                if (i > piVar.getMaxValue()) {
                    i = piVar.getMaxValue();
                    piVar.setValue(i);
                } else if (i < piVar.getMinValue()) {
                    i = piVar.getMinValue();
                    piVar.setValue(i);
                }
                if (!bool.booleanValue()) {
                    niVar.setValue(i2);
                    piVar.setValue(i);
                }
                oiVar.invalidate();
                return;
            default:
                final m2b m2bVar = (m2b) callback;
                final z05[] z05VarArr = (z05[]) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                Long l = (Long) obj;
                if (l.longValue() != -99 && l.longValue() != -98) {
                    et9 et9Var = new et9(m2bVar, l, z05VarArr, (byte) 28);
                    if (l.longValue() < 0) {
                        TLRPC.ChatFull N0 = qh7.s1(m2bVar.a).N0(-l.longValue());
                        if (N0 == null) {
                            TLRPC.TL_channels_getFullChannel tL_channels_getFullChannel = new TLRPC.TL_channels_getFullChannel();
                            tL_channels_getFullChannel.channel = qh7.s1(m2bVar.a).h1(-l.longValue());
                            ConnectionsManager.getInstance(m2bVar.a).sendRequest(tL_channels_getFullChannel, new iq7(m2bVar, et9Var, (byte) 29));
                            return;
                        } else if (!N0.stargifts_available) {
                            alertDialog$Builder2 = new AlertDialog$Builder(0, m2bVar.H0, m2bVar.getContext());
                            String M0 = fg6.M0(2131750214, null);
                            wd wdVar = alertDialog$Builder2.a;
                            wdVar.S = M0;
                            wdVar.U = fg6.M0(2131750215, null);
                        }
                    } else if (l.longValue() >= 0) {
                        TLRPC.User X1 = qh7.s1(m2bVar.a).X1(l);
                        TLRPC.UserFull Y1 = qh7.s1(m2bVar.a).Y1(l.longValue());
                        if (Y1 != null && (disallowedGiftsSettings = Y1.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                            f10.v(fg6.a0(null, null, 2131743339, ai3.s(l.longValue())), new h41(z05VarArr[0].c, m2bVar.H0), 2131624012, 36);
                            return;
                        } else if (Y1 == null && X1 != null) {
                            TLRPC.TL_users_getFullUser tL_users_getFullUser = new TLRPC.TL_users_getFullUser();
                            tL_users_getFullUser.id = qh7.s1(m2bVar.a).q1(X1);
                            ConnectionsManager.getInstance(m2bVar.a).sendRequest(tL_users_getFullUser, new ev0(m2bVar, z05VarArr, l, et9Var, (byte) 20));
                            return;
                        }
                    }
                    et9Var.run();
                    return;
                } else if (i7 < i6) {
                    alertDialog$Builder2 = new AlertDialog$Builder(0, m2bVar.H0, m2bVar.getContext());
                    String M02 = fg6.M0(2131750159, null);
                    wd wdVar2 = alertDialog$Builder2.a;
                    wdVar2.S = M02;
                    wdVar2.U = fg6.G(Math.max(1, i5), "Gift2ExportTONUnlocksAlertText", new Object[0]);
                } else {
                    if (l.longValue() == -98) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, m2bVar.H0, m2bVar.getContext());
                        String M03 = fg6.M0(2131750056, null);
                        wd wdVar3 = alertDialog$Builder3.a;
                        wdVar3.S = M03;
                        wdVar3.U = fg6.M0(2131750055, null);
                        String y = c.D(m2bVar.a).y();
                        LinearLayout linearLayout = new LinearLayout(m2bVar.getContext());
                        linearLayout.setOrientation(1);
                        int i13 = 3;
                        if (!TextUtils.isEmpty(y)) {
                            TextView textView = new TextView(m2bVar.getContext());
                            textView.setTypeface(ul.p1("fonts/rmono.ttf"));
                            textView.setTextSize(1, 16.5f);
                            textView.setLetterSpacing(0.01818182f);
                            textView.setLineSpacing(ul.M(23.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
                            textView.setIncludeFontPadding(false);
                            textView.setGravity(17);
                            textView.setPadding(0, ul.M(14.0f), 0, ul.M(14.0f));
                            int i14 = svb.j5;
                            int w0 = svb.w0(i14, m2bVar.H0);
                            ShapeDrawable b0 = svb.b0(ul.M(20.0f), svb.r1(0.045f, w0));
                            mwb K = qwb.K(0.045f, i14);
                            nvb nvbVar = m2bVar.H0;
                            textView.setBackground(b0);
                            qwb.j(textView, b0, K, null, nvbVar);
                            int w02 = svb.w0(svb.r5, m2bVar.H0);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            int length = (y.length() + 3) / 4;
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
                                spannableStringBuilder.append((CharSequence) y, i16, Math.min(y.length(), i16 + 4));
                                if (((i15 / 4) + (i15 % 4)) % 2 == 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    i4 = w0;
                                } else {
                                    i4 = w02;
                                }
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(i4), length2, spannableStringBuilder.length(), 33);
                            }
                            textView.setText(spannableStringBuilder);
                            linearLayout.addView(textView, n0f.k(20.0f, 0.0f, 20.0f, 14.0f, -1, -2));
                        }
                        TextView textView2 = new TextView(m2bVar.getContext());
                        textView2.setTextSize(1, 15.0f);
                        qwb.X(textView2, svb.j5, m2bVar.H0);
                        to9.q(textView2, 17, null, 2131750060);
                        linearLayout.addView(textView2, n0f.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(m2bVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        int i17 = svb.r5;
                        m2bVar.W0(linearLayout2, 2131232368, 14, i17, fg6.M0(2131745168, null), true);
                        m2bVar.W0(linearLayout2, 2131231961, 15, svb.Di, fg6.M0(2131742787, null), true);
                        m2bVar.W0(linearLayout2, 2131231834, 14, i17, fg6.M0(2131742763, null), false);
                        linearLayout.addView(linearLayout2, n0f.t(-2, -2, 1, 0, 7, 0, 3));
                        m2bVar.r3 = true;
                        ni2 ni2Var = new ni2(1, m2bVar.H0, m2bVar.getContext());
                        int i18 = svb.i6;
                        kg0 f0 = svb.f0(svb.w0(i18, m2bVar.H0), 7, ul.M(12.0f));
                        mwb M2 = qwb.M(i18);
                        nvb nvbVar2 = m2bVar.H0;
                        ni2Var.setBackground(f0);
                        qwb.j(ni2Var, f0, null, M2, nvbVar2);
                        ni2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ni2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        if (fg6.a0) {
                            i13 = 5;
                        }
                        layoutParams.gravity = i13 | 16;
                        ni2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        ni2Var.e(fg6.M0(2131750090, null), "", true, false, false);
                        if (fg6.a0) {
                            i3 = ul.M(4.0f);
                        } else {
                            i3 = 0;
                        }
                        int M3 = ul.M(12.0f);
                        if (fg6.a0) {
                            M = 0;
                        } else {
                            M = ul.M(4.0f);
                        }
                        ni2Var.setPadding(i3, M3, M, ul.M(12.0f));
                        ni2Var.setOnClickListener(new x39(m2bVar, ni2Var, (byte) 19));
                        linearLayout.addView(ni2Var, n0f.k(8.0f, 4.0f, 8.0f, 0.0f, -1, -2));
                        alertDialog$Builder3.n(linearLayout);
                        wdVar3.H = (byte) 20;
                        r4 = 0;
                        alertDialog$Builder3.j(fg6.M0(2131750061, null), new td() {
                            @Override
                            public final void r(wd wdVar4, int i19) {
                                byte b2 = r3;
                                z05[] z05VarArr2 = z05VarArr;
                                m2b m2bVar2 = m2bVar;
                                switch (b2) {
                                    case 0:
                                        p11 j = wdVar4.j(i19, true, true);
                                        z05 z05Var = z05VarArr2[0];
                                        Objects.requireNonNull(z05Var);
                                        m2bVar2.t2(true, wdVar4, j, new o05(z05Var, (byte) 1));
                                        return;
                                    default:
                                        p11 j2 = wdVar4.j(i19, true, true);
                                        z05 z05Var2 = z05VarArr2[0];
                                        Objects.requireNonNull(z05Var2);
                                        m2bVar2.t2(false, wdVar4, j2, new o05(z05Var2, (byte) 1));
                                        return;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder3;
                    } else {
                        LinearLayout linearLayout3 = new LinearLayout(m2bVar.getContext());
                        linearLayout3.setOrientation(1);
                        linearLayout3.addView(new n1b(m2bVar.getContext(), tL_starGiftUnique), n0f.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView3 = new TextView(m2bVar.getContext());
                        int i19 = svb.j5;
                        xg4.w(textView3, i19, m2bVar.H0, 1, 20.0f);
                        textView3.setText(fg6.M0(2131750164, null));
                        linearLayout3.addView(textView3, n0f.t(-1, -2, 48, 24, 4, 24, 14));
                        TextView textView4 = new TextView(m2bVar.getContext());
                        qwb.X(textView4, i19, m2bVar.H0);
                        textView4.setTextSize(1, 16.0f);
                        to9.r(null, null, 2131750165, new Object[]{m2bVar.n1()}, textView4);
                        linearLayout3.addView(textView4, n0f.t(-1, -2, 48, 24, 0, 24, 4));
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, m2bVar.H0, m2bVar.getContext());
                        alertDialog$Builder4.n(linearLayout3);
                        r4 = 0;
                        alertDialog$Builder4.j(fg6.M0(2131750166, null), new td() {
                            @Override
                            public final void r(wd wdVar4, int i192) {
                                byte b2 = r3;
                                z05[] z05VarArr2 = z05VarArr;
                                m2b m2bVar2 = m2bVar;
                                switch (b2) {
                                    case 0:
                                        p11 j = wdVar4.j(i192, true, true);
                                        z05 z05Var = z05VarArr2[0];
                                        Objects.requireNonNull(z05Var);
                                        m2bVar2.t2(true, wdVar4, j, new o05(z05Var, (byte) 1));
                                        return;
                                    default:
                                        p11 j2 = wdVar4.j(i192, true, true);
                                        z05 z05Var2 = z05VarArr2[0];
                                        Objects.requireNonNull(z05Var2);
                                        m2bVar2.t2(false, wdVar4, j2, new o05(z05Var2, (byte) 1));
                                        return;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder4;
                    }
                    er8.y(r4, 2131752563, alertDialog$Builder, r4);
                    return;
                }
                f10.u(null, 2131747506, alertDialog$Builder2, null);
                return;
        }
    }

    public xg(m2b m2bVar, int i, int i2, int i3, z05[] z05VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.e = m2bVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.f = z05VarArr;
        this.g = tL_starGiftUnique;
    }
}

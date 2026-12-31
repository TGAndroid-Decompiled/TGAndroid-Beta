package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.util.Date;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public abstract class x3h {
    public static void a(bf bfVar, boolean z) {
        ysa ysaVar = bfVar.f;
        if (ysaVar != null) {
            ysaVar.setTextSize(1, 20.0f);
        }
        bx3 bx3Var = bfVar.n;
        if (bx3Var != null) {
            bx3Var.setTextSize(1, 14.0f);
        }
        bx3 bx3Var2 = bfVar.n;
        if (bx3Var2 != null) {
            bx3Var2.setLineSpacing(pm.M(2.5f), 1.0f);
        }
        if (!z) {
            ((ViewGroup.MarginLayoutParams) bfVar.x0.getLayoutParams()).topMargin = pm.M(-14.0f);
        }
    }

    public static String b(z77 z77Var) {
        if (z77Var == null) {
            return "";
        }
        String c1 = z77Var.c1();
        if (c1 == null) {
            iqb O0 = gg7.w1(zhf.w0).O0(Long.valueOf(-z77.G1(z77Var.k.peer_id)));
            if (O0 == null) {
                return "";
            }
            return O0.title;
        }
        return c1;
    }

    public static void c(jxb jxbVar, FrameLayout frameLayout, wue wueVar, Runnable runnable) {
        String str;
        if (jxbVar != null && (str = jxbVar.text) != null) {
            if (str.contains("PREMIUM_SUB_ACTIVE_UNTIL_")) {
                String format = rf6.D0().n0().format(new Date(Long.parseLong(jxbVar.text.replace("PREMIUM_SUB_ACTIVE_UNTIL_", "")) * 1000));
                SpannableStringBuilder S2 = pm.S2(rf6.M0(2131749366, "GiftPremiumActivateErrorText"), ave.pj, 0, runnable, null);
                j41 j41Var = new j41(frameLayout, wueVar);
                String M0 = rf6.M0(2131749365, null);
                j41Var.I(2131623982, M0, pm.L2(S2, pm.X2("**" + format + "**"), "%1$s")).j();
                try {
                    frameLayout.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            j(frameLayout.getContext(), jxbVar);
        }
    }

    public static void d(boolean z, String str, fqd fqdVar, agc agcVar, Activity activity, wue wueVar) {
        boolean z2;
        boolean z3;
        int i;
        String str2;
        String str3;
        String str4;
        int i2;
        String str5;
        int i3 = agcVar.quantity;
        String G = rf6.G(agcVar.months, "BoldMonths", new Object[0]);
        String format = rf6.D0().s0().format(new Date(agcVar.until_date * 1000));
        String format2 = rf6.D0().o0().format(new Date(fqdVar.start_date * 1000));
        String format3 = rf6.D0().t0().format(new Date(fqdVar.start_date * 1000));
        if (agcVar.channels.size() > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((agcVar.flags & 32) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, activity);
        String M0 = rf6.M0(2131753449, "BoostingGiveAwayAbout");
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z3) {
            if (z) {
                str5 = "BoostingStarsGiveawayHowItWorksText";
            } else {
                str5 = "BoostingStarsGiveawayHowItWorksTextGroup";
            }
            str2 = format;
            i = 0;
            spannableStringBuilder.append((CharSequence) pm.X2(rf6.K(str5, (int) agcVar.stars, ',', str)));
        } else {
            i = 0;
            str2 = format;
            if (z) {
                str3 = "BoostingGiveawayHowItWorksText";
            } else {
                str3 = "BoostingGiveawayHowItWorksTextGroup";
            }
            spannableStringBuilder.append((CharSequence) pm.X2(rf6.G(i3, str3, str, Integer.valueOf(i3), G)));
        }
        spannableStringBuilder.append((CharSequence) "\n\n");
        String str6 = agcVar.prize_description;
        if (str6 != null && !str6.isEmpty()) {
            String str7 = agcVar.prize_description;
            Object[] objArr = new Object[2];
            objArr[i] = str;
            objArr[1] = str7;
            spannableStringBuilder.append((CharSequence) pm.X2(rf6.G(i3, "BoostingGiveawayHowItWorksIncludeText", objArr)));
            spannableStringBuilder.append((CharSequence) "\n\n");
        }
        if (agcVar.only_new_subscribers) {
            if (z2) {
                Object[] objArr2 = new Object[2];
                objArr2[i] = format2;
                objArr2[1] = format3;
                String G2 = rf6.G(agcVar.channels.size() - 1, "BoostingGiveawayHowItWorksSubTextDateSeveral2", objArr2);
                Integer valueOf = Integer.valueOf(i3);
                Object[] objArr3 = new Object[4];
                objArr3[i] = str2;
                objArr3[1] = valueOf;
                objArr3[2] = str;
                objArr3[3] = G2;
                spannableStringBuilder.append((CharSequence) pm.X2(rf6.G(i3, "BoostingGiveawayHowItWorksSubTextDateSeveral1", objArr3)));
            } else {
                Integer valueOf2 = Integer.valueOf(i3);
                Object[] objArr4 = new Object[5];
                objArr4[i] = str2;
                objArr4[1] = valueOf2;
                objArr4[2] = str;
                objArr4[3] = format2;
                objArr4[4] = format3;
                spannableStringBuilder.append((CharSequence) pm.X2(rf6.G(i3, "BoostingGiveawayHowItWorksSubTextDate", objArr4)));
            }
        } else if (z2) {
            int i4 = i;
            String G3 = rf6.G(agcVar.channels.size() - 1, "BoostingGiveawayHowItWorksSubTextSeveral2", new Object[i4]);
            Integer valueOf3 = Integer.valueOf(i3);
            Object[] objArr5 = new Object[4];
            objArr5[i4] = str2;
            objArr5[1] = valueOf3;
            objArr5[2] = str;
            objArr5[3] = G3;
            spannableStringBuilder.append((CharSequence) pm.X2(rf6.G(i3, "BoostingGiveawayHowItWorksSubTextSeveral1", objArr5)));
        } else {
            Integer valueOf4 = Integer.valueOf(i3);
            Object[] objArr6 = new Object[3];
            objArr6[i] = str2;
            objArr6[1] = valueOf4;
            objArr6[2] = str;
            spannableStringBuilder.append((CharSequence) pm.X2(rf6.G(i3, "BoostingGiveawayHowItWorksSubText", objArr6)));
        }
        spannableStringBuilder.append((CharSequence) "\n\n");
        if (fqdVar.participating) {
            if (z2) {
                spannableStringBuilder.append((CharSequence) pm.X2(rf6.G(agcVar.channels.size() - 1, "BoostingGiveawayParticipantMultiPlural", str)));
            } else {
                zo6.v("BoostingGiveawayParticipant", null, 2131753356, new Object[]{str}, spannableStringBuilder);
            }
        } else {
            String str8 = fqdVar.disallowed_country;
            if (str8 != null && !str8.isEmpty()) {
                spannableStringBuilder.append((CharSequence) pm.X2(rf6.M0(2131753357, "BoostingGiveawayNotEligibleCountry")));
            } else if (fqdVar.admin_disallowed_chat_id != 0) {
                iqb O0 = gg7.w1(zhf.w0).O0(Long.valueOf(fqdVar.admin_disallowed_chat_id));
                if (O0 != null) {
                    str4 = O0.title;
                } else {
                    str4 = "";
                }
                if (z) {
                    i2 = 2131753359;
                } else {
                    i2 = 2131753358;
                }
                zo6.v(null, null, i2, new Object[]{str4}, spannableStringBuilder);
            } else if (fqdVar.joined_too_early_date != 0) {
                zo6.v("BoostingGiveawayNotEligible", null, 2131753360, new Object[]{rf6.D0().t0().format(new Date(fqdVar.joined_too_early_date * 1000))}, spannableStringBuilder);
            } else if (z2) {
                spannableStringBuilder.append((CharSequence) pm.X2(rf6.G(agcVar.channels.size() - 1, "BoostingGiveawayTakePartMultiPlural", str, str2)));
            } else {
                zo6.v("BoostingGiveawayTakePart", null, 2131753321, new Object[]{str, str2}, spannableStringBuilder);
            }
        }
        bfVar.X = spannableStringBuilder;
        alertDialog$Builder.j(rf6.M0(2131747363, "OK"), new qba((byte) 7));
        a(alertDialog$Builder.o(), false);
    }

    public static void e(boolean z, String str, gqd gqdVar, agc agcVar, Activity activity, wue wueVar) {
        boolean z2;
        boolean z3;
        String str2;
        int i;
        int i2;
        String str3;
        String M0;
        String str4;
        if (agcVar.until_date == 0) {
            agcVar.until_date = gqdVar.finish_date;
        }
        int i3 = agcVar.quantity;
        String G = rf6.G(agcVar.months, "BoldMonths", new Object[0]);
        String format = rf6.D0().s0().format(new Date(agcVar.until_date * 1000));
        String format2 = rf6.D0().o0().format(new Date(gqdVar.start_date * 1000));
        String format3 = rf6.D0().t0().format(new Date(gqdVar.start_date * 1000));
        if (agcVar.channels.size() > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((agcVar.flags & 32) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, activity);
        String M02 = rf6.M0(2131753433, "BoostingGiveawayEnd");
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M02;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z3) {
            if (z) {
                str4 = "BoostingStarsGiveawayHowItWorksTextEnd";
            } else {
                str4 = "BoostingStarsGiveawayHowItWorksTextEndGroup";
            }
            str2 = format;
            i2 = 2;
            i = 1;
            spannableStringBuilder.append((CharSequence) pm.X2(rf6.K(str4, (int) agcVar.stars, ',', str)));
        } else {
            str2 = format;
            i = 1;
            i2 = 2;
            if (z) {
                str3 = "BoostingGiveawayHowItWorksTextEnd";
            } else {
                str3 = "BoostingGiveawayHowItWorksTextEndGroup";
            }
            spannableStringBuilder.append((CharSequence) pm.X2(rf6.G(i3, str3, str, Integer.valueOf(i3), G)));
        }
        spannableStringBuilder.append((CharSequence) "\n\n");
        String str5 = agcVar.prize_description;
        if (str5 != null && !str5.isEmpty()) {
            String str6 = agcVar.prize_description;
            Object[] objArr = new Object[i2];
            objArr[0] = str;
            objArr[i] = str6;
            spannableStringBuilder.append((CharSequence) pm.X2(rf6.G(i3, "BoostingGiveawayHowItWorksIncludeText", objArr)));
            spannableStringBuilder.append((CharSequence) "\n\n");
        }
        if (agcVar.only_new_subscribers) {
            if (z2) {
                Object[] objArr2 = new Object[2];
                objArr2[0] = format2;
                objArr2[i] = format3;
                String G2 = rf6.G(agcVar.channels.size() - 1, "BoostingGiveawayHowItWorksSubTextDateSeveral2", objArr2);
                Integer valueOf = Integer.valueOf(i3);
                Object[] objArr3 = new Object[4];
                objArr3[0] = str2;
                objArr3[i] = valueOf;
                objArr3[2] = str;
                objArr3[3] = G2;
                spannableStringBuilder.append((CharSequence) pm.X2(rf6.G(i3, "BoostingGiveawayHowItWorksSubTextDateSeveralEnd1", objArr3)));
            } else {
                Integer valueOf2 = Integer.valueOf(i3);
                Object[] objArr4 = new Object[5];
                objArr4[0] = str2;
                objArr4[i] = valueOf2;
                objArr4[2] = str;
                objArr4[3] = format2;
                objArr4[4] = format3;
                spannableStringBuilder.append((CharSequence) pm.X2(rf6.G(i3, "BoostingGiveawayHowItWorksSubTextDateEnd", objArr4)));
            }
        } else if (z2) {
            String G3 = rf6.G(agcVar.channels.size() - 1, "BoostingGiveawayHowItWorksSubTextSeveral2", new Object[0]);
            Integer valueOf3 = Integer.valueOf(i3);
            Object[] objArr5 = new Object[4];
            objArr5[0] = str2;
            objArr5[i] = valueOf3;
            objArr5[2] = str;
            objArr5[3] = G3;
            spannableStringBuilder.append((CharSequence) pm.X2(rf6.G(i3, "BoostingGiveawayHowItWorksSubTextSeveralEnd1", objArr5)));
        } else {
            Integer valueOf4 = Integer.valueOf(i3);
            Object[] objArr6 = new Object[3];
            objArr6[0] = str2;
            objArr6[i] = valueOf4;
            objArr6[2] = str;
            spannableStringBuilder.append((CharSequence) pm.X2(rf6.G(i3, "BoostingGiveawayHowItWorksSubTextEnd", objArr6)));
        }
        spannableStringBuilder.append((CharSequence) " ");
        int i4 = gqdVar.activated_count;
        if (i4 > 0) {
            spannableStringBuilder.append((CharSequence) pm.X2(rf6.G(i4, "BoostingGiveawayUsedLinksPlural", new Object[0])));
        }
        if (gqdVar.refunded) {
            String M03 = rf6.M0(2131753438, "BoostingGiveawayCanceledByPayment");
            TextView textView = new TextView(activity);
            textView.setTextSize(i, 14.0f);
            textView.setTypeface(pm.o());
            textView.setGravity(17);
            textView.setText(M03);
            int i5 = ave.j7;
            bwe.X(textView, i5, wueVar);
            ShapeDrawable a0 = ave.a0(pm.M(10.0f), pm.M(10.0f), ave.q1(0.1f, ave.u0(i5, wueVar)));
            xve K = bwe.K(0.1f, i5);
            textView.setBackground(a0);
            bwe.j(textView, a0, K, null, wueVar);
            textView.setPadding(pm.M(12.0f), pm.M(12.0f), pm.M(12.0f), pm.M(12.0f));
            bfVar.c = textView;
            bfVar.X = spannableStringBuilder;
            alertDialog$Builder.j(rf6.M0(2131751964, "Close"), new qba((byte) 7));
            a(alertDialog$Builder.o(), true);
            return;
        }
        bfVar.X = spannableStringBuilder;
        if (gqdVar.winner) {
            M0 = rf6.M0(2131753312, null);
            if ((gqdVar.flags & 16) == 0) {
                alertDialog$Builder.j(rf6.M0(2131753314, "BoostingGiveawayViewPrize"), new uf0(gqdVar, (byte) 9));
            }
            alertDialog$Builder.g(rf6.M0(2131751964, "Close"), new qba((byte) 7));
        } else {
            M0 = rf6.M0(2131753313, "BoostingGiveawayYouNotWon");
            alertDialog$Builder.j(rf6.M0(2131751964, "Close"), new qba((byte) 7));
        }
        bx3 bx3Var = new bx3(activity);
        ws7.i(bx3Var);
        bwe.X(bx3Var, ave.d5, wueVar);
        bx3Var.setTextSize(1, 14.0f);
        bx3Var.setGravity(17);
        bx3Var.setText(M0);
        int M = pm.M(8.0f);
        int M2 = pm.M(8.0f);
        int i6 = ave.hi;
        ShapeDrawable a02 = ave.a0(M, M2, ave.u0(i6, wueVar));
        xve M3 = bwe.M(i6);
        bx3Var.setBackground(a02);
        bwe.j(bx3Var, a02, M3, null, wueVar);
        bx3Var.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(9.0f));
        bfVar.d = bx3Var;
        a(alertDialog$Builder.o(), false);
    }

    public static void f(e eVar, iqb iqbVar, boolean z) {
        if (eVar == null) {
            return;
        }
        pm.i3(new gi(j41.b0(eVar), z, iqbVar, eVar.getResourceProvider()), 300L);
    }

    public static void g(int i) {
        String str;
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        if (i < 60) {
            str = rf6.G(i, "Seconds", new Object[0]);
        } else if (i < 3600) {
            str = rf6.G(i / 60, "Minutes", new Object[0]);
        } else {
            int i2 = (i / 60) / 60;
            if (i2 > 2) {
                str = rf6.G(i2, "Hours", new Object[0]);
            } else {
                str = rf6.G(i2, "Hours", new Object[0]) + " " + rf6.G(i % 60, "Minutes", new Object[0]);
            }
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, R.getResourceProvider(), R.getContext());
        String M0 = rf6.M0(2131752508, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = pm.X2(rf6.a0("CantBoostTooOftenDescription", null, 2131752507, str));
        alertDialog$Builder.j(rf6.M0(2131747363, null), new jn0((byte) 4));
        alertDialog$Builder.o();
    }

    public static void h(long j) {
        SpannableStringBuilder X2;
        if (j == zhf.h(zhf.w0).n) {
            X2 = pm.X2(rf6.M0(2131753453, null));
        } else {
            boolean y = nth.y(j);
            int i = zhf.w0;
            if (y) {
                X2 = pm.X2(rf6.a0("BoostingGiftLinkForwardedTo", null, 2131753454, gg7.w1(i).O0(Long.valueOf(-j)).title));
            } else {
                X2 = pm.X2(rf6.a0("BoostingGiftLinkForwardedTo", null, 2131753454, iif.k(gg7.w1(i).b2(Long.valueOf(j)), true)));
            }
        }
        pm.i3(new io0(X2, (byte) 0), 450L);
    }

    public static void i(long j, sy0 sy0Var) {
        iqb O0 = gg7.w1(zhf.w0).O0(Long.valueOf(-j));
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, R.getResourceProvider(), R.getContext());
        String M0 = rf6.M0(2131753293, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = pm.X2(rf6.G(fp0.b(), "BoostingGetMoreBoostByGiftingCount", O0.title));
        alertDialog$Builder.g(rf6.M0(2131749369, "GiftPremium"), new mo0(sy0Var));
        alertDialog$Builder.j(rf6.M0(2131751964, "Close"), new qba((byte) 7));
        alertDialog$Builder.o();
    }

    public static void j(Context context, jxb jxbVar) {
        String str;
        if (jxbVar != null && (str = jxbVar.text) != null && !TextUtils.isEmpty(str)) {
            Toast.makeText(context, jxbVar.text, 1).show();
        }
    }
}

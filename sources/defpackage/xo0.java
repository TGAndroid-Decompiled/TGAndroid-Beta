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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public abstract class xo0 {
    public static void a(ze zeVar, boolean z) {
        vxa vxaVar = zeVar.f;
        if (vxaVar != null) {
            vxaVar.setTextSize(1, 20.0f);
        }
        ry3 ry3Var = zeVar.n;
        if (ry3Var != null) {
            ry3Var.setTextSize(1, 14.0f);
        }
        ry3 ry3Var2 = zeVar.n;
        if (ry3Var2 != null) {
            ry3Var2.setLineSpacing(nm.M(2.5f), 1.0f);
        }
        if (!z) {
            ((ViewGroup.MarginLayoutParams) zeVar.x0.getLayoutParams()).topMargin = nm.M(-14.0f);
        }
    }

    public static String b(xa7 xa7Var) {
        if (xa7Var == null) {
            return "";
        }
        String c1 = xa7Var.c1();
        if (c1 == null) {
            tub O0 = gj7.w1(b6f.w0).O0(Long.valueOf(-xa7.G1(xa7Var.k.peer_id)));
            if (O0 == null) {
                return "";
            }
            return O0.title;
        }
        return c1;
    }

    public static void c(TLRPC.TL_error tL_error, FrameLayout frameLayout, wie wieVar, Runnable runnable) {
        String str;
        if (tL_error != null && (str = tL_error.text) != null) {
            if (str.contains("PREMIUM_SUB_ACTIVE_UNTIL_")) {
                String format = ki6.D0().n0().format(new Date(Long.parseLong(tL_error.text.replace("PREMIUM_SUB_ACTIVE_UNTIL_", "")) * 1000));
                SpannableStringBuilder S2 = nm.S2(ki6.M0(2131749366, "GiftPremiumActivateErrorText"), aje.pj, 0, runnable, null);
                u41 u41Var = new u41(frameLayout, wieVar);
                String M0 = ki6.M0(2131749365, null);
                u41Var.I(2131623982, M0, nm.L2(S2, nm.X2("**" + format + "**"), "%1$s")).j();
                try {
                    frameLayout.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            j(frameLayout.getContext(), tL_error);
        }
    }

    public static void d(boolean z, String str, wed wedVar, TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway, Activity activity, wie wieVar) {
        boolean z2;
        boolean z3;
        int i;
        String str2;
        String str3;
        String str4;
        int i2;
        String str5;
        int i3 = tL_messageMediaGiveaway.quantity;
        String G = ki6.G(tL_messageMediaGiveaway.months, "BoldMonths", new Object[0]);
        String format = ki6.D0().s0().format(new Date(tL_messageMediaGiveaway.until_date * 1000));
        String format2 = ki6.D0().o0().format(new Date(wedVar.start_date * 1000));
        String format3 = ki6.D0().t0().format(new Date(wedVar.start_date * 1000));
        if (tL_messageMediaGiveaway.channels.size() > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((tL_messageMediaGiveaway.flags & 32) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar, activity);
        String M0 = ki6.M0(2131753449, "BoostingGiveAwayAbout");
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z3) {
            if (z) {
                str5 = "BoostingStarsGiveawayHowItWorksText";
            } else {
                str5 = "BoostingStarsGiveawayHowItWorksTextGroup";
            }
            str2 = format;
            i = 0;
            spannableStringBuilder.append((CharSequence) nm.X2(ki6.K(str5, (int) tL_messageMediaGiveaway.stars, ',', str)));
        } else {
            i = 0;
            str2 = format;
            if (z) {
                str3 = "BoostingGiveawayHowItWorksText";
            } else {
                str3 = "BoostingGiveawayHowItWorksTextGroup";
            }
            spannableStringBuilder.append((CharSequence) nm.X2(ki6.G(i3, str3, str, Integer.valueOf(i3), G)));
        }
        spannableStringBuilder.append((CharSequence) "\n\n");
        String str6 = tL_messageMediaGiveaway.prize_description;
        if (str6 != null && !str6.isEmpty()) {
            String str7 = tL_messageMediaGiveaway.prize_description;
            Object[] objArr = new Object[2];
            objArr[i] = str;
            objArr[1] = str7;
            spannableStringBuilder.append((CharSequence) nm.X2(ki6.G(i3, "BoostingGiveawayHowItWorksIncludeText", objArr)));
            spannableStringBuilder.append((CharSequence) "\n\n");
        }
        if (tL_messageMediaGiveaway.only_new_subscribers) {
            if (z2) {
                Object[] objArr2 = new Object[2];
                objArr2[i] = format2;
                objArr2[1] = format3;
                String G2 = ki6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayHowItWorksSubTextDateSeveral2", objArr2);
                Integer valueOf = Integer.valueOf(i3);
                Object[] objArr3 = new Object[4];
                objArr3[i] = str2;
                objArr3[1] = valueOf;
                objArr3[2] = str;
                objArr3[3] = G2;
                spannableStringBuilder.append((CharSequence) nm.X2(ki6.G(i3, "BoostingGiveawayHowItWorksSubTextDateSeveral1", objArr3)));
            } else {
                Integer valueOf2 = Integer.valueOf(i3);
                Object[] objArr4 = new Object[5];
                objArr4[i] = str2;
                objArr4[1] = valueOf2;
                objArr4[2] = str;
                objArr4[3] = format2;
                objArr4[4] = format3;
                spannableStringBuilder.append((CharSequence) nm.X2(ki6.G(i3, "BoostingGiveawayHowItWorksSubTextDate", objArr4)));
            }
        } else if (z2) {
            int i4 = i;
            String G3 = ki6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayHowItWorksSubTextSeveral2", new Object[i4]);
            Integer valueOf3 = Integer.valueOf(i3);
            Object[] objArr5 = new Object[4];
            objArr5[i4] = str2;
            objArr5[1] = valueOf3;
            objArr5[2] = str;
            objArr5[3] = G3;
            spannableStringBuilder.append((CharSequence) nm.X2(ki6.G(i3, "BoostingGiveawayHowItWorksSubTextSeveral1", objArr5)));
        } else {
            Integer valueOf4 = Integer.valueOf(i3);
            Object[] objArr6 = new Object[3];
            objArr6[i] = str2;
            objArr6[1] = valueOf4;
            objArr6[2] = str;
            spannableStringBuilder.append((CharSequence) nm.X2(ki6.G(i3, "BoostingGiveawayHowItWorksSubText", objArr6)));
        }
        spannableStringBuilder.append((CharSequence) "\n\n");
        if (wedVar.participating) {
            if (z2) {
                spannableStringBuilder.append((CharSequence) nm.X2(ki6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayParticipantMultiPlural", str)));
            } else {
                ss6.v("BoostingGiveawayParticipant", null, 2131753356, new Object[]{str}, spannableStringBuilder);
            }
        } else {
            String str8 = wedVar.disallowed_country;
            if (str8 != null && !str8.isEmpty()) {
                spannableStringBuilder.append((CharSequence) nm.X2(ki6.M0(2131753357, "BoostingGiveawayNotEligibleCountry")));
            } else if (wedVar.admin_disallowed_chat_id != 0) {
                tub O0 = gj7.w1(b6f.w0).O0(Long.valueOf(wedVar.admin_disallowed_chat_id));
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
                ss6.v(null, null, i2, new Object[]{str4}, spannableStringBuilder);
            } else if (wedVar.joined_too_early_date != 0) {
                ss6.v("BoostingGiveawayNotEligible", null, 2131753360, new Object[]{ki6.D0().t0().format(new Date(wedVar.joined_too_early_date * 1000))}, spannableStringBuilder);
            } else if (z2) {
                spannableStringBuilder.append((CharSequence) nm.X2(ki6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayTakePartMultiPlural", str, str2)));
            } else {
                ss6.v("BoostingGiveawayTakePart", null, 2131753321, new Object[]{str, str2}, spannableStringBuilder);
            }
        }
        zeVar.X = spannableStringBuilder;
        alertDialog$Builder.j(ki6.M0(2131747396, "OK"), new t6a((byte) 8));
        a(alertDialog$Builder.o(), false);
    }

    public static void e(boolean z, String str, xed xedVar, TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway, Activity activity, wie wieVar) {
        boolean z2;
        boolean z3;
        String str2;
        int i;
        int i2;
        String str3;
        String M0;
        String str4;
        if (tL_messageMediaGiveaway.until_date == 0) {
            tL_messageMediaGiveaway.until_date = xedVar.finish_date;
        }
        int i3 = tL_messageMediaGiveaway.quantity;
        String G = ki6.G(tL_messageMediaGiveaway.months, "BoldMonths", new Object[0]);
        String format = ki6.D0().s0().format(new Date(tL_messageMediaGiveaway.until_date * 1000));
        String format2 = ki6.D0().o0().format(new Date(xedVar.start_date * 1000));
        String format3 = ki6.D0().t0().format(new Date(xedVar.start_date * 1000));
        if (tL_messageMediaGiveaway.channels.size() > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((tL_messageMediaGiveaway.flags & 32) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar, activity);
        String M02 = ki6.M0(2131753433, "BoostingGiveawayEnd");
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M02;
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
            spannableStringBuilder.append((CharSequence) nm.X2(ki6.K(str4, (int) tL_messageMediaGiveaway.stars, ',', str)));
        } else {
            str2 = format;
            i = 1;
            i2 = 2;
            if (z) {
                str3 = "BoostingGiveawayHowItWorksTextEnd";
            } else {
                str3 = "BoostingGiveawayHowItWorksTextEndGroup";
            }
            spannableStringBuilder.append((CharSequence) nm.X2(ki6.G(i3, str3, str, Integer.valueOf(i3), G)));
        }
        spannableStringBuilder.append((CharSequence) "\n\n");
        String str5 = tL_messageMediaGiveaway.prize_description;
        if (str5 != null && !str5.isEmpty()) {
            String str6 = tL_messageMediaGiveaway.prize_description;
            Object[] objArr = new Object[i2];
            objArr[0] = str;
            objArr[i] = str6;
            spannableStringBuilder.append((CharSequence) nm.X2(ki6.G(i3, "BoostingGiveawayHowItWorksIncludeText", objArr)));
            spannableStringBuilder.append((CharSequence) "\n\n");
        }
        if (tL_messageMediaGiveaway.only_new_subscribers) {
            if (z2) {
                Object[] objArr2 = new Object[2];
                objArr2[0] = format2;
                objArr2[i] = format3;
                String G2 = ki6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayHowItWorksSubTextDateSeveral2", objArr2);
                Integer valueOf = Integer.valueOf(i3);
                Object[] objArr3 = new Object[4];
                objArr3[0] = str2;
                objArr3[i] = valueOf;
                objArr3[2] = str;
                objArr3[3] = G2;
                spannableStringBuilder.append((CharSequence) nm.X2(ki6.G(i3, "BoostingGiveawayHowItWorksSubTextDateSeveralEnd1", objArr3)));
            } else {
                Integer valueOf2 = Integer.valueOf(i3);
                Object[] objArr4 = new Object[5];
                objArr4[0] = str2;
                objArr4[i] = valueOf2;
                objArr4[2] = str;
                objArr4[3] = format2;
                objArr4[4] = format3;
                spannableStringBuilder.append((CharSequence) nm.X2(ki6.G(i3, "BoostingGiveawayHowItWorksSubTextDateEnd", objArr4)));
            }
        } else if (z2) {
            String G3 = ki6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayHowItWorksSubTextSeveral2", new Object[0]);
            Integer valueOf3 = Integer.valueOf(i3);
            Object[] objArr5 = new Object[4];
            objArr5[0] = str2;
            objArr5[i] = valueOf3;
            objArr5[2] = str;
            objArr5[3] = G3;
            spannableStringBuilder.append((CharSequence) nm.X2(ki6.G(i3, "BoostingGiveawayHowItWorksSubTextSeveralEnd1", objArr5)));
        } else {
            Integer valueOf4 = Integer.valueOf(i3);
            Object[] objArr6 = new Object[3];
            objArr6[0] = str2;
            objArr6[i] = valueOf4;
            objArr6[2] = str;
            spannableStringBuilder.append((CharSequence) nm.X2(ki6.G(i3, "BoostingGiveawayHowItWorksSubTextEnd", objArr6)));
        }
        spannableStringBuilder.append((CharSequence) " ");
        int i4 = xedVar.activated_count;
        if (i4 > 0) {
            spannableStringBuilder.append((CharSequence) nm.X2(ki6.G(i4, "BoostingGiveawayUsedLinksPlural", new Object[0])));
        }
        if (xedVar.refunded) {
            String M03 = ki6.M0(2131753438, "BoostingGiveawayCanceledByPayment");
            TextView textView = new TextView(activity);
            textView.setTextSize(i, 14.0f);
            textView.setTypeface(nm.o());
            textView.setGravity(17);
            textView.setText(M03);
            int i5 = aje.j7;
            cke.X(textView, i5, wieVar);
            ShapeDrawable a0 = aje.a0(nm.M(10.0f), nm.M(10.0f), aje.q1(0.1f, aje.u0(i5, wieVar)));
            yje K = cke.K(0.1f, i5);
            textView.setBackground(a0);
            cke.j(textView, a0, K, null, wieVar);
            textView.setPadding(nm.M(12.0f), nm.M(12.0f), nm.M(12.0f), nm.M(12.0f));
            zeVar.c = textView;
            zeVar.X = spannableStringBuilder;
            alertDialog$Builder.j(ki6.M0(2131751964, "Close"), new t6a((byte) 8));
            a(alertDialog$Builder.o(), true);
            return;
        }
        zeVar.X = spannableStringBuilder;
        if (xedVar.winner) {
            M0 = ki6.M0(2131753312, null);
            if ((xedVar.flags & 16) == 0) {
                alertDialog$Builder.j(ki6.M0(2131753314, "BoostingGiveawayViewPrize"), new ag0(xedVar, (byte) 9));
            }
            alertDialog$Builder.g(ki6.M0(2131751964, "Close"), new t6a((byte) 8));
        } else {
            M0 = ki6.M0(2131753313, "BoostingGiveawayYouNotWon");
            alertDialog$Builder.j(ki6.M0(2131751964, "Close"), new t6a((byte) 8));
        }
        ry3 ry3Var = new ry3(activity);
        yv7.i(ry3Var);
        cke.X(ry3Var, aje.d5, wieVar);
        ry3Var.setTextSize(1, 14.0f);
        ry3Var.setGravity(17);
        ry3Var.setText(M0);
        int M = nm.M(8.0f);
        int M2 = nm.M(8.0f);
        int i6 = aje.hi;
        ShapeDrawable a02 = aje.a0(M, M2, aje.u0(i6, wieVar));
        yje M3 = cke.M(i6);
        ry3Var.setBackground(a02);
        cke.j(ry3Var, a02, M3, null, wieVar);
        ry3Var.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(9.0f));
        zeVar.d = ry3Var;
        a(alertDialog$Builder.o(), false);
    }

    public static void f(e eVar, tub tubVar, boolean z) {
        if (eVar == null) {
            return;
        }
        nm.i3(new di(u41.b0(eVar), z, tubVar, eVar.getResourceProvider()), 300L);
    }

    public static void g(int i) {
        String str;
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        if (i < 60) {
            str = ki6.G(i, "Seconds", new Object[0]);
        } else if (i < 3600) {
            str = ki6.G(i / 60, "Minutes", new Object[0]);
        } else {
            int i2 = (i / 60) / 60;
            if (i2 > 2) {
                str = ki6.G(i2, "Hours", new Object[0]);
            } else {
                str = ki6.G(i2, "Hours", new Object[0]) + " " + ki6.G(i % 60, "Minutes", new Object[0]);
            }
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, R.getResourceProvider(), R.getContext());
        String M0 = ki6.M0(2131752508, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = nm.X2(ki6.a0("CantBoostTooOftenDescription", null, 2131752507, str));
        alertDialog$Builder.j(ki6.M0(2131747396, null), new pn0((byte) 4));
        alertDialog$Builder.o();
    }

    public static void h(long j) {
        SpannableStringBuilder X2;
        if (j == b6f.h(b6f.w0).n) {
            X2 = nm.X2(ki6.M0(2131753453, null));
        } else {
            boolean y = fj3.y(j);
            int i = b6f.w0;
            if (y) {
                X2 = nm.X2(ki6.a0("BoostingGiftLinkForwardedTo", null, 2131753454, gj7.w1(i).O0(Long.valueOf(-j)).title));
            } else {
                X2 = nm.X2(ki6.a0("BoostingGiftLinkForwardedTo", null, 2131753454, n6f.k(gj7.w1(i).b2(Long.valueOf(j)), true)));
            }
        }
        nm.i3(new oo0(X2, (byte) 0), 450L);
    }

    public static void i(long j, dz0 dz0Var) {
        tub O0 = gj7.w1(b6f.w0).O0(Long.valueOf(-j));
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, R.getResourceProvider(), R.getContext());
        String M0 = ki6.M0(2131753293, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = nm.X2(ki6.G(mp0.b(), "BoostingGetMoreBoostByGiftingCount", O0.title));
        alertDialog$Builder.g(ki6.M0(2131749369, "GiftPremium"), new so0(dz0Var));
        alertDialog$Builder.j(ki6.M0(2131751964, "Close"), new t6a((byte) 8));
        alertDialog$Builder.o();
    }

    public static void j(Context context, TLRPC.TL_error tL_error) {
        String str;
        if (tL_error != null && (str = tL_error.text) != null && !TextUtils.isEmpty(str)) {
            Toast.makeText(context, tL_error.text, 1).show();
        }
    }
}

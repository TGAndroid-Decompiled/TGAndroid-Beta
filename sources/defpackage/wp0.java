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
public abstract class wp0 {
    public static void a(ef efVar, boolean z) {
        f8b f8bVar = efVar.f;
        if (f8bVar != null) {
            f8bVar.setTextSize(1, 20.0f);
        }
        w14 w14Var = efVar.n;
        if (w14Var != null) {
            w14Var.setTextSize(1, 14.0f);
        }
        w14 w14Var2 = efVar.n;
        if (w14Var2 != null) {
            w14Var2.setLineSpacing(cn.M(2.5f), 1.0f);
        }
        if (!z) {
            ((ViewGroup.MarginLayoutParams) efVar.x0.getLayoutParams()).topMargin = cn.M(-14.0f);
        }
    }

    public static String b(qh7 qh7Var) {
        if (qh7Var == null) {
            return "";
        }
        String c1 = qh7Var.c1();
        if (c1 == null) {
            TLRPC.Chat O0 = cq7.w1(yuc.w0).O0(Long.valueOf(-qh7.F1(qh7Var.k.peer_id)));
            if (O0 == null) {
                return "";
            }
            return O0.title;
        }
        return c1;
    }

    public static void c(TLRPC.TL_error tL_error, FrameLayout frameLayout, z6c z6cVar, Runnable runnable) {
        String str;
        if (tL_error != null && (str = tL_error.text) != null) {
            if (str.contains("PREMIUM_SUB_ACTIVE_UNTIL_")) {
                String format = uo6.D0().n0().format(new Date(Long.parseLong(tL_error.text.replace("PREMIUM_SUB_ACTIVE_UNTIL_", "")) * 1000));
                SpannableStringBuilder R2 = cn.R2(uo6.M0(2131749366, "GiftPremiumActivateErrorText"), d7c.pj, 0, runnable, null);
                b61 b61Var = new b61(frameLayout, z6cVar);
                String M0 = uo6.M0(2131749365, null);
                b61Var.I(2131623982, M0, cn.K2(R2, cn.W2("**" + format + "**"), "%1$s")).j();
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

    public static void d(boolean z, String str, TLRPC.TL_payments_giveawayInfo tL_payments_giveawayInfo, TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway, Activity activity, z6c z6cVar) {
        boolean z2;
        boolean z3;
        int i;
        String str2;
        String str3;
        String str4;
        int i2;
        String str5;
        int i3 = tL_messageMediaGiveaway.quantity;
        String G = uo6.G(tL_messageMediaGiveaway.months, "BoldMonths", new Object[0]);
        String format = uo6.D0().s0().format(new Date(tL_messageMediaGiveaway.until_date * 1000));
        String format2 = uo6.D0().o0().format(new Date(tL_payments_giveawayInfo.start_date * 1000));
        String format3 = uo6.D0().t0().format(new Date(tL_payments_giveawayInfo.start_date * 1000));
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
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, activity);
        String M0 = uo6.M0(2131753449, "BoostingGiveAwayAbout");
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z3) {
            if (z) {
                str5 = "BoostingStarsGiveawayHowItWorksText";
            } else {
                str5 = "BoostingStarsGiveawayHowItWorksTextGroup";
            }
            str2 = format;
            i = 0;
            spannableStringBuilder.append((CharSequence) cn.W2(uo6.K(str5, (int) tL_messageMediaGiveaway.stars, ',', str)));
        } else {
            i = 0;
            str2 = format;
            if (z) {
                str3 = "BoostingGiveawayHowItWorksText";
            } else {
                str3 = "BoostingGiveawayHowItWorksTextGroup";
            }
            spannableStringBuilder.append((CharSequence) cn.W2(uo6.G(i3, str3, str, Integer.valueOf(i3), G)));
        }
        spannableStringBuilder.append((CharSequence) "\n\n");
        String str6 = tL_messageMediaGiveaway.prize_description;
        if (str6 != null && !str6.isEmpty()) {
            String str7 = tL_messageMediaGiveaway.prize_description;
            Object[] objArr = new Object[2];
            objArr[i] = str;
            objArr[1] = str7;
            spannableStringBuilder.append((CharSequence) cn.W2(uo6.G(i3, "BoostingGiveawayHowItWorksIncludeText", objArr)));
            spannableStringBuilder.append((CharSequence) "\n\n");
        }
        if (tL_messageMediaGiveaway.only_new_subscribers) {
            if (z2) {
                Object[] objArr2 = new Object[2];
                objArr2[i] = format2;
                objArr2[1] = format3;
                String G2 = uo6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayHowItWorksSubTextDateSeveral2", objArr2);
                Integer valueOf = Integer.valueOf(i3);
                Object[] objArr3 = new Object[4];
                objArr3[i] = str2;
                objArr3[1] = valueOf;
                objArr3[2] = str;
                objArr3[3] = G2;
                spannableStringBuilder.append((CharSequence) cn.W2(uo6.G(i3, "BoostingGiveawayHowItWorksSubTextDateSeveral1", objArr3)));
            } else {
                Integer valueOf2 = Integer.valueOf(i3);
                Object[] objArr4 = new Object[5];
                objArr4[i] = str2;
                objArr4[1] = valueOf2;
                objArr4[2] = str;
                objArr4[3] = format2;
                objArr4[4] = format3;
                spannableStringBuilder.append((CharSequence) cn.W2(uo6.G(i3, "BoostingGiveawayHowItWorksSubTextDate", objArr4)));
            }
        } else if (z2) {
            int i4 = i;
            String G3 = uo6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayHowItWorksSubTextSeveral2", new Object[i4]);
            Integer valueOf3 = Integer.valueOf(i3);
            Object[] objArr5 = new Object[4];
            objArr5[i4] = str2;
            objArr5[1] = valueOf3;
            objArr5[2] = str;
            objArr5[3] = G3;
            spannableStringBuilder.append((CharSequence) cn.W2(uo6.G(i3, "BoostingGiveawayHowItWorksSubTextSeveral1", objArr5)));
        } else {
            Integer valueOf4 = Integer.valueOf(i3);
            Object[] objArr6 = new Object[3];
            objArr6[i] = str2;
            objArr6[1] = valueOf4;
            objArr6[2] = str;
            spannableStringBuilder.append((CharSequence) cn.W2(uo6.G(i3, "BoostingGiveawayHowItWorksSubText", objArr6)));
        }
        spannableStringBuilder.append((CharSequence) "\n\n");
        if (tL_payments_giveawayInfo.participating) {
            if (z2) {
                spannableStringBuilder.append((CharSequence) cn.W2(uo6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayParticipantMultiPlural", str)));
            } else {
                jz6.u("BoostingGiveawayParticipant", null, 2131753356, new Object[]{str}, spannableStringBuilder);
            }
        } else {
            String str8 = tL_payments_giveawayInfo.disallowed_country;
            if (str8 != null && !str8.isEmpty()) {
                spannableStringBuilder.append((CharSequence) cn.W2(uo6.M0(2131753357, "BoostingGiveawayNotEligibleCountry")));
            } else if (tL_payments_giveawayInfo.admin_disallowed_chat_id != 0) {
                TLRPC.Chat O0 = cq7.w1(yuc.w0).O0(Long.valueOf(tL_payments_giveawayInfo.admin_disallowed_chat_id));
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
                jz6.u(null, null, i2, new Object[]{str4}, spannableStringBuilder);
            } else if (tL_payments_giveawayInfo.joined_too_early_date != 0) {
                jz6.u("BoostingGiveawayNotEligible", null, 2131753360, new Object[]{uo6.D0().t0().format(new Date(tL_payments_giveawayInfo.joined_too_early_date * 1000))}, spannableStringBuilder);
            } else if (z2) {
                spannableStringBuilder.append((CharSequence) cn.W2(uo6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayTakePartMultiPlural", str, str2)));
            } else {
                jz6.u("BoostingGiveawayTakePart", null, 2131753321, new Object[]{str, str2}, spannableStringBuilder);
            }
        }
        efVar.X = spannableStringBuilder;
        alertDialog$Builder.j(uo6.M0(2131747396, "OK"), new wfa((byte) 8));
        a(alertDialog$Builder.o(), false);
    }

    public static void e(boolean z, String str, TLRPC.TL_payments_giveawayInfoResults tL_payments_giveawayInfoResults, TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway, Activity activity, z6c z6cVar) {
        boolean z2;
        boolean z3;
        String str2;
        int i;
        int i2;
        String str3;
        String M0;
        String str4;
        if (tL_messageMediaGiveaway.until_date == 0) {
            tL_messageMediaGiveaway.until_date = tL_payments_giveawayInfoResults.finish_date;
        }
        int i3 = tL_messageMediaGiveaway.quantity;
        String G = uo6.G(tL_messageMediaGiveaway.months, "BoldMonths", new Object[0]);
        String format = uo6.D0().s0().format(new Date(tL_messageMediaGiveaway.until_date * 1000));
        String format2 = uo6.D0().o0().format(new Date(tL_payments_giveawayInfoResults.start_date * 1000));
        String format3 = uo6.D0().t0().format(new Date(tL_payments_giveawayInfoResults.start_date * 1000));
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
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, activity);
        String M02 = uo6.M0(2131753433, "BoostingGiveawayEnd");
        ef efVar = alertDialog$Builder.a;
        efVar.V = M02;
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
            spannableStringBuilder.append((CharSequence) cn.W2(uo6.K(str4, (int) tL_messageMediaGiveaway.stars, ',', str)));
        } else {
            str2 = format;
            i = 1;
            i2 = 2;
            if (z) {
                str3 = "BoostingGiveawayHowItWorksTextEnd";
            } else {
                str3 = "BoostingGiveawayHowItWorksTextEndGroup";
            }
            spannableStringBuilder.append((CharSequence) cn.W2(uo6.G(i3, str3, str, Integer.valueOf(i3), G)));
        }
        spannableStringBuilder.append((CharSequence) "\n\n");
        String str5 = tL_messageMediaGiveaway.prize_description;
        if (str5 != null && !str5.isEmpty()) {
            String str6 = tL_messageMediaGiveaway.prize_description;
            Object[] objArr = new Object[i2];
            objArr[0] = str;
            objArr[i] = str6;
            spannableStringBuilder.append((CharSequence) cn.W2(uo6.G(i3, "BoostingGiveawayHowItWorksIncludeText", objArr)));
            spannableStringBuilder.append((CharSequence) "\n\n");
        }
        if (tL_messageMediaGiveaway.only_new_subscribers) {
            if (z2) {
                Object[] objArr2 = new Object[2];
                objArr2[0] = format2;
                objArr2[i] = format3;
                String G2 = uo6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayHowItWorksSubTextDateSeveral2", objArr2);
                Integer valueOf = Integer.valueOf(i3);
                Object[] objArr3 = new Object[4];
                objArr3[0] = str2;
                objArr3[i] = valueOf;
                objArr3[2] = str;
                objArr3[3] = G2;
                spannableStringBuilder.append((CharSequence) cn.W2(uo6.G(i3, "BoostingGiveawayHowItWorksSubTextDateSeveralEnd1", objArr3)));
            } else {
                Integer valueOf2 = Integer.valueOf(i3);
                Object[] objArr4 = new Object[5];
                objArr4[0] = str2;
                objArr4[i] = valueOf2;
                objArr4[2] = str;
                objArr4[3] = format2;
                objArr4[4] = format3;
                spannableStringBuilder.append((CharSequence) cn.W2(uo6.G(i3, "BoostingGiveawayHowItWorksSubTextDateEnd", objArr4)));
            }
        } else if (z2) {
            String G3 = uo6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayHowItWorksSubTextSeveral2", new Object[0]);
            Integer valueOf3 = Integer.valueOf(i3);
            Object[] objArr5 = new Object[4];
            objArr5[0] = str2;
            objArr5[i] = valueOf3;
            objArr5[2] = str;
            objArr5[3] = G3;
            spannableStringBuilder.append((CharSequence) cn.W2(uo6.G(i3, "BoostingGiveawayHowItWorksSubTextSeveralEnd1", objArr5)));
        } else {
            Integer valueOf4 = Integer.valueOf(i3);
            Object[] objArr6 = new Object[3];
            objArr6[0] = str2;
            objArr6[i] = valueOf4;
            objArr6[2] = str;
            spannableStringBuilder.append((CharSequence) cn.W2(uo6.G(i3, "BoostingGiveawayHowItWorksSubTextEnd", objArr6)));
        }
        spannableStringBuilder.append((CharSequence) " ");
        int i4 = tL_payments_giveawayInfoResults.activated_count;
        if (i4 > 0) {
            spannableStringBuilder.append((CharSequence) cn.W2(uo6.G(i4, "BoostingGiveawayUsedLinksPlural", new Object[0])));
        }
        if (tL_payments_giveawayInfoResults.refunded) {
            String M03 = uo6.M0(2131753438, "BoostingGiveawayCanceledByPayment");
            TextView textView = new TextView(activity);
            textView.setTextSize(i, 14.0f);
            textView.setTypeface(cn.o());
            textView.setGravity(17);
            textView.setText(M03);
            int i5 = d7c.j7;
            f8c.X(textView, i5, z6cVar);
            ShapeDrawable a0 = d7c.a0(cn.M(10.0f), cn.M(10.0f), d7c.q1(0.1f, d7c.u0(i5, z6cVar)));
            b8c K = f8c.K(0.1f, i5);
            textView.setBackground(a0);
            f8c.j(textView, a0, K, null, z6cVar);
            textView.setPadding(cn.M(12.0f), cn.M(12.0f), cn.M(12.0f), cn.M(12.0f));
            efVar.c = textView;
            efVar.X = spannableStringBuilder;
            alertDialog$Builder.j(uo6.M0(2131751964, "Close"), new wfa((byte) 8));
            a(alertDialog$Builder.o(), true);
            return;
        }
        efVar.X = spannableStringBuilder;
        if (tL_payments_giveawayInfoResults.winner) {
            M0 = uo6.M0(2131753312, null);
            if ((tL_payments_giveawayInfoResults.flags & 16) == 0) {
                alertDialog$Builder.j(uo6.M0(2131753314, "BoostingGiveawayViewPrize"), new wg0(tL_payments_giveawayInfoResults, (byte) 9));
            }
            alertDialog$Builder.g(uo6.M0(2131751964, "Close"), new wfa((byte) 8));
        } else {
            M0 = uo6.M0(2131753313, "BoostingGiveawayYouNotWon");
            alertDialog$Builder.j(uo6.M0(2131751964, "Close"), new wfa((byte) 8));
        }
        w14 w14Var = new w14(activity);
        v28.i(w14Var);
        f8c.X(w14Var, d7c.d5, z6cVar);
        w14Var.setTextSize(1, 14.0f);
        w14Var.setGravity(17);
        w14Var.setText(M0);
        int M = cn.M(8.0f);
        int M2 = cn.M(8.0f);
        int i6 = d7c.hi;
        ShapeDrawable a02 = d7c.a0(M, M2, d7c.u0(i6, z6cVar));
        b8c M3 = f8c.M(i6);
        w14Var.setBackground(a02);
        f8c.j(w14Var, a02, M3, null, z6cVar);
        w14Var.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(9.0f));
        efVar.d = w14Var;
        a(alertDialog$Builder.o(), false);
    }

    public static void f(e eVar, TLRPC.Chat chat, boolean z) {
        if (eVar == null) {
            return;
        }
        cn.h3(new gi(b61.b0(eVar), z, chat, eVar.getResourceProvider()), 300L);
    }

    public static void g(int i) {
        String str;
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        if (i < 60) {
            str = uo6.G(i, "Seconds", new Object[0]);
        } else if (i < 3600) {
            str = uo6.G(i / 60, "Minutes", new Object[0]);
        } else {
            int i2 = (i / 60) / 60;
            if (i2 > 2) {
                str = uo6.G(i2, "Hours", new Object[0]);
            } else {
                str = uo6.G(i2, "Hours", new Object[0]) + " " + uo6.G(i % 60, "Minutes", new Object[0]);
            }
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, R.getResourceProvider(), R.getContext());
        String M0 = uo6.M0(2131752508, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = cn.W2(uo6.a0("CantBoostTooOftenDescription", null, 2131752507, str));
        alertDialog$Builder.j(uo6.M0(2131747396, null), new oo0((byte) 4));
        alertDialog$Builder.o();
    }

    public static void h(long j) {
        SpannableStringBuilder W2;
        if (j == yuc.h(yuc.w0).n) {
            W2 = cn.W2(uo6.M0(2131753453, null));
        } else {
            boolean y = im3.y(j);
            int i = yuc.w0;
            if (y) {
                W2 = cn.W2(uo6.a0("BoostingGiftLinkForwardedTo", null, 2131753454, cq7.w1(i).O0(Long.valueOf(-j)).title));
            } else {
                W2 = cn.W2(uo6.a0("BoostingGiftLinkForwardedTo", null, 2131753454, lvc.k(cq7.w1(i).b2(Long.valueOf(j)), true)));
            }
        }
        cn.h3(new np0(W2, (byte) 0), 450L);
    }

    public static void i(long j, h01 h01Var) {
        TLRPC.Chat O0 = cq7.w1(yuc.w0).O0(Long.valueOf(-j));
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, R.getResourceProvider(), R.getContext());
        String M0 = uo6.M0(2131753293, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = cn.W2(uo6.G(mq0.b(), "BoostingGetMoreBoostByGiftingCount", O0.title));
        alertDialog$Builder.g(uo6.M0(2131749369, "GiftPremium"), new rp0(h01Var));
        alertDialog$Builder.j(uo6.M0(2131751964, "Close"), new wfa((byte) 8));
        alertDialog$Builder.o();
    }

    public static void j(Context context, TLRPC.TL_error tL_error) {
        String str;
        if (tL_error != null && (str = tL_error.text) != null && !TextUtils.isEmpty(str)) {
            Toast.makeText(context, tL_error.text, 1).show();
        }
    }
}

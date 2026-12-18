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
    public static void a(ee eeVar, boolean z) {
        h7b h7bVar = eeVar.f;
        if (h7bVar != null) {
            h7bVar.setTextSize(1, 20.0f);
        }
        r04 r04Var = eeVar.n;
        if (r04Var != null) {
            r04Var.setTextSize(1, 14.0f);
        }
        r04 r04Var2 = eeVar.n;
        if (r04Var2 != null) {
            r04Var2.setLineSpacing(cm.M(2.5f), 1.0f);
        }
        if (!z) {
            ((ViewGroup.MarginLayoutParams) eeVar.x0.getLayoutParams()).topMargin = cm.M(-14.0f);
        }
    }

    public static String b(ug7 ug7Var) {
        if (ug7Var == null) {
            return "";
        }
        String Z0 = ug7Var.Z0();
        if (Z0 == null) {
            TLRPC.Chat M0 = ep7.s1(ztc.w0).M0(Long.valueOf(-ug7.C1(ug7Var.k.peer_id)));
            if (M0 == null) {
                return "";
            }
            return M0.title;
        }
        return Z0;
    }

    public static void c(TLRPC.TL_error tL_error, FrameLayout frameLayout, f6c f6cVar, Runnable runnable) {
        String str;
        if (tL_error != null && (str = tL_error.text) != null) {
            if (str.contains("PREMIUM_SUB_ACTIVE_UNTIL_")) {
                String format = on6.D0().n0().format(new Date(Long.parseLong(tL_error.text.replace("PREMIUM_SUB_ACTIVE_UNTIL_", "")) * 1000));
                SpannableStringBuilder Q2 = cm.Q2(on6.M0(2131749409, "GiftPremiumActivateErrorText"), j6c.pj, 0, runnable, null);
                d51 d51Var = new d51(frameLayout, f6cVar);
                String M0 = on6.M0(2131749408, null);
                d51Var.I(2131623982, M0, cm.J2(Q2, cm.V2("**" + format + "**"), "%1$s")).j();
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

    public static void d(boolean z, String str, TLRPC.TL_payments_giveawayInfo tL_payments_giveawayInfo, TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway, Activity activity, f6c f6cVar) {
        boolean z2;
        boolean z3;
        int i;
        String str2;
        String str3;
        String str4;
        int i2;
        String str5;
        int i3 = tL_messageMediaGiveaway.quantity;
        String G = on6.G(tL_messageMediaGiveaway.months, "BoldMonths", new Object[0]);
        String format = on6.D0().s0().format(new Date(tL_messageMediaGiveaway.until_date * 1000));
        String format2 = on6.D0().o0().format(new Date(tL_payments_giveawayInfo.start_date * 1000));
        String format3 = on6.D0().t0().format(new Date(tL_payments_giveawayInfo.start_date * 1000));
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
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, activity);
        String M0 = on6.M0(2131753481, "BoostingGiveAwayAbout");
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z3) {
            if (z) {
                str5 = "BoostingStarsGiveawayHowItWorksText";
            } else {
                str5 = "BoostingStarsGiveawayHowItWorksTextGroup";
            }
            str2 = format;
            i = 0;
            spannableStringBuilder.append((CharSequence) cm.V2(on6.K(str5, (int) tL_messageMediaGiveaway.stars, ',', str)));
        } else {
            i = 0;
            str2 = format;
            if (z) {
                str3 = "BoostingGiveawayHowItWorksText";
            } else {
                str3 = "BoostingGiveawayHowItWorksTextGroup";
            }
            spannableStringBuilder.append((CharSequence) cm.V2(on6.G(i3, str3, str, Integer.valueOf(i3), G)));
        }
        spannableStringBuilder.append((CharSequence) "\n\n");
        String str6 = tL_messageMediaGiveaway.prize_description;
        if (str6 != null && !str6.isEmpty()) {
            String str7 = tL_messageMediaGiveaway.prize_description;
            Object[] objArr = new Object[2];
            objArr[i] = str;
            objArr[1] = str7;
            spannableStringBuilder.append((CharSequence) cm.V2(on6.G(i3, "BoostingGiveawayHowItWorksIncludeText", objArr)));
            spannableStringBuilder.append((CharSequence) "\n\n");
        }
        if (tL_messageMediaGiveaway.only_new_subscribers) {
            if (z2) {
                Object[] objArr2 = new Object[2];
                objArr2[i] = format2;
                objArr2[1] = format3;
                String G2 = on6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayHowItWorksSubTextDateSeveral2", objArr2);
                Integer valueOf = Integer.valueOf(i3);
                Object[] objArr3 = new Object[4];
                objArr3[i] = str2;
                objArr3[1] = valueOf;
                objArr3[2] = str;
                objArr3[3] = G2;
                spannableStringBuilder.append((CharSequence) cm.V2(on6.G(i3, "BoostingGiveawayHowItWorksSubTextDateSeveral1", objArr3)));
            } else {
                Integer valueOf2 = Integer.valueOf(i3);
                Object[] objArr4 = new Object[5];
                objArr4[i] = str2;
                objArr4[1] = valueOf2;
                objArr4[2] = str;
                objArr4[3] = format2;
                objArr4[4] = format3;
                spannableStringBuilder.append((CharSequence) cm.V2(on6.G(i3, "BoostingGiveawayHowItWorksSubTextDate", objArr4)));
            }
        } else if (z2) {
            int i4 = i;
            String G3 = on6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayHowItWorksSubTextSeveral2", new Object[i4]);
            Integer valueOf3 = Integer.valueOf(i3);
            Object[] objArr5 = new Object[4];
            objArr5[i4] = str2;
            objArr5[1] = valueOf3;
            objArr5[2] = str;
            objArr5[3] = G3;
            spannableStringBuilder.append((CharSequence) cm.V2(on6.G(i3, "BoostingGiveawayHowItWorksSubTextSeveral1", objArr5)));
        } else {
            Integer valueOf4 = Integer.valueOf(i3);
            Object[] objArr6 = new Object[3];
            objArr6[i] = str2;
            objArr6[1] = valueOf4;
            objArr6[2] = str;
            spannableStringBuilder.append((CharSequence) cm.V2(on6.G(i3, "BoostingGiveawayHowItWorksSubText", objArr6)));
        }
        spannableStringBuilder.append((CharSequence) "\n\n");
        if (tL_payments_giveawayInfo.participating) {
            if (z2) {
                spannableStringBuilder.append((CharSequence) cm.V2(on6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayParticipantMultiPlural", str)));
            } else {
                ny6.t("BoostingGiveawayParticipant", null, 2131753388, new Object[]{str}, spannableStringBuilder);
            }
        } else {
            String str8 = tL_payments_giveawayInfo.disallowed_country;
            if (str8 != null && !str8.isEmpty()) {
                spannableStringBuilder.append((CharSequence) cm.V2(on6.M0(2131753389, "BoostingGiveawayNotEligibleCountry")));
            } else if (tL_payments_giveawayInfo.admin_disallowed_chat_id != 0) {
                TLRPC.Chat M02 = ep7.s1(ztc.w0).M0(Long.valueOf(tL_payments_giveawayInfo.admin_disallowed_chat_id));
                if (M02 != null) {
                    str4 = M02.title;
                } else {
                    str4 = "";
                }
                if (z) {
                    i2 = 2131753391;
                } else {
                    i2 = 2131753390;
                }
                ny6.t(null, null, i2, new Object[]{str4}, spannableStringBuilder);
            } else if (tL_payments_giveawayInfo.joined_too_early_date != 0) {
                ny6.t("BoostingGiveawayNotEligible", null, 2131753392, new Object[]{on6.D0().t0().format(new Date(tL_payments_giveawayInfo.joined_too_early_date * 1000))}, spannableStringBuilder);
            } else if (z2) {
                spannableStringBuilder.append((CharSequence) cm.V2(on6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayTakePartMultiPlural", str, str2)));
            } else {
                ny6.t("BoostingGiveawayTakePart", null, 2131753353, new Object[]{str, str2}, spannableStringBuilder);
            }
        }
        eeVar.X = spannableStringBuilder;
        alertDialog$Builder.j(on6.M0(2131747437, "OK"), new ffa((byte) 8));
        a(alertDialog$Builder.o(), false);
    }

    public static void e(boolean z, String str, TLRPC.TL_payments_giveawayInfoResults tL_payments_giveawayInfoResults, TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway, Activity activity, f6c f6cVar) {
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
        String G = on6.G(tL_messageMediaGiveaway.months, "BoldMonths", new Object[0]);
        String format = on6.D0().s0().format(new Date(tL_messageMediaGiveaway.until_date * 1000));
        String format2 = on6.D0().o0().format(new Date(tL_payments_giveawayInfoResults.start_date * 1000));
        String format3 = on6.D0().t0().format(new Date(tL_payments_giveawayInfoResults.start_date * 1000));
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
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, activity);
        String M02 = on6.M0(2131753465, "BoostingGiveawayEnd");
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M02;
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
            spannableStringBuilder.append((CharSequence) cm.V2(on6.K(str4, (int) tL_messageMediaGiveaway.stars, ',', str)));
        } else {
            str2 = format;
            i = 1;
            i2 = 2;
            if (z) {
                str3 = "BoostingGiveawayHowItWorksTextEnd";
            } else {
                str3 = "BoostingGiveawayHowItWorksTextEndGroup";
            }
            spannableStringBuilder.append((CharSequence) cm.V2(on6.G(i3, str3, str, Integer.valueOf(i3), G)));
        }
        spannableStringBuilder.append((CharSequence) "\n\n");
        String str5 = tL_messageMediaGiveaway.prize_description;
        if (str5 != null && !str5.isEmpty()) {
            String str6 = tL_messageMediaGiveaway.prize_description;
            Object[] objArr = new Object[i2];
            objArr[0] = str;
            objArr[i] = str6;
            spannableStringBuilder.append((CharSequence) cm.V2(on6.G(i3, "BoostingGiveawayHowItWorksIncludeText", objArr)));
            spannableStringBuilder.append((CharSequence) "\n\n");
        }
        if (tL_messageMediaGiveaway.only_new_subscribers) {
            if (z2) {
                Object[] objArr2 = new Object[2];
                objArr2[0] = format2;
                objArr2[i] = format3;
                String G2 = on6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayHowItWorksSubTextDateSeveral2", objArr2);
                Integer valueOf = Integer.valueOf(i3);
                Object[] objArr3 = new Object[4];
                objArr3[0] = str2;
                objArr3[i] = valueOf;
                objArr3[2] = str;
                objArr3[3] = G2;
                spannableStringBuilder.append((CharSequence) cm.V2(on6.G(i3, "BoostingGiveawayHowItWorksSubTextDateSeveralEnd1", objArr3)));
            } else {
                Integer valueOf2 = Integer.valueOf(i3);
                Object[] objArr4 = new Object[5];
                objArr4[0] = str2;
                objArr4[i] = valueOf2;
                objArr4[2] = str;
                objArr4[3] = format2;
                objArr4[4] = format3;
                spannableStringBuilder.append((CharSequence) cm.V2(on6.G(i3, "BoostingGiveawayHowItWorksSubTextDateEnd", objArr4)));
            }
        } else if (z2) {
            String G3 = on6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayHowItWorksSubTextSeveral2", new Object[0]);
            Integer valueOf3 = Integer.valueOf(i3);
            Object[] objArr5 = new Object[4];
            objArr5[0] = str2;
            objArr5[i] = valueOf3;
            objArr5[2] = str;
            objArr5[3] = G3;
            spannableStringBuilder.append((CharSequence) cm.V2(on6.G(i3, "BoostingGiveawayHowItWorksSubTextSeveralEnd1", objArr5)));
        } else {
            Integer valueOf4 = Integer.valueOf(i3);
            Object[] objArr6 = new Object[3];
            objArr6[0] = str2;
            objArr6[i] = valueOf4;
            objArr6[2] = str;
            spannableStringBuilder.append((CharSequence) cm.V2(on6.G(i3, "BoostingGiveawayHowItWorksSubTextEnd", objArr6)));
        }
        spannableStringBuilder.append((CharSequence) " ");
        int i4 = tL_payments_giveawayInfoResults.activated_count;
        if (i4 > 0) {
            spannableStringBuilder.append((CharSequence) cm.V2(on6.G(i4, "BoostingGiveawayUsedLinksPlural", new Object[0])));
        }
        if (tL_payments_giveawayInfoResults.refunded) {
            String M03 = on6.M0(2131753470, "BoostingGiveawayCanceledByPayment");
            TextView textView = new TextView(activity);
            textView.setTextSize(i, 14.0f);
            textView.setTypeface(cm.o());
            textView.setGravity(17);
            textView.setText(M03);
            int i5 = j6c.j7;
            m7c.X(textView, i5, f6cVar);
            ShapeDrawable Z = j6c.Z(cm.M(10.0f), cm.M(10.0f), j6c.p1(0.1f, j6c.u0(i5, f6cVar)));
            i7c K = m7c.K(0.1f, i5);
            textView.setBackground(Z);
            m7c.j(textView, Z, K, null, f6cVar);
            textView.setPadding(cm.M(12.0f), cm.M(12.0f), cm.M(12.0f), cm.M(12.0f));
            eeVar.c = textView;
            eeVar.X = spannableStringBuilder;
            alertDialog$Builder.j(on6.M0(2131752000, "Close"), new ffa((byte) 8));
            a(alertDialog$Builder.o(), true);
            return;
        }
        eeVar.X = spannableStringBuilder;
        if (tL_payments_giveawayInfoResults.winner) {
            M0 = on6.M0(2131753344, null);
            if ((tL_payments_giveawayInfoResults.flags & 16) == 0) {
                alertDialog$Builder.j(on6.M0(2131753346, "BoostingGiveawayViewPrize"), new xh0(tL_payments_giveawayInfoResults, (byte) 7));
            }
            alertDialog$Builder.g(on6.M0(2131752000, "Close"), new ffa((byte) 8));
        } else {
            M0 = on6.M0(2131753345, "BoostingGiveawayYouNotWon");
            alertDialog$Builder.j(on6.M0(2131752000, "Close"), new ffa((byte) 8));
        }
        r04 r04Var = new r04(activity);
        v18.i(r04Var);
        m7c.X(r04Var, j6c.d5, f6cVar);
        r04Var.setTextSize(1, 14.0f);
        r04Var.setGravity(17);
        r04Var.setText(M0);
        int M = cm.M(8.0f);
        int M2 = cm.M(8.0f);
        int i6 = j6c.hi;
        ShapeDrawable Z2 = j6c.Z(M, M2, j6c.u0(i6, f6cVar));
        i7c M3 = m7c.M(i6);
        r04Var.setBackground(Z2);
        m7c.j(r04Var, Z2, M3, null, f6cVar);
        r04Var.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(9.0f));
        eeVar.d = r04Var;
        a(alertDialog$Builder.o(), false);
    }

    public static void f(e eVar, TLRPC.Chat chat, boolean z) {
        if (eVar == null) {
            return;
        }
        cm.g3(new gh(d51.b0(eVar), z, chat, eVar.getResourceProvider()), 300L);
    }

    public static void g(int i) {
        String str;
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        if (i < 60) {
            str = on6.G(i, "Seconds", new Object[0]);
        } else if (i < 3600) {
            str = on6.G(i / 60, "Minutes", new Object[0]);
        } else {
            int i2 = (i / 60) / 60;
            if (i2 > 2) {
                str = on6.G(i2, "Hours", new Object[0]);
            } else {
                str = on6.G(i2, "Hours", new Object[0]) + " " + on6.G(i % 60, "Minutes", new Object[0]);
            }
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, Q.getResourceProvider(), Q.getContext());
        String M0 = on6.M0(2131752540, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = cm.V2(on6.a0("CantBoostTooOftenDescription", null, 2131752539, str));
        alertDialog$Builder.j(on6.M0(2131747437, null), new pn0((byte) 4));
        alertDialog$Builder.o();
    }

    public static void h(long j) {
        SpannableStringBuilder V2;
        if (j == ztc.h(ztc.w0).n) {
            V2 = cm.V2(on6.M0(2131753485, null));
        } else {
            boolean y = gl3.y(j);
            int i = ztc.w0;
            if (y) {
                V2 = cm.V2(on6.a0("BoostingGiftLinkForwardedTo", null, 2131753486, ep7.s1(i).M0(Long.valueOf(-j)).title));
            } else {
                V2 = cm.V2(on6.a0("BoostingGiftLinkForwardedTo", null, 2131753486, muc.k(ep7.s1(i).X1(Long.valueOf(j)), true)));
            }
        }
        cm.g3(new oo0(V2, (byte) 0), 450L);
    }

    public static void i(long j, jz0 jz0Var) {
        TLRPC.Chat M0 = ep7.s1(ztc.w0).M0(Long.valueOf(-j));
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, Q.getResourceProvider(), Q.getContext());
        String M02 = on6.M0(2131753325, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M02;
        eeVar.X = cm.V2(on6.G(np0.b(), "BoostingGetMoreBoostByGiftingCount", M0.title));
        alertDialog$Builder.g(on6.M0(2131749412, "GiftPremium"), new so0(jz0Var));
        alertDialog$Builder.j(on6.M0(2131752000, "Close"), new ffa((byte) 8));
        alertDialog$Builder.o();
    }

    public static void j(Context context, TLRPC.TL_error tL_error) {
        String str;
        if (tL_error != null && (str = tL_error.text) != null && !TextUtils.isEmpty(str)) {
            Toast.makeText(context, tL_error.text, 1).show();
        }
    }
}

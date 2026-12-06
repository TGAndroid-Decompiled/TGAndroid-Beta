package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class yh1 extends na {
    public int d = -1;
    public int e = -1;
    public final ai1 f;

    public yh1(ai1 ai1Var) {
        this.f = ai1Var;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        return ((zh1) this.f.y.get(ef9Var.b())).b;
    }

    @Override
    public final int b() {
        return this.f.y.size();
    }

    @Override
    public final int d(int i) {
        return ((zh1) this.f.y.get(i)).a;
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        ai1 ai1Var;
        int i2;
        zh1 zh1Var;
        String a0;
        int i3 = ef9Var.f;
        if (i3 != 4) {
            if (i3 != 1 && i3 != 12) {
                if (i3 == 0) {
                    f9b f9bVar = (f9b) ef9Var.a;
                    f9bVar.a(Integer.toString(this.f.d.level), 0, null, fg6.M0(2131753145, null));
                    ai1 ai1Var2 = this.f;
                    TL_stats.TL_statsPercentValue tL_statsPercentValue = ai1Var2.d.premium_audience;
                    int i4 = 2131746716;
                    if (tL_statsPercentValue != null) {
                        double d = tL_statsPercentValue.total;
                        if (d != 0.0d) {
                            String str = "≈" + ((int) this.f.d.premium_audience.part);
                            String concat = String.format(Locale.US, "%.1f", Float.valueOf((((float) tL_statsPercentValue.part) / ((float) d)) * 100.0f)).concat("%");
                            if (se2.V(this.f.J)) {
                                i4 = 2131746606;
                            }
                            f9bVar.a(str, 1, concat, fg6.M0(i4, null));
                            f9bVar.a(String.valueOf(this.f.d.boosts), 2, null, fg6.M0(2131753148, null));
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.f.d;
                            f9bVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts)), 3, null, fg6.M0(2131753143, null));
                            return;
                        }
                    }
                    if (se2.V(ai1Var2.J)) {
                        i4 = 2131746606;
                    }
                    f9bVar.a("≈0", 1, "0%", fg6.M0(i4, null));
                    f9bVar.a(String.valueOf(this.f.d.boosts), 2, null, fg6.M0(2131753148, null));
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.f.d;
                    f9bVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts)), 3, null, fg6.M0(2131753143, null));
                    return;
                } else if (i3 == 5) {
                    TL_stories.Boost boost = ((zh1) this.f.y.get(i)).d;
                    TLRPC.User X1 = qh7.s1(this.f.b).X1(Long.valueOf(boost.user_id));
                    x15 x15Var = (x15) ef9Var.a;
                    int i5 = boost.multiplier;
                    int i6 = boost.expires;
                    if (i5 > 1) {
                        a0 = fg6.a0("BoostsExpireOn", null, 2131753147, fg6.r(i6, false));
                    } else {
                        a0 = fg6.a0("BoostExpireOn", null, 2131753647, fg6.r(i6, false));
                    }
                    x15Var.d(X1, nx2.p(X1), a0, !((zh1) this.f.y.get(i)).f);
                    x15Var.setStatus(boost);
                    x15Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 6) {
                    ((atb) ef9Var.a).setText(((zh1) this.f.y.get(i)).c);
                    return;
                } else if (i3 == 9) {
                    zn6 zn6Var = (zn6) ef9Var.a;
                    ai1 ai1Var3 = this.f;
                    if (ai1Var3.E == 0) {
                        zn6Var.b(2131230874, 5, fg6.G(ai1Var3.s, "BoostingShowMoreBoosts", new Object[0]), false);
                        return;
                    } else {
                        zn6Var.b(2131230874, 5, fg6.G(ai1Var3.x, "BoostingShowMoreGifts", new Object[0]), false);
                        return;
                    }
                } else if (i3 == 3) {
                    ((w96) ef9Var.a).setLink(((zh1) this.f.y.get(i)).c);
                    return;
                } else if (i3 == 11) {
                    TL_stories.PrepaidGiveaway prepaidGiveaway = ((zh1) this.f.y.get(i)).e;
                    a25 a25Var = (a25) ef9Var.a;
                    if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                        a25Var.d(prepaidGiveaway, fg6.G(prepaidGiveaway.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), fg6.G(prepaidGiveaway.quantity, "BoostingSubscriptionsCountPlural", fg6.G(((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months, "PrepaidGiveawayMonths", new Object[0])), !zh1Var.f);
                    } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                        TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
                        a25Var.d(prepaidGiveaway, fg6.H(',', "BoostingStarsCountPlural", (int) tL_prepaidStarsGiveaway.stars), fg6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]), !zh1Var.f);
                    }
                    a25Var.setImage(prepaidGiveaway);
                    a25Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 13) {
                    int i7 = this.d;
                    ai1 ai1Var4 = this.f;
                    int i8 = ai1Var4.P;
                    if (i7 != i8 || this.e != ai1Var4.O) {
                        this.d = i8;
                        this.e = ai1Var4.O;
                        ai1Var4.f.f();
                        ai1 ai1Var5 = this.f;
                        ai1Var5.f.a(0, fg6.G(ai1Var5.P, "BoostingBoostsCount", new Object[0]), null);
                        if (qh7.s1(this.f.b).n4.Z1.f && (i2 = (ai1Var = this.f).O) > 0 && i2 != ai1Var.P) {
                            ai1Var.f.a(1, fg6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                        }
                        ai1 ai1Var6 = this.f;
                        ai1Var6.f.setInitialTabId(ai1Var6.E);
                        this.f.f.c();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
            xl1 xl1Var = (xl1) ef9Var.a;
            xl1Var.setTitle(((zh1) this.f.y.get(i)).c);
            xl1Var.c(false);
            if (ef9Var.f == 12) {
                xl1Var.setPadding(ul.M(3.0f), xl1Var.getPaddingTop(), xl1Var.getPaddingRight(), xl1Var.getPaddingBottom());
            }
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        ku kuVar;
        int i2;
        ai1 ai1Var = this.f;
        nvb nvbVar = ai1Var.e;
        l9b l9bVar = ai1Var.c;
        switch (i) {
            case 0:
                kuVar = new f9b(ai1Var.getContext(), 2);
                break;
            case 1:
                View xl1Var = new xl1(ai1Var.getContext(), null);
                xl1Var.setPadding(xl1Var.getPaddingLeft(), ul.M(16.0f), xl1Var.getRight(), ul.M(16.0f));
                kuVar = xl1Var;
                break;
            case 2:
                Context context = viewGroup.getContext();
                int i3 = svb.a7;
                View xjaVar = new xja(context, svb.x0(null, i3, false), 0);
                qwb.h(i3, null, xjaVar);
                kuVar = xjaVar;
                break;
            case 3:
                w96 w96Var = new w96(ai1Var.getContext(), ai1Var.c, null, false, false);
                w96Var.d.setVisibility(8);
                w96Var.a.setGravity(17);
                w96Var.h.setVisibility(8);
                w96Var.w.setVisibility(8);
                w96Var.setPadding(ul.M(11.0f), 0, ul.M(11.0f), ul.M(24.0f));
                kuVar = w96Var;
                break;
            case 4:
                LimitPreviewView limitPreviewView = new LimitPreviewView(ai1Var.getContext(), 2131231132, 0, 0, ai1Var.e);
                limitPreviewView.d0 = true;
                limitPreviewView.setTag(-33024);
                limitPreviewView.setPadding(0, ul.M(20.0f), 0, ul.M(20.0f));
                limitPreviewView.h(ai1Var.d, false);
                kuVar = limitPreviewView;
                break;
            case 5:
                kuVar = new x15(ai1Var.getContext());
                break;
            case 6:
                kuVar = new atb(20, nvbVar, viewGroup.getContext());
                break;
            case 7:
                kuVar = new en4(ai1Var.getContext(), 8, (byte) 0);
                break;
            case 8:
                b6 b6Var = new b6(ai1Var.getContext(), (byte) 3);
                TextView textView = new TextView(ai1Var.getContext());
                if (se2.V(ai1Var.J)) {
                    i2 = 2131747913;
                } else {
                    i2 = 2131747914;
                }
                xg4.u(14.0f, i2, 1, textView, null);
                qwb.X(textView, svb.y6, null);
                textView.setGravity(17);
                b6Var.addView(textView, n0f.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                kuVar = b6Var;
                break;
            case 9:
                gp0 gp0Var = new gp0(ai1Var.getContext(), null, (byte) 1);
                gp0Var.a(svb.v6, svb.u6);
                kuVar = gp0Var;
                break;
            case 10:
                ksb ksbVar = new ksb(ai1Var.getContext());
                ksbVar.o(2131232180, fg6.a0("BoostingGetBoostsViaGifts", null, 2131753498, new Object[0]), false);
                ksbVar.s = 64;
                int i4 = svb.q6;
                ksbVar.g(i4, i4);
                kuVar = ksbVar;
                break;
            case 11:
                kuVar = new a25(ai1Var.getContext());
                break;
            case 12:
                View xl1Var2 = new xl1(ai1Var.getContext(), null);
                xl1Var2.setPadding(xl1Var2.getPaddingLeft(), ul.M(16.0f), xl1Var2.getRight(), ul.M(8.0f));
                kuVar = xl1Var2;
                break;
            case 13:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(l9bVar.getParentActivity(), nvbVar);
                ai1Var.f = scrollSlidingTextTabStrip;
                int i5 = svb.ui;
                int i6 = svb.ti;
                scrollSlidingTextTabStrip.M = i5;
                scrollSlidingTextTabStrip.N = i6;
                scrollSlidingTextTabStrip.updateColors();
                ku kuVar2 = new ku(this, l9bVar.getParentActivity());
                ai1Var.f.setDelegate(new mhd(this));
                kuVar2.addView(ai1Var.f, n0f.c(48.0f, -2));
                kuVar = kuVar2;
                break;
            default:
                i8d.b();
                return null;
        }
        return ez6.h(kuVar, kuVar, -1, -2);
    }
}

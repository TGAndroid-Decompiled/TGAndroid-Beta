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
public final class xi1 extends oa {
    public int d = -1;
    public int e = -1;
    public final zi1 f;

    public xi1(zi1 zi1Var) {
        this.f = zi1Var;
    }

    @Override
    public final boolean D(co9 co9Var) {
        return ((yi1) this.f.y.get(co9Var.b())).b;
    }

    @Override
    public final int b() {
        return this.f.y.size();
    }

    @Override
    public final int d(int i) {
        return ((yi1) this.f.y.get(i)).a;
    }

    @Override
    public final void t(co9 co9Var, int i) {
        zi1 zi1Var;
        int i2;
        yi1 yi1Var;
        String a0;
        int i3 = co9Var.f;
        if (i3 != 4) {
            if (i3 != 1 && i3 != 12) {
                if (i3 == 0) {
                    ijb ijbVar = (ijb) co9Var.a;
                    ijbVar.a(Integer.toString(this.f.d.level), 0, null, on6.M0(2131753146, null));
                    zi1 zi1Var2 = this.f;
                    TL_stats.TL_statsPercentValue tL_statsPercentValue = zi1Var2.d.premium_audience;
                    int i4 = 2131746647;
                    if (tL_statsPercentValue != null) {
                        double d = tL_statsPercentValue.total;
                        if (d != 0.0d) {
                            String str = "≈" + ((int) this.f.d.premium_audience.part);
                            String concat = String.format(Locale.US, "%.1f", Float.valueOf((((float) tL_statsPercentValue.part) / ((float) d)) * 100.0f)).concat("%");
                            if (dg2.V(this.f.M)) {
                                i4 = 2131746537;
                            }
                            ijbVar.a(str, 1, concat, on6.M0(i4, null));
                            ijbVar.a(String.valueOf(this.f.d.boosts), 2, null, on6.M0(2131753149, null));
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.f.d;
                            ijbVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts)), 3, null, on6.M0(2131753144, null));
                            return;
                        }
                    }
                    if (dg2.V(zi1Var2.M)) {
                        i4 = 2131746537;
                    }
                    ijbVar.a("≈0", 1, "0%", on6.M0(i4, null));
                    ijbVar.a(String.valueOf(this.f.d.boosts), 2, null, on6.M0(2131753149, null));
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.f.d;
                    ijbVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts)), 3, null, on6.M0(2131753144, null));
                    return;
                } else if (i3 == 5) {
                    TL_stories.Boost boost = ((yi1) this.f.y.get(i)).d;
                    TLRPC.User X1 = ep7.s1(this.f.b).X1(Long.valueOf(boost.user_id));
                    v75 v75Var = (v75) co9Var.a;
                    int i5 = boost.multiplier;
                    int i6 = boost.expires;
                    if (i5 > 1) {
                        a0 = on6.a0("BoostsExpireOn", null, 2131753148, on6.r(i6, false));
                    } else {
                        a0 = on6.a0("BoostExpireOn", null, 2131753648, on6.r(i6, false));
                    }
                    v75Var.d(X1, gz2.p(X1), a0, !((yi1) this.f.y.get(i)).f);
                    v75Var.setStatus(boost);
                    v75Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 6) {
                    ((r3c) co9Var.a).setText(((yi1) this.f.y.get(i)).c);
                    return;
                } else if (i3 == 9) {
                    lv6 lv6Var = (lv6) co9Var.a;
                    zi1 zi1Var3 = this.f;
                    if (zi1Var3.H == 0) {
                        lv6Var.b(2131230874, 5, on6.G(zi1Var3.s, "BoostingShowMoreBoosts", new Object[0]), false);
                        return;
                    } else {
                        lv6Var.b(2131230874, 5, on6.G(zi1Var3.x, "BoostingShowMoreGifts", new Object[0]), false);
                        return;
                    }
                } else if (i3 == 3) {
                    ((gh6) co9Var.a).setLink(((yi1) this.f.y.get(i)).c);
                    return;
                } else if (i3 == 11) {
                    TL_stories.PrepaidGiveaway prepaidGiveaway = ((yi1) this.f.y.get(i)).e;
                    y75 y75Var = (y75) co9Var.a;
                    if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                        y75Var.d(prepaidGiveaway, on6.G(prepaidGiveaway.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), on6.G(prepaidGiveaway.quantity, "BoostingSubscriptionsCountPlural", on6.G(((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months, "PrepaidGiveawayMonths", new Object[0])), !yi1Var.f);
                    } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                        TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
                        y75Var.d(prepaidGiveaway, on6.H(',', "BoostingStarsCountPlural", (int) tL_prepaidStarsGiveaway.stars), on6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]), !yi1Var.f);
                    }
                    y75Var.setImage(prepaidGiveaway);
                    y75Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 13) {
                    int i7 = this.d;
                    zi1 zi1Var4 = this.f;
                    int i8 = zi1Var4.S;
                    if (i7 != i8 || this.e != zi1Var4.R) {
                        this.d = i8;
                        this.e = zi1Var4.R;
                        zi1Var4.f.g();
                        zi1 zi1Var5 = this.f;
                        zi1Var5.f.a(0, on6.G(zi1Var5.S, "BoostingBoostsCount", new Object[0]), null);
                        if (ep7.s1(this.f.b).q4.Y1.f && (i2 = (zi1Var = this.f).R) > 0 && i2 != zi1Var.S) {
                            zi1Var.f.a(1, on6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                        }
                        zi1 zi1Var6 = this.f;
                        zi1Var6.f.setInitialTabId(zi1Var6.H);
                        this.f.f.c();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
            ym1 ym1Var = (ym1) co9Var.a;
            ym1Var.setTitle(((yi1) this.f.y.get(i)).c);
            ym1Var.c(false);
            if (co9Var.f == 12) {
                ym1Var.setPadding(cm.M(3.0f), ym1Var.getPaddingTop(), ym1Var.getPaddingRight(), ym1Var.getPaddingBottom());
            }
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        gfa gfaVar;
        int i2;
        zi1 zi1Var = this.f;
        f6c f6cVar = zi1Var.e;
        njb njbVar = zi1Var.c;
        switch (i) {
            case 0:
                gfaVar = new ijb(zi1Var.getContext(), 2);
                break;
            case 1:
                View ym1Var = new ym1(zi1Var.getContext(), null);
                ym1Var.setPadding(ym1Var.getPaddingLeft(), cm.M(16.0f), ym1Var.getRight(), cm.M(16.0f));
                gfaVar = ym1Var;
                break;
            case 2:
                Context context = viewGroup.getContext();
                int i3 = j6c.U6;
                View auaVar = new aua(context, j6c.v0(null, i3, false), 0);
                m7c.h(i3, null, auaVar);
                gfaVar = auaVar;
                break;
            case 3:
                gh6 gh6Var = new gh6(zi1Var.getContext(), zi1Var.c, null, false, false);
                gh6Var.d.setVisibility(8);
                gh6Var.a.setGravity(17);
                gh6Var.h.setVisibility(8);
                gh6Var.w.setVisibility(8);
                gh6Var.setPadding(cm.M(11.0f), 0, cm.M(11.0f), cm.M(24.0f));
                gfaVar = gh6Var;
                break;
            case 4:
                LimitPreviewView limitPreviewView = new LimitPreviewView(zi1Var.getContext(), 2131231132, 0, 0, zi1Var.e);
                limitPreviewView.g0 = true;
                limitPreviewView.setTag(-33024);
                limitPreviewView.setPadding(0, cm.M(20.0f), 0, cm.M(20.0f));
                limitPreviewView.h(zi1Var.d, false);
                gfaVar = limitPreviewView;
                break;
            case 5:
                gfaVar = new v75(zi1Var.getContext());
                break;
            case 6:
                gfaVar = new r3c(20, f6cVar, viewGroup.getContext());
                break;
            case 7:
                gfaVar = new qr4(zi1Var.getContext(), 8, (byte) 0);
                break;
            case 8:
                b6 b6Var = new b6(zi1Var.getContext(), (byte) 3);
                TextView textView = new TextView(zi1Var.getContext());
                if (dg2.V(zi1Var.M)) {
                    i2 = 2131747844;
                } else {
                    i2 = 2131747845;
                }
                nk4.u(14.0f, i2, 1, textView, null);
                m7c.X(textView, j6c.s6, null);
                textView.setGravity(17);
                b6Var.addView(textView, zdf.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                gfaVar = b6Var;
                break;
            case 9:
                cq0 cq0Var = new cq0(zi1Var.getContext(), null, (byte) 1);
                cq0Var.a(j6c.p6, j6c.o6);
                gfaVar = cq0Var;
                break;
            case 10:
                b3c b3cVar = new b3c(zi1Var.getContext());
                b3cVar.o(2131232186, on6.a0("BoostingGetBoostsViaGifts", null, 2131753499, new Object[0]), false);
                b3cVar.s = 64;
                int i4 = j6c.k6;
                b3cVar.g(i4, i4);
                gfaVar = b3cVar;
                break;
            case 11:
                gfaVar = new y75(zi1Var.getContext());
                break;
            case 12:
                View ym1Var2 = new ym1(zi1Var.getContext(), null);
                ym1Var2.setPadding(ym1Var2.getPaddingLeft(), cm.M(16.0f), ym1Var2.getRight(), cm.M(8.0f));
                gfaVar = ym1Var2;
                break;
            case 13:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(njbVar.getParentActivity(), f6cVar);
                zi1Var.f = scrollSlidingTextTabStrip;
                int i5 = j6c.oi;
                int i6 = j6c.ni;
                scrollSlidingTextTabStrip.P = i5;
                scrollSlidingTextTabStrip.Q = i6;
                scrollSlidingTextTabStrip.updateColors();
                zi1Var.f.setCompactPills(true);
                gfa gfaVar2 = new gfa(this, njbVar.getParentActivity());
                zi1Var.f.setDelegate(new y2a(this, (byte) 17));
                gfaVar2.addView(zi1Var.f, zdf.c(48.0f, -2));
                gfaVar = gfaVar2;
                break;
            default:
                hpd.a();
                return null;
        }
        return ny6.g(gfaVar, gfaVar, -1, -2);
    }
}

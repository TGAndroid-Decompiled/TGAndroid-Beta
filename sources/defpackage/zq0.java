package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import j$.util.Objects;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class zq0 extends oa {
    public final fr0 d;

    public zq0(fr0 fr0Var) {
        this.d = fr0Var;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        return ((er0) this.d.g0.get(pp9Var.b())).b;
    }

    @Override
    public final int b() {
        return this.d.g0.size();
    }

    @Override
    public final int d(int i) {
        return ((er0) this.d.g0.get(i)).a;
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        fr0 fr0Var;
        int i2;
        er0 er0Var;
        String a0;
        int i3 = pp9Var.f;
        if (i3 != 4 && i3 != 14 && i3 != 15) {
            if (i3 != 1 && i3 != 12 && i3 != 16) {
                if (i3 == 0) {
                    zkb zkbVar = (zkb) pp9Var.a;
                    zkbVar.a(Integer.toString(this.d.X.level), 0, null, qo6.M0(2131753114, null));
                    fr0 fr0Var2 = this.d;
                    l9c l9cVar = fr0Var2.X.premium_audience;
                    int i4 = 2131746605;
                    if (l9cVar != null) {
                        double d = l9cVar.total;
                        if (d != 0.0d) {
                            String str = "≈" + ((int) this.d.X.premium_audience.part);
                            String concat = String.format(Locale.US, "%.1f", Float.valueOf((((float) l9cVar.part) / ((float) d)) * 100.0f)).concat("%");
                            if (yg2.V(this.d.m0)) {
                                i4 = 2131746495;
                            }
                            zkbVar.a(str, 1, concat, qo6.M0(i4, null));
                            zkbVar.a(String.valueOf(this.d.X.boosts), 2, null, qo6.M0(2131753117, null));
                            opc opcVar = this.d.X;
                            zkbVar.a(String.valueOf(Math.max(0, opcVar.next_level_boosts - opcVar.boosts)), 3, null, qo6.M0(2131753112, null));
                            zkbVar.setPadding(an.M(23.0f), zkbVar.getPaddingTop(), an.M(23.0f), zkbVar.getPaddingBottom());
                            return;
                        }
                    }
                    if (yg2.V(fr0Var2.m0)) {
                        i4 = 2131746495;
                    }
                    zkbVar.a("~0", 1, "0%", qo6.M0(i4, null));
                    zkbVar.a(String.valueOf(this.d.X.boosts), 2, null, qo6.M0(2131753117, null));
                    opc opcVar2 = this.d.X;
                    zkbVar.a(String.valueOf(Math.max(0, opcVar2.next_level_boosts - opcVar2.boosts)), 3, null, qo6.M0(2131753112, null));
                    zkbVar.setPadding(an.M(23.0f), zkbVar.getPaddingTop(), an.M(23.0f), zkbVar.getPaddingBottom());
                    return;
                } else if (i3 == 5) {
                    TL_stories.Boost boost = ((er0) this.d.g0.get(i)).d;
                    TLRPC.User b2 = kq7.w1(this.d.W).b2(Long.valueOf(boost.user_id));
                    y85 y85Var = (y85) pp9Var.a;
                    int i5 = boost.multiplier;
                    long j = boost.expires;
                    if (i5 > 1) {
                        a0 = qo6.a0("BoostsExpireOn", null, 2131753116, qo6.r(j, false));
                    } else {
                        a0 = qo6.a0("BoostExpireOn", null, 2131753616, qo6.r(j, false));
                    }
                    y85Var.d(b2, b03.p(b2), a0, !((er0) this.d.g0.get(i)).f);
                    y85Var.setStatus(boost);
                    y85Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 6) {
                    xod xodVar = (xod) pp9Var.a;
                    xodVar.setText(((er0) this.d.g0.get(i)).c);
                    xodVar.setTextColor(ord.q1(0.875f, -1));
                    return;
                } else if (i3 == 9) {
                    ow6 ow6Var = (ow6) pp9Var.a;
                    fr0 fr0Var3 = this.d;
                    if (fr0Var3.h0 == 0) {
                        ow6Var.b(2131230875, 5, qo6.G(fr0Var3.d0, "BoostingShowMoreBoosts", new Object[0]), false);
                        return;
                    } else {
                        ow6Var.b(2131230875, 5, qo6.G(fr0Var3.f0, "BoostingShowMoreGifts", new Object[0]), false);
                        return;
                    }
                } else if (i3 == 3) {
                    ((ji6) pp9Var.a).setLink(((er0) this.d.g0.get(i)).c);
                    return;
                } else if (i3 == 11) {
                    TL_stories.PrepaidGiveaway prepaidGiveaway = ((er0) this.d.g0.get(i)).e;
                    b95 b95Var = (b95) pp9Var.a;
                    if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                        b95Var.d(prepaidGiveaway, qo6.G(prepaidGiveaway.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), qo6.G(prepaidGiveaway.quantity, "BoostingSubscriptionsCountPlural", qo6.G(((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months, "PrepaidGiveawayMonths", new Object[0])), !er0Var.f);
                    } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                        TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
                        b95Var.d(prepaidGiveaway, qo6.H(',', "BoostingStarsCountPlural", (int) tL_prepaidStarsGiveaway.stars), qo6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]), !er0Var.f);
                    }
                    b95Var.setImage(prepaidGiveaway);
                    b95Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 13) {
                    if (this.d.Z.getTag() == null || ((Integer) this.d.Z.getTag()).intValue() != Objects.hash(Integer.valueOf(this.d.s0), Integer.valueOf(this.d.r0))) {
                        fr0 fr0Var4 = this.d;
                        fr0Var4.Z.setTag(Integer.valueOf(Objects.hash(Integer.valueOf(fr0Var4.s0), Integer.valueOf(this.d.r0))));
                        this.d.Z.g();
                        fr0 fr0Var5 = this.d;
                        fr0Var5.Z.a(0, qo6.G(fr0Var5.s0, "BoostingBoostsCount", new Object[0]), null);
                        if (kq7.w1(this.d.W).r4.f2.f && (i2 = (fr0Var = this.d).r0) > 0 && i2 != fr0Var.s0) {
                            fr0Var.Z.a(1, qo6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                        }
                        fr0 fr0Var6 = this.d;
                        fr0Var6.Z.setInitialTabId(fr0Var6.h0);
                        this.d.Z.c();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
            qn1 qn1Var = (qn1) pp9Var.a;
            qn1Var.setTitle(((er0) this.d.g0.get(i)).c);
            qn1Var.c(false);
            if (pp9Var.f == 12) {
                qn1Var.setPadding(an.M(3.0f), qn1Var.getPaddingTop(), qn1Var.getPaddingRight(), qn1Var.getPaddingBottom());
            }
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        ViewGroup zkbVar;
        ViewGroup viewGroup2;
        krd krdVar;
        int i2;
        krd krdVar2;
        fr0 fr0Var = this.d;
        switch (i) {
            case 0:
                zkbVar = new zkb(fr0Var.getParentActivity(), 2);
                viewGroup2 = zkbVar;
                break;
            case 1:
            case 16:
                ViewGroup qn1Var = new qn1(fr0Var.getParentActivity(), null);
                qn1Var.setPadding(qn1Var.getPaddingLeft(), an.M(16.0f), qn1Var.getRight(), an.M(16.0f));
                viewGroup2 = qn1Var;
                break;
            case 2:
                viewGroup2 = new iva(viewGroup.getContext(), 0, 0);
                break;
            case 3:
                ji6 ji6Var = new ji6(fr0Var.getParentActivity(), fr0Var, null, false, false);
                ji6Var.d.setVisibility(8);
                ji6Var.a.setGravity(17);
                ji6Var.h.setVisibility(8);
                ji6Var.w.setVisibility(8);
                ji6Var.setPadding(an.M(11.0f), 0, an.M(11.0f), an.M(24.0f));
                viewGroup2 = ji6Var;
                break;
            case 4:
            default:
                yaf.a();
                return null;
            case 5:
                viewGroup2 = new y85(fr0Var.getParentActivity());
                break;
            case 6:
                Context context = viewGroup.getContext();
                krdVar = ((e) fr0Var).resourceProvider;
                viewGroup2 = new xod(20, krdVar, context);
                break;
            case 7:
                viewGroup2 = new os4(fr0Var.getParentActivity(), 8, (byte) 0);
                break;
            case 8:
                zkbVar = new b6(fr0Var.getParentActivity(), (byte) 2);
                TextView textView = new TextView(fr0Var.getParentActivity());
                if (yg2.V(fr0Var.m0)) {
                    i2 = 2131747803;
                } else {
                    i2 = 2131747804;
                }
                kl4.u(14.0f, i2, 1, textView, null);
                qsd.X(textView, ord.s6, null);
                textView.setGravity(17);
                zkbVar.addView(textView, tzg.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                viewGroup2 = zkbVar;
                break;
            case 9:
                yq0 yq0Var = new yq0(fr0Var.getParentActivity(), null, (byte) 0);
                yq0Var.a(ord.p6, ord.o6);
                viewGroup2 = yq0Var;
                break;
            case 10:
                hod hodVar = new hod(fr0Var.getParentActivity());
                hodVar.o(2131232187, qo6.a0(null, null, 2131753467, new Object[0]), false);
                hodVar.s = 64;
                int i3 = ord.k6;
                hodVar.g(i3, i3);
                viewGroup2 = hodVar;
                break;
            case 11:
                viewGroup2 = new b95(fr0Var.getParentActivity());
                break;
            case 12:
                qn1 qn1Var2 = new qn1(fr0Var.getParentActivity(), null);
                qn1Var2.setPadding(qn1Var2.getPaddingLeft(), an.M(16.0f), qn1Var2.getRight(), an.M(8.0f));
                viewGroup2 = qn1Var2;
                break;
            case 13:
                Activity parentActivity = fr0Var.getParentActivity();
                krdVar2 = ((e) fr0Var).resourceProvider;
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(parentActivity, krdVar2);
                fr0Var.Z = scrollSlidingTextTabStrip;
                int i4 = ord.oi;
                int i5 = ord.ni;
                scrollSlidingTextTabStrip.P = i4;
                scrollSlidingTextTabStrip.Q = i5;
                scrollSlidingTextTabStrip.updateColors();
                fr0Var.Z.setCompactPills(true);
                pga pgaVar = new pga(this, fr0Var.getParentActivity());
                fr0Var.Z.setDelegate(new mgf(this, (byte) 11));
                pgaVar.addView(fr0Var.Z, tzg.c(48.0f, -2));
                viewGroup2 = pgaVar;
                break;
            case 14:
                viewGroup2 = fr0Var.w0(fr0Var.getParentActivity());
                break;
            case 15:
                wb wbVar = new wb((byte) 1, fr0Var.getParentActivity(), this);
                wbVar.setTag(-33024);
                viewGroup2 = wbVar;
                break;
        }
        return qz6.h(viewGroup2, viewGroup2, -1, -2);
    }
}

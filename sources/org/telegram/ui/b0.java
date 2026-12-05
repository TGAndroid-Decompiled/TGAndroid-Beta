package org.telegram.ui;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class b0 extends sd9 {
    public final PremiumPreviewFragment c;

    public b0(PremiumPreviewFragment premiumPreviewFragment) {
        this.c = premiumPreviewFragment;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
        if (i == 1 || i == 8) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.c.h;
    }

    @Override
    public final int d(int i) {
        if (i != 0) {
            PremiumPreviewFragment premiumPreviewFragment = this.c;
            if (i < premiumPreviewFragment.n || i >= premiumPreviewFragment.r) {
                if (i >= premiumPreviewFragment.w && i < premiumPreviewFragment.x) {
                    return 1;
                }
                if (i == 0) {
                    return 4;
                }
                if (i != premiumPreviewFragment.y && i != premiumPreviewFragment.E && i != premiumPreviewFragment.F && i != premiumPreviewFragment.I) {
                    if (i == premiumPreviewFragment.G) {
                        return 6;
                    }
                    if (i != premiumPreviewFragment.s && i != premiumPreviewFragment.H) {
                        if (i == premiumPreviewFragment.showAdsRow) {
                            return 8;
                        }
                        return 0;
                    }
                    return 7;
                }
                return 5;
            }
            return 1;
        }
        return 0;
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        String str;
        View view = ue9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.c;
        boolean z = premiumPreviewFragment.i0;
        ?? r2 = premiumPreviewFragment.n;
        boolean z2 = true;
        if (i >= r2 && i < premiumPreviewFragment.r) {
            nr8 nr8Var = (nr8) view;
            is8 is8Var = (is8) premiumPreviewFragment.b.get(i - (r2 == true ? 1 : 0));
            if (i == premiumPreviewFragment.r - 1) {
                z2 = false;
            }
            nr8Var.a(is8Var, z2);
            return;
        }
        int i2 = premiumPreviewFragment.w;
        if (i >= i2 && i < premiumPreviewFragment.x) {
            nr8 nr8Var2 = (nr8) view;
            is8 is8Var2 = (is8) premiumPreviewFragment.c.get(i - i2);
            if (i == premiumPreviewFragment.x - 1) {
                z2 = false;
            }
            nr8Var2.a(is8Var2, z2);
        } else if (i == premiumPreviewFragment.y) {
            tsb tsbVar = (tsb) view;
            tsbVar.setText("");
            tsbVar.setFixedSize(12);
        } else if (i != premiumPreviewFragment.E && i != premiumPreviewFragment.F && i != premiumPreviewFragment.I) {
            if (i == premiumPreviewFragment.s) {
                ((pj5) view).setText(ag6.M0(2131746670, null));
            } else if (i == premiumPreviewFragment.H) {
                ((pj5) view).setText(ag6.M0(2131745022, null));
            } else if (i == premiumPreviewFragment.showAdsRow) {
                TLRPC.UserFull Y1 = premiumPreviewFragment.getMessagesController().Y1(premiumPreviewFragment.getUserConfig().e());
                dsb dsbVar = (dsb) view;
                String M0 = ag6.M0(2131745024, null);
                if (Y1 != null && !Y1.sponsored_enabled) {
                    z2 = false;
                }
                dsbVar.l(M0, z2, false);
            }
        } else {
            tsb tsbVar2 = (tsb) view;
            if (!z) {
                tsbVar2.setTextColor(lvb.p1(0.75f, -1));
                tsbVar2.getTextView().setLinkTextColor(-1);
                tsbVar2.setLinkTextRippleColor(Integer.valueOf(lvb.p1(0.15f, -1)));
            }
            tsbVar2.setFixedSize(0);
            if (i == premiumPreviewFragment.I) {
                tsbVar2.setText(pl.F2(pl.P2(ag6.M0(2131745023, null), -1, 0, new vj8(this, (byte) 10), null), true));
            } else if (i == premiumPreviewFragment.E) {
                if (premiumPreviewFragment.h0) {
                    tsbVar2.setText(ag6.M0(2131746669, null));
                    return;
                }
                TLRPC.TL_help_premiumPromo tL_help_premiumPromo = premiumPreviewFragment.getMediaDataController().E;
                if (tL_help_premiumPromo != null) {
                    SpannableString spannableString = new SpannableString(tL_help_premiumPromo.status_text);
                    sw6.h(tL_help_premiumPromo.status_entities, tL_help_premiumPromo.status_text, spannableString, -1);
                    for (dub dubVar : (dub[]) spannableString.getSpans(0, spannableString.length(), dub.class)) {
                        cub cubVar = dubVar.b;
                        TLRPC.MessageEntity messageEntity = cubVar.d;
                        if (messageEntity != null) {
                            String str2 = tL_help_premiumPromo.status_text;
                            int i3 = messageEntity.offset;
                            str = TextUtils.substring(str2, i3, messageEntity.length + i3);
                        } else {
                            str = null;
                        }
                        TLRPC.MessageEntity messageEntity2 = cubVar.d;
                        if (messageEntity2 instanceof TLRPC.TL_messageEntityBotCommand) {
                            spannableString.setSpan(new sfc(str, 0, cubVar), cubVar.b, cubVar.c, 33);
                        } else if (!(messageEntity2 instanceof TLRPC.TL_messageEntityHashtag) && !(messageEntity2 instanceof TLRPC.TL_messageEntityMention) && !(messageEntity2 instanceof TLRPC.TL_messageEntityCashtag)) {
                            if (messageEntity2 instanceof TLRPC.TL_messageEntityEmail) {
                                spannableString.setSpan(new xfc(a10.i("mailto:", str), cubVar), cubVar.b, cubVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityUrl) {
                                if (!str.toLowerCase().contains("://")) {
                                    spannableString.setSpan(new tfc("http://".concat(str), cubVar), cubVar.b, cubVar.c, 33);
                                } else {
                                    spannableString.setSpan(new tfc(str, cubVar), cubVar.b, cubVar.c, 33);
                                }
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityBankCard) {
                                spannableString.setSpan(new vfc(a10.i("card:", str), cubVar), cubVar.b, cubVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityPhone) {
                                String i4 = nd8.i(str, false);
                                if (str.startsWith("+")) {
                                    i4 = a10.i("+", i4);
                                }
                                spannableString.setSpan(new tfc(a10.i("tel:", i4), cubVar), cubVar.b, cubVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl) {
                                xfc xfcVar = new xfc(cubVar.d.url, cubVar);
                                xfcVar.b = true;
                                spannableString.setSpan(xfcVar, cubVar.b, cubVar.c, 33);
                                if (!z) {
                                    spannableString.setSpan(new ofc(pl.o()), cubVar.b, cubVar.c, 33);
                                }
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityMentionName) {
                                spannableString.setSpan(new yfc(String.valueOf(((TLRPC.TL_messageEntityMentionName) cubVar.d).user_id), 0, cubVar), cubVar.b, cubVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_inputMessageEntityMentionName) {
                                spannableString.setSpan(new yfc(String.valueOf(((TLRPC.TL_inputMessageEntityMentionName) cubVar.d).user_id.user_id), 0, cubVar), cubVar.b, cubVar.c, 33);
                            } else if ((cubVar.a & 4) != 0) {
                                spannableString.setSpan(new ufc(spannableString, cubVar.b, cubVar.c, (byte) 0, cubVar), cubVar.b, cubVar.c, 33);
                            } else {
                                spannableString.setSpan(new dub(cubVar, 0), cubVar.b, cubVar.c, 33);
                            }
                        } else {
                            spannableString.setSpan(new vfc(str, cubVar), cubVar.b, cubVar.c, 33);
                        }
                        if ((cubVar.a & 256) != 0) {
                            spannableString.setSpan(new dub(cubVar, 0), cubVar.b, cubVar.c, 33);
                        }
                    }
                    tsbVar2.setText(spannableString);
                }
            }
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        View yr8Var;
        View mjaVar;
        hvb hvbVar;
        Context context = viewGroup.getContext();
        switch (i) {
            case 1:
                yr8Var = new yr8(this, context);
                break;
            case 2:
                mjaVar = new mja(context, 0, 0);
                yr8Var = mjaVar;
                break;
            case 3:
            default:
                yr8Var = new tb((byte) 29, context, this);
                yr8Var.setTag(-33024);
                break;
            case 4:
                mjaVar = new u1(context, (byte) 0);
                yr8Var = mjaVar;
                break;
            case 5:
                yr8Var = new tsb(context);
                break;
            case 6:
                yr8Var = new View(context);
                yr8Var.setTag(-33024);
                break;
            case 7:
                yr8Var = new pj5(context);
                break;
            case 8:
                hvbVar = ((org.telegram.ui.ActionBar.e) this.c).resourceProvider;
                yr8Var = new dsb(23, hvbVar, context, false, true);
                break;
        }
        return wx6.h(yr8Var, yr8Var, -1, -2);
    }
}

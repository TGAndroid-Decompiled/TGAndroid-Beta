package org.telegram.ui;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class y extends bh9 {
    public final PremiumPreviewFragment c;

    public y(PremiumPreviewFragment premiumPreviewFragment) {
        this.c = premiumPreviewFragment;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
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
                if (i != premiumPreviewFragment.y && i != premiumPreviewFragment.H && i != premiumPreviewFragment.I && i != premiumPreviewFragment.L) {
                    if (i == premiumPreviewFragment.J) {
                        return 6;
                    }
                    if (i != premiumPreviewFragment.s && i != premiumPreviewFragment.K) {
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
    public final void t(ci9 ci9Var, int i) {
        String str;
        View view = ci9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.c;
        boolean z = premiumPreviewFragment.l0;
        ?? r2 = premiumPreviewFragment.n;
        boolean z2 = true;
        if (i >= r2 && i < premiumPreviewFragment.r) {
            ev8 ev8Var = (ev8) view;
            zv8 zv8Var = (zv8) premiumPreviewFragment.b.get(i - (r2 == true ? 1 : 0));
            if (i == premiumPreviewFragment.r - 1) {
                z2 = false;
            }
            ev8Var.a(zv8Var, z2);
            return;
        }
        int i2 = premiumPreviewFragment.w;
        if (i >= i2 && i < premiumPreviewFragment.x) {
            ev8 ev8Var2 = (ev8) view;
            zv8 zv8Var2 = (zv8) premiumPreviewFragment.c.get(i - i2);
            if (i == premiumPreviewFragment.x - 1) {
                z2 = false;
            }
            ev8Var2.a(zv8Var2, z2);
        } else if (i == premiumPreviewFragment.y) {
            fje fjeVar = (fje) view;
            fjeVar.setText("");
            fjeVar.setFixedSize(12);
        } else if (i != premiumPreviewFragment.H && i != premiumPreviewFragment.I && i != premiumPreviewFragment.L) {
            if (i == premiumPreviewFragment.s) {
                ((bm5) view).setText(fj6.M0(2131746527, null));
            } else if (i == premiumPreviewFragment.K) {
                ((bm5) view).setText(fj6.M0(2131744873, null));
            } else if (i == premiumPreviewFragment.showAdsRow) {
                l2d c2 = premiumPreviewFragment.getMessagesController().c2(premiumPreviewFragment.getUserConfig().e());
                pie pieVar = (pie) view;
                String M0 = fj6.M0(2131744875, null);
                if (c2 != null && !c2.sponsored_enabled) {
                    z2 = false;
                }
                pieVar.l(M0, z2, false);
            }
        } else {
            fje fjeVar2 = (fje) view;
            if (!z) {
                fjeVar2.setTextColor(yle.q1(0.75f, -1));
                fjeVar2.getTextView().setLinkTextColor(-1);
                fjeVar2.setLinkTextRippleColor(Integer.valueOf(yle.q1(0.15f, -1)));
            }
            fjeVar2.setFixedSize(0);
            if (i == premiumPreviewFragment.L) {
                fjeVar2.setText(nm.I2(nm.S2(fj6.M0(2131744874, null), -1, 0, new zh8(this, (byte) 26), null), true));
            } else if (i == premiumPreviewFragment.H) {
                if (premiumPreviewFragment.k0) {
                    fjeVar2.setText(fj6.M0(2131746526, null));
                    return;
                }
                TLRPC.TL_help_premiumPromo tL_help_premiumPromo = premiumPreviewFragment.getMediaDataController().H;
                if (tL_help_premiumPromo != null) {
                    SpannableString spannableString = new SpannableString(tL_help_premiumPromo.status_text);
                    zz6.j(tL_help_premiumPromo.status_entities, tL_help_premiumPromo.status_text, spannableString, -1);
                    for (pke pkeVar : (pke[]) spannableString.getSpans(0, spannableString.length(), pke.class)) {
                        oke okeVar = pkeVar.b;
                        TLRPC.MessageEntity messageEntity = okeVar.d;
                        if (messageEntity != null) {
                            String str2 = tL_help_premiumPromo.status_text;
                            int i3 = messageEntity.offset;
                            str = TextUtils.substring(str2, i3, messageEntity.length + i3);
                        } else {
                            str = null;
                        }
                        TLRPC.MessageEntity messageEntity2 = okeVar.d;
                        if (messageEntity2 instanceof TLRPC.TL_messageEntityBotCommand) {
                            spannableString.setSpan(new w6f(str, 0, okeVar), okeVar.b, okeVar.c, 33);
                        } else if (!(messageEntity2 instanceof TLRPC.TL_messageEntityHashtag) && !(messageEntity2 instanceof TLRPC.TL_messageEntityMention) && !(messageEntity2 instanceof TLRPC.TL_messageEntityCashtag)) {
                            if (messageEntity2 instanceof TLRPC.TL_messageEntityEmail) {
                                spannableString.setSpan(new b7f(h50.i("mailto:", str), okeVar), okeVar.b, okeVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityUrl) {
                                if (!str.toLowerCase().contains("://")) {
                                    spannableString.setSpan(new x6f("http://".concat(str), okeVar), okeVar.b, okeVar.c, 33);
                                } else {
                                    spannableString.setSpan(new x6f(str, okeVar), okeVar.b, okeVar.c, 33);
                                }
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityBankCard) {
                                spannableString.setSpan(new z6f(h50.i("card:", str), okeVar), okeVar.b, okeVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityPhone) {
                                String i4 = kh8.i(str, false);
                                if (str.startsWith("+")) {
                                    i4 = h50.i("+", i4);
                                }
                                spannableString.setSpan(new x6f(h50.i("tel:", i4), okeVar), okeVar.b, okeVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl) {
                                b7f b7fVar = new b7f(okeVar.d.url, okeVar);
                                b7fVar.b = true;
                                spannableString.setSpan(b7fVar, okeVar.b, okeVar.c, 33);
                                if (!z) {
                                    spannableString.setSpan(new s6f(nm.o()), okeVar.b, okeVar.c, 33);
                                }
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityMentionName) {
                                spannableString.setSpan(new c7f(String.valueOf(((TLRPC.TL_messageEntityMentionName) okeVar.d).user_id), 0, okeVar), okeVar.b, okeVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_inputMessageEntityMentionName) {
                                spannableString.setSpan(new c7f(String.valueOf(((TLRPC.TL_inputMessageEntityMentionName) okeVar.d).user_id.user_id), 0, okeVar), okeVar.b, okeVar.c, 33);
                            } else if ((okeVar.a & 4) != 0) {
                                spannableString.setSpan(new y6f(spannableString, okeVar.b, okeVar.c, (byte) 0, okeVar), okeVar.b, okeVar.c, 33);
                            } else {
                                spannableString.setSpan(new pke(okeVar, 0), okeVar.b, okeVar.c, 33);
                            }
                        } else {
                            spannableString.setSpan(new z6f(str, okeVar), okeVar.b, okeVar.c, 33);
                        }
                        if ((okeVar.a & 256) != 0) {
                            spannableString.setSpan(new pke(okeVar, 0), okeVar.b, okeVar.c, 33);
                        }
                    }
                    fjeVar2.setText(spannableString);
                }
            }
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        View ov8Var;
        ule uleVar;
        Context context = viewGroup.getContext();
        switch (i) {
            case 1:
                ov8Var = new ov8(this, context);
                break;
            case 2:
                ov8Var = new tma(context, 0, 0);
                break;
            case 3:
            default:
                ov8Var = new vv8((byte) 0, context, this);
                ov8Var.setTag(-33024);
                break;
            case 4:
                ov8Var = new t1(context, (byte) 0);
                break;
            case 5:
                ov8Var = new fje(context);
                break;
            case 6:
                ov8Var = new View(context);
                ov8Var.setTag(-33024);
                break;
            case 7:
                ov8Var = new bm5(context);
                break;
            case 8:
                uleVar = ((org.telegram.ui.ActionBar.e) this.c).resourceProvider;
                ov8Var = new pie(23, uleVar, context, false, true);
                break;
        }
        return zt6.i(ov8Var, ov8Var, -1, -2);
    }
}

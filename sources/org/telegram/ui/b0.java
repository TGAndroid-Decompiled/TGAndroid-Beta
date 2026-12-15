package org.telegram.ui;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class b0 extends zf9 {
    public final PremiumPreviewFragment c;

    public b0(PremiumPreviewFragment premiumPreviewFragment) {
        this.c = premiumPreviewFragment;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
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
    public final void t(bh9 bh9Var, int i) {
        String str;
        View view = bh9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.c;
        boolean z = premiumPreviewFragment.i0;
        ?? r2 = premiumPreviewFragment.n;
        boolean z2 = true;
        if (i >= r2 && i < premiumPreviewFragment.r) {
            pt8 pt8Var = (pt8) view;
            ku8 ku8Var = (ku8) premiumPreviewFragment.b.get(i - (r2 == true ? 1 : 0));
            if (i == premiumPreviewFragment.r - 1) {
                z2 = false;
            }
            pt8Var.a(ku8Var, z2);
            return;
        }
        int i2 = premiumPreviewFragment.w;
        if (i >= i2 && i < premiumPreviewFragment.x) {
            pt8 pt8Var2 = (pt8) view;
            ku8 ku8Var2 = (ku8) premiumPreviewFragment.c.get(i - i2);
            if (i == premiumPreviewFragment.x - 1) {
                z2 = false;
            }
            pt8Var2.a(ku8Var2, z2);
        } else if (i == premiumPreviewFragment.y) {
            fvb fvbVar = (fvb) view;
            fvbVar.setText("");
            fvbVar.setFixedSize(12);
        } else if (i != premiumPreviewFragment.E && i != premiumPreviewFragment.F && i != premiumPreviewFragment.I) {
            if (i == premiumPreviewFragment.s) {
                ((tl5) view).setText(fi6.M0(2131746638, null));
            } else if (i == premiumPreviewFragment.H) {
                ((tl5) view).setText(fi6.M0(2131744984, null));
            } else if (i == premiumPreviewFragment.showAdsRow) {
                TLRPC.UserFull Y1 = premiumPreviewFragment.getMessagesController().Y1(premiumPreviewFragment.getUserConfig().e());
                pub pubVar = (pub) view;
                String M0 = fi6.M0(2131744986, null);
                if (Y1 != null && !Y1.sponsored_enabled) {
                    z2 = false;
                }
                pubVar.l(M0, z2, false);
            }
        } else {
            fvb fvbVar2 = (fvb) view;
            if (!z) {
                fvbVar2.setTextColor(vxb.p1(0.75f, -1));
                fvbVar2.getTextView().setLinkTextColor(-1);
                fvbVar2.setLinkTextRippleColor(Integer.valueOf(vxb.p1(0.15f, -1)));
            }
            fvbVar2.setFixedSize(0);
            if (i == premiumPreviewFragment.I) {
                fvbVar2.setText(bm.G2(bm.Q2(fi6.M0(2131744985, null), -1, 0, new dl8(this, (byte) 15), null), true));
            } else if (i == premiumPreviewFragment.E) {
                if (premiumPreviewFragment.h0) {
                    fvbVar2.setText(fi6.M0(2131746637, null));
                    return;
                }
                TLRPC.TL_help_premiumPromo tL_help_premiumPromo = premiumPreviewFragment.getMediaDataController().E;
                if (tL_help_premiumPromo != null) {
                    SpannableString spannableString = new SpannableString(tL_help_premiumPromo.status_text);
                    my6.h(tL_help_premiumPromo.status_entities, tL_help_premiumPromo.status_text, spannableString, -1);
                    for (pwb pwbVar : (pwb[]) spannableString.getSpans(0, spannableString.length(), pwb.class)) {
                        owb owbVar = pwbVar.b;
                        TLRPC.MessageEntity messageEntity = owbVar.d;
                        if (messageEntity != null) {
                            String str2 = tL_help_premiumPromo.status_text;
                            int i3 = messageEntity.offset;
                            str = TextUtils.substring(str2, i3, messageEntity.length + i3);
                        } else {
                            str = null;
                        }
                        TLRPC.MessageEntity messageEntity2 = owbVar.d;
                        if (messageEntity2 instanceof TLRPC.TL_messageEntityBotCommand) {
                            spannableString.setSpan(new aic(str, 0, owbVar), owbVar.b, owbVar.c, 33);
                        } else if (!(messageEntity2 instanceof TLRPC.TL_messageEntityHashtag) && !(messageEntity2 instanceof TLRPC.TL_messageEntityMention) && !(messageEntity2 instanceof TLRPC.TL_messageEntityCashtag)) {
                            if (messageEntity2 instanceof TLRPC.TL_messageEntityEmail) {
                                spannableString.setSpan(new fic(o40.j("mailto:", str), owbVar), owbVar.b, owbVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityUrl) {
                                if (!str.toLowerCase().contains("://")) {
                                    spannableString.setSpan(new bic("http://".concat(str), owbVar), owbVar.b, owbVar.c, 33);
                                } else {
                                    spannableString.setSpan(new bic(str, owbVar), owbVar.b, owbVar.c, 33);
                                }
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityBankCard) {
                                spannableString.setSpan(new dic(o40.j("card:", str), owbVar), owbVar.b, owbVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityPhone) {
                                String i4 = sf8.i(str, false);
                                if (str.startsWith("+")) {
                                    i4 = o40.j("+", i4);
                                }
                                spannableString.setSpan(new bic(o40.j("tel:", i4), owbVar), owbVar.b, owbVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl) {
                                fic ficVar = new fic(owbVar.d.url, owbVar);
                                ficVar.b = true;
                                spannableString.setSpan(ficVar, owbVar.b, owbVar.c, 33);
                                if (!z) {
                                    spannableString.setSpan(new whc(bm.o()), owbVar.b, owbVar.c, 33);
                                }
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityMentionName) {
                                spannableString.setSpan(new gic(String.valueOf(((TLRPC.TL_messageEntityMentionName) owbVar.d).user_id), 0, owbVar), owbVar.b, owbVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_inputMessageEntityMentionName) {
                                spannableString.setSpan(new gic(String.valueOf(((TLRPC.TL_inputMessageEntityMentionName) owbVar.d).user_id.user_id), 0, owbVar), owbVar.b, owbVar.c, 33);
                            } else if ((owbVar.a & 4) != 0) {
                                spannableString.setSpan(new cic(spannableString, owbVar.b, owbVar.c, (byte) 0, owbVar), owbVar.b, owbVar.c, 33);
                            } else {
                                spannableString.setSpan(new pwb(owbVar, 0), owbVar.b, owbVar.c, 33);
                            }
                        } else {
                            spannableString.setSpan(new dic(str, owbVar), owbVar.b, owbVar.c, 33);
                        }
                        if ((owbVar.a & 256) != 0) {
                            spannableString.setSpan(new pwb(owbVar, 0), owbVar.b, owbVar.c, 33);
                        }
                    }
                    fvbVar2.setText(spannableString);
                }
            }
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        View au8Var;
        View wlaVar;
        rxb rxbVar;
        Context context = viewGroup.getContext();
        switch (i) {
            case 1:
                au8Var = new au8(this, context);
                break;
            case 2:
                wlaVar = new wla(context, 0, 0);
                au8Var = wlaVar;
                break;
            case 3:
            default:
                au8Var = new wb((byte) 29, context, this);
                au8Var.setTag(-33024);
                break;
            case 4:
                wlaVar = new u1(context, (byte) 0);
                au8Var = wlaVar;
                break;
            case 5:
                au8Var = new fvb(context);
                break;
            case 6:
                au8Var = new View(context);
                au8Var.setTag(-33024);
                break;
            case 7:
                au8Var = new tl5(context);
                break;
            case 8:
                rxbVar = ((org.telegram.ui.ActionBar.e) this.c).resourceProvider;
                au8Var = new pub(23, rxbVar, context, false, true);
                break;
        }
        return a37.h(au8Var, au8Var, -1, -2);
    }
}

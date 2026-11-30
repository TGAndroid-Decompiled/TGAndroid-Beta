package org.telegram.ui;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class b0 extends k99 {
    public final PremiumPreviewFragment c;

    public b0(PremiumPreviewFragment premiumPreviewFragment) {
        this.c = premiumPreviewFragment;
    }

    @Override
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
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
    public final void t(na9 na9Var, int i) {
        String str;
        View view = na9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.c;
        boolean z = premiumPreviewFragment.i0;
        ?? r2 = premiumPreviewFragment.n;
        boolean z2 = true;
        if (i >= r2 && i < premiumPreviewFragment.r) {
            bn8 bn8Var = (bn8) view;
            xn8 xn8Var = (xn8) premiumPreviewFragment.b.get(i - (r2 == true ? 1 : 0));
            if (i == premiumPreviewFragment.r - 1) {
                z2 = false;
            }
            bn8Var.a(xn8Var, z2);
            return;
        }
        int i2 = premiumPreviewFragment.w;
        if (i >= i2 && i < premiumPreviewFragment.x) {
            bn8 bn8Var2 = (bn8) view;
            xn8 xn8Var2 = (xn8) premiumPreviewFragment.c.get(i - i2);
            if (i == premiumPreviewFragment.x - 1) {
                z2 = false;
            }
            bn8Var2.a(xn8Var2, z2);
        } else if (i == premiumPreviewFragment.y) {
            xnb xnbVar = (xnb) view;
            xnbVar.setText("");
            xnbVar.setFixedSize(12);
        } else if (i != premiumPreviewFragment.E && i != premiumPreviewFragment.F && i != premiumPreviewFragment.I) {
            if (i == premiumPreviewFragment.s) {
                ((kg5) view).setText(sc6.M0(2131746715, null));
            } else if (i == premiumPreviewFragment.H) {
                ((kg5) view).setText(sc6.M0(2131745070, null));
            } else if (i == premiumPreviewFragment.showAdsRow) {
                TLRPC.UserFull Y1 = premiumPreviewFragment.getMessagesController().Y1(premiumPreviewFragment.getUserConfig().e());
                hnb hnbVar = (hnb) view;
                String M0 = sc6.M0(2131745072, null);
                if (Y1 != null && !Y1.sponsored_enabled) {
                    z2 = false;
                }
                hnbVar.l(M0, z2, false);
            }
        } else {
            xnb xnbVar2 = (xnb) view;
            if (!z) {
                xnbVar2.setTextColor(pqb.p1(0.75f, -1));
                xnbVar2.getTextView().setLinkTextColor(-1);
                xnbVar2.setLinkTextRippleColor(Integer.valueOf(pqb.p1(0.15f, -1)));
            }
            xnbVar2.setFixedSize(0);
            if (i == premiumPreviewFragment.I) {
                xnbVar2.setText(gl.E2(gl.O2(sc6.M0(2131745071, null), -1, 0, new om8(this, (byte) 2), null), true));
            } else if (i == premiumPreviewFragment.E) {
                if (premiumPreviewFragment.h0) {
                    xnbVar2.setText(sc6.M0(2131746714, null));
                    return;
                }
                TLRPC.TL_help_premiumPromo tL_help_premiumPromo = premiumPreviewFragment.getMediaDataController().E;
                if (tL_help_premiumPromo != null) {
                    SpannableString spannableString = new SpannableString(tL_help_premiumPromo.status_text);
                    ot6.h(tL_help_premiumPromo.status_entities, tL_help_premiumPromo.status_text, spannableString, -1);
                    for (ipb ipbVar : (ipb[]) spannableString.getSpans(0, spannableString.length(), ipb.class)) {
                        hpb hpbVar = ipbVar.b;
                        TLRPC.MessageEntity messageEntity = hpbVar.d;
                        if (messageEntity != null) {
                            String str2 = tL_help_premiumPromo.status_text;
                            int i3 = messageEntity.offset;
                            str = TextUtils.substring(str2, i3, messageEntity.length + i3);
                        } else {
                            str = null;
                        }
                        TLRPC.MessageEntity messageEntity2 = hpbVar.d;
                        if (messageEntity2 instanceof TLRPC.TL_messageEntityBotCommand) {
                            spannableString.setSpan(new uac(str, 0, hpbVar), hpbVar.b, hpbVar.c, 33);
                        } else if (!(messageEntity2 instanceof TLRPC.TL_messageEntityHashtag) && !(messageEntity2 instanceof TLRPC.TL_messageEntityMention) && !(messageEntity2 instanceof TLRPC.TL_messageEntityCashtag)) {
                            if (messageEntity2 instanceof TLRPC.TL_messageEntityEmail) {
                                spannableString.setSpan(new zac(b00.i("mailto:", str), hpbVar), hpbVar.b, hpbVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityUrl) {
                                if (!str.toLowerCase().contains("://")) {
                                    spannableString.setSpan(new vac("http://".concat(str), hpbVar), hpbVar.b, hpbVar.c, 33);
                                } else {
                                    spannableString.setSpan(new vac(str, hpbVar), hpbVar.b, hpbVar.c, 33);
                                }
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityBankCard) {
                                spannableString.setSpan(new xac(b00.i("card:", str), hpbVar), hpbVar.b, hpbVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityPhone) {
                                String h = d98.h(str, false);
                                if (str.startsWith("+")) {
                                    h = b00.i("+", h);
                                }
                                spannableString.setSpan(new vac(b00.i("tel:", h), hpbVar), hpbVar.b, hpbVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl) {
                                zac zacVar = new zac(hpbVar.d.url, hpbVar);
                                zacVar.b = true;
                                spannableString.setSpan(zacVar, hpbVar.b, hpbVar.c, 33);
                                if (!z) {
                                    spannableString.setSpan(new qac(gl.o()), hpbVar.b, hpbVar.c, 33);
                                }
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityMentionName) {
                                spannableString.setSpan(new abc(String.valueOf(((TLRPC.TL_messageEntityMentionName) hpbVar.d).user_id), 0, hpbVar), hpbVar.b, hpbVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_inputMessageEntityMentionName) {
                                spannableString.setSpan(new abc(String.valueOf(((TLRPC.TL_inputMessageEntityMentionName) hpbVar.d).user_id.user_id), 0, hpbVar), hpbVar.b, hpbVar.c, 33);
                            } else if ((hpbVar.a & 4) != 0) {
                                spannableString.setSpan(new wac(spannableString, hpbVar.b, hpbVar.c, (byte) 0, hpbVar), hpbVar.b, hpbVar.c, 33);
                            } else {
                                spannableString.setSpan(new ipb(hpbVar, 0), hpbVar.b, hpbVar.c, 33);
                            }
                        } else {
                            spannableString.setSpan(new xac(str, hpbVar), hpbVar.b, hpbVar.c, 33);
                        }
                        if ((hpbVar.a & 256) != 0) {
                            spannableString.setSpan(new ipb(hpbVar, 0), hpbVar.b, hpbVar.c, 33);
                        }
                    }
                    xnbVar2.setText(spannableString);
                }
            }
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        View nn8Var;
        View efaVar;
        kqb kqbVar;
        Context context = viewGroup.getContext();
        switch (i) {
            case 1:
                nn8Var = new nn8(this, context);
                break;
            case 2:
                efaVar = new efa(context, 0, 0);
                nn8Var = efaVar;
                break;
            case 3:
            default:
                nn8Var = new sb((byte) 29, context, this);
                nn8Var.setTag(-33024);
                break;
            case 4:
                efaVar = new u1(context, (byte) 0);
                nn8Var = efaVar;
                break;
            case 5:
                nn8Var = new xnb(context);
                break;
            case 6:
                nn8Var = new View(context);
                nn8Var.setTag(-33024);
                break;
            case 7:
                nn8Var = new kg5(context);
                break;
            case 8:
                kqbVar = ((org.telegram.ui.ActionBar.e) this.c).resourceProvider;
                nn8Var = new hnb(23, kqbVar, context, false, true);
                break;
        }
        return uv6.h(nn8Var, nn8Var, -1, -2);
    }
}

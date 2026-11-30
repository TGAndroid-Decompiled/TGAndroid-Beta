package org.telegram.ui;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class b0 extends qa9 {
    public final PremiumPreviewFragment c;

    public b0(PremiumPreviewFragment premiumPreviewFragment) {
        this.c = premiumPreviewFragment;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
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
    public final void t(ub9 ub9Var, int i) {
        String str;
        View view = ub9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.c;
        boolean z = premiumPreviewFragment.i0;
        ?? r2 = premiumPreviewFragment.n;
        boolean z2 = true;
        if (i >= r2 && i < premiumPreviewFragment.r) {
            jo8 jo8Var = (jo8) view;
            fp8 fp8Var = (fp8) premiumPreviewFragment.b.get(i - (r2 == true ? 1 : 0));
            if (i == premiumPreviewFragment.r - 1) {
                z2 = false;
            }
            jo8Var.a(fp8Var, z2);
            return;
        }
        int i2 = premiumPreviewFragment.w;
        if (i >= i2 && i < premiumPreviewFragment.x) {
            jo8 jo8Var2 = (jo8) view;
            fp8 fp8Var2 = (fp8) premiumPreviewFragment.c.get(i - i2);
            if (i == premiumPreviewFragment.x - 1) {
                z2 = false;
            }
            jo8Var2.a(fp8Var2, z2);
        } else if (i == premiumPreviewFragment.y) {
            fpb fpbVar = (fpb) view;
            fpbVar.setText("");
            fpbVar.setFixedSize(12);
        } else if (i != premiumPreviewFragment.E && i != premiumPreviewFragment.F && i != premiumPreviewFragment.I) {
            if (i == premiumPreviewFragment.s) {
                ((oh5) view).setText(xd6.M0(2131746715, null));
            } else if (i == premiumPreviewFragment.H) {
                ((oh5) view).setText(xd6.M0(2131745070, null));
            } else if (i == premiumPreviewFragment.showAdsRow) {
                TLRPC.UserFull Y1 = premiumPreviewFragment.getMessagesController().Y1(premiumPreviewFragment.getUserConfig().e());
                pob pobVar = (pob) view;
                String M0 = xd6.M0(2131745072, null);
                if (Y1 != null && !Y1.sponsored_enabled) {
                    z2 = false;
                }
                pobVar.l(M0, z2, false);
            }
        } else {
            fpb fpbVar2 = (fpb) view;
            if (!z) {
                fpbVar2.setTextColor(xrb.p1(0.75f, -1));
                fpbVar2.getTextView().setLinkTextColor(-1);
                fpbVar2.setLinkTextRippleColor(Integer.valueOf(xrb.p1(0.15f, -1)));
            }
            fpbVar2.setFixedSize(0);
            if (i == premiumPreviewFragment.I) {
                fpbVar2.setText(hl.E2(hl.O2(xd6.M0(2131745071, null), -1, 0, new hk8(this, (byte) 3), null), true));
            } else if (i == premiumPreviewFragment.E) {
                if (premiumPreviewFragment.h0) {
                    fpbVar2.setText(xd6.M0(2131746714, null));
                    return;
                }
                TLRPC.TL_help_premiumPromo tL_help_premiumPromo = premiumPreviewFragment.getMediaDataController().E;
                if (tL_help_premiumPromo != null) {
                    SpannableString spannableString = new SpannableString(tL_help_premiumPromo.status_text);
                    qu6.h(tL_help_premiumPromo.status_entities, tL_help_premiumPromo.status_text, spannableString, -1);
                    for (qqb qqbVar : (qqb[]) spannableString.getSpans(0, spannableString.length(), qqb.class)) {
                        pqb pqbVar = qqbVar.b;
                        TLRPC.MessageEntity messageEntity = pqbVar.d;
                        if (messageEntity != null) {
                            String str2 = tL_help_premiumPromo.status_text;
                            int i3 = messageEntity.offset;
                            str = TextUtils.substring(str2, i3, messageEntity.length + i3);
                        } else {
                            str = null;
                        }
                        TLRPC.MessageEntity messageEntity2 = pqbVar.d;
                        if (messageEntity2 instanceof TLRPC.TL_messageEntityBotCommand) {
                            spannableString.setSpan(new bcc(str, 0, pqbVar), pqbVar.b, pqbVar.c, 33);
                        } else if (!(messageEntity2 instanceof TLRPC.TL_messageEntityHashtag) && !(messageEntity2 instanceof TLRPC.TL_messageEntityMention) && !(messageEntity2 instanceof TLRPC.TL_messageEntityCashtag)) {
                            if (messageEntity2 instanceof TLRPC.TL_messageEntityEmail) {
                                spannableString.setSpan(new gcc(b00.i("mailto:", str), pqbVar), pqbVar.b, pqbVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityUrl) {
                                if (!str.toLowerCase().contains("://")) {
                                    spannableString.setSpan(new ccc("http://".concat(str), pqbVar), pqbVar.b, pqbVar.c, 33);
                                } else {
                                    spannableString.setSpan(new ccc(str, pqbVar), pqbVar.b, pqbVar.c, 33);
                                }
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityBankCard) {
                                spannableString.setSpan(new ecc(b00.i("card:", str), pqbVar), pqbVar.b, pqbVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityPhone) {
                                String h = ka8.h(str, false);
                                if (str.startsWith("+")) {
                                    h = b00.i("+", h);
                                }
                                spannableString.setSpan(new ccc(b00.i("tel:", h), pqbVar), pqbVar.b, pqbVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl) {
                                gcc gccVar = new gcc(pqbVar.d.url, pqbVar);
                                gccVar.b = true;
                                spannableString.setSpan(gccVar, pqbVar.b, pqbVar.c, 33);
                                if (!z) {
                                    spannableString.setSpan(new xbc(hl.o()), pqbVar.b, pqbVar.c, 33);
                                }
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityMentionName) {
                                spannableString.setSpan(new hcc(String.valueOf(((TLRPC.TL_messageEntityMentionName) pqbVar.d).user_id), 0, pqbVar), pqbVar.b, pqbVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_inputMessageEntityMentionName) {
                                spannableString.setSpan(new hcc(String.valueOf(((TLRPC.TL_inputMessageEntityMentionName) pqbVar.d).user_id.user_id), 0, pqbVar), pqbVar.b, pqbVar.c, 33);
                            } else if ((pqbVar.a & 4) != 0) {
                                spannableString.setSpan(new dcc(spannableString, pqbVar.b, pqbVar.c, (byte) 0, pqbVar), pqbVar.b, pqbVar.c, 33);
                            } else {
                                spannableString.setSpan(new qqb(pqbVar, 0), pqbVar.b, pqbVar.c, 33);
                            }
                        } else {
                            spannableString.setSpan(new ecc(str, pqbVar), pqbVar.b, pqbVar.c, 33);
                        }
                        if ((pqbVar.a & 256) != 0) {
                            spannableString.setSpan(new qqb(pqbVar, 0), pqbVar.b, pqbVar.c, 33);
                        }
                    }
                    fpbVar2.setText(spannableString);
                }
            }
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        View vo8Var;
        View kgaVar;
        trb trbVar;
        Context context = viewGroup.getContext();
        switch (i) {
            case 1:
                vo8Var = new vo8(this, context);
                break;
            case 2:
                kgaVar = new kga(context, 0, 0);
                vo8Var = kgaVar;
                break;
            case 3:
            default:
                vo8Var = new tb((byte) 29, context, this);
                vo8Var.setTag(-33024);
                break;
            case 4:
                kgaVar = new u1(context, (byte) 0);
                vo8Var = kgaVar;
                break;
            case 5:
                vo8Var = new fpb(context);
                break;
            case 6:
                vo8Var = new View(context);
                vo8Var.setTag(-33024);
                break;
            case 7:
                vo8Var = new oh5(context);
                break;
            case 8:
                trbVar = ((org.telegram.ui.ActionBar.e) this.c).resourceProvider;
                vo8Var = new pob(23, trbVar, context, false, true);
                break;
        }
        return uv6.h(vo8Var, vo8Var, -1, -2);
    }
}

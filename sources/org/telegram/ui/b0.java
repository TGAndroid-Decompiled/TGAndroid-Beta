package org.telegram.ui;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class b0 extends pb9 {
    public final PremiumPreviewFragment c;

    public b0(PremiumPreviewFragment premiumPreviewFragment) {
        this.c = premiumPreviewFragment;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        int i = vc9Var.f;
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
    public final void t(vc9 vc9Var, int i) {
        String str;
        View view = vc9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.c;
        boolean z = premiumPreviewFragment.i0;
        ?? r2 = premiumPreviewFragment.n;
        boolean z2 = true;
        if (i >= r2 && i < premiumPreviewFragment.r) {
            lp8 lp8Var = (lp8) view;
            gq8 gq8Var = (gq8) premiumPreviewFragment.b.get(i - (r2 == true ? 1 : 0));
            if (i == premiumPreviewFragment.r - 1) {
                z2 = false;
            }
            lp8Var.a(gq8Var, z2);
            return;
        }
        int i2 = premiumPreviewFragment.w;
        if (i >= i2 && i < premiumPreviewFragment.x) {
            lp8 lp8Var2 = (lp8) view;
            gq8 gq8Var2 = (gq8) premiumPreviewFragment.c.get(i - i2);
            if (i == premiumPreviewFragment.x - 1) {
                z2 = false;
            }
            lp8Var2.a(gq8Var2, z2);
        } else if (i == premiumPreviewFragment.y) {
            iqb iqbVar = (iqb) view;
            iqbVar.setText("");
            iqbVar.setFixedSize(12);
        } else if (i != premiumPreviewFragment.E && i != premiumPreviewFragment.F && i != premiumPreviewFragment.I) {
            if (i == premiumPreviewFragment.s) {
                ((li5) view).setText(ue6.M0(2131746715, null));
            } else if (i == premiumPreviewFragment.H) {
                ((li5) view).setText(ue6.M0(2131745070, null));
            } else if (i == premiumPreviewFragment.showAdsRow) {
                TLRPC.UserFull Y1 = premiumPreviewFragment.getMessagesController().Y1(premiumPreviewFragment.getUserConfig().e());
                spb spbVar = (spb) view;
                String M0 = ue6.M0(2131745072, null);
                if (Y1 != null && !Y1.sponsored_enabled) {
                    z2 = false;
                }
                spbVar.l(M0, z2, false);
            }
        } else {
            iqb iqbVar2 = (iqb) view;
            if (!z) {
                iqbVar2.setTextColor(zsb.p1(0.75f, -1));
                iqbVar2.getTextView().setLinkTextColor(-1);
                iqbVar2.setLinkTextRippleColor(Integer.valueOf(zsb.p1(0.15f, -1)));
            }
            iqbVar2.setFixedSize(0);
            if (i == premiumPreviewFragment.I) {
                iqbVar2.setText(gl.E2(gl.O2(ue6.M0(2131745071, null), -1, 0, new xi8(this, (byte) 6), null), true));
            } else if (i == premiumPreviewFragment.E) {
                if (premiumPreviewFragment.h0) {
                    iqbVar2.setText(ue6.M0(2131746714, null));
                    return;
                }
                TLRPC.TL_help_premiumPromo tL_help_premiumPromo = premiumPreviewFragment.getMediaDataController().E;
                if (tL_help_premiumPromo != null) {
                    SpannableString spannableString = new SpannableString(tL_help_premiumPromo.status_text);
                    nv6.h(tL_help_premiumPromo.status_entities, tL_help_premiumPromo.status_text, spannableString, -1);
                    for (srb srbVar : (srb[]) spannableString.getSpans(0, spannableString.length(), srb.class)) {
                        rrb rrbVar = srbVar.b;
                        TLRPC.MessageEntity messageEntity = rrbVar.d;
                        if (messageEntity != null) {
                            String str2 = tL_help_premiumPromo.status_text;
                            int i3 = messageEntity.offset;
                            str = TextUtils.substring(str2, i3, messageEntity.length + i3);
                        } else {
                            str = null;
                        }
                        TLRPC.MessageEntity messageEntity2 = rrbVar.d;
                        if (messageEntity2 instanceof TLRPC.TL_messageEntityBotCommand) {
                            spannableString.setSpan(new ddc(str, 0, rrbVar), rrbVar.b, rrbVar.c, 33);
                        } else if (!(messageEntity2 instanceof TLRPC.TL_messageEntityHashtag) && !(messageEntity2 instanceof TLRPC.TL_messageEntityMention) && !(messageEntity2 instanceof TLRPC.TL_messageEntityCashtag)) {
                            if (messageEntity2 instanceof TLRPC.TL_messageEntityEmail) {
                                spannableString.setSpan(new idc(m00.i("mailto:", str), rrbVar), rrbVar.b, rrbVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityUrl) {
                                if (!str.toLowerCase().contains("://")) {
                                    spannableString.setSpan(new edc("http://".concat(str), rrbVar), rrbVar.b, rrbVar.c, 33);
                                } else {
                                    spannableString.setSpan(new edc(str, rrbVar), rrbVar.b, rrbVar.c, 33);
                                }
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityBankCard) {
                                spannableString.setSpan(new gdc(m00.i("card:", str), rrbVar), rrbVar.b, rrbVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityPhone) {
                                String h = lb8.h(str, false);
                                if (str.startsWith("+")) {
                                    h = m00.i("+", h);
                                }
                                spannableString.setSpan(new edc(m00.i("tel:", h), rrbVar), rrbVar.b, rrbVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl) {
                                idc idcVar = new idc(rrbVar.d.url, rrbVar);
                                idcVar.b = true;
                                spannableString.setSpan(idcVar, rrbVar.b, rrbVar.c, 33);
                                if (!z) {
                                    spannableString.setSpan(new zcc(gl.o()), rrbVar.b, rrbVar.c, 33);
                                }
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityMentionName) {
                                spannableString.setSpan(new jdc(String.valueOf(((TLRPC.TL_messageEntityMentionName) rrbVar.d).user_id), 0, rrbVar), rrbVar.b, rrbVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_inputMessageEntityMentionName) {
                                spannableString.setSpan(new jdc(String.valueOf(((TLRPC.TL_inputMessageEntityMentionName) rrbVar.d).user_id.user_id), 0, rrbVar), rrbVar.b, rrbVar.c, 33);
                            } else if ((rrbVar.a & 4) != 0) {
                                spannableString.setSpan(new fdc(spannableString, rrbVar.b, rrbVar.c, (byte) 0, rrbVar), rrbVar.b, rrbVar.c, 33);
                            } else {
                                spannableString.setSpan(new srb(rrbVar, 0), rrbVar.b, rrbVar.c, 33);
                            }
                        } else {
                            spannableString.setSpan(new gdc(str, rrbVar), rrbVar.b, rrbVar.c, 33);
                        }
                        if ((rrbVar.a & 256) != 0) {
                            spannableString.setSpan(new srb(rrbVar, 0), rrbVar.b, rrbVar.c, 33);
                        }
                    }
                    iqbVar2.setText(spannableString);
                }
            }
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        View wp8Var;
        View lhaVar;
        vsb vsbVar;
        Context context = viewGroup.getContext();
        switch (i) {
            case 1:
                wp8Var = new wp8(this, context);
                break;
            case 2:
                lhaVar = new lha(context, 0, 0);
                wp8Var = lhaVar;
                break;
            case 3:
            default:
                wp8Var = new sb((byte) 29, context, this);
                wp8Var.setTag(-33024);
                break;
            case 4:
                lhaVar = new u1(context, (byte) 0);
                wp8Var = lhaVar;
                break;
            case 5:
                wp8Var = new iqb(context);
                break;
            case 6:
                wp8Var = new View(context);
                wp8Var.setTag(-33024);
                break;
            case 7:
                wp8Var = new li5(context);
                break;
            case 8:
                vsbVar = ((org.telegram.ui.ActionBar.e) this.c).resourceProvider;
                wp8Var = new spb(23, vsbVar, context, false, true);
                break;
        }
        return rw6.h(wp8Var, wp8Var, -1, -2);
    }
}

package org.telegram.ui;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class b0 extends ai9 {
    public final PremiumPreviewFragment c;

    public b0(PremiumPreviewFragment premiumPreviewFragment) {
        this.c = premiumPreviewFragment;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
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
    public final void t(cj9 cj9Var, int i) {
        String str;
        View view = cj9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.c;
        boolean z = premiumPreviewFragment.i0;
        ?? r2 = premiumPreviewFragment.n;
        boolean z2 = true;
        if (i >= r2 && i < premiumPreviewFragment.r) {
            mv8 mv8Var = (mv8) view;
            iw8 iw8Var = (iw8) premiumPreviewFragment.b.get(i - (r2 == true ? 1 : 0));
            if (i == premiumPreviewFragment.r - 1) {
                z2 = false;
            }
            mv8Var.a(iw8Var, z2);
            return;
        }
        int i2 = premiumPreviewFragment.w;
        if (i >= i2 && i < premiumPreviewFragment.x) {
            mv8 mv8Var2 = (mv8) view;
            iw8 iw8Var2 = (iw8) premiumPreviewFragment.c.get(i - i2);
            if (i == premiumPreviewFragment.x - 1) {
                z2 = false;
            }
            mv8Var2.a(iw8Var2, z2);
        } else if (i == premiumPreviewFragment.y) {
            wxb wxbVar = (wxb) view;
            wxbVar.setText("");
            wxbVar.setFixedSize(12);
        } else if (i != premiumPreviewFragment.E && i != premiumPreviewFragment.F && i != premiumPreviewFragment.I) {
            if (i == premiumPreviewFragment.s) {
                ((jm5) view).setText(wi6.M0(2131746588, null));
            } else if (i == premiumPreviewFragment.H) {
                ((jm5) view).setText(wi6.M0(2131744934, null));
            } else if (i == premiumPreviewFragment.showAdsRow) {
                TLRPC.UserFull a2 = premiumPreviewFragment.getMessagesController().a2(premiumPreviewFragment.getUserConfig().e());
                gxb gxbVar = (gxb) view;
                String M0 = wi6.M0(2131744936, null);
                if (a2 != null && !a2.sponsored_enabled) {
                    z2 = false;
                }
                gxbVar.l(M0, z2, false);
            }
        } else {
            wxb wxbVar2 = (wxb) view;
            if (!z) {
                wxbVar2.setTextColor(p0c.p1(0.75f, -1));
                wxbVar2.getTextView().setLinkTextColor(-1);
                wxbVar2.setLinkTextRippleColor(Integer.valueOf(p0c.p1(0.15f, -1)));
            }
            wxbVar2.setFixedSize(0);
            if (i == premiumPreviewFragment.I) {
                wxbVar2.setText(bm.H2(bm.R2(wi6.M0(2131744935, null), -1, 0, new zm8(this, (byte) 14), null), true));
            } else if (i == premiumPreviewFragment.E) {
                if (premiumPreviewFragment.h0) {
                    wxbVar2.setText(wi6.M0(2131746587, null));
                    return;
                }
                TLRPC.TL_help_premiumPromo tL_help_premiumPromo = premiumPreviewFragment.getMediaDataController().E;
                if (tL_help_premiumPromo != null) {
                    SpannableString spannableString = new SpannableString(tL_help_premiumPromo.status_text);
                    uz6.i(tL_help_premiumPromo.status_entities, tL_help_premiumPromo.status_text, spannableString, -1);
                    for (hzb hzbVar : (hzb[]) spannableString.getSpans(0, spannableString.length(), hzb.class)) {
                        gzb gzbVar = hzbVar.b;
                        TLRPC.MessageEntity messageEntity = gzbVar.d;
                        if (messageEntity != null) {
                            String str2 = tL_help_premiumPromo.status_text;
                            int i3 = messageEntity.offset;
                            str = TextUtils.substring(str2, i3, messageEntity.length + i3);
                        } else {
                            str = null;
                        }
                        TLRPC.MessageEntity messageEntity2 = gzbVar.d;
                        if (messageEntity2 instanceof TLRPC.TL_messageEntityBotCommand) {
                            spannableString.setSpan(new zkc(str, 0, gzbVar), gzbVar.b, gzbVar.c, 33);
                        } else if (!(messageEntity2 instanceof TLRPC.TL_messageEntityHashtag) && !(messageEntity2 instanceof TLRPC.TL_messageEntityMention) && !(messageEntity2 instanceof TLRPC.TL_messageEntityCashtag)) {
                            if (messageEntity2 instanceof TLRPC.TL_messageEntityEmail) {
                                spannableString.setSpan(new elc(o40.j("mailto:", str), gzbVar), gzbVar.b, gzbVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityUrl) {
                                if (!str.toLowerCase().contains("://")) {
                                    spannableString.setSpan(new alc("http://".concat(str), gzbVar), gzbVar.b, gzbVar.c, 33);
                                } else {
                                    spannableString.setSpan(new alc(str, gzbVar), gzbVar.b, gzbVar.c, 33);
                                }
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityBankCard) {
                                spannableString.setSpan(new clc(o40.j("card:", str), gzbVar), gzbVar.b, gzbVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityPhone) {
                                String i4 = mh8.i(str, false);
                                if (str.startsWith("+")) {
                                    i4 = o40.j("+", i4);
                                }
                                spannableString.setSpan(new alc(o40.j("tel:", i4), gzbVar), gzbVar.b, gzbVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl) {
                                elc elcVar = new elc(gzbVar.d.url, gzbVar);
                                elcVar.b = true;
                                spannableString.setSpan(elcVar, gzbVar.b, gzbVar.c, 33);
                                if (!z) {
                                    spannableString.setSpan(new vkc(bm.o()), gzbVar.b, gzbVar.c, 33);
                                }
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityMentionName) {
                                spannableString.setSpan(new flc(String.valueOf(((TLRPC.TL_messageEntityMentionName) gzbVar.d).user_id), 0, gzbVar), gzbVar.b, gzbVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_inputMessageEntityMentionName) {
                                spannableString.setSpan(new flc(String.valueOf(((TLRPC.TL_inputMessageEntityMentionName) gzbVar.d).user_id.user_id), 0, gzbVar), gzbVar.b, gzbVar.c, 33);
                            } else if ((gzbVar.a & 4) != 0) {
                                spannableString.setSpan(new blc(spannableString, gzbVar.b, gzbVar.c, (byte) 0, gzbVar), gzbVar.b, gzbVar.c, 33);
                            } else {
                                spannableString.setSpan(new hzb(gzbVar, 0), gzbVar.b, gzbVar.c, 33);
                            }
                        } else {
                            spannableString.setSpan(new clc(str, gzbVar), gzbVar.b, gzbVar.c, 33);
                        }
                        if ((gzbVar.a & 256) != 0) {
                            spannableString.setSpan(new hzb(gzbVar, 0), gzbVar.b, gzbVar.c, 33);
                        }
                    }
                    wxbVar2.setText(spannableString);
                }
            }
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        View xv8Var;
        View aoaVar;
        k0c k0cVar;
        Context context = viewGroup.getContext();
        switch (i) {
            case 1:
                xv8Var = new xv8(this, context);
                break;
            case 2:
                aoaVar = new aoa(context, 0, 0);
                xv8Var = aoaVar;
                break;
            case 3:
            default:
                xv8Var = new wb((byte) 29, context, this);
                xv8Var.setTag(-33024);
                break;
            case 4:
                aoaVar = new u1(context, (byte) 0);
                xv8Var = aoaVar;
                break;
            case 5:
                xv8Var = new wxb(context);
                break;
            case 6:
                xv8Var = new View(context);
                xv8Var.setTag(-33024);
                break;
            case 7:
                xv8Var = new jm5(context);
                break;
            case 8:
                k0cVar = ((org.telegram.ui.ActionBar.e) this.c).resourceProvider;
                xv8Var = new gxb(23, k0cVar, context, false, true);
                break;
        }
        return j47.h(xv8Var, xv8Var, -1, -2);
    }
}

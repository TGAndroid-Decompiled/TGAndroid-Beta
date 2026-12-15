package org.telegram.ui;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class b0 extends cg9 {
    public final PremiumPreviewFragment c;

    public b0(PremiumPreviewFragment premiumPreviewFragment) {
        this.c = premiumPreviewFragment;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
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
    public final void t(eh9 eh9Var, int i) {
        String str;
        View view = eh9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.c;
        boolean z = premiumPreviewFragment.i0;
        ?? r2 = premiumPreviewFragment.n;
        boolean z2 = true;
        if (i >= r2 && i < premiumPreviewFragment.r) {
            st8 st8Var = (st8) view;
            nu8 nu8Var = (nu8) premiumPreviewFragment.b.get(i - (r2 == true ? 1 : 0));
            if (i == premiumPreviewFragment.r - 1) {
                z2 = false;
            }
            st8Var.a(nu8Var, z2);
            return;
        }
        int i2 = premiumPreviewFragment.w;
        if (i >= i2 && i < premiumPreviewFragment.x) {
            st8 st8Var2 = (st8) view;
            nu8 nu8Var2 = (nu8) premiumPreviewFragment.c.get(i - i2);
            if (i == premiumPreviewFragment.x - 1) {
                z2 = false;
            }
            st8Var2.a(nu8Var2, z2);
        } else if (i == premiumPreviewFragment.y) {
            mvb mvbVar = (mvb) view;
            mvbVar.setText("");
            mvbVar.setFixedSize(12);
        } else if (i != premiumPreviewFragment.E && i != premiumPreviewFragment.F && i != premiumPreviewFragment.I) {
            if (i == premiumPreviewFragment.s) {
                ((vl5) view).setText(hi6.M0(2131746638, null));
            } else if (i == premiumPreviewFragment.H) {
                ((vl5) view).setText(hi6.M0(2131744984, null));
            } else if (i == premiumPreviewFragment.showAdsRow) {
                TLRPC.UserFull Y1 = premiumPreviewFragment.getMessagesController().Y1(premiumPreviewFragment.getUserConfig().e());
                wub wubVar = (wub) view;
                String M0 = hi6.M0(2131744986, null);
                if (Y1 != null && !Y1.sponsored_enabled) {
                    z2 = false;
                }
                wubVar.l(M0, z2, false);
            }
        } else {
            mvb mvbVar2 = (mvb) view;
            if (!z) {
                mvbVar2.setTextColor(cyb.p1(0.75f, -1));
                mvbVar2.getTextView().setLinkTextColor(-1);
                mvbVar2.setLinkTextRippleColor(Integer.valueOf(cyb.p1(0.15f, -1)));
            }
            mvbVar2.setFixedSize(0);
            if (i == premiumPreviewFragment.I) {
                mvbVar2.setText(bm.G2(bm.Q2(hi6.M0(2131744985, null), -1, 0, new gl8(this, (byte) 15), null), true));
            } else if (i == premiumPreviewFragment.E) {
                if (premiumPreviewFragment.h0) {
                    mvbVar2.setText(hi6.M0(2131746637, null));
                    return;
                }
                TLRPC.TL_help_premiumPromo tL_help_premiumPromo = premiumPreviewFragment.getMediaDataController().E;
                if (tL_help_premiumPromo != null) {
                    SpannableString spannableString = new SpannableString(tL_help_premiumPromo.status_text);
                    py6.h(tL_help_premiumPromo.status_entities, tL_help_premiumPromo.status_text, spannableString, -1);
                    for (wwb wwbVar : (wwb[]) spannableString.getSpans(0, spannableString.length(), wwb.class)) {
                        vwb vwbVar = wwbVar.b;
                        TLRPC.MessageEntity messageEntity = vwbVar.d;
                        if (messageEntity != null) {
                            String str2 = tL_help_premiumPromo.status_text;
                            int i3 = messageEntity.offset;
                            str = TextUtils.substring(str2, i3, messageEntity.length + i3);
                        } else {
                            str = null;
                        }
                        TLRPC.MessageEntity messageEntity2 = vwbVar.d;
                        if (messageEntity2 instanceof TLRPC.TL_messageEntityBotCommand) {
                            spannableString.setSpan(new hic(str, 0, vwbVar), vwbVar.b, vwbVar.c, 33);
                        } else if (!(messageEntity2 instanceof TLRPC.TL_messageEntityHashtag) && !(messageEntity2 instanceof TLRPC.TL_messageEntityMention) && !(messageEntity2 instanceof TLRPC.TL_messageEntityCashtag)) {
                            if (messageEntity2 instanceof TLRPC.TL_messageEntityEmail) {
                                spannableString.setSpan(new mic(o40.j("mailto:", str), vwbVar), vwbVar.b, vwbVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityUrl) {
                                if (!str.toLowerCase().contains("://")) {
                                    spannableString.setSpan(new iic("http://".concat(str), vwbVar), vwbVar.b, vwbVar.c, 33);
                                } else {
                                    spannableString.setSpan(new iic(str, vwbVar), vwbVar.b, vwbVar.c, 33);
                                }
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityBankCard) {
                                spannableString.setSpan(new kic(o40.j("card:", str), vwbVar), vwbVar.b, vwbVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityPhone) {
                                String i4 = vf8.i(str, false);
                                if (str.startsWith("+")) {
                                    i4 = o40.j("+", i4);
                                }
                                spannableString.setSpan(new iic(o40.j("tel:", i4), vwbVar), vwbVar.b, vwbVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl) {
                                mic micVar = new mic(vwbVar.d.url, vwbVar);
                                micVar.b = true;
                                spannableString.setSpan(micVar, vwbVar.b, vwbVar.c, 33);
                                if (!z) {
                                    spannableString.setSpan(new dic(bm.o()), vwbVar.b, vwbVar.c, 33);
                                }
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityMentionName) {
                                spannableString.setSpan(new nic(String.valueOf(((TLRPC.TL_messageEntityMentionName) vwbVar.d).user_id), 0, vwbVar), vwbVar.b, vwbVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_inputMessageEntityMentionName) {
                                spannableString.setSpan(new nic(String.valueOf(((TLRPC.TL_inputMessageEntityMentionName) vwbVar.d).user_id.user_id), 0, vwbVar), vwbVar.b, vwbVar.c, 33);
                            } else if ((vwbVar.a & 4) != 0) {
                                spannableString.setSpan(new jic(spannableString, vwbVar.b, vwbVar.c, (byte) 0, vwbVar), vwbVar.b, vwbVar.c, 33);
                            } else {
                                spannableString.setSpan(new wwb(vwbVar, 0), vwbVar.b, vwbVar.c, 33);
                            }
                        } else {
                            spannableString.setSpan(new kic(str, vwbVar), vwbVar.b, vwbVar.c, 33);
                        }
                        if ((vwbVar.a & 256) != 0) {
                            spannableString.setSpan(new wwb(vwbVar, 0), vwbVar.b, vwbVar.c, 33);
                        }
                    }
                    mvbVar2.setText(spannableString);
                }
            }
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        View du8Var;
        View zlaVar;
        yxb yxbVar;
        Context context = viewGroup.getContext();
        switch (i) {
            case 1:
                du8Var = new du8(this, context);
                break;
            case 2:
                zlaVar = new zla(context, 0, 0);
                du8Var = zlaVar;
                break;
            case 3:
            default:
                du8Var = new wb((byte) 29, context, this);
                du8Var.setTag(-33024);
                break;
            case 4:
                zlaVar = new u1(context, (byte) 0);
                du8Var = zlaVar;
                break;
            case 5:
                du8Var = new mvb(context);
                break;
            case 6:
                du8Var = new View(context);
                du8Var.setTag(-33024);
                break;
            case 7:
                du8Var = new vl5(context);
                break;
            case 8:
                yxbVar = ((org.telegram.ui.ActionBar.e) this.c).resourceProvider;
                du8Var = new wub(23, yxbVar, context, false, true);
                break;
        }
        return d37.h(du8Var, du8Var, -1, -2);
    }
}

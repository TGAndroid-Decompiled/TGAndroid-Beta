package org.telegram.ui;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class b0 extends gf9 {
    public final PremiumPreviewFragment c;

    public b0(PremiumPreviewFragment premiumPreviewFragment) {
        this.c = premiumPreviewFragment;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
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
    public final void t(ig9 ig9Var, int i) {
        String str;
        View view = ig9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.c;
        boolean z = premiumPreviewFragment.i0;
        ?? r2 = premiumPreviewFragment.n;
        boolean z2 = true;
        if (i >= r2 && i < premiumPreviewFragment.r) {
            zs8 zs8Var = (zs8) view;
            ut8 ut8Var = (ut8) premiumPreviewFragment.b.get(i - (r2 == true ? 1 : 0));
            if (i == premiumPreviewFragment.r - 1) {
                z2 = false;
            }
            zs8Var.a(ut8Var, z2);
            return;
        }
        int i2 = premiumPreviewFragment.w;
        if (i >= i2 && i < premiumPreviewFragment.x) {
            zs8 zs8Var2 = (zs8) view;
            ut8 ut8Var2 = (ut8) premiumPreviewFragment.c.get(i - i2);
            if (i == premiumPreviewFragment.x - 1) {
                z2 = false;
            }
            zs8Var2.a(ut8Var2, z2);
        } else if (i == premiumPreviewFragment.y) {
            wtb wtbVar = (wtb) view;
            wtbVar.setText("");
            wtbVar.setFixedSize(12);
        } else if (i != premiumPreviewFragment.E && i != premiumPreviewFragment.F && i != premiumPreviewFragment.I) {
            if (i == premiumPreviewFragment.s) {
                ((zk5) view).setText(kh6.M0(2131746662, null));
            } else if (i == premiumPreviewFragment.H) {
                ((zk5) view).setText(kh6.M0(2131745014, null));
            } else if (i == premiumPreviewFragment.showAdsRow) {
                TLRPC.UserFull Y1 = premiumPreviewFragment.getMessagesController().Y1(premiumPreviewFragment.getUserConfig().e());
                gtb gtbVar = (gtb) view;
                String M0 = kh6.M0(2131745016, null);
                if (Y1 != null && !Y1.sponsored_enabled) {
                    z2 = false;
                }
                gtbVar.l(M0, z2, false);
            }
        } else {
            wtb wtbVar2 = (wtb) view;
            if (!z) {
                wtbVar2.setTextColor(nwb.r1(0.75f, -1));
                wtbVar2.getTextView().setLinkTextColor(-1);
                wtbVar2.setLinkTextRippleColor(Integer.valueOf(nwb.r1(0.15f, -1)));
            }
            wtbVar2.setFixedSize(0);
            if (i == premiumPreviewFragment.I) {
                wtbVar2.setText(bm.G2(bm.Q2(kh6.M0(2131745015, null), -1, 0, new mk8(this, (byte) 15), null), true));
            } else if (i == premiumPreviewFragment.E) {
                if (premiumPreviewFragment.h0) {
                    wtbVar2.setText(kh6.M0(2131746661, null));
                    return;
                }
                TLRPC.TL_help_premiumPromo tL_help_premiumPromo = premiumPreviewFragment.getMediaDataController().E;
                if (tL_help_premiumPromo != null) {
                    SpannableString spannableString = new SpannableString(tL_help_premiumPromo.status_text);
                    dy6.h(tL_help_premiumPromo.status_entities, tL_help_premiumPromo.status_text, spannableString, -1);
                    for (gvb gvbVar : (gvb[]) spannableString.getSpans(0, spannableString.length(), gvb.class)) {
                        fvb fvbVar = gvbVar.b;
                        TLRPC.MessageEntity messageEntity = fvbVar.d;
                        if (messageEntity != null) {
                            String str2 = tL_help_premiumPromo.status_text;
                            int i3 = messageEntity.offset;
                            str = TextUtils.substring(str2, i3, messageEntity.length + i3);
                        } else {
                            str = null;
                        }
                        TLRPC.MessageEntity messageEntity2 = fvbVar.d;
                        if (messageEntity2 instanceof TLRPC.TL_messageEntityBotCommand) {
                            spannableString.setSpan(new tgc(str, 0, fvbVar), fvbVar.b, fvbVar.c, 33);
                        } else if (!(messageEntity2 instanceof TLRPC.TL_messageEntityHashtag) && !(messageEntity2 instanceof TLRPC.TL_messageEntityMention) && !(messageEntity2 instanceof TLRPC.TL_messageEntityCashtag)) {
                            if (messageEntity2 instanceof TLRPC.TL_messageEntityEmail) {
                                spannableString.setSpan(new ygc(k10.i("mailto:", str), fvbVar), fvbVar.b, fvbVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityUrl) {
                                if (!str.toLowerCase().contains("://")) {
                                    spannableString.setSpan(new ugc("http://".concat(str), fvbVar), fvbVar.b, fvbVar.c, 33);
                                } else {
                                    spannableString.setSpan(new ugc(str, fvbVar), fvbVar.b, fvbVar.c, 33);
                                }
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityBankCard) {
                                spannableString.setSpan(new wgc(k10.i("card:", str), fvbVar), fvbVar.b, fvbVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityPhone) {
                                String i4 = ze8.i(str, false);
                                if (str.startsWith("+")) {
                                    i4 = k10.i("+", i4);
                                }
                                spannableString.setSpan(new ugc(k10.i("tel:", i4), fvbVar), fvbVar.b, fvbVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl) {
                                ygc ygcVar = new ygc(fvbVar.d.url, fvbVar);
                                ygcVar.b = true;
                                spannableString.setSpan(ygcVar, fvbVar.b, fvbVar.c, 33);
                                if (!z) {
                                    spannableString.setSpan(new pgc(bm.o()), fvbVar.b, fvbVar.c, 33);
                                }
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityMentionName) {
                                spannableString.setSpan(new zgc(String.valueOf(((TLRPC.TL_messageEntityMentionName) fvbVar.d).user_id), 0, fvbVar), fvbVar.b, fvbVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_inputMessageEntityMentionName) {
                                spannableString.setSpan(new zgc(String.valueOf(((TLRPC.TL_inputMessageEntityMentionName) fvbVar.d).user_id.user_id), 0, fvbVar), fvbVar.b, fvbVar.c, 33);
                            } else if ((fvbVar.a & 4) != 0) {
                                spannableString.setSpan(new vgc(spannableString, fvbVar.b, fvbVar.c, (byte) 0, fvbVar), fvbVar.b, fvbVar.c, 33);
                            } else {
                                spannableString.setSpan(new gvb(fvbVar, 0), fvbVar.b, fvbVar.c, 33);
                            }
                        } else {
                            spannableString.setSpan(new wgc(str, fvbVar), fvbVar.b, fvbVar.c, 33);
                        }
                        if ((fvbVar.a & 256) != 0) {
                            spannableString.setSpan(new gvb(fvbVar, 0), fvbVar.b, fvbVar.c, 33);
                        }
                    }
                    wtbVar2.setText(spannableString);
                }
            }
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        View kt8Var;
        View skaVar;
        iwb iwbVar;
        Context context = viewGroup.getContext();
        switch (i) {
            case 1:
                kt8Var = new kt8(this, context);
                break;
            case 2:
                skaVar = new ska(context, 0, 0);
                kt8Var = skaVar;
                break;
            case 3:
            default:
                kt8Var = new wb((byte) 29, context, this);
                kt8Var.setTag(-33024);
                break;
            case 4:
                skaVar = new u1(context, (byte) 0);
                kt8Var = skaVar;
                break;
            case 5:
                kt8Var = new wtb(context);
                break;
            case 6:
                kt8Var = new View(context);
                kt8Var.setTag(-33024);
                break;
            case 7:
                kt8Var = new zk5(context);
                break;
            case 8:
                iwbVar = ((org.telegram.ui.ActionBar.e) this.c).resourceProvider;
                kt8Var = new gtb(23, iwbVar, context, false, true);
                break;
        }
        return j07.h(kt8Var, kt8Var, -1, -2);
    }
}

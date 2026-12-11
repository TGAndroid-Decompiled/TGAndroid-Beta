package org.telegram.ui;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class b0 extends xe9 {
    public final PremiumPreviewFragment c;

    public b0(PremiumPreviewFragment premiumPreviewFragment) {
        this.c = premiumPreviewFragment;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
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
    public final void t(zf9 zf9Var, int i) {
        String str;
        View view = zf9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.c;
        boolean z = premiumPreviewFragment.i0;
        ?? r2 = premiumPreviewFragment.n;
        boolean z2 = true;
        if (i >= r2 && i < premiumPreviewFragment.r) {
            ps8 ps8Var = (ps8) view;
            kt8 kt8Var = (kt8) premiumPreviewFragment.b.get(i - (r2 == true ? 1 : 0));
            if (i == premiumPreviewFragment.r - 1) {
                z2 = false;
            }
            ps8Var.a(kt8Var, z2);
            return;
        }
        int i2 = premiumPreviewFragment.w;
        if (i >= i2 && i < premiumPreviewFragment.x) {
            ps8 ps8Var2 = (ps8) view;
            kt8 kt8Var2 = (kt8) premiumPreviewFragment.c.get(i - i2);
            if (i == premiumPreviewFragment.x - 1) {
                z2 = false;
            }
            ps8Var2.a(kt8Var2, z2);
        } else if (i == premiumPreviewFragment.y) {
            rtb rtbVar = (rtb) view;
            rtbVar.setText("");
            rtbVar.setFixedSize(12);
        } else if (i != premiumPreviewFragment.E && i != premiumPreviewFragment.F && i != premiumPreviewFragment.I) {
            if (i == premiumPreviewFragment.s) {
                ((yk5) view).setText(jh6.M0(2131746654, null));
            } else if (i == premiumPreviewFragment.H) {
                ((yk5) view).setText(jh6.M0(2131745000, null));
            } else if (i == premiumPreviewFragment.showAdsRow) {
                TLRPC.UserFull Y1 = premiumPreviewFragment.getMessagesController().Y1(premiumPreviewFragment.getUserConfig().e());
                btb btbVar = (btb) view;
                String M0 = jh6.M0(2131745002, null);
                if (Y1 != null && !Y1.sponsored_enabled) {
                    z2 = false;
                }
                btbVar.l(M0, z2, false);
            }
        } else {
            rtb rtbVar2 = (rtb) view;
            if (!z) {
                rtbVar2.setTextColor(jwb.r1(0.75f, -1));
                rtbVar2.getTextView().setLinkTextColor(-1);
                rtbVar2.setLinkTextRippleColor(Integer.valueOf(jwb.r1(0.15f, -1)));
            }
            rtbVar2.setFixedSize(0);
            if (i == premiumPreviewFragment.I) {
                rtbVar2.setText(am.G2(am.Q2(jh6.M0(2131745001, null), -1, 0, new ok8(this, (byte) 13), null), true));
            } else if (i == premiumPreviewFragment.E) {
                if (premiumPreviewFragment.h0) {
                    rtbVar2.setText(jh6.M0(2131746653, null));
                    return;
                }
                TLRPC.TL_help_premiumPromo tL_help_premiumPromo = premiumPreviewFragment.getMediaDataController().E;
                if (tL_help_premiumPromo != null) {
                    SpannableString spannableString = new SpannableString(tL_help_premiumPromo.status_text);
                    rx6.h(tL_help_premiumPromo.status_entities, tL_help_premiumPromo.status_text, spannableString, -1);
                    for (cvb cvbVar : (cvb[]) spannableString.getSpans(0, spannableString.length(), cvb.class)) {
                        bvb bvbVar = cvbVar.b;
                        TLRPC.MessageEntity messageEntity = bvbVar.d;
                        if (messageEntity != null) {
                            String str2 = tL_help_premiumPromo.status_text;
                            int i3 = messageEntity.offset;
                            str = TextUtils.substring(str2, i3, messageEntity.length + i3);
                        } else {
                            str = null;
                        }
                        TLRPC.MessageEntity messageEntity2 = bvbVar.d;
                        if (messageEntity2 instanceof TLRPC.TL_messageEntityBotCommand) {
                            spannableString.setSpan(new hgc(str, 0, bvbVar), bvbVar.b, bvbVar.c, 33);
                        } else if (!(messageEntity2 instanceof TLRPC.TL_messageEntityHashtag) && !(messageEntity2 instanceof TLRPC.TL_messageEntityMention) && !(messageEntity2 instanceof TLRPC.TL_messageEntityCashtag)) {
                            if (messageEntity2 instanceof TLRPC.TL_messageEntityEmail) {
                                spannableString.setSpan(new mgc(j10.i("mailto:", str), bvbVar), bvbVar.b, bvbVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityUrl) {
                                if (!str.toLowerCase().contains("://")) {
                                    spannableString.setSpan(new igc("http://".concat(str), bvbVar), bvbVar.b, bvbVar.c, 33);
                                } else {
                                    spannableString.setSpan(new igc(str, bvbVar), bvbVar.b, bvbVar.c, 33);
                                }
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityBankCard) {
                                spannableString.setSpan(new kgc(j10.i("card:", str), bvbVar), bvbVar.b, bvbVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityPhone) {
                                String i4 = qe8.i(str, false);
                                if (str.startsWith("+")) {
                                    i4 = j10.i("+", i4);
                                }
                                spannableString.setSpan(new igc(j10.i("tel:", i4), bvbVar), bvbVar.b, bvbVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl) {
                                mgc mgcVar = new mgc(bvbVar.d.url, bvbVar);
                                mgcVar.b = true;
                                spannableString.setSpan(mgcVar, bvbVar.b, bvbVar.c, 33);
                                if (!z) {
                                    spannableString.setSpan(new dgc(am.o()), bvbVar.b, bvbVar.c, 33);
                                }
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityMentionName) {
                                spannableString.setSpan(new ngc(String.valueOf(((TLRPC.TL_messageEntityMentionName) bvbVar.d).user_id), 0, bvbVar), bvbVar.b, bvbVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_inputMessageEntityMentionName) {
                                spannableString.setSpan(new ngc(String.valueOf(((TLRPC.TL_inputMessageEntityMentionName) bvbVar.d).user_id.user_id), 0, bvbVar), bvbVar.b, bvbVar.c, 33);
                            } else if ((bvbVar.a & 4) != 0) {
                                spannableString.setSpan(new jgc(spannableString, bvbVar.b, bvbVar.c, (byte) 0, bvbVar), bvbVar.b, bvbVar.c, 33);
                            } else {
                                spannableString.setSpan(new cvb(bvbVar, 0), bvbVar.b, bvbVar.c, 33);
                            }
                        } else {
                            spannableString.setSpan(new kgc(str, bvbVar), bvbVar.b, bvbVar.c, 33);
                        }
                        if ((bvbVar.a & 256) != 0) {
                            spannableString.setSpan(new cvb(bvbVar, 0), bvbVar.b, bvbVar.c, 33);
                        }
                    }
                    rtbVar2.setText(spannableString);
                }
            }
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        View at8Var;
        View mkaVar;
        ewb ewbVar;
        Context context = viewGroup.getContext();
        switch (i) {
            case 1:
                at8Var = new at8(this, context);
                break;
            case 2:
                mkaVar = new mka(context, 0, 0);
                at8Var = mkaVar;
                break;
            case 3:
            default:
                at8Var = new vb((byte) 29, context, this);
                at8Var.setTag(-33024);
                break;
            case 4:
                mkaVar = new u1(context, (byte) 0);
                at8Var = mkaVar;
                break;
            case 5:
                at8Var = new rtb(context);
                break;
            case 6:
                at8Var = new View(context);
                at8Var.setTag(-33024);
                break;
            case 7:
                at8Var = new yk5(context);
                break;
            case 8:
                ewbVar = ((org.telegram.ui.ActionBar.e) this.c).resourceProvider;
                at8Var = new btb(23, ewbVar, context, false, true);
                break;
        }
        return xz6.h(at8Var, at8Var, -1, -2);
    }
}

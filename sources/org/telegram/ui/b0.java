package org.telegram.ui;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class b0 extends no9 {
    public final PremiumPreviewFragment c;

    public b0(PremiumPreviewFragment premiumPreviewFragment) {
        this.c = premiumPreviewFragment;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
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
    public final void t(pp9 pp9Var, int i) {
        String str;
        View view = pp9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.c;
        boolean z = premiumPreviewFragment.l0;
        ?? r2 = premiumPreviewFragment.n;
        boolean z2 = true;
        if (i >= r2 && i < premiumPreviewFragment.r) {
            x19 x19Var = (x19) view;
            s29 s29Var = (s29) premiumPreviewFragment.b.get(i - (r2 == true ? 1 : 0));
            if (i == premiumPreviewFragment.r - 1) {
                z2 = false;
            }
            x19Var.a(s29Var, z2);
            return;
        }
        int i2 = premiumPreviewFragment.w;
        if (i >= i2 && i < premiumPreviewFragment.x) {
            x19 x19Var2 = (x19) view;
            s29 s29Var2 = (s29) premiumPreviewFragment.c.get(i - i2);
            if (i == premiumPreviewFragment.x - 1) {
                z2 = false;
            }
            x19Var2.a(s29Var2, z2);
        } else if (i == premiumPreviewFragment.y) {
            xod xodVar = (xod) view;
            xodVar.setText("");
            xodVar.setFixedSize(12);
        } else if (i != premiumPreviewFragment.H && i != premiumPreviewFragment.I && i != premiumPreviewFragment.L) {
            if (i == premiumPreviewFragment.s) {
                ((or5) view).setText(qo6.M0(2131746560, null));
            } else if (i == premiumPreviewFragment.K) {
                ((or5) view).setText(qo6.M0(2131744906, null));
            } else if (i == premiumPreviewFragment.showAdsRow) {
                TLRPC.UserFull c2 = premiumPreviewFragment.getMessagesController().c2(premiumPreviewFragment.getUserConfig().e());
                hod hodVar = (hod) view;
                String M0 = qo6.M0(2131744908, null);
                if (c2 != null && !c2.sponsored_enabled) {
                    z2 = false;
                }
                hodVar.l(M0, z2, false);
            }
        } else {
            xod xodVar2 = (xod) view;
            if (!z) {
                xodVar2.setTextColor(ord.q1(0.75f, -1));
                xodVar2.getTextView().setLinkTextColor(-1);
                xodVar2.setLinkTextRippleColor(Integer.valueOf(ord.q1(0.15f, -1)));
            }
            xodVar2.setFixedSize(0);
            if (i == premiumPreviewFragment.L) {
                xodVar2.setText(an.I2(an.S2(qo6.M0(2131744907, null), -1, 0, new vp8(this, (byte) 22), null), true));
            } else if (i == premiumPreviewFragment.H) {
                if (premiumPreviewFragment.k0) {
                    xodVar2.setText(qo6.M0(2131746559, null));
                    return;
                }
                TLRPC.TL_help_premiumPromo tL_help_premiumPromo = premiumPreviewFragment.getMediaDataController().H;
                if (tL_help_premiumPromo != null) {
                    SpannableString spannableString = new SpannableString(tL_help_premiumPromo.status_text);
                    q57.i(tL_help_premiumPromo.status_entities, tL_help_premiumPromo.status_text, spannableString, -1);
                    for (hqd hqdVar : (hqd[]) spannableString.getSpans(0, spannableString.length(), hqd.class)) {
                        gqd gqdVar = hqdVar.b;
                        TLRPC.MessageEntity messageEntity = gqdVar.d;
                        if (messageEntity != null) {
                            String str2 = tL_help_premiumPromo.status_text;
                            int i3 = messageEntity.offset;
                            str = TextUtils.substring(str2, i3, messageEntity.length + i3);
                        } else {
                            str = null;
                        }
                        TLRPC.MessageEntity messageEntity2 = gqdVar.d;
                        if (messageEntity2 instanceof TLRPC.TL_messageEntityBotCommand) {
                            spannableString.setSpan(new mce(str, 0, gqdVar), gqdVar.b, gqdVar.c, 33);
                        } else if (!(messageEntity2 instanceof TLRPC.TL_messageEntityHashtag) && !(messageEntity2 instanceof TLRPC.TL_messageEntityMention) && !(messageEntity2 instanceof TLRPC.TL_messageEntityCashtag)) {
                            if (messageEntity2 instanceof TLRPC.TL_messageEntityEmail) {
                                spannableString.setSpan(new rce(w50.i("mailto:", str), gqdVar), gqdVar.b, gqdVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityUrl) {
                                if (!str.toLowerCase().contains("://")) {
                                    spannableString.setSpan(new nce("http://".concat(str), gqdVar), gqdVar.b, gqdVar.c, 33);
                                } else {
                                    spannableString.setSpan(new nce(str, gqdVar), gqdVar.b, gqdVar.c, 33);
                                }
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityBankCard) {
                                spannableString.setSpan(new pce(w50.i("card:", str), gqdVar), gqdVar.b, gqdVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityPhone) {
                                String i4 = wn8.i(str, false);
                                if (str.startsWith("+")) {
                                    i4 = w50.i("+", i4);
                                }
                                spannableString.setSpan(new nce(w50.i("tel:", i4), gqdVar), gqdVar.b, gqdVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl) {
                                rce rceVar = new rce(gqdVar.d.url, gqdVar);
                                rceVar.b = true;
                                spannableString.setSpan(rceVar, gqdVar.b, gqdVar.c, 33);
                                if (!z) {
                                    spannableString.setSpan(new ice(an.o()), gqdVar.b, gqdVar.c, 33);
                                }
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityMentionName) {
                                spannableString.setSpan(new sce(String.valueOf(((TLRPC.TL_messageEntityMentionName) gqdVar.d).user_id), 0, gqdVar), gqdVar.b, gqdVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_inputMessageEntityMentionName) {
                                spannableString.setSpan(new sce(String.valueOf(((TLRPC.TL_inputMessageEntityMentionName) gqdVar.d).user_id.user_id), 0, gqdVar), gqdVar.b, gqdVar.c, 33);
                            } else if ((gqdVar.a & 4) != 0) {
                                spannableString.setSpan(new oce(spannableString, gqdVar.b, gqdVar.c, (byte) 0, gqdVar), gqdVar.b, gqdVar.c, 33);
                            } else {
                                spannableString.setSpan(new hqd(gqdVar, 0), gqdVar.b, gqdVar.c, 33);
                            }
                        } else {
                            spannableString.setSpan(new pce(str, gqdVar), gqdVar.b, gqdVar.c, 33);
                        }
                        if ((gqdVar.a & 256) != 0) {
                            spannableString.setSpan(new hqd(gqdVar, 0), gqdVar.b, gqdVar.c, 33);
                        }
                    }
                    xodVar2.setText(spannableString);
                }
            }
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        View i29Var;
        View ivaVar;
        krd krdVar;
        Context context = viewGroup.getContext();
        switch (i) {
            case 1:
                i29Var = new i29(this, context);
                break;
            case 2:
                ivaVar = new iva(context, 0, 0);
                i29Var = ivaVar;
                break;
            case 3:
            default:
                i29Var = new wb((byte) 29, context, this);
                i29Var.setTag(-33024);
                break;
            case 4:
                ivaVar = new t1(context, (byte) 0);
                i29Var = ivaVar;
                break;
            case 5:
                i29Var = new xod(context);
                break;
            case 6:
                i29Var = new View(context);
                i29Var.setTag(-33024);
                break;
            case 7:
                i29Var = new or5(context);
                break;
            case 8:
                krdVar = ((org.telegram.ui.ActionBar.e) this.c).resourceProvider;
                i29Var = new hod(23, krdVar, context, false, true);
                break;
        }
        return qz6.h(i29Var, i29Var, -1, -2);
    }
}

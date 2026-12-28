package org.telegram.ui;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class y extends jf9 {
    public final PremiumPreviewFragment c;

    public y(PremiumPreviewFragment premiumPreviewFragment) {
        this.c = premiumPreviewFragment;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        int i = kg9Var.f;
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
    public final void t(kg9 kg9Var, int i) {
        String str;
        View view = kg9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.c;
        boolean z = premiumPreviewFragment.l0;
        ?? r2 = premiumPreviewFragment.n;
        boolean z2 = true;
        if (i >= r2 && i < premiumPreviewFragment.r) {
            mt8 mt8Var = (mt8) view;
            gu8 gu8Var = (gu8) premiumPreviewFragment.b.get(i - (r2 == true ? 1 : 0));
            if (i == premiumPreviewFragment.r - 1) {
                z2 = false;
            }
            mt8Var.a(gu8Var, z2);
            return;
        }
        int i2 = premiumPreviewFragment.w;
        if (i >= i2 && i < premiumPreviewFragment.x) {
            mt8 mt8Var2 = (mt8) view;
            gu8 gu8Var2 = (gu8) premiumPreviewFragment.c.get(i - i2);
            if (i == premiumPreviewFragment.x - 1) {
                z2 = false;
            }
            mt8Var2.a(gu8Var2, z2);
        } else if (i == premiumPreviewFragment.y) {
            jge jgeVar = (jge) view;
            jgeVar.setText("");
            jgeVar.setFixedSize(12);
        } else if (i != premiumPreviewFragment.H && i != premiumPreviewFragment.I && i != premiumPreviewFragment.L) {
            if (i == premiumPreviewFragment.s) {
                ((zl5) view).setText(ki6.M0(2131746560, null));
            } else if (i == premiumPreviewFragment.K) {
                ((zl5) view).setText(ki6.M0(2131744906, null));
            } else if (i == premiumPreviewFragment.showAdsRow) {
                rzc c2 = premiumPreviewFragment.getMessagesController().c2(premiumPreviewFragment.getUserConfig().e());
                tfe tfeVar = (tfe) view;
                String M0 = ki6.M0(2131744908, null);
                if (c2 != null && !c2.sponsored_enabled) {
                    z2 = false;
                }
                tfeVar.l(M0, z2, false);
            }
        } else {
            jge jgeVar2 = (jge) view;
            if (!z) {
                jgeVar2.setTextColor(aje.q1(0.75f, -1));
                jgeVar2.getTextView().setLinkTextColor(-1);
                jgeVar2.setLinkTextRippleColor(Integer.valueOf(aje.q1(0.15f, -1)));
            }
            jgeVar2.setFixedSize(0);
            if (i == premiumPreviewFragment.L) {
                jgeVar2.setText(nm.I2(nm.S2(ki6.M0(2131744907, null), -1, 0, new hh8(this, (byte) 24), null), true));
            } else if (i == premiumPreviewFragment.H) {
                if (premiumPreviewFragment.k0) {
                    jgeVar2.setText(ki6.M0(2131746559, null));
                    return;
                }
                TLRPC.TL_help_premiumPromo tL_help_premiumPromo = premiumPreviewFragment.getMediaDataController().H;
                if (tL_help_premiumPromo != null) {
                    SpannableString spannableString = new SpannableString(tL_help_premiumPromo.status_text);
                    sy6.j(tL_help_premiumPromo.status_entities, tL_help_premiumPromo.status_text, spannableString, -1);
                    for (the theVar : (the[]) spannableString.getSpans(0, spannableString.length(), the.class)) {
                        she sheVar = theVar.b;
                        TLRPC.MessageEntity messageEntity = sheVar.d;
                        if (messageEntity != null) {
                            String str2 = tL_help_premiumPromo.status_text;
                            int i3 = messageEntity.offset;
                            str = TextUtils.substring(str2, i3, messageEntity.length + i3);
                        } else {
                            str = null;
                        }
                        TLRPC.MessageEntity messageEntity2 = sheVar.d;
                        if (messageEntity2 instanceof TLRPC.TL_messageEntityBotCommand) {
                            spannableString.setSpan(new e3f(str, 0, sheVar), sheVar.b, sheVar.c, 33);
                        } else if (!(messageEntity2 instanceof TLRPC.TL_messageEntityHashtag) && !(messageEntity2 instanceof TLRPC.TL_messageEntityMention) && !(messageEntity2 instanceof TLRPC.TL_messageEntityCashtag)) {
                            if (messageEntity2 instanceof TLRPC.TL_messageEntityEmail) {
                                spannableString.setSpan(new j3f(h50.i("mailto:", str), sheVar), sheVar.b, sheVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityUrl) {
                                if (!str.toLowerCase().contains("://")) {
                                    spannableString.setSpan(new f3f("http://".concat(str), sheVar), sheVar.b, sheVar.c, 33);
                                } else {
                                    spannableString.setSpan(new f3f(str, sheVar), sheVar.b, sheVar.c, 33);
                                }
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityBankCard) {
                                spannableString.setSpan(new h3f(h50.i("card:", str), sheVar), sheVar.b, sheVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityPhone) {
                                String i4 = sf8.i(str, false);
                                if (str.startsWith("+")) {
                                    i4 = h50.i("+", i4);
                                }
                                spannableString.setSpan(new f3f(h50.i("tel:", i4), sheVar), sheVar.b, sheVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl) {
                                j3f j3fVar = new j3f(sheVar.d.url, sheVar);
                                j3fVar.b = true;
                                spannableString.setSpan(j3fVar, sheVar.b, sheVar.c, 33);
                                if (!z) {
                                    spannableString.setSpan(new a3f(nm.o()), sheVar.b, sheVar.c, 33);
                                }
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityMentionName) {
                                spannableString.setSpan(new k3f(String.valueOf(((TLRPC.TL_messageEntityMentionName) sheVar.d).user_id), 0, sheVar), sheVar.b, sheVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_inputMessageEntityMentionName) {
                                spannableString.setSpan(new k3f(String.valueOf(((TLRPC.TL_inputMessageEntityMentionName) sheVar.d).user_id.user_id), 0, sheVar), sheVar.b, sheVar.c, 33);
                            } else if ((sheVar.a & 4) != 0) {
                                spannableString.setSpan(new g3f(spannableString, sheVar.b, sheVar.c, (byte) 0, sheVar), sheVar.b, sheVar.c, 33);
                            } else {
                                spannableString.setSpan(new the(sheVar, 0), sheVar.b, sheVar.c, 33);
                            }
                        } else {
                            spannableString.setSpan(new h3f(str, sheVar), sheVar.b, sheVar.c, 33);
                        }
                        if ((sheVar.a & 256) != 0) {
                            spannableString.setSpan(new the(sheVar, 0), sheVar.b, sheVar.c, 33);
                        }
                    }
                    jgeVar2.setText(spannableString);
                }
            }
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        View wt8Var;
        wie wieVar;
        Context context = viewGroup.getContext();
        switch (i) {
            case 1:
                wt8Var = new wt8(this, context);
                break;
            case 2:
                wt8Var = new yka(context, 0, 0);
                break;
            case 3:
            default:
                wt8Var = new cu8((byte) 0, context, this);
                wt8Var.setTag(-33024);
                break;
            case 4:
                wt8Var = new t1(context, (byte) 0);
                break;
            case 5:
                wt8Var = new jge(context);
                break;
            case 6:
                wt8Var = new View(context);
                wt8Var.setTag(-33024);
                break;
            case 7:
                wt8Var = new zl5(context);
                break;
            case 8:
                wieVar = ((org.telegram.ui.ActionBar.e) this.c).resourceProvider;
                wt8Var = new tfe(23, wieVar, context, false, true);
                break;
        }
        return ss6.i(wt8Var, wt8Var, -1, -2);
    }
}

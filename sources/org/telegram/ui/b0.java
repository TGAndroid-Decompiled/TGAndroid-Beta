package org.telegram.ui;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class b0 extends be9 {
    public final PremiumPreviewFragment c;

    public b0(PremiumPreviewFragment premiumPreviewFragment) {
        this.c = premiumPreviewFragment;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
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
    public final void t(ef9 ef9Var, int i) {
        String str;
        View view = ef9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.c;
        boolean z = premiumPreviewFragment.i0;
        ?? r2 = premiumPreviewFragment.n;
        boolean z2 = true;
        if (i >= r2 && i < premiumPreviewFragment.r) {
            ur8 ur8Var = (ur8) view;
            ps8 ps8Var = (ps8) premiumPreviewFragment.b.get(i - (r2 == true ? 1 : 0));
            if (i == premiumPreviewFragment.r - 1) {
                z2 = false;
            }
            ur8Var.a(ps8Var, z2);
            return;
        }
        int i2 = premiumPreviewFragment.w;
        if (i >= i2 && i < premiumPreviewFragment.x) {
            ur8 ur8Var2 = (ur8) view;
            ps8 ps8Var2 = (ps8) premiumPreviewFragment.c.get(i - i2);
            if (i == premiumPreviewFragment.x - 1) {
                z2 = false;
            }
            ur8Var2.a(ps8Var2, z2);
        } else if (i == premiumPreviewFragment.y) {
            atb atbVar = (atb) view;
            atbVar.setText("");
            atbVar.setFixedSize(12);
        } else if (i != premiumPreviewFragment.E && i != premiumPreviewFragment.F && i != premiumPreviewFragment.I) {
            if (i == premiumPreviewFragment.s) {
                ((vj5) view).setText(fg6.M0(2131746671, null));
            } else if (i == premiumPreviewFragment.H) {
                ((vj5) view).setText(fg6.M0(2131745023, null));
            } else if (i == premiumPreviewFragment.showAdsRow) {
                TLRPC.UserFull Y1 = premiumPreviewFragment.getMessagesController().Y1(premiumPreviewFragment.getUserConfig().e());
                ksb ksbVar = (ksb) view;
                String M0 = fg6.M0(2131745025, null);
                if (Y1 != null && !Y1.sponsored_enabled) {
                    z2 = false;
                }
                ksbVar.l(M0, z2, false);
            }
        } else {
            atb atbVar2 = (atb) view;
            if (!z) {
                atbVar2.setTextColor(svb.r1(0.75f, -1));
                atbVar2.getTextView().setLinkTextColor(-1);
                atbVar2.setLinkTextRippleColor(Integer.valueOf(svb.r1(0.15f, -1)));
            }
            atbVar2.setFixedSize(0);
            if (i == premiumPreviewFragment.I) {
                atbVar2.setText(ul.F2(ul.P2(fg6.M0(2131745024, null), -1, 0, new dk8(this, (byte) 11), null), true));
            } else if (i == premiumPreviewFragment.E) {
                if (premiumPreviewFragment.h0) {
                    atbVar2.setText(fg6.M0(2131746670, null));
                    return;
                }
                TLRPC.TL_help_premiumPromo tL_help_premiumPromo = premiumPreviewFragment.getMediaDataController().E;
                if (tL_help_premiumPromo != null) {
                    SpannableString spannableString = new SpannableString(tL_help_premiumPromo.status_text);
                    yw6.h(tL_help_premiumPromo.status_entities, tL_help_premiumPromo.status_text, spannableString, -1);
                    for (kub kubVar : (kub[]) spannableString.getSpans(0, spannableString.length(), kub.class)) {
                        jub jubVar = kubVar.b;
                        TLRPC.MessageEntity messageEntity = jubVar.d;
                        if (messageEntity != null) {
                            String str2 = tL_help_premiumPromo.status_text;
                            int i3 = messageEntity.offset;
                            str = TextUtils.substring(str2, i3, messageEntity.length + i3);
                        } else {
                            str = null;
                        }
                        TLRPC.MessageEntity messageEntity2 = jubVar.d;
                        if (messageEntity2 instanceof TLRPC.TL_messageEntityBotCommand) {
                            spannableString.setSpan(new zfc(str, 0, jubVar), jubVar.b, jubVar.c, 33);
                        } else if (!(messageEntity2 instanceof TLRPC.TL_messageEntityHashtag) && !(messageEntity2 instanceof TLRPC.TL_messageEntityMention) && !(messageEntity2 instanceof TLRPC.TL_messageEntityCashtag)) {
                            if (messageEntity2 instanceof TLRPC.TL_messageEntityEmail) {
                                spannableString.setSpan(new egc(f10.i("mailto:", str), jubVar), jubVar.b, jubVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityUrl) {
                                if (!str.toLowerCase().contains("://")) {
                                    spannableString.setSpan(new agc("http://".concat(str), jubVar), jubVar.b, jubVar.c, 33);
                                } else {
                                    spannableString.setSpan(new agc(str, jubVar), jubVar.b, jubVar.c, 33);
                                }
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityBankCard) {
                                spannableString.setSpan(new cgc(f10.i("card:", str), jubVar), jubVar.b, jubVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityPhone) {
                                String i4 = ud8.i(str, false);
                                if (str.startsWith("+")) {
                                    i4 = f10.i("+", i4);
                                }
                                spannableString.setSpan(new agc(f10.i("tel:", i4), jubVar), jubVar.b, jubVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl) {
                                egc egcVar = new egc(jubVar.d.url, jubVar);
                                egcVar.b = true;
                                spannableString.setSpan(egcVar, jubVar.b, jubVar.c, 33);
                                if (!z) {
                                    spannableString.setSpan(new vfc(ul.o()), jubVar.b, jubVar.c, 33);
                                }
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityMentionName) {
                                spannableString.setSpan(new fgc(String.valueOf(((TLRPC.TL_messageEntityMentionName) jubVar.d).user_id), 0, jubVar), jubVar.b, jubVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_inputMessageEntityMentionName) {
                                spannableString.setSpan(new fgc(String.valueOf(((TLRPC.TL_inputMessageEntityMentionName) jubVar.d).user_id.user_id), 0, jubVar), jubVar.b, jubVar.c, 33);
                            } else if ((jubVar.a & 4) != 0) {
                                spannableString.setSpan(new bgc(spannableString, jubVar.b, jubVar.c, (byte) 0, jubVar), jubVar.b, jubVar.c, 33);
                            } else {
                                spannableString.setSpan(new kub(jubVar, 0), jubVar.b, jubVar.c, 33);
                            }
                        } else {
                            spannableString.setSpan(new cgc(str, jubVar), jubVar.b, jubVar.c, 33);
                        }
                        if ((jubVar.a & 256) != 0) {
                            spannableString.setSpan(new kub(jubVar, 0), jubVar.b, jubVar.c, 33);
                        }
                    }
                    atbVar2.setText(spannableString);
                }
            }
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        View fs8Var;
        View xjaVar;
        nvb nvbVar;
        Context context = viewGroup.getContext();
        switch (i) {
            case 1:
                fs8Var = new fs8(this, context);
                break;
            case 2:
                xjaVar = new xja(context, 0, 0);
                fs8Var = xjaVar;
                break;
            case 3:
            default:
                fs8Var = new vb((byte) 29, context, this);
                fs8Var.setTag(-33024);
                break;
            case 4:
                xjaVar = new u1(context, (byte) 0);
                fs8Var = xjaVar;
                break;
            case 5:
                fs8Var = new atb(context);
                break;
            case 6:
                fs8Var = new View(context);
                fs8Var.setTag(-33024);
                break;
            case 7:
                fs8Var = new vj5(context);
                break;
            case 8:
                nvbVar = ((org.telegram.ui.ActionBar.e) this.c).resourceProvider;
                fs8Var = new ksb(23, nvbVar, context, false, true);
                break;
        }
        return ez6.h(fs8Var, fs8Var, -1, -2);
    }
}

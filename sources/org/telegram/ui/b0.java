package org.telegram.ui;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class b0 extends an9 {
    public final PremiumPreviewFragment c;

    public b0(PremiumPreviewFragment premiumPreviewFragment) {
        this.c = premiumPreviewFragment;
    }

    @Override
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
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
    public final void t(co9 co9Var, int i) {
        String str;
        View view = co9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.c;
        boolean z = premiumPreviewFragment.l0;
        ?? r2 = premiumPreviewFragment.n;
        boolean z2 = true;
        if (i >= r2 && i < premiumPreviewFragment.r) {
            n09 n09Var = (n09) view;
            j19 j19Var = (j19) premiumPreviewFragment.b.get(i - (r2 == true ? 1 : 0));
            if (i == premiumPreviewFragment.r - 1) {
                z2 = false;
            }
            n09Var.a(j19Var, z2);
            return;
        }
        int i2 = premiumPreviewFragment.w;
        if (i >= i2 && i < premiumPreviewFragment.x) {
            n09 n09Var2 = (n09) view;
            j19 j19Var2 = (j19) premiumPreviewFragment.c.get(i - i2);
            if (i == premiumPreviewFragment.x - 1) {
                z2 = false;
            }
            n09Var2.a(j19Var2, z2);
        } else if (i == premiumPreviewFragment.y) {
            r3c r3cVar = (r3c) view;
            r3cVar.setText("");
            r3cVar.setFixedSize(12);
        } else if (i != premiumPreviewFragment.H && i != premiumPreviewFragment.I && i != premiumPreviewFragment.L) {
            if (i == premiumPreviewFragment.s) {
                ((qq5) view).setText(on6.M0(2131746602, null));
            } else if (i == premiumPreviewFragment.K) {
                ((qq5) view).setText(on6.M0(2131744948, null));
            } else if (i == premiumPreviewFragment.showAdsRow) {
                TLRPC.UserFull Y1 = premiumPreviewFragment.getMessagesController().Y1(premiumPreviewFragment.getUserConfig().e());
                b3c b3cVar = (b3c) view;
                String M0 = on6.M0(2131744950, null);
                if (Y1 != null && !Y1.sponsored_enabled) {
                    z2 = false;
                }
                b3cVar.l(M0, z2, false);
            }
        } else {
            r3c r3cVar2 = (r3c) view;
            if (!z) {
                r3cVar2.setTextColor(j6c.p1(0.75f, -1));
                r3cVar2.getTextView().setLinkTextColor(-1);
                r3cVar2.setLinkTextRippleColor(Integer.valueOf(j6c.p1(0.15f, -1)));
            }
            r3cVar2.setFixedSize(0);
            if (i == premiumPreviewFragment.L) {
                r3cVar2.setText(cm.G2(cm.Q2(on6.M0(2131744949, null), -1, 0, new pr8(this, (byte) 16), null), true));
            } else if (i == premiumPreviewFragment.H) {
                if (premiumPreviewFragment.k0) {
                    r3cVar2.setText(on6.M0(2131746601, null));
                    return;
                }
                TLRPC.TL_help_premiumPromo tL_help_premiumPromo = premiumPreviewFragment.getMediaDataController().H;
                if (tL_help_premiumPromo != null) {
                    SpannableString spannableString = new SpannableString(tL_help_premiumPromo.status_text);
                    l47.h(tL_help_premiumPromo.status_entities, tL_help_premiumPromo.status_text, spannableString, -1);
                    for (b5c b5cVar : (b5c[]) spannableString.getSpans(0, spannableString.length(), b5c.class)) {
                        a5c a5cVar = b5cVar.b;
                        TLRPC.MessageEntity messageEntity = a5cVar.d;
                        if (messageEntity != null) {
                            String str2 = tL_help_premiumPromo.status_text;
                            int i3 = messageEntity.offset;
                            str = TextUtils.substring(str2, i3, messageEntity.length + i3);
                        } else {
                            str = null;
                        }
                        TLRPC.MessageEntity messageEntity2 = a5cVar.d;
                        if (messageEntity2 instanceof TLRPC.TL_messageEntityBotCommand) {
                            spannableString.setSpan(new arc(str, 0, a5cVar), a5cVar.b, a5cVar.c, 33);
                        } else if (!(messageEntity2 instanceof TLRPC.TL_messageEntityHashtag) && !(messageEntity2 instanceof TLRPC.TL_messageEntityMention) && !(messageEntity2 instanceof TLRPC.TL_messageEntityCashtag)) {
                            if (messageEntity2 instanceof TLRPC.TL_messageEntityEmail) {
                                spannableString.setSpan(new frc(y40.i("mailto:", str), a5cVar), a5cVar.b, a5cVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityUrl) {
                                if (!str.toLowerCase().contains("://")) {
                                    spannableString.setSpan(new brc("http://".concat(str), a5cVar), a5cVar.b, a5cVar.c, 33);
                                } else {
                                    spannableString.setSpan(new brc(str, a5cVar), a5cVar.b, a5cVar.c, 33);
                                }
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityBankCard) {
                                spannableString.setSpan(new drc(y40.i("card:", str), a5cVar), a5cVar.b, a5cVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityPhone) {
                                String i4 = om8.i(str, false);
                                if (str.startsWith("+")) {
                                    i4 = y40.i("+", i4);
                                }
                                spannableString.setSpan(new brc(y40.i("tel:", i4), a5cVar), a5cVar.b, a5cVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl) {
                                frc frcVar = new frc(a5cVar.d.url, a5cVar);
                                frcVar.b = true;
                                spannableString.setSpan(frcVar, a5cVar.b, a5cVar.c, 33);
                                if (!z) {
                                    spannableString.setSpan(new wqc(cm.o()), a5cVar.b, a5cVar.c, 33);
                                }
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityMentionName) {
                                spannableString.setSpan(new grc(String.valueOf(((TLRPC.TL_messageEntityMentionName) a5cVar.d).user_id), 0, a5cVar), a5cVar.b, a5cVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_inputMessageEntityMentionName) {
                                spannableString.setSpan(new grc(String.valueOf(((TLRPC.TL_inputMessageEntityMentionName) a5cVar.d).user_id.user_id), 0, a5cVar), a5cVar.b, a5cVar.c, 33);
                            } else if ((a5cVar.a & 4) != 0) {
                                spannableString.setSpan(new crc(spannableString, a5cVar.b, a5cVar.c, (byte) 0, a5cVar), a5cVar.b, a5cVar.c, 33);
                            } else {
                                spannableString.setSpan(new b5c(a5cVar, 0), a5cVar.b, a5cVar.c, 33);
                            }
                        } else {
                            spannableString.setSpan(new drc(str, a5cVar), a5cVar.b, a5cVar.c, 33);
                        }
                        if ((a5cVar.a & 256) != 0) {
                            spannableString.setSpan(new b5c(a5cVar, 0), a5cVar.b, a5cVar.c, 33);
                        }
                    }
                    r3cVar2.setText(spannableString);
                }
            }
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        View y09Var;
        View auaVar;
        f6c f6cVar;
        Context context = viewGroup.getContext();
        switch (i) {
            case 1:
                y09Var = new y09(this, context);
                break;
            case 2:
                auaVar = new aua(context, 0, 0);
                y09Var = auaVar;
                break;
            case 3:
            default:
                y09Var = new wb((byte) 29, context, this);
                y09Var.setTag(-33024);
                break;
            case 4:
                auaVar = new t1(context, (byte) 0);
                y09Var = auaVar;
                break;
            case 5:
                y09Var = new r3c(context);
                break;
            case 6:
                y09Var = new View(context);
                y09Var.setTag(-33024);
                break;
            case 7:
                y09Var = new qq5(context);
                break;
            case 8:
                f6cVar = ((org.telegram.ui.ActionBar.e) this.c).resourceProvider;
                y09Var = new b3c(23, f6cVar, context, false, true);
                break;
        }
        return ny6.g(y09Var, y09Var, -1, -2);
    }
}

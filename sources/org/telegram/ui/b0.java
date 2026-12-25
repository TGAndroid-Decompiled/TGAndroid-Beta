package org.telegram.ui;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class b0 extends tn9 {
    public final PremiumPreviewFragment c;

    public b0(PremiumPreviewFragment premiumPreviewFragment) {
        this.c = premiumPreviewFragment;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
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
    public final void t(vo9 vo9Var, int i) {
        String str;
        View view = vo9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.c;
        boolean z = premiumPreviewFragment.l0;
        ?? r2 = premiumPreviewFragment.n;
        boolean z2 = true;
        if (i >= r2 && i < premiumPreviewFragment.r) {
            b19 b19Var = (b19) view;
            w19 w19Var = (w19) premiumPreviewFragment.b.get(i - (r2 == true ? 1 : 0));
            if (i == premiumPreviewFragment.r - 1) {
                z2 = false;
            }
            b19Var.a(w19Var, z2);
            return;
        }
        int i2 = premiumPreviewFragment.w;
        if (i >= i2 && i < premiumPreviewFragment.x) {
            b19 b19Var2 = (b19) view;
            w19 w19Var2 = (w19) premiumPreviewFragment.c.get(i - i2);
            if (i == premiumPreviewFragment.x - 1) {
                z2 = false;
            }
            b19Var2.a(w19Var2, z2);
        } else if (i == premiumPreviewFragment.y) {
            m4c m4cVar = (m4c) view;
            m4cVar.setText("");
            m4cVar.setFixedSize(12);
        } else if (i != premiumPreviewFragment.H && i != premiumPreviewFragment.I && i != premiumPreviewFragment.L) {
            if (i == premiumPreviewFragment.s) {
                ((tr5) view).setText(uo6.M0(2131746560, null));
            } else if (i == premiumPreviewFragment.K) {
                ((tr5) view).setText(uo6.M0(2131744906, null));
            } else if (i == premiumPreviewFragment.showAdsRow) {
                TLRPC.UserFull c2 = premiumPreviewFragment.getMessagesController().c2(premiumPreviewFragment.getUserConfig().e());
                w3c w3cVar = (w3c) view;
                String M0 = uo6.M0(2131744908, null);
                if (c2 != null && !c2.sponsored_enabled) {
                    z2 = false;
                }
                w3cVar.l(M0, z2, false);
            }
        } else {
            m4c m4cVar2 = (m4c) view;
            if (!z) {
                m4cVar2.setTextColor(d7c.q1(0.75f, -1));
                m4cVar2.getTextView().setLinkTextColor(-1);
                m4cVar2.setLinkTextRippleColor(Integer.valueOf(d7c.q1(0.15f, -1)));
            }
            m4cVar2.setFixedSize(0);
            if (i == premiumPreviewFragment.L) {
                m4cVar2.setText(cn.H2(cn.R2(uo6.M0(2131744907, null), -1, 0, new uo8(this, (byte) 24), null), true));
            } else if (i == premiumPreviewFragment.H) {
                if (premiumPreviewFragment.k0) {
                    m4cVar2.setText(uo6.M0(2131746559, null));
                    return;
                }
                TLRPC.TL_help_premiumPromo tL_help_premiumPromo = premiumPreviewFragment.getMediaDataController().H;
                if (tL_help_premiumPromo != null) {
                    SpannableString spannableString = new SpannableString(tL_help_premiumPromo.status_text);
                    i57.i(tL_help_premiumPromo.status_entities, tL_help_premiumPromo.status_text, spannableString, -1);
                    for (w5c w5cVar : (w5c[]) spannableString.getSpans(0, spannableString.length(), w5c.class)) {
                        v5c v5cVar = w5cVar.b;
                        TLRPC.MessageEntity messageEntity = v5cVar.d;
                        if (messageEntity != null) {
                            String str2 = tL_help_premiumPromo.status_text;
                            int i3 = messageEntity.offset;
                            str = TextUtils.substring(str2, i3, messageEntity.length + i3);
                        } else {
                            str = null;
                        }
                        TLRPC.MessageEntity messageEntity2 = v5cVar.d;
                        if (messageEntity2 instanceof TLRPC.TL_messageEntityBotCommand) {
                            spannableString.setSpan(new zrc(str, 0, v5cVar), v5cVar.b, v5cVar.c, 33);
                        } else if (!(messageEntity2 instanceof TLRPC.TL_messageEntityHashtag) && !(messageEntity2 instanceof TLRPC.TL_messageEntityMention) && !(messageEntity2 instanceof TLRPC.TL_messageEntityCashtag)) {
                            if (messageEntity2 instanceof TLRPC.TL_messageEntityEmail) {
                                spannableString.setSpan(new esc(y50.i("mailto:", str), v5cVar), v5cVar.b, v5cVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityUrl) {
                                if (!str.toLowerCase().contains("://")) {
                                    spannableString.setSpan(new asc("http://".concat(str), v5cVar), v5cVar.b, v5cVar.c, 33);
                                } else {
                                    spannableString.setSpan(new asc(str, v5cVar), v5cVar.b, v5cVar.c, 33);
                                }
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityBankCard) {
                                spannableString.setSpan(new csc(y50.i("card:", str), v5cVar), v5cVar.b, v5cVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityPhone) {
                                String i4 = an8.i(str, false);
                                if (str.startsWith("+")) {
                                    i4 = y50.i("+", i4);
                                }
                                spannableString.setSpan(new asc(y50.i("tel:", i4), v5cVar), v5cVar.b, v5cVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl) {
                                esc escVar = new esc(v5cVar.d.url, v5cVar);
                                escVar.b = true;
                                spannableString.setSpan(escVar, v5cVar.b, v5cVar.c, 33);
                                if (!z) {
                                    spannableString.setSpan(new vrc(cn.o()), v5cVar.b, v5cVar.c, 33);
                                }
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityMentionName) {
                                spannableString.setSpan(new fsc(String.valueOf(((TLRPC.TL_messageEntityMentionName) v5cVar.d).user_id), 0, v5cVar), v5cVar.b, v5cVar.c, 33);
                            } else if (messageEntity2 instanceof TLRPC.TL_inputMessageEntityMentionName) {
                                spannableString.setSpan(new fsc(String.valueOf(((TLRPC.TL_inputMessageEntityMentionName) v5cVar.d).user_id.user_id), 0, v5cVar), v5cVar.b, v5cVar.c, 33);
                            } else if ((v5cVar.a & 4) != 0) {
                                spannableString.setSpan(new bsc(spannableString, v5cVar.b, v5cVar.c, (byte) 0, v5cVar), v5cVar.b, v5cVar.c, 33);
                            } else {
                                spannableString.setSpan(new w5c(v5cVar, 0), v5cVar.b, v5cVar.c, 33);
                            }
                        } else {
                            spannableString.setSpan(new csc(str, v5cVar), v5cVar.b, v5cVar.c, 33);
                        }
                        if ((v5cVar.a & 256) != 0) {
                            spannableString.setSpan(new w5c(v5cVar, 0), v5cVar.b, v5cVar.c, 33);
                        }
                    }
                    m4cVar2.setText(spannableString);
                }
            }
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        View m19Var;
        View quaVar;
        z6c z6cVar;
        Context context = viewGroup.getContext();
        switch (i) {
            case 1:
                m19Var = new m19(this, context);
                break;
            case 2:
                quaVar = new qua(context, 0, 0);
                m19Var = quaVar;
                break;
            case 3:
            default:
                m19Var = new wb((byte) 29, context, this);
                m19Var.setTag(-33024);
                break;
            case 4:
                quaVar = new t1(context, (byte) 0);
                m19Var = quaVar;
                break;
            case 5:
                m19Var = new m4c(context);
                break;
            case 6:
                m19Var = new View(context);
                m19Var.setTag(-33024);
                break;
            case 7:
                m19Var = new tr5(context);
                break;
            case 8:
                z6cVar = ((org.telegram.ui.ActionBar.e) this.c).resourceProvider;
                m19Var = new w3c(23, z6cVar, context, false, true);
                break;
        }
        return jz6.h(m19Var, m19Var, -1, -2);
    }
}

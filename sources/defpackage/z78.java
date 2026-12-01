package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class z78 extends pb9 {
    public final Context c;
    public final boolean d;
    public final g88 e;

    public z78(g88 g88Var, Context context, int i) {
        this.e = g88Var;
        this.c = context;
        this.d = i;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        int i = vc9Var.f;
        if (i != 3 && i != 6 && i != 8 && i != 12) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        return this.e.l0;
    }

    @Override
    public final int d(int i) {
        g88 g88Var = this.e;
        if (i != g88Var.S && i != g88Var.h0 && i != g88Var.U && i != g88Var.a0) {
            if (i == g88Var.R) {
                return 1;
            }
            if (i == g88Var.T) {
                return 3;
            }
            if (i == g88Var.V) {
                return 5;
            }
            if (i == g88Var.W) {
                return 6;
            }
            if (i == g88Var.i0) {
                return 10;
            }
            if (i == g88Var.j0) {
                return 11;
            }
            if (i == g88Var.b0) {
                return 7;
            }
            if (i >= g88Var.c0 && i < g88Var.d0) {
                if (g88Var.L == null) {
                    return 8;
                }
                return 12;
            } else if (i >= g88Var.e0 && i < g88Var.f0) {
                return 9;
            } else {
                if (i == g88Var.l0 - 1 || i == g88Var.k0) {
                    return 4;
                }
                return 2;
            }
        }
        return 2;
    }

    @Override
    public final void t(vc9 vc9Var, int i) {
        int i2;
        String M0;
        int i3;
        int i4;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        boolean z;
        int i5;
        boolean z2;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        View view = vc9Var.a;
        g88 g88Var = this.e;
        HashMap hashMap = g88Var.N;
        ArrayList arrayList = g88Var.m0;
        n88 n88Var = g88Var.q0;
        ArrayList arrayList2 = g88Var.M;
        int d = d(i);
        boolean z3 = this.d;
        int i6 = 1;
        r11 = true;
        boolean z4 = true;
        switch (d) {
            case 1:
                xtb.h(zsb.d6, n88Var.getResourceProvider(), view);
                ((j88) view).updateColors();
                return;
            case 2:
                iqb iqbVar = (iqb) view;
                iqbVar.setFixedSize(0);
                if (i == g88Var.S) {
                    if (z3) {
                        if (n88Var.a) {
                            i3 = 2131752400;
                        } else {
                            i3 = 2131743399;
                        }
                        M0 = ue6.M0(i3, null);
                    } else {
                        if (n88Var.a) {
                            i2 = 2131752284;
                        } else {
                            i2 = 2131743381;
                        }
                        M0 = ue6.M0(i2, null);
                    }
                    iqbVar.setText(gl.E2(gl.O2(M0, -1, 0, new x78(this, z3 ? 1 : 0), null), true));
                    return;
                } else if (i == g88Var.a0) {
                    iqbVar.setText("");
                    iqbVar.setFixedSize(12);
                    return;
                } else if (i == g88Var.h0) {
                    iqbVar.setText(ue6.M0(2131743387, null));
                    return;
                } else {
                    return;
                }
            case 3:
                ((f88) view).updateColors();
                return;
            case 4:
            case 5:
            case 9:
            default:
                return;
            case 6:
                spb spbVar = (spb) view;
                spbVar.updateColors();
                xtb.h(zsb.d6, n88Var.getResourceProvider(), spbVar);
                spbVar.updateColors();
                if (i == g88Var.W) {
                    if (n88Var.a) {
                        i4 = 2131752286;
                    } else {
                        i4 = 2131743384;
                    }
                    spbVar.k(ue6.M0(i4, null), false);
                    return;
                }
                return;
            case 7:
                li5 li5Var = (li5) view;
                if (i == g88Var.b0) {
                    li5Var.c(ue6.M0(2131743388, null), false);
                }
                xtb.h(zsb.d6, n88Var.getResourceProvider(), li5Var);
                return;
            case 8:
                t78 t78Var = (t78) view;
                int i7 = i - g88Var.c0;
                if (i7 >= 0 && i7 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i7);
                    t78Var.a(i7, tL_starGiftUnique);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = g88Var.r;
                    if ((tL_emojiStatusCollectible != null && tL_emojiStatusCollectible.collectible_id == tL_starGiftUnique.id) || ((tL_peerColorCollectible = g88Var.s) != null && tL_peerColorCollectible.collectible_id == tL_starGiftUnique.id)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    t78Var.b(z, false);
                    t78Var.d.invalidate();
                    return;
                }
                return;
            case 10:
                g88Var.G = view;
                m88 m88Var = g88Var.F;
                arrayList2.clear();
                hashMap.clear();
                i5 = ((e) n88Var).currentAccount;
                ArrayList arrayList3 = f2b.v(i5, false).I;
                arrayList2.add(ue6.M0(2131749884, null));
                int i8 = 0;
                int i9 = 0;
                while (i8 < arrayList3.size()) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) arrayList3.get(i8);
                    if ((!z3 || (z3 == i6 && starGift.peer_color_available)) && starGift.availability_resale > 0) {
                        if (g88Var.L == starGift) {
                            i9 = arrayList2.size();
                        }
                        hashMap.put(Integer.valueOf(arrayList2.size()), starGift);
                        TextPaint textPaint = new TextPaint(i6);
                        textPaint.setTextSize(gl.M(14.0f));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                        gm gmVar = new gm(starGift.getDocument(), textPaint.getFontMetricsInt());
                        gmVar.size = gl.M(14.0f);
                        spannableStringBuilder.setSpan(gmVar, 0, 1, 33);
                        spannableStringBuilder.append(starGift.title);
                        arrayList2.add(spannableStringBuilder);
                    }
                    i8++;
                    i6 = 1;
                }
                y78 y78Var = new y78(this, (byte) 0);
                ArrayList arrayList4 = m88Var.f;
                if (m88Var.L == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                m88Var.L = 0;
                m88Var.h = y78Var;
                arrayList4.clear();
                arrayList4.addAll(arrayList2);
                m88Var.c.f();
                m88Var.a(i9, z2);
                g88Var.l(m88Var);
                view.post(new v78(g88Var, (byte) 2));
                return;
            case 11:
                ((e88) view).updateColors();
                return;
            case 12:
                g05 g05Var = (g05) view;
                int i10 = i - g88Var.c0;
                if (g88Var.K != null && i10 >= 0 && i10 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i10);
                    g05Var.h(tL_starGiftUnique2, false, false, false, true, false);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = g88Var.r;
                    if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible2 = g88Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique2.id)) {
                        z4 = false;
                    }
                    g05Var.f(z4, false);
                    return;
                }
                return;
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        int i2;
        vsb vsbVar;
        f88 f88Var;
        vsb vsbVar2;
        vsb vsbVar3;
        vsb vsbVar4;
        int i3;
        vsb vsbVar5;
        g88 g88Var = this.e;
        n88 n88Var = g88Var.q0;
        switch (i) {
            case 1:
                Context context = g88Var.getContext();
                i2 = ((e) n88Var).currentAccount;
                vsbVar = ((e) n88Var).resourceProvider;
                j88 j88Var = new j88(this.d ? 1 : 0, i2, vsbVar, context);
                g88Var.f = j88Var;
                xtb.h(zsb.d6, n88Var.getResourceProvider(), j88Var);
                j88Var.a(g88Var.h, false);
                j88Var.setOnColorClick(new y78(this, (byte) 1));
                f88Var = j88Var;
                break;
            case 2:
            default:
                f88Var = new iqb(g88Var.getContext(), n88Var.getResourceProvider());
                break;
            case 3:
                f88 f88Var2 = new f88(g88Var, g88Var.getContext());
                g88Var.E = f88Var2;
                f88Var2.b(false);
                f88Var = f88Var2;
                break;
            case 4:
                View u72Var = new u72(g88Var.getContext(), (byte) 18);
                u72Var.setTag(-33024);
                f88Var = u72Var;
                break;
            case 5:
                View view = new View(g88Var.getContext());
                view.setTag(-33024);
                f88Var = view;
                break;
            case 6:
                View spbVar = new spb(g88Var.getContext(), n88Var.getResourceProvider());
                xtb.h(zsb.d6, n88Var.getResourceProvider(), spbVar);
                f88Var = spbVar;
                break;
            case 7:
                Context context2 = g88Var.getContext();
                vsbVar2 = ((e) n88Var).resourceProvider;
                View li5Var = new li5(context2, vsbVar2);
                xtb.h(zsb.d6, n88Var.getResourceProvider(), li5Var);
                f88Var = li5Var;
                break;
            case 8:
                Context context3 = g88Var.getContext();
                vsbVar3 = ((e) n88Var).resourceProvider;
                View t78Var = new t78(vsbVar3, context3, false);
                t78Var.setTag(-33024);
                f88Var = t78Var;
                break;
            case 9:
                Context context4 = this.c;
                vsbVar4 = ((e) n88Var).resourceProvider;
                rm4 rm4Var = new rm4(context4, vsbVar4);
                rm4Var.setIsSingleCell(true);
                rm4Var.setViewType(35);
                rm4Var.setTag(-33024);
                f88Var = rm4Var;
                break;
            case 10:
                View u72Var2 = new u72(g88Var.getContext(), (byte) 19);
                u72Var2.setTag(-33024);
                f88Var = u72Var2;
                break;
            case 11:
                f88Var = new e88(g88Var, g88Var.getContext());
                break;
            case 12:
                Context context5 = g88Var.getContext();
                i3 = ((e) n88Var).currentAccount;
                vsbVar5 = ((e) n88Var).resourceProvider;
                View g05Var = new g05(i3, vsbVar5, context5);
                g05Var.setTag(-33024);
                f88Var = g05Var;
                break;
        }
        return new vc9(f88Var);
    }

    @Override
    public final void y(vc9 vc9Var) {
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        g88 g88Var = this.e;
        ArrayList arrayList = g88Var.m0;
        int i = vc9Var.f;
        View view = vc9Var.a;
        if (i == 10) {
            g88Var.G = view;
            view.post(new v78(g88Var, (byte) 2));
            return;
        }
        boolean z = true;
        if (i == 8) {
            t78 t78Var = (t78) view;
            int b = vc9Var.b() - g88Var.c0;
            if (b >= 0 && b < arrayList.size()) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(b);
                t78Var.a(b, tL_starGiftUnique);
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = g88Var.r;
                if ((tL_emojiStatusCollectible == null || tL_emojiStatusCollectible.collectible_id != tL_starGiftUnique.id) && ((tL_peerColorCollectible2 = g88Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique.id)) {
                    z = false;
                }
                t78Var.b(z, false);
            }
        } else if (i == 12) {
            g05 g05Var = (g05) view;
            int b2 = vc9Var.b() - g88Var.c0;
            if (g88Var.K != null && b2 >= 0 && b2 < arrayList.size()) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(b2);
                g05Var.h(tL_starGiftUnique2, false, false, false, true, false);
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = g88Var.r;
                if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible = g88Var.s) == null || tL_peerColorCollectible.collectible_id != tL_starGiftUnique2.id)) {
                    z = false;
                }
                g05Var.f(z, false);
            }
        }
    }
}

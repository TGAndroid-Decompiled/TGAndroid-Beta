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
public final class z68 extends qa9 {
    public final Context c;
    public final boolean d;
    public final g78 e;

    public z68(g78 g78Var, Context context, int i) {
        this.e = g78Var;
        this.c = context;
        this.d = i;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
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
        g78 g78Var = this.e;
        if (i != g78Var.S && i != g78Var.h0 && i != g78Var.U && i != g78Var.a0) {
            if (i == g78Var.R) {
                return 1;
            }
            if (i == g78Var.T) {
                return 3;
            }
            if (i == g78Var.V) {
                return 5;
            }
            if (i == g78Var.W) {
                return 6;
            }
            if (i == g78Var.i0) {
                return 10;
            }
            if (i == g78Var.j0) {
                return 11;
            }
            if (i == g78Var.b0) {
                return 7;
            }
            if (i >= g78Var.c0 && i < g78Var.d0) {
                if (g78Var.L == null) {
                    return 8;
                }
                return 12;
            } else if (i >= g78Var.e0 && i < g78Var.f0) {
                return 9;
            } else {
                if (i == g78Var.l0 - 1 || i == g78Var.k0) {
                    return 4;
                }
                return 2;
            }
        }
        return 2;
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        int i2;
        String M0;
        int i3;
        int i4;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        boolean z;
        int i5;
        boolean z2;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        View view = ub9Var.a;
        g78 g78Var = this.e;
        HashMap hashMap = g78Var.N;
        ArrayList arrayList = g78Var.m0;
        n78 n78Var = g78Var.q0;
        ArrayList arrayList2 = g78Var.M;
        int d = d(i);
        boolean z3 = this.d;
        int i6 = 1;
        r11 = true;
        boolean z4 = true;
        switch (d) {
            case 1:
                vsb.h(xrb.d6, n78Var.getResourceProvider(), view);
                ((j78) view).updateColors();
                return;
            case 2:
                fpb fpbVar = (fpb) view;
                fpbVar.setFixedSize(0);
                if (i == g78Var.S) {
                    if (z3) {
                        if (n78Var.a) {
                            i3 = 2131752400;
                        } else {
                            i3 = 2131743399;
                        }
                        M0 = xd6.M0(i3, null);
                    } else {
                        if (n78Var.a) {
                            i2 = 2131752284;
                        } else {
                            i2 = 2131743381;
                        }
                        M0 = xd6.M0(i2, null);
                    }
                    fpbVar.setText(hl.E2(hl.O2(M0, -1, 0, new x68(this, z3 ? 1 : 0), null), true));
                    return;
                } else if (i == g78Var.a0) {
                    fpbVar.setText("");
                    fpbVar.setFixedSize(12);
                    return;
                } else if (i == g78Var.h0) {
                    fpbVar.setText(xd6.M0(2131743387, null));
                    return;
                } else {
                    return;
                }
            case 3:
                ((f78) view).updateColors();
                return;
            case 4:
            case 5:
            case 9:
            default:
                return;
            case 6:
                pob pobVar = (pob) view;
                pobVar.updateColors();
                vsb.h(xrb.d6, n78Var.getResourceProvider(), pobVar);
                pobVar.updateColors();
                if (i == g78Var.W) {
                    if (n78Var.a) {
                        i4 = 2131752286;
                    } else {
                        i4 = 2131743384;
                    }
                    pobVar.k(xd6.M0(i4, null), false);
                    return;
                }
                return;
            case 7:
                oh5 oh5Var = (oh5) view;
                if (i == g78Var.b0) {
                    oh5Var.c(xd6.M0(2131743388, null), false);
                }
                vsb.h(xrb.d6, n78Var.getResourceProvider(), oh5Var);
                return;
            case 8:
                t68 t68Var = (t68) view;
                int i7 = i - g78Var.c0;
                if (i7 >= 0 && i7 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i7);
                    t68Var.a(i7, tL_starGiftUnique);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = g78Var.r;
                    if ((tL_emojiStatusCollectible != null && tL_emojiStatusCollectible.collectible_id == tL_starGiftUnique.id) || ((tL_peerColorCollectible = g78Var.s) != null && tL_peerColorCollectible.collectible_id == tL_starGiftUnique.id)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    t68Var.b(z, false);
                    t68Var.d.invalidate();
                    return;
                }
                return;
            case 10:
                g78Var.G = view;
                m78 m78Var = g78Var.F;
                arrayList2.clear();
                hashMap.clear();
                i5 = ((e) n78Var).currentAccount;
                ArrayList arrayList3 = e1b.v(i5, false).I;
                arrayList2.add(xd6.M0(2131749884, null));
                int i8 = 0;
                int i9 = 0;
                while (i8 < arrayList3.size()) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) arrayList3.get(i8);
                    if ((!z3 || (z3 == i6 && starGift.peer_color_available)) && starGift.availability_resale > 0) {
                        if (g78Var.L == starGift) {
                            i9 = arrayList2.size();
                        }
                        hashMap.put(Integer.valueOf(arrayList2.size()), starGift);
                        TextPaint textPaint = new TextPaint(i6);
                        textPaint.setTextSize(hl.M(14.0f));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                        hm hmVar = new hm(starGift.getDocument(), textPaint.getFontMetricsInt());
                        hmVar.size = hl.M(14.0f);
                        spannableStringBuilder.setSpan(hmVar, 0, 1, 33);
                        spannableStringBuilder.append(starGift.title);
                        arrayList2.add(spannableStringBuilder);
                    }
                    i8++;
                    i6 = 1;
                }
                y68 y68Var = new y68(this, (byte) 0);
                ArrayList arrayList4 = m78Var.f;
                if (m78Var.L == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                m78Var.L = 0;
                m78Var.h = y68Var;
                arrayList4.clear();
                arrayList4.addAll(arrayList2);
                m78Var.c.f();
                m78Var.a(i9, z2);
                g78Var.l(m78Var);
                view.post(new v68(g78Var, (byte) 2));
                return;
            case 11:
                ((e78) view).updateColors();
                return;
            case 12:
                kz4 kz4Var = (kz4) view;
                int i10 = i - g78Var.c0;
                if (g78Var.K != null && i10 >= 0 && i10 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i10);
                    kz4Var.h(tL_starGiftUnique2, false, false, false, true, false);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = g78Var.r;
                    if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible2 = g78Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique2.id)) {
                        z4 = false;
                    }
                    kz4Var.f(z4, false);
                    return;
                }
                return;
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        int i2;
        trb trbVar;
        f78 f78Var;
        trb trbVar2;
        trb trbVar3;
        trb trbVar4;
        int i3;
        trb trbVar5;
        g78 g78Var = this.e;
        n78 n78Var = g78Var.q0;
        switch (i) {
            case 1:
                Context context = g78Var.getContext();
                i2 = ((e) n78Var).currentAccount;
                trbVar = ((e) n78Var).resourceProvider;
                j78 j78Var = new j78(this.d ? 1 : 0, i2, trbVar, context);
                g78Var.f = j78Var;
                vsb.h(xrb.d6, n78Var.getResourceProvider(), j78Var);
                j78Var.a(g78Var.h, false);
                j78Var.setOnColorClick(new y68(this, (byte) 1));
                f78Var = j78Var;
                break;
            case 2:
            default:
                f78Var = new fpb(g78Var.getContext(), n78Var.getResourceProvider());
                break;
            case 3:
                f78 f78Var2 = new f78(g78Var, g78Var.getContext());
                g78Var.E = f78Var2;
                f78Var2.b(false);
                f78Var = f78Var2;
                break;
            case 4:
                View a72Var = new a72(g78Var.getContext(), (byte) 18);
                a72Var.setTag(-33024);
                f78Var = a72Var;
                break;
            case 5:
                View view = new View(g78Var.getContext());
                view.setTag(-33024);
                f78Var = view;
                break;
            case 6:
                View pobVar = new pob(g78Var.getContext(), n78Var.getResourceProvider());
                vsb.h(xrb.d6, n78Var.getResourceProvider(), pobVar);
                f78Var = pobVar;
                break;
            case 7:
                Context context2 = g78Var.getContext();
                trbVar2 = ((e) n78Var).resourceProvider;
                View oh5Var = new oh5(context2, trbVar2);
                vsb.h(xrb.d6, n78Var.getResourceProvider(), oh5Var);
                f78Var = oh5Var;
                break;
            case 8:
                Context context3 = g78Var.getContext();
                trbVar3 = ((e) n78Var).resourceProvider;
                View t68Var = new t68(trbVar3, context3, false);
                t68Var.setTag(-33024);
                f78Var = t68Var;
                break;
            case 9:
                Context context4 = this.c;
                trbVar4 = ((e) n78Var).resourceProvider;
                ul4 ul4Var = new ul4(context4, trbVar4);
                ul4Var.setIsSingleCell(true);
                ul4Var.setViewType(35);
                ul4Var.setTag(-33024);
                f78Var = ul4Var;
                break;
            case 10:
                View a72Var2 = new a72(g78Var.getContext(), (byte) 19);
                a72Var2.setTag(-33024);
                f78Var = a72Var2;
                break;
            case 11:
                f78Var = new e78(g78Var, g78Var.getContext());
                break;
            case 12:
                Context context5 = g78Var.getContext();
                i3 = ((e) n78Var).currentAccount;
                trbVar5 = ((e) n78Var).resourceProvider;
                View kz4Var = new kz4(i3, trbVar5, context5);
                kz4Var.setTag(-33024);
                f78Var = kz4Var;
                break;
        }
        return new ub9(f78Var);
    }

    @Override
    public final void y(ub9 ub9Var) {
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        g78 g78Var = this.e;
        ArrayList arrayList = g78Var.m0;
        int i = ub9Var.f;
        View view = ub9Var.a;
        if (i == 10) {
            g78Var.G = view;
            view.post(new v68(g78Var, (byte) 2));
            return;
        }
        boolean z = true;
        if (i == 8) {
            t68 t68Var = (t68) view;
            int b = ub9Var.b() - g78Var.c0;
            if (b >= 0 && b < arrayList.size()) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(b);
                t68Var.a(b, tL_starGiftUnique);
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = g78Var.r;
                if ((tL_emojiStatusCollectible == null || tL_emojiStatusCollectible.collectible_id != tL_starGiftUnique.id) && ((tL_peerColorCollectible2 = g78Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique.id)) {
                    z = false;
                }
                t68Var.b(z, false);
            }
        } else if (i == 12) {
            kz4 kz4Var = (kz4) view;
            int b2 = ub9Var.b() - g78Var.c0;
            if (g78Var.K != null && b2 >= 0 && b2 < arrayList.size()) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(b2);
                kz4Var.h(tL_starGiftUnique2, false, false, false, true, false);
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = g78Var.r;
                if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible = g78Var.s) == null || tL_peerColorCollectible.collectible_id != tL_starGiftUnique2.id)) {
                    z = false;
                }
                kz4Var.f(z, false);
            }
        }
    }
}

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
public final class yd8 extends bh9 {
    public final Context c;
    public final boolean d;
    public final fe8 e;

    public yd8(fe8 fe8Var, Context context, int i) {
        this.e = fe8Var;
        this.c = context;
        this.d = i;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
        if (i != 3 && i != 6 && i != 8 && i != 12) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        return this.e.o0;
    }

    @Override
    public final int d(int i) {
        fe8 fe8Var = this.e;
        if (i != fe8Var.V && i != fe8Var.k0 && i != fe8Var.a0 && i != fe8Var.d0) {
            if (i == fe8Var.U) {
                return 1;
            }
            if (i == fe8Var.W) {
                return 3;
            }
            if (i == fe8Var.b0) {
                return 5;
            }
            if (i == fe8Var.c0) {
                return 6;
            }
            if (i == fe8Var.l0) {
                return 10;
            }
            if (i == fe8Var.m0) {
                return 11;
            }
            if (i == fe8Var.e0) {
                return 7;
            }
            if (i >= fe8Var.f0 && i < fe8Var.g0) {
                if (fe8Var.O == null) {
                    return 8;
                }
                return 12;
            } else if (i >= fe8Var.h0 && i < fe8Var.i0) {
                return 9;
            } else {
                if (i == fe8Var.o0 - 1 || i == fe8Var.n0) {
                    return 4;
                }
                return 2;
            }
        }
        return 2;
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        int i2;
        String M0;
        int i3;
        int i4;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        boolean z;
        int i5;
        boolean z2;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        View view = ci9Var.a;
        fe8 fe8Var = this.e;
        HashMap hashMap = fe8Var.Q;
        ArrayList arrayList = fe8Var.p0;
        ne8 ne8Var = fe8Var.t0;
        ArrayList arrayList2 = fe8Var.P;
        int d = d(i);
        boolean z3 = this.d;
        int i6 = 1;
        r11 = true;
        boolean z4 = true;
        switch (d) {
            case 1:
                ane.h(yle.X5, ne8Var.getResourceProvider(), view);
                ((ie8) view).updateColors();
                return;
            case 2:
                fje fjeVar = (fje) view;
                fjeVar.setFixedSize(0);
                if (i == fe8Var.V) {
                    if (z3) {
                        if (ne8Var.a) {
                            i3 = 2131752367;
                        } else {
                            i3 = 2131743167;
                        }
                        M0 = fj6.M0(i3, null);
                    } else {
                        if (ne8Var.a) {
                            i2 = 2131752251;
                        } else {
                            i2 = 2131743149;
                        }
                        M0 = fj6.M0(i2, null);
                    }
                    fjeVar.setText(nm.I2(nm.S2(M0, -1, 0, new f18(this, z3 ? 1 : 0), null), true));
                    return;
                } else if (i == fe8Var.d0) {
                    fjeVar.setText("");
                    fjeVar.setFixedSize(12);
                    return;
                } else if (i == fe8Var.k0) {
                    fjeVar.setText(fj6.M0(2131743155, null));
                    return;
                } else {
                    return;
                }
            case 3:
                ((ee8) view).updateColors();
                return;
            case 4:
            case 5:
            case 9:
            default:
                return;
            case 6:
                pie pieVar = (pie) view;
                pieVar.updateColors();
                ane.h(yle.X5, ne8Var.getResourceProvider(), pieVar);
                pieVar.updateColors();
                if (i == fe8Var.c0) {
                    if (ne8Var.a) {
                        i4 = 2131752253;
                    } else {
                        i4 = 2131743152;
                    }
                    pieVar.k(fj6.M0(i4, null), false);
                    return;
                }
                return;
            case 7:
                bm5 bm5Var = (bm5) view;
                if (i == fe8Var.e0) {
                    bm5Var.c(fj6.M0(2131743156, null), false);
                }
                ane.h(yle.X5, ne8Var.getResourceProvider(), bm5Var);
                return;
            case 8:
                td8 td8Var = (td8) view;
                int i7 = i - fe8Var.f0;
                if (i7 >= 0 && i7 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i7);
                    td8Var.a(i7, tL_starGiftUnique);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = fe8Var.r;
                    if ((tL_emojiStatusCollectible != null && tL_emojiStatusCollectible.collectible_id == tL_starGiftUnique.id) || ((tL_peerColorCollectible = fe8Var.s) != null && tL_peerColorCollectible.collectible_id == tL_starGiftUnique.id)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    td8Var.b(z, false);
                    td8Var.d.invalidate();
                    return;
                }
                return;
            case 10:
                fe8Var.J = view;
                me8 me8Var = fe8Var.I;
                arrayList2.clear();
                hashMap.clear();
                i5 = ((e) ne8Var).currentAccount;
                ArrayList arrayList3 = h7b.v(i5, false).I;
                arrayList2.add(fj6.M0(2131749812, null));
                int i8 = 0;
                int i9 = 0;
                while (i8 < arrayList3.size()) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) arrayList3.get(i8);
                    if ((!z3 || (z3 == i6 && starGift.peer_color_available)) && starGift.availability_resale > 0) {
                        if (fe8Var.O == starGift) {
                            i9 = arrayList2.size();
                        }
                        hashMap.put(Integer.valueOf(arrayList2.size()), starGift);
                        TextPaint textPaint = new TextPaint(i6);
                        textPaint.setTextSize(nm.M(14.0f));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                        nn nnVar = new nn(starGift.getDocument(), textPaint.getFontMetricsInt());
                        nnVar.size = nm.M(14.0f);
                        spannableStringBuilder.setSpan(nnVar, 0, 1, 33);
                        spannableStringBuilder.append(starGift.title);
                        arrayList2.add(spannableStringBuilder);
                    }
                    i8++;
                    i6 = 1;
                }
                xd8 xd8Var = new xd8(this, (byte) 0);
                ArrayList arrayList4 = me8Var.f;
                if (me8Var.O == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                me8Var.O = 0;
                me8Var.h = xd8Var;
                arrayList4.clear();
                arrayList4.addAll(arrayList2);
                me8Var.c.f();
                me8Var.a(i9, z2);
                fe8Var.l(me8Var);
                view.post(new vd8(fe8Var, (byte) 2));
                return;
            case 11:
                ((de8) view).updateColors();
                return;
            case 12:
                q45 q45Var = (q45) view;
                int i10 = i - fe8Var.f0;
                if (fe8Var.N != null && i10 >= 0 && i10 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i10);
                    q45Var.h(tL_starGiftUnique2, false, false, false, true, false);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = fe8Var.r;
                    if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible2 = fe8Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique2.id)) {
                        z4 = false;
                    }
                    q45Var.f(z4, false);
                    return;
                }
                return;
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        int i2;
        ule uleVar;
        ee8 ee8Var;
        ule uleVar2;
        ule uleVar3;
        ule uleVar4;
        int i3;
        ule uleVar5;
        fe8 fe8Var = this.e;
        ne8 ne8Var = fe8Var.t0;
        switch (i) {
            case 1:
                Context context = fe8Var.getContext();
                i2 = ((e) ne8Var).currentAccount;
                uleVar = ((e) ne8Var).resourceProvider;
                ie8 ie8Var = new ie8(this.d ? 1 : 0, i2, uleVar, context);
                fe8Var.f = ie8Var;
                ane.h(yle.X5, ne8Var.getResourceProvider(), ie8Var);
                ie8Var.a(fe8Var.h, false);
                ie8Var.setOnColorClick(new xd8(this, (byte) 1));
                ee8Var = ie8Var;
                break;
            case 2:
            default:
                ee8Var = new fje(fe8Var.getContext(), ne8Var.getResourceProvider());
                break;
            case 3:
                ee8 ee8Var2 = new ee8(fe8Var, fe8Var.getContext());
                fe8Var.H = ee8Var2;
                ee8Var2.b(false);
                ee8Var = ee8Var2;
                break;
            case 4:
                View h82Var = new h82(fe8Var.getContext(), (byte) 19);
                h82Var.setTag(-33024);
                ee8Var = h82Var;
                break;
            case 5:
                View view = new View(fe8Var.getContext());
                view.setTag(-33024);
                ee8Var = view;
                break;
            case 6:
                View pieVar = new pie(fe8Var.getContext(), ne8Var.getResourceProvider());
                ane.h(yle.X5, ne8Var.getResourceProvider(), pieVar);
                ee8Var = pieVar;
                break;
            case 7:
                Context context2 = fe8Var.getContext();
                uleVar2 = ((e) ne8Var).resourceProvider;
                View bm5Var = new bm5(context2, uleVar2);
                ane.h(yle.X5, ne8Var.getResourceProvider(), bm5Var);
                ee8Var = bm5Var;
                break;
            case 8:
                Context context3 = fe8Var.getContext();
                uleVar3 = ((e) ne8Var).resourceProvider;
                View td8Var = new td8(uleVar3, context3, false);
                td8Var.setTag(-33024);
                ee8Var = td8Var;
                break;
            case 9:
                Context context4 = this.c;
                uleVar4 = ((e) ne8Var).resourceProvider;
                lp4 lp4Var = new lp4(context4, uleVar4);
                lp4Var.setIsSingleCell(true);
                lp4Var.setViewType(35);
                lp4Var.setTag(-33024);
                ee8Var = lp4Var;
                break;
            case 10:
                View h82Var2 = new h82(fe8Var.getContext(), (byte) 20);
                h82Var2.setTag(-33024);
                ee8Var = h82Var2;
                break;
            case 11:
                ee8Var = new de8(fe8Var, fe8Var.getContext());
                break;
            case 12:
                Context context5 = fe8Var.getContext();
                i3 = ((e) ne8Var).currentAccount;
                uleVar5 = ((e) ne8Var).resourceProvider;
                View q45Var = new q45(i3, uleVar5, context5);
                q45Var.setTag(-33024);
                ee8Var = q45Var;
                break;
        }
        return new ci9(ee8Var);
    }

    @Override
    public final void y(ci9 ci9Var) {
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        fe8 fe8Var = this.e;
        ArrayList arrayList = fe8Var.p0;
        int i = ci9Var.f;
        View view = ci9Var.a;
        if (i == 10) {
            fe8Var.J = view;
            view.post(new vd8(fe8Var, (byte) 2));
            return;
        }
        boolean z = true;
        if (i == 8) {
            td8 td8Var = (td8) view;
            int b = ci9Var.b() - fe8Var.f0;
            if (b >= 0 && b < arrayList.size()) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(b);
                td8Var.a(b, tL_starGiftUnique);
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = fe8Var.r;
                if ((tL_emojiStatusCollectible == null || tL_emojiStatusCollectible.collectible_id != tL_starGiftUnique.id) && ((tL_peerColorCollectible2 = fe8Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique.id)) {
                    z = false;
                }
                td8Var.b(z, false);
            }
        } else if (i == 12) {
            q45 q45Var = (q45) view;
            int b2 = ci9Var.b() - fe8Var.f0;
            if (fe8Var.N != null && b2 >= 0 && b2 < arrayList.size()) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(b2);
                q45Var.h(tL_starGiftUnique2, false, false, false, true, false);
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = fe8Var.r;
                if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible = fe8Var.s) == null || tL_peerColorCollectible.collectible_id != tL_starGiftUnique2.id)) {
                    z = false;
                }
                q45Var.f(z, false);
            }
        }
    }
}

package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.util.Pair;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tlgen.TLMethod_chatlists_hideChatlistUpdates;
import org.telegram.tlgen.TLMethod_chatlists_joinChatlistInvite;
import org.telegram.tlgen.TLMethod_chatlists_joinChatlistUpdates;
import org.telegram.tlgen.TLMethod_chatlists_leaveChatlist;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.FiltersSetupActivity;
public final class xk3 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public xk3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        rn3 rn3Var;
        TLMethod_chatlists_joinChatlistInvite tLMethod_chatlists_joinChatlistInvite;
        fw4 fw4Var;
        np3 np3Var;
        boolean z;
        byte b = this.a;
        UndoView undoView = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((bl3) obj).Z0(true);
                return;
            case 1:
                final rl3 rl3Var = (rl3) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rl3Var.getContext());
                String M0 = xo6.M0(2131752021, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = xo6.M0(2131752019, null);
                alertDialog$Builder.g(xo6.M0(2131752532, null), new we() {
                    @Override
                    public final void y(ef efVar2, int i) {
                        byte b2 = r2;
                        rl3 rl3Var2 = rl3Var;
                        switch (b2) {
                            case 0:
                                rl3Var2.dismiss();
                                return;
                            default:
                                rl3Var2.dismiss();
                                ab7 ab7Var = rl3Var2.T1;
                                ((da1) ab7Var.c).m0(rl3Var2.S1, rl3Var2.V1, rl3Var2.a2);
                                return;
                        }
                    }
                });
                alertDialog$Builder.j(xo6.M0(2131752024, null), new we() {
                    @Override
                    public final void y(ef efVar2, int i) {
                        byte b2 = r2;
                        rl3 rl3Var2 = rl3Var;
                        switch (b2) {
                            case 0:
                                rl3Var2.dismiss();
                                return;
                            default:
                                rl3Var2.dismiss();
                                ab7 ab7Var = rl3Var2.T1;
                                ((da1) ab7Var.c).m0(rl3Var2.S1, rl3Var2.V1, rl3Var2.a2);
                                return;
                        }
                    }
                });
                efVar.show();
                efVar.i();
                return;
            case 2:
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ((ActionBarPopupWindow$ActionBarPopupWindowLayout[]) obj)[0];
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                    return;
                }
                return;
            case 3:
                rq3 rq3Var = (rq3) obj;
                pq7.v1(rq3Var.J).s.clear();
                pq7.f1().edit().remove("installReferer").commit();
                rq3Var.f();
                return;
            case 4:
                yj9 yj9Var = ((er3) obj).f;
                if (!yj9Var.b()) {
                    yj9Var.setProgress(0.0f);
                    yj9Var.d();
                    return;
                }
                return;
            case 5:
                ((kg3) obj).run();
                return;
            case 6:
                ((cx3) obj).a();
                return;
            case 7:
                ((o54) obj).D0();
                return;
            case 8:
                Runnable runnable = ((a64) obj).U;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 9:
                a84 a84Var = (a84) obj;
                p94 p94Var = a84Var.J;
                ArrayList arrayList = p94Var.r1;
                if (arrayList != null && !arrayList.isEmpty() && ((TLRPC.StickerSetCovered) arrayList.get(0)).set != null) {
                    pq7.v1(p94Var.g1).e4.edit().putLong("emoji_featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                    a84 a84Var2 = p94Var.V;
                    if (a84Var2 != null) {
                        a84Var2.q(1, 3);
                    }
                    v74 v74Var = p94Var.M;
                    if (v74Var != null) {
                        v74Var.p(p94Var.getEmojipacks());
                    }
                    a84Var.H();
                    return;
                }
                return;
            case 10:
                wg4 wg4Var = (wg4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = wg4Var.getStickerSet();
                p94 p94Var2 = ((k94) obj).U;
                LongSparseArray longSparseArray = p94Var2.C1;
                LongSparseArray longSparseArray2 = p94Var2.D1;
                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                    if (wg4Var.r) {
                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                        p94Var2.x1.i(wg4Var.getStickerSet());
                        return;
                    }
                    wg4Var.b(true, true);
                    longSparseArray.put(stickerSet.set.id, stickerSet);
                    p94Var2.x1.q(wg4Var.getStickerSet());
                    return;
                }
                return;
            case 11:
                ((iq5) obj).dismiss();
                return;
            case 12:
                ((vd0) obj).z0();
                return;
            case 13:
                ((un4) obj).U0();
                return;
            case 14:
                ((un4) ((me) obj).b).dismiss();
                return;
            case 15:
                yj9 yj9Var2 = (yj9) ((me) obj).b;
                if (!yj9Var2.b()) {
                    yj9Var2.setProgress(0.0f);
                    yj9Var2.d();
                    return;
                }
                return;
            case 16:
                ((ao4) obj).c();
                return;
            case 17:
                bp4 bp4Var = (bp4) ((ir0) obj).e;
                if (bp4Var.E0 && (rn3Var = bp4Var.H0) != null) {
                    rn3Var.run();
                    return;
                }
                return;
            case 18:
                cq4 cq4Var = (cq4) obj;
                do6 do6Var = cq4Var.s;
                if ((!cq4Var.r || do6Var.c()) && cq4Var.y != null) {
                    cq4Var.r = true;
                    do6Var.b = -1L;
                    do6Var.c = -1L;
                    cq4Var.n.invalidate();
                    un4.W0(cq4Var.L, cq4Var.y, new dp4(cq4Var, (byte) 3));
                    return;
                }
                return;
            case 19:
                yj9 yj9Var3 = ((dq4) obj).a;
                if (!yj9Var3.b()) {
                    yj9Var3.setProgress(0.0f);
                    yj9Var3.d();
                    return;
                }
                return;
            case 20:
                final gq4 gq4Var = (gq4) obj;
                cq4 cq4Var2 = (cq4) view.getParent();
                final vp7 currentFilter = cq4Var2.getCurrentFilter();
                FiltersSetupActivity filtersSetupActivity = gq4Var.e;
                g76 K = g76.K(filtersSetupActivity, cq4Var2);
                K.b(2131232131, xo6.M0(2131750702, null), new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b2 = r3;
                        vp7 vp7Var = currentFilter;
                        gq4 gq4Var2 = gq4Var;
                        switch (b2) {
                            case 0:
                                boolean z2 = vp7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = gq4Var2.e;
                                if (z2) {
                                    Context context = gq4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new rh6(3, i, null, context, filtersSetupActivity2));
                                    return;
                                }
                                filtersSetupActivity2.presentFragment(new go4(vp7Var, null));
                                return;
                            default:
                                boolean c = vp7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = gq4Var2.e;
                                if (c) {
                                    nw4.X0(filtersSetupActivity3, vp7Var.a, new lq3(gq4Var2, (byte) 8));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                String M02 = xo6.M0(2131750713, null);
                                ef efVar2 = alertDialog$Builder2.a;
                                efVar2.V = M02;
                                efVar2.X = xo6.M0(2131750712, null);
                                alertDialog$Builder2.g(xo6.M0(2131752532, null), null);
                                alertDialog$Builder2.j(xo6.M0(2131751521, null), new x44(gq4Var2, vp7Var, (byte) 4));
                                filtersSetupActivity3.showDialog(efVar2);
                                TextView textView = (TextView) efVar2.d(-1);
                                if (textView != null) {
                                    n9c.X(textView, l8c.k7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
                K.b(2131232123, xo6.M0(2131750710, null), new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b2 = r3;
                        vp7 vp7Var = currentFilter;
                        gq4 gq4Var2 = gq4Var;
                        switch (b2) {
                            case 0:
                                boolean z2 = vp7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = gq4Var2.e;
                                if (z2) {
                                    Context context = gq4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new rh6(3, i, null, context, filtersSetupActivity2));
                                    return;
                                }
                                filtersSetupActivity2.presentFragment(new go4(vp7Var, null));
                                return;
                            default:
                                boolean c = vp7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = gq4Var2.e;
                                if (c) {
                                    nw4.X0(filtersSetupActivity3, vp7Var.a, new lq3(gq4Var2, (byte) 8));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                String M02 = xo6.M0(2131750713, null);
                                ef efVar2 = alertDialog$Builder2.a;
                                efVar2.V = M02;
                                efVar2.X = xo6.M0(2131750712, null);
                                alertDialog$Builder2.g(xo6.M0(2131752532, null), null);
                                alertDialog$Builder2.j(xo6.M0(2131751521, null), new x44(gq4Var2, vp7Var, (byte) 4));
                                filtersSetupActivity3.showDialog(efVar2);
                                TextView textView = (TextView) efVar2.d(-1);
                                if (textView != null) {
                                    n9c.X(textView, l8c.k7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, true);
                if (xo6.a0) {
                    K.i = (byte) 3;
                }
                K.Z(filtersSetupActivity.a.c1(cq4Var2, false));
                K.c0();
                return;
            case 21:
                nw4 nw4Var = (nw4) obj;
                TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = nw4Var.U1;
                TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = nw4Var.T1;
                ArrayList arrayList2 = nw4Var.c2;
                boolean z2 = nw4Var.V1;
                ArrayList arrayList3 = nw4Var.a2;
                int i = nw4Var.S1;
                e eVar = nw4Var.q1;
                jw4 jw4Var = nw4Var.f2;
                if (jw4Var == null || !jw4Var.r) {
                    if (arrayList3 == null) {
                        nw4Var.dismiss();
                        return;
                    } else if (arrayList3.isEmpty() && !z2) {
                        nw4Var.dismiss();
                        return;
                    } else if (arrayList2.isEmpty() && (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite)) {
                        jw4 jw4Var2 = nw4Var.f2;
                        int i2 = -nw4Var.w2;
                        nw4Var.w2 = i2;
                        cn.E3(i2, jw4Var2, null);
                        tz0.APP_ERROR.a();
                        return;
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                            long n = km3.n((TLRPC.Peer) arrayList3.get(i3));
                            if (arrayList2.contains(Long.valueOf(n))) {
                                arrayList4.add(eVar.getMessagesController().m1(n));
                            }
                        }
                        if (z2) {
                            TLMethod_chatlists_leaveChatlist tLMethod_chatlists_leaveChatlist = new TLMethod_chatlists_leaveChatlist();
                            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                            tLMethod_chatlists_leaveChatlist.chatlist = tL_inputChatlistDialogFilter;
                            tL_inputChatlistDialogFilter.filter_id = i;
                            tLMethod_chatlists_leaveChatlist.peers.addAll(arrayList4);
                            tLMethod_chatlists_joinChatlistInvite = tLMethod_chatlists_leaveChatlist;
                        } else if (tL_chatlists_chatlistUpdates != null) {
                            if (arrayList4.isEmpty()) {
                                TLMethod_chatlists_hideChatlistUpdates tLMethod_chatlists_hideChatlistUpdates = new TLMethod_chatlists_hideChatlistUpdates();
                                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter2 = new TL_chatlists.TL_inputChatlistDialogFilter();
                                tLMethod_chatlists_hideChatlistUpdates.chatlist = tL_inputChatlistDialogFilter2;
                                tL_inputChatlistDialogFilter2.filter_id = i;
                                eVar.getConnectionsManager().sendRequest(tLMethod_chatlists_hideChatlistUpdates, null);
                                eVar.getMessagesController().l2(i);
                                nw4Var.dismiss();
                                return;
                            }
                            TLMethod_chatlists_joinChatlistUpdates tLMethod_chatlists_joinChatlistUpdates = new TLMethod_chatlists_joinChatlistUpdates();
                            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter3 = new TL_chatlists.TL_inputChatlistDialogFilter();
                            tLMethod_chatlists_joinChatlistUpdates.chatlist = tL_inputChatlistDialogFilter3;
                            tL_inputChatlistDialogFilter3.filter_id = i;
                            tLMethod_chatlists_joinChatlistUpdates.peers.addAll(arrayList4);
                            tLMethod_chatlists_joinChatlistInvite = tLMethod_chatlists_joinChatlistUpdates;
                        } else if ((chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) && arrayList4.isEmpty()) {
                            nw4Var.dismiss();
                            return;
                        } else {
                            TLMethod_chatlists_joinChatlistInvite tLMethod_chatlists_joinChatlistInvite2 = new TLMethod_chatlists_joinChatlistInvite();
                            tLMethod_chatlists_joinChatlistInvite2.slug = nw4Var.R1;
                            tLMethod_chatlists_joinChatlistInvite2.peers.addAll(arrayList4);
                            tLMethod_chatlists_joinChatlistInvite = tLMethod_chatlists_joinChatlistInvite2;
                        }
                        hx5 parentLayout = eVar.getParentLayout();
                        if (z2) {
                            if (parentLayout != null) {
                                e lastFragment = parentLayout.getLastFragment();
                                if (lastFragment instanceof yx1) {
                                    yx1 yx1Var = (yx1) lastFragment;
                                    yx1Var.o6();
                                    undoView = yx1Var.R3;
                                } else if (lastFragment instanceof gq3) {
                                    undoView = ((gq3) lastFragment).D3();
                                } else if (lastFragment instanceof FiltersSetupActivity) {
                                    undoView = ((FiltersSetupActivity) lastFragment).k0();
                                } else if (lastFragment instanceof go4) {
                                    List fragmentStack = parentLayout.getFragmentStack();
                                    if (fragmentStack.size() >= 2 && (ds1.n(2, fragmentStack) instanceof FiltersSetupActivity)) {
                                        lastFragment.finishFragment();
                                        undoView = ((FiltersSetupActivity) ds1.n(2, fragmentStack)).k0();
                                    }
                                }
                                UndoView undoView2 = undoView;
                                if (undoView2 == null) {
                                    nw4Var.f2.a(true);
                                    nw4Var.t2 = eVar.getConnectionsManager().sendRequest(tLMethod_chatlists_joinChatlistInvite, new eq0(nw4Var, lastFragment, arrayList4, (byte) 26));
                                    return;
                                }
                                ArrayList arrayList5 = new ArrayList();
                                for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                                    arrayList5.add(Long.valueOf(km3.m((TLRPC.InputPeer) arrayList4.get(i4))));
                                }
                                pq7 messagesController = eVar.getMessagesController();
                                ArrayList arrayList6 = messagesController.N0;
                                messagesController.M0 = new ArrayList(messagesController.L0);
                                int i5 = 0;
                                while (i5 < messagesController.M0.size()) {
                                    if (((vp7) messagesController.M0.get(i5)).a == i) {
                                        messagesController.M0.remove(i5);
                                        i5--;
                                    }
                                    i5++;
                                }
                                arrayList6.clear();
                                arrayList6.addAll(arrayList5);
                                boolean isEmpty = arrayList6.isEmpty();
                                boolean z3 = !isEmpty;
                                messagesController.getNotificationCenter().k(186, new Object[0]);
                                if (!isEmpty) {
                                    messagesController.getNotificationCenter().k(3, new Object[0]);
                                }
                                Pair pair = new Pair(new be4(messagesController, i, z3, (byte) 2), new gwc((byte) 28, messagesController, z3));
                                undoView2.k(0L, 88, nw4Var.W1, Integer.valueOf(arrayList4.size()), new qn4(nw4Var, tLMethod_chatlists_joinChatlistInvite, pair, (byte) 5), (Runnable) pair.second);
                                nw4Var.u2 = true;
                                nw4Var.dismiss();
                                eVar.getMessagesController().l2(i);
                                return;
                            }
                            return;
                        } else if (parentLayout != null) {
                            ww1 ww1Var = new ww1(nw4Var, arrayList4, (byte) 25);
                            if (tL_chatlists_chatlistUpdates != null) {
                                fw4Var = new fw4(ww1Var, parentLayout);
                            } else {
                                fw4Var = new fw4(parentLayout, ww1Var);
                            }
                            int i6 = 0;
                            while (true) {
                                if (i6 < arrayList4.size()) {
                                    if (!nw4Var.b2.contains(Long.valueOf(km3.m((TLRPC.InputPeer) arrayList4.get(i6))))) {
                                        boolean[] zArr = new boolean[1];
                                        eVar.getMessagesController().q0(1, zArr);
                                        if (zArr[0]) {
                                            eVar.getNotificationCenter().k(3, new Object[0]);
                                        }
                                    } else {
                                        i6++;
                                    }
                                }
                            }
                            nw4Var.f2.a(true);
                            nw4Var.t2 = eVar.getConnectionsManager().sendRequest(tLMethod_chatlists_joinChatlistInvite, new q34(nw4Var, fw4Var, (byte) 6));
                            return;
                        } else {
                            return;
                        }
                    }
                }
                return;
            case 22:
                oz4 oz4Var = (oz4) obj;
                ArrayList arrayList7 = oz4Var.K;
                if (oz4Var.e()) {
                    nz4 nz4Var = oz4Var.M;
                    if (nz4Var != null && (np3Var = ((kp3) nz4Var).a.G0) != null) {
                        np3Var.R(false);
                    }
                    for (int i7 = 0; i7 < arrayList7.size(); i7++) {
                        if (oz4Var.M != null && ((nq4) arrayList7.get(i7)).h) {
                            ((kp3) oz4Var.M).a((nq4) arrayList7.get(i7));
                        }
                    }
                    oz4Var.d();
                    return;
                }
                Runnable runnable2 = oz4Var.H;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                } else {
                    oz4Var.r.getText().clear();
                    return;
                }
            case 23:
                ((jv) obj).run();
                return;
            case 24:
                ((k82) obj).run();
                return;
            case 25:
                ((k82) obj).run();
                return;
            case 26:
                ((u55) ((t55) obj)).r.dismiss();
                return;
            case 27:
                h65 h65Var = (h65) obj;
                j65 j65Var = h65Var.c;
                int i8 = (j65Var.z1 + 1) % 3;
                j65Var.z1 = i8;
                d65 d65Var = h65Var.b;
                if (d65Var != null) {
                    d65Var.b(i8, true);
                }
                j65Var.A0();
                return;
            case 28:
                u75 u75Var = (u75) obj;
                TextView textView = u75Var.s1;
                g76 I = g76.I(u75Var.c, u75Var.K0, textView);
                int[] iArr = u75.F1;
                for (int i9 = 0; i9 < 6; i9++) {
                    int i10 = iArr[i9];
                    if (i10 == u75Var.A1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    I.h(new n53(u75Var, i10, (byte) 11), xo6.G(i10 / 3600, "GiftOfferHours", new Object[0]), z);
                }
                I.Y(5);
                u75Var.x0(textView, I, true);
                return;
            default:
                g85 g85Var = (g85) obj;
                LinkedHashMap linkedHashMap = g85Var.Y1;
                if (!linkedHashMap.isEmpty()) {
                    ArrayList arrayList8 = new ArrayList(linkedHashMap.values());
                    g85Var.dismiss();
                    g85Var.T1.c.a(arrayList8);
                    return;
                }
                return;
        }
    }
}

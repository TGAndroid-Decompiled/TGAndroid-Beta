package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_messages_requestUrlAuth;
import org.telegram.tlgen.TLMethod_payments_toggleChatStarGiftNotifications;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class wf implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public wf(int i, View view, AtomicReference atomicReference) {
        this.a = (byte) 24;
        this.b = i;
        this.c = view;
        this.d = atomicReference;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        boolean z3;
        bn bnVar;
        int i;
        int i2;
        Integer num;
        View view2;
        int U;
        byte b = this.a;
        boolean z4 = false;
        int i3 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((h68) obj2).setValue(i3);
                ((uf) obj).run();
                return;
            case 1:
                pm1 pm1Var = (pm1) obj2;
                llb llbVar = (llb) obj;
                em1 em1Var = pm1Var.J0;
                if (view.isEnabled() && !em1Var.U && !pm1Var.D0.U) {
                    int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
                    if (pm1Var.E0 > currentTime) {
                        pm1Var.S0 = d61.b0(llbVar).Q(2131624304, 36, cn.W2(xo6.a0(null, null, 2131752895, wv0.F0(pm1Var.E0 - currentTime)))).j();
                        return;
                    } else if (pm1Var.Q0 < pq7.v1(i3).r4.F2.f()) {
                        d61.b0(llbVar).M(pm1Var.getContext().getResources().getDrawable(2131232791).mutate(), cn.R2(xo6.G((int) pq7.v1(i3).r4.F2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new vl1(pm1Var, i3, (byte) 1), null)).j();
                        return;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        wl1 wl1Var = new wl1(pm1Var, twoStepVerificationActivity, (byte) 2);
                        twoStepVerificationActivity.c0 = (byte) 1;
                        twoStepVerificationActivity.e0 = wl1Var;
                        em1Var.setLoading(true);
                        twoStepVerificationActivity.F0(new xl1(pm1Var, llbVar, twoStepVerificationActivity, (byte) 2));
                        return;
                    }
                }
                return;
            case 2:
                yx1 yx1Var = (yx1) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                if (yx1Var.q1 != null && yx1Var.getParentActivity() != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(i3);
                    return;
                }
                return;
            case 3:
                yx1 yx1Var2 = (yx1) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (yx1Var2.z5 != null && i3 < arrayList.size()) {
                    yx1Var2.ab(((Integer) arrayList.get(i3)).intValue());
                    return;
                }
                return;
            case 4:
                ((z65) obj2).c(new cf((yad) obj, i3, (byte) 24));
                return;
            case 5:
                t72 t72Var = (t72) obj2;
                h8c h8cVar = (h8c) obj;
                g76 I = g76.I(t72Var, h8cVar, t72Var.R);
                I.h0 = true;
                I.b(2131232059, xo6.M0(2131742577, null), new us7(t72Var, i3, h8cVar, (byte) 15), false);
                I.b(2131231791, xo6.M0(2131742646, null), new i72(t72Var, (byte) 1), false);
                I.s = (short) 0;
                I.d0(0.0f, -cn.M(48.0f));
                I.c0();
                return;
            case 6:
                bl3 bl3Var = (bl3) obj2;
                suc sucVar = (suc) obj;
                if (bl3Var.U0()) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bl3Var.getContext());
                    String M0 = xo6.M0(2131743165, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    efVar.X = xo6.M0(2131743164, null);
                    alertDialog$Builder.j(xo6.M0(2131747393, null), null);
                    efVar.show();
                    return;
                }
                if (i3 <= 0) {
                    z4 = true;
                }
                TLRPC.TL_chatBannedRights tL_chatBannedRights = bl3Var.q2;
                boolean z5 = !z4;
                tL_chatBannedRights.send_media = z5;
                tL_chatBannedRights.send_photos = z5;
                tL_chatBannedRights.send_videos = z5;
                tL_chatBannedRights.send_stickers = z5;
                tL_chatBannedRights.send_gifs = z5;
                tL_chatBannedRights.send_inline = z5;
                tL_chatBannedRights.send_games = z5;
                tL_chatBannedRights.send_audios = z5;
                tL_chatBannedRights.send_docs = z5;
                tL_chatBannedRights.send_voices = z5;
                tL_chatBannedRights.send_roundvideos = z5;
                tL_chatBannedRights.embed_links = z5;
                tL_chatBannedRights.send_polls = z5;
                tL_chatBannedRights.send_reactions = z5;
                bl3Var.Y0();
                sucVar.O(true);
                return;
            case 7:
                ((gq3) obj2).d4(i3, (g76) obj);
                return;
            case 8:
                ku5 ku5Var = (ku5) obj2;
                ku5Var.n = i3;
                ku5Var.b.f(false, view.getLeft());
                ku5Var.c.f(false, view.getRight());
                ((xs7) obj).a(i3);
                ku5Var.invalidate();
                return;
            case 9:
                ((sw6) obj2).w0(i3, (g76) obj);
                return;
            case 10:
                boolean[] zArr = (boolean[]) obj2;
                dk9[] dk9VarArr = (dk9[]) obj;
                if (i3 == 1) {
                    z = true;
                } else {
                    z = false;
                }
                zArr[0] = z;
                for (int i4 = 0; i4 < 2; i4++) {
                    dk9 dk9Var = dk9VarArr[i4];
                    boolean z6 = zArr[0];
                    if (i4 == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z6 == z2) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    dk9Var.c.a(z3, true);
                }
                return;
            case 11:
                hc8 hc8Var = (hc8) obj2;
                hc8Var.a(i3);
                hc8Var.b.w().i(i3 - 1, true);
                hc8Var.b.s((v31) obj);
                return;
            case 12:
                mo8 mo8Var = (mo8) obj2;
                ViewGroup viewGroup = (ViewGroup) obj;
                ArrayList arrayList2 = mo8Var.F1;
                e eVar = mo8Var.r1;
                int i5 = mo8Var.y1;
                if (i3 >= i5 && i3 < mo8Var.z1) {
                    bnVar = (bn) arrayList2.get(i3 - i5);
                } else {
                    int i6 = mo8Var.A1;
                    if (i3 >= i6 && i3 < mo8Var.B1) {
                        bnVar = (bn) mo8Var.E1.get(i3 - i6);
                    } else {
                        bnVar = null;
                    }
                }
                if (bnVar != null) {
                    if (mo8Var.C1) {
                        int i7 = bnVar.c;
                        if (i7 == 0) {
                            try {
                                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + bnVar.c(false)));
                                intent.addFlags(268435456);
                                eVar.getParentActivity().startActivityForResult(intent, 500);
                                return;
                            } catch (Exception e) {
                                tk4.g(e, true);
                                return;
                            }
                        } else if (i7 == 1) {
                            m31.u(eVar.getParentActivity(), "mailto:" + bnVar.c(false));
                            return;
                        } else if (i7 == 3) {
                            String c = bnVar.c(false);
                            if (!c.startsWith("http")) {
                                c = "http://".concat(c);
                            }
                            m31.u(eVar.getParentActivity(), c);
                            return;
                        } else {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(eVar.getParentActivity());
                            alertDialog$Builder2.e(new CharSequence[]{xo6.M0(2131751690, null)}, new jj(mo8Var, bnVar, (byte) 8));
                            alertDialog$Builder2.o();
                            return;
                        }
                    }
                    bnVar.d = !bnVar.d;
                    if (i3 >= mo8Var.y1 && i3 < mo8Var.z1) {
                        int i8 = 0;
                        while (true) {
                            if (i8 < arrayList2.size()) {
                                if (((bn) arrayList2.get(i8)).d) {
                                    z4 = true;
                                } else {
                                    i8++;
                                }
                            }
                        }
                        mo8Var.q1.setEnabled(z4);
                        mo8Var.z0();
                    }
                    ((ko8) viewGroup).setChecked(bnVar.d);
                    return;
                }
                return;
            case 13:
                dza dzaVar = (dza) obj2;
                e eVar2 = (e) obj;
                fl2 fl2Var = dzaVar.K;
                fl2Var.a(!fl2Var.a.q, true);
                boolean z7 = fl2Var.a.q;
                d61 b0 = d61.b0(eVar2);
                if (z7) {
                    i = 2131624206;
                    i2 = 2131750135;
                } else {
                    i = 2131624205;
                    i2 = 2131750134;
                }
                b0.P(i, xo6.M0(i2, null)).j();
                dzaVar.d.h = Boolean.valueOf(z7);
                if (dzaVar.M >= 0) {
                    ConnectionsManager.getInstance(i3).cancelRequest(dzaVar.M, true);
                    dzaVar.M = -1;
                }
                TLMethod_payments_toggleChatStarGiftNotifications tLMethod_payments_toggleChatStarGiftNotifications = new TLMethod_payments_toggleChatStarGiftNotifications();
                tLMethod_payments_toggleChatStarGiftNotifications.peer = pq7.v1(i3).m1(dzaVar.c);
                tLMethod_payments_toggleChatStarGiftNotifications.enabled = z7;
                ConnectionsManager.getInstance(i3).sendRequest(tLMethod_payments_toggleChatStarGiftNotifications, new al7(dzaVar, eVar2, (byte) 19));
                return;
            case 14:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj2;
                ((o8) obj).d(true);
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((iba) saveToGallerySettingsActivity.s.get(i3)).c.d);
                bundle.putInt("type", saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                return;
            case 15:
                d84 d84Var = (d84) obj;
                xja xjaVar = ((xia) obj2).c;
                if (!d84Var.e && !hwc.h(xjaVar.c0).p()) {
                    e R = LaunchActivity.R();
                    if (R != null) {
                        R.showDialog(new z19(xjaVar.g1, xjaVar.getContext(), xjaVar.c0, 11, false));
                        return;
                    }
                    return;
                }
                int i9 = 0;
                while (true) {
                    via viaVar = xjaVar.l0;
                    if (i9 < viaVar.getChildCount()) {
                        if ((viaVar.getChildAt(i9) instanceof cja) && (U = RecyclerView.U((view2 = viaVar.getChildAt(i9)))) >= 0 && xjaVar.C0.get(U) == i3) {
                            num = Integer.valueOf(U);
                        } else {
                            i9++;
                        }
                    } else {
                        num = null;
                        view2 = null;
                    }
                }
                if (num != null) {
                    xjaVar.g(num.intValue(), view2);
                }
                o54.A0(null, d84Var.b, false, null, null);
                xjaVar.F0.add(Long.valueOf(d84Var.b.id));
                xjaVar.A(true, true, true);
                return;
            case 16:
                n0b n0bVar = (n0b) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                a2b a2bVar = n0bVar.f;
                e eVar3 = a2bVar.k1;
                eVar3.finishPreviewFragment();
                chat.left = false;
                n0bVar.E(false);
                n0bVar.s(i3);
                if (n0bVar.d.isEmpty()) {
                    a2bVar.S1(true);
                    a2bVar.z();
                }
                eVar3.getNotificationCenter().k(208, Long.valueOf(-a2bVar.c1));
                eVar3.getMessagesController().k(chat.id, eVar3.getUserConfig().f(), null, eVar3, false, new aha(n0bVar, chat, (byte) 18), null);
                return;
            case 17:
                c5b c5bVar = (c5b) obj;
                v4b v4bVar = ((b5b) obj2).a;
                if (c5bVar.t()) {
                    d6 d6Var = v4bVar.n0;
                    if (d6Var == null || d6Var.a()) {
                        c5bVar.U(null, null);
                        return;
                    }
                    return;
                } else if (c5bVar.G0) {
                    v4bVar.setSearchItem(c5bVar);
                    v4bVar.U(true, true);
                    return;
                } else {
                    d6 d6Var2 = v4bVar.n0;
                    if (d6Var2 != null) {
                        d6Var2.b(i3);
                        return;
                    }
                    return;
                }
            case 18:
                m31.u((Context) obj2, "https://" + pq7.v1(i3).S2 + "/nft/" + ((TL_stars.TL_starGiftUnique) obj).slug);
                return;
            case 19:
                ((cg5) obj2).run();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                return;
            case 20:
                duc ducVar = (duc) obj2;
                ducVar.e.a(true, true);
                pq7.v1(i3).U1().f(false, (ArrayList) obj, new it0(ducVar, i3, (byte) 5));
                return;
            case 21:
                ((x8d) obj).a(Integer.valueOf(i3));
                ((ded) obj2).setSelected(i3);
                return;
            case 22:
                ((cjd) obj2).a(i3, ((bjd) obj).h);
                return;
            case 23:
                f81 f81Var = (f81) obj2;
                i01 i01Var = (i01) obj;
                if (!f81Var.U) {
                    rq2 rq2Var = lkd.d;
                    if (rq2Var != null && ((byte[]) rq2Var.f) != null) {
                        f81Var.setLoading(true);
                        TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth = new TLMethod_messages_requestUrlAuth();
                        tLMethod_messages_requestUrlAuth.flags |= 4;
                        tLMethod_messages_requestUrlAuth.url = "https://web.telegram.org/";
                        int i10 = this.b;
                        ConnectionsManager.getInstance(i10).sendRequestTyped(tLMethod_messages_requestUrlAuth, new oc((byte) 0), new lg5(f81Var, i01Var, i10, view, rq2Var));
                        return;
                    }
                    tk4.b("wear-auth: login pressed with no session/key");
                    return;
                }
                return;
            default:
                yxa.k0 = i3;
                SharedPreferences.Editor edit = pq7.f1().edit();
                edit.putInt("searchEngineType", yxa.k0);
                edit.apply();
                ((c5c) ((View) obj2)).w(hea.a().a, true);
                ((Dialog) ((AtomicReference) obj).get()).dismiss();
                return;
        }
    }

    public wf(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public wf(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}

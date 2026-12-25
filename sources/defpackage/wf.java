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
                ((t58) obj2).setValue(i3);
                ((uf) obj).run();
                return;
            case 1:
                nm1 nm1Var = (nm1) obj2;
                mkb mkbVar = (mkb) obj;
                cm1 cm1Var = nm1Var.J0;
                if (view.isEnabled() && !cm1Var.U && !nm1Var.D0.U) {
                    int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
                    if (nm1Var.E0 > currentTime) {
                        nm1Var.S0 = b61.b0(mkbVar).Q(2131624304, 36, cn.W2(uo6.a0(null, null, 2131752895, vv0.F0(nm1Var.E0 - currentTime)))).j();
                        return;
                    } else if (nm1Var.Q0 < cq7.w1(i3).r4.F2.f()) {
                        b61.b0(mkbVar).M(nm1Var.getContext().getResources().getDrawable(2131232791).mutate(), cn.R2(uo6.G((int) cq7.w1(i3).r4.F2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new tl1(nm1Var, i3, (byte) 1), null)).j();
                        return;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        ul1 ul1Var = new ul1(nm1Var, twoStepVerificationActivity, (byte) 2);
                        twoStepVerificationActivity.c0 = (byte) 1;
                        twoStepVerificationActivity.e0 = ul1Var;
                        cm1Var.setLoading(true);
                        twoStepVerificationActivity.F0(new vl1(nm1Var, mkbVar, twoStepVerificationActivity, (byte) 2));
                        return;
                    }
                }
                return;
            case 2:
                wx1 wx1Var = (wx1) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                if (wx1Var.q1 != null && wx1Var.getParentActivity() != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(i3);
                    return;
                }
                return;
            case 3:
                wx1 wx1Var2 = (wx1) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (wx1Var2.z5 != null && i3 < arrayList.size()) {
                    wx1Var2.bb(((Integer) arrayList.get(i3)).intValue());
                    return;
                }
                return;
            case 4:
                ((w65) obj2).c(new cf((n9d) obj, i3, (byte) 24));
                return;
            case 5:
                r72 r72Var = (r72) obj2;
                z6c z6cVar = (z6c) obj;
                d76 I = d76.I(r72Var, z6cVar, r72Var.R);
                I.h0 = true;
                I.b(2131232059, uo6.M0(2131742580, null), new gs7(r72Var, i3, z6cVar, (byte) 15), false);
                I.b(2131231791, uo6.M0(2131742649, null), new g72(r72Var, (byte) 1), false);
                I.s = (short) 0;
                I.d0(0.0f, -cn.M(48.0f));
                I.c0();
                return;
            case 6:
                zk3 zk3Var = (zk3) obj2;
                jtc jtcVar = (jtc) obj;
                if (zk3Var.U0()) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zk3Var.getContext());
                    String M0 = uo6.M0(2131743168, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    efVar.X = uo6.M0(2131743167, null);
                    alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                    efVar.show();
                    return;
                }
                if (i3 <= 0) {
                    z4 = true;
                }
                TLRPC.TL_chatBannedRights tL_chatBannedRights = zk3Var.q2;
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
                zk3Var.Y0();
                jtcVar.O(true);
                return;
            case 7:
                ((eq3) obj2).d4(i3, (d76) obj);
                return;
            case 8:
                gu5 gu5Var = (gu5) obj2;
                gu5Var.n = i3;
                gu5Var.b.f(false, view.getLeft());
                gu5Var.c.f(false, view.getRight());
                ((js7) obj).a(i3);
                gu5Var.invalidate();
                return;
            case 9:
                ((pw6) obj2).w0(i3, (d76) obj);
                return;
            case 10:
                boolean[] zArr = (boolean[]) obj2;
                dj9[] dj9VarArr = (dj9[]) obj;
                if (i3 == 1) {
                    z = true;
                } else {
                    z = false;
                }
                zArr[0] = z;
                for (int i4 = 0; i4 < 2; i4++) {
                    dj9 dj9Var = dj9VarArr[i4];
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
                    dj9Var.c.a(z3, true);
                }
                return;
            case 11:
                ib8 ib8Var = (ib8) obj2;
                ib8Var.a(i3);
                ib8Var.b.w().i(i3 - 1, true);
                ib8Var.b.s((t31) obj);
                return;
            case 12:
                mn8 mn8Var = (mn8) obj2;
                ViewGroup viewGroup = (ViewGroup) obj;
                ArrayList arrayList2 = mn8Var.F1;
                e eVar = mn8Var.r1;
                int i5 = mn8Var.y1;
                if (i3 >= i5 && i3 < mn8Var.z1) {
                    bnVar = (bn) arrayList2.get(i3 - i5);
                } else {
                    int i6 = mn8Var.A1;
                    if (i3 >= i6 && i3 < mn8Var.B1) {
                        bnVar = (bn) mn8Var.E1.get(i3 - i6);
                    } else {
                        bnVar = null;
                    }
                }
                if (bnVar != null) {
                    if (mn8Var.C1) {
                        int i7 = bnVar.c;
                        if (i7 == 0) {
                            try {
                                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + bnVar.c(false)));
                                intent.addFlags(268435456);
                                eVar.getParentActivity().startActivityForResult(intent, 500);
                                return;
                            } catch (Exception e) {
                                rk4.g(e, true);
                                return;
                            }
                        } else if (i7 == 1) {
                            k31.u(eVar.getParentActivity(), "mailto:" + bnVar.c(false));
                            return;
                        } else if (i7 == 3) {
                            String c = bnVar.c(false);
                            if (!c.startsWith("http")) {
                                c = "http://".concat(c);
                            }
                            k31.u(eVar.getParentActivity(), c);
                            return;
                        } else {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(eVar.getParentActivity());
                            alertDialog$Builder2.e(new CharSequence[]{uo6.M0(2131751690, null)}, new jj(mn8Var, bnVar, (byte) 8));
                            alertDialog$Builder2.o();
                            return;
                        }
                    }
                    bnVar.d = !bnVar.d;
                    if (i3 >= mn8Var.y1 && i3 < mn8Var.z1) {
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
                        mn8Var.q1.setEnabled(z4);
                        mn8Var.z0();
                    }
                    ((kn8) viewGroup).setChecked(bnVar.d);
                    return;
                }
                return;
            case 13:
                dya dyaVar = (dya) obj2;
                e eVar2 = (e) obj;
                dl2 dl2Var = dyaVar.K;
                dl2Var.a(!dl2Var.a.q, true);
                boolean z7 = dl2Var.a.q;
                b61 b0 = b61.b0(eVar2);
                if (z7) {
                    i = 2131624206;
                    i2 = 2131750134;
                } else {
                    i = 2131624205;
                    i2 = 2131750133;
                }
                b0.P(i, uo6.M0(i2, null)).j();
                dyaVar.d.h = Boolean.valueOf(z7);
                if (dyaVar.M >= 0) {
                    ConnectionsManager.getInstance(i3).cancelRequest(dyaVar.M, true);
                    dyaVar.M = -1;
                }
                TLMethod_payments_toggleChatStarGiftNotifications tLMethod_payments_toggleChatStarGiftNotifications = new TLMethod_payments_toggleChatStarGiftNotifications();
                tLMethod_payments_toggleChatStarGiftNotifications.peer = cq7.w1(i3).n1(dyaVar.c);
                tLMethod_payments_toggleChatStarGiftNotifications.enabled = z7;
                ConnectionsManager.getInstance(i3).sendRequest(tLMethod_payments_toggleChatStarGiftNotifications, new ao7(dyaVar, eVar2, (byte) 18));
                return;
            case 14:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj2;
                ((o8) obj).d(true);
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((iaa) saveToGallerySettingsActivity.s.get(i3)).c.d);
                bundle.putInt("type", saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                return;
            case 15:
                b84 b84Var = (b84) obj;
                xia xiaVar = ((wha) obj2).c;
                if (!b84Var.e && !yuc.h(xiaVar.c0).p()) {
                    e R = LaunchActivity.R();
                    if (R != null) {
                        R.showDialog(new a19(xiaVar.g1, xiaVar.getContext(), xiaVar.c0, 11, false));
                        return;
                    }
                    return;
                }
                int i9 = 0;
                while (true) {
                    uha uhaVar = xiaVar.l0;
                    if (i9 < uhaVar.getChildCount()) {
                        if ((uhaVar.getChildAt(i9) instanceof bia) && (U = RecyclerView.U((view2 = uhaVar.getChildAt(i9)))) >= 0 && xiaVar.C0.get(U) == i3) {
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
                    xiaVar.g(num.intValue(), view2);
                }
                m54.A0(null, b84Var.b, false, null, null);
                xiaVar.F0.add(Long.valueOf(b84Var.b.id));
                xiaVar.A(true, true, true);
                return;
            case 16:
                nza nzaVar = (nza) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                a1b a1bVar = nzaVar.f;
                e eVar3 = a1bVar.k1;
                eVar3.finishPreviewFragment();
                chat.left = false;
                nzaVar.E(false);
                nzaVar.s(i3);
                if (nzaVar.d.isEmpty()) {
                    a1bVar.S1(true);
                    a1bVar.z();
                }
                eVar3.getNotificationCenter().k(208, Long.valueOf(-a1bVar.c1));
                eVar3.getMessagesController().k(chat.id, eVar3.getUserConfig().f(), null, eVar3, false, new yka(nzaVar, chat, (byte) 14), null);
                return;
            case 17:
                c4b c4bVar = (c4b) obj;
                v3b v3bVar = ((b4b) obj2).a;
                if (c4bVar.t()) {
                    d6 d6Var = v3bVar.n0;
                    if (d6Var == null || d6Var.a()) {
                        c4bVar.U(null, null);
                        return;
                    }
                    return;
                } else if (c4bVar.G0) {
                    v3bVar.setSearchItem(c4bVar);
                    v3bVar.V(true, true);
                    return;
                } else {
                    d6 d6Var2 = v3bVar.n0;
                    if (d6Var2 != null) {
                        d6Var2.b(i3);
                        return;
                    }
                    return;
                }
            case 18:
                k31.u((Context) obj2, "https://" + cq7.w1(i3).S2 + "/nft/" + ((TL_stars.TL_starGiftUnique) obj).slug);
                return;
            case 19:
                ((yf5) obj2).run();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                return;
            case 20:
                usc uscVar = (usc) obj2;
                uscVar.e.a(true, true);
                cq7.w1(i3).V1().f(false, (ArrayList) obj, new ht0(uscVar, i3, (byte) 5));
                return;
            case 21:
                ((p9d) obj).a(Integer.valueOf(i3));
                ((scd) obj2).setSelected(i3);
                return;
            case 22:
                ((shd) obj2).a(i3, ((rhd) obj).h);
                return;
            case 23:
                d81 d81Var = (d81) obj2;
                h01 h01Var = (h01) obj;
                if (!d81Var.U) {
                    pq2 pq2Var = cjd.d;
                    if (pq2Var != null && ((byte[]) pq2Var.f) != null) {
                        d81Var.setLoading(true);
                        TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth = new TLMethod_messages_requestUrlAuth();
                        tLMethod_messages_requestUrlAuth.flags |= 4;
                        tLMethod_messages_requestUrlAuth.url = "https://web.telegram.org/";
                        int i10 = this.b;
                        ConnectionsManager.getInstance(i10).sendRequestTyped(tLMethod_messages_requestUrlAuth, new oc((byte) 0), new hg5(d81Var, h01Var, i10, view, pq2Var));
                        return;
                    }
                    rk4.b("wear-auth: login pressed with no session/key");
                    return;
                }
                return;
            default:
                xwa.k0 = i3;
                SharedPreferences.Editor edit = cq7.g1().edit();
                edit.putInt("searchEngineType", xwa.k0);
                edit.apply();
                ((w3c) ((View) obj2)).w(hda.a().a, true);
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

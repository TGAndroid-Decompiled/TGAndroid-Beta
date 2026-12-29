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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class yf implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public yf(int i, View view, AtomicReference atomicReference) {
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
        mm mmVar;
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
                ((c08) obj2).setValue(i3);
                ((wf) obj).run();
                return;
            case 1:
                zk1 zk1Var = (zk1) obj2;
                sbb sbbVar = (sbb) obj;
                ok1 ok1Var = zk1Var.J0;
                if (view.isEnabled() && !ok1Var.U && !zk1Var.D0.U) {
                    int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
                    if (zk1Var.E0 > currentTime) {
                        zk1Var.S0 = v41.b0(sbbVar).Q(2131624304, 36, nm.X2(fj6.a0(null, null, 2131752895, ru0.F0(zk1Var.E0 - currentTime)))).j();
                        return;
                    } else if (zk1Var.Q0 < mk7.w1(i3).r4.I2.f()) {
                        v41.b0(sbbVar).M(zk1Var.getContext().getResources().getDrawable(2131232791).mutate(), nm.S2(fj6.G((int) mk7.w1(i3).r4.I2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new fk1(zk1Var, i3, (byte) 1), null)).j();
                        return;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        gk1 gk1Var = new gk1(zk1Var, twoStepVerificationActivity, (byte) 2);
                        twoStepVerificationActivity.c0 = (byte) 1;
                        twoStepVerificationActivity.e0 = gk1Var;
                        ok1Var.setLoading(true);
                        twoStepVerificationActivity.F0(new hk1(zk1Var, sbbVar, twoStepVerificationActivity, (byte) 2));
                        return;
                    }
                }
                return;
            case 2:
                yv1 yv1Var = (yv1) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                if (yv1Var.q1 != null && yv1Var.getParentActivity() != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(i3);
                    return;
                }
                return;
            case 3:
                yv1 yv1Var2 = (yv1) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (yv1Var2.A5 != null && i3 < arrayList.size()) {
                    yv1Var2.eb(((Integer) arrayList.get(i3)).intValue());
                    return;
                }
                return;
            case 4:
                ((t25) obj2).c(new xe((lof) obj, i3, (byte) 24));
                return;
            case 5:
                n52 n52Var = (n52) obj2;
                ule uleVar = (ule) obj;
                h16 I = h16.I(n52Var, uleVar, n52Var.R);
                I.h0 = true;
                I.b(2131232059, fj6.M0(2131742545, null), new qm7(n52Var, i3, uleVar, (byte) 15), false);
                I.b(2131231791, fj6.M0(2131742614, null), new g52(n52Var, (byte) 2), false);
                I.s = (short) 0;
                I.d0(0.0f, -nm.M(48.0f));
                I.c0();
                return;
            case 6:
                yh3 yh3Var = (yh3) obj2;
                f8f f8fVar = (f8f) obj;
                if (yh3Var.U0()) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yh3Var.getContext());
                    String M0 = fj6.M0(2131743134, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    zeVar.X = fj6.M0(2131743133, null);
                    alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                    zeVar.show();
                    return;
                }
                if (i3 <= 0) {
                    z4 = true;
                }
                TLRPC.TL_chatBannedRights tL_chatBannedRights = yh3Var.q2;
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
                yh3Var.Y0();
                f8fVar.O(true);
                return;
            case 7:
                ((an3) obj2).d4(i3, (h16) obj);
                return;
            case 8:
                oo5 oo5Var = (oo5) obj2;
                oo5Var.n = i3;
                oo5Var.b.f(false, view.getLeft());
                oo5Var.c.f(false, view.getRight());
                ((vm7) obj).a(i3);
                oo5Var.invalidate();
                return;
            case 9:
                ((yq6) obj2).w0(i3, (h16) obj);
                return;
            case 10:
                boolean[] zArr = (boolean[]) obj2;
                qc9[] qc9VarArr = (qc9[]) obj;
                if (i3 == 1) {
                    z = true;
                } else {
                    z = false;
                }
                zArr[0] = z;
                for (int i4 = 0; i4 < 2; i4++) {
                    qc9 qc9Var = qc9VarArr[i4];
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
                    qc9Var.c.a(z3, true);
                }
                return;
            case 11:
                c68 c68Var = (c68) obj2;
                c68Var.a(i3);
                c68Var.b.w().i(i3 - 1, true);
                c68Var.b.s((o21) obj);
                return;
            case 12:
                rh8 rh8Var = (rh8) obj2;
                ViewGroup viewGroup = (ViewGroup) obj;
                ArrayList arrayList2 = rh8Var.F1;
                e eVar = rh8Var.r1;
                int i5 = rh8Var.y1;
                if (i3 >= i5 && i3 < rh8Var.z1) {
                    mmVar = (mm) arrayList2.get(i3 - i5);
                } else {
                    int i6 = rh8Var.A1;
                    if (i3 >= i6 && i3 < rh8Var.B1) {
                        mmVar = (mm) rh8Var.E1.get(i3 - i6);
                    } else {
                        mmVar = null;
                    }
                }
                if (mmVar != null) {
                    if (rh8Var.C1) {
                        int i7 = mmVar.c;
                        if (i7 == 0) {
                            try {
                                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + mmVar.c(false)));
                                intent.addFlags(268435456);
                                eVar.getParentActivity().startActivityForResult(intent, 500);
                                return;
                            } catch (Exception e) {
                                ug4.g(e, true);
                                return;
                            }
                        } else if (i7 == 1) {
                            f21.u(eVar.getParentActivity(), "mailto:" + mmVar.c(false));
                            return;
                        } else if (i7 == 3) {
                            String c = mmVar.c(false);
                            if (!c.startsWith("http")) {
                                c = "http://".concat(c);
                            }
                            f21.u(eVar.getParentActivity(), c);
                            return;
                        } else {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(eVar.getParentActivity());
                            alertDialog$Builder2.e(new CharSequence[]{fj6.M0(2131751690, null)}, new zi(rh8Var, mmVar, (byte) 8));
                            alertDialog$Builder2.o();
                            return;
                        }
                    }
                    mmVar.d = !mmVar.d;
                    if (i3 >= rh8Var.y1 && i3 < rh8Var.z1) {
                        int i8 = 0;
                        while (true) {
                            if (i8 < arrayList2.size()) {
                                if (((mm) arrayList2.get(i8)).d) {
                                    z4 = true;
                                } else {
                                    i8++;
                                }
                            }
                        }
                        rh8Var.q1.setEnabled(z4);
                        rh8Var.z0();
                    }
                    ((qh8) viewGroup).setChecked(mmVar.d);
                    return;
                }
                return;
            case 13:
                eqa eqaVar = (eqa) obj2;
                e eVar2 = (e) obj;
                ki2 ki2Var = eqaVar.K;
                ki2Var.a(!ki2Var.a.q, true);
                boolean z7 = ki2Var.a.q;
                v41 b0 = v41.b0(eVar2);
                if (z7) {
                    i = 2131624206;
                    i2 = 2131750134;
                } else {
                    i = 2131624205;
                    i2 = 2131750133;
                }
                b0.P(i, fj6.M0(i2, null)).j();
                eqaVar.d.h = Boolean.valueOf(z7);
                if (eqaVar.M >= 0) {
                    ConnectionsManager.getInstance(i3).cancelRequest(eqaVar.M, true);
                    eqaVar.M = -1;
                }
                ?? tLMethod = new TLMethod();
                tLMethod.peer = mk7.w1(i3).n1(eqaVar.c);
                tLMethod.enabled = z7;
                ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new se7(eqaVar, eVar2, (byte) 19));
                return;
            case 14:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj2;
                ((m8) obj).d(true);
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((d3a) saveToGallerySettingsActivity.s.get(i3)).c.d);
                bundle.putInt("type", saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                return;
            case 15:
                j44 j44Var = (j44) obj;
                qba qbaVar = ((qaa) obj2).c;
                if (!j44Var.e && !t9f.h(qbaVar.c0).p()) {
                    e R = LaunchActivity.R();
                    if (R != null) {
                        R.showDialog(new dv8(qbaVar.g1, qbaVar.getContext(), qbaVar.c0, 11, false));
                        return;
                    }
                    return;
                }
                int i9 = 0;
                while (true) {
                    oaa oaaVar = qbaVar.l0;
                    if (i9 < oaaVar.getChildCount()) {
                        if ((oaaVar.getChildAt(i9) instanceof vaa) && (U = RecyclerView.U((view2 = oaaVar.getChildAt(i9)))) >= 0 && qbaVar.C0.get(U) == i3) {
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
                    qbaVar.g(num.intValue(), view2);
                }
                f24.A0(null, j44Var.b, false, null, null);
                qbaVar.F0.add(Long.valueOf(j44Var.b.id));
                qbaVar.A(true, true, true);
                return;
            case 16:
                bra braVar = (bra) obj2;
                bxb bxbVar = (bxb) obj;
                nsa nsaVar = braVar.f;
                e eVar3 = nsaVar.k1;
                eVar3.finishPreviewFragment();
                bxbVar.left = false;
                braVar.E(false);
                braVar.s(i3);
                if (braVar.d.isEmpty()) {
                    nsaVar.T1(true);
                    nsaVar.z();
                }
                eVar3.getNotificationCenter().k(208, Long.valueOf(-nsaVar.c1));
                eVar3.getMessagesController().k(bxbVar.id, eVar3.getUserConfig().f(), null, eVar3, false, new t8a(braVar, bxbVar, (byte) 18), null);
                return;
            case 17:
                nva nvaVar = (nva) obj;
                gva gvaVar = ((mva) obj2).a;
                if (nvaVar.t()) {
                    c6 c6Var = gvaVar.n0;
                    if (c6Var == null || c6Var.a()) {
                        nvaVar.V(null, null);
                        return;
                    }
                    return;
                } else if (nvaVar.G0) {
                    gvaVar.setSearchItem(nvaVar);
                    gvaVar.W(true, true);
                    return;
                } else {
                    c6 c6Var2 = gvaVar.n0;
                    if (c6Var2 != null) {
                        c6Var2.b(i3);
                        return;
                    }
                    return;
                }
            case 18:
                f21.u((Context) obj2, "https://" + mk7.w1(i3).S2 + "/nft/" + ((TL_stars.TL_starGiftUnique) obj).slug);
                return;
            case 19:
                ((sb5) obj2).run();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                return;
            case 20:
                q7f q7fVar = (q7f) obj2;
                q7fVar.e.a(true, true);
                mk7.w1(i3).V1().f(false, (ArrayList) obj, new fs0(q7fVar, i3, (byte) 5));
                return;
            case 21:
                ((nof) obj).a(Integer.valueOf(i3));
                ((qrf) obj2).setSelected(i3);
                return;
            case 22:
                ((owf) obj2).a(i3, ((nwf) obj).h);
                return;
            case 23:
                w61 w61Var = (w61) obj2;
                dz0 dz0Var = (dz0) obj;
                if (!w61Var.U) {
                    vn2 vn2Var = zxf.d;
                    if (vn2Var != null && ((byte[]) vn2Var.f) != null) {
                        w61Var.setLoading(true);
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.flags |= 4;
                        tLMethod2.url = "https://web.telegram.org/";
                        int i10 = this.b;
                        ConnectionsManager.getInstance(i10).sendRequestTyped(tLMethod2, new lc((byte) 0), new ac5(w61Var, dz0Var, i10, view, vn2Var));
                        return;
                    }
                    ug4.b("wear-auth: login pressed with no session/key");
                    return;
                }
                return;
            default:
                apa.k0 = i3;
                SharedPreferences.Editor edit = mk7.g1().edit();
                edit.putInt("searchEngineType", apa.k0);
                edit.apply();
                ((pie) ((View) obj2)).w(a6a.a().a, true);
                ((Dialog) ((AtomicReference) obj).get()).dismiss();
                return;
        }
    }

    public yf(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public yf(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}

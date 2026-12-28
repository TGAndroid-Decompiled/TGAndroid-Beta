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
                ((wy7) obj2).setValue(i3);
                ((wf) obj).run();
                return;
            case 1:
                yk1 yk1Var = (yk1) obj2;
                z9b z9bVar = (z9b) obj;
                nk1 nk1Var = yk1Var.J0;
                if (view.isEnabled() && !nk1Var.U && !yk1Var.D0.U) {
                    int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
                    if (yk1Var.E0 > currentTime) {
                        yk1Var.S0 = u41.b0(z9bVar).Q(2131624304, 36, nm.X2(ki6.a0(null, null, 2131752895, ru0.F0(yk1Var.E0 - currentTime)))).j();
                        return;
                    } else if (yk1Var.Q0 < gj7.w1(i3).r4.G2.f()) {
                        u41.b0(z9bVar).M(yk1Var.getContext().getResources().getDrawable(2131232791).mutate(), nm.S2(ki6.G((int) gj7.w1(i3).r4.G2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new ek1(yk1Var, i3, (byte) 1), null)).j();
                        return;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        fk1 fk1Var = new fk1(yk1Var, twoStepVerificationActivity, (byte) 2);
                        twoStepVerificationActivity.c0 = (byte) 1;
                        twoStepVerificationActivity.e0 = fk1Var;
                        nk1Var.setLoading(true);
                        twoStepVerificationActivity.F0(new gk1(yk1Var, z9bVar, twoStepVerificationActivity, (byte) 2));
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
                ((s25) obj2).c(new xe((rkf) obj, i3, (byte) 24));
                return;
            case 5:
                m52 m52Var = (m52) obj2;
                wie wieVar = (wie) obj;
                g16 I = g16.I(m52Var, wieVar, m52Var.R);
                I.h0 = true;
                I.b(2131232059, ki6.M0(2131742580, null), new ll7(m52Var, i3, wieVar, (byte) 15), false);
                I.b(2131231791, ki6.M0(2131742649, null), new f52(m52Var, (byte) 2), false);
                I.s = (short) 0;
                I.d0(0.0f, -nm.M(48.0f));
                I.c0();
                return;
            case 6:
                xh3 xh3Var = (xh3) obj2;
                o4f o4fVar = (o4f) obj;
                if (xh3Var.U0()) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xh3Var.getContext());
                    String M0 = ki6.M0(2131743168, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    zeVar.X = ki6.M0(2131743167, null);
                    alertDialog$Builder.j(ki6.M0(2131747396, null), null);
                    zeVar.show();
                    return;
                }
                if (i3 <= 0) {
                    z4 = true;
                }
                TLRPC.TL_chatBannedRights tL_chatBannedRights = xh3Var.q2;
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
                xh3Var.Y0();
                o4fVar.O(true);
                return;
            case 7:
                ((zm3) obj2).d4(i3, (g16) obj);
                return;
            case 8:
                mo5 mo5Var = (mo5) obj2;
                mo5Var.n = i3;
                mo5Var.b.f(false, view.getLeft());
                mo5Var.c.f(false, view.getRight());
                ((ql7) obj).a(i3);
                mo5Var.invalidate();
                return;
            case 9:
                ((dq6) obj2).w0(i3, (g16) obj);
                return;
            case 10:
                boolean[] zArr = (boolean[]) obj2;
                xa9[] xa9VarArr = (xa9[]) obj;
                if (i3 == 1) {
                    z = true;
                } else {
                    z = false;
                }
                zArr[0] = z;
                for (int i4 = 0; i4 < 2; i4++) {
                    xa9 xa9Var = xa9VarArr[i4];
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
                    xa9Var.c.a(z3, true);
                }
                return;
            case 11:
                j48 j48Var = (j48) obj2;
                j48Var.a(i3);
                j48Var.b.w().i(i3 - 1, true);
                j48Var.b.s((n21) obj);
                return;
            case 12:
                zf8 zf8Var = (zf8) obj2;
                ViewGroup viewGroup = (ViewGroup) obj;
                ArrayList arrayList2 = zf8Var.F1;
                e eVar = zf8Var.r1;
                int i5 = zf8Var.y1;
                if (i3 >= i5 && i3 < zf8Var.z1) {
                    mmVar = (mm) arrayList2.get(i3 - i5);
                } else {
                    int i6 = zf8Var.A1;
                    if (i3 >= i6 && i3 < zf8Var.B1) {
                        mmVar = (mm) zf8Var.E1.get(i3 - i6);
                    } else {
                        mmVar = null;
                    }
                }
                if (mmVar != null) {
                    if (zf8Var.C1) {
                        int i7 = mmVar.c;
                        if (i7 == 0) {
                            try {
                                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + mmVar.c(false)));
                                intent.addFlags(268435456);
                                eVar.getParentActivity().startActivityForResult(intent, 500);
                                return;
                            } catch (Exception e) {
                                tg4.g(e, true);
                                return;
                            }
                        } else if (i7 == 1) {
                            e21.u(eVar.getParentActivity(), "mailto:" + mmVar.c(false));
                            return;
                        } else if (i7 == 3) {
                            String c = mmVar.c(false);
                            if (!c.startsWith("http")) {
                                c = "http://".concat(c);
                            }
                            e21.u(eVar.getParentActivity(), c);
                            return;
                        } else {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(eVar.getParentActivity());
                            alertDialog$Builder2.e(new CharSequence[]{ki6.M0(2131751690, null)}, new zi(zf8Var, mmVar, (byte) 8));
                            alertDialog$Builder2.o();
                            return;
                        }
                    }
                    mmVar.d = !mmVar.d;
                    if (i3 >= zf8Var.y1 && i3 < zf8Var.z1) {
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
                        zf8Var.q1.setEnabled(z4);
                        zf8Var.z0();
                    }
                    ((yf8) viewGroup).setChecked(mmVar.d);
                    return;
                }
                return;
            case 13:
                loa loaVar = (loa) obj2;
                e eVar2 = (e) obj;
                ji2 ji2Var = loaVar.K;
                ji2Var.a(!ji2Var.a.q, true);
                boolean z7 = ji2Var.a.q;
                u41 b0 = u41.b0(eVar2);
                if (z7) {
                    i = 2131624206;
                    i2 = 2131750134;
                } else {
                    i = 2131624205;
                    i2 = 2131750133;
                }
                b0.P(i, ki6.M0(i2, null)).j();
                loaVar.d.h = Boolean.valueOf(z7);
                if (loaVar.M >= 0) {
                    ConnectionsManager.getInstance(i3).cancelRequest(loaVar.M, true);
                    loaVar.M = -1;
                }
                ?? tLMethod = new TLMethod();
                tLMethod.peer = gj7.w1(i3).n1(loaVar.c);
                tLMethod.enabled = z7;
                ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new eh7(loaVar, eVar2, (byte) 18));
                return;
            case 14:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj2;
                ((m8) obj).d(true);
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((k1a) saveToGallerySettingsActivity.s.get(i3)).c.d);
                bundle.putInt("type", saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                return;
            case 15:
                i44 i44Var = (i44) obj;
                v9a v9aVar = ((v8a) obj2).c;
                if (!i44Var.e && !b6f.h(v9aVar.c0).p()) {
                    e R = LaunchActivity.R();
                    if (R != null) {
                        R.showDialog(new lt8(v9aVar.g1, v9aVar.getContext(), v9aVar.c0, 11, false));
                        return;
                    }
                    return;
                }
                int i9 = 0;
                while (true) {
                    t8a t8aVar = v9aVar.l0;
                    if (i9 < t8aVar.getChildCount()) {
                        if ((t8aVar.getChildAt(i9) instanceof a9a) && (U = RecyclerView.U((view2 = t8aVar.getChildAt(i9)))) >= 0 && v9aVar.C0.get(U) == i3) {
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
                    v9aVar.g(num.intValue(), view2);
                }
                e24.A0(null, i44Var.b, false, null, null);
                v9aVar.F0.add(Long.valueOf(i44Var.b.id));
                v9aVar.A(true, true, true);
                return;
            case 16:
                ipa ipaVar = (ipa) obj2;
                tub tubVar = (tub) obj;
                uqa uqaVar = ipaVar.f;
                e eVar3 = uqaVar.k1;
                eVar3.finishPreviewFragment();
                tubVar.left = false;
                ipaVar.E(false);
                ipaVar.s(i3);
                if (ipaVar.d.isEmpty()) {
                    uqaVar.T1(true);
                    uqaVar.z();
                }
                eVar3.getNotificationCenter().k(208, Long.valueOf(-uqaVar.c1));
                eVar3.getMessagesController().k(tubVar.id, eVar3.getUserConfig().f(), null, eVar3, false, new mda(ipaVar, tubVar, (byte) 13), null);
                return;
            case 17:
                tta ttaVar = (tta) obj;
                mta mtaVar = ((sta) obj2).a;
                if (ttaVar.t()) {
                    c6 c6Var = mtaVar.n0;
                    if (c6Var == null || c6Var.a()) {
                        ttaVar.U(null, null);
                        return;
                    }
                    return;
                } else if (ttaVar.G0) {
                    mtaVar.setSearchItem(ttaVar);
                    mtaVar.V(true, true);
                    return;
                } else {
                    c6 c6Var2 = mtaVar.n0;
                    if (c6Var2 != null) {
                        c6Var2.b(i3);
                        return;
                    }
                    return;
                }
            case 18:
                e21.u((Context) obj2, "https://" + gj7.w1(i3).S2 + "/nft/" + ((TL_stars.TL_starGiftUnique) obj).slug);
                return;
            case 19:
                ((qb5) obj2).run();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                return;
            case 20:
                z3f z3fVar = (z3f) obj2;
                z3fVar.e.a(true, true);
                gj7.w1(i3).V1().f(false, (ArrayList) obj, new fs0(z3fVar, i3, (byte) 5));
                return;
            case 21:
                ((tkf) obj).a(Integer.valueOf(i3));
                ((wnf) obj2).setSelected(i3);
                return;
            case 22:
                ((usf) obj2).a(i3, ((tsf) obj).h);
                return;
            case 23:
                v61 v61Var = (v61) obj2;
                dz0 dz0Var = (dz0) obj;
                if (!v61Var.U) {
                    un2 un2Var = cuf.d;
                    if (un2Var != null && ((byte[]) un2Var.f) != null) {
                        v61Var.setLoading(true);
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.flags |= 4;
                        tLMethod2.url = "https://web.telegram.org/";
                        int i10 = this.b;
                        ConnectionsManager.getInstance(i10).sendRequestTyped(tLMethod2, new lc((byte) 0), new yb5(v61Var, dz0Var, i10, view, un2Var));
                        return;
                    }
                    tg4.b("wear-auth: login pressed with no session/key");
                    return;
                }
                return;
            default:
                fna.k0 = i3;
                SharedPreferences.Editor edit = gj7.g1().edit();
                edit.putInt("searchEngineType", fna.k0);
                edit.apply();
                ((tfe) ((View) obj2)).w(f4a.a().a, true);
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

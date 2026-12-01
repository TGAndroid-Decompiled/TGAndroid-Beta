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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class zd implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public zd(int i, View view, AtomicReference atomicReference) {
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
        fl flVar;
        int i;
        int i2;
        Integer num;
        View view2;
        int S;
        byte b = this.a;
        boolean z4 = false;
        int i3 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((pu7) obj2).setValue(i3);
                ((wd) obj).run();
                return;
            case 1:
                wj1 wj1Var = (wj1) obj2;
                w6b w6bVar = (w6b) obj;
                lj1 lj1Var = wj1Var.G0;
                if (view.isEnabled() && !lj1Var.R && !wj1Var.A0.R) {
                    int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
                    if (wj1Var.B0 > currentTime) {
                        wj1Var.P0 = p31.b0(w6bVar).Q(2131624289, 36, gl.T2(ue6.a0(null, null, 2131752925, mt0.x0(wj1Var.B0 - currentTime)))).j();
                        return;
                    } else if (wj1Var.N0 < fg7.s1(i3).l4.z2.f()) {
                        p31.b0(w6bVar).M(wj1Var.getContext().getResources().getDrawable(2131232779).mutate(), gl.O2(ue6.G((int) fg7.s1(i3).l4.z2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new cj1(wj1Var, i3, (byte) 1), null)).j();
                        return;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        dj1 dj1Var = new dj1(wj1Var, twoStepVerificationActivity, (byte) 2);
                        twoStepVerificationActivity.a0 = (byte) 1;
                        twoStepVerificationActivity.c0 = dj1Var;
                        lj1Var.setLoading(true);
                        twoStepVerificationActivity.x0(new ej1(wj1Var, w6bVar, twoStepVerificationActivity, (byte) 2));
                        return;
                    }
                }
                return;
            case 2:
                ov1 ov1Var = (ov1) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                if (ov1Var.m1 != null && ov1Var.getParentActivity() != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(i3);
                    return;
                }
                return;
            case 3:
                ov1 ov1Var2 = (ov1) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (ov1Var2.v5 != null && i3 < arrayList.size()) {
                    ov1Var2.Ta(((Integer) arrayList.get(i3)).intValue());
                    return;
                }
                return;
            case 4:
                ((ny4) obj2).c(new yd((wsc) obj, i3, (byte) 23));
                return;
            case 5:
                c52 c52Var = (c52) obj2;
                atb atbVar = (atb) obj;
                hx5 I = hx5.I(c52Var, atbVar, c52Var.O);
                I.b0 = true;
                I.b(2131232052, ue6.M0(2131742778, null), new li7(c52Var, i3, atbVar, (byte) 15), false);
                I.b(2131231785, ue6.M0(2131742846, null), new r42(c52Var, (byte) 1), false);
                I.s = (short) 0;
                I.d0(0.0f, -gl.M(48.0f));
                I.c0();
                return;
            case 6:
                sf3 sf3Var = (sf3) obj2;
                qec qecVar = (qec) obj;
                if (sf3Var.T0()) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(sf3Var.getContext());
                    String M0 = ue6.M0(2131743364, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M0;
                    hdVar.U = ue6.M0(2131743363, null);
                    alertDialog$Builder.j(ue6.M0(2131747548, null), null);
                    hdVar.show();
                    return;
                }
                if (i3 <= 0) {
                    z4 = true;
                }
                TLRPC.TL_chatBannedRights tL_chatBannedRights = sf3Var.n2;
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
                sf3Var.X0();
                qecVar.O(true);
                return;
            case 7:
                ((yk3) obj2).V3(i3, (hx5) obj);
                return;
            case 8:
                zk5 zk5Var = (zk5) obj2;
                zk5Var.n = i3;
                zk5Var.b.e(false, view.getLeft());
                zk5Var.c.e(false, view.getRight());
                ((oi7) obj).a(i3);
                zk5Var.invalidate();
                return;
            case 9:
                ((lm6) obj2).o0(i3, (hx5) obj);
                return;
            case 10:
                boolean[] zArr = (boolean[]) obj2;
                b79[] b79VarArr = (b79[]) obj;
                if (i3 == 1) {
                    z = true;
                } else {
                    z = false;
                }
                zArr[0] = z;
                for (int i4 = 0; i4 < 2; i4++) {
                    b79 b79Var = b79VarArr[i4];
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
                    b79Var.c.a(z3, true);
                }
                return;
            case 11:
                yz7 yz7Var = (yz7) obj2;
                yz7Var.a(i3);
                yz7Var.b.w().i(i3 - 1, true);
                yz7Var.b.s((h11) obj);
                return;
            case 12:
                bc8 bc8Var = (bc8) obj2;
                ViewGroup viewGroup = (ViewGroup) obj;
                ArrayList arrayList2 = bc8Var.C1;
                e eVar = bc8Var.o1;
                int i5 = bc8Var.v1;
                if (i3 >= i5 && i3 < bc8Var.w1) {
                    flVar = (fl) arrayList2.get(i3 - i5);
                } else {
                    int i6 = bc8Var.x1;
                    if (i3 >= i6 && i3 < bc8Var.y1) {
                        flVar = (fl) bc8Var.B1.get(i3 - i6);
                    } else {
                        flVar = null;
                    }
                }
                if (flVar != null) {
                    if (bc8Var.z1) {
                        int i7 = flVar.c;
                        if (i7 == 0) {
                            try {
                                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + flVar.c(false)));
                                intent.addFlags(268435456);
                                eVar.getParentActivity().startActivityForResult(intent, 500);
                                return;
                            } catch (Exception e) {
                                zd4.g(e, true);
                                return;
                            }
                        } else if (i7 == 1) {
                            y01.u(eVar.getParentActivity(), "mailto:" + flVar.c(false));
                            return;
                        } else if (i7 == 3) {
                            String c = flVar.c(false);
                            if (!c.startsWith("http")) {
                                c = "http://".concat(c);
                            }
                            y01.u(eVar.getParentActivity(), c);
                            return;
                        } else {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(eVar.getParentActivity());
                            alertDialog$Builder2.e(new CharSequence[]{ue6.M0(2131751724, null)}, new nh(bc8Var, flVar, (byte) 8));
                            alertDialog$Builder2.o();
                            return;
                        }
                    }
                    flVar.d = !flVar.d;
                    if (i3 >= bc8Var.v1 && i3 < bc8Var.w1) {
                        int i8 = 0;
                        while (true) {
                            if (i8 < arrayList2.size()) {
                                if (((fl) arrayList2.get(i8)).d) {
                                    z4 = true;
                                } else {
                                    i8++;
                                }
                            }
                        }
                        bc8Var.n1.setEnabled(z4);
                        bc8Var.y0();
                    }
                    ((zb8) viewGroup).setChecked(flVar.d);
                    return;
                }
                return;
            case 13:
                cla claVar = (cla) obj2;
                e eVar2 = (e) obj;
                qh2 qh2Var = claVar.G;
                qh2Var.a(!qh2Var.a.q, true);
                boolean z7 = qh2Var.a.q;
                p31 b0 = p31.b0(eVar2);
                if (z7) {
                    i = 2131624191;
                    i2 = 2131750207;
                } else {
                    i = 2131624190;
                    i2 = 2131750206;
                }
                b0.P(i, ue6.M0(i2, null)).j();
                claVar.d.h = Boolean.valueOf(z7);
                if (claVar.I >= 0) {
                    ConnectionsManager.getInstance(i3).cancelRequest(claVar.I, true);
                    claVar.I = -1;
                }
                TL_stars.toggleChatStarGiftNotifications togglechatstargiftnotifications = new TL_stars.toggleChatStarGiftNotifications();
                togglechatstargiftnotifications.peer = fg7.s1(i3).j1(claVar.c);
                togglechatstargiftnotifications.enabled = z7;
                ConnectionsManager.getInstance(i3).sendRequest(togglechatstargiftnotifications, new bp7(claVar, eVar2, (byte) 16));
                return;
            case 14:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj2;
                ((m8) obj).d(true);
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((ay9) saveToGallerySettingsActivity.s.get(i3)).c.d);
                bundle.putInt("type", saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                return;
            case 15:
                k24 k24Var = (k24) obj;
                i6a i6aVar = ((h5a) obj2).c;
                if (!k24Var.e && !dgc.h(i6aVar.W).p()) {
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        Q.showDialog(new op8(i6aVar.d1, i6aVar.getContext(), i6aVar.W, 11, false));
                        return;
                    }
                    return;
                }
                int i9 = 0;
                while (true) {
                    f5a f5aVar = i6aVar.i0;
                    if (i9 < f5aVar.getChildCount()) {
                        if ((f5aVar.getChildAt(i9) instanceof m5a) && (S = RecyclerView.S((view2 = f5aVar.getChildAt(i9)))) >= 0 && i6aVar.z0.get(S) == i3) {
                            num = Integer.valueOf(S);
                        } else {
                            i9++;
                        }
                    } else {
                        num = null;
                        view2 = null;
                    }
                }
                if (num != null) {
                    i6aVar.h(num.intValue(), view2);
                }
                tz3.z0(null, k24Var.b, false, null, null);
                i6aVar.C0.add(Long.valueOf(k24Var.b.id));
                i6aVar.B(true, true, true);
                return;
            case 16:
                qma qmaVar = (qma) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                foa foaVar = qmaVar.f;
                e eVar3 = foaVar.y1;
                eVar3.finishPreviewFragment();
                chat.left = false;
                qmaVar.E(false);
                qmaVar.s(i3);
                if (qmaVar.d.isEmpty()) {
                    foaVar.N1(true);
                    foaVar.y();
                }
                eVar3.getNotificationCenter().k(203, Long.valueOf(-foaVar.m1));
                eVar3.getMessagesController().k(chat.id, eVar3.getUserConfig().f(), null, eVar3, false, new vba(qmaVar, chat, (byte) 11), null);
                return;
            case 17:
                sqa sqaVar = (sqa) obj;
                lqa lqaVar = ((rqa) obj2).a;
                if (sqaVar.t()) {
                    d6 d6Var = lqaVar.k0;
                    if (d6Var == null || d6Var.a()) {
                        sqaVar.U(null, null);
                        return;
                    }
                    return;
                } else if (sqaVar.D0) {
                    lqaVar.setSearchItem(sqaVar);
                    lqaVar.V(true, true);
                    return;
                } else {
                    d6 d6Var2 = lqaVar.k0;
                    if (d6Var2 != null) {
                        d6Var2.b(i3);
                        return;
                    }
                    return;
                }
            case 18:
                y01.u((Context) obj2, "https://" + fg7.s1(i3).N2 + "/nft/" + ((TL_stars.TL_starGiftUnique) obj).slug);
                return;
            case 19:
                ((u65) obj2).run();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                return;
            case 20:
                cec cecVar = (cec) obj2;
                cecVar.e.a(true, true);
                fg7.s1(i3).R1().f(false, (ArrayList) obj, new uq0(cecVar, i3, (byte) 5));
                return;
            case 21:
                ((lm9) obj).a(Integer.valueOf(i3));
                ((yvc) obj2).setSelected(i3);
                return;
            case 22:
                ((v0d) obj2).a(i3, ((u0d) obj).h);
                return;
            case 23:
                o51 o51Var = (o51) obj2;
                yx0 yx0Var = (yx0) obj;
                if (!o51Var.R) {
                    dn2 dn2Var = c2d.d;
                    if (dn2Var != null && ((byte[]) dn2Var.f) != null) {
                        o51Var.setLoading(true);
                        TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
                        tL_messages_requestUrlAuth.flags |= 4;
                        tL_messages_requestUrlAuth.url = "https://web.telegram.org/";
                        int i10 = this.b;
                        ConnectionsManager.getInstance(i10).sendRequestTyped(tL_messages_requestUrlAuth, new hc((byte) 0), new d75(o51Var, yx0Var, i10, view, dn2Var));
                        return;
                    }
                    zd4.b("wear-auth: login pressed with no session/key");
                    return;
                }
                return;
            default:
                wja.m0 = i3;
                SharedPreferences.Editor edit = fg7.e1().edit();
                edit.putInt("searchEngineType", wja.m0);
                edit.apply();
                ((xpb) ((View) obj2)).w(w0a.a().a, true);
                ((Dialog) ((AtomicReference) obj).get()).dismiss();
                return;
        }
    }

    public zd(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public zd(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}

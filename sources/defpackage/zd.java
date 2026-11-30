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
        this.a = (byte) 23;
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
                ((cs7) obj2).setValue(i3);
                ((wd) obj).run();
                return;
            case 1:
                kj1 kj1Var = (kj1) obj2;
                k4b k4bVar = (k4b) obj;
                zi1 zi1Var = kj1Var.G0;
                if (view.isEnabled() && !zi1Var.R && !kj1Var.A0.R) {
                    int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
                    if (kj1Var.B0 > currentTime) {
                        kj1Var.P0 = e31.b0(k4bVar).Q(2131624289, 36, gl.T2(sc6.a0(null, null, 2131752925, at0.w0(kj1Var.B0 - currentTime)))).j();
                        return;
                    } else if (kj1Var.N0 < ce7.s1(i3).l4.y2.f()) {
                        e31.b0(k4bVar).M(kj1Var.getContext().getResources().getDrawable(2131232778).mutate(), gl.O2(sc6.G((int) ce7.s1(i3).l4.y2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new qi1(kj1Var, i3, (byte) 1), null)).j();
                        return;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        ri1 ri1Var = new ri1(kj1Var, twoStepVerificationActivity, (byte) 2);
                        twoStepVerificationActivity.a0 = (byte) 1;
                        twoStepVerificationActivity.c0 = ri1Var;
                        zi1Var.setLoading(true);
                        twoStepVerificationActivity.w0(new si1(kj1Var, k4bVar, twoStepVerificationActivity, (byte) 2));
                        return;
                    }
                }
                return;
            case 2:
                cv1 cv1Var = (cv1) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                if (cv1Var.m1 != null && cv1Var.getParentActivity() != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(i3);
                    return;
                }
                return;
            case 3:
                cv1 cv1Var2 = (cv1) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (cv1Var2.v5 != null && i3 < arrayList.size()) {
                    cv1Var2.Ta(((Integer) arrayList.get(i3)).intValue());
                    return;
                }
                return;
            case 4:
                ((ww4) obj2).c(new yd((hqc) obj, i3, (byte) 23));
                return;
            case 5:
                m42 m42Var = (m42) obj2;
                kqb kqbVar = (kqb) obj;
                gv5 I = gv5.I(m42Var, kqbVar, m42Var.y);
                I.b0 = true;
                I.b(2131232052, sc6.M0(2131742780, null), new ig7(m42Var, i3, kqbVar, (byte) 15), false);
                I.b(2131231785, sc6.M0(2131742848, null), new f42(m42Var, (byte) 0), false);
                I.s = (short) 0;
                I.d0(0.0f, -gl.M(48.0f));
                I.c0();
                return;
            case 6:
                ve3 ve3Var = (ve3) obj2;
                ccc cccVar = (ccc) obj;
                if (ve3Var.Z0()) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ve3Var.getContext());
                    String M0 = sc6.M0(2131743366, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M0;
                    hdVar.U = sc6.M0(2131743365, null);
                    alertDialog$Builder.j(sc6.M0(2131747550, null), null);
                    hdVar.show();
                    return;
                }
                if (i3 <= 0) {
                    z4 = true;
                }
                TLRPC.TL_chatBannedRights tL_chatBannedRights = ve3Var.r2;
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
                ve3Var.d1();
                cccVar.O(true);
                return;
            case 7:
                ((dk3) obj2).U3(i3, (gv5) obj);
                return;
            case 8:
                yi5 yi5Var = (yi5) obj2;
                yi5Var.n = i3;
                yi5Var.b.e(false, view.getLeft());
                yi5Var.c.e(false, view.getRight());
                ((lg7) obj).a(i3);
                yi5Var.invalidate();
                return;
            case 9:
                ((kk6) obj2).m0(i3, (gv5) obj);
                return;
            case 10:
                boolean[] zArr = (boolean[]) obj2;
                r49[] r49VarArr = (r49[]) obj;
                if (i3 == 1) {
                    z = true;
                } else {
                    z = false;
                }
                zArr[0] = z;
                for (int i4 = 0; i4 < 2; i4++) {
                    r49 r49Var = r49VarArr[i4];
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
                    r49Var.c.a(z3, true);
                }
                return;
            case 11:
                mx7 mx7Var = (mx7) obj2;
                mx7Var.a(i3);
                mx7Var.b.w().i(i3 - 1, true);
                mx7Var.b.s((w01) obj);
                return;
            case 12:
                p98 p98Var = (p98) obj2;
                ViewGroup viewGroup = (ViewGroup) obj;
                ArrayList arrayList2 = p98Var.G1;
                e eVar = p98Var.s1;
                int i5 = p98Var.z1;
                if (i3 >= i5 && i3 < p98Var.A1) {
                    flVar = (fl) arrayList2.get(i3 - i5);
                } else {
                    int i6 = p98Var.B1;
                    if (i3 >= i6 && i3 < p98Var.C1) {
                        flVar = (fl) p98Var.F1.get(i3 - i6);
                    } else {
                        flVar = null;
                    }
                }
                if (flVar != null) {
                    if (p98Var.D1) {
                        int i7 = flVar.c;
                        if (i7 == 0) {
                            try {
                                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + flVar.c(false)));
                                intent.addFlags(268435456);
                                eVar.getParentActivity().startActivityForResult(intent, 500);
                                return;
                            } catch (Exception e) {
                                yc4.g(e, true);
                                return;
                            }
                        } else if (i7 == 1) {
                            n01.u(eVar.getParentActivity(), "mailto:" + flVar.c(false));
                            return;
                        } else if (i7 == 3) {
                            String c = flVar.c(false);
                            if (!c.startsWith("http")) {
                                c = "http://".concat(c);
                            }
                            n01.u(eVar.getParentActivity(), c);
                            return;
                        } else {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(eVar.getParentActivity());
                            alertDialog$Builder2.e(new CharSequence[]{sc6.M0(2131751724, null)}, new nh(p98Var, flVar, (byte) 8));
                            alertDialog$Builder2.o();
                            return;
                        }
                    }
                    flVar.d = !flVar.d;
                    if (i3 >= p98Var.z1 && i3 < p98Var.A1) {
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
                        p98Var.r1.setEnabled(z4);
                        p98Var.E0();
                    }
                    ((n98) viewGroup).setChecked(flVar.d);
                    return;
                }
                return;
            case 13:
                pia piaVar = (pia) obj2;
                e eVar2 = (e) obj;
                xg2 xg2Var = piaVar.G;
                xg2Var.a(!xg2Var.a.q, true);
                boolean z7 = xg2Var.a.q;
                e31 b0 = e31.b0(eVar2);
                if (z7) {
                    i = 2131624191;
                    i2 = 2131750207;
                } else {
                    i = 2131624190;
                    i2 = 2131750206;
                }
                b0.P(i, sc6.M0(i2, null)).j();
                piaVar.d.h = Boolean.valueOf(z7);
                if (piaVar.I >= 0) {
                    ConnectionsManager.getInstance(i3).cancelRequest(piaVar.I, true);
                    piaVar.I = -1;
                }
                TL_stars.toggleChatStarGiftNotifications togglechatstargiftnotifications = new TL_stars.toggleChatStarGiftNotifications();
                togglechatstargiftnotifications.peer = ce7.s1(i3).j1(piaVar.c);
                togglechatstargiftnotifications.enabled = z7;
                ConnectionsManager.getInstance(i3).sendRequest(togglechatstargiftnotifications, new zm7(piaVar, eVar2, (byte) 16));
                return;
            case 14:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj2;
                ((m8) obj).d(true);
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((pv9) saveToGallerySettingsActivity.s.get(i3)).c.d);
                bundle.putInt("type", saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                return;
            case 15:
                l14 l14Var = (l14) obj;
                y3a y3aVar = ((x2a) obj2).c;
                if (!l14Var.e && !pdc.h(y3aVar.W).p()) {
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        Q.showDialog(new an8(y3aVar.d1, y3aVar.getContext(), y3aVar.W, 11, false));
                        return;
                    }
                    return;
                }
                int i9 = 0;
                while (true) {
                    v2a v2aVar = y3aVar.i0;
                    if (i9 < v2aVar.getChildCount()) {
                        if ((v2aVar.getChildAt(i9) instanceof c3a) && (S = RecyclerView.S((view2 = v2aVar.getChildAt(i9)))) >= 0 && y3aVar.z0.get(S) == i3) {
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
                    y3aVar.h(num.intValue(), view2);
                }
                uy3.F0(null, l14Var.b, false, null, null);
                y3aVar.C0.add(Long.valueOf(l14Var.b.id));
                y3aVar.B(true, true, true);
                return;
            case 16:
                eka ekaVar = (eka) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                sla slaVar = ekaVar.f;
                e eVar3 = slaVar.y1;
                eVar3.finishPreviewFragment();
                chat.left = false;
                ekaVar.E(false);
                ekaVar.s(i3);
                if (ekaVar.d.isEmpty()) {
                    slaVar.N1(true);
                    slaVar.y();
                }
                eVar3.getNotificationCenter().k(204, Long.valueOf(-slaVar.m1));
                eVar3.getMessagesController().k(chat.id, eVar3.getUserConfig().f(), null, eVar3, false, new x9a(ekaVar, chat, (byte) 9), null);
                return;
            case 17:
                n01.u((Context) obj2, "https://" + ce7.s1(i3).N2 + "/nft/" + ((TL_stars.TL_starGiftUnique) obj).slug);
                return;
            case 18:
                ((u45) obj2).run();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                return;
            case 19:
                obc obcVar = (obc) obj2;
                obcVar.e.a(true, true);
                ce7.s1(i3).R1().f(false, (ArrayList) obj, new jq0(obcVar, i3, (byte) 5));
                return;
            case 20:
                ((ak9) obj).a(Integer.valueOf(i3));
                ((jtc) obj2).setSelected(i3);
                return;
            case 21:
                ((zxc) obj2).a(i3, ((yxc) obj).h);
                return;
            case 22:
                d51 d51Var = (d51) obj2;
                nx0 nx0Var = (nx0) obj;
                if (!d51Var.R) {
                    jm2 jm2Var = izc.d;
                    if (jm2Var != null && ((byte[]) jm2Var.f) != null) {
                        d51Var.setLoading(true);
                        TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
                        tL_messages_requestUrlAuth.flags |= 4;
                        tL_messages_requestUrlAuth.url = "https://web.telegram.org/";
                        int i10 = this.b;
                        ConnectionsManager.getInstance(i10).sendRequestTyped(tL_messages_requestUrlAuth, new hc((byte) 0), new d55(d51Var, nx0Var, i10, view, jm2Var));
                        return;
                    }
                    yc4.b("wear-auth: login pressed with no session/key");
                    return;
                }
                return;
            default:
                kha.m0 = i3;
                SharedPreferences.Editor edit = ce7.e1().edit();
                edit.putInt("searchEngineType", kha.m0);
                edit.apply();
                ((hnb) ((View) obj2)).w(ly9.a().a, true);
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

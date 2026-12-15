package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.camera.CameraSessionWrapper;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ContactsActivity;
public final class x81 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public x81(r43 r43Var, uo9 uo9Var, o61 o61Var) {
        this.a = (byte) 24;
        this.b = uo9Var;
    }

    @Override
    public final void onClick(View view) {
        CameraSessionWrapper cameraSession;
        int i;
        gr5 gr5Var;
        gr5 gr5Var2;
        byte b = this.a;
        int i2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                a91 a91Var = (a91) obj;
                switch (a91Var.f) {
                    case 0:
                        ((b91) a91Var.h).r.G.c(null, (o81) a91Var.getTag(), true);
                        return;
                    default:
                        ((g91) a91Var.h).n.G.c(null, (o81) a91Var.getTag(), true);
                        return;
                }
            case 1:
                ((ql7) obj).run();
                return;
            case 2:
                hb9 hb9Var = (hb9) ((sp0) obj).e;
                if (!hb9Var.b()) {
                    hb9Var.setProgress(0.0f);
                    hb9Var.d();
                    return;
                }
                return;
            case 3:
                zb1 zb1Var = (zb1) obj;
                CameraView cameraView = zb1Var.d;
                if (cameraView != null && (cameraSession = cameraView.getCameraSession()) != null) {
                    ShapeDrawable shapeDrawable = (ShapeDrawable) zb1Var.w.getBackground();
                    AnimatorSet animatorSet = zb1Var.x;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        zb1Var.x = null;
                    }
                    zb1Var.x = new AnimatorSet();
                    ro roVar = to.e;
                    if (zb1Var.w.getTag() == null) {
                        i = 68;
                    } else {
                        i = 34;
                    }
                    ObjectAnimator ofInt = ObjectAnimator.ofInt(shapeDrawable, roVar, i);
                    ofInt.addUpdateListener(new sb1(zb1Var, (byte) 1));
                    zb1Var.x.playTogether(ofInt);
                    zb1Var.x.setDuration(200L);
                    zb1Var.x.setInterpolator(f73.f);
                    zb1Var.x.addListener(new o91(zb1Var, (byte) 1));
                    zb1Var.x.start();
                    Object tag = zb1Var.w.getTag();
                    ImageView imageView = zb1Var.w;
                    if (tag == null) {
                        imageView.setTag(1);
                        cameraSession.setCurrentFlashMode("torch");
                        return;
                    }
                    imageView.setTag(null);
                    cameraSession.setCurrentFlashMode("off");
                    return;
                }
                return;
            case 4:
                dd1 dd1Var = (dd1) obj;
                xc1 xc1Var = dd1Var.f;
                xc1Var.l();
                xc1Var.m(true);
                vc1 vc1Var = dd1Var.d0;
                bm.r(vc1Var);
                vc1Var.run();
                return;
            case 5:
                hd1 hd1Var = (hd1) obj;
                mj7.e1().edit().putInt("aihintshown", 3).apply();
                b1 b1Var = new b1(hd1Var.getContext(), new s83());
                b1Var.k1(hd1Var.f.getText());
                b1Var.a2 = new ah2(hd1Var, (byte) 12);
                b1Var.i1(0L, true, new k12(hd1Var, (byte) 2));
                b1Var.show();
                return;
            case 6:
                ((nlb) obj).B();
                return;
            case 7:
                ((cg7) obj).run();
                return;
            case 8:
                ((ij1) obj).B0();
                return;
            case 9:
                gw1 gw1Var = ((wr1) obj).b;
                gw1Var.j0.p();
                o51 o51Var = gw1Var.Y1;
                if (o51Var != null) {
                    o51Var.U0(0, null);
                }
                gw1Var.ja();
                return;
            case 10:
                gw1 gw1Var2 = ((qv1) obj).a;
                gr5Var = ((e) gw1Var2).parentLayout;
                if (gr5Var != null) {
                    gr5Var2 = ((e) gw1Var2).parentLayout;
                    ((ActionBarLayout) gr5Var2).o();
                    return;
                }
                return;
            case 11:
                int i3 = ChatActivityEnterView.U7;
                ((jx1) obj).a(Boolean.TRUE, 0, 0);
                return;
            case 12:
                ((i62) obj).K.U(null, null);
                return;
            case 13:
                q92 q92Var = (q92) obj;
                q92Var.X(true, 0, 0, 0L, false);
                cd7 cd7Var = q92Var.l0;
                if (cd7Var != null) {
                    cd7Var.f(true);
                    q92Var.l0 = null;
                    return;
                }
                return;
            case 14:
                zb2 zb2Var = (zb2) obj;
                zb2Var.x.setProgress(0.0f);
                zb2Var.x.d();
                return;
            case 15:
                ((wf2) obj).e.p0(true);
                return;
            case 16:
                jl2 jl2Var = (jl2) obj;
                if (!jl2Var.q1) {
                    int i4 = jl2Var.p1;
                    if (i4 != jl2Var.o1) {
                        jl2Var.q1 = true;
                        int i5 = 70;
                        if (i4 == 3) {
                            i2 = 2678400;
                        } else if (i4 == 2) {
                            i2 = 604800;
                        } else if (i4 == 1) {
                            i2 = 86400;
                        } else {
                            i5 = 71;
                        }
                        int i6 = i5;
                        ih1 ih1Var = jl2Var.r1.a;
                        mj7 messagesController = ih1Var.getMessagesController();
                        TLRPC.Chat chat = ih1Var.f;
                        messagesController.W4(i2, -chat.id);
                        TLRPC.ChatFull N0 = ih1Var.getMessagesController().N0(chat.id);
                        if (N0 != null) {
                            ih1Var.x.k(-chat.id, i6, null, Integer.valueOf(N0.ttl_period), null, null);
                        }
                    }
                    if (jl2Var.q1) {
                        bm.g3(new pe2(jl2Var, (byte) 7), 200L);
                        return;
                    } else {
                        jl2Var.dismiss();
                        return;
                    }
                }
                return;
            case 17:
                ((fp2) obj).dismiss();
                return;
            case 18:
                iq2 iq2Var = (iq2) obj;
                TLRPC.Chat chat2 = iq2Var.J;
                if (chat2 != null && !chat2.title.equals(((gu0) iq2Var.r.b).getText().toString())) {
                    iq2Var.getMessagesController().A(iq2Var.J.id, ((gu0) iq2Var.r.b).getText().toString(), new dq2(iq2Var, (byte) 1));
                }
                TLRPC.Chat chat3 = iq2Var.J;
                if (chat3 != null && iq2Var.n != iq2Var.h) {
                    if (chat3.default_banned_rights == null) {
                        chat3.default_banned_rights = new TLRPC.TL_chatBannedRights();
                    }
                    iq2Var.J.default_banned_rights.manage_linked_peers = !iq2Var.n;
                    iq2Var.getMessagesController().V4(iq2Var.c, iq2Var.J.default_banned_rights, false, iq2Var);
                }
                iq2Var.finishFragment();
                return;
            case 19:
                ((jq2) obj).dismiss();
                return;
            case 20:
                ((cr2) obj).n.j1.E(0);
                return;
            case 21:
                ir2 ir2Var = ((dr2) obj).r;
                if (!bf2.w(27, ir2Var.l1)) {
                    ir2Var.dismiss();
                    return;
                }
                o61 o61Var = ir2Var.n1;
                if (!o61Var.R) {
                    o61Var.setLoading(true);
                    mj7 s1 = mj7.s1(ir2Var.a);
                    wq2 wq2Var = new wq2(ir2Var, (byte) 2);
                    TLRPC.TL_channels_getAdminedPublicChannels tL_channels_getAdminedPublicChannels = new TLRPC.TL_channels_getAdminedPublicChannels();
                    tL_channels_getAdminedPublicChannels.for_community_peer = true;
                    s1.getConnectionsManager().sendRequestTyped(tL_channels_getAdminedPublicChannels, new tc((byte) 0), new xg2(s1, wq2Var, (byte) 27));
                    return;
                }
                return;
            case 22:
                ((ContactsActivity) obj).m0();
                return;
            case 23:
                ((i33) obj).run();
                return;
            case 24:
                uo9 uo9Var = (uo9) obj;
                vjb vjbVar = (vjb) uo9Var.b;
                vjbVar.a0.w1 = true;
                ((r43[]) uo9Var.c)[0].dismiss();
                vjbVar.h(true);
                return;
            case 25:
                z73 z73Var = (z73) obj;
                if (z73Var.k) {
                    z73Var.d();
                    return;
                }
                return;
            case 26:
                cvb cvbVar = ((cvb[]) obj)[0];
                cvbVar.setChecked(!cvbVar.e.h);
                return;
            case 27:
                ((vy0) ((ckd) obj).a).w0.run();
                return;
            case 28:
                qs9.n(3, (e) obj);
                return;
            default:
                ((hh3) obj).Y0(true);
                return;
        }
    }

    public x81(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}

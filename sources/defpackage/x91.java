package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.camera.CameraSessionWrapper;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_channels_getAdminedPublicChannels;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ContactsActivity;
public final class x91 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public x91(w63 w63Var, ut9 ut9Var, d81 d81Var) {
        this.a = (byte) 25;
        this.b = ut9Var;
    }

    @Override
    public final void onClick(View view) {
        CameraSessionWrapper cameraSession;
        int i;
        dx5 dx5Var;
        dx5 dx5Var2;
        byte b = this.a;
        int i2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ba1 ba1Var = (ba1) ((z91) obj).f;
                ba1Var.P = !ba1Var.P;
                ba1Var.I0(true);
                ba1Var.G0();
                return;
            case 1:
                pa1 pa1Var = (pa1) obj;
                switch (pa1Var.f) {
                    case 0:
                        ((qa1) pa1Var.h).r.J.h(null, (ea1) pa1Var.getTag(), true);
                        return;
                    default:
                        ((va1) pa1Var.h).n.J.h(null, (ea1) pa1Var.getTag(), true);
                        return;
                }
            case 2:
                ((gs7) obj).run();
                return;
            case 3:
                yi9 yi9Var = (yi9) ((hr0) obj).e;
                if (!yi9Var.b()) {
                    yi9Var.setProgress(0.0f);
                    yi9Var.d();
                    return;
                }
                return;
            case 4:
                nd1 nd1Var = (nd1) obj;
                CameraView cameraView = nd1Var.d;
                if (cameraView != null && (cameraSession = cameraView.getCameraSession()) != null) {
                    ShapeDrawable shapeDrawable = (ShapeDrawable) nd1Var.w.getBackground();
                    AnimatorSet animatorSet = nd1Var.x;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        nd1Var.x = null;
                    }
                    nd1Var.x = new AnimatorSet();
                    sp spVar = up.e;
                    if (nd1Var.w.getTag() == null) {
                        i = 68;
                    } else {
                        i = 34;
                    }
                    ObjectAnimator ofInt = ObjectAnimator.ofInt(shapeDrawable, spVar, i);
                    ofInt.addUpdateListener(new gd1(nd1Var, (byte) 1));
                    nd1Var.x.playTogether(ofInt);
                    nd1Var.x.setDuration(200L);
                    nd1Var.x.setInterpolator(k93.f);
                    nd1Var.x.addListener(new p01(nd1Var, (byte) 3));
                    nd1Var.x.start();
                    Object tag = nd1Var.w.getTag();
                    ImageView imageView = nd1Var.w;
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
            case 5:
                re1 re1Var = (re1) obj;
                le1 le1Var = re1Var.f;
                le1Var.l();
                le1Var.m(true);
                je1 je1Var = re1Var.g0;
                cn.r(je1Var);
                je1Var.run();
                return;
            case 6:
                ve1 ve1Var = (ve1) obj;
                cq7.g1().edit().putInt("aihintshown", 3).apply();
                a1 a1Var = new a1(ve1Var.getContext(), new ab3());
                a1Var.l1(ve1Var.f.getText());
                a1Var.d2 = new fj2(ve1Var, (byte) 11);
                a1Var.j1(0L, true, new h32(ve1Var, (byte) 2));
                a1Var.show();
                return;
            case 7:
                ((kub) obj).B();
                return;
            case 8:
                ((xl7) obj).run();
                return;
            case 9:
                ((yk1) obj).I0();
                return;
            case 10:
                wx1 wx1Var = ((mt1) obj).b;
                wx1Var.n0.p();
                d71 d71Var = wx1Var.c2;
                if (d71Var != null) {
                    d71Var.U0(0, null);
                }
                wx1Var.ua();
                return;
            case 11:
                wx1 wx1Var2 = ((gx1) obj).a;
                dx5Var = ((e) wx1Var2).parentLayout;
                if (dx5Var != null) {
                    dx5Var2 = ((e) wx1Var2).parentLayout;
                    ((ActionBarLayout) dx5Var2).p();
                    return;
                }
                return;
            case 12:
                float f = ChatActivityEnterView.s9;
                ((dz1) obj).a(Boolean.TRUE, 0, 0);
                return;
            case 13:
                ((f82) obj).N.U(null, null);
                return;
            case 14:
                ob2 ob2Var = (ob2) obj;
                ob2Var.W(true, 0, 0, 0L, false);
                qj7 qj7Var = ob2Var.o0;
                if (qj7Var != null) {
                    qj7Var.f(true);
                    ob2Var.o0 = null;
                    return;
                }
                return;
            case 15:
                ce2 ce2Var = (ce2) obj;
                ce2Var.w.setProgress(0.0f);
                ce2Var.w.d();
                return;
            case 16:
                ((ai2) obj).e.w0(true);
                return;
            case 17:
                nn2 nn2Var = (nn2) obj;
                if (!nn2Var.t1) {
                    int i3 = nn2Var.s1;
                    if (i3 != nn2Var.r1) {
                        nn2Var.t1 = true;
                        int i4 = 70;
                        if (i3 == 3) {
                            i2 = 2678400;
                        } else if (i3 == 2) {
                            i2 = 604800;
                        } else if (i3 == 1) {
                            i2 = 86400;
                        } else {
                            i4 = 71;
                        }
                        int i5 = i4;
                        yi1 yi1Var = nn2Var.u1.a;
                        cq7 messagesController = yi1Var.getMessagesController();
                        TLRPC.Chat chat = yi1Var.f;
                        messagesController.b5(i2, -chat.id);
                        TLRPC.ChatFull P0 = yi1Var.getMessagesController().P0(chat.id);
                        if (P0 != null) {
                            yi1Var.x.k(-chat.id, i5, null, Integer.valueOf(P0.ttl_period), null, null);
                        }
                    }
                    if (nn2Var.t1) {
                        cn.h3(new dd2(nn2Var, (byte) 9), 200L);
                        return;
                    } else {
                        nn2Var.dismiss();
                        return;
                    }
                }
                return;
            case 18:
                ((kr2) obj).dismiss();
                return;
            case 19:
                os2 os2Var = (os2) obj;
                TLRPC.Chat chat2 = os2Var.M;
                if (chat2 != null && !chat2.title.equals(((ad) os2Var.r.b).getText().toString())) {
                    os2Var.getMessagesController().A(os2Var.M.id, ((ad) os2Var.r.b).getText().toString(), new js2(os2Var, (byte) 1));
                }
                TLRPC.Chat chat3 = os2Var.M;
                if (chat3 != null && os2Var.n != os2Var.h) {
                    if (chat3.default_banned_rights == null) {
                        chat3.default_banned_rights = new TLRPC.TL_chatBannedRights();
                    }
                    os2Var.M.default_banned_rights.manage_linked_peers = !os2Var.n;
                    os2Var.getMessagesController().a5(os2Var.c, os2Var.M.default_banned_rights, false, os2Var);
                }
                os2Var.finishFragment();
                return;
            case 20:
                ((ps2) obj).dismiss();
                return;
            case 21:
                ((it2) obj).n.m1.E(0);
                return;
            case 22:
                ot2 ot2Var = ((jt2) obj).r;
                if (!fh2.w(27, ot2Var.o1)) {
                    ot2Var.dismiss();
                    return;
                }
                d81 d81Var = ot2Var.q1;
                if (!d81Var.U) {
                    d81Var.setLoading(true);
                    cq7 w1 = cq7.w1(ot2Var.a);
                    dt2 dt2Var = new dt2(ot2Var, (byte) 2);
                    TLMethod_channels_getAdminedPublicChannels tLMethod_channels_getAdminedPublicChannels = new TLMethod_channels_getAdminedPublicChannels();
                    tLMethod_channels_getAdminedPublicChannels.for_community_peer = true;
                    w1.getConnectionsManager().sendRequestTyped(tLMethod_channels_getAdminedPublicChannels, new oc((byte) 0), new cj2(w1, dt2Var, (byte) 29));
                    return;
                }
                return;
            case 23:
                ((ContactsActivity) obj).s0();
                return;
            case 24:
                ((n53) obj).run();
                return;
            case 25:
                ut9 ut9Var = (ut9) obj;
                ssb ssbVar = (ssb) ut9Var.b;
                ssbVar.d0.z1 = true;
                ((w63[]) ut9Var.c)[0].dismiss();
                ssbVar.h(true);
                return;
            case 26:
                ea3 ea3Var = (ea3) obj;
                if (ea3Var.k) {
                    ea3Var.d();
                    return;
                }
                return;
            case 27:
                a4c a4cVar = ((a4c[]) obj)[0];
                a4cVar.setChecked(!a4cVar.e.h);
                return;
            case 28:
                ((h01) ((wvd) obj).b).z0.run();
                return;
            default:
                bxb.s(3, (e) obj);
                return;
        }
    }

    public x91(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}

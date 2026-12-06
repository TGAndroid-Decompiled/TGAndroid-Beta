package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.r;
public final class xb8 implements e02 {
    public final dd8 a;

    public xb8(dd8 dd8Var) {
        this.a = dd8Var;
    }

    @Override
    public final vv1 D() {
        return null;
    }

    @Override
    public final int I0() {
        return this.a.getHeight();
    }

    @Override
    public final TL_stories.StoryItem K0() {
        return this.a.o1.a;
    }

    @Override
    public final boolean L0(long j) {
        dd8 dd8Var = this.a;
        cd8 cd8Var = dd8Var.o1;
        TL_stories.StoryItem storyItem = cd8Var.a;
        if (storyItem != null && (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream)) {
            TL_phone.saveDefaultSendAs savedefaultsendas = new TL_phone.saveDefaultSendAs();
            savedefaultsendas.call = ((TLRPC.TL_messageMediaVideoStream) cd8Var.a.media).call;
            savedefaultsendas.send_as = qh7.s1(dd8Var.c2).j1(j);
            ConnectionsManager.getInstance(dd8Var.c2).sendRequest(savedefaultsendas, null);
            ne6 ne6Var = dd8Var.j0.B0;
            if (ne6Var != null) {
                TLRPC.Peer y1 = qh7.s1(dd8Var.c2).y1(j);
                TLRPC.GroupCall groupCall = ne6Var.s;
                if (groupCall != null) {
                    groupCall.flags = TLObject.setFlag(groupCall.flags, 2097152, true);
                    ne6Var.s.default_send_as = y1;
                }
            }
            dd8Var.b0(true);
            dd8Var.B1.F2(true);
            dd8Var.B1.Q(true);
            dd8Var.W0(false);
        }
        return true;
    }

    @Override
    public final void O1() {
        String str;
        int i;
        dd8 dd8Var = this.a;
        if (dd8Var.e1) {
            dd8Var.S0();
            return;
        }
        if (dd8Var.w2 == null) {
            vk5 vk5Var = new vk5(9, dd8Var.b0, dd8Var.getContext(), false);
            dd8Var.w2 = vk5Var;
            vk5Var.setVisibility(8);
            dd8Var.addView(dd8Var.w2, n0f.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        int i2 = (dd8Var.b1 > 0L ? 1 : (dd8Var.b1 == 0L ? 0 : -1));
        int i3 = dd8Var.c2;
        if (i2 >= 0) {
            str = ijc.k(qh7.s1(i3).X1(Long.valueOf(dd8Var.b1)), true);
        } else {
            TLRPC.Chat M0 = qh7.s1(i3).M0(Long.valueOf(-dd8Var.b1));
            if (M0 != null) {
                str = M0.title;
            } else {
                str = "";
            }
        }
        vk5 vk5Var2 = dd8Var.w2;
        if (dd8Var.B1.d1) {
            i = 2131743191;
        } else {
            i = 2131743114;
        }
        vk5Var2.setText(ul.U2(fg6.a0(null, null, i, str)));
        dd8Var.w2.c(dd8Var.B1.getAudioVideoButtonContainer());
    }

    @Override
    public final boolean Q0() {
        iw9 iw9Var;
        r rVar = this.a.j2;
        if (rVar != null && (iw9Var = rVar.S) != null) {
            int i = iw9Var.a;
            if (i == 4 || i == 5 || i == 6) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void R1(int i, int i2, int i3, long j, long j2, boolean z) {
        dd8 dd8Var = this.a;
        boolean z2 = false;
        if (dd8Var.j2 == null && CameraView.isCameraAllowed()) {
            dd8Var.j2 = new r(dd8Var.getContext(), new fc8(dd8Var), dd8Var.b0, false);
            dd8Var.addView(dd8Var.j2, Math.min(dd8Var.indexOfChild(dd8Var.B1.getRecordCircle()), dd8Var.indexOfChild(dd8Var.B1.D2)), n0f.e(-1, -1, 51));
        }
        r rVar = dd8Var.j2;
        if (rVar != null) {
            if (i == 0) {
                rVar.v();
            } else if (i != 1 && i != 3 && i != 4) {
                if (i != 2) {
                    if (i != 5) {
                        return;
                    }
                } else {
                    z2 = true;
                }
                rVar.f(z2);
            } else {
                rVar.u(i, i2, i3, j, j2, z);
            }
        }
    }

    @Override
    public final void T0(CharSequence charSequence, boolean z, boolean z2) {
        dd8 dd8Var = this.a;
        if (dd8Var.D2 == null) {
            yb8 yb8Var = new yb8(dd8Var, dd8Var.getContext(), dd8Var.b1, dd8Var.j0.f, dd8Var.b0);
            dd8Var.D2 = yb8Var;
            yb8Var.p(new zb8(dd8Var));
            dd8Var.addView(dd8Var.D2, n0f.e(-1, -1, 83));
        }
        if (dd8Var.D2.getAdapter() != null) {
            dd8Var.D2.setDialogId(dd8Var.b1);
            boolean z3 = dd8Var.o1.f;
            yb8 yb8Var2 = dd8Var.D2;
            if (z3) {
                g67 adapter = yb8Var2.getAdapter();
                if (adapter.k0 == 0 && adapter.v0 == 0 && adapter.u0 == 0 && adapter.F0 == 0) {
                    adapter.x0 = null;
                    adapter.G = null;
                    ArrayList arrayList = adapter.B0;
                    if (arrayList != null) {
                        arrayList.clear();
                    }
                    ArrayList arrayList2 = adapter.S;
                    if (arrayList2 != null) {
                        arrayList2.clear();
                    }
                    adapter.U = null;
                    adapter.V = null;
                    ArrayList arrayList3 = adapter.y;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    ArrayList arrayList4 = adapter.J;
                    if (arrayList4 != null) {
                        arrayList4.clear();
                    }
                    ArrayList arrayList5 = adapter.K;
                    if (arrayList5 != null) {
                        arrayList5.clear();
                    }
                    ArrayList arrayList6 = adapter.N;
                    if (arrayList6 != null) {
                        arrayList6.clear();
                    }
                    ArrayList arrayList7 = adapter.O;
                    if (arrayList7 != null) {
                        arrayList7.clear();
                    }
                    adapter.f();
                }
            } else {
                g67 adapter2 = yb8Var2.getAdapter();
                qh7.s1(dd8Var.c2).X1(Long.valueOf(dd8Var.b1));
                TLRPC.Chat M0 = qh7.s1(dd8Var.c2).M0(Long.valueOf(-dd8Var.b1));
                adapter2.getClass();
                adapter2.m0 = M0;
                dd8Var.D2.getAdapter().U(charSequence, dd8Var.B1.getCursorPosition(), null, false, false);
            }
        }
        dd8Var.invalidate();
    }

    @Override
    public final void U0() {
        r rVar = this.a.j2;
        if (rVar != null) {
            rVar.y();
        }
    }

    @Override
    public final boolean V0() {
        TLRPC.User X1;
        dd8 dd8Var = this.a;
        if (dd8Var.b1 >= 0 && (X1 = qh7.s1(dd8Var.c2).X1(Long.valueOf(dd8Var.b1))) != null && !ijc.D(X1) && !X1.bot) {
            return true;
        }
        return false;
    }

    @Override
    public final void Y0() {
        this.a.B0();
    }

    @Override
    public final void b1() {
        this.a.requestLayout();
    }

    @Override
    public final void b2() {
        this.a.D0();
    }

    @Override
    public final boolean e() {
        return false;
    }

    @Override
    public final boolean e0() {
        return true;
    }

    @Override
    public final boolean g1() {
        return false;
    }

    @Override
    public final int i() {
        return 0;
    }

    @Override
    public final TLRPC.Peer j() {
        ne6 ne6Var;
        boolean z;
        dkb dkbVar = this.a.j0;
        if (dkbVar != null && (ne6Var = dkbVar.B0) != null) {
            TLRPC.GroupCall groupCall = ne6Var.s;
            if (groupCall == null) {
                z = false;
            } else {
                z = !groupCall.messages_enabled;
            }
            if (!z) {
                return ne6Var.l();
            }
            return null;
        }
        return null;
    }

    @Override
    public final void v(CharSequence charSequence, boolean z, int i, int i2, long j) {
        boolean z2;
        dd8 dd8Var = this.a;
        if (dd8Var.g2) {
            ul.f3(new bu(this, j, (byte) 23), 200L);
            return;
        }
        if (j <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        dd8Var.U(z2);
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers w() {
        ne6 ne6Var;
        boolean z;
        dd8 dd8Var = this.a;
        if (dd8Var.o1.f) {
            dkb dkbVar = dd8Var.j0;
            if (dkbVar != null && (ne6Var = dkbVar.B0) != null) {
                TLRPC.GroupCall groupCall = ne6Var.s;
                if (groupCall == null) {
                    z = false;
                } else {
                    z = !groupCall.messages_enabled;
                }
                if (z) {
                    return null;
                }
            }
            return dd8Var.n3;
        }
        return null;
    }

    @Override
    public final void x(float f, int i) {
        r rVar = this.a.j2;
        if (rVar != null) {
            rVar.h(f, i);
        }
    }

    @Override
    public final void B(boolean z) {
    }

    @Override
    public final void C() {
    }

    @Override
    public final void C0(int i) {
    }

    @Override
    public final void G1() {
    }

    @Override
    public final void N1(int i) {
    }

    @Override
    public final void P1(boolean z) {
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void W1() {
    }

    @Override
    public final void Y1() {
    }

    @Override
    public final void Z0() {
    }

    @Override
    public final void c() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void f1(CharSequence charSequence) {
    }

    @Override
    public final void h0() {
    }

    @Override
    public final void k1() {
    }

    @Override
    public final void l() {
    }

    @Override
    public final void n(float f) {
    }

    @Override
    public final void o(boolean z) {
    }

    @Override
    public final void o0() {
    }

    @Override
    public final void p() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void s1() {
    }

    @Override
    public final void y() {
    }

    @Override
    public final void y0() {
    }

    @Override
    public final void d1(View view, CharSequence charSequence, boolean z) {
    }
}

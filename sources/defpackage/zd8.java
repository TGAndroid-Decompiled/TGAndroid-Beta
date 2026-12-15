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
public final class zd8 implements e02 {
    public final ff8 a;

    public zd8(ff8 ff8Var) {
        this.a = ff8Var;
    }

    @Override
    public final vv1 A() {
        return null;
    }

    @Override
    public final void B0() {
        r rVar = this.a.k2;
        if (rVar != null) {
            rVar.y();
        }
    }

    @Override
    public final void C1() {
        this.a.D0();
    }

    @Override
    public final boolean E0() {
        TLRPC.User X1;
        ff8 ff8Var = this.a;
        if (ff8Var.c1 >= 0 && (X1 = mj7.s1(ff8Var.d2).X1(Long.valueOf(ff8Var.c1))) != null && !tlc.D(X1) && !X1.bot) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean I() {
        return true;
    }

    @Override
    public final void L0() {
        this.a.B0();
    }

    @Override
    public final void P0() {
        this.a.requestLayout();
    }

    @Override
    public final boolean U0() {
        return false;
    }

    @Override
    public final boolean e() {
        return false;
    }

    @Override
    public final int f() {
        return 0;
    }

    @Override
    public final TLRPC.Peer g() {
        qg6 qg6Var;
        boolean z;
        qmb qmbVar = this.a.k0;
        if (qmbVar != null && (qg6Var = qmbVar.B0) != null) {
            TLRPC.GroupCall groupCall = qg6Var.s;
            if (groupCall == null) {
                z = false;
            } else {
                z = !groupCall.messages_enabled;
            }
            if (!z) {
                return qg6Var.l();
            }
            return null;
        }
        return null;
    }

    @Override
    public final void m1() {
        String str;
        int i;
        ff8 ff8Var = this.a;
        if (ff8Var.f1) {
            ff8Var.S0();
            return;
        }
        if (ff8Var.x2 == null) {
            wm5 wm5Var = new wm5(9, ff8Var.c0, ff8Var.getContext(), false);
            ff8Var.x2 = wm5Var;
            wm5Var.setVisibility(8);
            ff8Var.addView(ff8Var.x2, j3f.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        int i2 = (ff8Var.c1 > 0L ? 1 : (ff8Var.c1 == 0L ? 0 : -1));
        int i3 = ff8Var.d2;
        if (i2 >= 0) {
            str = tlc.k(mj7.s1(i3).X1(Long.valueOf(ff8Var.c1)), true);
        } else {
            TLRPC.Chat M0 = mj7.s1(i3).M0(Long.valueOf(-ff8Var.c1));
            if (M0 != null) {
                str = M0.title;
            } else {
                str = "";
            }
        }
        wm5 wm5Var2 = ff8Var.x2;
        if (ff8Var.C1.d1) {
            i = 2131743152;
        } else {
            i = 2131743075;
        }
        wm5Var2.setText(bm.V2(ii6.a0(null, null, i, str)));
        ff8Var.x2.c(ff8Var.C1.getAudioVideoButtonContainer());
    }

    @Override
    public final void p(CharSequence charSequence, boolean z, int i, int i2, long j) {
        boolean z2;
        ff8 ff8Var = this.a;
        if (ff8Var.h2) {
            bm.g3(new hu(this, j, (byte) 23), 200L);
            return;
        }
        if (j <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        ff8Var.U(z2);
    }

    @Override
    public final int p0() {
        return this.a.getHeight();
    }

    @Override
    public final TL_stories.StoryItem q0() {
        return this.a.p1.a;
    }

    @Override
    public final void r1(int i, int i2, int i3, long j, long j2, boolean z) {
        ff8 ff8Var = this.a;
        boolean z2 = false;
        if (ff8Var.k2 == null && CameraView.isCameraAllowed()) {
            ff8Var.k2 = new r(ff8Var.getContext(), new he8(ff8Var), ff8Var.c0, false);
            ff8Var.addView(ff8Var.k2, Math.min(ff8Var.indexOfChild(ff8Var.C1.getRecordCircle()), ff8Var.indexOfChild(ff8Var.C1.D2)), j3f.e(-1, -1, 51));
        }
        r rVar = ff8Var.k2;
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
    public final TLRPC.TL_channels_sendAsPeers s() {
        qg6 qg6Var;
        boolean z;
        ff8 ff8Var = this.a;
        if (ff8Var.p1.f) {
            qmb qmbVar = ff8Var.k0;
            if (qmbVar != null && (qg6Var = qmbVar.B0) != null) {
                TLRPC.GroupCall groupCall = qg6Var.s;
                if (groupCall == null) {
                    z = false;
                } else {
                    z = !groupCall.messages_enabled;
                }
                if (z) {
                    return null;
                }
            }
            return ff8Var.o3;
        }
        return null;
    }

    @Override
    public final boolean s0(long j) {
        ff8 ff8Var = this.a;
        ef8 ef8Var = ff8Var.p1;
        TL_stories.StoryItem storyItem = ef8Var.a;
        if (storyItem != null && (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream)) {
            TL_phone.saveDefaultSendAs savedefaultsendas = new TL_phone.saveDefaultSendAs();
            savedefaultsendas.call = ((TLRPC.TL_messageMediaVideoStream) ef8Var.a.media).call;
            savedefaultsendas.send_as = mj7.s1(ff8Var.d2).j1(j);
            ConnectionsManager.getInstance(ff8Var.d2).sendRequest(savedefaultsendas, null);
            qg6 qg6Var = ff8Var.k0.B0;
            if (qg6Var != null) {
                TLRPC.Peer y1 = mj7.s1(ff8Var.d2).y1(j);
                TLRPC.GroupCall groupCall = qg6Var.s;
                if (groupCall != null) {
                    groupCall.flags = TLObject.setFlag(groupCall.flags, 2097152, true);
                    qg6Var.s.default_send_as = y1;
                }
            }
            ff8Var.b0(true);
            ff8Var.C1.F2(true);
            ff8Var.C1.Q(true);
            ff8Var.W0(false);
        }
        return true;
    }

    @Override
    public final void v(float f, int i) {
        r rVar = this.a.k2;
        if (rVar != null) {
            rVar.h(f, i);
        }
    }

    @Override
    public final boolean v0() {
        fy9 fy9Var;
        r rVar = this.a.k2;
        if (rVar != null && (fy9Var = rVar.S) != null) {
            int i = fy9Var.a;
            if (i == 4 || i == 5 || i == 6) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void w0(CharSequence charSequence, boolean z, boolean z2) {
        ff8 ff8Var = this.a;
        if (ff8Var.E2 == null) {
            ae8 ae8Var = new ae8(ff8Var, ff8Var.getContext(), ff8Var.c1, ff8Var.k0.f, ff8Var.c0);
            ff8Var.E2 = ae8Var;
            ae8Var.p(new be8(ff8Var));
            ff8Var.addView(ff8Var.E2, j3f.e(-1, -1, 83));
        }
        if (ff8Var.E2.getAdapter() != null) {
            ff8Var.E2.setDialogId(ff8Var.c1);
            boolean z3 = ff8Var.p1.f;
            ae8 ae8Var2 = ff8Var.E2;
            if (z3) {
                x77 adapter = ae8Var2.getAdapter();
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
                x77 adapter2 = ae8Var2.getAdapter();
                mj7.s1(ff8Var.d2).X1(Long.valueOf(ff8Var.c1));
                TLRPC.Chat M0 = mj7.s1(ff8Var.d2).M0(Long.valueOf(-ff8Var.c1));
                adapter2.getClass();
                adapter2.m0 = M0;
                ff8Var.E2.getAdapter().U(charSequence, ff8Var.C1.getCursorPosition(), null, false, false);
            }
        }
        ff8Var.invalidate();
    }

    @Override
    public final void F() {
    }

    @Override
    public final void L() {
    }

    @Override
    public final void O0() {
    }

    @Override
    public final void S() {
    }

    @Override
    public final void T0(CharSequence charSequence) {
    }

    @Override
    public final void V() {
    }

    @Override
    public final void V0() {
    }

    @Override
    public final void Y0() {
    }

    @Override
    public final void c() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void h() {
    }

    @Override
    public final void i1() {
    }

    @Override
    public final void j(float f) {
    }

    @Override
    public final void k(boolean z) {
    }

    @Override
    public final void l() {
    }

    @Override
    public final void l1(int i) {
    }

    @Override
    public final void m0(int i) {
    }

    @Override
    public final void o() {
    }

    @Override
    public final void q1(boolean z) {
    }

    @Override
    public final void u1() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void x1() {
    }

    @Override
    public final void y(boolean z) {
    }

    @Override
    public final void z() {
    }

    @Override
    public final void S0(View view, CharSequence charSequence, boolean z) {
    }
}

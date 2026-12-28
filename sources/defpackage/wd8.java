package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.s;
public final class wd8 implements yz1 {
    public final bf8 a;

    public wd8(bf8 bf8Var) {
        this.a = bf8Var;
    }

    @Override
    public final void B0() {
        this.a.requestLayout();
    }

    @Override
    public final pv1 D() {
        return null;
    }

    @Override
    public final boolean I0() {
        return false;
    }

    @Override
    public final boolean M() {
        return true;
    }

    @Override
    public final void Q0() {
        String str;
        int i;
        bf8 bf8Var = this.a;
        if (bf8Var.i1) {
            bf8Var.S0();
            return;
        }
        if (bf8Var.A2 == null) {
            zm5 zm5Var = new zm5(9, bf8Var.f0, bf8Var.getContext(), false);
            bf8Var.A2 = zm5Var;
            zm5Var.setVisibility(8);
            bf8Var.addView(bf8Var.A2, nqh.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        int i2 = (bf8Var.f1 > 0L ? 1 : (bf8Var.f1 == 0L ? 0 : -1));
        int i3 = bf8Var.g2;
        if (i2 >= 0) {
            str = n6f.k(gj7.w1(i3).b2(Long.valueOf(bf8Var.f1)), true);
        } else {
            tub O0 = gj7.w1(i3).O0(Long.valueOf(-bf8Var.f1));
            if (O0 != null) {
                str = O0.title;
            } else {
                str = "";
            }
        }
        zm5 zm5Var2 = bf8Var.A2;
        if (bf8Var.F1.g1) {
            i = 2131743043;
        } else {
            i = 2131742966;
        }
        zm5Var2.setText(nm.X2(ki6.a0(null, null, i, str)));
        bf8Var.A2.c(bf8Var.F1.getAudioVideoButtonContainer());
    }

    @Override
    public final boolean d() {
        return false;
    }

    @Override
    public final int f() {
        return 0;
    }

    @Override
    public final cic g() {
        sg6 sg6Var;
        boolean z;
        qkb qkbVar = this.a.n0;
        if (qkbVar != null && (sg6Var = qkbVar.E0) != null) {
            a1c a1cVar = sg6Var.s;
            if (a1cVar == null) {
                z = false;
            } else {
                z = !a1cVar.messages_enabled;
            }
            if (!z) {
                return sg6Var.l();
            }
            return null;
        }
        return null;
    }

    @Override
    public final int g0() {
        return this.a.getHeight();
    }

    @Override
    public final void h1(int i, int i2, int i3, long j, long j2, boolean z) {
        bf8 bf8Var = this.a;
        boolean z2 = false;
        if (bf8Var.n2 == null && CameraView.isCameraAllowed()) {
            bf8Var.n2 = new s(bf8Var.getContext(), new ee8(bf8Var), bf8Var.f0, false);
            bf8Var.addView(bf8Var.n2, Math.min(bf8Var.indexOfChild(bf8Var.F1.getRecordCircle()), bf8Var.indexOfChild(bf8Var.F1.G2)), nqh.e(-1, -1, 51));
        }
        s sVar = bf8Var.n2;
        if (sVar != null) {
            if (i == 0) {
                sVar.O();
            } else if (i != 1 && i != 3 && i != 4) {
                if (i != 2) {
                    if (i != 5) {
                        return;
                    }
                } else {
                    z2 = true;
                }
                sVar.l(z2);
            } else {
                sVar.K(i, i2, i3, j, j2, z);
            }
        }
    }

    @Override
    public final TL_stories.StoryItem j0() {
        return this.a.s1.a;
    }

    @Override
    public final boolean l0(long j) {
        bf8 bf8Var = this.a;
        af8 af8Var = bf8Var.s1;
        TL_stories.StoryItem storyItem = af8Var.a;
        if (storyItem != null && (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream)) {
            ?? tLMethod = new TLMethod();
            tLMethod.call = ((TLRPC.TL_messageMediaVideoStream) af8Var.a.media).call;
            tLMethod.send_as = gj7.w1(bf8Var.g2).n1(j);
            ConnectionsManager.getInstance(bf8Var.g2).sendRequest(tLMethod, null);
            sg6 sg6Var = bf8Var.n0.E0;
            if (sg6Var != null) {
                cic C1 = gj7.w1(bf8Var.g2).C1(j);
                a1c a1cVar = sg6Var.s;
                if (a1cVar != null) {
                    a1cVar.flags = TLObject.setFlag(a1cVar.flags, 2097152, true);
                    sg6Var.s.default_send_as = C1;
                }
            }
            bf8Var.b0(true);
            bf8Var.F1.O2(true);
            bf8Var.F1.Q(true);
            bf8Var.W0(false);
        }
        return true;
    }

    @Override
    public final void o(CharSequence charSequence, boolean z, int i, int i2, long j) {
        boolean z2;
        bf8 bf8Var = this.a;
        if (bf8Var.k2) {
            nm.i3(new tu(this, j, (byte) 23), 200L);
            return;
        }
        if (j <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        bf8Var.U(z2);
    }

    @Override
    public final boolean o0() {
        s sVar = this.a.n2;
        if (sVar != null && sVar.z()) {
            return true;
        }
        return false;
    }

    @Override
    public final void p0(CharSequence charSequence, boolean z, boolean z2) {
        bf8 bf8Var = this.a;
        if (bf8Var.H2 == null) {
            xd8 xd8Var = new xd8(bf8Var, bf8Var.getContext(), bf8Var.f1, bf8Var.n0.f, bf8Var.f0);
            bf8Var.H2 = xd8Var;
            xd8Var.p(new yd8(bf8Var));
            bf8Var.addView(bf8Var.H2, nqh.e(-1, -1, 83));
        }
        if (bf8Var.H2.getAdapter() != null) {
            bf8Var.H2.setDialogId(bf8Var.f1);
            boolean z3 = bf8Var.s1.f;
            xd8 xd8Var2 = bf8Var.H2;
            if (z3) {
                x77 adapter = xd8Var2.getAdapter();
                if (adapter.n0 == 0 && adapter.y0 == 0 && adapter.x0 == 0 && adapter.I0 == 0) {
                    adapter.A0 = null;
                    adapter.J = null;
                    ArrayList arrayList = adapter.E0;
                    if (arrayList != null) {
                        arrayList.clear();
                    }
                    ArrayList arrayList2 = adapter.V;
                    if (arrayList2 != null) {
                        arrayList2.clear();
                    }
                    adapter.X = null;
                    adapter.Y = null;
                    ArrayList arrayList3 = adapter.y;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    ArrayList arrayList4 = adapter.M;
                    if (arrayList4 != null) {
                        arrayList4.clear();
                    }
                    ArrayList arrayList5 = adapter.N;
                    if (arrayList5 != null) {
                        arrayList5.clear();
                    }
                    ArrayList arrayList6 = adapter.Q;
                    if (arrayList6 != null) {
                        arrayList6.clear();
                    }
                    ArrayList arrayList7 = adapter.R;
                    if (arrayList7 != null) {
                        arrayList7.clear();
                    }
                    adapter.f();
                }
            } else {
                x77 adapter2 = xd8Var2.getAdapter();
                gj7.w1(bf8Var.g2).b2(Long.valueOf(bf8Var.f1));
                tub O0 = gj7.w1(bf8Var.g2).O0(Long.valueOf(-bf8Var.f1));
                adapter2.getClass();
                adapter2.p0 = O0;
                bf8Var.H2.getAdapter().U(charSequence, bf8Var.F1.getCursorPosition(), null, false, false);
            }
        }
        bf8Var.invalidate();
    }

    @Override
    public final o6d q() {
        sg6 sg6Var;
        boolean z;
        bf8 bf8Var = this.a;
        if (bf8Var.s1.f) {
            qkb qkbVar = bf8Var.n0;
            if (qkbVar != null && (sg6Var = qkbVar.E0) != null) {
                a1c a1cVar = sg6Var.s;
                if (a1cVar == null) {
                    z = false;
                } else {
                    z = !a1cVar.messages_enabled;
                }
                if (z) {
                    return null;
                }
            }
            return bf8Var.r3;
        }
        return null;
    }

    @Override
    public final void q0() {
        s sVar = this.a.n2;
        if (sVar != null) {
            sVar.Z();
        }
    }

    @Override
    public final boolean u0() {
        qzc b2;
        bf8 bf8Var = this.a;
        if (bf8Var.f1 >= 0 && (b2 = gj7.w1(bf8Var.g2).b2(Long.valueOf(bf8Var.f1))) != null && !n6f.D(b2) && !b2.bot) {
            return true;
        }
        return false;
    }

    @Override
    public final void u1() {
        this.a.D0();
    }

    @Override
    public final void v(float f, int i) {
        s sVar = this.a.n2;
        if (sVar != null) {
            sVar.n(f, i);
        }
    }

    @Override
    public final void z0() {
        this.a.B0();
    }

    @Override
    public final void A0() {
    }

    @Override
    public final void B() {
    }

    @Override
    public final void G() {
    }

    @Override
    public final void J0() {
    }

    @Override
    public final void K0() {
    }

    @Override
    public final void N0() {
    }

    @Override
    public final void S() {
    }

    @Override
    public final void U() {
    }

    @Override
    public final void V() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void b() {
    }

    @Override
    public final void h() {
    }

    @Override
    public final void l() {
    }

    @Override
    public final void l1() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void r1() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void F0(CharSequence charSequence) {
    }

    @Override
    public final void O0(int i) {
    }

    @Override
    public final void R0(boolean z) {
    }

    @Override
    public final void a0(int i) {
    }

    @Override
    public final void i(float f) {
    }

    @Override
    public final void k(boolean z) {
    }

    @Override
    public final void y(boolean z) {
    }

    @Override
    public final void D0(View view, CharSequence charSequence, boolean z) {
    }
}

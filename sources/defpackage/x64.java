package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class x64 extends s74 {
    public final e I0;
    public final boolean J0;
    public final j94 K0;

    public x64(j94 j94Var, Context context, krd krdVar, e eVar, boolean z) {
        super(j94Var, context, krdVar);
        this.K0 = j94Var;
        this.I0 = eVar;
        this.J0 = z;
    }

    @Override
    public final void j() {
        y64 y64Var = this.K0.G0;
        if (y64Var != null) {
            y64Var.invalidate();
        }
    }

    @Override
    public final void o(int i, int i2) {
        j94 j94Var = this.K0;
        u04 u04Var = j94Var.i2;
        int i3 = j94Var.I1;
        int i4 = i - i3;
        int i5 = i2 - i3;
        int i6 = j94Var.g1;
        q57 e0 = q57.e0(i6);
        ArrayList arrayList = j94Var.h1;
        arrayList.add(i5, (TLRPC.TL_messages_stickerSet) arrayList.remove(i4));
        Collections.sort(e0.u0(0), new c21(this, (byte) 4));
        ArrayList arrayList2 = j94Var.H2;
        if (arrayList2 != null) {
            arrayList2.clear();
            j94Var.H2.addAll(arrayList);
        }
        j94Var.B();
        an.r(u04Var);
        an.i3(u04Var, 1500L);
        q57 e02 = q57.e0(i6);
        e02.b0[0] = q57.t(e02.K[0]);
        t9d t9dVar = new t9d();
        t9dVar.masks = false;
        t9dVar.emojis = false;
        for (int i7 = j94Var.i0; i7 < arrayList.size(); i7 = kuf.f(i7, 1, ((TLRPC.TL_messages_stickerSet) arrayList.get(i7)).set.id, t9dVar.order)) {
        }
        ConnectionsManager.getInstance(i6).sendRequest(t9dVar, new cj2((byte) 0));
        e38.f(i6).k(e38.z0, 0, Boolean.TRUE);
        j94Var.X(true);
        if (pxa.V) {
            pxa.P();
            e eVar = this.I0;
            if (eVar != null) {
                x51.b0(eVar).L(2131624018, qo6.M0(2131751260, null), qo6.M0(2131751259, null), qo6.N0("Settings"), new qi0(eVar, (byte) 2)).j();
                return;
            }
            FrameLayout frameLayout = j94Var.r;
            if (frameLayout != null) {
                new x51(frameLayout, j94Var.d2).I(2131624018, qo6.M0(2131751260, null), qo6.M0(2131751259, null)).j();
            }
        }
    }

    @Override
    public final void p() {
        j94 j94Var = this.K0;
        j94Var.Y();
        y64 y64Var = j94Var.G0;
        if (y64Var != null) {
            y64Var.invalidate();
        }
        invalidate();
        k84 k84Var = j94Var.x1;
        if (k84Var != null) {
            k84Var.t();
        }
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            if (!this.J0) {
                this.K0.B0.invalidate();
            }
        }
    }
}

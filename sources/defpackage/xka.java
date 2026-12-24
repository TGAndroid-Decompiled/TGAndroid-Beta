package defpackage;

import android.view.View;
import java.util.HashMap;
public final class xka extends k11 implements f38 {
    public final df4 R1;
    public final f81 S1;
    public final mpb T1;
    public final HashMap U1;
    public final int V1;
    public int W1;
    public suc X1;

    public xka(org.telegram.ui.ActionBar.e r17, long r18, int r20, defpackage.g18 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xka.<init>(org.telegram.ui.ActionBar.e, long, int, g18):void");
    }

    @Override
    public final to9 C0(uo9 uo9Var) {
        suc sucVar = new suc(uo9Var, getContext(), this.a, 0, false, new mz8(this, (byte) 21), this.K0);
        this.X1 = sucVar;
        sucVar.r = false;
        return sucVar;
    }

    @Override
    public final CharSequence F0() {
        return xo6.M0(2131744248, null);
    }

    public final void U0() {
        int abs;
        df4 df4Var = this.R1;
        int K0 = df4Var.K0();
        if (K0 == -1) {
            abs = 0;
        } else {
            abs = Math.abs(df4Var.M0() - K0) + 1;
        }
        mpb mpbVar = this.T1;
        if (mpbVar != null) {
            int i = K0 + abs;
            int i2 = mpbVar.i();
            int i3 = this.V1;
            if (i > i2 - i3) {
                mpbVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean V0(int i, View view) {
        htc G;
        suc sucVar = this.X1;
        if (sucVar == null || i == 0 || (G = sucVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof fi7) {
            fi7 fi7Var = (fi7) obj;
            int i1 = fi7Var.i1();
            Integer valueOf = Integer.valueOf(i1);
            HashMap hashMap = this.U1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(i1));
                G.e = false;
                ((d2b) view).j(false, true);
            } else {
                hashMap.put(Integer.valueOf(i1), fi7Var.l);
                G.e = true;
                ((d2b) view).j(true, true);
            }
            f81 f81Var = this.S1;
            f81Var.setEnabled(!hashMap.isEmpty());
            f81Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.G5 && ((mpb) objArr[0]) == this.T1) {
            this.X1.O(false);
            U0();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.W1 = this.T1.o();
        j38.f(this.a).b(this, j38.G5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.T1.z(this.W1);
        j38.f(this.a).n(this, j38.G5);
    }
}

package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class zq2 extends k01 {
    public ksc R1;
    public boolean S1;
    public final FrameLayout T1;
    public final boolean U1;
    public final boolean V1;
    public int W1;

    public zq2(android.content.Context r17, org.telegram.tgnet.TLRPC.Chat r18, long r19, defpackage.yvc r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zq2.<init>(android.content.Context, org.telegram.tgnet.TLRPC$Chat, long, yvc):void");
    }

    @Override
    public final an9 B0(bn9 bn9Var) {
        ksc kscVar = new ksc(this.m1, getContext(), this.a, 0, false, new ob2(this, (byte) 7), this.K0);
        this.R1 = kscVar;
        kscVar.r = false;
        return kscVar;
    }

    @Override
    public final CharSequence E0() {
        int i;
        if (this.V1) {
            i = 2131751941;
        } else {
            i = 2131751936;
        }
        return on6.M0(i, null);
    }

    public final void T0(yvc yvcVar, boolean z, boolean z2) {
        int i;
        if (z2 && !z && !this.V1) {
            Context context = getContext();
            f6c f6cVar = this.K0;
            String M0 = on6.M0(2131751929, null);
            if (this.U1) {
                i = 2131751932;
            } else {
                i = 2131751931;
            }
            ek.M(context, f6cVar, M0, on6.M0(i, null), on6.M0(2131754479, null), new hm7(this, yvcVar, z, (byte) 16)).show();
            return;
        }
        yvcVar.a(Boolean.valueOf(z));
        dismiss();
    }

    public final void U0(boolean z) {
        boolean z2;
        if (this.S1 != z) {
            this.S1 = z;
            bn9 bn9Var = this.m1;
            View a1 = bn9Var.a1(this.W1 + 1);
            if (a1 instanceof hi9) {
                ((hi9) a1).a(!z);
                z2 = false;
            } else {
                z2 = true;
            }
            View a12 = bn9Var.a1(this.W1 + 2);
            if (a12 instanceof hi9) {
                ((hi9) a12).a(z);
            } else {
                z2 = true;
            }
            if (z2) {
                this.R1.O(true);
            }
        }
    }
}

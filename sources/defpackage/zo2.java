package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class zo2 extends lz0 {
    public kfc O1;
    public boolean P1;
    public final FrameLayout Q1;
    public final boolean R1;
    public final boolean S1;
    public int T1;

    public zo2(android.content.Context r17, org.telegram.tgnet.TLRPC.Chat r18, long r19, defpackage.pic r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zo2.<init>(android.content.Context, org.telegram.tgnet.TLRPC$Chat, long, pic):void");
    }

    @Override
    public final kc9 B0(lc9 lc9Var) {
        kfc kfcVar = new kfc(this.j1, getContext(), this.a, 0, false, new ba2(this, (byte) 7), this.H0);
        this.O1 = kfcVar;
        kfcVar.r = false;
        return kfcVar;
    }

    @Override
    public final CharSequence E0() {
        int i;
        if (this.S1) {
            i = 2131751939;
        } else {
            i = 2131751934;
        }
        return of6.M0(i, null);
    }

    public final void T0(pic picVar, boolean z, boolean z2) {
        int i;
        if (z2 && !z && !this.S1) {
            Context context = getContext();
            rtb rtbVar = this.H0;
            String M0 = of6.M0(2131751927, null);
            if (this.R1) {
                i = 2131751930;
            } else {
                i = 2131751929;
            }
            qj.M(context, rtbVar, M0, of6.M0(i, null), of6.M0(2131754479, null), new ce7(this, picVar, z, (byte) 15)).show();
            return;
        }
        picVar.a(Boolean.valueOf(z));
        dismiss();
    }

    public final void U0(boolean z) {
        boolean z2;
        if (this.P1 != z) {
            this.P1 = z;
            lc9 lc9Var = this.j1;
            View Y0 = lc9Var.Y0(this.T1 + 1);
            if (Y0 instanceof q79) {
                ((q79) Y0).a(!z);
                z2 = false;
            } else {
                z2 = true;
            }
            View Y02 = lc9Var.Y0(this.T1 + 2);
            if (Y02 instanceof q79) {
                ((q79) Y02).a(z);
            } else {
                z2 = true;
            }
            if (z2) {
                this.O1.O(true);
            }
        }
    }
}

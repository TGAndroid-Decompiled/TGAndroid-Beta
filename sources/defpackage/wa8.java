package defpackage;

import android.animation.AnimatorSet;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class wa8 extends nx0 {
    public static final int I1 = 0;
    public final int A1;
    public final int B1;
    public final int C1;
    public final boolean D1;
    public x22 E1;
    public final ArrayList F1;
    public final ArrayList G1;
    public final TLRPC.TL_userContact_old2 H1;
    public final yj3 l1;
    public final pa8 m1;
    public final LinearLayout n1;
    public final qa8 o1;
    public final View p1;
    public final View q1;
    public final TextView r1;
    public final e s1;
    public boolean t1;
    public final Paint u1;
    public int v1;
    public AnimatorSet w1;
    public AnimatorSet x1;
    public final int y1;
    public final int z1;

    public wa8(org.telegram.ui.ActionBar.e r19, defpackage.tv2 r20, org.telegram.tgnet.TLRPC.User r21, android.net.Uri r22, java.io.File r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, final defpackage.trb r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wa8.<init>(org.telegram.ui.ActionBar.e, tv2, org.telegram.tgnet.TLRPC$User, android.net.Uri, java.io.File, java.lang.String, java.lang.String, java.lang.String, trb):void");
    }

    @Override
    public final boolean D() {
        return false;
    }

    public final void E0() {
        TextView textView = this.r1;
        if (textView != null) {
            int v0 = xrb.v0(xrb.Ji, this.J0);
            if (!textView.isEnabled()) {
                v0 &= Integer.MAX_VALUE;
            }
            if (textView.getCurrentTextColor() != v0) {
                textView.setTextColor(v0);
            }
        }
    }

    public final void F0(boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wa8.F0(boolean):void");
    }

    @Override
    public final void onStart() {
        super.onStart();
        w21.a((FrameLayout) this.b, new oy((byte) 10));
    }

    @Override
    public final void onStop() {
        super.onStop();
        w21.h((FrameLayout) this.b);
    }

    @Override
    public final void q0() {
        super.q0();
        try {
            E0();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}

package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
public final class wz4 implements zz1 {
    public final TL_stars.TL_starGiftUnique a;
    public final zz4 b;

    public wz4(zz4 zz4Var, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = zz4Var;
        this.a = tL_starGiftUnique;
    }

    @Override
    public final int A0() {
        return 0;
    }

    @Override
    public final TL_stories.StoryItem E0() {
        return null;
    }

    @Override
    public final boolean F0(long j) {
        return false;
    }

    @Override
    public final boolean G0() {
        return false;
    }

    @Override
    public final void I0(CharSequence charSequence, boolean z, boolean z2) {
        a(charSequence);
    }

    @Override
    public final qv1 J() {
        return null;
    }

    @Override
    public final boolean S0() {
        return false;
    }

    public final void a(CharSequence charSequence) {
        int i;
        boolean z;
        zz4 zz4Var = this.b;
        vn vnVar = zz4Var.r1;
        zz4Var.h1.a(this.a, nic.h(zz4Var.a).e(), zz4Var.n1.getTextWithEntities(), ag6.M0(2131749682, null), true);
        int codePointCount = Character.codePointCount(charSequence, 0, charSequence.length());
        zz4Var.v1 = codePointCount;
        int i2 = zz4Var.u1;
        if (i2 > 0 && (i = i2 - codePointCount) <= 15) {
            if (i < -9999) {
                i = -9999;
            }
            String E = ag6.E(i, ',');
            if (vnVar.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            vnVar.c(E, z, true);
            if (vnVar.getVisibility() != 0) {
                vnVar.setVisibility(0);
                vnVar.setAlpha(0.0f);
                vnVar.setScaleX(0.5f);
                vnVar.setScaleY(0.5f);
            }
            vnVar.animate().setListener(null).cancel();
            vnVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
            if (i < 0) {
                jwb.U(vnVar, lvb.p7, zz4Var.H0);
                return;
            } else {
                jwb.U(vnVar, lvb.y6, zz4Var.H0);
                return;
            }
        }
        vnVar.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new sw4(this, (byte) 1));
    }

    @Override
    public final boolean b0() {
        return true;
    }

    @Override
    public final void c1(CharSequence charSequence) {
        a(charSequence);
    }

    @Override
    public final boolean d1() {
        return false;
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final int j() {
        return 0;
    }

    @Override
    public final TLRPC.Peer k() {
        return null;
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers x() {
        return null;
    }

    @Override
    public final void B() {
    }

    @Override
    public final void C(boolean z) {
    }

    @Override
    public final void C1(int i) {
    }

    @Override
    public final void D1() {
    }

    @Override
    public final void E1(boolean z) {
    }

    @Override
    public final void I() {
    }

    @Override
    public final void I1() {
    }

    @Override
    public final void L() {
    }

    @Override
    public final void M0() {
    }

    @Override
    public final void P1() {
    }

    @Override
    public final void R1() {
    }

    @Override
    public final void V0() {
    }

    @Override
    public final void W0() {
    }

    @Override
    public final void Y0() {
    }

    @Override
    public final void c() {
    }

    @Override
    public final void e() {
    }

    @Override
    public final void e0() {
    }

    @Override
    public final void e1() {
    }

    @Override
    public final void f0() {
    }

    @Override
    public final void h1() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void n(float f) {
    }

    @Override
    public final void o(boolean z) {
    }

    @Override
    public final void p0() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void v() {
    }

    @Override
    public final void y1() {
    }

    @Override
    public final void z0(int i) {
    }

    @Override
    public final void y(float f, int i) {
    }

    @Override
    public final void a1(View view, CharSequence charSequence, boolean z) {
    }

    @Override
    public final void w(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override
    public final void F1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}

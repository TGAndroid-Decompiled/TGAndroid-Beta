package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
public final class xx4 implements xz1 {
    public final TL_stars.TL_starGiftUnique a;
    public final ay4 b;

    public xx4(ay4 ay4Var, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = ay4Var;
        this.a = tL_starGiftUnique;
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
    public final boolean H0() {
        return false;
    }

    @Override
    public final ov1 J() {
        return null;
    }

    @Override
    public final void L0(CharSequence charSequence, boolean z, boolean z2) {
        b(charSequence);
    }

    @Override
    public final boolean S0() {
        return false;
    }

    @Override
    public final boolean V() {
        return true;
    }

    public final void b(CharSequence charSequence) {
        int i;
        boolean z;
        ay4 ay4Var = this.b;
        jo joVar = ay4Var.v1;
        ay4Var.l1.a(this.a, aec.h(ay4Var.a).e(), ay4Var.r1.getTextWithEntities(), nd6.M0(2131749658, null), true);
        int codePointCount = Character.codePointCount(charSequence, 0, charSequence.length());
        ay4Var.z1 = codePointCount;
        int i2 = ay4Var.y1;
        if (i2 > 0 && (i = i2 - codePointCount) <= 15) {
            if (i < -9999) {
                i = -9999;
            }
            String E = nd6.E(i, ',');
            if (joVar.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            joVar.c(E, z, true);
            if (joVar.getVisibility() != 0) {
                joVar.setVisibility(0);
                joVar.setAlpha(0.0f);
                joVar.setScaleX(0.5f);
                joVar.setScaleY(0.5f);
            }
            joVar.animate().setListener(null).cancel();
            joVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
            if (i < 0) {
                asb.U(joVar, brb.p7, ay4Var.J0);
                return;
            } else {
                asb.U(joVar, brb.y6, ay4Var.J0);
                return;
            }
        }
        joVar.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new wh2(this, (byte) 27));
    }

    @Override
    public final void c1(CharSequence charSequence) {
        b(charSequence);
    }

    @Override
    public final boolean d1() {
        return false;
    }

    @Override
    public final boolean g() {
        return false;
    }

    @Override
    public final int j() {
        return 0;
    }

    @Override
    public final TLRPC.Peer l() {
        return null;
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers x() {
        return null;
    }

    @Override
    public final int z0() {
        return 0;
    }

    @Override
    public final void B() {
    }

    @Override
    public final void B1() {
    }

    @Override
    public final void D1() {
    }

    @Override
    public final void I() {
    }

    @Override
    public final void O1() {
    }

    @Override
    public final void P1() {
    }

    @Override
    public final void R() {
    }

    @Override
    public final void R0() {
    }

    @Override
    public final void S1() {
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
    public final void a() {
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
    public final void m0() {
    }

    @Override
    public final void n() {
    }

    @Override
    public final void o1() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void v() {
    }

    @Override
    public final void C(boolean z) {
    }

    @Override
    public final void C1(int i) {
    }

    @Override
    public final void E1(boolean z) {
    }

    @Override
    public final void o(float f) {
    }

    @Override
    public final void p(boolean z) {
    }

    @Override
    public final void v0(int i) {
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
    public final void H1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}

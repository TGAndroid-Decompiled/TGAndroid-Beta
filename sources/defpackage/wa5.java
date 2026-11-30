package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class wa5 implements bq5 {
    public float a;
    public TLRPC.FileLocation b;
    public TLRPC.FileLocation c;
    public mp5 d;
    public final long e;
    public final lb5 f;

    public wa5(lb5 lb5Var, long j) {
        this.f = lb5Var;
        this.e = j;
    }

    @Override
    public final void G(float f) {
        this.f.l1.O(this.d, f);
        a(f);
    }

    @Override
    public final void T(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        hl.d3(new ai1(this, inputFile, inputFile2, videoSize, d, str, photoSize2, photoSize, (byte) 3));
    }

    public final void a(float f) {
        this.a = f;
        ua5 ua5Var = this.f.J1;
        if (ua5Var != null) {
            for (int i = 0; i < ua5Var.getChildCount(); i++) {
                View childAt = ua5Var.getChildAt(i);
                if (childAt instanceof be5) {
                    be5 be5Var = (be5) childAt;
                    if (be5Var.c()) {
                        xd5 xd5Var = be5Var.y;
                        xd5Var.setProgress(f);
                        if (f < 1.0f) {
                            hl.U3(xd5Var, true, 1.0f, true, true);
                        } else {
                            hl.U3(xd5Var, false, 1.0f, true, true);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final ng8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final boolean w() {
        return false;
    }

    @Override
    public final void S() {
    }

    @Override
    public final void N(boolean z, boolean z2) {
    }
}

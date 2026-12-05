package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class yc5 implements as5 {
    public float a;
    public TLRPC.FileLocation b;
    public TLRPC.FileLocation c;
    public lr5 d;
    public final long e;
    public final nd5 f;

    public yc5(nd5 nd5Var, long j) {
        this.f = nd5Var;
        this.e = j;
    }

    @Override
    public final void I(float f) {
        this.f.h1.O(this.d, f);
        a(f);
    }

    @Override
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        pl.e3(new zi1(this, inputFile, inputFile2, videoSize, d, str, photoSize2, photoSize, (byte) 3));
    }

    public final void a(float f) {
        this.a = f;
        vc5 vc5Var = this.f.F1;
        if (vc5Var != null) {
            for (int i = 0; i < vc5Var.getChildCount(); i++) {
                View childAt = vc5Var.getChildAt(i);
                if (childAt instanceof cg5) {
                    cg5 cg5Var = (cg5) childAt;
                    if (cg5Var.c()) {
                        yf5 yf5Var = cg5Var.y;
                        yf5Var.setProgress(f);
                        if (f < 1.0f) {
                            pl.V3(yf5Var, true, 1.0f, true, true);
                        } else {
                            pl.V3(yf5Var, false, 1.0f, true, true);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final pj8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final void U() {
    }

    @Override
    public final void P(boolean z, boolean z2) {
    }
}

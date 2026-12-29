package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class zf5 implements pu5 {
    public float a;
    public TLRPC.FileLocation b;
    public TLRPC.FileLocation c;
    public au5 d;
    public final long e;
    public final og5 f;

    public zf5(og5 og5Var, long j) {
        this.f = og5Var;
        this.e = j;
    }

    @Override
    public final boolean B() {
        return false;
    }

    @Override
    public final void N(float f) {
        this.f.k1.O(this.d, f);
        a(f);
    }

    public final void a(float f) {
        this.a = f;
        qx qxVar = this.f.I1;
        if (qxVar != null) {
            for (int i = 0; i < qxVar.getChildCount(); i++) {
                View childAt = qxVar.getChildAt(i);
                if (childAt instanceof ui5) {
                    ui5 ui5Var = (ui5) childAt;
                    if (ui5Var.c()) {
                        qi5 qi5Var = ui5Var.y;
                        qi5Var.setProgress(f);
                        if (f < 1.0f) {
                            nm.Y3(qi5Var, true, 1.0f, true, true);
                        } else {
                            nm.Y3(qi5Var, false, 1.0f, true, true);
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
    public final gn8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final void p(g6c g6cVar, g6c g6cVar2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        nm.h3(new lj1(this, g6cVar, g6cVar2, videoSize, d, str, photoSize2, photoSize));
    }

    @Override
    public final void c0() {
    }

    @Override
    public final void W(boolean z, boolean z2) {
    }
}

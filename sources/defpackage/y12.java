package defpackage;

import android.content.Context;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class y12 extends a22 {
    public TLRPC.User b;
    public TLRPC.TL_attachMenuBot c;
    public final j22 d;

    public y12(j22 j22Var, Context context) {
        super(context);
        this.d = j22Var;
        setWillNotDraw(false);
        setFocusable(true);
        setFocusableInTouchMode(true);
        ysb ysbVar = j22Var.a;
        k25 k25Var = new k25(context);
        k25Var.d = ysbVar;
        k25Var.U = true;
        TextView textView = k25Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        k25Var.b.setVisibility(8);
        k25Var.b(false);
        ne0 ne0Var = new ne0(context);
        k25Var.c = ne0Var;
        k25Var.addView(ne0Var, uxe.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        k25Var.x = ctb.v0(ctb.Tl, ysbVar);
        k25Var.s = ctb.v0(ctb.Rl, ysbVar);
        k25Var.w = ctb.v0(ctb.Sl, ysbVar);
        k25Var.a();
        this.a = k25Var;
        k25Var.getBackupImageView().a.h1 = new cn0((byte) 29);
        addView(this.a, uxe.c(-1.0f, -1));
    }

    public final void a(boolean z) {
        boolean z2;
        if (this.c != null && (-this.b.id) == this.d.f2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a.f(z2, z);
        r69 y = this.a.getBackupImageView().getImageReceiver().y();
        if (z) {
            if (z2 && y != null) {
                y.F(0);
                y.K(-1);
                y.O(false, 0.0f);
                y.start();
            }
        } else if (y != null) {
            y.stop();
            y.O(false, 0.0f);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
    }
}

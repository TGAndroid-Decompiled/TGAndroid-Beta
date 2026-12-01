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
        atb atbVar = j22Var.a;
        j25 j25Var = new j25(context);
        j25Var.d = atbVar;
        j25Var.U = true;
        TextView textView = j25Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        j25Var.b.setVisibility(8);
        j25Var.b(false);
        ne0 ne0Var = new ne0(context);
        j25Var.c = ne0Var;
        j25Var.addView(ne0Var, vxe.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        j25Var.x = etb.v0(etb.Tl, atbVar);
        j25Var.s = etb.v0(etb.Rl, atbVar);
        j25Var.w = etb.v0(etb.Sl, atbVar);
        j25Var.a();
        this.a = j25Var;
        j25Var.getBackupImageView().a.h1 = new cn0((byte) 29);
        addView(this.a, vxe.c(-1.0f, -1));
    }

    public final void a(boolean z) {
        boolean z2;
        if (this.c != null && (-this.b.id) == this.d.f2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a.f(z2, z);
        t69 y = this.a.getBackupImageView().getImageReceiver().y();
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

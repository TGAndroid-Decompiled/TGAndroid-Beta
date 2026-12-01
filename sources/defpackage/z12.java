package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class z12 extends a22 {
    public byte b;
    public final j22 c;

    public z12(j22 j22Var, Context context) {
        super(context);
        this.c = j22Var;
        setWillNotDraw(false);
        setFocusable(true);
        atb atbVar = j22Var.a;
        j25 j25Var = new j25(context);
        j25Var.d = atbVar;
        j25Var.R = true;
        j25Var.U = true;
        TextView textView = j25Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        j25Var.b(false);
        j25Var.b.setLayoutParams(vxe.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        j25Var.x = etb.v0(etb.Tl, atbVar);
        j25Var.s = etb.v0(etb.Rl, atbVar);
        j25Var.w = etb.v0(etb.Sl, atbVar);
        j25Var.a();
        this.a = j25Var;
        addView(j25Var, vxe.c(-1.0f, -1));
    }

    public final void a(int i, String str, i25 i25Var) {
        this.a.setText(str);
        this.a.setTabAnimation(i25Var);
        this.b = i;
    }

    public final void b(boolean z) {
        boolean z2;
        if (this.b == this.c.f2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a.f(z2, z);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        b(false);
    }
}

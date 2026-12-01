package defpackage;

import android.animation.ObjectAnimator;
import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class yb1 implements TextWatcher {
    public int a;
    public boolean b;
    public final dc1 c;

    public yb1(dc1 dc1Var) {
        this.c = dc1Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        String str;
        int i;
        boolean z;
        dc1 dc1Var = this.c;
        vb1 vb1Var = dc1Var.d0;
        hn hnVar = dc1Var.w;
        dc1Var.x = Character.codePointCount(editable, 0, editable.length());
        int captionLimit = dc1Var.getCaptionLimit();
        int i2 = dc1Var.x;
        if (i2 + 25 > captionLimit) {
            str = String.valueOf(captionLimit - i2);
        } else {
            str = null;
        }
        hnVar.a();
        hnVar.setText(str);
        if (dc1Var.x >= captionLimit) {
            i = -1280137;
        } else {
            i = -1;
        }
        hnVar.setTextColor(i);
        if (dc1Var.x > captionLimit && !yfc.h(dc1Var.V).p() && dc1Var.x < dc1Var.getCaptionPremiumLimit() && dc1Var.x > this.a && (dc1Var.e() || fg7.s1(dc1Var.V).M3())) {
            int i3 = -dc1Var.O;
            dc1Var.O = i3;
            gl.B3(i3, hnVar, null);
            jx0.APP_ERROR.a();
        }
        int i4 = dc1Var.x;
        this.a = i4;
        if (i4 > captionLimit) {
            z = true;
        } else {
            z = false;
        }
        if (z != this.b) {
            dc1Var.q(z);
        }
        this.b = z;
        if (!dc1Var.W) {
            gl.r(vb1Var);
            gl.e3(vb1Var, 1500L);
        }
        dc1Var.W = false;
        gl.d3(new gs0(this, (byte) 20));
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        dc1 dc1Var = this.c;
        ObjectAnimator objectAnimator = dc1Var.g0;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            return;
        }
        dc1Var.b0 = dc1Var.f.getEditText().getScrollY();
        dc1Var.a0 = true;
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        dc1 dc1Var = this.c;
        xb1 xb1Var = dc1Var.f;
        if (!xb1Var.getEditText().h) {
            if (dc1Var.N == null) {
                zb1 zb1Var = new zb1(dc1Var, dc1Var.getContext(), dc1Var.y, LaunchActivity.Q(), new d73(), (byte) 0);
                dc1Var.N = zb1Var;
                dc1Var.U = new im0(dc1Var.P, zb1Var, 0, false);
                dc1Var.N.p(new xl6(dc1Var, (byte) 14));
                wl0 wl0Var = dc1Var.h0;
                if (wl0Var != null) {
                    zb1 zb1Var2 = dc1Var.N;
                    ul0 c = wl0Var.c(zb1Var2, null, false);
                    c.q(ezd.i(dc1Var.a));
                    zb1Var2.setBackgroundDrawable(c);
                }
                dc1Var.b.addView(dc1Var.N, rxe.e(-1, -1, 83));
                dc1Var.w();
            }
            if (dc1Var.N.getAdapter() != null) {
                v47 adapter = dc1Var.N.getAdapter();
                fg7.s1(dc1Var.V).X1(Long.valueOf(dc1Var.y));
                TLRPC.Chat M0 = fg7.s1(dc1Var.V).M0(Long.valueOf(-dc1Var.y));
                adapter.getClass();
                adapter.m0 = M0;
                dc1Var.N.getAdapter().U(charSequence, xb1Var.getEditText().getSelectionStart(), null, false, false);
            }
        }
    }
}

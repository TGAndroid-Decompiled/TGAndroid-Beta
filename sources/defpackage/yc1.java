package defpackage;

import android.animation.ObjectAnimator;
import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class yc1 implements TextWatcher {
    public int a;
    public boolean b;
    public final dd1 c;

    public yc1(dd1 dd1Var) {
        this.c = dd1Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        String str;
        int i;
        boolean z;
        dd1 dd1Var = this.c;
        vc1 vc1Var = dd1Var.d0;
        jo joVar = dd1Var.w;
        dd1Var.x = Character.codePointCount(editable, 0, editable.length());
        int captionLimit = dd1Var.getCaptionLimit();
        int i2 = dd1Var.x;
        if (i2 + 25 > captionLimit) {
            str = String.valueOf(captionLimit - i2);
        } else {
            str = null;
        }
        joVar.a();
        joVar.setText(str);
        if (dd1Var.x >= captionLimit) {
            i = -1280137;
        } else {
            i = -1;
        }
        joVar.setTextColor(i);
        if (dd1Var.x > captionLimit && !wkc.h(dd1Var.V).p() && dd1Var.x < dd1Var.getCaptionPremiumLimit() && dd1Var.x > this.a && (dd1Var.e() || ij7.s1(dd1Var.V).N3())) {
            int i3 = -dd1Var.O;
            dd1Var.O = i3;
            bm.D3(i3, joVar, null);
            gy0.APP_ERROR.a();
        }
        int i4 = dd1Var.x;
        this.a = i4;
        if (i4 > captionLimit) {
            z = true;
        } else {
            z = false;
        }
        if (z != this.b) {
            dd1Var.q(z);
        }
        this.b = z;
        if (!dd1Var.W) {
            bm.r(vc1Var);
            bm.g3(vc1Var, 1500L);
        }
        dd1Var.W = false;
        bm.f3(new ct0(this, (byte) 21));
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        dd1 dd1Var = this.c;
        ObjectAnimator objectAnimator = dd1Var.g0;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            return;
        }
        dd1Var.b0 = dd1Var.f.getEditText().getScrollY();
        dd1Var.a0 = true;
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        dd1 dd1Var = this.c;
        xc1 xc1Var = dd1Var.f;
        if (!xc1Var.getEditText().h) {
            if (dd1Var.N == null) {
                zc1 zc1Var = new zc1(dd1Var, dd1Var.getContext(), dd1Var.y, LaunchActivity.Q(), new s83(), (byte) 0);
                dd1Var.N = zc1Var;
                dd1Var.U = new gn0(dd1Var.P, zc1Var, 0, false);
                dd1Var.N.p(new ui9(dd1Var));
                tm0 tm0Var = dd1Var.h0;
                if (tm0Var != null) {
                    zc1 zc1Var2 = dd1Var.N;
                    rm0 c = tm0Var.c(zc1Var2, null, false);
                    c.q(g4e.i(dd1Var.a));
                    zc1Var2.setBackgroundDrawable(c);
                }
                dd1Var.b.addView(dd1Var.N, x2f.e(-1, -1, 83));
                dd1Var.w();
            }
            if (dd1Var.N.getAdapter() != null) {
                t77 adapter = dd1Var.N.getAdapter();
                ij7.s1(dd1Var.V).X1(Long.valueOf(dd1Var.y));
                TLRPC.Chat M0 = ij7.s1(dd1Var.V).M0(Long.valueOf(-dd1Var.y));
                adapter.getClass();
                adapter.m0 = M0;
                dd1Var.N.getAdapter().U(charSequence, xc1Var.getEditText().getSelectionStart(), null, false, false);
            }
        }
    }
}

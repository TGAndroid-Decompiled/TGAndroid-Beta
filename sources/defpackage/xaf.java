package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;
public final class xaf extends d01 {
    public final waf R1;
    public f8f S1;
    public final gva T1;
    public final j65 U1;
    public boolean V1;

    public xaf(waf wafVar) {
        super(1, 0, wafVar.f, (Context) wafVar.a, false);
        this.R1 = wafVar;
        this.t1 = 0.3f;
        q0(yle.U6);
        nm.F2(this.n1);
        this.u1 = false;
        di0 di0Var = new di0(this.Y0, new tlb(this, (byte) 23));
        ch9 ch9Var = this.m1;
        int i = this.v0;
        ch9Var.setPadding(i, 0, i, nm.n);
        this.m1.setClipToPadding(false);
        this.m1.z1();
        this.m1.setOnScrollListener(new aua(this, (byte) 18));
        this.m1.addOnLayoutChangeListener(new fm1(this, (byte) 13));
        this.m1.setOnItemClickListener(new k0(this, wafVar, (byte) 24));
        gva gvaVar = new gva(wafVar.a, this.K0);
        this.T1 = gvaVar;
        gvaVar.setBackButtonImage(2131231249);
        gvaVar.setTitle(fj6.M0(2131750429, null));
        gvaVar.setActionBarMenuOnItemClick(new h8f(this, (byte) 3));
        di0Var.j((FrameLayout) this.b, this.m1, gvaVar, this.K0);
        int i2 = this.v0;
        nm.A3(gvaVar, i2, 0, i2, 0);
        j65 b = di0Var.b(gvaVar);
        this.U1 = b;
        gvaVar.setBackground(b);
        this.Y0.i(this.b);
        this.S1.O(false);
    }

    @Override
    public final bh9 C0(ch9 ch9Var) {
        f8f f8fVar = new f8f(ch9Var, getContext(), this.a, 0, false, new h9b(this, (byte) 13), this.K0);
        this.S1 = f8fVar;
        f8fVar.r = false;
        return f8fVar;
    }

    @Override
    public final CharSequence F0() {
        return fj6.M0(2131750429, null);
    }

    @Override
    public final int K() {
        return nm.n;
    }

    @Override
    public final void N0(Canvas canvas, View view) {
        U0();
        super.N0(canvas, view);
    }

    public final void U0() {
        float f;
        ch9 ch9Var = this.m1;
        if (ch9Var.getChildCount() == 0) {
            f = ch9Var.getHeight();
        } else {
            f = 0.0f;
        }
        int i = 0;
        while (true) {
            if (i >= ch9Var.getChildCount()) {
                break;
            }
            View childAt = ch9Var.getChildAt(i);
            if (RecyclerView.U(childAt) == 1) {
                f = childAt.getY() + ch9Var.getY();
                break;
            }
            i++;
        }
        float max = Math.max(0.0f, f - nm.m);
        this.T1.setTranslationY(max);
        this.U1.setAlpha((int) (Utilities.l(1.0f - (max / nm.M(24.0f))) * 255.0f));
    }

    @Override
    public final void X(Configuration configuration) {
        this.S1.O(false);
    }
}

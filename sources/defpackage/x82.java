package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class x82 extends x12 {
    public final j44 J;
    public final ub9 K;
    public final byte L;
    public final ir M;
    public int N;

    public x82(int i, j22 j22Var, atb atbVar, Context context) {
        super(j22Var, atbVar, context);
        this.L = i;
        j44 j44Var = new j44(context, atbVar);
        this.J = j44Var;
        j44Var.setText(ue6.M0(2131747898, null));
        j44Var.setOnTouchListener(null);
        j44Var.setTextSize(16);
        addView(j44Var, vxe.c(-2.0f, -1));
        j44Var.a(2131624088, 150, 150);
        TLRPC.Chat h0 = this.d.h0();
        if (i == 1) {
            j44Var.setText(ae2.L(7, h0));
        } else if (i == 3) {
            j44Var.setText(ae2.L(18, h0));
        } else if (i == 4) {
            j44Var.setText(ae2.L(19, h0));
        } else {
            j44Var.setText(ae2.L(22, h0));
        }
        j44Var.c();
        ub9 ub9Var = new ub9(context, atbVar);
        this.K = ub9Var;
        ub9Var.setSectionsType(2);
        ub9Var.setVerticalScrollBarEnabled(false);
        ub9Var.setLayoutManager(new a86());
        ub9Var.setClipToPadding(false);
        ir irVar = new ir(this, (byte) 4);
        this.M = irVar;
        ub9Var.setAdapter(irVar);
        ub9Var.setPadding(0, 0, 0, gl.M(48.0f));
        ub9Var.setOnScrollListener(new y(this, (byte) 24));
        addView(ub9Var, vxe.c(-1.0f, -1));
        a(ub9Var);
    }

    @Override
    public final void N(int i, int i2) {
        int i3;
        j22 j22Var = this.d;
        int i4 = 0;
        int max = Math.max(0, i2 - j22Var.N0());
        if (this.N != max) {
            this.N = max;
            this.M.f();
        }
        if (j22Var.l()) {
            i3 = (int) (i2 / 3.5f);
        } else {
            i3 = (i2 / 5) << 1;
        }
        int M = i3 - gl.M(52.0f);
        if (M >= 0) {
            i4 = M;
        }
        ub9 ub9Var = this.K;
        if (ub9Var.getPaddingTop() != i4) {
            ub9Var.setPadding(gl.M(6.0f), i4, gl.M(6.0f), gl.M(48.0f));
        }
    }

    @Override
    public int getCurrentItemTop() {
        ub9 ub9Var = this.K;
        if (ub9Var.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        int i = 0;
        View childAt = ub9Var.getChildAt(0);
        eb9 eb9Var = (eb9) ub9Var.H(childAt);
        int top = childAt.getTop() - gl.M(8.0f);
        if (top > 0 && eb9Var != null && eb9Var.b() == 0) {
            i = top;
        }
        if (top < 0 || eb9Var == null || eb9Var.b() != 0) {
            top = i;
        }
        j44 j44Var = this.J;
        j44Var.setTranslationY(((((getMeasuredHeight() - top) - gl.M(50.0f)) - j44Var.getMeasuredHeight()) / 2) + top);
        return gl.M(12.0f) + top;
    }

    @Override
    public int getFirstOffset() {
        return gl.M(4.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return this.K.getPaddingTop();
    }

    @Override
    public final void j(ArrayList arrayList) {
        arrayList.add(this.J);
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }
}

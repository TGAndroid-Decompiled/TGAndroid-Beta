package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class x82 extends x12 {
    public final k44 J;
    public final tb9 K;
    public final byte L;
    public final ir M;
    public int N;

    public x82(int i, j22 j22Var, ysb ysbVar, Context context) {
        super(j22Var, ysbVar, context);
        this.L = i;
        k44 k44Var = new k44(context, ysbVar);
        this.J = k44Var;
        k44Var.setText(ve6.M0(2131747903, null));
        k44Var.setOnTouchListener(null);
        k44Var.setTextSize(16);
        addView(k44Var, uxe.c(-2.0f, -1));
        k44Var.a(2131624088, 150, 150);
        TLRPC.Chat h0 = this.d.h0();
        if (i == 1) {
            k44Var.setText(ae2.L(7, h0));
        } else if (i == 3) {
            k44Var.setText(ae2.L(18, h0));
        } else if (i == 4) {
            k44Var.setText(ae2.L(19, h0));
        } else {
            k44Var.setText(ae2.L(22, h0));
        }
        k44Var.c();
        tb9 tb9Var = new tb9(context, ysbVar);
        this.K = tb9Var;
        tb9Var.setSectionsType(2);
        tb9Var.setVerticalScrollBarEnabled(false);
        tb9Var.setLayoutManager(new b86());
        tb9Var.setClipToPadding(false);
        ir irVar = new ir(this, (byte) 4);
        this.M = irVar;
        tb9Var.setAdapter(irVar);
        tb9Var.setPadding(0, 0, 0, gl.M(48.0f));
        tb9Var.setOnScrollListener(new y(this, (byte) 24));
        addView(tb9Var, uxe.c(-1.0f, -1));
        a(tb9Var);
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
        tb9 tb9Var = this.K;
        if (tb9Var.getPaddingTop() != i4) {
            tb9Var.setPadding(gl.M(6.0f), i4, gl.M(6.0f), gl.M(48.0f));
        }
    }

    @Override
    public int getCurrentItemTop() {
        tb9 tb9Var = this.K;
        if (tb9Var.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        int i = 0;
        View childAt = tb9Var.getChildAt(0);
        db9 db9Var = (db9) tb9Var.H(childAt);
        int top = childAt.getTop() - gl.M(8.0f);
        if (top > 0 && db9Var != null && db9Var.b() == 0) {
            i = top;
        }
        if (top < 0 || db9Var == null || db9Var.b() != 0) {
            top = i;
        }
        k44 k44Var = this.J;
        k44Var.setTranslationY(((((getMeasuredHeight() - top) - gl.M(50.0f)) - k44Var.getMeasuredHeight()) / 2) + top);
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

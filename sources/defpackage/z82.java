package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class z82 extends g22 {
    public final g44 n;
    public final u99 r;
    public final byte s;
    public final js w;
    public int x;

    public z82(int i, o22 o22Var, wqb wqbVar, Context context) {
        super(o22Var, wqbVar, context);
        this.s = i;
        g44 g44Var = new g44(context, wqbVar);
        this.n = g44Var;
        g44Var.setText(nd6.M0(2131747879, null));
        g44Var.setOnTouchListener(null);
        g44Var.setTextSize(16);
        addView(g44Var, dve.c(-2.0f, -1));
        g44Var.a(2131624088, 150, 150);
        TLRPC.Chat T0 = this.b.T0();
        if (i == 1) {
            g44Var.setText(de2.L(7, T0));
        } else if (i == 3) {
            g44Var.setText(de2.L(18, T0));
        } else if (i == 4) {
            g44Var.setText(de2.L(19, T0));
        } else {
            g44Var.setText(de2.L(22, T0));
        }
        g44Var.c();
        u99 u99Var = new u99(context, wqbVar);
        this.r = u99Var;
        u99Var.setSectionsType(2);
        u99Var.setVerticalScrollBarEnabled(false);
        u99Var.setLayoutManager(new v66());
        u99Var.setClipToPadding(false);
        js jsVar = new js(this, (byte) 4);
        this.w = jsVar;
        u99Var.setAdapter(jsVar);
        u99Var.setPadding(0, 0, 0, hm.L(48.0f));
        u99Var.setOnScrollListener(new y(this, (byte) 24));
        addView(u99Var, dve.c(-1.0f, -1));
    }

    @Override
    public final void C(int r3, int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z82.C(int, int):void");
    }

    @Override
    public int getCurrentItemTop() {
        u99 u99Var = this.r;
        if (u99Var.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        int i = 0;
        View childAt = u99Var.getChildAt(0);
        e99 e99Var = (e99) u99Var.H(childAt);
        int top = childAt.getTop() - hm.L(8.0f);
        if (top > 0 && e99Var != null && e99Var.b() == 0) {
            i = top;
        }
        if (top < 0 || e99Var == null || e99Var.b() != 0) {
            top = i;
        }
        g44 g44Var = this.n;
        g44Var.setTranslationY(((((getMeasuredHeight() - top) - hm.L(50.0f)) - g44Var.getMeasuredHeight()) / 2) + top);
        return hm.L(12.0f) + top;
    }

    @Override
    public int getFirstOffset() {
        return hm.L(4.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return this.r.getPaddingTop();
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.b.b.invalidate();
    }
}

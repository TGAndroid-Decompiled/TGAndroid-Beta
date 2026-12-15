package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class yb7 extends FrameLayout {
    public final bx3 E;
    public final ArrayList F;
    public final ub7 G;
    public final tm0 H;
    public TLRPC.Peer a;
    public final boolean b;
    public final gw1 c;
    public final bb7 d;
    public final wb7 e;
    public final db7 f;
    public ValueAnimator h;
    public final TLRPC.User n;
    public final TLRPC.Chat r;
    public boolean s;
    public boolean w;
    public final int x;
    public boolean y;

    public yb7(Context context, gw1 gw1Var, tm0 tm0Var, bb7 bb7Var, TLRPC.User user, TLRPC.Chat chat, int i, ub7 ub7Var, int i2, final boolean z) {
        super(context);
        this.E = new bx3(this, (byte) 29);
        this.F = new ArrayList(10);
        this.b = z;
        this.c = gw1Var;
        this.x = i;
        this.H = tm0Var;
        this.n = user;
        this.r = chat;
        this.d = bb7Var;
        this.G = ub7Var;
        this.f = new db7(this, context, ub7Var);
        wb7 wb7Var = new wb7(context, ub7Var);
        this.e = wb7Var;
        rm0 c = tm0Var.c(wb7Var, null, false);
        c.q(g4e.k(ub7Var));
        c.T.e = true;
        c.r(bm.M(8.0f));
        c.s(bm.M(16.0f));
        wb7Var.setBackground(c);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (i4 == 0 && bb7Var.a != null) {
                this.e.a(0, fi6.M0(2131748265, null));
            } else if (i4 == 1 && bb7Var.b != null && !z) {
                this.e.a(1, fi6.M0(2131748269, null));
            } else {
                if (i4 == 2 && bb7Var.c != null && !z) {
                    this.e.a(2, fi6.M0(2131748268, null));
                }
            }
            if (i4 == i2) {
                i3 = this.e.a.size() - 1;
            }
        }
        this.f.setAdapter(new eb7(this, context));
        this.f.setPosition(i3);
        this.e.setSelectedTab(i3);
        addView(this.e, x2f.e(-1, 66, 87));
        addView(this.f, x2f.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 66.0f));
        this.e.setOnTabClick(new sm3(this, (byte) 28));
        setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && !z) {
                    yb7.this.a(true);
                }
                return true;
            }
        });
        this.s = true;
        setAlpha(0.0f);
        setScaleX(0.95f);
        setScaleY(0.95f);
        animate().alpha(1.0f).scaleX(1.0f).setDuration(250L).setInterpolator(cd2.V).scaleY(1.0f);
    }

    public final void a(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yb7.a(boolean):void");
    }

    public abstract void b();

    public abstract void c(boolean z);

    public void setSendAsPeer(TLRPC.Peer peer) {
        this.a = peer;
        int i = 0;
        while (true) {
            View[] viewArr = this.f.e;
            if (i < viewArr.length) {
                View view = viewArr[i];
                if (view != null) {
                    sb7 sb7Var = (sb7) view;
                    if (sb7Var.a == 1) {
                        sb7Var.i();
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }
}

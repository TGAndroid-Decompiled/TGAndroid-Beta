package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class z67 extends FrameLayout {
    public final i04 E;
    public final ArrayList F;
    public final v67 G;
    public final ll0 H;
    public TLRPC.Peer a;
    public final boolean b;
    public final cv1 c;
    public final c67 d;
    public final x67 e;
    public final e67 f;
    public ValueAnimator h;
    public final TLRPC.User n;
    public final TLRPC.Chat r;
    public boolean s;
    public boolean w;
    public final int x;
    public boolean y;

    public z67(Context context, cv1 cv1Var, ll0 ll0Var, c67 c67Var, TLRPC.User user, TLRPC.Chat chat, int i, v67 v67Var, int i2, final boolean z) {
        super(context);
        this.E = new i04(this, (byte) 28);
        this.F = new ArrayList(10);
        this.b = z;
        this.c = cv1Var;
        this.x = i;
        this.H = ll0Var;
        this.n = user;
        this.r = chat;
        this.d = c67Var;
        this.G = v67Var;
        this.f = new e67(this, context, v67Var);
        x67 x67Var = new x67(context, v67Var);
        this.e = x67Var;
        jl0 c = ll0Var.c(x67Var, null, false);
        c.q(awd.k(v67Var));
        c.S.e = true;
        c.r(gl.M(8.0f));
        c.s(gl.M(16.0f));
        x67Var.setBackground(c);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (i4 == 0 && c67Var.a != null) {
                this.e.a(0, sc6.M0(2131748293, null));
            } else if (i4 == 1 && c67Var.b != null && !z) {
                this.e.a(1, sc6.M0(2131748297, null));
            } else {
                if (i4 == 2 && c67Var.c != null && !z) {
                    this.e.a(2, sc6.M0(2131748296, null));
                }
            }
            if (i4 == i2) {
                i3 = this.e.a.size() - 1;
            }
        }
        this.f.setAdapter(new f67(this, context));
        this.f.setPosition(i3);
        this.e.setSelectedTab(i3);
        addView(this.e, que.e(-1, 66, 87));
        addView(this.f, que.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 66.0f));
        this.e.setOnTabClick(new ik3(this, (byte) 27));
        setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && !z) {
                    z67.this.a(true);
                }
                return true;
            }
        });
        this.s = true;
        setAlpha(0.0f);
        setScaleX(0.95f);
        setScaleY(0.95f);
        animate().alpha(1.0f).scaleX(1.0f).setDuration(250L).setInterpolator(ib2.V).scaleY(1.0f);
    }

    public final void a(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z67.a(boolean):void");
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
                    t67 t67Var = (t67) view;
                    if (t67Var.a == 1) {
                        t67Var.i();
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }
}

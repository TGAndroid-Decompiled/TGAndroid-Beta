package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class w97 extends FrameLayout {
    public final a97 E;
    public final ArrayList F;
    public final s97 G;
    public final jm0 H;
    public TLRPC.Peer a;
    public final boolean b;
    public final cw1 c;
    public final y87 d;
    public final u97 e;
    public final b97 f;
    public ValueAnimator h;
    public final TLRPC.User n;
    public final TLRPC.Chat r;
    public boolean s;
    public boolean w;
    public final int x;
    public boolean y;

    public w97(Context context, cw1 cw1Var, jm0 jm0Var, y87 y87Var, TLRPC.User user, TLRPC.Chat chat, int i, s97 s97Var, int i2, final boolean z) {
        super(context);
        this.E = new a97(this, (byte) 0);
        this.F = new ArrayList(10);
        this.b = z;
        this.c = cw1Var;
        this.x = i;
        this.H = jm0Var;
        this.n = user;
        this.r = chat;
        this.d = y87Var;
        this.G = s97Var;
        this.f = new b97(this, context, s97Var);
        u97 u97Var = new u97(context, s97Var);
        this.e = u97Var;
        hm0 c = jm0Var.c(u97Var, null, false);
        c.q(h0e.k(s97Var));
        c.S.e = true;
        c.r(pl.M(8.0f));
        c.s(pl.M(16.0f));
        u97Var.setBackground(c);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (i4 == 0 && y87Var.a != null) {
                this.e.a(0, qf6.M0(2131748290, null));
            } else if (i4 == 1 && y87Var.b != null && !z) {
                this.e.a(1, qf6.M0(2131748294, null));
            } else {
                if (i4 == 2 && y87Var.c != null && !z) {
                    this.e.a(2, qf6.M0(2131748293, null));
                }
            }
            if (i4 == i2) {
                i3 = this.e.a.size() - 1;
            }
        }
        this.f.setAdapter(new c97(this, context));
        this.f.setPosition(i3);
        this.e.setSelectedTab(i3);
        addView(this.e, sye.e(-1, 66, 87));
        addView(this.f, sye.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 66.0f));
        this.e.setOnTabClick(new xl3(this, (byte) 27));
        setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && !z) {
                    w97.this.a(true);
                }
                return true;
            }
        });
        this.s = true;
        setAlpha(0.0f);
        setScaleX(0.95f);
        setScaleY(0.95f);
        animate().alpha(1.0f).scaleX(1.0f).setDuration(250L).setInterpolator(qc2.V).scaleY(1.0f);
    }

    public final void a(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w97.a(boolean):void");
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
                    q97 q97Var = (q97) view;
                    if (q97Var.a == 1) {
                        q97Var.i();
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }
}

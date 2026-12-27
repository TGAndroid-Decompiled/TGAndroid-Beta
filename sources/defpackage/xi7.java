package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class xi7 extends FrameLayout {
    public final u04 H;
    public final ArrayList I;
    public final ti7 J;
    public final go0 K;
    public TLRPC.Peer a;
    public final boolean b;
    public final rx1 c;
    public final zh7 d;
    public final vi7 e;
    public final bi7 f;
    public ValueAnimator h;
    public final TLRPC.User n;
    public final TLRPC.Chat r;
    public boolean s;
    public boolean w;
    public final int x;
    public boolean y;

    public xi7(Context context, rx1 rx1Var, go0 go0Var, zh7 zh7Var, TLRPC.User user, TLRPC.Chat chat, int i, ti7 ti7Var, int i2, final boolean z) {
        super(context);
        this.H = new u04(this, (byte) 29);
        this.I = new ArrayList(10);
        this.b = z;
        this.c = rx1Var;
        this.x = i;
        this.K = go0Var;
        this.n = user;
        this.r = chat;
        this.d = zh7Var;
        this.J = ti7Var;
        this.f = new bi7(this, context, ti7Var);
        vi7 vi7Var = new vi7(context, ti7Var);
        this.e = vi7Var;
        eo0 c = go0Var.c(vi7Var, null, false);
        c.q(r1g.k(ti7Var));
        c.V.e = true;
        c.r(an.M(8.0f));
        c.s(an.M(16.0f));
        vi7Var.setBackground(c);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (i4 == 0 && zh7Var.a != null) {
                this.e.a(0, qo6.M0(2131748186, null));
            } else if (i4 == 1 && zh7Var.b != null && !z) {
                this.e.a(1, qo6.M0(2131748190, null));
            } else {
                if (i4 == 2 && zh7Var.c != null && !z) {
                    this.e.a(2, qo6.M0(2131748189, null));
                }
            }
            if (i4 == i2) {
                i3 = this.e.a.size() - 1;
            }
        }
        this.f.setAdapter(new ci7(this, context));
        this.f.setPosition(i3);
        this.e.setSelectedTab(i3);
        addView(this.e, tzg.e(-1, 66, 87));
        addView(this.f, tzg.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 66.0f));
        this.e.setOnTabClick(new eq3(this, (byte) 29));
        setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && !z) {
                    xi7.this.a(true);
                }
                return true;
            }
        });
        this.s = true;
        setAlpha(0.0f);
        setScaleX(0.95f);
        setScaleY(0.95f);
        animate().alpha(1.0f).scaleX(1.0f).setDuration(250L).setInterpolator(ye2.V).scaleY(1.0f);
    }

    public final void a(boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xi7.a(boolean):void");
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
                    ri7 ri7Var = (ri7) view;
                    if (ri7Var.a == 1) {
                        ri7Var.i();
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }
}

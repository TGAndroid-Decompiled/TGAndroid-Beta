package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class wsb extends d01 implements a38 {
    public final int k1;
    public ArrayList l1;
    public final TLRPC.InputPeer m1;
    public final oo9 n1;
    public final vsb o1;
    public final TextView p1;

    public wsb(Context context, final int i, boolean z, TLRPC.InputPeer inputPeer, final qhe qheVar, final krd krdVar) {
        super(1, krdVar, context, false);
        int i2;
        D();
        kq7.w1(i).S1().T();
        this.k1 = i;
        this.l1 = kq7.w1(i).S1().T;
        this.m1 = inputPeer;
        this.b = new tsb(this, context, krdVar);
        oo9 oo9Var = new oo9(context, krdVar);
        this.n1 = oo9Var;
        int i3 = this.v0;
        oo9Var.setPadding(i3, 0, i3, 0);
        vsb vsbVar = new vsb(this);
        this.o1 = vsbVar;
        oo9Var.setAdapter(vsbVar);
        oo9Var.setLayoutManager(new xh6());
        this.b.addView(oo9Var, tzg.e(-1, -1, 119));
        oo9Var.setOnItemClickListener(new co9() {
            @Override
            public final void e(int i4, View view) {
                if (i4 <= 1) {
                    return;
                }
                wsb wsbVar = wsb.this;
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) wsbVar.l1.get(i4 - 2);
                int i5 = (inputPeer2.channel_id > 0L ? 1 : (inputPeer2.channel_id == 0L ? 0 : -1));
                qhe qheVar2 = qheVar;
                if (i5 == 0 && inputPeer2.chat_id == 0) {
                    qheVar2.a(inputPeer2);
                    wsbVar.dismiss();
                    return;
                }
                Context context2 = wsbVar.getContext();
                krd krdVar2 = krdVar;
                df dfVar = new df(3, krdVar2, context2);
                dfVar.r(200L);
                kq7.w1(i).S1().j(dm3.m(inputPeer2), new mn7(dfVar, qheVar2, inputPeer2, (byte) 17), true, krdVar2);
                wsbVar.dismiss();
            }
        });
        oo9Var.setOnScrollListener(new usb(this));
        TextView textView = new TextView(getContext());
        this.p1 = textView;
        qsd.X(textView, ord.A6, krdVar);
        textView.setTextSize(1, 20.0f);
        textView.setPadding(an.M(22.0f) + this.v0, an.M(2.0f), an.M(22.0f) + this.v0, an.M(14.0f));
        qsd.h(ord.b5, krdVar, textView);
        textView.setTypeface(an.o());
        if (z) {
            i2 = 2131743967;
        } else {
            i2 = 2131743968;
        }
        textView.setText(qo6.M0(i2, null));
        this.b.addView(textView, tzg.c(-2.0f, -1));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.f3) {
            this.l1 = kq7.w1(this.k1).S1().T;
            this.o1.f();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e38.f(this.k1).b(this, e38.f3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.f(this.k1).n(this, e38.f3);
    }

    @Override
    public final boolean z() {
        if (z0() > ((int) (an.q.y * 0.5f))) {
            return true;
        }
        return false;
    }

    public final float z0() {
        int U;
        float measuredHeight = this.b.getMeasuredHeight();
        int i = 0;
        while (true) {
            oo9 oo9Var = this.n1;
            if (i < oo9Var.getChildCount()) {
                View childAt = oo9Var.getChildAt(i);
                if (childAt != null && (U = RecyclerView.U(childAt)) != -1 && U > 0) {
                    measuredHeight = Math.min(an.V1(measuredHeight, childAt.getY(), childAt.getAlpha()), measuredHeight);
                }
                i++;
            } else {
                return measuredHeight;
            }
        }
    }
}

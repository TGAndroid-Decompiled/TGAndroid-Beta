package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class xib extends vy0 implements kv7 {
    public final int h1;
    public ArrayList i1;
    public final TLRPC.InputPeer j1;
    public final ag9 k1;
    public final wib l1;
    public final TextView m1;

    public xib(Context context, final int i, boolean z, TLRPC.InputPeer inputPeer, final qmc qmcVar, final rxb rxbVar) {
        super(1, rxbVar, context, false);
        int i2;
        G();
        ij7.s1(i).O1().T();
        this.h1 = i;
        this.i1 = ij7.s1(i).O1().T;
        this.j1 = inputPeer;
        this.b = new uib(this, context, rxbVar);
        ag9 ag9Var = new ag9(context, rxbVar);
        this.k1 = ag9Var;
        int i3 = this.s0;
        ag9Var.setPadding(i3, 0, i3, 0);
        wib wibVar = new wib(this);
        this.l1 = wibVar;
        ag9Var.setAdapter(wibVar);
        ag9Var.setLayoutManager(new lb6());
        this.b.addView(ag9Var, x2f.e(-1, -1, 119));
        ag9Var.setOnItemClickListener(new of9() {
            @Override
            public final void c(int i4, View view) {
                if (i4 <= 1) {
                    return;
                }
                xib xibVar = xib.this;
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) xibVar.i1.get(i4 - 2);
                int i5 = (inputPeer2.channel_id > 0L ? 1 : (inputPeer2.channel_id == 0L ? 0 : -1));
                qmc qmcVar2 = qmcVar;
                if (i5 == 0 && inputPeer2.chat_id == 0) {
                    qmcVar2.a(inputPeer2);
                    xibVar.dismiss();
                    return;
                }
                Context context2 = xibVar.getContext();
                rxb rxbVar2 = rxbVar;
                de deVar = new de(3, rxbVar2, context2);
                deVar.r(200L);
                ij7.s1(i).O1().j(ri3.m(inputPeer2), new ut7(deVar, qmcVar2, inputPeer2, (byte) 13), true, rxbVar2);
                xibVar.dismiss();
            }
        });
        ag9Var.setOnScrollListener(new vib(this));
        TextView textView = new TextView(getContext());
        this.m1 = textView;
        xyb.X(textView, vxb.A6, rxbVar);
        textView.setTextSize(1, 20.0f);
        textView.setPadding(bm.M(22.0f) + this.s0, bm.M(2.0f), bm.M(22.0f) + this.s0, bm.M(14.0f));
        xyb.h(vxb.b5, rxbVar, textView);
        textView.setTypeface(bm.o());
        if (z) {
            i2 = 2131744074;
        } else {
            i2 = 2131744075;
        }
        textView.setText(fi6.M0(i2, null));
        this.b.addView(textView, x2f.c(-2.0f, -1));
    }

    @Override
    public final boolean A() {
        if (y0() > ((int) (bm.q.y * 0.5f))) {
            return true;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.f3) {
            this.i1 = ij7.s1(this.h1).O1().T;
            this.l1.f();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ov7.f(this.h1).b(this, ov7.f3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ov7.f(this.h1).n(this, ov7.f3);
    }

    public final float y0() {
        int T;
        float measuredHeight = this.b.getMeasuredHeight();
        int i = 0;
        while (true) {
            ag9 ag9Var = this.k1;
            if (i < ag9Var.getChildCount()) {
                View childAt = ag9Var.getChildAt(i);
                if (childAt != null && (T = RecyclerView.T(childAt)) != -1 && T > 0) {
                    measuredHeight = Math.min(bm.U1(measuredHeight, childAt.getY(), childAt.getAlpha()), measuredHeight);
                }
                i++;
            } else {
                return measuredHeight;
            }
        }
    }
}

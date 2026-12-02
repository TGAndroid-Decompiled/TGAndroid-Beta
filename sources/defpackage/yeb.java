package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class yeb extends ky0 implements as7 {
    public final int h1;
    public ArrayList i1;
    public final TLRPC.InputPeer j1;
    public final mc9 k1;
    public final xeb l1;
    public final TextView m1;

    public yeb(Context context, final int i, boolean z, TLRPC.InputPeer inputPeer, final qic qicVar, final stb stbVar) {
        super(1, stbVar, context, false);
        int i2;
        F();
        zg7.s1(i).O1().T();
        this.h1 = i;
        this.i1 = zg7.s1(i).O1().T;
        this.j1 = inputPeer;
        this.b = new veb(this, context, stbVar);
        mc9 mc9Var = new mc9(context, stbVar);
        this.k1 = mc9Var;
        int i3 = this.s0;
        mc9Var.setPadding(i3, 0, i3, 0);
        xeb xebVar = new xeb(this);
        this.l1 = xebVar;
        mc9Var.setAdapter(xebVar);
        mc9Var.setLayoutManager(new v86());
        this.b.addView(mc9Var, tye.e(-1, -1, 119));
        mc9Var.setOnItemClickListener(new ac9() {
            @Override
            public final void c(int i4, View view) {
                if (i4 <= 1) {
                    return;
                }
                yeb yebVar = yeb.this;
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) yebVar.i1.get(i4 - 2);
                int i5 = (inputPeer2.channel_id > 0L ? 1 : (inputPeer2.channel_id == 0L ? 0 : -1));
                qic qicVar2 = qicVar;
                if (i5 == 0 && inputPeer2.chat_id == 0) {
                    qicVar2.a(inputPeer2);
                    yebVar.dismiss();
                    return;
                }
                Context context2 = yebVar.getContext();
                stb stbVar2 = stbVar;
                pd pdVar = new pd(3, stbVar2, context2);
                pdVar.q(200L);
                zg7.s1(i).O1().j(uh3.m(inputPeer2), new cr7(pdVar, qicVar2, inputPeer2, (byte) 13), true, stbVar2);
                yebVar.dismiss();
            }
        });
        mc9Var.setOnScrollListener(new web(this));
        TextView textView = new TextView(getContext());
        this.m1 = textView;
        vub.X(textView, xtb.G6, stbVar);
        textView.setTextSize(1, 20.0f);
        textView.setPadding(ol.M(22.0f) + this.s0, ol.M(2.0f), ol.M(22.0f) + this.s0, ol.M(14.0f));
        vub.h(xtb.h5, stbVar, textView);
        textView.setTypeface(ol.o());
        if (z) {
            i2 = 2131744157;
        } else {
            i2 = 2131744158;
        }
        textView.setText(pf6.M0(i2, null));
        this.b.addView(textView, tye.c(-2.0f, -1));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.d3) {
            this.i1 = zg7.s1(this.h1).O1().T;
            this.l1.f();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        es7.f(this.h1).b(this, es7.d3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.f(this.h1).n(this, es7.d3);
    }

    public final float y0() {
        int S;
        float measuredHeight = this.b.getMeasuredHeight();
        int i = 0;
        while (true) {
            mc9 mc9Var = this.k1;
            if (i < mc9Var.getChildCount()) {
                View childAt = mc9Var.getChildAt(i);
                if (childAt != null && (S = RecyclerView.S(childAt)) != -1 && S > 0) {
                    measuredHeight = Math.min(ol.S1(measuredHeight, childAt.getY(), childAt.getAlpha()), measuredHeight);
                }
                i++;
            } else {
                return measuredHeight;
            }
        }
    }

    @Override
    public final boolean z() {
        if (y0() > ((int) (ol.q.y * 0.5f))) {
            return true;
        }
        return false;
    }
}

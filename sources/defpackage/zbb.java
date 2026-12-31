package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class zbb extends sy0 implements ss7 {
    public final int k1;
    public ArrayList l1;
    public final h4c m1;
    public final rb9 n1;
    public final xc o1;
    public final TextView p1;

    public zbb(Context context, final int i, boolean z, h4c h4cVar, final yjf yjfVar, final wue wueVar) {
        super(1, wueVar, context, false);
        int i2;
        D();
        gg7.w1(i).S1().T();
        this.k1 = i;
        this.l1 = gg7.w1(i).S1().T;
        this.m1 = h4cVar;
        this.b = new xp0(this, context, wueVar);
        rb9 rb9Var = new rb9(context, wueVar);
        this.n1 = rb9Var;
        int i3 = this.v0;
        rb9Var.setPadding(i3, 0, i3, 0);
        xc xcVar = new xc(this, (byte) 21);
        this.o1 = xcVar;
        rb9Var.setAdapter(xcVar);
        rb9Var.setLayoutManager(new l86());
        this.b.addView(rb9Var, g2i.e(-1, -1, 119));
        rb9Var.setOnItemClickListener(new fb9() {
            @Override
            public final void f(int i4, View view) {
                if (i4 <= 1) {
                    return;
                }
                zbb zbbVar = zbb.this;
                h4c h4cVar2 = (h4c) zbbVar.l1.get(i4 - 2);
                int i5 = (h4cVar2.channel_id > 0L ? 1 : (h4cVar2.channel_id == 0L ? 0 : -1));
                yjf yjfVar2 = yjfVar;
                if (i5 == 0 && h4cVar2.chat_id == 0) {
                    yjfVar2.a(h4cVar2);
                    zbbVar.dismiss();
                    return;
                }
                Context context2 = zbbVar.getContext();
                wue wueVar2 = wueVar;
                bf bfVar = new bf(3, wueVar2, context2);
                bfVar.r(200L);
                gg7.w1(i).S1().j(nth.m(h4cVar2), new av6(bfVar, yjfVar2, h4cVar2, (byte) 19), true, wueVar2);
                zbbVar.dismiss();
            }
        });
        rb9Var.setOnScrollListener(new pma(this, (byte) 9));
        TextView textView = new TextView(getContext());
        this.p1 = textView;
        bwe.X(textView, ave.A6, wueVar);
        textView.setTextSize(1, 20.0f);
        textView.setPadding(pm.M(22.0f) + this.v0, pm.M(2.0f), pm.M(22.0f) + this.v0, pm.M(14.0f));
        bwe.h(ave.b5, wueVar, textView);
        textView.setTypeface(pm.o());
        if (z) {
            i2 = 2131743931;
        } else {
            i2 = 2131743932;
        }
        textView.setText(rf6.M0(i2, null));
        this.b.addView(textView, g2i.c(-2.0f, -1));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.f3) {
            this.l1 = gg7.w1(this.k1).S1().T;
            this.o1.f();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ws7.f(this.k1).b(this, ws7.f3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.f(this.k1).n(this, ws7.f3);
    }

    public final float y0() {
        int U;
        float measuredHeight = this.b.getMeasuredHeight();
        int i = 0;
        while (true) {
            rb9 rb9Var = this.n1;
            if (i < rb9Var.getChildCount()) {
                View childAt = rb9Var.getChildAt(i);
                if (childAt != null && (U = RecyclerView.U(childAt)) != -1 && U > 0) {
                    measuredHeight = Math.min(pm.V1(measuredHeight, childAt.getY(), childAt.getAlpha()), measuredHeight);
                }
                i++;
            } else {
                return measuredHeight;
            }
        }
    }

    @Override
    public final boolean z() {
        if (y0() > ((int) (pm.q.y * 0.5f))) {
            return true;
        }
        return false;
    }
}

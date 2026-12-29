package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.widget.ImageButton;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
public final class x27 extends pq {
    public v37 H;
    public final long I;
    public long J;
    public final c1 K;
    public final x37 f;
    public final z17 h;
    public final Context n;
    public p37 r;
    public ArrayList s;
    public w27 w;
    public RecyclerView x;
    public boolean y;

    public x27(android.content.Context r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x27.<init>(android.content.Context):void");
    }

    public final void e() {
        if (this.H == null && this.y) {
            this.f.getClass();
            x37.b();
            ArrayList arrayList = new ArrayList(x37.c().j);
            int size = arrayList.size();
            while (true) {
                int i = size - 1;
                if (size <= 0) {
                    break;
                }
                v37 v37Var = (v37) arrayList.get(i);
                if (v37Var.d() || !v37Var.g || !v37Var.h(this.r)) {
                    arrayList.remove(i);
                }
                size = i;
            }
            Collections.sort(arrayList, b27.c);
            long uptimeMillis = SystemClock.uptimeMillis() - this.J;
            long j = this.I;
            if (uptimeMillis >= j) {
                this.J = SystemClock.uptimeMillis();
                this.s.clear();
                this.s.addAll(arrayList);
                this.w.D();
                return;
            }
            c1 c1Var = this.K;
            c1Var.removeMessages(1);
            c1Var.sendMessageAtTime(c1Var.obtainMessage(1, arrayList), this.J + j);
        }
    }

    public final void f(p37 p37Var) {
        if (p37Var != null) {
            if (!this.r.equals(p37Var)) {
                this.r = p37Var;
                if (this.y) {
                    x37 x37Var = this.f;
                    z17 z17Var = this.h;
                    x37Var.h(z17Var);
                    x37Var.a(p37Var, z17Var, 1);
                }
                e();
                return;
            }
            return;
        }
        ej6.j("selector must not be null");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.y = true;
        this.f.a(this.r, this.h, 1);
        e();
    }

    @Override
    public final void onCreate(Bundle bundle) {
        int i;
        int a;
        super.onCreate(bundle);
        setContentView(2131492932);
        View decorView = getWindow().getDecorView();
        Context context = this.n;
        if (vvh.h(context)) {
            i = 2131099761;
        } else {
            i = 2131099760;
        }
        decorView.setBackgroundColor(context.getColor(i));
        this.s = new ArrayList();
        ((ImageButton) findViewById(2131296567)).setOnClickListener(new g6(this, (byte) 10));
        this.w = new w27(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(2131296569);
        this.x = recyclerView;
        recyclerView.setAdapter(this.w);
        this.x.setLayoutManager(new xb6());
        int i2 = -1;
        if (!context.getResources().getBoolean(2131034115)) {
            a = -1;
        } else {
            a = svh.a(context);
        }
        if (context.getResources().getBoolean(2131034115)) {
            i2 = -2;
        }
        getWindow().setLayout(a, i2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        this.f.h(this.h);
        this.K.removeMessages(1);
    }
}

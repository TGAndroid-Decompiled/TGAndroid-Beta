package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.widget.ImageButton;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
public final class zz6 extends vp {
    public x07 E;
    public final long F;
    public long G;
    public final d1 H;
    public final z07 f;
    public final zy6 h;
    public final Context n;
    public r07 r;
    public ArrayList s;
    public yz6 w;
    public RecyclerView x;
    public boolean y;

    public zz6(android.content.Context r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zz6.<init>(android.content.Context):void");
    }

    public final void e() {
        if (this.E == null && this.y) {
            this.f.getClass();
            z07.b();
            ArrayList arrayList = new ArrayList(z07.c().j);
            int size = arrayList.size();
            while (true) {
                int i = size - 1;
                if (size <= 0) {
                    break;
                }
                x07 x07Var = (x07) arrayList.get(i);
                if (x07Var.d() || !x07Var.g || !x07Var.h(this.r)) {
                    arrayList.remove(i);
                }
                size = i;
            }
            Collections.sort(arrayList, bz6.c);
            long uptimeMillis = SystemClock.uptimeMillis() - this.G;
            long j = this.F;
            if (uptimeMillis >= j) {
                this.G = SystemClock.uptimeMillis();
                this.s.clear();
                this.s.addAll(arrayList);
                this.w.D();
                return;
            }
            d1 d1Var = this.H;
            d1Var.removeMessages(1);
            d1Var.sendMessageAtTime(d1Var.obtainMessage(1, arrayList), this.G + j);
        }
    }

    public final void f(r07 r07Var) {
        if (r07Var != null) {
            if (!this.r.equals(r07Var)) {
                this.r = r07Var;
                if (this.y) {
                    z07 z07Var = this.f;
                    zy6 zy6Var = this.h;
                    z07Var.h(zy6Var);
                    z07Var.a(r07Var, zy6Var, 1);
                }
                e();
                return;
            }
            return;
        }
        eg6.i("selector must not be null");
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
        if (d2f.h(context)) {
            i = 2131099761;
        } else {
            i = 2131099760;
        }
        decorView.setBackgroundColor(context.getColor(i));
        this.s = new ArrayList();
        ((ImageButton) findViewById(2131296567)).setOnClickListener(new h6(this, (byte) 9));
        this.w = new yz6(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(2131296569);
        this.x = recyclerView;
        recyclerView.setAdapter(this.w);
        this.x.setLayoutManager(new l96());
        int i2 = -1;
        if (!context.getResources().getBoolean(2131034115)) {
            a = -1;
        } else {
            a = c2f.a(context);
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
        this.H.removeMessages(1);
    }
}

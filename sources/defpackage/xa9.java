package defpackage;

import android.content.Context;
import android.database.Observable;
import android.os.Trace;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.List;
public abstract class xa9 {
    public final ya9 a = new Observable();
    public boolean b = false;

    public void B(za9 za9Var) {
        this.a.registerObserver(za9Var);
    }

    public final void C(boolean z) {
        if (!this.a.a()) {
            this.b = z;
        } else {
            llb.g("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        }
    }

    public final ub9 a(ViewGroup viewGroup, int i) {
        try {
            int i2 = l5c.a;
            Trace.beginSection("RV CreateView");
            ub9 x = x(viewGroup, i);
            if (x.a.getParent() == null) {
                x.f = i;
                Trace.endSection();
                return x;
            }
            throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
        } catch (Throwable th) {
            int i3 = l5c.a;
            Trace.endSection();
            throw th;
        }
    }

    public int b() {
        return 14;
    }

    public long c(int i) {
        return -1L;
    }

    public int d(int i) {
        return 0;
    }

    public int e() {
        return b();
    }

    public void f() {
        this.a.b();
    }

    public void g(int i) {
        this.a.d(i, 1, null);
    }

    public final void h(int i, Object obj) {
        this.a.d(i, 1, obj);
    }

    public void i(int i) {
        this.a.e(i, 1);
    }

    public void j(int i, int i2) {
        this.a.c(i, i2);
    }

    public void l(int i, int i2) {
        this.a.d(i, i2, null);
    }

    public void n(int i, int i2, Object obj) {
        this.a.d(i, i2, obj);
    }

    public void p(int i, int i2) {
        this.a.e(i, i2);
    }

    public void q(int i, int i2) {
        this.a.f(i, i2);
    }

    public void s(int i) {
        this.a.f(i, 1);
    }

    public void w(ub9 ub9Var, int i, List list) {
        t(ub9Var, i);
    }

    public ub9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        ?? linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setPadding(hl.M(16.0f), hl.M(8.0f), hl.M(16.0f), hl.M(8.0f));
        xb xbVar = new xb(context, (byte) 13);
        linearLayout.b = xbVar;
        lq7.i(xbVar);
        xbVar.setTextSize(1, 16.0f);
        int i2 = xrb.G6;
        vsb.X(xbVar, i2, null);
        xbVar.setTag(Integer.valueOf(i2));
        xbVar.setMaxLines(2);
        xbVar.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView(xbVar, rwe.q(-1, -2, 1.0f, 16, 0, 0, hl.M(8.0f), 0));
        TextView textView = new TextView(context);
        linearLayout.a = textView;
        textView.setTextSize(1, 14.0f);
        int i3 = xrb.y6;
        vsb.X(textView, i3, null);
        textView.setTag(Integer.valueOf(i3));
        linearLayout.addView(textView, rwe.p(-2, -2, 0.0f, 16));
        linearLayout.setLayoutParams(new gb9(-1, -2));
        return new ub9(linearLayout);
    }

    public void A(ub9 ub9Var) {
    }

    public void y(ub9 ub9Var) {
    }

    public void z(ub9 ub9Var) {
    }

    public void t(ub9 ub9Var, int i) {
    }
}

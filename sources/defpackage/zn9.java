package defpackage;

import android.content.Context;
import android.database.Observable;
import android.os.Trace;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.List;
public abstract class zn9 {
    public final ao9 a = new Observable();
    public boolean b = false;

    public void B(bo9 bo9Var) {
        this.a.registerObserver(bo9Var);
    }

    public final void C(boolean z) {
        if (!this.a.a()) {
            this.b = z;
        } else {
            qac.g("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        }
    }

    public final vo9 a(ViewGroup viewGroup, int i) {
        try {
            int i2 = alc.a;
            Trace.beginSection("RV CreateView");
            vo9 x = x(viewGroup, i);
            if (x.a.getParent() == null) {
                x.f = i;
                Trace.endSection();
                return x;
            }
            throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
        } catch (Throwable th) {
            int i3 = alc.a;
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

    public void m(int i, int i2) {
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

    public void w(vo9 vo9Var, int i, List list) {
        t(vo9Var, i);
    }

    public vo9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        ?? linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setPadding(cn.M(16.0f), cn.M(8.0f), cn.M(16.0f), cn.M(8.0f));
        ac acVar = new ac(context, (byte) 13);
        linearLayout.b = acVar;
        v28.i(acVar);
        acVar.setTextSize(1, 16.0f);
        int i2 = d7c.A6;
        f8c.X(acVar, i2, null);
        acVar.setTag(Integer.valueOf(i2));
        acVar.setMaxLines(2);
        acVar.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView(acVar, eff.q(-1, -2, 1.0f, 16, 0, 0, cn.M(8.0f), 0));
        TextView textView = new TextView(context);
        linearLayout.a = textView;
        textView.setTextSize(1, 14.0f);
        int i3 = d7c.s6;
        f8c.X(textView, i3, null);
        textView.setTag(Integer.valueOf(i3));
        linearLayout.addView(textView, eff.p(-2, -2, 0.0f, 16));
        linearLayout.setLayoutParams(new ho9(-1, -2));
        return new vo9(linearLayout);
    }

    public void A(vo9 vo9Var) {
    }

    public void y(vo9 vo9Var) {
    }

    public void z(vo9 vo9Var) {
    }

    public void t(vo9 vo9Var, int i) {
    }
}

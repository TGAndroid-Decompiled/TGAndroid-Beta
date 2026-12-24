package org.telegram.ui.ActionBar;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.TextView;
import java.util.HashMap;
import org.telegram.ui.LaunchActivity;
public class AlertDialog$Builder {
    public final de a;
    public final boolean[] b;

    public AlertDialog$Builder(int i, k0c k0cVar, Context context) {
        this.b = new boolean[3];
        if (context == null && (context = bm.X(LaunchActivity.L1)) == null) {
            context = org.telegram.messenger.a.b;
        }
        this.a = a(i, k0cVar, context);
    }

    public de a(int i, k0c k0cVar, Context context) {
        return new de(i, k0cVar, context);
    }

    public final void b() {
        int i = de.k1;
        this.a.getClass();
    }

    public final void c(int i) {
        int i2 = (-i) - 1;
        if (i2 >= 0) {
            boolean[] zArr = this.b;
            if (i2 < zArr.length) {
                zArr[i2] = true;
            }
        }
    }

    public final void d() {
        this.a.O0 = 0.5f;
    }

    public final void e(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
        de deVar = this.a;
        deVar.Q = charSequenceArr;
        deVar.N = onClickListener;
    }

    public final void f(CharSequence charSequence) {
        this.a.U = charSequence;
    }

    public final void g(String str, vd vdVar) {
        de deVar = this.a;
        deVar.o0 = str;
        deVar.p0 = vdVar;
    }

    public final void h(String str, vd vdVar) {
        de deVar = this.a;
        deVar.s0 = str;
        deVar.t0 = vdVar;
    }

    public final void i(DialogInterface.OnDismissListener onDismissListener) {
        this.a.setOnDismissListener(onDismissListener);
    }

    public final void j(CharSequence charSequence, vd vdVar) {
        de deVar = this.a;
        deVar.m0 = charSequence;
        deVar.n0 = vdVar;
    }

    public final void k(CharSequence charSequence) {
        this.a.S = charSequence;
    }

    public final void l(int i, int i2, int i3, HashMap hashMap) {
        de deVar = this.a;
        deVar.Y = i;
        deVar.Z = i2;
        deVar.Q0 = false;
        deVar.d0 = i3;
        deVar.e0 = -1;
        deVar.a0 = hashMap;
    }

    public final void m(int i, k0c k0cVar) {
        de deVar = this.a;
        deVar.e0 = i;
        deVar.f0 = k0cVar;
        deVar.d0 = p0c.u0(i, k0cVar);
    }

    public final void n(View view) {
        de deVar = this.a;
        deVar.b = view;
        deVar.e = -2;
    }

    public final de o() {
        TextView textView;
        de deVar = this.a;
        deVar.show();
        int i = 0;
        while (true) {
            boolean[] zArr = this.b;
            if (i < zArr.length) {
                if (zArr[i] && (textView = (TextView) deVar.d(-(i + 1))) != null) {
                    r1c.X(textView, p0c.k7, deVar.j1);
                }
                i++;
            } else {
                return deVar;
            }
        }
    }

    public AlertDialog$Builder setTopImage(int i, int i2) {
        de deVar = this.a;
        deVar.V = i;
        deVar.d0 = i2;
        deVar.e0 = -1;
        return this;
    }

    public AlertDialog$Builder(Context context, k0c k0cVar) {
        this(0, k0cVar, context);
    }

    public AlertDialog$Builder(Context context) {
        this(0, null, context);
    }
}

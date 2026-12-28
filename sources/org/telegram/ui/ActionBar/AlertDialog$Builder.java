package org.telegram.ui.ActionBar;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.TextView;
import java.util.HashMap;
import org.telegram.ui.LaunchActivity;
public class AlertDialog$Builder {
    public final ze a;
    public final boolean[] b;

    public AlertDialog$Builder(int i, wie wieVar, Context context) {
        this.b = new boolean[3];
        if (context == null && (context = nm.X(LaunchActivity.N1)) == null) {
            context = org.telegram.messenger.a.b;
        }
        this.a = a(i, wieVar, context);
    }

    public ze a(int i, wie wieVar, Context context) {
        return new ze(i, wieVar, context);
    }

    public final void b() {
        int i = ze.n1;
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
        this.a.R0 = 0.5f;
    }

    public final void e(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
        ze zeVar = this.a;
        zeVar.T = charSequenceArr;
        zeVar.Q = onClickListener;
    }

    public final void f(CharSequence charSequence) {
        this.a.X = charSequence;
    }

    public final void g(String str, re reVar) {
        ze zeVar = this.a;
        zeVar.r0 = str;
        zeVar.s0 = reVar;
    }

    public final void h(String str, re reVar) {
        ze zeVar = this.a;
        zeVar.v0 = str;
        zeVar.w0 = reVar;
    }

    public final void i(DialogInterface.OnDismissListener onDismissListener) {
        this.a.setOnDismissListener(onDismissListener);
    }

    public final void j(CharSequence charSequence, re reVar) {
        ze zeVar = this.a;
        zeVar.p0 = charSequence;
        zeVar.q0 = reVar;
    }

    public final void k(CharSequence charSequence) {
        this.a.V = charSequence;
    }

    public final void l(int i, int i2, int i3, HashMap hashMap) {
        ze zeVar = this.a;
        zeVar.b0 = i;
        zeVar.c0 = i2;
        zeVar.T0 = false;
        zeVar.g0 = i3;
        zeVar.h0 = -1;
        zeVar.d0 = hashMap;
    }

    public final void m(int i, wie wieVar) {
        ze zeVar = this.a;
        zeVar.h0 = i;
        zeVar.i0 = wieVar;
        zeVar.g0 = aje.u0(i, wieVar);
    }

    public final void n(View view) {
        ze zeVar = this.a;
        zeVar.b = view;
        zeVar.e = -2;
    }

    public final ze o() {
        TextView textView;
        ze zeVar = this.a;
        zeVar.show();
        int i = 0;
        while (true) {
            boolean[] zArr = this.b;
            if (i < zArr.length) {
                if (zArr[i] && (textView = (TextView) zeVar.d(-(i + 1))) != null) {
                    cke.X(textView, aje.k7, zeVar.m1);
                }
                i++;
            } else {
                return zeVar;
            }
        }
    }

    public AlertDialog$Builder setTopImage(int i, int i2) {
        ze zeVar = this.a;
        zeVar.Y = i;
        zeVar.g0 = i2;
        zeVar.h0 = -1;
        return this;
    }

    public AlertDialog$Builder(Context context, wie wieVar) {
        this(0, wieVar, context);
    }

    public AlertDialog$Builder(Context context) {
        this(0, null, context);
    }
}

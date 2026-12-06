package org.telegram.ui.ActionBar;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.TextView;
import java.util.HashMap;
import org.telegram.ui.LaunchActivity;
public class AlertDialog$Builder {
    public final wd a;
    public final boolean[] b;

    public AlertDialog$Builder(int i, nvb nvbVar, Context context) {
        this.b = new boolean[3];
        if (context == null && (context = ul.X(LaunchActivity.H1)) == null) {
            context = org.telegram.messenger.a.b;
        }
        this.a = a(i, nvbVar, context);
    }

    public wd a(int i, nvb nvbVar, Context context) {
        return new wd(i, nvbVar, context);
    }

    public final void b() {
        int i = wd.s1;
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
        wd wdVar = this.a;
        wdVar.Q = charSequenceArr;
        wdVar.N = onClickListener;
    }

    public final void f(CharSequence charSequence) {
        this.a.U = charSequence;
    }

    public final void g(String str, td tdVar) {
        wd wdVar = this.a;
        wdVar.o0 = str;
        wdVar.p0 = tdVar;
    }

    public final void h(String str, td tdVar) {
        wd wdVar = this.a;
        wdVar.s0 = str;
        wdVar.t0 = tdVar;
    }

    public final void i(DialogInterface.OnDismissListener onDismissListener) {
        this.a.setOnDismissListener(onDismissListener);
    }

    public final void j(CharSequence charSequence, td tdVar) {
        wd wdVar = this.a;
        wdVar.m0 = charSequence;
        wdVar.n0 = tdVar;
    }

    public final void k(CharSequence charSequence) {
        this.a.S = charSequence;
    }

    public final void l(int i, int i2, int i3, HashMap hashMap) {
        wd wdVar = this.a;
        wdVar.Y = i;
        wdVar.Z = i2;
        wdVar.Q0 = false;
        wdVar.d0 = i3;
        wdVar.e0 = -1;
        wdVar.a0 = hashMap;
    }

    public final void m(int i, nvb nvbVar) {
        wd wdVar = this.a;
        wdVar.e0 = i;
        wdVar.f0 = nvbVar;
        wdVar.d0 = svb.w0(i, nvbVar);
    }

    public final void n(View view) {
        wd wdVar = this.a;
        wdVar.b = view;
        wdVar.e = -2;
    }

    public final wd o() {
        TextView textView;
        wd wdVar = this.a;
        wdVar.show();
        int i = 0;
        while (true) {
            boolean[] zArr = this.b;
            if (i < zArr.length) {
                if (zArr[i] && (textView = (TextView) wdVar.f(-(i + 1))) != null) {
                    qwb.X(textView, svb.q7, wdVar.r1);
                }
                i++;
            } else {
                return wdVar;
            }
        }
    }

    public AlertDialog$Builder setTopImage(int i, int i2) {
        wd wdVar = this.a;
        wdVar.V = i;
        wdVar.d0 = i2;
        wdVar.e0 = -1;
        return this;
    }

    public AlertDialog$Builder(Context context, nvb nvbVar) {
        this(0, nvbVar, context);
    }

    public AlertDialog$Builder(Context context) {
        this(0, null, context);
    }
}

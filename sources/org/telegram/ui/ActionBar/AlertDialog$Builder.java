package org.telegram.ui.ActionBar;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.TextView;
import java.util.HashMap;
import org.telegram.ui.LaunchActivity;
public class AlertDialog$Builder {
    public final qd a;
    public final boolean[] b;

    public AlertDialog$Builder(int i, stb stbVar, Context context) {
        this.b = new boolean[3];
        if (context == null && (context = pl.X(LaunchActivity.H1)) == null) {
            context = org.telegram.messenger.a.b;
        }
        this.a = a(i, stbVar, context);
    }

    public qd a(int i, stb stbVar, Context context) {
        return new qd(i, stbVar, context);
    }

    public final void b() {
        int i = qd.k1;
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
        qd qdVar = this.a;
        qdVar.Q = charSequenceArr;
        qdVar.N = onClickListener;
    }

    public final void f(CharSequence charSequence) {
        this.a.U = charSequence;
    }

    public final void g(String str, nd ndVar) {
        qd qdVar = this.a;
        qdVar.o0 = str;
        qdVar.p0 = ndVar;
    }

    public final void h(String str, nd ndVar) {
        qd qdVar = this.a;
        qdVar.s0 = str;
        qdVar.t0 = ndVar;
    }

    public final void i(DialogInterface.OnDismissListener onDismissListener) {
        this.a.setOnDismissListener(onDismissListener);
    }

    public final void j(CharSequence charSequence, nd ndVar) {
        qd qdVar = this.a;
        qdVar.m0 = charSequence;
        qdVar.n0 = ndVar;
    }

    public final void k(CharSequence charSequence) {
        this.a.S = charSequence;
    }

    public final void l(int i, int i2, int i3, HashMap hashMap) {
        qd qdVar = this.a;
        qdVar.Y = i;
        qdVar.Z = i2;
        qdVar.T0 = false;
        qdVar.d0 = i3;
        qdVar.e0 = -1;
        qdVar.a0 = hashMap;
    }

    public final void m(int i, stb stbVar) {
        qd qdVar = this.a;
        qdVar.e0 = i;
        qdVar.f0 = stbVar;
        qdVar.d0 = wtb.v0(i, stbVar);
    }

    public final void n(View view) {
        qd qdVar = this.a;
        qdVar.b = view;
        qdVar.e = -2;
    }

    public final qd o() {
        TextView textView;
        qd qdVar = this.a;
        qdVar.show();
        int i = 0;
        while (true) {
            boolean[] zArr = this.b;
            if (i < zArr.length) {
                if (zArr[i] && (textView = (TextView) qdVar.c(-(i + 1))) != null) {
                    uub.X(textView, wtb.q7, qdVar.j1);
                }
                i++;
            } else {
                return qdVar;
            }
        }
    }

    public AlertDialog$Builder setTopImage(int i, int i2) {
        qd qdVar = this.a;
        qdVar.V = i;
        qdVar.d0 = i2;
        qdVar.e0 = -1;
        return this;
    }

    public AlertDialog$Builder(Context context, stb stbVar) {
        this(0, stbVar, context);
    }

    public AlertDialog$Builder(Context context) {
        this(0, null, context);
    }
}

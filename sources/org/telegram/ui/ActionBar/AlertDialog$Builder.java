package org.telegram.ui.ActionBar;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.TextView;
import java.util.HashMap;
import org.telegram.ui.LaunchActivity;
public class AlertDialog$Builder {
    public final pd a;
    public final boolean[] b;

    public AlertDialog$Builder(int i, stb stbVar, Context context) {
        this.b = new boolean[3];
        if (context == null && (context = ol.X(LaunchActivity.H1)) == null) {
            context = org.telegram.messenger.a.b;
        }
        this.a = a(i, stbVar, context);
    }

    public pd a(int i, stb stbVar, Context context) {
        return new pd(i, stbVar, context);
    }

    public final void b() {
        int i = pd.k1;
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
        pd pdVar = this.a;
        pdVar.Q = charSequenceArr;
        pdVar.N = onClickListener;
    }

    public final void f(CharSequence charSequence) {
        this.a.U = charSequence;
    }

    public final void g(String str, md mdVar) {
        pd pdVar = this.a;
        pdVar.o0 = str;
        pdVar.p0 = mdVar;
    }

    public final void h(String str, md mdVar) {
        pd pdVar = this.a;
        pdVar.s0 = str;
        pdVar.t0 = mdVar;
    }

    public final void i(DialogInterface.OnDismissListener onDismissListener) {
        this.a.setOnDismissListener(onDismissListener);
    }

    public final void j(CharSequence charSequence, md mdVar) {
        pd pdVar = this.a;
        pdVar.m0 = charSequence;
        pdVar.n0 = mdVar;
    }

    public final void k(CharSequence charSequence) {
        this.a.S = charSequence;
    }

    public final void l(int i, int i2, int i3, HashMap hashMap) {
        pd pdVar = this.a;
        pdVar.Y = i;
        pdVar.Z = i2;
        pdVar.T0 = false;
        pdVar.d0 = i3;
        pdVar.e0 = -1;
        pdVar.a0 = hashMap;
    }

    public final void m(int i, stb stbVar) {
        pd pdVar = this.a;
        pdVar.e0 = i;
        pdVar.f0 = stbVar;
        pdVar.d0 = xtb.v0(i, stbVar);
    }

    public final void n(View view) {
        pd pdVar = this.a;
        pdVar.b = view;
        pdVar.e = -2;
    }

    public final pd o() {
        TextView textView;
        pd pdVar = this.a;
        pdVar.show();
        int i = 0;
        while (true) {
            boolean[] zArr = this.b;
            if (i < zArr.length) {
                if (zArr[i] && (textView = (TextView) pdVar.c(-(i + 1))) != null) {
                    vub.X(textView, xtb.q7, pdVar.j1);
                }
                i++;
            } else {
                return pdVar;
            }
        }
    }

    public AlertDialog$Builder setTopImage(int i, int i2) {
        pd pdVar = this.a;
        pdVar.V = i;
        pdVar.d0 = i2;
        pdVar.e0 = -1;
        return this;
    }

    public AlertDialog$Builder(Context context, stb stbVar) {
        this(0, stbVar, context);
    }

    public AlertDialog$Builder(Context context) {
        this(0, null, context);
    }
}

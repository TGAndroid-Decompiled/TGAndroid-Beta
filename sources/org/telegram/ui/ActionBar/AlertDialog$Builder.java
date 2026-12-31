package org.telegram.ui.ActionBar;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.TextView;
import java.util.HashMap;
import org.telegram.ui.LaunchActivity;
public class AlertDialog$Builder {
    public final bf a;
    public final boolean[] b;

    public AlertDialog$Builder(int i, wue wueVar, Context context) {
        this.b = new boolean[3];
        if (context == null && (context = pm.X(LaunchActivity.N1)) == null) {
            context = org.telegram.messenger.a.b;
        }
        this.a = a(i, wueVar, context);
    }

    public bf a(int i, wue wueVar, Context context) {
        return new bf(i, wueVar, context);
    }

    public final void b() {
        int i = bf.n1;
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
        bf bfVar = this.a;
        bfVar.T = charSequenceArr;
        bfVar.Q = onClickListener;
    }

    public final void f(CharSequence charSequence) {
        this.a.X = charSequence;
    }

    public final void g(String str, te teVar) {
        bf bfVar = this.a;
        bfVar.r0 = str;
        bfVar.s0 = teVar;
    }

    public final void h(String str, te teVar) {
        bf bfVar = this.a;
        bfVar.v0 = str;
        bfVar.w0 = teVar;
    }

    public final void i(DialogInterface.OnDismissListener onDismissListener) {
        this.a.setOnDismissListener(onDismissListener);
    }

    public final void j(CharSequence charSequence, te teVar) {
        bf bfVar = this.a;
        bfVar.p0 = charSequence;
        bfVar.q0 = teVar;
    }

    public final void k(CharSequence charSequence) {
        this.a.V = charSequence;
    }

    public final void l(int i, int i2, int i3, HashMap hashMap) {
        bf bfVar = this.a;
        bfVar.b0 = i;
        bfVar.c0 = i2;
        bfVar.T0 = false;
        bfVar.g0 = i3;
        bfVar.h0 = -1;
        bfVar.d0 = hashMap;
    }

    public final void m(int i, wue wueVar) {
        bf bfVar = this.a;
        bfVar.h0 = i;
        bfVar.i0 = wueVar;
        bfVar.g0 = ave.u0(i, wueVar);
    }

    public final void n(View view) {
        bf bfVar = this.a;
        bfVar.b = view;
        bfVar.e = -2;
    }

    public final bf o() {
        TextView textView;
        bf bfVar = this.a;
        bfVar.show();
        int i = 0;
        while (true) {
            boolean[] zArr = this.b;
            if (i < zArr.length) {
                if (zArr[i] && (textView = (TextView) bfVar.d(-(i + 1))) != null) {
                    bwe.X(textView, ave.k7, bfVar.m1);
                }
                i++;
            } else {
                return bfVar;
            }
        }
    }

    public AlertDialog$Builder setTopImage(int i, int i2) {
        bf bfVar = this.a;
        bfVar.Y = i;
        bfVar.g0 = i2;
        bfVar.h0 = -1;
        return this;
    }

    public AlertDialog$Builder(Context context, wue wueVar) {
        this(0, wueVar, context);
    }

    public AlertDialog$Builder(Context context) {
        this(0, null, context);
    }
}

package org.telegram.ui.ActionBar;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.TextView;
import java.util.HashMap;
import org.telegram.ui.LaunchActivity;
public class AlertDialog$Builder {
    public final ie a;
    public final boolean[] b;

    public AlertDialog$Builder(int i, wqb wqbVar, Context context) {
        this.b = new boolean[3];
        if (context == null && (context = hm.W(LaunchActivity.H1)) == null) {
            context = org.telegram.messenger.a.b;
        }
        this.a = a(i, wqbVar, context);
    }

    public ie a(int i, wqb wqbVar, Context context) {
        return new ie(i, wqbVar, context);
    }

    public final void b() {
        int i = ie.k1;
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
        ie ieVar = this.a;
        ieVar.Q = charSequenceArr;
        ieVar.N = onClickListener;
    }

    public final void f(CharSequence charSequence) {
        this.a.U = charSequence;
    }

    public final void g(String str, fe feVar) {
        ie ieVar = this.a;
        ieVar.o0 = str;
        ieVar.p0 = feVar;
    }

    public final void h(String str, fe feVar) {
        ie ieVar = this.a;
        ieVar.s0 = str;
        ieVar.t0 = feVar;
    }

    public final void i(DialogInterface.OnDismissListener onDismissListener) {
        this.a.setOnDismissListener(onDismissListener);
    }

    public final void j(CharSequence charSequence, fe feVar) {
        ie ieVar = this.a;
        ieVar.m0 = charSequence;
        ieVar.n0 = feVar;
    }

    public final void k(CharSequence charSequence) {
        this.a.S = charSequence;
    }

    public final void l(int i, int i2, int i3, HashMap hashMap) {
        ie ieVar = this.a;
        ieVar.Y = i;
        ieVar.Z = i2;
        ieVar.T0 = false;
        ieVar.d0 = i3;
        ieVar.e0 = -1;
        ieVar.a0 = hashMap;
    }

    public final void m(int i, wqb wqbVar) {
        ie ieVar = this.a;
        ieVar.e0 = i;
        ieVar.f0 = wqbVar;
        ieVar.d0 = brb.v0(i, wqbVar);
    }

    public final void n(View view) {
        ie ieVar = this.a;
        ieVar.b = view;
        ieVar.e = -2;
    }

    public final ie o() {
        TextView textView;
        ie ieVar = this.a;
        ieVar.show();
        int i = 0;
        while (true) {
            boolean[] zArr = this.b;
            if (i < zArr.length) {
                if (zArr[i] && (textView = (TextView) ieVar.c(-(i + 1))) != null) {
                    asb.X(textView, brb.q7, ieVar.j1);
                }
                i++;
            } else {
                return ieVar;
            }
        }
    }

    public AlertDialog$Builder setTopImage(int i, int i2) {
        ie ieVar = this.a;
        ieVar.V = i;
        ieVar.d0 = i2;
        ieVar.e0 = -1;
        return this;
    }

    public AlertDialog$Builder(Context context, wqb wqbVar) {
        this(0, wqbVar, context);
    }

    public AlertDialog$Builder(Context context) {
        this(0, null, context);
    }
}

package org.telegram.ui.ActionBar;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.TextView;
import java.util.HashMap;
import org.telegram.ui.LaunchActivity;
public class AlertDialog$Builder {
    public final ce a;
    public final boolean[] b;

    public AlertDialog$Builder(int i, ewb ewbVar, Context context) {
        this.b = new boolean[3];
        if (context == null && (context = am.X(LaunchActivity.I1)) == null) {
            context = org.telegram.messenger.a.b;
        }
        this.a = a(i, ewbVar, context);
    }

    public ce a(int i, ewb ewbVar, Context context) {
        return new ce(i, ewbVar, context);
    }

    public final void b() {
        int i = ce.k1;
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
        ce ceVar = this.a;
        ceVar.Q = charSequenceArr;
        ceVar.N = onClickListener;
    }

    public final void f(CharSequence charSequence) {
        this.a.U = charSequence;
    }

    public final void g(String str, ud udVar) {
        ce ceVar = this.a;
        ceVar.o0 = str;
        ceVar.p0 = udVar;
    }

    public final void h(String str, ud udVar) {
        ce ceVar = this.a;
        ceVar.s0 = str;
        ceVar.t0 = udVar;
    }

    public final void i(DialogInterface.OnDismissListener onDismissListener) {
        this.a.setOnDismissListener(onDismissListener);
    }

    public final void j(CharSequence charSequence, ud udVar) {
        ce ceVar = this.a;
        ceVar.m0 = charSequence;
        ceVar.n0 = udVar;
    }

    public final void k(CharSequence charSequence) {
        this.a.S = charSequence;
    }

    public final void l(int i, int i2, int i3, HashMap hashMap) {
        ce ceVar = this.a;
        ceVar.Y = i;
        ceVar.Z = i2;
        ceVar.Q0 = false;
        ceVar.d0 = i3;
        ceVar.e0 = -1;
        ceVar.a0 = hashMap;
    }

    public final void m(int i, ewb ewbVar) {
        ce ceVar = this.a;
        ceVar.e0 = i;
        ceVar.f0 = ewbVar;
        ceVar.d0 = jwb.w0(i, ewbVar);
    }

    public final void n(View view) {
        ce ceVar = this.a;
        ceVar.b = view;
        ceVar.e = -2;
    }

    public final ce o() {
        TextView textView;
        ce ceVar = this.a;
        ceVar.show();
        int i = 0;
        while (true) {
            boolean[] zArr = this.b;
            if (i < zArr.length) {
                if (zArr[i] && (textView = (TextView) ceVar.d(-(i + 1))) != null) {
                    hxb.X(textView, jwb.q7, ceVar.j1);
                }
                i++;
            } else {
                return ceVar;
            }
        }
    }

    public AlertDialog$Builder setTopImage(int i, int i2) {
        ce ceVar = this.a;
        ceVar.V = i;
        ceVar.d0 = i2;
        ceVar.e0 = -1;
        return this;
    }

    public AlertDialog$Builder(Context context, ewb ewbVar) {
        this(0, ewbVar, context);
    }

    public AlertDialog$Builder(Context context) {
        this(0, null, context);
    }
}

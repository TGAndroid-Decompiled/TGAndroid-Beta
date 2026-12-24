package org.telegram.ui.ActionBar;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.TextView;
import java.util.HashMap;
import org.telegram.ui.LaunchActivity;
public class AlertDialog$Builder {
    public final ef a;
    public final boolean[] b;

    public AlertDialog$Builder(int i, h8c h8cVar, Context context) {
        this.b = new boolean[3];
        if (context == null && (context = cn.X(LaunchActivity.O1)) == null) {
            context = org.telegram.messenger.a.b;
        }
        this.a = a(i, h8cVar, context);
    }

    public ef a(int i, h8c h8cVar, Context context) {
        return new ef(i, h8cVar, context);
    }

    public final void b() {
        int i = ef.n1;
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
        ef efVar = this.a;
        efVar.T = charSequenceArr;
        efVar.Q = onClickListener;
    }

    public final void f(CharSequence charSequence) {
        this.a.X = charSequence;
    }

    public final void g(String str, we weVar) {
        ef efVar = this.a;
        efVar.r0 = str;
        efVar.s0 = weVar;
    }

    public final void h(String str, we weVar) {
        ef efVar = this.a;
        efVar.v0 = str;
        efVar.w0 = weVar;
    }

    public final void i(DialogInterface.OnDismissListener onDismissListener) {
        this.a.setOnDismissListener(onDismissListener);
    }

    public final void j(CharSequence charSequence, we weVar) {
        ef efVar = this.a;
        efVar.p0 = charSequence;
        efVar.q0 = weVar;
    }

    public final void k(CharSequence charSequence) {
        this.a.V = charSequence;
    }

    public final void l(int i, int i2, int i3, HashMap hashMap) {
        ef efVar = this.a;
        efVar.b0 = i;
        efVar.c0 = i2;
        efVar.T0 = false;
        efVar.g0 = i3;
        efVar.h0 = -1;
        efVar.d0 = hashMap;
    }

    public final void m(int i, h8c h8cVar) {
        ef efVar = this.a;
        efVar.h0 = i;
        efVar.i0 = h8cVar;
        efVar.g0 = l8c.u0(i, h8cVar);
    }

    public final void n(View view) {
        ef efVar = this.a;
        efVar.b = view;
        efVar.e = -2;
    }

    public final ef o() {
        TextView textView;
        ef efVar = this.a;
        efVar.show();
        int i = 0;
        while (true) {
            boolean[] zArr = this.b;
            if (i < zArr.length) {
                if (zArr[i] && (textView = (TextView) efVar.d(-(i + 1))) != null) {
                    n9c.X(textView, l8c.k7, efVar.m1);
                }
                i++;
            } else {
                return efVar;
            }
        }
    }

    public AlertDialog$Builder setTopImage(int i, int i2) {
        ef efVar = this.a;
        efVar.Y = i;
        efVar.g0 = i2;
        efVar.h0 = -1;
        return this;
    }

    public AlertDialog$Builder(Context context, h8c h8cVar) {
        this(0, h8cVar, context);
    }

    public AlertDialog$Builder(Context context) {
        this(0, null, context);
    }
}

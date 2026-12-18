package org.telegram.ui.ActionBar;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.TextView;
import java.util.HashMap;
import org.telegram.ui.LaunchActivity;
public class AlertDialog$Builder {
    public final ee a;
    public final boolean[] b;

    public AlertDialog$Builder(int i, f6c f6cVar, Context context) {
        this.b = new boolean[3];
        if (context == null && (context = cm.X(LaunchActivity.L1)) == null) {
            context = org.telegram.messenger.a.b;
        }
        this.a = a(i, f6cVar, context);
    }

    public ee a(int i, f6c f6cVar, Context context) {
        return new ee(i, f6cVar, context);
    }

    public final void b() {
        int i = ee.n1;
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
        ee eeVar = this.a;
        eeVar.T = charSequenceArr;
        eeVar.Q = onClickListener;
    }

    public final void f(CharSequence charSequence) {
        this.a.X = charSequence;
    }

    public final void g(String str, wd wdVar) {
        ee eeVar = this.a;
        eeVar.r0 = str;
        eeVar.s0 = wdVar;
    }

    public final void h(String str, wd wdVar) {
        ee eeVar = this.a;
        eeVar.v0 = str;
        eeVar.w0 = wdVar;
    }

    public final void i(DialogInterface.OnDismissListener onDismissListener) {
        this.a.setOnDismissListener(onDismissListener);
    }

    public final void j(CharSequence charSequence, wd wdVar) {
        ee eeVar = this.a;
        eeVar.p0 = charSequence;
        eeVar.q0 = wdVar;
    }

    public final void k(CharSequence charSequence) {
        this.a.V = charSequence;
    }

    public final void l(int i, int i2, int i3, HashMap hashMap) {
        ee eeVar = this.a;
        eeVar.b0 = i;
        eeVar.c0 = i2;
        eeVar.T0 = false;
        eeVar.g0 = i3;
        eeVar.h0 = -1;
        eeVar.d0 = hashMap;
    }

    public final void m(int i, f6c f6cVar) {
        ee eeVar = this.a;
        eeVar.h0 = i;
        eeVar.i0 = f6cVar;
        eeVar.g0 = j6c.u0(i, f6cVar);
    }

    public final void n(View view) {
        ee eeVar = this.a;
        eeVar.b = view;
        eeVar.e = -2;
    }

    public final ee o() {
        TextView textView;
        ee eeVar = this.a;
        eeVar.show();
        int i = 0;
        while (true) {
            boolean[] zArr = this.b;
            if (i < zArr.length) {
                if (zArr[i] && (textView = (TextView) eeVar.d(-(i + 1))) != null) {
                    m7c.X(textView, j6c.k7, eeVar.m1);
                }
                i++;
            } else {
                return eeVar;
            }
        }
    }

    public AlertDialog$Builder setTopImage(int i, int i2) {
        ee eeVar = this.a;
        eeVar.Y = i;
        eeVar.g0 = i2;
        eeVar.h0 = -1;
        return this;
    }

    public AlertDialog$Builder(Context context, f6c f6cVar) {
        this(0, f6cVar, context);
    }

    public AlertDialog$Builder(Context context) {
        this(0, null, context);
    }
}

package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class yr3 extends LinearLayout {
    public final TextView a;
    public final TextView b;
    public final LimitPreviewView c;

    public yr3(Context context, wue wueVar) {
        super(context);
        setOrientation(1);
        setPadding(pm.M(6.0f), 0, pm.M(6.0f), 0);
        TextView textView = new TextView(context);
        this.a = textView;
        os2.t(textView, 1, 15.0f);
        bwe.X(textView, ave.A6, wueVar);
        addView(textView, g2i.q(-1, -2, 0.0f, 0, 16, 0, 16, 0));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        bwe.X(textView2, ave.s6, wueVar);
        textView2.setTextSize(1, 14.0f);
        addView(textView2, g2i.q(-1, -2, 0.0f, 0, 16, 1, 16, 0));
        LimitPreviewView limitPreviewView = new LimitPreviewView(context, 0, 10, 20, wueVar);
        this.c = limitPreviewView;
        addView(limitPreviewView, g2i.q(-1, -2, 0.0f, 0, 0, 8, 0, 21));
    }

    public final void a(xr3 xr3Var) {
        this.a.setText(xr3Var.a);
        this.b.setText(xr3Var.b);
        LimitPreviewView limitPreviewView = this.c;
        limitPreviewView.w.setText(String.format("%d", Integer.valueOf(xr3Var.d)));
        limitPreviewView.x.setText(String.format("%d", Integer.valueOf(xr3Var.c)));
    }
}

package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class vw3 extends LinearLayout {
    public final TextView a;
    public final TextView b;
    public final LimitPreviewView c;

    public vw3(Context context, h8c h8cVar) {
        super(context);
        setOrientation(1);
        setPadding(cn.M(6.0f), 0, cn.M(6.0f), 0);
        TextView textView = new TextView(context);
        this.a = textView;
        ax2.t(textView, 1, 15.0f);
        n9c.X(textView, l8c.A6, h8cVar);
        addView(textView, mgf.q(-1, -2, 0.0f, 0, 16, 0, 16, 0));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        n9c.X(textView2, l8c.s6, h8cVar);
        textView2.setTextSize(1, 14.0f);
        addView(textView2, mgf.q(-1, -2, 0.0f, 0, 16, 1, 16, 0));
        LimitPreviewView limitPreviewView = new LimitPreviewView(context, 0, 10, 20, h8cVar);
        this.c = limitPreviewView;
        addView(limitPreviewView, mgf.q(-1, -2, 0.0f, 0, 0, 8, 0, 21));
    }

    public final void a(uw3 uw3Var) {
        this.a.setText(uw3Var.a);
        this.b.setText(uw3Var.b);
        LimitPreviewView limitPreviewView = this.c;
        limitPreviewView.w.setText(String.format("%d", Integer.valueOf(uw3Var.d)));
        limitPreviewView.x.setText(String.format("%d", Integer.valueOf(uw3Var.c)));
    }
}

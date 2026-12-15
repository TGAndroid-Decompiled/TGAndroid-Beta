package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class ys3 extends LinearLayout {
    public final TextView a;
    public final TextView b;
    public final LimitPreviewView c;

    public ys3(Context context, cyb cybVar) {
        super(context);
        setOrientation(1);
        setPadding(bm.M(6.0f), 0, bm.M(6.0f), 0);
        TextView textView = new TextView(context);
        this.a = textView;
        zu2.r(textView, 1, 15.0f);
        izb.X(textView, gyb.A6, cybVar);
        addView(textView, l3f.q(-1, -2, 0.0f, 0, 16, 0, 16, 0));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        izb.X(textView2, gyb.s6, cybVar);
        textView2.setTextSize(1, 14.0f);
        addView(textView2, l3f.q(-1, -2, 0.0f, 0, 16, 1, 16, 0));
        LimitPreviewView limitPreviewView = new LimitPreviewView(context, 0, 10, 20, cybVar);
        this.c = limitPreviewView;
        addView(limitPreviewView, l3f.q(-1, -2, 0.0f, 0, 0, 8, 0, 21));
    }

    public final void a(xs3 xs3Var) {
        this.a.setText(xs3Var.a);
        this.b.setText(xs3Var.b);
        LimitPreviewView limitPreviewView = this.c;
        limitPreviewView.w.setText(String.format("%d", Integer.valueOf(xs3Var.d)));
        limitPreviewView.x.setText(String.format("%d", Integer.valueOf(xs3Var.c)));
    }
}

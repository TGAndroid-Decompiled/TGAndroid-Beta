package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class wi extends wf9 {
    public final mg j1;

    public wi(Context context, int i, d73 d73Var, mg mgVar) {
        super(1, d73Var, context, true);
        int i2;
        this.j1 = mgVar;
        this.u0 = false;
        this.t0 = false;
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        this.N = scrollView;
        FrameLayout frameLayout = new FrameLayout(context);
        scrollView.addView(frameLayout, vxe.x(-1, -2, 51));
        ?? imageView = new ImageView(context);
        imageView.f(2131624180, 120, 120, null);
        imageView.d();
        frameLayout.addView((View) imageView, vxe.d(160, 160.0f, 49, 17.0f, 14.0f, 17.0f, 0.0f));
        TextView textView = new TextView(context);
        zo8.v(textView, 1, 24.0f);
        cub.X(textView, etb.j5, d73Var);
        if (i == 0) {
            textView.setText(ue6.M0(2131745905, null));
        } else if (i == 6) {
            textView.setText(ue6.M0(2131745907, null));
        } else if (i == 1) {
            textView.setText(ue6.M0(2131745904, null));
        } else if (i == 2) {
            textView.setText(ue6.M0(2131745908, null));
        } else if (i == 5) {
            textView.setText(ue6.M0(2131745906, null));
        } else if (i == 100) {
            textView.setText(ue6.M0(2131745944, null));
        }
        TextView l = zo8.l(frameLayout, textView, vxe.d(-2, -2.0f, 49, 17.0f, 197.0f, 17.0f, 0.0f), context);
        l.setTextSize(1, 14.0f);
        cub.X(l, etb.r5, d73Var);
        nm9.p(l, 1, null, 2131745931);
        frameLayout.addView(l, vxe.d(-2, -2.0f, 49, 30.0f, 235.0f, 30.0f, 44.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.i1 = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        cub.D(editTextBoldCursor, etb.H6, d73Var);
        int i3 = etb.G6;
        cub.X(editTextBoldCursor, i3, d73Var);
        editTextBoldCursor.setBackgroundDrawable(null);
        cub.F(editTextBoldCursor, etb.k6, etb.l6, etb.p7, d73Var);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        if (ue6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        editTextBoldCursor.setGravity(i2);
        editTextBoldCursor.setInputType(180224);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setHint(ue6.M0(2131745932, null));
        cub.l(editTextBoldCursor, 30, i3, d73Var);
        editTextBoldCursor.setCursorSize(gl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setOnEditorActionListener(new j(this, (byte) 20));
        frameLayout.addView(editTextBoldCursor, vxe.d(-1, 36.0f, 51, 17.0f, 305.0f, 17.0f, 0.0f));
        ?? frameLayout2 = new FrameLayout(context);
        View view = new View(context);
        frameLayout2.a = view;
        view.setBackground(wsb.f(etb.Fi, 8.0f));
        frameLayout2.addView(view, vxe.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        frameLayout2.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        cub.X(textView2, etb.Ji, d73Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(gl.o());
        frameLayout2.addView(textView2, vxe.e(-2, -2, 17));
        this.h1 = frameLayout2;
        frameLayout2.setBackground(null);
        frameLayout2.setText(ue6.M0(2131745922, null));
        g4f.a(frameLayout2);
        view.setOnClickListener(new w0(this, i, (byte) 22));
        frameLayout.addView((View) frameLayout2, vxe.d(-1, 50.0f, 51, 0.0f, 357.0f, 0.0f, 0.0f));
        this.O0 = true;
    }
}

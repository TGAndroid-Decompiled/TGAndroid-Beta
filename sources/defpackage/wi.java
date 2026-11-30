package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class wi extends kd9 {
    public final mg n1;

    public wi(Context context, int i, g63 g63Var, mg mgVar) {
        super(1, g63Var, context, true);
        int i2;
        this.n1 = mgVar;
        this.w0 = false;
        this.v0 = false;
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        this.O = scrollView;
        FrameLayout frameLayout = new FrameLayout(context);
        scrollView.addView(frameLayout, que.x(-1, -2, 51));
        ?? imageView = new ImageView(context);
        imageView.f(2131624180, 120, 120, null);
        imageView.d();
        frameLayout.addView((View) imageView, que.d(160, 160.0f, 49, 17.0f, 14.0f, 17.0f, 0.0f));
        TextView textView = new TextView(context);
        km8.v(textView, 1, 24.0f);
        nrb.X(textView, pqb.j5, g63Var);
        if (i == 0) {
            textView.setText(sc6.M0(2131745910, null));
        } else if (i == 6) {
            textView.setText(sc6.M0(2131745912, null));
        } else if (i == 1) {
            textView.setText(sc6.M0(2131745909, null));
        } else if (i == 2) {
            textView.setText(sc6.M0(2131745913, null));
        } else if (i == 5) {
            textView.setText(sc6.M0(2131745911, null));
        } else if (i == 100) {
            textView.setText(sc6.M0(2131745949, null));
        }
        TextView l = km8.l(frameLayout, textView, que.d(-2, -2.0f, 49, 17.0f, 197.0f, 17.0f, 0.0f), context);
        l.setTextSize(1, 14.0f);
        nrb.X(l, pqb.r5, g63Var);
        ck9.q(l, 1, null, 2131745936);
        frameLayout.addView(l, que.d(-2, -2.0f, 49, 30.0f, 235.0f, 30.0f, 44.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.m1 = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        nrb.D(editTextBoldCursor, pqb.H6, g63Var);
        int i3 = pqb.G6;
        nrb.X(editTextBoldCursor, i3, g63Var);
        editTextBoldCursor.setBackgroundDrawable(null);
        nrb.F(editTextBoldCursor, pqb.k6, pqb.l6, pqb.p7, g63Var);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        if (sc6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        editTextBoldCursor.setGravity(i2);
        editTextBoldCursor.setInputType(180224);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setHint(sc6.M0(2131745937, null));
        nrb.l(editTextBoldCursor, 30, i3, g63Var);
        editTextBoldCursor.setCursorSize(gl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setOnEditorActionListener(new j(this, (byte) 20));
        frameLayout.addView(editTextBoldCursor, que.d(-1, 36.0f, 51, 17.0f, 305.0f, 17.0f, 0.0f));
        ?? frameLayout2 = new FrameLayout(context);
        View view = new View(context);
        frameLayout2.a = view;
        view.setBackground(gqb.f(pqb.Fi, 8.0f));
        frameLayout2.addView(view, que.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        frameLayout2.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        nrb.X(textView2, pqb.Ji, g63Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(gl.o());
        frameLayout2.addView(textView2, que.e(-2, -2, 17));
        this.l1 = frameLayout2;
        frameLayout2.setBackground(null);
        frameLayout2.setText(sc6.M0(2131745927, null));
        g1f.a(frameLayout2);
        view.setOnClickListener(new w0(this, i, (byte) 21));
        frameLayout.addView((View) frameLayout2, que.d(-1, 50.0f, 51, 0.0f, 357.0f, 0.0f, 0.0f));
        this.Q0 = true;
    }
}

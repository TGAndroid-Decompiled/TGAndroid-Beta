package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class wi extends vf9 {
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
        scrollView.addView(frameLayout, uxe.x(-1, -2, 51));
        ?? imageView = new ImageView(context);
        imageView.f(2131624180, 120, 120, null);
        imageView.d();
        frameLayout.addView((View) imageView, uxe.d(160, 160.0f, 49, 17.0f, 14.0f, 17.0f, 0.0f));
        TextView textView = new TextView(context);
        yo8.v(textView, 1, 24.0f);
        aub.X(textView, ctb.j5, d73Var);
        if (i == 0) {
            textView.setText(ve6.M0(2131745910, null));
        } else if (i == 6) {
            textView.setText(ve6.M0(2131745912, null));
        } else if (i == 1) {
            textView.setText(ve6.M0(2131745909, null));
        } else if (i == 2) {
            textView.setText(ve6.M0(2131745913, null));
        } else if (i == 5) {
            textView.setText(ve6.M0(2131745911, null));
        } else if (i == 100) {
            textView.setText(ve6.M0(2131745949, null));
        }
        TextView l = yo8.l(frameLayout, textView, uxe.d(-2, -2.0f, 49, 17.0f, 197.0f, 17.0f, 0.0f), context);
        l.setTextSize(1, 14.0f);
        aub.X(l, ctb.r5, d73Var);
        mm9.p(l, 1, null, 2131745936);
        frameLayout.addView(l, uxe.d(-2, -2.0f, 49, 30.0f, 235.0f, 30.0f, 44.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.i1 = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        aub.D(editTextBoldCursor, ctb.H6, d73Var);
        int i3 = ctb.G6;
        aub.X(editTextBoldCursor, i3, d73Var);
        editTextBoldCursor.setBackgroundDrawable(null);
        aub.F(editTextBoldCursor, ctb.k6, ctb.l6, ctb.p7, d73Var);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        if (ve6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        editTextBoldCursor.setGravity(i2);
        editTextBoldCursor.setInputType(180224);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setHint(ve6.M0(2131745937, null));
        aub.l(editTextBoldCursor, 30, i3, d73Var);
        editTextBoldCursor.setCursorSize(gl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setOnEditorActionListener(new j(this, (byte) 20));
        frameLayout.addView(editTextBoldCursor, uxe.d(-1, 36.0f, 51, 17.0f, 305.0f, 17.0f, 0.0f));
        ?? frameLayout2 = new FrameLayout(context);
        View view = new View(context);
        frameLayout2.a = view;
        view.setBackground(usb.f(ctb.Fi, 8.0f));
        frameLayout2.addView(view, uxe.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        frameLayout2.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        aub.X(textView2, ctb.Ji, d73Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(gl.o());
        frameLayout2.addView(textView2, uxe.e(-2, -2, 17));
        this.h1 = frameLayout2;
        frameLayout2.setBackground(null);
        frameLayout2.setText(ve6.M0(2131745927, null));
        f4f.a(frameLayout2);
        view.setOnClickListener(new w0(this, i, (byte) 21));
        frameLayout.addView((View) frameLayout2, uxe.d(-1, 50.0f, 51, 0.0f, 357.0f, 0.0f, 0.0f));
        this.O0 = true;
    }
}

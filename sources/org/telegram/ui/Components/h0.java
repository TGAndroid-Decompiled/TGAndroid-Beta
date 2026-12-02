package org.telegram.ui.Components;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.Components.ThemeEditorView;
public final class h0 extends FrameLayout {
    public final ImageView a;
    public final f0 b;
    public final ThemeEditorView.EditorAlert c;

    public h0(ThemeEditorView.EditorAlert editorAlert, Context context) {
        super(context);
        this.c = editorAlert;
        View view = new View(context);
        view.setBackgroundDrawable(xtb.b0(ol.M(18.0f), -854795));
        addView(view, tye.d(-1, 36.0f, 51, 14.0f, 11.0f, 14.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232757);
        imageView.setColorFilter(new PorterDuffColorFilter(-6182737, PorterDuff.Mode.MULTIPLY));
        addView(imageView, tye.d(36, 36.0f, 51, 16.0f, 11.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.a = imageView2;
        imageView2.setScaleType(scaleType);
        hl2 hl2Var = new hl2();
        imageView2.setImageDrawable(hl2Var);
        hl2Var.f = ol.M(7.0f);
        imageView2.setScaleX(0.1f);
        imageView2.setScaleY(0.1f);
        imageView2.setAlpha(0.0f);
        addView(imageView2, tye.d(36, 36.0f, 53, 14.0f, 11.0f, 14.0f, 0.0f));
        imageView2.setOnClickListener(new gya(this, (byte) 17));
        f0 f0Var = new f0(this, context);
        this.b = f0Var;
        f0Var.setTextSize(1, 16.0f);
        f0Var.setHintTextColor(-6774617);
        f0Var.setTextColor(-14540254);
        f0Var.setBackgroundDrawable(null);
        f0Var.setPadding(0, 0, 0, 0);
        f0Var.setMaxLines(1);
        f0Var.setLines(1);
        f0Var.setSingleLine(true);
        f0Var.setImeOptions(268435459);
        f0Var.setHint(pf6.M0(2131745551, null));
        f0Var.setCursorColor(-11491093);
        f0Var.setCursorSize(ol.M(20.0f));
        f0Var.setCursorWidth(1.5f);
        addView(f0Var, tye.d(-1, 40.0f, 51, 54.0f, 9.0f, 46.0f, 0.0f));
        f0Var.addTextChangedListener(new g0(this));
        f0Var.setOnEditorActionListener(new defpackage.j(this, (byte) 26));
    }
}

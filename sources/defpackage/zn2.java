package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class zn2 extends my0 {
    public static final int t1 = 0;
    public final zh2 l1;
    public final ImageView m1;
    public final rn2 n1;
    private Path o1;
    public int p1;
    public uu2 q1;
    public ry r1;
    public boolean s1;

    public zn2(Context context, wqb wqbVar) {
        super(1, wqbVar, context, true);
        this.o1 = new Path();
        K(-14342875);
        Drawable mutate = context.getResources().getDrawable(2131232745).mutate();
        this.s0 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-14342875, PorterDuff.Mode.MULTIPLY));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, hm.L(16.0f), 0, 0);
        ImageView imageView = new ImageView(context);
        this.m1 = imageView;
        imageView.setImageResource(2131232555);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView.setBackground(brb.f0(1090519039, 1, -1));
        imageView.setOnClickListener(new tc1(this, context, (byte) 22));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131231246);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(brb.f0(1090519039, 1, -1));
        imageView2.setOnClickListener(new l81(this, (byte) 17));
        rn2 rn2Var = new rn2(this, context);
        this.n1 = rn2Var;
        rn2Var.c = 1.0f;
        rn2Var.a();
        rn2Var.invalidate();
        zh2 zh2Var = new zh2(context, (byte) 2);
        zh2Var.setOrientation(1);
        wn2 wn2Var = new wn2(this, context);
        zh2Var.b = wn2Var;
        wn2Var.a(this.p1);
        zh2Var.c = new vn2(this, context);
        zh2Var.d = new yn2(this, context);
        xlc xlcVar = new xlc(context, this.J0);
        xlcVar.setAdapter(new tn2(zh2Var, (byte) 0));
        zh2Var.addView(xlcVar, dve.l(1.0f, -1, 0));
        zh2Var.addView(rn2Var, dve.k(12.0f, 0.0f, 12.0f, 0.0f, -1, 48));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.addView(imageView, dve.o(28, 28));
        linearLayout2.addView(xlcVar.l(8, false), dve.q(-1, 40, 1.0f, 16, 12, 0, 12, 0));
        linearLayout2.addView(imageView2, dve.o(28, 28));
        zh2Var.addView(linearLayout2, dve.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
        this.l1 = zh2Var;
        linearLayout.addView(zh2Var, dve.o(-1, 0));
        qn2 qn2Var = new qn2(this, context, linearLayout);
        qn2Var.addView(linearLayout);
        this.O = qn2Var;
    }

    public final void F0(int i, int i2) {
        boolean z;
        float B;
        View findFocus;
        if (!this.s1) {
            if (i2 != 2) {
                return;
            }
            this.s1 = true;
        }
        zh2 zh2Var = this.l1;
        if (i2 != 5 && (findFocus = zh2Var.findFocus()) != null) {
            findFocus.clearFocus();
            hm.t1(findFocus);
        }
        if (i2 != 3) {
            ((wn2) zh2Var.b).a(i);
        }
        if (i2 != 0) {
            vn2 vn2Var = (vn2) zh2Var.c;
            if (i2 != 1) {
                z = true;
            } else {
                z = false;
            }
            vn2Var.n.p1 = i;
            float[] fArr = vn2Var.h;
            Color.colorToHSV(i, fArr);
            if (z) {
                float f = (fArr[1] * 0.5f) + 1.0f;
                float f2 = fArr[2];
                if (f2 <= 0.5f) {
                    B = 1.0f - (((1.0f - f2) * 0.22000003f) + 0.78f);
                } else {
                    B = ow6.B(1.0f, f2, 0.22f, 1.0f);
                }
                vn2Var.d = f - B;
                vn2Var.e = fArr[0] / 360.0f;
            }
            vn2Var.invalidate();
        }
        if (i2 != 1) {
            rn2 rn2Var = this.n1;
            rn2Var.c = Color.alpha(i) / 255.0f;
            rn2Var.a();
            rn2Var.invalidate();
        }
        yn2 yn2Var = (yn2) zh2Var.d;
        yn2Var.e = true;
        yn2Var.a.b();
        yn2Var.b.b();
        yn2Var.c.b();
        EditTextBoldCursor editTextBoldCursor = yn2Var.d;
        if (!editTextBoldCursor.isFocused()) {
            int selectionStart = editTextBoldCursor.getSelectionStart();
            int selectionEnd = editTextBoldCursor.getSelectionEnd();
            StringBuilder sb = new StringBuilder(Integer.toHexString(yn2Var.f.p1));
            while (sb.length() < 8) {
                sb.insert(0, "0");
            }
            editTextBoldCursor.setText(sb.toString().toUpperCase().substring(2));
            editTextBoldCursor.setSelection(selectionStart, selectionEnd);
        }
        yn2Var.e = false;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        uu2 uu2Var = this.q1;
        if (uu2Var != null) {
            uu2Var.accept(Integer.valueOf(this.p1));
        }
    }

    @Override
    public final void show() {
        ry ryVar = this.r1;
        boolean z = false;
        switch (ryVar.a) {
            case 6:
                if (((Bitmap) ryVar.c) != null) {
                    z = true;
                    break;
                }
                break;
        }
        if (!z) {
            this.m1.setVisibility(8);
        }
        super.show();
    }
}

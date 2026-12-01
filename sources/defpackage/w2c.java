package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class w2c extends LinearLayout implements xsb {
    public final atb a;
    public final ne0 b;
    public final t96 c;
    public final t96 d;
    public int e;
    public int f;

    public w2c(Context context, atb atbVar) {
        super(context);
        this.e = 90;
        this.a = atbVar;
        setOrientation(1);
        ne0 ne0Var = new ne0(context);
        this.b = ne0Var;
        ne0Var.getImageReceiver().N(1);
        ne0Var.getImageReceiver().M(1);
        ne0Var.setOnClickListener(new nxa(this, (byte) 21));
        addView(ne0Var, vxe.t(90, 90, 17, 0, 9, 0, 9));
        t96 t96Var = new t96(context, null);
        this.c = t96Var;
        t96Var.setTextSize(1, 20.0f);
        t96Var.setGravity(17);
        t96Var.setTypeface(gl.o());
        t96Var.setTextAlignment(4);
        addView(t96Var, vxe.t(-1, -2, 17, 48, 0, 48, 10));
        t96 t96Var2 = new t96(context, null);
        this.d = t96Var2;
        t96Var2.setTextSize(1, 14.0f);
        t96Var2.setGravity(17);
        t96Var2.setTextAlignment(4);
        addView(t96Var2, vxe.t(-1, -2, 17, 48, 0, 48, 17));
        updateColors();
    }

    public final void a(CharSequence charSequence, CharSequence charSequence2) {
        t96 t96Var = this.c;
        t96Var.setText(charSequence);
        t96Var.setVisibility(0);
        t96 t96Var2 = this.d;
        t96Var2.setText(charSequence2);
        t96Var2.setMaxWidth(kj5.a(charSequence2, t96Var2.getPaint()));
        t96Var2.requestLayout();
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.G6));
        hashSet.add(Integer.valueOf(etb.Xc));
        hashSet.add(Integer.valueOf(etb.B6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setEmoji(int i) {
        if (this.f != i) {
            this.f = i;
            t69 t69Var = new t69(i, gl.M(90.0f), gl.M(90.0f));
            ne0 ne0Var = this.b;
            ne0Var.setImageDrawable(t69Var);
            ne0Var.getImageReceiver().M(2);
        }
    }

    public void setEmojiSize(int i) {
        if (this.e != i) {
            this.e = i;
            updateColors();
        }
    }

    public void setEmojiStatic(int i) {
        if (this.f != i) {
            ne0 ne0Var = this.b;
            ne0Var.b();
            this.f = i;
            ne0Var.setImageResource(i);
        }
    }

    public void setText(CharSequence charSequence) {
        this.c.setVisibility(8);
        t96 t96Var = this.d;
        t96Var.setText(charSequence);
        t96Var.setMaxWidth(kj5.a(charSequence, t96Var.getPaint()));
        t96Var.requestLayout();
        updateColors();
    }

    @Override
    public final void updateColors() {
        int i;
        int i2 = etb.G6;
        atb atbVar = this.a;
        int v0 = etb.v0(i2, atbVar);
        t96 t96Var = this.c;
        t96Var.setTextColor(v0);
        int i3 = etb.Xc;
        t96Var.setLinkTextColor(etb.v0(i3, atbVar));
        if (t96Var.getVisibility() != 0) {
            i2 = etb.B6;
        }
        int v02 = etb.v0(i2, atbVar);
        t96 t96Var2 = this.d;
        t96Var2.setTextColor(v02);
        t96Var2.setLinkTextColor(etb.v0(i3, atbVar));
        int i4 = this.e;
        if (t96Var.getVisibility() == 0) {
            i = 0;
        } else {
            i = 9;
        }
        this.b.setLayoutParams(vxe.t(i4, i4, 17, 0, i, 0, 9));
    }
}

package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public abstract class wu3 extends FrameLayout implements ssb {
    public boolean E;
    public boolean a;
    public final tu3 b;
    public final vsb c;
    public final int d;
    public boolean e;
    public int f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final kl w;
    public int x;
    public final gn y;

    public wu3(Context context, sra sraVar, String str, boolean z, int i, vsb vsbVar) {
        super(context);
        int i2;
        this.f = -1;
        this.r = true;
        gn gnVar = new gn(false, true, true);
        this.y = gnVar;
        gnVar.n(0.2f, 160L, q53.h);
        gnVar.w(gl.M(15.33f));
        gnVar.b = 5;
        this.d = i;
        tu3 tu3Var = new tu3(this, context, sraVar, vsbVar, z);
        this.b = tu3Var;
        fv3 editText = tu3Var.getEditText();
        editText.setDelegate(new t07(this, editText, (byte) 23));
        tu3Var.setWillNotDraw(false);
        this.w = new kl(tu3Var);
        gnVar.setCallback(tu3Var);
        editText.setTextSize(1, 17.0f);
        xtb.D(editText, zsb.H6, vsbVar);
        int i3 = zsb.G6;
        xtb.X(editText, i3, vsbVar);
        editText.setBackground(null);
        if (z) {
            editText.setMaxLines(5);
            editText.setSingleLine(false);
        } else {
            editText.setMaxLines(1);
            editText.setSingleLine(true);
        }
        editText.setPadding(editText.getPaddingLeft(), editText.getPaddingTop(), gl.M(0.0f), editText.getPaddingBottom());
        editText.setGravity((ue6.a0 ? 5 : 3) | 48);
        if (z) {
            i2 = 131072;
        } else {
            i2 = 0;
        }
        editText.setInputType(i2 | 573441);
        editText.setRawInputType(573441);
        editText.setHint(str);
        xtb.l(editText, 30, i3, vsbVar);
        this.c = vsbVar;
        editText.setCursorSize(gl.M(19.0f));
        editText.setCursorWidth(1.5f);
        editText.addTextChangedListener(new uu3(this, i, editText, z));
        editText.setOnFocusChangeListener(new vu3(this, (byte) 0));
        addView(tu3Var, rxe.e(-1, -1, 48));
        c();
    }

    public int a() {
        return vl.f();
    }

    public final void c() {
        int i;
        String valueOf;
        tu3 tu3Var = this.b;
        if (tu3Var != null && tu3Var.getEditText() != null) {
            this.x = this.d - getText().length();
            if ((TextUtils.isEmpty(getText()) && !this.e) || ((this.h && !this.n) || ((i = this.f) != -1 && this.x > i))) {
                valueOf = "";
            } else {
                valueOf = String.valueOf(this.x);
            }
            this.y.t(valueOf, true, true);
        }
    }

    public CharSequence getText() {
        return this.b.getText();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        super.onDraw(canvas);
        if (this.E) {
            if (ue6.a0) {
                M = 0.0f;
            } else {
                M = gl.M(22.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ue6.a0) {
                i = gl.M(22.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, zsb.j0);
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setDivider(boolean z) {
        this.E = z;
        setWillNotDraw(!z);
    }

    public void setEmojiViewCacheType(int i) {
        this.b.setEmojiViewCacheType(i);
    }

    public void setShowLimitOnFocus(boolean z) {
        this.h = z;
    }

    public void setShowLimitWhenEmpty(boolean z) {
        this.e = z;
        if (z) {
            c();
        }
    }

    public void setShowLimitWhenNear(int i) {
        this.f = i;
        c();
    }

    public void setText(CharSequence charSequence) {
        this.a = true;
        tu3 tu3Var = this.b;
        tu3Var.setText(charSequence);
        tu3Var.setSelection(tu3Var.getText().length());
        this.a = false;
    }

    @Override
    public final void updateColors() {
        tu3 tu3Var = this.b;
        if (tu3Var != null) {
            try {
                if (tu3Var.getEditText() != null) {
                    tu3Var.getEditText().setCursorColor(zsb.v0(zsb.G6, this.c));
                }
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }
}

package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public abstract class xu3 extends FrameLayout implements tqb {
    public boolean E;
    public boolean a;
    public final uu3 b;
    public final wqb c;
    public final int d;
    public boolean e;
    public int f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final lm w;
    public int x;
    public final io y;

    public xu3(Context context, rpa rpaVar, String str, boolean z, int i, wqb wqbVar) {
        super(context);
        int i2;
        this.f = -1;
        this.r = true;
        io ioVar = new io(false, true, true);
        this.y = ioVar;
        ioVar.n(0.2f, 160L, r53.h);
        ioVar.w(hm.L(15.33f));
        ioVar.b = 5;
        this.d = i;
        uu3 uu3Var = new uu3(this, context, rpaVar, wqbVar, z);
        this.b = uu3Var;
        gv3 editText = uu3Var.getEditText();
        editText.setDelegate(new nz6(this, editText, false, (byte) 23));
        uu3Var.setWillNotDraw(false);
        this.w = new lm(uu3Var);
        ioVar.setCallback(uu3Var);
        editText.setTextSize(1, 17.0f);
        asb.D(editText, brb.H6, wqbVar);
        int i3 = brb.G6;
        asb.X(editText, i3, wqbVar);
        editText.setBackground(null);
        if (z) {
            editText.setMaxLines(5);
            editText.setSingleLine(false);
        } else {
            editText.setMaxLines(1);
            editText.setSingleLine(true);
        }
        editText.setPadding(editText.getPaddingLeft(), editText.getPaddingTop(), hm.L(0.0f), editText.getPaddingBottom());
        editText.setGravity((nd6.a0 ? 5 : 3) | 48);
        if (z) {
            i2 = 131072;
        } else {
            i2 = 0;
        }
        editText.setInputType(i2 | 573441);
        editText.setRawInputType(573441);
        editText.setHint(str);
        asb.l(editText, 30, i3, wqbVar);
        this.c = wqbVar;
        editText.setCursorSize(hm.L(19.0f));
        editText.setCursorWidth(1.5f);
        editText.addTextChangedListener(new vu3(this, i, editText, z));
        editText.setOnFocusChangeListener(new wu3(this, (byte) 0));
        addView(uu3Var, dve.e(-1, -1, 48));
        c();
    }

    public int a() {
        return wm.f();
    }

    public final void c() {
        int i;
        String valueOf;
        uu3 uu3Var = this.b;
        if (uu3Var != null && uu3Var.getEditText() != null) {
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
        float L;
        int i;
        super.onDraw(canvas);
        if (this.E) {
            if (nd6.a0) {
                L = 0.0f;
            } else {
                L = hm.L(22.0f);
            }
            float f = L;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (nd6.a0) {
                i = hm.L(22.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, brb.j0);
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
        uu3 uu3Var = this.b;
        uu3Var.setText(charSequence);
        uu3Var.setSelection(uu3Var.getText().length());
        this.a = false;
    }

    @Override
    public final void updateColors() {
        uu3 uu3Var = this.b;
        if (uu3Var != null) {
            try {
                if (uu3Var.getEditText() != null) {
                    uu3Var.getEditText().setCursorColor(brb.v0(brb.G6, this.c));
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }
}

package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public abstract class xu3 extends FrameLayout implements vsb {
    public boolean E;
    public boolean a;
    public final uu3 b;
    public final ysb c;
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

    public xu3(Context context, vra vraVar, String str, boolean z, int i, ysb ysbVar) {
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
        uu3 uu3Var = new uu3(this, context, vraVar, ysbVar, z);
        this.b = uu3Var;
        gv3 editText = uu3Var.getEditText();
        editText.setDelegate(new u07(this, editText, (byte) 23));
        uu3Var.setWillNotDraw(false);
        this.w = new kl(uu3Var);
        gnVar.setCallback(uu3Var);
        editText.setTextSize(1, 17.0f);
        aub.D(editText, ctb.H6, ysbVar);
        int i3 = ctb.G6;
        aub.X(editText, i3, ysbVar);
        editText.setBackground(null);
        if (z) {
            editText.setMaxLines(5);
            editText.setSingleLine(false);
        } else {
            editText.setMaxLines(1);
            editText.setSingleLine(true);
        }
        editText.setPadding(editText.getPaddingLeft(), editText.getPaddingTop(), gl.M(0.0f), editText.getPaddingBottom());
        editText.setGravity((ve6.a0 ? 5 : 3) | 48);
        if (z) {
            i2 = 131072;
        } else {
            i2 = 0;
        }
        editText.setInputType(i2 | 573441);
        editText.setRawInputType(573441);
        editText.setHint(str);
        aub.l(editText, 30, i3, ysbVar);
        this.c = ysbVar;
        editText.setCursorSize(gl.M(19.0f));
        editText.setCursorWidth(1.5f);
        editText.addTextChangedListener(new vu3(this, i, editText, z));
        editText.setOnFocusChangeListener(new wu3(this, (byte) 0));
        addView(uu3Var, uxe.e(-1, -1, 48));
        c();
    }

    public int a() {
        return vl.f();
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
        float M;
        int i;
        super.onDraw(canvas);
        if (this.E) {
            if (ve6.a0) {
                M = 0.0f;
            } else {
                M = gl.M(22.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ve6.a0) {
                i = gl.M(22.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, ctb.j0);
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
                    uu3Var.getEditText().setCursorColor(ctb.v0(ctb.G6, this.c));
                }
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }
}

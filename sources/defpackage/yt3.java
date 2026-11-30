package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public abstract class yt3 extends FrameLayout implements hqb {
    public boolean E;
    public boolean a;
    public final vt3 b;
    public final kqb c;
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

    public yt3(Context context, jpa jpaVar, String str, boolean z, int i, kqb kqbVar) {
        super(context);
        int i2;
        this.f = -1;
        this.r = true;
        gn gnVar = new gn(false, true, true);
        this.y = gnVar;
        gnVar.n(0.2f, 160L, t43.h);
        gnVar.w(gl.M(15.33f));
        gnVar.b = 5;
        this.d = i;
        vt3 vt3Var = new vt3(this, context, jpaVar, kqbVar, z);
        this.b = vt3Var;
        hu3 editText = vt3Var.getEditText();
        editText.setDelegate(new th2(this, editText, false, (byte) 24));
        vt3Var.setWillNotDraw(false);
        this.w = new kl(vt3Var);
        gnVar.setCallback(vt3Var);
        editText.setTextSize(1, 17.0f);
        nrb.D(editText, pqb.H6, kqbVar);
        int i3 = pqb.G6;
        nrb.X(editText, i3, kqbVar);
        editText.setBackground(null);
        if (z) {
            editText.setMaxLines(5);
            editText.setSingleLine(false);
        } else {
            editText.setMaxLines(1);
            editText.setSingleLine(true);
        }
        editText.setPadding(editText.getPaddingLeft(), editText.getPaddingTop(), gl.M(0.0f), editText.getPaddingBottom());
        editText.setGravity((sc6.a0 ? 5 : 3) | 48);
        if (z) {
            i2 = 131072;
        } else {
            i2 = 0;
        }
        editText.setInputType(i2 | 573441);
        editText.setRawInputType(573441);
        editText.setHint(str);
        nrb.l(editText, 30, i3, kqbVar);
        this.c = kqbVar;
        editText.setCursorSize(gl.M(19.0f));
        editText.setCursorWidth(1.5f);
        editText.addTextChangedListener(new wt3(this, i, editText, z));
        editText.setOnFocusChangeListener(new xt3(this, (byte) 0));
        addView(vt3Var, que.e(-1, -1, 48));
        c();
    }

    public int a() {
        return vl.f();
    }

    public final void c() {
        int i;
        String valueOf;
        vt3 vt3Var = this.b;
        if (vt3Var != null && vt3Var.getEditText() != null) {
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
            if (sc6.a0) {
                M = 0.0f;
            } else {
                M = gl.M(22.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (sc6.a0) {
                i = gl.M(22.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, pqb.j0);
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
        vt3 vt3Var = this.b;
        vt3Var.setText(charSequence);
        vt3Var.setSelection(vt3Var.getText().length());
        this.a = false;
    }

    @Override
    public final void updateColors() {
        vt3 vt3Var = this.b;
        if (vt3Var != null) {
            try {
                if (vt3Var.getEditText() != null) {
                    vt3Var.getEditText().setCursorColor(pqb.v0(pqb.G6, this.c));
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }
}

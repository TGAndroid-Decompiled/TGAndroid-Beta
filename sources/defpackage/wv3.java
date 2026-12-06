package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public abstract class wv3 extends FrameLayout implements kvb {
    public boolean E;
    public boolean a;
    public final tv3 b;
    public final nvb c;
    public final int d;
    public boolean e;
    public int f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final yl w;
    public int x;
    public final zn y;

    public wv3(Context context, kua kuaVar, String str, boolean z, int i, nvb nvbVar) {
        super(context);
        int i2;
        this.f = -1;
        this.r = true;
        zn znVar = new zn(false, true, true);
        this.y = znVar;
        znVar.n(0.2f, 160L, n63.h);
        znVar.w(ul.M(15.33f));
        znVar.b = 5;
        this.d = i;
        tv3 tv3Var = new tv3(this, context, kuaVar, nvbVar, z);
        this.b = tv3Var;
        fw3 editText = tv3Var.getEditText();
        editText.setDelegate(new e27(this, editText, (byte) 22));
        tv3Var.setWillNotDraw(false);
        this.w = new yl(tv3Var);
        znVar.setCallback(tv3Var);
        editText.setTextSize(1, 17.0f);
        qwb.D(editText, svb.H6, nvbVar);
        int i3 = svb.G6;
        qwb.X(editText, i3, nvbVar);
        editText.setBackground(null);
        if (z) {
            editText.setMaxLines(5);
            editText.setSingleLine(false);
        } else {
            editText.setMaxLines(1);
            editText.setSingleLine(true);
        }
        editText.setPadding(editText.getPaddingLeft(), editText.getPaddingTop(), ul.M(0.0f), editText.getPaddingBottom());
        editText.setGravity((fg6.a0 ? 5 : 3) | 48);
        if (z) {
            i2 = 131072;
        } else {
            i2 = 0;
        }
        editText.setInputType(i2 | 573441);
        editText.setRawInputType(573441);
        editText.setHint(str);
        qwb.l(editText, 30, i3, nvbVar);
        this.c = nvbVar;
        editText.setCursorSize(ul.M(19.0f));
        editText.setCursorWidth(1.5f);
        editText.addTextChangedListener(new uv3(this, i, editText, z));
        editText.setOnFocusChangeListener(new vv3(this, (byte) 0));
        addView(tv3Var, n0f.e(-1, -1, 48));
        c();
    }

    public int a() {
        return jm.f();
    }

    public final void c() {
        int i;
        String valueOf;
        tv3 tv3Var = this.b;
        if (tv3Var != null && tv3Var.getEditText() != null) {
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
            if (fg6.a0) {
                M = 0.0f;
            } else {
                M = ul.M(22.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (fg6.a0) {
                i = ul.M(22.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, svb.j0);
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
        tv3 tv3Var = this.b;
        tv3Var.setText(charSequence);
        tv3Var.setSelection(tv3Var.getText().length());
        this.a = false;
    }

    @Override
    public final void updateColors() {
        tv3 tv3Var = this.b;
        if (tv3Var != null) {
            try {
                if (tv3Var.getEditText() != null) {
                    tv3Var.getEditText().setCursorColor(svb.w0(svb.G6, this.c));
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }
}

package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public abstract class yv3 extends FrameLayout implements bwb {
    public boolean E;
    public boolean a;
    public final vv3 b;
    public final ewb c;
    public final int d;
    public boolean e;
    public int f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final em w;
    public int x;
    public final ho y;

    public yv3(Context context, bva bvaVar, String str, boolean z, int i, ewb ewbVar) {
        super(context);
        int i2;
        this.f = -1;
        this.r = true;
        ho hoVar = new ho(false, true, true);
        this.y = hoVar;
        hoVar.n(0.2f, 160L, r63.h);
        hoVar.w(am.M(15.33f));
        hoVar.b = 5;
        this.d = i;
        vv3 vv3Var = new vv3(this, context, bvaVar, ewbVar, z);
        this.b = vv3Var;
        hw3 editText = vv3Var.getEditText();
        editText.setDelegate(new w27(this, editText, (byte) 22));
        vv3Var.setWillNotDraw(false);
        this.w = new em(vv3Var);
        hoVar.setCallback(vv3Var);
        editText.setTextSize(1, 17.0f);
        hxb.D(editText, jwb.H6, ewbVar);
        int i3 = jwb.G6;
        hxb.X(editText, i3, ewbVar);
        editText.setBackground(null);
        if (z) {
            editText.setMaxLines(5);
            editText.setSingleLine(false);
        } else {
            editText.setMaxLines(1);
            editText.setSingleLine(true);
        }
        editText.setPadding(editText.getPaddingLeft(), editText.getPaddingTop(), am.M(0.0f), editText.getPaddingBottom());
        editText.setGravity((jh6.a0 ? 5 : 3) | 48);
        if (z) {
            i2 = 131072;
        } else {
            i2 = 0;
        }
        editText.setInputType(i2 | 573441);
        editText.setRawInputType(573441);
        editText.setHint(str);
        hxb.l(editText, 30, i3, ewbVar);
        this.c = ewbVar;
        editText.setCursorSize(am.M(19.0f));
        editText.setCursorWidth(1.5f);
        editText.addTextChangedListener(new wv3(this, i, editText, z));
        editText.setOnFocusChangeListener(new xv3(this, (byte) 0));
        addView(vv3Var, b1f.e(-1, -1, 48));
        c();
    }

    public int a() {
        return pm.f();
    }

    public final void c() {
        int i;
        String valueOf;
        vv3 vv3Var = this.b;
        if (vv3Var != null && vv3Var.getEditText() != null) {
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
            if (jh6.a0) {
                M = 0.0f;
            } else {
                M = am.M(22.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (jh6.a0) {
                i = am.M(22.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, jwb.j0);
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
        vv3 vv3Var = this.b;
        vv3Var.setText(charSequence);
        vv3Var.setSelection(vv3Var.getText().length());
        this.a = false;
    }

    @Override
    public final void updateColors() {
        vv3 vv3Var = this.b;
        if (vv3Var != null) {
            try {
                if (vv3Var.getEditText() != null) {
                    vv3Var.getEditText().setCursorColor(jwb.w0(jwb.G6, this.c));
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }
}

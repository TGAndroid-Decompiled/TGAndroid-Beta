package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;
public class yp extends AutoCompleteTextView implements c0f {
    public static final int[] d = {16843126};
    public final dx4 a;
    public final ds b;
    public final uh2 c;

    public yp(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968624);
        a0f.a(context);
        xxe.a(getContext(), this);
        c27 I = c27.I(getContext(), attributeSet, d, 2130968624);
        if (((TypedArray) I.c).hasValue(0)) {
            setDropDownBackgroundDrawable(I.B(0));
        }
        I.N();
        dx4 dx4Var = new dx4(this);
        this.a = dx4Var;
        dx4Var.h(attributeSet, 2130968624);
        ds dsVar = new ds(this);
        this.b = dsVar;
        dsVar.f(attributeSet, 2130968624);
        dsVar.b();
        uh2 uh2Var = new uh2(this);
        this.c = uh2Var;
        uh2Var.e0(attributeSet, 2130968624);
        KeyListener keyListener = getKeyListener();
        if (!(keyListener instanceof NumberKeyListener)) {
            boolean isFocusable = super.isFocusable();
            boolean isClickable = super.isClickable();
            boolean isLongClickable = super.isLongClickable();
            int inputType = super.getInputType();
            KeyListener b0 = uh2Var.b0(keyListener);
            if (b0 != keyListener) {
                super.setKeyListener(b0);
                super.setRawInputType(inputType);
                super.setFocusable(isFocusable);
                super.setClickable(isClickable);
                super.setLongClickable(isLongClickable);
            }
        }
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        dx4 dx4Var = this.a;
        if (dx4Var != null) {
            dx4Var.b();
        }
        ds dsVar = this.b;
        if (dsVar != null) {
            dsVar.b();
        }
    }

    @Override
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return sci.d(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        dx4 dx4Var = this.a;
        if (dx4Var != null) {
            return dx4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        dx4 dx4Var = this.a;
        if (dx4Var != null) {
            return dx4Var.g();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.b.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.b.e();
    }

    @Override
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        k0h.a(editorInfo, onCreateInputConnection, this);
        return this.c.h0(onCreateInputConnection, editorInfo);
    }

    @Override
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        dx4 dx4Var = this.a;
        if (dx4Var != null) {
            dx4Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        dx4 dx4Var = this.a;
        if (dx4Var != null) {
            dx4Var.j(i);
        }
    }

    @Override
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        ds dsVar = this.b;
        if (dsVar != null) {
            dsVar.b();
        }
    }

    @Override
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        ds dsVar = this.b;
        if (dsVar != null) {
            dsVar.b();
        }
    }

    @Override
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(sci.e(callback, this));
    }

    @Override
    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(h1h.a(getContext(), i));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.c.o0(z);
    }

    @Override
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.c.b0(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        dx4 dx4Var = this.a;
        if (dx4Var != null) {
            dx4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        dx4 dx4Var = this.a;
        if (dx4Var != null) {
            dx4Var.q(mode);
        }
    }

    @Override
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        ds dsVar = this.b;
        dsVar.l(colorStateList);
        dsVar.b();
    }

    @Override
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        ds dsVar = this.b;
        dsVar.m(mode);
        dsVar.b();
    }

    @Override
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        ds dsVar = this.b;
        if (dsVar != null) {
            dsVar.g(context, i);
        }
    }
}

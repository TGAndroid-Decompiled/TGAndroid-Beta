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
public class xo extends AutoCompleteTextView implements m0c {
    public static final int[] d = {16843126};
    public final sx4 a;
    public final cr b;
    public final y17 c;

    public xo(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968624);
        k0c.a(context);
        pyb.a(getContext(), this);
        du9 u = du9.u(getContext(), attributeSet, d, 2130968624);
        if (((TypedArray) u.c).hasValue(0)) {
            setDropDownBackgroundDrawable(u.l(0));
        }
        u.x();
        sx4 sx4Var = new sx4(this);
        this.a = sx4Var;
        sx4Var.h(attributeSet, 2130968624);
        cr crVar = new cr(this);
        this.b = crVar;
        crVar.f(attributeSet, 2130968624);
        crVar.b();
        y17 y17Var = new y17(this, (byte) 4);
        this.c = y17Var;
        y17Var.K(attributeSet, 2130968624);
        KeyListener keyListener = getKeyListener();
        if (!(keyListener instanceof NumberKeyListener)) {
            boolean isFocusable = super.isFocusable();
            boolean isClickable = super.isClickable();
            boolean isLongClickable = super.isLongClickable();
            int inputType = super.getInputType();
            KeyListener J = y17Var.J(keyListener);
            if (J != keyListener) {
                super.setKeyListener(J);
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
        sx4 sx4Var = this.a;
        if (sx4Var != null) {
            sx4Var.b();
        }
        cr crVar = this.b;
        if (crVar != null) {
            crVar.b();
        }
    }

    @Override
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return r8f.d(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        sx4 sx4Var = this.a;
        if (sx4Var != null) {
            return sx4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        sx4 sx4Var = this.a;
        if (sx4Var != null) {
            return sx4Var.g();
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
        kzd.a(editorInfo, onCreateInputConnection, this);
        return this.c.L(onCreateInputConnection, editorInfo);
    }

    @Override
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        sx4 sx4Var = this.a;
        if (sx4Var != null) {
            sx4Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        sx4 sx4Var = this.a;
        if (sx4Var != null) {
            sx4Var.j(i);
        }
    }

    @Override
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        cr crVar = this.b;
        if (crVar != null) {
            crVar.b();
        }
    }

    @Override
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        cr crVar = this.b;
        if (crVar != null) {
            crVar.b();
        }
    }

    @Override
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(r8f.e(callback, this));
    }

    @Override
    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(lzd.a(getContext(), i));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.c.S(z);
    }

    @Override
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.c.J(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        sx4 sx4Var = this.a;
        if (sx4Var != null) {
            sx4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        sx4 sx4Var = this.a;
        if (sx4Var != null) {
            sx4Var.q(mode);
        }
    }

    @Override
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        cr crVar = this.b;
        crVar.l(colorStateList);
        crVar.b();
    }

    @Override
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        cr crVar = this.b;
        crVar.m(mode);
        crVar.b();
    }

    @Override
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        cr crVar = this.b;
        if (crVar != null) {
            crVar.g(context, i);
        }
    }
}

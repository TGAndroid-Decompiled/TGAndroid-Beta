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
public class wo extends AutoCompleteTextView implements xyb {
    public static final int[] d = {16843126};
    public final ix4 a;
    public final br b;
    public final m17 c;

    public wo(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968624);
        vyb.a(context);
        ywb.a(getContext(), this);
        xs9 v = xs9.v(getContext(), attributeSet, d, 2130968624);
        if (((TypedArray) v.c).hasValue(0)) {
            setDropDownBackgroundDrawable(v.o(0));
        }
        v.y();
        ix4 ix4Var = new ix4(this);
        this.a = ix4Var;
        ix4Var.h(attributeSet, 2130968624);
        br brVar = new br(this);
        this.b = brVar;
        brVar.f(attributeSet, 2130968624);
        brVar.b();
        m17 m17Var = new m17(this, (byte) 4);
        this.c = m17Var;
        m17Var.G(attributeSet, 2130968624);
        KeyListener keyListener = getKeyListener();
        if (!(keyListener instanceof NumberKeyListener)) {
            boolean isFocusable = super.isFocusable();
            boolean isClickable = super.isClickable();
            boolean isLongClickable = super.isLongClickable();
            int inputType = super.getInputType();
            KeyListener F = m17Var.F(keyListener);
            if (F != keyListener) {
                super.setKeyListener(F);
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
        ix4 ix4Var = this.a;
        if (ix4Var != null) {
            ix4Var.b();
        }
        br brVar = this.b;
        if (brVar != null) {
            brVar.b();
        }
    }

    @Override
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return x6f.d(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        ix4 ix4Var = this.a;
        if (ix4Var != null) {
            return ix4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        ix4 ix4Var = this.a;
        if (ix4Var != null) {
            return ix4Var.g();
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
        uxd.a(editorInfo, onCreateInputConnection, this);
        return this.c.H(onCreateInputConnection, editorInfo);
    }

    @Override
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        ix4 ix4Var = this.a;
        if (ix4Var != null) {
            ix4Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        ix4 ix4Var = this.a;
        if (ix4Var != null) {
            ix4Var.j(i);
        }
    }

    @Override
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        br brVar = this.b;
        if (brVar != null) {
            brVar.b();
        }
    }

    @Override
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        br brVar = this.b;
        if (brVar != null) {
            brVar.b();
        }
    }

    @Override
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(x6f.e(callback, this));
    }

    @Override
    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(vxd.a(getContext(), i));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.c.R(z);
    }

    @Override
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.c.F(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        ix4 ix4Var = this.a;
        if (ix4Var != null) {
            ix4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        ix4 ix4Var = this.a;
        if (ix4Var != null) {
            ix4Var.q(mode);
        }
    }

    @Override
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        br brVar = this.b;
        brVar.l(colorStateList);
        brVar.b();
    }

    @Override
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        br brVar = this.b;
        brVar.m(mode);
        brVar.b();
    }

    @Override
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        br brVar = this.b;
        if (brVar != null) {
            brVar.g(context, i);
        }
    }
}

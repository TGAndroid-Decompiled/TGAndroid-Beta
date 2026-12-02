package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
public final class xo extends Button implements yyb {
    public final jx4 a;
    public final br b;
    public up c;

    public xo(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968648);
        wyb.a(context);
        zwb.a(getContext(), this);
        jx4 jx4Var = new jx4(this);
        this.a = jx4Var;
        jx4Var.h(attributeSet, 2130968648);
        br brVar = new br(this);
        this.b = brVar;
        brVar.f(attributeSet, 2130968648);
        brVar.b();
        getEmojiTextViewHelper().a(attributeSet, 2130968648);
    }

    private up getEmojiTextViewHelper() {
        up upVar = this.c;
        if (upVar == null) {
            up upVar2 = new up(this);
            this.c = upVar2;
            return upVar2;
        }
        return upVar;
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        jx4 jx4Var = this.a;
        if (jx4Var != null) {
            jx4Var.b();
        }
        br brVar = this.b;
        if (brVar != null) {
            brVar.b();
        }
    }

    @Override
    public int getAutoSizeMaxTextSize() {
        if (hpc.b) {
            return super.getAutoSizeMaxTextSize();
        }
        br brVar = this.b;
        if (brVar != null) {
            return Math.round(brVar.i.e);
        }
        return -1;
    }

    @Override
    public int getAutoSizeMinTextSize() {
        if (hpc.b) {
            return super.getAutoSizeMinTextSize();
        }
        br brVar = this.b;
        if (brVar != null) {
            return Math.round(brVar.i.d);
        }
        return -1;
    }

    @Override
    public int getAutoSizeStepGranularity() {
        if (hpc.b) {
            return super.getAutoSizeStepGranularity();
        }
        br brVar = this.b;
        if (brVar != null) {
            return Math.round(brVar.i.c);
        }
        return -1;
    }

    @Override
    public int[] getAutoSizeTextAvailableSizes() {
        if (hpc.b) {
            return super.getAutoSizeTextAvailableSizes();
        }
        br brVar = this.b;
        if (brVar != null) {
            return brVar.i.f;
        }
        return new int[0];
    }

    @Override
    public int getAutoSizeTextType() {
        if (hpc.b) {
            if (super.getAutoSizeTextType() == 1) {
                return 1;
            }
            return 0;
        }
        br brVar = this.b;
        if (brVar != null) {
            return brVar.i.a;
        }
        return 0;
    }

    @Override
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return y6f.d(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        jx4 jx4Var = this.a;
        if (jx4Var != null) {
            return jx4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        jx4 jx4Var = this.a;
        if (jx4Var != null) {
            return jx4Var.g();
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
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        br brVar = this.b;
        if (brVar != null && !hpc.b) {
            brVar.i.a();
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        br brVar = this.b;
        if (brVar != null) {
            lr lrVar = brVar.i;
            if (!hpc.b && lrVar.f()) {
                lrVar.a();
            }
        }
    }

    @Override
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().b(z);
    }

    @Override
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        if (hpc.b) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        br brVar = this.b;
        if (brVar != null) {
            brVar.i(i, i2, i3, i4);
        }
    }

    @Override
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (hpc.b) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        br brVar = this.b;
        if (brVar != null) {
            brVar.j(iArr, i);
        }
    }

    @Override
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (hpc.b) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        br brVar = this.b;
        if (brVar != null) {
            brVar.k(i);
        }
    }

    @Override
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        jx4 jx4Var = this.a;
        if (jx4Var != null) {
            jx4Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        jx4 jx4Var = this.a;
        if (jx4Var != null) {
            jx4Var.j(i);
        }
    }

    @Override
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(y6f.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    @Override
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((xqe) getEmojiTextViewHelper().b.a).a(inputFilterArr));
    }

    public void setSupportAllCaps(boolean z) {
        br brVar = this.b;
        if (brVar != null) {
            brVar.a.setAllCaps(z);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        jx4 jx4Var = this.a;
        if (jx4Var != null) {
            jx4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        jx4 jx4Var = this.a;
        if (jx4Var != null) {
            jx4Var.q(mode);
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

    @Override
    public final void setTextSize(int i, float f) {
        boolean z = hpc.b;
        if (z) {
            super.setTextSize(i, f);
            return;
        }
        br brVar = this.b;
        if (brVar != null) {
            lr lrVar = brVar.i;
            if (!z && !lrVar.f()) {
                lrVar.g(f, i);
            }
        }
    }
}

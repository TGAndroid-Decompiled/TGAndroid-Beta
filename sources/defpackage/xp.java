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
public final class xp extends Button implements foe {
    public final sz4 a;
    public final bs b;
    public uq c;

    public xp(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968648);
        doe.a(context);
        dme.a(getContext(), this);
        sz4 sz4Var = new sz4(this);
        this.a = sz4Var;
        sz4Var.h(attributeSet, 2130968648);
        bs bsVar = new bs(this);
        this.b = bsVar;
        bsVar.f(attributeSet, 2130968648);
        bsVar.b();
        getEmojiTextViewHelper().a(attributeSet, 2130968648);
    }

    private uq getEmojiTextViewHelper() {
        uq uqVar = this.c;
        if (uqVar == null) {
            uq uqVar2 = new uq(this);
            this.c = uqVar2;
            return uqVar2;
        }
        return uqVar;
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        sz4 sz4Var = this.a;
        if (sz4Var != null) {
            sz4Var.b();
        }
        bs bsVar = this.b;
        if (bsVar != null) {
            bsVar.b();
        }
    }

    @Override
    public int getAutoSizeMaxTextSize() {
        if (dgf.b) {
            return super.getAutoSizeMaxTextSize();
        }
        bs bsVar = this.b;
        if (bsVar != null) {
            return Math.round(bsVar.i.e);
        }
        return -1;
    }

    @Override
    public int getAutoSizeMinTextSize() {
        if (dgf.b) {
            return super.getAutoSizeMinTextSize();
        }
        bs bsVar = this.b;
        if (bsVar != null) {
            return Math.round(bsVar.i.d);
        }
        return -1;
    }

    @Override
    public int getAutoSizeStepGranularity() {
        if (dgf.b) {
            return super.getAutoSizeStepGranularity();
        }
        bs bsVar = this.b;
        if (bsVar != null) {
            return Math.round(bsVar.i.c);
        }
        return -1;
    }

    @Override
    public int[] getAutoSizeTextAvailableSizes() {
        if (dgf.b) {
            return super.getAutoSizeTextAvailableSizes();
        }
        bs bsVar = this.b;
        if (bsVar != null) {
            return bsVar.i.f;
        }
        return new int[0];
    }

    @Override
    public int getAutoSizeTextType() {
        if (dgf.b) {
            if (super.getAutoSizeTextType() == 1) {
                return 1;
            }
            return 0;
        }
        bs bsVar = this.b;
        if (bsVar != null) {
            return bsVar.i.a;
        }
        return 0;
    }

    @Override
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return f0i.d(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        sz4 sz4Var = this.a;
        if (sz4Var != null) {
            return sz4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        sz4 sz4Var = this.a;
        if (sz4Var != null) {
            return sz4Var.g();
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
        bs bsVar = this.b;
        if (bsVar != null && !dgf.b) {
            bsVar.i.a();
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        bs bsVar = this.b;
        if (bsVar != null) {
            ls lsVar = bsVar.i;
            if (!dgf.b && lsVar.f()) {
                lsVar.a();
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
        if (dgf.b) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        bs bsVar = this.b;
        if (bsVar != null) {
            bsVar.i(i, i2, i3, i4);
        }
    }

    @Override
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (dgf.b) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        bs bsVar = this.b;
        if (bsVar != null) {
            bsVar.j(iArr, i);
        }
    }

    @Override
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (dgf.b) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        bs bsVar = this.b;
        if (bsVar != null) {
            bsVar.k(i);
        }
    }

    @Override
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        sz4 sz4Var = this.a;
        if (sz4Var != null) {
            sz4Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        sz4 sz4Var = this.a;
        if (sz4Var != null) {
            sz4Var.j(i);
        }
    }

    @Override
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(f0i.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    @Override
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((djh) getEmojiTextViewHelper().b.b).a(inputFilterArr));
    }

    public void setSupportAllCaps(boolean z) {
        bs bsVar = this.b;
        if (bsVar != null) {
            bsVar.a.setAllCaps(z);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        sz4 sz4Var = this.a;
        if (sz4Var != null) {
            sz4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        sz4 sz4Var = this.a;
        if (sz4Var != null) {
            sz4Var.q(mode);
        }
    }

    @Override
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        bs bsVar = this.b;
        bsVar.l(colorStateList);
        bsVar.b();
    }

    @Override
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        bs bsVar = this.b;
        bsVar.m(mode);
        bsVar.b();
    }

    @Override
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        bs bsVar = this.b;
        if (bsVar != null) {
            bsVar.g(context, i);
        }
    }

    @Override
    public final void setTextSize(int i, float f) {
        boolean z = dgf.b;
        if (z) {
            super.setTextSize(i, f);
            return;
        }
        bs bsVar = this.b;
        if (bsVar != null) {
            ls lsVar = bsVar.i;
            if (!z && !lsVar.f()) {
                lsVar.g(f, i);
            }
        }
    }
}

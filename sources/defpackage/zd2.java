package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class zd2 extends y92 {
    @Override
    public final void e0(xa7 xa7Var, boolean z) {
        boolean z2;
        if (!z && (xa7Var == null || xa7Var.D != 21)) {
            z2 = false;
        } else {
            z2 = true;
        }
        super.e0(xa7Var, z2);
    }

    @Override
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public oa7 getCurrentPosition() {
        return null;
    }

    @Override
    public ub2 getItemType() {
        return ub2.J;
    }

    @Override
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override
    public final o61 m0() {
        return new jv7(this, getCurrentAccount(), getResourcesProvider());
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xa7 messageObject = getMessageObject();
        if (messageObject != null && messageObject.D == 21) {
            super.e0(messageObject, true);
        }
    }
}

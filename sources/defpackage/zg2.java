package defpackage;

import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
public final class zg2 extends ac2 {
    @Override
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public nh7 getCurrentPosition() {
        return null;
    }

    @Override
    public xd2 getItemType() {
        return xd2.I;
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
    public TextPaint getTextLayoutPaint() {
        int i;
        vh7 messageObject = getMessageObject();
        if (this.i0 && messageObject != null && ((i = messageObject.D) == 34 || i == 35)) {
            return (TextPaint) Q("paintChatActionText3");
        }
        return super.getTextLayoutPaint();
    }

    @Override
    public final s71 l0() {
        return new b78(this, getCurrentAccount(), getResourcesProvider());
    }
}

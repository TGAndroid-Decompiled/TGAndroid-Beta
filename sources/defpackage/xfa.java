package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class xfa extends FrameLayout {
    public final aga a;

    public xfa(aga agaVar, Context context) {
        super(context);
        this.a = agaVar;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        aga agaVar = this.a;
        View contentView = agaVar.getContentView();
        contentView.getLocationInWindow(r3);
        int[] iArr = {iArr[0] + agaVar.F, iArr[1] + agaVar.G};
        int[] iArr2 = new int[2];
        getLocationInWindow(iArr2);
        if ((motionEvent.getAction() != 0 || motionEvent.getX() > iArr[0]) && motionEvent.getX() < contentView.getWidth() + iArr[0] && motionEvent.getY() > iArr[1] && motionEvent.getY() < contentView.getHeight() + iArr[1]) {
            motionEvent.offsetLocation(iArr2[0] - iArr[0], (bm.m + iArr2[1]) - iArr[1]);
            return contentView.dispatchTouchEvent(motionEvent);
        }
        if (!agaVar.B && !agaVar.E) {
            agaVar.E = true;
            agaVar.l(new fya[0]);
        }
        return true;
    }
}

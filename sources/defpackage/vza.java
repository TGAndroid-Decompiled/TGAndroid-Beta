package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class vza implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final int b;
    public final KeyEvent.Callback c;

    public vza(KeyEvent.Callback callback, int i, byte b) {
        this.a = b;
        this.c = callback;
        this.b = i;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        int i = this.b;
        KeyEvent.Callback callback = this.c;
        switch (b) {
            case 0:
                s1b s1bVar = (s1b) callback;
                s1bVar.b0[i].getViewTreeObserver().removeOnPreDrawListener(this);
                s1bVar.O(i);
                return true;
            default:
                xge xgeVar = (xge) callback;
                tda tdaVar = xgeVar.m1;
                tdaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount = tdaVar.getChildCount();
                AnimatorSet animatorSet = new AnimatorSet();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = tdaVar.getChildAt(i2);
                    tdaVar.getClass();
                    int U = RecyclerView.U(childAt);
                    if (U >= i) {
                        if (U == 1 && tdaVar.getAdapter() == xgeVar.n1 && (childAt instanceof mh5)) {
                            childAt = ((mh5) childAt).getTextView();
                        }
                        childAt.setAlpha(0.0f);
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, View.ALPHA, 0.0f, 1.0f);
                        ofFloat.setStartDelay((int) ((Math.min(tdaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / tdaVar.getMeasuredHeight()) * 100.0f));
                        ofFloat.setDuration(200L);
                        animatorSet.playTogether(ofFloat);
                    }
                }
                animatorSet.start();
                return true;
        }
    }
}

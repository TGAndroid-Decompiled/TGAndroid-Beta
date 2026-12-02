package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class wma implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final int b;
    public final KeyEvent.Callback c;

    public wma(KeyEvent.Callback callback, int i, byte b) {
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
                uoa uoaVar = (uoa) callback;
                uoaVar.n0[i].getViewTreeObserver().removeOnPreDrawListener(this);
                uoaVar.N(i);
                return true;
            default:
                yhc yhcVar = (yhc) callback;
                s1a s1aVar = yhcVar.j1;
                s1aVar.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount = s1aVar.getChildCount();
                AnimatorSet animatorSet = new AnimatorSet();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = s1aVar.getChildAt(i2);
                    s1aVar.getClass();
                    int S = RecyclerView.S(childAt);
                    if (S >= i) {
                        if (S == 1 && s1aVar.getAdapter() == yhcVar.k1 && (childAt instanceof h95)) {
                            childAt = ((h95) childAt).getTextView();
                        }
                        childAt.setAlpha(0.0f);
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, View.ALPHA, 0.0f, 1.0f);
                        ofFloat.setStartDelay((int) ((Math.min(s1aVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / s1aVar.getMeasuredHeight()) * 100.0f));
                        ofFloat.setDuration(200L);
                        animatorSet.playTogether(ofFloat);
                    }
                }
                animatorSet.start();
                return true;
        }
    }
}

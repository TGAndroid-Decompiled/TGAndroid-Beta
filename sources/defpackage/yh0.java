package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class yh0 implements Runnable {
    public final byte a;
    public int b;
    public final Object c;

    public yh0(ChatActivityEnterView chatActivityEnterView) {
        this.a = (byte) 1;
        this.c = chatActivityEnterView;
        this.b = -1;
    }

    @Override
    public final void run() {
        int currentPage;
        boolean z;
        boolean z2;
        int max;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                ai0 ai0Var = (ai0) obj;
                if (ai0Var.a && ai0Var.getParent() != null && this.b == ai0Var.c) {
                    ai0Var.a = false;
                    if (ai0Var.l()) {
                        try {
                            ai0Var.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                        ai0Var.onTouchEvent(obtain);
                        obtain.recycle();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                j12 j12Var = chatActivityEnterView.Y0;
                if (j12Var != null && (currentPage = j12Var.getCurrentPage()) != this.b) {
                    this.b = currentPage;
                    boolean z3 = chatActivityEnterView.p4;
                    int i = 2;
                    if (currentPage != 1 && currentPage != 2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    chatActivityEnterView.p4 = z;
                    boolean z4 = chatActivityEnterView.q4;
                    if (currentPage == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    chatActivityEnterView.q4 = z2;
                    if (chatActivityEnterView.r4) {
                        if (chatActivityEnterView.J2 != 0) {
                            if (currentPage != 0) {
                                i = 1;
                            }
                            chatActivityEnterView.f2(i, true);
                            chatActivityEnterView.S();
                        } else if (!z) {
                            chatActivityEnterView.g2(false, true, false, true);
                        }
                    }
                    if (z3 != chatActivityEnterView.p4 || z4 != chatActivityEnterView.q4) {
                        chatActivityEnterView.R(true);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                int i2 = this.b;
                ti2 ti2Var = (ti2) obj;
                ap9 layoutManager = ti2Var.u1.getLayoutManager();
                if (layoutManager != null) {
                    if (i2 > ti2Var.I1) {
                        max = Math.min(i2 + 1, ti2Var.p1.d.size() - 1);
                    } else {
                        max = Math.max(i2 - 1, 0);
                    }
                    ni2 ni2Var = ti2Var.z1;
                    ni2Var.a = max;
                    layoutManager.v0(ni2Var);
                }
                ti2Var.I1 = i2;
                return;
            case 3:
                int i3 = this.b;
                qf8 qf8Var = (qf8) obj;
                if (((yh0) qf8Var.f) == this) {
                    ArrayList arrayList = new ArrayList();
                    TextView textView = (TextView) ((ArrayList) qf8Var.b).get(i3);
                    Property property = View.SCALE_X;
                    arrayList.add(ObjectAnimator.ofFloat(textView, property, 0.0f));
                    Property property2 = View.SCALE_Y;
                    arrayList.add(ObjectAnimator.ofFloat(textView, property2, 0.0f));
                    Property property3 = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(textView, property3, 0.0f));
                    TextView textView2 = (TextView) ((ArrayList) qf8Var.c).get(i3);
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property3, 1.0f));
                    AnimatorSet animatorSet = new AnimatorSet();
                    qf8Var.e = animatorSet;
                    animatorSet.setDuration(150L);
                    ((AnimatorSet) qf8Var.e).playTogether(arrayList);
                    ((AnimatorSet) qf8Var.e).addListener(new j58(this, (byte) 6));
                    ((AnimatorSet) qf8Var.e).start();
                    return;
                }
                return;
            case 4:
                uxa uxaVar = (uxa) obj;
                if (uxaVar.a && uxaVar.getParent() != null && this.b == uxaVar.c) {
                    uxaVar.a = false;
                    try {
                        uxaVar.performHapticFeedback(0);
                    } catch (Exception unused2) {
                    }
                    int i4 = uxaVar.h;
                    if (i4 >= 0) {
                        uxaVar.y.c(((CharSequence) uxaVar.I.get(i4)).toString(), true);
                    }
                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    uxaVar.onTouchEvent(obtain2);
                    obtain2.recycle();
                    return;
                }
                return;
            case 5:
                ((udf) obj).b(this.b);
                return;
            default:
                ((rsh) obj).H.b(this.b);
                return;
        }
    }

    public yh0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public yh0(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.c = viewGroup;
    }
}

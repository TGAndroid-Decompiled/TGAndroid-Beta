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
public final class zg0 implements Runnable {
    public final byte a;
    public int b;
    public final Object c;

    public zg0(ChatActivityEnterView chatActivityEnterView) {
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
                bh0 bh0Var = (bh0) obj;
                if (bh0Var.a && bh0Var.getParent() != null && this.b == bh0Var.c) {
                    bh0Var.a = false;
                    if (bh0Var.o()) {
                        try {
                            bh0Var.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                        bh0Var.onTouchEvent(obtain);
                        obtain.recycle();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                ny1 ny1Var = chatActivityEnterView.Y0;
                if (ny1Var != null && (currentPage = ny1Var.getCurrentPage()) != this.b) {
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
                            chatActivityEnterView.g2(i, true);
                            chatActivityEnterView.S();
                        } else if (!z) {
                            chatActivityEnterView.h2(false, true, false, true);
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
                we2 we2Var = (we2) obj;
                cc9 layoutManager = we2Var.u1.getLayoutManager();
                if (layoutManager != null) {
                    if (i2 > we2Var.I1) {
                        max = Math.min(i2 + 1, we2Var.p1.d.size() - 1);
                    } else {
                        max = Math.max(i2 - 1, 0);
                    }
                    te2 te2Var = we2Var.z1;
                    te2Var.a = max;
                    layoutManager.v0(te2Var);
                }
                we2Var.I1 = i2;
                return;
            case 3:
                int i3 = this.b;
                b58 b58Var = (b58) obj;
                if (((zg0) b58Var.f) == this) {
                    ArrayList arrayList = new ArrayList();
                    TextView textView = (TextView) ((ArrayList) b58Var.b).get(i3);
                    Property property = View.SCALE_X;
                    arrayList.add(ObjectAnimator.ofFloat(textView, property, 0.0f));
                    Property property2 = View.SCALE_Y;
                    arrayList.add(ObjectAnimator.ofFloat(textView, property2, 0.0f));
                    Property property3 = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(textView, property3, 0.0f));
                    TextView textView2 = (TextView) ((ArrayList) b58Var.c).get(i3);
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property3, 1.0f));
                    AnimatorSet animatorSet = new AnimatorSet();
                    b58Var.e = animatorSet;
                    animatorSet.setDuration(150L);
                    ((AnimatorSet) b58Var.e).playTogether(arrayList);
                    ((AnimatorSet) b58Var.e).addListener(new eu7(this, (byte) 7));
                    ((AnimatorSet) b58Var.e).start();
                    return;
                }
                return;
            case 4:
                tia tiaVar = (tia) obj;
                if (tiaVar.a && tiaVar.getParent() != null && this.b == tiaVar.c) {
                    tiaVar.a = false;
                    try {
                        tiaVar.performHapticFeedback(0);
                    } catch (Exception unused2) {
                    }
                    int i4 = tiaVar.h;
                    if (i4 >= 0) {
                        tiaVar.y.C(((CharSequence) tiaVar.I.get(i4)).toString(), true);
                    }
                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    tiaVar.onTouchEvent(obtain2);
                    obtain2.recycle();
                    return;
                }
                return;
            case 5:
                ((ofg) obj).b(this.b);
                return;
            default:
                ((dui) obj).H.b(this.b);
                return;
        }
    }

    public zg0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public zg0(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.c = viewGroup;
    }
}

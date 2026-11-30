package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class xh4 extends nx0 implements ap7 {
    public static final int w1 = 0;
    public int l1;
    public final fu m1;
    public final s20 n1;
    public final TextView o1;
    public AnimatorSet p1;
    public final View q1;
    public int r1;
    public boolean s1;
    public qt2 t1;
    public final ArrayList u1;
    public final ArrayList v1;

    public xh4(dk3 dk3Var, ArrayList arrayList) {
        super(dk3Var.getParentActivity(), false);
        J();
        this.v1 = arrayList;
        this.u1 = new ArrayList(dk3Var.getMessagesController().G0);
        int i = 0;
        while (i < this.u1.size()) {
            if (((id7) this.u1.get(i)).d()) {
                this.u1.remove(i);
                i--;
            }
            i++;
        }
        Activity parentActivity = dk3Var.getParentActivity();
        wa2 wa2Var = new wa2(this, parentActivity);
        this.b = wa2Var;
        wa2Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.u0;
        viewGroup.setPadding(i2, 0, i2, 0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, gl.f1(), 51);
        layoutParams.topMargin = gl.M(48.0f);
        View view = new View(parentActivity);
        this.q1 = view;
        nrb.h(pqb.V5, null, view);
        view.setAlpha(0.0f);
        view.setVisibility(4);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        fu fuVar = new fu((byte) 20, parentActivity, this);
        this.m1 = fuVar;
        fuVar.setTag(14);
        getContext();
        fuVar.setLayoutManager(new a66(1, false));
        s20 s20Var = new s20(this, parentActivity, (byte) 5);
        this.n1 = s20Var;
        fuVar.setAdapter(s20Var);
        fuVar.setVerticalScrollBarEnabled(false);
        fuVar.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
        fuVar.setClipToPadding(false);
        nrb.l(fuVar, 21, pqb.A5, null);
        fuVar.setOnScrollListener(new cp2(this, (byte) 12));
        fuVar.setOnItemClickListener(new wh4(this, (byte) 0));
        this.b.addView(fuVar, que.d(-1, -1.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        TextView textView = new TextView(parentActivity);
        this.o1 = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        nrb.X(textView, pqb.j5, null);
        textView.setTextSize(1, 20.0f);
        nrb.G(textView, pqb.k5, null);
        nrb.C(textView, pqb.l5, null);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(gl.M(24.0f), 0, gl.M(24.0f), 0);
        textView.setGravity(16);
        textView.setText(sc6.M0(2131750750, null));
        textView.setTypeface(gl.o());
        this.b.addView(textView, que.d(-1, 50.0f, 51, 0.0f, 0.0f, 40.0f, 0.0f));
        ep7.e().b(this, ep7.l4);
    }

    public static ArrayList E0(e eVar, id7 id7Var, ArrayList arrayList, boolean z, boolean z2) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            long longValue = ((Long) arrayList.get(i)).longValue();
            if (fg3.B(longValue)) {
                TLRPC.EncryptedChat a1 = eVar.getMessagesController().a1(Integer.valueOf((int) (longValue & 4294967295L)));
                if (a1 != null) {
                    longValue = a1.user_id;
                    if (arrayList2.contains(Long.valueOf(longValue))) {
                        continue;
                    }
                } else {
                    continue;
                }
            }
            if (id7Var != null) {
                if (z) {
                    if (id7Var.h.contains(Long.valueOf(longValue))) {
                        continue;
                    }
                } else if (id7Var.i.contains(Long.valueOf(longValue))) {
                    continue;
                }
            }
            arrayList2.add(Long.valueOf(longValue));
            if (z2) {
                break;
            }
        }
        return arrayList2;
    }

    @Override
    public final boolean D() {
        return false;
    }

    public final void F0(boolean z) {
        Integer num;
        float f;
        View view = this.q1;
        Object tag = view.getTag();
        if (z) {
            if (tag != null) {
                num = null;
            } else {
                return;
            }
        } else if (tag == null) {
            num = 1;
        } else {
            return;
        }
        view.setTag(num);
        if (z) {
            view.setVisibility(0);
        }
        AnimatorSet animatorSet = this.p1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.p1 = animatorSet2;
        Property property = View.ALPHA;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, property, f));
        this.p1.setDuration(150L);
        this.p1.addListener(new dg4((byte) 1, this, z));
        this.p1.start();
    }

    public final void G0() {
        fu fuVar = this.m1;
        int childCount = fuVar.getChildCount();
        View view = this.q1;
        TextView textView = this.o1;
        if (childCount <= 0) {
            int paddingTop = fuVar.getPaddingTop();
            this.r1 = paddingTop;
            fuVar.setTopGlowOffset(paddingTop);
            textView.setTranslationY(this.r1);
            view.setTranslationY(this.r1);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = fuVar.getChildAt(0);
        v89 v89Var = (v89) fuVar.H(childAt);
        int top = childAt.getTop();
        if (top >= 0 && v89Var != null && v89Var.b() == 0) {
            F0(false);
            i = top;
        } else {
            F0(true);
        }
        if (this.r1 != i) {
            this.r1 = i;
            fuVar.setTopGlowOffset(i);
            textView.setTranslationY(this.r1);
            view.setTranslationY(this.r1);
            this.b.invalidate();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.l4) {
            gl.e0(this.m1, new bm0((byte) 11));
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ep7.e().n(this, ep7.l4);
    }

    @Override
    public final void p0() {
        super.p0();
        fu fuVar = this.m1;
        if (fuVar != null) {
            try {
                int v0 = pqb.v0(pqb.Fi, this.J0);
                if (v0 != this.l1) {
                    this.l1 = v0;
                    for (int i = 0; i < fuVar.getChildCount(); i++) {
                        View childAt = fuVar.getChildAt(i);
                        if ((childAt instanceof hx0) && ((hx0) childAt).getTextView() != null) {
                            ((hx0) childAt).getTextView().setEmojiColor(v0);
                        }
                    }
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
    }
}

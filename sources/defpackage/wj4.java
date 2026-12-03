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
public final class wj4 extends ly0 implements as7 {
    public static final int s1 = 0;
    public int h1;
    public final su i1;
    public final q30 j1;
    public final TextView k1;
    public AnimatorSet l1;
    public final View m1;
    public int n1;
    public boolean o1;
    public ev2 p1;
    public final ArrayList q1;
    public final ArrayList r1;

    public wj4(sl3 sl3Var, ArrayList arrayList) {
        super(sl3Var.getParentActivity(), false);
        F();
        this.r1 = arrayList;
        this.q1 = new ArrayList(sl3Var.getMessagesController().I0);
        int i = 0;
        while (i < this.q1.size()) {
            if (((gg7) this.q1.get(i)).d()) {
                this.q1.remove(i);
                i--;
            }
            i++;
        }
        Activity parentActivity = sl3Var.getParentActivity();
        fc2 fc2Var = new fc2(this, parentActivity);
        this.b = fc2Var;
        fc2Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.setPadding(i2, 0, i2, 0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, pl.g1(), 51);
        layoutParams.topMargin = pl.M(48.0f);
        View view = new View(parentActivity);
        this.m1 = view;
        uub.h(wtb.V5, null, view);
        view.setAlpha(0.0f);
        view.setVisibility(4);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        su suVar = new su((byte) 20, parentActivity, this);
        this.i1 = suVar;
        suVar.setTag(14);
        getContext();
        suVar.setLayoutManager(new w86(1, false));
        q30 q30Var = new q30(this, parentActivity, (byte) 5);
        this.j1 = q30Var;
        suVar.setAdapter(q30Var);
        suVar.setVerticalScrollBarEnabled(false);
        suVar.setPadding(pl.M(10.0f), 0, pl.M(10.0f), 0);
        suVar.setClipToPadding(false);
        uub.l(suVar, 21, wtb.A5, null);
        suVar.setOnScrollListener(new hq2(this, (byte) 13));
        suVar.setOnItemClickListener(new vj4(this, (byte) 0));
        this.b.addView(suVar, sye.d(-1, -1.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        TextView textView = new TextView(parentActivity);
        this.k1 = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        uub.X(textView, wtb.j5, null);
        textView.setTextSize(1, 20.0f);
        uub.G(textView, wtb.k5, null);
        uub.C(textView, wtb.l5, null);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(pl.M(24.0f), 0, pl.M(24.0f), 0);
        textView.setGravity(16);
        textView.setText(qf6.M0(2131750750, null));
        textView.setTypeface(pl.o());
        this.b.addView(textView, sye.d(-1, 50.0f, 51, 0.0f, 0.0f, 40.0f, 0.0f));
        es7.e().b(this, es7.l4);
    }

    public static ArrayList y0(e eVar, gg7 gg7Var, ArrayList arrayList, boolean z, boolean z2) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            long longValue = ((Long) arrayList.get(i)).longValue();
            if (vh3.B(longValue)) {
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
            if (gg7Var != null) {
                if (z) {
                    if (gg7Var.h.contains(Long.valueOf(longValue))) {
                        continue;
                    }
                } else if (gg7Var.i.contains(Long.valueOf(longValue))) {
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

    public final void A0() {
        su suVar = this.i1;
        int childCount = suVar.getChildCount();
        View view = this.m1;
        TextView textView = this.k1;
        if (childCount <= 0) {
            int paddingTop = suVar.getPaddingTop();
            this.n1 = paddingTop;
            suVar.setTopGlowOffset(paddingTop);
            textView.setTranslationY(this.n1);
            view.setTranslationY(this.n1);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = suVar.getChildAt(0);
        wb9 wb9Var = (wb9) suVar.H(childAt);
        int top = childAt.getTop();
        if (top >= 0 && wb9Var != null && wb9Var.b() == 0) {
            z0(false);
            i = top;
        } else {
            z0(true);
        }
        if (this.n1 != i) {
            this.n1 = i;
            suVar.setTopGlowOffset(i);
            textView.setTranslationY(this.n1);
            view.setTranslationY(this.n1);
            this.b.invalidate();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.l4) {
            pl.e0(this.i1, new zm0((byte) 11));
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        es7.e().n(this, es7.l4);
    }

    @Override
    public final void l0() {
        super.l0();
        su suVar = this.i1;
        if (suVar != null) {
            try {
                int v0 = wtb.v0(wtb.Fi, this.H0);
                if (v0 != this.h1) {
                    this.h1 = v0;
                    for (int i = 0; i < suVar.getChildCount(); i++) {
                        View childAt = suVar.getChildAt(i);
                        if ((childAt instanceof fy0) && ((fy0) childAt).getTextView() != null) {
                            ((fy0) childAt).getTextView().setEmojiColor(v0);
                        }
                    }
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final void z0(boolean z) {
        Integer num;
        float f;
        View view = this.m1;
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
        AnimatorSet animatorSet = this.l1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.l1 = animatorSet2;
        Property property = View.ALPHA;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, property, f));
        this.l1.setDuration(150L);
        this.l1.addListener(new ai4((byte) 1, this, z));
        this.l1.start();
    }
}

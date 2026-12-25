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
public final class xp4 extends h01 implements r28 {
    public static final int v1 = 0;
    public int k1;
    public final ew l1;
    public final ra2 m1;
    public final TextView n1;
    public AnimatorSet o1;
    public final View p1;
    public int q1;
    public boolean r1;
    public uq2 s1;
    public final ArrayList t1;
    public final ArrayList u1;

    public xp4(eq3 eq3Var, ArrayList arrayList) {
        super(eq3Var.getParentActivity(), false);
        E();
        this.u1 = arrayList;
        this.t1 = new ArrayList(eq3Var.getMessagesController().L0);
        int i = 0;
        while (i < this.t1.size()) {
            if (((ip7) this.t1.get(i)).d()) {
                this.t1.remove(i);
                i--;
            }
            i++;
        }
        Activity parentActivity = eq3Var.getParentActivity();
        ue2 ue2Var = new ue2(this, parentActivity);
        this.b = ue2Var;
        ue2Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.setPadding(i2, 0, i2, 0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, cn.i1(), 51);
        layoutParams.topMargin = cn.M(48.0f);
        View view = new View(parentActivity);
        this.p1 = view;
        f8c.h(d7c.P5, null, view);
        view.setAlpha(0.0f);
        view.setVisibility(4);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        ew ewVar = new ew((byte) 20, parentActivity, this);
        this.l1 = ewVar;
        ewVar.setTag(14);
        getContext();
        ewVar.setLayoutManager(new bi6(1, false));
        ra2 ra2Var = new ra2(this, parentActivity, (byte) 4);
        this.m1 = ra2Var;
        ewVar.setAdapter(ra2Var);
        ewVar.setVerticalScrollBarEnabled(false);
        ewVar.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
        ewVar.setClipToPadding(false);
        f8c.l(ewVar, 21, d7c.u5, null);
        ewVar.setOnScrollListener(new zs2(this, (byte) 14));
        ewVar.setOnItemClickListener(new cp4(this, (byte) 1));
        this.b.addView(ewVar, eff.d(-1, -1.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        TextView textView = new TextView(parentActivity);
        this.n1 = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        f8c.X(textView, d7c.d5, null);
        textView.setTextSize(1, 20.0f);
        f8c.G(textView, d7c.e5, null);
        f8c.C(textView, d7c.f5, null);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(cn.M(24.0f), 0, cn.M(24.0f), 0);
        textView.setGravity(16);
        textView.setText(uo6.M0(2131750716, null));
        textView.setTypeface(cn.o());
        this.b.addView(textView, eff.d(-1, 50.0f, 51, 0.0f, 0.0f, 40.0f, 0.0f));
        v28.e().b(this, v28.r4);
    }

    public static ArrayList z0(e eVar, ip7 ip7Var, ArrayList arrayList, boolean z, boolean z2) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            long longValue = ((Long) arrayList.get(i)).longValue();
            if (im3.B(longValue)) {
                TLRPC.EncryptedChat c1 = eVar.getMessagesController().c1(Integer.valueOf((int) (longValue & 4294967295L)));
                if (c1 != null) {
                    longValue = c1.user_id;
                    if (arrayList2.contains(Long.valueOf(longValue))) {
                        continue;
                    }
                } else {
                    continue;
                }
            }
            if (ip7Var != null) {
                if (z) {
                    if (ip7Var.h.contains(Long.valueOf(longValue))) {
                        continue;
                    }
                } else if (ip7Var.i.contains(Long.valueOf(longValue))) {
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
    public final boolean A() {
        return false;
    }

    public final void A0(boolean z) {
        Integer num;
        float f;
        View view = this.p1;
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
        AnimatorSet animatorSet = this.o1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.o1 = animatorSet2;
        Property property = View.ALPHA;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, property, f));
        this.o1.setDuration(150L);
        this.o1.addListener(new wp4((byte) 0, this, z));
        this.o1.start();
    }

    public final void B0() {
        ew ewVar = this.l1;
        int childCount = ewVar.getChildCount();
        View view = this.p1;
        TextView textView = this.n1;
        if (childCount <= 0) {
            int paddingTop = ewVar.getPaddingTop();
            this.q1 = paddingTop;
            ewVar.setTopGlowOffset(paddingTop);
            textView.setTranslationY(this.q1);
            view.setTranslationY(this.q1);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = ewVar.getChildAt(0);
        en9 en9Var = (en9) ewVar.J(childAt);
        int top = childAt.getTop();
        if (top >= 0 && en9Var != null && en9Var.b() == 0) {
            A0(false);
            i = top;
        } else {
            A0(true);
        }
        if (this.q1 != i) {
            this.q1 = i;
            ewVar.setTopGlowOffset(i);
            textView.setTranslationY(this.q1);
            view.setTranslationY(this.q1);
            this.b.invalidate();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.r4) {
            cn.e0(this.l1, new zo0((byte) 11));
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        v28.e().n(this, v28.r4);
    }

    @Override
    public final void l0() {
        super.l0();
        ew ewVar = this.l1;
        if (ewVar != null) {
            try {
                int u0 = d7c.u0(d7c.xi, this.K0);
                if (u0 != this.k1) {
                    this.k1 = u0;
                    for (int i = 0; i < ewVar.getChildCount(); i++) {
                        View childAt = ewVar.getChildAt(i);
                        if ((childAt instanceof b01) && ((b01) childAt).getTextView() != null) {
                            ((b01) childAt).getTextView().setEmojiColor(u0);
                        }
                    }
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }
}

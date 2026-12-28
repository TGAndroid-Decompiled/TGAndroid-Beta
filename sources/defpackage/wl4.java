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
public final class wl4 extends dz0 implements uv7 {
    public static final int v1 = 0;
    public int k1;
    public final ov l1;
    public final m82 m1;
    public final TextView n1;
    public AnimatorSet o1;
    public final View p1;
    public int q1;
    public boolean r1;
    public zn2 s1;
    public final ArrayList t1;
    public final ArrayList u1;

    public wl4(zm3 zm3Var, ArrayList arrayList) {
        super(zm3Var.getParentActivity(), false);
        D();
        this.u1 = arrayList;
        this.t1 = new ArrayList(zm3Var.getMessagesController().L0);
        int i = 0;
        while (i < this.t1.size()) {
            if (((ni7) this.t1.get(i)).d()) {
                this.t1.remove(i);
                i--;
            }
            i++;
        }
        Activity parentActivity = zm3Var.getParentActivity();
        fc2 fc2Var = new fc2(this, parentActivity);
        this.b = fc2Var;
        fc2Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.setPadding(i2, 0, i2, 0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, nm.i1(), 51);
        layoutParams.topMargin = nm.M(48.0f);
        View view = new View(parentActivity);
        this.p1 = view;
        cke.h(aje.P5, null, view);
        view.setAlpha(0.0f);
        view.setVisibility(4);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        ov ovVar = new ov((byte) 20, parentActivity, this);
        this.l1 = ovVar;
        ovVar.setTag(14);
        getContext();
        ovVar.setLayoutManager(new tb6(1, false));
        m82 m82Var = new m82(this, parentActivity, (byte) 6);
        this.m1 = m82Var;
        ovVar.setAdapter(m82Var);
        ovVar.setVerticalScrollBarEnabled(false);
        ovVar.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
        ovVar.setClipToPadding(false);
        cke.l(ovVar, 21, aje.u5, null);
        ovVar.setOnScrollListener(new eq2(this, (byte) 14));
        ovVar.setOnItemClickListener(new dl4(this, (byte) 1));
        this.b.addView(ovVar, nqh.d(-1, -1.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        TextView textView = new TextView(parentActivity);
        this.n1 = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        cke.X(textView, aje.d5, null);
        textView.setTextSize(1, 20.0f);
        cke.G(textView, aje.e5, null);
        cke.C(textView, aje.f5, null);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(nm.M(24.0f), 0, nm.M(24.0f), 0);
        textView.setGravity(16);
        textView.setText(ki6.M0(2131750716, null));
        textView.setTypeface(nm.o());
        this.b.addView(textView, nqh.d(-1, 50.0f, 51, 0.0f, 0.0f, 40.0f, 0.0f));
        yv7.e().b(this, yv7.r4);
    }

    public static ArrayList z0(e eVar, ni7 ni7Var, ArrayList arrayList, boolean z, boolean z2) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            long longValue = ((Long) arrayList.get(i)).longValue();
            if (fj3.B(longValue)) {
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
            if (ni7Var != null) {
                if (z) {
                    if (ni7Var.h.contains(Long.valueOf(longValue))) {
                        continue;
                    }
                } else if (ni7Var.i.contains(Long.valueOf(longValue))) {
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
        this.o1.addListener(new vl4(this, z, (byte) 0));
        this.o1.start();
    }

    public final void B0() {
        ov ovVar = this.l1;
        int childCount = ovVar.getChildCount();
        View view = this.p1;
        TextView textView = this.n1;
        if (childCount <= 0) {
            int paddingTop = ovVar.getPaddingTop();
            this.q1 = paddingTop;
            ovVar.setTopGlowOffset(paddingTop);
            textView.setTranslationY(this.q1);
            view.setTranslationY(this.q1);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = ovVar.getChildAt(0);
        ue9 ue9Var = (ue9) ovVar.J(childAt);
        int top = childAt.getTop();
        if (top >= 0 && ue9Var != null && ue9Var.b() == 0) {
            A0(false);
            i = top;
        } else {
            A0(true);
        }
        if (this.q1 != i) {
            this.q1 = i;
            ovVar.setTopGlowOffset(i);
            textView.setTranslationY(this.q1);
            view.setTranslationY(this.q1);
            this.b.invalidate();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.r4) {
            nm.e0(this.l1, new ao0((byte) 11));
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        yv7.e().n(this, yv7.r4);
    }

    @Override
    public final void m0() {
        super.m0();
        ov ovVar = this.l1;
        if (ovVar != null) {
            try {
                int u0 = aje.u0(aje.xi, this.K0);
                if (u0 != this.k1) {
                    this.k1 = u0;
                    for (int i = 0; i < ovVar.getChildCount(); i++) {
                        View childAt = ovVar.getChildAt(i);
                        if ((childAt instanceof xy0) && ((xy0) childAt).getTextView() != null) {
                            ((xy0) childAt).getTextView().setEmojiColor(u0);
                        }
                    }
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
    }

    @Override
    public final boolean z() {
        return false;
    }
}

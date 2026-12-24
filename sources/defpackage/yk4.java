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
public final class yk4 extends ry0 implements tw7 {
    public static final int s1 = 0;
    public int h1;
    public final cv i1;
    public final o82 j1;
    public final TextView k1;
    public AnimatorSet l1;
    public final View m1;
    public int n1;
    public boolean o1;
    public uv2 p1;
    public final ArrayList q1;
    public final ArrayList r1;

    public yk4(om3 om3Var, ArrayList arrayList) {
        super(om3Var.getParentActivity(), false);
        F();
        this.r1 = arrayList;
        this.q1 = new ArrayList(om3Var.getMessagesController().I0);
        int i = 0;
        while (i < this.q1.size()) {
            if (((vj7) this.q1.get(i)).d()) {
                this.q1.remove(i);
                i--;
            }
            i++;
        }
        Activity parentActivity = om3Var.getParentActivity();
        qc2 qc2Var = new qc2(this, parentActivity);
        this.b = qc2Var;
        qc2Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.setPadding(i2, 0, i2, 0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, bm.i1(), 51);
        layoutParams.topMargin = bm.M(48.0f);
        View view = new View(parentActivity);
        this.m1 = view;
        r1c.h(p0c.P5, null, view);
        view.setAlpha(0.0f);
        view.setVisibility(4);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        cv cvVar = new cv((byte) 20, parentActivity, this);
        this.i1 = cvVar;
        cvVar.setTag(14);
        getContext();
        cvVar.setLayoutManager(new cc6(1, false));
        o82 o82Var = new o82(this, parentActivity, (byte) 4);
        this.j1 = o82Var;
        cvVar.setAdapter(o82Var);
        cvVar.setVerticalScrollBarEnabled(false);
        cvVar.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
        cvVar.setClipToPadding(false);
        r1c.l(cvVar, 21, p0c.u5, null);
        cvVar.setOnScrollListener(new zq2(this, (byte) 13));
        cvVar.setOnItemClickListener(new wk4(this, (byte) 0));
        this.b.addView(cvVar, n6f.d(-1, -1.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        TextView textView = new TextView(parentActivity);
        this.k1 = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        r1c.X(textView, p0c.d5, null);
        textView.setTextSize(1, 20.0f);
        r1c.G(textView, p0c.e5, null);
        r1c.C(textView, p0c.f5, null);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(bm.M(24.0f), 0, bm.M(24.0f), 0);
        textView.setGravity(16);
        textView.setText(wi6.M0(2131750749, null));
        textView.setTypeface(bm.o());
        this.b.addView(textView, n6f.d(-1, 50.0f, 51, 0.0f, 0.0f, 40.0f, 0.0f));
        xw7.e().b(this, xw7.q4);
    }

    public static ArrayList z0(e eVar, vj7 vj7Var, ArrayList arrayList, boolean z, boolean z2) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            long longValue = ((Long) arrayList.get(i)).longValue();
            if (qi3.B(longValue)) {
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
            if (vj7Var != null) {
                if (z) {
                    if (vj7Var.h.contains(Long.valueOf(longValue))) {
                        continue;
                    }
                } else if (vj7Var.i.contains(Long.valueOf(longValue))) {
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
        this.l1.addListener(new xk4((byte) 0, this, z));
        this.l1.start();
    }

    public final void B0() {
        cv cvVar = this.i1;
        int childCount = cvVar.getChildCount();
        View view = this.m1;
        TextView textView = this.k1;
        if (childCount <= 0) {
            int paddingTop = cvVar.getPaddingTop();
            this.n1 = paddingTop;
            cvVar.setTopGlowOffset(paddingTop);
            textView.setTranslationY(this.n1);
            view.setTranslationY(this.n1);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = cvVar.getChildAt(0);
        lh9 lh9Var = (lh9) cvVar.J(childAt);
        int top = childAt.getTop();
        if (top >= 0 && lh9Var != null && lh9Var.b() == 0) {
            A0(false);
            i = top;
        } else {
            A0(true);
        }
        if (this.n1 != i) {
            this.n1 = i;
            cvVar.setTopGlowOffset(i);
            textView.setTranslationY(this.n1);
            view.setTranslationY(this.n1);
            this.b.invalidate();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.q4) {
            bm.e0(this.i1, new hn0((byte) 11));
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        xw7.e().n(this, xw7.q4);
    }

    @Override
    public final void l0() {
        super.l0();
        cv cvVar = this.i1;
        if (cvVar != null) {
            try {
                int u0 = p0c.u0(p0c.xi, this.H0);
                if (u0 != this.h1) {
                    this.h1 = u0;
                    for (int i = 0; i < cvVar.getChildCount(); i++) {
                        View childAt = cvVar.getChildAt(i);
                        if ((childAt instanceof ly0) && ((ly0) childAt).getTextView() != null) {
                            ((ly0) childAt).getTextView().setEmojiColor(u0);
                        }
                    }
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }
}
